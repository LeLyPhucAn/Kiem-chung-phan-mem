# Hướng Dẫn Nhanh Sprint 3 (28/12/2026 – 01/01/2027)

Tài liệu 1 trang giúp 6 thành viên bắt tay làm ngay **Sprint 3** đúng tên file, đúng nhánh, đúng mã Jira và bàn giao đầy đủ để ghép báo cáo tổng **`sprint3-summary.md`**.

- **Nhánh tích hợp tuần:** `sprint-3-fix-api-postman-tools`
- **Quy ước vận hành:** `1 thành viên = 1 nhánh cá nhân = 2 thẻ Jira (GĐ1 + GĐ2) = 1 PR duy nhất`
- **Hạn chót:** **GĐ1: hết Thứ Tư `30/12`** *(chỉ Commit & Push, CHƯA mở PR)* · **GĐ2: hết Thứ Năm `31/12`** *(mở 01 PR duy nhất)* · **Review chéo & Họp tổng kết:** `01/01/2027` *(hoặc sáng `02/01/2027`)*

---

## 1. Bảng Tra Cứu Nhanh Theo Thành Viên

| Thành viên | Mã Jira (`GĐ1` / `GĐ2`) | Nhánh cá nhân | Báo cáo cần điền | Data File `.json` | Review chéo PR |
| :--- | :-: | :--- | :--- | :--- | :--- |
| **Lê Lý Phúc An** *(Leader)* | `SCRUM-53` / `SCRUM-54` | `sprint-3/an-tools-ci-and-flow1` | `flow1-retest-report.md` *(+ tổng hợp)* | `flow1-data.json` | Tấn Bão |
| **Mai Hoàng Danh** | `SCRUM-55` / `SCRUM-56` | `sprint-3/danh-flow2-fix-postman` | `flow2-retest-report.md` | `flow2-data.json` | Duy Thái |
| **Vũ Duy Thái** | `SCRUM-57` / `SCRUM-58` | `sprint-3/thai-flow3-fix-postman` | `flow3-retest-report.md` | `flow3-data.json` | Hoàng Danh |
| **Nguyễn Ngọc Minh Tuấn** | `SCRUM-59` / `SCRUM-60` | `sprint-3/tuan-flow4-fix-postman` | `flow4-retest-report.md` | `flow4-data.json` | Cảnh Hậu |
| **Phan Cảnh Hậu** | `SCRUM-61` / `SCRUM-62` | `sprint-3/hau-flow5-fix-postman` | `flow5-retest-report.md` | `flow5-data.json` | Minh Tuấn |
| **Nguyễn Tấn Bão** | `SCRUM-63` / `SCRUM-64` | `sprint-3/bao-flow6-fix-postman` | `flow6-retest-report.md` | `flow6-data.json` | Phúc An |

> **Phạm vi tách bạch:** 5 thành viên (`Danh`, `Thái`, `Tuấn`, `Hậu`, `Bão`) **chỉ sửa đúng các file Java được giao (GĐ1)** và **kiểm thử lại API Flow mình + điền báo cáo có sẵn (GĐ2)**. Không sửa file ngoài phạm vi và không thêm tính năng mới chưa có trong SRS v1.1.

---

## 2. Lệnh Git Dùng Xuyên Suốt Tuần

**Bước 1 — Tách 01 nhánh cá nhân từ nhánh tuần (chỉ làm 1 lần đầu tuần):**
```powershell
git fetch --prune origin
git checkout --no-track -B sprint-3/<ten>-<cong-viec> origin/sprint-3-fix-api-postman-tools
```

**Bước 2 — Nộp GĐ1 (hết `30/12`, CHỈ Commit & Push, CHƯA mở PR):**
```powershell
cd app/backend
.\mvnw.cmd -B -ntp -DskipTests package
cd ../..

git status
git add .
git commit -m "SCRUM-<ma_gd1>: fix api bugs flow <so>"
git push -u origin sprint-3/<ten>-<cong-viec>
```
→ Dán **link Commit** vào thẻ Jira GĐ1 và kéo sang **`IN REVIEW`**.

**Bước 3 — Nộp GĐ2 (hết `31/12`, tiếp tục trên cùng nhánh rồi mở 01 PR duy nhất):**
```powershell
git status
git add .
git commit -m "SCRUM-<ma_gd2>: retest flow <so> with data json and report"
git push
```
→ Mở **01 Pull Request duy nhất** vào nhánh **`sprint-3-fix-api-postman-tools`** với tiêu đề:
`[Sprint 3] SCRUM-<ma_gd1> & SCRUM-<ma_gd2>: Fix API & Retest Flow <so>`

---

## 3. Mở Nút Thắt `KI-01` Sớm (Để Tuấn & Danh Không Bị Kẹt)

- **Phan Cảnh Hậu (`SCRUM-61`):** Ưu tiên sửa `KI-01` (`PaymentServiceImpl.deposit` gán `remainingAmount = amount`) thành **commit riêng đầu tiên trong ngày `28/12`**, push lên nhánh cá nhân và gửi mã commit (`<hash>`) cho nhóm.
- **Minh Tuấn (`release-payment`) & Hoàng Danh (`POST /api/reviews`):** Chạy lệnh lấy đúng 1 commit sửa `KI-01` vào nhánh mình khi cần retest chuỗi Escrow → Project `COMPLETED`:
```powershell
git fetch origin
git cherry-pick <commit_hash_KI_01>
```

---

## 4. Tự Kiểm Tra 6 Mục Trước Khi Mở PR (Bắt Buộc)

1. Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` trong `app/backend` không báo lỗi).
2. Chỉ sửa đúng danh sách file Java được phân công (kiểm tra nhanh bằng `git diff --name-only origin/sprint-3-fix-api-postman-tools`).
3. Điền đầy đủ **5 mục** trong `testing/reports/sprint-3/flow<so>-retest-report.md` (không để trống `___`).
4. File `testing/postman/data/flow<so>-data.json` hợp lệ JSON, có cả dòng `positive` và `negative`.
5. `testing/postman/aitasker-flow<so>.postman_collection.json` đã cập nhật `pm.test` (Status + trường JSON + `responseTime`) và Example sau khi retest.
6. Đã lưu ảnh minh chứng Runner / Newman / VS Code Extension vào `testing/evidence/sprint-3/`.

---

## 5. 3 Câu Hỏi Tự Kiểm Tra Mức Độ Nắm Việc (Sẵn Sàng Khi Họp / Vấn Đáp)

Mỗi thành viên tự ghi ngắn gọn **3 dòng** vào Mục 5 trong `flow<so>-retest-report.md`:
1. **Lỗi thuộc quy tắc nào trong `docs/SRS.md` v1.1** (ví dụ: `BR-16`, `BR-17`, `BR-11`, `BR-24`...)?
2. **Sửa ở file Java / hàm nào** và vì sao sửa như vậy không làm gãy luồng chính?
3. **Test Case nào (Positive / Negative)** chứng minh lỗi cũ đã hết?
