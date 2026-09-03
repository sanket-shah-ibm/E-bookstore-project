# IBM Bob Build Prompt — Book Worm E-Commerce Application

Act as a senior full-stack Java engineer and build a complete, runnable, simple capstone project named **Book Worm**. It is an online bookstore where users can browse, select, and purchase books. Use the PPT, architecture diagram, use-case image, UI screenshots, and frontend workflow screenshot attached with this prompt as the source of truth.

Do not return only explanations, wireframes, pseudocode, or isolated snippets. Generate the complete frontend and backend project, database migrations/seed data, tests, configuration templates, and README. Work feature-by-feature, keep the application runnable after each feature, and fix compilation/runtime errors before declaring completion.

## 1. Mandatory technology stack

### Backend

- Java **26**. Set Maven compiler release/source/target to 26 and document JDK 26 as mandatory.
- Latest stable Spring Boot release that supports Java 26.
- Maven with Maven Wrapper.
- Spring Web for REST APIs.
- Spring Data JPA/Hibernate.
- Spring Validation using Jakarta Bean Validation.
- Spring Security with JWT-based authentication.
- PostgreSQL hosted on **Neon**.
- Flyway for schema migrations and repeatable initialization.
- Lombok only if it improves readability; do not hide important logic.
- springdoc-openapi/Swagger UI for API documentation.
- JUnit 5, Mockito, Spring Boot Test, and Testcontainers PostgreSQL for important backend tests.

Use package root `com.bookworm` and organize the backend by feature or clean layers: config, security, controller, service, repository, entity, dto, mapper, exception, and util. Controllers must not contain business logic. Use DTOs instead of returning JPA entities directly.

### Frontend

- React with TypeScript and Vite.
- Tailwind CSS for styling.
- React Router for navigation.
- Axios or a typed fetch API layer for backend communication.
- React Hook Form plus Zod for form validation.
- TanStack Query for server state, loading, caching, and mutation handling.
- Reusable components and a clear feature-based folder structure.
- Responsive behavior for desktop, tablet, and mobile.

Do not build the frontend with Thymeleaf. Spring Boot must provide the REST API and React must be the client application.

## 2. Project organization

Use a single repository with this structure:

```text
book-worm/
  backend/
  frontend/
  docs/
  docker-compose.yml
  README.md
```

The frontend runs on port 5173 during development and the backend on port 8080. Configure CORS using environment variables. Never hardcode production secrets or the Neon connection string.

## 3. Environment and Neon PostgreSQL configuration

Use environment variables and include safe `.env.example` files only:

```text
DATABASE_URL=jdbc:postgresql://<neon-host>/<database>?sslmode=require
DATABASE_USERNAME=<neon-user>
DATABASE_PASSWORD=<neon-password>
JWT_SECRET=<minimum-32-character-secret>
JWT_EXPIRATION_MS=86400000
FRONTEND_URL=http://localhost:5173
```

Map these variables in `application.yml`. Use `ddl-auto=validate`; Flyway owns schema changes. Do not commit real Neon credentials. Add a local PostgreSQL Docker Compose profile for development/testing while keeping Neon as the intended online database.

## 4. Required user journey and features

### Authentication and member functions

- Allow a guest to browse the catalogue and view book details.
- Provide registration, login, logout, JWT session handling, and a `/me` endpoint.
- Require login for wishlist, checkout, payment, order history, cancelling orders, submitting reviews, and “buy again.”
- Provide “My Orders,” “My Wishlist,” and “My Writers” navigation items as shown in the screenshots.
- Store passwords only as BCrypt hashes.

### Catalogue/home page

Match the supplied dark Book Worm catalogue screenshots closely:

- Top navigation with Book Worm brand, My Orders, My Wishlist, My Writers, cart count, and account icon.
- Left category sidebar with All, Romance, Mystery, Science Fiction, Fantasy, Historical, Biography, Self-help, Memoir, Travel, Cooking, Children's, Young Adult, Comics & Graphic Novels, Poetry, Drama, Science, Philosophy, Religion, and Language Learning.
- Search bar and filters for language, format, price range, and sort order.
- Sections for “Recommended for You,” “Bestsellers this Month,” and “New Launches.”
- Book cards show cover, title, author, short description, format, genres/categories, price in INR, and an estimated delivery date.
- Search, filter, category selection, pagination, and sorting must call backend APIs and work with combined criteria.
- Recommendation logic may be simple and explainable: categories from order history or wishlist, otherwise featured/popular books. Do not add an external AI service.

### Book details

Match the supplied book-detail screen:

- Breadcrumbs, front/back cover area, title, author, description, publisher, format, categories, price, delivery estimate, language, rating, and sales count.
- Add to Cart and Add to Wishlist actions.
- Writer profile/about section.
- Related Reads based on matching categories/author.
- Review list and a validated 1–5 star review form. A user may review a book only once; allow editing their own review.

### Cart and checkout

