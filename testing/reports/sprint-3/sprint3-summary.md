# Báo Cáo Tổng Kết Cộng Dồn — Sprint 3 (`28/12/2026 – 01/01/2027`)

- **Hệ thống (SUT):** AITasker — 30 REST Controllers (98 REST API) + 1 WebSocket (`/app/chat.send`)
- **Nhánh tích hợp:** `sprint-3-fix-api-postman-tools` → merge vào `main` (tag **`v0.3.0`**)
- **Tài liệu liên quan:** `docs/SRS.md` v1.1 · `testing/bug-reports/known-issues.md` · `testing/test-plan/screen-flow.md` · `testing/reports/sprint-3/sonarqube-report.md`
- **Ghi chú phạm vi:** Sprint 3 cho phép sửa đúng các lỗi đã ghi nhận trong `known-issues.md` (phân vùng tách biệt package/file Java, không đổi kiến trúc luồng chính, chưa thêm tính năng mới, chưa sửa `KI-15` SQL Server `VARCHAR → NVARCHAR`).

---

## 1. Tiến độ cộng dồn các Sprint (Sprint 1 + Sprint 2 + Sprint 3)

| Sprint | Thời gian | Nhánh tuần | Tag | Trọng tâm chính | Kết quả đạt được | Tồn đọng chuyển tiếp |
| :-: | :-: | :--- | :-: | :--- | :--- | :--- |
| **Sprint 1** | 12/12 – 18/12 *(chốt 21/12)* | `ring-1-setup-srs-postman` *(lịch sử)* | `v0.1.0` (`f31cbbb`) | Setup local, SRS v1.0, Postman 98 API | `docs/SETUP.md`, `docs/SRS.md` v1.0 + 16 sơ đồ, `aitasker.postman_collection.json` (98 API), `AITasker-Local` (31 biến), `postman-concepts.md`; `0` thay đổi `app/`. | Thiếu `pm.test` Flow 3–4; 5 API Dispute; chưa có CI; phát hiện `KI-01` (`deposit 500`). |
| **Sprint 2** | 23/12 – 25/12 | `ring-2-static-testing` *(lịch sử)* | `v0.2.0` (`cbbf635`) | CI, Postman `106/106 pm.test`, FTR SRS v1.1 | `13/13` thẻ Jira (`6/6` thành viên `100%`), CI xanh JDK 21 + Node 22, Postman `106/106 pm.test` & Example, Flow 2 local `12/12 PASS`, FTR `6/6` phiếu (`52` phát hiện), `docs/SRS.md` v1.1, `KI-01`..`KI-31`; `0` thay đổi `app/`. | `31` lỗi API (`KI-01`..`KI-31`) chưa fix; chưa có Data File `.json`, Screen Flow, SonarQube, CodeceptJS. |
| **Sprint 3** | 28/12 – 01/01/2027 | `sprint-3-fix-api-postman-tools` | `v0.3.0` | Fix API theo SRS v1.1, Retest Postman + Data File `.json`, Screen Flow, SonarQube & CodeceptJS | `[Điền tóm tắt sau khi merge đủ 6 PR]` | `[Điền các mục chuyển sang Sprint 4]` |

---

## 2. Bảng tổng kết công việc Sprint 3 theo thành viên

| Thành viên | Mã Jira (`SCRUM-xx`) | Nhánh cá nhân | Đầu việc đã hoàn thành (GĐ1 + GĐ2) | Minh chứng GitHub (Commit GĐ1 / PR) | Tỷ lệ hoàn thành | Tồn đọng |
| :--- | :-: | :--- | :--- | :--- | :-: | :--- |
| Lê Lý Phúc An *(Leader)* | `SCRUM-__`, `SCRUM-__` | `sprint-3/an-tools-ci-and-flow1` | Dàn khung, SonarQube, CodeceptJS, CI, Screen Flow, Fix & Retest Flow 1, Hợp nhất & Báo cáo cộng dồn | | `___%` | |
| Mai Hoàng Danh | `SCRUM-__`, `SCRUM-__` | `sprint-3/danh-flow2-fix-postman` | Fix `KI-29, 30, 31` & Retest Flow 2 + `flow2-data.json` | | `___%` | |
| Vũ Duy Thái | `SCRUM-__`, `SCRUM-__` | `sprint-3/thai-flow3-fix-postman` | Fix `KI-08, 09, 10, 11, 13` & Retest Flow 3 + `flow3-data.json` | | `___%` | |
| Nguyễn Ngọc Minh Tuấn | `SCRUM-__`, `SCRUM-__` | `sprint-3/tuan-flow4-fix-postman` | Fix `KI-16, 17, 18` + hỗ trợ `KI-28, 12, 14` & Retest Flow 4 + `flow4-data.json` | | `___%` | |
| Phan Cảnh Hậu | `SCRUM-__`, `SCRUM-__` | `sprint-3/hau-flow5-fix-postman` | Fix `KI-01, 19, 20, 21` & Retest Flow 5 + `flow5-data.json` | | `___%` | |
| Nguyễn Tấn Bão | `SCRUM-__`, `SCRUM-__` | `sprint-3/bao-flow6-fix-postman` | Fix `KI-03 (WS), 22, 23, 24, 25, 27` (rà `KI-26`) & Retest Flow 6 + `flow6-data.json` | | `___%` | |

