
FROM gradle:8.10.1-jdk22 AS builder
WORKDIR /app
COPY . /app
RUN gradle clean build -x test

FROM eclipse-temurin:22-jre-jammy
WORKDIR /opt/app
COPY --from=builder /app/build/libs/*.jar app.jar
EXPOSE 8080
ENV JAVA_OPTS=""
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