- Add items, change quantity, remove items, and persist the cart for a logged-in user.
- Match the supplied shopping-cart and checkout screen.
- Capture or select a saved delivery address: first name, last name, email, phone, address, city, PIN/postal code, state, and country.
- Calculate all money values on the server using `BigDecimal`: subtotal, tax, delivery charge, discount, and final total.
- Include a simple coupon such as `BOOK100` with server-side validation and deterministic rules.
- The frontend must never be the authority for prices, discounts, or payable totals.

### Demo payment — no external gateway

Do **not** integrate Stripe, Razorpay, PayPal, UPI, a bank API, or any external payment vendor. Implement an internal demo/sandbox payment flow only.

The payment screen must visually match the supplied screenshot and show Credit Card, Debit Card, UPI, and Wallet tabs. Credit/debit card is the required working demo path. UPI and Wallet may also be simulated locally, but must never call an external service.

Show this clearly on the payment form:

```text
Demo card number: 4111 1111 1111 1111
Name: any non-empty name
Expiry: any valid future MM/YY
CVV: 123
```

Demo payment rules:

- Validate card input on both frontend and backend. Accept spaces in the number but normalize before validation.
- `4111111111111111` with a future expiry and CVV `123` returns a successful simulated payment.
- Use `4000000000000002` as an optional deliberate failure card so the failure UI can be tested.
- Never store or log the full card number, CVV, or expiry. Persist only payment method, last four digits, amount, status, simulated transaction reference, and timestamps.
- Mark the project and UI as **DEMO PAYMENT — NO REAL MONEY IS CHARGED**.
- Payment processing must be idempotent. Repeated requests using the same idempotency key must not create duplicate orders or duplicate charges.
- On success, create the order transactionally, copy current item prices into immutable order items, mark payment `SUCCESS`, clear the cart, and show the supplied success-confirmation screen with purchased books.
- On failure, do not create a paid order, do not clear the cart, and show a useful retry message.

### Orders

- Show order history with order number, items, address, totals, payment status, order status, and timestamps.
- Implement “Buy Again” to add available order items back to the cart.
- Permit cancellation within 48 hours only when order status allows it. Record the cancellation timestamp and reason.
- Use a simple lifecycle: `PLACED`, `CONFIRMED`, `SHIPPED`, `DELIVERED`, `CANCELLED`.
- Shipment tracking can be a simple local status/timeline; do not integrate a shipping vendor.

## 5. Suggested domain model

Create normalized PostgreSQL tables/entities with UUID primary keys, audit timestamps, indexes, foreign keys, constraints, and appropriate uniqueness rules:

- `users`, `roles`, `user_roles`
- `addresses`
- `authors`
- `categories`
- `books`, `book_categories`
- `wishlists` or `wishlist_items`
- `followed_authors`
- `carts`, `cart_items`
- `reviews`
- `coupons`, `coupon_redemptions`
- `orders`, `order_items`
- `payments`

Use enums safely (prefer string representation). Prevent negative prices/quantities and invalid ratings with database constraints where practical. Avoid N+1 query problems and infinite JSON relationships.

## 6. REST API requirements

Use `/api/v1` and proper HTTP status codes. At minimum implement:

```text
POST   /api/v1/auth/register
POST   /api/v1/auth/login
GET    /api/v1/auth/me

GET    /api/v1/categories
GET    /api/v1/books
GET    /api/v1/books/{id}
GET    /api/v1/books/{id}/related
GET    /api/v1/books/recommendations

GET    /api/v1/cart
POST   /api/v1/cart/items
PATCH  /api/v1/cart/items/{itemId}
DELETE /api/v1/cart/items/{itemId}

GET    /api/v1/wishlist
POST   /api/v1/wishlist/{bookId}
DELETE /api/v1/wishlist/{bookId}

GET    /api/v1/authors/following
POST   /api/v1/authors/{authorId}/follow
DELETE /api/v1/authors/{authorId}/follow

GET    /api/v1/addresses
POST   /api/v1/addresses
PUT    /api/v1/addresses/{id}
DELETE /api/v1/addresses/{id}

GET    /api/v1/checkout/summary
POST   /api/v1/payments/demo

GET    /api/v1/orders
GET    /api/v1/orders/{id}
POST   /api/v1/orders/{id}/cancel
POST   /api/v1/orders/{id}/buy-again

GET    /api/v1/books/{bookId}/reviews
POST   /api/v1/books/{bookId}/reviews
PUT    /api/v1/books/{bookId}/reviews/{reviewId}
```

Support catalogue query parameters such as `q`, `category`, `language`, `format`, `minPrice`, `maxPrice`, `sort`, `page`, and `size`. Return a consistent paginated response. Provide a consistent error body with timestamp, status, error code, message, path, and field validation errors. Add a global exception handler.

## 7. UI routes

Implement these routes and protect member-only routes:

```text
/
/login
/register
/books/:id
/cart
/checkout
/payment
/payment/success
/orders
/orders/:id
/wishlist
/writers
/profile
```

