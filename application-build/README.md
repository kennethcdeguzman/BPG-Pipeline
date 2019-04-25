## Description...
This is the centralized deployment scripts for gradle based applications going to be deployed to AWS ECS via Jenkins pipeline. This already contains the centralized Dockerfile, docker-compose.yml and Jenkinsfile.

### Prerequisites
##### 1. App/artifact name, github repo & ECR should be the same.
##### 2. ECS Cluster and ECR repository is already created.
##### 3. If the application needs a load balancer, target group should already be created.
##### 4. Project is being built using gradle.
##### 5. gradle.properties file in your project at the same level of the build.gradle file. Below is a sample that is found inside a gradle property file
```
projectGroupId=com.cwt.bpg.csp
projectVersion=1.0.0-SNAPSHOT
projectBuildDirectory=app/

sonarProjectName=Sample Project
sonarHostUrl=http://172.16.4.192:9000
sonarSCMDisabled=true
sonarJacocoForceZeroWhenMissingReport=true

# AWS
containerCpu.dev=512
containerCpu.test=512
containerCpu.staging=512
containerCpu.perf=512
containerCpu.prod=1024

containerMemory.dev=1250m
containerMemory.test=1250m
containerMemory.staging=1250m
containerMemory.perf=1250m
containerMemory.prod=1250m

# Robot
regressionTestDirectory=tests/normalizer-test-suite/acceptance-test
robotTestReportRecipients=##Comma separated email
robotConfigPassKey=4FFzF9hQFJ3ksUBq
robotConfigSalt=42287C4F8ECCD73B0ACD989105297217
```
##### 6. For the first version of Jenkinsfile, identified key value pair to be added to the deployment.properties file here. Below is a sample snippet needed for the deployment. The format of the key is ${projectName}.${keyForDeployment}. This will eventually be deleted on future updates to the pipeline so make use of Jenkinsfile_v2.
```
# Cluster name of the ECS Cluster where the project is going to be deployed
bpg-csp-notification-manager-sabre-rs-api.clusterName=bpg-cbr-cluster-c
# Non-ssl port where the application will run
bpg-csp-notification-manager-sabre-rs-api.containerPort=8082
# ssl port where the application will run
bpg-csp-notification-manager-sabre-rs-api.containerSSLPort=8445
# ARN of the target group going to be assigned to the application if it needs a load balancer.
bpg-csp-notification-manager-sabre-rs-api.targetGroup.dev=
bpg-csp-notification-manager-sabre-rs-api.targetGroup.test=arn:aws:elasticloadbalancing:us-west-2:379831576876:targetgroup/test-receiver-1s-rs-api-tg/9850dadf3f9e53f9
bpg-csp-notification-manager-sabre-rs-api.targetGroup.staging=arn:aws:elasticloadbalancing:us-west-2:379831576876:targetgroup/staging-receiver-1s-rs-api-tg/2292112f23809309
bpg-csp-notification-manager-sabre-rs-api.targetGroup.prod=arn:aws:elasticloadbalancing:us-west-2:704608996963:targetgroup/receiver-1s-rs-api-tg/9a957f2deda74a15
```
##### 7. For Jenkinsfile_v2, the deployment.properties file should be created on this repo under folder bpg-pipelines/application-build/deployment-configurations/${service-name}/ and below are the sample keys with their descriptions
```
# Name of the ECS Cluster where the service is going to be deployed. This is mandatory
clusterName=bpg-webapp-template
# Web Context path of the service deployed. This is mandatory
contextPath=/sample-webapp
# Non-SSL port in the container where the service will be running. This is mandatory
containerPort=7075
# SSL port in the container where the service will be running. This is mandatory
containerSSLPort=8444
# Optional AWS target group names that can be set so that your service will be assigned a target group. If this is not set then no target group will be assigned to the service
targetGroup.dev=dev-webapp-template-tg
targetGroup.test=test-webapp-template-tg
targetGroup.staging=staging-webapp-template-tg
targetGroup.perf=perf-webapp-template-tg
targetGroup.prod=webapp-template-tg
# The hard limit of the memory assigned to the task when deployed to ECS. When this is not set the value assigned will be 0 meaning no limit.
task.memLimit.dev=1024
task.memLimit.test=1024
task.memLimit.staging=1024
task.memLimit.perf=1024
task.memLimit.prod=1024
# The memory soft limit assigned to the service on the container level when deployed to ecs. When this is not set the value assigned will be 0 meaning no limit.
container.memReservation.dev=1024M
container.memReservation.test=1024M
container.memReservation.staging=1024M
container.memReservation.perf=1024M
container.memReservation.prod=1024M
# The memory hard limit assigned to the service on the container level when deployed to ecs. When this is not set the value assigned will be 0 meaning no limit.
container.memLimit.dev=1024M
container.memLimit.test=1024M
container.memLimit.staging=1024M
container.memLimit.perf=1024M
container.memLimit.prod=1024M
# The desired number of running tasks going to be created by ECS after the service is deployed. When none is set te default will be 1 for dev, test, staging and perf then 2 for prod.
task.count.dev=1
task.count.test=1
task.count.staging=1
task.count.perf=1
task.count.prod=2
# Optional start-up args that can be set when starting the service. This is optional. In the sample below, logback configurations are being overwridden by the common logback-spring.xml.
applicationStartUpArgs.dev=--logging.config=/opt/services/lib/logback-spring.xml
applicationStartUpArgs.test=--logging.config=/opt/services/lib/logback-spring.xml
applicationStartUpArgs.staging=--logging.config=/opt/services/lib/logback-spring.xml
applicationStartUpArgs.perf=--logging.config=/opt/services/lib/logback-spring.xml
applicationStartUpArgs.prod=--logging.config=/opt/services/lib/logback-spring.xml
```
## References
```
1. https://carlsonwagonlit.quip.com/AZN9AuRC8mie#XaaACAXS71X
2. https://jenkins.io/doc/book/pipeline/
```
