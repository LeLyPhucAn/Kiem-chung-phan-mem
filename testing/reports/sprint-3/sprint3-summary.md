# Báo Cáo Tổng Kết — Sprint 3 (`28/12/2026 – 01/01/2027`)

- **Hệ thống (SUT):** AITasker — `30` REST Controllers (`98` REST API) + `1` WebSocket (`/app/chat.send`), `26` JPA Entities
- **Nhánh tích hợp:** `sprint-3-fix-api-postman-tools` → dự kiến merge vào `main` (tag **`v0.3.0`**) **sau khi gộp PR Flow 2 sáng `02/01/2027`**
- **Báo cáo cộng dồn 3 Sprint:** [progress-summary.md](../progress-summary.md)
- **Tài liệu liên quan:** [docs/SRS.md](../../../docs/SRS.md) v1.1 · [known-issues.md](../../bug-reports/known-issues.md) · [screen-flow.md](../../test-plan/screen-flow.md) · [sonarqube-report.md](sonarqube-report.md)
- **Phạm vi Sprint 3:** Sửa đúng các lỗi trong `known-issues.md` theo phân vùng package/file Java, chưa thêm tính năng mới, giữ nguyên `KI-02` (JUnit context) và `KI-15` (SQL Server `VARCHAR → NVARCHAR`) chuyển Sprint sau.

> **Trạng thái bản cập nhật `01/01/2027`:** Đã merge **`5/6` PR** (`#25`, `#26`, `#27`, `#28`, `#29`) và bổ sung commit rà soát sau merge **`8e7e9ef`** trên nhánh tuần. Phần GĐ2 Flow 2 của **Mai Hoàng Danh** đang chừa chỗ để cập nhật sáng `02/01/2027`.

---

## 1. Bảng tổng kết công việc Sprint 3 theo thành viên (chi tiết API & lỗi đã sửa)