Use the supplied screens as visual references, not as images pasted into the page. Recreate the UI with accessible HTML and reusable React components. Preserve the charcoal/black background, dark grey panels, white/grey text, blue links/buttons, book-cover-led layout, spacing, and hierarchy. Include loading skeletons, empty states, inline validation, error states, disabled submit states, toast/alert feedback, keyboard navigation, visible focus, alt text, and semantic labels. Do not sacrifice usability on mobile; convert the sidebar and large checkout/payment layouts into responsive drawers or stacked sections.

## 8. Seed/demo data

Add Flyway or startup seed data for the books visible in the screenshots, including:

- The Art of Focus — Arjun Patel — ₹399
- The Art of Learning — Raj Patel — ₹259
- The Path to Success — James Wright — ₹359
- The Midnight Hour — James Adams — ₹299
- Beneath the Stars — Jessica Martin — ₹499
- The Final Frontier — Laura Mitchell — ₹359
- Joy of Minimalism — Daniel Reed — ₹149
- The Vanishing House — Clara Nelson — ₹99
- The Lost Kitten — Emily Parker — ₹339

Include categories, authors, descriptions, formats, language, stock, ratings, featured/bestseller/new-launch flags, and stable local cover-image paths. Use the uploaded cover images/assets when available. If individual assets cannot be extracted, create clean local placeholders with the exact book titles; do not hotlink to unstable third-party URLs.

Create one documented demo member account, for example:

```text
Email: demo@bookworm.test
Password: Demo@12345
```

Seed credentials are for local/capstone demonstration only and must be clearly labelled as such.

## 9. Security and quality rules

- Validate and sanitize all incoming data.
- Apply authorization checks so users can access only their own cart, addresses, wishlist, reviews, payments, and orders.
- Never expose password hashes, secrets, or sensitive payment fields.
- Do not log authorization headers, passwords, card numbers, or CVVs.
- Use transactions for payment/order/cart completion.
- Add database indexes for common search/filter and foreign-key paths.
- Use optimistic locking or safe update logic where concurrent cart/order updates matter.
- Keep code understandable for a capstone review; avoid unnecessary microservices, Kafka, Kubernetes, or cloud services.

## 10. Testing requirements

Generate and run meaningful tests for:

- Registration/login and protected endpoints.
- Catalogue search/filter/pagination.
- Cart add/update/remove and server-side total calculation.
- Coupon validation.
- Successful demo-card payment.
- Deliberate failed demo-card payment.
- Payment idempotency and prevention of duplicate orders.
- Order creation, cart clearing, buy again, and 48-hour cancellation rule.
- Ownership/authorization boundaries.
- Key React components and at least one complete checkout/payment flow using Vitest and React Testing Library.

If practical, add one Playwright end-to-end happy-path test: register/login → browse → book details → add to cart → checkout → use demo card → payment success → verify order history.

## 11. Documentation and execution

Create a complete `README.md` containing:

- Architecture overview and project structure.
- Prerequisites: JDK 26, Node.js LTS, npm, Maven Wrapper, PostgreSQL/Neon.
- Exact local setup and run commands for backend and frontend.
- Neon configuration instructions and environment-variable examples.
- Flyway migration/seed explanation.
- Demo login and demo payment values.
- API/Swagger URL.
- Test commands.
- Screenshots/routes checklist.
- Explicit statement that payment is simulated and no real money is processed.

Provide `backend/.env.example` and `frontend/.env.example`, but no real secrets. The frontend API base URL must come from `VITE_API_BASE_URL`.

## 12. Definition of done

Do not mark the task complete until all of the following are true:

1. Backend compiles and runs with Java 26.
2. Frontend installs, type-checks, builds, and runs without console errors.
3. Flyway creates the schema and seed data in PostgreSQL/Neon.
4. Registration and login work.
5. Catalogue, combined filters, details, recommendations, wishlist, writers, reviews, and cart work with real REST APIs.
6. Checkout totals are computed by the backend.
7. The documented demo card completes a simulated payment without any external gateway.
8. A successful payment creates exactly one order, clears the cart, and displays the confirmation screen.
9. My Orders, Buy Again, and cancellation within 48 hours work.
10. Tests pass and the README contains exact reproducible commands.
11. The visual result closely matches all supplied desktop screenshots and remains usable on mobile.
12. There are no TODO-only implementations, fake buttons, broken routes, hardcoded frontend catalogue arrays, or secrets in source control.

## 13. IBM Bob working method

Before generating code, summarize the understood architecture, data model, routes, API list, and implementation order. Then build in these checkpoints:

1. Repository scaffolding, Java 26/Maven/Vite/Tailwind configuration.
2. Neon PostgreSQL configuration, Flyway schema, entities, repositories, and seeds.
3. Authentication/security.
4. Catalogue, book details, authors, recommendations, and reviews.
5. Wishlist, followed writers, cart, address, and checkout calculation.
6. Internal demo payment, transactional order creation, confirmation, order history, buy again, and cancellation.
7. Responsive UI refinement against every uploaded screenshot.
8. Tests, Swagger, documentation, clean builds, and final verification.

At each checkpoint, list files created/changed, commands to run, and any assumptions. Do not silently change the mandatory stack. If a library version has a real incompatibility with Java 26, explain the exact conflict and choose the newest compatible stable version while keeping the project configured for Java 26.
