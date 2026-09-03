# Book Worm – Full-Stack Online Bookstore

Book Worm is a simple full-stack bookstore capstone project built for learning and demonstration. Customers can register, browse books, manage a cart, enter a delivery address, complete a safe demo-card payment, view orders, and cancel eligible orders. An administrator can manage books, stock, and customer-order statuses.

This README is written for team members who are new to Spring Boot and need to present the project to a Subject Matter Expert (SME).

## 1. Project Summary

### Customer features

- Register and log in securely.
- Browse books without logging in.
- Search by title or author.
- Filter by category and format.
- View book details and related books.
- Add books to the shopping cart.
- Increase or decrease quantities.
- Enter a delivery address.
- Complete a simulated card payment.
- View personal order history.
- Cancel an eligible order.

### Administrator features

- Log in using a predefined admin account.
- Open a protected admin dashboard.
- Add, edit, and delete eligible books.
- Change book prices and stock.
- View all customer orders.
- Change order status to `PLACED`, `SHIPPED`, `DELIVERED`, or `CANCELLED`.

### Simplifications made for the capstone

- No external payment gateway is used.
- No real card details or money are processed.
- Demo payment accepts a known test card.
- Book-cover artwork is rendered locally by the frontend.
- There is no email verification or password-reset workflow.
- There is one simple `ADMIN` role and one `MEMBER` role.

## 2. Technology Stack

| Layer | Technology | Purpose |
|---|---|---|
| Frontend | React with JavaScript | Builds interactive browser screens |
| Frontend build tool | Vite | Runs and builds the React application |
| Styling | CSS and Tailwind dependency | Responsive dark user interface |
| HTTP client | Axios | Sends requests from React to Spring Boot |
| Routing | React Router | Navigates between frontend pages |
| Backend | Spring Boot | Provides REST APIs and business logic |
| Language | Java 26 | Backend programming language |
| Security | Spring Security and JWT | Login, authentication, and role protection |
| Persistence | Spring Data JPA/Hibernate | Maps Java objects to database tables |
| Database | PostgreSQL on Neon | Stores users, books, carts, orders, and payments |
| Migrations | Flyway | Creates and updates database tables safely |
| Build system | Maven | Downloads Java dependencies and builds the backend |

This project does **not** use TypeScript or Angular.

## 3. High-Level Architecture

```mermaid
flowchart LR
    U[Customer or Admin] --> R[React Frontend]
    R -->|HTTP + JSON| S[Spring Boot REST API]
    S --> A[Spring Security + JWT]
    S --> B[Business Services]
    B --> J[Spring Data JPA]
    J --> N[(Neon PostgreSQL)]
```

### Request example

When a customer clicks **Add to Cart**:

1. React calls `POST /api/cart/items`.
2. Axios includes the JWT in the `Authorization` header.
3. `JwtFilter` validates the token and identifies the user.
4. `CartController` accepts the request.
5. `CartService` applies cart rules.
6. Repositories read or write PostgreSQL data.
7. Spring Boot returns JSON.
8. React updates the cart screen.

## 4. Complete Folder Structure

