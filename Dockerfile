FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY my-app_deploy.jar app.jar

COPY build_logs.txt build_logs.txt

CMD ["java", "-jar", "app.jar"]
