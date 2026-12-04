# FRESHVEND – UI WIREFRAMES

**Phiên bản:** 1.1 – FIX7  
**Đề tài:** Máy bán trái cây tự động thông minh tích hợp IoT.

## 1. Mục đích và phạm vi

Tài liệu mô tả bố cục logic của giao diện web FreshVend, gồm khu vực mua hàng và khu vực quản lý dành cho ADMIN, OPERATOR, MAINTENANCE. Các wireframe dưới đây là bản phác thảo dựa trên chức năng đã triển khai và kết quả demo được ghi nhận, không phải ảnh chụp màn hình hay bản sao chính xác từng pixel của mã nguồn.

## 2. Công nghệ và nguyên tắc thiết kế

- HTML, CSS, JavaScript kết nối REST API của Java Spring Boot.
- Giao diện khách hàng hướng đến thao tác cảm ứng, nút dễ nhận biết, giá bằng VND.
- Hiển thị trạng thái tải dữ liệu, lỗi, hết hàng và kết quả giao dịch.
- Giao diện quản lý phân theo vai trò; quyền truy cập phải được kiểm tra tại backend, không chỉ ẩn nút trên frontend.
- Màn hình cảm ứng 14 inch và khả năng sử dụng trên thiết bị di động là mục tiêu thiết kế; chưa có kết quả nghiệm thu trên mọi kích thước màn hình.

## 3. Customer – Danh mục và giỏ hàng

```text
+------------------------------------------------------------+
| FRESHVEND                         Trạng thái máy | Giỏ hàng |
+------------------------------------------------------------+
| Danh mục / Bộ lọc sản phẩm                                 |
+-------------------+-------------------+--------------------+
| Hình sản phẩm     | Hình sản phẩm     | Hình sản phẩm      |
| Tên / Giá / Tồn   | Tên / Giá / Tồn   | Tên / Giá / Tồn    |
| [Thêm vào giỏ]    | [Thêm vào giỏ]    | [Hết hàng]         |
+-------------------+-------------------+--------------------+
| Giỏ hàng: Sản phẩm | Số lượng | Thành tiền                 |
| Tổng tiền                              [Thanh toán]        |
+------------------------------------------------------------+
```

Khách hàng xem danh mục, lọc sản phẩm, chọn số lượng và kiểm tra tổng tiền. Backend kiểm tra lại tồn kho, trạng thái máy và hạn sử dụng khi tạo đơn. Không cho phép tiếp tục mua sản phẩm không đủ tồn kho.

## 4. Customer – Thanh toán

```text
+------------------------------------------------------------+
| THANH TOÁN                      Thời gian giữ đơn          |
| Tổng tiền: ... VND                                         |
| [Tiền mặt] [QR] [MoMo] [ZaloPay] [Thẻ]                      |
+------------------------------------------------------------+
| Tiền mặt: chọn mệnh giá                                    |
| Đã nhận: ... | Còn thiếu: ... | Tiền thừa: ...              |
| [Đặt lại]                        [Xác nhận thanh toán]      |
+------------------------------------------------------------+
| Trạng thái thanh toán / cấp phát / kết quả                 |
+------------------------------------------------------------+
```

Năm phương thức đều là mô phỏng. Với tiền mặt, nút xác nhận chỉ khả dụng khi số tiền nhận đủ. Với phương thức khác, giao diện thực hiện luồng xác nhận demo, không thu thập thông tin thẻ thật. Backend chỉ tạo lệnh cấp phát sau khi đơn được thanh toán.

## 5. Customer – Kết quả giao dịch

```text
+------------------------------------------------------------+
| KẾT QUẢ GIAO DỊCH                                          |
| Mã đơn / Biên nhận                                         |
| Sản phẩm | Số lượng | Tổng tiền                            |
| Trạng thái thanh toán và cấp phát                          |
| Thông báo thành công hoặc lỗi / hoàn tiền                  |
| [Quay về danh mục]                                         |
+------------------------------------------------------------+
```

Luồng cấp phát thành công cập nhật tồn kho. Sự kiện thất bại được xử lý thử lại; sau ba lần thất bại, backend tạo yêu cầu hoàn tiền mô phỏng. Không đồng nhất yêu cầu hoàn tiền với hoàn tiền đã xác nhận.

## 6. Đăng nhập nhân viên

```text
+--------------------------------------+
| ĐĂNG NHẬP QUẢN LÝ FRESHVEND           |
| Tên đăng nhập: [________________]    |
| Mật khẩu:      [________________]    |
| [Đăng nhập]                          |
| Thông báo lỗi nếu thông tin sai       |
+--------------------------------------+
```

Backend xác thực bằng Spring Security, Session và BCrypt; các yêu cầu thay đổi dữ liệu sử dụng CSRF token. Vai trò được lấy từ tài khoản đã xác thực, không do người dùng tự chọn. Tài khoản bị khóa không được đăng nhập.

## 7. Admin – Dashboard quản trị

```text
+------------------------------------------------------------+
| FRESHVEND ADMIN             Tài khoản | Làm mới | Đăng xuất |
+------------------------------------------------------------+
| Tổng máy | Máy online | Cảnh báo | Doanh thu hôm nay        |
+------------------------------------------------------------+
| Danh sách máy / Nhiệt độ / Độ ẩm / Trạng thái               |
| Cấu hình ngưỡng nhiệt độ / Xử lý cảnh báo                   |
+------------------------------------------------------------+
| Sản phẩm / Giá / Trạng thái / Tồn kho                      |
| Nhập hàng: Máy | Sản phẩm | Số lượng | Hạn sử dụng          |
+------------------------------------------------------------+
| Doanh thu / Đơn hoàn thành / Sản phẩm bán chạy              |
| Doanh thu theo ngày, sản phẩm, phương thức thanh toán       |
+------------------------------------------------------------+
| Quản lý tài khoản nhân viên                                |
+------------------------------------------------------------+
```

