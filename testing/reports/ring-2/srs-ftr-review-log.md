# Biên Bản Rà Soát Kỹ Thuật Chính Thức (FTR) — `docs/SRS.md` v1.0 → v1.1

## 1. Thông tin cuộc họp & Kiểm tra đầu vào (Entry Check)
- **Moderator:** Lê Lý Phúc An
- **Thành viên tham gia:** Đủ 6/6 thành viên (Lê Lý Phúc An, Mai Hoàng Danh, Vũ Duy Thái, Nguyễn Ngọc Minh Tuấn, Phan Cảnh Hậu, Nguyễn Tấn Bão)
- **Thời gian họp chốt FTR:** `25/12/2026 — 20:30`
- **Tài liệu đầu vào:** `docs/SRS.md` (v1.0), `testing/reports/ring-2/srs-review-checklist.md`, 6/6 phiếu `testing/reports/ring-2/ftr/review-*.md`

### Entry Check
- [x] Tài liệu `docs/SRS.md` v1.0 đầy đủ 5 Chương + 2 Phụ lục, đánh số mục/bảng rõ ràng
- [x] Checklist FTR (`srs-review-checklist.md`) đã được phát cho 6/6 thành viên trên nhánh `ring-2-static-testing`
- [x] Đủ **6/6 phiếu rà soát độc lập** `ftr/review-*.md` cho toàn bộ 6 Flow & Chương 1–5

### Tình trạng tiếp nhận phiếu rà soát cá nhân

