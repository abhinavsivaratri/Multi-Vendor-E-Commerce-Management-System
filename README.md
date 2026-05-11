# Multi-Vendor E-Commerce Management System
### OOAD Mini Project — PES University | UE23CS352B
**Team:** Abhinav Sivaratri (PES1UG23CS015) · Aditi Roy (PES1UG23CS028) · Abhishek (PES1UG23CS018) · Ajay Manoja (PES1UG23CS041)

---

## ⚡ CODEX INSTRUCTIONS — READ THIS FIRST

You are Codex inside VS Code. Your job is to generate a **complete, fully working Spring Boot Java web application** from scratch based on every specification in this README. Do not skip any section. Generate every file listed. The application must compile and run with `mvn spring-boot:run` without errors.

**Rules for Codex:**
- Use **Java 17**, **Spring Boot 3.2.x**, **Spring MVC**, **Spring Security**, **Spring Data JPA**
- Use **Thymeleaf** for all HTML templates with **Bootstrap 5** via CDN
- Use **H2 in-memory database** (auto-configured) so no external DB setup is needed
- Use **Maven** (`pom.xml`) as the build tool
- Generate **all files** — entities, repositories, services, controllers, templates, config, and SQL data
- Follow the **exact package structure** defined below
- Implement **all 4 design patterns** exactly as described
- Implement **5 major + 5 minor features** (the +1 extra feature is Wishlist for major and Coupon/Discount for minor)
- Every HTML page must have a **navigation bar** with role-based links
- **Do not use Lombok** — write all getters/setters manually
- The app must auto-seed test data via `data.sql` on startup

---

## 📁 EXACT PROJECT STRUCTURE TO GENERATE

```
multivendor-ecommerce/
├── pom.xml
├── src/
│   └── main/
│       ├── java/com/ooad/ecommerce/
│       │   ├── MultivendorEcommerceApplication.java
│       │   ├── config/
│       │   │   ├── SecurityConfig.java
│       │   │   ├── DatabaseConfig.java          ← Singleton Pattern
│       │   │   └── DataSeeder.java
│       │   ├── model/
│       │   │   ├── User.java                    ← Abstract base class
│       │   │   ├── Customer.java
│       │   │   ├── Seller.java
│       │   │   ├── Admin.java
│       │   │   ├── Product.java
│       │   │   ├── Inventory.java
│       │   │   ├── Cart.java
│       │   │   ├── CartItem.java
│       │   │   ├── Order.java
│       │   │   ├── OrderItem.java
│       │   │   ├── Payment.java
│       │   │   ├── Shipment.java
│       │   │   ├── Review.java
│       │   │   ├── Notification.java
│       │   │   ├── Report.java
│       │   │   ├── Wishlist.java                ← EXTRA MAJOR FEATURE
│       │   │   └── Coupon.java                  ← EXTRA MINOR FEATURE
│       │   ├── repository/
│       │   │   ├── UserRepository.java
│       │   │   ├── CustomerRepository.java
│       │   │   ├── SellerRepository.java
│       │   │   ├── AdminRepository.java
│       │   │   ├── ProductRepository.java
│       │   │   ├── InventoryRepository.java
│       │   │   ├── CartRepository.java
│       │   │   ├── CartItemRepository.java
│       │   │   ├── OrderRepository.java
│       │   │   ├── OrderItemRepository.java
│       │   │   ├── PaymentRepository.java
│       │   │   ├── ShipmentRepository.java
│       │   │   ├── ReviewRepository.java
│       │   │   ├── NotificationRepository.java
│       │   │   ├── ReportRepository.java
│       │   │   ├── WishlistRepository.java
│       │   │   └── CouponRepository.java
│       │   ├── service/
│       │   │   ├── UserService.java
│       │   │   ├── CustomerService.java
│       │   │   ├── SellerService.java
│       │   │   ├── AdminService.java
│       │   │   ├── ProductService.java
│       │   │   ├── CartService.java
│       │   │   ├── OrderService.java
│       │   │   ├── PaymentService.java
│       │   │   ├── ShipmentService.java
│       │   │   ├── ReviewService.java
│       │   │   ├── NotificationService.java     ← Observer Pattern (listener)
│       │   │   ├── ReportService.java
│       │   │   ├── WishlistService.java
│       │   │   └── CouponService.java
│       │   ├── controller/
│       │   │   ├── AuthController.java
│       │   │   ├── HomeController.java
│       │   │   ├── CustomerController.java
│       │   │   ├── SellerController.java
│       │   │   ├── AdminController.java
│       │   │   ├── ProductController.java
│       │   │   ├── CartController.java
│       │   │   ├── OrderController.java
│       │   │   ├── PaymentController.java
│       │   │   ├── ReviewController.java
│       │   │   ├── WishlistController.java
│       │   │   └── CouponController.java
│       │   ├── pattern/
│       │   │   ├── singleton/
│       │   │   │   └── DatabaseConfig.java      ← Singleton
│       │   │   ├── factory/
│       │   │   │   ├── PaymentFactory.java      ← Factory
│       │   │   │   └── PaymentMethod.java
│       │   │   ├── strategy/
│       │   │   │   ├── PaymentStrategy.java     ← Strategy interface
│       │   │   │   ├── UpiPayment.java
│       │   │   │   ├── CardPayment.java
│       │   │   │   └── CodPayment.java
│       │   │   └── observer/
│       │   │       ├── OrderObserver.java       ← Observer interface
│       │   │       ├── OrderEventPublisher.java
│       │   │       └── EmailNotificationObserver.java
│       │   └── enums/
│       │       ├── OrderStatus.java
│       │       ├── PaymentStatus.java
│       │       ├── PaymentType.java
│       │       ├── SellerStatus.java
│       │       └── DeliveryStatus.java
│       └── resources/
│           ├── application.properties
│           ├── data.sql
│           └── templates/
│               ├── layout/
│               │   └── base.html
│               ├── auth/
│               │   ├── login.html
│               │   └── register.html
│               ├── home/
│               │   └── index.html
│               ├── customer/
│               │   ├── dashboard.html
│               │   ├── browse.html
│               │   ├── cart.html
│               │   ├── orders.html
│               │   ├── order-detail.html
│               │   ├── wishlist.html
│               │   └── profile.html
│               ├── seller/
│               │   ├── dashboard.html
│               │   ├── products.html
│               │   ├── add-product.html
│               │   ├── edit-product.html
│               │   ├── orders.html
│               │   └── reports.html
│               ├── admin/
│               │   ├── dashboard.html
│               │   ├── sellers.html
│               │   ├── users.html
│               │   ├── orders.html
│               │   └── reports.html
│               ├── product/
│               │   └── detail.html
│               └── payment/
│                   ├── checkout.html
│                   └── success.html
```

---

## 📦 pom.xml

Generate `pom.xml` with exactly these dependencies:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.5</version>
    </parent>
    <groupId>com.ooad</groupId>
    <artifactId>multivendor-ecommerce</artifactId>
    <version>1.0.0</version>
    <name>MultiVendor E-Commerce</name>
    <properties>
        <java.version>17</java.version>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-thymeleaf</artifactId>
        </dependency>
        <dependency>
            <groupId>org.thymeleaf.extras</groupId>
            <artifactId>thymeleaf-extras-springsecurity6</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-security</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
            <scope>runtime</scope>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-devtools</artifactId>
            <optional>true</optional>
        </dependency>
    </dependencies>
    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

---

## ⚙️ application.properties

```properties
# Application
spring.application.name=MultiVendor E-Commerce
server.port=8080

# H2 Database
spring.datasource.url=jdbc:h2:mem:ecommercedb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA / Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=false
spring.jpa.defer-datasource-initialization=true

# SQL Init
spring.sql.init.mode=always

# Thymeleaf
spring.thymeleaf.cache=false
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html

# Security
spring.security.user.name=admin
spring.security.user.password=admin

# Logging
logging.level.com.ooad=INFO
```

---

## 🗄️ data.sql (Auto-seed test data)

```sql
-- Passwords are BCrypt of "password123"
INSERT INTO app_user (dtype, user_id, name, email, password, role, seller_status, store_name, phone)
VALUES
('Admin',    1, 'Super Admin',  'admin@store.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh7y', 'ADMIN',    NULL,       NULL,        NULL),
('Seller',   2, 'John Vendor',  'seller1@store.com',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh7y', 'SELLER',   'APPROVED', 'Johns Shop','9876543210'),
('Seller',   3, 'Jane Vendor',  'seller2@store.com',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh7y', 'SELLER',   'PENDING',  'Jane''s Boutique','9876543211'),
('Customer', 4, 'Alice Kumar',  'alice@example.com',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh7y', 'CUSTOMER', NULL,       NULL,        NULL),
('Customer', 5, 'Bob Sharma',   'bob@example.com',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh7y', 'CUSTOMER', NULL,       NULL,        NULL);

INSERT INTO product (product_id, name, description, price, stock, category, image_url, seller_id, active)
VALUES
(1, 'Wireless Headphones', 'Noise-cancelling over-ear headphones', 2999.00, 50, 'Electronics', 'https://via.placeholder.com/300x200?text=Headphones', 2, true),
(2, 'Running Shoes',       'Lightweight sports shoes size 7-11',    1499.00, 30, 'Footwear',    'https://via.placeholder.com/300x200?text=Shoes',       2, true),
(3, 'Silk Saree',          'Handwoven Kanjivaram silk saree',        4999.00, 15, 'Clothing',    'https://via.placeholder.com/300x200?text=Saree',       2, true),
(4, 'Backpack',            '30L waterproof travel backpack',         1299.00, 40, 'Bags',        'https://via.placeholder.com/300x200?text=Backpack',    2, true),
(5, 'Smartwatch',          'Fitness tracker with heart rate monitor',3499.00, 20, 'Electronics', 'https://via.placeholder.com/300x200?text=Smartwatch',  2, true);

INSERT INTO inventory (inventory_id, quantity_in_stock, reorder_level, product_id)
VALUES
(1, 50, 10, 1),
(2, 30, 5,  2),
(3, 15, 3,  3),
(4, 40, 8,  4),
(5, 20, 4,  5);

INSERT INTO coupon (coupon_id, code, discount_percent, active, min_order_value)
VALUES
(1, 'WELCOME10', 10.0, true, 500.0),
(2, 'SAVE20',    20.0, true, 1000.0),
(3, 'FLAT50',     5.0, true, 200.0);
```

---

## 🔢 ENUMS

### `enums/OrderStatus.java`
```java
package com.ooad.ecommerce.enums;
public enum OrderStatus {
    PENDING, CONFIRMED, PROCESSING, SHIPPED, DELIVERED, CANCELLED, RETURNED
}
```

### `enums/PaymentStatus.java`
```java
package com.ooad.ecommerce.enums;
public enum PaymentStatus {
    PENDING, SUCCESS, FAILED, REFUNDED
}
```

### `enums/PaymentType.java`
```java
package com.ooad.ecommerce.enums;
public enum PaymentType {
    UPI, CARD, COD
}
```

### `enums/SellerStatus.java`
```java
package com.ooad.ecommerce.enums;
public enum SellerStatus {
    PENDING, APPROVED, REJECTED
}
```

### `enums/DeliveryStatus.java`
```java
package com.ooad.ecommerce.enums;
public enum DeliveryStatus {
    NOT_SHIPPED, DISPATCHED, IN_TRANSIT, OUT_FOR_DELIVERY, DELIVERED, RETURNED
}
```

---

## 🏗️ MODEL LAYER (JPA Entities)

### `model/User.java` — Abstract base class (Inheritance root)
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_user")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "dtype")
public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // "CUSTOMER", "SELLER", "ADMIN"

    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public void login()  { System.out.println(name + " logged in."); }
    public void logout() { System.out.println(name + " logged out."); }
}
```

### `model/Customer.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("Customer")
public class Customer extends User {

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Cart cart;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Order> orders;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Review> reviews;

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Wishlist wishlist;

    public Customer() { setRole("CUSTOMER"); }

