# MultiVendor E-Commerce Project Review Guide

This file is a revision tool for the full codebase. It summarizes the principles, features, and major code files so you can explain the project clearly in an evaluation.

## 1. Project Idea

The application is a Spring Boot multi-vendor e-commerce system where:
- customers browse products, manage cart and wishlist, place orders, pay, and review products
- sellers add and manage products, track orders, and generate reports
- admins manage sellers, users, orders, and system reports

## 2. Tech Stack

- Java 17
- Spring Boot 3.2.5
- Spring MVC
- Spring Security
- Spring Data JPA
- Thymeleaf
- H2 in-memory database
- Bootstrap 5
- Maven

## 3. Architectural Principles Used

### 3.1 Layered Architecture

The app follows a controller-service-repository-model structure.

Flow:
- Controller receives HTTP request
- Service contains business logic
- Repository talks to database
- Model maps to database tables
- Thymeleaf renders HTML pages

Why it matters:
- separation of concerns
- easier debugging
- easier testing and maintenance

### 3.2 Single Responsibility Principle

Examples:
- `UserService` handles authentication-related user lookup
- `ProductService` handles product creation and update logic
- `OrderService` handles order lifecycle
- `PaymentService` handles payment processing

### 3.3 DRY Principle

Repeated business logic is centralized in services instead of duplicated in controllers.

### 3.4 Security Principle

Role-based access control is enforced through Spring Security:
- customer-only routes
- seller-only routes
- admin-only routes
- public routes for home, login, register, products, H2 console, uploaded images

## 4. Design Patterns Used

### 4.1 Singleton Pattern

File:
- [src/main/java/com/ooad/ecommerce/pattern/singleton/DatabaseConfig.java](src/main/java/com/ooad/ecommerce/pattern/singleton/DatabaseConfig.java)

What it does:
- keeps one shared database configuration instance
- exposes `getInstance()`

Why it is used:
- demonstrates the Singleton pattern from the README
- centralizes database configuration values

### 4.2 Factory Pattern

Files:
- `PaymentFactory`
- `PaymentMethod`

What it does:
- creates the correct payment strategy for a selected payment type

Why it is used:
- decouples payment selection from payment execution

### 4.3 Strategy Pattern

Files:
- `PaymentStrategy`
- `UpiPayment`
- `CardPayment`
- `CodPayment`

What it does:
- each payment method has its own algorithm
- the active strategy is chosen dynamically

Why it is used:
- allows easy extension of payment methods

### 4.4 Observer Pattern

Files:
- `OrderObserver`
- `OrderEventPublisher`
- `EmailNotificationObserver`

What it does:
- order status changes trigger notification logic
- observers react without tight coupling to the order service

Why it is used:
- decoupled event notification design

## 5. Core Domain Model

### 5.1 User Hierarchy

Base file:
- [src/main/java/com/ooad/ecommerce/model/User.java](src/main/java/com/ooad/ecommerce/model/User.java)

Subclasses:
- `Customer`
- `Seller`
- `Admin`

Concepts:
- single-table inheritance
- discriminator column for user type
- one shared `app_user` table

### 5.2 Customer

File:
- [src/main/java/com/ooad/ecommerce/model/Customer.java](src/main/java/com/ooad/ecommerce/model/Customer.java)

Responsibilities:
- cart ownership
- wishlist ownership
- orders
- reviews

### 5.3 Seller

File:
- [src/main/java/com/ooad/ecommerce/model/Seller.java](src/main/java/com/ooad/ecommerce/model/Seller.java)

Responsibilities:
- products
- seller approval status
- seller reports

### 5.4 Product

File:
- [src/main/java/com/ooad/ecommerce/model/Product.java](src/main/java/com/ooad/ecommerce/model/Product.java)

Important fields:
- name
- description
- price
- stock
- category
- imageUrl
- active
- seller

Why it matters:
- this is the main product catalog entity
- supports image upload and display

### 5.5 Inventory

File:
- [src/main/java/com/ooad/ecommerce/model/Inventory.java](src/main/java/com/ooad/ecommerce/model/Inventory.java)