| Thành viên | Mã Jira (`SCRUM-xx`) | Nhánh cá nhân | Lỗi đã sửa (GĐ1) | API đã kiểm thử & sản phẩm (GĐ2) | Minh chứng GitHub (PR / Commit) | Tỷ lệ hoàn thành | Tồn đọng / Ghi chú |
| :--- | :-: | :--- | :--- | :--- | :--- | :-: | :--- |
| **Lê Lý Phúc An** *(Leader)* | `SCRUM-53`, `SCRUM-54` | `sprint-3/an-tools-ci-and-flow1` | • Sửa `KI-03` (Auth/JWT), `KI-04`, `KI-05`, `KI-06`, `KI-07` (`75d6f99`).<br>• Phát hiện & sửa thêm `KI-33`, `KI-34` (FE), `KI-35`, `KI-36` (`5a0c3e3`).<br>• Hậu kiểm sau merge (`8e7e9ef`): sửa `KI-27`, `KI-32`, `ValidationUtils.java` L21, `RecommendationService.java` L137 (`isAccepted`), `AiAssistantControllerTest.java` L94 và Flow 4 `N8`. | • Dàn khung Sprint 3, CI `4` job, SonarQube (`Quality Gate: Passed`), CodeceptJS (`2 passed // 4s`), Screen Flow (`27` route / `23` component).<br>• Retest **Flow 1** (`9` REST API / `27` req: `17` gốc + `9` Security/Negative + `1` Data-Driven): `POST /api/auth/{register,login,forgot-password,reset-password}`, `GET /api/users/me`, `GET /api/admin/test`, `POST /api/auth/token/{verify,refresh,revoke}`, `OPTIONS /api/auth/login`, `GET /api/files/999999`, `PUT /api/admin/users/{id}/{ban,unban}`.<br>• Runner `73/73` PASS (`62ms`); Newman `flow1-data.json` (`8` dòng) `24/24` PASS (`61ms`); tổng **`97/97` PASS**. | **PR `#28`** (Merged `c37e261`)<br>Commits: `75d6f99`, `5a0c3e3`, `b2d4355`, `b6f1be1`<br>Sau merge: `8e7e9ef` | **`100%`** | Chờ merge PR Flow 2 của Danh sáng `02/01` để chốt `v0.3.0`. |
| **Mai Hoàng Danh** | `SCRUM-55`, `SCRUM-56` | `sprint-3/danh-flow2-fix-postman` | • GĐ1 đã sửa `KI-29` (`ExpertServiceImpl.java` lọc `minRating`), `KI-30` (`ReviewType.java` đổi `EXPERT_TO_cLIENT` → `EXPERT_TO_CLIENT`), `KI-31` (`ReviewService.java` kiểm tra `type` khớp vai trò người gửi). | • `[Chờ bổ sung sáng 02/01/2027: retest 12 API Flow 2 (Expert, Portfolio, ServicePackage, Review), flow2-data.json, flow2-retest-report.md, ảnh minh chứng và mở PR]`. | Commit GĐ1: `3bb8016` *(chưa mở PR)* | **`50%`** *(tạm ghi)* | Đã xong GĐ1; chờ nộp GĐ2 & mở PR sáng `02/01/2027`. |
| **Vũ Duy Thái** | `SCRUM-57`, `SCRUM-58` | `sprint-3/thai-flow3-fix-postman` | • Sửa `KI-08`, `KI-09`, `KI-10`, `KI-11`, `KI-13` trên `6` file Java (`JobService`, `JobPostRequest`, `ProposalController`, `ProposalService`, `ProposalRequestDTO`, `ProposalResponseDTO`). | • Retest **Flow 3** (`22` REST API gốc: `7` Job, `7` Proposal, `2` AI `503`, `6` Recommendation + `12` Negative/BVA/Security + `1` Data-Driven = `35` req): `POST/GET/PUT/DELETE /api/jobs/**`, `POST/GET/PUT /api/proposals/**`, `POST /api/ai/{job-assistant,service-generator}`, `GET /api/ai/recommend-experts/{jobId}`, `/api/recommendations/**`, `/api/admin/recommendations/**`.<br>• Newman Full `104/104` PASS (`67ms`); Data `flow3-data.json` (`10` dòng) `28/28` PASS (`86ms`); tổng **`132/132` PASS**, `2` ảnh minh chứng. | **PR `#27`** (Merged `14c5f26`)<br>Commits: `8d16525`, `c68586a` | **`100%`** | Chờ review chéo PR của Hoàng Danh sáng `02/01`; `KI-15` chuyển Sprint 4 theo kế hoạch. |
| **Nguyễn Ngọc Minh Tuấn** | `SCRUM-59`, `SCRUM-60` | `sprint-3/tuan-flow4-fix-postman` | • Sửa `KI-16`, `KI-17`, `KI-18` (Flow 4) + hỗ trợ sửa `KI-28`, `KI-12`, `KI-14` (Flow 3 AI/Rec) trên `8` file Java (`FileStorageController`, `CreateProjectRequest`, `ProjectServiceImpl`, `MilestoneController`, `MilestoneServiceImpl`, `AiAssistantController`, `RecommendationController`, `RecommendationService`). | • Retest **Flow 4** (`18` REST API gốc + `9` ca sửa lỗi/Negative = `27` req): `Project`, `Milestone` (gồm `release-payment` gỡ nới lỏng → **`200 OK`** sau cherry-pick `KI-01`), `Delivery`, `File` (`DELETE /api/files/{id}` cho `CLIENT`), cùng các ca kiểm tra `KI-28`/`KI-12`/`KI-14` (`ai/*`, `recommendations/*`).<br>• Runner **`81/81` PASS** (`62ms`), `flow4-data.json` (`6` dòng), `1` ảnh minh chứng; đã review chéo PR `#25` của Hậu. | **PR `#26`** (Merged `cb630ed`)<br>Commits: `ffa1534`, `7b9fde7`, `54eed41` | **`100%`** | Hậu kiểm: Leader đã bổ sung 2 mục review từ Hậu ở `8e7e9ef` (`sortBy=isAccepted` và ca `N8` truyền `nonExpertUserId` thật thay `null`). |
| **Phan Cảnh Hậu** | `SCRUM-61`, `SCRUM-62` | `sprint-3/hau-flow5-fix-postman` | • Sửa `KI-01` sớm (`e4db49e`, mở nút thắt cho Tuấn/Danh), `KI-19`, `KI-20`, `KI-21` (`0ae7899`).<br>• Sửa lỗi JSON lặp vô hạn ở `Payment.java` (`@JsonIgnoreProperties`, `f227f9e`, Leader đã duyệt). | • Retest **Flow 5** (`18` REST API gốc: `5` Payment, `2` Withdrawal, `4` AdminPayment, `6` Dispute, `1` AdminDispute + `3` Negative + `1` Data-Driven = `22` req): `/api/payments/{deposit,release,{id}/refund,transactions/*}`, `/api/withdrawals/**`, `/api/admin/payments/**`, `/api/disputes/**`, `/api/admin/disputes`.<br>• **`8/18` API chuyển FAIL/Blocked → PASS**; Runner **`72/72` PASS** (`21ms`); Newman `flow5-data.json` (`3` dòng) **`7/7` PASS** (`21ms`), `3` ảnh minh chứng; đã review chéo PR `#26` của Tuấn. | **PR `#25`** (Merged `32c081e`)<br>Commits: `e4db49e`, `0ae7899`, `f227f9e`, `61828b1` | **`100%`** | Phát hiện **`KI-37`** (`Project` còn `DISPUTED` sau `resolve`) chuyển Sprint 4. |
| **Nguyễn Tấn Bão** | `SCRUM-63`, `SCRUM-64` | `sprint-3/bao-flow6-fix-postman` | • Sửa `KI-03` (WS), `KI-22`, `KI-23`, `KI-24`, `KI-25` trên `8` file Java (`JwtHandshakeChannelInterceptor`, `ChatWebSocketController`, `ChatMessageRequest`, `MessageService`, `AuditLogService`, `AdminJobController`, `AdminServiceController`, `AdminUserController`) và rà soát `KI-26`. | • Retest **Flow 6** (`19` REST API gốc + `1` WebSocket `/app/chat.send` qua script `flow6-ws-test.mjs` + `10` Negative/RBAC = `30` req REST): `/api/admin/{users,jobs,projects,services,dashboard,analytics,reports,audit-logs}`, `/api/messages/project/{projectId}`, `/api/notifications/**`, `/api/email/test`, và `WS CONNECT/SUBSCRIBE/SEND`.<br>• Newman **`199/204` PASS** (`27ms` — `5` FAIL do `KI-27` chưa sửa ở PR `#29`), `flow6-data.json` (`16` dòng), `1` ảnh minh chứng. | **PR `#29`** (Merged `9feadc0`)<br>Commits: `3eb7959`, `569e383` | **`100%`** | Leader đã bổ sung DTO `NotificationResponse` sửa `KI-27` & chuyển đúng đường dẫn `flow6-retest-01.png` tại `8e7e9ef`; chờ chạy xác nhận lại `F6-TC01`/`F6-TC21`. |

