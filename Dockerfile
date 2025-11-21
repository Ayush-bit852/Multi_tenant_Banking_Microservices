## ================================
##  ROOT MAVEN BUILD STAGE
## ================================
#FROM maven:3.9.6-eclipse-temurin-17 AS build
#
#WORKDIR /workspace
#
## Copy entire monorepo
#COPY . .
#
## Build all modules at once (parent POM problem solved)
#RUN mvn -q -DskipTests clean package
