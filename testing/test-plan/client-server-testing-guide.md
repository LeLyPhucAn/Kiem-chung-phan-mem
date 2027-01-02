# Ghi Chú Kiểm Thử Độc Lập Theo Kiến Trúc Client–Server

Tài liệu tóm tắt ngắn gọn để mọi thành viên nắm cách kiểm thử từng tầng độc lập và khoanh vùng lỗi nhanh khi gặp sự cố giữa React SPA (Client) và Spring Boot REST API (Server).

---

## 1. Các tầng cần kiểm thử độc lập

| Tầng | Phạm vi chính | Công cụ sử dụng |
| :--- | :--- | :--- |
| **Client (Frontend React)** | Routing & guard (`GuestRoute`, `RoleRoute`), validate form, hiển thị dữ liệu, trạng thái loading/lỗi, gọi API đúng URL/header. | Oxlint, Vite build, CodeceptJS (E2E), DevTools (`Network`, `Console`). |
| **Server (Backend Spring Boot)** | Controller/DTO validation, Service business logic, Security/JWT/RBAC, mã lỗi HTTP (`400/401/403/404/422/500`), WebSocket. | Postman + Data File `.json`, Newman CLI, JUnit 5, SonarQube. |
| **Database (SQL Server)** | Ràng buộc `NOT NULL`, `UNIQUE`, khóa ngoại, kiểu dữ liệu tiếng Việt (`NVARCHAR`), lưu đúng trạng thái giao dịch. | SSMS / Azure Data Studio, kiểm tra dữ liệu sau request API. |

---

## 2. Quy trình khoanh vùng lỗi khi Client / Unit Test bị lỗi

1. **Mở DevTools → Tab Network** (hoặc log Runner): xem URL, HTTP Method, Request Headers (`Authorization`), Request Payload và Response Body.
2. **Gọi lại đúng request đó trên Postman / Swagger** (tách khỏi Frontend):
   - Nếu **Postman lỗi giống UI** → **Lỗi Backend / DB**.
   - Nếu **Postman chạy đúng (`200`), UI vẫn lỗi** → **Lỗi Frontend** (sai URL, sai mapping tên trường JSON ví dụ `isRead` vs `read`, lỗi state/render, hoặc CORS).
3. **Đọc mã HTTP Status để phân loại nhanh:**
   - **CORS / `Network Error`:** Frontend gọi sai `VITE_API_URL`, Backend chưa bật `OPTIONS` (`KI-06`) hoặc server chưa chạy.
   - **`400` / `422`:** Payload sai format, thiếu trường bắt buộc, hoặc vi phạm quy tắc nghiệp vụ.
   - **`401`:** Chưa gửi `Bearer Token`, token hết hạn hoặc sai chữ ký JWT.
   - **`403`:** Đã đăng nhập nhưng sai vai trò (`Role`) hoặc bị chặn quyền sở hữu tài nguyên (IDOR).
   - **`404`:** Sai đường dẫn endpoint hoặc ID không tồn tại trong DB.
   - **`500`:** Lỗi xử lý chưa bắt ở Server/DB (`NullPointerException`, thiếu cột `NOT NULL` như `KI-01`, vi phạm unique constraint như `KI-10`) → mở log console Backend đọc stack trace.

---

## 3. Phân biệt nhanh các mảng kiểm thử trong dự án

| Hạng mục | Vai trò trong AITasker | Ví dụ cụ thể |
| :--- | :--- | :--- |
| **Postman API Test** | Kiểm tra chức năng & hành vi REST API theo SRS (Positive/Negative, Data File `.json`). | Gửi `POST /api/payments/deposit`, kiểm tra `200` và `remainingAmount`. |
| **Unit Test (JUnit 5)** | Kiểm tra từng hàm/lớp Java độc lập ở tầng Service/Controller (có mock DB). | Test logic tính tiền hoặc validate trong `PaymentServiceImpl`. |
| **Độ đo (Metrics)** | Đo chất lượng & độ bao phủ: Bugs, Vulnerabilities, Code Smells, Coverage, Response Time. | SonarQube Dashboard, JaCoCo (`Sprint 5`), `pm.response.responseTime`. |
| **Chức năng (Functional)** | Kiểm tra hệ thống làm đúng nghiệp vụ trong SRS v1.1 hay không. | Tạo Job → nộp Proposal → chấp nhận → nạp tiền → hoàn tất Project → Review. |
| **Phi chức năng (Non-Functional)** | Kiểm tra bảo mật (Auth/JWT/RBAC/IDOR), hiệu năng phản hồi, mã hóa tiếng Việt, khả năng bảo trì. | Chặn tài khoản `BANNED` (`KI-03`), thời gian phản hồi `< 2000ms`, quét bảo mật SonarQube. |
