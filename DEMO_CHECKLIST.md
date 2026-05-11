# MultiVendor E-Commerce Demo Checklist

Use this checklist to verify the application before evaluation. Each item includes what to test and what you should expect.

## 1. Start-Up Checks

- [ ] Build the project successfully with `mvn clean install -DskipTests`.
  - Expected: `BUILD SUCCESS` and JAR created in `target/`.
- [ ] Start the application with `mvn spring-boot:run`.
  - Expected: Tomcat starts on port `8080` and application reaches `Started MultivendorEcommerceApplication`.
- [ ] Open the home page at `http://localhost:8080/`.
  - Expected: Landing page loads with featured products.
- [ ] Open the H2 console at `http://localhost:8080/h2-console`.
  - Expected: Login page opens and accepts the configured database URL.

## 2. H2 Console Checks

- [ ] Log in to H2 console using the correct connection details.
  - JDBC URL: `jdbc:h2:mem:ecommercedb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`
  - User name: `sa`
  - Password: leave blank
  - Expected: Console connects and shows the database tables.
- [ ] Verify seeded tables exist.
  - Expected: Tables such as `app_user`, `product`, `inventory`, `cart`, `wishlist`, `coupon` are visible.
- [ ] Verify seeded data exists.
  - Expected: Default admin, sellers, customers, products, coupons, carts, and wishlists are present.

## 3. Authentication Checks

- [ ] Log in as admin.
  - Email: `admin@store.com`
  - Password: `password123`
  - Expected: Login succeeds and admin-related links are visible.
- [ ] Log in as seller.
  - Email: `seller1@store.com`
  - Password: `password123`
  - Expected: Login succeeds and seller dashboard is available.
- [ ] Log in as customer.
  - Email: `alice@example.com`
  - Password: `password123`
  - Expected: Login succeeds and customer actions like cart and wishlist are available.
- [ ] Log out and verify logout works.
  - Expected: You return to the public home page.
- [ ] Try a wrong password once.
  - Expected: Login fails with an invalid credentials message.

## 4. Registration Checks

- [ ] Open the registration page at `http://localhost:8080/register`.
  - Expected: Registration form is visible.
- [ ] Register a new customer account.
  - Expected: New account is created and redirected to login.
- [ ] Register a new seller account.
  - Expected: New seller is created with pending status.
- [ ] Log in using the newly registered customer account.
  - Expected: Login succeeds.
- [ ] Restart the app and verify behavior of newly registered users.
  - Expected: Default seeded users reappear on restart; runtime-created data may be lost because H2 is in-memory.

## 5. Public Product Browsing Checks

- [ ] View featured products on the home page.
  - Expected: Product cards are shown with image, name, price, and detail button.
- [ ] Open `/products`.
  - Expected: All active products are listed.
- [ ] Open a product detail page.
  - Expected: Image, description, category, stock, reviews, cart button, and wishlist button are visible.
- [ ] Check image fallback behavior.
  - Expected: If a product has no image, a placeholder appears instead of a broken image.

## 6. Seller Dashboard Checks

- [ ] Log in as seller and open `/seller/dashboard`.
  - Expected: Seller dashboard loads with seller details, products, and orders.
- [ ] Open seller product management at `/seller/products`.
  - Expected: Seller sees their products only.
- [ ] Confirm product thumbnails are visible in seller product list.
  - Expected: Images or placeholder thumbnails appear.

## 7. Seller Product Add/Edit Checks

- [ ] Open `Add Product` page from seller panel.
  - Expected: Add form shows product fields plus image upload and image URL fields.
- [ ] Add a product using image upload.
  - Expected: Image is stored in the local upload folder and appears on product cards.
- [ ] Add a product using image URL.
  - Expected: URL image is saved and displayed.
- [ ] Add a product without image.
  - Expected: Placeholder image is used.
- [ ] Edit an existing product and replace its image.
  - Expected: New image appears after save.
- [ ] Edit a product and keep the existing image.
  - Expected: Existing image remains unchanged.
- [ ] Delete a product.
  - Expected: Product disappears from seller listing and should no longer show in public browse if removed.

## 8. Customer Cart Checks

- [ ] Add a product to cart from product detail or browse page.
  - Expected: Item appears in cart and quantity is tracked.
- [ ] Increase quantity where supported.
  - Expected: Cart total updates correctly.
- [ ] Remove an item from cart.
  - Expected: Item disappears and total recalculates.
- [ ] Open `/cart` as customer.
  - Expected: Cart page shows current items, quantities, and total.

## 9. Order Flow Checks

- [ ] Place an order from cart.
  - Expected: Order is created and cart items move into an order.
