# FRESHVEND – INSTALLATION GUIDE & USER MANUAL

**Phiên bản:** FIX7 | **Môi trường:** Demo Java Web Application

## 1. Giới thiệu
FreshVend hỗ trợ mua trái cây tự động, quản lý tồn kho, giao dịch, tài khoản nhân viên và giám sát chuỗi lạnh. Phiên bản này sử dụng thanh toán và thiết bị IoT mô phỏng, không thực hiện giao dịch tiền thật hoặc điều khiển máy bán hàng thật.

## 2. Yêu cầu môi trường
- JDK 21, Maven, Git.
- PostgreSQL 17 (môi trường phát triển), pgAdmin hoặc psql.
- Trình duyệt Chrome, Edge hoặc tương đương.
- Windows PowerShell; Eclipse là IDE tùy chọn.
- Cổng ứng dụng 8080 và PostgreSQL 5432 phải khả dụng.

## 3. Cài đặt
### 3.1. Tải mã nguồn
```powershell
git clone https://github.com/huyendt9315-beep/Lap-trinh-java.git
cd Lap-trinh-java
```
Nếu đã có repository, chạy `git pull origin main` khi cây làm việc sạch.

### 3.2. Khởi tạo cơ sở dữ liệu
Tạo database mới tên `freshvend` bằng pgAdmin hoặc psql. Không ghi đè database đang chứa dữ liệu cần giữ.

Ví dụ với psql đã có trong PATH:
```powershell
psql -U postgres -d postgres -c "CREATE DATABASE freshvend;"
psql -U postgres -d freshvend -v ON_ERROR_STOP=1 -f docs/freshvend_demo.sql
```
Chỉ nhập bản demo vào database trống. Không nhập thêm schema nếu bản demo đã chứa cấu trúc bảng. Nếu import báo lỗi, dừng lại và kiểm tra nội dung SQL, phiên bản PostgreSQL và quyền truy cập. File demo chưa được xác nhận bằng một lần phục hồi sạch trong quá trình tổng hợp tài liệu này.

### 3.3. Cấu hình và chạy backend
```powershell
cd backend
$env:DB_PASSWORD = Read-Host "Nhap mat khau PostgreSQL"
mvn spring-boot:run
```
Biến môi trường có hiệu lực trong phiên PowerShell hiện tại. Không commit mật khẩu vào Git. Cấu hình mặc định kết nối `jdbc:postgresql://localhost:5432/freshvend`, tài khoản `postgres`, profile `demo`. Nếu chạy bằng Eclipse, thiết lập DB_PASSWORD trong Run Configurations > Environment.

### 3.4. Truy cập
- Website: http://localhost:8080/FreshVend_API.html
- Swagger: http://localhost:8080/swagger-ui/index.html
- Catalog demo: http://localhost:8080/api/v1/machines/1/catalog

Kiểm tra catalog trả dữ liệu và website hiển thị sản phẩm. Nếu lô hàng demo đã hết hạn, đăng nhập bằng tài khoản có quyền nhập hàng và bổ sung lô mới với hạn sử dụng phù hợp.

## 4. Tài khoản và phân quyền
Sử dụng tài khoản demo theo README của repository; kiểm tra đăng nhập sau khi import database. Không dùng tài khoản demo trong môi trường sản xuất. Customer không cần tài khoản nhân viên.

| Chức năng | Customer | Admin | Operator | Maintenance |
|---|---|---|---|---|
| Mua hàng | Có | Qua giao diện khách hàng | Qua giao diện khách hàng | Qua giao diện khách hàng |
| Quản lý sản phẩm, giá, tồn kho | Không | Có | Có | Không |
| Theo dõi máy và nhiệt độ | Không | Có | Có | Có |
| Cấu hình nhiệt độ, xử lý cảnh báo | Không | Có | Không | Có |
| Báo cáo doanh thu, hoàn tiền quản trị | Không | Có | Không | Không |
| Quản lý tài khoản nhân viên | Không | Có | Không | Không |

Ma trận mô tả quyền API của phiên bản demo; một số thao tác có thể chỉ có tại API thay vì giao diện.

## 5. Hướng dẫn Customer
1. Mở website, xem danh sách sản phẩm và tình trạng tồn kho.
2. Chọn sản phẩm, số lượng và thêm vào giỏ hàng.
3. Kiểm tra tổng tiền, xác nhận đặt hàng.
4. Chọn CASH, QR, MoMo, ZaloPay hoặc CARD.
5. Với CASH, chọn số tiền nhận mô phỏng đủ tổng tiền; hệ thống tính tiền thừa. Với các phương thức khác, xác nhận thanh toán mô phỏng.
6. Theo dõi trạng thái xuất hàng và biên nhận. Không đóng trang khi giao dịch đang xử lý.

