FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mkdir -p src/main/java/com/example/analyzer src/main/resources/static && \
    mv *.java src/main/java/com/example/analyzer/ && \
    mv index.html src/main/resources/static/ || true && \
    mv script.js src/main/resources/static/ || true && \
    mv style.css src/main/resources/static/ || true && \
    ls -R src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 10000
CMD ["java", "-jar", "app.jar"]