- [ ] Open customer orders page.
  - Expected: Order history appears.
- [ ] Open order detail page.
  - Expected: Order items, totals, and status are shown.
- [ ] Cancel an eligible order.
  - Expected: Status changes to cancelled if supported by the flow.

## 10. Payment Checks

- [ ] Open checkout for an order.
  - Expected: Payment page loads.
- [ ] Select UPI payment.
  - Expected: Payment processes and success page appears.
- [ ] Select card payment.
  - Expected: Payment processes and success page appears.
- [ ] Select cash on delivery where supported.
  - Expected: Payment records correctly.
- [ ] Apply a valid coupon code.
  - Expected: Discount is applied if minimum order value is satisfied.
- [ ] Apply an invalid coupon code.
  - Expected: Coupon is rejected or ignored.

## 11. Wishlist Checks

- [ ] Add a product to wishlist from product detail.
  - Expected: Product appears in wishlist.
- [ ] Open `/wishlist`.
  - Expected: Wishlist shows saved products.
- [ ] Remove a product from wishlist.
  - Expected: Product disappears from wishlist.

## 12. Review Checks

- [ ] Submit a review for a product as customer.
  - Expected: Review appears on the product detail page.
- [ ] Verify rating and comment display.
  - Expected: Customer name, star rating, and comment are visible.

## 13. Seller Order Handling Checks

- [ ] Open seller orders page.
  - Expected: Seller sees orders linked to their products.
- [ ] Confirm an order.
  - Expected: Order status changes to processing.
- [ ] Ship an order.
  - Expected: Order status changes to shipped.

## 14. Admin Checks

- [ ] Log in as admin and open `/admin/dashboard`.
  - Expected: Admin dashboard loads.
- [ ] Open user management page.
  - Expected: All users are listed.
- [ ] Open seller management page.
  - Expected: Sellers and their statuses are listed.
- [ ] Approve a pending seller.
  - Expected: Seller status changes to approved.
- [ ] Reject a seller.
  - Expected: Seller status changes to rejected.
- [ ] Open admin reports page.
  - Expected: Reports are visible.

## 15. Design Pattern Checks

- [ ] Verify Singleton pattern class exists and is used.
  - Expected: `DatabaseConfig` is present and not duplicated.
- [ ] Verify Factory pattern is used for payments.
  - Expected: Payment strategy is chosen through `PaymentFactory`.
- [ ] Verify Strategy pattern is used for payment types.
  - Expected: UPI, card, and COD processing behave through separate strategy classes.
- [ ] Verify Observer pattern is triggered on order updates.
  - Expected: Notifications are created/sent when order status changes.

## 16. File and Image Storage Checks

- [ ] Upload a product image and verify the file appears in the local `uploads/products` folder.
  - Expected: A new image file is created there.
- [ ] Refresh the browser after upload.
  - Expected: Uploaded image still displays.
- [ ] Restart the app and verify uploaded files remain on disk.
  - Expected: Files remain unless the upload folder is manually deleted.

## 17. Security and Access Checks

- [ ] Try opening admin pages while logged in as seller or customer.
  - Expected: Access is denied.
- [ ] Try opening seller pages while logged in as customer.
  - Expected: Access is denied.
- [ ] Try opening customer-only pages while not logged in.
  - Expected: Redirect to login.
- [ ] Confirm public pages remain accessible without login.
  - Expected: Home, products, login, register, and H2 console access behave as configured.

## 18. Restart and Persistence Checks

- [ ] Close the browser only and keep the app running.
  - Expected: No re-registration is needed; the app session may require re-login.
- [ ] Stop the app and start it again.
  - Expected: Seeded data returns from `data.sql`.
- [ ] Check whether newly registered users are still present after restart.
  - Expected: With H2 in-memory, runtime-created users are usually lost after a full restart.

## 19. Final Demo Readiness Checks

- [ ] Run through one full flow as customer.
  - Expected: Browse -> add to cart -> place order -> pay -> review.
- [ ] Run through one full flow as seller.
  - Expected: Add product -> upload image -> view orders -> update order status.
- [ ] Run through one admin flow.
  - Expected: Approve seller -> inspect reports -> manage users.
- [ ] Confirm the app starts cleanly with no startup errors.
  - Expected: No SQL, port, or template errors.

## Quick Demo Credentials

- Admin: `admin@store.com` / `password123`
- Seller: `seller1@store.com` / `password123`
- Seller: `seller2@store.com` / `password123`
- Customer: `alice@example.com` / `password123`
- Customer: `bob@example.com` / `password123`

## Quick H2 Credentials

- JDBC URL: `jdbc:h2:mem:ecommercedb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`
- User name: `sa`
- Password: blank
