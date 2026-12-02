# bs-catalog-service

BookStore Catalog Service – a Spring Boot REST API for managing the book catalog.

[![Commit Stage](https://github.com/vb-book-shop/bs-catalog-service/actions/workflows/commit-stage.yml/badge.svg)](https://github.com/vb-book-shop/bs-catalog-service/actions/workflows/commit-stage.yml)

## 🛠 Tech Stack

- **Java 25**
- **Spring Boot 4.2.0**
- **Spring Web MVC**
- **Spring Data JDBC**
- **Spring Validation**
- **Flyway (database migrations)**
- **PostgreSQL (database)**
- **Maven**

## 🚀 Getting Started

### Prerequisites

- Java 25
- Maven
- PostgreSQL (running locally or accessible via network)

### Database Setup

1. Create a PostgreSQL database named `bookshop_catalog_db`.
2. Update the database connection details in `src/main/resources/application.properties` (or `application.yml`).

Example configuration:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bookshop_catalog_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```
