# Báo Cáo Tổng Kết Ring 2 (23/12 – 25/12/2026)

- **Nhánh tích hợp:** `ring-2-static-testing` → merge vào `main` (tag `v0.2.0`)
- **Kiểm tra đóng băng SUT:** `git diff --stat main..ring-2-static-testing -- app/` → `Rỗng (0 file thay đổi trong app/)`
- **GitHub Actions CI:** `PASS` 100% trên toàn bộ PR Ring 2 (#11–#18, #20–#22) (`backend` JDK 21 + `frontend` Node 22)

## 1. Bảng tổng kết công việc theo thành viên

| Thành viên | Mã thẻ Jira (`SCRUM-xx`) | Công việc cụ thể đã hoàn thành | Minh chứng GitHub (PR / Commit) | Tỷ lệ hoàn thành (%) | Tồn đọng (nếu có) |
| :--- | :--- | :--- | :--- | :-: | :--- |
| Lê Lý Phúc An | `SCRUM-25`, `SCRUM-48`, `SCRUM-43` | Thiết lập GitHub Actions CI & 11 file dàn khung Ring 2 (`SCRUM-25`); viết phiếu FTR Ch.1–2 & Flow 1 (`review-an.md`, 6 phát hiện), điều phối FTR 6 bước, tổng hợp `srs-ftr-review-log.md` (6/6 phiếu, 52 phát hiện), phát hành `docs/SRS.md` v1.1 & `known-issues.md` (`KI-01`..`KI-31`) (`SCRUM-48`); sửa JSON Flow 6, hợp nhất `aitasker.postman_collection.json` (`106/106 pm.test`, `106/106 Example`), hoàn thiện báo cáo tổng kết & chốt phát hành `v0.2.0` (`SCRUM-43`). | PR #11 (merged), PR chốt nhánh `ring-2/an-ci-setup` → `ring-2-static-testing`, PR `ring-2-static-testing` → `main` (tag `v0.2.0`) | `100%` | Không |
| Mai Hoàng Danh | `SCRUM-40`, `SCRUM-41` | Chạy kiểm chứng local `12/12 PASS` bộ Postman Flow 2 kèm 2 ảnh minh chứng Runner (`flow2-local-verify.md`, `flow2-runner-01/02.webp`); hoàn thành phiếu FTR Flow 2 (`review-danh.md`, 9 phát hiện: 8 Major, 1 Minor). | PR #21, PR #22 | `100%` | Không |
| Vũ Duy Thái | `SCRUM-28`, `SCRUM-49` | Đổi tên & chuẩn hóa `aitasker-flow3.postman_collection.json` (`22/22 pm.test`, `22/22 Example`, `0` `"string"`/`/:id`); hoàn thành phiếu FTR Flow 3 (`review-thai.md`, 12 phát hiện: 7 Major, 5 Minor). | PR #17 (merged), PR #18 (merged) | `100%` | Không |
| Nguyễn Ngọc Minh Tuấn | `SCRUM-37`, `SCRUM-52` | Bổ sung `18/18 pm.test` & giữ đủ `18/18 Example` cho `aitasker-flow4.postman_collection.json`; hoàn thành phiếu FTR Flow 4 (`review-tuan.md`, 5 phát hiện: 4 Major, 1 Minor). | PR #14 (merged), PR #12 (merged) | `100%` | Không |
| Phan Cảnh Hậu | `SCRUM-34`, `SCRUM-51` | Cập nhật Example mới cho 5 API Dispute (`F5-12`, `F5-14..17`), giữ `18/18 pm.test` & `18/18 Example` cho `aitasker-flow5.postman_collection.json`; hoàn thành phiếu FTR Flow 5 (`review-hau.md`, 5 phát hiện Major). | PR #15 (merged), PR #16 (merged) | `100%` | Không |
| Nguyễn Tấn Bão | `SCRUM-47`, `SCRUM-50` | Đồng bộ `aitasker-flow6.postman_collection.json` gọn đúng `19/19 pm.test` & `19/19 Example` theo `AITasker-Local` (`SCRUM-47`, đã sửa lỗi dấu phẩy JSON); hoàn thành phiếu FTR Flow 6 & Chương 4–5 (`review-bao.md`, 15 phát hiện: 11 Major, 4 Minor). | PR #13 (merged), PR #20 (merged) | `100%` | Không |

## 2. Kết quả tổng hợp sản phẩm Ring 2 (Đủ 13/13 thẻ — 6/6 thành viên 100%)
- **GitHub Actions CI (`SCRUM-25`):** `.github/workflows/ci.yml` chạy tự động 2 job `backend` (JDK 21 Maven package) và `frontend` (Node 22 `npm ci` → `lint` → `build`), PASS 100% trên toàn bộ PR Ring 2.
- **Bộ Postman hợp nhất (`SCRUM-43`):** `testing/postman/aitasker.postman_collection.json` hợp nhất đủ 6 Flow (`17 + 12 + 22 + 18 + 18 + 19 = 106` request), đạt **`106/106 pm.test`** và **`106/106 Example Response`**, `0` lỗi cú pháp JSON, `0` đường dẫn `/:param`.
- **Kiểm tra chạy local Flow 2 (`SCRUM-40`):** `testing/reports/ring-2/flow2-local-verify.md` xác nhận `12/12 API PASS` trên máy cá nhân kèm 2 ảnh minh chứng Postman Runner.
- **FTR tài liệu SRS (`SCRUM-48`):** Hoàn thành đủ 6 bước FTR với **6/6 phiếu rà soát độc lập**, ghi nhận tổng **52 phát hiện** (40 Major, 12 Minor — `Accept: 22`, `Accept + Defer: 14`, `Defer: 16`, `Reject: 0`) tại `testing/reports/ring-2/srs-ftr-review-log.md`; phát hành **`docs/SRS.md` v1.1** (kèm `Revision History`) và danh sách **`KI-01`..`KI-31`** tại `testing/bug-reports/known-issues.md`.
- **Đóng băng SUT (`app/`):** `0` file thay đổi trong `app/backend` và `app/frontend`.
