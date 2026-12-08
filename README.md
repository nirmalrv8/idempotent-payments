# Idempotent Payments API (Spring Boot)

A reference Spring Boot implementation demonstrating how to prevent duplicate charges in payment APIs using **Idempotency Keys**, database `UNIQUE` constraints, and a state machine (`PENDING` → `SUCCESS` / `FAILED`).

📖 **Read the full walkthrough on Medium:** *https://medium.com/@nirmal.seneviratne/preventing-double-charges-implementing-idempotent-apis-in-spring-boot-c889a50a8749*

---

## Why Idempotency Matters

In distributed systems and mobile networks, timeouts happen. When a client sends a payment request and loses connection before receiving a `200 OK`, it will naturally retry the request. Without idempotency handling, the backend processes the retry as a brand-new payment—charging the customer twice.

This project solves the problem by:
1. Requiring a unique `idempotencyKey` per payment attempt.
2. Persisting a `PENDING` state with a database `UNIQUE` constraint **before** calling the external payment gateway.

---

## Tech Stack

* **Java 21**
* **Spring Boot 3** (Spring Web, Spring Data JPA, Bean Validation)
* **H2 In-Memory Database**

---

## Getting Started

### Prerequisites
* Java 17 or 21+
* Maven (or use the included `./mvnw` wrapper)

### Run the Application

```bash
git clone https://github.com/nirmalrv8/idempotent-payments.git
cd idempotent-payments
./mvnw spring-boot:run
```

The server will start on `http://localhost:8080`.

---

## Testing Idempotency

Send a payment request with a unique `idempotencyKey`:

```bash
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{
    "idempotencyKey": "order-uuid-12345",
    "amount": 250.00,
    "currency": "NOK",
    "details": "Coffee subscription"
  }'
```

Run the **exact same command a second time**:

---
