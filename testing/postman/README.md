# Bộ Kiểm Thử Postman — AITasker (98 REST APIs)

Thư mục này chứa bộ Postman Collection tổng hợp, Environment dùng chung và các tệp Flow chi tiết của dự án **AITasker**.

## 1. Tệp chuẩn dùng chung (Import 2 tệp này vào Postman)

| Tệp | Vai trò | Quy mô |
| :--- | :--- | :--- |
| `aitasker.postman_collection.json` | Collection tổng hợp toàn bộ hệ thống (Schema v2.1.0) | **98 REST API** (30 Controllers, chia 6 Main Flows) |
| `aitasker.postman_environment.json` | Environment **`AITasker-Local`** dùng chung | **31 biến `camelCase`** (`baseUrl`, token 3 vai trò, các biến ID động) |
| `postman-concepts.md` | Tài liệu tóm tắt 3 khái niệm Postman (ELearning 1) | `Workspace`, `Environment`, `Collection` |

## 2. Danh sách các tệp Collection theo từng Main Flow

| Flow | Tệp chi tiết | Phạm vi Controllers | Số REST API | Trạng thái |
| :-: | :--- | :--- | :-: | :--- |
| **Flow 1** | `aitasker-flow1.postman_collection.json` | `Auth`, `RefreshToken`, `User`, `AdminTest` | 9 | Đã kiểm thử & đủ Example (17/17) |
| **Flow 2** | `aitasker-flow2.postman_collection.json` | `Expert`, `Portfolio`, `ServicePackage`, `Review` | 12 | Đã kiểm thử, đủ 12 Test Script & Example *(Leader hoàn thiện bù cho Ring 1)* |
| **Flow 3** | `Flow3_Job_Proposal_AI_Recommendation.postman_collection.json` | `Job`, `Proposal`, `AiAssistant`, `Recommendation` | 22 | Đã kiểm thử & đủ Example (22/22) |
| **Flow 4** | `aitasker-flow4.postman_collection.json` | `Project`, `Milestone`, `Delivery`, `FileStorage` | 18 | Đã kiểm thử & đủ Example (18/18) |
| **Flow 5** | `aitasker-flow5.postman_collection.json` | `Payment`, `Withdrawal`, `AdminPayment`, `Dispute`, `AdminDispute` | 18 | Đã kiểm thử, đủ 18 Test Script & 18 Example *(ghi nhận Bug P0 `deposit 500` trên `main`)* |
| **Flow 6** | `aitasker-flow6.postman_collection.json` | `Admin` (15), `Message` (1), `Notification` (2), `Email` (1) | 19 | Đã kiểm thử, đủ 43 Test Script & 43 Example |

## 3. Hướng dẫn chạy nhanh

1. Bật SQL Server (database `AITasker`) và chạy Backend Spring Boot tại `http://localhost:8080` (xem `docs/SETUP.md`).
2. Mở Postman → **`Ctrl + O`** → Import `aitasker.postman_collection.json` và `aitasker.postman_environment.json`.
3. Ở góc trên bên phải Postman, chọn Environment **`AITasker-Local`**.
4. Chạy các request đăng ký/đăng nhập trong thư mục **`1. Auth, Token & User`** để script tự lưu `clientToken`, `expertToken`, `adminToken`, `refreshToken`, sau đó thực thi các Flow tiếp theo.
