# Stage 1: Build the application
FROM maven:3.8.7 AS build
RUN addgroup --system appgroup && adduser --system --ingroup appgroup appuser
WORKDIR /app
RUN chown -R appuser:appgroup /app
COPY --chown=appuser:appgroup pom.xml .
USER appuser

ENV MAVEN_CONFIG=/home/appuser/.m2

# Download dependencies first, useful for caching
RUN mvn dependency:go-offline -B

# Copy the rest of the source code
COPY . .
RUN mvn clean package -DskipTests

# Stage 2: Runtime stage
FROM openjdk:17
RUN addgroup --system appgroup && adduser --system --ingroup appgroup appuser
WORKDIR /app
RUN chown -R appuser:appgroup /app
USER appuser
# Copy the executable JAR from the build stage
COPY --from=build /app/target/*.jar nkwadoma.jar
# Set environment variables
ENV SPRING_PROFILES_ACTIVE=${PROFILE}
ENV PORT=${PORT}

# Expose the port
EXPOSE ${PORT}
HEALTHCHECK  --interval=10s --timeout=5s --retries=5 --start-period=30s CMD wget --no-verbose --tries=1 --spider http://localhost:8080/actuator/health || exit 1
# Entry point to run the application
ENTRYPOINT ["java", "-jar", "-Dserver.port=${PORT}", "-Dspring.profiles.active=${PROFILE}", "nkwadoma.jar"]