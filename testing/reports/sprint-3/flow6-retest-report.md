# Báo Cáo Sửa Lỗi & Retest API — Flow 6 — Admin, Analytics, Audit, Message, Notification & WebSocket (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Nguyễn Tấn Bão |
| **Nhánh cá nhân** | `sprint-3/bao-flow6-fix-postman` |
| **Phạm vi API** | 19 request gốc (19 REST API + 1 WebSocket) |
| **Collection Postman** | `testing/postman/aitasker-flow6.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow6-data.json` |
| **Công cụ chạy test** | `[ ] Postman Runner  [ ] Newman CLI  [ ] VS Code Extension` |
| **Ngày hoàn thành GĐ1 / GĐ2** | GĐ1: `___/12/2026` · GĐ2: `___/12/2026` |

> - **Lưu ý:** Không sửa `auth/service/AuthServiceImpl.java` hay `security/*` (Phúc An phụ trách). Riêng WebSocket `/app/chat.send`, ghi rõ kết quả kiểm tra tĩnh hoặc kiểm tra bằng script/client STOMP nếu không chạy qua Postman REST.

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-03` *(WS)* & `KI-22` | `websocket/config/JwtHandshakeChannelInterceptor.java` | Kiểm tra `status == ACTIVE` và kiểm tra quyền thành viên Project ở frame `SUBSCRIBE` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-23` | `message/controller/ChatWebSocketController.java` | Lấy người dùng từ tham số `Principal` thay vì đọc `SecurityContextHolder` trực tiếp |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-24` | `message/dto/ChatMessageRequest.java`, `message/service/MessageService.java` | Gắn `@Valid`/`@NotBlank` cho `content` và kiểm tra `receiverId` thuộc cùng Project |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-25` | `audit/service/AuditLogService.java`, các `admin/*Controller.java` | Ghi `audit_logs` cho thao tác quản trị (Ban/Unban, xóa Job, duyệt/ẩn/xóa dịch vụ) |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-26` *(Rà soát)* | `analytics/service/AnalyticsService.java` | Kiểm tra sự kiện `JOB_CLOSED` / `PROJECT_CANCELLED`; ghi nhận trạng thái thực tế (không tạo luồng mới) |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-27` | `notification/controller/NotificationController.java` | Trả DTO `NotificationResponse` (không trả thẳng Entity JPA) và thống nhất khóa JSON `isRead` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `19 request gốc (19 REST API + 1 WebSocket)` | `___` | Gồm request gốc + Negative mới |
| Số request Positive PASS / tổng | `___ / ___` | `___ / ___` | |
| Số request Negative (`400/401/403/404/422`) | `___` | `___` | Bổ sung để bắt lỗi phân quyền/validation |
| Số assertion `pm.test` PASS / FAIL | `___ / ___` | `___ / ___` | Status + trường JSON + `responseTime` |
| Số dòng dữ liệu trong `flow6-data.json` | `0` | `___` | Đã chạy qua Runner/Newman không lỗi JSON |
| Thời gian phản hồi trung bình (ms) | `___ ms` | `___ ms` | Lấy từ kết quả Runner/Newman |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

*(Điền thêm dòng cho đầy đủ toàn bộ các API thuộc Flow 6 và các lỗi đã sửa.)*

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F6-TC01` | `GET /api/notifications` | Positive (`KI-27`) | Tài khoản `CLIENT` hợp lệ | `200 OK`, trả DTO có khóa `isRead`, không lộ mật khẩu/entity |  |  |
| `F6-TC02` | `POST /api/messages` *(hoặc WS)* | Negative (`KI-24`) | Gửi `content` rỗng hoặc `receiverId` ngoài Project | `400/403` |  |  |
| `F6-TC03` | `GET /api/admin/audit-logs` | Positive (`KI-25`) | Sau thao tác Ban/Unban user của `ADMIN` | `200 OK`, có bản ghi log tương ứng |  |  |
| `F6-TC04` | `GET /api/admin/users` | Negative (RBAC) | Tài khoản `CLIENT` gọi API `ADMIN` | `403 Forbidden` |  |  |
| `F6-TC__` | | | | | | |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Lưu tại `testing/evidence/sprint-3/` và dẫn link dưới đây:
  - `testing/evidence/sprint-3/flow6-retest-01.png` *(thay bằng tên ảnh thực tế)*
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - `[Ghi rõ Issue_ID hoặc ghi: Không có]`
- **Ghi chú review chéo (sáng Thứ 6):**
  - Đã review PR `#[số]` của `[Tên thành viên ghép cặp]`: `[OK / Cần sửa nhỏ]`
