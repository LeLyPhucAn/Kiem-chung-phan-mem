# Báo Cáo Tổng Hợp Tiến Độ Cộng Dồn (Sprint 1 → Sprint 3)

- **Hệ thống kiểm thử (SUT):** AITasker — AI Service Marketplace Platform (`30` REST Controllers = `98` REST API + `1` WebSocket `/app/chat.send`, `26` JPA Entities)
- **Tài liệu gốc:** [docs/SRS.md](../../docs/SRS.md) v1.1 · [testing/bug-reports/known-issues.md](../bug-reports/known-issues.md)
- **Báo cáo chi tiết từng Sprint:**
  - Sprint 1 (`v0.1.0`): [ring-1/ring1-summary.md](ring-1/ring1-summary.md)
  - Sprint 2 (`v0.2.0`): [ring-2/ring2-summary.md](ring-2/ring2-summary.md)
  - Sprint 3 (`v0.3.0` — tạm tổng hợp `5/6` Flow): [sprint-3/sprint3-summary.md](sprint-3/sprint3-summary.md)

> File này tổng hợp bức tranh tiến độ chung qua 3 Sprint để nhóm và giảng viên theo dõi xuyên suốt. Chi tiết từng API, lỗi đã sửa, ảnh minh chứng và phần tóm tắt nắm việc cho buổi vấn đáp nằm ở các báo cáo riêng từng Sprint bên trên.

---

## 1. Tổng kết Sprint 1 (`12/12 – 18/12/2026`, chốt `21/12/2026`)

- **Nhánh tuần:** `ring-1-setup-srs-postman` → merge `main` (PR `#10`, `f31cbbb`, tag **`v0.1.0`**)
- **Mục tiêu & sản phẩm đạt được:**
  - Hoàn thiện hướng dẫn cài đặt local `docs/SETUP.md` (SQL Server + Backend JDK 21 + Frontend Vite + Swagger).
  - Phát hành tài liệu đặc tả [docs/SRS.md](../../docs/SRS.md) v1.0 (`809` dòng + `16` sơ đồ UML 2.5 / ERD tại `docs/diagrams/`).
  - Xây dựng bộ Postman hợp nhất [aitasker.postman_collection.json](../postman/aitasker.postman_collection.json) phủ đủ **`98` REST API** chia 6 Main Flows, Environment [aitasker.postman_environment.json](../postman/aitasker.postman_environment.json) (`AITasker-Local`, `31` biến) và tài liệu [postman-concepts.md](../postman/postman-concepts.md).
  - Đóng băng SUT: **`0`** file thay đổi trong `app/`.
- **Ghi nhận đóng góp & tồn đọng:**
  - **Mai Hoàng Danh** không phản hồi trước thời điểm chốt GĐ3 (`0%` GĐ3 Flow 2); Leader **Lê Lý Phúc An** hoàn thiện bù `12/12` API Flow 2 để chốt đủ `98/98` API.
  - Phát hiện lỗi đầu tiên **`KI-01`**: `POST /api/payments/deposit` trả HTTP `500` (thiếu gán `remainingAmount`).
  - Chuyển sang Sprint 2: bổ sung `pm.test` cho Flow 3–4, chạy lại `5` API Dispute (Flow 5) khi có `disputeId` và thiết lập GitHub Actions CI.
- **Báo cáo chi tiết:** [ring-1/ring1-summary.md](ring-1/ring1-summary.md).

---

## 2. Tổng kết Sprint 2 (`23/12 – 25/12/2026`)

- **Nhánh tuần:** `ring-2-static-testing` → merge `main` (PR `#24`, `cbbf635`, tag **`v0.2.0`**)
- **Mục tiêu & sản phẩm đạt được:**
  - Hoàn thành **`13/13` thẻ Jira** (`6/6` thành viên đạt **`100%`**).
  - Thiết lập GitHub Actions CI (`.github/workflows/ci.yml`) chạy `2` job xanh (`backend` JDK 21 + `frontend` Node 22).
  - Nâng cấp bộ Postman hợp nhất lên **`106` request** đạt **`106/106 pm.test`** và **`106/106 Example Response`**, `0` lỗi cú pháp JSON, `0` đường dẫn `/:param`.
  - Xác nhận chạy local Flow 2 đạt **`12/12 PASS`** (`testing/reports/ring-2/flow2-local-verify.md`).
  - Hoàn thành FTR tài liệu SRS đủ **`6/6` phiếu rà soát**, ghi nhận **`52` phát hiện** (`40` Major, `12` Minor — `Accept: 22`, `Accept + Defer: 14`, `Defer: 16`, `Reject: 0`), phát hành **`docs/SRS.md` v1.1** và danh sách **`KI-01`..`KI-31`** tại [known-issues.md](../bug-reports/known-issues.md).
  - Đóng băng SUT: **`0`** file thay đổi trong `app/`.
- **Tồn đọng chuyển sang Sprint 3:**
  - `31` lỗi / điểm nghi lỗi (`KI-01`..`KI-31`) chưa sửa trong mã nguồn.
  - Chưa có Data File `.json`, sơ đồ Screen Flow, SonarQube và khung E2E CodeceptJS.
- **Báo cáo chi tiết:** [ring-2/ring2-summary.md](ring-2/ring2-summary.md).

---

## 3. Tổng kết Sprint 3 (`28/12/2026 – 01/01/2027` — tạm tổng hợp `5/6` Flow)