Responsibilities:
- track stock quantity
- store reorder level
- connect one-to-one with product

### 5.6 Cart and CartItem

Files:
- `Cart`
- `CartItem`

Responsibilities:
- customer shopping cart
- quantity and subtotal management

### 5.7 Order and OrderItem

Files:
- `Order`
- `OrderItem`

Responsibilities:
- order summary
- list of purchased items
- total amount
- shipping address
- order status

### 5.8 Payment

File:
- `Payment`

Responsibilities:
- payment type
- payment status
- transaction tracking
- one-to-one order relation

### 5.9 Shipment

File:
- `Shipment`

Responsibilities:
- delivery tracking
- delivery status progression

### 5.10 Review

File:
- `Review`

Responsibilities:
- rating
- comment
- customer feedback for products

### 5.11 Notification

File:
- `Notification`

Responsibilities:
- system messages
- user alerts
- order-related notifications

### 5.12 Report

File:
- `Report`

Responsibilities:
- seller or system report content
- generated date

### 5.13 Wishlist

File:
- `Wishlist`

Responsibilities:
- customer favorite products
- many-to-many with products

### 5.14 Coupon

File:
- `Coupon`

Responsibilities:
- discount code
- percent discount
- minimum order value
- active flag

## 6. Repository Layer Summary

Repositories are Spring Data JPA interfaces. They provide CRUD operations and custom lookup methods.

Important repositories:
- `UserRepository` for login lookup by email
- `CustomerRepository` for customer-specific queries
- `SellerRepository` for seller lookup and seller status filtering
- `ProductRepository` for active products and seller products
- `CartRepository` and `CartItemRepository` for cart data
- `OrderRepository` and `OrderItemRepository` for order data
- `PaymentRepository`
- `ShipmentRepository`
- `ReviewRepository`
- `NotificationRepository`
- `ReportRepository`
- `WishlistRepository`
- `CouponRepository`

## 7. Service Layer Summary

### 7.1 UserService

File:
- [src/main/java/com/ooad/ecommerce/service/UserService.java](src/main/java/com/ooad/ecommerce/service/UserService.java)

What it does:
- implements `UserDetailsService`
- loads user by email for Spring Security
- provides user lookup methods

### 7.2 CustomerService

What it does:
- customer registration
- password encoding
- auto-creation of cart and wishlist

### 7.3 SellerService

What it does:
- seller registration
- pending approval status
- approve/reject seller workflow

### 7.4 ProductService

What it does:
- add/update/delete products
- create inventory row for new products
- manage active product queries

### 7.5 CartService

What it does:
- add item to cart
- remove item from cart
- clear cart
- calculate cart total

### 7.6 OrderService

What it does:
- create order from cart
- update order status
- cancel order
- publish order events

### 7.7 PaymentService

What it does:
- process payment using factory + strategy
- link payment to order

### 7.8 ShipmentService

What it does:
- create shipment record
- update delivery status

### 7.9 ReviewService

What it does:
- add and fetch product reviews

### 7.10 NotificationService

What it does:
- store notifications and manage read status

### 7.11 ReportService

What it does:
- create and fetch reports

### 7.12 WishlistService

What it does:
- manage customer wishlist items

### 7.13 CouponService

What it does:
- load coupon by code
- calculate discount
- validate coupon rules

### 7.14 AdminService

File:
- [src/main/java/com/ooad/ecommerce/service/AdminService.java](src/main/java/com/ooad/ecommerce/service/AdminService.java)

What it does:
- get all users
- get all sellers
- get all orders
- get all reports
- generate system reports

## 8. Controller Layer Summary

### 8.1 AuthController

File:
- [src/main/java/com/ooad/ecommerce/controller/AuthController.java](src/main/java/com/ooad/ecommerce/controller/AuthController.java)

Routes:
- `/login`
- `/register`

Purpose:
- handles login and registration pages
- routes customers and sellers to the correct service

### 8.2 HomeController

Purpose:
- serves landing page
- shows featured products

