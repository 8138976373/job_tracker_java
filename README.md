# jobtracker_java — Spring Boot API

Java 21 / Spring Boot REST API for the JobTracker Flutter client. Registration requires a password of at least 6 characters (BCrypt inputs are also capped at 72 UTF-8 bytes). It provides registration/login, stateless JWT authentication, rotating refresh tokens, owner-scoped job application CRUD, filtering, pagination, summaries, PostgreSQL persistence, Flyway migrations, and readiness health probes.

## Authentication tokens

`POST /api/v1/auth/register` and `POST /api/v1/auth/login` return an access token and a refresh token. The access token lifetime is configured with `JWT_ACCESS_TOKEN_TTL` (default `PT8H`); the refresh token lifetime is configured with `JWT_REFRESH_TOKEN_TTL` (default `P30D`). Send the refresh token to `POST /api/v1/auth/refresh` to receive a new access token and a rotated refresh token. The previous refresh token is invalidated. `POST /api/v1/auth/logout` revokes the submitted refresh token. Refresh tokens are random opaque values; only their SHA-256 hashes are stored in the database.

## Spring profiles and configuration

Set `SPRING_PROFILES_ACTIVE` to `local`, `staging`, or `production`. Profile files are `src/main/resources/application-{profile}.yaml`; common settings stay in `application.yaml`. The local profile supplies localhost database and CORS defaults. Staging and production require explicit `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`, and `CORS_ALLOWED_ORIGINS`. `JWT_SECRET_BASE64` is required in every environment.

The parent project includes `.env.local.example`, `.env.staging.example`, and `.env.production.example`. Copy a template to the matching ignored `.env.*` file. Never commit actual env files or production secrets.

## Run the API locally

From the parent folder, start PostgreSQL. Then run the Java API with the `local` profile on your host:

```sh
cd ..
cp .env.local.example .env.local
docker compose --env-file .env.local -f deploy/compose.yaml up -d postgres
cd jobtracker_java
set -a && source ../.env.local && set +a
export DATABASE_URL=jdbc:postgresql://localhost:5432/job_tracker
mvn spring-boot:run
```

The API listens at `http://localhost:8081`; readiness is `http://localhost:8081/actuator/health/readiness`. Use `SPRING_PROFILES_ACTIVE=staging` or `production` only with the corresponding non-local environment variables. For the complete Docker stack, see the parent README.

## Package boundaries

```text
src/main/java/com/fieldnote/jobtracker/
├── domain/          # Framework-independent models and output ports
├── application/     # Use-case services and business errors
├── web/             # REST controllers, validation DTOs, error mapping
├── infrastructure/  # JPA persistence and JWT/password adapters
└── configuration/   # Spring wiring, security, CORS
```

The application and domain layers define the rules and persistence/token/password ports. Infrastructure adapters implement those ports. Web controllers translate HTTP requests to application calls. Flyway owns schema changes; Hibernate validates the schema at startup.

See the parent `docs/API.md` for endpoint details and `docs/ARCHITECTURE.md` for the client/server dependency flow.
# job_tracker_java
