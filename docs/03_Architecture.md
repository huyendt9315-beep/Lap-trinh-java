# FRESHVEND – SYSTEM ARCHITECTURE DESIGN

**Phiên bản:** 1.0 – FIX7  
**Đề tài:** Máy bán trái cây tự động thông minh tích hợp IoT, quản lý tồn kho và chuỗi lạnh.

## 1. Mục đích và phạm vi

Tài liệu mô tả kiến trúc của bản Java Web Application demo. Kiến trúc phần cứng thật và triển khai cloud là định hướng, không phải kết quả đã nghiệm thu. Các sơ đồ dưới đây là mô hình hóa logic theo chức năng FIX7 đã trao đổi, không phải sơ đồ tự động trích xuất từ toàn bộ repository.

## 2. Công nghệ và kiến trúc tổng thể

| Thành phần | Công nghệ / trách nhiệm |
|---|---|
| Presentation | HTML, CSS, JavaScript; giao diện Customer và quản trị theo vai trò |
| API | Java 21, Spring Boot, REST, JSON, Swagger/OpenAPI |
| Business | Service xử lý đơn hàng, thanh toán, cấp phát, tồn kho, cảnh báo, báo cáo và tài khoản |
| Persistence | Spring Data JPA, PostgreSQL |
| Security | Spring Security, HTTP Session, BCrypt, CSRF, RBAC |
| IoT | API nhận telemetry và sự kiện cấp phát mô phỏng |
| Build và quản lý mã nguồn | Maven, Git/GitHub |

### 2.1. Component Diagram

```mermaid
flowchart TB
  C[Customer Web UI] --> SEC[Spring Security]
  A[Admin / Operator / Maintenance Web UI] --> SEC[Spring Security]
  SEC --> API
  I[IoT simulator] --> SEC
  P[Payment simulator] --> SEC
  API --> S[Business Services]
  S --> R[JPA Repositories]
  R --> DB[(PostgreSQL)]
  SW[Swagger UI] --> SEC
```

Mọi yêu cầu HTTP đi qua cấu hình bảo mật; đường dẫn công khai của khách hàng và callback mô phỏng được cho phép theo cấu hình demo. Giao diện không truy cập trực tiếp database. Controller tiếp nhận yêu cầu, Service xử lý nghiệp vụ, Repository truy xuất dữ liệu.

### 2.2. Các module nghiệp vụ

| Module | Trách nhiệm |
|---|---|
| Catalog / Product | Danh mục, giá, trạng thái sản phẩm |
| Order | Tạo đơn, kiểm tra máy và tồn kho, thời hạn giữ đơn |
| Payment / Gateway | Tạo và xác nhận thanh toán mô phỏng, tính tiền thừa CASH |
| Dispense / Refund | Lệnh cấp phát FIFO, sự kiện kết quả, thử lại, hoàn tiền mô phỏng |
| Slot / StockLot | Vị trí ngăn, nhập hàng, hạn sử dụng, số lượng tồn |
| Machine / Telemetry / Alert | Trạng thái máy, nhiệt độ, độ ẩm, cửa, cảnh báo |
| Auth / User | Đăng nhập, đăng xuất, tài khoản, vai trò, khóa và đặt lại mật khẩu |
| Report | Tổng hợp doanh thu, hoàn tiền, sản phẩm và phương thức thanh toán |

## 3. Use Case Diagram (biểu diễn bằng Mermaid)

```mermaid
flowchart LR
  C[Customer] --> U1([Xem sản phẩm và giỏ hàng])
  C --> U2([Đặt hàng và thanh toán mô phỏng])
  C --> U3([Xem kết quả cấp phát])
  O[Operator] --> U4([Quản lý sản phẩm và nhập hàng])
  O --> U5([Xem trạng thái máy])
  M[Maintenance] --> U5
  M --> U6([Giám sát và xử lý cảnh báo])
  A[Admin] --> U4
  A --> U5
  A --> U6
  A --> U7([Quản lý tài khoản và vai trò])
  A --> U8([Xem báo cáo và xác nhận hoàn tiền])
  I[IoT simulator] --> U9([Gửi telemetry và kết quả cấp phát])
```

## 4. Activity Diagram – Mua hàng