### 8.3 ProductController

Purpose:
- browse products
- product detail page

### 8.4 CustomerController

Purpose:
- customer dashboard and profile

### 8.5 CartController

File:
- [src/main/java/com/ooad/ecommerce/controller/CartController.java](src/main/java/com/ooad/ecommerce/controller/CartController.java)

Routes:
- `/cart`
- `/cart/add`
- `/cart/remove/{id}`

### 8.6 OrderController

File:
- [src/main/java/com/ooad/ecommerce/controller/OrderController.java](src/main/java/com/ooad/ecommerce/controller/OrderController.java)

Routes:
- `/orders`
- `/orders/{id}`
- `/orders/place`
- `/orders/cancel/{id}`

### 8.7 PaymentController

File:
- [src/main/java/com/ooad/ecommerce/controller/PaymentController.java](src/main/java/com/ooad/ecommerce/controller/PaymentController.java)

Routes:
- `/payment/checkout/{orderId}`
- `/payment/process`
- `/payment/success`

### 8.8 SellerController

File:
- [src/main/java/com/ooad/ecommerce/controller/SellerController.java](src/main/java/com/ooad/ecommerce/controller/SellerController.java)

Routes:
- `/seller/dashboard`
- `/seller/products`
- `/seller/products/add`
- `/seller/products/{id}/edit`
- `/seller/orders`
- `/seller/reports`

Features:
- product add/edit/delete
- image upload and image URL support
- seller order handling
- seller report generation

### 8.9 AdminController

File:
- [src/main/java/com/ooad/ecommerce/controller/AdminController.java](src/main/java/com/ooad/ecommerce/controller/AdminController.java)

Routes:
- `/admin/dashboard`
- `/admin/users`
- `/admin/sellers`
- `/admin/orders`
- `/admin/reports`

Features:
- seller approval/rejection
- user monitoring
- system report monitoring

### 8.10 WishlistController and ReviewController

Purpose:
- add/remove wishlist products
- submit reviews

## 9. UI / Thymeleaf Pages Summary

### Auth pages
- login page
- register page

### Home and browse pages
- landing page
- product browse page
- product detail page

### Customer pages
- dashboard
- cart
- orders
- order detail
- wishlist
- profile

### Seller pages
- dashboard
- products list
- add product
- edit product
- orders
- reports

### Admin pages
- dashboard
- sellers
- users
- orders
- reports

### Payment pages
- checkout
- success

## 10. Image Handling Summary

Two image approaches are supported:

### A. Seeded demo product images

Stored as local static assets:
- `src/main/resources/static/images/products/...`

Used by the seed data in `data.sql`.

### B. Seller-uploaded product images

Stored on disk in:
- `uploads/products`

URL saved in database:
- `/uploads/products/<generated-file>`

Why this matters:
- demo products show images immediately
- sellers can upload their own images for custom products

## 11. Database and Seed Data Summary

### H2 configuration
- in-memory database
- no external setup required
- data re-seeded on startup

### Seeded data
- admin user
- seller users
- customer users
- sample products
- sample carts and wishlists
- sample coupons

### ID handling
- seeded rows use fixed IDs
- runtime-generated IDs are restarted to avoid collisions

## 12. Security Summary

### Public routes
- `/`
- `/login`
- `/register`
- `/products/**`
- `/h2-console/**`
- `/images/**`
- `/uploads/**`

### Protected routes
- admin routes: `ROLE_ADMIN`
- seller routes: `ROLE_SELLER`
- customer routes: `ROLE_CUSTOMER`

### Login model
- username field is actually email
- passwords are stored encoded with BCrypt

## 13. Error Handling Summary

### Custom error arrangement
- Whitelabel disabled
- global exception handler added
- custom error page created

What it shows:
- error status
- exception type
- message
- request path
- stack trace

Why it helps:
- quicker debugging during evaluation
- no blind Whitelabel page

## 14. Important Fixes That Were Made

These are useful to remember in case the evaluator asks about debugging:

