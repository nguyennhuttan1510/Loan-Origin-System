# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Infrastructure (required before running the app)
docker-compose up -d           # Start MySQL, Zookeeper, Kafka, Kafka UI

# Development
./mvnw spring-boot:run         # Run application (uses application-local.properties)
./mvnw clean package           # Build JAR
./mvnw test                    # Run tests
./mvnw test -Dtest=ClassName   # Run a single test class
```

Environment variables for the app and docker-compose are read from `.env`. Local dev overrides live in `application-local.properties`.

## Architecture

**Spring Boot 4 / Java 17** loan origination platform with an **event-driven underwriting pipeline** backed by Apache Kafka.

### Package layout

```
com.example.Loan/
├── authentication/     # Auth (login, register, JWT, roles/permissions)
├── loan/               # Core domain
│   ├── controller/     # REST endpoints for applications and loans
│   ├── service/        # ApplicationService (CRUD), LoanConsumer (Kafka), LoanService
│   ├── model/          # Application, Loan JPA entities
│   ├── repository/     # Spring Data JPA repos
│   ├── dto/            # Request/Response DTOs
│   ├── mapper/         # MapStruct entity↔DTO converters
│   └── event/          # 15+ Kafka event/command classes
├── product/            # LoanProduct definitions
├── user/               # Staff/customer user management
├── category/           # Product categories
├── security/           # JwtAuthenticationFilter, JwtProvider, LoanPermissionEvaluator
├── config/             # SecurityConfig, KafkaConfig
├── core/exception/     # GlobalExceptionHandler, ErrorCode enums
├── services/message/   # LoanEventPublisher
└── utils/              # ApiResponse wrapper, DateTime helpers
```

### Loan application state machine

The entire underwriting workflow is asynchronous, orchestrated by `LoanConsumer` (Kafka listener) and `LoanEventPublisher`:

```
DRAFT → SUBMITTED → PENDING_DOCUMENTS | UNDER_REVIEW
  → CREDIT_CHECK (auto-score) → RISK_ASSESSMENT (risk score PD/LGD/EAD)
  → CREDIT_CHECK (recommendation) → DECISION
  → APPROVED | CONDITIONALLY_APPROVED | MANUAL_REVIEW | REJECTED
  → CONVERTED_TO_LOAN (disbursement begins)
```

Kafka topics consumed by `LoanConsumer`:
- `LOAN_APPLICATION_SUBMITTED`, `LOAN_APPLICATION_UPLOADED_DOC`
- `LOAN_UND_CREDIT_CHECKED`, `LOAN_UND_RISK`, `LOAN_UND_RECOMMEND`
- `LOAN_DECISION`, `LOAN_DECISION_APPROVED`, `LOAN_DECISION_REJECTED`

### Security

- Stateless JWT authentication via `JwtAuthenticationFilter` + `JwtProvider` (nimbus-jose-jwt).
- Method-level authorization with `@PreAuthorize` and a custom `LoanPermissionEvaluator` (`hasPermission(id, 'LOAN', 'view')`).
- CORS restricted to `http://localhost:3000` (React frontend).
- Roles: `SUPER_ADMIN`, `ADMIN`, `SALES_STAFF`, `SALES_MANAGER`, `CREDIT_MANAGER`, `RISK_MANAGER`, etc.

### Data mapping

Use MapStruct mappers (in `loan/mapper/`, `user/`, etc.) to convert between entities and DTOs. Never hand-write field-by-field copies.

### Response format

All endpoints return `ApiResponse<T>` from `utils/`. Use it consistently for both success and error responses.

### Infrastructure

| Service | Port |
|---------|------|
| MySQL 8.0 | 3306 |
| Kafka | 29092 |
| Zookeeper | 2181 |
| Kafka UI | 8081 |
| App | 8080 (default) |
