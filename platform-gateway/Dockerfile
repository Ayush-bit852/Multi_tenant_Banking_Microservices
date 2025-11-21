FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn -B -DskipTests -pl platform-gateway -am package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/platform-gateway/target/platform-gateway-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
