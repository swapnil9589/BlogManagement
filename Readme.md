# Blog Management API

A Spring Boot REST API for managing users and their blog posts. The project demonstrates a layered backend architecture with secured endpoints, MongoDB persistence, DTO-based request handling, validation, password hashing, and reusable service/repository layers.

This repository is intended to showcase backend development skills for Java/Spring Boot roles.

## Features

- User registration with validation
- Password hashing using BCrypt
- HTTP Basic authentication with Spring Security
- Create and fetch blog posts
- User-to-blog relationship stored through blog IDs
- MongoDB persistence with Spring Data MongoDB
- Redis configuration and helper service prepared for caching support
- Bucket4j rate-limiting filter included in the codebase
- Centralized exception handling structure
- DTO mapping with ModelMapper

## Tech Stack

- Java 17
- Spring Boot 3.5.14
- Spring Web
- Spring Security
- Spring Data MongoDB
- Spring Data Redis
- Maven
- Lombok
- ModelMapper
- Bucket4j

## Project Structure

```text
src/main/java/project
├── project.Application.java
├── Dtos
│   ├── BlogDto
│   │   └── BlogDto.java
│   └── UserDto
│       ├── NewUserDto.java
│       └── UserDto.java
├── entities
│   ├── BlogsEntity.java
│   └── UserEntity.java
├── layers
│   ├── controllers
│   │   ├── BlogsController.java
│   │   └── UserController.java
│   ├── repositories
│   │   ├── BlogsRepository.java
│   │   └── UserRepository.java
│   └── services
│       ├── BlogsService.java
│       ├── RedisServicImpl.java
│       └── UserService.java
└── utilitiesConfigrations
    ├── configration
    │   ├── ModelMapperClass.java
    │   ├── RateLimiting.java
    │   ├── RedisConfigClassManin.java
    │   └── SecurityConfig.java
    └── utils
        ├── ExceptionManager.java
        ├── ExceptionResponse.java
        └── RunTimeExceptionManager.java
```

## Configuration

The application reads database values from environment variables:

```properties
spring.data.mongodb.uri=${blogDB}
spring.redis.port=${blogdbredisdb}
server.port=5000
```

Required environment variables:

| Variable | Description |
| --- | --- |
| `blogDB` | MongoDB connection URI |
| `blogdbredisdb` | Redis port |

Example:

```bash
export blogDB="mongodb+srv://username:password@cluster.mongodb.net/blogdb"
export blogdbredisdb="6379"
```

If you run the application through `cmd.exe /c mvnw.cmd spring-boot:run`, set these values in the Windows environment because the process uses Windows Java and Windows environment variables.

## Run Locally

### Using Linux/macOS or WSL with Java installed inside WSL

```bash
./mvnw spring-boot:run
```

### Using Windows Java from WSL

If Java is configured in Windows but not inside WSL, run the Windows Maven wrapper:

```bash
cmd.exe /c mvnw.cmd spring-boot:run
```

The API will start at:

```text
http://localhost:5000
```

## API Endpoints

### Public Endpoint

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api-v1/users/signup` | Register a new user |

### Authenticated Endpoints

All endpoints below require HTTP Basic authentication.

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api-v1/users/username/{username}` | Get a user by username |
| `GET` | `/api-v1/users` | Get all users |
| `DELETE` | `/api-v1/users` | Delete all users |
| `GET` | `/api-v1/blogs/{username}` | Get all blogs for a user |
| `POST` | `/api-v1/blogs` | Create a blog post for a user |
| `GET` | `/api-v1/blogs?blogid={blogId}` | Get a blog by ID |

## Example Requests

### Register User

```bash
curl -X POST http://localhost:5000/api-v1/users/signup \
  -H "Content-Type: application/json" \
  -d '{
    "username": "Swapnil@123",
    "password": "Password@123",
    "email": "swapnil@example.com"
  }'
```

Username and password must be 8 to 20 characters and include uppercase, lowercase, number, and special character values.

### Create Blog

```bash
curl -X POST http://localhost:5000/api-v1/blogs \
  -u "Swapnil@123:Password@123" \
  -H "Content-Type: application/json" \
  -H "username: Swapnil@123" \
  -d '{
    "title": "My First Blog",
    "content": "This is my first blog post."
  }'
```

### Get Blogs By Username

```bash
curl -X GET http://localhost:5000/api-v1/blogs/Swapnil@123 \
  -u "Swapnil@123:Password@123"
```

### Get Blog By ID

```bash
curl -X GET "http://localhost:5000/api-v1/blogs?blogid=BLOG_ID_HERE" \
  -u "Swapnil@123:Password@123"
```

## Data Model

### User

```json
{
  "id": "string",
  "username": "string",
  "password": "BCrypt hashed string",
  "email": "string",
  "blogsId": ["blogId1", "blogId2"],
  "createdAt": "date",
  "updatedAt": "date"
}
```

### Blog

```json
{
  "id": "string",
  "title": "string",
  "content": "string"
}
```

## Security

- Signup is public.
- All other routes require HTTP Basic authentication.
- User passwords are encrypted with BCrypt before being saved.
- User authentication is loaded from MongoDB through a custom `UserDetailsService`.

## What This Project Demonstrates

- REST API design with Spring Boot
- Layered backend structure: controller, service, repository, entity, DTO
- Spring Security authentication flow
- MongoDB document persistence
- Validation using Jakarta Bean Validation
- Clean separation between request DTOs and database entities
- Environment-based application configuration

## Current Notes

- Redis configuration is present, but the current controllers do not yet use Redis-backed caching.
- The rate-limiting class is included, but confirm its package path before relying on it in production.
- The `DELETE /api-v1/users` endpoint deletes all users and should be restricted or removed before production use.

## Future Improvements

- Add JWT authentication for stateless API access
- Add pagination and search for blogs
- Add update/delete blog endpoints
- Add unit and integration tests
- Add Swagger/OpenAPI documentation
- Add Docker Compose for MongoDB and Redis local setup
