# Báo Cáo Sửa Lỗi & Retest API — Flow 1 — Auth, Token, User & Security (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Lê Lý Phúc An (Leader) |
| **Nhánh cá nhân** | `sprint-3/an-tools-ci-and-flow1` |
| **Phạm vi API** | 17 request gốc (9 REST API) |
| **Collection Postman** | `testing/postman/aitasker-flow1.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow1-data.json` |
| **Công cụ chạy test** | `[ ] Postman Runner  [ ] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-53 / SCRUM-54` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Tấn Bão** |

> - Ngoài Flow 1, kiểm tra thêm các hạng mục Leader: SonarQube, CodeceptJS, CI, `screen-flow.md`.

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-03` *(Auth/JWT)* | `auth/service/AuthServiceImpl.java`, `security/userdetails/CustomUserDetails.java`, `security/jwt/JwtFilter.java` | Chặn tài khoản `BANNED` / `SUSPENDED` đăng nhập và dùng JWT cũ |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-04` | `security/refreshtoken/controller/RefreshTokenController.java` | Kiểm tra `token.getUser().getId()` khớp người gọi tại `/api/auth/token/revoke` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-05` | `auth/service/AuthServiceImpl.java` | Chỉ đọc header `X-Forwarded-For` khi bật cờ tin cậy proxy (`trustForwardedHeader`) |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-06` | `security/SecurityConfig.java` | Bổ sung `OPTIONS` vào danh sách CORS allowed methods |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |
| `KI-07` | `security/SecurityConfig.java` | Dọn rule lệch `/api/expert/**` (số ít) và `/api/client/**` khớp Controller `/api/experts/**` |  |  | [ ] Chưa test / [ ] PASS / [ ] FAIL |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `17 request gốc (9 REST API)` | `___` | Gồm request gốc + Negative mới |
| Số request Positive PASS / tổng | `___ / ___` | `___ / ___` | |
| Số request Negative (`400/401/403/404/422`) | `___` | `___` | Bổ sung để bắt lỗi phân quyền/validation |
| Số assertion `pm.test` PASS / FAIL | `___ / ___` | `___ / ___` | Status + trường JSON + `responseTime` |
| Số dòng dữ liệu trong `flow1-data.json` | `0` | `___` | Đã chạy qua Runner/Newman không lỗi JSON |
| Thời gian phản hồi trung bình (ms) | `___ ms` | `___ ms` | Lấy từ kết quả Runner/Newman |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

*(Điền thêm dòng cho đầy đủ toàn bộ các API thuộc Flow 1 và các lỗi đã sửa.)*

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F1-TC01` | `POST /api/auth/login` | Positive | Email & mật khẩu tài khoản `ACTIVE` | `200 OK`, trả `accessToken`, `refreshToken` |  |  |
| `F1-TC02` | `POST /api/auth/login` | Negative (`KI-03`) | Tài khoản có trạng thái `BANNED` | `403 Forbidden` (không cấp JWT) |  |  |
| `F1-TC03` | `POST /api/auth/token/revoke` | Negative (`KI-04`) | User A gửi `refreshToken` của User B | `403 Forbidden` (chặn IDOR) |  |  |
| `F1-TC__` | | | | | | |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp / log Runner hoặc Newman:** Lưu tại `testing/evidence/sprint-3/` và dẫn link dưới đây:
  - `testing/evidence/sprint-3/flow1-retest-01.png` *(thay bằng tên ảnh thực tế)*
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - `[Ghi rõ Issue_ID hoặc ghi: Không có]`
- **Ghi chú review chéo (sáng Thứ 6):**
  - Đã review PR `#[số]` của **Tấn Bão**: `[OK / Cần sửa nhỏ]`

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `___ / 17`
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `[Điền ngắn 1 dòng]`
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** `[Điền ngắn 1 dòng]`
- **3. Test Case chứng minh lỗi cũ đã hết (`F1-TC__`):** `[Điền ngắn 1 dòng]`

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [ ] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [ ] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [ ] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [ ] File `testing/postman/data/flow1-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [ ] File `testing/postman/aitasker-flow1.postman_collection.json` đã cập nhật `pm.test` và Example sau khi retest.
- [ ] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
