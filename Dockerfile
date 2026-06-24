FROM openjdk:17
WORKDIR /app
COPY target/employee-management-1.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
