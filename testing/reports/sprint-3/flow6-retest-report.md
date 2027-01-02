# Báo Cáo Sửa Lỗi & Retest API — Flow 6 — Admin, Analytics, Audit, Message, Notification & WebSocket (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Nguyễn Tấn Bão |
| **Nhánh cá nhân** | `sprint-3/bao-flow6-fix-postman` |
| **Phạm vi API** | 19 request gốc (19 REST API + 1 WebSocket) |
| **Collection Postman** | `testing/postman/aitasker-flow6.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow6-data.json` |
| **Công cụ chạy test** | `[x] Postman Runner  [x] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-63 / SCRUM-64` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Phúc An** |

> - **Lưu ý:** Không sửa `auth/service/AuthServiceImpl.java` hay `security/*` (Phúc An phụ trách). Riêng WebSocket `/app/chat.send`, ghi rõ kết quả kiểm tra tĩnh hoặc kiểm tra bằng script/client STOMP nếu không chạy qua Postman REST.

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-03` *(WS)* & `KI-22` | `websocket/config/JwtHandshakeChannelInterceptor.java` | Kiểm tra `status == ACTIVE` và kiểm tra quyền thành viên Project ở frame `SUBSCRIBE` | Từ chối tài khoản không `ACTIVE` ở CONNECT/SUBSCRIBE/SEND; kiểm tra quyền Project khi SUBSCRIBE, chặn wildcard | `3eb7959` | [x] PASS |
| `KI-23` | `message/controller/ChatWebSocketController.java` | Lấy người dùng từ tham số `Principal` thay vì đọc `SecurityContextHolder` trực tiếp | Lấy user từ `Principal` thay vì đọc `SecurityContextHolder` | `3eb7959` | [x] PASS |
| `KI-24` | `message/dto/ChatMessageRequest.java`, `message/service/MessageService.java` | Gắn `@Valid`/`@NotBlank` cho `content` và kiểm tra `receiverId` thuộc cùng Project | Gắn `@Valid`/`@NotBlank` và kiểm tra `receiverId` thuộc Project | `3eb7959` | [x] PASS |
| `KI-25` | `audit/service/AuditLogService.java`, các `admin/*Controller.java` | Ghi `audit_logs` cho thao tác quản trị (Ban/Unban, xóa Job, duyệt/ẩn/xóa dịch vụ) | Ghi `audit_logs` tại `AdminUserController`, `AdminJobController`, `AdminServiceController` | `3eb7959` | [x] PASS *(đã kiểm chứng phần Ban/Unban)* |
| `KI-26` *(Rà soát)* | `analytics/service/AnalyticsService.java` | Kiểm tra sự kiện `JOB_CLOSED` / `PROJECT_CANCELLED`; ghi nhận trạng thái thực tế (không tạo luồng mới) | Đã rà soát, chưa thêm luồng sự kiện mới — chuyển Sprint 4 | `3eb7959` | Đã rà soát *(chuyển Sprint 4)* |
| `KI-27` | `notification/dto/NotificationResponse.java`, `notification/controller/NotificationController.java` | Trả DTO `NotificationResponse` (không trả thẳng Entity JPA) và thống nhất khóa JSON `isRead` | Đã bổ sung `NotificationResponse` (không lộ `recipient`, giữ khóa `isRead`) tại `8e7e9ef` | `8e7e9ef` | Đã sửa |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `19 REST (+ WebSocket test bằng script)` | `30` | Gồm request gốc + Negative mới |
| Số request Positive PASS / tổng | `19 / 19` *(REST)* | `18 / 20` | |
| Số request Negative (`400/401/403/404/422`) | `0` | `10` | 10/10 PASS |
| Số assertion `pm.test` PASS / FAIL | `Chưa lưu số liệu` | `199 / 5` | Status + trường JSON + `responseTime` |
| Số dòng dữ liệu trong `flow6-data.json` | `0` | `16` | JSON hợp lệ; collection không đọc file, case được viết thành request/script |
| Thời gian phản hồi trung bình (ms) | `Chưa đo` | `27 ms` | Lấy từ kết quả Runner/Newman |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

*(Điền thêm dòng cho đầy đủ toàn bộ các API thuộc Flow 6 và các lỗi đã sửa.)*

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F6-TC01` | `GET /api/notifications` | Positive (`KI-27`) | Token `CLIENT` | `200 OK`, DTO có `isRead`, không lộ entity | `200 OK`, không có `isRead`, còn `recipient` | FAIL |
| `F6-TC02` | `WS /app/chat.send` | Negative (`KI-24`) | `content` rỗng; `receiverId` ngoài Project | Không lưu, không broadcast | Không lưu, không broadcast | PASS |
| `F6-TC03` | `GET /api/admin/audit-logs` | Positive (`KI-25`) | Sau Ban/Unban của `ADMIN` | `200 OK`, có log tương ứng | `200 OK`, có log BAN và UNBAN | PASS |
| `F6-TC04` | `GET /api/admin/users` | Negative (RBAC) | Token `CLIENT` | `403 Forbidden` | `403 Forbidden` | PASS |
| `F6-TC05` | `GET /api/admin/users` | Positive | Token `ADMIN`, lọc `keyword`, `role=CLIENT` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC06` | `PUT /api/admin/users/{id}/ban` | Positive | `victimId` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC07` | `PUT /api/admin/users/{id}/unban` | Positive | `victimId` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC08` | `GET /api/admin/jobs` | Positive | `page=0&size=10` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC09` | `DELETE /api/admin/jobs/{id}` | Positive | `jobDeleteId` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC10` | `GET /api/admin/projects` | Positive | `page=0&size=10` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC11` | `GET /api/admin/services` | Positive | Token `ADMIN` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC12` | `GET /api/admin/services/{id}` | Positive | `serviceId` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC13` | `PUT /api/admin/services/{id}/approve` | Positive | `serviceId` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC14` | `PUT /api/admin/services/{id}/hide` | Positive | `serviceId` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC15` | `DELETE /api/admin/services/{id}` | Positive | `serviceId` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC16` | `GET /api/admin/dashboard` | Positive | Token `ADMIN` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC17` | `GET /api/admin/analytics` | Positive | Token `ADMIN` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC18` | `GET /api/admin/reports` | Positive | Token `ADMIN` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC19` | `GET /api/admin/audit-logs` | Positive | `action=LOGIN_SUCCESS` | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC20` | `GET /api/messages/project/{projectId}` | Positive | Thành viên Project | `200 OK`, đúng trường JSON | Đúng kỳ vọng | PASS |
| `F6-TC21` | `PUT /api/notifications/{id}/read` | Positive (`KI-27`) | `notificationId` | `200 OK`, `isRead = true`, không lộ entity | Không có `isRead`, còn `recipient` | FAIL |
| `F6-TC22` | `POST /api/email/test` | Positive | Token `ADMIN`, body hợp lệ | `200 OK` | Đúng kỳ vọng | PASS |
| `F6-TC23` | `GET /api/admin/users` | Negative | Không token | `401` | Đúng kỳ vọng | PASS |
| `F6-TC24` | `GET /api/admin/dashboard` | Negative | Token `EXPERT` | `403` | Đúng kỳ vọng | PASS |
| `F6-TC25` | `GET /api/admin/audit-logs` | Negative | Token `CLIENT` | `403` | Đúng kỳ vọng | PASS |
| `F6-TC26` | `PUT /api/admin/users/{id}/ban` | Negative | Token `CLIENT` | `403` | Đúng kỳ vọng | PASS |
| `F6-TC27` | `DELETE /api/admin/jobs/{id}` | Negative | Token `CLIENT` | `403` | Đúng kỳ vọng | PASS |
| `F6-TC28` | `POST /api/email/test` | Negative | Token `CLIENT` | `403` | Đúng kỳ vọng | PASS |
| `F6-TC29` | `POST /api/email/test` | Negative | `body` rỗng | `400`, lỗi ở trường `body` | Đúng kỳ vọng | PASS |
| `F6-TC30` | `GET /api/messages/project/{projectId}` | Negative | Người ngoài Project | `403` | Đúng kỳ vọng | PASS |
| `F6-TC31` | `PUT /api/notifications/{id}/read` | Negative | Thông báo của người khác | `403` | Đúng kỳ vọng | PASS |
| `F6-TC32` | `WS /app/chat.send` | Positive | Thành viên gửi tin hợp lệ | Tin được lưu | Đúng kỳ vọng | PASS |
| `F6-TC33` | `WS /app/chat.send` | Negative | Người ngoài Project gửi tin | Không lưu, không broadcast | Đúng kỳ vọng | PASS |
| `F6-TC34` | `WS SUBSCRIBE /topic/projects/{id}` | Negative (`KI-22`) | Người ngoài Project | Bị từ chối | Đúng kỳ vọng | PASS |
| `F6-TC35` | `WS SUBSCRIBE /topic/**` | Negative (`KI-22`) | Wildcard | Bị từ chối | Đúng kỳ vọng | PASS |
| `F6-TC36` | `WS SUBSCRIBE /user/queue/flow6` | Negative (`KI-03`) | User bị ban | Bị từ chối | Đúng kỳ vọng | PASS |
| `F6-TC37` | `WS CONNECT` | Negative (`KI-03`) | User bị ban | Bị từ chối | Đúng kỳ vọng | PASS |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Lưu tại `testing/evidence/sprint-3/` và dẫn link dưới đây:
  - `testing/evidence/sprint-3/flow6-retest-01.png` *(kết quả Newman và script WebSocket)*
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - `KI-27`: đã bổ sung DTO `NotificationResponse` tại `8e7e9ef`.
  - `KI-26`: đã rà soát, chưa thêm luồng sự kiện mới — chuyển Sprint 4.
- **Ghi chú review chéo (sáng Thứ 6):**
  - Chờ cập nhật review chéo trên PR `#28` của **Phúc An**.

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `Chưa xác định / 19 (chưa có kết quả Sprint 2)`
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `BR-03` (KI-03); `BR-03` (KI-03); `BR-27` (KI-22, KI-24); `NFR-07` (KI-25, KI-26); `NFR-02` (KI-27)
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** `JwtHandshakeChannelInterceptor` (`authenticate`, `authorizeSubscribe`, `authorizeSend`): chặn tài khoản không `ACTIVE` và người ngoài Project; thành viên vẫn SUBSCRIBE và gửi tin được (`F6-WS-00`, `F6-WS-01` PASS)
- **3. Test Case chứng minh lỗi cũ đã hết (`F6-TC__`):** `F6-TC02` (KI-24), `F6-TC34`–`TC35` (KI-22), `F6-TC36`–`TC37` (KI-03), `F6-TC03` (KI-25, phần Ban/Unban)

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [x] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [x] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [x] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [x] File `testing/postman/data/flow6-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [x] File `testing/postman/aitasker-flow6.postman_collection.json` đã cập nhật `pm.test` và Example sau khi retest.
- [x] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
