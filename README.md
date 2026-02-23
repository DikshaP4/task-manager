
# Production Task Manager

## Run Backend
cd backend
mvn spring-boot:run

Swagger
http://localhost:8080/swagger

## Run Frontend
cd frontend/src
(use Vite or CRA)

## DB
CREATE DATABASE taskdb;

## Features
- layered architecture
- DTO validation
- exception handler
- pagination
- filtering
- swagger docs
- unit test
- react SPA

## Architecture
Controller → Service → Repository

## Security
validation + DTO boundary + JPA prepared statements

## Scaling
stateless + pageable queries + db index ready
