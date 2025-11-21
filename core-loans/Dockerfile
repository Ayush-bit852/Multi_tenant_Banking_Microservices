FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn -B -DskipTests -pl core-loans -am package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/core-loans/target/core-loans-1.0.0.jar app.jar
EXPOSE 9205
ENTRYPOINT ["java", "-jar", "app.jar"]