- **Nhánh tuần:** `sprint-3-fix-api-postman-tools` *(chờ PR Flow 2 của Hoàng Danh sáng `02/01/2027` trước khi merge vào `main` và gắn tag **`v0.3.0`**)*
- **Mục tiêu & sản phẩm đã hoàn thành tính tới `01/01/2027`:**
  - **Mở khóa sửa lỗi API theo phân vùng file Java:** Đã merge **`5/6` PR** (`#25` Hậu, `#26` Tuấn, `#27` Thái, `#28` An, `#29` Bão) cùng commit rà soát sau merge `8e7e9ef` trên nhánh tuần (`37` file trong `app/` thay đổi so với `main`, đúng phạm vi phân vùng + `Payment.java` đã duyệt).
  - **Trạng thái `37` Known Issues (`KI-01`..`KI-37`):**
    - **`28 / 37`** lỗi đã sửa và xác minh PASS trong 5 PR đã merge.
    - **`2 / 37`** lỗi (`KI-27`, `KI-32`) đã bổ sung sửa tại `8e7e9ef`, chờ chạy retest runtime.
    - **`3 / 37`** lỗi Flow 2 (`KI-29`, `KI-30`, `KI-31`) đã sửa GĐ1 trên nhánh cá nhân Danh (`3bb8016`), chờ mở PR & retest.
    - **`4 / 37`** lỗi (`KI-02`, `KI-15`, `KI-26`, `KI-37`) ghi nhận chuyển Sprint 4–5.
  - **Postman hợp nhất tạm ([aitasker.postman_collection.json](../postman/aitasker.postman_collection.json)):** `153` request chia `6` Flow (`Flow 1, 3, 4, 5, 6` đã nâng cấp Sprint 3 kèm Negative/Security & Data File `.json`; `Flow 2` giữ tạm bản `v0.2.0` `12` request chờ sáng `02/01`). Đã đổi `type` của `clientToken`/`expertToken`/`adminToken` trong `aitasker.postman_environment.json` từ `"secret"` sang `"default"` (giá trị vẫn để `""`) để tránh lỗi Auto-Vault `401` trên Postman Desktop.
  - **Công cụ tự động, CI & tài liệu:**
    - **SonarQube** ([sonarqube-report.md](sprint-3/sonarqube-report.md)): Quality Gate `Passed`, `1` Bug lúc quét `30/12` (`ValidationUtils.java` L21 — đã sửa tại `8e7e9ef`), `0` Vulnerabilities, `0` Security Hotspots, `359` Code Smells, `4d 4h` Debt, `1.8%` Duplications (`12k` lines), `0.0%` Coverage (`3.3k` lines).
    - **CodeceptJS** (`testing/e2e-codecept/`): Smoke test `/` và `/login` → `2 passed // 4s`.
    - **GitHub Actions CI** (`.github/workflows/ci.yml`): `4/4` job xanh (`backend`, `frontend`, `codecept-check`, `sonarqube`) trên PR `#28`.
    - **Screen Flow** ([screen-flow.md](../test-plan/screen-flow.md)): Hoàn thiện `27` route / `23` page component (Public / Client / Expert / Admin) kèm `client-server-testing-guide.md`.
- **Tồn đọng bắt buộc trước khi phát hành `v0.3.0`:**
  - Chờ **Mai Hoàng Danh** hoàn tất GĐ2 (`flow2-data.json`, `aitasker-flow2`, `flow2-retest-report.md`, ảnh minh chứng), mở và merge PR Flow 2 (đồng bộ Backend `ReviewType.EXPERT_TO_CLIENT` ở `3bb8016` với Frontend `KI-34` đã merge).
  - Sau khi merge PR Flow 2: chạy xác nhận nhanh `KI-27` (`F6-TC01`/`F6-TC21`), `KI-32` và Flow 2; cập nhật lại Flow 2 vào file Postman tổng & báo cáo rồi mới merge `main` gắn tag `v0.3.0`.
- **Báo cáo chi tiết:** [sprint-3/sprint3-summary.md](sprint-3/sprint3-summary.md).

---

## 4. Tổng hợp phân công & tiến độ cộng dồn theo 6 thành viên (Sprint 1 → Sprint 3)

| Thành viên | Flow phụ trách | Sprint 1 (`v0.1.0`) | Sprint 2 (`v0.2.0`) | Sprint 3 *(tạm tính `01/01`)* |
| :--- | :--- | :-: | :-: | :-: |
| **Lê Lý Phúc An** *(Leader)* | Hạ tầng, CI, Tools, Flow 1 (Auth, Token, User, Security) | `100%` *(gánh bù Flow 2)* | `100%` | **`100%`** *(PR `#28` + `8e7e9ef`)* |
| **Mai Hoàng Danh** | Flow 2 (Expert, Portfolio, Service, Review) | `0%` *(GĐ3)* | `100%` | **`50%`** *(xong GĐ1 `3bb8016`, chờ GĐ2 sáng `02/01`)* |
| **Vũ Duy Thái** | Flow 3 (Job, Proposal, AI, Recommendation) | `90%` | `100%` | **`100%`** *(PR `#27`)* |
| **Nguyễn Ngọc Minh Tuấn** | Flow 4 (Project, Milestone, Delivery, File) + hỗ trợ AI/Rec | `95%` | `100%` | **`100%`** *(PR `#26`)* |
| **Phan Cảnh Hậu** | Flow 5 (Payment, Withdrawal, Dispute) | `85%` | `100%` | **`100%`** *(PR `#25`)* |
| **Nguyễn Tấn Bão** | Flow 6 (Admin, Analytics, Audit, Message, Notification, WebSocket) | `95%` | `100%` | **`100%`** *(PR `#29`, Leader bổ sung `KI-27` ở `8e7e9ef`)* |
