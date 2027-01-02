# TÀI LIỆU ĐẶC TẢ YÊU CẦU PHẦN MỀM (SRS)
## Hệ thống AITasker — AI Service Marketplace Platform

**Học phần:** Kiểm chứng phần mềm (Mã HP: `122040`)  
**Trường:** Trường Đại học Giao thông Vận tải TP. Hồ Chí Minh (UTH) — Viện CNTT và Điện, Điện tử  
**Phiên bản tài liệu:** `v1.1`  
**Ngày phát hành:** 25/12/2026  
**Người biên soạn:** Lê Lý Phúc An (Nhóm trưởng)  
**Chuẩn áp dụng:** ISO/IEC/IEEE 29148:2018 (kế thừa IEEE 830) kết hợp chuẩn *Test Basis* môn Kiểm chứng phần mềm  
**Kho mã nguồn:** `https://github.com/LeLyPhucAn/Kiem-chung-phan-mem`

---

## Bảng Lịch sử phiên bản (Revision History)

Bảng 0.1 ghi nhận toàn bộ lịch sử khởi tạo và cập nhật tài liệu SRS qua từng vòng lặp (*Sprint*) của dự án nhằm phục vụ hoạt động Quản lý cấu hình và Rà soát kỹ thuật chính thức (*Formal Technical Review — FTR*).

*Bảng 0.1. Lịch sử phiên bản tài liệu SRS.*

| Phiên bản | Ngày cập nhật | Tác giả | Phạm vi thay đổi / Nội dung cập nhật | Trạng thái |
|---|---|---|---|---|
| **v1.0** | 16/12/2026 | Lê Lý Phúc An | Khởi tạo SRS v1.0 hoàn chỉnh (5 Chương + 2 Phụ lục) đối chiếu trực tiếp mã nguồn baseline (`app/backend` 31 Controllers / 98 REST API + 1 WebSocket / 26 JPA Entities và `app/frontend`) trên nhánh `main` (`v0.1.0`). | Baseline (Sprint 1) |
| **v1.1** | 25/12/2026 | Lê Lý Phúc An & Nhóm kiểm thử | Cập nhật hoàn chỉnh sau Rà soát kỹ thuật chính thức (FTR Sprint 2 — đủ 6/6 phiếu An, Danh, Thái, Tuấn, Hậu, Bão, tổng 52 phát hiện, xem `testing/reports/ring-2/srs-ftr-review-log.md`): bổ sung đặc tả `UC-03`, `UC-04`, `UC-11`, `UC-12`; làm rõ schema AI/Recommendation/Delivery/Chat/Dashboard KPI, ràng buộc biên `FR-01/02/03/04/05/06/07/10/11/12`, trạng thái `JobPost`/`Project`/`Withdrawal`, `BR-08/22/23/24`, `NFR-02/07/08`, Bảng 5.1 (STT 7–10), Phụ lục A (STT 5–7, 10, 12, 14, 15, 18–21, 36–37, 80, 83, 85, 91, 96–97) và tổng hợp sai lệch Baseline `main` (`f31cbbb`) tại Mục 4.5 (`KI-01`..`KI-31`). | Phát hành FTR (Sprint 2) |

---

## Thông tin dự án & Phân công nhóm kiểm thử

Bảng 0.2 trình bày danh sách 6 thành viên tham gia dự án Kiểm chứng phần mềm trên hệ thống AITasker cùng phạm vi phụ trách ở Sprint 1.

*Bảng 0.2. Danh sách thành viên nhóm và phân công phụ trách.*

| STT | Họ và tên | MSSV | Vai trò | Phạm vi phụ trách chính (Sprint 1) |
|---:|---|---|---|---|
| 1 | Lê Lý Phúc An | `080206002048` | Nhóm trưởng | Tài liệu SRS v1.0, `docs/SETUP.md`, quản trị Jira/GitHub, Postman Environment & Flow 1 (9 REST API) |
| 2 | Mai Hoàng Danh | `066206005311` | Thành viên | Cài đặt môi trường & kiểm thử Postman Flow 2 (12 REST API: Expert, Portfolio, Service, Review) |
| 3 | Vũ Duy Thái | `077206002895` | Thành viên | Cài đặt môi trường & kiểm thử Postman Flow 3 (22 REST API: Job, Proposal, AI Assistant, Recommendation) |
| 4 | Nguyễn Ngọc Minh Tuấn | `062206001260` | Thành viên | Cài đặt môi trường & kiểm thử Postman Flow 4 (18 REST API: Project, Milestone, Delivery, File Storage) |
| 5 | Phan Cảnh Hậu | `068206008570` | Thành viên | Cài đặt môi trường & kiểm thử Postman Flow 5 (18 REST API: Payment Escrow, Withdrawal, Dispute) |
| 6 | Nguyễn Tấn Bão | `045206006842` | Thành viên | Cài đặt môi trường & kiểm thử Postman Flow 6 (19 REST API + 1 WS: Admin, Chat, Notification, Email) |

---

# CHƯƠNG 1: GIỚI THIỆU TỔNG QUAN

## 1.1. Mục đích tài liệu

Tài liệu Đặc tả Yêu cầu Phần mềm (*Software Requirements Specification — SRS*) phiên bản `v1.1` mô tả đầy đủ, nhất quán và có thể kiểm chứng các yêu cầu chức năng, yêu cầu phi chức năng, luồng nghiệp vụ, quy tắc nghiệp vụ, chuyển đổi trạng thái và mô hình dữ liệu của hệ thống **AITasker**.

Trong khuôn khổ học phần **Kiểm chứng phần mềm (`122040`)**, tài liệu này đóng hai vai trò cốt lõi:
1. **Cơ sở kiểm thử (*Test Basis*):** Làm đầu vào chính thức để nhóm thực hiện các kỹ thuật kiểm thử tĩnh (rà soát tài liệu, *Formal Technical Review*), thiết kế ca kiểm thử hộp đen (*Equivalence Partitioning*, *Boundary Value Analysis*, *Decision Table Testing*, *State Transition Testing*, *Use Case Testing*), kiểm thử API bằng Postman (**98 REST API + 1 WebSocket**) và đối chiếu độ bao phủ với kiểm thử hộp trắng.
2. **Chuẩn đối chiếu kết quả kỳ vọng (*Test Oracle*):** Thiết lập ranh giới rõ ràng giữa hành vi đúng theo thiết kế nghiệp vụ với các khiếm khuyết (*Defect/Bug*) phát hiện được trong quá trình kiểm thử động trên hệ thống đang kiểm thử (*System Under Test — SUT*).

## 1.2. Bối cảnh bài toán & Tổng quan sản phẩm

Nhu cầu ứng dụng Trí tuệ nhân tạo (AI) vào quy trình vận hành của doanh nghiệp, startup và cá nhân ngày càng tăng mạnh. Tuy nhiên, thị trường dịch vụ AI hiện tồn tại hai nhóm rào cản chính:
- **Phía Khách hàng (*Client*):** Thiếu chuyên môn kỹ thuật sâu về AI nên khó mô tả rõ phạm vi bài toán, khó định giá ngân sách, mất nhiều thời gian sàng lọc chuyên gia phù hợp và thiếu cơ chế quản trị tiến độ cũng như thanh toán ký quỹ an toàn.
- **Phía Chuyên gia AI (*AI Expert*):** Khó tiếp cận đúng tệp khách hàng có nhu cầu thực tế, thiếu nền tảng chuyên biệt để trưng bày *Portfolio* và đóng gói các gói dịch vụ AI chuẩn hóa, đồng thời đối mặt rủi ro thanh toán khi làm việc tự do.

**AITasker (*AI Service Marketplace Platform*)** được phát triển như một nền tảng sàn giao dịch dịch vụ AI chuyên biệt nhằm giải quyết toàn diện các vấn đề nêu trên thông qua 4 năng lực cốt lõi: (1) quản lý hồ sơ chuyên gia, Portfolio và gói dịch vụ AI; (2) đăng tuyển công việc kết hợp trợ lý AI sinh mô tả và thuật toán đề xuất chuyên gia theo 5 tiêu chí; (3) không gian làm việc dự án có chia cột mốc (*Milestone*), nộp bàn giao theo phiên bản (*Delivery Versioning*), trò chuyện thời gian thực (*WebSocket STOMP*) và thanh toán ký quỹ (*Escrow*); (4) hệ thống đánh giá chéo, xử lý tranh chấp (*Dispute*) và quản trị phân tích tập trung.

## 1.3. Phạm vi hệ thống

Phạm vi của hệ thống AITasker được phân định rõ giữa các hạng mục nằm trong phạm vi (*In-Scope*) và ngoài phạm vi (*Out-of-Scope*) như trình bày tại Bảng 1.1.

*Bảng 1.1. Phạm vi triển khai và kiểm thử của hệ thống AITasker.*

| Phân loại | Nội dung chi tiết |
|---|---|
| **Trong phạm vi (*In-Scope*)** | - Ứng dụng Web SPA (React 19 + Vite 8) kết nối Backend RESTful API & WebSocket STOMP (Spring Boot 3.5.14 / Java 21) và CSDL SQL Server 2022.<br>- Xác thực JWT, Refresh Token (24 giờ / 30 ngày), đặt lại mật khẩu, khóa đăng nhập tạm thời chống brute-force (5 lần / 15 phút), Rate Limit (100 request/phút/IP) và phân quyền RBAC 3 vai trò (`CLIENT`, `EXPERT`, `ADMIN`).<br>- Quản lý hồ sơ Expert, Portfolio, Gói dịch vụ AI (`ServicePackage`), đăng/tìm kiếm `JobPost`, nộp/duyệt `Proposal`, AI Assistant (Gemini API) và Rule-based Expert Recommendation.<br>- Quản lý vòng đời `Project`, `Milestone`, `Delivery` (đánh số phiên bản), tải lên/xuống tệp đính kèm (`<= 10 MB`), Chat WebSocket realtime, `Notification`, thanh toán ký quỹ `Escrow` (`DEPOSIT`, `RELEASE`, `REFUND`), yêu cầu rút tiền `Withdrawal`.<br>- Đánh giá chéo (`Review`), xử lý tranh chấp (`Dispute` kèm bằng chứng & tin nhắn), bảng điều khiển Quản trị (`Admin`), thống kê 6 tháng và `AuditLog`. |
| **Ngoài phạm vi (*Out-of-Scope*)** | - Kết nối cổng thanh toán ngân hàng thực tế (VNPay, Stripe, MoMo) — hệ thống mô phỏng cơ chế sổ cái ký quỹ (*Escrow Ledger*) trong CSDL.<br>- Ứng dụng di động gốc (iOS / Android Native).<br>- Cơ chế chấm điểm tự động mô hình AI (*Auto-Evaluation Benchmark*) trên tập dữ liệu bên ngoài.<br>- Triển khai hạ tầng Cloud đa vùng (*Multi-region Production Deployment*). |

## 1.4. Định nghĩa, thuật ngữ & từ viết tắt

Các thuật ngữ và từ viết tắt được sử dụng xuyên suốt tài liệu được liệt kê tại Bảng 1.2.

*Bảng 1.2. Danh mục thuật ngữ và từ viết tắt.*

| Thuật ngữ / Viết tắt | Tên đầy đủ | Giải thích |
|---|---|---|
| **API** | Application Programming Interface | Giao diện lập trình ứng dụng trao đổi dữ liệu qua giao thức HTTP/JSON. |
| **BVA** | Boundary Value Analysis | Kỹ thuật phân tích giá trị biên trong kiểm thử hộp đen. |
| **DTO** | Data Transfer Object | Đối tượng truyền dữ liệu giữa tầng Controller và Client, mang các ràng buộc kiểm tra đầu vào. |
| **EP** | Equivalence Partitioning | Kỹ thuật phân vùng tương đương trong kiểm thử hộp đen. |
| **ERD** | Entity Relationship Diagram | Sơ đồ thực thể kết hợp mô tả cấu trúc bảng và mối quan hệ trong cơ sở dữ liệu. |
| **Escrow** | Escrow Payment | Cơ chế thanh toán ký quỹ trung gian: Client nạp tiền giữ tại nền tảng (`HELD`), chỉ giải ngân (`RELEASED`) cho Expert sau khi nghiệm thu Milestone hoặc hoàn trả (`REFUNDED`) khi có tranh chấp. |
| **FTR** | Formal Technical Review | Rà soát kỹ thuật chính thức nhằm phát hiện sớm lỗi trong tài liệu đặc tả, thiết kế và mã nguồn. |
| **JWT** | JSON Web Token | Chuỗi mã thông báo bảo mật không trạng thái dùng để xác thực người dùng qua header `Authorization: Bearer <token>`. |
| **Milestone** | Project Milestone | Cột mốc bàn giao và thanh toán chia nhỏ trong một dự án đang triển khai. |
| **RBAC** | Role-Based Access Control | Cơ chế kiểm soát truy cập dựa trên vai trò (`CLIENT`, `EXPERT`, `ADMIN`). |
| **SRS** | Software Requirements Specification | Tài liệu đặc tả yêu cầu phần mềm. |
| **STOMP** | Simple Text Oriented Messaging Protocol | Giao thức truyền thông điệp hướng khung chạy trên nền WebSocket/SockJS cho tính năng chat thời gian thực. |
| **SUT** | System Under Test | Hệ thống phần mềm đang được kiểm thử (AITasker). |
| **UC / FR / BR / NFR** | Use Case / Functional / Business Rule / Non-Functional Requirement | Các định danh chuẩn hóa phục vụ truy vết yêu cầu sang Test Case (*Requirement Traceability*). |

## 1.5. Tài liệu tham chiếu

Các tài liệu làm cơ sở biên soạn SRS v1.0 bao gồm:
- `[1]` ThS. Nguyễn Thị Kim Ái (2020). *Kiểm Thử Phần Mềm — Từng Bước Trở Thành Tester Chuyên Nghiệp*, NXB Thanh Niên.
- `[2]` Phạm Quang Huy, Phạm Quang Hiển (2020). *Giáo Trình Thực Hành — Kiểm Thử Phần Mềm*, NXB Thanh Niên.
- `[3]` Dorothy Graham, Erik van Veenendaal, Isabel Evans, Rex Black (2018). *Foundations of Software Testing: ISTQB Certification*, Cengage Learning EMEA.
- `[4]` ISO/IEC/IEEE 29148:2018. *Systems and software engineering — Life cycle processes — Requirements engineering*.
- `[5]` Tài liệu tổng quan và thiết kế đồ án gốc AITasker (`docs/system-overview.md` và hồ sơ thiết kế dự án Java).
- `[6]` Mã nguồn hệ thống AITasker tại kho `Kiem-chung-phan-mem` (nhánh `main`, tag `v0.1.0`: `app/backend` và `app/frontend`).

---

# CHƯƠNG 2: MÔ TẢ TỔNG QUAN HỆ THỐNG & TÁC NHÂN

## 2.1. Kiến trúc hệ thống & Công nghệ thực tế

Hệ thống AITasker được xây dựng theo mô hình **Kiến trúc phân tầng kết hợp phân chia theo mô-đun nghiệp vụ (*Layered & Modular Architecture*)** tách biệt hoàn toàn giữa giao diện web đơn trang (*Single Page Application*) và máy chủ ứng dụng Spring Boot. Tổng quan các tầng xử lý, luồng giao tiếp và các hệ thống ngoại vi được minh họa ở Hình 2.1.

![Hình 2.1. Kiến trúc phân tầng và mô-đun của hệ thống AITasker.](diagrams/fig_2_1_layered_architecture.png)

*Hình 2.1. Kiến trúc phân tầng và mô-đun của hệ thống AITasker (Layered & Modular Architecture).*

Khác với thông số dự kiến ban đầu trong tài liệu thiết kế sơ bộ trước đây, Bảng 2.1 xác nhận chính xác toàn bộ ngăn xếp công nghệ (*Technology Stack*) đang vận hành thực tế trong mã nguồn baseline v1.0.

*Bảng 2.1. Ngăn xếp công nghệ thực tế của hệ thống AITasker (Baseline v1.0).*

| Thành phần | Công nghệ / Thư viện thực tế | Phiên bản / Cấu hình |
|---|---|---|
| **Backend Runtime & Framework** | Java JDK, Spring Boot, Maven Wrapper | Java `21`, Spring Boot `3.5.14`, Maven `3.9.x` |
| **Cơ sở dữ liệu & ORM** | Microsoft SQL Server, Spring Data JPA, Hibernate | SQL Server 2022 (`127.0.0.1:1433`, DB `AITasker`), `mssql-jdbc`, 26 JPA Entities |
| **Bảo mật & Xác thực** | Spring Security, JJWT, BCrypt, RateLimitFilter | `jjwt 0.12.6`, Stateless JWT (24h), Refresh Token (24h / 30d), 100 req/phút/IP |
| **Giao tiếp thời gian thực** | Spring WebSocket, STOMP, SockJS | Endpoint `/ws`, Broker `/topic`, `/queue`, App Prefix `/app` |
| **Tài liệu API** | springdoc-openapi-starter-webmvc-ui | `2.8.16`, Swagger UI tại `/swagger-ui/index.html` |
| **Tích hợp AI** | Đa AI Provider qua `AiGateway` (`gemini`, `openai`, `ollama`) | Provider mặc định `gemini` (model `gemini-2.0-flash`), cờ `AI_ENABLED` (mặc định `false`), timeout `30s` |
| **Email & Lưu trữ tệp** | Spring Mail (SMTP Gmail 587), Local File Storage | Dev log console khi trống SMTP; thư mục `./uploads/`, giới hạn `10 MB`/tệp |
| **Frontend SPA** | React, Vite, Tailwind CSS, Zustand, TanStack Query, Axios, STOMPJS | React `19.2.7`, Vite `8.1.1`, Tailwind `3.4.19`, cổng mặc định `5173` |

## 2.2. Phân tích Tác nhân & Ma trận phân quyền (RBAC)

Hệ thống phục vụ 04 tác nhân con người và 01 tác nhân hệ thống ngoại vi như mô tả tại Bảng 2.2.

*Bảng 2.2. Mô tả các tác nhân của hệ thống AITasker.*

| STT | Tác nhân (*Actor*) | Loại tác nhân | Vai trò & Trách nhiệm chính |
|---:|---|---|---|
| 1 | **Guest** (Khách vãng lai) | Chính (Con người) | Người dùng chưa đăng nhập; có thể xem trang giới thiệu, đăng ký tài khoản (`CLIENT` hoặc `EXPERT`), đăng nhập hoặc yêu cầu khôi phục mật khẩu. |
| 2 | **Client** (Khách hàng / Doanh nghiệp) | Chính (Con người) | Người thuê dịch vụ AI; có quyền đăng/sửa/xóa công việc, dùng AI Job Assistant, xem gợi ý chuyên gia, duyệt Proposal để tạo Project, quản lý Milestone, nạp & giải ngân Escrow, chat realtime, đánh giá Expert và mở Dispute. |
| 3 | **AI Expert** (Chuyên gia AI) | Chính (Con người) | Người cung cấp dịch vụ AI; có quyền cập nhật hồ sơ chuyên môn, quản lý Portfolio & Gói dịch vụ AI, dùng AI Service Generator, tìm việc, nộp/rút Proposal, tải tệp & nộp Delivery, chat realtime, yêu cầu rút tiền, đánh giá Client và tham gia Dispute. |
| 4 | **Administrator** (Quản trị viên) | Chính (Con người) | Người vận hành nền tảng; có quyền quản lý tài khoản (khóa/mở khóa), kiểm duyệt Job/Project/ServicePackage, giám sát giao dịch Escrow, duyệt rút tiền, hoàn tiền, phân xử Dispute, xem Dashboard/Analytics/Reports, tra cứu Audit Logs và gửi email kiểm thử. |
| 5 | **AI Service Providers** *(mặc định Gemini)* | Phụ (Hệ thống ngoại vi) | Dịch vụ mô hình ngôn ngữ lớn bên ngoài (`gemini`, `openai`, `ollama` thông qua `AiGateway`) cung cấp khả năng sinh bản nháp công việc (*AI Job Assistant*) và sinh mô tả gói dịch vụ (*AI Service Generator*) khi được kích hoạt. |