| STT | Thành viên | Phạm vi phụ trách | Phiếu rà soát | Trạng thái | Số phát hiện |
| :-: | :--- | :--- | :--- | :-: | :-: |
| 1 | Lê Lý Phúc An | Chương 1–2 & Flow 1 | `ftr/review-an.md` | Đã nộp | `6` (5 Major, 1 Minor) |
| 2 | Mai Hoàng Danh | Flow 2 (Expert, Portfolio, Service, Review) | `ftr/review-danh.md` | Đã nộp (PR #22) | `9` (8 Major, 1 Minor) |
| 3 | Vũ Duy Thái | Flow 3 (Job, Proposal, AI, Recommendation) | `ftr/review-thai.md` | Đã nộp (PR #18) | `12` (7 Major, 5 Minor) |
| 4 | Nguyễn Ngọc Minh Tuấn | Flow 4 (Project, Milestone, Delivery, File) | `ftr/review-tuan.md` | Đã nộp (PR #12) | `5` (4 Major, 1 Minor) |
| 5 | Phan Cảnh Hậu | Flow 5 (Payment Escrow, Withdrawal, Dispute) | `ftr/review-hau.md` | Đã nộp (PR #16) | `5` (5 Major, 0 Minor) |
| 6 | Nguyễn Tấn Bão | Flow 6 & Chương 4–5 | `ftr/review-bao.md` | Đã nộp (PR #20) | `15` (11 Major, 4 Minor) |

---

## 2. Nhật ký phát hiện & Quyết định (Log → Thảo luận → Quyết định)

*(Quy ước quyết định: `Accept` = cập nhật trực tiếp vào `docs/SRS.md` v1.1 · `Defer` = giữ nguyên quy tắc làm Test Oracle, ghi chú hành vi baseline tại Mục 4.5 SRS v1.1 và chuyển lỗi mã nguồn sang `testing/bug-reports/known-issues.md` để lập Bug ở Ring 3–4 · `Accept + Defer` = vừa cập nhật SRS v1.1 vừa ghi nhận lỗi mã nguồn vào `known-issues.md` · `Reject` = giữ nguyên tài liệu.)*

| Log_ID | Nguồn phiếu | Vị trí SRS | Loại | Mức độ | Tóm tắt vấn đề | Quyết định | Trạng thái sửa |
| :-: | :--- | :--- | :-: | :-: | :--- | :-: | :-: |
| `LOG-01` | `FTR-AN-01` (`review-an.md`) | Bảng 0.1, `NFR-08`, Mục 4.5 | `Wrong` | `Major` | SRS ghi đã áp bản vá P0 Ring 1 và `43/43` JUnit đạt, trong khi baseline `main` (`v0.1.0`) giữ nguyên mã nguồn gốc (chưa vá `deposit` 500 và lỗi context một số `@WebMvcTest`). | `Accept` | `Done` (SRS v1.1) |
| `LOG-02` | `FTR-AN-02` (`review-an.md`) | `UC-02 (E3)`, `BR-03` | `Wrong` | `Major` | `AuthServiceImpl.login()`, `CustomUserDetails`, `JwtFilter` chưa chặn tài khoản `BANNED` / `SUSPENDED`. | `Defer` | `Deferred` (`KI-03`, ghi chú Mục 4.5) |
| `LOG-03` | `FTR-AN-03` (`review-an.md`) | `UC-02 (E4)`, Phụ lục A (STT 5–7) | `Wrong` | `Major` | `/api/auth/token/*` trả HTTP `200` + `success: false` khi lỗi; `/revoke` không kiểm tra quyền sở hữu token (IDOR). | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-04`) |
| `LOG-04` | `FTR-AN-04` (`review-an.md`) | `NFR-04` | `Wrong` | `Major` | `AuthServiceImpl` đọc trực tiếp `X-Forwarded-For` bỏ qua cờ `trustForwardedHeader`; `SecurityConfig` thiếu `OPTIONS` trong danh sách CORS methods. | `Defer` | `Deferred` (`KI-05`, `KI-06`, ghi chú Mục 4.5) |
| `LOG-05` | `FTR-AN-05` (`review-an.md`) | Bảng 3.1, Mục 3.3, `FR-01` | `Missing` | `Major` | Mục 3.3 thiếu đặc tả `UC-03` (Khôi phục mật khẩu) và `UC-04` (`/api/users/me`); `RegisterRequest` / `ResetPasswordRequest` chỉ có `@Size(min=6)` chưa có `max`. | `Accept` | `Done` (SRS v1.1) |
| `LOG-06` | `FTR-AN-06` (`review-an.md`) | Mục 1.5 (`[6]`), Mục 4.5 | `Wrong` | `Minor` | Tham chiếu nhánh cũ `ring-1-setup-srs-postman`; `SecurityConfig` khai báo path thừa/lệch `/api/expert/**` (số ít) và `/api/client/**`. | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-07`) |
| `LOG-07` | `FTR-THAI-01` (`review-thai.md`) | `UC-10 (E4)`, `BR-11`, STT 30, 32 | `Wrong` | `Major` | `GET /api/proposals/job/{jobId}` và `GET /api/proposals/{id}` không kiểm tra quyền sở hữu (lỗ hổng IDOR xem giá thầu của người khác). | `Defer` | `Deferred` (`KI-08`, ghi chú Mục 4.5) |
| `LOG-08` | `FTR-THAI-02` (`review-thai.md`) | Bảng 2.3, `BR-10`, STT 29, 31 | `Wrong` | `Major` | `ProposalController` thiếu `@PreAuthorize("hasRole('EXPERT')")`, tài khoản `CLIENT` khác hoặc `ADMIN` vẫn nộp được Proposal. | `Defer` | `Deferred` (`KI-09`, ghi chú Mục 4.5) |
| `LOG-09` | `FTR-THAI-03` (`review-thai.md`) | `UC-10 (E3)`, `BR-12` | `Wrong` | `Major` | `ProposalService.acceptProposal()` không kiểm tra `job.status == OPEN` hay đã có Proposal `ACCEPTED`, gây lỗi unique DB `500` thay vì `422`. | `Defer` | `Deferred` (`KI-10`, ghi chú Mục 4.5) |
| `LOG-10` | `FTR-THAI-04` (`review-thai.md`) | `UC-07 (E4)`, `BR-08`, `BR-09`, STT 26–27 | `Wrong` | `Major` | `JobService.delete()` không kiểm tra khóa ngoại Proposal/Project gây `500`; `PUT/DELETE /api/jobs/{id}` gắn `@PreAuthorize("hasRole('CLIENT')")` chặn `ADMIN` (Admin xóa qua `/api/admin/jobs/{id}`). | `Accept + Defer` | `Done` (`BR-08` SRS v1.1) / `Deferred` (`KI-11`) |
| `LOG-11` | `FTR-THAI-05` (`review-thai.md`) | Bảng 4.2 (dòng `JobPost`) | `Extra` | `Major` | Trạng thái `CLOSED` và `CANCELLED` chỉ khai báo trong enum `JobStatus`, chưa có API/luồng chuyển đổi ở Baseline v1.0. | `Accept` | `Done` (ghi chú Bảng 4.2 & Mục 4.5 SRS v1.1) |
| `LOG-12` | `FTR-THAI-06` (`review-thai.md`) | Bảng 2.1, 2.2, Mục 2.4, `UC-06`/`07`, `BR-23`, STT 36–37 | `Wrong` | `Major` | Mâu thuẫn phân quyền AI Assistant (`CLIENT`/`EXPERT` ở UC vs `Authenticated` ở STT 36–37 & code); mã nguồn hỗ trợ 3 AI provider (`gemini`, `openai`, `ollama`). **Chốt FTR:** tách rõ `CLIENT` (`/job-assistant`) và `EXPERT` (`/service-generator`) trong SRS; lập lỗi thiếu `@PreAuthorize` của code. | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-28`) |
| `LOG-13` | `FTR-THAI-07` (`review-thai.md`) | `UC-06`, `UC-07`, `UC-08`, `FR-06`, `BR-23`, STT 36–43 | `Missing` | `Major` | Thiếu schema đầu ra `JobAssistantResponse` (`currency`) & `ServiceGeneratorResponse` (5 trường), bảng mã lỗi ngoại lệ AI (`400`/`422`/`503`), ngoại lệ `404` `expertId`; thiếu kiểm tra role `EXPERT` ở `saveFeedback`, thiếu param `prompt` / sai `sortBy` gây `500`. | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-12`) |
| `LOG-14` | `FTR-THAI-08` (`review-thai.md`) | `UC-10`, `FR-04`, `FR-05` | `Missing` | `Minor` | `ProposalResponseDTO` chưa trả về `duration`; `bidAmount` dùng `@Min(0)` (**chốt FTR:** giữ biên `>= 0`); `JobPostRequest` / `ProposalRequestDTO` thiếu `@Size(max=...)` so với cột `255` ký tự. | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-13`) |
| `LOG-15` | `FTR-THAI-09` (`review-thai.md`) | `FR-04`, `NFR-02`, STT 22–28 | `Wrong` | `Minor` | `JobController` trả trực tiếp DTO / `PageResponse` / `204` (không bọc `ApiResponse<T>`); `GET /api/jobs/search` chỉ tìm `keyword` theo `title` và trả `List` không phân trang. | `Accept` | `Done` (SRS v1.1) |
| `LOG-16` | `FTR-THAI-10` (`review-thai.md`) | `UC-08`, `BR-22`, STT 38–41 | `Ambiguous` | `Minor` | `BR-22` chưa nêu công thức chi tiết `SkillScore`, quy tắc làm tròn và hành vi chạy lại `< 50.0`; `recommendationAccuracy` gán bằng `averageMatchScoreOfAccepted`; `/api/recommendations/history/{jobId}` trả nhầm message. | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-14`) |
| `LOG-17` | `FTR-THAI-11` (`review-thai.md`) | Bảng 5.1 (STT 7–10), `NFR-02` | `Wrong` | `Minor` | Bảng 5.1 thiếu ràng buộc `NOT NULL`, 3 index của `proposals`, `created_at`; cột `VARCHAR`/`TEXT` trên SQL Server gây lỗi tiếng Việt có dấu. | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-15`) |
| `LOG-18` | `FTR-THAI-12` (`review-thai.md`) | `FR-04`, `FR-05`, `FR-06` | `Missing` | `Minor` | Chưa nêu định dạng `YYYY-MM-DD` cho `deadline`/`deadlineBefore`, hành vi khi `minBudget > maxBudget` (trả `[]`), biên `page >= 0, size >= 1`. | `Accept` | `Done` (SRS v1.1) |
| `LOG-19` | `FTR-TUAN-01` (`review-tuan.md`) | Bảng 2.3, `BR-27` | `Wrong` | `Major` | `DELETE /api/files/{id}` gắn `@PreAuthorize("hasRole('EXPERT')")`, chặn `CLIENT` xóa tệp do chính mình tải lên (`403`). | `Defer` | `Deferred` (`KI-16`, ghi chú Mục 4.5) |
| `LOG-20` | `FTR-TUAN-02` (`review-tuan.md`) | `FR-07` | `Wrong` | `Major` | `CreateProjectRequest.endDate` thiếu `@NotNull` gây `NullPointerException` ở `ProjectServiceImpl` (L90); `UpdateProjectRequest` chỉ kiểm tra `@Future` trên `endDate`. | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-17`) |
| `LOG-21` | `FTR-TUAN-03` (`review-tuan.md`) | Bảng 3.1, Mục 3.3 | `Missing` | `Major` | Mục 3.3 thiếu đặc tả chi tiết `UC-11` (Quản lý Project) và `UC-12` (Tạo & Cập nhật Milestone). | `Accept` | `Done` (SRS v1.1) |
| `LOG-22` | `FTR-TUAN-04` (`review-tuan.md`) | `BR-17`, Mục 4.5 | `Wrong` | `Major` | `GET /api/milestones/project/{projectId}` chưa kiểm tra `currentUser` thuộc Project (IDOR). | `Defer` | `Deferred` (`KI-18`, ghi chú Mục 4.5) |
| `LOG-23` | `FTR-TUAN-05` (`review-tuan.md`) | `UC-14`, `FR-07` | `Ambiguous` | `Minor` | Chưa tách rõ HTTP status, kiểu trả về và giới hạn `note` giữa `POST /api/deliveries` (`201`, `<=2000`) và `PUT /api/milestones/{id}/submit` (`200`, `<=5000`). | `Accept` | `Done` (SRS v1.1) |
| `LOG-24` | `FTR-HAU-01` (`review-hau.md`) | `BR-16`, Mục 4.5 | `Wrong` | `Major` | `PaymentServiceImpl.deposit()` (L52–58) không gán `remainingAmount = amount` (cột `NOT NULL`), dẫn tới HTTP `500`. | `Defer` | `Deferred` (`KI-01`, ghi chú Mục 4.5) |
| `LOG-25` | `FTR-HAU-02` (`review-hau.md`) | `BR-17`, Mục 4.5 | `Wrong` | `Major` | `PaymentController` / `PaymentServiceImpl.deposit()` & `release()` chỉ kiểm tra role `CLIENT`, không so sánh `clientId` với chủ Project (IDOR tài chính). | `Defer` | `Deferred` (`KI-19`, ghi chú Mục 4.5) |
| `LOG-26` | `FTR-HAU-03` (`review-hau.md`) | `BR-25`, Mục 4.5 | `Wrong` | `Major` | `DisputeServiceImpl.createDispute()` (L53–81) chỉ lưu Dispute, không chuyển trạng thái Project sang `DISPUTED`. **Chốt FTR:** giữ `BR-25` làm Test Oracle (khóa dự án khi có tranh chấp) và lập lỗi `KI-20`. | `Defer` | `Deferred` (`KI-20`, ghi chú Mục 4.5) |
| `LOG-27` | `FTR-HAU-04` (`review-hau.md`) | `BR-26`, Mục 4.5 | `Wrong` | `Major` | `DisputeServiceImpl.resolveDispute()` (L147–158) không kiểm tra `paymentId` có thuộc đúng Project đang tranh chấp hay không. | `Defer` | `Deferred` (`KI-21`, ghi chú Mục 4.5) |
| `LOG-28` | `FTR-HAU-05` (`review-hau.md`) | Mục 4.2 (Hình 4.6, Bảng 4.2) | `Extra` | `Major` | Hình 4.6 có nhánh Admin từ chối rút tiền (`PENDING → REJECTED`), nhưng `AdminPaymentController` chỉ có API `approve`, chưa có API từ chối. | `Accept` | `Done` (ghi chú Bảng 4.2 & Mục 4.5 SRS v1.1) |
| `LOG-29` | `FTR-BAO-01` (`review-bao.md`) | Mục 4.3 (`BR-03`) | `Wrong` | `Major` | Đồng phát hiện với `LOG-02` và bổ sung: cả interceptor WebSocket cũng không kiểm tra `status` của user `BANNED`/`SUSPENDED`; API ban chỉ cập nhật cột trong DB. | `Defer` | `Deferred` (gộp vào `KI-03`, ghi chú Mục 4.5) |
| `LOG-30` | `FTR-BAO-02` (`review-bao.md`) | `UC-17 (E2)`, `BR-27` | `Wrong` | `Major` | `JwtHandshakeChannelInterceptor` chỉ xử lý frame `CONNECT`, không kiểm tra `SUBSCRIBE`; mọi user đăng nhập đều subscribe được `/topic/projects/{projectId}` (IDOR WebSocket). | `Defer` | `Deferred` (`KI-22`, ghi chú Mục 4.5) |
| `LOG-31` | `FTR-BAO-03` (`review-bao.md`) | `UC-17` (bước 5), `FR-10` | `Wrong` | `Major` | `ChatWebSocketController.getCurrentUser` bỏ qua `Principal`, đọc từ `SecurityContextHolder` (không được nạp cho luồng WebSocket) → nguy cơ NPE khi gửi `/app/chat.send` (cần chạy xác nhận). | `Defer` | `Deferred` (`KI-23`, ghi chú Mục 4.5) |
| `LOG-32` | `FTR-BAO-04` (`review-bao.md`) | `FR-10` | `Wrong` | `Major` | `ChatMessageRequest` không gắn `@Valid` / ràng buộc `content`; SRS thiếu đầu vào `receiverId` và `saveMessage` không kiểm tra `receiverId` có thuộc Project không. | `Accept + Defer` | `Done` (`FR-10` SRS v1.1) / `Deferred` (`KI-24`) |
| `LOG-33` | `FTR-BAO-05` (`review-bao.md`) | `NFR-07` | `Wrong` | `Major` | `auditLogService.log` chỉ được gọi trong `AuthServiceImpl` (`LOGIN_SUCCESS`, `LOGIN_FAILED`); các thao tác quản trị chưa ghi `audit_logs`. **Chốt FTR:** giữ `NFR-07` làm chuẩn kiểm toán và lập lỗi `KI-25`. | `Defer` | `Deferred` (`KI-25`, ghi chú Mục 4.5) |
| `LOG-34` | `FTR-BAO-06` (`review-bao.md`) | `NFR-07`, `FR-12` | `Wrong` | `Major` | Enum `AnalyticsEvent` có 21 giá trị nhưng thực tế chỉ `19/21` sự kiện được ghi (`JOB_CLOSED`, `PROJECT_CANCELLED` không ghi), khiến `activeJobs` không giảm khi Job đóng. | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-26`) |
| `LOG-35` | `FTR-BAO-07` (`review-bao.md`) | `FR-12`, Phụ lục A (STT 91) | `Wrong` | `Major` | `DashboardSummaryResponse` không có trường `openDisputes` hay thống kê tranh chấp như SRS mô tả. | `Accept` | `Done` (SRS v1.1) |
| `LOG-36` | `FTR-BAO-08` (`review-bao.md`) | `FR-12` | `Ambiguous` | `Major` | Chưa định nghĩa công thức KPI: `projectSuccessRate` = `PROJECT_COMPLETED / tổng Project * 100`, `proposalAcceptanceRate` = `PROPOSAL_ACCEPTED / tổng Proposal * 100` (làm tròn 2 chữ số); 3 trường `topSkillsDemanded`, `aiPromptAcceptanceRate`, `totalAiPromptsServiceGenerator` luôn rỗng/0. | `Accept` | `Done` (SRS v1.1) |
| `LOG-37` | `FTR-BAO-09` (`review-bao.md`) | `FR-12`, Phụ lục A (STT 80, 83, 85) | `Wrong` | `Major` | 3 API Admin (`users`, `jobs`, `projects`) không có tham số lọc `status` (`users` chỉ lọc `keyword`, `role`; `jobs`/`projects` chỉ có `page`, `size`); `UserSummaryResponse` không trả `status`. | `Accept` | `Done` (SRS v1.1) |
| `LOG-38` | `FTR-BAO-10` (`review-bao.md`) | Mục 4.5 (ý 4), Phụ lục A (STT 96–97) | `Wrong` | `Major` | `NotificationController` trả trực tiếp entity `Notification` (kèm quan hệ `recipient`), không dùng `NotificationResponse`; với Lombok + `boolean isRead`, khóa JSON dự kiến là `read` (cần chạy xác nhận). | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-27`) |
| `LOG-39` | `FTR-BAO-11` (`review-bao.md`) | Mục 4.5 (ý 5) | `Wrong` | `Minor` | Do `MAIL_HOST=smtp.gmail.com` mặc định, `JavaMailSender` vẫn thử kết nối SMTP, gặp lỗi rồi mới fallback ghi console; `/api/email/test` trả thành công kể cả khi gửi SMTP thất bại. | `Accept` | `Done` (SRS v1.1) |
| `LOG-40` | `FTR-BAO-12` (`review-bao.md`) | Mục 4.2 (Bảng 4.2, Hình 4.1, 4.3) | `Wrong` | `Major` | Đồng phát hiện với `LOG-11` và mở rộng: ngoài `JobStatus` `CLOSED`/`CANCELLED`, `ProjectStatus` `CANCELLED` cũng không có luồng gán tự động ngoài API Admin `PUT /api/projects/{id}`. | `Accept` | `Done` (ghi chú Bảng 4.2 & Mục 4.5 SRS v1.1) |
| `LOG-41` | `FTR-BAO-13` (`review-bao.md`) | `NFR-02` | `Wrong` | `Minor` | Bổ sung cùng `LOG-15`: ngoài `JobController`, `MessageController` & `NotificationController` trả thẳng `List`/entity; lỗi validation trả `Map`; `AuditLog` trả Spring `Page` trong `ApiResponse`. | `Accept` | `Done` (SRS v1.1) |
| `LOG-42` | `FTR-BAO-14` (`review-bao.md`) | `NFR-08` | `Wrong` | `Minor` | Đồng phát hiện với `LOG-01`: đếm tĩnh trên `main` có `44` chú thích `@Test` trong `11` file (chưa chạy kiểm chứng thực tế `mvn test` — khảo sát ở Ring 3). | `Accept` | `Done` (SRS v1.1) |
| `LOG-43` | `FTR-BAO-15` (`review-bao.md`) | Mục 4.5 (phần dẫn) | `Ambiguous` | `Minor` | Đồng phát hiện với `LOG-06`: cần ghi rõ baseline là nhánh `main` kèm mã commit (`f31cbbb` / tag `v0.1.0`). | `Accept` | `Done` (SRS v1.1) |
| `LOG-44` | `FTR-DANH-01` (`review-danh.md`) | `FR-02`, Phụ lục A (STT 12) | `Wrong` | `Major` | SRS ghi tham số `GET /api/experts/search` là `skill, minExp, maxRate`, thực tế `ExpertController` (L47–52) nhận `skill, minRating, minExperience` và `ExpertServiceImpl` (L48–56) bỏ qua `minRating`. | `Accept + Defer` | `Done` (SRS v1.1) / `Deferred` (`KI-29`) |
| `LOG-45` | `FTR-DANH-02` (`review-danh.md`) | Bảng 2.3, `UC-06` | `Extra` | `Major` | SRS ghi CRUD và ngoại lệ sửa Portfolio của người khác, thực tế `PortfolioController` (L25–48) chỉ có `POST`, `GET`, `DELETE` (không có `PUT`). | `Accept` | `Done` (SRS v1.1) |
| `LOG-46` | `FTR-DANH-03` (`review-danh.md`) | `FR-02`, `UC-06` (bước 1) | `Missing` | `Major` | `UpdateExpertProfileRequest` (L11–27) dùng `@NotBlank` cho `fullName`, `title`, `skills` (chuỗi toàn khoảng trắng bị từ chối) và `@NotNull` + `@PositiveOrZero` cho `experienceYears`, `hourlyRate`. | `Accept` | `Done` (SRS v1.1) |
| `LOG-47` | `FTR-DANH-04` (`review-danh.md`) | Phụ lục A (STT 10, 14, 20–21), Bảng 5.1 | `Ambiguous` | `Major` | `ExpertMapper` trả `expert_profiles.id` tại `/api/experts/me`, trong khi `expertId` (Portfolio) và `revieweeId` (Review) dùng `users.id` — SRS chưa phân biệt rõ hai khóa này. | `Accept` | `Done` (SRS v1.1) |
| `LOG-48` | `FTR-DANH-05` (`review-danh.md`) | `UC-06 (E2)`, Phụ lục A (STT 15, 18–19) | `Missing` | `Major` | `PortfolioServiceImpl` & `ServicePackageServiceImpl` tra cứu bản ghi trước (`404 Not Found`) rồi mới kiểm tra quyền sở hữu (`403 Forbidden`). | `Accept` | `Done` (SRS v1.1) |
| `LOG-49` | `FTR-DANH-06` (`review-danh.md`) | `FR-11` | `Wrong` | `Major` | SRS ghi `EXPERT_TO_CLIENT` nhưng `common/enums/ReviewType.java` (L3–5) khai báo sai chính tả là `EXPERT_TO_cLIENT` (chữ `c` thường). | `Defer` | `Deferred` (`KI-30`, ghi chú `FR-11` & Mục 4.5) |
| `LOG-50` | `FTR-DANH-07` (`review-danh.md`) | `FR-11`, `BR-24`, `UC-21` | `Ambiguous` | `Major` | `ReviewService` (L66–71, L112–129) gán thẳng `type` từ request mà không so khớp chiều đánh giá với vai trò thật của người gửi (Client có thể gửi `type` của Expert). | `Accept + Defer` | `Done` (`BR-24` SRS v1.1) / `Deferred` (`KI-31`) |
| `LOG-51` | `FTR-DANH-08` (`review-danh.md`) | `UC-21 (E1)` | `Missing` | `Major` | Chưa tách rõ thứ tự kiểm tra của `ReviewService` (L46–118): Project/Reviewee không tồn tại (`404`), chưa `COMPLETED` (`400`), sai thành viên (`403`), review trùng (`422`). | `Accept` | `Done` (SRS v1.1) |
| `LOG-52` | `FTR-DANH-09` (`review-danh.md`) | `UC-06` (bước 4), `FR-03` | `Ambiguous` | `Minor` | `PUT /api/services/{id}` (`UpdateServicePackageRequest` L10–19) bắt buộc gửi đủ 3 trường `packageName`, `price`, `deliveryDays` ngay cả khi chỉ đổi giá. | `Accept` | `Done` (SRS v1.1) |

---

## 3. Quyết định chốt các điểm thảo luận tại buổi họp `20:30` ngày `25/12`

1. **`LOG-12` (`FTR-THAI-06` — AI Assistant):** **Chốt tách vai trò** — `POST /api/ai/job-assistant` thuộc `CLIENT`, `POST /api/ai/service-generator` thuộc `EXPERT` trong SRS v1.1; ghi lỗi thiếu `@PreAuthorize` của code vào `KI-28`.
2. **`LOG-14` (`FTR-THAI-08` — `Proposal.bidAmount`):** **Chốt giữ `>= 0`** — khớp `@Min(0)` trong code.
3. **`LOG-26` (`FTR-HAU-03` — `BR-25` Mở Dispute):** **Chốt giữ `BR-25`** — yêu cầu chuyển Project sang `DISPUTED` làm Test Oracle, giữ `KI-20` lập Bug ở vòng sau.
4. **`LOG-33` (`FTR-BAO-05` — `NFR-07` Audit Log):** **Chốt giữ `NFR-07`** — yêu cầu ghi log cả thao tác quản trị, giữ `KI-25` lập Bug ở vòng sau.

---

## 4. Tổng hợp & Kết luận phê duyệt (Đủ 6/6 phiếu FTR)
- **Tổng số phát hiện đã ghi nhận:** `52` (Major: `40`, Minor: `12`)
- **Kết quả quyết định:** Accept: `22` · Accept + Defer: `14` · Defer: `16` · Reject: `0`
- **Kết luận cuộc họp:** `[ ] Chấp nhận` · `[x] Chấp nhận có chỉnh sửa (phát hành docs/SRS.md v1.1)` · `[ ] Không chấp nhận`
- **Theo dõi chỉnh sửa (Follow-up):** Hoàn tất cập nhật toàn bộ mục `Accept` từ đủ 6/6 phiếu vào `docs/SRS.md` (`v1.1`, kèm bảng `Revision History`) và tổng hợp đủ `KI-01`..`KI-31` vào `testing/bug-reports/known-issues.md` ngày `25/12/2026`. Đã xác minh `0` file thay đổi trong `app/`.
