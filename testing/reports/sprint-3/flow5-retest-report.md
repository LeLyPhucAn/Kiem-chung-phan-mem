# Báo Cáo Sửa Lỗi & Retest API — Flow 5 — Payment, Withdrawal & Dispute (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Phan Cảnh Hậu |
| **Nhánh cá nhân** | `sprint-3/hau-flow5-fix-postman` |
| **Phạm vi API** | 18 request gốc (18 REST API) |
| **Collection Postman** | `testing/postman/aitasker-flow5.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow5-data.json` |
| **Công cụ chạy test** | `[ ] Postman Runner  [ ] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-61 / SCRUM-62` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Minh Tuấn** |

> - **Ưu tiên đầu Thứ Hai `28/12`:** Push commit sửa `KI-01` sớm nhất trong ngày và báo Leader để Tuấn (`release-payment`) và Danh (`Review`) không bị chặn giữa tuần.

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-01` *(Ưu tiên T2)* | `payment/service/PaymentServiceImpl.java` | Gán `remainingAmount = amount` khi tạo bản ghi nạp Escrow ở `deposit()` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-19` | `payment/controller/PaymentController.java`, `payment/service/PaymentServiceImpl.java` | Kiểm tra `currentUser` là chủ Project ở `POST /api/payments/deposit` và `PUT /api/payments/release` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-20` | `dispute/service/impl/DisputeServiceImpl.java` | Cập nhật trạng thái Project sang `DISPUTED` khi mở Dispute tại `POST /api/disputes` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-21` | `dispute/service/impl/DisputeServiceImpl.java` | Kiểm tra `paymentId` thuộc đúng Project đang tranh chấp khi hoàn tiền tại `resolve()` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `18 request gốc (18 REST API)` | `___` | Gồm request gốc + Negative mới |
| Số request Positive PASS / tổng | `___ / ___` | `___ / ___` | |
| Số request Negative (`400/401/403/404/422`) | `___` | `___` | Bổ sung để bắt lỗi phân quyền/validation |
| Số assertion `pm.test` PASS / FAIL | `___ / ___` | `___ / ___` | Status + trường JSON + `responseTime` |
| Số dòng dữ liệu trong `flow5-data.json` | `0` | `___` | Đã chạy qua Runner/Newman không lỗi JSON |
| Thời gian phản hồi trung bình (ms) | `___ ms` | `___ ms` | Lấy từ kết quả Runner/Newman |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

*(Điền thêm dòng cho đầy đủ toàn bộ các API thuộc Flow 5 và các lỗi đã sửa.)*

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F5-TC01` | `POST /api/payments/deposit` | Positive (`KI-01`) | Chủ Project nạp tiền Escrow hợp lệ | `200/201`, lưu `remainingAmount = amount` |  |  |
| `F5-TC02` | `POST /api/payments/deposit` | Negative (`KI-19`) | `CLIENT` khác không phải chủ Project nạp tiền | `403 Forbidden` (chặn IDOR) |  |  |
| `F5-TC03` | `POST /api/disputes` | Positive (`KI-20`) | Mở tranh chấp cho Project đang hoạt động | `200/201`, Project chuyển `DISPUTED` |  |  |
| `F5-TC04` | `PUT /api/disputes/{id}/resolve` | Negative (`KI-21`) | Admin hoàn tiền với `paymentId` thuộc Project khác | `400/422` (từ chối hoàn nhầm) |  |  |
| `F5-TC__` | | | | | | |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Lưu tại `testing/evidence/sprint-3/` và dẫn link dưới đây:
  - `testing/evidence/sprint-3/flow5-retest-01.png` *(thay bằng tên ảnh thực tế)*
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - `[Ghi rõ Issue_ID hoặc ghi: Không có]`
- **Ghi chú review chéo (sáng Thứ 6):**
  - Đã review PR `#[số]` của **Minh Tuấn**: `[OK / Cần sửa nhỏ]`

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `___ / 18`
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `[Điền ngắn 1 dòng]`
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** `[Điền ngắn 1 dòng]`
- **3. Test Case chứng minh lỗi cũ đã hết (`F5-TC__`):** `[Điền ngắn 1 dòng]`

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [ ] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [ ] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [ ] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [ ] File `testing/postman/data/flow5-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [ ] File `testing/postman/aitasker-flow5.postman_collection.json` đã cập nhật `pm.test` và Example sau khi retest.
- [ ] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