```mermaid
flowchart TD
  S([Bắt đầu]) --> C[Lựa chọn sản phẩm và cập nhật giỏ hàng]
  C --> O[Khởi tạo yêu cầu đặt hàng]
  O --> V{Thiết bị ONLINE và tồn kho khả dụng?}
  V -- False --> E[Thông báo lỗi giao dịch]
  V -- True --> P[Lựa chọn phương thức thanh toán mô phỏng]
  P --> Q{Giao dịch được xác nhận?}
  Q -- False --> E
  Q -- True --> D[Khởi tạo lệnh cấp phát theo FIFO]
  D --> T[Tiếp nhận kết quả cấp phát mô phỏng]
  T --> R{Cấp phát thành công?}
  R -- True --> K[Cập nhật số lượng tồn kho]
  K --> L{Đã cấp phát toàn bộ đơn hàng?}
  L -- False --> T
  L -- True --> F[Cập nhật trạng thái COMPLETED]
  R -- False --> N{Số lần thất bại đạt 3?}
  N -- False --> T
  N -- True --> H[Khởi tạo yêu cầu hoàn tiền cho sản phẩm cấp phát thất bại]
  H --> J[Admin xác nhận giao dịch hoàn tiền mô phỏng]
  J --> Z([Kết thúc])
  F --> Z
  E --> Z
```

Nếu hoàn tiền toàn bộ giá trị thanh toán, đơn và thanh toán chuyển REFUNDED. Hoàn tiền một phần không đồng nghĩa toàn bộ đơn được hoàn tiền. Cơ chế thử lại ở đây là xử lý sự kiện phần mềm, không xác nhận servo thật hoạt động.

## 5. Sequence Diagram – Thanh toán và cấp phát

```mermaid
sequenceDiagram
  actor C as Customer
  participant W as Web UI
  participant B as Spring Boot API
  participant D as PostgreSQL
  C->>W: Chọn sản phẩm
  W->>B: POST /api/v1/machines/{id}/orders
  B->>D: Lưu đơn PENDING
  W->>B: POST /api/v1/orders/{id}/payments
  B->>D: Lưu thanh toán PENDING
  W->>B: POST /api/v1/gateway/payment-events
  B->>D: Xác nhận PAID
  W->>B: POST /api/v1/orders/{id}/dispenses
  B->>D: Tạo lệnh cấp phát
  W->>B: POST /api/v1/machines/{id}/dispense-events
  B->>D: Cập nhật kết quả và tồn kho
  W->>B: GET /api/v1/orders/{id}
  B-->>W: Trạng thái đơn
  W-->>C: Hiển thị kết quả
```

Các callback trong sơ đồ do môi trường demo mô phỏng, không phải xác nhận từ ngân hàng hoặc thiết bị thật.

## 6. Thiết kế dữ liệu – ERD logic rút gọn

```mermaid
erDiagram
  ROLES ||--o{ USERS : assigns
  MACHINES ||--o{ SLOTS : contains
  PRODUCTS o|--o{ SLOTS : assigned
  SLOTS ||--o{ STOCK_LOTS : stores
  PRODUCTS ||--o{ STOCK_LOTS : identifies
  USERS ||--o{ STOCK_LOTS : receives
  MACHINES ||--o{ ORDERS : receives
  ORDERS ||--o{ ORDER_ITEMS : contains
  PRODUCTS ||--o{ ORDER_ITEMS : identifies
  ORDERS ||--o{ PAYMENTS : has
  PAYMENTS ||--o{ REFUNDS : has
  MACHINES ||--o{ ALERTS : raises
```

ERD trên chỉ biểu diễn các quan hệ chính, không thay thế schema SQL đầy đủ. Các thực thể cấp phát, sự kiện thử lại và telemetry được mô tả chi tiết trong `04_Database-Design.md` và `freshvend_schema.sql`; cần đối chiếu với schema demo hiện hành trước khi nghiệm thu.

## 7. Deployment Diagram – Môi trường demo

```mermaid
flowchart LR
  subgraph PC["Local Deployment Environment"]
    BR["Web Browser (Client)"]
    APP["Application Server - Spring Boot / Java 21"]
    PG[("Database Server - PostgreSQL / freshvend")]
    ST["Frontend Artifact - FreshVend_API.html"]
    BR <-->|HTTP / REST API - Port 8080| APP
    APP <-->|JDBC - Port 5432| PG
    APP ---|Static Resource Hosting| ST
  end
  G["GitHub - Source Code Repository"]
  G -. Git Clone / Pull .-> APP
```