```text
e_bookstore/
├── README.md
├── book-worm-simple-backend/
│   ├── .env
│   ├── .env.example
│   ├── .gitignore
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/org/ibm/bookworm/
│       │   │   ├── BookWormApplication.java
│       │   │   ├── config/
│       │   │   │   ├── AdminSeeder.java
│       │   │   │   └── SecurityConfig.java
│       │   │   ├── controller/
│       │   │   │   ├── AdminController.java
│       │   │   │   ├── AuthController.java
│       │   │   │   ├── BookController.java
│       │   │   │   ├── CartController.java
│       │   │   │   └── OrderController.java
│       │   │   ├── entity/
│       │   │   │   ├── Book.java
│       │   │   │   ├── CartItem.java
│       │   │   │   ├── CustomerOrder.java
│       │   │   │   ├── OrderItem.java
│       │   │   │   ├── Payment.java
│       │   │   │   └── User.java
│       │   │   ├── exception/
│       │   │   │   ├── ApiException.java
│       │   │   │   └── GlobalExceptionHandler.java
│       │   │   ├── repository/
│       │   │   │   ├── BookRepository.java
│       │   │   │   ├── CartItemRepository.java
│       │   │   │   ├── OrderRepository.java
│       │   │   │   ├── PaymentRepository.java
│       │   │   │   └── UserRepository.java
│       │   │   ├── security/
│       │   │   │   ├── JwtFilter.java
│       │   │   │   └── JwtService.java
│       │   │   └── service/
│       │   │       ├── CartService.java
│       │   │       ├── CurrentUserService.java
│       │   │       └── OrderService.java
│       │   └── resources/
│       │       ├── application.yml
│       │       └── db/migration/
│       │           ├── V1__create_tables.sql
│       │           ├── V2__seed_books.sql
│       │           └── V3__add_user_role.sql
│       └── test/java/org/ibm/bookworm/security/
│           └── JwtServiceTest.java
└── book-worm-simple-frontend/
    ├── .env
    ├── .env.example
    ├── .gitignore
    ├── index.html
    ├── package.json
    ├── package-lock.json
    ├── vite.config.js
    └── src/
        ├── main.jsx
        ├── App.jsx
        ├── api.js
        ├── styles.css
        ├── components/
        │   ├── Header.jsx
        │   ├── BookCard.jsx
        │   └── BookCover.jsx
        └── pages/
            ├── Admin.jsx
            ├── Auth.jsx
            ├── Catalogue.jsx
            ├── BookDetails.jsx
            ├── Cart.jsx
            ├── Payment.jsx
            ├── Success.jsx
            └── Orders.jsx
```

The `.env` files contain local configuration and secrets and must not be committed to Git.

## 5. Spring Boot Explained for Beginners

Spring Boot helps us create a Java web server without manually configuring every low-level component. It starts an embedded server, connects the application layers, validates requests, applies security, and communicates with PostgreSQL.

### Important annotations

| Annotation | Simple meaning |
|---|---|
| `@SpringBootApplication` | Marks the main class and starts Spring Boot |
| `@RestController` | Marks a Java class that exposes REST APIs |
| `@RequestMapping` | Gives a controller its base API path |
| `@GetMapping` | Handles an HTTP GET request |
| `@PostMapping` | Handles an HTTP POST request |
| `@PutMapping` | Replaces or updates a resource |
| `@PatchMapping` | Partially updates a resource |
| `@DeleteMapping` | Deletes a resource |
| `@RequestBody` | Converts incoming JSON into a Java object |
| `@PathVariable` | Reads an ID from the URL |
| `@RequestParam` | Reads a query parameter such as `search` |
| `@Valid` | Runs validation before controller logic |
| `@Service` | Marks business-logic code |
| `@Entity` | Maps a Java class to a database table |
| `@Repository` | Represents database-access code |
| `@Configuration` | Defines application configuration |
| `@Bean` | Creates an object managed by Spring |

### Backend layers

```text
Controller → Service → Repository → Database
```

- **Controller:** Receives HTTP requests and returns HTTP responses.
- **Service:** Contains business rules and calculations.
- **Repository:** Reads and writes database records.
- **Entity:** Describes how a Java object maps to a database table.
- **Security:** Verifies JWTs and controls access.
- **Configuration:** Connects and configures Spring components.

Not every small feature needs a separate service. This simplified project keeps straightforward admin CRUD logic in `AdminController`, while the more important cart and payment transactions use services.

## 6. Backend File Responsibilities

### Application and configuration

| File | Responsibility |
|---|---|
| `BookWormApplication.java` | Main entry point. Starts the Spring Boot server. |
| `application.yml` | Database, Flyway, JWT, frontend URL, server port, and admin configuration. |
| `SecurityConfig.java` | Defines public, member-only, and admin-only routes; configures CORS and stateless security. |
| `AdminSeeder.java` | Creates or updates the demo admin account when the backend starts. |
| `pom.xml` | Declares Spring Boot, JPA, PostgreSQL, Flyway, Security, JWT, validation, and test dependencies. |

### Controllers

