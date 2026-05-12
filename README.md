# Sweater - Spring Boot Application

Spring Boot learning project - a web application built with Spring Boot framework.

## Technologies Used

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Web MVC**
- **Spring Security 6** (Jakarta EE compatibility)
- **Spring Data JPA**
- **Apache Freemarker** (template engine)
- **PostgreSQL** (database)
- **Maven** (build tool)

## Project Structure

```
src/main/java/com/example/sweater/
├── Application.java          # Main application entry point
├── config/                   # Configuration classes
│   ├── MvcConfig.java       # MVC configuration
│   └── WebSecurityConfig.java # Security configuration
├── controller/               # REST controllers
│   ├── MainController.java
│   ├── RegistrationController.java
│   └── UserController.java
├── domain/                   # Entity classes
│   ├── Message.java
│   ├── Role.java
│   └── User.java
├── repos/                    # Repository interfaces
│   ├── MessageRepo.java
│   └── UserRepo.java
└── service/                  # Business logic layer
    └── UserService.java
```

## Features

- User registration and authentication
- Role-based access control (Spring Security)
- Message management system
- Web interface with Freemarker templates

## Prerequisites

- JDK 17 or higher
- Maven 3.9.x or higher
- PostgreSQL database

## Configuration

Before running the application, configure your PostgreSQL database connection in `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

## Building and Running

### Build the project
```bash
mvn clean package
```

### Run the application
```bash
mvn spring-boot:run
```

Or run the compiled JAR:
```bash
java -jar target/sweater-1.0-SNAPSHOT.jar
```

## Access the Application

Once the application starts, open your browser and navigate to:
```
http://localhost:8080
```

## Development

This project uses Spring Boot DevTools for hot reloading during development.

## License

This is a learning project for studying Spring Boot framework.