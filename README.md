# webhook
Webhook delivery system built with Spring Boot and PostgreSQL. Fans out events to registered endpoints, signs them with HMAC-SHA256, and retries failures with exponential backoff.
