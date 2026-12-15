# Kiểm Chứng Phần Mềm — AITasker (`SU26SWP07`)

Repository lưu trữ mã nguồn đối tượng kiểm thử (**SUT — AITasker**), tài liệu đặc tả/cài đặt và toàn bộ hiện vật kiểm thử cho môn **Kiểm chứng phần mềm**.

## Cấu trúc thư mục

```text
Kiem-chung-phan-mem/
├── app/                   # Mã nguồn hệ thống AITasker (SUT)
│   ├── backend/           # Java 21 + Spring Boot 3.5.14 + SQL Server + WebSocket + Swagger
│   └── frontend/          # React + Vite + Tailwind CSS
├── docs/                  # Tài liệu dự án (SRS, hướng dẫn cài đặt, tổng quan hệ thống)
└── testing/               # Hiện vật kiểm thử (Test Plan, Test Cases, Postman, Bug Reports, Evidence)
```

## Tài liệu nhanh

- [docs/README.md](docs/README.md) — Danh mục tài liệu dự án (`SETUP.md`, `SRS.md`, `system-overview.md`)
- [testing/README.md](testing/README.md) — Danh mục hiện vật kiểm thử (`test-plan/`, `test-cases/`, `postman/`, `bug-reports/`, `evidence/`)
