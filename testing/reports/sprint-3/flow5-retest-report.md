# Báo Cáo Sửa Lỗi & Retest API — Flow 5 — Payment, Withdrawal & Dispute (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Phan Cảnh Hậu |
| **Nhánh cá nhân** | `sprint-3/hau-flow5-fix-postman` |
| **Phạm vi API** | 18 request gốc (18 REST API) |
| **Collection Postman** | `testing/postman/aitasker-flow5.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow5-data.json` |
| **Công cụ chạy test** | `[x] Postman Runner  [x] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-61 / SCRUM-62` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Minh Tuấn** |

> - **Ưu tiên đầu Thứ Hai `28/12`:** Push commit sửa `KI-01` sớm nhất trong ngày và báo Leader để Tuấn (`release-payment`) và Danh (`Review`) không bị chặn giữa tuần.

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-01` *(Ưu tiên T2)* | `payment/service/PaymentServiceImpl.java` | Gán `remainingAmount = amount` khi tạo bản ghi nạp Escrow ở `deposit()` | Thêm 1 dòng gán `remainingAmount` bằng số tiền nạp trong `deposit()`; API không còn trả `500`. | `e4db49e` | [ ] Chưa test / [x] PASS / [ ] FAIL |
| `KI-19` | `payment/controller/PaymentController.java`, `payment/service/PaymentServiceImpl.java` | Kiểm tra `currentUser` là chủ Project ở `POST /api/payments/deposit` và `PUT /api/payments/release` | Thêm hàm `checkProjectOwner()`, gọi trong `deposit()` và `release()`; không phải chủ Project thì trả `403`. Không phải sửa `PaymentController.java`. | `0ae7899` | [ ] Chưa test / [x] PASS / [ ] FAIL |
| `KI-20` | `dispute/service/impl/DisputeServiceImpl.java` | Cập nhật trạng thái Project sang `DISPUTED` khi mở Dispute tại `POST /api/disputes` | Khi tạo Dispute, đổi trạng thái Project sang `DISPUTED` rồi lưu. | `0ae7899` | [ ] Chưa test / [x] PASS / [ ] FAIL |
| `KI-21` | `dispute/service/impl/DisputeServiceImpl.java` | Kiểm tra `paymentId` thuộc đúng Project đang tranh chấp khi hoàn tiền tại `resolve()` | Tìm Payment theo `paymentId`, so sánh Project của Payment với Project của Dispute; khác nhau thì trả `422`. | `0ae7899` | [ ] Chưa test / [x] PASS / [ ] FAIL |

**Thay đổi bổ sung ngoài 4 lỗi trên:** sau khi sửa `KI-01`, các API nạp tiền, giải ngân và xem giao dịch trả JSON lặp vô hạn (Payment → Project → Proposal → Project...). Đã thêm 3 dòng (`@JsonIgnoreProperties`) vào `payment/entity/Payment.java`; JSON của `deposit` còn 1.76 KB và hợp lệ. File này nằm ngoài danh sách được phân công: Leader Lê Lý Phúc An đã đồng ý ngày 31/12/2026, commit `f227f9e`.

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `18 request gốc (18 REST API)` | `22` | 18 request gốc + 3 Negative + 1 request data-driven |
| Số request Positive PASS / tổng | `10 / 18` | `18 / 18` | Số trước fix lấy từ `sprint3-summary.md` (10 PASS / 8 FAIL-Blocked) |
| Số request Negative (`400/401/403/404/422`) | `0` | `3` | `F5-N01`, `F5-N02` (`403`), `F5-N03` (`422`). Bổ sung để bắt lỗi phân quyền/validation |
| Số assertion `pm.test` PASS / FAIL | Không lưu số liệu | `72 / 0` | Postman Runner, 21 request, 31/12/2026 14:21. Status + trường JSON + `responseTime`. Data-driven chạy riêng bằng Newman: `7 / 0` |
| Số dòng dữ liệu trong `flow5-data.json` | `0` | `3` | 1 positive + 2 negative. Đã chạy qua Newman không lỗi JSON |
| Thời gian phản hồi trung bình (ms) | Không lưu số liệu | `21 ms` | Runner và Newman đều ra 21 ms |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F5-TC01` | `POST /api/payments/deposit` | Positive (`KI-01`) | Chủ Project nạp tiền Escrow hợp lệ | `200/201`, lưu `remainingAmount = amount` | `200`, `status = HELD`, có `data.remainingAmount` | PASS |
| `F5-TC02` | `POST /api/payments/deposit` | Negative (`KI-19`) | `CLIENT` khác không phải chủ Project nạp tiền | `403 Forbidden` (chặn IDOR) | `403` | PASS |
| `F5-TC03` | `POST /api/disputes` | Positive (`KI-20`) | Mở tranh chấp cho Project đang hoạt động | `200/201`, Project chuyển `DISPUTED` | `201`, Dispute `OPEN`; `GET /api/projects/client` cho thấy Project 1 là `DISPUTED` | PASS |
| `F5-TC04` | `PUT /api/disputes/{id}/resolve` | Negative (`KI-21`) | Admin hoàn tiền với `paymentId` thuộc Project khác | `400/422` (từ chối hoàn nhầm) | `422`, "Payment không thuộc Project đang tranh chấp" | PASS |
| `F5-TC05` | `PUT /api/payments/release` | Negative (`KI-19`) | `CLIENT` khác giải ngân Payment không thuộc mình | `403 Forbidden` | `403` | PASS |
| `F5-TC06` | `PUT /api/payments/release` | Positive | Chủ Project giải ngân Payment đang `HELD` | `200`, `RELEASED` | `200`, `RELEASED` | PASS |
| `F5-TC07` | `PUT /api/payments/{id}/refund` | Positive | Admin hoàn tiền Payment đang `HELD` | `200`, `REFUNDED` | `200`, `REFUNDED` | PASS |
| `F5-TC08` | `GET /api/payments/transactions/{paymentId}` | Positive | `paymentId` vừa nạp | `200` | `200` | PASS |
| `F5-TC09` | `GET /api/payments/transactions/me` | Positive | Token Client | `200` | `200` | PASS |
| `F5-TC10` | `POST /api/withdrawals` | Positive | Expert rút tiền trong số dư | `200`, `PENDING` | `200`, `PENDING` | PASS |
| `F5-TC11` | `GET /api/withdrawals/me` | Positive | Token Expert | `200` | `200` | PASS |
| `F5-TC12` | `GET /api/admin/payments/transactions` | Positive | Token Admin | `200` | `200` | PASS |
| `F5-TC13` | `GET /api/admin/payments/withdrawals?status=PENDING` | Positive | Token Admin | `200` | `200` | PASS |
| `F5-TC14` | `GET /api/admin/payments` | Positive | Token Admin | `200` | `200` | PASS |
| `F5-TC15` | `PUT /api/admin/payments/withdrawals/{id}/approve` | Positive | Admin duyệt yêu cầu rút `PENDING` | `200`, `APPROVED` | `200`, `APPROVED` | PASS |
| `F5-TC16` | `GET /api/disputes` | Positive | Danh sách Dispute | `200` | `200` | PASS |
| `F5-TC17` | `GET /api/disputes/{id}` | Positive | `disputeId` vừa tạo | `200` | `200` | PASS |
| `F5-TC18` | `POST /api/disputes/{id}/evidence` | Positive | Thêm bằng chứng vào Dispute đang mở | `200` | `200` | PASS |
| `F5-TC19` | `POST /api/disputes/{id}/messages` | Positive | Thêm tin nhắn vào Dispute đang mở | `200` | `200` | PASS |
| `F5-TC20` | `PUT /api/disputes/{id}/resolve` | Positive | Admin xử lý Dispute đang mở | `200`, `RESOLVED` | `200`, `RESOLVED` | PASS |
| `F5-TC21` | `GET /api/admin/disputes` | Positive | Token Admin | `200` | `200` | PASS |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Lưu tại `testing/evidence/sprint-3/` và dẫn link dưới đây:
  - `testing/evidence/sprint-3/flow5-retest-01.png` (Runner: 21 request, 72/72 PASS)
  - `testing/evidence/sprint-3/flow5-KI-20-project-disputed.png` (Project 1 chuyển `DISPUTED`)
  - `testing/evidence/sprint-3/flow5-data-driven-01.png` (Newman: 3 dòng dữ liệu, 7/7 PASS)
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - Sau khi Dispute được xử lý (`RESOLVED`), Project vẫn ở trạng thái `DISPUTED`, chưa có chỗ nào chuyển về `ACTIVE`. Cần Leader chốt quy tắc.
  - Chưa chạy lại unit test Backend (build dùng `-DskipTests`).