    public Cart getCart() { return cart; }
    public void setCart(Cart cart) { this.cart = cart; }
    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) { this.orders = orders; }
    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
    public Wishlist getWishlist() { return wishlist; }
    public void setWishlist(Wishlist wishlist) { this.wishlist = wishlist; }

    public void browseProducts() { System.out.println("Browsing products..."); }
    public void placeOrder() { System.out.println("Placing order..."); }
    public void writeReview() { System.out.println("Writing review..."); }
}
```

### `model/Seller.java`
```java
package com.ooad.ecommerce.model;

import com.ooad.ecommerce.enums.SellerStatus;
import jakarta.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("Seller")
public class Seller extends User {

    @Enumerated(EnumType.STRING)
    private SellerStatus sellerStatus = SellerStatus.PENDING;

    private String storeName;
    private String phone;

    @OneToMany(mappedBy = "seller", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Product> products;

    @OneToMany(mappedBy = "seller", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Report> reports;

    public Seller() { setRole("SELLER"); }

    public SellerStatus getSellerStatus() { return sellerStatus; }
    public void setSellerStatus(SellerStatus sellerStatus) { this.sellerStatus = sellerStatus; }
    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }
    public List<Report> getReports() { return reports; }
    public void setReports(List<Report> reports) { this.reports = reports; }

    public void addProduct() { System.out.println("Adding product..."); }
    public void updateProduct() { System.out.println("Updating product..."); }
    public void processOrder() { System.out.println("Processing order..."); }
}
```

### `model/Admin.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("Admin")
public class Admin extends User {

    public Admin() { setRole("ADMIN"); }

    public void approveSeller() { System.out.println("Seller approved."); }
    public void manageUsers() { System.out.println("Managing users..."); }
    public void generateReports() { System.out.println("Generating reports..."); }
}
```

### `model/Product.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private double price;

    private int stock;
    private String category;
    private String imageUrl;
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id")
    private Seller seller;

    @OneToOne(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Inventory inventory;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Review> reviews;

    // Getters and Setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public Seller getSeller() { return seller; }
    public void setSeller(Seller seller) { this.seller = seller; }
    public Inventory getInventory() { return inventory; }
    public void setInventory(Inventory inventory) { this.inventory = inventory; }
    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
}
```

### `model/Inventory.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long inventoryId;

    private int quantityInStock;
    private int reorderLevel;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    public Long getInventoryId() { return inventoryId; }
    public void setInventoryId(Long inventoryId) { this.inventoryId = inventoryId; }
    public int getQuantityInStock() { return quantityInStock; }
    public void setQuantityInStock(int quantityInStock) { this.quantityInStock = quantityInStock; }
    public int getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(int reorderLevel) { this.reorderLevel = reorderLevel; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public void updateStock(int qty) { this.quantityInStock += qty; }
}
```

### `model/Cart.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cart")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<CartItem> items = new ArrayList<>();

    public Long getCartId() { return cartId; }
    public void setCartId(Long cartId) { this.cartId = cartId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }

    public void addItem(CartItem item) { items.add(item); item.setCart(this); }
    public void removeItem(CartItem item) { items.remove(item); }

    public double getTotal() {
        return items.stream().mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity()).sum();
    }
}
```

### `model/CartItem.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_item")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartItemId;

    private int quantity;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id")
    private Cart cart;

    public Long getCartItemId() { return cartItemId; }
    public void setCartItemId(Long cartItemId) { this.cartItemId = cartItemId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public Cart getCart() { return cart; }
    public void setCart(Cart cart) { this.cart = cart; }

    public double getSubtotal() { return product.getPrice() * quantity; }
}
```

### `model/Order.java`
```java
package com.ooad.ecommerce.model;

import com.ooad.ecommerce.enums.OrderStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private LocalDateTime orderDate = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.PENDING;

    private double totalAmount;
    private String shippingAddress;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id")
    private Seller seller;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<OrderItem> orderItems;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Payment payment;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Shipment shipment;

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Seller getSeller() { return seller; }
    public void setSeller(Seller seller) { this.seller = seller; }
    public List<OrderItem> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItem> orderItems) { this.orderItems = orderItems; }
    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }
    public Shipment getShipment() { return shipment; }
    public void setShipment(Shipment shipment) { this.shipment = shipment; }
}
```

### `model/OrderItem.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "order_item")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemId;

    private int quantity;
    private double priceAtOrder;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    public Long getOrderItemId() { return orderItemId; }
    public void setOrderItemId(Long orderItemId) { this.orderItemId = orderItemId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPriceAtOrder() { return priceAtOrder; }
    public void setPriceAtOrder(double priceAtOrder) { this.priceAtOrder = priceAtOrder; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }

    public double getSubtotal() { return priceAtOrder * quantity; }
}
```

### `model/Payment.java`
```java
package com.ooad.ecommerce.model;

import com.ooad.ecommerce.enums.PaymentStatus;
import com.ooad.ecommerce.enums.PaymentType;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @Enumerated(EnumType.STRING)
    private PaymentType paymentType;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    private double amount;
    private LocalDateTime paymentDate;
    private String transactionId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }
    public PaymentType getPaymentType() { return paymentType; }
    public void setPaymentType(PaymentType paymentType) { this.paymentType = paymentType; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public LocalDateTime getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDateTime paymentDate) { this.paymentDate = paymentDate; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
}
```

### `model/Shipment.java`
```java
package com.ooad.ecommerce.model;

import com.ooad.ecommerce.enums.DeliveryStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "shipment")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long shipmentId;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus deliveryStatus = DeliveryStatus.NOT_SHIPPED;

    private String trackingNumber;
    private String carrier;
    private LocalDateTime estimatedDelivery;
    private LocalDateTime actualDelivery;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    public Long getShipmentId() { return shipmentId; }
    public void setShipmentId(Long shipmentId) { this.shipmentId = shipmentId; }
    public DeliveryStatus getDeliveryStatus() { return deliveryStatus; }
    public void setDeliveryStatus(DeliveryStatus deliveryStatus) { this.deliveryStatus = deliveryStatus; }
    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }
    public LocalDateTime getEstimatedDelivery() { return estimatedDelivery; }
    public void setEstimatedDelivery(LocalDateTime estimatedDelivery) { this.estimatedDelivery = estimatedDelivery; }
    public LocalDateTime getActualDelivery() { return actualDelivery; }
    public void setActualDelivery(LocalDateTime actualDelivery) { this.actualDelivery = actualDelivery; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
}
```

### `model/Review.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "review")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewId;

    private int rating; // 1-5
    private String comment;
    private LocalDateTime reviewDate = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    public Long getReviewId() { return reviewId; }
    public void setReviewId(Long reviewId) { this.reviewId = reviewId; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public LocalDateTime getReviewDate() { return reviewDate; }
    public void setReviewDate(LocalDateTime reviewDate) { this.reviewDate = reviewDate; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}
```

### `model/Notification.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    private String message;
    private String recipient;
    private boolean isRead = false;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getNotificationId() { return notificationId; }
    public void setNotificationId(Long id) { this.notificationId = id; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public void sendEmail() { System.out.println("Email sent to: " + recipient + " — " + message); }
    public void sendSMS()   { System.out.println("SMS sent to:   " + recipient + " — " + message); }
}
```

### `model/Report.java`
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "report")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;

    private String reportType;
    private double totalRevenue;
    private int totalOrders;
    private LocalDateTime generatedAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id")
    private Seller seller;

    public Long getReportId() { return reportId; }
    public void setReportId(Long reportId) { this.reportId = reportId; }
    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
    public double getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }
    public int getTotalOrders() { return totalOrders; }
    public void setTotalOrders(int totalOrders) { this.totalOrders = totalOrders; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; }
    public Seller getSeller() { return seller; }
    public void setSeller(Seller seller) { this.seller = seller; }

    public void generateSalesReport() { System.out.println("Sales report generated."); }
}
```

### `model/Wishlist.java` — ⭐ EXTRA MAJOR FEATURE
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "wishlist")
public class Wishlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long wishlistId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "wishlist_product",
        joinColumns = @JoinColumn(name = "wishlist_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id"))
    private List<Product> products = new ArrayList<>();

    public Long getWishlistId() { return wishlistId; }
    public void setWishlistId(Long wishlistId) { this.wishlistId = wishlistId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }
}
```

### `model/Coupon.java` — ⭐ EXTRA MINOR FEATURE
```java
package com.ooad.ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "coupon")
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long couponId;

    @Column(unique = true, nullable = false)
    private String code;

    private double discountPercent;
    private boolean active = true;
    private double minOrderValue;

    public Long getCouponId() { return couponId; }
    public void setCouponId(Long couponId) { this.couponId = couponId; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public double getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(double discountPercent) { this.discountPercent = discountPercent; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public double getMinOrderValue() { return minOrderValue; }
    public void setMinOrderValue(double minOrderValue) { this.minOrderValue = minOrderValue; }
}
```

---

## 🗃️ REPOSITORY LAYER

Generate each repository as a Spring Data JPA interface:

### `repository/UserRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
```

### `repository/CustomerRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);
}
```

### `repository/SellerRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.enums.SellerStatus;
import com.ooad.ecommerce.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface SellerRepository extends JpaRepository<Seller, Long> {
    Optional<Seller> findByEmail(String email);
    List<Seller> findBySellerStatus(SellerStatus status);
}
```

### `repository/AdminRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmail(String email);
}
```

### `repository/ProductRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Product;
import com.ooad.ecommerce.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActiveTrue();
    List<Product> findBySeller(Seller seller);
    List<Product> findByNameContainingIgnoreCaseAndActiveTrue(String name);
    List<Product> findByCategoryAndActiveTrue(String category);
    List<Product> findByActiveTrueAndPriceBetween(double min, double max);
}
```

### `repository/CartRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Cart;
import com.ooad.ecommerce.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByCustomer(Customer customer);
}
```

### `repository/CartItemRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Cart;
import com.ooad.ecommerce.model.CartItem;
import com.ooad.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByCartAndProduct(Cart cart, Product product);
}
```

### `repository/OrderRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.enums.OrderStatus;
import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.model.Order;
import com.ooad.ecommerce.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomer(Customer customer);
    List<Order> findBySeller(Seller seller);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByCustomerOrderByOrderDateDesc(Customer customer);
}
```

### `repository/OrderItemRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {}
```

### `repository/PaymentRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentRepository extends JpaRepository<Payment, Long> {}
```

### `repository/ShipmentRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ShipmentRepository extends JpaRepository<Shipment, Long> {}
```

### `repository/ReviewRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Product;
import com.ooad.ecommerce.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProduct(Product product);
}
```

### `repository/NotificationRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByRecipientOrderByCreatedAtDesc(String recipient);
    List<Notification> findByRecipientAndIsReadFalse(String recipient);
}
```

### `repository/ReportRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Report;
import com.ooad.ecommerce.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findBySeller(Seller seller);
}
```

### `repository/WishlistRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.model.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    Optional<Wishlist> findByCustomer(Customer customer);
}
```

### `repository/CouponRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CouponRepository extends JpaRepository<Coupon, Long> {
    Optional<Coupon> findByCodeAndActiveTrue(String code);
}
```

---

## 🎨 DESIGN PATTERNS (4 Required)

### PATTERN 1 — Singleton: `config/DatabaseConfig.java`
```java
package com.ooad.ecommerce.config;

import org.springframework.stereotype.Component;

/**
 * DESIGN PATTERN: Singleton
 * Ensures only one instance of the database configuration manager exists.
 * Applied Principle: SRP — manages only DB-level config metadata.
 */
@Component
public class DatabaseConfig {

    private static DatabaseConfig instance;
    private final String dbUrl;
    private final String dbType;

    private DatabaseConfig() {
        this.dbUrl  = "jdbc:h2:mem:ecommercedb";
        this.dbType = "H2 In-Memory";
    }

    public static synchronized DatabaseConfig getInstance() {
        if (instance == null) {
            instance = new DatabaseConfig();
        }
        return instance;
    }

    public String getDbUrl()  { return dbUrl; }
    public String getDbType() { return dbType; }

