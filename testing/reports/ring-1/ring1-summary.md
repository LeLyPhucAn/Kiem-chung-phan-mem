# Báo Cáo Tổng Kết Ring 1 (Tuần 1: 12/12 – 18/12/2026)

- **Dự án (SUT):** AITasker — AI Service Marketplace Platform (`30 REST Controllers = 98 REST APIs + 1 WebSocket`)
- **Học phần:** Kiểm chứng phần mềm (`122040`) — Trường ĐH Giao thông Vận tải TP.HCM
- **Nhánh tuần:** `ring-1-setup-srs-postman` → `main` (Version release mục tiêu: **`v0.1.0`**)
- **Mục tiêu Ring 1:**
  1. **GĐ1 (Hạ tầng & Môi trường):** 6/6 thành viên cài đặt & chạy thành công AITasker local (SQL Server + Backend `8080` + Frontend `5173` + Swagger) theo `docs/SETUP.md`.
  2. **GĐ2 (Tài liệu SRS v1.0):** Biên soạn và phát hành `docs/SRS.md` v1.0 kèm 16 sơ đồ UML 2.5 / ERD chuẩn kiểm thử (*Test Basis*).
  3. **GĐ3 (ELearning 1 — Postman 98 REST API):** Thiết lập Environment dùng chung `AITasker-Local`, xây dựng & chạy kiểm thử đủ 98 REST API chia 6 Main Flows (lưu Example Response) + tóm tắt 3 khái niệm Postman (`Workspace`, `Environment`, `Collection`).
  4. **GĐ4 (Hợp nhất & Tổng kết):** Hợp nhất 1 tệp Collection tổng `testing/postman/aitasker.postman_collection.json`, tổng kết 4 câu hỏi bắt buộc và merge `--no-ff` vào `main` (`v0.1.0`).

---

## 1. Bảng Tổng Kết 4 Câu Hỏi Bắt Buộc Theo Từng Thành Viên

> *(Ghi chú Leader: Do Mai Hoàng Danh không phản hồi trước thời điểm chốt Ring 1, Nhóm trưởng Lê Lý Phúc An đã trực tiếp hoàn thiện bù 12/12 API Flow 2 và commit lên nhánh tuần `ring-1-setup-srs-postman` để kịp đóng Ring 1 `v0.1.0` đúng tiến độ. Tỉ lệ hoàn thành từng thành viên bên dưới phản ánh trung thực phần đóng góp thực tế.)*

