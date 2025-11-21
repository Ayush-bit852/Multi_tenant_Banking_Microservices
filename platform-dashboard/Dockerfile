FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn -B -DskipTests -pl platform-dashboard -am package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/platform-dashboard/target/platform-dashboard-1.0.0.jar app.jar
EXPOSE 9300
ENTRYPOINT ["java", "-jar", "app.jar"]