    @Override
    public String toString() {
        return "DatabaseConfig{url='" + dbUrl + "', type='" + dbType + "'}";
    }
}
```

### PATTERN 2 — Factory: `pattern/factory/PaymentFactory.java`
```java
package com.ooad.ecommerce.pattern.factory;

import com.ooad.ecommerce.enums.PaymentType;
import com.ooad.ecommerce.pattern.strategy.*;

/**
 * DESIGN PATTERN: Factory Method (Creational)
 * Creates the correct PaymentStrategy implementation based on the payment type.
 * Applied Principle: OCP — new payment methods can be added without modifying existing code.
 */
public class PaymentFactory {

    public static PaymentStrategy createPayment(PaymentType type) {
        return switch (type) {
            case UPI  -> new UpiPayment();
            case CARD -> new CardPayment();
            case COD  -> new CodPayment();
        };
    }
}
```

### PATTERN 3 — Strategy: `pattern/strategy/` (4 files)

#### `PaymentStrategy.java` — Interface
```java
package com.ooad.ecommerce.pattern.strategy;

/**
 * DESIGN PATTERN: Strategy (Behavioral)
 * Defines a family of payment algorithms (UPI, Card, COD).
 * Applied Principle: ISP — clients depend only on the payment interface they use.
 */
public interface PaymentStrategy {
    boolean processPayment(double amount);
    String getPaymentTypeName();
}
```

#### `UpiPayment.java`
```java
package com.ooad.ecommerce.pattern.strategy;

public class UpiPayment implements PaymentStrategy {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount);
        return true; // simulate success
    }
    @Override
    public String getPaymentTypeName() { return "UPI"; }
}
```

#### `CardPayment.java`
```java
package com.ooad.ecommerce.pattern.strategy;

public class CardPayment implements PaymentStrategy {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing Card payment of ₹" + amount);
        return true;
    }
    @Override
    public String getPaymentTypeName() { return "CARD"; }
}
```

#### `CodPayment.java`
```java
package com.ooad.ecommerce.pattern.strategy;

public class CodPayment implements PaymentStrategy {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing Cash on Delivery of ₹" + amount);
        return true;
    }
    @Override
    public String getPaymentTypeName() { return "COD"; }
}
```

### PATTERN 4 — Observer: `pattern/observer/` (3 files)

#### `OrderObserver.java` — Interface
```java
package com.ooad.ecommerce.pattern.observer;

import com.ooad.ecommerce.model.Order;

/**
 * DESIGN PATTERN: Observer (Behavioral)
 * Notifies all registered observers when an order's status changes.
 * Applied Principle: DIP — high-level OrderService depends on abstraction, not concrete notifiers.
 */
public interface OrderObserver {
    void onOrderStatusChanged(Order order);
}
```

#### `EmailNotificationObserver.java`
```java
package com.ooad.ecommerce.pattern.observer;

import com.ooad.ecommerce.model.Notification;
import com.ooad.ecommerce.model.Order;
import com.ooad.ecommerce.repository.NotificationRepository;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationObserver implements OrderObserver {

    private final NotificationRepository notificationRepository;

    public EmailNotificationObserver(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public void onOrderStatusChanged(Order order) {
        Notification n = new Notification();
        n.setMessage("Your order #" + order.getOrderId() + " status updated to: " + order.getStatus());
        n.setRecipient(order.getCustomer().getEmail());
        n.setRead(false);
        notificationRepository.save(n);
        System.out.println("[Observer] Notification saved for: " + order.getCustomer().getEmail());
    }
}
```

#### `OrderEventPublisher.java`
```java
package com.ooad.ecommerce.pattern.observer;

import com.ooad.ecommerce.model.Order;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class OrderEventPublisher {

    private final List<OrderObserver> observers = new ArrayList<>();

    public OrderEventPublisher(List<OrderObserver> observers) {
        this.observers.addAll(observers);
    }

    public void notifyObservers(Order order) {
        for (OrderObserver observer : observers) {
            observer.onOrderStatusChanged(order);
        }
    }
}
```

---

## 🔐 SECURITY CONFIGURATION

### `config/SecurityConfig.java`
```java
package com.ooad.ecommerce.config;

import com.ooad.ecommerce.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final UserService userService;

    public SecurityConfig(UserService userService) {
        this.userService = userService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authenticationProvider(authenticationProvider())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/register", "/login", "/products/**", "/css/**", "/js/**", "/h2-console/**").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/seller/**").hasRole("SELLER")
                .requestMatchers("/customer/**", "/cart/**", "/orders/**", "/wishlist/**").hasRole("CUSTOMER")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .successHandler((request, response, authentication) -> {
                    String role = authentication.getAuthorities().iterator().next().getAuthority();
                    if (role.equals("ROLE_ADMIN"))         response.sendRedirect("/admin/dashboard");
                    else if (role.equals("ROLE_SELLER"))   response.sendRedirect("/seller/dashboard");
                    else                                   response.sendRedirect("/customer/dashboard");
                })
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/")
                .permitAll()
            )
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
            )
            .headers(headers -> headers
                .frameOptions(fo -> fo.sameOrigin())
            );
        return http.build();
    }
}
```

---

## ⚙️ SERVICE LAYER

### `service/UserService.java` — Implements UserDetailsService for Spring Security
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.User;
import com.ooad.ecommerce.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
```

### `service/CustomerService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;
    private final WishlistRepository wishlistRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerService(CustomerRepository customerRepository,
                           CartRepository cartRepository,
                           WishlistRepository wishlistRepository,
                           PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
        this.wishlistRepository = wishlistRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Customer register(String name, String email, String rawPassword) {
        Customer customer = new Customer();
        customer.setName(name);
        customer.setEmail(email);
        customer.setPassword(passwordEncoder.encode(rawPassword));
        customer = customerRepository.save(customer);

        // Auto-create cart
        Cart cart = new Cart();
        cart.setCustomer(customer);
        cartRepository.save(cart);

        // Auto-create wishlist
        Wishlist wishlist = new Wishlist();
        wishlist.setCustomer(customer);
        wishlistRepository.save(wishlist);

        return customer;
    }

    public Customer findByEmail(String email) {
        return customerRepository.findByEmail(email).orElse(null);
    }
}
```

### `service/SellerService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.enums.SellerStatus;
import com.ooad.ecommerce.model.Seller;
import com.ooad.ecommerce.repository.SellerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SellerService {

    private final SellerRepository sellerRepository;
    private final PasswordEncoder passwordEncoder;

    public SellerService(SellerRepository sellerRepository, PasswordEncoder passwordEncoder) {
        this.sellerRepository = sellerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Seller register(String name, String email, String rawPassword, String storeName, String phone) {
        Seller seller = new Seller();
        seller.setName(name);
        seller.setEmail(email);
        seller.setPassword(passwordEncoder.encode(rawPassword));
        seller.setStoreName(storeName);
        seller.setPhone(phone);
        seller.setSellerStatus(SellerStatus.PENDING);
        return sellerRepository.save(seller);
    }

    public Seller findByEmail(String email) {
        return sellerRepository.findByEmail(email).orElse(null);
    }

    public Optional<Seller> findById(Long id) {
        return sellerRepository.findById(id);
    }

    public List<Seller> findAll() {
        return sellerRepository.findAll();
    }

    public List<Seller> findPending() {
        return sellerRepository.findBySellerStatus(SellerStatus.PENDING);
    }

    public void approveSeller(Long sellerId) {
        sellerRepository.findById(sellerId).ifPresent(s -> {
            s.setSellerStatus(SellerStatus.APPROVED);
            sellerRepository.save(s);
        });
    }

    public void rejectSeller(Long sellerId) {
        sellerRepository.findById(sellerId).ifPresent(s -> {
            s.setSellerStatus(SellerStatus.REJECTED);
            sellerRepository.save(s);
        });
    }
}
```

### `service/ProductService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    public ProductService(ProductRepository productRepository, InventoryRepository inventoryRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
    }

    public List<Product> getAllActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCaseAndActiveTrue(name);
    }

    public List<Product> filterByCategory(String category) {
        return productRepository.findByCategoryAndActiveTrue(category);
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public List<Product> findBySeller(Seller seller) {
        return productRepository.findBySeller(seller);
    }

    public Product save(Product product) {
        Product saved = productRepository.save(product);
        // Auto-create inventory if new product
        if (saved.getInventory() == null) {
            Inventory inv = new Inventory();
            inv.setProduct(saved);
            inv.setQuantityInStock(saved.getStock());
            inv.setReorderLevel(5);
            inventoryRepository.save(inv);
        }
        return saved;
    }

    public void deactivate(Long productId) {
        productRepository.findById(productId).ifPresent(p -> {
            p.setActive(false);
            productRepository.save(p);
        });
    }

    public void updateStock(Long productId, int quantity) {
        productRepository.findById(productId).ifPresent(p -> {
            p.setStock(p.getStock() + quantity);
            productRepository.save(p);
        });
    }
}
```

### `service/CartService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository, CartItemRepository cartItemRepository,
                       ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public Cart getCartByCustomer(Customer customer) {
        return cartRepository.findByCustomer(customer).orElseGet(() -> {
            Cart c = new Cart();
            c.setCustomer(customer);
            return cartRepository.save(c);
        });
    }

    public void addToCart(Customer customer, Long productId, int quantity) {
        Cart cart = getCartByCustomer(customer);
        Product product = productRepository.findById(productId).orElseThrow();
        Optional<CartItem> existing = cartItemRepository.findByCartAndProduct(cart, product);
        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + quantity);
            cartItemRepository.save(item);
        } else {
            CartItem item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(quantity);
            cartItemRepository.save(item);
        }
    }

    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    public void clearCart(Cart cart) {
        cart.getItems().clear();
        cartRepository.save(cart);
    }
}
```

### `service/OrderService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.enums.OrderStatus;
import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.pattern.observer.OrderEventPublisher;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DESIGN PRINCIPLE: SRP — OrderService only handles order lifecycle.
 * DESIGN PRINCIPLE: DIP — depends on OrderEventPublisher abstraction for notifications.
 */
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartService cartService;
    private final OrderEventPublisher eventPublisher;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
                        CartService cartService, OrderEventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartService = cartService;
        this.eventPublisher = eventPublisher;
    }

    public Order placeOrder(Customer customer, String shippingAddress) {
        Cart cart = cartService.getCartByCustomer(customer);
        if (cart.getItems().isEmpty()) throw new IllegalStateException("Cart is empty");

        Order order = new Order();
        order.setCustomer(customer);
        order.setShippingAddress(shippingAddress);
        order.setStatus(OrderStatus.PENDING);
        order.setOrderDate(LocalDateTime.now());

        double total = cart.getItems().stream()
            .mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity()).sum();
        order.setTotalAmount(total);

        // Set seller from first item
        if (!cart.getItems().isEmpty() && cart.getItems().get(0).getProduct().getSeller() != null) {
            order.setSeller(cart.getItems().get(0).getProduct().getSeller());
        }

        Order savedOrder = orderRepository.save(order);

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem ci : cart.getItems()) {
            OrderItem oi = new OrderItem();
            oi.setOrder(savedOrder);
            oi.setProduct(ci.getProduct());
            oi.setQuantity(ci.getQuantity());
            oi.setPriceAtOrder(ci.getProduct().getPrice());
            orderItems.add(orderItemRepository.save(oi));
        }
        savedOrder.setOrderItems(orderItems);
        cartService.clearCart(cart);

        eventPublisher.notifyObservers(savedOrder); // Observer Pattern
        return savedOrder;
    }

    public List<Order> getOrdersByCustomer(Customer customer) {
        return orderRepository.findByCustomerOrderByOrderDateDesc(customer);
    }

    public List<Order> getOrdersBySeller(Seller seller) {
        return orderRepository.findBySeller(seller);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id);
    }

    public void updateStatus(Long orderId, OrderStatus status) {
        orderRepository.findById(orderId).ifPresent(order -> {
            order.setStatus(status);
            orderRepository.save(order);
            eventPublisher.notifyObservers(order); // Observer Pattern
        });
    }

    public void cancelOrder(Long orderId) {
        updateStatus(orderId, OrderStatus.CANCELLED);
    }
}
```

### `service/PaymentService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.enums.*;
import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.pattern.factory.PaymentFactory;
import com.ooad.ecommerce.pattern.strategy.PaymentStrategy;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Uses Factory Pattern to create payment strategy.
 * Uses Strategy Pattern to execute the payment.
 */