| File | Responsibility |
|---|---|
| `AuthController.java` | Customer registration, customer/admin login, password verification, and current-user response. |
| `BookController.java` | Public catalogue, book details, search, categories, and related books. |
| `CartController.java` | Cart retrieval, adding items, quantity changes, and item removal. |
| `OrderController.java` | Demo payment, customer orders, order details, and customer cancellation. |
| `AdminController.java` | Protected book management, all-order listing, and order-status updates. |

### Entities and database tables

| Entity | Table | Stores |
|---|---|---|
| `User` | `users` | Name, email, BCrypt password hash, and role |
| `Book` | `books` | Catalogue details, price, format, category, section, and stock |
| `CartItem` | `cart_items` | One customer's selected book and quantity |
| `CustomerOrder` | `customer_orders` | Order number, customer, status, address, totals, and timestamps |
| `OrderItem` | `order_items` | Snapshot of each purchased book, unit price, and quantity |
| `Payment` | `payments` | Demo transaction reference, last four digits, amount, and status |

An order item stores a snapshot of the book title, author, and price. Therefore, later catalogue changes do not change historical order information.

### Repositories

| File | Responsibility |
|---|---|
| `UserRepository.java` | Finds users by email and checks duplicate registration. |
| `BookRepository.java` | Finds, searches, saves, and deletes books. |
| `CartItemRepository.java` | Finds and manages cart items belonging to a user. |
| `OrderRepository.java` | Finds customer orders or all orders for an administrator. |
| `PaymentRepository.java` | Stores payment records and enforces idempotency. |

Spring Data JPA creates common queries such as `findById()` and `save()` automatically from repository interfaces.

### Services

| File | Responsibility |
|---|---|
| `CurrentUserService.java` | Converts the authenticated email into the corresponding `User`. |
| `CartService.java` | Applies cart rules and calculates subtotal, tax, delivery charge, and total. |
| `OrderService.java` | Validates the demo card, prevents duplicate payment, creates orders and payment records, updates stock, and clears the cart. |

### Security and exceptions

| File | Responsibility |
|---|---|
| `JwtService.java` | Creates signed JWTs and extracts the authenticated email. |
| `JwtFilter.java` | Reads `Authorization: Bearer ...`, validates the token, loads the user, and assigns `ROLE_MEMBER` or `ROLE_ADMIN`. |
| `ApiException.java` | Represents an expected API error with a status and message. |
| `GlobalExceptionHandler.java` | Converts backend exceptions into readable JSON error responses. |

### Flyway migrations

| Migration | Responsibility |
|---|---|
| `V1__create_tables.sql` | Creates the original database tables and indexes. |
| `V2__seed_books.sql` | Inserts the initial sample catalogue. |
| `V3__add_user_role.sql` | Adds `MEMBER` and `ADMIN` role support. |

Never modify an already executed Flyway migration. Add a new migration such as `V4__description.sql` for future schema changes.

## 7. Frontend File Responsibilities

| File | Responsibility |
|---|---|
| `index.html` | Browser HTML entry page used by Vite. |
| `src/main.jsx` | Starts React and attaches the app to the HTML page. |
| `src/App.jsx` | Declares all routes and protects member/admin pages. |
| `src/api.js` | Creates the Axios client, sets `/api`, attaches JWTs, formats money, and handles API errors. |
| `src/styles.css` | Contains the responsive dark theme and all page/component styling. |
| `vite.config.js` | Runs the development server and proxies `/api` to Spring Boot on port `8080`. |
| `package.json` | Declares frontend libraries and npm scripts. |

### Reusable components

| Component | Responsibility |
|---|---|
| `Header.jsx` | Logo, navigation, cart/admin shortcut, login state, and logout. |
| `BookCard.jsx` | Reusable catalogue and related-book card. |
| `BookCover.jsx` | Generates local colour-based book-cover artwork. |

### Pages

| Page | Route | Responsibility |
|---|---|---|
| `Catalogue.jsx` | `/` | Loads books, search, category chips, and mobile filters. |
| `BookDetails.jsx` | `/books/:id` | Displays one book, related books, and Add to Cart. |
| `Auth.jsx` | `/login`, `/register` | Registers or logs in and redirects based on role. |
| `Cart.jsx` | `/cart` | Displays cart, quantities, totals, and delivery form. |
| `Payment.jsx` | `/payment` | Sends the demo payment request. |
| `Success.jsx` | `/success` | Displays the latest successful purchase. |
| `Orders.jsx` | `/orders` | Displays and cancels the logged-in customer's orders. |
| `Admin.jsx` | `/admin` | Manages books and all customer orders. |

