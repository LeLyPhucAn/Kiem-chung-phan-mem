# Khái niệm cơ bản trong Postman (ELearning 1)

Tài liệu tóm tắt 3 khái niệm nền tảng khi kiểm thử API bằng Postman: **Workspace**, **Environment**, **Collection**, kèm cách áp dụng vào toàn bộ dự án **AITasker (98 REST API / 6 Main Flows)**.

## 1. Workspace

**Workspace** là không gian làm việc – nơi chứa và tổ chức mọi thứ liên quan đến một dự án API: collection, environment, mock server, monitor, tài liệu…

| Loại workspace | Ai nhìn thấy | Dùng khi |
|---|---|---|
| Personal | Chỉ mình bạn | Thử nghiệm cá nhân, học tập |
| Team (Internal) | Các thành viên được mời trong team | Làm việc nhóm trong một dự án |
| Partner | Tổ chức/đối tác được mời | Chia sẻ API với bên ngoài |
| Public | Mọi người | Tài liệu API công khai |

_(Tên gọi và các loại workspace có thể thay đổi theo phiên bản Postman.)_

- **Vai trò:** gom tài nguyên theo dự án, phân quyền xem/sửa cho từng thành viên, đồng bộ cấu trúc làm việc cho cả nhóm.
- **Trong dự án AITasker:** nhóm sử dụng không gian làm việc thống nhất kết hợp lưu trữ tập tin JSON (`v2.1.0`) trong thư mục `testing/postman/` trên GitHub để cả 6 thành viên dùng chung đồng bộ.

## 2. Environment

**Environment** là một tập **biến (key – value)** đại diện cho một ngữ cảnh chạy (Local, Staging, Production). Đổi environment là đổi toàn bộ giá trị biến mà **không phải sửa request**.

- **Cú pháp dùng biến:** `{{tenBien}}`, ví dụ `{{baseUrl}}/api/users/me` hoặc `Bearer {{clientToken}}`.
- **Initial value và Current value:**
  - *Initial value* được xuất ra file JSON hoặc đồng bộ lên cloud để chia sẻ cho team.
  - *Current value* chỉ nằm cục bộ trên máy bạn và là giá trị thực sự dùng khi gửi request.
  - Dữ liệu nhạy cảm (JWT token, mật khẩu) nên đặt kiểu **secret** và chỉ lưu ở *Current value* để tránh lộ khi đưa lên GitHub.
- **Phạm vi biến** (ưu tiên từ cao xuống thấp): Local → Data → **Environment** → Collection → Global.
- **Cập nhật từ script:** dùng `pm.environment.set("clientToken", res.token)` sau bước đăng nhập để tự động lưu token và các biến ID (`jobId`, `proposalId`, `projectId`, `milestoneId`, `paymentId`, `disputeId`…) phục vụ các request kế tiếp.
- **Trong dự án AITasker:** environment chuẩn `AITasker-Local` (`aitasker.postman_environment.json`) định nghĩa 31 biến `camelCase` gồm `baseUrl` (`http://localhost:8080`), token 3 vai trò (`clientToken`, `expertToken`, `adminToken`) và toàn bộ biến ID động cho 6 Flow.

## 3. Collection

**Collection** là một nhóm **request có thứ tự**, có thể chia thành **folder**, dùng để lưu, chạy lại, chia sẻ và tài liệu hóa API.

Một collection có thể đính kèm:
- **Authorization** (Bearer token…) dùng chung hoặc cấu hình riêng từng request theo đúng vai trò (`CLIENT`, `EXPERT`, `ADMIN`);
- **Pre-request script** và **Post-response/Tests script** (`pm.test`, `pm.expect`) để chuẩn bị dữ liệu và tự động kiểm tra response;
- **Biến của collection** và **tài liệu mô tả**;
- **Example response** (`Save Response → Save as example`) – phản hồi mẫu thực tế được lưu kèm từng request để đối chiếu kết quả mà không cần khởi chạy lại máy chủ.

Collection có thể chạy tuần tự bằng **Collection Runner** hoặc dòng lệnh **Newman**, và xuất/nhập dưới dạng file JSON (schema `v2.1.0`) để quản lý phiên bản trên Git.

- **Trong dự án AITasker:** tệp tổng `aitasker.postman_collection.json` gom đủ **98 REST API** (30 REST Controllers) chia thành 6 thư mục tương ứng 6 Main Flows (`Auth & User`, `Expert/Portfolio/Service/Review`, `Job/Proposal/AI/Recommend`, `Project/Milestone/Delivery/File`, `Payment/Withdrawal/Dispute`, `Admin/Chat/Notification`).

## So sánh nhanh

| Tiêu chí | Workspace | Environment | Collection |
|---|---|---|---|
| Là gì | Không gian chứa tài nguyên | Tập biến theo ngữ cảnh | Tập request có thứ tự |
| Mục đích | Tổ chức, cộng tác | Đổi địa chỉ/token dễ dàng | Chạy, kiểm thử, tài liệu hóa API |
| Ví dụ trong AITasker | Workspace kiểm thử AITasker | `AITasker-Local` (31 biến) | `AITasker REST API` (98 API) |
| Lưu ra Git | Không | `aitasker.postman_environment.json` | `aitasker.postman_collection.json` |

## Mối quan hệ giữa ba khái niệm

```text
Workspace (Không gian kiểm thử AITasker)
 ├── Collection  (aitasker.postman_collection.json)  ── 6 Flows / 98 REST APIs + Scripts + Examples
 └── Environment (aitasker.postman_environment.json) ── AITasker-Local (baseUrl, Tokens, Dynamic IDs)
```

Collection mô tả **"gọi API nào, kiểm tra gì"**, Environment quyết định **"gọi tới đâu, bằng token nào"**, Workspace quyết định **"ai được dùng và sửa"**.

## Quy trình áp dụng trong AITasker

1. Khởi chạy Backend AITasker tại `http://localhost:8080` (SQL Server database `AITasker`).
2. Import `aitasker.postman_collection.json` và `aitasker.postman_environment.json`, chọn Environment **`AITasker-Local`**.
3. Chạy nhóm **1. Auth, Token & User** để đăng ký tài khoản và đăng nhập 3 vai trò — script tự lưu `clientToken`, `expertToken`, `adminToken`, `refreshToken`.
4. Chạy lần lượt các nhóm Flow nghiệp vụ còn lại, kiểm tra kết quả tại tab **Test Results** và đối chiếu với các **Example Response** đã lưu sẵn.
