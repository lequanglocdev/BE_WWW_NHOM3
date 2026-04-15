FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/*.jar app.jar
RUN mkdir -p uploads
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]