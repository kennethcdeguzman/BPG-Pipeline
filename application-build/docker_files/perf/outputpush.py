import boto3
import sys
print 'Argument List:', str(sys.argv)
s3 = boto3.resource('s3')
try:
   data = open(sys.argv[2], 'rb')
   print "Uploading to S3!..."
   s3.Bucket(sys.argv[1]).put_object(Key=sys.argv[3], Body=data)
except IOError:
   print "Error: can\'t find file or read data"
except Exception as e:
   print "Failed during S3 uploading!.." + str(e)