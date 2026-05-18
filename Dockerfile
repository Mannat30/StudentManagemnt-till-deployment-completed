FROM gradle:8.14-jdk17 AS builder

WORKDIR /app

COPY . .

RUN gradle build -x test

FROM eclipse-temurin:17

COPY --from=builder /app/build/libs/*.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]