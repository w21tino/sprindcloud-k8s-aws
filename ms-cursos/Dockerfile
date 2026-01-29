#FROM eclipse-temurin:21-jdk-alpine

#WORKDIR /app

#COPY ./target/ms-usuarios-0.0.1-SNAPSHOT.jar .

#EXPOSE 8001

#ENTRYPOINT ["java", "-jar", "ms-cursos-0.0.1-SNAPSHOT.jar"]

# -------- Stage 1: build --------
ARG MS_NAME=ms-cursos

FROM eclipse-temurin:21-jdk-alpine AS builder
ARG MS_NAME

WORKDIR /app/$MS_NAME

# Dependencias mínimas para el Maven Wrapper
#RUN apk add --no-cache ca-certificates curl

# Copiar wrapper y pom primero para aprovechar cache
COPY ./$MS_NAME/.mvn ./.mvn
COPY ./$MS_NAME/mvnw .
COPY ./$MS_NAME/pom.xml .

# Si tuvieras .mvn, descomenta:
# COPY ms-usuarios/.mvn .mvn

#RUN chmod +x mvnw

# (Opcional) precache de dependencias
RUN ./mvnw -DskipTests dependency:go-offline
#RUN ./mvnw clean package -Dmaven.test.skip -Dmaven.main.skip -Dspring-boot.repackage.skip && rm -r ./target/
# Copiar código fuente
#COPY /src ./src
COPY ./$MS_NAME/src ./src
# Compilar jar
RUN ./mvnw -DskipTests clean package


# -------- Stage 2: runtime --------
FROM eclipse-temurin:21-jdk-alpine
ARG MS_NAME

WORKDIR /app

RUN mkdir ./logs
# Copiar el jar generado (no amarrado a versión)
#COPY --from=builder /app/ms-cursos/target/*.jar app.jar

ARG TARGET_FOLDER=/app/$MS_NAME/target
COPY --from=builder $TARGET_FOLDER/*.jar app.jar

ARG PORT_APP=8002
ENV PORT=$PORT_APP
EXPOSE $PORT

ENTRYPOINT ["java", "-jar", "app.jar"]
