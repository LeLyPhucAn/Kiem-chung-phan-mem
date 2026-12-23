# Danh Sách Lỗi & Điểm Nghi Lỗi Đã Biết (Known Issues)

Tổng hợp các lỗi/điểm bất thường phát hiện trong Ring 1 và Ring 2 (chưa sửa mã nguồn trong `app/`, giữ nguyên để theo dõi và lập Bug Report ở Ring 3).

| Issue_ID | Flow / Module | Endpoint / File liên quan | Mô tả ngắn vấn đề | Nguồn phát hiện | Mức độ dự kiến | Ghi chú |
| :-: | :-: | :--- | :--- | :--- | :-: | :--- |
| `KI-01` | Flow 5 | `POST /api/payments/deposit` | Trả về HTTP `500` khi nạp tiền Escrow | Ring 1 Postman | Blocker | Giữ nguyên sang Ring 3 lập Bug |
| `KI-02` | Backend Test | `app/backend/src/test/` | Một số lớp `@WebMvcTest` gặp lỗi filter/security context | Khảo sát JUnit | High | [Điền chi tiết sau khảo sát] |
| `KI-03` | [Flow] | `[Endpoint / File]` | [Mô tả vấn đề] | [FTR / Static / Postman] | [High/Medium/Low] | [Ghi chú] |
r