## 8. Database Relationships

```mermaid
erDiagram
    USERS ||--o{ CART_ITEMS : owns
    BOOKS ||--o{ CART_ITEMS : selected
    USERS ||--o{ CUSTOMER_ORDERS : places
    CUSTOMER_ORDERS ||--|{ ORDER_ITEMS : contains
    BOOKS ||--o{ ORDER_ITEMS : references
    CUSTOMER_ORDERS ||--|| PAYMENTS : has
```

## 9. Authentication and Authorization

Authentication answers **Who is the user?** Authorization answers **What is the user allowed to do?**

### Login flow

1. The frontend sends email and password to `/api/auth/login`.
2. The backend finds the user by email.
3. BCrypt compares the password with the stored hash.
4. The backend issues a signed JWT.
5. React stores the JWT and user role in `localStorage`.
6. Axios attaches the JWT to protected requests.
7. `JwtFilter` authenticates the request.
8. Spring Security allows or rejects the endpoint based on the role.

### Access rules

| Endpoint group | Access |
|---|---|
| `GET /api/books/**` | Public |
| `/api/auth/register`, `/api/auth/login` | Public |
| Cart, payment, and customer orders | Authenticated member/admin |
| `/api/admin/**` | `ADMIN` only |

Passwords are never stored as plain text. JWT secrets, database credentials, and admin passwords must remain in environment variables.

## 10. Main API Endpoints

### Authentication

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Register a member |
| POST | `/api/auth/login` | Log in and receive JWT |
| GET | `/api/auth/me` | Return current user |

### Books

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/books` | List/search/filter books |
| GET | `/api/books/{id}` | Get book details |
| GET | `/api/books/{id}/related` | Get related books |

### Cart, payment, and customer orders

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/cart` | Get current cart |
| POST | `/api/cart/items` | Add a book |
| PATCH | `/api/cart/items/{id}` | Change quantity |
| DELETE | `/api/cart/items/{id}` | Remove item |
| POST | `/api/payments/demo` | Complete simulated payment |
| GET | `/api/orders` | List personal orders |
| GET | `/api/orders/{id}` | Get personal order |
| POST | `/api/orders/{id}/cancel` | Cancel personal order |

### Administrator

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/admin/books` | List books for administration |
| POST | `/api/admin/books` | Create book |
| PUT | `/api/admin/books/{id}` | Update book |
| DELETE | `/api/admin/books/{id}` | Delete eligible book |
| GET | `/api/admin/orders` | List all customer orders |
| PATCH | `/api/admin/orders/{id}/status` | Change order status |

## 11. Environment Configuration

Create `book-worm-simple-backend/.env` locally:

```env
DATABASE_URL=jdbc:postgresql://YOUR_NEON_HOST/neondb?sslmode=require
DATABASE_USERNAME=YOUR_NEON_USERNAME
DATABASE_PASSWORD=YOUR_NEON_PASSWORD
DATABASE_SCHEMA=bookworm_simple

JWT_SECRET=USE_A_RANDOM_SECRET_WITH_AT_LEAST_32_CHARACTERS
JWT_EXPIRATION_MS=86400000
FRONTEND_URL=http://localhost:5173

ADMIN_NAME=Book Worm Admin
ADMIN_EMAIL=admin@bookworm.com
ADMIN_PASSWORD=Admin@123
```

Do not paste the complete `postgresql://...` URL into `DATABASE_URL` if the backend expects separate username and password variables. Use JDBC format as shown above.

Create `book-worm-simple-frontend/.env`:

```env
VITE_API_BASE_URL=/api
```

## 12. Run on Windows

### Prerequisites

- JDK 26 installed and configured.
- Node.js 20 or newer.
- Internet access for Maven/npm dependencies and Neon.
- Backend and frontend extracted into sibling folders.

Verify Java and Node:

