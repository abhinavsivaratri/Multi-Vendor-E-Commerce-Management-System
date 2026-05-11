-- Passwords are BCrypt of "password123"
INSERT INTO app_user (dtype, user_id, name, email, password, role, seller_status, store_name, phone)
VALUES
('Admin',    1, 'Super Admin',  'admin@store.com',    '$2a$10$NYqnZQb/.qwnx2FwvzZgXe4RPyj5BYeJMm4uydL8Fu3hsKXD5qtze', 'ADMIN',    NULL,       NULL,        NULL),
('Seller',   2, 'John Vendor',  'seller1@store.com',  '$2a$10$NYqnZQb/.qwnx2FwvzZgXe4RPyj5BYeJMm4uydL8Fu3hsKXD5qtze', 'SELLER',   'APPROVED', 'Johns Shop','9876543210'),
('Seller',   3, 'Jane Vendor',  'seller2@store.com',  '$2a$10$NYqnZQb/.qwnx2FwvzZgXe4RPyj5BYeJMm4uydL8Fu3hsKXD5qtze', 'SELLER',   'PENDING',  'Jane''s Boutique','9876543211'),
('Customer', 4, 'Alice Kumar',  'alice@example.com',  '$2a$10$NYqnZQb/.qwnx2FwvzZgXe4RPyj5BYeJMm4uydL8Fu3hsKXD5qtze', 'CUSTOMER', NULL,       NULL,        NULL),
('Customer', 5, 'Bob Sharma',   'bob@example.com',    '$2a$10$NYqnZQb/.qwnx2FwvzZgXe4RPyj5BYeJMm4uydL8Fu3hsKXD5qtze', 'CUSTOMER', NULL,       NULL,        NULL);

INSERT INTO product (product_id, name, description, price, stock, category, image_url, seller_id, active)
VALUES
(1, 'Wireless Headphones', 'Noise-cancelling over-ear headphones', 2999.00, 50, 'Electronics', '/images/products/headphones.svg', 2, true),
(2, 'Running Shoes',       'Lightweight sports shoes size 7-11',    1499.00, 30, 'Footwear',    '/images/products/shoes.svg',       2, true),
(3, 'Silk Saree',          'Handwoven Kanjivaram silk saree',        4999.00, 15, 'Clothing',    '/images/products/saree.svg',       2, true),
(4, 'Backpack',            '30L waterproof travel backpack',         1299.00, 40, 'Bags',        '/images/products/backpack.svg',    2, true),
(5, 'Smartwatch',          'Fitness tracker with heart rate monitor',3499.00, 20, 'Electronics', '/images/products/smartwatch.svg',  2, true);

ALTER TABLE app_user ALTER COLUMN user_id RESTART WITH 1000;
ALTER TABLE product ALTER COLUMN product_id RESTART WITH 1000;

INSERT INTO inventory (inventory_id, quantity_in_stock, reorder_level, product_id)
VALUES
(1, 50, 10, 1),
(2, 30, 5,  2),
(3, 15, 3,  3),
(4, 40, 8,  4),
(5, 20, 4,  5);

ALTER TABLE inventory ALTER COLUMN inventory_id RESTART WITH 1000;

INSERT INTO coupon (coupon_id, code, discount_percent, active, min_order_value)
VALUES
(1, 'WELCOME10', 10.0, true, 500.0),
(2, 'SAVE20',    20.0, true, 1000.0),
(3, 'FLAT50',     5.0, true, 200.0);

ALTER TABLE coupon ALTER COLUMN coupon_id RESTART WITH 1000;

INSERT INTO cart (cart_id, customer_id)
VALUES
(1, 4),
(2, 5);

ALTER TABLE cart ALTER COLUMN cart_id RESTART WITH 1000;

INSERT INTO wishlist (wishlist_id, customer_id)
VALUES
(1, 4),
(2, 5);

ALTER TABLE wishlist ALTER COLUMN wishlist_id RESTART WITH 1000;
