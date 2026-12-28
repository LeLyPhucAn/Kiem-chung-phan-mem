# Hướng Dẫn Chạy SonarQube Local (Sprint 3)

Công cụ phân tích chất lượng và bảo mật mã nguồn cho **AITasker** (`app/backend` + `app/frontend`). File cấu hình chính đặt tại `sonar-project.properties` ở thư mục gốc repo.

## 1. Khởi động SonarQube bằng Docker
```powershell
docker compose -f testing/tools/sonarqube/docker-compose.sonarqube.yml up -d
```
- Mở trình duyệt: `http://localhost:9000`
- Tài khoản mặc định lần đầu: `admin` / `admin` (đổi mật khẩu ngay sau khi đăng nhập).

## 2. Tạo Project & Token
1. Chọn **Create Project → Manually**.
2. Nhập Project Key: **`aitasker`**, Display Name: **`AITasker`**.
3. Chọn **Use the global setting** → tạo **Project Token** và lưu lại biến môi trường `$env:SONAR_TOKEN`.

## 3. Chạy quét mã nguồn
Build Backend trước để có `app/backend/target/classes`:
```powershell
cd app/backend
.\mvnw.cmd -B -ntp -DskipTests package
cd ../..
```
Chạy quét bằng SonarScanner CLI (hoặc Docker image `sonarsource/sonar-scanner-cli`):
```powershell
$env:SONAR_TOKEN = "REPLACE_WITH_YOUR_TOKEN"
docker run --rm --network host `
  -e SONAR_HOST_URL="http://localhost:9000" `
  -e SONAR_TOKEN="$env:SONAR_TOKEN" `
  -v "${PWD}:/usr/src" `
  sonarsource/sonar-scanner-cli
```
*(Nếu chạy Docker Desktop trên Windows không dùng `--network host`, đổi `SONAR_HOST_URL` thành `http://host.docker.internal:9000`.)*

## 4. Ghi nhận kết quả
- Ghi chỉ số Quality Gate, Bugs, Vulnerabilities, Security Hotspots, Code Smells vào `testing/reports/sprint-3/sonarqube-report.md`.
- Lưu ảnh chụp Dashboard tại `testing/evidence/sprint-3/sonarqube-dashboard.png`.

## 5. Dừng container khi xong
```powershell
docker compose -f testing/tools/sonarqube/docker-compose.sonarqube.yml down
```
