# Multi-Vendor E-Commerce Management System
Server-rendered multi-vendor shopping application built with Spring Boot, Thymeleaf, Spring Security, Spring Data JPA, and H2.

[![Java 17](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot 3.2.5](https://img.shields.io/badge/Spring%20Boot-3.2.5-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)

## Overview

This project models the core workflows of a marketplace in which customers buy products from sellers while administrators manage the platform. Customers can register, browse active products, maintain a cart and wishlist, place orders, choose a payment method, and submit product reviews. Sellers can register, manage products and images, view relevant orders, update order status, and generate reports. Administrators can inspect users, approve or reject sellers, monitor orders, and generate system reports.

The application is a single Spring Boot MVC process. Controllers render Thymeleaf pages, services contain application logic, Spring Data repositories persist JPA entities, and H2 provides a seeded in-memory database for development and evaluation. It is designed as an OOAD course project and includes explicit Factory, Strategy, Observer, and Singleton pattern examples.

## Project Highlights

- Role-based access for `ADMIN`, `SELLER`, and `CUSTOMER` users.
- Server-rendered shopping flow: catalog, product details, cart, orders, checkout, and success page.
- Seller product CRUD with either a remote image URL or local multipart upload.
- H2 in-memory persistence with automatic schema creation and `data.sql` demo data.
- BCrypt password hashing and email normalization during registration and login lookup.
- Payment selection through Factory and Strategy classes for UPI, card, and cash on delivery.
- Customer reviews, wishlists, coupons, seller approval, order status updates, and report records.
- Centralized bad-request and unhandled-exception handling with a custom error page.

## Key Features

### Customer

- Public home page and active-product catalog.
- Product detail pages with product information and reviews.
- Customer registration and form-based login.
- Cart add/remove operations and total calculation.
- Order placement with shipping address and order cancellation.
- Checkout with UPI, card, or COD selection.
- Wishlist add/remove operations.
- Product rating and comment submission.

### Seller

- Seller registration with initial `PENDING` approval status.
- Dashboard showing the seller's products and orders.
- Add, edit, and delete products.
- Product image URL support and local upload storage under `uploads/products`.
- Order transitions from confirmed to processing and shipped.
- Seller report generation and report listing.

### Administrator

- Dashboard counts for users, sellers, and orders.
- User and seller listing.
- Seller approval and rejection.
- Order monitoring.
- System report generation and listing.

### Application Services

- Product creation/update also creates or updates a one-to-one `Inventory` record.
- Active products are separated from seller product management through repository queries.
- Order items preserve the product price at the time of order.
- Order status changes are published through an `OrderEventPublisher`.
- Coupons are seeded and have active/minimum-order validation and percentage discount calculation services.

## Architecture

The project uses a conventional layered MVC architecture within one deployable application:

```mermaid
flowchart LR
    Browser[Browser] --> Controllers[Spring MVC Controllers]
    Controllers --> Services[Application Services]
    Services --> Repositories[Spring Data JPA Repositories]
    Repositories --> H2[(H2 in-memory database)]
    Controllers --> Views[Thymeleaf templates]
    Views --> Browser
    Seller[Seller multipart upload] --> Storage[uploads/products]
    Storage --> Browser
    Services --> Patterns[Payment and order-event pattern classes]
```

The browser submits form requests to controllers. Controllers resolve the authenticated user where needed and delegate business operations to services. Repositories use JPA mappings to read and write H2. Thymeleaf renders the resulting model into HTML. Uploaded product files are stored on the local filesystem and exposed through the `/uploads/**` resource handler.

## System Design

- **Layering:** controllers handle HTTP and view selection; services handle workflows; repositories handle persistence; models map to database tables.
- **User inheritance:** `User` is the abstract JPA root using `SINGLE_TABLE` inheritance and the `dtype` discriminator. `Customer`, `Seller`, and `Admin` share the `app_user` table.
- **Order lifecycle:** an order is created from the customer's cart, its items copy the current product prices, the cart is cleared, and the user is sent to checkout. Seller actions move status through processing and shipped; cancellation sets `CANCELLED`.
- **Payment design:** `PaymentFactory` selects a `PaymentStrategy` implementation for `UPI`, `CARD`, or `COD`. These implementations currently simulate successful processing and create a persisted payment record with a generated transaction ID.
- **Event design:** `OrderService` publishes status changes through `OrderEventPublisher`. The repository contains an `EmailNotificationObserver` implementation, but it is not registered with the publisher by the current application wiring.
- **Storage:** the default H2 URL is in-memory with `DB_CLOSE_DELAY=-1`, so data survives while the process is running but is recreated from `data.sql` after restart.

## How It Works

### Customer order flow

1. A customer opens `/products` or the public home page and selects an active product.
2. The customer submits `/cart/add` with a product ID and quantity.
3. `CartService` finds or creates the cart item and calculates the cart total from product price and quantity.
4. The customer submits a shipping address to `/orders/place`.
5. `OrderService` creates an order and order items, stores the price-at-order value, and clears the cart.
6. The application redirects to `/payment/checkout/{orderId}`.
7. The selected payment strategy simulates processing and `PaymentService` persists a payment record.
8. The order is marked `CONFIRMED`, and the success page is rendered.
9. The customer can view the order, cancel it, or add a review for a product.

### Seller product flow

1. A seller registers or signs in and opens the seller dashboard.
2. The seller submits product details, an image URL, or an image file.
3. `ImageStorageService` stores uploaded files with generated UUID filenames; the selected path is saved in `Product.imageUrl`.
4. `ProductService` persists the product and creates/updates its inventory record.
5. The product appears in seller management and, when active, in public browsing.

## Technology Stack

| Technology | Version / configuration | Purpose |
|---|---|---|
| Java | 17 | Application language and runtime target |
| Spring Boot | 3.2.5 | Application bootstrapping and dependency management |
| Spring MVC | Via `spring-boot-starter-web` | Controllers and HTTP request handling |
| Thymeleaf | Via `spring-boot-starter-thymeleaf` | Server-side HTML rendering |
| Spring Security | Via `spring-boot-starter-security` | Form login, BCrypt, and role authorization |
| Spring Data JPA | Via `spring-boot-starter-data-jpa` | Repository abstraction and ORM persistence |
| Hibernate | Managed by Spring Boot | JPA implementation |
| H2 | Runtime dependency | Development and demo database |
| Jakarta Bean Validation | Via `spring-boot-starter-validation` | Validation dependency available to the application |
| Bootstrap | 5.3.0 CDN links in templates | UI styling and responsive layout |
| Maven | Project build tool | Compilation, testing, and Spring Boot execution |

## Repository Structure

```text
.
├── pom.xml                              # Maven build and dependencies
├── src/main/java/com/ooad/ecommerce/
│   ├── MultivendorEcommerceApplication.java
│   ├── config/                           # Security, MVC resources, exception handling
│   ├── controller/                       # Web request handlers and view routes
│   ├── enums/                            # Order, payment, seller, and delivery states
│   ├── model/                            # JPA entities and relationships
│   ├── pattern/                          # Factory, Strategy, Observer, Singleton examples
│   ├── repository/                       # Spring Data JPA repositories
│   └── service/                          # Application and domain workflows
├── src/main/resources/
│   ├── application.properties            # Runtime, H2, upload, and logging settings
│   ├── data.sql                          # Seed users, products, inventory, carts, wishlists, coupons
│   ├── static/images/products/            # Seeded product SVG assets
│   └── templates/                         # Thymeleaf pages for auth, customer, seller, admin, and payment
├── uploads/products/                     # Runtime product uploads
├── DEMO_CHECKLIST.md                     # Manual evaluation flow
├── H2_CONSOLE_GUIDE.md                   # H2 inspection instructions
├── PROJECT_REVIEW_GUIDE.md               # Project review notes
└── PROJECT_VIVA_CHEAT_SHEET.md           # Interview/evaluation notes
```

## Prerequisites

- JDK 17 or a compatible Java 17 installation.
- Apache Maven 3.6+ with network access for dependency resolution.
- A browser for the web UI. No external database or API key is required for the default configuration.

## Installation

### 1. Clone and enter the repository

```bash
git clone <repository-url>
cd Multi-Vendor-E-Commerce-Management-System
```

The repository URL is not encoded in the project files, so replace `<repository-url>` with the actual remote URL.

### 2. Build the application

```bash
mvn clean install
```

To skip the test phase when producing a demonstration build:

```bash
mvn clean install -DskipTests
```

### 3. Start the application

```bash
mvn spring-boot:run
```

The application listens on `http://localhost:8080` by default.

## Configuration

Configuration is currently stored in `src/main/resources/application.properties`; the application does not define environment-variable placeholders.

| Property | Default | Purpose |
|---|---|---|
| `server.port` | `8080` | HTTP port |
| `spring.datasource.url` | `jdbc:h2:mem:ecommercedb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE` | H2 in-memory database |
| `spring.datasource.username` | `sa` | H2 username |
| `spring.datasource.password` | empty | H2 password |
| `spring.h2.console.path` | `/h2-console` | H2 browser console path |
| `app.upload.dir` | `uploads` | Root directory for uploaded product files |
| `spring.servlet.multipart.max-file-size` | `10MB` | Maximum individual upload |
| `spring.servlet.multipart.max-request-size` | `10MB` | Maximum multipart request |
| `spring.jpa.hibernate.ddl-auto` | `create-drop` | Recreate schema at startup/shutdown |
| `spring.sql.init.mode` | `always` | Execute `data.sql` on startup |
| `logging.level.com.ooad` | `INFO` | Application package logging level |

## Database

The default database is H2 in-memory. Hibernate creates the schema from the JPA entities, then Spring SQL initialization runs `data.sql`. The schema is therefore suitable for demos and local development, not persistent production storage.

| Entity / table | Purpose |
|---|---|
| `User` / `app_user` | Shared admin, seller, and customer account table using single-table inheritance |
| `Product` / `product` | Seller-owned catalog items and active/stock/image fields |
| `Inventory` / `inventory` | One-to-one stock quantity and reorder level |
| `Cart`, `CartItem` | Customer cart and line items |
| `Order`, `OrderItem` | Order header, shipping address, status, and price snapshots |
| `Payment` | Payment type, status, amount, transaction ID, and order link |
| `Shipment` | Tracking number and delivery status model |
| `Review` | Customer rating/comment for a product |
| `Wishlist` | Customer-to-product saved items through `wishlist_product` |
| `Coupon` | Active percentage discounts and minimum order values |
| `Notification` | Recipient, message, read state, and creation timestamp |
| `Report` | Seller or system report records |

### Seeded accounts

All seeded accounts use the BCrypt representation of `password123` from `data.sql`.

| Role | Email | Password | Initial state |
|---|---|---|---|
| Admin | `admin@store.com` | `password123` | Platform administrator |
| Seller | `seller1@store.com` | `password123` | `APPROVED` |
| Seller | `seller2@store.com` | `password123` | `PENDING` |
| Customer | `alice@example.com` | `password123` | Customer |
| Customer | `bob@example.com` | `password123` | Customer |

### H2 console

With the application running, open `http://localhost:8080/h2-console` and use:

```text
JDBC URL: jdbc:h2:mem:ecommercedb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
User Name: sa
Password:   (leave blank)
```

The H2 console is enabled for development inspection and is not a production database administration design.

## API Documentation

This application exposes HTML form routes, not a JSON REST API. The main routes are below; GET routes generally return Thymeleaf views and POST routes perform a form action before redirecting.

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| GET | `/` | Public | Home page with active products |
| GET | `/login` | Public | Login page |
| GET / POST | `/register` | Public | Registration form and customer/seller registration |
| GET | `/products` | Public | Active product catalog |
| GET | `/products/{id}` | Public | Product details and reviews |
| GET | `/cart` | Customer | View cart and total |
| POST | `/cart/add` | Customer | Add or increase a cart item |
| POST | `/cart/remove/{cartItemId}` | Customer | Remove a cart item |
| GET | `/orders` | Customer | Customer order history |
| GET | `/orders/{id}` | Authenticated | Order detail |
| POST | `/orders/place` | Customer | Create an order from the cart |
| POST | `/orders/cancel/{id}` | Customer | Set an order to `CANCELLED` |
| GET | `/payment/checkout/{orderId}` | Customer | Checkout view |
| POST | `/payment/process` | Customer | Simulate selected payment and confirm order |
| GET | `/payment/success` | Authenticated | Payment result view |
| POST | `/reviews/add` | Customer | Add a product review |
| GET | `/wishlist` | Customer | View wishlist |
| POST | `/wishlist/add/{productId}` | Customer | Save a product |
| POST | `/wishlist/remove/{productId}` | Customer | Remove a saved product |
| GET | `/seller/dashboard` | Seller | Seller overview |
| GET / POST | `/seller/products`, `/seller/products/add` | Seller | List and add products |
| GET / POST | `/seller/products/{id}/edit` | Seller | Edit a product |
| POST | `/seller/products/{id}/delete` | Seller | Delete a product |
| GET | `/seller/orders` | Seller | Seller order list |
| POST | `/seller/orders/{id}/confirm` | Seller | Set order to `PROCESSING` |
| POST | `/seller/orders/{id}/ship` | Seller | Set order to `SHIPPED` |
| GET / POST | `/seller/reports`, `/seller/reports/generate` | Seller | View and generate reports |
| GET | `/admin/dashboard`, `/admin/users`, `/admin/sellers`, `/admin/orders`, `/admin/reports` | Admin | Platform administration views |
| POST | `/admin/sellers/{id}/approve` or `/reject` | Admin | Change seller approval state |
| POST | `/admin/reports/generate` | Admin | Generate a system report |
| GET | `/h2-console` | Public | Development H2 console |

## User Interface

The UI is made of Thymeleaf templates styled with Bootstrap 5.3.0 CDN assets. Main screens include:

- Public home, login, registration, product browse, and product detail pages.
- Customer dashboard, profile, cart, wishlist, order list/detail, checkout, and payment success pages.
- Seller dashboard, product list/add/edit, order management, and reports pages.
- Admin dashboard, user list, seller approval, order monitoring, and reports pages.
- A custom `error.html` page for handled application errors.

## Screenshots

No screenshot files are included in the repository. The most useful additions for a portfolio presentation would be:

1. The public catalog or home page showing seeded products.
2. The customer cart-to-checkout workflow.
3. The seller product management page with an uploaded image.
4. The admin seller approval or dashboard page.

## Usage / Running the Application

Start the application with:

```bash
mvn spring-boot:run
```

Then open:

```text
http://localhost:8080/
```

A representative demo path is:

1. Sign in as `alice@example.com` with `password123`.
2. Browse `/products` and add an item to the cart.
3. Submit a shipping address from the cart.
4. Select `UPI`, `CARD`, or `COD` at checkout.
5. Confirm the order success page, then view `/orders`.
6. Sign in as `seller1@store.com` to inspect seller order and product management.
7. Sign in as `admin@store.com` to approve/reject sellers and inspect platform reports.

## Example / Demo

The seeded catalog contains five active products: wireless headphones, running shoes, a silk saree, a backpack, and a smartwatch. Seeded coupons include `WELCOME10`, `SAVE20`, and `FLAT50`.

Example checkout selection:

```text
Payment type: UPI
Order state after processing: CONFIRMED
Payment state: SUCCESS
Transaction ID: generated as TXN-<UUID>
```

Payment classes currently simulate success; they do not connect to a bank, card processor, UPI provider, or COD carrier.

## Testing

Automated tests are not currently included in the repository. Running `mvn test` compiles the 79 application source files and completes successfully, but Maven reports no test sources to compile or execute.

For manual verification, use [DEMO_CHECKLIST.md](DEMO_CHECKLIST.md), which covers startup, authentication, customer, seller, admin, image upload, H2, and access-control flows.

## Error Handling / Logging

- `GlobalExceptionHandler` maps selected bad requests, multipart failures, and data-integrity failures to HTTP 400.
- Other uncaught controller exceptions are logged at error level and rendered through `error.html` with request path, status, message, exception class, and stack trace details.
- Application package logging is configured at `INFO`.
- Product upload failures are converted to runtime exceptions and handled by the global exception handler.

## Security

- Spring Security form login uses email as the username field and `/login` as the processing route.
- Customer and seller registration passwords are encoded with `BCryptPasswordEncoder` before persistence.
- Authorization is role-based: `/admin/**` requires `ROLE_ADMIN`, `/seller/**` requires `ROLE_SELLER`, and customer routes require `ROLE_CUSTOMER`.
- Public routes include the home page, login, registration, product browsing, H2 console, static images, and uploaded images.
- Logout is available at `/logout` and redirects to `/`.

Important limitations in the current security configuration: CSRF protection is disabled, the H2 console and detailed error information are publicly exposed for development, and the application does not provide environment-based secret management or HTTPS configuration.

## Performance / Reliability

The implementation is a single-node, synchronous MVC application. It uses Spring Data repository queries, lazy/eager JPA mappings as defined by the entities, local filesystem uploads, and no cache, queue, background worker, retry policy, or external monitoring. There are no benchmark claims for this project.

## Limitations

- H2 is configured as an in-memory database with `create-drop`; runtime data is lost after a full application restart.
- Payment methods are simulations that always return success; no real payment gateway is integrated.
- Image storage is local to the application filesystem and has no cloud storage, content validation, or cleanup workflow.
- CSRF is disabled and the H2 console is publicly permitted, so the default configuration is for development/demo use.
- The Observer publisher has an observer implementation, but the current code does not subscribe `EmailNotificationObserver` during application startup; order status notifications therefore are not wired end to end.
- The payment controller calculates a coupon discount but does not apply the reduced amount to the order or payment record.
- Shipment service and shipment entities exist, but there is no controller route exposing shipment creation or delivery-status management in the current UI.
- There are no automated unit, integration, or end-to-end tests.
- Configuration is file-based rather than environment-driven, and the default error page includes exception/stack-trace details.
- The application is a single deployable process and does not include Docker, CI/CD, production database migrations, or deployment manifests.

## Future Improvements

- Add environment-specific configuration and move credentials, database URLs, and security settings out of source-controlled properties.
- Replace H2 with a persistent production database and add schema migrations.
- Integrate a real payment provider with verification, failure handling, and idempotency.
- Wire the observer lifecycle into Spring configuration and add a real email/notification adapter.
- Apply and persist coupon discounts consistently, with validation feedback in the checkout UI.
- Add authorization checks ensuring users can only access their own orders and sellers can only mutate their own products/orders.
- Add CSRF protection, secure H2/admin exposure, upload MIME/size validation, HTTPS, and production error redaction.
- Add automated unit, repository, controller, and end-to-end tests, plus CI build verification.
- Expose shipment workflows and persist inventory changes during order placement.
- Add production deployment documentation, containerization, health checks, and monitoring.

## Interview Talking Points

### Architecture

- Single-process Spring MVC application using controller-service-repository layering.
- Thymeleaf server-side rendering avoids a separate frontend build and API gateway.
- JPA entity relationships model marketplace users, products, carts, orders, payments, and reports.

### Object-Oriented Design

- `User` uses JPA single-table inheritance for customer, seller, and admin roles.
- `PaymentFactory` centralizes payment strategy selection.
- `PaymentStrategy` makes UPI, card, and COD algorithms interchangeable.
- `OrderEventPublisher` and `OrderObserver` demonstrate decoupled order-status events.
- `DatabaseConfig` demonstrates a manually implemented synchronized Singleton, although runtime datasource configuration is provided separately by Spring Boot properties.

### Backend and Database

- Services own workflow rules such as order creation, seller approval, product inventory setup, and cart totals.
- Repositories use Spring Data derived queries such as active-product, seller, customer, and coupon lookups.
- `OrderItem.priceAtOrder` preserves historical pricing independently of later product changes.
- `data.sql` makes the application immediately demonstrable without an external database.

### Security and Reliability

- BCrypt is used for registered and seeded user passwords.
- URL authorization is configured per role in `SecurityConfig`.
- Multipart files are stored under a configured local directory and exposed through a dedicated resource handler.
- `ControllerAdvice` provides consistent custom error responses, while its development-oriented trace output is a deliberate area for hardening.

### Design Trade-offs and Challenges

- H2 and `create-drop` reduce setup friction for evaluation but sacrifice persistence.
- Simulated payment strategies demonstrate extensibility without claiming a real payment integration.
- Server-rendered templates simplify deployment but do not provide a public REST API for other clients.
- The current code demonstrates extensible patterns while leaving event wiring, coupon persistence, shipment routes, and production hardening as follow-up work.

## License

No license file is currently included.
