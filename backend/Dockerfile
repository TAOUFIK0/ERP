# Backend Dockerfile
FROM openjdk:17-jdk-slim

WORKDIR /app

# Copier le fichier Maven
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
COPY mvnw.cmd .

# Donner les permissions d'exécution
RUN chmod +x mvnw

# Télécharger les dépendances
RUN ./mvnw dependency:go-offline -B

# Copier le code source
COPY src src

# Compiler l'application
RUN ./mvnw clean package -DskipTests -B

# Exposer le port
EXPOSE 8080

# Lancer l'application
CMD ["java", "-jar", "target/erp-backend-1.0.0.jar"]
