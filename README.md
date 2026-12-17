# Order & Inventory System

A backend for a small shop. Admins manage products and stock, customers place and cancel orders, and every stock change is recorded so you can trace how a product reached its current count.

**Status:** in progress. Sign-up and login with JWT are done; products, stock and orders are next.

## Planned features

**Admin:** add products · add and adjust stock · see the stock-movement history of a product · see order and cancel requests
**User:** browse products with stock · place orders · cancel an order · check order status

See [`Docs/Requirements.md`](Docs/Requirements.md) for the full API and schema plan.

## Stack

Java 21 · Spring Boot 4 · Spring Security (JWT via OAuth2 resource server) · Spring Data JPA · PostgreSQL · H2 for tests · Lombok

## Run it

1. Start PostgreSQL and create a database.
2. Copy `src/main/resources/application.properties.example` to `application.properties` and fill in your database details and JWT settings.
3. Start the app:

```bash
./mvnw spring-boot:run
```

## Tests

```bash
./mvnw test
```

## API (done so far)

| Route | Method | What it does |
|---|---|---|
| `/auth/signup` | POST | create an account |
| `/auth/login` | POST | log in and get a JWT |
