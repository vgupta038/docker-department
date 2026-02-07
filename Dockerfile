FROM amazoncorretto:8-alpine-jdk
WORKDIR /app
COPY target/*.jar department.jar
ENTRYPOINT ["java", "-jar", "department.jar"]