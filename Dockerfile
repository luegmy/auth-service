FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/customer-service-1.0.0.jar app-customer.jar
EXPOSE 8082
CMD ["java", "-Dserver.port=8081", "-Dspring.profiles.active=docker", "-jar", "app-auth.jar"]
