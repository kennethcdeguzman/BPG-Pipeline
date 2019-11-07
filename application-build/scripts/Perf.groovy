#!/usr/bin/env groovy
import groovy.json.JsonBuilder
import groovy.json.JsonSlurper
import groovy.json.JsonSlurperClassic
import groovy.json.JsonParserType

CONFIG = [:]

def initialize(appName, perfDir, ecrUrl, mailingList, duration) {
	CONFIG['perf-cluster'] = 'staging-platform'
	CONFIG['region'] = 'us-west-2'

	CONFIG['appName'] = appName
	CONFIG['perfDir'] = perfDir
	CONFIG['ecrUrl'] = ecrUrl
	CONFIG['mailingList'] = mailingList
	
	CONFIG['host'] = 'staging.int.us-west-2.bpg-aws-cwt.com'
	CONFIG['outDir'] = 'perf-logs'
	CONFIG['bucketName'] = 'staging-bpg-central-logging'
	CONFIG['duration'] = duration
}

def deployJmeterDockerContainer() {
	def region = CONFIG['region']
	
	def clusterName = CONFIG['perf-cluster']
	def serviceName = CONFIG['appName']
	def repoName = serviceName
	def ecrUrl = CONFIG['ecrUrl']
	def perfDir = CONFIG['perfDir']
	def mailingList = CONFIG['mailingList']

	def testingConfig = getTestingConfig(perfDir)
	def jmxFile = testingConfig['jmxFile']
	def errorFile = testingConfig['errorFile']
	def resultFile = testingConfig['resultFile']
	
	def host = CONFIG['host']
	def outDir = CONFIG['outDir']
	def bucketName = CONFIG['bucketName']
	def duration = CONFIG['duration']
	
	def jmeterServiceName = serviceName + "-jmeter"
	
	def perfFilesFolder = "${WORKSPACE}/application-build/docker_files/perf"
	
	dir(perfDir) {
		sh "cp ${perfFilesFolder}/entrypoint.sh ./"
		sh "cp ${perfFilesFolder}/outputpush.py ./"
		  
		// Replace placeholder values in Dockerfile
		def dockerFile = "${perfFilesFolder}/Dockerfile"
		def envDockerFile = "DockerfileJMeter"
		sh "cat ${dockerFile} | sed \"s/\\\$service_name/${serviceName}/g\" > ${envDockerFile}"
		sh "cat ${envDockerFile}"
		
		def imageVersion = 'jmeter'
		println "Building JMeter Docker Image (this portion uses Dockerfile)...."
		sh "docker build -f ${envDockerFile} -t ${repoName}:${imageVersion} . --build-arg JMX_FILE=${jmxFile}"
		sh "docker tag ${repoName}:${imageVersion} ${ecrUrl}/${repoName}:${imageVersion}"
		println "JMeter Docker Image Built."
		
		println "Pushing Docker Image to ECR..."
		sh(returnStdout: false, script: "eval \$(aws ecr get-login --no-include-email --region ${region} | sed \'s|https://||\')")
		sh "docker push ${ecrUrl}/${serviceName}:${imageVersion}"
		println "Docker Image Pushed to ECR."
		
		// Replace placeholder values in docker compose file
		def dockerComposeFile = "${perfFilesFolder}/docker-compose.yml"
		def envDockerComposeFile = "docker-compose-jmeter.yml"
		println "Deploying to Platform Cluster [${jmeterServiceName}] (this portion replaces placeholder values in ${dockerComposeFile})"
		sh(returnStdout: false, script: "cat ${dockerComposeFile} | sed \"s/\\\$service_name/${jmeterServiceName}/g;s:\\\$repo_name:${repoName}:g;s/\\\$ecrUrl/${ecrUrl}/g;s/\\\$jmxfile/$jmxFile/g;s/\\\$resultfile/$resultFile/g;s/\\\$errorfile/$errorFile/g;s/\\\$host/$host/g;s/\\\$duration/$duration/g;s/\\\$outdir/$outDir/g;s/\\\$bucketname/$bucketName/g\" > ${envDockerComposeFile}")
		sh "cat ${envDockerComposeFile}"
		  
		sh "/usr/local/bin/ecs-cli compose --file ${envDockerComposeFile} --ecs-params ${perfFilesFolder}/ecs-params.yml --project-name ${jmeterServiceName} --region ${region} --cluster ${clusterName} up --create-log-groups"
		println "Successfully Deployed JMeter!"
	}

	checkTestCompletion(clusterName, jmeterServiceName, region)
	downloadResults(resultFile, bucketName, jmeterServiceName)
	sendEmail(serviceName, mailingList)
}

def getTestingConfig(perfDir) {
	dir(perfDir) {
		sh "ls"
		def jmxFile = sh(returnStdout: true, script: "ls *.jmx 2> /dev/null | head -n 1  | sed -e 's/\\.jmx\$//'")
		def retVal = [:]
		if(jmxFile) {
			retVal['jmxFile'] = jmxFile.trim() + '.jmx'
			retVal['errorFile'] = jmxFile.trim() + '-error.xml'
			retVal['resultFile'] = jmxFile.trim() + '.jtl'
		} else {
			error "No jmx file found."
		}
		
		return retVal
	}
}

def checkTestCompletion(cluster, jmeterServiceName, region) {
	println 'Check for Completion of Perf Test'
	script {
		def taskCompleted = false;
		def taskListJSON = parseJsonText(sh(returnStdout: true, script: "aws ecs list-tasks --cluster ${cluster} --region ${region}"))
		waitUntil {
			script {
				sleep(60)
				taskCompleted = true;
				taskListJSON.taskArns.each { taskArn ->
					def describeTaskJSON = parseJsonText(sh(returnStdout: true, script: "aws ecs describe-tasks --cluster ${cluster} --tasks ${taskArn} --region ${region}" ))
					describeTaskJSON.tasks.each { task ->
						if(task.group.endsWith(jmeterServiceName)) {
							println("Task: "+ task.lastStatus)
							if("RUNNING".equals(task.lastStatus)) {
							    taskCompleted = false;
							}
						}
					}
				}
				return taskCompleted
			}
		}
	}
}

def downloadResults(resultFile, bucketName, serviceName) {
	echo "Copying the file from S3 bucket s3://${bucketName} to ${resultFile}"
	sh "aws s3 cp s3://${bucketName}/perf/${serviceName}/${resultFile} ${resultFile}"
	sh "aws s3 cp s3://${bucketName}/perf/${serviceName}/dashboard.tar dashboard.tar"
	echo "Copied the file from AWS successfully"
}

def sendEmail(serviceName, mailingList) {
	emailext (to: mailingList, subject: "${serviceName} API Performance Test Results", body:'${SCRIPT, template="groovy-html.template"}', attachmentsPattern: 'dashboard.tar')
}

@NonCPS
def parseJsonText(String jsonText) {
	if(jsonText?.trim()) {
	    return new JsonSlurperClassic().parseText(
	        new JsonBuilder(
	            new JsonSlurper()
	                .setType(JsonParserType.LAX)
	                .parseText(jsonText)
	        )
	        .toString()
	    )
	}
	return {}
}

return this