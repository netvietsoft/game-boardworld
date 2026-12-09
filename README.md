# BOARD WORLD (`com.boardworld` v1.65) — RECONSTRUCTED WORKSPACE

> **Workspace Standard:** Development Workspace Standard V2.1.2 (Operationally Optimized Design / Reconstruction / Knowledge Edition)  
> **Package ID:** `com.boardworld` | **Namespace:** `com.mygdx` | **Version:** `1.65` (`165`)  
> **Target/Compile SDK:** Android 16 (API `36`) | **Min SDK:** Android 7.0 (API `24`)  
> **Core Engine:** LibGDX (OpenGL ES 2.0 + Scene2D `1080×1920` + Box2D Physics + Spine 2D Runtime)  

---

## 1. Giới thiệu Dự án

**Board World** là bộ sưu tập **50 trò chơi bàn cờ, trí tuệ, vật lý 2D và tiệc tùng kinh điển** hoạt động hoàn toàn Offline (hỗ trợ 1–4 người chơi trên cùng một thiết bị hoặc đấu với **5 hệ thống AI Bot thông minh** trong 19 trò chơi chiến thuật).

Dự án tại thư mục `CONVERT/` này được tái dựng từ mã nguồn và tài nguyên gốc tại `SOURCE/` theo chuẩn quản trị đa tác tử **Development Workspace Standard V2.1.2**, bao gồm:
- **Android Game Client (`apps/android/`)**: Toàn bộ 224 lớp nghiệp vụ lõi (`com.mygdx.*`, `n7.*`–`f9.*` gồm 2 System Screens, 50 Mini-Game Screens, 15 Modal Dialogs, 5 AI Bots, bộ giải mã header `"fire"` `q7.h`, cầu nối Ads/UMP, Billing v9.1.0, Play Asset Delivery `pack0`, Firebase, Review/Update, MainLooper Crash Guard `p7.g`) + 402 lớp lõi LibGDX/Spine/Box2D + 100% tài nguyên Base APK và **249 tệp tài nguyên dự phòng `pack0`** giúp cả 50 trò chơi vận hành mượt mà không văng ứng dụng.
- **Backend & Self-Hosted Asset/Stats Service (`Backend/`)**: Dịch vụ API & CSDL SQLite/PostgreSQL quản lý danh mục 50 trò chơi, cấu hình độ khó AI, thống kê lịch sử đấu của người chơi, và máy chủ phân phối gói mở rộng `pack0` độc lập.
- **Design Artifact & Interactive Web Prototype (`design/approved/DESIGN-0001/`)**: Đặc tả UI/UX chuẩn `1080×1920` và nguyên mẫu tương tác HTML5 tích hợp thanh lọc nhanh 50 trò chơi cùng bản chơi thử trực tiếp.

---

## 2. Tech Stack

| Tầng | Công nghệ & Phiên bản |
| :--- | :--- |
| **Mobile Client / Game Engine** | Java 11/17 + Kotlin, LibGDX (OpenGL ES 2.0, Scene2D, Box2D), Spine 2D Runtime |
| **Android SDK & Platform** | Compile/Target SDK 36 (Android 16), Min SDK 24 (Android 7.0) |
| **Monetization & Play Core** | Google Mobile Ads Next-Gen SDK + UMP, 10 Ad Mediation Networks, Google Play Billing v9.1.0 (`pack1`), Play Asset Delivery (`pack0`), Play In-App Review & Flexible Update |
| **Analytics & Cloud** | Firebase Analytics, Firebase Remote Config (`interstitial_interval_seconds = 80s`), Firebase Crashlytics |
| **Backend / Local DB** | Python 3 / FastAPI-compatible HTTP Service + SQLite3 (`board_world_demo.db`) |
| **Testing & Verification** | Python Automated Parity & Mathematical Verification Suite + JUnit/Gradle Test |

---

## 3. Hướng dẫn Cài đặt & Chạy Kiểm thử

### 3.1. Chạy Bộ Kiểm chứng Toàn diện (6 Cổng Phản Biện & Parity Test)
```powershell
python E:\Decompiler\GAME\OFFLINE\com.boardworld\CONVERT\tests\parity\run_all_verifications.py
```

### 3.2. Chạy Bộ Điều khiển Giám sát Liên tục (Always-On Watchdog)
```powershell
python E:\Decompiler\GAME\OFFLINE\com.boardworld\VAN-HANH\SOURCE\scripts\always_on_watchdog.py --once
```

### 3.3. Chạy Máy chủ Backend & Phân phối Gói `pack0` Cục bộ
```powershell
python E:\Decompiler\GAME\OFFLINE\com.boardworld\CONVERT\Backend\api\server.py --selftest
```

### 3.4. Build Android APK/AAB với Gradle
```powershell
cd E:\Decompiler\GAME\OFFLINE\com.boardworld\CONVERT\apps\android
./gradlew assembleDebug
```

---

## 4. Liên kết Tài liệu Chuẩn (Canonical Links)

- **Hiến pháp Agent**: [AGENTS.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/AGENTS.md)
- **Luật Code & Quy ước Dự án**: [Docs/rules.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/Docs/rules.md)
- **Bộ nhớ Lỗi Bền vững**: [PROJECT_ERROR.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/PROJECT_ERROR.md)
- **Tri thức Dự án Đã Chưng cất**: [ACQUIREMENTS.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/ACQUIREMENTS.md)
- **Kiến trúc Hệ thống**: [Docs/Architecture/overview.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/Docs/Architecture/overview.md)
- **Hệ thống Thiết kế (Design System)**: [Docs/Design/DESIGN_SYSTEM.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/Docs/Design/DESIGN_SYSTEM.md)
- **Quy trình Phát triển & Design Gate**: [Docs/Workflows/development.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/Docs/Workflows/development.md) | [Docs/Workflows/design.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/Docs/Workflows/design.md)
- **Chiến lược Kiểm thử & Parity Gate**: [Docs/Testing/testing-strategy.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/Docs/Testing/testing-strategy.md)
- **Cấu hình Cần Bổ sung Khi Release**: [Tasksrequiring.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/Tasksrequiring.md)
- **Theo dõi Tiến độ**: [UPDATETODOS.md](file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/CONVERT/UPDATETODOS.md)
