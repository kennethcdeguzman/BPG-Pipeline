# base image
FROM node:9.6.1 as builder

# set working directory
RUN mkdir /usr/src/app
WORKDIR /usr/src/app

# add `/usr/src/app/node_modules/.bin` to $PATH
ENV PATH /usr/src/app/node_modules/.bin:$PATH

# install and cache app dependencies	
COPY package.json /usr/src/app/package.json
RUN npm install
RUN npm install -g @angular/cli@1.7.1 --unsafe

#COPY .keystore /root/

# add app
COPY . /usr/src/app

# generate build
RUN ng build --base-href $context_root --deploy-url $context_root

##################
### production ###
##################

# base image
FROM nginx:alpine

# # copy artifact build from the 'build environment'
COPY --from=builder /usr/src/app/dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/nginx.conf
COPY entrypoint.sh /

RUN chmod 755 /entrypoint.sh

ENTRYPOINT ["sh", "-c", "/entrypoint.sh"]
