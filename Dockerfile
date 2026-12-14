FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn -B package -DskipTests

FROM eclipse-temurin:17-jre

RUN apt-get update \
    && apt-get install -y --no-install-recommends nodejs npm \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /workspace
COPY --from=build /build/target/mcp-client-server-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 8080 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