@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentService(PaymentRepository paymentRepository, OrderRepository orderRepository) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    public Payment processPayment(Order order, PaymentType paymentType) {
        PaymentStrategy strategy = PaymentFactory.createPayment(paymentType); // Factory
        boolean success = strategy.processPayment(order.getTotalAmount());     // Strategy

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setPaymentType(paymentType);
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        payment.setPaymentStatus(success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);

        Payment saved = paymentRepository.save(payment);

        if (success) {
            order.setStatus(OrderStatus.CONFIRMED);
            orderRepository.save(order);
        }

        return saved;
    }

    public Payment applyDiscountAndProcess(Order order, PaymentType type, double discountAmount) {
        order.setTotalAmount(Math.max(0, order.getTotalAmount() - discountAmount));
        orderRepository.save(order);
        return processPayment(order, type);
    }
}
```

### `service/ReviewService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public Review addReview(Customer customer, Product product, int rating, String comment) {
        Review review = new Review();
        review.setCustomer(customer);
        review.setProduct(product);
        review.setRating(rating);
        review.setComment(comment);
        return reviewRepository.save(review);
    }

    public List<Review> getReviewsByProduct(Product product) {
        return reviewRepository.findByProduct(product);
    }

    public void deleteReview(Long reviewId) {
        reviewRepository.deleteById(reviewId);
    }
}
```

### `service/WishlistService.java` — ⭐ Extra Feature
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;

@Service
public class WishlistService {

    private final WishlistRepository wishlistRepository;
    private final ProductRepository productRepository;

    public WishlistService(WishlistRepository wishlistRepository, ProductRepository productRepository) {
        this.wishlistRepository = wishlistRepository;
        this.productRepository = productRepository;
    }

    public Wishlist getWishlist(Customer customer) {
        return wishlistRepository.findByCustomer(customer).orElseGet(() -> {
            Wishlist w = new Wishlist();
            w.setCustomer(customer);
            return wishlistRepository.save(w);
        });
    }

    public void addToWishlist(Customer customer, Long productId) {
        Wishlist wishlist = getWishlist(customer);
        productRepository.findById(productId).ifPresent(p -> {
            if (!wishlist.getProducts().contains(p)) wishlist.getProducts().add(p);
            wishlistRepository.save(wishlist);
        });
    }

    public void removeFromWishlist(Customer customer, Long productId) {
        Wishlist wishlist = getWishlist(customer);
        wishlist.getProducts().removeIf(p -> p.getProductId().equals(productId));
        wishlistRepository.save(wishlist);
    }
}
```

### `service/CouponService.java` — ⭐ Extra Feature
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.Coupon;
import com.ooad.ecommerce.repository.CouponRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CouponService {

    private final CouponRepository couponRepository;

    public CouponService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    public Optional<Coupon> validateCoupon(String code, double orderTotal) {
        Optional<Coupon> coupon = couponRepository.findByCodeAndActiveTrue(code);
        if (coupon.isPresent() && orderTotal >= coupon.get().getMinOrderValue()) {
            return coupon;
        }
        return Optional.empty();
    }

    public double calculateDiscount(Coupon coupon, double orderTotal) {
        return orderTotal * coupon.getDiscountPercent() / 100.0;
    }
}
```

### `service/AdminService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final ReportRepository reportRepository;

    public AdminService(UserRepository userRepository, OrderRepository orderRepository,
                        ReportRepository reportRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.reportRepository = reportRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Report generateSystemReport(Seller seller) {
        List<Order> orders = orderRepository.findBySeller(seller);
        double revenue = orders.stream().mapToDouble(Order::getTotalAmount).sum();

        Report report = new Report();
        report.setSeller(seller);
        report.setReportType("SALES");
        report.setTotalRevenue(revenue);
        report.setTotalOrders(orders.size());
        return reportRepository.save(report);
    }
}
```

### `service/ShipmentService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.enums.DeliveryStatus;
import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.ShipmentRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentService(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    public Shipment createShipment(Order order) {
        Shipment shipment = new Shipment();
        shipment.setOrder(order);
        shipment.setTrackingNumber("TRK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        shipment.setCarrier("BlueDart Express");
        shipment.setDeliveryStatus(DeliveryStatus.DISPATCHED);
        shipment.setEstimatedDelivery(LocalDateTime.now().plusDays(5));
        return shipmentRepository.save(shipment);
    }

    public Shipment updateStatus(Long shipmentId, DeliveryStatus status) {
        Shipment s = shipmentRepository.findById(shipmentId).orElseThrow();
        s.setDeliveryStatus(status);
        if (status == DeliveryStatus.DELIVERED) s.setActualDelivery(LocalDateTime.now());
        return shipmentRepository.save(s);
    }
}
```

### `service/NotificationService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.Notification;
import com.ooad.ecommerce.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<Notification> getNotificationsForUser(String email) {
        return notificationRepository.findByRecipientOrderByCreatedAtDesc(email);
    }

    public long countUnread(String email) {
        return notificationRepository.findByRecipientAndIsReadFalse(email).size();
    }

    public void markAllRead(String email) {
        List<Notification> notifs = notificationRepository.findByRecipientAndIsReadFalse(email);
        notifs.forEach(n -> n.setRead(true));
        notificationRepository.saveAll(notifs);
    }
}
```

### `service/ReportService.java`
```java
package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReportService {

    private final ReportRepository reportRepository;
    private final OrderRepository orderRepository;

    public ReportService(ReportRepository reportRepository, OrderRepository orderRepository) {
        this.reportRepository = reportRepository;
        this.orderRepository = orderRepository;
    }

    public List<Report> getReportsForSeller(Seller seller) {
        return reportRepository.findBySeller(seller);
    }

    public Report generateReport(Seller seller) {
        List<Order> orders = orderRepository.findBySeller(seller);
        double revenue = orders.stream().mapToDouble(Order::getTotalAmount).sum();
        Report r = new Report();
        r.setSeller(seller);
        r.setReportType("MONTHLY");
        r.setTotalRevenue(revenue);
        r.setTotalOrders(orders.size());
        return reportRepository.save(r);
    }
}
```

---

## 🎮 CONTROLLER LAYER

### `controller/AuthController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.service.CustomerService;
import com.ooad.ecommerce.service.SellerService;
import com.ooad.ecommerce.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final CustomerService customerService;
    private final SellerService sellerService;
    private final UserService userService;

    public AuthController(CustomerService customerService, SellerService sellerService,
                          UserService userService) {
        this.customerService = customerService;
        this.sellerService = sellerService;
        this.userService = userService;
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error, Model model) {
        if (error != null) model.addAttribute("error", "Invalid email or password.");
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("roles", new String[]{"CUSTOMER", "SELLER"});
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String role,
                           @RequestParam(required = false) String storeName,
                           @RequestParam(required = false) String phone,
                           Model model) {
        if (userService.existsByEmail(email)) {
            model.addAttribute("error", "Email already registered.");
            return "auth/register";
        }
        if ("SELLER".equals(role)) {
            sellerService.register(name, email, password, storeName, phone);
        } else {
            customerService.register(name, email, password);
        }
        return "redirect:/login?registered=true";
    }
}
```

### `controller/HomeController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProductService productService;

    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("featuredProducts", productService.getAllActiveProducts());
        return "home/index";
    }
}
```

### `controller/ProductController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.service.ProductService;
import com.ooad.ecommerce.service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final ReviewService reviewService;

    public ProductController(ProductService productService, ReviewService reviewService) {
        this.productService = productService;
        this.reviewService = reviewService;
    }

    @GetMapping
    public String browseProducts(@RequestParam(required = false) String search,
                                  @RequestParam(required = false) String category,
                                  Model model) {
        if (search != null && !search.isBlank()) {
            model.addAttribute("products", productService.searchByName(search));
            model.addAttribute("search", search);
        } else if (category != null && !category.isBlank()) {
            model.addAttribute("products", productService.filterByCategory(category));
            model.addAttribute("category", category);
        } else {
            model.addAttribute("products", productService.getAllActiveProducts());
        }
        model.addAttribute("categories", new String[]{"Electronics", "Footwear", "Clothing", "Bags", "Books", "Home"});
        return "customer/browse";
    }

    @GetMapping("/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findById(id).orElseThrow());
        return "product/detail";
    }
}
```

### `controller/CustomerController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;
    private final OrderService orderService;
    private final NotificationService notificationService;

    public CustomerController(CustomerService customerService, OrderService orderService,
                               NotificationService notificationService) {
        this.customerService = customerService;
        this.orderService = orderService;
        this.notificationService = notificationService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        Customer customer = customerService.findByEmail(auth.getName());
        model.addAttribute("customer", customer);
        model.addAttribute("orders", orderService.getOrdersByCustomer(customer));
        model.addAttribute("unreadCount", notificationService.countUnread(auth.getName()));
        return "customer/dashboard";
    }

    @GetMapping("/profile")
    public String profile(Authentication auth, Model model) {
        model.addAttribute("customer", customerService.findByEmail(auth.getName()));
        return "customer/profile";
    }
}
```

### `controller/CartController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.service.CartService;
import com.ooad.ecommerce.service.CustomerService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final CustomerService customerService;

    public CartController(CartService cartService, CustomerService customerService) {
        this.cartService = cartService;
        this.customerService = customerService;
    }

    @GetMapping
    public String viewCart(Authentication auth, Model model) {
        Customer customer = customerService.findByEmail(auth.getName());
        model.addAttribute("cart", cartService.getCartByCustomer(customer));
        return "customer/cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId,
                             @RequestParam(defaultValue = "1") int quantity,
                             Authentication auth) {
        Customer customer = customerService.findByEmail(auth.getName());
        cartService.addToCart(customer, productId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/remove/{itemId}")
    public String removeFromCart(@PathVariable Long itemId) {
        cartService.removeFromCart(itemId);
        return "redirect:/cart";
    }
}
```

### `controller/OrderController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final CustomerService customerService;

    public OrderController(OrderService orderService, CustomerService customerService) {
        this.orderService = orderService;
        this.customerService = customerService;
    }

    @GetMapping
    public String myOrders(Authentication auth, Model model) {
        Customer customer = customerService.findByEmail(auth.getName());
        model.addAttribute("orders", orderService.getOrdersByCustomer(customer));
        return "customer/orders";
    }

    @GetMapping("/{id}")
    public String orderDetail(@PathVariable Long id, Model model) {
        model.addAttribute("order", orderService.findById(id).orElseThrow());
        return "customer/order-detail";
    }

    @PostMapping("/place")
    public String placeOrder(@RequestParam String shippingAddress, Authentication auth) {
        Customer customer = customerService.findByEmail(auth.getName());
        var order = orderService.placeOrder(customer, shippingAddress);
        return "redirect:/payment/checkout/" + order.getOrderId();
    }

    @PostMapping("/cancel/{id}")
    public String cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return "redirect:/orders";
    }
}
```

### `controller/PaymentController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.enums.PaymentType;
import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;
    private final OrderService orderService;
    private final CouponService couponService;

    public PaymentController(PaymentService paymentService, OrderService orderService,
                              CouponService couponService) {
        this.paymentService = paymentService;
        this.orderService = orderService;
        this.couponService = couponService;
    }

    @GetMapping("/checkout/{orderId}")
    public String checkoutPage(@PathVariable Long orderId, Model model) {
        model.addAttribute("order", orderService.findById(orderId).orElseThrow());
        model.addAttribute("paymentTypes", PaymentType.values());
        return "payment/checkout";
    }

    @PostMapping("/process")
    public String processPayment(@RequestParam Long orderId,
                                  @RequestParam PaymentType paymentType,
                                  @RequestParam(required = false) String couponCode,
                                  Model model) {
        Order order = orderService.findById(orderId).orElseThrow();
        Payment payment;

        if (couponCode != null && !couponCode.isBlank()) {
            var coupon = couponService.validateCoupon(couponCode, order.getTotalAmount());
            if (coupon.isPresent()) {
                double discount = couponService.calculateDiscount(coupon.get(), order.getTotalAmount());
                payment = paymentService.applyDiscountAndProcess(order, paymentType, discount);
                model.addAttribute("discountApplied", discount);
            } else {
                model.addAttribute("couponError", "Invalid or expired coupon.");
                model.addAttribute("order", order);
                model.addAttribute("paymentTypes", PaymentType.values());
                return "payment/checkout";
            }
        } else {
            payment = paymentService.processPayment(order, paymentType);
        }

        model.addAttribute("payment", payment);
        model.addAttribute("order", order);
        return "payment/success";
    }
}
```

### `controller/SellerController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/seller")
public class SellerController {

