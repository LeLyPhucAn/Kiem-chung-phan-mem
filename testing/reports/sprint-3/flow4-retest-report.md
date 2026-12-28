# Báo Cáo Sửa Lỗi & Retest API — Flow 4 — Project, Milestone, Delivery & File (+ hỗ trợ AI/Recommendation) (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Nguyễn Ngọc Minh Tuấn |
| **Nhánh cá nhân** | `sprint-3/tuan-flow4-fix-postman` |
| **Phạm vi API** | 18 request gốc (18 REST API) |
| **Collection Postman** | `testing/postman/aitasker-flow4.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow4-data.json` |
| **Công cụ chạy test** | `[ ] Postman Runner  [ ] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-59 / SCRUM-60` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Cảnh Hậu** |

> - **Lưu ý:** Gỡ assertion nới lỏng `oneOf([200, 422])` ở API `release-payment` sau khi Hậu fix `KI-01`, kiểm tra xác nhận trả `200 OK`. Không sửa `ExpertServiceImpl.java` (Danh phụ trách).

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-16` | `expert/controller/FileStorageController.java` | Mở quyền `DELETE /api/files/{id}` cho cả `CLIENT` (người tải lên tệp) |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-17` | `project/dto/request/CreateProjectRequest.java`, `project/service/impl/ProjectServiceImpl.java` | Thêm `@NotNull` cho `endDate` và tránh `NullPointerException` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-18` | `milestone/controller/MilestoneController.java`, `milestone/service/impl/MilestoneServiceImpl.java` | Chặn IDOR: chỉ thành viên Project hoặc `ADMIN` được gọi `GET /api/milestones/project/{projectId}` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-28` *(hỗ trợ F3)* | `ai/controller/AiAssistantController.java` | Tách `@PreAuthorize`: `CLIENT` cho `/job-assistant`, `EXPERT` cho `/service-generator` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-12` *(hỗ trợ F3)* | `ai/controller/AiAssistantController.java`, `recommendation/service/RecommendationService.java` | Xử lý thiếu `prompt`/sai `sortBy` trả `400` thay vì `500`; kiểm tra vai trò `EXPERT` tại `saveFeedback()` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-14` *(hỗ trợ F3)* | `recommendation/controller/RecommendationController.java`, `recommendation/service/RecommendationService.java` | Sửa message nhầm tại `history/{jobId}`, sắp xếp giảm dần theo `matchScore` và ghi chú `recommendationAccuracy` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `18 request gốc (18 REST API)` | `___` | Gồm request gốc + Negative mới |
| Số request Positive PASS / tổng | `___ / ___` | `___ / ___` | |
| Số request Negative (`400/401/403/404/422`) | `___` | `___` | Bổ sung để bắt lỗi phân quyền/validation |
| Số assertion `pm.test` PASS / FAIL | `___ / ___` | `___ / ___` | Status + trường JSON + `responseTime` |
| Số dòng dữ liệu trong `flow4-data.json` | `0` | `___` | Đã chạy qua Runner/Newman không lỗi JSON |
| Thời gian phản hồi trung bình (ms) | `___ ms` | `___ ms` | Lấy từ kết quả Runner/Newman |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

*(Điền thêm dòng cho đầy đủ toàn bộ các API thuộc Flow 4 và các lỗi đã sửa.)*

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F4-TC01` | `DELETE /api/files/{id}` | Positive (`KI-16`) | Tài khoản `CLIENT` xóa tệp do chính mình tải lên | `200/204` (không bị `403`) |  |  |
| `F4-TC02` | `POST /api/projects` | Negative (`KI-17`) | Payload thiếu `endDate` (`null`) | `400 Bad Request` (không trả `500`) |  |  |
| `F4-TC03` | `GET /api/milestones/project/{projectId}` | Negative (`KI-18`) | User không thuộc Project gọi xem Milestone | `403 Forbidden` |  |  |
| `F4-TC04` | `POST /api/ai/job-assistant` | Negative (`KI-28`) | Tài khoản `EXPERT` gọi API dành riêng `CLIENT` | `403 Forbidden` |  |  |
| `F4-TC__` | | | | | | |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Lưu tại `testing/evidence/sprint-3/` và dẫn link dưới đây:
  - `testing/evidence/sprint-3/flow4-retest-01.png` *(thay bằng tên ảnh thực tế)*
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - `[Ghi rõ Issue_ID hoặc ghi: Không có]`
- **Ghi chú review chéo (sáng Thứ 6):**
  - Đã review PR `#[số]` của **Cảnh Hậu**: `[OK / Cần sửa nhỏ]`

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `___ / 18`
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `[Điền ngắn 1 dòng]`
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** `[Điền ngắn 1 dòng]`
- **3. Test Case chứng minh lỗi cũ đã hết (`F4-TC__`):** `[Điền ngắn 1 dòng]`

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [ ] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [ ] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [ ] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [ ] File `testing/postman/data/flow4-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [ ] File `testing/postman/aitasker-flow4.postman_collection.json` đã cập nhật `pm.test` và Example sau khi retest.
- [ ] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
