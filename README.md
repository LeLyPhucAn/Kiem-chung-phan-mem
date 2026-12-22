# AITasker — AI Service Marketplace & Software Testing Project

Nền tảng kết nối dịch vụ AI (*Client — Expert*) kèm không gian lưu trữ tài liệu và hiện vật kiểm thử cho học phần **Kiểm chứng phần mềm (`122040`) — ĐH GTVT TP.HCM (UTH)**.

## Kiến trúc hệ thống (Architecture)

- **Mô hình 3 lớp:** Client SPA → Backend REST API & WebSocket → SQL Server
- **Frontend:** React 19, Vite, Tailwind CSS, TanStack React Query & Zustand
- **Backend:** Java 21, Spring Boot 3.5.14 (Controller → Service → Repository → Entity)
- **Database:** Microsoft SQL Server với 26 JPA Entities (tự động ánh xạ qua Hibernate)
- **Security:** Stateless JWT + Refresh Token, BCrypt password hashing, RBAC (`CLIENT` / `EXPERT` / `ADMIN`)

## Cấu trúc dự án (Project Structure)

```text
Kiem-chung-phan-mem/
├── .github/                   # Pull Request template & CI workflows
├── app/
│   ├── backend/               # Spring Boot REST API & WebSocket
│   │   ├── src/main/java/com/aitasker/
│   │   │   ├── auth/          # Xác thực, JWT, Refresh & Reset Token
│   │   │   ├── expert/        # Hồ sơ chuyên gia, Portfolio, Service, File
│   │   │   ├── job/           # Job Marketplace & Proposal
│   │   │   ├── project/       # Project, Milestone, Delivery & Review
│   │   │   ├── payment/       # Escrow Payment, Withdrawal & Dispute
│   │   │   ├── admin/         # Quản trị, Analytics, Audit, Message & Notify
│   │   │   ├── ai/            # Tích hợp AI Assistant (Gemini) & Recommendation
│   │   │   └── security/      # Spring Security, JWT Filter & Exception
│   │   ├── src/main/resources/# Cấu hình application-dev.yml
│   │   ├── src/test/          # Bộ Unit/Slice Test (JUnit 5)
│   │   └── pom.xml
│   └── frontend/              # React SPA
│       ├── src/
│       │   ├── api/           # Axios client & API services
│       │   ├── components/    # Layout & UI components dùng chung
│       │   ├── pages/         # Public, Client, Expert, Shared & Admin
│       │   ├── router/        # Định tuyến & bảo vệ theo vai trò
│       │   └── store/         # Quản lý state (Zustand)
│       ├── .env.example
│       └── package.json
├── docs/                      # Tài liệu SRS, hướng dẫn cài đặt & sơ đồ UML/ERD
└── testing/                   # Test Plan, Test Cases, Postman, Bug Reports & Reports
```

## Công nghệ sử dụng (Tech Stack)

### Frontend
- React 19 + Vite 8
- Tailwind CSS 3 + Lucide React
- TanStack React Query + Zustand
- Axios + `@stomp/stompjs` / `sockjs-client` (WebSocket)
- Oxlint (kiểm tra tĩnh mã nguồn)

### Backend
- Java 21 + Spring Boot 3.5.14
- Spring Web, Data JPA, Security, Validation, WebSocket, Mail, Actuator
- JJWT (`0.12.6`) cho Access/Refresh Token
- Springdoc OpenAPI / Swagger UI
- JUnit 5 & Spring Security Test

### Database & Tích hợp ngoài
- Microsoft SQL Server 2019/2022 (`mssql-jdbc`), 26 bảng nghiệp vụ
- Google Gemini API (`AI_ENABLED=false` mặc định khi chạy local)
- Dev Mail Fallback (in email & `resetToken` ra console khi chưa cấu hình SMTP)
- Local File Upload (`uploads/`, tối đa `10MB`/file)

## Hướng dẫn cài đặt (Getting Started)

### Yêu cầu môi trường
- Java JDK 21
- Microsoft SQL Server 2019/2022 (TCP/IP port `1433`, Mixed Mode Authentication, tài khoản `sa`)
- Node.js 18+ (khuyến nghị Node.js 20)
- Git & Postman

### Các bước chạy local (Windows PowerShell)

1. **Clone repository**
   ```powershell
   git clone https://github.com/LeLyPhucAn/Kiem-chung-phan-mem.git
   cd Kiem-chung-phan-mem
   ```

2. **Tạo cơ sở dữ liệu trên SQL Server (SSMS)**
   ```sql
   CREATE DATABASE AITasker;
   ```
   *(Spring Boot ở profile `dev` dùng `hibernate.ddl-auto=update`, các bảng sẽ tự tạo khi khởi chạy Backend lần đầu.)*

3. **Chạy Backend (cổng `8080`)**
   ```powershell
   cd app\backend
   $env:DB_PASSWORD="MAT_KHAU_SA_CUA_BAN"   # Bỏ qua nếu mật khẩu sa là Aa123456
   .\mvnw.cmd spring-boot:run
   ```

4. **Chạy Frontend (cổng `5173`)** *(mở cửa sổ PowerShell mới)*
   ```powershell
   cd app\frontend
   Copy-Item .env.example .env
   npm.cmd install
   npm.cmd run dev
   ```

