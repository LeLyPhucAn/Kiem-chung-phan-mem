# Tài liệu & hiện vật kiểm thử (testing)

Thư mục này lưu trữ toàn bộ sản phẩm kiểm thử của nhóm theo từng hạng mục:

- `test-plan/` — Kế hoạch kiểm thử tổng thể (Test Plan), `smoke-test-plan.md`, `screen-flow.md` (sơ đồ 27 route / 23 component), `client-server-testing-guide.md`.
- `test-cases/` — Danh sách Test Cases (Excel/Markdown/CSV) theo từng module & kỹ thuật thiết kế test.
- `postman/` — Bộ Postman Collection & Environment (`AITasker-Local`), kèm `postman/data/` (6 Data File `.json` & hướng dẫn Newman / VS Code Extension miễn phí).
- `bug-reports/` — Danh sách lỗi (`known-issues.md`: `KI-01`..`KI-37`) và báo cáo lỗi chi tiết.
- `evidence/` — Ảnh chụp màn hình, log Backend/Frontend, minh chứng chạy test (`evidence/sprint-3/`).
- `reports/` — Báo cáo tổng hợp cộng dồn (`progress-summary.md`) và báo cáo từng Sprint (`ring-1/`, `ring-2/`, `sprint-3/` gồm `README.md` hướng dẫn nhanh, 6 báo cáo Flow, `sonarqube-report.md`, `weekly-meeting-s3.md`, `sprint3-summary.md`).
- `tools/sonarqube/` — Cấu hình Docker Compose & hướng dẫn chạy SonarQube local (`sonar-project.properties` ở gốc repo).
- `e2e-codecept/` — Khung kiểm thử E2E bằng CodeceptJS + Playwright (tách biệt khỏi `app/`).
