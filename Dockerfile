# Etapa de build: compila el proyecto con Maven
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /workspace

# Copia solo pom primero para aprovechar cache de dependencias
COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B -DskipTests package \
    && cp target/*.jar app.jar

FROM eclipse-temurin:17-jre AS runtime
ARG JAVA_OPTS=""
EXPOSE 8080
WORKDIR /app


COPY --from=builder /workspace/app.jar ./app.jar

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]
