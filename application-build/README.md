## Description...
This is the centralized deployment scripts for gradle based applications going to be deployed to AWS ECS via Jenkins pipeline. This already contains the centralized Dockerfile, docker-compose.yml and Jenkinsfile.

### Prerequisites
##### 1. App/artifact name, github repo, ECR should be the same.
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
##### 6. Identified key value pair to be added to the deployment.properties file here. Below is a sample snippet needed for the deployment. The format of the key is ${projectName}.${keyForDeployment}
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

## References
```
1. https://carlsonwagonlit.quip.com/AZN9AuRC8mie#XaaACAXS71X
2. https://jenkins.io/doc/book/pipeline/
```
