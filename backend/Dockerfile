# Étape 1 : choisir une image Java (JDK 17)
FROM eclipse-temurin:17-jdk-alpine

# Étape 2 : définir le répertoire de travail dans le conteneur
WORKDIR /app

# Étape 3 : copier le fichier jar généré par Maven
COPY target/demo-0.0.1-SNAPSHOT.jar app.jar

# Étape 4 : exposer le port sur lequel ton Spring Boot écoute
EXPOSE 8081

# Étape 5 : démarrer l’application Spring Boot
ENTRYPOINT ["java","-jar","/app/app.jar"]
