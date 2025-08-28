# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Spring Boot application for pharmaceutical verification ("farmacia.verificacion-cruzada"). The application provides medication verification services with barcode generation and QR code functionality.

## Development Commands

### Build and Run
- `mvn spring-boot:run` - Run the application in development mode (runs on port 5000)
- `mvn clean compile` - Clean and compile the project
- `mvn package` - Build the JAR file
- `mvn test` - Run all tests

### Maven Wrapper
Use `./mvnw` (Unix) or `mvnw.cmd` (Windows) instead of `mvn` if Maven is not globally installed.

## Architecture

### Core Structure
- **Domain Layer**: `src/main/java/com/husj/farmacia/verificacion_cruzada/data/`
  - `Med.java` - Main medication entity
  - `MedConsult.java` - Consultation data structure

- **Infrastructure Layer**: `src/main/java/com/husj/farmacia/verificacion_cruzada/infraestructure/`
  - `entities/` - JPA entities with composite keys
  - `repositories/` - Data access layer
  - `services/` - Business logic implementation
  - `input/Meds/` - REST controllers and DTOs

### Database Configuration
- **Dual Database Setup**: Uses two data sources configured in `DinamicaDataSource.java`
  - Primary: SQL Server (DGEMPRES50 database)
  - Secondary: MySQL (codigos_apps database)
- **Port**: Application runs on port 5000
- Connection details in `application.properties`

### Key Technologies
- Spring Boot 3.3.5 with Java 17
- Spring Data JPA for database operations
- MapStruct for object mapping (version 1.5.5.Final)
- ZXing library for barcode/QR code generation
- Lombok for boilerplate code reduction
- SQL Server and MySQL drivers

### API Endpoints
Base path: `/api/meds`
- `GET /` - List medications by pattern
- `GET /consult` - Get specific medication by ID, code, and batch
- `POST /generateCodes` - Generate barcodes for medication list

### CORS Configuration
- Development: Allows localhost:5173 (frontend)
- Configured in both `Application.java` and `CorsConfig.java`