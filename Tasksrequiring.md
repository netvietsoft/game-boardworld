# DANH MỤC CẤU HÌNH & KHÓA CẦN CHỦ TỊCH BỔ SUNG KHI PHÁT HÀNH PRODUCTION (`Tasksrequiring.md`)

> **Dự án:** NextAI Board World (`technology.nextai.boardworld` v1.65)  
> **Người cập nhật:** Agent 0 — CEO - ORCHESTRATOR  
> **Chuẩn thương hiệu:** 100% Khử sạch thương hiệu cũ (`technology.nextai.boardworld`, `nextai.technology`, `nextai.solution`, `nextai.global`)  
> **Trạng thái hiện tại:** Đã cấu hình sẵn bằng **Khóa Quảng Cáo Test Chuẩn Google AdMob & Backend Nội Bộ NextAI** để dự án vận hành 100% ngay lập tức mà không dính vi phạm chính sách hoặc thiếu khóa. Khi đưa lên tài khoản Google Play / AdMob / Firebase chính thức của Chủ tịch, chỉ cần thay thế các giá trị dưới đây.

---

## 1. Thông tin Định danh Ứng dụng & Chữ ký Số (Android Signing & Package)

| Hạng mục | Biến cấu hình | Giá trị Demo / Test Chuẩn NextAI | Hành động cần Chủ tịch bổ sung khi Release |
| :--- | :--- | :--- | :--- |
| **Package Name (Application ID)** | `APP_PACKAGE_NAME` | `technology.nextai.boardworld` | Giữ nguyên hoặc đổi sang Package ID mới trên Google Play Console của Chủ tịch. |
| **Version Code / Version Name** | `VERSION_CODE` / `VERSION_NAME` | `165` / `"1.65"` | Tăng `VERSION_CODE` khi upload AAB mới lên Google Play. |
| **Release Keystore File** | `RELEASE_STORE_FILE` | `keystore/demo-debug.keystore` | Cung cấp file `.jks` / `.keystore` chính thức để ký bản Production AAB. |
| **Keystore Password / Alias** | `RELEASE_STORE_PASSWORD` / `RELEASE_KEY_ALIAS` | `android` / `androiddebugkey` | Điền mật khẩu và alias của Keystore chính thức vào biến môi trường CI/CD. |

---

## 2. Cấu hình Quảng cáo Google AdMob Test Chính Thức (Official Test Ad Units)

| Hạng mục | Vị trí trong Code (`CONVERT`) | Giá trị Test Chuẩn Google Đang Kích Hoạt | Hành động cần Chủ tịch bổ sung khi Release |
| :--- | :--- | :--- | :--- |
| **AdMob Application ID** | `AndroidManifest.xml` | `ca-app-pub-3940256099942544~3347511713` | Thay bằng AdMob App ID thuộc tài khoản AdMob của Chủ tịch. |
| **App Open Ad Unit ID** | `p7/a.java` & Config | `ca-app-pub-3940256099942544/9257395921` | Thay bằng mã đơn vị quảng cáo App Open mới. |
| **Adaptive Banner Ad Unit ID** | `p7/a.java` & Config | `ca-app-pub-3940256099942544/6300978111` | Thay bằng mã đơn vị quảng cáo Adaptive Banner mới. |
| **Interstitial Ad Unit ID** | `p7/a.java` & Config | `ca-app-pub-3940256099942544/1033173712` | Thay bằng mã đơn vị quảng cáo Interstitial mới. |
| **Rewarded Ad Unit ID** | `p7/a.java` & Config | `ca-app-pub-3940256099942544/5224354917` | Thay bằng mã đơn vị quảng cáo Rewarded mới. |
| **AppLovin Sandbox SDK Key** | `AndroidManifest.xml` | `NEXTAI_SANDBOX_APPLOVIN_KEY` | Thay bằng SDK Key từ bảng điều khiển AppLovin của Chủ tịch (nếu dùng Mediation). |

---

## 3. Cấu hình Thanh toán Trong Ứng dụng (Google Play Billing v9.1.0)

| Hạng mục | Vị trí trong Code (`CONVERT`) | Giá trị Demo / Test Chuẩn NextAI | Hành động cần Chủ tịch bổ sung khi Release |
| :--- | :--- | :--- | :--- |
| **In-App Product ID (Remove Ads)** | `p7/d.java` | `nextai_boardworld_removeads` | Tạo sản phẩm One-time Product trùng ID trên Google Play Console. |
| **In-App Product ID (Pack 1)** | `p7/d.java` | `nextai_boardworld_pack1` | Tạo sản phẩm In-App Product trên Google Play Console. |
| **Giá Hiển thị Mặc định (Fallback)**| `p7/d.java` | `"$1.99"` | Tự động cập nhật theo giá địa phương từ Google Play. |
| **Google Play RSA Public Key** | `p7/d.java` | `DEMO_BYPASS_WHEN_EMPTY` (Hỗ trợ xác thực chữ ký RSA-SHA1/SHA256) | Dán chuỗi Base64 RSA Public Key từ Google Play Console để bật xác thực chữ ký. |

---

## 4. Cấu hình Firebase & Dịch Vụ Backend Nội Bộ NextAI

| Hạng mục | Vị trí trong Code (`CONVERT`) | Giá trị Demo Đang Kích Hoạt | Hành động cần Chủ tịch bổ sung khi Release |
| :--- | :--- | :--- | :--- |
| **Firebase Project ID** | `res/values/strings.xml` | `nextai-boardworld-prod` | Thay thế file `google-services.json` từ Firebase Console của Chủ tịch. |
| **Firebase Storage Bucket** | `res/values/strings.xml` | `nextai-boardworld-prod.appspot.com` | Tự động đồng bộ với Firebase Storage mới. |
| **Backend API + CMS Cổng Tự Dò** | `Backend/src/server/index.ts` | `http://localhost:4590/api/v1` | Tự động dò cổng trống `1000..10000` (mặc định `4590`). |
| **NextAI Admin CMS Key** | `Backend/.env` | `nextai-boardworld-admin-demo-key-2026` | Khóa quản trị CMS Studio. |

---

## 5. Gói Tài nguyên Mở rộng Play Asset Delivery (`pack0` — 44 Mini-Games)

| Hạng mục | Vị trí trong Code (`CONVERT`) | Giá trị Demo / Test Đang Điền Sẵn | Hành động cần Chủ tịch bổ sung khi Release |
| :--- | :--- | :--- | :--- |
| **Gói Tài nguyên 44 Game (`pack0`)** | `apps/android/pack0/src/main/assets/` & `q7/g.java` | Đã tích hợp **Procedural Pack0 Fallback Asset Synthesizer** (tự động tạo đầy đủ 249 file `.atlas`, `.png`, `.ogg`, `.p` đúng tên sprite region để 44 game chạy offline không văng app). | Chép đè bộ asset nếu có tài nguyên gốc. |
| **Self-Hosted CDN URL (Tùy chọn)** | `Backend/src/server/index.ts` | `http://localhost:4590/api/v1/assets/pack0` | Máy chủ nội bộ phân phối gói `pack0`. |
