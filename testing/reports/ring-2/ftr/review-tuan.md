# Phiếu Rà Soát Độc Lập SRS (FTR) — Nguyễn Ngọc Minh Tuấn

## 1. Thông tin rà soát
- **Người rà soát:** Nguyễn Ngọc Minh Tuấn
- **Tài liệu rà soát:** `docs/SRS.md` (v1.0)
- **Phạm vi phụ trách:** Flow 4 (Project, Milestone, Delivery, File Upload)
- **Package mã nguồn đối chiếu:** `project`, `milestone`, `delivery`, `expert` (FileStorage)
- **Ngày thực hiện:** `24/12/2026`

## 2. Danh sách phát hiện

*(Điền tất cả các sai lệch, thiếu sót hoặc điểm mơ hồ tìm được khi đối chiếu `docs/SRS.md` với mã nguồn. Thêm dòng mới nếu cần.)*

| ID | Vị trí trong SRS (Mục / Bảng) | Loại lỗi (`Missing` / `Wrong` / `Extra` / `Ambiguous`) | Mức độ (`Major` / `Minor`) | Mô tả vấn đề & đối chiếu mã nguồn | Đề xuất chỉnh sửa tài liệu |
| :-: | :--- | :-: | :-: | :--- | :--- |
| `FTR-TUAN-01` | Mục 2.2 (Bảng 2.2) & Mục 4.3 (`BR-27`) | `Wrong` | `Major` | `BR-27` mô tả *"người tải tệp lên (Client hoặc Expert) có quyền xóa tệp do chính mình tải lên"*. Tuy nhiên trong `FileStorageController.java` (dòng 56), `DELETE /api/files/{id}` gắn `@PreAuthorize("hasRole('EXPERT')")`, nên `CLIENT` gọi sẽ bị `403 Forbidden` dù là người upload. | Cập nhật `BR-27` và Bảng 2.2 ghi rõ hiện tại chỉ `EXPERT` (chủ sở hữu tệp) được xóa tệp, hoặc ghi nhận là lỗi phân quyền cần mở cho `CLIENT` ở `known-issues.md`. |
| `FTR-TUAN-02` | Mục 4.1 (Bảng 4.1, `FR-07`) | `Wrong` | `Major` | `FR-07` ghi `CreateProjectRequest` ràng buộc `endDate >= startDate`, nhưng `CreateProjectRequest.java` không có `@NotNull` cho `endDate` (truyền `null` qua được validation và gây `NullPointerException` ở `ProjectServiceImpl.java` dòng 90). Ngoài ra `UpdateProjectRequest.java` yêu cầu `endDate` là `@Future` nhưng không ràng buộc `startDate` hay `endDate >= startDate`. | Cập nhật lại ràng buộc thực tế của `CreateProjectRequest` (`endDate` chưa có `@NotNull` trong DTO) và bổ sung đặc tả ràng buộc cho `UpdateProjectRequest` trong `FR-07` (đồng thời ghi lỗi NPE vào `known-issues.md`). |
| `FTR-TUAN-03` | Mục 3.2 (Bảng 3.1: `UC-11`, `UC-12`) & Mục 3.3 | `Missing` | `Major` | Bảng 3.1 liệt kê `UC-11` (Quản lý không gian Dự án) và `UC-12` (Tạo & Cập nhật cột mốc), nhưng Mục 3.3 nhảy từ `UC-10` sang `UC-13`, thiếu đặc tả chi tiết cho các endpoint `GET /api/projects/{id}`, `GET /api/projects/me|client|expert`, `PUT /api/projects/{id}` (Admin) và `PUT /api/milestones/{id}` (cập nhật Milestone ở `PENDING` hoặc `REJECTED`). | Bổ sung bảng đặc tả cho `UC-11` và `UC-12` (hoặc gộp rõ các API `GET`/`PUT` của Project & Milestone) vào Mục 3.3 để đủ 18/18 API Flow 4. |
| `FTR-TUAN-04` | Mục 4.3 (`BR-17`) & Mục 4.5 | `Wrong` | `Major` | `BR-17` quy định *"chỉ thành viên của Project (Client/Expert) hoặc Admin mới được xem Milestone..."*, nhưng trong `MilestoneController.java` (dòng 97–102) và `MilestoneServiceImpl.java`, endpoint `GET /api/milestones/project/{projectId}` chưa kiểm tra `currentUser`, cho phép bất kỳ user đã đăng nhập nào xem được danh sách Milestone của Project khác (IDOR). | Bổ sung ghi chú ở Mục 4.5 (Baseline v1.0) về hành vi thực tế của `GET /api/milestones/project/{projectId}` và ghi nhận vào `known-issues.md` để bổ sung kiểm tra quyền thành viên Project. |
| `FTR-TUAN-05` | Mục 3.3 (`UC-14`, Bảng 3.9) & Mục 4.1 (`FR-07`) | `Ambiguous` | `Minor` | `UC-14` gộp chung `POST /api/deliveries` và `PUT /api/milestones/{id}/submit`, chưa nêu rõ: `POST /api/deliveries` trả `201 Created` (`DeliveryResponse`, `note <= 2000`), còn `PUT /api/milestones/{id}/submit` trả `200 OK` (`MilestoneResponse`) với `SubmitMilestoneRequest.note` khai báo `@Size(max = 5000)` nhưng bên trong lại ủy quyền cho `DeliveryService.submitDelivery(...)`. | Ghi chú rõ HTTP status, kiểu trả về và giới hạn thực tế của `note` giữa 2 endpoint trong `UC-14` và `FR-07`. |

## 3. Tóm tắt số liệu
- **Tổng số phát hiện:** `5`
- **Phân theo mức độ:** Major: `4` · Minor: `1`
- **Phân theo loại:** Missing: `1` · Wrong: `3` · Extra: `0` · Ambiguous: `1`
- **Ghi chú thêm cho buổi họp FTR:** Các phát hiện `FTR-TUAN-01`, `FTR-TUAN-02`, `FTR-TUAN-04` đều có ảnh hưởng trực tiếp đến thiết kế Test Case (phân quyền `DELETE /api/files/{id}`, IDOR ở `GET /api/milestones/project/{projectId}`, và lỗi biên `endDate = null` ở `POST /api/projects`). Đề xuất cập nhật mô tả trong `docs/SRS.md` v1.1 và ghi nhận các lỗi mã nguồn vào `testing/bug-reports/known-issues.md` (không sửa `app/` trong Ring 2).
