# Báo Cáo Sửa Lỗi & Retest API — Flow 5 — Payment, Withdrawal & Dispute (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Phan Cảnh Hậu |
| **Nhánh cá nhân** | `sprint-3/hau-flow5-fix-postman` |
| **Phạm vi API** | 18 request gốc (18 REST API) |
| **Collection Postman** | `testing/postman/aitasker-flow5.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow5-data.json` |
| **Công cụ chạy test** | `[ ] Postman Runner  [ ] Newman CLI  [ ] VS Code Extension` |
| **Ngày hoàn thành GĐ1 / GĐ2** | GĐ1: `___/12/2026` · GĐ2: `___/12/2026` |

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
  - Đã review PR `#[số]` của `[Tên thành viên ghép cặp]`: `[OK / Cần sửa nhỏ]`
