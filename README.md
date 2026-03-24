# Quản lý sản phẩm (Java Swing + JDBC)

Ứng dụng Desktop quản lý sản phẩm cơ bản (CRUD) sử dụng Java Swing làm giao diện và JDBC để kết nối MySQL.

---

## Tính năng
- Hiển thị danh sách sản phẩm (JTable)
- Thêm sản phẩm (Tên, Giá, Số lượng)
- Cập nhật thông tin sản phẩm
- Xóa sản phẩm
- Reset form nhập liệu

---

## Công nghệ sử dụng
- Java (Swing)
- MySQL
- JDBC (MySQL Connector/J)
- IDE: Eclipse / IntelliJ / NetBeans

---

## Cấu trúc chính
- `ProductManagerUI.java`: Giao diện và xử lý CRUD
- `shopdb.sql`: Script tạo database và dữ liệu mẫu
- `mysql-connector-j.jar`: Driver kết nối MySQL

---

## Yêu cầu
- JDK 8 trở lên
- MySQL Server (XAMPP, Workbench,...)
- IDE Java (khuyến nghị Eclipse)

---

## Cài đặt và chạy

### 1. Tạo database
```sql
CREATE DATABASE shopdb;
USE shopdb;

CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    price DECIMAL(10,2),
    quantity INT
);