---

## 2. Tóm tắt nắm việc cho từng thành viên (đọc trước buổi vấn đáp)

Mỗi thành viên đọc đúng tiểu mục của mình để trả lời gọn khi giảng viên kiểm tra phần việc đã làm:

### 2.1. Lê Lý Phúc An — Leader (`SCRUM-53`, `SCRUM-54` — Flow 1, Tools & CI)
- **Phạm vi được giao:** Thiết lập dàn khung Sprint 3, CI/SonarQube/CodeceptJS, Screen Flow, sửa lỗi & retest Flow 1 (`Auth`, `Token`, `User`, `Security`), tổng hợp và rà soát sau merge toàn nhóm.
- **Lỗi đã sửa & file chính:** `KI-03` (Auth/JWT), `KI-04` (IDOR thu hồi token), `KI-05` (tin cậy `X-Forwarded-For`), `KI-06` (CORS `OPTIONS`), `KI-07` (rule sai `/api/expert/**`), bổ sung `KI-33` (`404` khi tải tệp thiếu), `KI-34` (FE `EXPERT_TO_CLIENT`), `KI-35` (cấu hình rate limit), `KI-36` (kiểm tra `revoked` trong `refresh()`) ở `AuthServiceImpl`, `CustomUserDetails`, `JwtFilter`, `RefreshTokenController`, `SecurityConfig`, `RateLimitFilter`, `FileStorageServiceImpl`, `ProjectWorkspace.jsx`. Chỉ bổ sung guard/config nên luồng user `ACTIVE` vẫn `200 OK`.
- **API & kết quả test:** `27` req Flow 1 (Postman Runner `73/73` PASS `62ms` + Newman `flow1-data.json` `8` dòng `24/24` PASS `61ms`, tổng `97/97` PASS). Kèm SonarQube `Quality Gate: Passed`, CodeceptJS `2 passed // 4s`, CI `4/4` xanh, `screen-flow.md` (`27` route / `23` component). Ảnh lưu ở `testing/evidence/sprint-3/` (`flow1-retest-01.jpg`, `flow1-retest-security-02.jpg`, `flow1-retest-ki03-03.jpg`, `flow1-data-newman-04.png`, `sonarqube-dashboard.png`, `codeceptjs-smoke.png`).
- **Lưu ý nếu giảng viên hỏi:** Đã hỗ trợ sửa sau merge (`8e7e9ef`) gồm `KI-27`, `KI-32`, `ValidationUtils.java` L21, `RecommendationService.java` L137 (`isAccepted`), `AiAssistantControllerTest.java` L94 và Flow 4 `N8`; giữ chưa release `v0.3.0` để đợi PR Flow 2 của Danh.