Đơn chờ thanh toán có thời hạn giữ hàng; nếu hết hạn, tạo lại đơn. Khi xuất hàng lỗi, hệ thống hỗ trợ ghi nhận lỗi, thử lại và tạo yêu cầu hoàn tiền theo nghiệp vụ demo. Không chuyển tiền thật.

## 6. Hướng dẫn Admin
1. Mở khu vực quản trị và đăng nhập bằng tài khoản ADMIN.
2. Xem trạng thái máy, nhiệt độ, tồn kho và cảnh báo.
3. Quản lý sản phẩm: cập nhật tên, giá, trạng thái hoạt động theo chức năng giao diện.
4. Nhập hàng: chọn máy, sản phẩm, số lượng và hạn sử dụng; xác nhận và kiểm tra tồn kho.
5. Theo dõi doanh thu, số đơn, sản phẩm bán và thống kê theo phương thức thanh toán. Doanh thu thuần được tính sau hoàn tiền đã hoàn tất.
6. Trong quản lý tài khoản nhân viên, nhập login, mật khẩu và vai trò để tạo tài khoản. Có thể lưu quyền mới, khóa/mở khóa và đặt lại mật khẩu. Không tự đổi vai trò hoặc khóa tài khoản đang đăng nhập.
7. Đăng xuất sau khi sử dụng.

## 7. Hướng dẫn Operator
Đăng nhập bằng tài khoản OPERATOR. Theo dõi máy, quản lý sản phẩm và nhập hàng theo quyền. Chọn đúng sản phẩm, số lượng và hạn sử dụng; kiểm tra kết quả cập nhật. Không truy cập báo cáo tài chính hoặc quản lý tài khoản. Các thao tác gán sản phẩm vào ngăn chứa có API riêng; mức hỗ trợ giao diện cần kiểm tra.

## 8. Hướng dẫn Maintenance
Đăng nhập bằng tài khoản MAINTENANCE. Theo dõi nhiệt độ, độ ẩm, trạng thái máy và cảnh báo. Có thể cấu hình ngưỡng nhiệt độ và ghi nhận xử lý cảnh báo theo quyền. Trong demo, dùng chức năng mô phỏng nhiệt độ nếu có trên giao diện: gửi giá trị vượt ngưỡng, kiểm tra cảnh báo, đưa nhiệt độ về ngưỡng phù hợp rồi xác nhận xử lý. Không sử dụng demo để điều khiển hệ thống lạnh thật.

## 9. Kiểm tra API
Swagger cung cấp danh sách endpoint. Với API bảo vệ, cần đăng nhập và sử dụng cùng phiên HTTP. Các yêu cầu thay đổi dữ liệu cần CSRF token lấy từ `GET /api/v1/auth/csrf`, gửi theo headerName trả về. Không tắt CSRF chỉ để thử API.

- 401: chưa đăng nhập hoặc phiên không còn hợp lệ.
- 403: không đủ quyền hoặc CSRF không hợp lệ.
- 400: dữ liệu đầu vào không hợp lệ.
- 409: xung đột nghiệp vụ, ví dụ đơn hết hạn hoặc tồn kho không đủ.

## 10. Xử lý lỗi thường gặp
| Hiện tượng | Cách kiểm tra |
|---|---|
| Không kết nối PostgreSQL | Kiểm tra dịch vụ PostgreSQL, database, cổng, username và DB_PASSWORD. |
| Cổng 8080 đang được sử dụng | Chạy `netstat -ano` để xác định tiến trình; chỉ dừng tiến trình thuộc ứng dụng của mình. |
| Website 404 | Kiểm tra backend đã chạy và tên `FreshVend_API.html` trong static. |
| Không có hàng để mua | Kiểm tra trạng thái sản phẩm, ngăn chứa, tồn kho và hạn sử dụng. |
| Đăng nhập thất bại | Kiểm tra tài khoản demo, mật khẩu, trạng thái active và dữ liệu import. |
| Phiên hết hiệu lực | Đăng nhập lại, đặc biệt sau khi quyền hoặc mật khẩu bị thay đổi. |

## 11. Dừng và bảo trì ứng dụng
Dừng Maven bằng Ctrl+C trong cửa sổ đang chạy. Sao lưu database trước khi sửa cấu trúc hoặc nhập dữ liệu mới. Không đưa mật khẩu thật, dữ liệu cá nhân hoặc bản sao lưu nhạy cảm lên repository công khai.

## 12. Phạm vi và giới hạn
Tài liệu hướng dẫn phiên bản demo chạy local. Chưa xác nhận phục hồi database trên máy mới, triển khai Docker, ứng dụng mobile riêng, WebSocket, TLS/AES hoặc các chỉ tiêu hiệu năng. Các endpoint mô phỏng gateway và thiết bị không phải giao tiếp an toàn dành cho sản xuất. Cần kiểm tra README và bản SQL thực tế trước khi bàn giao.