- **Frontend:** `http://localhost:5173`
- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **Health Check:** `http://localhost:8080/actuator/health`
- **Tài khoản Admin mặc định:** `admin@aitasker.com` / `Admin@123` *(chi tiết xử lý lỗi xem tại [docs/SETUP.md](docs/SETUP.md))*

## Tài liệu API (API Documentation)

Backend cung cấp **98 REST APIs** (30 REST Controllers) và **1 WebSocket** (`/app/chat.send`), chia thành 6 nhóm chức năng chính:

- **Flow 1 — Auth, Token & User:** đăng ký, đăng nhập, refresh/revoke token, quên/đặt lại mật khẩu, hồ sơ cá nhân (`/api/auth/**`, `/api/users/me`)
- **Flow 2 — Expert, Service & Review:** hồ sơ chuyên gia, portfolio, gói dịch vụ, đánh giá hai chiều (`/api/experts/**`, `/api/services/**`, `/api/reviews/**`)
- **Flow 3 — Job, Proposal & AI:** đăng việc, tìm kiếm, gửi đề xuất, trợ lý AI & gợi ý (`/api/jobs/**`, `/api/proposals/**`, `/api/ai/**`, `/api/recommendations/**`)
- **Flow 4 — Project, Milestone & File:** vòng đời dự án, cột mốc, bàn giao sản phẩm, tải tệp (`/api/projects/**`, `/api/milestones/**`, `/api/deliveries/**`, `/api/files/**`)
- **Flow 5 — Payment, Withdrawal & Dispute:** ký quỹ Escrow (nạp/giải ngân/hoàn tiền), rút thu nhập, tranh chấp (`/api/payments/**`, `/api/withdrawals/**`, `/api/disputes/**`)
- **Flow 6 — Admin, Analytics, Chat & Notify:** quản trị hệ thống, thống kê, audit log, tin nhắn & thông báo (`/api/admin/**`, `/api/messages/**`, `/api/notifications/**`)

Xem bộ Collection Postman tại [testing/postman/aitasker.postman_collection.json](testing/postman/aitasker.postman_collection.json) và đặc tả chi tiết tại [docs/SRS.md](docs/SRS.md).

## Tính năng giao diện (Frontend Features)

- **Public:** Trang giới thiệu, Đăng nhập, Đăng ký (`CLIENT`/`EXPERT`), Quên & Đặt lại mật khẩu
- **Client:** Dashboard, Quản lý Job Marketplace, Lịch sử giao dịch Escrow, Cài đặt
- **Expert:** Dashboard, Tìm việc & gửi Proposal, Hồ sơ chuyên gia/Portfolio, Rút thu nhập
- **Shared Workspace:** Chi tiết bài toán, Danh sách dự án, Không gian làm việc (Milestone, Delivery, File, Chat realtime)
- **Admin:** Dashboard, Quản lý người dùng, Quản lý Marketplace, Xử lý tranh chấp, Thống kê & Nhật ký kiểm toán

## Bảo mật (Security)

- Xác thực Stateless JWT kèm cơ chế Refresh Token & thu hồi phiên
- Phân quyền RBAC 3 vai trò (`CLIENT`, `EXPERT`, `ADMIN`) trên cả Backend và Frontend
- Mã hóa mật khẩu bằng BCrypt (`PasswordEncoder`)
- Kiểm tra dữ liệu đầu vào bằng Jakarta Validation (`@NotBlank`, `@Size`, `@Min`, `@DecimalMin`)
- Cấu hình CORS, giới hạn dung lượng tệp tải lên (`10MB`) và ghi nhận Audit Log

## Không gian Kiểm chứng Phần mềm (QA & Testing)

- Thực hiện kiểm thử theo mô hình **Spiral Model (9 tuần)** kết hợp quản lý công việc trên **Jira** và **GitHub Pull Request**
- Lưu trữ tài liệu phân tích & thiết kế tại [docs/README.md](docs/README.md) (`SRS.md`, `SETUP.md`, sơ đồ UML/ERD)
- Lưu trữ hiện vật kiểm thử tại [testing/README.md](testing/README.md) (`test-plan/`, `test-cases/`, `postman/`, `bug-reports/`, `evidence/`, `reports/`)

## Lưu ý phát triển (Development Notes)

- Không commit tệp `.env`, mật khẩu database thật hoặc API key lên Git
- Trên Windows PowerShell luôn dùng `npm.cmd` và `.\mvnw.cmd`
- Mặc định `AI_ENABLED=false` (2 API `/api/ai/*` trả `503`) và email ở môi trường `dev` ghi ra console Backend
- Backend chạy trên cổng `8080`, Frontend chạy trên cổng `5173`

## Định hướng mở rộng (Future Enhancements)

- Tích hợp đầy đủ CI/CD (GitHub Actions, Newman CLI, JaCoCo Coverage)
- Bổ sung kiểm thử tự động End-to-End (Playwright) và kiểm thử hiệu năng
- Chuyển lưu trữ tệp sang Cloud Storage và tích hợp cổng thanh toán thực tế
- Đóng gói triển khai đồng bộ bằng Docker Compose

## Giấy phép (License)

Dự án phục vụ mục đích học tập và thực hành học phần **Kiểm chứng phần mềm** tại Trường Đại học Giao thông Vận tải TP.HCM (UTH).