```powershell
java --version
node --version
npm.cmd --version
```

### Start backend

Open PowerShell in `book-worm-simple-backend`:

```powershell
Get-Content .env | ForEach-Object {
    if ($_ -match '^\s*([^#][^=]*)=(.*)$') {
        [Environment]::SetEnvironmentVariable(
            $matches[1].Trim(),
            $matches[2].Trim(),
            "Process"
        )
    }
}

.\mvnw.cmd clean spring-boot:run
```

If the project has no Maven Wrapper, install Maven and run:

```powershell
mvn clean spring-boot:run
```

The backend should start on `http://localhost:8080`.

Verify:

```text
http://localhost:8080/api/books
http://localhost:8080/swagger-ui.html
```

### Start frontend

Open a second PowerShell window in `book-worm-simple-frontend`:

```powershell
npm.cmd install
npm.cmd run dev
```

Open `http://localhost:5173`.

## 13. Demo Credentials and Data

### Admin

```text
Email: admin@bookworm.com
Password: Admin@123
```

These values come from the backend `.env`.

### Demo payment

```text
Card number: 4111 1111 1111 1111
Name: Demo Reader
Expiry: 12/30
CVV: 123
```

No real payment is processed.

## 14. End-to-End Demonstration Flow

### Customer demonstration

1. Show the public catalogue and responsive filters.
2. Search for a book and open its details.
3. Register or log in as a customer.
4. Add one or two books to the cart.
5. Change the quantity and explain total calculation.
6. Enter delivery information.
7. Use the demo card and complete payment.
8. Show the successful-purchase screen.
9. Open My Orders and explain order history.

### Admin demonstration

1. Log out from the customer account.
2. Log in as the admin.
3. Explain role-based redirect to `/admin`.
4. Add a sample book.
5. Edit its price or stock.
6. Return to the public catalogue and show the update.
7. Open the admin Orders tab.
8. Change a customer order from `PLACED` to `SHIPPED`.

## 15. Team Distribution for Four Members

The ownership below gives each person one complete area to understand and present. Replace the placeholders with actual names.

| Member | Primary module | Backend ownership | Frontend/other ownership | SME presentation topic |
|---|---|---|---|---|
| Member 1 | Authentication, security, and administration | `AuthController`, `SecurityConfig`, `JwtService`, `JwtFilter`, `AdminSeeder`, `AdminController`, `User`, `UserRepository` | `Auth.jsx`, admin route protection, admin login redirect | JWT login, BCrypt, roles, protected endpoints, admin access |
| Member 2 | Catalogue and database | `BookController`, `BookRepository`, `Book`, Flyway migrations, Neon setup | `Catalogue.jsx`, `BookDetails.jsx`, `BookCard.jsx`, `BookCover.jsx` | Database design, Flyway, catalogue search, book details, admin book CRUD |
| Member 3 | Cart, orders, and demo payment | `CartController`, `CartService`, `OrderController`, `OrderService`, cart/order/payment entities and repositories | `Cart.jsx`, `Payment.jsx`, `Success.jsx`, `Orders.jsx` | Cart calculations, transaction flow, idempotency, stock update, demo payment |
| Member 4 | Frontend platform, responsive UI, integration, and testing | API/error review and Swagger testing | `App.jsx`, `api.js`, `Header.jsx`, `styles.css`, Vite proxy, responsive/mobile UI | React routing, Axios JWT interceptor, API integration, responsive design, testing |

### Shared responsibilities

Every team member should still understand:

- The complete customer journey.
- Why the project uses controller/service/repository layers.
- How frontend and backend communicate using JSON.
- Why `.env` files must not be committed.
- Why payment is intentionally simulated.
- How their module connects to the other three modules.

### Suggested speaking order

1. **Member 4 – Introduction and architecture:** 2–3 minutes.
2. **Member 1 – Authentication and admin security:** 3–4 minutes.
3. **Member 2 – Catalogue and database:** 3–4 minutes.
4. **Member 3 – Cart, payment, and orders:** 4–5 minutes.
5. **All members – Live demo and SME questions:** 5–10 minutes.

## 16. Suggested SME Presentation Structure

### Problem statement

