FROM 379831576876.dkr.ecr.us-west-2.amazonaws.com/bpg-csp/docker-base-image:1.0

ARG App_Name
ARG App_Version
ARG SSL_Port

ENV LOG_DIR /app/log

COPY .keystore /root/

COPY fluent.conf /fluentd/etc/fluent.conf

COPY logback-spring.xml /opt/services/lib/

COPY logback-spring-masked.xml /opt/services/lib/

COPY build/libs/$App_Name-$App_Version.jar /opt/services/lib/

WORKDIR /opt/services/lib/

RUN mv $App_Name-$App_Version.jar $App_Name.jar

COPY entrypoint.sh /

RUN chmod 755 /entrypoint.sh

ENTRYPOINT ["/entrypoint.sh"]
