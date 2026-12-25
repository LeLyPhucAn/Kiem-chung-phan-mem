# Phiếu Rà Soát Độc Lập SRS (FTR) — Nguyễn Tấn Bão

## 1. Thông tin rà soát
- **Người rà soát:** Nguyễn Tấn Bão
- **Tài liệu rà soát:** `docs/SRS.md` (v1.0)
- **Phạm vi phụ trách:** Flow 6 (Admin, Analytics, Audit, Message, Notification, Email) & Chương 4–5
- **Package mã nguồn đối chiếu:** `admin`, `analytics`, `audit`, `message`, `notification`, `websocket`
- **Ngày thực hiện:** `25/12/2026`

## 2. Danh sách phát hiện

*(Điền tất cả các sai lệch, thiếu sót hoặc điểm mơ hồ tìm được khi đối chiếu `docs/SRS.md` với mã nguồn. Thêm dòng mới nếu cần.)*

| ID | Vị trí trong SRS (Mục / Bảng) | Loại lỗi (`Missing` / `Wrong` / `Extra` / `Ambiguous`) | Mức độ (`Major` / `Minor`) | Mô tả vấn đề & đối chiếu mã nguồn | Đề xuất chỉnh sửa tài liệu |
| :-: | :--- | :-: | :-: | :--- | :--- |
| `FTR-BAO-01` | Mục 4.3, BR-03 | `Wrong` | `Major` | SRS: tài khoản `BANNED`/`SUSPENDED` không được đăng nhập và không dùng được token cũ. Code: `AuthServiceImpl.login` không kiểm tra `status`; `CustomUserDetails.isEnabled()`/`isAccountNonLocked()` luôn trả `true`; `JwtFilter` và interceptor WebSocket không kiểm tra `status`. API ban chỉ đổi giá trị trong CSDL. | Giữ BR-03, ghi rõ ở Mục 4.5 là chưa triển khai; lập lỗi mã nguồn (đề xuất Defer). |
| `FTR-BAO-02` | Mục 3.3 UC-17 (E2); Mục 4.3 BR-27 | `Wrong` | `Major` | SRS: người ngoài Project bị từ chối khi subscribe. Code: `JwtHandshakeChannelInterceptor` chỉ xử lý `CONNECT`, không kiểm tra `SUBSCRIBE`; user đã đăng nhập bất kỳ có thể đăng ký `/topic/projects/{projectId}`. | Giữ yêu cầu, ghi chú chưa triển khai ở Mục 4.5; lập lỗi bảo mật (Defer). |
| `FTR-BAO-03` | Mục 3.3 UC-17 bước 5; Mục 4.1 FR-10 | `Wrong` | `Major` | `ChatWebSocketController.getCurrentUser` bỏ qua tham số `principal`, lấy user từ `SecurityContextHolder`. Không thấy cấu hình nào nạp context này cho luồng WebSocket, nên `/app/chat.send` nhiều khả năng ném `NullPointerException` (suy luận tĩnh, cần chạy xác nhận). | Lập lỗi mã nguồn (Defer); ghi chú ở Mục 4.5 sau khi xác nhận. |
| `FTR-BAO-04` | Mục 4.1, FR-10 | `Wrong` | `Major` | SRS: `content` không rỗng. Code: `ChatMessageRequest` không có ràng buộc và không có `@Valid`. SRS cũng không nêu `receiverId`; `saveMessage` chỉ kiểm tra người nhận tồn tại, không kiểm tra thuộc Project. | Thêm `receiverId` vào đầu vào; ghi rõ quy tắc cho `content` và `receiverId`, đánh dấu phần chưa triển khai. |
| `FTR-BAO-05` | Mục 4.4, NFR-07 | `Wrong` | `Major` | SRS: thao tác quản trị được ghi vào `audit_logs`. Code: `auditLogService.log` chỉ được gọi trong `AuthServiceImpl` (LOGIN_SUCCESS, LOGIN_FAILED); ban/unban, xóa Job, duyệt/ẩn/xóa gói đều không ghi. | Sửa thành chỉ ghi đăng nhập, hoặc giữ yêu cầu và lập lỗi (Defer). |
| `FTR-BAO-06` | Mục 4.4, NFR-07; Mục 4.1 FR-12 | `Wrong` | `Major` | SRS: 21 loại sự kiện được ghi. Code: enum có 21 giá trị nhưng `JOB_CLOSED` và `PROJECT_CANCELLED` không được ghi ở đâu. Hệ quả: `activeJobs` = tổng số sự kiện `JOB_CREATED`, không giảm khi Job đóng. | Ghi đúng 19/21 sự kiện đang được ghi; nêu ảnh hưởng tới `activeJobs`. |
| `FTR-BAO-07` | Mục 4.1 FR-12; Phụ lục A #91 | `Wrong` | `Major` | SRS nêu Dashboard có `openDisputes` / tranh chấp. `DashboardSummaryResponse` không có trường nào về Dispute. | Bỏ `openDisputes` và "tranh chấp", hoặc đánh dấu chưa triển khai. |
| `FTR-BAO-08` | Mục 4.1, FR-12 | `Ambiguous` | `Major` | Không định nghĩa công thức KPI, nên không có oracle kiểm thử. Code: `projectSuccessRate` = số sự kiện `PROJECT_COMPLETED` / tổng Project × 100; `proposalAcceptanceRate` = `PROPOSAL_ACCEPTED` / tổng Proposal × 100. `topSkillsDemanded`, `aiPromptAcceptanceRate`, `totalAiPromptsServiceGenerator` luôn rỗng/0. | Bổ sung công thức, nguồn dữ liệu, cách làm tròn (2 chữ số) và ghi rõ các trường chưa triển khai. |
| `FTR-BAO-09` | Phụ lục A #80, #83, #85; FR-12 | `Wrong` | `Major` | SRS ghi lọc `status` cho users, jobs, projects. Cả ba controller không có tham số `status` (users chỉ có `keyword`, `role`; jobs/projects chỉ có `page`, `size`). `UserSummaryResponse` cũng không trả `status`. | Bỏ `status` khỏi ba endpoint; ghi rõ response users không có trạng thái. |
| `FTR-BAO-10` | Mục 4.5, ý 4; Phụ lục A #96–97 | `Wrong` | `Major` | SRS: API thông báo trả `NotificationResponse` có khóa `isRead`. Code: `NotificationController` trả thẳng entity `Notification` (kèm quan hệ `recipient`), không có lớp `NotificationResponse` được dùng ở đây. Với Lombok + `boolean isRead`, khóa JSON dự kiến là `read` (cần chạy xác nhận). | Sửa mô tả theo entity và khóa JSON thực tế; lập lỗi về việc lộ entity (Defer). |
| `FTR-BAO-11` | Mục 4.5, ý 5 | `Wrong` | `Minor` | SRS: thiếu `MAIL_USERNAME`/`MAIL_PASSWORD` thì không kết nối SMTP. Cấu hình mặc định có `MAIL_HOST=smtp.gmail.com`, nên `JavaMailSender` vẫn được tạo, thử gửi, lỗi rồi mới ghi console. `/api/email/test` trả thành công kể cả khi gửi thất bại. | Mô tả đúng cơ chế fallback và kết quả trả về của API test. |
| `FTR-BAO-12` | Mục 4.2, Bảng 4.2 & Hình 4.1, 4.3 (JobPost, Project) | `Wrong` | `Major` | SRS có chuyển Job sang `CLOSED`/`CANCELLED` và Project sang `CANCELLED`. Code chỉ đặt Job `OPEN` và `IN_PROGRESS`; không thấy chỗ nào gán trực tiếp `CLOSED`, `CANCELLED` cho Job hay Project (cần kiểm tra thêm API cập nhật Project). | Đánh dấu các chuyển trạng thái này là chưa triển khai. |
| `FTR-BAO-13` | Mục 4.4, NFR-02 | `Wrong` | `Minor` | SRS: toàn bộ REST API trả `ApiResponse`/`PageResponse`/`BaseResponse`. `MessageController` và `NotificationController` trả thẳng `List`/entity; lỗi validation trả `Map`; audit logs trả `Page` của Spring trong `ApiResponse`. | Liệt kê các ngoại lệ. |
| `FTR-BAO-14` | Mục 4.4, NFR-08 | `Wrong` | `Minor` | SRS ghi `43/43` test đạt. Trên `main` đếm được 44 chú thích `@Test` trong 11 file (đếm tĩnh, chưa chạy). | Chạy `mvn test` rồi cập nhật số liệu kèm commit. |
| `FTR-BAO-15` | Mục 4.5, phần dẫn | `Ambiguous` | `Minor` | Mục này đối chiếu nhánh `ring-1-setup-srs-postman`, không nêu commit hay quan hệ với `main`. | Ghi baseline là `main` kèm mã commit. |

## 3. Tóm tắt số liệu
- **Tổng số phát hiện:** `15`
- **Phân theo mức độ:** Major: `11` · Minor: `4`
- **Phân theo loại:** Missing: `0` · Wrong: `13` · Extra: `0` · Ambiguous: `2`
- **Ghi chú thêm cho buổi họp FTR:** Ưu tiên chốt FTR-BAO-01, 02, 03 (bảo mật và chat). Đối chiếu bằng đọc mã tĩnh trên `main`, chưa chạy ứng dụng. Chương 5: số bảng (26) và tên bảng chính khớp ở mức kiểm tra entity, chưa soát ảnh ERD và chưa soát hết từng cột.
