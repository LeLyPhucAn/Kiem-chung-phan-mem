# Báo Cáo Sửa Lỗi & Retest API — Flow 3 — Job, Proposal, AI & Recommendation (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Vũ Duy Thái |
| **Nhánh cá nhân** | `sprint-3/thai-flow3-fix-postman` |
| **Phạm vi API** | 22 request gốc (22 REST API) |
| **Collection Postman** | `testing/postman/aitasker-flow3.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow3-data.json` |
| **Công cụ chạy test** | `[ ] Postman Runner  [ ] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-57 / SCRUM-58` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Hoàng Danh** |

> - **Lưu ý phối hợp:** Không sửa `project/service/impl/ProjectServiceImpl.java` (Minh Tuấn phụ trách) và không sửa `ai/*`, `recommendation/*` (Minh Tuấn hỗ trợ sửa `KI-28`, `KI-12`, `KI-14`). Khi retest đủ 22 API ở GĐ2, kiểm tra cả kết quả sau khi nhánh Tuấn được merge hoặc `cherry-pick`.

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-08` | `proposal/controller/ProposalController.java`, `proposal/service/ProposalService.java` | Chặn IDOR: chỉ chủ Job, người nộp Proposal hoặc `ADMIN` được xem chi tiết/danh sách |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-09` | `proposal/controller/ProposalController.java`, `proposal/service/ProposalService.java` | Gắn `@PreAuthorize("hasRole('EXPERT')")` / kiểm tra `role == EXPERT` cho nộp & `/proposals/me` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-10` | `proposal/service/ProposalService.java` | Kiểm tra `job.status == OPEN` và chưa có Proposal `ACCEPTED` (trả `422` thay vì `500`) |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-11` | `job/service/JobService.java` | Chặn xóa Job đang có Proposal/Project/Recommendation (trả `409`/`422` thay vì `500`) |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-13` | `job/dto/JobPostRequest.java`, `proposal/dto/request/ProposalRequestDTO.java`, `proposal/dto/response/ProposalResponseDTO.java` | Thêm `@Size(max=255)` cho `title`/`requiredSkills` và bổ sung trường `duration` ở response |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `22 request gốc (22 REST API)` | `___` | Gồm request gốc + Negative mới |
| Số request Positive PASS / tổng | `___ / ___` | `___ / ___` | |
| Số request Negative (`400/401/403/404/422`) | `___` | `___` | Bổ sung để bắt lỗi phân quyền/validation |
| Số assertion `pm.test` PASS / FAIL | `___ / ___` | `___ / ___` | Status + trường JSON + `responseTime` |
| Số dòng dữ liệu trong `flow3-data.json` | `0` | `___` | Đã chạy qua Runner/Newman không lỗi JSON |
| Thời gian phản hồi trung bình (ms) | `___ ms` | `___ ms` | Lấy từ kết quả Runner/Newman |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

*(Điền thêm dòng cho đầy đủ toàn bộ các API thuộc Flow 3 và các lỗi đã sửa.)*

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F3-TC01` | `GET /api/proposals/job/{jobId}` | Negative (`KI-08`) | User không phải chủ Job gọi xem danh sách Proposal | `403 Forbidden` (chặn IDOR) |  |  |
| `F3-TC02` | `POST /api/proposals` | Negative (`KI-09`) | Tài khoản `CLIENT` gửi tạo Proposal | `403 Forbidden` |  |  |
| `F3-TC03` | `PUT /api/proposals/{id}/accept` | Negative (`KI-10`) | Chấp nhận Proposal thứ 2 trên cùng Job đã có `ACCEPTED` | `422 Unprocessable Entity` |  |  |
| `F3-TC04` | `DELETE /api/jobs/{id}` | Negative (`KI-11`) | Xóa Job đang gắn Proposal/Project | `409/422` (không trả `500`) |  |  |
| `F3-TC__` | | | | | | |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Lưu tại `testing/evidence/sprint-3/` và dẫn link dưới đây:
  - `testing/evidence/sprint-3/flow3-retest-01.png` *(thay bằng tên ảnh thực tế)*
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - `[Ghi rõ Issue_ID hoặc ghi: Không có]`
- **Ghi chú review chéo (sáng Thứ 6):**
  - Đã review PR `#[số]` của **Hoàng Danh**: `[OK / Cần sửa nhỏ]`

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `___ / 22`
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `[Điền ngắn 1 dòng]`
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** `[Điền ngắn 1 dòng]`
- **3. Test Case chứng minh lỗi cũ đã hết (`F3-TC__`):** `[Điền ngắn 1 dòng]`

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [ ] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [ ] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [ ] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [ ] File `testing/postman/data/flow3-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [ ] File `testing/postman/aitasker-flow3.postman_collection.json` đã cập nhật `pm.test` và Example sau khi retest.
- [ ] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