- **Ghi chú review chéo (sáng Thứ 6):**
  - Đã review PR `#26` của **Minh Tuấn** (góp ý `sortBy=isAccepted` tại `RecommendationService` và ca `N8` truyền đúng ID `CLIENT`, đã cập nhật trên nhánh tuần).

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `8 / 18`
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `BR-16` (KI-01), `BR-17` (KI-19), `BR-25` (KI-20), `BR-26` (KI-21).
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** `PaymentServiceImpl` (`deposit`, `release`, thêm `checkProjectOwner`), `DisputeServiceImpl` (tạo Dispute, `resolve`), `Payment.java` (3 dòng). Chỉ thêm điều kiện kiểm tra và gán giá trị, 18/18 request gốc vẫn PASS.
- **3. Test Case chứng minh lỗi cũ đã hết (`F5-TC`):** `F5-TC01` (KI-01), `F5-TC02` và `F5-TC05` (KI-19), `F5-TC03` (KI-20), `F5-TC04` (KI-21).

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [x] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [x] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`). Ngoại lệ: `Payment.java`, đã được Leader đồng ý (xem Mục 1).
- [x] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [x] File `testing/postman/data/flow5-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [x] File `testing/postman/aitasker-flow5.postman_collection.json` đã cập nhật `pm.test` và Example sau khi retest.
- [x] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
