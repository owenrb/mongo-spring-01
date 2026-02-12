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

3. **Generate Keyfile**
   ```bash
   # Generate a 756-byte keyfile
   openssl rand -base64 756 > keyfile
   # Set restrictive permissions (required by MongoDB)
   chmod 400 keyfile
   ```

4. **Run Docker Compose**
   ```bash
   docker-compose up -d
   ```


5. **Build the project**
   ```bash
   mvn clean install
   ```

6. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

7. **Run Swagger UI**

   http://localhost:8080/swagger-ui/index.html


