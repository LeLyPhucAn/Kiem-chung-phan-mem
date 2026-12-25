# Phiếu Rà Soát Độc Lập SRS (FTR) — Phan Cảnh Hậu

## 1. Thông tin rà soát
- **Người rà soát:** Phan Cảnh Hậu
- **Tài liệu rà soát:** `docs/SRS.md` (v1.0)
- **Phạm vi phụ trách:** Flow 5 (Escrow Payment, Withdrawal, Dispute)
- **Package mã nguồn đối chiếu:** `payment`, `dispute`
- **Ngày thực hiện:** `25/12/2026`

## 2. Danh sách phát hiện

| ID | Vị trí trong SRS (Mục / Bảng) | Loại lỗi (`Missing` / `Wrong` / `Extra` / `Ambiguous`) | Mức độ (`Major` / `Minor`) | Mô tả vấn đề & đối chiếu mã nguồn | Đề xuất chỉnh sửa tài liệu |
| :-: | :--- | :-: | :-: | :--- | :--- |
| `FTR-HAU-01` | Mục 4.3, BR-16 | `Wrong` | `Major` | SRS ghi khi nạp tiền thì remainingAmount = amount. Code hàm deposit() trong PaymentServiceImpl.java (dòng 52–58) không gán remainingAmount, nên API deposit bị lỗi 500. | Giữ BR-16, thêm ghi chú ở Mục 4.5 rằng code hiện tại chưa gán remainingAmount. |
| `FTR-HAU-02` | Mục 4.3, BR-17 | `Wrong` | `Major` | SRS ghi chỉ Client chủ Project mới được nạp tiền hoặc giải ngân. Code PaymentController.java (dòng 42, 58) chỉ kiểm tra vai trò CLIENT; hàm deposit() và release() không so clientId với chủ Project, nên Client khác vẫn thao tác được. | Giữ BR-17, thêm ghi chú ở Mục 4.5 rằng code chưa kiểm tra chủ Project và ghi vào known-issues.md. |
| `FTR-HAU-03` | Mục 4.3, BR-25 | `Wrong` | `Major` | SRS ghi khi mở Dispute thì Project chuyển sang DISPUTED. Code hàm createDispute() trong DisputeServiceImpl.java (dòng 53–81) chỉ lưu Dispute, không đổi trạng thái Project. | Nhóm cần chốt: bỏ yêu cầu này khỏi BR-25, hoặc giữ lại và ghi rõ là chưa triển khai. |
| `FTR-HAU-04` | Mục 4.3, BR-26 | `Wrong` | `Major` | SRS ghi khi hoàn tiền, paymentId phải thuộc đúng Project đang tranh chấp. Code hàm resolveDispute() trong DisputeServiceImpl.java (dòng 147–158) chỉ kiểm tra paymentId khác null, không kiểm tra Payment có thuộc Project đó không, nên có thể hoàn nhầm tiền của Project khác. | Giữ BR-26, thêm ghi chú ở Mục 4.5 rằng code chưa kiểm tra điều kiện này và ghi vào known-issues.md. |
| `FTR-HAU-05` | Mục 4.2, Hình 4.6 | `Extra` | `Major` | Hình 4.6 có bước Admin từ chối rút tiền (PENDING sang REJECTED). Code AdminPaymentController.java chỉ có API duyệt (approve, dòng 46), không có API từ chối. | Bỏ nhánh REJECTED khỏi Hình 4.6, hoặc ghi chú là chưa triển khai. |

## 3. Tóm tắt số liệu
- **Tổng số phát hiện:** `5`
- **Phân theo mức độ:** Major: `5` · Minor: `0`
- **Phân theo loại:** Missing: `0` · Wrong: `4` · Extra: `1` · Ambiguous: `0`
- **Ghi chú thêm cho buổi họp FTR:** Cần nhóm chốt FTR-HAU-03: khi mở Dispute, Project có chuyển sang DISPUTED không?