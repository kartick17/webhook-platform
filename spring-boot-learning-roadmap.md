# Spring Boot learning handoff

## My background and goal

I have around 3 years of backend experience with Node.js, Express and TypeScript. I know Java basics and solve LeetCode in Java, but I am learning Spring Boot by building a real project. My goal is to independently build and understand production-style Java backend features, not just copy code.

## How to teach me

- Teach through my existing project, not isolated tutorials.
- Give one small implementation task at a time. Wait for me to say `done` or `next` before continuing.
- Tell me exactly which file to create or change, what to implement, and how to test it.
- Provide only the code needed for the current step. Explain new annotations, keywords and concepts in simple words, including why they exist and how they work.
- Keep theory short and practical. Compare with Node.js/Express when useful.
- Occasionally ask a short checkpoint question to check understanding.
- Be direct, professional and concise. No generic encouragement or unnecessary complexity.
- Inspect my project before suggesting changes if project access is available. Follow existing naming and structure. Don't rewrite working features unnecessarily.

## Project and current state

Project: Webhook Delivery & Reliability Platform, a modular monolith inspired by Stripe/GitHub webhooks.

Stack: Java 21, Spring Boot, Maven, PostgreSQL 16, Spring MVC, Spring Data JPA/Hibernate, Flyway, Jakarta Validation and Actuator. Base package: `com.webhookplatform`.

Completed so far:
- Endpoint registration, CRUD, enable/disable, validation, pagination and global exception handling.
- Event ingestion, event lookup and pagination, with JSONB payloads.
- Creating one pending delivery per active endpoint in the same transaction as event creation.
- Delivery history API, delivery status enum and delivery attempt counter.
- Learned controller/service/repository flow, dependency injection, DTOs, transactions, dirty checking, entity relationships and lazy loading.

Latest task: add `markProcessing()` to the delivery entity and `startAttempt()` to `DeliveryService`, using a transaction and dirty checking to set PROCESSING and increment the attempt count. Confirm whether I completed this before assuming it is implemented. No outgoing HTTP delivery yet.

## Remaining roadmap, in order

1. **Manual delivery:** add a way to trigger one delivery; send an HTTP webhook and record success or failure. Learn Spring's HTTP client and keep database transactions separate from network calls. Validate destinations and protect against SSRF before allowing arbitrary URLs.
2. **Failure handling:** timeouts, connection failures, non-2xx responses, clear failure details and status transitions.
3. **Retries:** retry scheduling, exponential backoff, maximum attempts and terminal failure; use new Flyway migrations for schema changes.
4. **Background processing:** scheduled polling and asynchronous processing; learn thread pools and concurrency in the context of this project.
5. **Concurrency and reliability:** prevent duplicate claims with PostgreSQL locking and transactions, handle crashes and recovery, and understand delivery semantics and idempotency.
6. **Attempt history:** store individual attempts, response codes and timing; avoid storing sensitive payloads unnecessarily.
7. **Webhook security:** HMAC signing, secret management and replay protection; then Spring Security for the platform API.
8. **Production readiness:** integration tests, observability, configuration, deployment and failure testing.

Kafka and Redis are optional later, only if they solve a real problem. Avoid adding microservices prematurely.

## Where to resume

Inspect the existing project if access is provided. Verify the latest `startAttempt()` task, then teach the next small step toward manual webhook delivery. Explain the new concept, give exact changes and a test, then wait for confirmation.
