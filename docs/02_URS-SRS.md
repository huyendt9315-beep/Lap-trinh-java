# FRESHVEND

USER REQUIREMENTS SPECIFICATION (URS) & SOFTWARE REQUIREMENTS SPECIFICATION (SRS)

Project Title: FreshVend – A Smart IoT-Enabled Automated Fruit Vending Machine with Real-Time Inventory and Cold Chain Management.

Tên đề tài: FreshVend – Máy bán trái cây tự động thông minh tích hợp IoT, quản lý tồn kho theo thời gian thực và quản lý chuỗi lạnh.

Document: User Requirements Specification (URS) and Software Requirements Specification (SRS).

Version: 1.1 – Đối chiếu phiên bản FIX7



## PART I. USER REQUIREMENTS SPECIFICATION (URS)

### 1. Introduction

#### 1.1. Purpose

Tài liệu User Requirements Specification (URS) mô tả các yêu cầu và nhu cầu của người sử dụng đối với hệ thống FreshVend. Tài liệu xác định các chức năng mà hệ thống cần cung cấp cho khách hàng, nhân viên vận hành và quản trị viên trong quá trình sử dụng máy bán trái cây tự động.

#### 1.2. Project Overview

FreshVend là hệ thống máy bán trái cây tự động được tích hợp công nghệ IoT, màn hình cảm ứng, cơ chế cấp phát sản phẩm tự động và hệ thống quản lý tập trung.

Hệ thống cho phép khách hàng lựa chọn và thanh toán các phần trái cây thông qua màn hình cảm ứng. Sau khi thanh toán thành công, cơ cấu cấp phát tự động sẽ đưa sản phẩm đến vị trí nhận hàng.

Bên cạnh đó, hệ thống hỗ trợ nhân viên vận hành theo dõi tồn kho, bổ sung hàng hóa, nhận cảnh báo và giám sát tình trạng thiết bị. Quản trị viên có thể theo dõi hoạt động của toàn bộ hệ thống máy bán hàng thông qua bảng điều khiển tập trung.

#### 1.3. Objectives

Các mục tiêu chính của hệ thống:

Cung cấp giải pháp bán trái cây tự động, thuận tiện và hoạt động liên tục.
Hỗ trợ khách hàng đặt hàng và thanh toán thông qua màn hình cảm ứng.
Tự động hóa quá trình cấp phát sản phẩm.
Đảm bảo nguyên tắc FIFO trong quản lý và cấp phát hàng hóa.
Duy trì điều kiện bảo quản trái cây trong khoảng nhiệt độ mục tiêu 2–8°C.
Giám sát tồn kho và tình trạng thiết bị theo thời gian thực.
Hỗ trợ nhân viên vận hành quản lý việc bổ sung hàng và xử lý sự cố.
Cung cấp công cụ quản lý doanh thu và phân tích hoạt động kinh doanh.
### 2. User Classes and Characteristics

Hệ thống FreshVend có ba nhóm người dùng chính:

#### 2.1. Customer (Khách hàng)

Khách hàng là người trực tiếp sử dụng máy bán trái cây tự động.

Nhu cầu:

Xem các loại fruit bowl có sẵn trên màn hình cảm ứng 14 inch.
Xem hình ảnh chất lượng cao, giá bán và tình trạng tồn kho theo thời gian thực.
Lựa chọn một hoặc nhiều fruit bowl và thêm vào giỏ hàng.
Thanh toán thông qua QR code, ví điện tử hoặc thẻ tín dụng.
Nhận sản phẩm thông qua cơ cấu cấp phát tự động.
Nhận thông báo trên màn hình hoặc hóa đơn điện tử nếu xảy ra lỗi kẹt cơ cấu cấp phát.
#### 2.2. Operator / Field Staff (Nhân viên vận hành)

Nhân viên vận hành chịu trách nhiệm bổ sung hàng hóa, quản lý sản phẩm và xử lý các vấn đề phát sinh tại máy.

Nhu cầu:

