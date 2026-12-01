# JobTracker API

A secure REST API for tracking job applications, built with Java and Spring Boot.

## Built with

**Java 21** · **Spring Boot** · **Spring Security** · **Spring Data JPA** · **PostgreSQL** · **Flyway**

## Highlights

- Layered architecture with controllers, service interfaces and implementations, repositories, entities, and models
- REST API design with request validation, pagination, filtering, and centralized error handling
- Stateless JWT authentication with BCrypt password hashing
- Rotating, revocable refresh tokens with hashed token storage
- Owner-scoped CRUD and optimistic locking for job applications
- Versioned database schema managed with Flyway

## Structure

```text
com.bala.jobtracker
├── controller       # HTTP endpoints and DTOs
├── service          # Service contracts
├── service_impl     # Business logic
├── repository/      # Persistence, grouped by feature
│   ├── auth/
│   ├── jobapplication/
│   └── profile/
├── security          # Password and token contracts
├── entities         # JPA entities
├── model/           # Models grouped by feature
│   ├── auth/
│   ├── jobapplication/
│   └── profile/
├── configuration    # Spring and security configuration
└── infrastructure   # JWT and password implementations
```

## Run locally

Requires Java 21, Maven, and PostgreSQL. Start PostgreSQL using the parent project’s local setup, then run:

```sh
mvn spring-boot:run
```

The API listens on `http://localhost:8081`. Set the `local` Spring profile and required environment variables as described in the parent project’s `.env.local.example`.

## API

Base path: `/api/v1` · Readiness: `/actuator/health/readiness`

See the parent project’s [`docs/API.md`](../docs/API.md) for endpoint details.
