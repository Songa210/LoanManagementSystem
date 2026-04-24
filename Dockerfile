FROM eclipse-temurin:21
WORKDIR /app
COPY LoanManagementSystem.jar app.jar
CMD ["java", "-jar", "app.jar"]