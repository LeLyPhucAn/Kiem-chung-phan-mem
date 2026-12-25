# Checklist Rà Soát Tài Liệu Đặc Tả (FTR — SRS v1.0)

Dùng checklist này khi đọc `docs/SRS.md` và đối chiếu với mã nguồn trên nhánh `ring-2-static-testing`.

## 1. Tiêu chí kiểm tra

### A. Tính đầy đủ (Completeness)
- [ ] Tất cả endpoint/chức năng của Flow trong mã nguồn đã được mô tả trong `docs/SRS.md` chưa?
- [ ] Các vai trò (`GUEST`, `CLIENT`, `EXPERT`, `ADMIN`) và quyền truy cập từng chức năng đã ghi rõ chưa?
- [ ] Các trạng thái nghiệp vụ và điều kiện chuyển trạng thái (nếu có) đã liệt kê đủ chưa?
- [ ] Các trường hợp lỗi chính (`400`, `401`, `403`, `404`, `409`, `503`...) đã được đề cập chưa?

### B. Tính chính xác & Khớp mã nguồn (Accuracy)
- [ ] Đường dẫn API, HTTP method, tên bảng/entity/enum trong SRS có khớp với `app/backend` không?
- [ ] Các ràng buộc dữ liệu (`@NotBlank`, `@Size`, `@Min`, `@DecimalMin`, giới hạn file) trong SRS có khớp với DTO trong code không?
- [ ] Có mục nào mô tả tính năng/bản vá chưa tồn tại trên nhánh `main` hiện tại không?

### C. Tính rõ ràng & Không mâu thuẫn (Clarity & Consistency)
- [ ] Có câu mô tả nào mơ hồ, có thể hiểu theo nhiều cách hoặc không đo/kiểm thử được không?
- [ ] Có mâu thuẫn nào giữa phần tổng quan, bảng chức năng, sơ đồ và phần phi chức năng (NFR) không?
- [ ] Thuật ngữ, tên vai trò, tên trạng thái có thống nhất xuyên suốt tài liệu không?

## 2. Quy ước phân loại phát hiện

- **Loại lỗi:** `Missing` (thiếu) · `Wrong` (sai lệch so với code/nghiệp vụ) · `Extra` (thừa) · `Ambiguous` (mơ hồ, khó kiểm thử)
- **Mức độ:** `Major` (ảnh hưởng trực tiếp đến thiết kế kiểm thử/nghiệp vụ) · `Minor` (chính tả, trình bày, cách diễn đạt)
r