Đăng nhập an toàn vào giao diện quản trị của máy hoặc ứng dụng di động đi kèm.
Cập nhật giá sản phẩm và điều chỉnh vị trí các ngăn chứa sản phẩm.
Ghi nhận các hoạt động bổ sung hàng hóa.
Xóa hoặc xác nhận trạng thái lỗi sau khi xử lý sự cố.
Nhận cảnh báo tồn kho thấp và sản phẩm sắp hết hạn theo thời gian thực.
Xem dữ liệu nhiệt độ bên trong máy và trạng thái cửa máy.
#### 2.3. System Administrator / Manager (Quản trị viên / Quản lý)

Quản trị viên chịu trách nhiệm quản lý tập trung và giám sát hoạt động kinh doanh của hệ thống máy bán hàng.

Nhu cầu:

Theo dõi trạng thái và các chỉ số hoạt động của toàn bộ hệ thống máy bán hàng.
Quản lý tài khoản và vai trò của nhân viên vận hành, nhân viên bảo trì.
Cấu hình ngưỡng cảnh báo nhiệt độ và thông báo suy giảm chức năng trên màn hình khách hàng.
Theo dõi lịch sử giao dịch và các chỉ số kinh doanh.
Phân tích doanh thu theo sản phẩm, địa điểm và khung giờ cao điểm.
Xuất báo cáo hoạt động và báo cáo tài chính dưới định dạng PDF/CSV.
### 3. User Requirements

#### 3.1. End Consumer Requirements

| ID | User Requirement |
|---|---|
| UR-CUS-01 | Khách hàng có thể xem các loại fruit bowl trên màn hình cảm ứng 14 inch, bao gồm hình ảnh chất lượng cao, giá bán và tình trạng tồn kho theo thời gian thực. |
| UR-CUS-02 | Khách hàng có thể lựa chọn một hoặc nhiều fruit bowl và thêm vào giỏ hàng. |
| UR-CUS-03 | Khách hàng có thể hoàn tất giao dịch thông qua cổng thanh toán tích hợp như QR code, e-wallet hoặc credit card trong thời gian dưới 30 giây. |
| UR-CUS-04 | Khách hàng nhận được fruit bowl đã chọn thông qua cơ cấu cấp phát tự động sau khi thanh toán thành công. |
| UR-CUS-05 | Khách hàng nhận được thông báo trên màn hình hoặc hóa đơn điện tử khi xảy ra lỗi kẹt cơ cấu cấp phát, đồng thời được hướng dẫn về quá trình thử lại tự động hoặc hoàn tiền. |


#### 3.2. Operator Requirements (bổ sung từ nhu cầu tại mục 2.2)

| ID | Yêu cầu |
|---|---|
| UR-OP-01 | Đăng nhập và truy cập chức năng theo quyền. |
| UR-OP-02 | Quản lý giá, sản phẩm và vị trí ngăn chứa. |
| UR-OP-03 | Ghi nhận nhập hàng, theo dõi tồn kho và hạn sử dụng. |
| UR-OP-04 | Theo dõi trạng thái máy và cảnh báo; phối hợp xử lý sự cố. |
| UR-OP-05 | Nhận thông báo tồn kho thấp và sắp hết hạn trên thiết bị di động. |

#### 3.3. Administrator Requirements (bổ sung từ nhu cầu tại mục 2.3)

| ID | Yêu cầu |
|---|---|
| UR-ADM-01 | Giám sát tập trung các máy bán hàng. |
| UR-ADM-02 | Quản lý tài khoản, vai trò và trạng thái hoạt động của nhân viên. |
| UR-ADM-03 | Cấu hình ngưỡng nhiệt độ và thông báo suy giảm chức năng. |
| UR-ADM-04 | Theo dõi giao dịch, phân tích doanh thu và xuất báo cáo PDF/CSV. |

#### 3.4. Maintenance Requirements (bổ sung theo FIX7)

| ID | Yêu cầu |
|---|---|
| UR-MNT-01 | Đăng nhập với quyền MAINTENANCE. |
| UR-MNT-02 | Theo dõi nhiệt độ, độ ẩm, trạng thái máy và xử lý cảnh báo. |
| UR-MNT-03 | Cấu hình ngưỡng nhiệt độ theo quyền; không truy cập quản lý tài khoản hoặc báo cáo tài chính. |

