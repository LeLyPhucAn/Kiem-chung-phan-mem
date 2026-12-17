# Khái niệm cơ bản trong Postman (ELearning 1)

Tài liệu tóm tắt 3 khái niệm nền tảng khi kiểm thử API bằng Postman: **Workspace**, **Environment**, **Collection**, kèm cách chúng được dùng trong dự án AITasker (Flow 6).

## 1. Workspace

**Workspace** là không gian làm việc – nơi chứa và tổ chức mọi thứ liên quan đến một dự án API: collection, environment, mock server, monitor, tài liệu…

| Loại workspace | Ai nhìn thấy | Dùng khi |
|---|---|---|
| Personal | Chỉ mình bạn | Thử nghiệm cá nhân, học tập |
| Team (Internal) | Các thành viên được mời trong team | Làm việc nhóm trong một dự án |
| Partner | Tổ chức/đối tác được mời | Chia sẻ API với bên ngoài |
| Public | Mọi người | Tài liệu API công khai |

_(Tên gọi và các loại workspace có thể thay đổi theo phiên bản Postman.)_

- **Vai trò:** gom tài nguyên theo dự án, phân quyền xem/sửa cho từng thành viên, đồng bộ qua cloud để cả nhóm dùng chung một bản.
- **Trong dự án:** cả nhóm dùng một Team workspace; mỗi Flow (1…6) có collection riêng nằm chung workspace.

## 2. Environment

**Environment** là một tập **biến (key – value)** đại diện cho một ngữ cảnh chạy (Local, Staging, Production). Đổi environment là đổi toàn bộ giá trị biến mà **không phải sửa request**.

- **Cú pháp dùng biến:** `{{tenBien}}`, ví dụ `{{baseUrl}}/api/admin/users`.
- **Initial value và Current value:**
  - *Initial value* được đồng bộ lên cloud và chia sẻ cho team.
  - *Current value* chỉ nằm trên máy bạn và là giá trị thực sự dùng khi gửi request.
  - Dữ liệu nhạy cảm (token, mật khẩu) nên để ở *Current value* hoặc đặt kiểu **secret** để không bị chia sẻ/lộ.
- **Phạm vi biến** (ưu tiên từ cao xuống thấp): Local → Data → **Environment** → Collection → Global.
- **Cập nhật từ script:** `pm.environment.set("adminToken", token)` để lưu token sau bước đăng nhập, các request sau tự dùng lại.
- **Trong dự án:** environment `AITasker Flow6 Local` có `baseUrl` (`http://localhost:8080`), `adminToken`, `clientToken`, `expertToken` và các id động (`projectId`, `serviceId`, `notificationId`…).

## 3. Collection

**Collection** là một nhóm **request có thứ tự**, có thể chia thành **folder**, dùng để lưu, chạy lại, chia sẻ và tài liệu hoá API.

Một collection có thể đính kèm:
- **Authorization** (Bearer token…) dùng chung hoặc riêng từng request;
- **Pre-request script** và **Tests** (`pm.test`, `pm.expect`) để chuẩn bị dữ liệu và tự động kiểm tra response;
- **Biến của collection** và **tài liệu mô tả**;
- **Example response** – response mẫu được lưu kèm request để làm tài liệu/mock.

Collection có thể chạy tuần tự bằng **Collection Runner** hoặc dòng lệnh **Newman**, và xuất/nhập dưới dạng file JSON (schema v2.1) để đưa lên Git.

- **Trong dự án:** `aitasker-flow6.postman_collection.json` gồm 19 API Flow 6 (chia 9 folder theo nhóm chức năng), folder `00 Setup` chuẩn bị dữ liệu và folder `99` kiểm thử âm (401/403/404/422).

## So sánh nhanh

| | Workspace | Environment | Collection |
|---|---|---|---|
| Là gì | Không gian chứa tài nguyên | Tập biến theo ngữ cảnh | Tập request có thứ tự |
| Mục đích | Tổ chức, cộng tác | Đổi môi trường dễ dàng | Chạy, kiểm thử, tài liệu hoá API |
| Ví dụ trong dự án | Team workspace của nhóm | `AITasker Flow6 Local` | `aitasker-flow6` |
| Lưu ra Git | Không | File `*.postman_environment.json` | File `*.postman_collection.json` |

## Mối quan hệ giữa ba khái niệm

```
Workspace
 ├── Collection  ── request dùng {{baseUrl}}, {{adminToken}} …
 └── Environment ── cung cấp giá trị cho các biến đó (Local / Staging / Prod)
```

Collection mô tả **"gọi API nào, kiểm tra gì"**, Environment quyết định **"gọi tới đâu, bằng token nào"**, Workspace quyết định **"ai được dùng và sửa"**.

## Áp dụng trong Flow 6

1. Chọn environment `AITasker Flow6 Local`.
2. Chạy folder `00 Setup`: đăng nhập, script lưu `adminToken` / `clientToken` vào environment.
3. Các request F6-01…F6-19 dùng `{{baseUrl}}` và các token đó; mỗi request có test script kiểm tra mã trạng thái và cấu trúc response.
4. Đổi `baseUrl` sang máy chủ khác là có thể chạy lại toàn bộ collection mà không sửa request nào.
