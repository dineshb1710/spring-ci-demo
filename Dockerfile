FROM eclipse-temurin:27-jre

WORKDIR /app

COPY /target/*.jar /app/app.jar

EXPOSE 1919

ENTRYPOINT ["java", "-jar", "app.jar"]