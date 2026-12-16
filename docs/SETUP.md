# Hướng dẫn Cài đặt & Chạy AITasker Local (Windows)

Tài liệu hướng dẫn cơ bản để các thành viên clone dự án, khởi tạo cơ sở dữ liệu SQL Server và chạy Backend + Frontend trên máy cá nhân.

---

## 1. Yêu cầu môi trường

- **Java JDK 21** (kiểm tra: `java -version`)
- **SQL Server 2019/2022** (bật TCP/IP cổng `1433` và bật xác thực **SQL Server and Windows Authentication mode**, kích hoạt tài khoản `sa`)
- **Node.js 18+** (kiểm tra: `node -v`, `npm.cmd -v`)
- **Git** và **Postman** (để kiểm thử API)

---

## 2. Clone dự án

```powershell
git clone https://github.com/LeLyPhucAn/Kiem-chung-phan-mem.git
cd Kiem-chung-phan-mem
git checkout ring-1-setup-srs-postman
```

---

## 3. Tạo Database trên SQL Server

Mở **SSMS (SQL Server Management Studio)**, kết nối vào SQL Server local và chạy lệnh:

```sql
CREATE DATABASE AITasker;
```

> **Lưu ý:** Backend ở profile `dev` sử dụng `hibernate.ddl-auto=update`, toàn bộ bảng sẽ được tạo tự động khi khởi chạy Spring Boot lần đầu.

---

## 4. Chạy Backend (`app/backend` — Cổng `8080`)

Mặc định `application-dev.yml` dùng `DB_HOST=127.0.0.1`, `DB_PORT=1433`, `DB_NAME=AITasker`, `DB_USERNAME=sa`, `DB_PASSWORD=Aa123456`.  
Nếu mật khẩu `sa` trên máy bạn khác `Aa123456`, hãy đặt biến môi trường `DB_PASSWORD` trước khi chạy:

```powershell
cd app\backend
$env:DB_PASSWORD="MAT_KHAU_SA_CUA_BAN"
.\mvnw.cmd spring-boot:run
```

Kiểm tra Backend đã chạy thành công:
- Health check: http://localhost:8080/actuator/health
- Swagger UI: http://localhost:8080/swagger-ui/index.html

Chạy bộ JUnit Tests (không cần kết nối SQL Server):

```powershell
.\mvnw.cmd test "-Dtest=!AitaskerApplicationTests"
```

---

## 5. Chạy Frontend (`app/frontend` — Cổng `5173`)

Mở một cửa sổ PowerShell mới:

```powershell
cd app\frontend
Copy-Item .env.example .env
npm.cmd install
npm.cmd run dev
```

Truy cập giao diện tại: http://localhost:5173

---

## 6. Tài khoản mặc định để đăng nhập kiểm tra

Khi Backend khởi chạy lần đầu, `AdminSeeder` tự động tạo tài khoản quản trị:

| Vai trò | Email | Mật khẩu |
|---|---|---|
| `ADMIN` | `admin@aitasker.com` | `Admin@123` |

Tài khoản `CLIENT` và `EXPERT` có thể tự đăng ký tại trang `/register` hoặc qua API `POST /api/auth/register`.

---

## 7. Lưu ý lỗi thường gặp trên Windows

- **Lỗi `npm.ps1 cannot be loaded` (PowerShell chặn script):** Dùng `npm.cmd` thay cho `npm`.
- **Lỗi `Login failed for user 'sa'`:** Kiểm tra lại mật khẩu `$env:DB_PASSWORD`, xác nhận SQL Server đã bật **Mixed Mode Authentication** và tài khoản `sa` đã được Enable trong SSMS (sau đó restart service SQL Server).
- **AI Assistant trả về HTTP `503`:** Đây là hành vi mặc định khi `AI_ENABLED=false` (chưa cấu hình `AI_GEMINI_API_KEY`).
- **Email ở môi trường `dev`:** Khi `MAIL_USERNAME` / `MAIL_PASSWORD` để trống, hệ thống tự động ghi nội dung email ra console log của Backend.
