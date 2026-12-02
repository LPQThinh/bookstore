CREATE DATABASE IF NOT EXISTS bookstore
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bookstore;

CREATE TABLE IF NOT EXISTS categories (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS books (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    author VARCHAR(150) NOT NULL,
    description TEXT,
    price DECIMAL(12,2) NOT NULL DEFAULT 0,
    quantity INT NOT NULL DEFAULT 0,
    category_id BIGINT NULL,
    CONSTRAINT fk_books_category FOREIGN KEY (category_id)
        REFERENCES categories(id) ON UPDATE CASCADE ON DELETE SET NULL
);

INSERT IGNORE INTO categories (id, name, description) VALUES
(1, 'Công nghệ thông tin', 'Sách lập trình, phần mềm và công nghệ'),
(2, 'Kinh tế', 'Sách kinh doanh và kinh tế'),
(3, 'Văn học', 'Tiểu thuyết và tác phẩm văn học');

INSERT INTO books (title, author, description, price, quantity, category_id)
SELECT 'Lập trình Java căn bản', 'Nguyễn Văn A', 'Giới thiệu nền tảng lập trình Java.', 120000, 20, 1
WHERE NOT EXISTS (SELECT 1 FROM books WHERE title = 'Lập trình Java căn bản');
INSERT INTO books (title, author, description, price, quantity, category_id)
SELECT 'Clean Code', 'Robert C. Martin', 'Các nguyên tắc viết mã nguồn sạch.', 250000, 12, 1
WHERE NOT EXISTS (SELECT 1 FROM books WHERE title = 'Clean Code');
INSERT INTO books (title, author, description, price, quantity, category_id)
SELECT 'Nhà giả kim', 'Paulo Coelho', 'Tiểu thuyết nổi tiếng.', 90000, 15, 3
WHERE NOT EXISTS (SELECT 1 FROM books WHERE title = 'Nhà giả kim');
