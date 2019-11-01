#!/bin/ash

set -e

mkdir -p /app/log/
mkdir -p /app/log/archived
mkdir -p /app/log/s3
mkdir -p /app/log/s3/archived

chmod -R 777 /app/log

nohup fluentd --setup ./fluent

nohup fluentd -c /fluentd/etc/fluent.conf -qq &

nohup /go/bin/agent-linux --log-level fatal --collector.host-port ${JAEGER_COLLECTOR_HOSTS} --discovery.conn-check-timeout 20000ms &

/usr/bin/java ${JVM_START_UP_ARGS} -jar ${ARTIFACT_NAME}.jar --spring.profiles.active=${ENV} --server.port=${PORT} ${JAVA_START_UP_ARGS}
