# Product Service Backend

Spring Boot backend application for product management with user authentication.

## Technology Stack

- Java 21
- Maven
- Spring Boot 3.2.0
- PostgreSQL
- JDBC (Non-ORM)
- JWT for authentication

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- PostgreSQL 12+

## Setup

1. **Create PostgreSQL Database**

```sql
CREATE DATABASE productdb;
```

2. **Update Database Configuration**

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/productdb
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. **Initialize Database Schema**

Run the SQL script `src/main/resources/schema.sql` in your PostgreSQL database:
```bash
psql -U postgres -d productdb -f src/main/resources/V1__schema.sql
```

Or manually execute the SQL statements from the schema.sql file.

4. **Build and Run**

```bash
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Default Credentials

- Username: `admin`
- Password: `admin123`

## API Endpoints

### Authentication

- `POST /api/auth/login`
  - Request body: `{ "username": "admin", "password": "admin123" }`
  - Response: `{ "token": "...", "username": "admin", "userId": 1 }`

### Products

- `POST /api/products`
  - Headers: `Authorization: Bearer <token>`
  - Request body: 
    ```json
    {
      "name": "Product Name",
      "description": "Product Description",
      "price": 99.99,
      "category": "Electronics"
    }
    ```

- `GET /api/products/search?q=searchTerm`
  - Headers: `Authorization: Bearer <token>` (optional)
  - Query parameter `q` is optional - if omitted, returns all products

## Project Structure

```
backend/
├── src/main/java/com/mobilede/products/
│   ├── config/          # Security and configuration
│   ├── controller/      # REST controllers
│   ├── dao/            # Data Access Objects (JDBC)
│   ├── dto/            # Data Transfer Objects
│   ├── model/          # Domain models
│   ├── service/        # Business logic
│   └── util/           # Utilities (JWT)
└── src/main/resources/
    ├── application.properties
    └── schema.sql
```

