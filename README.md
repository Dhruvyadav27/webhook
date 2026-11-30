# webhook
Webhook delivery system built with Spring Boot and PostgreSQL. Fans out events to registered endpoints, signs them with HMAC-SHA256, and retries failures with exponential backoff.

# Webhook Delivery System

A reliable webhook delivery engine built with Spring Boot and PostgreSQL. When an event happens, it sends it to every registered client URL, signs the request so the client can verify it, and retries automatically if the client's server is down.

## How it works

1. **Publish:** an event comes in through the API and is saved with one delivery record per active endpoint
2. **Deliver:** a background worker picks up pending deliveries, signs the payload with HMAC-SHA256 and POSTs it to the client
3. **Retry:** failed deliveries are retried with exponential backoff until they succeed or hit the max attempts
4. **Track:** every attempt is logged (status code, error, duration)

## Key features

- At-least-once delivery, so events are not lost when a client is down
- HMAC-SHA256 request signing
- Retry with exponential backoff
- Full delivery and attempt history
- Database-backed queue (no extra broker needed)

## Tech stack

Java 17, Spring Boot 3, Spring Data JPA, PostgreSQL, Flyway, Maven

## Status

- [x] Project setup
- [ ] Endpoint management
- [ ] Event publish + fan-out
- [ ] Signing + HTTP delivery
- [ ] Background worker + retry
- [ ] Concurrency safety, SSRF protection, tests

## Run locally

Create a PostgreSQL database named `webhookdb`, set `DB_PASSWORD` as an environment variable, then run `./mvnw spring-boot:run`.

# Webhook Delivery System

A reliable webhook delivery engine built with Spring Boot and PostgreSQL. When an event happens, it sends it to every registered client URL, signs the request so the client can verify it, and retries automatically if the client's server is down.

## How it works

1. **Publish:** an event comes in through the API and is saved with one delivery record per active endpoint
2. **Deliver:** a background worker picks up pending deliveries, signs the payload with HMAC-SHA256 and POSTs it to the client
3. **Retry:** failed deliveries are retried with exponential backoff until they succeed or hit the max attempts
4. **Track:** every attempt is logged (status code, error, duration)

## Key features

- At-least-once delivery, so events are not lost when a client is down
- HMAC-SHA256 request signing
- Retry with exponential backoff
- Full delivery and attempt history
- Database-backed queue (no extra broker needed)

## Tech stack

Java 17, Spring Boot 3, Spring Data JPA, PostgreSQL, Flyway, Maven

## API (so far)

| Method | URL | Description |
|---|---|---|
| POST | `/endpoints` | Register a client URL, returns a secret (shown once) |
| GET | `/endpoints` | List endpoints |
| GET | `/endpoints/{id}` | Get one endpoint |
| PATCH | `/endpoints/{id}/disable` | Stop sending events to an endpoint |

## Status

- [x] Project setup
- [x] Endpoint management
- [ ] Event publish + fan-out
- [ ] Signing + HTTP delivery
- [ ] Background worker + retry
- [ ] Concurrency safety, SSRF protection, tests

## Run locally

Create a PostgreSQL database named `webhookdb`, set `DB_PASSWORD` as an environment variable, then run `./mvnw spring-boot:run`.
