FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/curesync-auth-service-1.0.0.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
