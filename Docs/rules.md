# Docs/rules.md — QUY TẮC LẬP TRÌNH, KIẾN TRÚC & VẬN HÀNH TOÀN DỰ ÁN

> **Chuẩn áp dụng:** Development Workspace Standard V2.1.2  
> **Dự án:** Board World (`com.boardworld` v1.65)  

---

## 1. Tech Stack & Phiên bản Chuẩn

- **Android / Game Client (`apps/android/`)**:
  - Ngôn ngữ: Java 11/17 & Kotlin 1.9+
  - Game Engine: **LibGDX** (`OpenGL ES 2.0`, `Scene2D`, `ExtendViewport 1080×1920`, `Box2D`, `Spine 2D Runtime`)
  - Android SDK: `compileSdk = 36`, `targetSdk = 36`, `minSdk = 24`
  - Monetization & Google Play: Google Mobile Ads Next-Gen SDK + UMP, Google Play Billing `9.1.0`, Play Asset Delivery (`pack0`), Play In-App Review & Update, Firebase Suite (`Analytics`, `RemoteConfig`, `Crashlytics`).
- **Backend / Asset & Stats Service (`Backend/`)**:
  - Ngôn ngữ: Python 3.10+ (Standard HTTP / FastAPI-compatible Service) + SQLite3 (`board_world_demo.db`) / PostgreSQL migration-ready.
- **Design & Web Prototype (`design/`)**:
  - HTML5 / CSS3 / Vanilla ES6 Interactive Prototype (chuẩn `1080×1920` viewport, sử dụng Design Tokens trong `Docs/Design/DESIGN_SYSTEM.md`).

---

## 2. Quy ước Đặt tên & Cấu trúc Thư mục (Naming & Folder Conventions)

- **Tên Class / Component**: `PascalCase` (ví dụ: `AndroidLauncher`, `LoadingScreen`, `MenuScreen`, `AnQuanScreen`, `MonopolyScreen`).
- **Tên Biến / Phương thức**: `camelCase`.
- **Tên Hằng số**: `UPPER_SNAKE_CASE`.
- **Phân tầng Package trong `apps/android/src/main/java/`**:
  - `com.mygdx`: Lớp khởi tạo `Game` chính (`b.java`), `AssetPackController.java`.
  - `com.mygdx.android`: `AndroidLauncher.java`.
  - `com.mygdx.screen.*`: `a.java` (`BaseScreen`), `BaseGameScreen.java`, `TurnGameScreen.java`, `LoadingScreen.java`, `MenuScreen.java` và 49 subpackages cho 50 mini-game.
  - `n7.*`: Platform Bridge Interfaces & No-Op Fallbacks.
  - `p7.*`: Android Native Implementations (Ads, Firebase, PAD `pack0`, Billing `pack1`, Review, Update, MainLooper Crash Guard).
  - `q7.*`: AssetLoader, AssetIndexResolver, `"fire"` EncryptedFileHandle, Sound/Music wrappers.
  - `o7.*`: Custom Scene2D UI Widgets (AnimatedImageButton, BaseModalDialog, TopDropMenuWidget, PlayerTurnCard).
  - `r7.*`: 13 Shared Modal Dialogs.
  - `s7.*`–`z7.*`, `a8.*`–`z8.*`, `a9.*`–`f9.*`: Các lớp thực thể bàn cờ, vật lý Box2D, AI Bot (`c9.b`, `y7.a`, `s7.b`), I18n (`f9.c`) và Settings (`f9.f`).

---

## 3. Quy tắc Xử lý Lỗi, Đa luồng & Bộ nhớ (Error Handling, Threading & VRAM)

1. **An toàn Luồng (Thread Safety)**:
   - Mọi thao tác thay đổi `Stage`, `Group`, `Actor`, `Texture` hoặc chuyển màn hình (`setScreen`) BẮT BUỘC thực thi trên `GLThread` thông qua `Gdx.app.postRunnable(...)` (`d3.g.f64387a.m(...)`).
   - Mọi thao tác hiển thị Android View / Quảng cáo / Billing UI BẮT BUỘC thực thi trên `UI Thread` thông qua `activity.runOnUiThread(...)`.
2. **Quản lý Bộ nhớ Đồ họa (VRAM)**:
   - Chỉ giữ thường trực `"first"` và `"menu"` trong VRAM.
   - Khi thoát bất kỳ mini-game nào về `MenuScreen`, BẮT BUỘC gọi `q7.d.i().C(gameName)` để giải phóng toàn bộ `.atlas`, `.png` và `.ogg` của mini-game đó.
3. **Không Đoán & Không Báo Cáo Bịa Đặt**:
   - Mọi tuyên bố về mã nguồn, tài nguyên hay kết quả test phải có bằng chứng kiểm chứng lặp lại được (`OBSERVED`, `INFERRED`, `NEW_DESIGN`).
   - Nếu gặp lỗi, BẮT BUỘC tra cứu `PROJECT_ERROR.md` và `ACQUIREMENTS.md` trước khi sửa.
   - Nếu vướng mắc quá 3–5 lần thử (Loop Guard), dừng lại và báo cáo `[NEED_HUMAN_INTERVENTION]`.

---

## 4. Quy tắc Bảo mật & Git

- **Cấm tuyệt đối**:
  - Không thao tác hoặc commit trực tiếp trên nhánh `main` khi chưa qua Quality Gate.
  - Không lưu đường dẫn máy tính cá nhân (`c:/Users/...`) trong code.
  - Không lưu khoá bí mật sản xuất (Production Private Keys) dạng plaintext trong repo.
  - Không sửa test hoặc xóa assertion để làm test pass giả tạo.
- **Định dạng Commit**: `[TASK-XXX][agent-name] type(scope): subject`
