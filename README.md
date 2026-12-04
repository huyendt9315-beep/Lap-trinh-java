# FreshVend – Smart Fruit Vending System

## 1. Giới thiệu

FreshVend là hệ thống quản lý máy bán trái cây tự động tích hợp IoT, được xây dựng dưới dạng Java Web Application.

## 2. Công nghệ sử dụng

- Backend: Java 21, Spring Boot, Maven.
- Frontend: HTML, CSS, JavaScript.
- Database: PostgreSQL 17.
- API: RESTful API, Swagger.
- Security: Spring Security, BCrypt, RBAC, CSRF.

## 3. Chức năng chính

- Xem sản phẩm, giỏ hàng và đặt hàng.
- Thanh toán bằng tiền mặt, QR, MoMo, ZaloPay và thẻ.
- Quản lý sản phẩm và tồn kho.
- Giám sát nhiệt độ, độ ẩm và cảnh báo IoT.
- Xử lý giao hàng và hoàn tiền.
- Thống kê doanh thu.
- Quản lý tài khoản và phân quyền nhân viên.

## 4. Hướng dẫn cài đặt

### Bước 1: Chuẩn bị môi trường

Cài đặt JDK 21, Maven, PostgreSQL 17 và Eclipse hoặc IDE hỗ trợ Java.

### Bước 2: Cài đặt database

- Tạo database có tên `freshvend`.
- Import file `docs/freshvend_demo.sql` bằng công cụ psql.
- Thiết lập biến môi trường `DB_PASSWORD` bằng mật khẩu PostgreSQL trên máy.

### Bước 3: Chạy Backend

Mở terminal tại thư mục backend và thực hiện:

`mvn spring-boot:run`

### Bước 4: Truy cập hệ thống

- Website: http://localhost:8080/FreshVend_API.html
- Swagger: http://localhost:8080/swagger-ui/index.html

## 5. Tài khoản kiểm thử

| Tài khoản | Mật khẩu | Quyền |
|---|---|---|
| admin | Demo@admin2026 | ADMIN |
| operator01 | Demo@operator012026 | OPERATOR |
| maintenance01 | Demo@maintenance012026 | MAINTENANCE |
| operator02 | Demo@operator022026 | MAINTENANCE |

## 6. Phạm vi triển khai

Hệ thống được xây dựng phục vụ đồ án học phần Lập trình Java. Các chức năng thanh toán, cấp phát sản phẩm và thiết bị IoT được mô phỏng thông qua phần mềm và API.

Dữ liệu mẫu chỉ phục vụ kiểm thử. Khi kiểm thử vào thời điểm khác, cần kiểm tra hạn sử dụng của các lô trái cây.

## 7. Quản lý dự án

Source code, tài liệu phân tích thiết kế, kế hoạch làm việc và lịch sử phát triển được quản lý thông qua GitHub.
