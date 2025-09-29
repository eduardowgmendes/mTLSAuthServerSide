FROM maven:3.9.6 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM openjdk:21
WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080


ENV TRUSTSTORE_PASSWORD=secret \
    KEYSTORE_PASSWORD=secret

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]