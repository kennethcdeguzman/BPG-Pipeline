#!/bin/ash
# This script expects the standard JMeter command parameters.
#
set -e
freeMem=`awk '/MemFree/ { print int($2/1024) }' /proc/meminfo`
s=$(($freeMem/10*8))
x=$(($freeMem/10*8))
n=$(($freeMem/10*2))
export JVM_ARGS="-Xms${JVM_MIN}m -Xmx${JVM_MAX}m -XX:MaxMetaspaceSize=${JVM_MAX}m"

echo "START Running Jmeter on `date`"
echo "JVM_ARGS=${JVM_ARGS}"
echo "jmeter ${ARGS}"

jmeter ${ARGS}
echo "END Running Jmeter on `date`"

echo "Collecting Results"
jmeter ${DASHBOARD_ARGS}

tar -cf dashboard.tar /opt/scripts/dashboard

echo "Uploading file to S3 ${BUCKETNAME} dashboard.tar"
python /opt/scripts/outputpush.py ${BUCKETNAME} dashboard.tar perf/${SERVICENAME}/dashboard.tar

echo "Output directory contents:"
echo | ls /opt/scripts/${OUTDIR}/

echo "Uploading file to S3 ${BUCKETNAME} ${FILENAME}"
python /opt/scripts/outputpush.py ${BUCKETNAME} /opt/scripts/${OUTDIR}/${FILENAME} perf/${SERVICENAME}/${FILENAME}

echo "Uploading file to S3 ${BUCKETNAME} ${ERROR_FILENAME}"
python /opt/scripts/outputpush.py ${BUCKETNAME} /opt/scripts/${OUTDIR}/${ERROR_FILENAME} perf/${SERVICENAME}/${ERROR_FILENAME}

echo "END of File Upload"