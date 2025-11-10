FROM gradle:8.14-jdk21 as base

RUN mkdir -p /opt/service
WORKDIR /opt/service

EXPOSE 80



