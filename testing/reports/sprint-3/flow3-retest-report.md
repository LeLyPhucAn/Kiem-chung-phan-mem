# Báo Cáo Sửa Lỗi & Retest API — Flow 3 — Job, Proposal, AI & Recommendation (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Vũ Duy Thái |
| **Nhánh cá nhân** | `sprint-3/thai-flow3-fix-postman` |
| **Phạm vi API** | 22 request gốc (22 REST API) + 12 ca Negative/BVA/Security + 1 request Data-Driven |
| **Collection Postman** | `testing/postman/aitasker-flow3.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow3-data.json` |
| **Công cụ chạy test** | `[ ] Postman Runner  [x] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-57 / SCRUM-58` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(đã commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Hoàng Danh** |

> - **Lưu ý phối hợp:** Không sửa `project/service/impl/ProjectServiceImpl.java` (Minh Tuấn phụ trách) và không sửa `ai/*`, `recommendation/*` (Minh Tuấn hỗ trợ sửa `KI-28`, `KI-12`, `KI-14` tại commit `ffa1534` trên nhánh `sprint-3/tuan-flow4-fix-postman`). Toàn bộ 22 API gốc Flow 3 (bao gồm 2 API `ai/*` và 6 API `recommendation/*`) đều đã được retest sau fix GĐ1; sẽ kiểm tra bổ sung sau khi nhánh Tuấn được merge vào nhánh tuần.

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-08` | `proposal/controller/ProposalController.java`, `proposal/service/ProposalService.java` | Chặn IDOR: chỉ chủ Job, người nộp Proposal hoặc `ADMIN` được xem chi tiết/danh sách | Truyền `Authentication` xuống `getProposalsByJob()` (chỉ chủ Job hoặc `ADMIN`) và `getById()` (chỉ chủ Job, chủ Proposal hoặc `ADMIN`); trái quyền ném `ForbiddenException` (`403`). | `8d16525` | [x] PASS |
| `KI-09` | `proposal/controller/ProposalController.java`, `proposal/service/ProposalService.java` | Gắn `@PreAuthorize("hasRole('EXPERT')")` / kiểm tra `role == EXPERT` cho nộp & `/proposals/me` | Gắn `@PreAuthorize("hasRole('EXPERT')")` trên `POST /api/proposals` và `GET /api/proposals/me`, kết hợp kiểm tra `user.getRole() != Role.EXPERT` trong Service trả `403`. | `8d16525` | [x] PASS |
| `KI-10` | `proposal/service/ProposalService.java` | Kiểm tra `job.status == OPEN` và chưa có Proposal `ACCEPTED` (trả `422` thay vì `500`) | Bổ sung kiểm tra `job.getStatus() != JobStatus.OPEN \|\| proposalRepository.existsByJobIdAndStatus(jobId, ACCEPTED)` trước khi chấp nhận → ném `BusinessException` (`422`). | `8d16525` | [x] PASS |
| `KI-11` | `job/service/JobService.java` | Chặn xóa Job đang có Proposal/Project/Recommendation (trả `409`/`422` thay vì `500`) | Kiểm tra ràng buộc trên `ProjectRepository`, `ProposalRepository`, `RecommendationRepository`, `RecommendationFeedbackRepository` trước `delete()` → ném `BusinessException` (`422`). | `8d16525` | [x] PASS |
| `KI-13` | `job/dto/JobPostRequest.java`, `proposal/dto/request/ProposalRequestDTO.java`, `proposal/dto/response/ProposalResponseDTO.java` | Thêm `@Size(max=255)` cho `title`/`requiredSkills` và bổ sung trường `duration` ở response | Thêm `@Size(max = 255)` cho `title`, `requiredSkills`; thêm `@Size(max = 5000)` cho `coverLetter`; bổ sung trường `duration` vào `ProposalResponseDTO` và ánh xạ tại `ProposalService.mapToDTO()`. | `8d16525` | [x] PASS |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `22 request gốc (22 REST API)` | `35 request` | Gồm 22 API gốc + 12 Negative/BVA/Security + 1 Data-Driven |
| Số request Positive PASS / tổng | `22 / 22` | `22 / 22` | Đủ 7 Jobs, 7 Proposals (có `duration`), 2 AI (`503` theo `AI_ENABLED=false`), 6 Recommendations |
| Số request Negative (`400/401/403/404/422`) | `0` | `12 / 12 PASS` | Phủ đủ `KI-08`, `KI-09`, `KI-10`, `KI-11`, `KI-13`, BVA, `401`, `404`, `422` |
| Số assertion `pm.test` PASS / FAIL | `44 / 0` | `104 / 0` (Full) · `28 / 0` (Data) | Status Code + trường JSON + `duration` + `responseTime` (tổng `132 / 0`) |
| Số dòng dữ liệu trong `flow3-data.json` | `0` | `10 dòng` (`4 positive`, `6 negative`) | Chạy Newman CLI đạt `10/10` iterations, `28/28` assertions PASS |
| Thời gian phản hồi trung bình (ms) | `~1173 ms` | `67 ms` (Full) · `86 ms` (Data) | Lấy trực tiếp từ báo cáo Newman CLI (đạt NFR-06 `< 500 ms`) |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :--- | :--- | :--- | :--- | :-: |
| `F3-TC01` | `GET /api/proposals/job/{jobId}` | Negative (`KI-08`) | Client khác (`otherClientToken`) xem danh sách Proposal của Job | `403 Forbidden` (chặn IDOR) | `403 Forbidden`, `success=false`, trả thông báo từ chối quyền | PASS |
| `F3-TC02` | `POST /api/proposals` | Negative (`KI-09`) | Tài khoản `CLIENT` gửi tạo Proposal | `403 Forbidden` | `403 Forbidden`, chặn vai trò không phải `EXPERT` | PASS |
| `F3-TC03` | `PUT /api/proposals/{id}/accept` | Negative (`KI-10`) | Chấp nhận Proposal thứ 2 trên cùng Job đã có `ACCEPTED` | `422 Unprocessable Entity` | `422 Unprocessable Entity`, `success=false` (không còn `500`) | PASS |
| `F3-TC04` | `DELETE /api/jobs/{id}` | Negative (`KI-11`) | Xóa Job đang gắn Proposal/Project | `409/422` (không trả `500`) | `422 Unprocessable Entity`, trả thông báo lỗi ràng buộc nghiệp vụ | PASS |
| `F3-TC05` | `GET /api/proposals/{id}` | Negative (`KI-08`) | Expert khác (`otherExpertToken`) xem chi tiết Proposal không phải của mình | `403 Forbidden` (chặn IDOR) | `403 Forbidden`, `success=false` | PASS |
| `F3-TC06` | `GET /api/proposals/me` | Negative (`KI-09`) | Tài khoản `CLIENT` gọi `/api/proposals/me` | `403 Forbidden` | `403 Forbidden`, chặn vai trò `CLIENT` | PASS |
| `F3-TC07` | `POST /api/jobs` | Negative (`KI-13` BVA) | `title` dài `256` ký tự (vượt `@Size(max=255)`) | `400 Bad Request` | `400 Bad Request`, trả thông báo validation `255` ký tự | PASS |
| `F3-TC08` | `POST /api/jobs` | Negative (`KI-13` BVA) | `requiredSkills` dài `256` ký tự (vượt `@Size(max=255)`) | `400 Bad Request` | `400 Bad Request`, trả thông báo validation `255` ký tự | PASS |
| `F3-TC09` | `POST /api/jobs` | Negative (BVA) | `budget = 0`, `deadline = 2020-01-01` (quá khứ) | `400 Bad Request` | `400 Bad Request`, trả lỗi validation biên | PASS |
| `F3-TC10` | `GET /api/jobs/me` | Negative (Security) | Không gửi header `Authorization` (thiếu JWT) | `401 Unauthorized` | `401 Unauthorized`, không lộ dữ liệu Job | PASS |
| `F3-TC11` | `GET /api/jobs/99999999` | Negative (Not Found) | `id = 99999999` không tồn tại | `404 Not Found` | `404 Not Found`, `success=false`, trả thông báo không tìm thấy | PASS |
| `F3-TC12` | `POST /api/proposals` | Negative (`BR-10`) | Cùng `EXPERT` nộp Proposal lần thứ 2 trên cùng Job | `422 Unprocessable Entity` | `422 Unprocessable Entity`, chặn nộp trùng đề xuất | PASS |
| `F3-TC13` | `POST /api/jobs` | Positive | `CLIENT` tạo Job hợp lệ (`budget > 0`, `deadline` tương lai) | `200 OK`, `status=OPEN`, có `id` | `200 OK`, tạo thành công Job `OPEN`, lưu `jobId` | PASS |
| `F3-TC14` | `GET /api/jobs?page=0&size=10` | Positive | Truy vấn danh sách Job phân trang | `200 OK`, trả `PageResponse` có `content` | `200 OK`, trả đủ `content`, `totalElements` | PASS |
| `F3-TC15` | `GET /api/jobs/me` | Positive | `CLIENT` xem danh sách Job của mình | `200 OK`, mảng Job thuộc `CLIENT` | `200 OK`, trả đúng danh sách Job của Client hiện tại | PASS |
| `F3-TC16` | `GET /api/jobs/{id}` | Positive | Xem chi tiết Job theo `jobId` | `200 OK`, khớp `id`, `title`, `budget` | `200 OK`, trả đúng chi tiết Job | PASS |
| `F3-TC17` | `GET /api/jobs/search` | Positive | Lọc theo `keyword`, `skills`, `minBudget`, `maxBudget`, `status`, `deadlineBefore` | `200 OK`, trả danh sách lọc đúng | `200 OK`, trả mảng kết quả hợp lệ | PASS |
| `F3-TC18` | `PUT /api/jobs/{id}` | Positive | Chủ Job cập nhật thông tin khi Job đang `OPEN` | `200 OK`, cập nhật thành công | `200 OK`, trả `JobPostResponse` mới | PASS |
| `F3-TC19` | `DELETE /api/jobs/{id}` | Positive | Chủ Job xóa Job mới tạo chưa có Proposal/Project/Recommendation | `204 No Content` | `204 No Content`, xóa thành công Job không ràng buộc | PASS |
| `F3-TC20` | `POST /api/proposals` | Positive (`KI-13`) | `EXPERT` nộp Proposal hợp lệ (`bidAmount`, `duration`, `coverLetter`) | `200 OK`, `status=PENDING`, có `data.duration` | `200 OK`, trả đủ `data.id`, `data.status=PENDING`, `data.duration` | PASS |
| `F3-TC21` | `GET /api/proposals/me` | Positive (`KI-13`) | `EXPERT` xem danh sách Proposal của mình | `200 OK`, mảng Proposal có `duration` | `200 OK`, trả đúng danh sách kèm trường `duration` | PASS |
| `F3-TC22` | `GET /api/proposals/{id}` | Positive (`KI-08`, `KI-13`) | Chủ Proposal / Chủ Job xem chi tiết Proposal | `200 OK`, trả đủ `id`, `status`, `duration` | `200 OK`, cho phép đúng chủ sở hữu và có trường `duration` | PASS |
| `F3-TC23` | `GET /api/proposals/job/{jobId}` | Positive (`KI-08`, `KI-13`) | Chủ Job xem danh sách Proposal của Job (phân trang) | `200 OK`, `PageResponse` có `duration` | `200 OK`, trả danh sách phân trang đúng chủ Job | PASS |
| `F3-TC24` | `PUT /api/proposals/{id}/withdraw` | Positive | `EXPERT` rút Proposal đang `PENDING` | `200 OK`, `success=true` | `200 OK`, rút đề xuất thành công | PASS |
| `F3-TC25` | `PUT /api/proposals/{id}/reject` | Positive | Chủ Job từ chối Proposal đang `PENDING` | `200 OK`, `success=true` | `200 OK`, từ chối đề xuất thành công | PASS |
| `F3-TC26` | `PUT /api/proposals/{id}/accept` | Positive | Chủ Job chấp nhận Proposal đang `PENDING` trên Job `OPEN` | `200 OK`, tạo Project `ACTIVE` | `200 OK`, chấp nhận đề xuất và tạo Project tự động | PASS |
| `F3-TC27` | `POST /api/ai/job-assistant` | Positive (Baseline) | `?prompt=Tạo job backend Spring Boot` (`AI_ENABLED=false`) | `503 Service Unavailable` (đúng cấu hình local) | `503 Service Unavailable`, `success=false` đúng đặc tả | PASS |
| `F3-TC28` | `POST /api/ai/service-generator` | Positive (Baseline) | `?prompt=Tạo gói dịch vụ...` (`AI_ENABLED=false`) | `503 Service Unavailable` (đúng cấu hình local) | `503 Service Unavailable`, `success=false` đúng đặc tả | PASS |
| `F3-TC29` | `GET /api/ai/recommend-experts/{jobId}` | Positive | Chủ Job chạy gợi ý chuyên gia 5 tiêu chí | `200 OK`, `data` là mảng gợi ý | `200 OK`, trả kết quả rule-based hợp lệ | PASS |
| `F3-TC30` | `GET /api/recommendations/history/{jobId}` | Positive | Chủ Job xem lịch sử gợi ý của Job | `200 OK`, `data` là mảng | `200 OK`, trả lịch sử gợi ý thành công | PASS |
| `F3-TC31` | `POST /api/recommendations/feedback` | Positive | Chủ Job lưu phản hồi `recommended`/`hired` | `200 OK`, trả `feedbackId` | `200 OK`, lưu feedback thành công | PASS |
| `F3-TC32` | `GET /api/recommendations/feedback/history/{jobId}` | Positive | Chủ Job xem lịch sử phản hồi của Job | `200 OK`, `data` là mảng feedback | `200 OK`, trả lịch sử feedback thành công | PASS |
| `F3-TC33` | `GET /api/admin/recommendations/analytics` | Positive | `ADMIN` xem thống kê Analytics RQ1 | `200 OK`, có `totalRecommendations`, `acceptanceRate` | `200 OK`, trả đủ 7 chỉ số Analytics | PASS |
| `F3-TC34` | `GET /api/admin/recommendations` | Positive | `ADMIN` xem toàn bộ lịch sử gợi ý phân trang | `200 OK`, trả `PageResponse` | `200 OK`, trả danh sách phân trang hợp lệ | PASS |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Đã lưu tại `testing/evidence/sprint-3/`:
  - `testing/evidence/sprint-3/flow3-retest-newman-01.png` *(Kết quả chạy toàn bộ Collection 35 requests — 104/104 assertions PASS, 0 failed, avg ~67 ms)*
  - `testing/evidence/sprint-3/flow3-data-newman-02.png` *(Kết quả chạy Data-Driven `flow3-data.json` — 10/10 iterations, 28/28 assertions PASS, 0 failed, avg 86 ms)*
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - `KI-15` (cột `VARCHAR`/`TEXT` trên SQL Server khi lưu tiếng Việt có dấu) — thống nhất chưa sửa trong Sprint 3 theo kế hoạch nhóm, đề xuất xử lý ở Sprint 4.
  - Nhóm lỗi hỗ trợ `KI-12`, `KI-14`, `KI-28` (`ai/*`, `recommendation/*`) do Minh Tuấn sửa trên nhánh `sprint-3/tuan-flow4-fix-postman` (commit `ffa1534`), sẽ đối chiếu lại sau khi merge vào nhánh tuần.
- **Ghi chú review chéo (sáng Thứ 6):**
  - Chờ review chéo PR của **Hoàng Danh** vào sáng Thứ Sáu `01/01/2027` *(sẽ cập nhật số PR và nhận xét trực tiếp trên GitHub PR và thẻ Jira `SCRUM-58`)*.

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `22 / 22` API gốc PASS (cùng `12 / 12` ca Negative/BVA/Security PASS — trực tiếp khắc phục 5 lỗi `KI-08`, `KI-09`, `KI-10`, `KI-11`, `KI-13` trên 7 endpoint cốt lõi của Job & Proposal).
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `BR-08`, `BR-09` (quyền & ràng buộc xóa Job), `BR-10`, `BR-11`, `BR-12` (RBAC/IDOR và chống accept trùng Proposal), `FR-04` / `FR-05` (`@Size(max=255)` và trường `duration` trong response).
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** Sửa đúng 6 file được phân công (`JobService.delete`, `JobPostRequest`, `ProposalController`, `ProposalService.createProposal/getProposalsByJob/getMyProposals/getById/acceptProposal/mapToDTO`, `ProposalRequestDTO`, `ProposalResponseDTO`); chỉ bổ sung bước kiểm tra phân quyền, ràng buộc khóa ngoại và validate biên trước khi thực thi nên hoàn toàn bảo toàn luồng hợp lệ (không sửa `ProjectServiceImpl.java`, `ai/*`, `recommendation/*`).
- **3. Test Case chứng minh lỗi cũ đã hết (`F3-TC__`):** `F3-TC01`..`F3-TC08` (Negative/BVA trên Newman CLI) và `F3-DATA-03`, `F3-DATA-05`..`F3-DATA-09` (Data-Driven `flow3-data.json`) đều đạt 100% PASS, không còn lỗi `500` hay lọt quyền IDOR/RBAC.

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [x] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [x] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [x] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [x] File `testing/postman/data/flow3-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [x] File `testing/postman/aitasker-flow3.postman_collection.json` đã cập nhật `pm.test` và Example sau khi retest.
- [x] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