| STT | Thành viên (MSSV) | 1. Task Jira được giao | 2. Công việc cụ thể đã hoàn thành | 3. Minh chứng Commit / PR trên GitHub | 4. Tỉ lệ hoàn thành & Ghi chú tồn đọng |
| :-: | :--- | :--- | :--- | :--- | :---: |
| 1 | **Lê Lý Phúc An**<br>*(080206002048 — Leader)* | `SCRUM-5` (GĐ1), `SCRUM-15` (GĐ2), `SCRUM-18` (GĐ3 Flow 1), `SCRUM-24` (GĐ4) | • Tách nhánh tuần, viết `docs/SETUP.md`, chạy local chụp ảnh Swagger & FE.<br>• Soạn & phát hành `docs/SRS.md` v1.0 (809 dòng + 16 sơ đồ UML/ERD).<br>• Chuẩn hóa Environment `AITasker-Local` (31 biến) & test **9/9 API Flow 1** (17/17 request, 17 Example, 17 Test Script).<br>• Hoàn thiện bù **12/12 API Flow 2** (`Expert`, `Portfolio`, `ServicePackage`, `Review` — đủ Test Script & Example thật) thay Mai Hoàng Danh không phản hồi.<br>• Review/merge PR nhóm, chuẩn hóa `testing/postman/`, hợp nhất bộ **98/98 API**, thêm mẫu PR `.github/pull_request_template.md` & lập báo cáo tổng kết Ring 1. | • `074724c` (`SCRUM-5`)<br>• `c1f9bfc` (`SCRUM-15`)<br>• **PR #7** — `2668c7c` (`SCRUM-18`)<br>• Commit GĐ4 (`SCRUM-24`) & Release `v0.1.0` | **100%** *(gánh thêm Flow 2 để chốt trọn bộ 98/98 API)* |
| 2 | **Mai Hoàng Danh**<br>*(066206005311)* | `SCRUM-6` (GĐ1), `[SCRUM-19]` (GĐ3 Flow 2 — 12 API) | • **GĐ1:** Cài đặt môi trường local *(kiểm tra trạng thái cuối trên Jira)*.<br>• **GĐ3 Flow 2 (12 API — Expert, Portfolio, Service, Review):** **Không phản hồi, chưa tạo nhánh và chưa nộp PR** trước mốc chốt Ring 1. Leader đã trực tiếp hoàn thiện bù 12/12 API Flow 2 để đảm bảo sản phẩm chung của nhóm. | *(Không có commit / PR trên GitHub trong Ring 1)* | **0% (GĐ3)** *(cảnh báo kỷ luật nhóm; yêu cầu cam kết tham gia đầy đủ ở Ring 2)* |
| 3 | **Vũ Duy Thái**<br>*(077206002895)* | `SCRUM-7` (GĐ1), `SCRUM-20` (GĐ3 Flow 3 — 22 API) | • **GĐ1:** Chạy thành công AITasker local & nộp minh chứng.<br>• **GĐ3 Flow 3:** Thiết lập & chạy **22/22 API** (`Job`, `Proposal`, `AI`, `Recommendation`), lưu **23 Example Response** (gồm đúng `503` cho 2 API AI khi `AI_ENABLED=false`). | • **PR #6** (Merged) — `ccf6947` (`SCRUM-20`)<br>• File: `Flow3_Job_Proposal_AI_Recommendation.postman_collection.json` | **90%** *(Lưu ý: đã được Leader chỉnh tách lại Auth theo role khi gộp file tổng; chưa có `pm.test`, bổ sung ở Ring 3)* |
| 4 | **Nguyễn Ngọc Minh Tuấn**<br>*(062206001260)* | `SCRUM-9` (GĐ1), `SCRUM-21` (GĐ3 Flow 4 — 18 API) | • **GĐ1:** Chạy thành công AITasker local.<br>• **GĐ3 Flow 4:** Thiết lập & chạy **18/18 API** (`Project`, `Milestone`, `Delivery`, `File`), test upload `form-data`, lưu đủ **18/18 Example Response thật** (gồm 2 case `422` hợp lệ theo nghiệp vụ). Tuân thủ rất tốt quy tắc nhánh, tên file & biến `camelCase`. | • **PR #8** (Merged) — `235a7fa` (`SCRUM-21`)<br>• File: `aitasker-flow4.postman_collection.json` | **95%** *(Chưa có `pm.test`, bổ sung ở Ring 3)* |
| 5 | **Phan Cảnh Hậu**<br>*(068206008570)* | `SCRUM-11` (GĐ1), `SCRUM-22` (GĐ3 Flow 5 — 18 API) | • **GĐ1:** Chạy thành công AITasker local.<br>• **GĐ3 Flow 5:** Thiết lập **18/18 API** (`Payment`, `Withdrawal`, `AdminPayment`, `Dispute`), viết đủ **18/18 Test Script (`pm.test`)** + Pre-request script và cập nhật đủ **18/18 Example Response** (phát hiện thực tế **Bug P0 `HTTP 500`** ở `POST /api/payments/deposit` trên `main`). | • **PR #3** (`7c7685e`) & **PR #9** (`dd9f30f`, `6e57e3b`) (Merged)<br>• File đã chuẩn hóa tên: `aitasker-flow5.postman_collection.json` | **85%** *(Đã sửa lỗi tên file `.json.json`; lưu ý Ring 2 gắn mã `SCRUM-xx` vào commit & chạy lại 5 API Dispute khi có `disputeId`)* |
| 6 | **Nguyễn Tấn Bão**<br>*(045206006842)* | `SCRUM-12` (GĐ1), `[SCRUM-23]` (GĐ3 Flow 6 — 19 API & Lý thuyết Postman) | • **GĐ1:** Chạy thành công AITasker local & nộp minh chứng.<br>• **GĐ3 Flow 6:** Thiết lập & chạy **19/19 API** (`Admin`, `Analytics`, `Audit`, `Message`, `Notification`, `Email`) + test âm (43 Test Script, 43 Example Response gồm `200/403/404/422`).<br>• Biên soạn tài liệu lý thuyết 3 khái niệm Postman (`testing/postman/postman-concepts.md`). | • **PR #5** (Merged) — `3c2804d` (`R1-GDD3: ...`)<br>• Files: `aitasker-flow6.postman_collection.json`, `postman-concepts.md` | **95%** *(Xuất sắc về chất lượng test & lý thuyết; lưu ý Ring 2 gắn đúng mã `SCRUM-xx` ở commit message)* |

