# Book Worm Simple Backend

A deliberately small Spring Boot backend for the IBM capstone architecture:

```text
Guest/member → catalogue → cart → demo payment → order → shipment status
```

It uses Java 26, Spring Boot 4.1.1, Maven, Spring Security JWT, JPA, Flyway and Neon PostgreSQL. Payment is simulated; no real payment gateway or money transfer exists.

## What is included

- Guest book browsing, search and category filter
- Registration, login and JWT authentication
- Book details and related books
- Member cart with server-side totals and 5% tax
- Shipping address snapshot during payment
- Successful and deliberately failed demo cards
- Transactional order/payment creation and cart clearing
- Idempotency protection against duplicate payment requests
- Order history, order details and cancellation within 48 hours
- Simple status values for `PLACED`, `SHIPPED`, `DELIVERED`, `CANCELLED`

The project intentionally has only six domain entities: `User`, `Book`, `CartItem`, `CustomerOrder`, `OrderItem`, and `Payment`.

## Configure Neon on Windows

Copy `.env.example` to `.env` and use your rotated Neon credentials. Then load it in PowerShell:

```powershell
Get-Content .env | ForEach-Object {
    if ($_ -match '^\s*([^#][^=]*)=(.*)$') {
        [Environment]::SetEnvironmentVariable($matches[1].Trim(), $matches[2].Trim(), "Process")
    }
}
```

The default schema is `bookworm_simple`, so this project does not interfere with tables from the earlier backend.

## Run

```powershell
java -version
mvn clean spring-boot:run
```

Java must report version 26. If you add Maven Wrapper, use `./mvnw.cmd` instead of `mvn`.

Swagger UI: `http://localhost:8080/swagger-ui.html`  
OpenAPI JSON: `http://localhost:8080/api-docs`

## API endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/auth/me` | JWT |
| GET | `/api/books` | Public |
| GET | `/api/books/{id}` | Public |
| GET | `/api/books/{id}/related` | Public |
| GET | `/api/cart` | JWT |
| POST | `/api/cart/items` | JWT |
| PATCH | `/api/cart/items/{id}` | JWT |
| DELETE | `/api/cart/items/{id}` | JWT |
| POST | `/api/payments/demo` | JWT |
| GET | `/api/orders` | JWT |
| GET | `/api/orders/{id}` | JWT |
| POST | `/api/orders/{id}/cancel` | JWT |

## Demo payment

```text
Success card: 4111 1111 1111 1111
Failure card: 4000 0000 0000 0002
Name: any non-empty value
Expiry: any future MM/YY
CVV: 123
```

The payment request also requires `shippingName`, `shippingPhone`, `shippingAddress`, and a unique `idempotencyKey`. Full card data and CVV are never stored.

## Example flow

1. Register or log in and copy the returned token.
2. Browse `/api/books` and copy a book ID.
3. Add the ID and quantity to `/api/cart/items`.
4. Send the demo card and shipping fields to `/api/payments/demo`.
5. View the created order through `/api/orders`.

## Database migrations

- `V1__create_tables.sql` creates the six-table model.
- `V2__seed_books.sql` inserts the nine books shown in the reference UI.
- Hibernate uses `ddl-auto=validate`; Flyway owns the schema.
