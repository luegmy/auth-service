FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/auth-service.jar app-security.jar
EXPOSE 9000
CMD ["java", "-jar", "app-security.jar"]