### 2.2. Mai Hoàng Danh (`SCRUM-55`, `SCRUM-56` — Flow 2)
- **Phạm vi được giao:** Flow 2 (`Expert`, `Portfolio`, `ServicePackage`, `Review` — `12` REST API).
- **Lỗi đã sửa GĐ1 (commit `3bb8016`, nhánh `sprint-3/danh-flow2-fix-postman`):**
  - `KI-29`: `ExpertServiceImpl.java` — bổ sung lọc theo tham số `minRating`.
  - `KI-30`: `ReviewType.java` — sửa typo `EXPERT_TO_cLIENT` → `EXPERT_TO_CLIENT` (để khớp Frontend `KI-34` mà Leader đã sửa).
  - `KI-31`: `ReviewService.java` — kiểm tra `type` khớp vai trò thật của người gửi đánh giá.
- **API & kết quả retest GĐ2:** `[Hoàng Danh bổ sung sau khi xong GĐ2 sáng 02/01: số request Positive/Negative, kết quả flow2-data.json, công cụ chạy, ảnh minh chứng và link PR]`.
- **Lưu ý trước buổi học:** Cần mở PR vào `sprint-3-fix-api-postman-tools` và đồng bộ với Leader trước khi tag `v0.3.0` để Backend khớp `EXPERT_TO_CLIENT` với Frontend.

