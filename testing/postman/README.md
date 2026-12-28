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
| **Flow 2** | `aitasker-flow2.postman_collection.json` | `Expert`, `Portfolio`, `ServicePackage`, `Review` | 12 | Đã kiểm thử, đủ 12 `pm.test` & Example (xác nhận local 12/12 PASS ở Sprint 2) |
| **Flow 3** | `aitasker-flow3.postman_collection.json` | `Job`, `Proposal`, `AiAssistant`, `Recommendation` | 22 | Đã kiểm thử, đủ 22 `pm.test` & Example (22/22) |
| **Flow 4** | `aitasker-flow4.postman_collection.json` | `Project`, `Milestone`, `Delivery`, `FileStorage` | 18 | Đã kiểm thử, đủ 18 `pm.test` & Example (18/18) |
| **Flow 5** | `aitasker-flow5.postman_collection.json` | `Payment`, `Withdrawal`, `AdminPayment`, `Dispute`, `AdminDispute` | 18 | Đã kiểm thử, đủ 18 `pm.test` & 18 Example *(ghi nhận Bug `KI-01` `deposit 500` trên `main`)* |
| **Flow 6** | `aitasker-flow6.postman_collection.json` | `Admin` (15), `Message` (1), `Notification` (2), `Email` (1) | 19 | Đã kiểm thử, đủ 19 `pm.test` & 19 Example (đồng bộ theo `AITasker-Local`) |

## 3. Hướng dẫn chạy nhanh

1. Bật SQL Server (database `AITasker`) và chạy Backend Spring Boot tại `http://localhost:8080` (xem `docs/SETUP.md`).
2. Mở Postman → **`Ctrl + O`** → Import `aitasker.postman_collection.json` và `aitasker.postman_environment.json`.
3. Ở góc trên bên phải Postman, chọn Environment **`AITasker-Local`**.
4. Chạy các request đăng ký/đăng nhập trong thư mục **`1. Auth, Token & User`** để script tự lưu `clientToken`, `expertToken`, `adminToken`, `refreshToken`, sau đó thực thi các Flow tiếp theo.

## 4. Chạy Data-Driven & Công cụ miễn phí (Sprint 3+)

- Thư mục `testing/postman/data/` chứa 6 file dữ liệu đầu vào/kỳ vọng (`flow1-data.json` → `flow6-data.json`) để chạy kiểm thử lặp Positive & Negative.
- Xem hướng dẫn đọc `pm.iterationData`, chạy **Newman CLI** không giới hạn lượt và dùng **VS Code Extension miễn phí** (`Postman for VS Code`, `Thunder Client`, `REST Client`) tại `testing/postman/data/README.md`.
