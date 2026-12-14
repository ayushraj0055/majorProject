FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /workspace
COPY backend/pom.xml ./pom.xml
COPY backend/src ./src
RUN mvn -B clean package

FROM eclipse-temurin:21-jre

WORKDIR /app
ENV PORT=10000
EXPOSE 10000
COPY --from=build /workspace/target/instaaid-backend-0.0.1-SNAPSHOT.jar ./app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
