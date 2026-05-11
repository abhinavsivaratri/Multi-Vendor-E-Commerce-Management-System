# MultiVendor E-Commerce Viva Cheat Sheet

## Core Idea
- Multi-vendor e-commerce system
- Roles: Admin, Seller, Customer
- Built with Spring Boot, Thymeleaf, Spring Security, Spring Data JPA, H2, Bootstrap

## Main Architecture
- Controller -> Service -> Repository -> Model
- Keeps responsibilities separate
- Easier to test, debug, and maintain

## Design Principles
- SRP: each service has one clear job
- DRY: shared logic moved to services
- Role-based security: different access for admin, seller, customer
- Layered architecture: request flow is organized and clean

## Design Patterns
- Singleton: `DatabaseConfig`
- Factory: `PaymentFactory`
- Strategy: `PaymentStrategy`, `UpiPayment`, `CardPayment`, `CodPayment`
- Observer: `OrderEventPublisher`, `OrderObserver`, `EmailNotificationObserver`

## Main Entities
- `User`: base class for all users
- `Customer`: cart, wishlist, orders, reviews
- `Seller`: products, reports, approval status
- `Admin`: system management
- `Product`: name, price, stock, category, imageUrl
- `Inventory`: stock tracking
- `Cart` and `CartItem`: shopping basket
- `Order` and `OrderItem`: purchase record
- `Payment`: payment details
- `Shipment`: delivery tracking
- `Review`: product feedback
- `Notification`: alerts
- `Report`: analytics
- `Wishlist`: saved products
- `Coupon`: discount code

## Important Services
- `UserService`: login lookup by email
- `CustomerService`: customer registration, cart, wishlist creation
- `SellerService`: seller registration and approval flow
- `ProductService`: add/update/delete products and inventory
- `CartService`: add/remove items and total calculation
- `OrderService`: create/cancel/update orders
- `PaymentService`: strategy-based payment processing
- `WishlistService`: wishlist management
- `CouponService`: coupon validation and discount calculation
- `AdminService`: admin counts, lists, reports

## Important Controllers
- `AuthController`: login and register
- `HomeController`: home page
- `ProductController`: product browse and detail
- `CartController`: cart actions
- `OrderController`: place/cancel orders
- `PaymentController`: checkout and payment
- `SellerController`: seller dashboard, add/edit products, orders, reports
- `AdminController`: user/seller/order/report management
- `WishlistController`: wishlist actions
- `ReviewController`: review submission

## Security
- Login uses email + password
- Passwords stored with BCrypt
- Public routes: home, login, register, products, H2, images, uploads
- Admin routes: `ROLE_ADMIN`
- Seller routes: `ROLE_SELLER`
- Customer routes: `ROLE_CUSTOMER`

## Database
- H2 in-memory database
- Auto-seeded with `data.sql`
- No external DB needed
- Seeded demo products now use local images
- Uploaded seller images saved in `uploads/products`

## Image Handling
- Seeded demo images: local static SVGs in `src/main/resources/static/images/products`
- Seller uploads: saved to disk under `uploads/products`
- Image path stored in `Product.imageUrl`

## Checkout Flow
- Cart page sends to `orders/place`
- Order is created from cart
- Redirect goes to `/payment/checkout/{orderId}`
- Payment processed through payment strategy

## Common Fixes We Made
- Fixed wrong package in `DatabaseConfig`
- Fixed data.sql duplicate insert issue
- Fixed H2 seed password hash mismatch
- Fixed port 8080 conflicts
- Fixed image access by allowing `/images/**`
- Fixed registration login mismatch by normalizing emails
- Fixed product ID collisions by restarting identity counters
- Fixed checkout redirect route
- Fixed Thymeleaf sellers page parsing
- Added custom error page and global exception handler

## Admin Seller Page
- `admin/sellers.html`
- Shows seller list, status, approve/reject buttons
- Uses simpler Thymeleaf expressions now

## Error Handling
- Whitelabel disabled
- Custom `error.html` page added
- Global exception handler shows:
  - status
  - exception class
  - message
  - path
  - stack trace

## Typical Flows
- Customer: register/login -> browse -> cart -> order -> payment -> review
- Seller: login -> add product -> upload image -> manage orders -> reports
- Admin: login -> approve sellers -> view users/orders/reports

## Quick Credentials
- Admin: `admin@store.com` / `password123`
- Seller: `seller1@store.com` / `password123`
- Customer: `alice@example.com` / `password123`
- H2 URL: `jdbc:h2:mem:ecommercedb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`
- H2 user: `sa`
- H2 password: blank

## One-Line Summary
- Spring Boot multi-vendor e-commerce app with role-based access, carts, orders, payments, wishlist, reviews, coupons, image upload, seeded demo data, and four design patterns.