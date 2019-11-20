FROM openjdk:8-jre-alpine

ARG JMX_FILE
ARG JMETER_PLUGIN_URL="https://jmeter-plugins.org/files/packages/bzm-random-csv-0.6.zip"

ENV JMETER_VERSION="5.2"
ENV JMETER_HOME /opt/apache-jmeter-${JMETER_VERSION}
ENV JMETER_BIN      ${JMETER_HOME}/bin
ENV JMETER_DOWNLOAD_URL="https://www-us.apache.org/dist/jmeter/binaries/apache-jmeter-${JMETER_VERSION}.tgz"
ENV JAVA_HOME=

RUN echo ${JMETER_VERSION}

RUN apk update
RUN apk upgrade
RUN apk add python
RUN apk add py-pip
RUN apk add tar
RUN apk add --no-cache curl
RUN mkdir -p /tmp/dependencies
RUN wget ${JMETER_DOWNLOAD_URL} -P  /tmp/dependencies/
RUN wget ${JMETER_PLUGIN_URL} -P  /tmp/dependencies/
RUN mkdir -p /opt
RUN mkdir -p /opt/scripts/
RUN tar -xzf /tmp/dependencies/apache-jmeter-${JMETER_VERSION}.tgz -C /opt
RUN rm -rf /tmp/dependencies

RUN pip install --upgrade pip
RUN pip install boto3

ENV PATH $PATH:$JMETER_BIN

COPY entrypoint.sh /

RUN chmod 755 /entrypoint.sh

WORKDIR ${JMETER_HOME}

COPY ./ /opt/scripts/

COPY outputpush.py /opt/scripts/

RUN ls ${JMETER_HOME}/

ENTRYPOINT ["/entrypoint.sh"]