# 1️⃣ Build stage
FROM gradle:8.14.3-jdk24 AS build
WORKDIR /app
COPY . .
RUN gradle bootJar --no-daemon

# 2️⃣ Run stage
FROM eclipse-temurin:24-jdk
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