Phạm vi truy cập các nhóm chức năng theo vai trò được tóm tắt trong Ma trận phân quyền tại Bảng 2.3.

*Bảng 2.3. Ma trận phân quyền truy cập theo vai trò (RBAC Matrix).*

| Nhóm chức năng | Guest | CLIENT | EXPERT | ADMIN |
|---|:---:|:---:|:---:|:---:|
| Đăng ký (`CLIENT`/`EXPERT`), Đăng nhập, Quên/Đặt lại mật khẩu | Có | Có | Có | Có |
| Xem thông tin bản thân (`/api/users/me`), Thu hồi token đăng xuất | Không | Có | Có | Có |
| Cập nhật Hồ sơ Expert, Tạo/Xem/Xóa Portfolio, CRUD Gói dịch vụ AI | Không | Chỉ xem | Toàn quyền (của mình) | Kiểm duyệt / Xóa |
| Đăng, sửa, xóa JobPost & gọi AI Expert Recommendation | Không | Toàn quyền (của mình) | Chỉ xem / Tìm kiếm | Xem tất cả / Xóa |
| Nộp / Rút Proposal | Không | Không | Có (của mình) | Chỉ xem |
| Chấp nhận / Từ chối Proposal | Không | Có (chủ Job) | Không | Không |
| Tạo / Cập nhật / Duyệt / Từ chối / Giải ngân Milestone | Không | Có (chủ Project) | Chỉ xem & Nộp bài | Chỉ xem |
| Tải lên tệp (`<=10 MB`) & Nộp Delivery | Không | Tải lên / Tải xuống | Tải lên / Nộp / Xóa tệp của mình | Tải xuống |
| Nạp tiền Escrow (`DEPOSIT`) & Giải ngân (`RELEASE`) | Không | Có (chủ Project) | Không | Giám sát |
| Hoàn tiền Escrow (`REFUND`) & Duyệt rút tiền (`Withdrawal`) | Không | Không | Chỉ tạo yêu cầu rút tiền | Toàn quyền |
| Chat WebSocket realtime & Nhận Thông báo | Không | Trong Project tham gia | Trong Project tham gia | Xem lịch sử |
| Gửi Đánh giá chéo (`Review`) & Mở Tranh chấp (`Dispute`) | Không | Trong Project tham gia | Trong Project tham gia | Phân xử Dispute |
| Quản lý User (Ban/Unban), Dashboard, Analytics, Reports, Audit Logs | Không | Không | Không | Toàn quyền |

## 2.3. Tổng quan 4 Luồng nghiệp vụ chính & Ánh xạ 6 Flow kiểm thử Postman

Để đáp ứng đồng thời yêu cầu phân tích luồng nghiệp vụ đầu cuối (*End-to-End Main Flows*) của môn học và cơ cấu phân công kiểm thử API cho 6 thành viên trên Jira, toàn bộ **98 REST API + 1 WebSocket** của AITasker được tổ chức thành **4 Main Flows E2E** và ánh xạ tường minh sang **6 Flow kiểm thử Postman** như trình bày ở Bảng 2.4.

*Bảng 2.4. Bảng ánh xạ giữa 4 Main Flows E2E và 6 Flow kiểm thử Postman (98 REST API + 1 WebSocket).*

| Main Flow E2E (Đặc tả nghiệp vụ) | Mô tả hành trình nghiệp vụ đầu cuối | Ánh xạ sang Flow Postman & Thành viên phụ trách | Controllers liên quan |
|---|---|---|---|
| **Main Flow 1 — Xác thực, Phân quyền & Hồ sơ** | Đăng ký (`CLIENT`/`EXPERT`, tự tạo `ExpertProfile`) → Đăng nhập (JWT + Refresh Token + chống brute-force) → Xem `/users/me` → Quên/Đặt lại mật khẩu → Đăng xuất (`revoke`) → Quản lý hồ sơ Expert, Portfolio & Gói dịch vụ AI (kèm AI Service Generator). | - **Flow 1 (9 API):** Lê Lý Phúc An<br>- **Flow 2 (10/12 API):** Mai Hoàng Danh *(Expert, Portfolio, ServicePackage)*<br>- **Flow 3 (1/22 API):** Vũ Duy Thái *(`service-generator`)* | `AuthController` (4), `RefreshTokenController` (3), `UserController` (1), `AdminController` (1), `ExpertController` (3), `PortfolioController` (3), `ServicePackageController` (4), `AiAssistantController` (1) |
| **Main Flow 2 — Tuyển dụng & Ghép nối Dự án** | Client tạo/sửa/xóa `JobPost` (tùy chọn dùng AI Job Assistant) → Chạy thuật toán gợi ý Expert 5 tiêu chí & ghi phản hồi → Expert tìm kiếm Job và gửi `Proposal` → Client xem xét Accept/Reject hoặc Expert Withdraw → Accept tự động tạo `Project (ACTIVE)`. | - **Flow 3 (21/22 API):** Vũ Duy Thái *(Job, Proposal, AI Job Assistant, Recommendation)* | `JobController` (7), `ProposalController` (7), `AiAssistantController` (1), `RecommendationController` (6) |
| **Main Flow 3 — Thực thi Dự án, Bàn giao, Chat & Escrow** | Client tạo `Milestone` → Nạp tiền ký quỹ Escrow (`HELD`) → Hai bên chat thời gian thực qua WebSocket (`/app/chat.send`) và nhận `Notification` → Expert tải tệp lên & nộp `Delivery` (v1..vn) → Client Reject yêu cầu sửa hoặc Approve → Giải ngân Escrow (`RELEASED`/`PAID`) → Tự động hoàn thành `Project (COMPLETED)` → Expert rút tiền (`Withdrawal`) & Admin duyệt. | - **Flow 4 (18 API):** Nguyễn Ngọc Minh Tuấn *(Project, Milestone, Delivery, FileStorage)*<br>- **Flow 5 (11/18 API):** Phan Cảnh Hậu *(Payment, Withdrawal, AdminPayment)*<br>- **Flow 6 (3/19 API + 1 WS):** Nguyễn Tấn Bão *(Message, Notification, ChatWS)* | `ProjectController` (6), `MilestoneController` (7), `DeliveryController` (2), `FileStorageController` (3), `PaymentController` (5), `WithdrawalController` (2), `AdminPaymentController` (4), `MessageController` (1), `NotificationController` (2), `ChatWebSocketController` (1 WS) |
| **Main Flow 4 — Hậu kiểm (Review, Dispute) & Quản trị** | Sau khi hoàn thành dự án, hai bên gửi đánh giá chéo 1–5 sao (`Review`); nếu phát sinh xung đột, mở `Dispute`, đính kèm bằng chứng/tin nhắn và Admin phân xử (có thể kèm hoàn tiền `REFUND`). Song song, Admin quản trị User (Ban/Unban), kiểm duyệt Job/Project/Service, theo dõi KPI Dashboard/Analytics/Reports 6 tháng, tra cứu `AuditLog` và kiểm thử Email. | - **Flow 2 (2/12 API):** Mai Hoàng Danh *(Review)*<br>- **Flow 5 (7/18 API):** Phan Cảnh Hậu *(Dispute, AdminDispute)*<br>- **Flow 6 (16/19 API):** Nguyễn Tấn Bão *(AdminUser, AdminJob, AdminProject, AdminService, AdminAnalytics, AuditLog, Email)* | `ReviewController` (2), `DisputeController` (6), `AdminDisputeController` (1), `AdminUserController` (3), `AdminJobController` (2), `AdminProjectController` (1), `AdminServiceController` (5), `AdminAnalyticsController` (3), `AuditLogController` (1), `EmailController` (1) |

## 2.4. Môi trường vận hành, giả định & ràng buộc kiểm thử

1. **Môi trường vận hành chuẩn (*Local Test Environment*):**
   - Hệ điều hành Windows 10/11 (PowerShell 5.1+), Java JDK 21, Node.js 18+, Microsoft SQL Server 2019/2022 bật Mixed Mode Authentication cổng `1433`, trình duyệt Chrome/Edge hiện đại và Postman.
   - Backend mặc định chạy ở profile `dev` trên `http://localhost:8080`, Frontend chạy trên `http://localhost:5173` với cấu hình CORS cho phép hai nguồn `http://localhost:3000` và `http://localhost:5173`.
2. **Dữ liệu khởi tạo (*Seed Data*):**
   - Khi khởi chạy lần đầu trên CSDL trống `AITasker`, Hibernate tự tạo đầy đủ 26 bảng (`ddl-auto=update`) và lớp `AdminSeeder` chỉ khởi tạo duy nhất 01 tài khoản quản trị mặc định: `admin@aitasker.com` / `Admin@123`.
   - Hệ thống không có `DemoDataSeeder`; toàn bộ dữ liệu kiểm thử cho `CLIENT`, `EXPERT`, `JobPost`, `Proposal`, `Project` được khởi tạo sạch thông qua các API nghiệp vụ (đảm bảo tính lặp lại của bộ kiểm thử).
3. **Phụ thuộc dịch vụ ngoài:**
   - Hai API trợ lý AI (`/api/ai/job-assistant`, `/api/ai/service-generator`) hỗ trợ đa provider (`gemini`, `openai`, `ollama`, mặc định `gemini`) qua `AiGateway`, phụ thuộc cờ `AI_ENABLED=true` và khóa cấu hình tương ứng (VD `AI_GEMINI_API_KEY`). Khi tắt AI ở môi trường kiểm thử cục bộ, hệ thống được thiết kế trả về HTTP `503 Service Unavailable`.
   - Dịch vụ gửi email (`EmailServiceImpl`) bỏ qua kết nối SMTP thực khi `MAIL_USERNAME` hoặc `MAIL_PASSWORD` để trống ở profile `dev`, đồng thời xuất nội dung email (bao gồm token đặt lại mật khẩu) ra console log để kiểm thử viên xác minh.

---

# CHƯƠNG 3: PHÂN TÍCH CA SỬ DỤNG & LUỒNG HOẠT ĐỘNG

## 3.1. Sơ đồ Use Case (Use Case Diagrams)

### 3.1.1. Sơ đồ Use Case tổng quát toàn hệ thống

Toàn bộ các nhóm ca sử dụng cấp cao của nền tảng AITasker cùng mối tương tác với 05 tác nhân (`Guest`, `Client`, `AI Expert`, `Administrator` và `Gemini AI Service`) được tổng hợp tại Hình 3.1.

![Hình 3.1. Sơ đồ Use Case tổng quát toàn hệ thống AITasker.](diagrams/fig_3_1_usecase_overview.png)

*Hình 3.1. Sơ đồ Use Case tổng quát toàn hệ thống AITasker (System-Wide Use Case Diagram).*

### 3.1.2. Sơ đồ Use Case phân rã theo tác nhân

Các ca sử dụng chi tiết cho từng nhóm người dùng chính cùng các quan hệ chuẩn UML (`<<include>>`, `<<extend>>`) được thể hiện lần lượt ở Hình 3.2 (Client), Hình 3.3 (AI Expert) và Hình 3.4 (Administrator).

![Hình 3.2. Sơ đồ Use Case phân hệ Client.](diagrams/fig_3_2_usecase_client.png)

*Hình 3.2. Sơ đồ Use Case phân hệ Khách hàng (Client Module).*

![Hình 3.3. Sơ đồ Use Case phân hệ AI Expert.](diagrams/fig_3_3_usecase_expert.png)

*Hình 3.3. Sơ đồ Use Case phân hệ Chuyên gia AI (AI Expert Module).*

![Hình 3.4. Sơ đồ Use Case phân hệ Administrator.](diagrams/fig_3_4_usecase_admin.png)

*Hình 3.4. Sơ đồ Use Case phân hệ Quản trị viên (Administration Module).*

## 3.2. Danh sách tổng hợp Use Case

Toàn bộ 28 ca sử dụng (`UC-01` đến `UC-28`) bao phủ trọn vẹn 4 Main Flows của hệ thống và làm cơ sở truy vết trực tiếp sang danh mục API tại Phụ lục A được liệt kê đầy đủ tại Bảng 3.1.

*Bảng 3.1. Danh sách tổng hợp 28 Use Case của hệ thống AITasker.*

| Mã UC | Tên Use Case | Tác nhân chính | Main Flow | Mô tả tóm tắt |
|---|---|---|---|---|
| **UC-01** | Đăng ký tài khoản | Guest | Flow 1 | Tạo mới tài khoản `CLIENT` hoặc `EXPERT`; tự tạo `ExpertProfile` nếu là `EXPERT`. |
| **UC-02** | Đăng nhập & Quản lý phiên JWT | Guest, Client, Expert, Admin | Flow 1 | Xác thực email/mật khẩu, cấp JWT + Refresh Token, làm mới/xác minh/thu hồi token. |
| **UC-03** | Khôi phục mật khẩu | Guest | Flow 1 | Yêu cầu gửi token đặt lại mật khẩu (15 phút) và cập nhật mật khẩu mới. |
| **UC-04** | Xem thông tin tài khoản hiện tại | Client, Expert, Admin | Flow 1 | Truy vấn hồ sơ cơ bản và vai trò của người dùng đang đăng nhập (`/api/users/me`). |
| **UC-05** | Cập nhật Hồ sơ chuyên gia & Tìm kiếm Expert | AI Expert, Client | Flow 1 | Expert cập nhật kỹ năng, kinh nghiệm, giá giờ; người dùng tìm kiếm Expert theo bộ lọc. |
| **UC-06** | Quản lý Portfolio & Gói dịch vụ AI | AI Expert, Gemini AI | Flow 1 | CRUD danh mục dự án tiêu biểu và gói dịch vụ AI; tùy chọn gọi AI Service Generator. |
| **UC-07** | Quản lý tin tuyển dụng (JobPost) | Client, Gemini AI | Flow 2 | Tạo, xem, cập nhật, xóa và tìm kiếm Job; tùy chọn gọi AI Job Assistant sinh bản nháp. |
| **UC-08** | Gợi ý chuyên gia AI & Phản hồi | Client, Admin | Flow 2 | Chạy thuật toán chấm điểm 5 tiêu chí gợi ý Expert cho Job và lưu phản hồi thuê. |
| **UC-09** | Duyệt công việc & Nộp / Rút Proposal | AI Expert | Flow 2 | Tìm kiếm công việc `OPEN`, gửi đề xuất dự thầu hoặc tự rút khi còn `PENDING`. |
| **UC-10** | Xem xét & Chấp nhận / Từ chối Proposal | Client | Flow 2 | Xem danh sách Proposal theo Job, từ chối hoặc chấp nhận để tự động tạo Project `ACTIVE`. |
| **UC-11** | Quản lý không gian Dự án (Project) | Client, AI Expert, Admin | Flow 3 | Xem danh sách/chi tiết Project, tạo Project thủ công (nếu cần) hoặc Admin cập nhật trạng thái/ngày. |
| **UC-12** | Tạo & Cập nhật cột mốc (Milestone) | Client | Flow 3 | Chia nhỏ Project `ACTIVE` thành các Milestone có giá trị và hạn chót; sửa khi `PENDING`/`REJECTED`. |
| **UC-13** | Nạp tiền ký quỹ Escrow (Deposit) | Client | Flow 3 | Nạp tiền ký quỹ cho Project/Milestone, chuyển trạng thái Payment sang `HELD` và ghi Transaction `DEPOSIT`. |
| **UC-14** | Tải tệp lên & Nộp sản phẩm bàn giao (Delivery) | AI Expert | Flow 3 | Tải tệp đính kèm hợp lệ (`<=10 MB`), nộp sản phẩm bàn giao tự động tăng phiên bản (`v1, v2...`). |
| **UC-15** | Nghiệm thu Milestone & Giải ngân Escrow | Client | Flow 3 | Phê duyệt hoặc từ chối Milestone kèm lý do; giải ngân Escrow (`RELEASED`/`PAID`) và tự hoàn thành Project. |
| **UC-16** | Tải xuống & Xóa tệp đính kèm | Client, AI Expert, Admin | Flow 3 | Kiểm tra quyền thành viên Project khi tải tệp; cho phép chủ tệp xóa tệp của mình. |
| **UC-17** | Trò chuyện thời gian thực (Realtime Chat) | Client, AI Expert | Flow 3 | Gửi/nhận tin nhắn tức thời qua WebSocket STOMP (`/app/chat.send`) và xem lịch sử chat Project. |
| **UC-18** | Xem & Đánh dấu đã đọc Thông báo | Client, AI Expert, Admin | Flow 3 | Nhận danh sách thông báo sự kiện nghiệp vụ và đánh dấu đã đọc (`isRead = true`). |
| **UC-19** | Yêu cầu & Phê duyệt Rút tiền (Withdrawal) | AI Expert, Admin | Flow 3 | Expert tạo yêu cầu rút thu nhập đã giải ngân; Admin kiểm tra số dư và phê duyệt (`APPROVED`). |
| **UC-20** | Tra cứu lịch sử Giao dịch | Client, AI Expert, Admin | Flow 3 | Xem chi tiết giao dịch theo `paymentId`, theo cá nhân hoặc toàn hệ thống (Admin). |
| **UC-21** | Đánh giá chéo sau Dự án (Review) | Client, AI Expert | Flow 4 | Gửi điểm đánh giá 1–5 sao và nhận xét cho đối tác khi Project đạt trạng thái `COMPLETED`. |
| **UC-22** | Mở Tranh chấp, Đính kèm Bằng chứng & Trao đổi | Client, AI Expert | Flow 4 | Khởi tạo `Dispute` cho Project đang có xung đột, bổ sung bằng chứng (`OPEN`) và nhắn tin trao đổi. |
| **UC-23** | Phân xử Tranh chấp & Hoàn tiền Escrow | Administrator | Flow 4 | Admin xem xét bằng chứng/tin nhắn, quyết định `RESOLVED` (tùy chọn kèm hoàn tiền `REFUND`) hoặc `REJECTED`. |
| **UC-24** | Quản lý Người dùng (Ban / Unban) | Administrator | Flow 4 | Tìm kiếm, lọc người dùng theo vai trò/trạng thái; khóa (`BANNED`) hoặc mở khóa (`ACTIVE`). |
| **UC-25** | Kiểm duyệt Job, Project & Gói dịch vụ | Administrator | Flow 4 | Xem và xóa Job vi phạm; giám sát Project; duyệt, ẩn hoặc xóa `ServicePackage`. |
| **UC-26** | Xem Dashboard KPI, Analytics & Báo cáo 6 tháng | Administrator | Flow 4 | Theo dõi tổng quan người dùng, dự án, tỷ lệ thành công, doanh thu, tranh chấp và biểu đồ 6 tháng. |
| **UC-27** | Tra cứu Nhật ký kiểm toán (Audit Logs) | Administrator | Flow 4 | Lọc và kiểm tra lịch sử các sự kiện bảo mật và quản trị theo email hoặc loại hành động. |
| **UC-28** | Kiểm thử gửi Email hệ thống | Administrator | Flow 4 | Gửi email thử nghiệm để xác minh cấu hình SMTP / cơ chế ghi log ở môi trường phát triển. |

## 3.3. Đặc tả chi tiết các Use Case cốt lõi

Phần này đặc tả chi tiết 16 Use Case cốt lõi đại diện cho toàn bộ 4 Main Flows nhằm làm đầu vào trực tiếp cho kỹ thuật **Use Case Testing** và xây dựng bộ ca kiểm thử Positive/Negative.

### UC-01: Đăng ký tài khoản (`POST /api/auth/register`)