“Customers need a simple application to discover and purchase books, while administrators need a controlled interface to manage catalogue data and order progress.”

### Solution statement

“We created a responsive React frontend connected to a Java 26 Spring Boot REST API. Spring Security and JWT protect member and admin operations, while Spring Data JPA and Flyway manage persistent data in Neon PostgreSQL. Payments are safely simulated for the capstone.”

### Key technical decisions

- JWT was chosen because the REST API is stateless.
- BCrypt protects stored passwords.
- Flyway makes database changes repeatable and traceable.
- JPA reduces repetitive SQL for common CRUD operations.
- A demo payment avoids external credentials and real financial transactions.
- Vite's development proxy avoids browser CORS problems locally.
- Role checks are enforced in Spring Security, not only hidden in the frontend.

## 17. Questions the SME May Ask

### Why use Spring Boot?

It provides an embedded server, dependency injection, REST support, validation, security integration, and database integration with much less configuration than plain Java.

### Why use JWT?

JWT allows the server to authenticate API requests without storing an HTTP session. The client sends the token with each protected request.

### Is storing the JWT in `localStorage` perfect for production?

No. It is acceptable for this simple capstone, but a production system may prefer secure, `HttpOnly`, `SameSite` cookies to reduce token exposure to JavaScript.

### How are passwords secured?

They are hashed with BCrypt. The original password cannot be read back from the database.

### Can a user become an admin through registration?

No. Registration creates a `MEMBER`. The admin is created from protected backend environment configuration.

### Is the frontend admin protection sufficient?

No. Frontend protection improves navigation, but real enforcement happens in Spring Security with `/api/admin/**` requiring `ROLE_ADMIN`.

### How is duplicate payment prevented?

The frontend sends an idempotency key, and the database enforces its uniqueness. Repeating the same payment request cannot create another payment with the same key.

### Why store order-item copies instead of reading current book prices?

An order is historical data. Its title, price, and quantity must remain unchanged even if the catalogue changes later.

### What happens when stock is insufficient?

The service validates stock before creating an order. The payment/order operation fails instead of allowing invalid stock.

### Why use Flyway?

Flyway records which database migrations were applied, keeps environments consistent, and prevents manual schema drift.

### What would be improved for production?

- Secure cookies and refresh tokens.
- Email verification and password reset.
- A real payment gateway using tokenized payment data.
- Product image storage and CDN.
- Pagination and advanced search.
- Audit logging for admin actions.
- Automated backend/frontend tests.
- Containerization, monitoring, and CI/CD.

## 18. Troubleshooting

### Frontend shows “Cannot connect to backend”

- Confirm Spring Boot is running on port `8080`.
- Open `http://localhost:8080/api/books` directly.
- Confirm frontend `.env` contains `VITE_API_BASE_URL=/api`.
- Restart Vite after modifying `.env` or `vite.config.js`.

### `mvn` is not recognized

Use the wrapper if it exists:

```powershell
.\mvnw.cmd spring-boot:run
```

Otherwise install Apache Maven and add its `bin` directory to Windows `PATH`.

### `Get-ChildItem` is not recognized

You are using Command Prompt instead of PowerShell. Either open PowerShell or use `dir` in Command Prompt.

### Access denied or HTTP 403

- Log out and log back in so the latest role is stored.
- Confirm Axios sends a Bearer token.
- Confirm the admin user has role `ADMIN` in the database.
- Customer accounts cannot access `/api/admin/**`.

### Flyway migration fails

Do not delete migrations or manually erase the Flyway history. Read the first database error and correct the new migration or configuration.

### A book cannot be deleted

It may be referenced by a cart or historical order. Change its stock to `0` instead of deleting it.

## 19. Security Notes

- Never commit `.env`.
- Never expose the Neon password, JWT secret, or admin password in screenshots.
- Rotate any database credential that was accidentally shared publicly.
- Demo card values must never be treated as real financial information.
- Change the default admin password before public deployment.

## 20. Build Verification

Backend:

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd clean package
```

Frontend:

```powershell
npm.cmd run build
```

Before presenting, test the entire customer and admin flows using a fresh browser window and confirm both backend and frontend terminals contain no errors.
