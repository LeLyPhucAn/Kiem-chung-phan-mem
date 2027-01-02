# Báo Cáo Sửa Lỗi & Retest API — Flow 1 — Auth, Token, User & Security (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Lê Lý Phúc An (Leader) |
| **Nhánh cá nhân** | `sprint-3/an-tools-ci-and-flow1` |
| **Phạm vi API** | 17 request gốc (9 REST API) + 9 ca kiểm tra sửa lỗi/bảo mật + 1 Data-Driven |
| **Collection Postman** | `testing/postman/aitasker-flow1.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow1-data.json` |
| **Công cụ chạy test** | `[x] Postman Runner  [x] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-53 / SCRUM-54` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Tấn Bão** |

> - Ngoài Flow 1, hoàn tất thêm các hạng mục Leader: SonarQube (`sonarqube-report.md`, Quality Gate `Passed`), CodeceptJS (`2 passed // 4s`), CI 4 job (`.github/workflows/ci.yml`), `screen-flow.md` (`27` route / `23` component).

---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-03` *(Auth/JWT)* | `auth/service/AuthServiceImpl.java`, `security/userdetails/CustomUserDetails.java`, `security/jwt/JwtFilter.java`, `security/refreshtoken/controller/RefreshTokenController.java` | Chặn tài khoản `BANNED` / `SUSPENDED` đăng nhập, refresh token và dùng JWT cũ | Kiểm tra `user.getStatus() != UserStatus.ACTIVE` ném `403`, cập nhật `isEnabled()`/`isAccountNonLocked()` và chặn JWT cũ trong `JwtFilter` | `75d6f99` | [x] PASS |
| `KI-04` | `security/refreshtoken/controller/RefreshTokenController.java` | Kiểm tra `token.getUser().getId()` khớp người gọi tại `/api/auth/token/revoke` | Chỉ chủ sở hữu token hoặc `ADMIN` được thu hồi; người khác gọi trả `403` | `75d6f99` | [x] PASS |
| `KI-05` | `auth/service/AuthServiceImpl.java` | Chỉ đọc header `X-Forwarded-For` khi bật cờ tin cậy proxy (`trustForwardedHeader`) | Thêm `@Value("${app.security.trust-forwarded-header:false}")`, mặc định dùng `getRemoteAddr()` | `75d6f99` | [x] PASS |
| `KI-06` | `security/SecurityConfig.java` | Bổ sung `OPTIONS` vào danh sách CORS allowed methods | Thêm `configuration.addAllowedMethod("OPTIONS")` | `75d6f99` | [x] PASS |
| `KI-07` | `security/SecurityConfig.java` | Dọn rule lệch `/api/expert/**` (số ít) và `/api/client/**` khớp Controller `/api/experts/**` | Gỡ 2 rule sai đường dẫn; phân quyền `/api/experts/**` theo `@PreAuthorize` | `75d6f99` | [x] PASS |
| `KI-33` *(Bổ sung)* | `expert/service/impl/FileStorageServiceImpl.java` | Đổi `RuntimeException` sang `ResourceNotFoundException` khi tải tệp không tồn tại | `GET /api/files/999999` trả `404` thay vì `500` | `5a0c3e3` | [x] PASS |
| `KI-34` *(Bổ sung)* | `app/frontend/src/pages/shared/ProjectWorkspace.jsx` | Sửa typo enum `EXPERT_TO_cLIENT` thành `EXPERT_TO_CLIENT` | Đồng bộ Frontend với bản sửa `KI-30` ở Backend | `5a0c3e3` | [x] PASS |
| `KI-35` *(Bổ sung)* | `security/filter/RateLimitFilter.java` | Cho phép cấu hình `app.security.rate-limit-per-minute` (mặc định `100`) | Hỗ trợ mở rộng giới hạn khi chạy toàn bộ collection local | `5a0c3e3` | [x] PASS |
| `KI-36` *(Bổ sung)* | `auth/service/AuthServiceImpl.java` | Kiểm tra cờ `revoked` trong `refresh()` | Từ chối làm mới khi refresh token đã thu hồi | `5a0c3e3` | [x] PASS |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Tổng số request trong Collection | `17` | `27` | `17` gốc + `9` Folder 4 + `1` Folder 5 (`25` chạy tự động trên Runner, bỏ `1.9` do cần `resetToken` thủ công) |
| Số request Positive PASS / tổng | `13 / 13` | `15 / 15` *(Runner)* + `3 / 3` *(Data)* | Gồm cả `4.3` CORS `OPTIONS`, `4.5` ban, `4.8` unban |
| Số request Negative (`400/401/403/404/422`) | `4` | `10` *(Runner)* + `5` *(Data)* | `1.3`, `1.4`, `2.2`, `2.4`, `4.1`, `4.2`, `4.4`, `4.6`, `4.7`, `4.9` |
| Số assertion `pm.test` PASS / FAIL | `32 / 0` | `73 / 0` *(Runner)* · `24 / 0` *(Newman)* | Tổng **`97 / 97` PASS** (thêm kiểm tra `responseTime < 2000ms` ở Collection-level) |
| Số dòng dữ liệu trong `flow1-data.json` | `0` | `8` | `3` positive, `5` negative; chạy Newman không lỗi JSON |
| Thời gian phản hồi trung bình (ms) | `Chưa đo` | `62 ms` *(Runner)* · `61 ms` *(Newman)* | Runner: `3s 461ms` cho `25` request; Newman: `1190ms` (`min 9ms`, `max 134ms`) |

---

## 3. Chi tiết Test Case Positive & Negative đã chạy

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| `F1-TC01` | `POST /api/auth/register` | Positive | Tài khoản `CLIENT` / `EXPERT` email mới kèm `Date.now()` | `200 OK`, trả message đăng ký thành công | `200 OK` (`181 ms` / `126 ms`) | PASS |
| `F1-TC02` | `POST /api/auth/register` | Negative | Gửi `role: "ADMIN"` | `400 Bad Request`, chặn tự đăng ký ADMIN | `400 Bad Request` (`111 ms`) | PASS |
| `F1-TC03` | `POST /api/auth/login` | Negative | Sai mật khẩu | `400 Bad Request`, báo sai thông tin | `400 Bad Request` (`125 ms`) | PASS |
| `F1-TC04` | `POST /api/auth/login` | Positive | `CLIENT`, `EXPERT`, `ADMIN` hợp lệ | `200 OK`, trả `token` (và `refreshToken`) | `200 OK` (`184 ms` / `135 ms` / `142 ms`) | PASS |
| `F1-TC05` | `POST /api/auth/forgot-password` | Positive | Email Client hợp lệ | `200 OK`, `success: true` | `200 OK` (`49 ms`) | PASS |
| `F1-TC06` | `GET /api/users/me` | Positive / Negative | Có token Client / không token | `200 OK` / `401 Unauthorized` | `200 OK` (`42 ms`) / `401` (`8 ms`) | PASS |
| `F1-TC07` | `GET /api/admin/test` | Positive / Negative | Token `ADMIN` / token `CLIENT` | `200 OK` / `403 Forbidden` | `200 OK` (`15 ms`) / `403` (`16 ms`) | PASS |
| `F1-TC08` | `POST /api/auth/token/verify` & `/refresh` | Positive | `refreshToken` còn hiệu lực | `200 OK`, `valid: true` & trả `accessToken` mới | `200 OK` (`16 ms` / `18 ms`) | PASS |
| `F1-TC09` | `POST /api/auth/token/revoke` & `/verify` | Positive | Chủ token thu hồi rồi kiểm tra lại | `200 OK`, sau revoke `valid: false` | `200 OK` (`56 ms` / `13 ms`) | PASS |
| `F1-TC10` | `POST /api/auth/token/revoke` | Negative (`KI-04`) | Expert gửi `refreshToken` của Client | `403 Forbidden`, `success: false` | `403 Forbidden` (`26 ms`) | PASS |
| `F1-TC11` | `POST /api/auth/token/refresh` | Negative (`KI-36`) | Refresh bằng token đã revoke | `200 OK`, `success: false` (`Invalid or expired`) | `200 OK`, `success: false` (`13 ms`) | PASS |
| `F1-TC12` | `OPTIONS /api/auth/login` | Positive (`KI-06`) | Preflight với `Origin: http://localhost:5173` | `200 OK`, header chứa `OPTIONS` | `200 OK`, có `OPTIONS` (`5 ms`) | PASS |
| `F1-TC13` | `GET /api/files/999999` | Negative (`KI-33`) | ID tệp không tồn tại | `404 Not Found`, `success: false` | `404 Not Found` (`49 ms`) | PASS |
| `F1-TC14` | `PUT /api/admin/users/{id}/ban` → `POST /login` → `GET /users/me` → `/unban` | Negative (`KI-03`) | Khóa Client test → login lại & gọi bằng JWT cũ → mở khóa | `200` → `403` → `403` → `200` | `200` (`45 ms`) → `403` (`109 ms`) → `403` (`16 ms`) → `200` (`26 ms`) | PASS |
| `F1-TC15` | `POST /api/auth/reset-password` | Negative | `token: "token-khong-hop-le"` | `422 Unprocessable Entity`, `success: false` | `422` (`23 ms`) | PASS |
| `F1-DATA-01..08` | Data-Driven (`flow1-data.json`) | 3 Pos / 5 Neg | `8` dòng qua Newman (`login`, `forgot-password`, `register`, `reset-password`) | Đúng status & trường JSON từng dòng | `8/8` iterations, `24/24` PASS (`61 ms` avg) | PASS |

---

## 4. Minh chứng & Tồn đọng

- **Ảnh chụp Runner / Newman & công cụ Sprint 3:**
  - `testing/evidence/sprint-3/flow1-retest-01.jpg` *(Postman Runner tổng kết `73/73 PASS`, `Avg. 62 ms`, `1.1–1.4`)*
  - `testing/evidence/sprint-3/flow1-retest-security-02.jpg` *(Folder 4: `KI-04`, `KI-36`, `KI-06`, `KI-33`)*
  - `testing/evidence/sprint-3/flow1-retest-ki03-03.jpg` *(Folder 4: `KI-03` ban, login `403`, JWT cũ `403`, unban)*
  - `testing/evidence/sprint-3/flow1-data-newman-04.png` *(Newman CLI Data-Driven `flow1-data.json`: `8/8`, `24/24 PASS`, `avg 61ms`)*
  - `testing/evidence/sprint-3/sonarqube-dashboard.png` *(Quality Gate `Passed`, `1` Bug, `0` Vulnerabilities, `359` Code Smells)*
  - `testing/evidence/sprint-3/codeceptjs-smoke.png` *(CodeceptJS smoke test `2 passed // 4s`)*
- **Vấn đề chưa xử lý được / đề xuất chuyển Sprint 4:**
  - `KI-32` (`GET /api/payments/transactions/{paymentId}` thiếu kiểm tra quyền sở hữu — không sửa trên nhánh này để tránh trùng `PaymentServiceImpl.java` với Hậu).
  - `1 Bug` SonarQube tại `ValidationUtils.java` L21 (`PHONE_PATTERN` dư ký tự `|` trong `01[2|6|8|9]`, Reliability `C`, class hiện chưa được gọi khi chạy).
  - Request `1.9 Reset Password` chạy thủ công riêng lẻ khi cần copy `resetToken` từ console Backend (bản chạy tự động đã phủ endpoint bằng `4.9` và `F1-DATA-08`).
- **Ghi chú review chéo (sáng Thứ 6):**
  - Chờ review PR của **Tấn Bão** (`SCRUM-63/64`, kiểm tra thêm `KI-27` `NotificationController.java`) vào sáng `01/01/2027`.

---

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- **Số API chuyển FAIL/Blocked → PASS sau khi sửa:** `6 / 6` nhóm lỗi đã kiểm chứng runtime (`KI-03`, `KI-04`, `KI-06`, `KI-33`, `KI-36` PASS; `KI-05`, `KI-07`, `KI-34`, `KI-35` kiểm tra qua mã nguồn và cấu hình).
- **1. Quy tắc SRS v1.1 bị vi phạm (`BR-xx` / `NFR-xx`):** `BR-03` (tài khoản bị khóa vẫn đăng nhập/dùng JWT cũ), `NFR-04` (thiếu CORS `OPTIONS`), và kiểm soát quyền sở hữu khi thu hồi token (`KI-04`).
- **2. File Java / hàm đã sửa & lý do không làm gãy luồng chính:** sửa đúng phạm vi `AuthServiceImpl`, `CustomUserDetails`, `JwtFilter`, `RefreshTokenController`, `SecurityConfig`, `RateLimitFilter`, `FileStorageServiceImpl` và đồng bộ enum ở `ProjectWorkspace.jsx`; tài khoản `ACTIVE` và luồng đăng nhập/refresh/revoke hợp lệ vẫn trả `200 OK`.
- **3. Test Case chứng minh lỗi cũ đã hết (`F1-TCxx`):** `F1-TC10` (`KI-04` `403`), `F1-TC11` (`KI-36` `success: false`), `F1-TC12` (`KI-06` `OPTIONS`), `F1-TC13` (`KI-33` `404`), `F1-TC14` (`KI-03` ban → login `403` → JWT cũ `403` → unban), và `F1-DATA-01..08` (`24/24` PASS).

---

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [x] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [x] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [x] Đã điền đủ 5 mục trong báo cáo này (không còn ô `___`).
- [x] File `testing/postman/data/flow1-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [x] File `testing/postman/aitasker-flow1.postman_collection.json` đã cập nhật `pm.test` và kiểm thử lại (`73/73` Runner + `24/24` Newman).
- [x] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
