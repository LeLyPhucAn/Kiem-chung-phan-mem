# Khung Kiểm Thử E2E — CodeceptJS + Playwright (Sprint 3)

Thư mục đặt khung kiểm thử E2E tách biệt hoàn toàn khỏi `app/frontend`.

## 1. Cài đặt lần đầu
```powershell
cd testing/e2e-codecept
npm.cmd install
npx.cmd playwright install chromium
```

## 2. Chạy smoke test
Đảm bảo Frontend AITasker đang chạy tại `http://localhost:5173` (hoặc đặt biến `$env:E2E_BASE_URL`):
```powershell
cd testing/e2e-codecept
npm.cmd test
```
Chạy mở trình duyệt quan sát trực tiếp:
```powershell
$env:HEADLESS = "false"
npm.cmd test
```

## 3. Phạm vi Sprint 3
- 2 kịch bản smoke test cơ bản (`/` và `/login`) tại `tests/smoke_test.js`.
- Sprint 4+ sẽ mở rộng thêm các kịch bản E2E theo `testing/test-plan/screen-flow.md`.
