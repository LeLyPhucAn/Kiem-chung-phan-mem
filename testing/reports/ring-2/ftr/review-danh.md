# Phiếu rà soát độc lập SRS (FTR) — Mai Hoàng Danh

## 1. Thông tin rà soát

- **Người rà soát** — Mai Hoàng Danh
- **Ngày thực hiện** — 25/12/2026.
- **Tài liệu** — [SRS v1.0](../../../../docs/SRS.md), [checklist FTR](../srs-review-checklist.md), bản lưu `ring-2-static-testing` tại `9032f70`.
- **Phạm vi** — Flow 2 Postman, Phụ lục A số 10–21. Đã đối chiếu 3 API Expert, 3 Portfolio, 4 Service Package và 2 Review. Các tệp Java bên dưới thuộc [com.aitasker](../../../../app/backend/src/main/java/com/aitasker), chủ yếu ở hai gói `expert` và `review`.
- **Phương pháp** — Đọc Controller, DTO, Service, Entity và bộ xử lý ngoại lệ. Các mã HTTP dưới đây là kết quả đối chiếu tĩnh.

## 2. Danh sách phát hiện

| ID | Vị trí trong SRS | Loại lỗi | Mức độ | Mô tả vấn đề và đối chiếu mã nguồn | Đề xuất chỉnh sửa tài liệu |
| :-: | :--- | :-: | :-: | :--- | :--- |
| FTR-DANH-01 | FR-02, Phụ lục A số 12 (dòng 460, 678) | Wrong | Major | SRS ghi `skill, minExp, maxRate`. `ExpertController.java:47–52` nhận `skill, minRating, minExperience`. `ExpertServiceImpl.java:48–56` chỉ lọc theo kỹ năng và số năm, bỏ qua minRating. | Ghi đúng tên tham số và điều kiện số năm ≥ minExperience. Chốt yêu cầu lọc giá hay điểm với nhóm. Ghi riêng việc minRating chưa có tác dụng và kiểm tra dữ liệu trả về thay vì chỉ kiểm tra HTTP 200. |
| FTR-DANH-02 | Ma trận quyền dòng 155, UC-06 dòng 235, 302 | Extra | Major | SRS ghi CRUD và mô tả sửa Portfolio của người khác. `PortfolioController.java:25–48` chỉ có POST, GET và DELETE. | Liệt kê tạo, xem, xóa Portfolio. Chỉ áp dụng E2 cho xóa Portfolio và sửa/xóa gói dịch vụ. |
| FTR-DANH-03 | FR-02, UC-06 bước 1 (dòng 301, 460) | Missing | Major | SRS nêu độ dài và miền giá trị nhưng chưa nêu rõ trường hợp toàn khoảng trắng hoặc thiếu số. `UpdateExpertProfileRequest.java:11–27` dùng NotBlank cho fullName, title, skills và NotNull cho experienceYears, hourlyRate. | Quy định đủ 5 trường. Hai dấu cách không hợp lệ dù đủ độ dài. Hai trường số chấp nhận 0, từ chối null và số âm. |
| FTR-DANH-04 | Phụ lục A số 10, 14, 20–21 và Bảng 5.1 | Ambiguous | Major | `ExpertMapper.java:19` trả id hồ sơ, còn `PortfolioServiceImpl.java:49,77` dùng id User của Expert. `ReviewService.java:92–95,142` cũng dùng id User. Chỉ dẫn API chưa phân biệt hai khóa này. | Ghi rõ expertId trong đường dẫn Portfolio và revieweeId trong Review là users.id. Dùng dữ liệu có hai ID khác nhau để kiểm tra. |
| FTR-DANH-05 | UC-06, E2 và Phụ lục A số 15, 18–19 | Missing | Major | E2 nêu 403 khi sai chủ sở hữu nhưng chưa mô tả ID không tồn tại. `PortfolioServiceImpl.java:58–65`, `ServicePackageServiceImpl.java:56–60,73–77` tìm bản ghi trước khi xét chủ sở hữu. `GlobalExceptionHandler.java:22–35` ánh xạ lỗi không tìm thấy sang 404. | Bổ sung cho Expert đã xác thực hai ca riêng. ID không tồn tại trả 404, ID có thật của người khác trả 403. |
| FTR-DANH-06 | FR-11 dòng 469 | Wrong | Major | SRS ghi `EXPERT_TO_CLIENT` nhưng `common/enums/ReviewType.java:3–5` khai báo `EXPERT_TO_cLIENT` với chữ c thường. `ReviewRequest.java:26–27` dùng trực tiếp enum này. | Giữ tên chuẩn trong SRS, ghi chú sai lệch phiên bản và đề nghị sửa enum sau khi kiểm tra dữ liệu đã lưu. Thử cả hai chiều đánh giá. |
| FTR-DANH-07 | FR-11, BR-24, UC-21 dòng 427, 469, 562 | Ambiguous | Major | SRS nói đánh giá chéo nhưng chưa quy định cách xử lý type ngược vai trò. `ReviewService.java:66–71,112–129` kiểm tra thành viên rồi gán type từ request, không so khớp chiều đánh giá. | Chốt quy tắc suy ra type từ người gửi và đối tác hoặc quy định lỗi khi type ngược chiều. Thêm ca Client gửi type của Expert. |
| FTR-DANH-08 | UC-21 E1 dòng 428, bảng lỗi dòng 804 | Missing | Major | Bảng chung có 404 nhưng E1 chưa phân biệt tài khoản không tồn tại với tài khoản ngoài dự án. `ReviewService.java:46–50,92–96,112–118` tra Project và Reviewee trước khi xét tư cách tương ứng. | Nếu các bước trước hợp lệ, Project hoặc Reviewee không tồn tại trả 404. Reviewee có thật ngoài Project trả 403. Nêu thứ tự để tránh nhầm với lỗi trùng 422. |
| FTR-DANH-09 | UC-06 bước 4, FR-03 dòng 301, 461 | Ambiguous | Minor | FR-03 nêu các trường bắt buộc chung, chưa nói rõ PUT có cho phép chỉ gửi giá hay không. `ServicePackageController.java:46–52` dùng Valid và `UpdateServicePackageRequest.java:10–19` yêu cầu cả ba trường như DTO tạo mới. | Ghi rõ PUT cần gửi lại packageName, price và deliveryDays kể cả khi chỉ đổi giá. |