## PART II. SOFTWARE REQUIREMENTS SPECIFICATION (SRS)

### 1. System Description

#### 1.1. System Overview

FreshVend là hệ thống tích hợp giữa phần mềm và phần cứng, bao gồm các thành phần chính:

Vending Machine Client Application: Ứng dụng giao diện màn hình cảm ứng phục vụ khách hàng lựa chọn sản phẩm và thanh toán.
Centralized Management API: API quản lý tập trung, xử lý xác thực, phân quyền, tồn kho, giao dịch và dữ liệu chuỗi lạnh.
Automated Hardware Controller: Bộ điều khiển phần cứng sử dụng ESP32 để điều khiển cơ cấu Servo và tiếp nhận dữ liệu cảm biến.
Operator Mobile App: Ứng dụng di động hỗ trợ nhân viên vận hành nhận cảnh báo và ghi nhận hoạt động bổ sung hàng.
Admin Business Dashboard: Cổng thông tin quản trị hỗ trợ giám sát máy bán hàng, phân tích chuỗi lạnh và báo cáo tài chính.
#### 1.2. System Scope

Hệ thống tập trung vào sáu phân hệ chức năng:

Touchscreen Ordering and Payment Module.
Automated Dispensing and Retrieval Mechanism.
Cold Chain and Temperature Control Module.
Remote Inventory Monitoring and IoT Management Module.
Operator and Restocking Management Portal.
Sales and Business Analytics Dashboard.
### 2. Functional Requirements

#### 2.1. Touchscreen Ordering and Payment Module

**FR-01: Display Product Information**

Hệ thống phải hiển thị các lựa chọn fruit bowl trên màn hình cảm ứng 14 inch, bao gồm hình ảnh chất lượng cao, giá bán và tình trạng tồn kho theo thời gian thực.

**FR-02: Shopping Cart Management**

Hệ thống phải cho phép khách hàng lựa chọn một hoặc nhiều fruit bowl và thêm các sản phẩm đã chọn vào giỏ hàng.

**FR-03: Payment Processing**

Hệ thống phải tích hợp cổng thanh toán hỗ trợ QR code, e-wallet và credit card để xử lý giao dịch trong thời gian dưới 30 giây.

**FR-04: Transaction Confirmation**

Hệ thống phải xác nhận trạng thái thanh toán trước khi gửi lệnh điều khiển cơ cấu cấp phát sản phẩm.

#### 2.2. Automated Dispensing and Retrieval Mechanism

**FR-05: Automated Product Dispensing**

Sau khi thanh toán được xác nhận thành công, hệ thống phải điều khiển cơ cấu cấp phát sử dụng Servo để lấy và đưa từng fruit bowl đến vị trí nhận hàng.

**FR-06: FIFO Inventory Rotation**

Hệ thống phải hỗ trợ nguyên tắc FIFO (First-In, First-Out), đảm bảo sản phẩm được cấp phát theo thứ tự nhập trước – xuất trước.

**FR-07: Jam Detection**

Hệ thống phải phát hiện tình trạng kẹt trong cơ cấu cấp phát và ghi nhận trạng thái lỗi.

**FR-08: Automatic Retry Logic**

Khi phát hiện lỗi kẹt cơ cấu cấp phát, hệ thống phải thực hiện cơ chế tự động thử lại theo logic điều khiển.

**FR-09: Customer Error Notification**

Khi quá trình cấp phát gặp sự cố, hệ thống phải hiển thị thông báo trên màn hình hoặc cung cấp hóa đơn điện tử, kèm hướng dẫn thử lại hoặc hoàn tiền.

#### 2.3. Cold Chain and Temperature Control Module

**FR-10: Temperature Monitoring**

Hệ thống phải tiếp nhận và ghi nhận dữ liệu nhiệt độ bên trong máy theo thời gian thực.

**FR-11: Temperature Control**

Hệ thống phải duy trì nhiệt độ bảo quản mục tiêu trong khoảng 2–8°C thông qua hệ thống làm lạnh sử dụng máy nén (Compressor-based Refrigeration Unit).

**FR-12: Temperature Threshold Alerts**

Hệ thống phải phát hiện khi nhiệt độ vượt khỏi ngưỡng cài đặt và gửi cảnh báo ưu tiên cao đến hệ thống quản lý.

