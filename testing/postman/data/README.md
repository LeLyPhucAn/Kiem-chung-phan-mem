# Hướng Dẫn Sử Dụng Data File `.json` & Chạy Kiểm Thử Miễn Phí (Sprint 3)

Thư mục này chứa 6 file dữ liệu đầu vào/kỳ vọng cho từng Flow (`flow1-data.json` → `flow6-data.json`) để chạy kiểm thử lặp tự động (Data-Driven Testing) bằng **Postman Collection Runner**, **Newman CLI**, hoặc **VS Code Extension miễn phí**.

---

## 1. Cấu trúc một bản ghi trong `flowN-data.json`

Mỗi file là một **mảng JSON** (`[...]`), mỗi phần tử là một ca kiểm thử:

```json
{
  "caseId": "F1-DATA-01",
  "description": "Đăng nhập hợp lệ tài khoản Client ACTIVE",
  "type": "positive",
  "method": "POST",
  "endpoint": "/api/auth/login",
  "input": {
    "email": "client@aitasker.test",
    "password": "Password123!"
  },
  "expectedStatus": 200,
  "expectedField": "data.accessToken"
}
```

- `caseId`: mã ngắn của ca test (`F<so>-DATA-01`, `02`, ...).
- `type`: `positive` (luồng hợp lệ) hoặc `negative` (thiếu dữ liệu, sai quyền `403`, sai ID `404`, lỗi nghiệp vụ `422`...).
- `input`: dữ liệu đầu vào gửi lên API (JSON body hoặc query/path param).
- `expectedStatus`: mã HTTP kỳ vọng (`200`, `201`, `400`, `401`, `403`, `404`, `422`...).
- `expectedField`: tên trường JSON cần kiểm tra có mặt trong response (để trống `""` nếu không áp dụng).

---

## 2. Cách đọc dữ liệu trong Postman Request & Test Script

- Trong **Body** hoặc **Params** của request: dùng `{{caseId}}` hoặc đọc trực tiếp từ `pm.iterationData`:
  ```javascript
  // Pre-request Script (ví dụ nạp body động từ object input)
  const input = pm.iterationData.get("input");
  if (input) {
      pm.variables.set("requestBody", JSON.stringify(input));
  }
  ```
- Trong **Scripts → Post-response (`pm.test`)**:
  ```javascript
  const expectedStatus = pm.iterationData.get("expectedStatus");
  if (expectedStatus !== undefined) {
      pm.test(`[${pm.iterationData.get("caseId")}] Status = ${expectedStatus}`, () => {
          pm.response.to.have.status(expectedStatus);
      });
  }
  pm.test("Thời gian phản hồi < 2000ms", () => {
      pm.expect(pm.response.responseTime).to.be.below(2000);
  });
  ```

---

## 3. Ba cách chạy không tốn phí (tránh giới hạn lượt chạy Postman)

### Cách A — Newman CLI ngay trên Terminal (khuyến nghị)
Chạy không giới hạn số lần, tự xuất báo cáo CLI / JSON:
```powershell
npx newman run testing/postman/aitasker-flow1.postman_collection.json `
  -e testing/postman/aitasker.postman_environment.json `
  -d testing/postman/data/flow1-data.json `
  --reporters cli
```

### Cách B — Extension miễn phí trên VS Code
1. **Postman for VS Code** (`Postman.postman-for-vscode`): mở Collection, chạy trực tiếp trong IDE và dùng Environment `AITasker-Local`.
2. **Thunder Client** (`rangav.vscode-thunder-client`) hoặc **REST Client** (`humao.rest-client`): import nhanh hoặc viết file `.http` test từng API không cần tài khoản Cloud.

### Cách C — Postman Desktop Collection Runner (khi còn lượt chạy)
1. Mở **Collection** cần chạy → nhấn **Run**.
2. Chọn Environment **`AITasker-Local`**.
3. Tại mục **Data** → chọn **Select File** → trỏ tới `testing/postman/data/flowN-data.json` → kiểm tra **Preview** hiện đúng các dòng rồi nhấn **Run**.

---

## 4. Biến môi trường & tài khoản sẵn có trong `AITasker-Local`

Import `testing/postman/aitasker.postman_environment.json` để dùng ngay các biến đã cấu hình sẵn:

| Nhóm biến | Tên biến & giá trị mặc định |
| :--- | :--- |
| Server | `baseUrl` = `http://localhost:8080` |
| Tài khoản `CLIENT` | `clientEmail` = `flow1.client@aitasker.com` · `clientPassword` = `Password@123` |
| Tài khoản `EXPERT` | `expertEmail` = `flow1.expert@aitasker.com` · `expertPassword` = `Password@123` |
| Tài khoản `ADMIN` | `adminEmail` = `admin@aitasker.com` · `adminPassword` = `Admin@123` |
| Tài khoản phụ test IDOR/RBAC | `victimEmail` = `flow6.victim@example.com` · `victimPassword` = `Flow6@123` |
| Token (tự động lưu sau Login) | `clientToken`, `expertToken`, `adminToken`, `refreshToken`, `resetToken` |
| Biến ID động | `expertId`, `portfolioId`, `serviceId`, `jobId`, `proposalId`, `projectId`, `milestoneId`, `deliveryId`, `fileId`, `paymentId`, `withdrawalId`, `disputeId`, `victimId`, `notificationId` |