    private final SellerService sellerService;
    private final ProductService productService;
    private final OrderService orderService;
    private final ReportService reportService;

    public SellerController(SellerService sellerService, ProductService productService,
                             OrderService orderService, ReportService reportService) {
        this.sellerService = sellerService;
        this.productService = productService;
        this.orderService = orderService;
        this.reportService = reportService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        Seller seller = sellerService.findByEmail(auth.getName());
        model.addAttribute("seller", seller);
        model.addAttribute("products", productService.findBySeller(seller));
        model.addAttribute("orders", orderService.getOrdersBySeller(seller));
        return "seller/dashboard";
    }

    @GetMapping("/products")
    public String manageProducts(Authentication auth, Model model) {
        Seller seller = sellerService.findByEmail(auth.getName());
        model.addAttribute("products", productService.findBySeller(seller));
        return "seller/products";
    }

    @GetMapping("/products/add")
    public String addProductForm() {
        return "seller/add-product";
    }

    @PostMapping("/products/add")
    public String addProduct(@RequestParam String name,
                              @RequestParam String description,
                              @RequestParam double price,
                              @RequestParam int stock,
                              @RequestParam String category,
                              @RequestParam(required = false) String imageUrl,
                              Authentication auth) {
        Seller seller = sellerService.findByEmail(auth.getName());
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStock(stock);
        product.setCategory(category);
        product.setImageUrl(imageUrl != null && !imageUrl.isBlank() ? imageUrl : "https://via.placeholder.com/300x200?text=" + name);
        product.setSeller(seller);
        productService.save(product);
        return "redirect:/seller/products";
    }

    @GetMapping("/products/edit/{id}")
    public String editProductForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findById(id).orElseThrow());
        return "seller/edit-product";
    }

    @PostMapping("/products/edit/{id}")
    public String editProduct(@PathVariable Long id, @RequestParam String name,
                               @RequestParam String description, @RequestParam double price,
                               @RequestParam int stock, @RequestParam String category) {
        Product product = productService.findById(id).orElseThrow();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStock(stock);
        product.setCategory(category);
        productService.save(product);
        return "redirect:/seller/products";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deactivate(id);
        return "redirect:/seller/products";
    }

    @GetMapping("/orders")
    public String sellerOrders(Authentication auth, Model model) {
        Seller seller = sellerService.findByEmail(auth.getName());
        model.addAttribute("orders", orderService.getOrdersBySeller(seller));
        return "seller/orders";
    }

    @PostMapping("/orders/update/{id}")
    public String updateOrderStatus(@PathVariable Long id, @RequestParam String status) {
        orderService.updateStatus(id, com.ooad.ecommerce.enums.OrderStatus.valueOf(status));
        return "redirect:/seller/orders";
    }

    @GetMapping("/reports")
    public String reports(Authentication auth, Model model) {
        Seller seller = sellerService.findByEmail(auth.getName());
        model.addAttribute("reports", reportService.getReportsForSeller(seller));
        model.addAttribute("seller", seller);
        return "seller/reports";
    }

    @PostMapping("/reports/generate")
    public String generateReport(Authentication auth) {
        Seller seller = sellerService.findByEmail(auth.getName());
        reportService.generateReport(seller);
        return "redirect:/seller/reports";
    }
}
```

### `controller/AdminController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Seller;
import com.ooad.ecommerce.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;
    private final SellerService sellerService;
    private final OrderService orderService;

    public AdminController(AdminService adminService, SellerService sellerService,
                            OrderService orderService) {
        this.adminService = adminService;
        this.sellerService = sellerService;
        this.orderService = orderService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalUsers", adminService.getAllUsers().size());
        model.addAttribute("totalOrders", adminService.getAllOrders().size());
        model.addAttribute("pendingSellers", sellerService.findPending().size());
        model.addAttribute("allSellers", sellerService.findAll());
        return "admin/dashboard";
    }

    @GetMapping("/sellers")
    public String manageSellers(Model model) {
        model.addAttribute("sellers", sellerService.findAll());
        return "admin/sellers";
    }

    @PostMapping("/sellers/approve/{id}")
    public String approveSeller(@PathVariable Long id) {
        sellerService.approveSeller(id);
        return "redirect:/admin/sellers";
    }

    @PostMapping("/sellers/reject/{id}")
    public String rejectSeller(@PathVariable Long id) {
        sellerService.rejectSeller(id);
        return "redirect:/admin/sellers";
    }

    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("users", adminService.getAllUsers());
        return "admin/users";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return "redirect:/admin/users";
    }

    @GetMapping("/orders")
    public String monitorOrders(Model model) {
        model.addAttribute("orders", adminService.getAllOrders());
        return "admin/orders";
    }

    @GetMapping("/reports")
    public String reports(Model model) {
        model.addAttribute("sellers", sellerService.findAll());
        return "admin/reports";
    }

    @PostMapping("/reports/generate/{sellerId}")
    public String generateReport(@PathVariable Long sellerId) {
        Seller seller = sellerService.findById(sellerId).orElseThrow();
        adminService.generateSystemReport(seller);
        return "redirect:/admin/reports";
    }
}
```

### `controller/WishlistController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;
    private final CustomerService customerService;

    public WishlistController(WishlistService wishlistService, CustomerService customerService) {
        this.wishlistService = wishlistService;
        this.customerService = customerService;
    }

    @GetMapping
    public String viewWishlist(Authentication auth, Model model) {
        Customer customer = customerService.findByEmail(auth.getName());
        model.addAttribute("wishlist", wishlistService.getWishlist(customer));
        return "customer/wishlist";
    }

    @PostMapping("/add/{productId}")
    public String addToWishlist(@PathVariable Long productId, Authentication auth) {
        Customer customer = customerService.findByEmail(auth.getName());
        wishlistService.addToWishlist(customer, productId);
        return "redirect:/wishlist";
    }

    @PostMapping("/remove/{productId}")
    public String removeFromWishlist(@PathVariable Long productId, Authentication auth) {
        Customer customer = customerService.findByEmail(auth.getName());
        wishlistService.removeFromWishlist(customer, productId);
        return "redirect:/wishlist";
    }
}
```

### `controller/ReviewController.java`
```java
package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.model.Product;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    private final CustomerService customerService;
    private final ProductService productService;

    public ReviewController(ReviewService reviewService, CustomerService customerService,
                             ProductService productService) {
        this.reviewService = reviewService;
        this.customerService = customerService;
        this.productService = productService;
    }

    @PostMapping("/add")
    public String addReview(@RequestParam Long productId,
                             @RequestParam int rating,
                             @RequestParam String comment,
                             Authentication auth) {
        Customer customer = customerService.findByEmail(auth.getName());
        Product product = productService.findById(productId).orElseThrow();
        reviewService.addReview(customer, product, rating, comment);
        return "redirect:/products/" + productId;
    }
}
```

---

## 🌐 THYMELEAF TEMPLATES

### `templates/auth/login.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
  <meta charset="UTF-8">
  <title>Login — MultiVendor Store</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container d-flex justify-content-center align-items-center" style="min-height:100vh">
  <div class="card shadow p-4" style="width:400px">
    <h3 class="text-center mb-3">🛒 MultiVendor Store</h3>
    <h5 class="text-center text-muted mb-4">Sign In</h5>
    <div th:if="${error}" class="alert alert-danger" th:text="${error}"></div>
    <div th:if="${param.registered}" class="alert alert-success">Registration successful! Please login.</div>
    <form method="post" action="/login">
      <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
      <div class="mb-3">
        <label class="form-label">Email</label>
        <input type="email" name="username" class="form-control" required placeholder="your@email.com">
      </div>
      <div class="mb-3">
        <label class="form-label">Password</label>
        <input type="password" name="password" class="form-control" required placeholder="••••••••">
      </div>
      <button type="submit" class="btn btn-primary w-100">Login</button>
    </form>
    <hr>
    <p class="text-center">New here? <a href="/register">Create Account</a></p>
    <div class="mt-3 p-2 bg-light rounded small">
      <strong>Test Accounts (password: password123)</strong><br>
      Admin: admin@store.com<br>
      Seller: seller1@store.com<br>
      Customer: alice@example.com
    </div>
  </div>
</div>
</body>
</html>
```

### `templates/auth/register.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
  <meta charset="UTF-8">
  <title>Register</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container py-5">
  <div class="row justify-content-center">
    <div class="col-md-6">
      <div class="card shadow p-4">
        <h4 class="text-center mb-4">Create Account</h4>
        <div th:if="${error}" class="alert alert-danger" th:text="${error}"></div>
        <form method="post" action="/register">
          <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
          <div class="mb-3">
            <label class="form-label">Full Name</label>
            <input type="text" name="name" class="form-control" required>
          </div>
          <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" name="email" class="form-control" required>
          </div>
          <div class="mb-3">
            <label class="form-label">Password</label>
            <input type="password" name="password" class="form-control" required minlength="6">
          </div>
          <div class="mb-3">
            <label class="form-label">Register As</label>
            <select name="role" class="form-select" id="roleSelect" onchange="toggleSellerFields()">
              <option value="CUSTOMER">Customer</option>
              <option value="SELLER">Seller</option>
            </select>
          </div>
          <div id="sellerFields" style="display:none">
            <div class="mb-3">
              <label class="form-label">Store Name</label>
              <input type="text" name="storeName" class="form-control">
            </div>
            <div class="mb-3">
              <label class="form-label">Phone</label>
              <input type="text" name="phone" class="form-control">
            </div>
          </div>
          <button type="submit" class="btn btn-success w-100">Register</button>
        </form>
        <p class="text-center mt-3">Already have an account? <a href="/login">Login</a></p>
      </div>
    </div>
  </div>
</div>
<script>
  function toggleSellerFields() {
    const role = document.getElementById('roleSelect').value;
    document.getElementById('sellerFields').style.display = role === 'SELLER' ? 'block' : 'none';
  }
</script>
</body>
</html>
```

### `templates/home/index.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org" xmlns:sec="http://www.thymeleaf.org/extras/spring-security">
<head>
  <meta charset="UTF-8">
  <title>MultiVendor Store</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
  <div class="container">
    <a class="navbar-brand" href="/">🛒 MultiVendor Store</a>
    <div class="ms-auto d-flex gap-2">
      <a href="/products" class="btn btn-outline-light btn-sm">Browse</a>
      <span sec:authorize="isAuthenticated()">
        <a href="/logout" class="btn btn-outline-danger btn-sm">Logout</a>
      </span>
      <span sec:authorize="!isAuthenticated()">
        <a href="/login" class="btn btn-light btn-sm">Login</a>
        <a href="/register" class="btn btn-success btn-sm">Register</a>
      </span>
    </div>
  </div>
</nav>
<div class="container py-5">
  <div class="jumbotron text-center bg-primary text-white p-5 rounded mb-4">
    <h1 class="display-4">Shop from Multiple Vendors</h1>
    <p class="lead">Find the best products from verified sellers</p>
    <a href="/products" class="btn btn-light btn-lg">Shop Now</a>
  </div>
  <h3 class="mb-4">Featured Products</h3>
  <div class="row row-cols-1 row-cols-md-4 g-4">
    <div class="col" th:each="product : ${featuredProducts}">
      <div class="card h-100 shadow-sm">
        <img th:src="${product.imageUrl}" class="card-img-top" style="height:180px;object-fit:cover" alt="product">
        <div class="card-body">
          <h6 class="card-title" th:text="${product.name}"></h6>
          <p class="card-text text-muted small" th:text="${product.category}"></p>
          <p class="card-text fw-bold text-success">₹<span th:text="${product.price}"></span></p>
        </div>
        <div class="card-footer">
          <a th:href="@{/products/{id}(id=${product.productId})}" class="btn btn-primary btn-sm w-100">View</a>
        </div>
      </div>
    </div>
  </div>
