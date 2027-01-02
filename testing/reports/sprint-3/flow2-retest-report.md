# Báo Cáo Sửa Lỗi & Retest API — Flow 2 — Expert, Portfolio, Service & Review (Sprint 3)

| Hạng mục | Thông tin |
| :--- | :--- |
| **Thành viên phụ trách** | Mai Hoàng Danh |
| **Nhánh cá nhân** | `sprint-3/danh-flow2-fix-postman` |
| **Phạm vi API** | 12 request gốc (12 REST API) |
| **Collection Postman** | `testing/postman/aitasker-flow2.postman_collection.json` |
| **Data File `.json`** | `testing/postman/data/flow2-data.json` |
| **Công cụ chạy test** | `[x] Postman Runner  [x] Newman CLI  [ ] VS Code Extension` |
| **Mã thẻ Jira (GĐ1 / GĐ2)** | `SCRUM-55 / SCRUM-56` |
| **Hạn hoàn thành (GĐ1 / GĐ2)** | GĐ1: **`30/12/2026`** *(chỉ commit & push)* · GĐ2: **`31/12/2026`** *(mở 01 PR)* |
| **Người review chéo PR** | **Duy Thái** |


---

## 1. Kết quả sửa lỗi API (GĐ1)

| Issue_ID | File Java đã chỉnh sửa | Nội dung sửa theo đặc tả SRS v1.1 | Tóm tắt thay đổi thực tế | Commit hash | Trạng thái |
| :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-29` | `expert/service/impl/ExpertServiceImpl.java` | Bổ sung điều kiện lọc `minRating` trong `GET /api/experts/search` | TC20–21 | 3bb8016 | PASS |
| `KI-30` | `common/enums/ReviewType.java` | Sửa typo enum `EXPERT_TO_cLIENT` → `EXPERT_TO_CLIENT` | TC17 | 3bb8016 | PASS |
| `KI-31` | `review/service/ReviewService.java` | Kiểm tra chiều `ReviewType` khớp vai trò người gửi (`CLIENT` / `EXPERT`) | TC15–18 | 3bb8016 | PASS |

---

## 2. Tóm tắt kết quả Retest Postman (GĐ2)

| Chỉ số | Trước fix (Sprint 2) | Sau fix (Sprint 3) | Ghi chú |
| :--- | :-: | :-: | :--- |
| Request | 12 | 21 | 12 API gốc và 9 ca bổ sung |
| Positive đạt | 12/12 | 15/15 | |
| Negative đạt | 0 | 6/6 | 400, 403, 404 |
| Assertion đạt / lỗi | 12 / 0 | 63 / 0 | HTTP, JSON, dưới 3 giây |
| Dòng dữ liệu | 0 | 21 | Newman chạy đủ 21 dòng |
| Phản hồi trung bình | 91 ms | 27,9 ms | Newman với JSON, 02/01/2027 |

## 3. Chi tiết Test Case Positive & Negative đã chạy

| TC_ID | Endpoint | Loại (`Positive`/`Negative`) | Dữ liệu đầu vào chính | Kỳ vọng (Expected) | Thực tế (Actual) | Kết quả |
| :-: | :--- | :-: | :--- | :--- | :--- | :-: |
| F2-TC01 | GET /api/experts/me | positive | Expert profile | 200 | 200 | PASS |
| F2-TC02 | PUT /api/experts/me | positive | Update skills | 200 | 200 | PASS |
| F2-TC03 | GET /api/experts/search?skill=Python&minRating=0&minExperience=1 | positive | Search Python | 200 | 200 | PASS |
| F2-TC04 | POST /api/experts/portfolio | positive | Create portfolio | 200 | 200 | PASS |
| F2-TC05 | DELETE /api/experts/portfolio/{{portfolioId}} | negative | Client cannot remove portfolio | 403 | 403 | PASS |
| F2-TC06 | GET /api/experts/portfolio/{{expertId}} | positive | Read portfolio | 200 | 200 | PASS |
| F2-TC07 | DELETE /api/experts/portfolio/{{portfolioId}} | positive | Delete portfolio | 200 | 200 | PASS |
| F2-TC08 | DELETE /api/experts/portfolio/99999999 | negative | Missing portfolio | 404 | 404 | PASS |
| F2-TC09 | POST /api/services | positive | Create service | 200 | 200 | PASS |
| F2-TC10 | PUT /api/services/{{serviceId}} | negative | Client cannot edit service | 403 | 403 | PASS |
| F2-TC11 | GET /api/services | positive | List services | 200 | 200 | PASS |
| F2-TC12 | PUT /api/services/{{serviceId}} | positive | Update price | 200 | 200 | PASS |
| F2-TC13 | DELETE /api/services/{{serviceId}} | positive | Delete service | 200 | 200 | PASS |
| F2-TC14 | PUT /api/services/99999999 | negative | Missing service | 404 | 404 | PASS |
| F2-TC15 | POST /api/reviews | negative | KI-31 wrong client direction | 400 | 400 | PASS |
| F2-TC16 | POST /api/reviews | negative | KI-31 wrong expert direction | 400 | 400 | PASS |
| F2-TC17 | POST /api/reviews | positive | KI-30 expert reviews client | 200 | 200 | PASS |
| F2-TC18 | POST /api/reviews | positive | Client reviews expert | 200 | 200 | PASS |
| F2-TC19 | GET /api/reviews/user/{{expertId}} | positive | Read expert rating | 200 | 200 | PASS |
| F2-TC20 | GET /api/experts/search?skill=Python&minRating={{minRating}} | positive | KI-29 minRating 4 | 200 | 200 | PASS |
| F2-TC21 | GET /api/experts/search?skill=Python&minRating={{minRating}} | positive | KI-29 minRating 4.5 | 200 | 200 | PASS |

## 4. Minh chứng & Tồn đọng

- Bản khôi phục 12 request gốc tại `ba85642` đạt 63/63 với Newman ở cả hai lượt, không dùng file (Project 6) và dùng JSON (Project 7). [Log kiểm thử](../../evidence/sprint-3/flow2-retest.json)
- Ảnh trước khi khôi phục request gốc · [Postman Desktop 63/63](../../evidence/sprint-3/flow2-retest-01.jpg) · [Bảng 21 ca](../../evidence/sprint-3/flow2-retest-02.jpg)
- Project 5 COMPLETED, Client 2 và Expert 3. Bản Desktop chuyển tiếp qua localhost:18056 tới backend 8080 để gắn token thử. SQL Server test riêng, không sao chép khóa ngoại và chỉ mục.
- Đã sửa TC17–18 đọc nhầm projectId của môi trường cũ. Khi chạy lại, dùng project chưa có review và token mới.
- Review tĩnh [PR #27 của Duy Thái](https://github.com/LeLyPhucAn/Kiem-chung-phan-mem/pull/27) đã merge. Đề xuất kiểm tra role bắt buộc thay vì mặc định CLIENT.

## 5. Tóm tắt nắm việc & số liệu bàn giao cho Báo cáo tổng

- 0/12 chuyển từ FAIL sang PASS vì 12 ca gốc đã đạt ở Sprint 2.
- Kiểm tra lọc điểm và chiều đánh giá theo vai trò. Ba file sửa tại mục 1.
- TC15–16 từ chối sai chiều, TC17–18 lưu đúng chiều. TC19 xác nhận đánh giá gốc 5 sao. TC20–21 yêu cầu điểm trung bình sau đánh giá từ 4 đến dưới 4,5 (Project 7 đạt 4,4).

## 6. Checklist tự kiểm tra trước khi mở PR (bắt buộc)

- [x] Build Backend xanh (`.\mvnw.cmd -B -ntp -DskipTests package` tại `app/backend`).
- [x] Chỉ sửa đúng các file Java được phân công (`git diff --name-only origin/sprint-3-fix-api-postman-tools`).
- [x] Đã điền đủ 5 mục trong báo cáo này.
- [x] File `testing/postman/data/flow2-data.json` hợp lệ JSON, có đủ dòng `positive` và `negative`.
- [x] File `testing/postman/aitasker-flow2.postman_collection.json` giữ nguyên 12 request và Example gốc, bổ sung kiểm tra và 9 ca riêng.
- [x] Đã lưu ảnh minh chứng tại `testing/evidence/sprint-3/` và dán link vào Mục 4.