### 2.3. Vũ Duy Thái (`SCRUM-57`, `SCRUM-58` — Flow 3)
- **Phạm vi được giao:** Flow 3 (`Job`, `Proposal`, `AI`, `Recommendation` — `22` REST API gốc).
- **Lỗi đã sửa & file chính (`8d16525`):** `KI-08` (chặn IDOR xem Proposal của Job khác), `KI-09` (RBAC `@PreAuthorize("hasRole('EXPERT')")` cho nộp/`/me`), `KI-10` (chặn accept trùng/Job không `OPEN` trả `422`), `KI-11` (chặn xóa Job đang có ràng buộc FK trả `422`), `KI-13` (thêm `@Size(max=255)` và trả thêm trường `duration`). Sửa đúng `6` file (`JobService`, `JobPostRequest`, `ProposalController`, `ProposalService`, `ProposalRequestDTO`, `ProposalResponseDTO`), không chạm `ai/*`, `recommendation/*` hay `ProjectServiceImpl`.
- **API & kết quả test:** `35` req (`22` API gốc gồm `2` AI `503` đúng cấu hình local + `12` Negative/BVA/Security + `1` Data-Driven). Chạy Newman CLI đạt Full **`104/104` PASS** (`67ms`) và `flow3-data.json` (`10` dòng: `4` Pos / `6` Neg) **`28/28` PASS** (`86ms`), tổng **`132/132` PASS**. Ảnh: `flow3-retest-newman-01.png`, `flow3-data-newman-02.png`.
- **Lưu ý nếu giảng viên hỏi:** `KI-15` (cột `VARCHAR`/`TEXT` lỗi tiếng Việt có dấu trên SQL Server) thống nhất chưa sửa trong Sprint 3 và chuyển sang Sprint 4. Phần `KI-12`, `KI-14`, `KI-28` (`ai/*`, `recommendation/*`) do Minh Tuấn hỗ trợ sửa ở PR `#26`.

### 2.4. Nguyễn Ngọc Minh Tuấn (`SCRUM-59`, `SCRUM-60` — Flow 4 + hỗ trợ AI/Recommendation)
- **Phạm vi được giao:** Flow 4 (`Project`, `Milestone`, `Delivery`, `File` — `18` REST API gốc) và hỗ trợ sửa `KI-28`, `KI-12`, `KI-14` thuộc `ai/*`, `recommendation/*`.
- **Lỗi đã sửa & file chính (`ffa1534`):** `KI-16` (cho phép `CLIENT` xóa tệp của mình tại `FileStorageController`), `KI-17` (bắt `@NotNull endDate` & tránh NPE ở `CreateProjectRequest`/`ProjectServiceImpl`), `KI-18` (chặn IDOR `GET /api/milestones/project/{projectId}`), `KI-28` (tách role `CLIENT`/`EXPERT` cho 2 API AI), `KI-12` (validate `prompt`, allow-list `sortBy`, kiểm tra `expertId` là `EXPERT`), `KI-14` (sửa message `history/{jobId}`, sort giảm dần `matchScore`).
- **API & kết quả test:** `27` req (`18` gốc + `9` ca sửa lỗi/Negative). Sau khi cherry-pick `KI-01` của Hậu, API `PUT /api/milestones/{id}/release-payment` trả **`200 OK`** (đã bỏ assertion nới lỏng). Postman Runner đạt **`81/81` PASS** (`62ms`); `flow4-data.json` có `6` dòng (`2` Pos / `4` Neg). Ảnh: `flow4-retest-01.png`. Đã review chéo PR `#25` của Hậu.
- **Lưu ý nếu giảng viên hỏi:** Hai điểm góp ý review chéo từ Hậu (`sortBy=accepted` → `"isAccepted"` ở `RecommendationService.java` L137 và ca `N8` truyền `nonExpertUserId` thật thay `null`) đã được Leader bổ sung ở commit `8e7e9ef`.

