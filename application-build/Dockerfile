FROM openjdk:8-jre-alpine

ARG App_Name
ARG App_Version
ARG port="8443"

COPY build/libs/${App_Name}-${App_Version}.jar /opt/services/lib/

WORKDIR /opt/services/lib/

RUN mv ${App_Name}-${App_Version}.jar ${App_Name}.jar

CMD ["sh", "-c", "/usr/bin/java -jar ${App_Name}.jar --server.port=${port}"]

EXPOSE ${port}
