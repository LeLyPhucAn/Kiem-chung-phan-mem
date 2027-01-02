## 1. Liên kết Jira & Tóm tắt thay đổi

- **Mã Ticket Jira:** `SCRUM-___`
- **Thuộc Sprint:**
  - [ ] Sprint 1 – Setup, SRS v1.0 & Postman 98 API (`v0.1.0`)
  - [ ] Sprint 2 – CI, Postman 106/106 & FTR SRS v1.1 (`v0.2.0`)
  - [ ] Sprint 3 – Fix API theo SRS v1.1, Retest Postman + Data File .json, Screen Flow, SonarQube & CodeceptJS (`v0.3.0`)
  - [ ] Sprint 4 – Thiết kế & Thực thi Test Case Hộp đen & Bug Report (`v0.4.0`)
  - [ ] Sprint 5 – Kiểm thử Hộp trắng (JUnit 5 & JaCoCo) (`v0.5.0`)
  - [ ] Sprint 6 – Kiểm thử Frontend UI Manual & Bug Report (`v0.6.0`)
  - [ ] Sprint 7 – Kiểm thử tự động E2E (`v0.7.0`)
  - [ ] Sprint 8 – Confirmation / Regression & Non-functional (`v0.8.0`)
  - [ ] Sprint 9 – Báo cáo tổng kết & Release cuối kỳ (`v1.0.0`)
- **Loại PR:**
  - [ ] Task cá nhân → nhánh tuần (`sprint-N-...`)
  - [ ] Release nhánh tuần → `main`
- **Thuộc Flow:**
  - [ ] Flow 1 – Auth, Phân quyền & Bảo mật (Phúc An)
  - [ ] Flow 2 – Expert, Portfolio, Service & Review (Hoàng Danh)
  - [ ] Flow 3 – Job, Proposal & AI (Duy Thái)
  - [ ] Flow 4 – Project, Milestone, Delivery & File (Minh Tuấn)
  - [ ] Flow 5 – Payment, Withdrawal & Dispute (Cảnh Hậu)
  - [ ] Flow 6 – Admin, Analytics, Chat & Notification (Tấn Bão)
  - [ ] Dùng chung (tài liệu / hạ tầng / CI / báo cáo)

### Nội dung chính đã làm trong PR này:

-
-

---

## 2. Minh chứng (ảnh chụp / kết quả chạy / link báo cáo)

<!-- Ảnh Postman, Newman, Swagger, Actions xanh, hoặc đường dẫn file báo cáo -->

---

## 3. Checklist tự kiểm tra bắt buộc trước khi xin Review

- [ ] Tên nhánh và tiêu đề PR đã gắn đúng mã thẻ Jira (`SCRUM-xxx`) và có tiền tố `[Sprint N]`.
- [ ] PR nhắm đúng nhánh đích (task cá nhân → nhánh tuần; release → `main`).
- [ ] Đã kéo code mới nhất từ nhánh đích về và giải quyết hết xung đột.
- [ ] **Bảo mật:** Không chứa token/JWT thật, mật khẩu, khóa API trong file (kể cả Environment/Collection Postman).
- [ ] **Dung lượng Git:** Không commit `node_modules`, `target/`, `.env`, file upload, file nhị phân nặng.
- [ ] **Giữ nguyên SUT:** Không sửa `app/backend`, `app/frontend` (trừ khi nhóm đã thống nhất và có thẻ Jira riêng).
- [ ] File được đặt đúng thư mục và đúng quy ước tên (`testing/...`, `docs/...`).
- [ ] Commit message có dạng `SCRUM-xxx: mô tả ngắn`.
- [ ] *(Nếu có)* Đã cập nhật Jira: *Actual Output*, link PR, kéo thẻ sang `IN REVIEW`.