**FR-13: Graceful Degradation Messaging**

Khi hiệu suất làm lạnh giảm xuống dưới mức chấp nhận được, hệ thống phải hiển thị thông báo suy giảm chức năng trên màn hình cảm ứng để thông báo cho khách hàng.

#### 2.4. Remote Inventory Monitoring and IoT Management Module

**FR-14: Real-time Inventory Monitoring**

Hệ thống phải cung cấp bảng điều khiển kết nối đám mây để hiển thị số lượng tồn kho theo thời gian thực tại từng ngăn chứa sản phẩm.

**FR-15: Low-stock Alert**

Hệ thống phải gửi cảnh báo khi số lượng sản phẩm trong ngăn chứa xuống dưới ngưỡng tồn kho được thiết lập.

**FR-16: Product Expiry Alert**

Hệ thống phải theo dõi hạn sử dụng và gửi cảnh báo đối với sản phẩm sắp hết hạn.

**FR-17: Sales Transaction Logging**

Hệ thống phải lưu trữ nhật ký các giao dịch bán hàng.

**FR-18: Machine Health Monitoring**

Hệ thống phải theo dõi các chỉ số tình trạng hoạt động của máy, bao gồm nhiệt độ, trạng thái cửa và lỗi cấp phát sản phẩm.

#### 2.5. Operator and Restocking Management Portal

**FR-19: Operator Authentication**

Hệ thống phải cho phép nhân viên vận hành đăng nhập an toàn thông qua giao diện quản trị của máy hoặc ứng dụng di động đi kèm.

**FR-20: Product Pricing Management**

Hệ thống phải cho phép nhân viên vận hành cập nhật giá bán của từng loại fruit bowl.

**FR-21: Column Assignment Management**

Hệ thống phải cho phép nhân viên vận hành điều chỉnh vị trí ngăn chứa tương ứng với từng loại fruit bowl.

**FR-22: Restocking Event Recording**

Hệ thống phải cho phép nhân viên vận hành ghi nhận các sự kiện bổ sung hàng để duy trì lịch sử hoạt động.

**FR-23: Fault State Management**

Hệ thống phải cho phép nhân viên vận hành xóa trạng thái lỗi sau khi xử lý các sự cố như lỗi kẹt cơ cấu cấp phát hoặc lỗi cảm biến.

**FR-24: Mobile Notifications**

Hệ thống phải gửi thông báo theo thời gian thực đến thiết bị di động của nhân viên vận hành khi phát sinh cảnh báo tồn kho thấp hoặc sản phẩm sắp hết hạn.

**FR-25: Temperature and Door Status Monitoring**

Hệ thống phải cho phép nhân viên vận hành xem nhật ký nhiệt độ bên trong máy và trạng thái cửa máy (mở/đóng).

#### 2.6. Sales and Business Analytics Dashboard

**FR-26: Centralized Fleet Monitoring**

Hệ thống phải cung cấp bảng điều khiển quản lý tập trung để quản trị viên giám sát trạng thái và các chỉ số hoạt động của toàn bộ hệ thống máy bán hàng.

**FR-27: User and Role Management**

Hệ thống phải cho phép quản trị viên quản lý tài khoản và vai trò của nhân viên vận hành, nhân viên bảo trì.

**FR-28: Temperature Alert Configuration**

Hệ thống phải cho phép quản trị viên thiết lập ngưỡng cảnh báo nhiệt độ và nội dung thông báo suy giảm chức năng trên màn hình cảm ứng.

**FR-29: Business Analytics**

Hệ thống phải cung cấp dữ liệu phân tích doanh thu theo sản phẩm, địa điểm và khung giờ cao điểm.

**FR-30: Operational and Financial Reports**

Hệ thống phải cho phép quản trị viên xem nhật ký giao dịch và xuất báo cáo hoạt động, báo cáo tài chính dưới định dạng PDF/CSV.



### 3. Non-Functional Requirements

#### 3.1. Performance Requirements

NFR-PER-01: Hệ thống phải hoàn tất quy trình giao dịch thanh toán trong thời gian dưới 30 giây.

