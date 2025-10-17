# Employee Management System

REST API for complete employee CRUD operations with PostgreSQL integration.

## 🚀 Features
- Full CRUD operations (Create, Read, Update, Delete employees)
- PostgreSQL database storage
- Email validation & duplicate checks
- Sends employee data to Banking System via RabbitMQ

## 🛠 Tech Stack
- Java 17, Spring Boot 3
- PostgreSQL, Hibernate/JPA
- RabbitMQ (message producer)
- Maven

## 📋 API Endpoints
- `POST /api/employees` - Create new employee
- `GET /api/employees` - Get all employees
- `GET /api/employees/{id}` - Get employee by ID
- `PUT /api/employees/{id}` - Update employee
- `DELETE /api/employees/{id}` - Delete employee

## 🏃‍♂️ Quick Start
```bash
# Start dependencies
docker-compose up -d

# Run application
mvn spring-boot:run