### 2.5. Phan Cảnh Hậu (`SCRUM-61`, `SCRUM-62` — Flow 5)
- **Phạm vi được giao:** Flow 5 (`Payment`, `Withdrawal`, `AdminPayment`, `Dispute` — `18` REST API gốc).
- **Lỗi đã sửa & file chính:** `KI-01` (`e4db49e` — gán `remainingAmount = amount` trong `PaymentServiceImpl.deposit`, đẩy sớm để gỡ kẹt cho Tuấn và Danh), `KI-19` (`0ae7899` — thêm `checkProjectOwner()` chặn IDOR `deposit`/`release`), `KI-20` (`0ae7899` — chuyển `Project` sang `DISPUTED` khi mở Dispute), `KI-21` (`0ae7899` — kiểm tra `paymentId` thuộc đúng Project đang tranh chấp khi hoàn tiền), và thêm `@JsonIgnoreProperties` vào `Payment.java` (`f227f9e`, được Leader duyệt) để chặn lặp JSON vô hạn.
- **API & kết quả test:** `22` req (`18` gốc + `3` Negative + `1` Data-Driven). **`8/18` API chuyển từ FAIL/Blocked → PASS** (`deposit`, `release`, `refund`, `withdrawals`, `disputes`...). Postman Runner **`72/72` PASS** (`21ms`), Newman `flow5-data.json` (`3` dòng) **`7/7` PASS** (`21ms`). Ảnh: `flow5-retest-01.png`, `flow5-KI-20-project-disputed.png`, `flow5-data-driven-01.png`. Đã review chéo PR `#26` của Tuấn.
- **Lưu ý nếu giảng viên hỏi:** Phát hiện lỗi mới **`KI-37`** (sau khi Admin `RESOLVED` Dispute, `Project` vẫn ở `DISPUTED` — chuyển Sprint 4); lỗi `KI-32` (`GET /api/payments/transactions/{paymentId}` thiếu check quyền sở hữu) đã được Leader bổ sung ở `8e7e9ef`.

### 2.6. Nguyễn Tấn Bão (`SCRUM-63`, `SCRUM-64` — Flow 6)
- **Phạm vi được giao:** Flow 6 (`Admin`, `Analytics`, `Audit`, `Message`, `Notification`, `Email` — `19` REST API + `1` WebSocket `/app/chat.send`).
- **Lỗi đã sửa & file chính (`3eb7959`):** `KI-03` (WS) & `KI-22` (`JwtHandshakeChannelInterceptor` kiểm tra `ACTIVE` và quyền thành viên Project khi `SUBSCRIBE`, chặn wildcard), `KI-23` (`ChatWebSocketController` đọc user từ `Principal`), `KI-24` (`ChatMessageRequest` + `MessageService` chặn `content` rỗng và người nhận ngoài Project), `KI-25` (`AuditLogService` + các `Admin*Controller` ghi nhật ký thao tác quản trị), rà soát `KI-26` (`AnalyticsService`, chưa tạo luồng mới).
- **API & kết quả test:** `30` req REST + script WebSocket `flow6-ws-test.mjs` (`CONNECT/SUBSCRIBE/SEND` cho user bị ban, người ngoài Project, thành viên hợp lệ). Newman đạt **`199/204` PASS** (`27ms`, `10/10` Negative REST PASS, `5` FAIL do `KI-27` ở thời điểm PR `#29`); `flow6-data.json` có `16` dòng. Ảnh: `flow6-retest-01.png` *(đã được Leader chuyển vào đúng `testing/evidence/sprint-3/` ở `8e7e9ef`)*.
- **Lưu ý nếu giảng viên hỏi:** Lỗi **`KI-27`** (trả entity `Notification` thiếu `isRead`) đã được Leader bổ sung `NotificationResponse` DTO và cập nhật `NotificationController.java` tại commit `8e7e9ef`, chờ chạy xác nhận lại `F6-TC01` và `F6-TC21`.

---

## 3. Tổng hợp kết quả kiểm thử API trước và sau khi fix (Sprint 2 → Sprint 3)

