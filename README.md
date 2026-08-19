# Spring Boot : Todo List

This project is a demo application (**Todo-List API**) build to illustrate the good practice to build a hexagonal
architecture with Spring Boot 4 and Java 26+

---

## Learning objectives

- **String responsibility separation**: business core isolated (domain) from other frameworks
- **Spring Boot 4 + Java 26+**: Usage of the new features of the ecosystem
- **RESTful API**: HTTP norm implementation (`GET`, `POST`, `PATCH`, `DELETE`)
- **Dockerization**: Docker packging and composing between multiple containers

---

## Quick launch

### Requirement

- Docker and Docker Compose
- (Optional) Java 26+ and Maven 3.9+ (if you want to run the project without Docker)

#### Complete launch with Docker Compose (Recommended)

Launch the application with a PostgreSQL database

```bash
docker-compose up --build
```

The API will run and be accessible at `http://localhost:8080`

#### Local launch (for development)

Launch PostgreSQL

```bash
docker run -d --name todo-postgres \
  -e POSTGRES_DB=todo \
  -e POSTGRES_USER=user \
  -e POSTGRES_PASSWORD=pass \
  -p 5432:5432 postgres:latest
```

Compile and execute application :

```bash
mvn clean package -DskipTests
java -jar infra/target/infra-1.0-SNAPSHOT.jar
```

## API Endpoints

|  Method  |           Endpoint            | Description                                | HTTP Satus code |
|:--------:|:-----------------------------:|:-------------------------------------------|:----------------|
|  `POST`  |        `/api/v1/tasks`        | Create a new task                          | `201 Created`   |
|   `GET`  |        `/api/v1/tasks`        | List the tasks (filtered with ?status=...) | `200 OK`        |     
|  `PATCH` | `/api/v1/tasks/{id}/complete` | Mark a task completed                      | `200 OK` |
| `DELETE` |     `/api/v1/tasks/{id}`      | Remove a task                              | `204 No Content` |
|  `POST`  |       `/api/v1/project`       | Create a new project                       | `201 Created`   |
|   `GET`  |       `/api/v1/project`       | List the projects                          | `200 OK`        |  
|   `GET`  |    `/api/v1/project/{id}`     | Get the project identified by the `id`     | `200 OK`        | 
| `DELETE` |     `/api/v1/tasks/{id}`      | Remove a project                           | `204 No Content` | 

## Error Handling

Errors are centralized inside `GlobalExceptionHandler` with a `@RestControllerAdvice` annotation and return in the
standard format RFC 7807 (`ProblemDetail`)

- `404 Not Found`: When the resource id doesn't exist during the research
- `400 Bad Request` When the business rules are violated (example : mark a task "completed" an already completed task)