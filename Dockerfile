
# Stage 1: Build application
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Stage 2: Run application
FROM eclipse-temurin:17-jre-noble

WORKDIR /app

COPY --chown=10001:10001 --from=build /app/target/banking-payment-system-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8090

USER 10001:10001

ENTRYPOINT ["java", "-jar", "app.jar"]
