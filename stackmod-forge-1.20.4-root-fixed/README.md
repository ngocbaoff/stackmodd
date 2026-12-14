# Mega Stack & Green Hat (Forge 1.20.4)

Dự án đã được bổ sung cấu hình Gradle và GitHub Actions để build trực tuyến.

## Build bằng GitHub Actions

1. Tạo repository GitHub mới.
2. Giải nén ZIP này và tải **toàn bộ nội dung bên trong thư mục `stackmod`** lên thư mục gốc của repository (phải thấy `build.gradle`, `settings.gradle`, `gradle.properties`, `src/` và `.github/`).
3. Vào tab **Actions**. Nếu GitHub yêu cầu, chọn bật workflow.
4. Chọn workflow **Build Minecraft Forge Mod** rồi nhấn **Run workflow**. Workflow cũng tự chạy khi push lên nhánh `main` hoặc `master`.
5. Khi chạy xong, mở lần chạy đó và tải Artifact `stackmod-forge-1.20.4` ở cuối trang.

File JAR được tạo trong `build/libs/` và dùng cho Minecraft Forge 1.20.4. Client và server cần cài cùng mod.

## Build local (tùy chọn)

Cần Java 17 và Gradle 8.8; chạy `gradle build`.