| Flow | Phụ trách | Trước fix (Sprint 2) | Sau fix (Sprint 3: Positive PASS) | Negative / Security | Data File `.json` | Kết quả `pm.test` & tốc độ | Báo cáo chi tiết |
| :-: | :--- | :-: | :-: | :-: | :--- | :-: | :--- |
| **Flow 1** | Phúc An | `17 req` (`0 FAIL`) | `15/15` *(Runner)* + `3/3` *(Data)* | `10` *(Runner)* + `5` *(Data)* | `flow1-data.json` (`8` dòng) | `97/97 PASS` (`62ms`/`61ms`) | [flow1-retest-report.md](flow1-retest-report.md) |
| **Flow 2** | Hoàng Danh | `12/12 PASS` *(local)* | `[Chờ cập nhật sáng 02/01]` | `[Chờ cập nhật]` | `flow2-data.json` *(chưa cập nhật)* | `[Chờ cập nhật]` | [flow2-retest-report.md](flow2-retest-report.md) |
| **Flow 3** | Duy Thái | `20 PASS / 2 AI 503` | `22/22` *(gồm `2` AI `503` đúng cấu hình)* | `12/12 PASS` | `flow3-data.json` (`10` dòng) | `132/132 PASS` (`67ms`/`86ms`) | [flow3-retest-report.md](flow3-retest-report.md) |
| **Flow 4** | Minh Tuấn | `18` *(2 case nới `[2xx,422]`)* | `20/20` *(`release-payment` `200 OK`)* | `7/7 PASS` | `flow4-data.json` (`6` dòng) | `81/81 PASS` (`62ms`) | [flow4-retest-report.md](flow4-retest-report.md) |
| **Flow 5** | Cảnh Hậu | `10 PASS / 8 FAIL-Blocked` | `18/18` *(`8/18` chuyển PASS)* | `3/3 PASS` | `flow5-data.json` (`3` dòng) | `72/72` Runner + `7/7` Newman (`21ms`) | [flow5-retest-report.md](flow5-retest-report.md) |
| **Flow 6** | Tấn Bão | `19/19 PASS` *(REST)* | `18/20` *(+ WS PASS)* | `10/10` *(+ `5` WS Neg PASS)* | `flow6-data.json` (`16` dòng) | `199/204 PASS` *(`5` FAIL do `KI-27` trước `8e7e9ef`, `27ms`)* | [flow6-retest-report.md](flow6-retest-report.md) |
| **Tổng tạm** | **5/6 Flow xong** | `96 PASS · 2 AI 503 · 8 FAIL-Blocked` | `141 req` đã nâng cấp + `12 req` Flow 2 (`v0.2.0`) | `42` *(chưa tính Flow 2)* | `5/6` file xong | `[Chốt lại sau khi gộp Flow 2 sáng 02/01]` | [aitasker.postman_collection.json](../../postman/aitasker.postman_collection.json) *(`153` req tạm)* |

---

## 4. Trạng thái xử lý `Known Issues` (`KI-01`..`KI-37`)

Tổng hợp **`37` mục** (`KI-01`..`KI-31` từ FTR Sprint 1–2, `KI-32`..`KI-36` từ quét hệ thống đầu Sprint 3, `KI-37` phát hiện khi retest Flow 5 Sprint 3) — chi tiết tại [known-issues.md](../../bug-reports/known-issues.md):

- **Đã sửa & xác minh PASS trong 5 PR Sprint 3 (`28 / 37`):** `KI-01`, `KI-03` *(Auth/JWT + WS)*, `KI-04`, `KI-05`, `KI-06`, `KI-07`, `KI-08`, `KI-09`, `KI-10`, `KI-11`, `KI-12` *(Leader bổ sung `sortBy=isAccepted` ở `8e7e9ef`)*, `KI-13`, `KI-14`, `KI-16`, `KI-17`, `KI-18`, `KI-19`, `KI-20`, `KI-21`, `KI-22`, `KI-23`, `KI-24`, `KI-25` *(phần Ban/Unban đã xác minh PASS, thao tác quản trị khác đã gắn ghi log)*, `KI-28`, `KI-33`, `KI-34`, `KI-35`, `KI-36`.
- **Đã bổ sung sửa trên nhánh tuần (`8e7e9ef`), chờ retest runtime (`2 / 37`):** `KI-27` (`NotificationResponse`), `KI-32` (`PaymentServiceImpl.getTransactionHistory` kiểm tra quyền sở hữu).
- **Đã sửa GĐ1 trên nhánh cá nhân Flow 2 (`3bb8016`), chờ mở PR & retest (`3 / 37`):** `KI-29`, `KI-30`, `KI-31`.
- **Giữ nguyên / chuyển Sprint 4–5 (`4 / 37`):** `KI-02` *(JUnit `@WebMvcTest` context & `JobServiceTest` stubbing)*, `KI-15` *(SQL Server `VARCHAR → NVARCHAR`)*, `KI-26` *(Analytics events `JOB_CLOSED` / `PROJECT_CANCELLED`)*, `KI-37` *(`Project` vẫn giữ `DISPUTED` sau `PUT /api/disputes/{id}/resolve`)*.

