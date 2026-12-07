FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN sed -i '/<module>discovery-service<\/module>/d; /<module>config-service<\/module>/d; /<module>gateway-service<\/module>/d; /<module>beneficiary-service<\/module>/d; /<module>virement-service<\/module>/d' pom.xml
COPY common-api/pom.xml common-api/pom.xml
COPY common-api/src common-api/src
COPY chatbot-service/pom.xml chatbot-service/pom.xml
COPY chatbot-service/src chatbot-service/src
RUN mvn -pl common-api,chatbot-service install -DskipTests --no-transfer-progress

FROM eclipse-temurin:21-jre
COPY --from=build /app/chatbot-service/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
