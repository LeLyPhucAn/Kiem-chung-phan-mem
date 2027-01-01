# Flow 2 · Retest API Sprint 3

Mai Hoàng Danh · SCRUM-55 / SCRUM-56 · sprint-3/danh-flow2-fix-postman · 02/01/2027 (UTC+7)

**21/21 ca đạt, 63/63 assertion đạt.** Bao phủ 12 API gốc. Thời gian trung bình 29,19 ms, cao nhất 52 ms. Kết quả đo trên máy cá nhân.

## 1. Sửa lỗi ở GĐ1

Commit 3bb8016 chỉ sửa ba file Java sau. Backend build thành công với mvnw.cmd -B -ntp -DskipTests package.

| Lỗi | Thay đổi | Xác minh |
|---|---|---|
| KI-29 | ExpertServiceImpl.searchExpertsAdvanced lọc theo điểm trung bình từ Client | TC20–21 đạt |
| KI-30 | ReviewType sửa EXPERT_TO_cLIENT thành EXPERT_TO_CLIENT | TC17 đạt |
| KI-31 | ReviewService.create đối chiếu vai trò với chiều đánh giá | TC15–18 đạt |

## 2. Kết quả Newman 6.2.3

| Chỉ số | [Sprint 2](../ring-2/flow2-local-verify.md) | Sprint 3 |
|---|---:|---:|
| Request | 12 | 21 |
| Positive đạt | 12/12 | 15/15 |
| Negative đạt | Không chạy | 6/6 |
| Assertion đạt / lỗi | 12 / 0 | 63 / 0 |
| Dòng dữ liệu | 0 | 21 |
| Trung bình | 91 ms | 29,19 ms |

Chạy [collection](../../postman/aitasker-flow2.postman_collection.json) bằng Newman Node API với [iterationData](../../postman/data/flow2-data.json), iterationCount = 21. Trên Postman Runner, chọn file JSON và chạy đủ 21 dòng theo thứ tự. Mỗi vòng chỉ gửi request có caseId tương ứng. Mỗi ca kiểm tra HTTP, JSON và phản hồi dưới 3.000 ms.

Điều kiện chạy lại trên môi trường test riêng: baseUrl = http://127.0.0.1:8080, clientId = 2, expertId = 3 (ID user), projectId = 3 (COMPLETED, chưa có review), clientToken và expertToken mới. SQL Server Flow2_SCRUM56 dùng bảng sao chép cấu trúc bằng SELECT TOP 0 INTO, không sao chép khóa ngoại và chỉ mục. Dùng tài khoản giả lập, một hồ sơ Expert, một project có sẵn trạng thái COMPLETED. Cần project mới chưa có review khi chạy lại. Không kiểm thử chuyển trạng thái KI-01.

## 3. Chi tiết 21 ca

| Ca | API | Loại | Điều kiện | HTTP dự kiến | Thực tế | ms | Kết quả |
|---|---|---|---|---:|---:|---:|---|
| F2-TC01 | GET /api/experts/me | positive | Expert profile | 200 | 200 | 40 | PASS |
| F2-TC02 | PUT /api/experts/me | positive | Update skills | 200 | 200 | 48 | PASS |
| F2-TC03 | GET /api/experts/search?skill=Python&minRating=0&minExperience=1 | positive | Search Python | 200 | 200 | 35 | PASS |
| F2-TC04 | POST /api/experts/portfolio | positive | Create portfolio | 200 | 200 | 35 | PASS |
| F2-TC05 | DELETE /api/experts/portfolio/{{portfolioId}} | negative | Client cannot remove portfolio | 403 | 403 | 18 | PASS |
| F2-TC06 | GET /api/experts/portfolio/{{expertId}} | positive | Read portfolio | 200 | 200 | 23 | PASS |
| F2-TC07 | DELETE /api/experts/portfolio/{{portfolioId}} | positive | Delete portfolio | 200 | 200 | 29 | PASS |
| F2-TC08 | DELETE /api/experts/portfolio/99999999 | negative | Missing portfolio | 404 | 404 | 18 | PASS |
| F2-TC09 | POST /api/services | positive | Create service | 200 | 200 | 41 | PASS |
| F2-TC10 | PUT /api/services/{{serviceId}} | negative | Client cannot edit service | 403 | 403 | 19 | PASS |
| F2-TC11 | GET /api/services | positive | List services | 200 | 200 | 15 | PASS |
| F2-TC12 | PUT /api/services/{{serviceId}} | positive | Update price | 200 | 200 | 23 | PASS |
| F2-TC13 | DELETE /api/services/{{serviceId}} | positive | Delete service | 200 | 200 | 23 | PASS |
| F2-TC14 | PUT /api/services/99999999 | negative | Missing service | 404 | 404 | 27 | PASS |
| F2-TC15 | POST /api/reviews | negative | KI-31 wrong client direction | 400 | 400 | 52 | PASS |
| F2-TC16 | POST /api/reviews | negative | KI-31 wrong expert direction | 400 | 400 | 23 | PASS |
| F2-TC17 | POST /api/reviews | positive | KI-30 expert reviews client | 200 | 200 | 31 | PASS |
| F2-TC18 | POST /api/reviews | positive | Client reviews expert | 200 | 200 | 43 | PASS |
| F2-TC19 | GET /api/reviews/user/{{expertId}} | positive | Read expert rating | 200 | 200 | 29 | PASS |
| F2-TC20 | GET /api/experts/search?skill=Python&minRating={{minRating}} | positive | KI-29 minRating 4 | 200 | 200 | 24 | PASS |
| F2-TC21 | GET /api/experts/search?skill=Python&minRating={{minRating}} | positive | KI-29 minRating 4.5 | 200 | 200 | 17 | PASS |

## 4. Minh chứng và tồn đọng

[Ảnh tổng hợp từ log Newman](../../evidence/sprint-3/flow2-retest-01.png) · [Phản hồi và assertion từng ca](../../evidence/sprint-3/flow2-newman.json)

Không có ca thất bại. Hoàn tất sau hạn 31/12/2026. Phạm vi kiểm thử chỉ gồm API trên dữ liệu cô lập.

Review tĩnh [PR #27 của Duy Thái](https://github.com/LeLyPhucAn/Kiem-chung-phan-mem/pull/27) tại c68586a: Flow 3 đã lấy expectedStatus theo từng dòng và kiểm tra thời gian dưới 2 giây. Đề xuất báo lỗi ngay khi thiếu role để tránh mặc định CLIENT làm sai ngữ cảnh ca phân quyền. Chưa chạy lại Flow 3.

## 5. Bàn giao

0/12 API gốc chuyển từ FAIL sang PASS vì cả 12 đã đạt ở Sprint 2. Các ca mới kiểm tra quy tắc lọc điểm và chiều đánh giá. TC15–16 trả 400 đúng thông báo sai chiều trước khi ghi review. TC17–18 lưu được cả hai chiều. TC19 xác nhận 4 sao. TC20 còn hồ sơ ở ngưỡng 4, TC21 loại hồ sơ ở 4,5. API tìm kiếm không trả trường rating nên kiểm tra theo ID hồ sơ.

## 6. Kiểm tra trước PR

- [x] Build backend và kiểm tra phạm vi ba file Java.
- [x] Hoàn thành năm mục báo cáo, đối chiếu 21 dòng JSON với 21 kết quả.
- [x] Cập nhật pm.test và Example từ phản hồi thực tế.
- [x] Đính kèm ảnh tổng hợp và log Newman.
