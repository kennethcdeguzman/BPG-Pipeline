FROM openjdk:8-jre-alpine

ARG App_Name
ARG App_Version
ENV port "8080"

COPY build/libs/$App_Name-$App_Version.jar /opt/services/lib/

WORKDIR /opt/services/lib/

RUN mv $App_Name-$App_Version.jar $App_Name.jar

CMD ["sh", "-c", "/usr/bin/java -jar $App_Name.jar --spring.profiles.active=${ENV} --server.port=${port}"]

EXPOSE ${port}
