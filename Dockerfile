FROM eclipse-temurin:23-jdk-alpine
WORKDIR /app
COPY target/BlackBattleship-1.0-SNAPSHOT.jar app.jar
COPY target/lib ./lib
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