NFR-PER-02: Các API cốt lõi của nền tảng phải có thời gian phản hồi dưới 500 milliseconds đối với 95% yêu cầu trong điều kiện tải hoạt động bình thường.

NFR-PER-03: Dữ liệu cảm biến IoT, bao gồm nhiệt độ và trạng thái máy, phải được truyền đến bảng điều khiển quản lý trong vòng 2 giây thông qua WebSocket.

#### 3.2. Usability Requirements

NFR-USA-01: Giao diện màn hình cảm ứng 14 inch phải có thiết kế trực quan, cho phép khách hàng hoàn tất một giao dịch mua hàng với tối đa 5 thao tác tương tác.

NFR-USA-02: Bảng điều khiển quản trị phải có giao diện Responsive, hỗ trợ nhân viên vận hành sử dụng trên nhiều thiết bị di động khác nhau.

#### 3.3. Security Requirements

NFR-SEC-01: Tất cả dữ liệu giao dịch và thông tin liên lạc của người dùng phải được mã hóa khi truyền tải bằng TLS 1.2 trở lên và khi lưu trữ bằng AES-256.

NFR-SEC-02: Hệ thống phải thực thi nghiêm ngặt cơ chế Role-Based Access Control (RBAC) tại tầng API.

NFR-SEC-03: Nhân viên vận hành không được phép truy cập các dữ liệu phân tích tài chính cấp cao dành riêng cho quản trị viên.

#### 3.4. Scalability Requirements

NFR-SCA-01: Hạ tầng Cloud phải hỗ trợ quản lý đồng thời ít nhất 1.000 máy bán hàng mà không làm suy giảm hiệu năng hệ thống.

NFR-SCA-02: Các dịch vụ AI và IoT phải hỗ trợ mở rộng theo chiều ngang (Horizontal Scaling) thông qua triển khai dạng Container, ví dụ Docker.

#### 3.5. Availability Requirements

NFR-AVL-01: Giao diện máy bán hàng phải đạt mục tiêu thời gian hoạt động 99,9% để phục vụ khách hàng 24/7.

NFR-AVL-02: Hệ thống phải hỗ trợ Offline Mode để hiển thị các thông tin trạng thái cơ bản hoặc thông báo rõ ràng “Out of Order” khi mất kết nối Cloud hoặc hiệu suất làm lạnh gặp sự cố.

#### 3.6. Reliability Requirements

NFR-REL-01: Cơ cấu cấp phát tự động phải duy trì tỷ lệ lỗi hoặc kẹt máy dưới 2% trên tổng số chu kỳ hoạt động.

NFR-REL-02: Hệ thống phải duy trì chuỗi lạnh trong khoảng 2–8°C. Mọi trường hợp nhiệt độ vượt khỏi khoảng này phải kích hoạt cảnh báo ưu tiên cao ngay lập tức.

NFR-REL-03: Tất cả các tác vụ xử lý nền, chẳng hạn như đồng bộ hóa tồn kho, phải có cơ chế thử lại (Retry Mechanism) và hàng đợi thông điệp lỗi (Dead Letter Queue) để đảm bảo tính toàn vẹn dữ liệu.

#### 3.7. Maintainability Requirements

NFR-MAI-01: Mã nguồn phải tuân theo nguyên tắc Clean Architecture, đảm bảo phân tách rõ ràng các tầng và trách nhiệm xử lý.

NFR-MAI-02: Các hợp đồng API phải được tài liệu hóa đầy đủ bằng Swagger/OpenAPI và hỗ trợ quản lý phiên bản (API Versioning) để thuận tiện cho việc nâng cấp trong tương lai.



### 4. External Interface Requirements

#### 4.1. User Interfaces

Customer Interface: Màn hình cảm ứng 14 inch hiển thị danh sách fruit bowl, hình ảnh, giá bán, tình trạng tồn kho, giỏ hàng và giao diện thanh toán.
Operator Interface: Giao diện quản trị của máy hoặc ứng dụng di động đi kèm, phục vụ quản lý giá, vị trí ngăn chứa, bổ sung hàng và tiếp nhận cảnh báo.
Administrator Interface: Bảng điều khiển quản lý tập trung, phục vụ giám sát máy bán hàng, quản lý tài khoản, phân tích doanh thu và xuất báo cáo.
#### 4.2. Hardware Interfaces

