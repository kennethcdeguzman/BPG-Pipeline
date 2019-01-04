# Changelog

## [Unreleased]
- Deploying tomcatWar application type
- default.properties
- Migration of gradle.properties to a new file deployment.properties in the application folder
- `runSonar` properties in default.properties or deployment.properties

## [2.2.1] - 2018-Jan-04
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

