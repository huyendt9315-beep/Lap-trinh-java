# FreshVend – Kế hoạch kiểm thử (Test Plan)

**Phiên bản:** FIX7 | **Phạm vi:** Java Web Application, môi trường demo.

## 1. Mục tiêu

Kiểm tra nghiệp vụ mua hàng, thanh toán, xuất hàng, tồn kho, giám sát IoT, báo cáo và phân quyền; đối chiếu với `02_URS-SRS.md`. Thanh toán và thiết bị được mô phỏng, không nghiệm thu phần cứng thật.

## 2. Môi trường và phương pháp

Java 21, Spring Boot, Maven, PostgreSQL 17, trình duyệt, Swagger UI, pgAdmin. Chạy backend tại localhost:8080 với profile demo và biến môi trường DB_PASSWORD. Sử dụng cơ sở dữ liệu thử nghiệm, lô hàng còn hạn, máy ONLINE và tài khoản theo từng vai trò. Không chạy thử nghiệm phá hủy trên dữ liệu thật.

Kiểm thử hộp đen qua UI/API, đối chiếu dữ liệu SQL, kiểm thử tích hợp giữa các tầng. Unit test tự động và kiểm thử tải là các hoạt động cần bổ sung nếu chưa có kết quả. Mỗi ca ghi đầu vào, kết quả mong đợi, kết quả thực tế, bằng chứng và trạng thái.

## 3. Danh sách ca kiểm thử

| ID | Yêu cầu | Thao tác | Kết quả mong đợi |
|---|---|---|---|
| TC01 | FR01–02 | Mở catalog, chọn nhiều sản phẩm, đổi số lượng | Hiển thị giá, tồn kho và tổng tiền đúng |
| TC02 | FR02 | Đặt hàng vượt tồn hoặc lô hết hạn | Từ chối đơn không hợp lệ |
| TC03 | FR03–04 | Tạo đơn và thanh toán CASH đủ tiền | Thanh toán PAID, tiền thừa đúng |
| TC04 | FR03 | Nhập tiền mặt thiếu | Không xác nhận thanh toán |
| TC05 | FR03–04 | Thanh toán QR, MoMo, ZaloPay, CARD lần lượt | Mỗi giao dịch demo được ghi nhận đúng phương thức |
| TC06 | FR04–05 | Yêu cầu xuất hàng trước thanh toán | Từ chối |
| TC07 | FR05–06 | Thanh toán rồi gửi sự kiện xuất hàng SUCCESS | Đơn COMPLETED, tồn giảm đúng, ưu tiên lô nhập trước còn hạn |
| TC08 | FR07–09 | Gửi ba sự kiện FAILED khác nhau cho một lệnh | Hai lần đầu còn chờ, lần ba FAILED, tạo hoàn tiền |
| TC09 | FR09 | Admin xác nhận hoàn tiền | Refund COMPLETED; nếu hoàn toàn bộ, đơn và thanh toán REFUNDED |
| TC10 | FR04–08 | Gửi lại request key hoặc event key đã xử lý | Không phát sinh giao dịch hoặc trừ tồn lặp |
| TC11 | FR10–12,18 | Gửi nhiệt độ 5°C rồi 12°C, ngưỡng 3–7°C | Lưu telemetry, cảnh báo vượt ngưỡng |
| TC12 | FR23,25 | Đưa nhiệt độ về 5°C, Maintenance xử lý cảnh báo | Lưu người xử lý và thời điểm giải quyết |
| TC13 | FR14,20 | Admin cập nhật giá và bật/tắt sản phẩm | Catalog phản ánh dữ liệu hợp lệ |
| TC14 | FR22 | Operator nhập lô hàng còn hạn | Tồn tăng, lưu người nhập và hạn sử dụng |
| TC15 | FR21 | Gán sản phẩm vào ngăn qua API | Lưu cấu hình ngăn hợp lệ |
| TC16 | FR15–16 | Tạo tồn thấp và lô sắp hết hạn | Cảnh báo theo quy tắc đã thiết kế |
| TC17 | FR19 | Đăng nhập đúng/sai, đăng xuất | Phiên hợp lệ khi đúng; từ chối khi sai |
| TC18 | FR19,27; NFR-SEC02/03 | Operator truy cập API báo cáo hoặc tài khoản | HTTP 403 |
| TC19 | FR19,27 | Maintenance truy cập API sản phẩm và báo cáo | HTTP 403 |
| TC20 | FR27 | Admin tạo tài khoản, đổi vai trò, khóa/mở khóa, đặt lại mật khẩu | Dữ liệu và quyền cập nhật; tài khoản khóa không đăng nhập được |
| TC21 | FR27 | Thay đổi quyền/mật khẩu khi tài khoản có phiên cũ | Phiên cũ bị từ chối ở yêu cầu tiếp theo nếu dữ liệu xác thực thay đổi |
| TC22 | NFR-SEC02 | Gửi yêu cầu thay đổi dữ liệu thiếu CSRF token | HTTP 403 |
| TC23 | FR29–30 | Mở báo cáo doanh thu và phương thức thanh toán | Tổng doanh thu, hoàn tiền, doanh thu thuần phù hợp dữ liệu |
| TC24 | FR28 | Admin cấu hình ngưỡng nhiệt độ | Ngưỡng được lưu và dùng để đánh giá telemetry |
| TC25 | NFR-PER | Đo p95 API, thời gian thanh toán, độ trễ IoT | Đối chiếu 500 ms, 30 giây, 2 giây; ghi tải và phương pháp đo |
| TC26 | NFR-SCA/AVL/REL | Kiểm thử tải, offline, độ bền và phần cứng | Có số liệu trước khi kết luận đạt mục tiêu đề bài |
| TC27 | Triển khai | Clone repo, tạo DB mới, import SQL demo, chạy backend | Ứng dụng khởi động và thực hiện được luồng mua hàng |
| TC28 | FR24,30 | Kiểm tra thông báo mobile và xuất PDF/CSV | Xác định tính năng thực tế hỗ trợ, không đánh đồng bản web với app riêng |

## 4. Phân công theo Project Plan

TV2: API, database, unit test và hiệu năng; TV3: IoT và thiết bị; TV4: giao diện mua hàng; TV5: dashboard và tích hợp; TV1: tổng hợp kết quả và bằng chứng. Đây là phân công kế hoạch, không phải xác nhận từng người đã thực hiện.

## 5. Tiêu chí kết thúc

Các luồng nghiệp vụ chính của bản demo hoạt động, không còn lỗi chặn trình diễn đã biết. Ca chưa chạy hoặc thiếu bằng chứng phải ghi rõ. Các yêu cầu phần cứng, bảo mật sản xuất và hiệu năng chưa kiểm chứng không được tính là đạt. Lưu kết quả tại `09_Test-Report.md`; giữ `TEST_CASES.md` hiện có để đối chiếu thêm.