- Backend phục vụ cả REST API và giao diện static tại cổng 8080.
- Database `freshvend` chạy PostgreSQL tại cổng 5432 theo cấu hình demo.
- Mật khẩu database được cung cấp qua biến môi trường `DB_PASSWORD`, không ghi mật khẩu thật vào repository.
- Swagger: `http://localhost:8080/swagger-ui/index.html`.
- Giao diện: `http://localhost:8080/FreshVend_API.html`.
- Chưa xác nhận triển khai Docker hoặc cài đặt thành công trên máy mới.

## 8. Kiến trúc bảo mật

| Chức năng | Customer | Operator | Maintenance | Admin |
|---|---|---|---|---|
| Mua hàng demo | Có | Công khai | Công khai | Công khai |
| Xem trạng thái máy / telemetry / cảnh báo | Không | Có | Có | Có |
| Quản lý sản phẩm, ngăn và lô hàng | Không | Có | Không | Có |
| Cấu hình ngưỡng nhiệt, xử lý cảnh báo | Không | Không | Có | Có |
| Báo cáo, quản lý tài khoản, xác nhận hoàn tiền | Không | Không | Không | Có |

Spring Security kiểm tra quyền tại API; việc ẩn nút trên giao diện không thay thế kiểm tra quyền backend. Mật khẩu tài khoản lưu dưới dạng BCrypt hash. Session được kiểm tra lại khi tài khoản bị khóa, đổi vai trò hoặc đổi mật khẩu ở yêu cầu tiếp theo. CSRF được áp dụng cho yêu cầu thay đổi dữ liệu theo cấu hình. Callback thanh toán và cấp phát công khai chỉ phù hợp với demo; bản production cần xác thực thiết bị, xác minh chữ ký callback, HTTPS và kiểm soát truy cập bổ sung.

## 9. Giám sát chuỗi lạnh và tồn kho

Telemetry mô phỏng gửi nhiệt độ, độ ẩm, trạng thái cửa và trạng thái thiết bị qua REST API. Backend lưu dữ liệu, so sánh nhiệt độ với ngưỡng cấu hình và phát sinh cảnh báo khi vượt ngưỡng. Admin hoặc Maintenance có thể xử lý cảnh báo. Mục tiêu thiết kế chuỗi lạnh là 2–8°C; ngưỡng demo có thể được cấu hình khác, ví dụ 3–7°C. Không tuyên bố đã duy trì nhiệt độ vật lý bằng máy nén.

Tồn kho được quản lý theo lô, hạn sử dụng và ngăn chứa. Luồng cấp phát ưu tiên lô nhập trước còn hợp lệ; tồn kho giảm khi nhận sự kiện cấp phát thành công. Cần kiểm thử riêng các tình huống đồng thời và cảnh báo tồn thấp/sắp hết hạn trước khi xác nhận đầy đủ.

## 10. Phạm vi triển khai và hướng phát triển

Bản FIX7 tập trung vào Java Web Application, REST API, PostgreSQL, nghiệp vụ bán hàng và quản trị. Thanh toán, cấp phát và telemetry được trình diễn bằng mô phỏng. Chưa có bằng chứng nghiệm thu phần cứng ESP32/servo/máy nén thật, ứng dụng mobile riêng, WebSocket, Docker, TLS/AES-256, khả năng phục vụ 1.000 máy, uptime 99,9% hoặc các chỉ tiêu hiệu năng trong URS/SRS. Các nội dung này được giữ làm mục tiêu phát triển, không ghi nhận là đã đạt.

## 11. Tài liệu liên quan

- `01_Project-Plan.md`: kế hoạch và phân công.
- `02_URS-SRS.md`: yêu cầu hệ thống.
- `04_Database-Design.md`: thiết kế dữ liệu.
- `05_API-Specification.md`: đặc tả API.
- `07_IoT-Design.md`: thiết kế IoT.
- `TEST_CASES.md`: các trường hợp kiểm thử.
- `README.md`: hướng dẫn chạy.