---

## 5. Kết quả công cụ tự động, CI & Screen Flow

- **SonarQube ([sonarqube-report.md](sonarqube-report.md)):** Quality Gate **`Passed`** · Bugs `1` *(tại thời điểm quét `30/12`: `ValidationUtils.java` L21, đã sửa ở `8e7e9ef`)* · Vulnerabilities `0` · Security Hotspots `0` · Code Smells `359` · Technical Debt `4d 4h` · Duplicated Lines `1.8%` (`12k` lines) · Coverage `0.0%` (`3.3k` lines, JaCoCo làm ở Sprint sau). Ảnh: [sonarqube-dashboard.png](../../evidence/sprint-3/sonarqube-dashboard.png).
- **CodeceptJS (`testing/e2e-codecept/`):** Smoke test `/` và `/login` → **`PASS`** (`2 passed // 4s`). Ảnh: [codeceptjs-smoke.png](../../evidence/sprint-3/codeceptjs-smoke.png).
- **GitHub Actions CI (`.github/workflows/ci.yml`):** **`4/4` job xanh** trên PR `#28` (`backend` JDK 21, `frontend` Node 22, `codecept-check`, `sonarqube`).
- **Screen Flow ([screen-flow.md](../../test-plan/screen-flow.md)):** Đã hoàn thiện đủ **`27` route / `23` page component** (Public / Client / Expert / Admin) kèm `testing/test-plan/client-server-testing-guide.md`.

---

## 6. Kiểm tra Git, Version tài liệu & Lưu ý trước khi phát hành `v0.3.0`

| Hạng mục kiểm tra | Trạng thái | Ghi chú |
| :--- | :-: | :--- |
| Nhánh tuần `sprint-3-fix-api-postman-tools` đủ 6 PR review chéo | `[ ]` *(5/6 PR)* | Đã merge PR `#25`–`#29` + commit `8e7e9ef`; chờ PR Flow 2 của Hoàng Danh sáng `02/01/2027` |
| Phạm vi sửa code `git diff --stat main..HEAD -- app/` | `[x]` | `37` file trong `app/` đúng phân vùng sửa lỗi + `Payment.java` đã duyệt + `8e7e9ef` |
| Bộ Postman hợp nhất tạm `aitasker.postman_collection.json` | `[x]` | `153` req / `6` Flow (`Flow 2` giữ tạm bản `v0.2.0` `12` req) |
| Phiên bản tài liệu `docs/SRS.md` | `v1.1` | Không đổi kiến trúc yêu cầu ở Sprint 3 |
| Danh sách lỗi `testing/bug-reports/known-issues.md` | `[x]` | Đã cập nhật trạng thái `KI-01`..`KI-36` và thêm `KI-37` |
| Tag phát hành trên `main` (`v0.3.0`) | `[ ]` **Chưa gắn** | **Không merge vào `main` trước khi gộp PR Flow 2** vì Frontend `KI-34` đã đổi sang `EXPERT_TO_CLIENT` cần khớp Backend `KI-30` (`3bb8016`) |

---

## 7. Kế hoạch dự kiến cho Sprint 4

- Hoàn tất merge PR Flow 2 sáng `02/01/2027`, chạy xác nhận nhanh `KI-27`, `KI-32` và Flow 2, cập nhật nốt Flow 2 vào `aitasker.postman_collection.json` và báo cáo để merge `main` gắn tag `v0.3.0`.
- Tiếp tục Sprint 4 theo hướng dẫn giảng viên: mở rộng **Black-box Test Case** theo **Screen Flow**, **CodeceptJS E2E** cho các luồng chính, xử lý các mục chuyển tiếp (`KI-15`, `KI-26`, `KI-37`) nếu nhóm thống nhất, và chuẩn bị **JUnit + JaCoCo** (`KI-02`).