Báo cáo phân biệt doanh thu gộp, tiền hoàn và doanh thu thuần. Phân tích theo địa điểm, khung giờ và xuất PDF chưa được xác nhận đầy đủ; chức năng xuất CSV cần đối chiếu và kiểm thử trước khi nghiệm thu.

## 8. Admin – Quản lý tài khoản

```text
+------------------------------------------------------------+
| QUẢN LÝ TÀI KHOẢN NHÂN VIÊN                  [Làm mới]     |
| Login [_______] Mật khẩu [_______] Vai trò [_______]        |
| [Tạo tài khoản]                                            |
+------------------------------------------------------------+
| ID | Login | Vai trò | Trạng thái | Thao tác                |
| .. | ..... | ....... | .......... | Lưu quyền / Khóa       |
|    |       |         |            | Đặt lại mật khẩu       |
+------------------------------------------------------------+
```

Admin có thể tạo tài khoản, đổi vai trò, khóa/mở khóa và đặt lại mật khẩu. Không trả về password hash trong dữ liệu tài khoản. Hệ thống ngăn admin tự đổi vai trò hoặc tự khóa tài khoản đang sử dụng. Session được kiểm tra lại ở yêu cầu tiếp theo khi thông tin tài khoản thay đổi.

## 9. Operator – Quản lý vận hành

```text
+------------------------------------------------------------+
| FRESHVEND OPERATOR                          [Đăng xuất]    |
| Trạng thái máy / Nhiệt độ / Cảnh báo                        |
| Danh sách sản phẩm / Giá / Tồn kho                         |
| Nhập hàng: Máy | Sản phẩm | Số lượng | Hạn sử dụng          |
| [Ghi nhận nhập hàng]                                       |
+------------------------------------------------------------+
```

Operator quản lý sản phẩm và tồn kho theo quyền được cấp. API hỗ trợ gán sản phẩm vào ngăn chứa; thao tác gán ngăn trên UI chưa được xác nhận. Không được truy cập báo cáo tài chính hoặc quản lý tài khoản. Chưa xác nhận ứng dụng di động riêng và thông báo đẩy.

## 10. Maintenance – Giám sát và bảo trì

```text
+------------------------------------------------------------+
| FRESHVEND MAINTENANCE                       [Đăng xuất]    |
| Máy / Trạng thái / Nhiệt độ / Độ ẩm / Cửa                    |
| Ngưỡng nhiệt độ tối thiểu và tối đa                         |
| Cảnh báo đang mở / Đã xử lý                                |
| [Ghi nhận xử lý] / [Mô phỏng dữ liệu cảm biến]               |
+------------------------------------------------------------+
```

Maintenance theo dõi thiết bị, cấu hình ngưỡng và xử lý cảnh báo theo quyền. Không có quyền quản lý sản phẩm, nhập hàng hoặc truy cập báo cáo tài chính. Dữ liệu cảm biến demo không chứng minh hoạt động của thiết bị vật lý.

## 11. Ma trận quyền giao diện

| Chức năng | Customer | Admin | Operator | Maintenance |
|---|---|---|---|---|
| Xem danh mục, mua hàng | Có | Công khai | Công khai | Công khai |
| Dashboard nhân viên | Không | Có | Có | Có |
| Quản lý sản phẩm, tồn kho | Không | Có | Có | Không |
| Xem trạng thái máy và cảnh báo | Không | Có | Có | Có |
| Cấu hình nhiệt độ, xử lý cảnh báo | Không | Có | Không | Có |
| Báo cáo tài chính | Không | Có | Không | Không |
| Quản lý tài khoản | Không | Có | Không | Không |

## 12. Luồng điều hướng

```mermaid
flowchart TD
    A[Trang FreshVend] --> B[Danh mục sản phẩm]
    B --> C[Giỏ hàng]
    C --> D[Thanh toán mô phỏng]
    D --> E[Cấp phát mô phỏng]
    E --> F[Kết quả giao dịch]
    F --> B
    A --> G[Đăng nhập nhân viên]
    G --> H{Vai trò}
    H --> I[Admin Dashboard]
    H --> J[Operator Dashboard]
    H --> K[Maintenance Dashboard]
    I --> L[Quản lý tài khoản và báo cáo]
    J --> M[Quản lý tồn kho]
    K --> N[Giám sát và xử lý cảnh báo]
```

## 13. Đối chiếu yêu cầu và kiểm thử giao diện

| Yêu cầu | Giao diện liên quan | Nội dung cần kiểm tra |
|---|---|---|
| FR-01–04 | Danh mục, giỏ, thanh toán | Giá, tồn kho, xác nhận thanh toán |
| FR-05–09 | Kết quả giao dịch | Cấp phát, lỗi, thử lại, hoàn tiền |
| FR-10–18 | Dashboard máy và tồn kho | Dữ liệu cảm biến, cảnh báo, tồn kho |
| FR-19–25 | Đăng nhập, Operator | Phân quyền, giá, nhập hàng, giám sát |
| FR-26–30 | Admin Dashboard | Tài khoản, ngưỡng nhiệt, báo cáo |

Các mục trên là phạm vi kiểm tra, không phải tuyên bố tất cả yêu cầu đã đạt. Cần bổ sung ảnh chụp màn hình thực tế khi lập báo cáo kiểm thử và báo cáo tổng kết. Phiên bản hiện tại là Java Web Application demo, chưa xác nhận nghiệm thu phần cứng, thanh toán thật hoặc ứng dụng di động riêng.
