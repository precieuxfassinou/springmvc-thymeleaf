# ---------- Étape 1 : build Maven ----------
FROM maven:3.9-eclipse-temurin-11 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q clean package -DskipTests

# ---------- Étape 2 : exécution Tomcat ----------
FROM tomcat:9.0-jre11-temurin
# Déploie le war comme application racine (context root = /)
RUN rm -rf /usr/local/tomcat/webapps/ROOT
COPY --from=build /app/target/springmvc-thymeleaf.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