## 3. Tóm tắt số liệu

- **Tổng số phát hiện** — 9
- **Theo mức độ** — 8 Major, 1 Minor
- **Theo loại** — 3 Missing, 2 Wrong, 1 Extra, 3 Ambiguous
- **Ưu tiên thảo luận** — Chốt bộ lọc tìm kiếm và chiều Review trước khi viết ca kiểm thử. Flow 2 hiện chỉ gửi CLIENT_TO_EXPERT nên không kiểm tra được lỗi tên enum chiều ngược lại.

### Các điểm đã xác nhận khớp

- Đủ 12 cặp phương thức và đường dẫn theo Phụ lục A. `ExpertController` giới hạn hai API /me cho EXPERT. `PortfolioController` và `ServicePackageController` giới hạn thao tác ghi cho EXPERT.
- `UpdateExpertProfileRequest.java:11–27` giới hạn fullName 2–50 và dùng PositiveOrZero cho hai trường số. `CreatePortfolioRequest.java:7–14` yêu cầu projectName không trắng, tối đa 100 ký tự, description không trắng, projectUrl tùy chọn.
- Hai DTO gói dịch vụ dùng Positive cho price và deliveryDays. `ServicePackageServiceImpl.java:29,38–40` tạo gói active và lọc gói đang hoạt động.
- `ReviewRequest.java:13–27` yêu cầu projectId, revieweeId, rating và type. Rating có @Min(1), @Max(5), comment tùy chọn. `ReviewService.java:56–119` lần lượt xét COMPLETED (400), người gửi thuộc dự án (403), chưa đánh giá theo cặp reviewerId và projectId (422), không tự đánh giá (403), người nhận thuộc dự án (403). Các mã trong ngoặc áp dụng khi vi phạm.
