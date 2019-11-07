#!/bin/ash

echo "Running for environment '${ENV}'"

envsubst < /usr/share/nginx/html/assets/settings.template.json > temp1.json

#remove spaces inside brackets 
cat temp1.json | sed ':a;s/^\(\([^\[]*\[[^\[]*\[[^\[]*\)*[^\[]*\[[^\[]*\) /\1/;ta' > temp2.json

#replace commas in brackets with three pipes (includes double-quote in closing bracket)
cat temp2.json | sed ':a;s/^\(\([^\[]*\[[^\[]*\[[^\[]*\)*[^\[]*\[[^\[]*\),/\1|||/;ta' > temp3.json

#replace three pipes within brackets with a comma enclosed in double-quotes
cat temp3.json | sed 's/\]|||/\"],/g;s/|||/","/g' > temp4.json

#add double-quote after opening bracket
cat temp4.json | sed 's/"\: \[/"\: \["/g' > temp5.json

#move to actual configuration
cat temp5.json > /usr/share/nginx/html/assets/settings.json

#display for verification
cat /usr/share/nginx/html/assets/settings.json

rm -rf temp*.json

$(which nginx) -g "daemon off;"
