#!/bin/ash

set -e

mkdir -p /app/log/
mkdir -p /app/log/archived

chmod -R 777 /app/log

nohup fluentd --setup ./fluent

nohup fluentd -c /fluentd/etc/fluent.conf -vv &

nohup /go/bin/agent-linux --collector.host-port ${JAEGER_COLLECTOR_HOSTS} --discovery.conn-check-timeout 20000ms &

/usr/bin/java -jar ${SERVICE_NAME}.jar --spring.profiles.active=${ENV} --server.port=${PORT} --logging.config=/opt/services/lib/logback-spring.xml
