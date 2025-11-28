# Product Service Backend

Spring Boot backend application for product management with user authentication.

## Technology Stack

- Java 21
- Maven
- Spring Boot 3.2.0
- MongoDB
- Spring Data MongoDB (ODM)
- JWT for authentication

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- MongoDB 7.0+ (or use Docker)

## Setup

1. **Start MongoDB**

Using Docker Compose:
```bash
docker-compose up -d database
```

Or install MongoDB locally and start the service.

2. **Update Database Configuration**

Edit `database.env`:
```properties
MONGODB_HOSTNAME=localhost
MONGODB_PORT=27017
MONGODB_DATABASE=service
MONGODB_USER=admin
MONGODB_PASSWORD=your_password
MONGODB_URI=mongodb://admin:your_password@localhost:27017/service?authSource=admin
```

The database will be automatically created on first connection.

4. **Build and Run**

```bash
mvn clean install
mvn spring-boot:run
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

The application will start on `http://localhost:8080`

## Default Credentials

- Username: `admin`
- Password: `admin123`

## API Endpoints

### Authentication

- `POST /api/auth/login`
  - Request body: `{ "username": "admin", "password": "admin123" }`
  - Response: `{ "token": "...", "username": "admin", "userId": "..." }`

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
├── src/main/java/com/constreturn/manager/
│   ├── application/     # Business logic services
│   ├── domain/          # Domain models and repositories
│   │   ├── auth/       # User authentication domain
│   │   └── product/    # Product domain
│   ├── infrastructure/ # Infrastructure configuration
│   │   └── config/      # Security, JWT, MongoDB config
│   └── port/           # Ports (REST controllers)
└── src/main/resources/
    └── application-dev.properties
```

