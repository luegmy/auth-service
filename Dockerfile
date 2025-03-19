FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/security-1.1.0.jar app-auth.jar
EXPOSE 9000
CMD ["java", "-Dserver.port=9000", "-Dspring.profiles.active=docker", "-jar", "app-auth.jar"]
