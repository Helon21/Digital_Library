FROM eclipse-temurin:21
WORKDIR /ms-user
COPY target/*.jar ms-user.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "ms-user.jar"]