</div>
<footer class="bg-dark text-white text-center p-3 mt-5">
  <p class="mb-0">© 2025 MultiVendor Store | OOAD Mini Project | PES University</p>
</footer>
</body>
</html>
```

### `templates/customer/dashboard.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Customer Dashboard</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container">
    <a class="navbar-brand" href="/">🛒 MultiVendor Store</a>
    <div class="d-flex gap-2">
      <a href="/products" class="btn btn-outline-light btn-sm">Browse</a>
      <a href="/cart" class="btn btn-outline-light btn-sm">🛒 Cart</a>
      <a href="/orders" class="btn btn-outline-light btn-sm">My Orders</a>
      <a href="/wishlist" class="btn btn-outline-light btn-sm">❤️ Wishlist</a>
      <a href="/logout" class="btn btn-outline-danger btn-sm">Logout</a>
    </div>
  </div>
</nav>
<div class="container py-4">
  <h3>Welcome, <span th:text="${customer.name}"></span>! 👋</h3>
  <div class="row mt-4">
    <div class="col-md-4">
      <div class="card bg-primary text-white text-center p-3">
        <h4 th:text="${orders.size()}">0</h4><p>Total Orders</p>
      </div>
    </div>
    <div class="col-md-4">
      <div class="card bg-warning text-dark text-center p-3">
        <h4 th:text="${unreadCount}">0</h4><p>Notifications</p>
      </div>
    </div>
    <div class="col-md-4">
      <div class="card bg-success text-white text-center p-3">
        <h4>Active</h4><p>Account Status</p>
      </div>
    </div>
  </div>
  <h5 class="mt-4">Recent Orders</h5>
  <table class="table table-bordered mt-2">
    <thead class="table-dark">
      <tr><th>Order ID</th><th>Date</th><th>Amount</th><th>Status</th><th>Action</th></tr>
    </thead>
    <tbody>
      <tr th:each="order : ${orders}">
        <td th:text="'#' + ${order.orderId}"></td>
        <td th:text="${#temporals.format(order.orderDate, 'dd-MM-yyyy')}"></td>
        <td th:text="'₹' + ${order.totalAmount}"></td>
        <td><span class="badge bg-info" th:text="${order.status}"></span></td>
        <td><a th:href="@{/orders/{id}(id=${order.orderId})}" class="btn btn-sm btn-outline-primary">Details</a></td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/customer/browse.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Browse Products</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container">
    <a class="navbar-brand" href="/">🛒 MultiVendor Store</a>
    <div class="d-flex gap-2">
      <a href="/cart" class="btn btn-outline-light btn-sm">🛒 Cart</a>
      <a href="/wishlist" class="btn btn-outline-light btn-sm">❤️ Wishlist</a>
      <a href="/logout" class="btn btn-outline-danger btn-sm">Logout</a>
    </div>
  </div>
</nav>
<div class="container py-4">
  <h3>Browse Products</h3>
  <form method="get" action="/products" class="row g-2 mb-4">
    <div class="col-md-5">
      <input type="text" name="search" class="form-control" placeholder="Search products..." th:value="${search}">
    </div>
    <div class="col-md-4">
      <select name="category" class="form-select">
        <option value="">All Categories</option>
        <option th:each="cat : ${categories}" th:value="${cat}" th:text="${cat}" th:selected="${cat == category}"></option>
      </select>
    </div>
    <div class="col-md-3">
      <button type="submit" class="btn btn-primary w-100">Search / Filter</button>
    </div>
  </form>
  <div class="row row-cols-1 row-cols-md-3 g-4">
    <div class="col" th:each="product : ${products}">
      <div class="card h-100 shadow-sm">
        <img th:src="${product.imageUrl}" class="card-img-top" style="height:180px;object-fit:cover" alt="">
        <div class="card-body">
          <h6 class="card-title" th:text="${product.name}"></h6>
          <p class="text-muted small" th:text="${product.category}"></p>
          <p class="fw-bold text-success">₹<span th:text="${product.price}"></span></p>
          <p class="small text-muted" th:text="${product.description}"></p>
        </div>
        <div class="card-footer d-flex gap-2">
          <a th:href="@{/products/{id}(id=${product.productId})}" class="btn btn-outline-primary btn-sm flex-fill">View</a>
          <form method="post" action="/cart/add" class="flex-fill">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <input type="hidden" name="productId" th:value="${product.productId}">
            <input type="hidden" name="quantity" value="1">
            <button type="submit" class="btn btn-primary btn-sm w-100">Add to Cart</button>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
```

### `templates/customer/cart.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>My Cart</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container">
    <a class="navbar-brand" href="/">🛒 Cart</a>
    <a href="/products" class="btn btn-outline-light btn-sm">Continue Shopping</a>
  </div>
</nav>
<div class="container py-4">
  <h3>Shopping Cart</h3>
  <div th:if="${cart.items.empty}" class="alert alert-info">Your cart is empty. <a href="/products">Shop Now</a></div>
  <div th:if="${!cart.items.empty}">
    <table class="table table-bordered">
      <thead class="table-dark">
        <tr><th>Product</th><th>Price</th><th>Qty</th><th>Subtotal</th><th>Action</th></tr>
      </thead>
      <tbody>
        <tr th:each="item : ${cart.items}">
          <td th:text="${item.product.name}"></td>
          <td>₹<span th:text="${item.product.price}"></span></td>
          <td th:text="${item.quantity}"></td>
          <td>₹<span th:text="${item.subtotal}"></span></td>
          <td>
            <form method="post" th:action="@{/cart/remove/{id}(id=${item.cartItemId})}">
              <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
              <button class="btn btn-danger btn-sm">Remove</button>
            </form>
          </td>
        </tr>
      </tbody>
      <tfoot>
        <tr><td colspan="3" class="text-end fw-bold">Total</td><td colspan="2" class="fw-bold text-success">₹<span th:text="${cart.total}"></span></td></tr>
      </tfoot>
    </table>
    <h5>Checkout</h5>
    <form method="post" action="/orders/place" class="row g-3">
      <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
      <div class="col-md-8">
        <input type="text" name="shippingAddress" class="form-control" placeholder="Enter shipping address" required>
      </div>
      <div class="col-md-4">
        <button type="submit" class="btn btn-success w-100">Proceed to Payment</button>
      </div>
    </form>
  </div>
</div>
</body>
</html>
```

### `templates/customer/orders.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>My Orders</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container">
    <a class="navbar-brand" href="/">🛒 MultiVendor Store</a>
    <a href="/customer/dashboard" class="btn btn-outline-light btn-sm">Dashboard</a>
  </div>
</nav>
<div class="container py-4">
  <h3>My Orders</h3>
  <div th:if="${orders.empty}" class="alert alert-info">No orders yet. <a href="/products">Start Shopping</a></div>
  <table class="table table-bordered" th:if="${!orders.empty}">
    <thead class="table-dark">
      <tr><th>Order ID</th><th>Date</th><th>Items</th><th>Total</th><th>Status</th><th>Actions</th></tr>
    </thead>
    <tbody>
      <tr th:each="order : ${orders}">
        <td th:text="'#' + ${order.orderId}"></td>
        <td th:text="${#temporals.format(order.orderDate, 'dd-MM-yyyy HH:mm')}"></td>
        <td th:text="${order.orderItems != null ? order.orderItems.size() : 0}"></td>
        <td>₹<span th:text="${order.totalAmount}"></span></td>
        <td><span class="badge bg-primary" th:text="${order.status}"></span></td>
        <td class="d-flex gap-1">
          <a th:href="@{/orders/{id}(id=${order.orderId})}" class="btn btn-sm btn-outline-info">Details</a>
          <form th:if="${order.status.name() == 'PENDING' || order.status.name() == 'CONFIRMED'}"
                method="post" th:action="@{/orders/cancel/{id}(id=${order.orderId})}">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <button class="btn btn-sm btn-outline-danger">Cancel</button>
          </form>
        </td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/customer/order-detail.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Order Details</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container"><a class="navbar-brand" href="/">🛒 Store</a>
  <a href="/orders" class="btn btn-outline-light btn-sm">Back to Orders</a></div>
</nav>
<div class="container py-4">
  <h3>Order #<span th:text="${order.orderId}"></span></h3>
  <div class="row">
    <div class="col-md-6">
      <div class="card p-3 mb-3">
        <h6>Order Info</h6>
        <p><strong>Date:</strong> <span th:text="${#temporals.format(order.orderDate, 'dd-MM-yyyy HH:mm')}"></span></p>
        <p><strong>Status:</strong> <span class="badge bg-primary" th:text="${order.status}"></span></p>
        <p><strong>Shipping To:</strong> <span th:text="${order.shippingAddress}"></span></p>
        <p><strong>Total:</strong> ₹<span th:text="${order.totalAmount}"></span></p>
      </div>
    </div>
    <div class="col-md-6" th:if="${order.shipment != null}">
      <div class="card p-3 mb-3">
        <h6>Shipment Tracking</h6>
        <p><strong>Tracking #:</strong> <span th:text="${order.shipment.trackingNumber}"></span></p>
        <p><strong>Carrier:</strong> <span th:text="${order.shipment.carrier}"></span></p>
        <p><strong>Delivery Status:</strong> <span class="badge bg-success" th:text="${order.shipment.deliveryStatus}"></span></p>
      </div>
    </div>
  </div>
  <h5>Items Ordered</h5>
  <table class="table table-bordered">
    <thead class="table-secondary">
      <tr><th>Product</th><th>Qty</th><th>Price</th><th>Subtotal</th></tr>
    </thead>
    <tbody>
      <tr th:each="item : ${order.orderItems}">
        <td th:text="${item.product.name}"></td>
        <td th:text="${item.quantity}"></td>
        <td>₹<span th:text="${item.priceAtOrder}"></span></td>
        <td>₹<span th:text="${item.subtotal}"></span></td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/customer/wishlist.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>My Wishlist</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container"><a class="navbar-brand" href="/">🛒 Store</a>
  <a href="/products" class="btn btn-outline-light btn-sm">Browse More</a></div>
</nav>
<div class="container py-4">
  <h3>❤️ My Wishlist</h3>
  <div th:if="${wishlist.products.empty}" class="alert alert-info">Your wishlist is empty.</div>
  <div class="row row-cols-1 row-cols-md-3 g-4" th:if="${!wishlist.products.empty}">
    <div class="col" th:each="product : ${wishlist.products}">
      <div class="card h-100">
        <img th:src="${product.imageUrl}" class="card-img-top" style="height:180px;object-fit:cover" alt="">
        <div class="card-body">
          <h6 th:text="${product.name}"></h6>
          <p class="text-success fw-bold">₹<span th:text="${product.price}"></span></p>
        </div>
        <div class="card-footer d-flex gap-2">
          <form method="post" action="/cart/add" class="flex-fill">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <input type="hidden" name="productId" th:value="${product.productId}">
            <input type="hidden" name="quantity" value="1">
            <button class="btn btn-primary btn-sm w-100">Add to Cart</button>
          </form>
          <form method="post" th:action="@{/wishlist/remove/{id}(id=${product.productId})}" class="flex-fill">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <button class="btn btn-outline-danger btn-sm w-100">Remove</button>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