Hệ thống có các giao tiếp phần cứng chính:

Màn hình cảm ứng 14 inch phục vụ khách hàng.
Bộ vi điều khiển ESP32.
Động cơ Servo điều khiển cơ cấu cấp phát.
Cảm biến DHT22 phục vụ giám sát nhiệt độ và độ ẩm.
Hệ thống làm lạnh sử dụng máy nén (Compressor-based Refrigeration Unit).
Cơ cấu cấp phát dạng trục (Shaft-based Dispensing System).
#### 4.3. Software Interfaces

Centralized Management API.
Payment Gateway (QR Code, E-wallet, Credit Card).
WebSocket phục vụ truyền dữ liệu IoT theo thời gian thực.
Swagger/OpenAPI phục vụ tài liệu hóa API.
Docker phục vụ đóng gói và triển khai hệ thống.


### 5. Data Requirements

Hệ thống cần quản lý và xử lý các nhóm dữ liệu phục vụ hoạt động của FreshVend:

Product Data: Thông tin fruit bowl, hình ảnh, giá bán và tình trạng tồn kho.
Inventory Data: Số lượng sản phẩm theo từng ngăn chứa, vị trí ngăn chứa và thông tin hạn sử dụng.
Transaction Data: Thông tin giao dịch, sản phẩm được mua, trạng thái thanh toán và lịch sử giao dịch.
Restocking Data: Thông tin các sự kiện bổ sung hàng và hoạt động của nhân viên vận hành.
IoT Data: Dữ liệu nhiệt độ, trạng thái cửa và trạng thái thiết bị.
Fault Data: Thông tin lỗi kẹt cơ cấu cấp phát, lỗi cảm biến và trạng thái xử lý sự cố.
User Data: Thông tin tài khoản và vai trò của nhân viên vận hành, nhân viên bảo trì và quản trị viên.
Analytics Data: Dữ liệu doanh thu theo sản phẩm, địa điểm và khung giờ cao điểm.


### 6. Constraints and Assumptions

#### 6.1. Constraints

Hệ thống phải đáp ứng các yêu cầu về phần cứng, phần mềm và khả năng tích hợp IoT trong đề bài.
Cơ cấu cấp phát phải sử dụng Servo và hỗ trợ nguyên tắc FIFO.
Hệ thống giám sát chuỗi lạnh phải duy trì nhiệt độ mục tiêu 2–8°C.
Giao diện khách hàng sử dụng màn hình cảm ứng 14 inch.
Các chức năng quản lý phải tuân thủ cơ chế phân quyền RBAC.
Các API phải được tài liệu hóa bằng Swagger/OpenAPI.
#### 6.2. Assumptions

Máy bán hàng được trang bị kết nối mạng để truyền dữ liệu lên hệ thống quản lý tập trung.
Các thiết bị IoT có khả năng gửi dữ liệu trạng thái và dữ liệu cảm biến đến hệ thống.
Cổng thanh toán được cung cấp khả năng tích hợp phù hợp với hệ thống.
Các ngưỡng cảnh báo nhiệt độ được thiết lập bởi quản trị viên.


### 7. Project Deliverables and Development Methodology

#### 7.1. Development Methodology

Nhóm áp dụng phương pháp phát triển phần mềm Agile/Scrum trong quá trình thực hiện dự án và sử dụng UML 2.0 để mô hình hóa hệ thống.

#### 7.2. Required Deliverables

Các sản phẩm và tài liệu bắt buộc của dự án bao gồm:

User Requirements Specification (URS) and Software Requirements Specification (SRS): Tài liệu đặc tả yêu cầu người dùng và yêu cầu phần mềm.
System Architecture Design Document: Tài liệu thiết kế kiến trúc hệ thống, bao gồm Component Diagram, Deployment Diagram và Entity Relationship Diagram (ERD).
Detailed Design Document: Tài liệu thiết kế chi tiết, bao gồm API Specification, Database Schema và UI Wireframes.
System Implementation Report and Test Plan/Test Report: Báo cáo triển khai hệ thống, kế hoạch kiểm thử và báo cáo kiểm thử Unit Testing, Integration Testing và Performance Testing.
Installation Guide and User Manuals: Tài liệu hướng dẫn cài đặt và hướng dẫn sử dụng dành cho Customer, Operator và Administrator.
Final Deployable Source Code and Docker-based Deployment Packages: Mã nguồn hoàn chỉnh có khả năng triển khai và các gói triển khai sử dụng Docker.
#### 7.3. Expected Products

