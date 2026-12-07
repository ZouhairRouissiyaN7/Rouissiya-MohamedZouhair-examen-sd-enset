FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN sed -i '/<module>discovery-service<\/module>/d; /<module>gateway-service<\/module>/d; /<module>beneficiary-service<\/module>/d; /<module>virement-service<\/module>/d; /<module>chatbot-service<\/module>/d' pom.xml
COPY common-api/pom.xml common-api/pom.xml
COPY common-api/src common-api/src
COPY config-service/pom.xml config-service/pom.xml
COPY config-service/src config-service/src
RUN mvn -pl common-api,config-service install -DskipTests --no-transfer-progress

FROM eclipse-temurin:21-jre
COPY --from=build /app/config-service/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
