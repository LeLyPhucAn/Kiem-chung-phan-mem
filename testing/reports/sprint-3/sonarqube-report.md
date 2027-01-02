# Báo Cáo Quét Phân Tích Tĩnh & Bảo Mật — SonarQube (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Dự án SonarQube** | `aitasker` *(cấu hình tại `sonar-project.properties`, version `0.3.0`)* |
| **Người thực hiện** | Lê Lý Phúc An *(Leader)* |
| **Phạm vi quét** | `app/backend/src/main/java` + `app/frontend/src` (`12k` lines) |
| **Thời điểm quét** | `30/12/2026 22:44` *(sau khi fix Flow 1 và `KI-33`..`KI-36`)* |
| **Môi trường chạy** | `[x] Docker local (http://localhost:9000 — Community 9.9.8)` |

---

## 1. Bảng chỉ số tổng quan (Quality Gate & Metrics — Overall Code)

| Chỉ số | Kết quả Sprint 3 | Rating | Ghi chú |
| :--- | :-: | :-: | :--- |
| **Quality Gate** | **`Passed`** | — | `All conditions passed` |
| **Bugs** | **`1`** | `C` *(Reliability)* | `ValidationUtils.java` L21 (`334/335` file đạt `A`, Remediation Effort `20min`) |
| **Vulnerabilities** | **`0`** | `A` *(Security)* | Không phát hiện lỗ hổng bảo mật tự động |
| **Security Hotspots** | **`0`** | `A` *(Security Review)* | `application-dev.yml` nằm ngoài `sonar.sources` (xem ghi chú Mục 3) |
| **Code Smells** | **`359`** | `A` *(Maintainability)* | Gồm các import/field/class chưa dùng & gợi ý refactor |
| **Technical Debt** | **`4d 4h`** | — | Ước lượng thời gian xử lý toàn bộ Code Smells |
| **Duplicated Lines (%)** | **`1.8%`** | — | `12k` lines, `17` duplicated blocks |
| **Coverage (%)** | **`0.0%`** | — | Trên `3.3k` lines to cover *(JaCoCo chưa chạy ở Sprint 3, bổ sung ở Sprint 5)* |

---

## 2. Danh sách các vấn đề ưu tiên & Code Smells nổi bật

| STT | Loại | Mức độ | File & dòng | Mô tả ngắn | Hướng xử lý |
| :-: | :-: | :-: | :--- | :--- | :--- |
| 1 | `Bug` | Major | `app/backend/src/main/java/com/aitasker/common/util/ValidationUtils.java` (L21) | `PHONE_PATTERN` regex `01[2\|6\|8\|9]` có ký tự `\|` dư trong character class (`20min`, Reliability `C`); lớp này hiện chưa được gọi khi chạy | Đã sửa thành `01[2689]` tại commit `8e7e9ef` trên nhánh `sprint-3-fix-api-postman-tools` |
| 2 | `Code Smell` | Minor | `RefreshTokenController.java`, `AnalyticsService.java` | Field inject không dùng (`userRepository`, `systemMetricRepository`) & 6 import thừa trong Backend | Dọn nhẹ ở Sprint 4/5 (giữ nguyên `26` JPA Entities theo SRS) |
| 3 | `Code Smell` | Minor | `ReviewStatus.java`, `PaymentResponse.java`, `api/files.js`, `Pagination.jsx` | Enum/DTO/file frontend chưa được tham chiếu | Rà soát khi mở rộng chức năng / Sprint 4 |

---

## 3. Minh chứng & nhận xét

- **Ảnh chụp Dashboard:** [sonarqube-dashboard.png](../../evidence/sprint-3/sonarqube-dashboard.png)
- **Nhận xét:**
  - Dự án đạt **Quality Gate: `Passed`** (`0` Vulnerabilities, `0` Security Hotspots, duplication thấp `1.8%`).
  - Riêng `app/backend/src/main/resources/application-dev.yml` chứa giá trị fallback (`Aa123456`, JWT dev key) nằm ngoài `sonar.sources` nên không bị cảnh báo; đây chỉ là cấu hình mặc định riêng profile `dev` (`application-prod.yml` bắt buộc đọc biến môi trường, không hardcode).
  - *Lưu ý lần quét này:* trên nhánh `main` hiển thị `Last analysis of this Branch had 2 warnings` (cảnh báo phiên bản SonarQube Community `9.9.8` cũ / thiếu report Coverage JaCoCo — không làm fail quét).
