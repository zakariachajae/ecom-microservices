# Étape 1 : Image de base
FROM eclipse-temurin:17-jdk-alpine

# Étape 2 : Répertoire de travail
WORKDIR /app

# Étape 3 : Copier le fichier JAR (Généré par mvn clean package)
COPY target/*.jar app.jar

# Étape 4 : Lancement
ENTRYPOINT ["java", "-jar", "app.jar"]