---

## 3. Tổng hợp kết quả kiểm thử API trước và sau khi fix (Sprint 2 → Sprint 3)

| Flow | Phụ trách | Trước fix (Sprint 2: PASS / AI 503 / FAIL-Blocked) | Sau fix (Sprint 3: Positive PASS) | Negative Test bổ sung | Data File `.json` | Báo cáo chi tiết |
| :-: | :--- | :-: | :-: | :-: | :--- | :--- |
| **Flow 1** | Phúc An | `17 req` (`0 FAIL`) | `___ / ___` | `___` | `flow1-data.json` | `flow1-retest-report.md` |
| **Flow 2** | Hoàng Danh | `12 / 12 PASS` *(local)* | `___ / ___` | `___` | `flow2-data.json` | `flow2-retest-report.md` |
| **Flow 3** | Duy Thái | `20 PASS / 2 AI 503` | `___ / ___` | `___` | `flow3-data.json` | `flow3-retest-report.md` |
| **Flow 4** | Minh Tuấn | `18` *(2 case nới `[2xx,422]`)* | `___ / ___` | `___` | `flow4-data.json` | `flow4-retest-report.md` |
| **Flow 5** | Cảnh Hậu | `10 PASS / 8 FAIL-Blocked` | `___ / ___` | `___` | `flow5-data.json` | `flow5-retest-report.md` |
| **Flow 6** | Tấn Bão | `19 / 19 PASS` *(REST)* | `___ / ___` | `___` | `flow6-data.json` | `flow6-retest-report.md` |
| **Tổng** | **6 thành viên** | `96 PASS · 2 AI 503 · 8 FAIL-Blocked` | **`___ / ___`** | **`___`** | **6 file** | `aitasker.postman_collection.json` |

---

## 4. Trạng thái xử lý `Known Issues` (`KI-01`..`KI-31`)

- **Đã sửa & xác minh PASS trong Sprint 3:** `[___ / 31]` (`[liệt kê mã KI]`)
- **Rà soát / giữ nguyên chuyển Sprint sau:** `KI-02` *(JUnit test context)*, `KI-15` *(SQL Server `NVARCHAR`)*, `KI-26` *(nếu chưa sửa)*, `[bổ sung nếu còn]`

---

## 5. Kết quả công cụ tự động & CI

- **SonarQube (`testing/reports/sprint-3/sonarqube-report.md`):** Quality Gate `[PASS/FAIL]` · Bugs `___` · Vulnerabilities `___` · Security Hotspots `___` · Code Smells `___`
- **CodeceptJS (`testing/e2e-codecept/`):** Smoke test `/` và `/login` → `[PASS/FAIL]`
- **GitHub Actions CI (`.github/workflows/ci.yml`):** Backend JDK 21 `[PASS/FAIL]` · Frontend Node 22 `[PASS/FAIL]` · SonarQube / CodeceptJS job `[PASS/FAIL]`
- **Screen Flow:** `testing/test-plan/screen-flow.md` → `[Đã hoàn thiện / Đã review]`

---

## 6. Kiểm tra Git, Version tài liệu & Quyết định Merge

| Hạng mục kiểm tra | Trạng thái | Ghi chú |
| :--- | :-: | :--- |
| Nhánh tuần `sprint-3-fix-api-postman-tools` đủ 6 PR review chéo | `[ ]` | `An ↔ Bão · Danh ↔ Thái · Tuấn ↔ Hậu` |
| Kiểm tra phạm vi sửa code `git diff --stat main..sprint-3-fix-api-postman-tools -- app/` | `[ ]` | Chỉ sửa đúng các file Java đã phân vùng |
| Phiên bản tài liệu `docs/SRS.md` | `v1.1` *(cập nhật nếu phát sinh thay đổi)* | |
| Danh sách lỗi `testing/bug-reports/known-issues.md` | `[ ] Đã cập nhật` | |
| Tag phát hành trên `main` | `v0.3.0` | |

---

## 7. Kế hoạch dự kiến cho Sprint 4

- `[Điền sau buổi họp tổng kết Sprint 3 và hướng dẫn tiếp theo của giảng viên]`
- Định hướng dự kiến: mở rộng **Black-box Test Case** theo **Screen Flow**, **CodeceptJS E2E** cho các luồng chính, xử lý các cảnh báo **SonarQube** quan trọng và rà soát **JUnit (`KI-02`)**.
