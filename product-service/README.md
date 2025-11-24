# Product Service

A Spring Boot microservice for managing products.

## Prerequisites

- Java 17+
- Docker and Docker Compose
- PostgreSQL


## API Endpoints

- `GET /api/products` - Get all products with pagination and filtering
- `GET /api/products/{id}` - Get a specific product
- `POST /api/products` - Create a new product
- `PATCH /api/products/{id}` - Update a product
- `DELETE /api/products/{id}` - Delete a product

## Health Checks

- `GET /actuator/health` - Health status
- `GET /actuator/info` - Application info
- `GET /actuator/metrics` - Application metrics

## Database

The service uses PostgreSQL with Flyway for database migrations.