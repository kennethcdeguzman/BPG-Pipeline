FROM 061654913004.dkr.ecr.us-west-2.amazonaws.com/baseimage:v0.0.1

ARG App_Name
ARG App_Version
ARG SSL_Port
ARG App_Directory

ENV LOG_DIR /app/log

COPY .keystore /root/

COPY fluent.conf /fluentd/etc/fluent.conf

COPY logback-spring.xml /opt/services/lib/

COPY logback-spring-masked.xml /opt/services/lib/

COPY $App_Directory/$App_Name-$App_Version.jar /opt/services/lib/

WORKDIR /opt/services/lib/

RUN mv $App_Name-$App_Version.jar $App_Name.jar

COPY entrypoint_v2.sh /

RUN chmod 755 /entrypoint_v2.sh

ENTRYPOINT ["/entrypoint_v2.sh"]
