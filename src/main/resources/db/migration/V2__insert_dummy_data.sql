-- Categories
INSERT INTO categories (name, slug) VALUES
('Electronics', 'electronics'),
('Fashion', 'fashion'),
('Home & Kitchen', 'home-kitchen');

-- Products
INSERT INTO products (name, description, price, stock, image_url, category_id) VALUES
('Smartphone', 'Latest 5G smartphone with AMOLED display', 29999, 20, 'https://dummyimage.com/300x300', 1),
('Wireless Earbuds', 'Noise cancelling earbuds with long battery life', 1999, 50, 'https://dummyimage.com/300x300', 1),
('Men T-Shirt', '100% cotton comfortable shirt', 499, 100, 'https://dummyimage.com/300x300', 2),
('Non-Stick Pan', 'Durable non-stick pan for cooking', 799, 40, 'https://dummyimage.com/300x300', 3);
