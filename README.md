# Webhook Delivery System

A reliable webhook delivery engine built with **Spring Boot** and **PostgreSQL**. When an event occurs in an application, the system delivers it to every registered client URL, signs each request so the client can verify its authenticity, and automatically retries failed deliveries so events are not lost when a client's server is down.

Webhook senders like this power payment, order and repository notifications at companies such as Stripe, Razorpay and GitHub. This project implements the sender side of that system.

## Architecture

![Architecture](docs/architecture.png)

**Publish path (API request):** an event is saved and fanned out into one delivery record per active endpoint, then the API responds immediately. No HTTP calls to clients happen inside the request, so the API stays fast.

**Delivery path (background):** a worker polls the database every 5 seconds, signs the payload with HMAC-SHA256, POSTs it to the client, and records the result of every attempt. Failures are retried with exponential backoff.

## Key features

- **At-least-once delivery:** events are persisted before delivery, so a client outage does not lose them
- **Fan-out:** one event produces an independent delivery for each active endpoint
- **HMAC-SHA256 signing:** clients can verify that a request is authentic and unmodified
- **Retry with exponential backoff:** failed deliveries are retried until they succeed or reach the maximum attempts
- **Full audit trail:** every attempt stores response code, error message and duration
- **Database-backed queue:** PostgreSQL acts as the queue, so no extra broker is required at this scale

## Tech stack

| Area | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3, Spring Web, Spring Data JPA |
| Database | PostgreSQL |
| Migrations | Flyway |
| Validation | Jakarta Bean Validation |
| Mapping | ModelMapper, Lombok |
| Build | Maven |

## Data model

![ER diagram](docs/er-diagram.png)

One `Event` fans out into many `Delivery` records (one per endpoint), and each `Delivery` has many `DeliveryAttempt` records (one per retry).

## API

| Method | URL | Description |
|---|---|---|
| POST | `/endpoints` | Register a client URL. Returns the signing secret once |
| GET | `/endpoints` | List endpoints (secret not included) |
| GET | `/endpoints/{id}` | Get one endpoint. `404` if not found |
| PATCH | `/endpoints/{id}/disable` | Stop sending events to an endpoint |
| POST | `/events` | Publish an event and fan it out to all active endpoints |

**Example**

```bash
curl -X POST http://localhost:8080/endpoints \
  -H "Content-Type: application/json" \
  -d '{"url": "https://shop.example.com/hooks"}'
```

```json
{
  "id": 1,
  "url": "https://shop.example.com/hooks",
  "secret": "whsec_9f86d081884c7d65...",
  "status": "ACTIVE",
  "createdAt": "2026-11-30T10:00:00Z"
}
```

Errors use a consistent format:

```json
{ "status": 404, "message": "Endpoint not found: 999", "timestamp": "2026-11-30T10:00:00Z" }
```

## Design decisions

| Decision | Reason |
|---|---|
| Layered structure (Controller → Service → Repository) | Each class has one responsibility, which keeps the code easy to test and extend |
| DTOs instead of returning entities | The secret never leaks through list or read APIs |
| Secret generated with `SecureRandom`, shown only once | Prevents predictable secrets and limits exposure |
| Endpoints are disabled, not deleted | Delivery history references endpoints and must remain intact |
| Flyway migrations with Hibernate `validate` | The schema is version-controlled and entity/table mismatches fail at startup |
| Database as the queue | Simple and reliable at this scale. Worker concurrency is handled with `FOR UPDATE SKIP LOCKED` (planned) |
| Global exception handler | Consistent `400` and `404` responses across all APIs |

## Project status

- [x] Project setup, PostgreSQL, Flyway migrations
- [x] Endpoint management API with validation and error handling
- [x] Event publish and fan-out
- [ ] HMAC signing and HTTP client
- [ ] Background worker with retry and backoff
- [ ] Hardening: concurrency safety, SSRF protection, delivery history API, tests

## Run locally

**Prerequisites:** JDK 17+, PostgreSQL

1. Create a database named `webhookdb`
2. Set the database password
   ```bash
   # Windows
   setx DB_PASSWORD "#Dhruv@027$"

   # Mac / Linux
   export DB_PASSWORD="#Dhruv@027$"
   ```
3. Start the app
   ```bash
   ./mvnw spring-boot:run
   ```

Flyway creates all tables on the first run. The API is available at `http://localhost:8080`.

## Author

**Dhruv**: [GitHub](https://github.com/dhruvyadav27) · [LinkedIn](https://linkedin.com/in/your-profile)
