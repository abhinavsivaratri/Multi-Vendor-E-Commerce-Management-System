# H2 Console Guide

This file explains how to open the H2 console, log in, inspect tables, and run SQL safely during demo and debugging.

## 1. What The H2 Console Is

- H2 Console is a browser-based database editor.
- It lets you inspect tables, rows, and relationships.
- It is not the same as app login.
- App login uses email and password.
- H2 login uses database connection values.

## 2. How To Open It

- Start the app with `mvn spring-boot:run`.
- Open `http://localhost:8080/h2-console` in the browser.
- The H2 login screen should appear.

## 3. Exact Login Values

Use these values on the H2 login page:

- JDBC URL: `jdbc:h2:mem:ecommercedb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`
- User Name: `sa`
- Password: leave blank
- Driver Class: `org.h2.Driver`

Important:
- Do not use `jdbc:h2:mem:testdb`.
- The app is configured to use `ecommercedb`.
- If you use the wrong URL, H2 will say the database was not found.

## 4. What To Expect After Login

- You will see a database editor.
- You can run SQL commands in the editor area.
- You can browse tables from the left panel.
- The seeded tables should already exist after app startup.

## 5. Main Tables You Should Know

- `app_user` - admin, seller, customer accounts
- `product` - all products
- `inventory` - stock details
- `cart` - shopping carts
- `cart_item` - cart line items
- `order` - customer orders
- `order_item` - order line items
- `payment` - payment records
- `shipment` - delivery records
- `review` - customer reviews
- `notification` - notifications
- `report` - reports
- `wishlist` - wishlist data
- `coupon` - discount codes

## 6. Safe SQL Commands To Run

### View all rows in a table
```sql
SELECT * FROM product;
SELECT * FROM app_user;
SELECT * FROM inventory;
SELECT * FROM cart;
SELECT * FROM wishlist;
SELECT * FROM coupon;
```

### Count rows
```sql
SELECT COUNT(*) FROM product;
SELECT COUNT(*) FROM app_user;
SELECT COUNT(*) FROM order;
```

### Check product images
```sql
SELECT product_id, name, image_url FROM product;
```

### Check seller accounts
```sql
SELECT user_id, name, email, role, seller_status FROM app_user WHERE role = 'SELLER';
```

### Check customer accounts
```sql
SELECT user_id, name, email, role FROM app_user WHERE role = 'CUSTOMER';
```

### Check approved sellers
```sql
SELECT user_id, name, email, seller_status FROM app_user WHERE role = 'SELLER' AND seller_status = 'APPROVED';
```

### Check cart items for a customer
```sql
SELECT * FROM cart_item;
```

### Check orders with totals
```sql
SELECT order_id, customer_id, total_amount, status, order_date FROM order;
```

## 7. Useful Debug Queries

### Find a product by name
```sql
SELECT * FROM product WHERE name LIKE '%Watch%';
```

### Find a user by email
```sql
SELECT * FROM app_user WHERE email = 'alice@example.com';
```

### Find products by seller
```sql
SELECT * FROM product WHERE seller_id = 2;
```

### Check inventory for a product
```sql
SELECT * FROM inventory WHERE product_id = 1;
```

### Check wishlist contents
```sql
SELECT * FROM wishlist;
```

### Check coupons
```sql
SELECT * FROM coupon;
```

## 8. How To Read The Data

- `product_id` is the primary key of the product table.
- `seller_id` links a product to a seller in `app_user`.
- `customer_id` links carts and orders to a customer.
- `image_url` contains either a local path like `/images/products/headphones.svg` or an uploaded path like `/uploads/products/...`.
- `seller_status` tells whether a seller is `PENDING`, `APPROVED`, or `REJECTED`.

## 9. How To Verify Your App Data

### Check seeded products
```sql
SELECT product_id, name, price, stock, category, image_url FROM product;
```
Expected:
- 5 demo products
- local image paths for seeded products

### Check seeded users
```sql
SELECT user_id, name, email, role FROM app_user;
```
Expected:
- admin account
- seller accounts
- customer accounts

### Check carts and wishlists
```sql
SELECT * FROM cart;
SELECT * FROM wishlist;
```
Expected:
- demo carts and wishlists are present for sample customers

## 10. Common Mistakes

- Using the wrong JDBC URL
- Leaving the password field filled when it should be blank
- Trying to use app login credentials in H2 console
- Forgetting that H2 is in-memory, so data resets after a restart
- Using reserved words directly without quotes in SQL statements if H2 complains

## 11. If A Table Name Causes Trouble

Some database engines treat words like `order` as reserved. If H2 gives a syntax issue, use quotes:

```sql
SELECT * FROM "ORDER";
```

If your table name is mapped differently by JPA, use the actual table name shown in the H2 table browser.

## 12. What You Can Safely Modify In Demo

- Inspect users
- Inspect products
- Inspect inventory
- Verify seeded rows
- Check whether seller approval status updated
- Check whether a product image path was saved correctly

Avoid random deletes or updates unless you are deliberately testing data changes.

## 13. Example Demo Walkthrough

1. Start the app.
2. Open H2 console.
3. Log in with the JDBC URL and `sa`.
4. Run:
```sql
SELECT * FROM product;
```
5. Confirm image URLs exist.
6. Run:
```sql
SELECT * FROM app_user WHERE role = 'SELLER';
```
7. Confirm seller status values.
8. Run:
```sql
SELECT * FROM cart;
```
9. Confirm carts are seeded.

## 14. Quick Reminder

- App login = email/password on the website
- H2 login = database connection values in the console
- H2 console is only for database inspection and debugging

## 15. One-Line Summary

Use the H2 console with JDBC URL `jdbc:h2:mem:ecommercedb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`, user `sa`, and blank password to inspect seeded tables and verify what the app stored in the database.
 