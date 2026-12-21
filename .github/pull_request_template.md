## 1. Liên kết Jira & Tóm tắt thay đổi

- **Mã Ticket Jira:** `SCRUM-___`
- **Thuộc Ring:**
  - [ ] Ring 1 – Setup, SRS v1.0 & Postman 98 API (`v0.1.0`)
  - [ ] Ring 2 – Kiểm thử tĩnh, CI & Test Case hộp đen (`v0.2.0`)
  - [ ] Ring 3 – API Testing, Newman & Bug Report (`v0.3.0`)
  - [ ] Ring 4 – Kiểm thử hộp trắng, JUnit & JaCoCo (`v0.4.0`)
  - [ ] Ring 5 – Kiểm thử Frontend & E2E (`v0.5.0`)
  - [ ] Ring 6 – Regression, Non-functional & Báo cáo cuối (`v1.0.0`)
- **Loại PR:**
  - [ ] Task cá nhân → nhánh tuần (`ring-N-...`)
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

- [ ] Tên nhánh và tiêu đề PR đã gắn đúng mã thẻ Jira (`SCRUM-xxx`) và có tiền tố `[Ring N]`.
- [ ] PR nhắm đúng nhánh đích (task cá nhân → nhánh tuần; release → `main`).
- [ ] Đã kéo code mới nhất từ nhánh đích về và giải quyết hết xung đột.
- [ ] **Bảo mật:** Không chứa token/JWT thật, mật khẩu, khóa API trong file (kể cả Environment/Collection Postman).
- [ ] **Dung lượng Git:** Không commit `node_modules`, `target/`, `.env`, file upload, file nhị phân nặng.
- [ ] **Giữ nguyên SUT:** Không sửa `app/backend`, `app/frontend` (trừ khi nhóm đã thống nhất và có thẻ Jira riêng).
- [ ] File được đặt đúng thư mục và đúng quy ước tên (`testing/...`, `docs/...`).
- [ ] Commit message có dạng `SCRUM-xxx: mô tả ngắn`.
- [ ] *(Nếu có)* Đã cập nhật Jira: *Actual Output*, link PR, kéo thẻ sang `IN REVIEW`.