---

## 2. Tổng Hợp Sản Phẩm Bàn Giao Ring 1 (Deliverables)

1. **Hạ tầng & Cài đặt:** `docs/SETUP.md` (hướng dẫn chạy SQL Server + Backend JDK 21 + Frontend Vite trên Windows).
2. **Tài liệu Test Basis (SRS v1.0):** `docs/SRS.md` (5 Chương, Phụ lục 98 REST API + 1 WebSocket, Bảng Lịch sử phiên bản) + 16 sơ đồ UML 2.5 / ERD tại `docs/diagrams/`.
3. **Bộ kiểm thử Postman (ELearning 1):**
   - `testing/postman/aitasker.postman_collection.json` — Collection tổng hợp **98 REST API** chia 6 Main Flows (schema v2.1.0).
   - `testing/postman/aitasker.postman_environment.json` — Environment `AITasker-Local` chuẩn 31 biến `camelCase`.
   - `testing/postman/postman-concepts.md` — Tóm tắt 3 khái niệm `Workspace`, `Environment`, `Collection`.
4. **Kiểm tra an toàn mã nguồn SUT (`app/`):** Xác nhận **0 tệp trong `app/backend` và `app/frontend` bị chỉnh sửa** trong suốt Ring 1 (mã nguồn khớp tuyệt đối với `main`).

---

## 3. Ghi Nhận Kỹ Thuật & Bài Học Rút Kinh Nghiệm Cho Ring 2

- **Phát hiện thực tế trên SUT (giữ nguyên để lập Bug Report theo quy trình môn học):**
  - `POST /api/payments/deposit` trả `HTTP 500` trên bản `main` (lỗi `remaining_amount NOT NULL`), kéo theo chưa tạo được `paymentId` & số dư rút tiền cho Expert.
  - 2 API AI (`/api/ai/job-assistant`, `/api/ai/service-generator`) trả `HTTP 503` khi `AI_ENABLED=false` (đúng thiết kế).
  - `/api/auth/forgot-password` & `/api/email/test` tự động fallback sang `MOCK EMAIL` in ra console khi chưa cấu hình SMTP.
- **Kỷ luật Git & Jira áp dụng bắt buộc từ Ring 2:**
  1. Luôn tách nhánh mới từ nhánh tuần bằng `git fetch --prune origin` và `git checkout --no-track -B ring-2/<ten>-<task> origin/ring-2-static-blackbox`.
  2. Mọi commit bắt buộc gắn mã `SCRUM-<so>:` (hạn chế dùng *Add files via upload* trên web).
  3. Đặt tên file chuẩn, không lặp đuôi, không đẩy file Environment trùng lặp; mở PR **trước 22:00 tối Thứ Năm**.

---

## 4. Quyết Định Kết Thúc Ring 1 & Chuyển Giao Sang Ring 2

- **Kết luận Merge vào `main` (`v0.1.0`):** `[x]` **Đồng ý Merge** toàn bộ nhánh `ring-1-setup-srs-postman` vào `main` (đủ **98/98 REST API** đã kiểm thử, `docs/SRS.md` v1.0 + 16 sơ đồ, `docs/SETUP.md`, 0 thay đổi trong `app/`).
- **Tồn đọng chuyển sang Ring 2 (`22/12 – 25/12/2026`):**
  - Cập nhật lại Example cho **5 API Dispute (Flow 5 — Phan Cảnh Hậu)** với `disputeId` thật.
  - Thiết lập **GitHub Actions CI** (`.github/workflows/ci.yml`) — chuyển sang `[R2-GĐ1]` kết hợp với **Phân tích tĩnh (Chương 3)**.
  - Bổ sung Test Script `pm.test` cho Flow 3 & Flow 4 khi chạy tự động **Newman** ở Ring 3.
- **Trạng thái nộp ELearning 1:** Đã hoàn thiện đủ 3 tệp nộp (Collection tổng 98/98 API, Environment `AITasker-Local`, tài liệu lý thuyết 3 khái niệm Postman).
