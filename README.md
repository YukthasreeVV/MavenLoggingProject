# Maven Project with Dependencies and Logging

## Project Description
This project demonstrates how to create and manage a Java application using Apache Maven. It uses external dependencies, SLF4J for logging APIs, and Logback for logging implementation.

## Technologies Used
- Java 21
- Apache Maven 3.10.3
- SLF4J 2.0.17
- Logback 1.5.21

## Project Structure
- `pom.xml` – Defines project details and dependencies.
- `src/main/java/Main.java` – Contains the main Java application.
- `target/` – Contains compiled classes and the generated JAR file.

## Features
- Maven project configuration.
- External dependency management.
- Application logging using SLF4J and Logback.
- Student information display through log messages.
- Conditional logging based on student age.

## Commands to Run

Compile:
```bash
mvn clean compile
```

Execute:
```bash
mvn exec:java "-Dexec.mainClass=Main"
```

Package:
```bash
mvn clean package
```

## Result
Successfully created, compiled, executed, and packaged a Maven Java application with external dependencies and logging.