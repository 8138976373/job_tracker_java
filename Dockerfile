# Build dependencies in a cached layer, then copy only the executable artifact.
FROM maven:3.9.12-eclipse-temurin-21-alpine AS build
WORKDIR /workspace
COPY pom.xml .
RUN mvn -B -ntp dependency:go-offline
COPY src ./src
RUN mvn -B -ntp -DskipTests package

FROM eclipse-temurin:21-jre-alpine AS runtime
RUN addgroup -S app && adduser -S -G app app && apk add --no-cache curl
WORKDIR /app
COPY --from=build --chown=app:app /workspace/target/job-tracker-api-1.0.0.jar app.jar
USER app
EXPOSE 8081
HEALTHCHECK --interval=20s --timeout=3s --start-period=30s --retries=3 CMD curl --fail --silent http://localhost:8081/actuator/health/readiness || exit 1
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-XX:+UseContainerSupport", "-jar", "/app/app.jar"]
