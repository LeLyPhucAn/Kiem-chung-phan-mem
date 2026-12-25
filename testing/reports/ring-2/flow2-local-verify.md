# Báo cáo kiểm thử Postman Flow 2 trên máy cá nhân

**Kết quả: 12/12 PASS** · 0 thất bại · 0 bỏ qua · 0 lỗi thực thi

## 1. Thông tin kiểm tra

| Nội dung | Thông tin |
| --- | --- |
| Người thực hiện | Mai Hoàng Danh |
| Thời điểm | 20:05:03 ngày 25/12/2026 (giờ Việt Nam) |
| Nhánh kiểm thử | `ring-2/danh-flow2-verify`, tách từ `ring-2-static-testing` |
| Backend | Spring Boot 3.5.14, JDK 21, Maven 3.9.16, `http://localhost:8080` |
| Cơ sở dữ liệu | SQL Server, database `AITasker`, cổng 1433 |
| Collection | `testing/postman/aitasker-flow2.postman_collection.json` |
| Môi trường | `AITasker-Local` từ `testing/postman/aitasker.postman_environment.json` |
| Cách chạy | Postman Collection Runner, 1 lượt, sử dụng token Client và Expert |
| Dữ liệu Review | Project 3 đã hoàn thành, Client 2 đánh giá Expert 3 |

Bản Backend chạy local có điều chỉnh khởi tạo `remainingAmount` trong `PaymentServiceImpl` để chuẩn bị dữ liệu. Kết quả dưới đây chỉ tính 12 yêu cầu của collection Flow 2.

## 2. Kết quả chạy 12 API Flow 2

| STT | Phương thức và đường dẫn | Vai trò | HTTP kỳ vọng | HTTP thực tế | pm.test | Phản hồi |
| :-: | :--- | :--- | :-: | :-: | :-: | ---: |
| 1 | `GET /api/experts/me` | EXPERT | 200 | 200 | PASS | 159 ms |
| 2 | `PUT /api/experts/me` | EXPERT | 200 | 200 | PASS | 68 ms |
| 3 | `GET /api/experts/search` | CLIENT | 200 | 200 | PASS | 96 ms |
| 4 | `POST /api/experts/portfolio` | EXPERT | 200/201 | 200 | PASS | 183 ms |
| 5 | `GET /api/experts/portfolio/{expertId}` | CLIENT | 200 | 200 | PASS | 29 ms |
| 6 | `DELETE /api/experts/portfolio/{id}` | EXPERT | 200/204 | 200 | PASS | 64 ms |
| 7 | `POST /api/services` | EXPERT | 200/201 | 200 | PASS | 49 ms |
| 8 | `GET /api/services` | CLIENT | 200 | 200 | PASS | 76 ms |
| 9 | `PUT /api/services/{id}` | EXPERT | 200 | 200 | PASS | 68 ms |
| 10 | `DELETE /api/services/{id}` | EXPERT | 200/204 | 200 | PASS | 147 ms |
| 11 | `POST /api/reviews` | CLIENT | 200/201 | 200 | PASS | 111 ms |
| 12 | `GET /api/reviews/user/{id}` | CLIENT | 200 | 200 | PASS | 46 ms |

## 3. Minh chứng và tổng kết

Cả 12 API trả về HTTP 200 và đạt điều kiện kiểm tra mã HTTP trong collection. Runner ghi nhận tổng thời gian **8 giây 690 ms**, trung bình **91 ms** cho mỗi phản hồi. Kết quả này chưa đánh giá đầy đủ nội dung phản hồi hay các trường hợp dữ liệu không hợp lệ.

### Expert và Portfolio · 6/6 PASS

![Kết quả Runner cho API 1–6](../../evidence/flow2-runner-01.webp)

### Service Package và Review · 6/6 PASS

![Kết quả Runner cho API 7–12](../../evidence/flow2-runner-02.webp)
