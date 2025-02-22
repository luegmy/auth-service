FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/security-1.0.0.jar app-security.jar
EXPOSE 8080
CMD ["java", "-Dspring.profiles.active=docker", "-jar", "app-security.jar"]
