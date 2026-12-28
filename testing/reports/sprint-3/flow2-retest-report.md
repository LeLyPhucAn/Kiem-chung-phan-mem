# Báo Cáo Sửa Lỗi & Retest API — Flow 2 — Expert, Portfolio, Service & Review (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Mai Hoàng Danh |
| **Nhánh cá nhân** | `sprint-3/danh-flow2-fix-postman` |
| **Phạm vi API** | 12 request gốc (12 REST API) |
| **Collection Postman** | `testing/postman/aitasker-flow2.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow2-data.json` |
| **Công cụ chạy test** | `[ ] Postman Runner  [ ] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-55 / SCRUM-56` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Duy Thái** |

> - Chờ Hậu đẩy fix `KI-01` sớm đầu T2 (hoặc `cherry-pick` commit `KI-01`) để hoàn thành chuỗi Project `COMPLETED` trước khi retest `POST /api/reviews`.

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-29` | `expert/service/impl/ExpertServiceImpl.java` | Bổ sung điều kiện lọc `minRating` trong `GET /api/experts/search` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-30` | `common/enums/ReviewType.java` | Sửa typo enum `EXPERT_TO_cLIENT` → `EXPERT_TO_CLIENT` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-31` | `review/service/ReviewService.java` | Kiểm tra chiều `ReviewType` khớp vai trò người gửi (`CLIENT` / `EXPERT`) |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `12 request gốc (12 REST API)` | `___` | Gồm request gốc + Negative mới |
| Số request Positive PASS / tổng | `___ / ___` | `___ / ___` | |
| Số request Negative (`400/401/403/404/422`) | `___` | `___` | Bổ sung để bắt lỗi phân quyền/validation |
| Số assertion `pm.test` PASS / FAIL | `___ / ___` | `___ / ___` | Status + trường JSON + `responseTime` |
| Số dòng dữ liệu trong `flow2-data.json` | `0` | `___` | Đã chạy qua Runner/Newman không lỗi JSON |
| Thời gian phản hồi trung bình (ms) | `___ ms` | `___ ms` | Lấy từ kết quả Runner/Newman |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

*(Điền thêm dòng cho đầy đủ toàn bộ các API thuộc Flow 2 và các lỗi đã sửa.)*

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F2-TC01` | `GET /api/experts/search?minRating=4.5` | Positive (`KI-29`) | Tham số `minRating=4.5` | `200 OK`, mọi Expert trả về có rating ≥ 4.5 |  |  |
| `F2-TC02` | `POST /api/reviews` | Positive (`KI-30`) | `type: "EXPERT_TO_CLIENT"` bởi tài khoản `EXPERT` | `200/201`, lưu đánh giá thành công |  |  |
| `F2-TC03` | `POST /api/reviews` | Negative (`KI-31`) | `CLIENT` gửi `type: "EXPERT_TO_CLIENT"` | `400/403`, từ chối sai chiều vai trò |  |  |
| `F2-TC__` | | | | | | |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Lưu tại `testing/evidence/sprint-3/` và dẫn link dưới đây:
  - `testing/evidence/sprint-3/flow2-retest-01.png` *(thay bằng tên ảnh thực tế)*
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - `[Ghi rõ Issue_ID hoặc ghi: Không có]`
- **Ghi chú review chéo (sáng Thứ 6):**
  - Đã review PR `#[số]` của **Duy Thái**: `[OK / Cần sửa nhỏ]`

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `___ / 12`
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `[Điền ngắn 1 dòng]`
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** `[Điền ngắn 1 dòng]`
- **3. Test Case chứng minh lỗi cũ đã hết (`F2-TC__`):** `[Điền ngắn 1 dòng]`

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [ ] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [ ] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [ ] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [ ] File `testing/postman/data/flow2-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [ ] File `testing/postman/aitasker-flow2.postman_collection.json` đã cập nhật `pm.test` và Example sau khi retest.
- [ ] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
