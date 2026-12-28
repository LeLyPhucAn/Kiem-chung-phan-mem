# Sơ Đồ Luồng Màn Hình (Screen Flow) — AITasker Web SPA

Tài liệu đối chiếu trực tiếp với `app/frontend/src/App.jsx` và `app/frontend/src/router/guards.jsx`, làm cơ sở thiết kế kiểm thử theo từng tuần (`Public` · `Client` · `Expert` · `Admin`).

- **Người phụ trách hoàn thiện / rà soát (Sprint 3):** Lê Lý Phúc An *(Leader)*
- **Trạng thái:** `[x] Đã rà soát hoàn thiện (đối chiếu đủ 27 Route / 23 page component từ App.jsx)`

---

## 1. Sơ đồ tổng quan luồng màn hình (Mermaid)

```mermaid
flowchart LR
    subgraph PUBLIC["Public (GuestRoute / PublicLayout)"]
        P_HOME["/ (LandingPage)"]
        P_LOGIN["/login (LoginPage)"]
        P_REG["/register (RegisterPage)"]
        P_FORGOT["/forgot-password"]
        P_RESET["/reset-password"]
    end

    REDIRECT["/app (RoleRedirect)"]

    subgraph CLIENT["Client (RoleRoute: CLIENT)"]
        C_DASH["/client/dashboard"]
        C_JOBS["/client/jobs"]
        C_JOB_D["/client/jobs/:id"]
        C_PROJ["/client/projects"]
        C_WS["/client/projects/:id"]
        C_TX["/client/transactions"]
        C_SET["/client/settings"]
    end

    subgraph EXPERT["Expert (RoleRoute: EXPERT)"]
        E_DASH["/expert/dashboard"]
        E_PROF["/expert/profile"]
        E_JOBS["/expert/browse-jobs"]
        E_JOB_D["/expert/jobs/:id"]
        E_PROJ["/expert/projects"]
        E_WS["/expert/projects/:id"]
        E_EARN["/expert/earnings"]
        E_SET["/expert/settings"]
    end

    subgraph ADMIN["Admin (RoleRoute: ADMIN)"]
        A_DASH["/admin/dashboard"]
        A_USERS["/admin/users"]
        A_MKT["/admin/marketplace"]
        A_DISP["/admin/disputes"]
        A_ANA["/admin/analytics"]
        A_AUDIT["/admin/audit-logs"]
    end

    P_HOME --> P_LOGIN
    P_HOME --> P_REG
    P_LOGIN --> P_FORGOT --> P_RESET --> P_LOGIN
    P_LOGIN --> REDIRECT
    P_REG --> P_LOGIN

    REDIRECT -->|"CLIENT"| C_DASH
    REDIRECT -->|"EXPERT"| E_DASH
    REDIRECT -->|"ADMIN"| A_DASH

    C_DASH --> C_JOBS --> C_JOB_D --> C_PROJ --> C_WS
    C_DASH --> C_TX
    C_DASH --> C_SET

    E_DASH --> E_PROF
    E_DASH --> E_JOBS --> E_JOB_D --> E_PROJ --> E_WS
    E_DASH --> E_EARN
    E_DASH --> E_SET

    A_DASH --> A_USERS
    A_DASH --> A_MKT
    A_DASH --> A_DISP
    A_DASH --> A_ANA
    A_DASH --> A_AUDIT
```

---

## 2. Danh mục đầy đủ 26 route / 23 component màn hình

