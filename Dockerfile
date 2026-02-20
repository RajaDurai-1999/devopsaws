FROM eclipse-temurin:17
COPY target/devopsaws.jar awsdevops.jar
CMD ["java","-jar","devops.jar"]