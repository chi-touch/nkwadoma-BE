ARG JDK_IMAGE
FROM ${JDK_IMAGE}
WORKDIR /app

COPY ./nkwadoma.jar ./nkwadoma.jar 

# Set environment variables
ENV SPRING_PROFILES_ACTIVE=${PROFILE}
ENV PORT=${PORT}

# Expose the port
EXPOSE ${PORT}

# Entry point to run the application
ENTRYPOINT ["java", "-jar", "-Dserver.port=${PORT}", "-Dspring.profiles.active=${PROFILE}", "nkwadoma.jar"]