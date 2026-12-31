# Báo Cáo Sửa Lỗi & Retest API — Flow 4 — Project, Milestone, Delivery & File (+ hỗ trợ AI/Recommendation) (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Nguyễn Ngọc Minh Tuấn |
| **Nhánh cá nhân** | `sprint-3/tuan-flow4-fix-postman` |
| **Phạm vi API** | 18 request gốc (18 REST API) + 9 ca kiểm tra sửa lỗi & Negative/Security |
| **Collection Postman** | `testing/postman/aitasker-flow4.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow4-data.json` |
| **Công cụ chạy test** | `[x] Postman Runner  [ ] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-59 / SCRUM-60` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Cảnh Hậu** |

> - **Lưu ý:** Đã gỡ assertion nới lỏng `oneOf([200, 422])` ở API `release-payment` sau khi kết hợp commit `KI-01` (`e4db49e`) của Hậu, xác nhận trả `200 OK`. Không sửa `ExpertServiceImpl.java` (Danh phụ trách) hay `proposal/*` (Thái phụ trách).

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-16` | `expert/controller/FileStorageController.java` | Mở quyền `DELETE /api/files/{id}` cho cả `CLIENT` (người tải lên tệp) | Cập nhật `@PreAuthorize("hasAnyRole('CLIENT','EXPERT','ADMIN')")` tại `deleteFile()` | `ffa1534` | [x] PASS |
| `KI-17` | `project/dto/request/CreateProjectRequest.java`, `project/service/impl/ProjectServiceImpl.java` | Thêm `@NotNull` cho `endDate` và tránh `NullPointerException` | Thêm `@NotNull` lên `endDate` và kiểm tra `startDate != null && endDate != null` trước `isBefore()` | `ffa1534` | [x] PASS |
| `KI-18` | `milestone/controller/MilestoneController.java`, `milestone/service/impl/MilestoneServiceImpl.java` | Chặn IDOR: chỉ thành viên Project hoặc `ADMIN` được gọi `GET /api/milestones/project/{projectId}` | Gắn `@PreAuthorize("hasAnyRole('CLIENT','EXPERT','ADMIN')")` và kiểm tra `client`/`expert`/`ADMIN` trong `getMilestonesByProject()` | `ffa1534` | [x] PASS |
| `KI-28` *(hỗ trợ F3)* | `ai/controller/AiAssistantController.java` | Tách `@PreAuthorize`: `CLIENT` cho `/job-assistant`, `EXPERT` cho `/service-generator` | Gắn `@PreAuthorize("hasRole('CLIENT')")` và `@PreAuthorize("hasRole('EXPERT')")` riêng cho 2 endpoint | `ffa1534` | [x] PASS |
| `KI-12` *(hỗ trợ F3)* | `ai/controller/AiAssistantController.java`, `recommendation/service/RecommendationService.java` | Xử lý thiếu `prompt`/sai `sortBy` trả `400` thay vì `500`; kiểm tra vai trò `EXPERT` tại `saveFeedback()` | Bắt `prompt` null/blank ném `BadRequestException` (`400`), allow-list `sortBy`/`sortDir`, kiểm tra `expert.getRole() == Role.EXPERT` | `ffa1534` | [x] PASS |
| `KI-14` *(hỗ trợ F3)* | `recommendation/controller/RecommendationController.java`, `recommendation/service/RecommendationService.java` | Sửa message nhầm tại `history/{jobId}`, sắp xếp giảm dần theo `matchScore` và ghi chú `recommendationAccuracy` | Sửa message thành `"Lấy lịch sử đề xuất chuyên gia của công việc thành công"`, sort giảm dần `matchScore`, ghi chú thang 0–100 | `ffa1534` | [x] PASS |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `18 request gốc (18 REST API)` | `27` | Gồm 18 request gốc + 9 ca kiểm tra sửa lỗi & Negative |
| Số request Positive PASS / tổng | `16 / 18` | `20 / 20` | Gồm 18 API Flow 4 + `KI-16` (`CLIENT` xóa tệp) + `KI-14` (`history`) |
| Số request Negative (`400/401/403/404/422`) | `0` | `7` | Bổ sung để bắt lỗi phân quyền (`403`) và validation (`400`) |
| Số assertion `pm.test` PASS / FAIL | `54 / 0` | `81 / 0` | Status + trường JSON/size + `responseTime < 2000ms` |
| Số dòng dữ liệu trong `flow4-data.json` | `0` | `6` | Đã chạy kiểm thử hợp lệ JSON (2 positive, 4 negative) |
| Thời gian phản hồi trung bình (ms) | `—` | `62 ms` | Đo thực tế trên 27 request tại `http://localhost:8080` |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F4-TC01` | `DELETE /api/files/{id}` | Positive (`KI-16`) | Tài khoản `CLIENT` xóa tệp do chính mình tải lên | `200/204` (không bị `403`) | `200 OK` (`88 ms`) | PASS |
| `F4-TC02` | `POST /api/projects` | Negative (`KI-17`) | Payload thiếu `endDate` (`null`) | `400 Bad Request` (không trả `500`) | `400 Bad Request` (`20 ms`) | PASS |
| `F4-TC03` | `GET /api/milestones/project/{projectId}` | Negative (`KI-18`) | User không thuộc Project gọi xem Milestone | `403 Forbidden` | `403 Forbidden` (`56 ms`) | PASS |
| `F4-TC04` | `POST /api/ai/job-assistant` | Negative (`KI-28`) | Tài khoản `EXPERT` gọi API dành riêng `CLIENT` | `403 Forbidden` | `403 Forbidden` (`42 ms`) | PASS |
| `F4-TC05` | `POST /api/ai/service-generator` | Negative (`KI-28`) | Tài khoản `CLIENT` gọi API dành riêng `EXPERT` | `403 Forbidden` | `403 Forbidden` (`13 ms`) | PASS |
| `F4-TC06` | `POST /api/ai/job-assistant` | Negative (`KI-12`) | `prompt` rỗng (`?prompt=`) | `400 Bad Request` | `400 Bad Request` (`32 ms`) | PASS |
| `F4-TC07` | `GET /api/admin/recommendations` | Negative (`KI-12`) | `sortBy=badField` (không hợp lệ) | `400 Bad Request` | `400 Bad Request` (`35 ms`) | PASS |
| `F4-TC08` | `POST /api/recommendations/feedback` | Negative (`KI-12`) | Truyền `expertId` là tài khoản `CLIENT` | `400 Bad Request` | `400 Bad Request` (`50 ms`) | PASS |
| `F4-TC09` | `GET /api/recommendations/history/{jobId}` | Positive (`KI-14`) | `jobId` hợp lệ của Client | `200 OK`, đúng message lịch sử đề xuất | `200 OK` (`71 ms`) | PASS |
| `F4-TC10` | `PUT /api/milestones/{id}/release-payment` | Positive (`KI-01` + F4) | Milestone `APPROVED` đã nạp Escrow `HELD` | `200 OK`, Milestone chuyển `PAID` | `200 OK` (`105 ms`) | PASS |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Lưu tại `testing/evidence/sprint-3/` và dẫn link dưới đây:
  - `testing/evidence/sprint-3/flow4-retest-01.png`
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - Không có (`POST /api/projects` trả `422 "Project already exists."` sau khi `PUT /api/proposals/{id}/accept` là hành vi thiết kế vì `accept` tự động tạo `Project`).
- **Ghi chú review chéo (sáng Thứ 6):**
  - Đã review PR `#25` của **Cảnh Hậu**: `OK` — đã kiểm tra các file sửa `KI-01, KI-19, KI-20, KI-21` (`PaymentServiceImpl.java`, `Payment.java`, `DisputeServiceImpl.java`), `aitasker-flow5.postman_collection.json`, `flow5-data.json`, `flow5-retest-report.md` và 3 ảnh minh chứng; không xung đột file.

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `2 / 18` *(và 6 lỗi `KI-16, 17, 18, 28, 12, 14` đã chuyển FAIL → PASS)*
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `BR-27` (`DELETE /api/files/{id}` chặn `CLIENT`), `FR-07` (`CreateProjectRequest` thiếu `@NotNull` `endDate`), `BR-17` (IDOR `GET /api/milestones/project/{projectId}`), `BR-22`/`BR-23` (phân quyền & validation AI/Recommendation).
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** Đã sửa đúng 8 file được giao (`FileStorageController`, `CreateProjectRequest`, `ProjectServiceImpl`, `MilestoneController`, `MilestoneServiceImpl`, `AiAssistantController`, `RecommendationController`, `RecommendationService`); chỉ bổ sung guard/validation/annotation và giữ nguyên chữ ký API nên không ảnh hưởng luồng chính.
- **3. Test Case chứng minh lỗi cũ đã hết (`F4-TC__`):** `F4-TC01` (`200 OK`), `F4-TC02` (`400`), `F4-TC03` (`403`), `F4-TC04`–`F4-TC09` (`403`/`400`/`200`), và `F4-TC10` (`release-payment` `200 OK`).

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [x] Build Backend xanh (`mvn -B -ntp -DskipTests package` tại `app/backend`).
- [x] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [x] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [x] File `testing/postman/data/flow4-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [x] File `testing/postman/aitasker-flow4.postman_collection.json` đã cập nhật `pm.test` và Example sau khi retest.
- [x] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
