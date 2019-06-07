# Changelog

## [Unreleased (not in master)]

### Added
- Host detail for fluentd aggregator and jaeger collector

### Added
- Support to deploy `tomcatWar` application type
- (internal) **tomcatWar_Dockerfile**
- Require **deployment.properties** which intend to contain deployment specific properties which is previously in **gradle.properties** (`projectBuildDirectory`, `containerCpu.$env`, `containerMemory.$env`)
- (internal) **default.properties** which holds the majority properties for bpg-pipelines services to avoid explicit definition in **deployment.properties**
- `appType=springBoot`, `runSonar=true`, `runRobot=true`, `quorumKafkaUser=true`, `singleInstanceDeployment=false` and `buildWithBookingModelVersion=false` to **default.properties**

### Changed
- Required `projectGroupId` and `projectVersion` in **gradle.properties**
- (internal) Renamed **Dockerfile** to **springBoot_Dockerfile**
- (internal) load **gradle.properties**, **deployment.properties** from bpg-pipelines & the using service during 2nd checkout and pre build stage. The loaded properties are combined(properties from **default.properties** are applied when necessary) in `DEPLOYMENT_PROPERTIES` environment variable.

## [3.2.4] - 2019-June-7
### Added S3 payload log storage
- Require janino dependency in micro service: logbackJaninoVersion="3.0.1", compile 'org.codehaus.janino:janino:' + logbackJaninoVersion


## [3.2.3] - 2019-June-6


## [3.2.2] - 2019-May-24
### Added
- Support for publishing of build artifacts to Nexus via maven-publish plugin.


## [3.2.1] - 2019-May-17
### Added
- Null check when getting desired count on non-existing service. Defaulted desired count to 1 for dev and test, and 2 for staging and prod.


## [3.2.0] - 2019-May-15
### Added
- Project-level configuration for main module and artifact build directory, for better support for multi-module projects.


## [3.1.0] - 2019-May-8
### Added
- Create Target Group and Listener Rules if Target Group Does Not Exist
- Added Deployment Configuration for AMS Services

### Changed
- Updated logic for validating deployments. Now considers non-html response for health check as successful deployment.
- Content of infrastructure.properties was changed to contain only elb name instead of arn

## [3.0.1] - 2019-May-2
### Changed
- Optimized Fluentd configurations  


## [3.0.0] - 2019-March-27
### Added
- Parameterize BPG Pipeline branch  

## [2.4.6] - 2019-March-21
### Added
- Support for branch name with forward slash (/)

## [2.4.5] - 2019-March-05
### Changed
- Override pipeline users (microservices) logback config with pipeline logback.xml
- Used logging rollover policy based on time and size only
- Reduced no.of archive files to keep for 3 days
- Reduced total size capacity to 30MB

## [2.4.4] - 2019-March-04
### Changed
- Health check verification only after non-prod deployment

### Added
- Run Stash robot scripts when deploy to staging and perf is true

## [2.4.3] - 2019-Feb-28
### Added
- Support for using perf zookeeper and kafka

## [2.4.2] - 2019-Feb-22
### Added
- Deploy stages include health check every 15 seconds after actual deployment

### Removed
- SLEEP_TIME_IN_SECONDS parameter

## [2.4.1] - 2019-Feb-22
### Fixed
- Logs didn't forwarded to ElasticSearch via FluentD

## [2.4.0] - 2019-Feb-21
### Fixed
- Missing test directories when job tries to use regression slave node

### Added
- *RUN_REGRESSION* flag jenkins job parameter. False by default
- (internal) *Stash Robot Scripts* stage. Needed because of the current pipeline implementation limitation

### Changed
- Regression and Sanity will run on slave node
- *IMPORTANT:* `regressionTestDirectory` or `robotTestDirectory` path in *gradle.properties* should be a *direct/indirect* parent of actual robot scripts and resources

## [2.2.3] - 2019-Jan-16
### Added
- Target group for all micro-services in Perf env


## [2.2.2] - 2019-Jan-16
### Added
- Target group for amadeus message listener

### Fixed
- Comparator deployment

## [2.2.1] - 2019-Jan-04
### Fixed
- null `env` on sanity run stage #65
- compose file logging and ECR image name

## [2.2.0] - 2018-Dec-19
### Added
- Ability to deploy microservice using tag or branch
- Rename SOURCE_BRANCH to GIT_POINTER
- Failing regression/sanity will flag failure and won't be able to proceed to next stage
- Missing `robotTestDirectory`/`regressionTestDirectory` (defined in gradle.properties) will flag failure and won't be able to proceed to next stage

## [2.1.0] - 2018-Nov-29
### Added
- Ability to deploy Kafka QA Tool via bpg-pipelines master on SSL
- Ability to choose bookingMoldeVersion during jenkins job build
- Modified port for CDR in Cluster f of deployment.properties
- CDR entry to deployment.properties
- Sonar run on gradle build

## [2.0.6] - 2018-Nov-23
### Fixed
- Error log no such property prodEcrUrl

### Added
- Decision input on Push ECR Non_prod Release  

## [2.0.5] - 2018-Nov-22
### Fixed
- Robot test path issue

## [2.0.4] - 2018-Nov-21
### Changed
- Disable running staging deployment, staging sanity and push to ECR prod if deploy to prod is ticked

## [2.0.3] - 2018-Nov-21
### Fixed
- AWS log group
- prod cluster prefix

## [2.0.2] - 2018-Nov-21
### Added
- SSL target group ARN for dev env

## [2.0.1] - 2018-Nov-21
### Fixed
- Perf stage deployment

## [2.0.0] - 2018-Nov-20
### Added
- Dev & Perf deployment stage using SSL resources
- Git tagging for release version
- Option to select docker image version from ECR non-prod for test, staging and perf environment
- Option to select docker image version from ECR prod for prod environment
- Error for pushing existing git tag
- Error for pushing existing release tag either for non-prod or prod ECR

### Changed
- Enabled all robot script runs
- Expect `robotTestDirectory` instead of `regressionTestDirectory` from using microservices gradle.properties

### Removed
- Ability to build for non-dev environment

## [1.0.0] - 2018-Nov-14
### Added
- Entry for transformer in deployment.properties

### Changed
- AWS SSL target group ARN for staging

### Removed
- Ability to deploy using non-SSL