Hệ thống FreshVend dự kiến cung cấp năm sản phẩm chính:

Centralized Management API: API quản lý tập trung, hỗ trợ xác thực, tài liệu hóa và xử lý các chức năng tồn kho, giao dịch và nhật ký chuỗi lạnh.
Vending Machine Client Application: Ứng dụng máy bán hàng tích hợp giao diện màn hình cảm ứng, chức năng xem sản phẩm, quản lý giỏ hàng và thanh toán qua cổng thanh toán QR/E-wallet.
Automated Hardware Controller: Firmware sử dụng ESP32 để điều khiển cơ cấu cấp phát bằng Servo và giám sát dữ liệu môi trường theo thời gian thực.
Operator Mobile App: Ứng dụng di động dành cho nhân viên vận hành, hỗ trợ nhận cảnh báo tồn kho thấp, cảnh báo sản phẩm sắp hết hạn và ghi nhận hoạt động bổ sung hàng.
Admin Business Dashboard: Cổng thông tin quản trị trên nền tảng Web, hỗ trợ giám sát máy bán hàng theo thời gian thực, phân tích chuỗi lạnh và báo cáo tài chính.

## PHỤ LỤC A. Đối chiếu yêu cầu và kết quả triển khai FIX7

Bản đối chiếu dựa trên quá trình kiểm thử demo được ghi nhận khi phát triển, không thay thế báo cáo kiểm thử độc lập. Các yêu cầu gốc ở trên vẫn là mục tiêu thiết kế.

| ID | Trạng thái | Kết quả và giới hạn |
|---|---|---|
| FR-01 | Mô phỏng một phần | Danh mục, giá và tồn kho trên web; chưa xác nhận màn hình vật lý 14 inch. |
| FR-02 | Đã kiểm thử | Giỏ hàng và đặt hàng. |
| FR-03 | Mô phỏng | CASH, QR, MOMO, ZALOPAY, CARD; chưa đo 30 giây. |
| FR-04 | Đã kiểm thử demo | Xác nhận thanh toán trước cấp phát. |
| FR-05 | Mô phỏng | Lệnh cấp phát và sự kiện thành công; chưa kiểm thử servo thật. |
| FR-06 | Có logic | Chọn lô theo FIFO, loại lô hết hạn; chưa có kiểm thử FIFO độc lập. |
| FR-07 | Mô phỏng | Tiếp nhận sự kiện FAILED, chưa xác nhận cảm biến kẹt thật. |
| FR-08 | Mô phỏng đã kiểm thử | Ba lần FAILED dẫn đến hoàn tiền. |
| FR-09 | Một phần | Luồng lỗi và hoàn tiền API; chưa xác nhận đầy đủ thông báo khách hàng. |
| FR-10 | Mô phỏng đã kiểm thử | API telemetry và dashboard; chưa đo độ trễ. |
| FR-11 | Chưa xác nhận | Không có bằng chứng điều khiển máy nén thật. |
| FR-12 | Đã kiểm thử demo | Nhiệt độ 12°C tạo cảnh báo, sau đó xử lý. |
| FR-13 | Chưa xác nhận đầy đủ | Chưa kiểm thử thông báo suy giảm trên kiosk. |
| FR-14 | Một phần | Tồn kho qua REST API cục bộ; chưa xác nhận cloud. |
| FR-15 | Chưa xác nhận | Chưa có kết quả kiểm thử cảnh báo tồn kho thấp. |
| FR-16 | Một phần | Có dữ liệu hạn sử dụng; chưa xác nhận cảnh báo sắp hết hạn. |
| FR-17 | Đã kiểm thử demo | Lưu đơn hàng và thanh toán PostgreSQL. |
| FR-18 | Một phần | Telemetry và lỗi cấp phát mô phỏng. |
| FR-19 | Đã kiểm thử | Session, BCrypt, CSRF và RBAC. |
| FR-20 | Đã kiểm thử | Cập nhật giá sản phẩm. |
| FR-21 | Có API | Chưa xác nhận kiểm thử giao diện gán ngăn. |
| FR-22 | Đã kiểm thử | Nhập hàng và ghi nhận nhân viên. |
| FR-23 | Một phần | MAINTENANCE/Admin xử lý cảnh báo; khác phân quyền Operator gốc. |
| FR-24 | Chưa xác nhận | Chưa có bằng chứng thông báo push trên mobile. |
| FR-25 | Một phần | Dữ liệu telemetry và trạng thái cửa; chưa kiểm thử toàn bộ nhật ký. |
| FR-26 | Một phần | Dashboard quản lý máy; kiểm thử với một máy. |
| FR-27 | Đã kiểm thử | Tạo, đổi quyền, khóa/mở khóa, đặt lại mật khẩu, từ chối API 403. |
| FR-28 | Một phần | Có API cấu hình ngưỡng; chưa xác nhận toàn bộ thông báo suy giảm. |
| FR-29 | Một phần | Doanh thu theo sản phẩm, ngày, phương thức; chưa xác nhận địa điểm/giờ cao điểm. |
| FR-30 | Một phần | Dashboard doanh thu; chưa xác nhận đầy đủ PDF/CSV và nhật ký giao dịch. |