```

### `templates/payment/checkout.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Checkout</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body class="bg-light">
<div class="container py-5">
  <div class="row justify-content-center">
    <div class="col-md-6">
      <div class="card shadow p-4">
        <h4>💳 Payment — Order #<span th:text="${order.orderId}"></span></h4>
        <p class="text-muted">Total: <strong class="text-success">₹<span th:text="${order.totalAmount}"></span></strong></p>
        <div th:if="${couponError}" class="alert alert-danger" th:text="${couponError}"></div>
        <form method="post" action="/payment/process">
          <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
          <input type="hidden" name="orderId" th:value="${order.orderId}">
          <div class="mb-3">
            <label class="form-label">Payment Method</label>
            <select name="paymentType" class="form-select">
              <option th:each="type : ${paymentTypes}" th:value="${type}" th:text="${type}"></option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-label">Coupon Code (Optional)</label>
            <input type="text" name="couponCode" class="form-control" placeholder="e.g. WELCOME10">
            <div class="form-text">Try: WELCOME10, SAVE20, FLAT50</div>
          </div>
          <button type="submit" class="btn btn-success w-100 btn-lg">Pay Now</button>
        </form>
      </div>
    </div>
  </div>
</div>
</body>
</html>
```

### `templates/payment/success.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Payment Success</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body class="bg-light">
<div class="container py-5 text-center">
  <div class="card shadow p-5 mx-auto" style="max-width:500px">
    <div style="font-size:4rem">✅</div>
    <h3 class="text-success mt-3">Payment Successful!</h3>
    <p>Order #<span th:text="${order.orderId}"></span> confirmed.</p>
    <p>Transaction ID: <code th:text="${payment.transactionId}"></code></p>
    <p>Amount Paid: <strong>₹<span th:text="${payment.amount}"></span></strong></p>
    <div th:if="${discountApplied != null}" class="alert alert-success">
      Coupon discount applied: ₹<span th:text="${discountApplied}"></span>
    </div>
    <a href="/orders" class="btn btn-primary mt-3">View My Orders</a>
    <a href="/products" class="btn btn-outline-secondary mt-3">Continue Shopping</a>
  </div>
</div>
</body>
</html>
```

### `templates/product/detail.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Product Detail</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container"><a class="navbar-brand" href="/">🛒 Store</a>
  <a href="/products" class="btn btn-outline-light btn-sm">Back to Products</a></div>
</nav>
<div class="container py-4">
  <div class="row">
    <div class="col-md-5">
      <img th:src="${product.imageUrl}" class="img-fluid rounded shadow" alt="">
    </div>
    <div class="col-md-7">
      <h2 th:text="${product.name}"></h2>
      <p class="text-muted" th:text="${product.category}"></p>
      <p th:text="${product.description}"></p>
      <h3 class="text-success">₹<span th:text="${product.price}"></span></h3>
      <p>Stock: <span th:text="${product.stock}"></span> units</p>
      <div class="d-flex gap-3 mt-3">
        <form method="post" action="/cart/add">
          <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
          <input type="hidden" name="productId" th:value="${product.productId}">
          <input type="number" name="quantity" value="1" min="1" class="form-control d-inline-block" style="width:80px">
          <button class="btn btn-primary">Add to Cart 🛒</button>
        </form>
        <form method="post" th:action="@{/wishlist/add/{id}(id=${product.productId})}">
          <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
          <button class="btn btn-outline-danger">❤️ Wishlist</button>
        </form>
      </div>
    </div>
  </div>
  <hr>
  <h5>Reviews</h5>
  <div th:if="${product.reviews == null || product.reviews.empty}" class="text-muted">No reviews yet.</div>
  <div th:each="review : ${product.reviews}" class="card mb-2 p-3">
    <div><strong th:text="${review.customer.name}"></strong>
    <span class="text-warning ms-2">⭐ <span th:text="${review.rating}"></span>/5</span></div>
    <p th:text="${review.comment}"></p>
  </div>
  <hr>
  <h5>Write a Review</h5>
  <form method="post" action="/reviews/add" class="row g-2">
    <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
    <input type="hidden" name="productId" th:value="${product.productId}">
    <div class="col-md-2">
      <select name="rating" class="form-select">
        <option value="5">⭐⭐⭐⭐⭐</option>
        <option value="4">⭐⭐⭐⭐</option>
        <option value="3">⭐⭐⭐</option>
        <option value="2">⭐⭐</option>
        <option value="1">⭐</option>
      </select>
    </div>
    <div class="col-md-8">
      <input type="text" name="comment" class="form-control" placeholder="Write your review..." required>
    </div>
    <div class="col-md-2">
      <button class="btn btn-outline-primary w-100">Submit</button>
    </div>
  </form>
</div>
</body>
</html>
```

### `templates/seller/dashboard.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Seller Dashboard</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-success">
  <div class="container">
    <a class="navbar-brand" href="/seller/dashboard">🏪 Seller Panel</a>
    <div class="d-flex gap-2">
      <a href="/seller/products" class="btn btn-outline-light btn-sm">Products</a>
      <a href="/seller/orders" class="btn btn-outline-light btn-sm">Orders</a>
      <a href="/seller/reports" class="btn btn-outline-light btn-sm">Reports</a>
      <a href="/logout" class="btn btn-outline-danger btn-sm">Logout</a>
    </div>
  </div>
</nav>
<div class="container py-4">
  <h3>Welcome, <span th:text="${seller.storeName}"></span> 🏪</h3>
  <div th:if="${seller.sellerStatus.name() != 'APPROVED'}" class="alert alert-warning">
    ⚠️ Your seller account is <strong th:text="${seller.sellerStatus}"></strong>. Awaiting admin approval.
  </div>
  <div class="row mt-3">
    <div class="col-md-4">
      <div class="card bg-primary text-white text-center p-3">
        <h4 th:text="${products.size()}">0</h4><p>Total Products</p>
      </div>
    </div>
    <div class="col-md-4">
      <div class="card bg-warning text-dark text-center p-3">
        <h4 th:text="${orders.size()}">0</h4><p>Total Orders</p>
      </div>
    </div>
    <div class="col-md-4">
      <div class="card bg-success text-white text-center p-3">
        <h4 th:text="${seller.sellerStatus}">PENDING</h4><p>Account Status</p>
      </div>
    </div>
  </div>
  <div class="mt-4">
    <a href="/seller/products/add" class="btn btn-success">+ Add New Product</a>
  </div>
</div>
</body>
</html>
```

### `templates/seller/products.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Manage Products</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-success">
  <div class="container">
    <a class="navbar-brand" href="/seller/dashboard">🏪 Seller Panel</a>
    <a href="/seller/products/add" class="btn btn-light btn-sm">+ Add Product</a>
  </div>
</nav>
<div class="container py-4">
  <h3>My Products</h3>
  <table class="table table-bordered">
    <thead class="table-dark">
      <tr><th>Name</th><th>Category</th><th>Price</th><th>Stock</th><th>Status</th><th>Actions</th></tr>
    </thead>
    <tbody>
      <tr th:each="product : ${products}">
        <td th:text="${product.name}"></td>
        <td th:text="${product.category}"></td>
        <td>₹<span th:text="${product.price}"></span></td>
        <td th:text="${product.stock}"></td>
        <td><span class="badge" th:classappend="${product.active} ? 'bg-success' : 'bg-danger'" th:text="${product.active} ? 'Active' : 'Inactive'"></span></td>
        <td class="d-flex gap-1">
          <a th:href="@{/seller/products/edit/{id}(id=${product.productId})}" class="btn btn-sm btn-warning">Edit</a>
          <form method="post" th:action="@{/seller/products/delete/{id}(id=${product.productId})}">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <button class="btn btn-sm btn-danger">Delete</button>
          </form>
        </td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/seller/add-product.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Add Product</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-success">
  <div class="container"><a class="navbar-brand" href="/seller/dashboard">🏪 Seller Panel</a></div>
</nav>
<div class="container py-4">
  <div class="row justify-content-center">
    <div class="col-md-7">
      <div class="card shadow p-4">
        <h4>Add New Product</h4>
        <form method="post" action="/seller/products/add">
          <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
          <div class="mb-3"><label class="form-label">Product Name</label>
            <input type="text" name="name" class="form-control" required></div>
          <div class="mb-3"><label class="form-label">Description</label>
            <textarea name="description" class="form-control" rows="3"></textarea></div>
          <div class="row">
            <div class="col mb-3"><label class="form-label">Price (₹)</label>
              <input type="number" name="price" class="form-control" step="0.01" required></div>
            <div class="col mb-3"><label class="form-label">Stock</label>
              <input type="number" name="stock" class="form-control" required></div>
          </div>
          <div class="mb-3"><label class="form-label">Category</label>
            <select name="category" class="form-select">
              <option>Electronics</option><option>Footwear</option>
              <option>Clothing</option><option>Bags</option>
              <option>Books</option><option>Home</option>
            </select></div>
          <div class="mb-3"><label class="form-label">Image URL (optional)</label>
            <input type="url" name="imageUrl" class="form-control" placeholder="https://..."></div>
          <button type="submit" class="btn btn-success w-100">Add Product</button>
        </form>
      </div>
    </div>
  </div>
</div>
</body>
</html>
```

### `templates/seller/orders.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Seller Orders</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-success">
  <div class="container"><a class="navbar-brand" href="/seller/dashboard">🏪 Seller Panel</a></div>
</nav>
<div class="container py-4">
  <h3>Orders Received</h3>
  <table class="table table-bordered">
    <thead class="table-dark">
      <tr><th>Order ID</th><th>Customer</th><th>Amount</th><th>Status</th><th>Update Status</th></tr>
    </thead>
    <tbody>
      <tr th:each="order : ${orders}">
        <td th:text="'#' + ${order.orderId}"></td>
        <td th:text="${order.customer.name}"></td>
        <td>₹<span th:text="${order.totalAmount}"></span></td>
        <td><span class="badge bg-primary" th:text="${order.status}"></span></td>
        <td>
          <form method="post" th:action="@{/seller/orders/update/{id}(id=${order.orderId})}" class="d-flex gap-2">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <select name="status" class="form-select form-select-sm">
              <option value="CONFIRMED">CONFIRMED</option>
              <option value="PROCESSING">PROCESSING</option>
              <option value="SHIPPED">SHIPPED</option>
              <option value="DELIVERED">DELIVERED</option>
            </select>
            <button class="btn btn-sm btn-success">Update</button>
          </form>
        </td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/seller/reports.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Sales Reports</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-success">
  <div class="container"><a class="navbar-brand" href="/seller/dashboard">🏪 Seller Panel</a></div>
</nav>
<div class="container py-4">
  <h3>Sales Reports</h3>
  <form method="post" action="/seller/reports/generate" class="mb-3">
    <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
    <button class="btn btn-primary">📊 Generate New Report</button>
  </form>
  <table class="table table-bordered">
    <thead class="table-dark">
      <tr><th>Report ID</th><th>Type</th><th>Total Orders</th><th>Revenue</th><th>Generated At</th></tr>
    </thead>
    <tbody>
      <tr th:each="report : ${reports}">
        <td th:text="${report.reportId}"></td>
        <td th:text="${report.reportType}"></td>
        <td th:text="${report.totalOrders}"></td>
        <td>₹<span th:text="${report.totalRevenue}"></span></td>
        <td th:text="${#temporals.format(report.generatedAt, 'dd-MM-yyyy HH:mm')}"></td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/admin/dashboard.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Admin Dashboard</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-danger">
  <div class="container">
    <a class="navbar-brand" href="/admin/dashboard">🔧 Admin Panel</a>
    <div class="d-flex gap-2">
      <a href="/admin/sellers" class="btn btn-outline-light btn-sm">Sellers</a>
      <a href="/admin/users" class="btn btn-outline-light btn-sm">Users</a>
      <a href="/admin/orders" class="btn btn-outline-light btn-sm">Orders</a>
      <a href="/admin/reports" class="btn btn-outline-light btn-sm">Reports</a>
      <a href="/logout" class="btn btn-outline-light btn-sm">Logout</a>
    </div>
  </div>
