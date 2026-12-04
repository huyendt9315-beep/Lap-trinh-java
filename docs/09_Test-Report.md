# FreshVend – Báo cáo kiểm thử (Test Report)

**Phiên bản:** FIX7 | **Phạm vi:** kiểm thử thủ công trong quá trình phát triển bản demo.

## 1. Cơ sở báo cáo

Tổng hợp từ kết quả Swagger, SQL, giao diện và xác nhận của nhóm trong quá trình phát triển. Không phải kết quả chạy lại bộ kiểm thử tự động trên commit cuối. Các kết quả thuộc những bản sửa trước FIX7 cần được kiểm thử hồi quy nếu muốn nghiệm thu chính thức. Không ghi nhận số liệu hiệu năng khi chưa đo.

## 2. Kết quả ghi nhận

| ID | Kết quả thực tế ghi nhận | Trạng thái |
|---|---|---|
| TC01 | Catalog và giỏ hàng hoạt động; chưa có bộ đối chiếu mọi trường hợp số lượng | Một phần |
| TC02 | Đã gặp HTTP 409 khi tồn kho hết hạn; chưa xác nhận ca vượt tồn | Một phần |
| TC03 | Đơn 14 CASH 35.000 đồng, nhận 35.000, thừa 0, PAID và COMPLETED | Đạt ca đã chạy |
| TC04 | Chưa có kết quả độc lập cho tiền mặt thiếu | Chưa xác nhận |
| TC05 | Đơn 15–18 lần lượt QR, MOMO, ZALOPAY, CARD đều PAID/COMPLETED | Đạt ca demo |
| TC06 | Chưa có kết quả yêu cầu xuất hàng trước thanh toán | Chưa xác nhận |
| TC07 | Đơn 6 COMPLETED sau SUCCESS, tồn giảm 6 xuống 5; chưa có đối chiếu nhiều lô FIFO | Một phần |
| TC08 | Đơn 9: ba lần FAILED, hai lần đầu PENDING, lần ba FAILED và tạo refund | Đạt ca demo |
| TC09 | Refund 1 COMPLETED, số tiền 30.000 đồng; chưa lưu kết quả đối chiếu đầy đủ trạng thái đơn và tồn sau hoàn | Một phần |
| TC10 | Chưa có kết quả kiểm thử lặp request/event | Chưa xác nhận |
| TC11 | Telemetry 5°C và 12°C, cảnh báo TEMPERATURE_OUT_OF_RANGE được ghi nhận | Đạt ca demo |
| TC12 | Cảnh báo 4 có resolvedBy=3 và thời điểm giải quyết sau thử nghiệm Maintenance | Đạt ca demo |
| TC13 | API sửa giá, bật/tắt sản phẩm đã chạy; giao diện có giá cập nhật | Đạt ca đã chạy |
| TC14 | SQL ghi nhận lô 43 với operator_id=1, số lượng nhập và tồn là 1 | Đạt ca đã chạy |
| TC15 | Có API gán ngăn; chưa có kết quả kiểm thử riêng | Chưa xác nhận |
| TC16 | Chưa có kết quả cảnh báo tồn thấp và sắp hết hạn đầy đủ | Chưa xác nhận |
| TC17 | Đăng nhập Admin/Operator/Maintenance hoạt động; chưa đủ bằng chứng toàn bộ ca sai mật khẩu và logout | Một phần |
| TC18 | Operator bị từ chối truy cập API tài khoản với HTTP 403; báo cáo cũng được báo cáo là bị chặn | Đạt ca phân quyền đã chạy |
| TC19 | Nhóm xác nhận Maintenance bị chặn API sản phẩm và báo cáo | Đạt theo xác nhận nhóm |
| TC20 | Tạo operator02, đổi MAINTENANCE, khóa/mở khóa và đặt lại mật khẩu theo xác nhận nhóm | Đạt theo xác nhận nhóm |
| TC21 | Nhóm xác nhận thử phiên cũ sau thay đổi tài khoản; chưa lưu đầy đủ response | Đạt theo xác nhận nhóm, cần bổ sung bằng chứng |
| TC22 | Swagger POST từng trả 403; chưa cô lập nguyên nhân bằng ca đối chứng CSRF | Chưa xác nhận |
| TC23 | Dashboard từng hiển thị gross 560.000, refund 30.000, net 530.000 đồng và phân nhóm phương thức | Đạt đối chiếu số học tại thời điểm thử |
| TC24 | Máy có ngưỡng 3–7°C; chưa xác nhận riêng thao tác cập nhật ngưỡng | Chưa xác nhận |
| TC25 | Chưa có đo p95 hoặc độ trễ IoT/thanh toán | Chưa kiểm chứng |
| TC26 | Chưa có số liệu tải 1.000 máy, uptime, tỷ lệ kẹt hoặc thử nghiệm thiết bị thật | Chưa kiểm chứng |
| TC27 | Backend chạy trên máy phát triển; chưa thử cài đặt từ clone và DB mới | Chưa kiểm chứng |
| TC28 | Chưa xác nhận app mobile riêng, push notification và xuất PDF/CSV đầy đủ | Chưa xác nhận |