*Bảng 3.2. Đặc tả chi tiết UC-01 — Đăng ký tài khoản.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-01` — Đăng ký tài khoản người dùng mới |
| **Tác nhân chính** | Guest |
| **Tiền điều kiện** | Người dùng chưa đăng nhập; địa chỉ email đăng ký chưa tồn tại trong hệ thống. |
| **Hậu điều kiện** | Tài khoản mới được lưu vào bảng `users` với mật khẩu mã hóa BCrypt và trạng thái `ACTIVE`; nếu vai trò là `EXPERT`, bản ghi `expert_profiles` tương ứng được tự động khởi tạo; sự kiện `USER_REGISTERED` được ghi vào `analytics_events`. |
| **Luồng sự kiện chính** | 1. Người dùng mở trang Đăng ký hoặc gọi `POST /api/auth/register`.<br>2. Nhập `fullName`, `email`, `password` (`>= 6` ký tự) và chọn `role` (`CLIENT` hoặc `EXPERT`).<br>3. Hệ thống kiểm tra hợp lệ dữ liệu đầu vào và xác nhận email chưa tồn tại.<br>4. Hệ thống mã hóa mật khẩu bằng BCrypt, lưu `User` mới và tạo `ExpertProfile` mặc định nếu `role = EXPERT`.<br>5. Hệ thống trả về HTTP `200` kèm thông báo `"Đăng ký thành công! Vui lòng đăng nhập."`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Dữ liệu không hợp lệ):** Thiếu trường bắt buộc, sai định dạng email hoặc mật khẩu `< 6` ký tự → trả HTTP `400 Bad Request` kèm chi tiết lỗi từng trường.<br>- **E2 (Email trùng lặp):** Email đã tồn tại trong bảng `users` → trả HTTP `400 Bad Request` (`"Email này đã được sử dụng!"`).<br>- **E3 (Vai trò trái phép):** Người dùng gửi `role = ADMIN` hoặc giá trị ngoài `{CLIENT, EXPERT}` → hệ thống từ chối với HTTP `400 Bad Request` (`"Role không hợp lệ. Phải là CLIENT hoặc EXPERT"`). |
| **Business Rules liên quan** | `BR-01`, `BR-02` |

### UC-02: Đăng nhập & Quản lý phiên JWT (`POST /api/auth/login`, `/api/auth/token/*`)

*Bảng 3.3. Đặc tả chi tiết UC-02 — Đăng nhập và quản lý phiên JWT.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-02` — Đăng nhập, làm mới phiên và đăng xuất |
| **Tác nhân chính** | Guest, Client, AI Expert, Administrator |
| **Tiền điều kiện** | Tài khoản đã đăng ký, trạng thái `ACTIVE`, email và địa chỉ IP không nằm trong thời gian khóa tạm thời chống brute-force. |
| **Hậu điều kiện** | Cấp JWT Access Token (hiệu lực 24 giờ) và Refresh Token (24 giờ hoặc 30 ngày nếu `rememberMe = true`); reset bộ đếm đăng nhập sai; ghi `AuditLog` (`LOGIN_SUCCESS`) và `AnalyticsEvent` (`USER_LOGIN`). |
| **Luồng sự kiện chính** | 1. Người dùng nhập `email`, `password` và tùy chọn `rememberMe` rồi gửi `POST /api/auth/login`.<br>2. Hệ thống kiểm tra trạng thái khóa tạm thời theo email và địa chỉ IP trong `LoginAttemptService`.<br>3. Hệ thống tìm người dùng theo email, xác minh tài khoản đang hoạt động (`ACTIVE`) và đối chiếu mật khẩu BCrypt.<br>4. Hệ thống tạo JWT Access Token, thu hồi Refresh Token cũ (nếu có), sinh và lưu Refresh Token mới.<br>5. Hệ thống trả về `{token, refreshToken, message}`.<br>6. Khi Access Token sắp hết hạn, client gọi `POST /api/auth/token/refresh` để nhận Access Token mới; khi đăng xuất, client gọi `POST /api/auth/token/revoke` để hủy phiên. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Sai thông tin xác thực):** Email không tồn tại hoặc sai mật khẩu → tăng bộ đếm lỗi cho email và IP, ghi `AuditLog` (`LOGIN_FAILED`), trả HTTP `400` (`"Email hoặc mật khẩu không đúng!"`).<br>- **E2 (Vượt ngưỡng brute-force):** Đăng nhập sai liên tiếp `>= 5` lần → khóa tạm thời `15 phút`, trả HTTP `400` thông báo tài khoản/IP bị khóa.<br>- **E3 (Tài khoản bị khóa quản trị):** Tài khoản có `status = BANNED` hoặc `SUSPENDED` → từ chối cấp phiên đăng nhập (HTTP `403`).<br>- **E4 (Refresh Token hết hạn/thu hồi):** Gọi `/api/auth/token/refresh`, `/verify` hoặc `/revoke` với token rỗng, không tồn tại, hết hạn hoặc đã thu hồi → `RefreshTokenController` từ chối nghiệp vụ bằng **HTTP `200 OK`** kèm payload `ApiResponse.fail(...)` (`success: false`), buộc đăng nhập lại. |
| **Business Rules liên quan** | `BR-03`, `BR-04`, `BR-05` |

### UC-03: Khôi phục mật khẩu (`POST /api/auth/forgot-password`, `POST /api/auth/reset-password`)

*Bảng 3.3a. Đặc tả chi tiết UC-03 — Khôi phục mật khẩu.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-03` — Yêu cầu quên mật khẩu và đặt lại mật khẩu mới |
| **Tác nhân chính** | Guest |
| **Tiền điều kiện** | Người dùng quên mật khẩu và có địa chỉ email hợp lệ (hoặc đã nhận token khôi phục). |
| **Hậu điều kiện** | Tạo `PasswordResetToken` mới (xóa token cũ chưa dùng của user, hiệu lực `15 phút`); sau khi `reset-password` thành công, mật khẩu được mã hóa BCrypt, token được đánh dấu `used = true`. |
| **Luồng sự kiện chính** | 1. Người dùng gửi `POST /api/auth/forgot-password` với `email` hợp lệ.<br>2. Nếu email tồn tại, hệ thống xóa token cũ, tạo token mới có hiệu lực `15 phút` và gửi email (hoặc ghi log console ở profile `dev`); phản hồi chung không tiết lộ sự tồn tại của email.<br>3. Người dùng gửi `POST /api/auth/reset-password` kèm `token` và `newPassword` (`>= 6` ký tự).<br>4. Hệ thống xác minh token tồn tại, chưa dùng (`used = false`) và chưa hết hạn, cập nhật mật khẩu mới và đánh dấu `used = true`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Dữ liệu sai):** Email sai định dạng, thiếu token hoặc `newPassword < 6` ký tự → HTTP `400 Bad Request` *(lưu ý DTO hiện chưa có giới hạn `max` ký tự)*.<br>- **E2 (Token không hợp lệ / hết hạn / đã dùng):** Ném `BusinessException` từ chối đặt lại mật khẩu (`422` / `400`). |
| **Business Rules liên quan** | `BR-05` |

### UC-04: Xem thông tin tài khoản hiện tại (`GET /api/users/me`)

*Bảng 3.3b. Đặc tả chi tiết UC-04 — Xem thông tin tài khoản hiện tại.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-04` — Truy vấn thông tin người dùng đang đăng nhập |
| **Tác nhân chính** | Client, AI Expert, Administrator |
| **Tiền điều kiện** | Người dùng đã đăng nhập và gửi kèm `Authorization: Bearer <token>` hợp lệ. |
| **Hậu điều kiện** | Trả về thông tin tài khoản hiện tại (`id`, `name`, `email`, `role`, `status`) không bao gồm `password`. |
| **Luồng sự kiện chính** | 1. Client gửi `GET /api/users/me` kèm JWT Access Token.<br>2. `JwtFilter` xác thực token, trích xuất thông tin người dùng hiện tại và trả về HTTP `200 OK`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Chưa xác thực / Token sai hoặc hết hạn):** Từ chối truy cập với HTTP `401 Unauthorized` / `403 Forbidden`. |
| **Business Rules liên quan** | `BR-03` |

### UC-06: Quản lý Hồ sơ Chuyên gia, Portfolio & Gói dịch vụ AI

*Bảng 3.4. Đặc tả chi tiết UC-06 — Quản lý Hồ sơ, Portfolio và Gói dịch vụ AI.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-06` — Cập nhật hồ sơ chuyên gia, Portfolio và Gói dịch vụ AI |
| **Tác nhân chính** | AI Expert (phụ: Gemini AI Service) |
| **Tiền điều kiện** | Người dùng đã đăng nhập với vai trò `EXPERT`. |
| **Hậu điều kiện** | Thông tin `ExpertProfile`, danh sách `Portfolio` hoặc `ServicePackage` được lưu mới/cập nhật/xóa trong CSDL. |
| **Luồng sự kiện chính** | 1. Expert gọi `GET /api/experts/me` để xem hồ sơ hiện tại và `PUT /api/experts/me` để cập nhật `fullName` (`@NotBlank`, 2–50 ký tự), `title` (`@NotBlank`), `skills` (`@NotBlank`), `experienceYears` (`@NotNull`, `>= 0`), `hourlyRate` (`@NotNull`, `>= 0`).<br>2. Expert tạo (`POST /api/experts/portfolio`: `projectName <= 100` ký tự, `description`, `projectUrl`), xem (`GET /api/experts/portfolio/{expertId}`) hoặc xóa (`DELETE /api/experts/portfolio/{id}`) Portfolio *(không có API `PUT` sửa Portfolio)*.<br>3. *(Tùy chọn mở rộng)* Expert gọi `POST /api/ai/service-generator?prompt=...` (vai trò kỳ vọng: `EXPERT`) để AI sinh `ServiceGeneratorResponse` gồm 5 trường (`title`, `description`, `tags`, `suggestedPrice`, `deliveryDays`).<br>4. Expert tạo gói dịch vụ qua `POST /api/services` (`packageName`, `price > 0`, `deliveryDays > 0`), cập nhật qua `PUT /api/services/{id}` *(bắt buộc gửi đủ 3 trường)* hoặc xóa qua `DELETE /api/services/{id}`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Sai vai trò):** Tài khoản `CLIENT` gọi các API cập nhật hồ sơ/portfolio/service hoặc `/api/ai/service-generator` → trả HTTP `403 Forbidden`.<br>- **E2 (Không tồn tại / Vi phạm sở hữu):** Xóa Portfolio hoặc sửa/xóa ServicePackage với ID không tồn tại → trả HTTP `404 Not Found` (tra cứu bản ghi trước); ID tồn tại nhưng thuộc Expert khác → trả HTTP `403 Forbidden`.<br>- **E3 (Ngoại lệ AI Service Generator):** `prompt` rỗng → `400`; `AI_ENABLED=false` hoặc thiếu API key → `503 Service Unavailable`; lỗi mạng / lỗi parse JSON từ AI Provider → `422 Unprocessable Entity`. |
| **Business Rules liên quan** | `BR-06`, `BR-07`, `BR-23` |

### UC-07: Đăng tin tuyển dụng & Trợ lý AI tạo Job (`POST /api/jobs`, `/api/ai/job-assistant`)

*Bảng 3.5. Đặc tả chi tiết UC-07 — Quản lý tin tuyển dụng và AI Job Assistant.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-07` — Tạo, cập nhật, xóa JobPost kết hợp AI Job Assistant |
| **Tác nhân chính** | Client (phụ: Gemini AI Service) |
| **Tiền điều kiện** | Người dùng đã đăng nhập với vai trò `CLIENT`. |
| **Hậu điều kiện** | Bản ghi `job_posts` mới được tạo với trạng thái `OPEN`, gắn `client_id` của người tạo và ghi nhận sự kiện `JOB_CREATED`. |
| **Luồng sự kiện chính** | 1. *(Tùy chọn)* Client nhập yêu cầu sơ bộ và gọi `POST /api/ai/job-assistant?prompt=...` (vai trò kỳ vọng: `CLIENT`) để nhận bản nháp `JobAssistantResponse` gồm 5 trường (`title`, `description`, `skills`, `estimatedBudget`, `currency`).<br>2. Client hoàn thiện biểu mẫu và gửi `POST /api/jobs` gồm `title`, `description`, `budget > 0`, `deadline >= hôm nay` (`YYYY-MM-DD`), `requiredSkills`.<br>3. Hệ thống kiểm tra tính hợp lệ, lưu `JobPost` ở trạng thái `OPEN` và trả về `JobPostResponse`.<br>4. Client có thể cập nhật (`PUT /api/jobs/{id}`) khi công việc chưa ở trạng thái `IN_PROGRESS` hoặc xóa (`DELETE /api/jobs/{id}`). |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Dữ liệu biên sai):** `budget <= 0`, `deadline` thuộc quá khứ hoặc sai định dạng `YYYY-MM-DD`, trường bắt buộc để trống → trả HTTP `400 Bad Request`.<br>- **E2 (Cập nhật sai trạng thái):** Sửa Job đang `IN_PROGRESS` → trả HTTP `400 Bad Request` (`"Không thể cập nhật Job đang IN_PROGRESS"`).<br>- **E3 (Trái quyền sở hữu):** Client A sửa/xóa Job của Client B → trả HTTP `403 Forbidden`.<br>- **E4 (Xóa Job đang có ràng buộc):** Job đã phát sinh Proposal hoặc Project → hệ thống phải ngăn chặn xóa hoặc thông báo lỗi nghiệp vụ rõ ràng thay vì phát sinh lỗi hệ thống.<br>- **E5 (Ngoại lệ AI Job Assistant):** `prompt` rỗng → `400`; `AI_ENABLED=false` → `503`; lỗi gọi AI Provider / parse JSON → `422`. |
| **Business Rules liên quan** | `BR-08`, `BR-09`, `BR-23` |

### UC-08: Gợi ý Chuyên gia AI & Ghi nhận Phản hồi (`/api/ai/recommend-experts/{jobId}`)

*Bảng 3.6. Đặc tả chi tiết UC-08 — Gợi ý chuyên gia AI theo 5 tiêu chí.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-08` — Chạy thuật toán gợi ý chuyên gia AI và ghi nhận phản hồi |
| **Tác nhân chính** | Client (chủ sở hữu Job) hoặc Administrator |
| **Tiền điều kiện** | `JobPost` tồn tại trong CSDL; người gọi là chủ sở hữu Job hoặc `ADMIN`. |
| **Hậu điều kiện** | Danh sách các `Recommendation` đạt `matchScore >= 50.0` được lưu/cập nhật vào bảng `recommendations` và trả về theo thứ tự điểm giảm dần; ghi sự kiện `EXPERT_RECOMMENDED`. |
| **Luồng sự kiện chính** | 1. Client gọi `GET /api/ai/recommend-experts/{jobId}`.<br>2. Hệ thống xác minh quyền sở hữu Job và nạp hàng loạt hồ sơ toàn bộ `EXPERT`, điểm đánh giá trung bình, số dự án hoàn thành và số lượng Portfolio.<br>3. Với mỗi Expert, hệ thống tính 5 điểm thành phần (thang 0–100) và tổng điểm có trọng số: `30% Skill + 20% Rating + 20% SuccessRate + 15% Experience + 15% Portfolio`.<br>4. Hệ thống lọc các Expert có `matchScore >= 50.0`, lưu kết quả và trả về danh sách sắp xếp giảm dần theo `matchScore`.<br>5. Client có thể gửi phản hồi qua `POST /api/recommendations/feedback` (`recommended`, `hired`); nếu `hired = true`, hệ thống tự động đánh dấu `isAccepted = true` trên bản ghi gợi ý tương ứng. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Không tìm thấy Job / Expert):** `jobId` không tồn tại hoặc `expertId` không tồn tại ở `POST /api/recommendations/feedback` → trả HTTP `404 Not Found`.<br>- **E2 (Không có quyền):** Người dùng khác không phải chủ Job hay Admin gọi API → trả HTTP `403 Forbidden`.<br>- **E3 (Không có chuyên gia đạt ngưỡng):** Không có Expert nào đạt `>= 50.0` điểm → trả danh sách rỗng `[]` với HTTP `200`.<br>- **E4 (Tham số phân trang/sắp xếp không hợp lệ ở Admin):** `page < 0` hoặc `size <= 0` → HTTP `400`; `sortBy` phải thuộc các trường hợp lệ của `Recommendation` (mặc định `createdAt`, `matchScore`, `id`). |
| **Business Rules liên quan** | `BR-22` |

### UC-10: Gửi, Chấp nhận / Từ chối / Rút Proposal & Tạo Project (`/api/proposals/*`)

*Bảng 3.7. Đặc tả chi tiết UC-10 — Quy trình xử lý Proposal và tự động khởi tạo Project.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-10` — Nộp, xem xét và xử lý Proposal (Thuê chuyên gia) |
| **Tác nhân chính** | AI Expert (nộp/rút), Client (xem/chấp nhận/từ chối) |
| **Tiền điều kiện** | Job tồn tại ở trạng thái `OPEN`; Expert chưa nộp Proposal nào cho Job này. |
| **Hậu điều kiện** | Khi `accept`: Proposal chuyển sang `ACCEPTED`, Job chuyển sang `IN_PROGRESS`, một `Project` mới ở trạng thái `ACTIVE` được tự động tạo, cập nhật trạng thái gợi ý (`markAsAccepted`) và gửi thông báo tới Expert. |
| **Luồng sự kiện chính** | 1. Expert nộp Proposal qua `POST /api/proposals` (`jobId`, `bidAmount >= 0`, `duration >= 1`, `coverLetter`). Hệ thống tạo Proposal `PENDING` và thông báo cho Client.<br>2. Client xem danh sách Proposal của Job mình (`GET /api/proposals/job/{jobId}`).<br>3. Client chọn chấp nhận (`PUT /api/proposals/{id}/accept`): hệ thống xác nhận quyền chủ Job và trạng thái `PENDING`, chuyển Proposal → `ACCEPTED`, Job → `IN_PROGRESS`, tự động gọi `ProjectService.createProjectFromProposal()` tạo `Project` (`ACTIVE`, `startDate = hôm nay`, `endDate = job.deadline`) và thông báo cho Expert.<br>4. *(Nhánh thay thế)* Client từ chối (`PUT /api/proposals/{id}/reject`) → Proposal chuyển sang `REJECTED`; hoặc Expert rút lại trước khi được duyệt (`PUT /api/proposals/{id}/withdraw`) → Proposal chuyển sang `WITHDRAWN`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Job không mở):** Nộp Proposal khi Job không ở trạng thái `OPEN` → HTTP `422 Unprocessable Entity`.<br>- **E2 (Nộp trùng / Tự nộp):** Expert tự nộp cho Job do mình tạo (`403`) hoặc nộp lần thứ 2 cho cùng Job (`422`).<br>- **E3 (Chấp nhận trùng lặp):** Job đã có một Proposal `ACCEPTED` / đã chuyển `IN_PROGRESS` → từ chối chấp nhận thêm Proposal thứ hai bằng lỗi nghiệp vụ (HTTP `422`).<br>- **E4 (Sai quyền truy cập):** Người dùng không phải chủ Job hoặc tác giả Proposal không được xem/thao tác trên Proposal. |
| **Business Rules liên quan** | `BR-10`, `BR-11`, `BR-12` |

### UC-11: Quản lý không gian Dự án (`/api/projects/*`)

*Bảng 3.7a. Đặc tả chi tiết UC-11 — Xem, khởi tạo thủ công và cập nhật không gian Dự án.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-11` — Quản lý không gian Dự án (Project) |
| **Tác nhân chính** | Client, AI Expert, Administrator |
| **Tiền điều kiện** | Người dùng đã đăng nhập; khi tạo thủ công (`POST /api/projects`) cần có `Proposal` ở trạng thái `ACCEPTED`. |
| **Hậu điều kiện** | Trả về danh sách/chi tiết Project kèm Milestone hoặc cập nhật trạng thái/thời hạn Project (bởi Admin). |
| **Luồng sự kiện chính** | 1. Người dùng xem danh sách Project tham gia qua `GET /api/projects/me`, `GET /api/projects/client` (`CLIENT`), `GET /api/projects/expert` (`EXPERT`) và xem chi tiết qua `GET /api/projects/{id}`.<br>2. *(Trường hợp tạo thủ công)* Client gọi `POST /api/projects` (`CreateProjectRequest`: `proposalId`, `startDate >= hôm nay`, `endDate >= startDate`) → HTTP `201 Created`.<br>3. Admin gọi `PUT /api/projects/{id}` (`UpdateProjectRequest`) để cập nhật `startDate`, `endDate` (`@Future`) hoặc `status` (`ACTIVE`/`COMPLETED`/`CANCELLED`/`DISPUTED`). |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Không có quyền):** Người không thuộc Project (và không phải Admin) xem chi tiết Project, hoặc người không phải Admin gọi `PUT /api/projects/{id}` → HTTP `403 Forbidden`.<br>- **E2 (Dữ liệu sai):** `proposalId` không tồn tại / chưa `ACCEPTED` hoặc đã có Project cho Job đó → `404`/`422`; `endDate` không ở tương lai khi Admin cập nhật → `400`. |
| **Business Rules liên quan** | `BR-12`, `BR-18` |

### UC-12: Tạo & Cập nhật cột mốc dự án (`POST /api/milestones`, `PUT /api/milestones/{id}`, `GET /api/milestones/project/{projectId}`)

*Bảng 3.7b. Đặc tả chi tiết UC-12 — Tạo, xem và cập nhật Milestone của Dự án.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-12` — Tạo, xem và cập nhật cột mốc (Milestone) |
| **Tác nhân chính** | Client (tạo/sửa), AI Expert & Admin (xem) |
| **Tiền điều kiện** | Project tồn tại ở trạng thái `ACTIVE`; khi cập nhật Milestone, Milestone phải ở trạng thái `PENDING` hoặc `REJECTED`. |
| **Hậu điều kiện** | Milestone mới được lưu ở trạng thái `PENDING` (`201 Created`) hoặc được cập nhật thông tin (`200 OK`). |
| **Luồng sự kiện chính** | 1. Client chủ Project gọi `POST /api/milestones` (`projectId`, `title`, `description`, `amount > 0`, `dueDate` tương lai).<br>2. Thành viên Project xem danh sách Milestone qua `GET /api/milestones/project/{projectId}`.<br>3. Client chủ Project chỉnh sửa Milestone khi đang `PENDING` hoặc `REJECTED` qua `PUT /api/milestones/{id}` (`UpdateMilestoneRequest`). |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Sai trạng thái):** Project không `ACTIVE`, hoặc cập nhật Milestone đang `SUBMITTED`/`APPROVED`/`PAID` → từ chối (`400`/`422`).<br>- **E2 (Dữ liệu sai / Sai quyền):** `amount <= 0`, `dueDate` không ở tương lai (`400`); không phải Client chủ Project tạo/sửa (`403`). |
| **Business Rules liên quan** | `BR-13`, `BR-17` |

### UC-13: Tạo Milestone & Nạp tiền ký quỹ Escrow (`/api/milestones`, `/api/payments/deposit`)

*Bảng 3.8. Đặc tả chi tiết UC-13 — Tạo Milestone và nạp tiền ký quỹ Escrow.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-13` — Tạo cột mốc dự án và nạp tiền ký quỹ Escrow |
| **Tác nhân chính** | Client |
| **Tiền điều kiện** | Project tồn tại ở trạng thái `ACTIVE`; người thực hiện là Client chủ sở hữu Project. |
| **Hậu điều kiện** | Tạo mới bản ghi `Milestone` (`PENDING`), bản ghi `Payment` (`HELD`, `remainingAmount = amount`, `transactionRef = TXN-...`) và bản ghi `Transaction` (`DEPOSIT`). |
| **Luồng sự kiện chính** | 1. Client gọi `POST /api/milestones` với `projectId`, `title` (`<=255`), `description` (`<=3000`), `amount > 0`, `dueDate` (tương lai).<br>2. Hệ thống xác minh quyền chủ Project và trạng thái `ACTIVE`, lưu `Milestone` ở trạng thái `PENDING`.<br>3. Client gọi `POST /api/payments/deposit` với `projectId`, `milestoneId` (tùy chọn gắn với Milestone cụ thể) và `amount >= 0.01`.<br>4. Hệ thống khởi tạo `Payment` với `status = HELD`, `remainingAmount = amount`, lưu `Transaction` loại `DEPOSIT` và ghi sự kiện `PAYMENT_DEPOSITED`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Dữ liệu không hợp lệ):** `amount <= 0` hoặc `dueDate` không ở tương lai → HTTP `400 Bad Request`.<br>- **E2 (Project không hoạt động):** Project đang `COMPLETED`, `CANCELLED` hoặc `DISPUTED` → từ chối tạo Milestone.<br>- **E3 (Sai chủ sở hữu):** Client không phải chủ Project gọi tạo Milestone hoặc Deposit → HTTP `403 Forbidden`. |
| **Business Rules liên quan** | `BR-13`, `BR-16`, `BR-17` |

### UC-14: Tải tệp lên & Nộp sản phẩm bàn giao (`POST /api/files/upload`, `POST /api/deliveries`)

*Bảng 3.9. Đặc tả chi tiết UC-14 — Tải tệp đính kèm và nộp Delivery theo phiên bản.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-14` — Tải tệp đính kèm và nộp sản phẩm bàn giao cho Milestone |
| **Tác nhân chính** | AI Expert (được phân công cho Project) |
| **Tiền điều kiện** | Project ở trạng thái `ACTIVE`; Milestone ở trạng thái `PENDING` hoặc `REJECTED`. |
| **Hậu điều kiện** | Tệp vật lý được lưu an toàn trong thư mục `./uploads/` (gắn tiền tố UUID); tạo bản ghi `Delivery` với `version = version_trước + 1` và `status = SUBMITTED`; Milestone chuyển sang `SUBMITTED`. |
| **Luồng sự kiện chính** | 1. Expert tải tệp kết quả qua `POST /api/files/upload` (form-data: `file`, tùy chọn `projectId`).<br>2. `FileSecurityService` xác thực tệp không rỗng, kích thước `<= 10 MB`, phần mở rộng và MIME type thuộc 9 định dạng hợp lệ (`pdf, doc, docx, png, jpg, jpeg, zip, xlsx, xls`), chống tấn công *Path Traversal*.<br>3. Expert nộp bàn giao theo 1 trong 2 endpoint:<br>&nbsp;&nbsp;• `POST /api/deliveries` (`SubmitDeliveryRequest`: `milestoneId`, `fileUrl <= 1000`, `note <= 2000`) → trả **HTTP `201 Created`** (`DeliveryResponse`).<br>&nbsp;&nbsp;• `PUT /api/milestones/{id}/submit` (`SubmitMilestoneRequest`: `fileUrl <= 1000`, `note <= 5000`, ủy quyền sang `DeliveryService.submitDelivery`) → trả **HTTP `200 OK`** (`MilestoneResponse`).<br>4. Hệ thống khóa bản ghi Milestone (`findByIdForUpdate`), tính phiên bản kế tiếp (`v1`, `v2`...), lưu `Delivery` (`SUBMITTED`) và cập nhật Milestone sang `SUBMITTED`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Tệp không hợp lệ):** Tệp rỗng, vượt `10 MB`, sai phần mở rộng (VD `.exe`, `.sh`, `.js`) hoặc sai MIME type → HTTP `400 Bad Request`.<br>- **E2 (Sai người thực hiện):** Người dùng không phải Expert được gán cho Project nộp Delivery → HTTP `403 Forbidden`.<br>- **E3 (Sai trạng thái Milestone):** Milestone đang `SUBMITTED`, `APPROVED` hoặc `PAID` → từ chối nộp mới. |
| **Business Rules liên quan** | `BR-14`, `BR-15`, `BR-28` |

### UC-15: Nghiệm thu Milestone, Giải ngân Escrow & Hoàn thành Project

*Bảng 3.10. Đặc tả chi tiết UC-15 — Phê duyệt/Từ chối Milestone và giải ngân Escrow.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-15` — Nghiệm thu Milestone, giải ngân ký quỹ và tự động hoàn thành Project |
| **Tác nhân chính** | Client (chủ sở hữu Project) |
| **Tiền điều kiện** | Project đang `ACTIVE`; Milestone đang `SUBMITTED` (khi duyệt/từ chối) hoặc `APPROVED` và đã có `Payment (HELD)` gắn với Milestone (khi giải ngân). |
| **Hậu điều kiện** | Khi giải ngân thành công: `Payment` chuyển `RELEASED` (`remainingAmount = 0`), ghi `Transaction (RELEASE)`, `Milestone` chuyển `PAID`; nếu tất cả Milestone trong Project đều `PAID`, `Project` tự động chuyển sang `COMPLETED`. |
| **Luồng sự kiện chính** | 1. Client xem lịch sử bàn giao (`GET /api/deliveries/milestone/{id}`) và tải tệp (`GET /api/files/{id}`).<br>2. **Nhánh Phê duyệt:** Client gọi `PUT /api/milestones/{id}/approve` → Delivery mới nhất chuyển `APPROVED`, Milestone chuyển `APPROVED`.<br>3. Client gọi `PUT /api/milestones/{id}/release-payment` → Hệ thống tìm `Payment` gắn với Milestone, gọi `PaymentService.release()` chuyển Payment sang `RELEASED`, chuyển Milestone sang `PAID`.<br>4. Hệ thống kiểm tra toàn bộ Milestone của Project: nếu tất cả đã `PAID`, tự động chuyển `Project.status = COMPLETED` và ghi sự kiện `PROJECT_COMPLETED`.<br>5. **Nhánh Từ chối:** Client gọi `PUT /api/milestones/{id}/reject?reason=...` → Delivery mới nhất và Milestone chuyển sang `REJECTED` kèm lý do để Expert chỉnh sửa và nộp phiên bản `v+1`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Thiếu tiền ký quỹ):** Gọi `release-payment` khi chưa nạp Escrow cho Milestone → từ chối với thông báo yêu cầu Deposit trước.<br>- **E2 (Chưa phê duyệt):** Gọi giải ngân khi Milestone chưa `APPROVED` → HTTP `400` / `422`.<br>- **E3 (Xung đột đồng thời):** Hai request giải ngân chạy cùng lúc trên cùng một `Payment` → cơ chế `@Version` (Optimistic Locking) chặn request thứ hai với HTTP `409 Conflict`. |
| **Business Rules liên quan** | `BR-14`, `BR-16`, `BR-18`, `BR-19` |

### UC-17: Trò chuyện thời gian thực qua WebSocket STOMP (`/ws`, `/app/chat.send`)

*Bảng 3.11. Đặc tả chi tiết UC-17 — Trò chuyện thời gian thực trong dự án.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-17` — Giao tiếp thời gian thực WebSocket STOMP trong không gian dự án |
| **Tác nhân chính** | Client, AI Expert (thành viên Project) |
| **Tiền điều kiện** | Hai bên thuộc cùng một Project và đã có JWT Access Token hợp lệ. |
| **Hậu điều kiện** | Tin nhắn được lưu bền vững vào bảng `messages` và phát tức thời tới các thuê bao trên kênh `/topic/projects/{projectId}`. |
| **Luồng sự kiện chính** | 1. Frontend tải lịch sử tin nhắn qua `GET /api/messages/project/{projectId}`.<br>2. Client thiết lập kết nối SockJS/STOMP tới `/ws` kèm header `Authorization: Bearer <token>` ở frame `CONNECT`.<br>3. `JwtHandshakeChannelInterceptor` xác thực JWT và gắn `Principal` vào phiên WebSocket.<br>4. Người dùng đăng ký (*SUBSCRIBE*) kênh `/topic/projects/{projectId}` và gửi thông điệp tới `/app/chat.send`.<br>5. `ChatWebSocketController` đọc `Principal`, kiểm tra tư cách thành viên Project, lưu `Message` vào CSDL và broadcast `MessageResponse` tới `/topic/projects/{projectId}`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Thiếu/Sai JWT):** Frame `CONNECT` không có JWT hợp lệ → từ chối bắt tay WebSocket.<br>- **E2 (Trái quyền truy cập phòng chat):** Người dùng không phải Client/Expert của Project yêu cầu xem lịch sử, subscribe hoặc gửi tin nhắn vào Project → từ chối truy cập. |
| **Business Rules liên quan** | `BR-27` |

### UC-19: Yêu cầu & Phê duyệt Rút tiền (`POST /api/withdrawals`, `/api/admin/payments/withdrawals/{id}/approve`)

*Bảng 3.12. Đặc tả chi tiết UC-19 — Quy trình rút tiền của Chuyên gia AI.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-19` — Tạo yêu cầu rút tiền và Admin phê duyệt |
| **Tác nhân chính** | AI Expert (tạo yêu cầu), Administrator (phê duyệt) |
| **Tiền điều kiện** | Expert có số dư khả dụng (tổng các khoản Payment `RELEASED` trừ tổng các khoản Withdrawal `PENDING`/`APPROVED`) lớn hơn hoặc bằng số tiền muốn rút. |
| **Hậu điều kiện** | Yêu cầu rút tiền chuyển từ `PENDING` sang `APPROVED`, cập nhật `processedAt` và ghi nhận giao dịch `WITHDRAWAL`. |
| **Luồng sự kiện chính** | 1. Expert gọi `POST /api/withdrawals` với `amount >= 0.01`.<br>2. Hệ thống kiểm tra số dư khả dụng của Expert, tạo bản ghi `Withdrawal` trạng thái `PENDING` và ghi nhận sự kiện `WITHDRAWAL_REQUESTED`.<br>3. Admin xem danh sách chờ duyệt qua `GET /api/admin/payments/withdrawals?status=PENDING`.<br>4. Admin phê duyệt qua `PUT /api/admin/payments/withdrawals/{id}/approve`: hệ thống chuyển trạng thái sang `APPROVED`, ghi `processedAt`, tạo giao dịch `WITHDRAWAL` và sự kiện `WITHDRAWAL_APPROVED`. |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Vượt số dư khả dụng):** `amount` lớn hơn số dư khả dụng → từ chối yêu cầu (HTTP `400` / `422`).<br>- **E2 (Duyệt lại yêu cầu đã xử lý):** Admin duyệt Withdrawal không ở trạng thái `PENDING` → từ chối. |
| **Business Rules liên quan** | `BR-20`, `BR-21` |

### UC-21 & UC-22/23: Đánh giá chéo sau Dự án & Xử lý Tranh chấp

*Bảng 3.13. Đặc tả chi tiết UC-21/22/23 — Đánh giá chéo và giải quyết tranh chấp.*

| Thành phần | Nội dung đặc tả |
|---|---|
| **Mã & Tên UC** | `UC-21` (Đánh giá chéo) & `UC-22 / UC-23` (Mở và Phân xử Tranh chấp) |
| **Tác nhân chính** | Client, AI Expert, Administrator |
| **Tiền điều kiện** | Với Review: Project đạt `COMPLETED`, người đánh giá thuộc Project và chưa đánh giá Project này. Với Dispute: người mở thuộc Project và Project chưa có Dispute nào đang `OPEN`/`IN_REVIEW`. |
| **Hậu điều kiện** | Review lưu vào bảng `reviews` (1–5 sao). Dispute sau phân xử chuyển sang `RESOLVED` (kèm hoàn tiền Escrow `REFUNDED` nếu có) hoặc `REJECTED`, cập nhật `resolvedAt` và ghi `DISPUTE_RESOLVED`. |
| **Luồng sự kiện chính** | **Phần A — Đánh giá chéo (`POST /api/reviews`):**<br>1. Client hoặc Expert gửi `projectId`, `revieweeId`, `rating` (1–5), `comment`, `type`.<br>2. Hệ thống xác minh 5 quy tắc: Project `COMPLETED`, Reviewer thuộc Project, chưa từng review Project này, không tự review bản thân, Reviewee thuộc Project.<br>3. Lưu Review và cập nhật dữ liệu đánh giá phục vụ thuật toán gợi ý.<br>**Phần B — Tranh chấp (`/api/disputes/*`):**<br>1. Client hoặc Expert mở tranh chấp qua `POST /api/disputes` (`projectId`, `reason`) → tạo `Dispute (OPEN)`.<br>2. Các bên bổ sung bằng chứng (`POST /api/disputes/{id}/evidence`, chỉ khi `OPEN`) và trao đổi (`POST /api/disputes/{id}/messages`, khi `OPEN`/`IN_REVIEW`).<br>3. Admin kiểm tra hồ sơ và gọi `PUT /api/disputes/{id}/resolve` chọn `RESOLVED` hoặc `REJECTED` kèm `resolution` (và tùy chọn `paymentId`, `refundAmount > 0` để hoàn tiền Escrow). |
| **Luồng thay thế / Ngoại lệ** | - **E1 (Review sai điều kiện — theo thứ tự kiểm tra):** `rating` ngoài `[1..5]` hoặc thiếu trường (`400`); Project hoặc Reviewee không tồn tại (`404`); Project chưa `COMPLETED` (`400`); người gửi không thuộc Project (`403`); đã review Project này rồi (`422`); tự review chính mình hoặc Reviewee có tồn tại nhưng ngoài Project (`403`); `type` ngược chiều vai trò (`400`/`422`).<br>- **E2 (Mở trùng Dispute):** Project đang có Dispute `OPEN`/`IN_REVIEW` → HTTP `422`.<br>- **E3 (Phân xử sai tham số):** Có `refundAmount > 0` nhưng thiếu `paymentId` hoặc `paymentId` không thuộc Project tranh chấp hoặc vượt số tiền Payment `HELD` → HTTP `400`.<br>- **E4 (Thao tác sau khi đóng):** Thêm bằng chứng/tin nhắn hoặc giải quyết lại Dispute đã `RESOLVED`/`REJECTED` → HTTP `422`. |
| **Business Rules liên quan** | `BR-24`, `BR-25`, `BR-26` |

## 3.4. Sơ đồ luồng hoạt động (Activity Diagrams)

Để trực quan hóa tương tác liên tầng giữa các vai trò trong các luồng nghiệp vụ trọng tâm, Hình 3.5, Hình 3.6 và Hình 3.7 trình bày 03 sơ đồ hoạt động (*UML Activity Diagram with Swimlanes*) cho các Main Flow 2, 3 và 4.

![Hình 3.5. Sơ đồ hoạt động luồng Tuyển dụng, Gợi ý AI và Thuê Chuyên gia.](diagrams/fig_3_5_activity_hiring.png)

*Hình 3.5. Sơ đồ hoạt động — Main Flow 2: Đăng tin, Gợi ý Chuyên gia AI và Thuê Chuyên gia (Hiring Workflow).*

![Hình 3.6. Sơ đồ hoạt động luồng Thực thi Dự án, Bàn giao Milestone và Thanh toán Escrow.](diagrams/fig_3_6_activity_execution_escrow.png)

*Hình 3.6. Sơ đồ hoạt động — Main Flow 3: Thực thi Dự án, Bàn giao Milestone và Thanh toán Escrow.*

![Hình 3.7. Sơ đồ hoạt động luồng Đánh giá sau Dự án và Giải quyết Tranh chấp.](diagrams/fig_3_7_activity_dispute.png)

*Hình 3.7. Sơ đồ hoạt động — Main Flow 4: Đánh giá sau Dự án và Giải quyết Tranh chấp.*

---

# CHƯƠNG 4: ĐẶC TẢ YÊU CẦU CHỨC NĂNG & PHI CHỨC NĂNG

## 4.1. Yêu cầu chức năng chi tiết & Miền dữ liệu đầu vào (EP / BVA Reference)

Bảng 4.1 tổng hợp 12 nhóm yêu cầu chức năng (`FR-01` đến `FR-12`) gắn liền với các ràng buộc kiểm tra đầu vào thực tế từ tầng DTO (`@Valid`), đóng vai trò tài liệu tham chiếu trực tiếp để thiết kế ca kiểm thử theo kỹ thuật **Phân vùng tương đương (EP)** và **Phân tích giá trị biên (BVA)**.

*Bảng 4.1. Đặc tả yêu cầu chức năng và ràng buộc miền dữ liệu đầu vào (FR-01 đến FR-12).*

| Mã FR | Phân hệ chức năng | Đầu vào chính & Ràng buộc miền giá trị (Validation / BVA) | Xử lý & Kết quả đầu ra kỳ vọng |
|---|---|---|---|
| **FR-01** | Đăng ký & Xác thực tài khoản | - `fullName`: bắt buộc, không rỗng.<br>- `email`: bắt buộc, đúng chuẩn email, duy nhất.<br>- `password` / `newPassword`: bắt buộc, độ dài `>= 6` ký tự (biên: `5` không hợp lệ, `6` hợp lệ; DTO baseline chưa khai báo giới hạn `max`).<br>- `role`: chỉ nhận `CLIENT` hoặc `EXPERT`.<br>- `rememberMe`: boolean (tùy chọn). | Mã hóa BCrypt, tạo `User` (+ `ExpertProfile` nếu `EXPERT`), phát hành JWT (24h) + Refresh Token (24h/30d), khóa tạm 15 phút sau 5 lần sai mật khẩu, hỗ trợ khôi phục mật khẩu bằng token 15 phút dùng 1 lần. |
| **FR-02** | Hồ sơ Chuyên gia & Portfolio | - `UpdateExpertProfileRequest`: `fullName` (`@NotBlank`, `2..50` ký tự — biên `1`, `2`, `50`, `51`; chuỗi toàn khoảng trắng không hợp lệ), `title` (`@NotBlank`), `skills` (`@NotBlank`), `experienceYears` (`@NotNull`, `@PositiveOrZero`, `>= 0`), `hourlyRate` (`@NotNull`, `@PositiveOrZero`, `>= 0`, `decimal(15,2)`).<br>- `CreatePortfolioRequest`: `projectName` (`@NotBlank`, `<= 100` ký tự), `description` (`@NotBlank`), `projectUrl` (tùy chọn).<br>- Tìm kiếm (`GET /api/experts/search`): query params `skill`, `minRating`, `minExperience` *(lưu ý Baseline chưa lọc `minRating` — xem `KI-29`; lưu ý `expertId` trên Portfolio là `users.id`, khác `expert_profiles.id`)*. | Cập nhật hồ sơ chuyên gia và quản lý Portfolio cá nhân (tạo, xem, xóa); hỗ trợ tìm kiếm chuyên gia theo `skill` và `experienceYears >= minExperience`. |
| **FR-03** | Gói dịch vụ AI (`ServicePackage`) | - `CreateServicePackageRequest` & `UpdateServicePackageRequest` (`PUT` bắt buộc gửi lại đủ 3 trường): `packageName` (`@NotBlank`), `price` (`@NotNull`, `> 0` — `@Positive`, biên `0` không hợp lệ, `0.01` hợp lệ), `deliveryDays` (`@NotNull`, số nguyên `> 0`, biên `0` không hợp lệ, `1` hợp lệ). | Expert tạo/sửa/xóa gói dịch vụ của mình; mặc định `active = true`; Admin có quyền duyệt (`approve`), ẩn (`hide`) hoặc xóa. |
| **FR-04** | Quản lý Công việc (`JobPost`) | - `title`, `description`, `requiredSkills`: bắt buộc, không rỗng *(cột `title`/`required_skills` DB dài `255` ký tự; DTO baseline chưa có `@Size(max=255)`)*.<br>- `budget`: bắt buộc, `> 0` (`@DecimalMin(0.0, inclusive=false)`).<br>- `deadline` / `deadlineBefore`: định dạng ISO `YYYY-MM-DD`; `deadline >= ngày hiện tại` (`@FutureOrPresent`).<br>- Tìm kiếm (`GET /api/jobs/search`): `keyword` (đối khớp không phân biệt hoa thường chỉ trên `title`), `skills`, `minBudget`, `maxBudget` *(nếu `minBudget > maxBudget` trả `[]`)*, `status`, `deadlineBefore`; phân trang `GET /api/jobs`: `page >= 0`, `size >= 1`. | Tạo Job ở trạng thái `OPEN`; `GET /api/jobs` phân trang, `GET /api/jobs/search` trả `List` không phân trang; `JobController` trả trực tiếp DTO/`PageResponse`/`204` (không bọc `ApiResponse`); chặn sửa Job `IN_PROGRESS`; kiểm tra quyền sở hữu khi sửa/xóa. |
| **FR-05** | Đề xuất dự thầu (`Proposal`) | - `jobId`: bắt buộc.<br>- `bidAmount`: bắt buộc, `>= 0` (`@Min(0)` — đã chốt giữ biên `>= 0`).<br>- `duration`: bắt buộc, số nguyên `>= 1` (`@Min(1)`, đơn vị ngày; lưu DB nhưng `ProposalResponseDTO` baseline chưa trả về trường này).<br>- `coverLetter`: bắt buộc, không rỗng.<br>- Phân trang (`GET /api/proposals/job/{jobId}`): `page >= 0`, `size >= 1`. | Chuyên gia nộp Proposal cho Job `OPEN` (tối đa 1 Proposal/Expert/Job); Client Accept/Reject hoặc Expert Withdraw khi `PENDING`; Accept tự động tạo `Project (ACTIVE)` và gửi thông báo. |
| **FR-06** | Trợ lý AI & Gợi ý Chuyên gia | - AI Assistant: query param `prompt` bắt buộc, không rỗng (`@NotBlank`); hỗ trợ `gemini`/`openai`/`ollama` (mặc định `gemini`).<br>- Recommendation: `jobId` tồn tại; Feedback yêu cầu `jobId`, `expertId` (tồn tại — `404` nếu không thấy, cần role `EXPERT`), `recommended`, `hired`.<br>- Admin Recommendation: `page >= 0`, `size >= 1`, `sortBy` thuộc trường hợp lệ của `Recommendation` (VD `createdAt`, `matchScore`, `id`). | AI Assistant trả `JobAssistantResponse` (5 trường gồm `currency`) hoặc `ServiceGeneratorResponse` (5 trường); ngoại lệ `400` (rỗng `prompt`), `422` (lỗi provider/JSON), `503` (tắt AI). Recommendation chạy rule-based 5 tiêu chí lọc `matchScore >= 50.0` và tính 7 chỉ số Analytics RQ1 cho Admin. |
| **FR-07** | Dự án, Cột mốc & Bàn giao | - `CreateProjectRequest`: `proposalId` bắt buộc, `startDate >= hôm nay`, `endDate >= startDate` *(lưu ý DTO baseline chưa gắn `@NotNull` cho `endDate` — xem `KI-17`)*.<br>- `UpdateProjectRequest` (Admin): `endDate` yêu cầu `@Future`, tùy chọn `startDate`, `status`.<br>- `Create/UpdateMilestoneRequest`: `title` (`1..255`), `description` (`1..3000`), `amount > 0`, `dueDate > hôm nay` (`@Future`).<br>- Bàn giao: `POST /api/deliveries` (`fileUrl 1..1000`, `note 0..2000` → `201 Created`, `DeliveryResponse`) hoặc `PUT /api/milestones/{id}/submit` (`fileUrl 1..1000`, `note 0..5000` → `200 OK`, `MilestoneResponse`).<br>- Lý do từ chối Milestone (`reason`): bắt buộc, `1..1000` ký tự. | Quản lý vòng đời Project & Milestone; tự động tăng số phiên bản `Delivery` (`v1, v2...`) mỗi lần nộp/nộp lại; tự động hoàn thành Project khi 100% Milestone đã `PAID`. |
| **FR-08** | Lưu trữ & Bảo mật Tệp (`Attachment`) | - `file`: multipart không rỗng, dung lượng `1 byte .. 10,485,760 bytes` (`10 MB`, tối đa request `15 MB`).<br>- Phần mở rộng & MIME hợp lệ: `pdf, doc, docx, png, jpg, jpeg, zip, xlsx, xls`. | Xác thực định dạng + MIME + chống *Path Traversal*, gắn tiền tố UUID lưu tại `./uploads/`; kiểm tra quyền thành viên Project khi tải xuống và quyền sở hữu khi xóa. |
| **FR-09** | Thanh toán Escrow & Rút tiền | - `DepositRequest`: `projectId` bắt buộc, `milestoneId` tùy chọn, `amount >= 0.01`.<br>- `ReleaseRequest`: `paymentId` bắt buộc.<br>- `RefundRequest`: `amount >= 0.01` và `<= payment.amount`, `reason` bắt buộc.<br>- `WithdrawalRequest`: `amount >= 0.01` và `<= số dư khả dụng`. | Giữ tiền `HELD`, giải ngân `RELEASED` khi Milestone `APPROVED`, hoàn tiền `REFUNDED` bởi Admin; mọi biến động đều sinh bản ghi `Transaction` bất biến; kiểm soát đồng thời bằng `@Version`. |
| **FR-10** | Chat Realtime & Thông báo | - WebSocket (`ChatMessageRequest`): `projectId`, `receiverId` (tồn tại và thuộc Project), `content` không rỗng *(lưu ý Baseline chưa gắn `@Valid` — xem `KI-24`)*, xác thực JWT tại frame `CONNECT`.<br>- Notification: đánh dấu đã đọc theo `id`. | Lưu `Message` vào DB và broadcast thời gian thực tới `/topic/projects/{projectId}`; tự động phát `Notification` cho các sự kiện Proposal/Dự án. |
| **FR-11** | Đánh giá chéo & Tranh chấp | - `ReviewRequest`: `projectId`, `revieweeId` (`users.id`), `rating` nguyên trong `[1..5]` (biên: `0`, `1`, `5`, `6`), `type` (`CLIENT_TO_EXPERT` / `EXPERT_TO_CLIENT` — khớp chiều vai trò người gửi; *lưu ý Baseline khai báo sai chính tả `EXPERT_TO_cLIENT`, xem `KI-30`*), `comment` tùy chọn.<br>- `CreateDisputeRequest`: `projectId`, `reason` bắt buộc.<br>- `DisputeResolveRequest`: `status` thuộc `{RESOLVED, REJECTED}`, `resolution` bắt buộc; nếu `refundAmount > 0` thì bắt buộc `paymentId`. | Kiểm tra đủ 5 điều kiện Review cùng chiều vai trò `type`; giới hạn tối đa 1 Dispute mở trên mỗi Project; cho phép bổ sung bằng chứng (`OPEN`) và tin nhắn (`OPEN`/`IN_REVIEW`); hỗ trợ hoàn tiền Escrow khi Admin phân xử. |
| **FR-12** | Quản trị, Thống kê & Kiểm toán | - Phân trang (`page >= 0`, `size > 0`): `/api/admin/users` lọc `keyword`, `role` *(không có param `status`, `UserSummaryResponse` không trả `status`)*; `/api/admin/jobs` & `/api/admin/projects` chỉ nhận `page`, `size`; `/api/admin/audit-logs` lọc `email`, `action`.<br>- `EmailTestRequest`: `to` (email hợp lệ), `subject`, `body` bắt buộc. | Quản lý Ban/Unban User, kiểm duyệt Marketplace; Dashboard KPI gồm `totalUsers`, `activeJobs`, `projectSuccessRate` (`PROJECT_COMPLETED / tổng Project * 100`, làm tròn 2 chữ số), `proposalAcceptanceRate` (`PROPOSAL_ACCEPTED / tổng Proposal * 100`) *(không có trường `openDisputes`; `topSkillsDemanded`, `aiPromptAcceptanceRate`, `totalAiPromptsServiceGenerator` hiện rỗng/0)*; báo cáo 6 tháng, truy xuất `AuditLog` và kiểm thử Email. |

## 4.2. Sơ đồ & Bảng chuyển đổi trạng thái (State Transition Testing Reference)

Toàn bộ 07 thực thể có vòng đời trạng thái phức tạp trong AITasker được mô hình hóa riêng biệt bằng 07 sơ đồ máy trạng thái chuẩn UML 2.5 từ Hình 4.1 đến Hình 4.7, thể hiện đầy đủ các hành vi nội tại (`entry / do / exit`), điều kiện chuyển tiếp (`event [guard] / action`) và chuyển tiếp tự thân (*self-transitions*).

![Hình 4.1. Sơ đồ chuyển đổi trạng thái của JobPost (JobStatus).](diagrams/fig_4_1_state_jobpost.png)

*Hình 4.1. Sơ đồ chuyển đổi trạng thái (UML State Machine) của JobPost (JobStatus).*

![Hình 4.2. Sơ đồ chuyển đổi trạng thái của Proposal (ProposalStatus).](diagrams/fig_4_2_state_proposal.png)

*Hình 4.2. Sơ đồ chuyển đổi trạng thái (UML State Machine) của Proposal (ProposalStatus).*

![Hình 4.3. Sơ đồ chuyển đổi trạng thái của Project (ProjectStatus).](diagrams/fig_4_3_state_project.png)

*Hình 4.3. Sơ đồ chuyển đổi trạng thái (UML State Machine) của Project (ProjectStatus).*

![Hình 4.4. Sơ đồ chuyển đổi trạng thái của Milestone (MilestoneStatus).](diagrams/fig_4_4_state_milestone.png)

*Hình 4.4. Sơ đồ chuyển đổi trạng thái (UML State Machine) của Milestone (MilestoneStatus).*

![Hình 4.5. Sơ đồ chuyển đổi trạng thái của Payment / Escrow (PaymentStatus).](diagrams/fig_4_5_state_payment_escrow.png)

*Hình 4.5. Sơ đồ chuyển đổi trạng thái (UML State Machine) của Payment / Escrow (PaymentStatus).*

![Hình 4.6. Sơ đồ chuyển đổi trạng thái của Withdrawal (WithdrawalStatus).](diagrams/fig_4_6_state_withdrawal.png)

*Hình 4.6. Sơ đồ chuyển đổi trạng thái (UML State Machine) của Withdrawal (WithdrawalStatus).*

![Hình 4.7. Sơ đồ chuyển đổi trạng thái của Dispute (DisputeStatus).](diagrams/fig_4_7_state_dispute.png)

*Hình 4.7. Sơ đồ chuyển đổi trạng thái (UML State Machine) của Dispute (DisputeStatus).*

Bảng 4.2 cụ thể hóa các chuyển đổi hợp lệ và chuyển đổi bị cấm làm cơ sở trực tiếp cho kỹ thuật **State Transition Testing** (bao gồm kiểm thử chuyển đổi hợp lệ *0-switch / 1-switch* và kiểm thử chuyển đổi không hợp lệ *Invalid Transitions*).

*Bảng 4.2. Bảng chuyển đổi trạng thái chi tiết của 7 thực thể nghiệp vụ.*

| Thực thể | Trạng thái hiện tại | Sự kiện / Hành động kích hoạt | Điều kiện bảo vệ (*Guard*) / Tác nhân | Trạng thái kế tiếp | Chuyển đổi KHÔNG hợp lệ (cần test Negative) |
|---|---|---|---|---|---|
| **JobPost** | `[Start]` | `POST /api/jobs` | Client đăng hợp lệ | `OPEN` | Cập nhật khi `IN_PROGRESS` |
| **JobPost** | `OPEN` | `PUT /api/proposals/{id}/accept` | Client chủ Job chấp nhận 1 Proposal | `IN_PROGRESS` | Nộp thêm Proposal khi đã `IN_PROGRESS`/`CLOSED`/`CANCELLED` |
| **JobPost** | `IN_PROGRESS` / `OPEN` | Hoàn thành dự án / Hủy Job *(mới khai báo enum, chưa có API/luồng chuyển đổi ở Baseline v1.0)* | Hệ thống / Admin | `CLOSED` / `CANCELLED` | Chuyển ngược từ `CLOSED`/`CANCELLED` về `OPEN` |
| **Proposal** | `[Start]` | `POST /api/proposals` | Expert, Job đang `OPEN`, chưa nộp trước đó | `PENDING` | Expert nộp lần 2 cho cùng Job |
| **Proposal** | `PENDING` | `accept` / `reject` / `withdraw` | Client chủ Job (`accept`/`reject`); Expert (`withdraw`) | `ACCEPTED` / `REJECTED` / `WITHDRAWN` | Accept/Reject/Withdraw khi đã khác `PENDING` |
| **Project** | `[Start]` | Proposal được `ACCEPTED` | Tự động (hoặc `POST /api/projects`) | `ACTIVE` | Tạo 2 Project cho cùng 1 Proposal/Job |
| **Project** | `ACTIVE` | Tất cả Milestone đều `PAID` | Tự động sau `release-payment` cuối cùng | `COMPLETED` | Gửi Review khi chưa `COMPLETED` |
| **Project** | `ACTIVE` | Mở Dispute / Admin cập nhật `PUT /api/projects/{id}` *(chưa có luồng gán tự động `DISPUTED`/`CANCELLED` ở Baseline v1.0)* | Thành viên Project / Admin | `DISPUTED` / `CANCELLED` | Tạo/nộp/duyệt Milestone khi không phải `ACTIVE` |
| **Milestone** | `[Start]` | `POST /api/milestones` | Client chủ Project, Project `ACTIVE` | `PENDING` | Tạo Milestone khi Project không `ACTIVE` |
| **Milestone** | `PENDING` hoặc `REJECTED` | `POST /api/deliveries` hoặc `PUT .../submit` | Expert của Project | `SUBMITTED` | Approve/Reject/Release trực tiếp từ `PENDING` |
| **Milestone** | `SUBMITTED` | `PUT .../approve` / `PUT .../reject` | Client chủ Project (`reject` kèm `reason`) | `APPROVED` / `REJECTED` | Submit đè khi đang `SUBMITTED` hoặc đã `APPROVED`/`PAID` |
| **Milestone** | `APPROVED` | `PUT .../release-payment` | Client chủ Project, có Escrow `HELD` | `PAID` | Cập nhật hoặc giải ngân lại Milestone đã `PAID` |
| **Payment** | `[Start]` | `POST /api/payments/deposit` | Client chủ Project, `amount >= 0.01` | `HELD` | Release/Refund trên Payment đã `RELEASED` hoặc `REFUNDED` |
| **Payment** | `HELD` | `PUT /api/payments/release` (hoặc qua Milestone) | Client chủ Project; Milestone gắn kèm phải `APPROVED` | `RELEASED` | Release khi Milestone chưa `APPROVED` |
| **Payment** | `HELD` | `PUT /api/payments/{id}/refund` | Admin, `0 < amount <= payment.amount` | `REFUNDED` | Client/Expert tự gọi Refund (`403`); hoàn vượt số tiền `HELD` |
| **Withdrawal** | `[Start]` | `POST /api/withdrawals` | Expert, `0.01 <= amount <= số dư khả dụng` | `PENDING` | Rút vượt số dư khả dụng |
| **Withdrawal** | `PENDING` | `PUT /api/admin/payments/withdrawals/{id}/approve` *(nhánh từ chối `REJECTED` trên Hình 4.6 chưa có endpoint ở Baseline v1.0)* | Admin | `APPROVED` | Duyệt lại yêu cầu đã `APPROVED`/`REJECTED` |
| **Dispute** | `[Start]` | `POST /api/disputes` | Client/Expert của Project, chưa có Dispute mở | `OPEN` | Mở Dispute thứ 2 khi đang có Dispute `OPEN`/`IN_REVIEW` |
| **Dispute** | `OPEN` | Bổ sung Evidence / Nhắn tin / Chuyển xem xét | Thành viên Project / Admin | `OPEN` / `IN_REVIEW` | Thêm Evidence khi không còn `OPEN` |
| **Dispute** | `OPEN` / `IN_REVIEW` | `PUT /api/disputes/{id}/resolve` | Admin (`status` = `RESOLVED` hoặc `REJECTED`) | `RESOLVED` / `REJECTED` | Gửi tin nhắn hoặc phân xử lại Dispute đã `RESOLVED`/`REJECTED` |

## 4.3. Quy tắc nghiệp vụ (Business Rules)

Hệ thống áp dụng 28 quy tắc nghiệp vụ cốt lõi (`BR-01` đến `BR-28`) làm chuẩn đối chiếu (*Test Oracle*) và làm đầu vào trực tiếp để xây dựng **Bảng quyết định (*Decision Table*)**, được định nghĩa chi tiết tại Bảng 4.3.

*Bảng 4.3. Danh mục Quy tắc nghiệp vụ của hệ thống AITasker (BR-01 đến BR-28).*

| Mã BR | Phân hệ | Định nghĩa quy tắc nghiệp vụ |
|---|---|---|
| **BR-01** | Auth | Mỗi địa chỉ email chỉ gắn với duy nhất 01 tài khoản trên toàn hệ thống. |
| **BR-02** | Auth | API đăng ký công khai chỉ cho phép tạo vai trò `CLIENT` hoặc `EXPERT`; không cho phép tự đăng ký `ADMIN`. Khi đăng ký `EXPERT`, hệ thống tự động tạo `ExpertProfile` đi kèm. |
| **BR-03** | Auth / Security | Tài khoản có trạng thái `BANNED` hoặc `SUSPENDED` không được phép đăng nhập và không được phép truy cập các API nghiệp vụ bằng token đã cấp trước đó. |
| **BR-04** | Auth / Security | Đăng nhập sai mật khẩu hoặc email không tồn tại liên tiếp `>= 5` lần sẽ kích hoạt khóa tạm thời trong `15 phút` theo cả email lẫn địa chỉ IP. |
| **BR-05** | Auth / Security | Token đặt lại mật khẩu có hiệu lực `15 phút` và chỉ được sử dụng duy nhất 01 lần (`used = true`); API `forgot-password` không tiết lộ sự tồn tại của email để chống dò tài khoản. |
| **BR-06** | Expert | Chỉ người dùng vai trò `EXPERT` mới được cập nhật hồ sơ chuyên gia và thêm/xóa Portfolio của chính mình. |
| **BR-07** | Service | Chỉ `EXPERT` chủ sở hữu mới được sửa/xóa `ServicePackage` của mình; giá gói và số ngày bàn giao bắt buộc dương (`> 0`). |
| **BR-08** | Job | Chỉ `CLIENT` chủ sở hữu Job mới được sửa hoặc xóa Job qua `PUT/DELETE /api/jobs/{id}` (`ADMIN` xóa Job vi phạm qua `DELETE /api/admin/jobs/{id}`); không được sửa nội dung Job đã chuyển sang trạng thái `IN_PROGRESS`. |
| **BR-09** | Job | Không được phép xóa đột ngột một Job đã có Project hoạt động hoặc ràng buộc tài chính mà không xử lý toàn vẹn dữ liệu (trả lỗi nghiệp vụ rõ ràng thay vì lỗi máy chủ `500`). |
| **BR-10** | Proposal | Chỉ người dùng vai trò `EXPERT` mới được gửi Proposal cho Job đang `OPEN`; không được tự gửi Proposal cho Job do chính mình tạo và mỗi Expert chỉ được gửi tối đa 01 Proposal cho mỗi Job. |
| **BR-11** | Proposal | Danh sách Proposal của một Job và chi tiết Proposal chỉ được hiển thị cho Client chủ Job, Expert nộp Proposal đó hoặc Admin (bảo vệ tính riêng tư giá thầu). |
| **BR-12** | Proposal / Project | Mỗi Job chỉ được chấp nhận tối đa 01 Proposal duy nhất. Khi chấp nhận Proposal `PENDING`, Proposal chuyển `ACCEPTED`, Job chuyển `IN_PROGRESS` và hệ thống tự động tạo duy nhất 01 `Project` ở trạng thái `ACTIVE`. |
| **BR-13** | Milestone | Chỉ Client chủ sở hữu Project đang `ACTIVE` mới được tạo Milestone và cập nhật Milestone (khi Milestone ở trạng thái `PENDING` hoặc `REJECTED`). |
| **BR-14** | Delivery | Chỉ Expert được gán cho Project đang `ACTIVE` mới được nộp bàn giao cho Milestone đang `PENDING` hoặc `REJECTED`; mỗi lần nộp tự động tăng chỉ số `version` (`1, 2, 3...`). |
| **BR-15** | Milestone | Chỉ Client chủ Project mới được phê duyệt hoặc từ chối Milestone đang `SUBMITTED`; hành động từ chối bắt buộc kèm lý do không rỗng (`<= 1000` ký tự). |
| **BR-16** | Escrow | Tiền ký quỹ (`Payment`) khi nạp (`DEPOSIT`) ở trạng thái `HELD` với `remainingAmount = amount`. Giải ngân (`RELEASE`) chỉ hợp lệ khi `Payment` đang `HELD` và Milestone gắn kèm (nếu có) đang `APPROVED`. |
| **BR-17** | Escrow / Security | Chỉ Client chủ sở hữu Project mới được nạp tiền hoặc giải ngân Escrow cho Project đó; chỉ thành viên của Project (Client/Expert) hoặc Admin mới được xem Milestone và lịch sử giao dịch của Project đó. |
| **BR-18** | Project | Khi giải ngân xong toàn bộ các Milestone của một Project (tất cả đạt `PAID`), hệ thống tự động chuyển trạng thái Project sang `COMPLETED`. |
| **BR-19** | Concurrency | Mọi thao tác cập nhật số dư/trạng thái trên cùng một khoản `Payment` phải được bảo vệ bằng khóa lạc quan (`@Version`), trả về HTTP `409 Conflict` nếu xảy ra xung đột đồng thời. |
| **BR-20** | Withdrawal | Chỉ `EXPERT` mới được tạo yêu cầu rút tiền; số tiền rút không được vượt quá số dư khả dụng đã được giải ngân (`RELEASED`) chưa rút. |
| **BR-21** | Withdrawal | Chỉ `ADMIN` mới được phê duyệt yêu cầu rút tiền đang `PENDING` và thực hiện hoàn tiền Escrow (`REFUND`). |
| **BR-22** | Recommendation | Công thức chấm điểm ghép nối chuyên gia (làm tròn 2 chữ số thập phân, chỉ lưu và trả về khi `matchScore >= 50.0`; chạy lại mà điểm mới `< 50.0` không xóa bản ghi cũ): `MatchScore = 0.30*Skill + 0.20*Rating + 0.20*SuccessRate + 0.15*Experience + 0.15*Portfolio`. Trong đó: `SkillScore` tách chuỗi kỹ năng bằng dấu `,`, `trim`, `lowercase` và so khớp chính xác (`requiredSkills` rỗng → `100.0`, `expertSkills` rỗng → `0.0`); chưa có đánh giá mặc định `RatingScore = 80`; chưa có dự án mặc định `SuccessRateScore = 100`; kinh nghiệm tối đa `5 năm = 100`; Portfolio tối đa `5 dự án = 100`. |
| **BR-23** | AI Assistant | Các API trợ lý AI hỗ trợ đa provider (`gemini`, `openai`, `ollama`, mặc định `gemini`), nhận `@RequestParam String prompt` không rỗng (`400` nếu rỗng); phân quyền tách riêng `CLIENT` cho `/api/ai/job-assistant` và `EXPERT` cho `/api/ai/service-generator` *(Baseline chưa gắn `@PreAuthorize` — xem `KI-28`)*; khi `AI_ENABLED=false` hoặc thiếu khóa cấu hình trả HTTP `503 Service Unavailable`; khi lỗi gọi provider hoặc parse JSON trả HTTP `422`. |
| **BR-24** | Review | Đánh giá chéo chỉ hợp lệ khi thỏa đồng thời 5 điều kiện: (1) Project đạt `COMPLETED`; (2) Reviewer thuộc Project; (3) mỗi bên chỉ đánh giá 01 lần/Project; (4) không tự đánh giá chính mình; (5) Reviewee (`users.id`) là đối tác còn lại trong Project; `rating` là số nguyên từ `1` đến `5`, và `type` (`CLIENT_TO_EXPERT` / `EXPERT_TO_CLIENT`) phải khớp đúng chiều vai trò của Reviewer → Reviewee *(Baseline chưa đối khớp chiều `type` và sai chính tả `EXPERT_TO_cLIENT` — xem `KI-30`, `KI-31`)*. |
| **BR-25** | Dispute | Mỗi Project chỉ được tồn tại tối đa 01 Dispute đang mở (`OPEN` hoặc `IN_REVIEW`); khi mở Dispute, Project cần phản ánh trạng thái tranh chấp (`DISPUTED`); chỉ được thêm bằng chứng khi `OPEN` và nhắn tin khi `OPEN`/`IN_REVIEW`. |
| **BR-26** | Dispute / Refund | Chỉ `ADMIN` được phân xử Dispute (`RESOLVED` hoặc `REJECTED`, không được xử lý lại khi đã đóng). Nếu có hoàn tiền (`refundAmount > 0`), bắt buộc truyền `paymentId` thuộc đúng Project đang tranh chấp và `refundAmount <= remainingAmount`. |
| **BR-27** | Chat / File | Chỉ thành viên của Project (hoặc Admin) mới được xem/gửi/đăng ký nhận tin nhắn WebSocket của Project đó và tải tệp đính kèm thuộc Project đó; người tải tệp lên (Client hoặc Expert) có quyền xóa tệp do chính mình tải lên. |
| **BR-28** | File Security | Tệp tải lên phải không rỗng, kích thước `<= 10 MB`, thuộc danh sách 9 định dạng & MIME hợp lệ (`pdf, doc, docx, png, jpg, jpeg, zip, xlsx, xls`), được chuẩn hóa tên file (chống *Path Traversal*) và gắn tiền tố UUID trước khi lưu đĩa. |

## 4.4. Yêu cầu phi chức năng (Non-Functional Requirements)

Các yêu cầu phi chức năng phân nhóm theo giao diện ngoài và thuộc tính chất lượng phần mềm (theo chuẩn ISO/IEC 25010 & mẫu PDCMS) được đặc tả tại Bảng 4.4.

*Bảng 4.4. Đặc tả Yêu cầu phi chức năng (NFR-01 đến NFR-08).*

| Mã NFR | Danh mục | Yêu cầu chi tiết & Tiêu chí kiểm chứng |
|---|---|---|
| **NFR-01** | Giao diện người dùng (UI) | Ứng dụng Web SPA (React 19 + Tailwind CSS) tương thích tốt trên trình duyệt Chrome/Edge/Firefox hiện đại, phân tách rõ 4 khu vực điều hướng (`Public`, `Client`, `Expert`, `Admin`) và có cơ chế bảo vệ route (`ProtectedRoute`, `RoleRoute`, `GuestRoute`). |
| **NFR-02** | Giao diện API & Tài liệu | Toàn bộ 98 REST API trao đổi JSON UTF-8 chuẩn hóa qua `ApiResponse<T>` / `PageResponse<T>` / `BaseResponse` *(ngoại lệ Baseline v1.0: `JobController` trả trực tiếp DTO/`List`/`PageResponse`/`204`; `MessageController` & `NotificationController` trả trực tiếp `List`/entity; lỗi validation trả `Map`; `AuditLogController` trả Spring `Page` trong `ApiResponse`)*, tự động công bố đặc tả OpenAPI 3 tại `/swagger-ui/index.html`; WebSocket hỗ trợ STOMP/SockJS tại `/ws`. |
| **NFR-03** | Bảo mật xác thực & Mật khẩu | Mật khẩu người dùng bắt buộc băm một chiều bằng `BCryptPasswordEncoder` và gắn `@JsonIgnore` không bao giờ lộ ra JSON response. Phiên API không trạng thái (*Stateless*) sử dụng JWT ký HMAC-SHA (`secret >= 32` ký tự), thời hạn Access Token mặc định `24 giờ`, Refresh Token `24 giờ` (hoặc `30 ngày` khi `rememberMe = true`). |
| **NFR-04** | Bảo mật chống tấn công mạng | `RateLimitFilter` giới hạn tối đa `100 request/phút/IP`, trả HTTP `429 Too Many Requests` khi vượt ngưỡng và chỉ tin header `X-Forwarded-For` khi `trust-forwarded-header=true`. CORS chỉ chấp nhận danh sách nguồn cấu hình (`CORS_ALLOWED_ORIGINS`), hỗ trợ đầy đủ `OPTIONS` preflight. |
| **NFR-05** | Toàn vẹn dữ liệu & Đồng thời | Các thao tác tài chính và chuyển trạng thái cột mốc thực thi trong giao dịch nguyên tử (`@Transactional`), áp dụng khóa lạc quan (`@Version` trên `Payment`) và khóa bi quan (`findByIdForUpdate` trên `Milestone`) chống điều kiện tranh chấp (*Race Condition*). |
| **NFR-06** | Hiệu năng & Giới hạn tải | Thời gian phản hồi các API CRUD tiêu chuẩn trên môi trường cục bộ `< 500 ms`; truy vấn danh sách lớn bắt buộc hỗ trợ phân trang (`page`, `size`); thuật toán gợi ý chuyên gia nạp dữ liệu dạng *Batch* tránh lỗi truy vấn `N+1`; timeout gọi Gemini API là `30 giây`; dung lượng tệp tải lên tối đa `10 MB` (`15 MB` cho toàn bộ multipart request). |
| **NFR-07** | Khả năng kiểm toán & Giám sát | Các sự kiện bảo mật (đăng nhập thành công/thất bại, thao tác quản trị) được ghi vào `audit_logs` kèm `actorEmail`, `ipAddress`, `details` *(lưu ý Baseline hiện chỉ ghi `LOGIN_SUCCESS`/`LOGIN_FAILED` — xem `KI-25`)*; enum `AnalyticsEvent` gồm `21` loại sự kiện *(Baseline ghi `19/21`, chưa ghi `JOB_CLOSED` và `PROJECT_CANCELLED` — xem `KI-26`)*; cung cấp endpoint kiểm tra sức khỏe hệ thống `/actuator/health`. |
| **NFR-08** | Khả năng bảo trì & Kiểm thử | Mã nguồn Backend phân chia theo gói nghiệp vụ độc lập (*Package-by-Feature*), đi kèm thư mục kiểm thử đơn vị JUnit 5 / MockMvc tại `app/backend/src/test/` *(đếm tĩnh trên `main` `f31cbbb` có `44` `@Test` trong `11` file; một số lớp `@WebMvcTest` gặp lỗi filter/security context — xem `KI-02`, sẽ chạy kiểm chứng & khảo sát ở Sprint 3)* và hướng dẫn cài đặt đầy đủ tại `docs/SETUP.md`. |

## 4.5. Ghi chú hành vi đặc thù của SUT (Baseline `main` `f31cbbb` & Đối chiếu FTR v1.1)

Mục này ghi nhận các đặc điểm triển khai thực tế tại bản baseline `v0.1.0` (nhánh `main`, commit `f31cbbb`) và các sai lệch phát hiện qua FTR Sprint 2 để nhóm kiểm thử cấu hình môi trường, thiết lập Postman và phân biệt rõ **Test Oracle (yêu cầu đúng)** với **hành vi thực tế của SUT** (không sửa mã nguồn trong `app/`):
1. **Hành vi các API Trợ lý AI:** `POST /api/ai/job-assistant` và `POST /api/ai/service-generator` nhận tham số qua *Query Parameter* `?prompt=...` (không phải JSON body), hỗ trợ 3 provider (`gemini`, `openai`, `ollama`, mặc định `gemini`); trên Baseline chưa gắn `@PreAuthorize` tách `CLIENT`/`EXPERT` (xem `KI-28`). Ở cấu hình mặc định `AI_ENABLED=false`, việc nhận HTTP `503 Service Unavailable` là hành vi đúng thiết kế; riêng nhóm 6 API của `RecommendationController` chạy hoàn toàn bằng thuật toán rule-based nên hoạt động bình thường không cần API key.
2. **Mối liên hệ giữa Milestone `release-payment` và Payment `release`:** Trong bản baseline hiện tại, `PUT /api/milestones/{id}/release-payment` tìm khoản `Payment` gắn với `milestoneId`, gọi trực tiếp `PaymentService.release()` chuyển Payment sang `RELEASED`, chuyển Milestone sang `PAID` và tự động chuyển Project sang `COMPLETED` nếu toàn bộ Milestone đã `PAID`. Ngoài ra, `PUT /api/payments/release` cho phép giải ngân trực tiếp theo `paymentId`.
3. **Nhóm API quản trị dịch vụ (`AdminServiceController`):** Đã hoàn thiện đủ 05 endpoint (`GET /api/admin/services`, `GET /{id}`, `PUT /{id}/approve`, `PUT /{id}/hide`, `DELETE /{id}`).
4. **Cấu trúc phản hồi đặc thù:** `JobController` trả trực tiếp DTO / `List` / `PageResponse` / `204`; `MessageController` và `NotificationController` trả trực tiếp `List`/entity (`Notification` kèm `recipient`, khóa JSON dự kiến `read` thay vì `isRead` — xem `KI-27`); `AuditLogController` trả Spring `Page` trong `ApiResponse`; lỗi validation trả `Map`; `RefreshTokenController` (`/api/auth/token/*`) trả HTTP `200 OK` kèm `success: false` cho các lỗi token; `ProposalResponseDTO` chưa trả trường `duration`.
5. **Dịch vụ Email ở profile `dev`:** Do cấu hình mặc định có `MAIL_HOST=smtp.gmail.com`, `JavaMailSender` vẫn được khởi tạo và thử gửi SMTP; khi thiếu `MAIL_USERNAME`/`MAIL_PASSWORD` hoặc gửi thất bại, hệ thống bắt ngoại lệ rồi fallback ghi nội dung email ra console log và `/api/email/test` vẫn trả phản hồi thành công.
6. **Sai lệch mã nguồn Baseline đã ghi nhận sang `testing/bug-reports/known-issues.md` (FTR Sprint 2 — đủ 6/6 phiếu, 31 mục `KI-01`..`KI-31`):**
   - **Flow 1 (`KI-03`..`KI-07`):** Tài khoản `BANNED`/`SUSPENDED` vẫn đăng nhập, dùng JWT cũ và kết nối WebSocket (`BR-03`, đồng phát hiện bởi An & Bão); `/api/auth/token/revoke` thiếu kiểm tra sở hữu token; `AuthServiceImpl` đọc trực tiếp `X-Forwarded-For`; `SecurityConfig` thiếu `OPTIONS` trong CORS và khai báo path lệch `/api/expert/**`.
   - **Flow 2 (`KI-29`..`KI-31`):** `GET /api/experts/search` nhận `minRating` nhưng bỏ qua không lọc; `ReviewType` khai báo sai chính tả `EXPERT_TO_cLIENT` (chữ `c` thường); `ReviewService` không đối khớp chiều `type` với vai trò người gửi (`BR-24`); lưu ý khóa `expert_profiles.id` (ở `/api/experts/me`) khác `users.id` (`expertId`/`revieweeId`).
   - **Flow 3 (`KI-08`..`KI-15`, `KI-28`):** IDOR trên `GET /api/proposals/job/{jobId}` & `GET /api/proposals/{id}` (`BR-11`); `ProposalController` thiếu `@PreAuthorize("hasRole('EXPERT')")` (`BR-10`); `AiAssistantController` thiếu `@PreAuthorize` tách `CLIENT`/`EXPERT` (`BR-23`); `acceptProposal` không chặn accept trùng dẫn đến HTTP `500` (`BR-12`); `DELETE /api/jobs/{id}` không kiểm tra khóa ngoại dẫn đến HTTP `500` (`BR-09`); `JobStatus` `CLOSED`/`CANCELLED` chưa có chuyển đổi; thiếu `@Size(max)` trên cột `255` và dùng `VARCHAR`/`TEXT` trên SQL Server gây lỗi tiếng Việt có dấu; `recommendationAccuracy` gán bằng `averageMatchScoreOfAccepted` và `/api/recommendations/history/{jobId}` trả nhầm message.
   - **Flow 4 (`KI-16`..`KI-18`):** `DELETE /api/files/{id}` chỉ gắn `EXPERT` chặn `CLIENT` (`BR-27`); `CreateProjectRequest.endDate` thiếu `@NotNull` gây `NullPointerException`; `GET /api/milestones/project/{projectId}` thiếu kiểm tra thành viên Project (IDOR, `BR-17`).
   - **Flow 5 (`KI-01`, `KI-19`..`KI-21`):** `PaymentServiceImpl.deposit()` không gán `remainingAmount` gây HTTP `500` (`BR-16`); `deposit`/`release` không kiểm tra `clientId` chủ Project (IDOR, `BR-17`); `createDispute` không đổi Project sang `DISPUTED` (`BR-25`); `resolveDispute` không kiểm tra `paymentId` thuộc đúng Project (`BR-26`); chưa có API từ chối rút tiền (`REJECTED`).
   - **Flow 6 (`KI-22`..`KI-27`):** `JwtHandshakeChannelInterceptor` không kiểm tra frame `SUBSCRIBE` (IDOR WebSocket `/topic/projects/{projectId}`, `BR-27`); `ChatWebSocketController.getCurrentUser` đọc `SecurityContextHolder` bỏ qua `Principal` (nguy cơ NPE `/app/chat.send`); `ChatMessageRequest` thiếu `@Valid` và `saveMessage` không kiểm tra `receiverId` thuộc Project; `audit_logs` chỉ ghi đăng nhập, chưa ghi thao tác quản trị (`NFR-07`); chỉ `19/21` sự kiện `AnalyticsEvent` được ghi làm `activeJobs` không giảm; `NotificationController` trả thẳng entity `Notification`.

---

# CHƯƠNG 5: MÔ HÌNH DỮ LIỆU & THIẾT KẾ CƠ SỞ DỮ LIỆU

## 5.1. Sơ đồ thực thể kết hợp (ERD)

Cơ sở dữ liệu `AITasker` trên Microsoft SQL Server 2022 bao gồm tổng cộng **26 bảng thực tế** được ánh xạ từ 26 JPA Entity trong mã nguồn Backend. Để đảm bảo tính trực quan và rõ ràng, Hình 5.1 trình bày sơ đồ thực thể kết hợp (ERD) cho **15 bảng nghiệp vụ cốt lõi** (`users`, `expert_profiles`, `portfolios`, `service_packages`, `job_posts`, `proposals`, `projects`, `messages`, `milestones`, `deliveries`, `payments`, `transactions`, `withdrawals`, `reviews`, `disputes`). Toàn bộ 26 bảng (bao gồm thêm 11 bảng phụ trợ về xác thực, tệp đính kèm, thông báo, gợi ý AI, tranh chấp chi tiết và kiểm toán/thống kê) được mô tả đầy đủ trong Từ điển dữ liệu tại Bảng 5.1.

![Hình 5.1. Sơ đồ thực thể kết hợp (ERD) 15 bảng nghiệp vụ cốt lõi của AITasker.](diagrams/fig_5_1_erd_aitasker.png)

*Hình 5.1. Sơ đồ thực thể kết hợp (ERD) các thực thể nghiệp vụ cốt lõi của cơ sở dữ liệu AITasker (SQL Server 2022).*

## 5.2. Từ điển dữ liệu (Data Dictionary)

Toàn bộ 26 bảng trong cơ sở dữ liệu `AITasker`, phân nhóm theo 6 miền nghiệp vụ kèm khóa ngoại và các ràng buộc quan trọng phục vụ kiểm thử toàn vẹn dữ liệu, được tóm tắt tại Bảng 5.1.

*Bảng 5.1. Từ điển dữ liệu tổng hợp 26 bảng của cơ sở dữ liệu AITasker.*

| STT | Tên bảng SQL Server | Entity JPA | Nhóm nghiệp vụ | Khóa ngoại & Quan hệ chính | Cột & Ràng buộc trọng yếu |
|---:|---|---|---|---|---|
| 1 | `users` | `User` | Xác thực & Người dùng | Bảng trung tâm | `id (PK)`, `name`, `email (UK, NOT NULL)`, `password`, `role (ADMIN/CLIENT/EXPERT)`, `status (ACTIVE/INACTIVE/SUSPENDED/BANNED)`, `failed_login_attempts`, `account_locked`, `locked_until`, `last_login` |
| 2 | `refresh_tokens` | `RefreshToken` | Xác thực & Người dùng | `user_id -> users (1:1)` | `id (PK)`, `token (UK, NOT NULL)`, `expiry_date`, `revoked (default false)` |
| 3 | `password_reset_tokens` | `PasswordResetToken` | Xác thực & Người dùng | `user_id -> users (N:1)` | `id (PK)`, `token (UK, NOT NULL)`, `expiry_date`, `used (default false)` |
| 4 | `expert_profiles` | `ExpertProfile` | Hồ sơ & Dịch vụ | `user_id -> users (1:1)` | `id (PK)`, `full_name`, `title`, `skills`, `experience_years`, `hourly_rate (15,2)`, `internal_notes` |
| 5 | `portfolios` | `Portfolio` | Hồ sơ & Dịch vụ | `expert_id -> users (N:1)` | `id (PK)`, `project_name (NOT NULL)`, `description`, `project_url` |
| 6 | `service_packages` | `ServicePackage` | Hồ sơ & Dịch vụ | `expert_id` (tham chiếu logic `users`) | `id (PK)`, `package_name (NOT NULL)`, `price (15,2, NOT NULL)`, `delivery_days (NOT NULL)`, `active (default true)` |
| 7 | `job_posts` | `JobPost` | Tuyển dụng & AI | `client_id -> users (N:1, NOT NULL)` | `id (PK)`, `title (VARCHAR(255), NOT NULL)`, `description (TEXT)`, `budget (DECIMAL(38,2), NOT NULL)`, `deadline`, `required_skills (VARCHAR(255))`, `status (OPEN/IN_PROGRESS/CLOSED/CANCELLED)`, `created_at` *(lưu ý Unicode `VARCHAR`/`TEXT` — xem `KI-15`)* |
| 8 | `proposals` | `Proposal` | Tuyển dụng & AI | `job_id -> job_posts (NOT NULL)`, `expert_id -> users (NOT NULL)` | `id (PK)`, `bid_amount (18,2, NOT NULL)`, `duration (NOT NULL)`, `cover_letter (TEXT, NOT NULL)`, `submitted_at (NOT NULL)`, `status (PENDING/ACCEPTED/REJECTED/WITHDRAWN, NOT NULL)`, `created_at`; Index: `idx_proposal_job`, `idx_proposal_expert`, `idx_proposal_status` |
| 9 | `recommendations` | `Recommendation` | Tuyển dụng & AI | `job_id -> job_posts (NOT NULL)`, `expert_id -> users (NOT NULL)` | `id (PK)`, `match_score (NOT NULL)`, `skill_score`, `rating_score`, `success_rate_score`, `experience_score`, `portfolio_score`, `is_accepted (NOT NULL)`, `created_at` |
| 10 | `recommendation_feedbacks` | `RecommendationFeedback` | Tuyển dụng & AI | `job_id -> job_posts (NOT NULL)`, `expert_id -> users (NOT NULL)` | `id (PK)`, `recommended (bool, NOT NULL)`, `hired (bool, NOT NULL)`, `created_at` |
| 11 | `projects` | `Project` | Thực thi Dự án | `client_id`, `expert_id`, `job_id (1:1)`, `proposal_id (1:1)` | `id (PK)`, `start_date`, `end_date`, `status (ACTIVE/COMPLETED/CANCELLED/DISPUTED)` |
| 12 | `milestones` | `Milestone` | Thực thi Dự án | `project_id -> projects (N:1)` | `id (PK)`, `title (255)`, `description (nvarchar(max))`, `amount (19,2)`, `due_date`, `status (PENDING/SUBMITTED/APPROVED/REJECTED/PAID)`, `submitted_at`, `approved_at` |
| 13 | `deliveries` | `Delivery` | Thực thi Dự án | `milestone_id -> milestones`, `submitted_by -> users` | `id (PK)`, `file_url (1000)`, `note`, `version (NOT NULL)`, `submitted_at`, `status (SUBMITTED/APPROVED/REJECTED)`, `approved_at`, `reject_reason` |
| 14 | `attachments` | `Attachment` | Thực thi Dự án | `uploaded_by`, `related_project_id` (tham chiếu logic) | `id (PK)`, `file_name`, `file_type`, `file_path`, `file_size`, `created_at` |
| 15 | `payments` | `Payment` | Tài chính & Escrow | `project_id -> projects`, `milestone_id -> milestones (nullable)` | `id (PK)`, `amount (15,2)`, `remaining_amount (15,2, NOT NULL)`, `status (PENDING/HELD/RELEASED/REFUNDED/FAILED)`, `transaction_ref`, `version (@Version)` |
| 16 | `transactions` | `Transaction` | Tài chính & Escrow | `payment_id -> payments (nullable)` | `id (PK)`, `type (DEPOSIT/RELEASE/REFUND/WITHDRAWAL)`, `amount (15,2)`, `description` |
| 17 | `withdrawals` | `Withdrawal` | Tài chính & Escrow | `expert_id -> users (N:1)` | `id (PK)`, `amount (15,2)`, `status (PENDING/APPROVED/REJECTED)`, `requested_at`, `processed_at` |
| 18 | `messages` | `Message` | Giao tiếp & Hậu kiểm | `project_id -> projects`, `sender_id`, `receiver_id` | `id (PK)`, `content`, `sent_at`, `is_read` |
| 19 | `notifications` | `Notification` | Giao tiếp & Hậu kiểm | `recipient_id -> users (N:1)` | `id (PK)`, `title (255)`, `content`, `type (50)`, `is_read (default false)` |
| 20 | `reviews` | `Review` | Giao tiếp & Hậu kiểm | `reviewer_id`, `reviewee_id`, `project_id` | `id (PK)`, `rating (1..5)`, `comment`, `type` |
| 21 | `disputes` | `Dispute` | Tranh chấp | `project_id -> projects`, `created_by -> users` | `id (PK)`, `reason`, `status (OPEN/IN_REVIEW/RESOLVED/REJECTED)`, `resolution`, `resolved_at` |
| 22 | `dispute_evidences` | `DisputeEvidence` | Tranh chấp | `dispute_id -> disputes (N:1)` | `id (PK)`, `file_url (1000)`, `description` |
| 23 | `dispute_messages` | `DisputeMessage` | Tranh chấp | `dispute_id -> disputes`, `sender_id -> users` | `id (PK)`, `message (NOT NULL)` |
| 24 | `audit_logs` | `AuditLog` | Quản trị & Giám sát | Độc lập | `id (PK)`, `action (NOT NULL)`, `actor_email`, `ip_address`, `details (2000)` |
| 25 | `analytics_events` | `AnalyticsEvent` | Quản trị & Giám sát | Độc lập | `id (PK)`, `event_type (21 enum values)`, `actor_id`, `actor_role`, `entity_type`, `entity_id`, `metadata`, `ip_address` |
| 26 | `system_metrics` | `SystemMetric` | Quản trị & Giám sát | Độc lập | `id (PK)`, `metric_name (100)`, `metric_value (20,4)`, `metric_unit (30)`, `category (50)`, `recorded_at` |

---

# TÀI LIỆU THAM KHẢO

[1] ThS. Nguyễn Thị Kim Ái (2020). *Kiểm Thử Phần Mềm — Từng Bước Trở Thành Tester Chuyên Nghiệp*, NXB Thanh Niên.  
[2] Phạm Quang Huy, Phạm Quang Hiển (2020). *Giáo Trình Thực Hành — Kiểm Thử Phần Mềm*, NXB Thanh Niên.  
[3] Dorothy Graham, Erik van Veenendaal, Isabel Evans, Rex Black (2018). *Foundations of Software Testing: ISTQB Certification*, Cengage Learning EMEA.  
[4] ISO/IEC/IEEE 29148:2018. *Systems and software engineering — Life cycle processes — Requirements engineering*, IEEE Standards Association.  
[5] Spring Boot Documentation (2025). *Spring Boot 3.5 Reference Documentation & Spring Security Reference*, truy cập 12/2026, https://docs.spring.io/spring-boot/  
[6] Kho mã nguồn và tài liệu dự án AITasker (2026). *Kiem-chung-phan-mem Repository*, https://github.com/LeLyPhucAn/Kiem-chung-phan-mem

---

# PHỤ LỤC A: DANH MỤC ĐẦY ĐỦ 98 REST API & 1 WEBSOCKET (CHIA THEO 6 FLOW POSTMAN)

Phụ lục A liệt kê toàn bộ **98 REST API** (30 REST Controllers) và **01 điểm cuối WebSocket STOMP** (`ChatWebSocketController`) được trích xuất trực tiếp từ mã nguồn thực tế `app/backend`, phân chia khớp 100% với bảng phân công kiểm thử Postman Sprint 1 cho 6 thành viên.

### Flow 1 — Xác thực, Token & Người dùng (9 REST API — Lê Lý Phúc An)

| STT | Controller | Method | Endpoint | Vai trò kỳ vọng | Đầu vào chính | HTTP | Mô tả nghiệp vụ |
|---:|---|---|---|---|---|---:|---|
| 1 | `AuthController` | **POST** | `/api/auth/register` | Public | RegisterRequest | `200` | Đăng ký tài khoản CLIENT hoặc EXPERT (tự khởi tạo ExpertProfile nếu là EXPERT) |
| 2 | `AuthController` | **POST** | `/api/auth/login` | Public | LoginRequest | `200` | Đăng nhập bằng email/mật khẩu, nhận JWT Access Token và Refresh Token |
| 3 | `AuthController` | **POST** | `/api/auth/forgot-password` | Public | ForgotPasswordRequest | `200` | Yêu cầu tạo mã đặt lại mật khẩu (hiệu lực 15 phút) và gửi qua email |
| 4 | `AuthController` | **POST** | `/api/auth/reset-password` | Public | ResetPasswordRequest | `200` | Đặt lại mật khẩu mới bằng token hợp lệ chưa sử dụng |
| 5 | `RefreshTokenController` | **POST** | `/api/auth/token/refresh` | Public (RefreshToken) | {refreshToken} | `200` | Cấp mới Access Token JWT từ Refresh Token còn hạn *(lỗi token vẫn trả HTTP `200` kèm `success: false`)* |
| 6 | `RefreshTokenController` | **POST** | `/api/auth/token/revoke` | Authenticated | {refreshToken} | `200` | Thu hồi Refresh Token khi người dùng đăng xuất *(lỗi token trả HTTP `200` kèm `success: false`)* |
| 7 | `RefreshTokenController` | **POST** | `/api/auth/token/verify` | Public (RefreshToken) | {refreshToken} | `200` | Kiểm tra tính hợp lệ và thời hạn của Refresh Token *(lỗi token trả HTTP `200` kèm `success: false`)* |
| 8 | `UserController` | **GET** | `/api/users/me` | Authenticated | — | `200` | Lấy thông tin hồ sơ người dùng đang đăng nhập |
| 9 | `AdminController` | **GET** | `/api/admin/test` | ADMIN | — | `200` | Kiểm tra kết nối và phân quyền truy cập nhóm API quản trị |

### Flow 2 — Hồ sơ Chuyên gia, Portfolio, Gói dịch vụ & Đánh giá (12 REST API — Mai Hoàng Danh)

| STT | Controller | Method | Endpoint | Vai trò kỳ vọng | Đầu vào chính | HTTP | Mô tả nghiệp vụ |
|---:|---|---|---|---|---|---:|---|
| 10 | `ExpertController` | **GET** | `/api/experts/me` | EXPERT | — | `200` | Lấy thông tin hồ sơ chuyên gia của tài khoản hiện tại *(trả `id` là `expert_profiles.id`)* |
| 11 | `ExpertController` | **PUT** | `/api/experts/me` | EXPERT | UpdateExpertProfileRequest | `200` | Cập nhật họ tên, chức danh, kỹ năng, số năm kinh nghiệm và đơn giá theo giờ |
| 12 | `ExpertController` | **GET** | `/api/experts/search` | Authenticated | ?skill&minRating&minExperience | `200` | Tìm kiếm danh sách chuyên gia AI theo kỹ năng và số năm kinh nghiệm *(Baseline bỏ qua `minRating` — xem `KI-29`)* |
| 13 | `PortfolioController` | **POST** | `/api/experts/portfolio` | EXPERT | CreatePortfolioRequest | `200` | Thêm dự án tiêu biểu vào Portfolio của chuyên gia |
| 14 | `PortfolioController` | **GET** | `/api/experts/portfolio/{expertId}` | Authenticated | Path: expertId (`users.id`) | `200` | Xem danh sách Portfolio của một chuyên gia theo `users.id` |
| 15 | `PortfolioController` | **DELETE** | `/api/experts/portfolio/{id}` | EXPERT (Owner) | Path: id | `200` | Xóa một mục Portfolio thuộc sở hữu của chuyên gia *(không tồn tại: `404`, sai chủ: `403`)* |
| 16 | `ServicePackageController` | **POST** | `/api/services` | EXPERT | CreateServicePackageRequest | `200` | Tạo gói dịch vụ AI mới (tên gói, giá, số ngày bàn giao) |
| 17 | `ServicePackageController` | **GET** | `/api/services` | Authenticated | — | `200` | Lấy danh sách các gói dịch vụ AI đang hoạt động trên sàn |
| 18 | `ServicePackageController` | **PUT** | `/api/services/{id}` | EXPERT (Owner) | UpdateServicePackageRequest | `200` | Cập nhật thông tin gói dịch vụ AI *(gửi đủ 3 trường; không tồn tại: `404`, sai chủ: `403`)* |
| 19 | `ServicePackageController` | **DELETE** | `/api/services/{id}` | EXPERT (Owner) | Path: id | `200` | Xóa gói dịch vụ AI do chuyên gia sở hữu *(không tồn tại: `404`, sai chủ: `403`)* |
| 20 | `ReviewController` | **POST** | `/api/reviews` | CLIENT / EXPERT (Participant) | ReviewRequest (`revieweeId` = `users.id`) | `200` | Gửi đánh giá chéo (1–5 sao, nhận xét) sau khi Project đạt COMPLETED |
| 21 | `ReviewController` | **GET** | `/api/reviews/user/{id}` | Authenticated | Path: id (`users.id`) | `200` | Xem danh sách đánh giá mà một người dùng đã nhận được |

### Flow 3 — Công việc, Đề xuất, Trợ lý AI & Gợi ý Chuyên gia (22 REST API — Vũ Duy Thái)

| STT | Controller | Method | Endpoint | Vai trò kỳ vọng | Đầu vào chính | HTTP | Mô tả nghiệp vụ |
|---:|---|---|---|---|---|---:|---|
| 22 | `JobController` | **POST** | `/api/jobs` | CLIENT | JobPostRequest | `200` | Đăng bài tuyển dụng công việc AI mới (trạng thái khởi tạo OPEN) |
| 23 | `JobController` | **GET** | `/api/jobs` | Authenticated | ?page&size | `200` | Lấy danh sách công việc có phân trang |
| 24 | `JobController` | **GET** | `/api/jobs/me` | CLIENT | — | `200` | Lấy danh sách các công việc do Client hiện tại đã đăng |
| 25 | `JobController` | **GET** | `/api/jobs/{id}` | Authenticated | Path: id | `200` | Xem chi tiết một công việc theo mã ID |
| 26 | `JobController` | **PUT** | `/api/jobs/{id}` | CLIENT (Owner) | JobPostRequest | `200` | Cập nhật thông tin công việc (không cho phép khi đã IN_PROGRESS) |
| 27 | `JobController` | **DELETE** | `/api/jobs/{id}` | CLIENT (Owner) | Path: id | `204` | Xóa công việc thuộc sở hữu của Client |
| 28 | `JobController` | **GET** | `/api/jobs/search` | Authenticated | ?keyword&skills&minBudget&maxBudget&status&deadlineBefore | `200` | Tìm kiếm và lọc công việc theo từ khóa, kỹ năng, ngân sách, trạng thái, hạn chót |
| 29 | `ProposalController` | **POST** | `/api/proposals` | EXPERT | ProposalRequestDTO | `200` | Chuyên gia nộp đề xuất dự thầu (giá thầu, thời gian, thư giới thiệu) cho Job OPEN |
| 30 | `ProposalController` | **GET** | `/api/proposals/job/{jobId}` | CLIENT (Owner) / ADMIN | Path: jobId, ?page&size | `200` | Xem danh sách đề xuất của một công việc (phân trang) |
| 31 | `ProposalController` | **GET** | `/api/proposals/me` | EXPERT | — | `200` | Xem danh sách đề xuất do chuyên gia hiện tại đã nộp |
| 32 | `ProposalController` | **GET** | `/api/proposals/{id}` | Owner / Expert / ADMIN | Path: id | `200` | Xem chi tiết một đề xuất theo mã ID |
| 33 | `ProposalController` | **PUT** | `/api/proposals/{id}/accept` | CLIENT (Job Owner) | Path: id | `200` | Chấp nhận đề xuất, chuyển Job sang IN_PROGRESS và tự động khởi tạo Project ACTIVE |
| 34 | `ProposalController` | **PUT** | `/api/proposals/{id}/reject` | CLIENT (Job Owner) | Path: id | `200` | Từ chối đề xuất đang ở trạng thái PENDING |
| 35 | `ProposalController` | **PUT** | `/api/proposals/{id}/withdraw` | EXPERT (Owner) | Path: id | `200` | Chuyên gia tự rút lại đề xuất đang ở trạng thái PENDING |
| 36 | `AiAssistantController` | **POST** | `/api/ai/job-assistant` | CLIENT *(Baseline: Authenticated — xem `KI-28`)* | ?prompt (Query Param) | `200 / 503` | Gọi AI Provider gợi ý tiêu đề, mô tả, kỹ năng, ngân sách và tiền tệ cho Job |
| 37 | `AiAssistantController` | **POST** | `/api/ai/service-generator` | EXPERT *(Baseline: Authenticated — xem `KI-28`)* | ?prompt (Query Param) | `200 / 503` | Gọi AI Provider sinh nội dung mô tả gói dịch vụ AI |
| 38 | `RecommendationController` | **GET** | `/api/ai/recommend-experts/{jobId}` | CLIENT (Owner) / ADMIN | Path: jobId | `200` | Chạy thuật toán gợi ý chuyên gia 5 tiêu chí (ngưỡng điểm >= 50.0) cho Job |
| 39 | `RecommendationController` | **GET** | `/api/recommendations/history/{jobId}` | CLIENT (Owner) / ADMIN | Path: jobId | `200` | Xem lịch sử danh sách chuyên gia đã được gợi ý cho một Job |
| 40 | `RecommendationController` | **GET** | `/api/admin/recommendations` | ADMIN | ?page&size&sortBy&sortDir | `200` | Quản trị viên xem toàn bộ lịch sử gợi ý chuyên gia có phân trang và sắp xếp |
| 41 | `RecommendationController` | **GET** | `/api/admin/recommendations/analytics` | ADMIN | — | `200` | Xem thống kê hiệu quả gợi ý (tỷ lệ chấp nhận, tỷ lệ chuyển đổi, điểm trung bình) |
| 42 | `RecommendationController` | **POST** | `/api/recommendations/feedback` | CLIENT (Owner) / ADMIN | RecommendationFeedbackRequest | `200` | Ghi nhận phản hồi việc thuê chuyên gia từ danh sách gợi ý |
| 43 | `RecommendationController` | **GET** | `/api/recommendations/feedback/history/{jobId}` | CLIENT (Owner) / ADMIN | Path: jobId | `200` | Xem lịch sử phản hồi gợi ý của một công việc |

### Flow 4 — Dự án, Cột mốc, Bàn giao & Tệp đính kèm (18 REST API — Nguyễn Ngọc Minh Tuấn)

| STT | Controller | Method | Endpoint | Vai trò kỳ vọng | Đầu vào chính | HTTP | Mô tả nghiệp vụ |
|---:|---|---|---|---|---|---:|---|
| 44 | `ProjectController` | **POST** | `/api/projects` | CLIENT | CreateProjectRequest | `201` | Khởi tạo Project thủ công từ một Proposal đã được ACCEPTED |
| 45 | `ProjectController` | **GET** | `/api/projects/{id}` | Participant / ADMIN | Path: id | `200` | Xem chi tiết Project kèm danh sách Milestone |
| 46 | `ProjectController` | **GET** | `/api/projects/me` | Authenticated | — | `200` | Lấy danh sách tất cả Project mà người dùng hiện tại tham gia |
| 47 | `ProjectController` | **GET** | `/api/projects/client` | CLIENT | — | `200` | Lấy danh sách Project của Client hiện tại |
| 48 | `ProjectController` | **GET** | `/api/projects/expert` | EXPERT | — | `200` | Lấy danh sách Project của Expert hiện tại |
| 49 | `ProjectController` | **PUT** | `/api/projects/{id}` | ADMIN | UpdateProjectRequest | `200` | Admin cập nhật ngày bắt đầu, ngày kết thúc hoặc trạng thái Project |
| 50 | `MilestoneController` | **POST** | `/api/milestones` | CLIENT (Owner) | CreateMilestoneRequest | `201` | Tạo Milestone mới cho Project đang ACTIVE (trạng thái khởi tạo PENDING) |
| 51 | `MilestoneController` | **PUT** | `/api/milestones/{id}` | CLIENT (Owner) | UpdateMilestoneRequest | `200` | Cập nhật thông tin Milestone khi đang PENDING hoặc REJECTED |
| 52 | `MilestoneController` | **PUT** | `/api/milestones/{id}/submit` | EXPERT (Assigned) | SubmitMilestoneRequest | `200` | Chuyên gia nộp bài bàn giao cho Milestone (tạo Delivery version mới) |
| 53 | `MilestoneController` | **PUT** | `/api/milestones/{id}/approve` | CLIENT (Owner) | Path: id | `200` | Client phê duyệt Milestone đang SUBMITTED (chuyển sang APPROVED) |
| 54 | `MilestoneController` | **PUT** | `/api/milestones/{id}/reject` | CLIENT (Owner) | ?reason (max 1000) | `200` | Client từ chối Milestone đang SUBMITTED kèm lý do chỉnh sửa |
| 55 | `MilestoneController` | **PUT** | `/api/milestones/{id}/release-payment` | CLIENT (Owner) | Path: id | `200` | Giải ngân Escrow cho Milestone APPROVED, chuyển PAID và tự hoàn thành Project nếu đủ |
| 56 | `MilestoneController` | **GET** | `/api/milestones/project/{projectId}` | Participant / ADMIN | Path: projectId | `200` | Lấy danh sách các Milestone thuộc một Project |
| 57 | `DeliveryController` | **POST** | `/api/deliveries` | EXPERT (Assigned) | SubmitDeliveryRequest | `201` | Nộp bản ghi Delivery có đánh số phiên bản tự tăng (v1, v2...) cho Milestone |
| 58 | `DeliveryController` | **GET** | `/api/deliveries/milestone/{id}` | Participant / ADMIN | Path: id | `200` | Xem toàn bộ lịch sử phiên bản bàn giao của một Milestone |
| 59 | `FileStorageController` | **POST** | `/api/files/upload` | CLIENT / EXPERT | multipart: file, ?projectId | `200` | Tải tệp đính kèm lên hệ thống (<=10 MB, 9 định dạng hợp lệ, chống Path Traversal) |
| 60 | `FileStorageController` | **GET** | `/api/files/{id}` | Uploader / Participant / ADMIN | Path: id | `200` | Tải xuống tệp đính kèm sau khi kiểm tra quyền sở hữu / thành viên Project |
| 61 | `FileStorageController` | **DELETE** | `/api/files/{id}` | Uploader (Owner) | Path: id | `200` | Xóa tệp vật lý và bản ghi Attachment của người tải lên |

### Flow 5 — Thanh toán Escrow, Rút tiền & Tranh chấp (18 REST API — Phan Cảnh Hậu)

| STT | Controller | Method | Endpoint | Vai trò kỳ vọng | Đầu vào chính | HTTP | Mô tả nghiệp vụ |
|---:|---|---|---|---|---|---:|---|
| 62 | `PaymentController` | **POST** | `/api/payments/deposit` | CLIENT (Owner) | DepositRequest | `200` | Nạp tiền vào tài khoản ký quỹ Escrow cho Project/Milestone (tạo Payment HELD + Transaction DEPOSIT) |
| 63 | `PaymentController` | **PUT** | `/api/payments/release` | CLIENT (Owner) | ReleaseRequest | `200` | Giải ngân trực tiếp khoản Payment đang HELD theo paymentId (Milestone phải APPROVED) |
| 64 | `PaymentController` | **GET** | `/api/payments/transactions/{paymentId}` | Participant / ADMIN | Path: paymentId | `200` | Xem lịch sử giao dịch (DEPOSIT/RELEASE/REFUND) của một Payment |
| 65 | `PaymentController` | **GET** | `/api/payments/transactions/me` | Authenticated | — | `200` | Xem lịch sử giao dịch liên quan đến người dùng hiện tại |
| 66 | `PaymentController` | **PUT** | `/api/payments/{id}/refund` | ADMIN | RefundRequest | `200` | Admin thực hiện hoàn tiền Escrow từ Payment đang HELD kèm lý do |
| 67 | `WithdrawalController` | **POST** | `/api/withdrawals` | EXPERT | WithdrawalRequest | `200` | Chuyên gia tạo yêu cầu rút tiền từ số dư đã được giải ngân (PENDING) |
| 68 | `WithdrawalController` | **GET** | `/api/withdrawals/me` | EXPERT | — | `200` | Chuyên gia xem lịch sử các yêu cầu rút tiền của mình |
| 69 | `AdminPaymentController` | **GET** | `/api/admin/payments/transactions` | ADMIN | — | `200` | Admin xem toàn bộ danh sách giao dịch trên toàn nền tảng |
| 70 | `AdminPaymentController` | **GET** | `/api/admin/payments/withdrawals` | ADMIN | ?status (default PENDING) | `200` | Admin lọc và xem danh sách yêu cầu rút tiền theo trạng thái |
| 71 | `AdminPaymentController` | **GET** | `/api/admin/payments` | ADMIN | — | `200` | Admin xem toàn bộ danh sách khoản thanh toán Escrow |
| 72 | `AdminPaymentController` | **PUT** | `/api/admin/payments/withdrawals/{id}/approve` | ADMIN | Path: id | `200` | Admin phê duyệt yêu cầu rút tiền đang PENDING và ghi giao dịch WITHDRAWAL |
| 73 | `DisputeController` | **POST** | `/api/disputes` | CLIENT / EXPERT (Participant) | CreateDisputeRequest | `201` | Mở khiếu nại tranh chấp mới cho Project (tối đa 1 tranh chấp đang mở/Project) |
| 74 | `DisputeController` | **GET** | `/api/disputes` | CLIENT / EXPERT / ADMIN | ?status&page&size | `200` | Xem danh sách tranh chấp (Admin thấy tất cả; Client/Expert chỉ thấy tranh chấp của mình) |
| 75 | `DisputeController` | **GET** | `/api/disputes/{id}` | Participant / ADMIN | Path: id | `200` | Xem chi tiết tranh chấp kèm bằng chứng và luồng tin nhắn trao đổi |
| 76 | `DisputeController` | **PUT** | `/api/disputes/{id}/resolve` | ADMIN | DisputeResolveRequest | `200` | Admin xử lý tranh chấp (RESOLVED/REJECTED), tùy chọn hoàn tiền Escrow |
| 77 | `DisputeController` | **POST** | `/api/disputes/{id}/evidence` | CLIENT / EXPERT (Participant) | AddEvidenceRequest | `200` | Bổ sung đường dẫn bằng chứng khi tranh chấp đang ở trạng thái OPEN |
| 78 | `DisputeController` | **POST** | `/api/disputes/{id}/messages` | Participant / ADMIN | AddDisputeMessageRequest | `200` | Gửi tin nhắn trao đổi trong tranh chấp đang OPEN hoặc IN_REVIEW |
| 79 | `AdminDisputeController` | **GET** | `/api/admin/disputes` | ADMIN | ?status&page&size | `200` | Admin tra cứu danh sách tranh chấp toàn hệ thống theo bộ lọc trạng thái |

### Flow 6 — Quản trị hệ thống, Chat, Thông báo & Email (19 REST API + 1 WebSocket — Nguyễn Tấn Bão)

| STT | Controller | Method | Endpoint | Vai trò kỳ vọng | Đầu vào chính | HTTP | Mô tả nghiệp vụ |
|---:|---|---|---|---|---|---:|---|
| 80 | `AdminUserController` | **GET** | `/api/admin/users` | ADMIN | ?keyword&role&page&size | `200` | Admin tìm kiếm và lọc danh sách người dùng có phân trang *(không có param `status`; `UserSummaryResponse` không trả `status`)* |
| 81 | `AdminUserController` | **PUT** | `/api/admin/users/{id}/ban` | ADMIN | Path: id | `200` | Admin khóa tài khoản người dùng (chuyển UserStatus sang BANNED) |
| 82 | `AdminUserController` | **PUT** | `/api/admin/users/{id}/unban` | ADMIN | Path: id | `200` | Admin mở khóa tài khoản người dùng (chuyển UserStatus về ACTIVE) |
| 83 | `AdminJobController` | **GET** | `/api/admin/jobs` | ADMIN | ?page&size | `200` | Admin quản lý toàn bộ công việc trên sàn có phân trang *(không có param `status`)* |
| 84 | `AdminJobController` | **DELETE** | `/api/admin/jobs/{id}` | ADMIN | Path: id | `200` | Admin xóa công việc vi phạm trên sàn |
| 85 | `AdminProjectController` | **GET** | `/api/admin/projects` | ADMIN | ?page&size | `200` | Admin theo dõi danh sách tất cả dự án trên hệ thống *(không có param `status`)* |
| 86 | `AdminServiceController` | **GET** | `/api/admin/services` | ADMIN | — | `200` | Admin lấy danh sách toàn bộ gói dịch vụ AI |
| 87 | `AdminServiceController` | **GET** | `/api/admin/services/{id}` | ADMIN | Path: id | `200` | Admin xem chi tiết một gói dịch vụ AI |
| 88 | `AdminServiceController` | **PUT** | `/api/admin/services/{id}/approve` | ADMIN | Path: id | `200` | Admin phê duyệt kích hoạt gói dịch vụ AI (active = true) |
| 89 | `AdminServiceController` | **PUT** | `/api/admin/services/{id}/hide` | ADMIN | Path: id | `200` | Admin ẩn gói dịch vụ AI khỏi sàn (active = false) |
| 90 | `AdminServiceController` | **DELETE** | `/api/admin/services/{id}` | ADMIN | Path: id | `200` | Admin xóa gói dịch vụ AI |
| 91 | `AdminAnalyticsController` | **GET** | `/api/admin/dashboard` | ADMIN | — | `200` | Lấy tổng hợp chỉ số KPI Dashboard (`DashboardSummaryResponse`: người dùng, dự án, tỷ lệ thành công, doanh thu — không có trường tranh chấp/`openDisputes`) |
| 92 | `AdminAnalyticsController` | **GET** | `/api/admin/analytics` | ADMIN | — | `200` | Lấy số liệu phân tích hành vi và sự kiện hệ thống |
| 93 | `AdminAnalyticsController` | **GET** | `/api/admin/reports` | ADMIN | — | `200` | Lấy dữ liệu báo cáo tăng trưởng theo chuỗi 6 tháng gần nhất |
| 94 | `AuditLogController` | **GET** | `/api/admin/audit-logs` | ADMIN | ?email&action&page&size | `200` | Tra cứu nhật ký kiểm toán hành động bảo mật/quản trị theo email và hành động |
| 95 | `MessageController` | **GET** | `/api/messages/project/{projectId}` | Participant / ADMIN | Path: projectId | `200` | Lấy lịch sử tin nhắn trò chuyện trong không gian làm việc của một Project |
| 96 | `NotificationController` | **GET** | `/api/notifications` | Authenticated | — | `200` | Lấy danh sách thông báo của người dùng hiện tại *(Baseline trả trực tiếp entity `Notification` — xem `KI-27`)* |
| 97 | `NotificationController` | **PUT** | `/api/notifications/{id}/read` | Recipient (Owner) | Path: id | `200` | Đánh dấu một thông báo là đã đọc *(Baseline trả entity `Notification`, khóa JSON dự kiến `read` — xem `KI-27`)* |
| 98 | `EmailController` | **POST** | `/api/email/test` | ADMIN | EmailTestRequest | `200` | Gửi email kiểm thử cấu hình SMTP (hoặc ghi console log ở môi trường dev) |
| 99 | `ChatWebSocketController` | **WS/STOMP** | `/app/chat.send` | Authenticated (JWT STOMP) | ChatMessageRequest (dest: /app/chat.send) | `Broadcast -> /topic/projects/{projectId}` | Gửi tin nhắn thời gian thực qua WebSocket STOMP, lưu DB và phát tới phòng Project |


---

# PHỤ LỤC B: BẢNG MÃ HTTP & THÔNG BÁO HỆ THỐNG CHUẨN (APPLICATION MESSAGES LIST)

Phụ lục B tổng hợp quy ước mã phản hồi HTTP và các thông báo lỗi chuẩn do `GlobalExceptionHandler`, `RateLimitFilter` và các Service xử lý, dùng làm cơ sở xác minh *Expected Result* trong kiểm thử API và kiểm thử giao diện.

*Bảng B.1. Bảng mã HTTP và danh sách thông báo phản hồi chuẩn của AITasker.*

| Mã HTTP | Ngoại lệ / Nguồn phát sinh | Cấu trúc JSON phản hồi | Ví dụ thông báo hệ thống tiêu biểu |
|---:|---|---|---|
| **200 OK** | Thành công truy vấn / cập nhật | `ApiResponse<T>` / `ResponseEntity<T>` | `"Đăng nhập thành công!"`, `"Lấy token mới thành công!"` |
| **201 Created** | Tạo mới tài nguyên (`Project`, `Milestone`, `Delivery`, `Dispute`) | `ApiResponse<T>` | Tạo thành công bản ghi mới kèm `id` sinh tự động |
| **204 No Content** | Xóa tài nguyên (`DELETE /api/jobs/{id}`) | Không có body | Xóa thành công công việc |
| **400 Bad Request** | `MethodArgumentNotValidException`, `BadRequestException`, `ConstraintViolationException`, `IllegalArgumentException` | `Map<field, message>` hoặc `BaseResponse(false, msg)` | `"Email không hợp lệ"`, `"Mật khẩu phải từ 6 ký tự trở lên"`, `"Email này đã được sử dụng!"`, `"Email hoặc mật khẩu không đúng!"`, `"Kích thước file vượt quá giới hạn tối đa"`, `"Payment phải ở trạng thái HELD mới có thể release"` |
| **401 Unauthorized** | `RestAuthenticationEntryPoint`, `UnauthorizedException` | `BaseResponse(false, msg)` | Thiếu JWT header, JWT không hợp lệ hoặc đã hết hạn |
| **403 Forbidden** | `RestAccessDeniedHandler`, `AccessDeniedException`, `ForbiddenException` | `BaseResponse(false, msg)` | `"Bạn không có quyền thao tác trên Job này."`, `"Only the project client can perform this action"`, `"Chỉ Admin mới được xử lý Dispute"` |
| **404 Not Found** | `ResourceNotFoundException`, `ExpertNotFoundException`, `ServicePackageNotFoundException`, `ProjectNotFoundException`, `MilestoneNotFoundException` | `BaseResponse(false, msg)` | `"Không tìm thấy Job với id: ..."`, `"Project không tìm thấy"`, `"Không tìm thấy Dispute với id: ..."` |
| **409 Conflict** | `ObjectOptimisticLockingFailureException` | `BaseResponse(false, msg)` | `"Dữ liệu vừa được cập nhật bởi request khác, vui lòng thử lại"` |
| **422 Unprocessable Entity** | `BusinessException`, `InvalidProjectStateException`, `InvalidMilestoneStateException` | `BaseResponse(false, msg)` | `"Công việc này không còn nhận đề xuất."`, `"Bạn đã review Project này rồi"`, `"Project này đang có một Dispute chưa được xử lý xong"`, `"Token đặt lại mật khẩu đã hết hạn hoặc đã được sử dụng."` |
| **429 Too Many Requests** | `RateLimitFilter` (`> 100` req/phút/IP) | `{"success":false,"message":"..."}` | `"Too many requests. Please try again after a minute."` |
| **500 Internal Server Error** | `Exception` (lỗi không lường trước) | `BaseResponse(false, msg)` | `"Internal Server Error"` *(mọi lỗi phát sinh 500 trên luồng nghiệp vụ hợp lệ/biên cần được lập Bug Report)* |
| **503 Service Unavailable** | `AiUnavailableException` | `BaseResponse(false, msg)` | Dịch vụ AI đang tắt (`AI_ENABLED=false`) hoặc thiếu khóa `AI_GEMINI_API_KEY` |
