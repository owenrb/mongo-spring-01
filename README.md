# Mongo Spring 02 - Replica Set

This is a Spring Boot application that integrates with MongoDB.

## Prerequisites

- Java 17 or later
- Maven
- MongoDB (running locally or accessible via connection string)

## Getting Started

1. **Clone the repository**

2. **Configuration**
   Ensure your MongoDB instance is running. Configure the connection settings in `src/main/resources/application.properties` or `application.yml` if necessary.

3. **Run Docker Compose**
   ```bash
   docker-compose up -d
   ```


4. **Build the project**
   ```bash
   mvn clean install
   ```

5. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

6. **Run Swagger UI**

   http://localhost:8080/swagger-ui/index.html