| Nhóm | Route | Guard | Component (`app/frontend/src/pages/...`) | Flow API liên quan |
| :-: | :--- | :--- | :--- | :-: |
| Public | `/` | `PublicLayout` | `public/LandingPage.jsx` | Flow 2 |
| Public | `/login` | `GuestRoute` | `public/LoginPage.jsx` | Flow 1 |
| Public | `/register` | `GuestRoute` | `public/RegisterPage.jsx` | Flow 1 |
| Public | `/forgot-password` | `GuestRoute` | `public/ForgotPasswordPage.jsx` | Flow 1 |
| Public | `/reset-password` | `GuestRoute` | `public/ResetPasswordPage.jsx` | Flow 1 |
| Shared | `/app` | `ProtectedRoute` | `RoleRedirect` *(trong `App.jsx`)* | Flow 1 |
| Client | `/client/dashboard` | `RoleRoute(CLIENT)` | `client/Dashboard.jsx` | Flow 3, 4, 6 |
| Client | `/client/jobs` | `RoleRoute(CLIENT)` | `client/JobMarketplace.jsx` | Flow 3 |
| Client | `/client/jobs/:id` | `RoleRoute(CLIENT)` | `shared/JobDetail.jsx` | Flow 3 |
| Client | `/client/projects` | `RoleRoute(CLIENT)` | `shared/ProjectList.jsx` | Flow 4 |
| Client | `/client/projects/:id` | `RoleRoute(CLIENT)` | `shared/ProjectWorkspace.jsx` | Flow 4, 5, 6 |
| Client | `/client/transactions` | `RoleRoute(CLIENT)` | `client/Transactions.jsx` | Flow 5 |
| Client | `/client/settings` | `RoleRoute(CLIENT)` | `client/Settings.jsx` | Flow 1 |
| Expert | `/expert/dashboard` | `RoleRoute(EXPERT)` | `expert/Dashboard.jsx` | Flow 2, 4, 6 |
| Expert | `/expert/profile` | `RoleRoute(EXPERT)` | `expert/ExpertProfile.jsx` | Flow 2 |
| Expert | `/expert/browse-jobs` | `RoleRoute(EXPERT)` | `expert/BrowseJobs.jsx` | Flow 3 |
| Expert | `/expert/jobs/:id` | `RoleRoute(EXPERT)` | `shared/JobDetail.jsx` | Flow 3 |
| Expert | `/expert/projects` | `RoleRoute(EXPERT)` | `shared/ProjectList.jsx` | Flow 4 |
| Expert | `/expert/projects/:id` | `RoleRoute(EXPERT)` | `shared/ProjectWorkspace.jsx` | Flow 4, 5, 6 |
| Expert | `/expert/earnings` | `RoleRoute(EXPERT)` | `expert/WithdrawEarnings.jsx` | Flow 5 |
| Expert | `/expert/settings` | `RoleRoute(EXPERT)` | `expert/Settings.jsx` | Flow 1 |
| Admin | `/admin/dashboard` | `RoleRoute(ADMIN)` | `admin/Dashboard.jsx` | Flow 6 |
| Admin | `/admin/users` | `RoleRoute(ADMIN)` | `admin/UserManagement.jsx` | Flow 1, 6 |
| Admin | `/admin/marketplace` | `RoleRoute(ADMIN)` | `admin/MarketplaceManagement.jsx` | Flow 2, 3, 6 |
| Admin | `/admin/disputes` | `RoleRoute(ADMIN)` | `admin/DisputeManagement.jsx` | Flow 5 |
| Admin | `/admin/analytics` | `RoleRoute(ADMIN)` | `admin/AnalyticsReports.jsx` | Flow 6 |
| Admin | `/admin/audit-logs` | `RoleRoute(ADMIN)` | `admin/AuditLogs.jsx` | Flow 6 |

*(Ghi chú: Tổng cộng 27 `<Route>` tính cả `/app` và dùng lại 3 component shared `JobDetail`, `ProjectList`, `ProjectWorkspace` → 23 file page.)*

---

## 3. Liên kết Screen Flow với kế hoạch kiểm thử theo Sprint

- **Sprint 3:** Xác minh lại toàn bộ API nền phía sau 6 Flow (Postman + Data File `.json`) và smoke test 2 màn hình đầu vào (`/`, `/login`) bằng CodeceptJS.
- **Sprint 4+:** Dùng sơ đồ trên để chọn màn hình thiết kế Test Case Black-box, kịch bản E2E CodeceptJS và kiểm tra phân quyền guard (`GuestRoute`, `RoleRoute`).