- fixed wrong package declaration in `DatabaseConfig`
- fixed data.sql duplicate insert block
- fixed H2 seed password hash mismatch
- fixed port 8080 conflicts by stopping stale process
- fixed image access by allowing `/images/**`
- fixed registration login mismatch by normalizing emails
- fixed seller add-product identity collision with seeded IDs
- fixed checkout redirect to use `/payment/checkout/{orderId}`
- fixed Thymeleaf seller template parsing problem
- added custom error page and global exception handling

## 15. Typical User Flows

### Customer flow
1. register or log in
2. browse products
3. add to cart
4. place order
5. checkout and pay
6. add review
7. manage wishlist

### Seller flow
1. log in
2. open seller dashboard
3. add product
4. upload image or use image URL
5. manage products
6. handle orders
7. generate reports

### Admin flow
1. log in
2. manage users
3. approve/reject sellers
4. view orders
5. view reports

## 16. How to Explain the Code in Evaluation

If asked to summarize the project, say:

- it is a multi-vendor e-commerce app built with Spring Boot and Thymeleaf
- it uses layered architecture
- it supports customer, seller, and admin roles
- it implements Singleton, Factory, Strategy, and Observer patterns
- it includes cart, orders, payment, wishlist, reviews, coupons, and reports
- it uses H2 for quick demo setup
- it supports seller image upload and seeded demo images
- it includes custom error handling to make debugging easier

## 17. Files to Mention First in a Demo

If the evaluator asks for code structure, start with these:
- [src/main/java/com/ooad/ecommerce/MultivendorEcommerceApplication.java](src/main/java/com/ooad/ecommerce/MultivendorEcommerceApplication.java)
- [src/main/java/com/ooad/ecommerce/config/SecurityConfig.java](src/main/java/com/ooad/ecommerce/config/SecurityConfig.java)
- [src/main/java/com/ooad/ecommerce/controller/AuthController.java](src/main/java/com/ooad/ecommerce/controller/AuthController.java)
- [src/main/java/com/ooad/ecommerce/controller/SellerController.java](src/main/java/com/ooad/ecommerce/controller/SellerController.java)
- [src/main/java/com/ooad/ecommerce/controller/AdminController.java](src/main/java/com/ooad/ecommerce/controller/AdminController.java)
- [src/main/java/com/ooad/ecommerce/service/ProductService.java](src/main/java/com/ooad/ecommerce/service/ProductService.java)
- [src/main/java/com/ooad/ecommerce/service/OrderService.java](src/main/java/com/ooad/ecommerce/service/OrderService.java)
- [src/main/java/com/ooad/ecommerce/pattern/observer/OrderEventPublisher.java](src/main/java/com/ooad/ecommerce/pattern/observer/OrderEventPublisher.java)
- [src/main/java/com/ooad/ecommerce/pattern/factory/PaymentFactory.java](src/main/java/com/ooad/ecommerce/pattern/factory/PaymentFactory.java)
- [src/main/java/com/ooad/ecommerce/pattern/strategy/PaymentStrategy.java](src/main/java/com/ooad/ecommerce/pattern/strategy/PaymentStrategy.java)
- [src/main/java/com/ooad/ecommerce/pattern/singleton/DatabaseConfig.java](src/main/java/com/ooad/ecommerce/pattern/singleton/DatabaseConfig.java)

## 18. Quick Revision Prompts

Use these to test yourself:

- What is the role of `UserService`?
- Why is `DatabaseConfig` a Singleton?
- How does `PaymentFactory` choose the correct payment strategy?
- Why is `OrderEventPublisher` an Observer example?
- How does seller image upload work end-to-end?
- Why do we normalize emails during registration and login?
- Why did the checkout route need an order id?
- Why did the admin sellers page template fail before the fix?
- What is the difference between seeded product images and uploaded product images?
- Why do we use H2 in-memory for the demo?

## 19. One-Line Summary

This project is a Spring Boot multi-vendor e-commerce system with role-based access control, layered architecture, database-backed entities, four design patterns, image upload support, seeded demo data, and custom error handling for easier evaluation and debugging.
