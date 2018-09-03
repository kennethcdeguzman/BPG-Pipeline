#!/usr/bin/python
import os
import subprocess
app_details = dict()
def main():
    with open(os.getcwd()+"/gradle.properties","r") as build_file:
        for line in build_file:
            if 'ProjectName=' in line or 'ProjectVersion=' in line:
                line = line.strip('\n').replace(' ','').strip('\t').replace('\'','')
                app_details_buffer=line.strip().split("=")
                key = app_details_buffer.pop(0)
                value = app_details_buffer.pop(0)
                app_details.update({key:value})
    print app_details['ProjectName'], app_details['ProjectVersion']

if __name__ == '__main__':
    main()