</nav>
<div class="container py-4">
  <h3>Admin Dashboard</h3>
  <div class="row mt-3">
    <div class="col-md-3">
      <div class="card bg-primary text-white text-center p-3">
        <h4 th:text="${totalUsers}">0</h4><p>Total Users</p>
      </div>
    </div>
    <div class="col-md-3">
      <div class="card bg-success text-white text-center p-3">
        <h4 th:text="${totalOrders}">0</h4><p>Total Orders</p>
      </div>
    </div>
    <div class="col-md-3">
      <div class="card bg-warning text-dark text-center p-3">
        <h4 th:text="${pendingSellers}">0</h4><p>Pending Sellers</p>
      </div>
    </div>
    <div class="col-md-3">
      <div class="card bg-info text-white text-center p-3">
        <h4 th:text="${allSellers.size()}">0</h4><p>Total Sellers</p>
      </div>
    </div>
  </div>
  <h5 class="mt-4">Pending Seller Approvals</h5>
  <table class="table table-bordered">
    <thead class="table-dark">
      <tr><th>Name</th><th>Email</th><th>Store</th><th>Status</th><th>Actions</th></tr>
    </thead>
    <tbody>
      <tr th:each="seller : ${allSellers}">
        <td th:text="${seller.name}"></td>
        <td th:text="${seller.email}"></td>
        <td th:text="${seller.storeName}"></td>
        <td><span class="badge" th:classappend="${seller.sellerStatus.name() == 'APPROVED'} ? 'bg-success' : (${seller.sellerStatus.name() == 'PENDING'} ? 'bg-warning text-dark' : 'bg-danger')" th:text="${seller.sellerStatus}"></span></td>
        <td class="d-flex gap-1">
          <form method="post" th:action="@{/admin/sellers/approve/{id}(id=${seller.userId})}">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <button class="btn btn-sm btn-success">Approve</button>
          </form>
          <form method="post" th:action="@{/admin/sellers/reject/{id}(id=${seller.userId})}">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <button class="btn btn-sm btn-danger">Reject</button>
          </form>
        </td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/admin/users.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Manage Users</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-danger">
  <div class="container"><a class="navbar-brand" href="/admin/dashboard">🔧 Admin Panel</a></div>
</nav>
<div class="container py-4">
  <h3>All Users</h3>
  <table class="table table-bordered">
    <thead class="table-dark"><tr><th>ID</th><th>Name</th><th>Email</th><th>Role</th><th>Action</th></tr></thead>
    <tbody>
      <tr th:each="user : ${users}">
        <td th:text="${user.userId}"></td>
        <td th:text="${user.name}"></td>
        <td th:text="${user.email}"></td>
        <td><span class="badge bg-secondary" th:text="${user.role}"></span></td>
        <td>
          <form method="post" th:action="@{/admin/users/delete/{id}(id=${user.userId})}">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <button class="btn btn-sm btn-danger">Delete</button>
          </form>
        </td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/admin/orders.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Monitor Orders</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-danger">
  <div class="container"><a class="navbar-brand" href="/admin/dashboard">🔧 Admin Panel</a></div>
</nav>
<div class="container py-4">
  <h3>All Orders</h3>
  <table class="table table-bordered">
    <thead class="table-dark">
      <tr><th>Order ID</th><th>Customer</th><th>Amount</th><th>Date</th><th>Status</th></tr>
    </thead>
    <tbody>
      <tr th:each="order : ${orders}">
        <td th:text="'#' + ${order.orderId}"></td>
        <td th:text="${order.customer.name}"></td>
        <td>₹<span th:text="${order.totalAmount}"></span></td>
        <td th:text="${#temporals.format(order.orderDate, 'dd-MM-yyyy')}"></td>
        <td><span class="badge bg-info" th:text="${order.status}"></span></td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/admin/reports.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>System Reports</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-danger">
  <div class="container"><a class="navbar-brand" href="/admin/dashboard">🔧 Admin Panel</a></div>
</nav>
<div class="container py-4">
  <h3>Generate System Reports</h3>
  <table class="table table-bordered">
    <thead class="table-dark"><tr><th>Seller</th><th>Store</th><th>Action</th></tr></thead>
    <tbody>
      <tr th:each="seller : ${sellers}">
        <td th:text="${seller.name}"></td>
        <td th:text="${seller.storeName}"></td>
        <td>
          <form method="post" th:action="@{/admin/reports/generate/{id}(id=${seller.userId})}">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
            <button class="btn btn-sm btn-primary">Generate Report</button>
          </form>
        </td>
      </tr>
    </tbody>
  </table>
</div>
</body>
</html>
```

### `templates/customer/profile.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>My Profile</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-dark">
  <div class="container"><a class="navbar-brand" href="/">🛒 Store</a>
  <a href="/customer/dashboard" class="btn btn-outline-light btn-sm">Dashboard</a></div>
</nav>
<div class="container py-4">
  <div class="card p-4 mx-auto" style="max-width:500px">
    <h4>My Profile</h4>
    <p><strong>Name:</strong> <span th:text="${customer.name}"></span></p>
    <p><strong>Email:</strong> <span th:text="${customer.email}"></span></p>
    <p><strong>Role:</strong> <span th:text="${customer.role}"></span></p>
  </div>
</div>
</body>
</html>
```

### `templates/seller/edit-product.html`
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><meta charset="UTF-8"><title>Edit Product</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
<body>
<nav class="navbar navbar-dark bg-success">
  <div class="container"><a class="navbar-brand" href="/seller/dashboard">🏪 Seller Panel</a></div>
</nav>
<div class="container py-4">
  <div class="row justify-content-center">
    <div class="col-md-7">
      <div class="card shadow p-4">
        <h4>Edit Product</h4>
        <form method="post" th:action="@{/seller/products/edit/{id}(id=${product.productId})}">
          <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
          <div class="mb-3"><label class="form-label">Name</label>
            <input type="text" name="name" class="form-control" th:value="${product.name}" required></div>
          <div class="mb-3"><label class="form-label">Description</label>
            <textarea name="description" class="form-control" rows="3" th:text="${product.description}"></textarea></div>
          <div class="row">
            <div class="col mb-3"><label class="form-label">Price (₹)</label>
              <input type="number" name="price" class="form-control" th:value="${product.price}" step="0.01" required></div>
            <div class="col mb-3"><label class="form-label">Stock</label>
              <input type="number" name="stock" class="form-control" th:value="${product.stock}" required></div>
          </div>
          <div class="mb-3"><label class="form-label">Category</label>
            <select name="category" class="form-select">
              <option th:selected="${product.category == 'Electronics'}">Electronics</option>
              <option th:selected="${product.category == 'Footwear'}">Footwear</option>
              <option th:selected="${product.category == 'Clothing'}">Clothing</option>
              <option th:selected="${product.category == 'Bags'}">Bags</option>
              <option th:selected="${product.category == 'Books'}">Books</option>
              <option th:selected="${product.category == 'Home'}">Home</option>
            </select></div>
          <button type="submit" class="btn btn-warning w-100">Update Product</button>
        </form>
      </div>
    </div>
  </div>
</div>
</body>
</html>
```

---

## 🚀 MAIN APPLICATION CLASS

### `MultivendorEcommerceApplication.java`
```java
package com.ooad.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MultivendorEcommerceApplication {
    public static void main(String[] args) {
        SpringApplication.run(MultivendorEcommerceApplication.class, args);
    }
}
```

---

## 🗂️ MISSING REPOSITORY (add this)

### `repository/InventoryRepository.java`
```java
package com.ooad.ecommerce.repository;
import com.ooad.ecommerce.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
public interface InventoryRepository extends JpaRepository<Inventory, Long> {}
```

---

## 🏃 COMMANDS TO BUILD AND RUN

### Prerequisites
Make sure you have installed:
- Java 17+ → `java -version`
- Maven 3.8+ → `mvn -version`

### Step 1 — Create the project
```bash
mkdir multivendor-ecommerce
cd multivendor-ecommerce
```

### Step 2 — Generate the entire structure
Codex: Create all files and directories as defined above.

### Step 3 — Build the project
```bash
mvn clean install -DskipTests
```

### Step 4 — Run the application
```bash
mvn spring-boot:run
```

### Step 5 — Open in browser
```
http://localhost:8080
```

### Step 6 — H2 Console (optional, view database)
```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:ecommercedb
Username: sa
Password: (leave empty)
```

---

## 🧪 TEST CREDENTIALS

| Role     | Email                | Password     |
|----------|----------------------|--------------|
| Admin    | admin@store.com      | password123  |
| Seller   | seller1@store.com    | password123  |
| Customer | alice@example.com    | password123  |
| Customer | bob@example.com      | password123  |

---

## 🗺️ URL MAP

| URL                          | Access       | Description                        |
|------------------------------|--------------|------------------------------------|
| `/`                          | Public       | Home page with products             |
| `/login`                     | Public       | Login                               |
| `/register`                  | Public       | Register (Customer / Seller)        |
| `/products`                  | Public       | Browse & search products            |
| `/products/{id}`             | Public       | Product detail + reviews            |
| `/customer/dashboard`        | CUSTOMER     | Customer dashboard                  |
| `/cart`                      | CUSTOMER     | View cart                           |
| `/cart/add`                  | CUSTOMER     | Add to cart (POST)                  |
| `/orders`                    | CUSTOMER     | My orders                           |
| `/orders/place`              | CUSTOMER     | Place order (POST)                  |
| `/orders/cancel/{id}`        | CUSTOMER     | Cancel order (POST)                 |
| `/wishlist`                  | CUSTOMER     | Wishlist ⭐ EXTRA MAJOR             |
| `/payment/checkout/{id}`     | CUSTOMER     | Payment page                        |
| `/payment/process`           | CUSTOMER     | Process payment (POST)              |
| `/reviews/add`               | CUSTOMER     | Add review (POST)                   |
| `/seller/dashboard`          | SELLER       | Seller dashboard                    |
| `/seller/products`           | SELLER       | Manage products                     |
| `/seller/products/add`       | SELLER       | Add product                         |
| `/seller/orders`             | SELLER       | Process customer orders             |
| `/seller/reports`            | SELLER       | View & generate sales reports       |
| `/admin/dashboard`           | ADMIN        | Admin dashboard                     |
| `/admin/sellers`             | ADMIN        | Approve/Reject sellers              |
| `/admin/users`               | ADMIN        | Manage all users                    |
| `/admin/orders`              | ADMIN        | Monitor all orders                  |
| `/admin/reports`             | ADMIN        | Generate system reports             |
| `/h2-console`                | Dev          | Database console                    |

---

## 📐 DESIGN PRINCIPLES MAPPING

| Principle                       | Applied In                                               |
|---------------------------------|----------------------------------------------------------|
| Single Responsibility (SRP)     | Each service handles exactly one domain entity           |
| Open/Closed (OCP)               | PaymentFactory — add new payment type without changes    |
| Dependency Inversion (DIP)      | OrderService uses OrderObserver interface, not impl      |
| Interface Segregation (ISP)     | PaymentStrategy — small, focused interface               |

---

## 📊 FEATURE SUMMARY

### Major Use Cases (5 = 4 required + 1 extra ⭐)
1. ✅ Seller Registration & Approval
2. ✅ Product Listing & Inventory Management
3. ✅ Order Placement & Payment Processing
4. ✅ Order Fulfillment & Delivery Tracking
5. ⭐ **Wishlist Management** (EXTRA)

### Minor Use Cases (5 = 4 required + 1 extra ⭐)
1. ✅ Product Search & Filtering
2. ✅ Order Cancellation / Return
3. ✅ Review & Rating Management
4. ✅ Admin Reporting & Monitoring
5. ⭐ **Coupon / Discount Code System** (EXTRA)

---

## ⚠️ CODEX FINAL CHECKLIST

Before finishing, verify:
- [ ] All Java files have correct `package` declarations
- [ ] `pom.xml` has all dependencies listed above
- [ ] `application.properties` has H2 config
- [ ] `data.sql` is in `src/main/resources/`
- [ ] All Thymeleaf templates use `th:` namespace
- [ ] All POST forms include CSRF token: `<input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>`
- [ ] `SecurityConfig` permits `/`, `/register`, `/login`, `/products/**`, `/h2-console/**`
- [ ] `UserService` implements `UserDetailsService`
- [ ] `OrderEventPublisher` is injected with all `OrderObserver` beans
- [ ] All enums are in `com.ooad.ecommerce.enums` package
- [ ] Run `mvn clean install` successfully before declaring done
