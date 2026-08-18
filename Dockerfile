# Stage 1 Compilation and Build with maven
FROM maven:3.9-eclipse-temurin-26 AS builder
WORKDIR /app

COPY pom.xml .
COPY domain/pom.xml domain/
COPY domain/src domain/src
COPY infra/pom.xml infra/
COPY infra/src infra/src

RUN mvn clean package -DskipTests

# Stage 2
FROM eclipse-temurin:26
WORKDIR /app

COPY --from=builder /app/infra/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]