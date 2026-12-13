# FreshVend – Smart Fruit Vending System

## 1. Giới thiệu

FreshVend là hệ thống máy bán trái cây tự động thông minh tích hợp IoT. Hệ thống hỗ trợ khách hàng lựa chọn trái cây, đặt hàng, thanh toán và theo dõi quá trình cấp phát sản phẩm. Nhân viên có thể quản lý sản phẩm, tồn kho và giám sát tình trạng hoạt động của máy.

## 2. Công nghệ sử dụng

| Thành phần | Công nghệ |
|---|---|
| Backend | Java 21, Spring Boot |
| Frontend | React, Vite, JavaScript |
| Database | PostgreSQL |
| API | RESTful API |
| Security | Spring Security, BCrypt, RBAC, CSRF |
| Công cụ quản lý mã nguồn | Git, GitHub |
| IoT | ESP32, mô phỏng dữ liệu cảm biến |

## 3. Chức năng chính

### 3.1. Khách hàng
- Xem danh sách trái cây.
- Tìm kiếm và lựa chọn sản phẩm.
- Thêm sản phẩm vào giỏ hàng.
- Đặt hàng và thanh toán mô phỏng.
- Xem thông tin đơn hàng và biên nhận.

### 3.2. Quản lý nhân viên
- Đăng nhập và phân quyền tài khoản.
- Quản lý danh sách sản phẩm.
- Theo dõi dữ liệu cảm biến IoT.
- Xem thông tin doanh thu theo quyền được cấp.

### 3.3. Hệ thống IoT
- Theo dõi nhiệt độ và độ ẩm.
- Giám sát trạng thái thiết bị.
- Phát hiện và cảnh báo khi nhiệt độ vượt ngưỡng.
- Hỗ trợ mô phỏng quá trình cấp phát trái cây.

## 4. Cấu trúc dự án

- `backend/`: Mã nguồn Java Spring Boot và REST API.
- `frontend/`: Giao diện React và các file giao diện cũ.
- `docs/`: Tài liệu phân tích, thiết kế, kiểm thử và cơ sở dữ liệu.
- `firmware/`: Mã nguồn firmware ESP32.
- `iot/`: Thành phần mô phỏng và xử lý IoT.

## 5. Hướng dẫn cài đặt

### Yêu cầu môi trường
- JDK 21.
- Node.js và npm.
- PostgreSQL.
- Git.

### Bước 1: Tạo cơ sở dữ liệu
- Tạo database tên `freshvend`.
- Import dữ liệu từ `docs/freshvend_demo.sql`.
- Thiết lập biến môi trường `DB_PASSWORD` theo mật khẩu PostgreSQL của máy.

### Bước 2: Chạy Backend

Mở terminal tại thư mục `backend`:

```bash
mvn spring-boot:run
```

Backend mặc định chạy tại:

`http://localhost:8080`

### Bước 3: Chạy Frontend React

Mở terminal khác tại thư mục `frontend`:

```bash
npm install
npm run dev
```

Mở địa chỉ Vite hiển thị trong terminal để truy cập giao diện.

### Bước 4: Truy cập API

Swagger UI:

`http://localhost:8080/swagger-ui/index.html`

## 6. Tài khoản kiểm thử

| Tài khoản | Mật khẩu | Vai trò |
|---|---|---|
| admin | Demo@admin2026 | ADMIN |
| operator01 | Demo@operator012026 | OPERATOR |
| maintenance01 | Demo@maintenance012026 | MAINTENANCE |
| operator02 | Demo@operator022026 | MAINTENANCE |

## 7. Phạm vi mô phỏng

Đây là dự án phục vụ học phần Lập trình Java. Các chức năng thanh toán, cấp phát sản phẩm và thiết bị IoT được mô phỏng bằng phần mềm và API, không thực hiện giao dịch tiền thật.

## 8. Quản lý dự án

Mã nguồn và tài liệu dự án được quản lý bằng Git và GitHub. Lịch sử commit được sử dụng để theo dõi quá trình phát triển và đóng góp của các thành viên.
