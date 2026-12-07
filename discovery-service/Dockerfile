FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN sed -i '/<module>config-service<\/module>/d; /<module>gateway-service<\/module>/d; /<module>beneficiary-service<\/module>/d; /<module>virement-service<\/module>/d; /<module>chatbot-service<\/module>/d' pom.xml
COPY common-api/pom.xml common-api/pom.xml
COPY common-api/src common-api/src
COPY discovery-service/pom.xml discovery-service/pom.xml
COPY discovery-service/src discovery-service/src
RUN mvn -pl common-api,discovery-service install -DskipTests --no-transfer-progress

FROM eclipse-temurin:21-jre
COPY --from=build /app/discovery-service/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