## 3. Dữ liệu minh họa thanh toán

| Đơn | Phương thức | Số tiền (VND) | Thanh toán | Đơn hàng |
|---|---|---:|---|---|
| 14 | CASH | 35000 | PAID | COMPLETED |
| 15 | QR | 35000 | PAID | COMPLETED |
| 16 | MOMO | 35000 | PAID | COMPLETED |
| 17 | ZALOPAY | 65000 | PAID | COMPLETED |
| 18 | CARD | 65000 | PAID | COMPLETED |

Đây là dữ liệu giao dịch mô phỏng, không phải doanh thu thực. Các số liệu phản ánh thời điểm kiểm thử, có thể thay đổi khi tiếp tục sử dụng ứng dụng.

## 4. Lỗi và biện pháp xử lý trong quá trình phát triển

| Vấn đề | Biện pháp |
|---|---|
| Catalog/đặt hàng gặp lô hết hạn | Cập nhật dữ liệu demo còn hạn để tiếp tục thử; giữ kiểm tra hạn sử dụng |
| Đơn hết thời gian giữ hàng khi thử Swagger | Điều chỉnh thời hạn đơn thử nghiệm để kiểm tra tiếp; không coi là kiểm thử thời gian thực đạt |
| Trùng cổng 8080 | Dừng tiến trình cũ trước khi chạy lại |
| Thiếu phân quyền tài khoản | Bổ sung Spring Security, RBAC, quản lý tài khoản và kiểm tra phiên |
| Cấu hình chứa mật khẩu mặc định | Thay bằng biến DB_PASSWORD trong bản đưa lên Git; cần rà soát lịch sử và các file khác nếu từng chứa bí mật |

## 5. Hạn chế và công việc kiểm thử còn lại

- Chưa có báo cáo unit test tự động, coverage hoặc performance test được xác minh.
- Chưa có kiểm thử hồi quy đầy đủ trên bản clone sạch FIX7 và SQL demo.
- Chưa kiểm chứng phần cứng ESP32, servo, máy nén và thanh toán thật.
- Các API mô phỏng gateway/thiết bị không đại diện cho bảo mật sản xuất; chưa xác minh TLS, AES-256, WebSocket, Docker và cơ chế xử lý đồng thời đầy đủ.
- Cần lưu ảnh màn hình và log thực tế tương ứng nếu giảng viên yêu cầu bằng chứng. Không tạo ảnh hoặc log giả.

## 6. Kết luận

Các luồng mua hàng, thanh toán mô phỏng, cấp phát, cảnh báo nhiệt độ, quản lý tồn kho, báo cáo và phân quyền đã có kết quả thử nghiệm ở các mức độ nêu trên. Bản demo phù hợp để trình diễn các nghiệp vụ đã kiểm tra; chưa đủ cơ sở kết luận toàn bộ URS/SRS đã được nghiệm thu. Báo cáo này bổ sung cho kế hoạch kiểm thử và TEST_CASES.md, không thay thế bằng chứng kiểm thử gốc.