### A.2. Yêu cầu phi chức năng

| Nhóm yêu cầu | Đối chiếu FIX7 |
|---|---|
| NFR-PER-01/02/03 | Chưa đo thời gian thanh toán, p95 API hoặc độ trễ WebSocket. REST API là giao tiếp đã sử dụng. |
| NFR-USA-01/02 | Có giao diện web; chưa xác nhận giới hạn 5 thao tác và kiểm thử đa thiết bị đầy đủ. |
| NFR-SEC-01 | BCrypt cho mật khẩu; chưa xác nhận TLS và AES-256. |
| NFR-SEC-02/03 | Đã kiểm thử RBAC tại API, từ chối truy cập trái quyền bằng HTTP 403. |
| NFR-SCA-01/02 | Chưa kiểm thử 1.000 máy, mở rộng ngang hoặc triển khai Docker hoàn chỉnh. |
| NFR-AVL-01/02 | Chưa đo uptime 99,9% và chưa xác nhận Offline Mode đầy đủ. |
| NFR-REL-01/02/03 | Có thử lại cấp phát và cảnh báo nhiệt độ mô phỏng; chưa đo tỷ lệ kẹt, chưa kiểm chứng chuỗi lạnh vật lý và DLQ. |
| NFR-MAI-01/02 | Có phân tầng Controller, Service, Repository, Entity và Swagger/API v1; chưa đánh giá toàn diện Clean Architecture hoặc độ đầy đủ đặc tả API. |

### A.3. Phạm vi bản bàn giao

- Java 21, Spring Boot, Maven, PostgreSQL 17; frontend HTML/CSS/JavaScript.
- Xác thực Session thay cho JWT/OAuth2, mật khẩu BCrypt, CSRF và RBAC với ADMIN, OPERATOR, MAINTENANCE.
- Thanh toán và IoT ở mức mô phỏng; các API xác nhận giao dịch và thiết bị demo chưa phù hợp triển khai công khai thực tế.
- Mục tiêu chuỗi lạnh gốc 2–8°C; cấu hình kiểm thử của máy là 3–7°C.
- Chưa xác nhận ứng dụng Operator Mobile App riêng, phần cứng thật và sự chấp thuận của giảng viên đối với phương án thay thế.
- Mã nguồn FIX7 đã push lên GitHub tại commit `9830a22`; Git log tại commit `d366120`. Có database demo và README; chưa kiểm thử khôi phục và chạy trên máy mới.
- Các mục tiêu chưa đạt hoặc chưa có bằng chứng được giữ lại để phát triển và kiểm thử tiếp, không được tính là đã nghiệm thu.

---

END OF URS/SRS DOCUMENT
