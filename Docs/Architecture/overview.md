# BÁO CÁO PHÂN TÍCH KỸ THUẬT & DỊCH NGƯỢC TOÀN DIỆN: BOARD WORLD (`com.boardworld` v1.65)

> **Tài liệu Phân tích Kiến trúc, Logic Gameplay, AI, Đồ họa OpenGL/LibGDX, Monetization & Bảo mật**  
> **Đối tượng phân tích:** `Board_World` (`E:\Decompiler\GAME\OFFLINE\Board_World\Decompiled`)  
> **Package ID:** `com.boardworld` | **Version:** `1.65` (VersionCode `165`)  
> **Target/Compile SDK:** Android 16 (API `36`) | **Min SDK:** Android 7.0 (API `24`)  
> **Engine cốt lõi:** LibGDX (OpenGL ES 2.0 + Box2D + Spine 2D Runtime)  

---

## MỤC LỤC (20 HẠNG MỤC PHÂN TÍCH)
1. [Cấu trúc Tổng thể Dự án & Phân bổ DEX](#1-cấu-trúc-tổng-thể-dự-án--phân-bổ-dex)
2. [Phân tích Chi tiết `AndroidManifest.xml`](#2-phân-tích-chi-tiết-androidmanifestxml)
3. [Kiến trúc Ứng dụng, Vòng đời (Lifecycle) & Luồng Khởi chạy](#3-kiến-trúc-ứng-dụng-vòng-đời-lifecycle--luồng-khởi-chạy)
4. [Danh sách Toàn bộ Màn hình (Screens), Dialogs & Sơ đồ Điều hướng](#4-danh-sách-toàn-bộ-màn-hình-screens-dialogs--sơ-đồ-điều-hướng)
5. [Thiết kế Giao diện (Scene2D UI), Hệ tọa độ & Animation](#5-thiết-kế-giao-diện-scene2d-ui-hệ-tọa-độ--animation)
6. [Logic Nghiệp vụ Cốt lõi, Luật chơi 50 Mini-Game & Thuật toán AI](#6-logic-nghiệp-vụ-cốt-lõi-luật-chơi-50-mini-game--thuật-toán-ai)
7. [Quản lý Trạng thái (State Management) & Lưu trữ Dữ liệu Cục bộ](#7-quản-lý-trạng-thái-state-management--lưu-trữ-dữ-liệu-cục-bộ)
8. [Mạng, Kết nối, Play Asset Delivery (PAD) & Firebase Remote Config](#8-mạng-kết-nối-play-asset-delivery-pad--firebase-remote-config)
9. [Quảng cáo (Ads), Hệ thống Mediation (10 Ad Networks) & Tracking](#9-quảng-cáo-ads-hệ-thống-mediation-10-ad-networks--tracking)
10. [Thanh toán Trong Ứng dụng (Google Play Billing v9.1.0) & Logic Paywall](#10-thanh-toán-trong-ứng-dụng-google-play-billing-v910--logic-paywall)
11. [Đa ngôn ngữ (Localization - 11 Ngôn ngữ) & Cấu hình](#11-đa-ngôn-ngữ-localization---11-ngôn-ngữ--cấu-hình)
12. [Đồ họa, Texture Atlas, Spine 2D, Box2D, Âm thanh & Cơ chế Mã hóa `"fire"`](#12-đồ-họa-texture-atlas-spine-2d-box2d-âm-thanh--cơ-chế-mã-hóa-fire)
13. [Thư viện Bên thứ ba (Third-Party SDKs) & Phụ thuộc](#13-thư-viện-bên-thứ-ba-third-party-sdks--phụ-thuộc)
14. [Xử lý Đa luồng (Threading), Bất đồng bộ & Bảo vệ Crash Loop](#14-xử-lý-đa-luồng-threading-bất-đồng-bộ--bảo-vệ-crash-loop)
15. [Cơ chế Bảo mật, Chống Dịch ngược (R8/ProGuard) & Obfuscation](#15-cơ-chế-bảo-mật-chống-dịch-ngược-r8proguard--obfuscation)
16. [Phát hiện Mã thừa (Dead Code), Debug Logs & Dấu vết Nhà phát triển](#16-phát-hiện-mã-thừa-dead-code-debug-logs--dấu-vết-nhà-phát-triển)
17. [Tương thích Thiết bị, Màn hình & Quản lý Bộ nhớ (Memory/VRAM)](#17-tương-thích-thiết-bị-màn-hình--quản-lý-bộ-nhớ-memoryvram)
18. [Luồng Dữ liệu Tổng thể (End-to-End Data Flow)](#18-luồng-dữ-liệu-tổng-thể-end-to-end-data-flow)
19. [Đánh giá Bảo mật (Security Audit) & Điểm yếu Kiểm tra Cục bộ](#19-đánh-giá-bảo-mật-security-audit--điểm-yếu-kiểm-tra-cục-bộ)
20. [Tổng kết, Đánh giá Chất lượng Mã nguồn & Đề xuất Cải tiến](#20-tổng-kết-đánh-giá-chất-lượng-mã-nguồn--đề-xuất-cải-tiến)

---

## 1. Cấu trúc Tổng thể Dự án & Phân bổ DEX

### 1.1. Thông tin Nhận diện & Quy mô Mã nguồn
Từ kết quả dịch ngược tại `E:\Decompiler\GAME\OFFLINE\Board_World\Decompiled\scan_summary.json` và `AndroidManifest.xml`:

| Thuộc tính | Giá trị chi tiết |
| :--- | :--- |
| **Tên ứng dụng** | `Board World` (`@string/app_name`) |
| **Package Name** | `com.boardworld` |
| **Namespace Mã nguồn Chính** | `com.mygdx` (`com.mygdx.android`, `com.mygdx.screen.*`) |
| **Version Name / Code** | `1.65` / `165` |
| **Compile SDK / Target SDK** | `36` (Android 16 - `android:compileSdkVersionCodename="16"`) |
| **Min SDK** | `24` (Android 7.0 Nougat) |
| **Tổng số file DEX** | **6 file** (`classes.dex` đến `classes6.dex`) |
| **Tổng số file Java đã dịch ngược** | **16.578 file** (JADX 1.5.5, 0 lỗi decompile, 24 warnings nhỏ ở thư viện bên thứ ba) |
| **Định dạng phân phối gốc** | Android App Bundle (AAB) chia tách (`com.android.vending.splits`, `com.android.stamp.type=STAMP_TYPE_DISTRIBUTION_APK`) |
| **Gói Tài nguyên Mở rộng (PAD)** | Google Play Asset Delivery pack `"pack0"` (chứa tài nguyên của 44/50 mini-game) |
| **Dự án Firebase liên kết** | Project ID: `zenboardworldgoh` / Bucket: `zenboardworldgoh.appspot.com` / Sender ID: `405036351446` |

### 1.2. Phân bổ Chi tiết theo từng File DEX
Ứng dụng sử dụng MultiDex với 6 tệp `.dex`, trong đó toàn bộ mã nguồn nghiệp vụ của trò chơi nằm tập trung trong **`classes5.dex`**:

| Tệp DEX | Nội dung & Các Package chính | Vai trò trong kiến trúc |
| :--- | :--- | :--- |
| `classes.dex` | `android.support.*`, `androidx.*`, `com.android.billingclient.*` (v9.1.0), `com.applovin.*` | Thư viện nền tảng AndroidX, Google Play Billing, AppLovin MAX SDK |
| `classes2.dex` | `com.badlogic.gdx.*` (Core), `com.bytedance.adsdk.*`, `com.bytedance.sdk.component.*` | Một phần LibGDX Core và ByteDance Pangle Ad SDK (Core/UGen/Lottie) |
| `classes3.dex` | `com.bytedance.sdk.openadsdk.*`, `com.esotericsoftware.spine.*`, `com.facebook.ads.*`, `com.fyber.*`, `com.google.ads.*`, `com.google.android.gms.*`, `com.google.android.libraries.ads.mobile.sdk.*`, `com.google.android.play.core.*`, `com.google.android.ump.*` | ByteDance OpenAdSDK, Spine 2D Runtime, Facebook Audience Network, Fyber/DTExchange, Google Play Services, Google Mobile Ads Next-Gen SDK, Play Asset Delivery, Google UMP |
| `classes4.dex` | `com.google.common.*`, `com.google.firebase.*`, `com.inmobi.*`, `com.ironsource.*` (part 1) | Guava, Firebase (Analytics, Crashlytics, Remote Config, Installations), InMobi SDK, IronSource SDK |
| **`classes5.dex`** | **`com.mygdx.*`**, **`n7.*`**, **`o7.*`**, **`p7.*`**, **`q7.*`**, **`r7.*`**, **`s7.*`–`z7.*`**, **`a8.*`–`z8.*`**, **`a9.*`–`f9.*`**, `com.ironsource.*` (part 2), `com.mbridge.msdk.*`, `com.tiktok.*` | **100% Mã nguồn chính của game Board World** (Launcher, Core Engine, 50 Game Screens, AI Bots, Asset Encryption, UI Dialogs, Platform Bridges) + Mintegral (MBridge) & TikTok Business SDK |
| `classes6.dex` | `com.unity3d.*`, `com.vungle.*`, `kotlin.*`, `kotlinx.*`, `okhttp3.*`, `okio.*`, `org.chromium.*` | Unity Ads, Vungle (Liftoff) SDK, Kotlin Runtime/Coroutines, OkHttp/Okio |

### 1.3. Bản đồ Thư mục & Các Package Nghiệp vụ (Sau khi Giải mã Obfuscation)
Mặc dù APK đã được rút gọn tên bằng R8/ProGuard, các class màn hình (`com.mygdx.screen.*`) và tên phương thức interface vẫn được giữ nguyên hoặc dễ dàng truy vết 100%. Dưới đây là bảng ánh xạ chính xác các package đã bị làm rối trong `classes5.dex`:

```
com.mygdx
├── android/
│   └── AndroidLauncher.java       # Activity chính kế thừa LibGDX AndroidApplication (kết nối Ads, Billing, PAD, Firebase)
├── screen/
│   ├── a.java                     # BaseScreen: Lớp cơ sở của mọi màn hình (Viewport 1080x1920, Stage, TopBar, DropMenu, Sound)
│   ├── BaseGameScreen.java        # Lớp cơ sở của màn hình mini-game (Nút Home, Help, Pause, Chọn số người chơi, Bàn cờ)
│   ├── TurnGameScreen.java        # Lớp cơ sở của game theo lượt có bộ đếm giờ (Timer turn 10s, chuyển lượt tự động)
│   ├── LoadingScreen.java         # Màn hình Splash/Loading đầu tiên (Spine Logo animation + thanh tiến trình nạp menu0.atlas)
│   ├── MenuScreen.java            # Màn hình sảnh chính: Lưới 25x2 (50 mini-game), cuộn kệ gỗ, tải PAD pack0, nút NoAds/MoreGames
│   └── [49 subpackages]           # 50 màn hình mini-game (anquan, backgammon, battleship, ..., woodenmemory)
├── AssetPackController.java       # Interface điều khiển gói tài nguyên mở rộng (Play Asset Delivery)
├── a.java                         # Dummy AssetPackController (luôn trả về isPackReady = true cho bản Desktop/Test)
└── b.java                         # Main Game Class (kế thừa com.badlogic.gdx.a / Game): Quản lý Screen chuyển cảnh & các Bridge

n7.* (Platform Bridge Interfaces & Dummy Implementations)
├── a.java (AdController)          & f.java (NoOp AdController)
├── b.java (AnalyticsController)   & g.java (NoOp AnalyticsController)
├── c.java (BillingController)     & h.java (NoOp BillingController)
├── d.java (InAppReviewController) & i.java (NoOp InAppReviewController)
└── e.java (InAppUpdateController) & j.java (NoOp InAppUpdateController)

p7.* (Android Native Platform Implementations)
├── a.java                         # AndroidAdController: Quản lý Google Mobile Ads Next-Gen SDK (AppOpen, Banner, Interstitial, Rewarded) + UMP Consent
├── b.java                         # AndroidFirebaseController: Quản lý FirebaseAnalytics, FirebaseRemoteConfig ("interstitial_interval_seconds") & Crashlytics
├── c.java                         # AndroidAssetPackController: Quản lý Play Asset Delivery (AssetPackManager, tải gói "pack0")
├── d.java                         # AndroidBillingController: Quản lý Google Play Billing v9.1.0 (SKU INAPP "pack1" - Remove Ads)
├── e.java                         # AndroidReviewController: Quản lý Google Play In-App Review (ReviewManager)
├── f.java                         # AndroidUpdateController: Quản lý Google Play In-App Update (AppUpdateManager - FLEXIBLE update)
└── g.java                         # MainLooper Crash Guard: Bọc Looper.loop() bắt ngoại lệ "InputEvent ... recycled twice" của LibGDX/Android

q7.* (Asset Manager, Encryption & Audio/Texture Pipeline)
├── d.java                         # AssetLoader Singleton: Quản lý AssetManager, nạp đồng bộ/bất đồng bộ Texture, Atlas, BitmapFont, Sound, Music
├── g.java                         # AssetIndex & Pack0 Resolver: Đọc assets.txt, game_assets.txt, pack0_files.txt; ánh xạ đường dẫn nội bộ vs ngoại vi (PAD)
├── h.java                         # EncryptedFileHandle ("fire" Stream Stripper): Tự động phát hiện và cắt bỏ 4 byte magic header "fire" (0x66 0x69 0x72 0x65)
├── e.java & f.java                # Custom TextureLoader & TextureAtlasLoader sử dụng EncryptedFileHandle (q7.h)
└── a.java, b.java, c.java         # Wrapper cho Music và Sound (tự động kiểm tra cờ bật/tắt âm thanh từ f9.f trước khi phát)

o7.* (Custom Scene2D UI Components)
├── a.java                         # AnimatedImageButton: Nút bấm co giãn (scale 1.0 -> 0.9 -> 1.05 -> 1.0) kèm âm thanh "menu/sound/pop.mp3"
├── b.java                         # BaseModalDialog: Lớp hộp thoại nền mờ đen (alpha 0.8), hiệu ứng phóng to (Interpolation.swingOut)
├── c.java                         # TopDropMenuWidget: Thanh menu thả xuống góc trên (Home, Replay, Sound, Music, Vibrate, HowToPlay)
├── f.java                         # PlayerTurnCard: Thẻ hiển thị lượt người chơi & bộ đếm ngược
└── d.java, e.java, g.java, h.java, i.java # Các thành phần hỗ trợ nút bấm, vùng chạm đa điểm, thanh cuộn

r7.* (Hệ thống 13 Hộp thoại / Popups Dùng chung)
├── a.java                         # ConfirmBackMenuDialog ("back_menu")
├── b.java                         # Pack0DownloadDialog (Tiến trình tải gói 44 game từ Play Asset Delivery, xử lý lỗi Wifi/Storage/Network)
├── c.java                         # FlexibleUpdateReadyDialog ("update_ready" -> nút Restart)
├── d.java                         # BotOrPlayerModeDialog (Chọn chế độ 1P "vs_computer" hoặc 2P "multi_players", và chọn độ khó AI: Easy/Normal/Hard)
├── e.java                         # StandardGameOverDialog (Hiển thị người thắng/hòa, nút Replay gọi Interstitial Ad, nút Rate)
├── f.java                         # HowToPlayDialog (Popup hướng dẫn luật chơi đa trang có chấm phân trang & ảnh minh họa tut_*)
├── g.java                         # LanguageSelectorDialog (Chọn 1 trong 11 ngôn ngữ kèm quốc kỳ)
├── h.java                         # MoreGamesDialog (Cross-promotion giới thiệu 9 tựa game khác cùng nhà phát triển)
├── i.java                         # RateUsDialog (Hiển thị 5 ngôi sao vàng, kích hoạt sau mỗi 5 ván chơi kết thúc)
├── j.java & k.java                # RemoveAdsDialog & RemoveAdsSuccessDialog (Popup chào mua gói "pack1" xóa quảng cáo & thông báo thành công)
├── l.java                         # PauseDialog (Tạm dừng ván chơi)
└── m.java                         # PlayerCountSelectorDialog (Chọn 1P/2P/3P/4P cho các game nhiều người chơi như Ludo, Monopoly, Crocodile, Pirate)

f9.* (Localization, Settings & Utilities)
├── c.java                         # I18nManager: Nạp I18NBundle ("i18n/Bundle") cho 11 ngôn ngữ (en, vi, es, pt, fr, de, it, ru, ja, ko, hi)
├── f.java                         # SettingsPreferences: Quản lý Preferences "game_settings" (sound, music, vibrate, language, ads_removed, no_ad)
└── a.java, b.java, d.java, e.java # Functional Consumer interface, Color/Math/Scene2D helpers
```

---

## 2. Phân tích Chi tiết `AndroidManifest.xml`

Tệp `E:\Decompiler\GAME\OFFLINE\Board_World\Decompiled\resources\AndroidManifest.xml` (482 dòng) khai báo toàn bộ cấu hình hệ thống, quyền hạn và các thành phần quảng cáo/dịch vụ:

### 2.1. Quyền hạn (Permissions)
Ứng dụng yêu cầu **12 quyền hệ thống**, phục vụ kết nối quảng cáo, thanh toán, rung phản hồi xúc giác và theo dõi trạng thái mạng:
1. `android.permission.VIBRATE`: Phản hồi rung khi người chơi bị cá sấu cắn (`CrocodileScreen`), đâm trúng hải tặc (`PirateScreen`), nổ mìn (`BattleShipScreen`), hoặc hết giờ (`Gdx.input.vibrate(...)`).
2. `android.permission.INTERNET`: Tải quảng cáo, gói tài nguyên PAD `pack0`, cấu hình Firebase Remote Config.
3. `android.permission.ACCESS_NETWORK_STATE`: Kiểm tra kết nối mạng (`p7.a.O()`, `p7.c.b()`).
4. `android.permission.ACCESS_WIFI_STATE`: Được sử dụng bởi các SDK quảng cáo (Pangle, Mintegral, AppLovin).
5. `com.google.android.gms.permission.AD_ID`: Thu thập Google Advertising ID phục vụ cá nhân hóa quảng cáo.
6. `android.permission.ACCESS_ADSERVICES_AD_ID`: Quyền Privacy Sandbox AdServices trên Android 13+.
7. `android.permission.ACCESS_ADSERVICES_ATTRIBUTION`: Quyền đo lường chuyển đổi AdServices.
8. `android.permission.ACCESS_ADSERVICES_TOPICS`: Quyền Topics API cho quảng cáo hướng đối tượng.
9. `com.android.vending.BILLING`: Giao tiếp với Google Play Billing (`pack1` Remove Ads).
10. `android.permission.WAKE_LOCK`: Giữ thiết bị thức cho các tác vụ nền (Firebase/WorkManager/PAD).
11. `android.permission.FOREGROUND_SERVICE`: Cho phép `AssetPackExtractionService` và `SystemForegroundService` chạy dịch vụ tiền cảnh khi giải nén gói `pack0`.
12. `com.boardworld.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`: Quyền nội bộ bảo vệ BroadcastReceiver trên Android 13+.

Selain đó, thẻ `<uses-feature android:glEsVersion="0x20000" android:required="true"/>` yêu cầu phần cứng hỗ trợ tối thiểu **OpenGL ES 2.0**.

### 2.2. Thẻ `<queries>` (Package Visibility trên Android 11+)
Để kiểm tra xem các ứng dụng khác hoặc trình duyệt/chợ ứng dụng có được cài đặt hay không, Manifest khai báo:
- Intent `android.intent.action.VIEW` với `https://...` (mở trang Google Play / Privacy Policy).
- Intent `com.android.vending.billing.InAppBillingService.bind` (Google Play Billing).
- Intent `com.applovin.am.intent.action.APPHUB_SERVICE` (AppLovin).
- Package `com.facebook.katana` (Facebook App cho Audience Network).
- Package `com.android.vending` (Google Play Store).

### 2.3. Các Thành phần Application, Activities, Services, Receivers & Providers
- **Application Attributes**:
  - `android:appCategory="game"`
  - `android:extractNativeLibs="false"`
  - `android:fullBackupContent="@xml/backup_rules"` & `android:dataExtractionRules="@xml/data_extraction_rules"`
  - `android:networkSecurityConfig="@xml/network_security_config"`
  - `android:theme="@style/GdxTheme"` (`Theme.Material.Light.NoActionBar.Fullscreen`)
- **Activity Chính (Launcher)**:
  - `com.mygdx.android.AndroidLauncher` (`android:exported="true"`, `android:launchMode="singleTask"`, `android:screenOrientation="portrait"`, `android:configChanges=" orientation|screenSize|screenLayout|keyboardHidden|keyboard"`).
- **Các Activity của SDK Quảng cáo & Google Play (26 Activities)**:
  - **Google Mobile Ads Next-Gen SDK**: `com.google.android.libraries.ads.mobile.sdk.common.AdActivity`
  - **AppLovin MAX**: `com.applovin.adview.AppLovinFullscreenActivity`, `AppLovinWebViewActivity`, `MaxHybridAdActivity`, `MaxDebuggerActivity`, `CreativeDebuggerActivity`
  - **IronSource / LevelPlay**: `com.ironsource.sdk.controller.ControllerActivity`, `InterstitialActivity`, `OpenUrlActivity`, `com.ironsource.mediationsdk.testSuite.TestSuiteActivity`, `com.unity3d.ironsourceads.internal.services.InlineStoreActivity`
  - **Unity Ads**: `com.unity3d.services.ads.adunit.AdUnitActivity`, `AdUnitTransparentActivity`, `AdUnitTransparentSoftwareActivity`, `AdUnitSoftwareActivity`
  - **ByteDance Pangle**: `com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity`, `TTPlayableLandingPageActivity`, `TTVideoLandingPageLink2Activity`, `TTDelegateActivity`, `TTWebsiteActivity`, `TTAppOpenAdActivity`, `TTRewardVideoActivity`, `TTRewardExpressVideoActivity`, `TTFullScreenVideoActivity`, `TTFullScreenExpressVideoActivity`, `TTInterstitialActivity`, `TTInterstitialExpressActivity`, `TTAdActivity`
  - **Mintegral (MBridge)**: `com.mbridge.msdk.activity.MBCommonActivity`, `com.mbridge.msdk.out.LoadingActivity`, `com.mbridge.msdk.reward.player.MBRewardVideoActivity`, `com.mbridge.msdk.interstitial.view.MBInterstitialActivity`
  - **InMobi**: `com.inmobi.ads.rendering.InMobiAdActivity`
  - **Vungle (Liftoff)**: `com.vungle.ads.internal.ui.VungleActivity`
  - **Facebook Audience Network**: `com.facebook.ads.AudienceNetworkActivity`
  - **Google Play Billing / Core**: `com.android.billingclient.api.ProxyBillingActivity`, `ProxyBillingActivityV2`, `com.google.android.play.core.common.PlayCoreDialogWrapperActivity`
- **Services (10 Services)**:
  - **Play Asset Delivery**: `com.google.android.play.core.assetpacks.AssetPackExtractionService` (`android:exported="false"`), `ExtractionForegroundService`
  - **Firebase & Google**: `com.google.firebase.components.ComponentDiscoveryService`, `com.google.firebase.sessions.SessionLifecycleService`, `com.google.android.gms.measurement.AppMeasurementService`, `AppMeasurementJobService`
  - **AppLovin**: `com.applovin.impl.adview.activity.FullscreenAdService`
  - **WorkManager / DataTransport**: `androidx.work.impl.background.systemjob.SystemJobService`, `SystemForegroundService`, `TransportBackendDiscovery`, `JobInfoSchedulerService`
- **Content Providers (6 Providers)**:
  - `com.applovin.sdk.AppLovinInitProvider`
  - `com.facebook.ads.AudienceNetworkContentProvider`
  - `com.google.firebase.provider.FirebaseInitProvider`
  - `androidx.startup.InitializationProvider` (khởi tạo `WorkManagerInitializer`, `Emoji2Initializer`, `LifecycleInitializer`, `ProfileInstallerInitializer`)
  - `com.ironsource.lifecycle.IronsourceLifecycleProvider` & `LevelPlayActivityLifecycleProvider`

### 2.4. Khoá API & Metadata Nhúng trong Manifest
- `com.google.android.gms.ads.APPLICATION_ID`: **`ca-app-pub-1015023790649631~1481078727`**
- `applovin.sdk.key`: **`MDUl7d3TP4LXIgv7R7_ZbA46nG_Z46_XKm1QVTNOCMHJ7Jmyw6WHF1SOOUpN9DZSRnz4BMvTxDaVkaJKBEuOgv`**
- `com.google.android.play.billingclient.version`: **`9.1.0`**

---

## 3. Kiến trúc Ứng dụng, Vòng đời (Lifecycle) & Luồng Khởi chạy

### 3.1. Mô hình Kiến trúc Phân tầng (Layered Bridge Architecture)
Trò chơi được thiết kế theo mô hình **LibGDX Cross-Platform Core + Native Platform Bridges**:
1. **Tầng Giao diện & Logic Trò chơi (`com.mygdx.*`, `o7.*`, `r7.*`, `s7.*`–`e9.*`)**: Hoàn toàn viết bằng Java thuần trên nền LibGDX (`Stage`, `Group`, `Actor`, `Actions`, `Box2D`, `Spine`), không phụ thuộc trực tiếp vào `android.*`.
2. **Tầng Giao tiếp Trừu tượng (`com.mygdx.AssetPackController`, `n7.a`..`n7.e`)**: Định nghĩa các hợp đồng (interfaces) cho Quảng cáo (`n7.a`), Phân tích/Firebase (`n7.b`), Thanh toán (`n7.c`), Đánh giá ứng dụng (`n7.d`), Cập nhật ứng dụng (`n7.e`), và Tải gói tài nguyên (`AssetPackController`). Đi kèm các bản cài đặt rỗng (`n7.f`..`n7.j`, `com.mygdx.a`) để tránh `NullPointerException`.
3. **Tầng Triển khai Android Native (`com.mygdx.android.AndroidLauncher`, `p7.a`..`p7.g`)**: Thực thi các interface trên bằng SDK thực tế của Android (Google Mobile Ads Next-Gen SDK, Firebase, Google Play Billing, Play Core Asset Delivery/Review/Update) và đồng bộ ngược về luồng OpenGL thông qua `Gdx.app.postRunnable(...)`.
4. **Tầng Quản lý Tài nguyên & Giải mã (`q7.d`, `q7.g`, `q7.h`)**: Trừu tượng hóa việc nạp tài nguyên giữa thư mục `assets/` nội bộ (cho 6 game có sẵn) và thư mục giải nén tuyệt đối trên bộ nhớ máy của gói Play Asset Delivery `pack0` (cho 44 game tải thêm), đồng thời tự động bóc tách 4 byte header chống trích xuất `"fire"`.

### 3.2. Luồng Khởi chạy Chi tiết (`AndroidLauncher.onCreate` -> `MenuScreen`)

```mermaid
sequenceDiagram
    autonumber
    participant OS as Android OS
    participant AL as AndroidLauncher
    participant Guard as p7.g (Looper Guard)
    participant FB as p7.b (Firebase)
    participant PAD as p7.c (AssetPack "pack0")
    participant Game as com.mygdx.b (Main Game)
    participant Load as LoadingScreen
    participant Ad as p7.a (Ads & UMP)
    participant Bill as p7.d (Billing)
    participant Menu as MenuScreen

    OS->>AL: onCreate(Bundle)
    AL->>Guard: p7.g.b() (Cài đặt Handler bọc MainLooper bắt lỗi InputEvent recycled)
    AL->>AL: Tạo RelativeLayout (chứa GL SurfaceView ở trên + FrameLayout Banner ở đáy)
    AL->>FB: new p7.b(this) -> Khởi tạo Analytics, Crashlytics & RemoteConfig (interval=80s)
    AL->>PAD: new p7.c(this) -> Kiểm tra gói "pack0" (AssetPackManager.getPackLocation)
    AL->>Ad: new p7.a(this, bannerContainer, fb) -> Đọc "game_settings" ("ads_removed")
    AL->>Bill: new p7.d(this, ad) -> Tạo BillingClient (chưa kết nối ngay)
    AL->>Game: initializeForView(new com.mygdx.b(ad, fb, bill, review, update, pad))
    AL->>AL: Ẩn System Navigation Bar (IMMERSIVE_STICKY) & postDelayed(f(), 500ms)
    
    Game->>Game: create() -> Gdx.input.setCatchBackKey(true)
    Game->>Load: setScreen(new LoadingScreen(this))
    Load->>Load: Nạp đồng bộ "first/atlas/loading.atlas" + Spine "Logo.skel" + "font.fnt"
    Load->>Load: Gọi q7.d.i().v("menu") nạp bất đồng bộ "atlas/menu0.atlas" & nhạc nền

    Note over AL,Bill: Sau 500ms kể từ khi Activity tạo xong (AndroidLauncher.f()):
    AL->>Bill: p7.d.q() -> startConnection() & queryPurchasesAsync(INAPP) kiểm tra "pack1"
    AL->>Ad: p7.a.L() -> Chạy luồng nền gọi MobileAds.initialize()
    Ad->>Ad: UMP ConsentInformation.requestConsentInfoUpdate() -> Load Banner, AppOpen, Interstitial, Rewarded
    AL->>AL: p7.f.d() -> Kiểm tra bản cập nhật mới trên Google Play (AppUpdateType.FLEXIBLE)

    Load->>Menu: Khi q7.d.i().B() == true (nạp xong 100%) -> setScreen(new MenuScreen(game))
    Menu->>Ad: Gọi f60721b.d() -> Hiển thị App Open Ad lần đầu (nếu đã nạp kịp)
    Menu->>Menu: Dựng lưới 50 mini-game (25 hàng x 2 cột) & phát nhạc nền "menu/music/music.mp3"
```

### 3.3. Quản lý Vòng đời (Lifecycle Hooks)
- **`onResume()` (`AndroidLauncher.java:101`)**:
  - Gọi `h()` để ép lại cờ `SYSTEM_UI_FLAG_IMMERSIVE_STICKY | SYSTEM_UI_FLAG_HIDE_NAVIGATION | SYSTEM_UI_FLAG_FULLSCREEN`.
  - Gọi `p7.a.Y()` (`onResume` của Ads) và `p7.f.g()` (kiểm tra xem bản cập nhật Flexible đã `DOWNLOADED` chưa để hiện dialog khởi động lại).
- **`onPause()` (`AndroidLauncher.java:94`)**:
  - Gọi `p7.a.X()` (`onPause` của Ads). Trong LibGDX `com.mygdx.screen.a.pause()`, nhạc nền tự động được tạm dừng (`q7.d.i().x()`).
- **`onWindowFocusChanged(boolean hasFocus)` (`AndroidLauncher.java:108`)**:
  - Khi `hasFocus == true`: gọi lại `h()` để ẩn thanh điều hướng và gọi `p7.a.a0(true)`.
  - Trong `p7.a.a0(true)` (dòng 350): Nếu ứng dụng vừa quay lại từ trạng thái nền (`this.f69307q == true`) và không phải vừa đóng một quảng cáo toàn màn hình (`!this.f69309s`) cũng như không đang mở luồng thanh toán Google Play (`!this.f69310t`), hệ thống sẽ tự động hiển thị **App Open Ad** (`g0()`).
- **`onDestroy()` (`AndroidLauncher.java:81`)**:
  - Gọi `p7.f.f()` (hủy đăng ký listener cập nhật), `p7.c.j()` (hủy đăng ký listener tải `pack0`), `p7.d.i()` (`BillingClient.endConnection()`), và `p7.a.G()` (hủy Banner view).

---

## 4. Danh sách Toàn bộ Màn hình (Screens), Dialogs & Sơ đồ Điều hướng

### 4.1. Kiến trúc Phân cấp Màn hình (`Screen` Hierarchy)
Mọi màn hình trong game đều kế thừa từ lớp trừu tượng **`com.mygdx.screen.a`** (`BaseScreen`, 1.012 dòng), cung cấp:
- `ExtendViewport` (`o3.a`) cố định kích thước thiết kế **1080 × 1920** (`f60783b`).
- `Stage` chính (`f60784c`) sử dụng `PolygonSpriteBatch` (`com.badlogic.gdx.graphics.g2d.j`).
- Hệ thống chuyển cảnh có hiệu ứng âm thanh và giải phóng tài nguyên (`q7.d.i().C(gameName)` khi thoát mini-game về `MenuScreen`).
- Lớp con **`com.mygdx.screen.BaseGameScreen`** mở rộng `com.mygdx.screen.a` cho 50 mini-game: tự động thêm ảnh nền bàn chơi (`x0()`), thanh menu thả xuống góc trên (`o7.c`), hộp thoại chọn số người chơi (`r7.m`) hoặc chọn độ khó Bot (`r7.d`), và hiệu ứng pháo giấy chiến thắng (`D0()`).
- Lớp con **`com.mygdx.screen.TurnGameScreen`** mở rộng `BaseGameScreen` cho các game đối kháng theo lượt có giới hạn thời gian (10 giây/lượt).

### 4.2. Bảng Danh mục Đầy đủ 52 Màn hình (2 System Screens + 50 Mini-Game Screens)
Dưới đây là danh sách chính xác toàn bộ 52 Screen trong `com.mygdx.screen.*`, đối chiếu với mảng cấu hình `MenuScreen.B` (25 hàng × 2 cột):

| STT | Mã định danh (`MenuScreen.B`) | Tag cấu hình | Class Màn hình Đầy đủ | Gói Tài nguyên | Chế độ chơi |
| :---: | :--- | :---: | :--- | :---: | :--- |
| 0A | `loading` | System | `com.mygdx.screen.LoadingScreen` | Base APK (`first/`) | Hệ thống (Splash) |
| 0B | `menu` | System | `com.mygdx.screen.MenuScreen` | Base APK (`atlas/menu0`) | Sảnh chọn 50 game |
| 1 | `crocodile` | *(none)* | `com.mygdx.screen.crocodile.CrocodileScreen` | **Base APK** | 1P / 2P / 3P / 4P |
| 2 | `pirate` | *(none)* | `com.mygdx.screen.pirate.PirateScreen` | **Base APK** | 1P / 2P / 3P / 4P |
| 3 | `tiktaktoe` | `:bot` | `com.mygdx.screen.tiktaktoe.TiktaktoeScreen` | **Base APK** | 1P (Bot) / 2P (3x3, 5x5, 7x7) |
| 4 | `gobblet` | `:bot` | `com.mygdx.screen.gobblet.GobbletScreen` | **Base APK** | 1P (Bot) / 2P |
| 5 | `connect4` | `:bot` | `com.mygdx.screen.connect4.Connect4Screen` | **Base APK** | 1P (Bot) / 2P |
| 6 | `popcorn` | *(none)* | `com.mygdx.screen.popcorn.PopCornScreen` | **Base APK** | 1P / 2P / 3P / 4P |
| 7 | `monopoly` | `:bot` | `com.mygdx.screen.monopoly.MonopolyScreen` | PAD `pack0` | 1P (Bot) / 2P / 3P / 4P |
| 8 | `memorycandy` | *(none)* | `com.mygdx.screen.memorycandy.MemoryCandyScreen` | PAD `pack0` | 2P |
| 9 | `snakeladder` | `:bot` | `com.mygdx.screen.snakeladder.SnakeLadderScreen` | PAD `pack0` | 1P (Bot) / 2P / 3P / 4P |
| 10 | `molesmash` | *(none)* | `com.mygdx.screen.molesmash.MoleSmashScreen` | PAD `pack0` | 2P |
| 11 | `hockey` | *(none)* | `com.mygdx.screen.hockey.HockeyScreen` | PAD `pack0` | 2P (Air Hockey vật lý) |
| 12 | `popit` | *(none)* | `com.mygdx.screen.popit.PopitScreen` | PAD `pack0` | 2P |
| 13 | `liardice` | `:bot` | `com.mygdx.screen.liardice.LiarDiceScreen` | PAD `pack0` | 1P (Bot) / 2P / 3P / 4P |
| 14 | `memocard` | *(none)* | `com.mygdx.screen.memocard.MemoCardScreen` | PAD `pack0` | 2P |
| 15 | `battleship` | `:bot` | `com.mygdx.screen.battleship.BattleShipScreen` | PAD `pack0` | 1P (Bot) / 2P |
| 16 | `oldmaid` | *(none)* | `com.mygdx.screen.oldmaid.OldMaidScreen` | PAD `pack0` | 2P / 3P / 4P |
| 17 | `ludo` | `:bot` | `com.mygdx.screen.ludo.LudoScreen` | PAD `pack0` | 1P (Bot) / 2P / 3P / 4P |
| 18 | `soccer` | *(none)* | `com.mygdx.screen.soccer.SoccerScreen` | PAD `pack0` | 2P (Box2D Soccer) |
| 19 | `slingpuck` | *(none)* | `com.mygdx.screen.slingpuck.SlingPuckScreen` | PAD `pack0` | 2P (Box2D Sling Puck) |
| 20 | `carrom` | *(none)* | `com.mygdx.screen.carrom.CarromScreen` | PAD `pack0` | 2P (Box2D Carrom) |
| 21 | `anquan` | `:bot` | `com.mygdx.screen.anquan.AnQuanScreen` | PAD `pack0` | 1P (Bot) / 2P (Ô Ăn Quan) |
| 22 | `trouble` | `:bot` | `com.mygdx.screen.trouble.TroubleScreen` | PAD `pack0` | 1P (Bot) / 2P / 3P / 4P |
| 23 | `pushit` | *(none)* | `com.mygdx.screen.pushit.PushItScreen` | PAD `pack0` | 2P (Box2D) |
| 24 | `shutthebox` | *(none)* | `com.mygdx.screen.shutthebox.ShutTheBoxScreen` | PAD `pack0` | 1P / 2P / 3P / 4P |
| 25 | `sorry` | `:bot` | `com.mygdx.screen.sorry.SorryScreen` | PAD `pack0` | 1P (Bot) / 2P / 3P / 4P |
| 26 | `backgammon` | `:bot` | `com.mygdx.screen.backgammon.BgScreen` | PAD `pack0` | 1P (Bot) / 2P |
| 27 | `tapatan` | `:bot` | `com.mygdx.screen.tapatan.TapatanScreen` | PAD `pack0` | 1P (Bot) / 2P |
| 28 | `ponghauki` | `:bot` | `com.mygdx.screen.ponghauki.PonghaukiScreen` | PAD `pack0` | 1P (Bot) / 2P |
| 29 | `horserace` | *(none)* | `com.mygdx.screen.horserace.HorseRaceScreen` | PAD `pack0` | 1P / 2P / 3P / 4P |
| 30 | `pengoloo` | `:bot` | `com.mygdx.screen.pengoloo.PengolooScreen` | PAD `pack0` | 1P (Bot) / 2P |
| 31 | `crokinole` | *(none)* | `com.mygdx.screen.crokinole.CrokinoleScreen` | PAD `pack0` | 2P (Box2D Crokinole) |
| 32 | `morris` | `:bot` | `com.mygdx.screen.morris.MensMorrisScreen` | PAD `pack0` | 1P (Bot) / 2P (9 Men's Morris) |
| 33 | `woodenmemory` | `:bot` | `com.mygdx.screen.woodenmemory.WoodenMemoryScreen` | PAD `pack0` | 1P (Bot) / 2P |
| 34 | `sittingturkey`| `:bot` | `com.mygdx.screen.sittingturkey.SittingTurkeyScreen`| PAD `pack0` | 1P (Bot) / 2P–5P |
| 35 | `hippo` | `:new` | `com.mygdx.screen.hippo.HippoScreen` | PAD `pack0` | 2P / 3P / 4P |
| 36 | `chicken` | `:new` | `com.mygdx.screen.chicken.ChickenScreen` | PAD `pack0` | 2P |
| 37 | `skillball` | `:new` | `com.mygdx.screen.skillball.SkillBallScreen` | PAD `pack0` | 2P / 3P / 4P |
| 38 | `golfball` | `:new` | `com.mygdx.screen.golfball.GolfBallScreen` | PAD `pack0` | 2P / 3P / 4P |
| 39 | `shuffleboard` | `:new` | `com.mygdx.screen.shuffleboard.ShuffleBoardScreen` | PAD `pack0` | 2P |
| 40 | `pocky` | `:new` | `com.mygdx.screen.pocky.PockyScreen` | PAD `pack0` | 1P / 2P / 3P / 4P |
| 41 | `newton` | `:bot:new` | `com.mygdx.screen.newton.NewtonScreen` | PAD `pack0` | 1P (Bot) / 2P |
| 42 | `doubleshutter`| `:new` | `com.mygdx.screen.doubleshutter.DoubleShutterScreen`| PAD `pack0` | 2P |
| 43 | `shakebite` | `:new` | `com.mygdx.screen.shakebite.ShakeBiteScreen` | PAD `pack0` | 1P / 2P / 3P / 4P |
| 44 | `jack` | `:new` | `com.mygdx.screen.jack.JackScreen` | PAD `pack0` | 1P / 2P / 3P / 4P |
| 45 | `snail` | `:new` | `com.mygdx.screen.snail.SnailScreen` | PAD `pack0` | 1P / 2P / 3P / 4P |
| 46 | `popitmemory` | `:new` | `com.mygdx.screen.popitmemory.PopitMemoryScreen` | PAD `pack0` | 2P |
| 47 | `mole` | `:new` | `com.mygdx.screen.mole.MoleScreen` | PAD `pack0` | 2P |
| 48 | `fishing` | `:new` | `com.mygdx.screen.fishing.FishingScreen` | PAD `pack0` | 2P |
| 49 | `six0` | `:new` | `com.mygdx.screen.six0.SixScreen` | PAD `pack0` | 2P |
| 50 | `bigcatch` | `:new` | `com.mygdx.screen.bigcatch.BigCatchScreen` | PAD `pack0` | 2P |

### 4.3. Danh sách 15 Hộp thoại (Modal Dialogs - Kế thừa `o7.b`)
1. **`r7.a` (`ConfirmBackMenuDialog`)**: Hỏi xác nhận quay về Menu (`"back_menu"`), có 2 nút Yes (`btn_green1`) / No (`btn_oran1`). Khi bấm Yes sẽ gọi `f60721b.a(...)` (hiển thị Interstitial Ad nếu đủ 80s) rồi mới chuyển về `MenuScreen`.
2. **`r7.b` (`Pack0DownloadDialog`)**: Hiển thị trạng thái tải gói `pack0` (44 game): thanh tiến trình (`ui_dl_bar`, `ui_dl_bar_2`), phần trăm tải, dung lượng MB, và xử lý 4 trạng thái lỗi (`WAITING_FOR_WIFI` -> hiện nút `"use_mobile_data"`, `INSUFFICIENT_STORAGE`, `NETWORK_ERROR`, `OTHER`).
3. **`r7.c` (`FlexibleUpdateReadyDialog`)**: Thông báo đã tải xong bản cập nhật ứng dụng mới (`"update_ready"`), nút `"restart"` gọi `AppUpdateManager.completeUpdate()`.
4. **`r7.d` (`BotOrPlayerModeDialog`)**: Hiện khi bấm vào bất kỳ game nào có tag `:bot` (19 game). Cho phép chọn `"vs_computer"` (1P đấu với Máy) hoặc `"multi_players"` (2P đấu với Người).
5. **`r7.e` (`StandardGameOverDialog`)**: Popup kết thúc ván chơi chung, hiển thị danh hiệu thắng/thua/hòa, nút Replay (kèm gọi Interstitial Ad) và nút Rate. Đếm ngược biến tĩnh `r7.e.f70585g` (khởi tạo = 5); cứ mỗi 5 ván kết thúc sẽ tự động bật `r7.i` (`RateUsDialog`).
6. **`r7.f` (`HowToPlayDialog`)**: Popup hướng dẫn cách chơi (`ui_popup_htp.png`, kích thước `931x1256`), nạp động các ảnh `games/<game>/atlas0/tut1.png..tutN.png` và chuỗi dịch `<game>_tut1..tutN` từ `I18NBundle`.
7. **`r7.g` (`LanguageSelectorDialog`)**: Popup chọn 11 ngôn ngữ với lưới cờ quốc gia (`lang_eng`, `lang_vn`, `lang_spain`, `lang_port`, `lang_fran`, `lang_ger`, `lang_ita`, `lang_rus`, `lang_jap`, `lang_kor`, `lang_india`).
8. **`r7.h` (`MoreGamesDialog`)**: Popup giới thiệu 9 game khác của cùng studio (xem Mục 13 & 16), hiển thị banner quảng cáo chéo (`menu/atlas0/iconGame/banner1..10.jpg`) và mở trực tiếp link `market://details?id=<pkg>`.
9. **`r7.i` (`RateUsDialog`)**: Popup xin đánh giá 5 sao (`"rate_content"`), khi bấm sẽ gọi `f60724e.a()` (`p7.e` Google Play In-App Review API).
10. **`r7.j` (`RemoveAdsDialog`)**: Popup bán gói xóa quảng cáo (`menu/atlas0/menu/noads.png`, kích thước `764x646`), hiển thị giá bản địa hóa lấy từ Google Play Billing (`f60723d.c()`) hoặc mặc định `"$1.99"`.
11. **`r7.k` (`RemoveAdsSuccessDialog`)**: Popup chúc mừng sau khi thanh toán thành công gói `"pack1"` (`"tx_no_ad_success"`).
12. **`r7.l` (`PauseDialog`)**: Popup tạm dừng trong game (`ui_paused`), gồm nút Resume, Replay, Home.
13. **`r7.m` (`PlayerCountSelectorDialog`)**: Popup chọn số người chơi (`1P`, `2P`, `3P`, `4P`) trong các game nhiều người (Crocodile, Pirate, Ludo, Monopoly, SnakeLadder, Trouble, Sorry, LiarDice...).
14. **`c9.a` (`TicTacToeBoardSizeDialog`)**: Popup riêng của `TiktaktoeScreen` cho phép chọn kích thước bàn cờ `3x3` (`btn_green1`), `5x5` (`btn_blue1`), hoặc `7x7` (`btn_oran1`).
15. **`s7.a` (`RotatedGameOverDialog`)**: Popup kết thúc ván chơi xoay ngang `-90°` dành riêng cho các bàn cờ nằm ngang như `AnQuanScreen`.

### 4.4. Sơ đồ Luồng Điều hướng Màn hình (Navigation Flowchart)

```mermaid
flowchart TD
    Start(["Khởi động App (AndroidLauncher)"]) --> Loading["LoadingScreen<br/>(Spine Logo + Nạp menu0.atlas)"]
    Loading -->|Nạp xong 100%| AppOpen["Hiển thị App Open Ad<br/>(p7.a.d)"]
    AppOpen --> Menu["MenuScreen<br/>(Sảnh 50 Mini-Games - 25 kệ x 2 cột)"]

    Menu -->|Nút Ngôn ngữ| DlgLang["r7.g: LanguageSelectorDialog<br/>(11 ngôn ngữ)"]
    Menu -->|Nút Cài đặt| TopDrop["o7.c: TopDropMenuWidget<br/>(Sound / Music / Vibrate)"]
    Menu -->|Nút No Ads / Đạt ngưỡng Interstitial| DlgNoAds["r7.j: RemoveAdsDialog<br/>(Google Play Billing SKU: pack1)"]
    DlgNoAds -->|Mua thành công| DlgNoAdsOk["r7.k: RemoveAdsSuccessDialog"]
    Menu -->|Nút More Games| DlgMore["r7.h: MoreGamesDialog<br/>(9 Game cùng Studio)"]

    Menu -->|Chọn Game thuộc 44 game PAD<br/>khi chưa tải pack0| DlgPAD["r7.b: Pack0DownloadDialog<br/>(Tải gói pack0 từ Google Play)"]
    DlgPAD -->|Tải hoàn tất| CheckTag{"Kiểm tra Tag<br/>của Mini-Game"}
    Menu -->|Chọn Game thuộc 6 game Base APK<br/>hoặc đã tải pack0| CheckTag

    CheckTag -->|Có tag :bot<br/>(19 games)| DlgMode["r7.d: BotOrPlayerModeDialog<br/>(1P vs Bot / 2P vs Người)"]
    CheckTag -->|Không có tag :bot<br/>(31 games)| LoadAssets["q7.d.v(gameName)<br/>(Nạp đồng bộ Atlas & Sound của Game)"]
    DlgMode -->|Chọn chế độ xong| LoadAssets

    LoadAssets --> GameScreen["BaseGameScreen / TurnGameScreen<br/>(50 Mini-Game Screens)"]
    GameScreen -->|Game 2-4 người| DlgPlayers["r7.m: PlayerCountSelectorDialog<br/>(1P / 2P / 3P / 4P)"]
    GameScreen -->|TicTacToe| DlgBoard["c9.a: Chọn bàn cờ 3x3 / 5x5 / 7x7"]
    GameScreen -->|Nút ? (Help)| DlgHTP["r7.f: HowToPlayDialog<br/>(Slide hướng dẫn luật chơi)"]
    GameScreen -->|Nút Home / Back| DlgBack["r7.a: ConfirmBackMenuDialog"]
    DlgBack -->|Yes| InterAd1["p7.a.a(Runnable)<br/>(Interstitial Ad nếu >= 80s)"]
    InterAd1 -->|Unload game assets| Menu

    GameScreen -->|Kết thúc ván chơi| DlgOver["r7.e / s7.a: GameOverDialog<br/>(Mỗi 5 ván bật thêm r7.i RateUsDialog)"]
    DlgOver -->|Nút Replay| InterAd2["p7.a.a(Runnable)<br/>(Interstitial Ad nếu >= 80s)"]
    InterAd2 -->|Khởi tạo lại ván mới| GameScreen
```

---

## 5. Thiết kế Giao diện (Scene2D UI), Hệ tọa độ & Animation

### 5.1. Kiến trúc Hiển thị: Kết hợp Android Native Layout & OpenGL Scene2D
Giao diện của `Board World` không sử dụng các file XML layout truyền thống của Android cho các màn hình chơi game (các file trong `res/layout/` hoàn toàn thuộc về SDK quảng cáo AppLovin, MBridge, Browser Actions). Thay vào đó, UI được dựng theo kiến trúc **Hybrid 2 lớp** trong `AndroidLauncher.d()` (`AndroidLauncher.java:36-74`):

1. **Lớp Android ViewGroup (`RelativeLayout`)**:
   - **OpenGL SurfaceView (`View`)**: Chiếm toàn bộ phần trên màn hình (`MATCH_PARENT` × `MATCH_PARENT`, `RelativeLayout.ABOVE` khung Banner), có màu nền `#775334` (`Color.parseColor("#775334")` - nâu gỗ).
   - **Banner Ad Container (`FrameLayout`)**: Neo cố định ở cạnh dưới cùng (`RelativeLayout.ALIGN_PARENT_BOTTOM`), chiều cao tự động theo kích thước `AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adWidth)`. Khi người chơi mua gói xóa quảng cáo (`pack1`), container này chuyển sang `View.GONE` và OpenGL View tự động mở rộng toàn màn hình.
2. **Lớp OpenGL Scene2D (`com.mygdx.screen.a`)**:
   - Sử dụng `o3.a` (`ExtendViewport`) với độ phân giải thiết kế chuẩn **1080 × 1920** (tỷ lệ 9:16 dọc).
   - Trên các điện thoại màn hình dài (tỷ lệ 19.5:9 hoặc 20:9), chiều rộng giữ nguyên `1080.0f` và chiều cao thế giới (`f60783b.h()`) tự động kéo dài lên `2160.0f`–`2400.0f`, đảm bảo hình ảnh không bao giờ bị méo (stretch).

### 5.2. Cấu trúc Bố cục `MenuScreen` (Sảnh 50 Trò chơi)
Trong `MenuScreen.java` (766 dòng):
- **Nền (Background)**: Ảnh `menu/texture/bg_menu.jpg` lặp nối tiếp với `menu/texture/bg_loop.jpg` khi cuộn.
- **Header (Thanh trên cùng)**:
  - Nút **More Games** (`menu/atlas0/menu/ui_moregames.png`, `142×143`) ở góc trên bên trái, có hiệu ứng lắc/nhấp nhô liên tục (`Actions.sequence(Actions.rotateTo(10f, 0.15f), Actions.rotateTo(-10f, 0.15f))`).
  - Nút **No Ads** (`menu/atlas0/menu/ui_noads.png`, `142×143`) ngay cạnh nút More Games (ẩn đi nếu `f60721b.e()` trả về `true`).
  - Nút **Ngôn ngữ** (`ui_language.png`) và nút **Cài đặt** (`ui_settings.png`) ở góc trên bên phải.
- **Khu vực Cuộn Kệ Gỗ (`ScrollPane` chứa `WidgetGroup`)**:
  - Gồm **25 hàng kệ gỗ** (`menu/atlas0/menu/shelf.png`, kích thước `1080×185`), mỗi kệ đặt **2 biểu tượng trò chơi** (`menu/atlas0/menu/icons/icon_<name>.png` hoặc `new_icon_<name>.png`).
  - Các game có hậu tố `:new` (16 game cuối từ hàng 18 đến hàng 25) được gắn thêm huy hiệu `new_icon.png` (`126×118`) nhấp nháy ở góc trên.
  - Nếu gói `pack0` chưa được tải (`!f60726g.isPackReady()`), toàn bộ 44 game từ hàng 4 đến hàng 25 được phủ màu xám tối `MenuScreen.C = Color.valueOf("666666ff")` kèm biểu tượng tải xuống (`ui_download.png`, `125×128`).
  - Vị trí cuộn dọc của `ScrollPane` được lưu vào biến tĩnh `MenuScreen.D` để khi người chơi thoát từ một mini-game ra lại sảnh chính, danh sách vẫn giữ nguyên vị trí kệ gỗ vừa chọn.

### 5.3. Bảng Màu (Color Palette) & Typography
Từ mã nguồn (`com.mygdx.screen.*`, `r7.*`, `res/values/colors.xml`) và tài nguyên font (`assets/first/font/`):
- **Bảng màu chủ đạo (Wood & Casual Board Theme)**:
  - Nâu gỗ nền chính (`ic_launcher_background` / `AndroidLauncher` bg): `#775334`
  - Vàng cam thương hiệu (`ic_background_color`): `#F5A623`
  - Đỏ cam chữ nổi bật (`s7.a.f70738h` / `new Color(-39169)`): `#FFFF66FF` / Vàng kem
  - Xanh lục lam tiêu đề Ô Ăn Quan (`com.mygdx.screen.anquan.a.f60871h` / `new Color(6697983)`): `#006633FF`
  - Xám khóa game chưa tải (`MenuScreen.C`): `#666666FF`
  - Đen phủ mờ Modal Backdrop (`o7.b`): `rgba(0, 0, 0, 0.80)`
- **Hệ thống Phông chữ (`BitmapFont` trong `assets/first/font/`)**:
  - `font.fnt` + `font.png`: Phông chữ không chân bo tròn (Rounded Sans-Serif) dùng cho nội dung hướng dẫn, điểm số, nhãn thông thường.
  - `font_line.fnt` + `font_line.png`: Phông chữ đậm có viền tối (Stroked Display Font) dùng cho tiêu đề Popup (`HOW TO PLAY`, `GAME OVER`, `WIN`, `LOSE`, nút `START`).
  - `font_kr.fnt` + `font_kr1.png`..`font_kr4.png`: Bộ phông chữ CJK/Đa ngôn ngữ mở rộng (4 trang texture atlas) hỗ trợ tiếng Hàn, tiếng Nhật, tiếng Nga, tiếng Hindi và tiếng Việt có dấu.

---

## 6. Logic Nghiệp vụ Cốt lõi, Luật chơi 50 Mini-Game & Thuật toán AI

Điểm đặc sắc nhất của `Board World` là toàn bộ 50 trò chơi đều được lập trình đầy đủ trong `classes5.dex`, chia thành **4 nhóm cơ chế gameplay** và **5 hệ thống thuật toán AI (Bot)** khác nhau.

### 6.1. Phân loại 4 Nhóm Cơ chế Gameplay trong 50 Mini-Game
1. **Nhóm Game Chiến thuật Bàn cờ & Trí tuệ (Abstract Strategy - Có AI Bot)**:
   - Gồm: *Tic Tac Toe* (`3x3`, `5x5`, `7x7`), *Connect 4*, *Gobblet Gobblers*, *Newton (5-in-a-row)*, *Nine Men's Morris*, *Tapatan*, *Pong Hau K'i*, *Ô Ăn Quan* (`AnQuanScreen`), *Backgammon*, *Battleship*.
2. **Nhóm Game Đua Quân, Xúc xắc & Kinh doanh (Dice, Card & Board Race - Có AI Bot)**:
   - Gồm: *Monopoly (Cờ Tỷ Phú)*, *Ludo (Cờ Cá Ngựa)*, *Snake & Ladders*, *Trouble*, *Sorry!*, *Liar's Dice*, *Sitting Turkeys*, *Shut The Box*, *Double Shutter*, *Old Maid*, *Horse Race*, *Snail Race*.
3. **Nhóm Game Vật lý 2D Thời gian thực (Box2D & Custom Physics Action)**:
   - Gồm: *Carrom*, *Air Hockey*, *Soccer*, *Sling Puck*, *Crokinole*, *Push It*, *Shuffleboard*, *Skill Ball*, *Golf Ball*, *Popcorn*.
   - Sử dụng `com.badlogic.gdx.physics.box2d.World` (với tỷ lệ quy đổi `100 pixels = 1 meter`, ví dụ trong `carrom/a.java:167`: `body.setTransform(x / 100.0f, y / 100.0f, 0)`), xử lý va chạm đàn hồi (`Restitution`), ma sát trượt (`LinearDamping`) và lực kéo súng cao su (`Vector2.sub()` giới hạn độ căng tối đa `160.0f` px).
4. **Nhóm Game Tiệc tùng, Phản xạ & Trí nhớ (Party Roulette, Reflex & Memory)**:
   - Gồm: *Crocodile Dentist*, *Pirate Pop-up*, *Hippo Munch*, *Shake Bite (Bulldog)*, *Jumping Jack (Hamster)*, *Pocky Pull*, *Mole Smash*, *Whack-a-Mole*, *Fishing*, *Big Catch*, *Chicken Eggs*, *Pengoloo*, *Wooden Memory*, *Memory Candy*, *Memo Card*, *Pop It*, *Pop It Memory*, *Six0*.

### 6.2. Phân tích Sâu Luật chơi & Thuật toán của các Mini-Game Tiêu biểu

#### A. Cá Sấu Cắn Tay (`CrocodileScreen.java`) & Đâm Hải Tặc (`PirateScreen.java`)
- **Cơ chế Xác suất Ngẫu nhiên Công bằng**:
  - Trong `CrocodileScreen.java`: Có tổng cộng **13 chiếc răng** (`f61085w = new b[13]`). Khi bắt đầu ván mới (`f1()`), game chọn ngẫu nhiên 1 chiếc răng làm "răng đau" bằng `this.A = com.badlogic.gdx.math.f.u(0, 12)` (`MathUtils.random(0, 12)`).
  - Trong `PirateScreen.java`: Cấu hình 12 khe cắm kiếm trên thùng gỗ được nạp từ file JSON `games/pirate/slots_config.json` (mỗi khe có tọa độ `x, y`, góc cắm `knifeX, knifeY`, và đa giác mặt nạ cắt `maskVertices` 10 đỉnh dùng cho `PolygonSpriteBatch` để tạo hiệu ứng thanh kiếm xuyên vào trong thùng gỗ!). Khe kích hoạt hải tặc nhảy lên được chọn ngẫu nhiên `MathUtils.random(0, 11)`.

#### B. Cờ Caro / Tic Tac Toe (`TiktaktoeScreen.java` & `c9.b`)
- **Luật chơi linh hoạt theo kích thước bàn cờ (`TiktaktoeScreen.java:320`)**:
  - Bàn cờ `3x3`: Cần **3 quân** liên tiếp để thắng (`new c9.b(3, 3)`).
  - Bàn cờ `5x5`: Cần **4 quân** liên tiếp để thắng (`new c9.b(5, 4)`).
  - Bàn cờ `7x7`: Cần **5 quân** liên tiếp để thắng (`new c9.b(7, 5)`).
- **Thuật toán AI (`c9.b.b()`, dòng 93–119)**:
  - Sinh toàn bộ các đường thắng khả dĩ độ dài $K$ (`f27998b`) theo 4 hướng: ngang `(1,0)`, dọc `(0,1)`, chéo chính `(1,1)`, chéo phụ `(1,-1)`.
  - Với mỗi ô trống $(x, y)$, AI tính **Điểm Tấn Công** (khi đặt quân AI = `2`) và **Điểm Phòng Thủ** (nếu đối phương = `1` chiếm ô đó) dựa trên hàm trọng số lũy thừa cơ số 10 (`c9.b.j(count, bias)`):
    $$\text{Score}(n, \text{bias}) = \lfloor 10^{(n - 1) + \text{bias}} \rfloor$$
  - Trong đó, đường của Người chơi (`1`) được cộng hệ số thiên lệch phòng thủ `bias = 0.5f` ($10^{n-0.5} \approx 3.16 \times 10^{n-1}$), giúp AI luôn ưu tiên **chặn nước đi sắp thắng của người chơi** trừ khi AI có nước đi thắng ngay lập tức trong lượt hiện tại!

#### C. Cờ Thả Đĩa Connect 4 (`Connect4Screen.java` & `y7.a`)
- **Biểu diễn Bàn cờ**: Mảng 1 chiều `int[42]` (`y7.a.f73411a`) đại diện cho lưới 7 cột × 6 hàng. Danh sách `f73412b` lưu sẵn toàn bộ **69 bộ 4 ô thẳng hàng (quads)** (24 ngang + 21 dọc + 12 chéo xuôi + 12 chéo ngược).
- **Thuật toán AI Đánh giá Trọng lực (`y7.a.b(int player)`, dòng 69–99)**:
  - Duyệt qua 7 cột (`0..6`), tìm hàng trống thấp nhất hợp lệ theo trọng lực `c(col)`.
  - Hàm đánh giá `g(player, quad, dropIndex)` chỉ tính điểm cho một bộ 4 ô nếu các ô trống còn lại trong bộ 4 đó **đều đã có quân đỡ bên dưới** (`f(idx): idx < 7 || board[idx - 7] != 0`). Nhờ vậy, AI không bị đánh lừa bởi các đường "treo" trên không trung!
  - Điểm của mỗi bộ 4 có $k$ quân cùng màu là $10^{k-1}$ (`1`, `10`, `100`, `1000`).
  - **Luật Chặn Khẩn cấp (dòng 80–82)**: Nếu nước đi của AI tại cột đó chưa tạo ra chiến thắng ngay (`attackScore < 1000.0f`), nhưng đối phương nếu thả vào cột đó sẽ tạo được 3 quân thẳng hàng (`defenseScore >= 100.0f`), AI lập tức gán `attackScore = 0` và sắp xếp ưu tiên theo `defenseScore` để chặn đứng nước thắng của người chơi.

#### D. Búp Bê Nga Gobblet Gobblers (`GobbletScreen.java` & `com.mygdx.screen.gobblet.a`)
- **Cơ chế Ngăn xếp (Stacking)**: Mỗi người chơi có 6 quân cờ chia làm 3 kích cỡ (`0`: Nhỏ, `1`: Vừa, `2`: Lớn). Quân lớn hơn có thể chụp đè lên quân nhỏ hơn của cả mình lẫn đối phương trên bàn cờ `3x3`.
- **Thuật toán AI Đa Độ khó (`gobblet/a.java`)**:
  - AI sinh toàn bộ các nước đi hợp lệ (đặt quân mới từ ngoài bàn cờ hoặc nhấc quân đang lộ trên bàn cờ sang ô khác có quân nhỏ hơn).
  - Đặc biệt, AI kiểm tra **Rủi ro lộ quân đối phương**: Khi nhấc một quân cờ đang đè lên quân đối phương, AI giả lập trạng thái bàn cờ sau khi nhấc; nếu việc nhấc quân đó vô tình giải phóng cho đối phương tạo thành 3 quân thẳng hàng (`f61213g`), nước đi đó sẽ bị phạt điểm nặng!

#### E. Ô Ăn Quan Dân Gian Việt Nam (`AnQuanScreen.java` & `s7.b`)
- **Biểu diễn Bàn cờ**: Mảng 12 ô (`f60829w = new a[12]`), trong đó ô `0..4` là 5 ô dân của Người chơi 1, ô `5` và `11` là **2 ô Quan** (mỗi ô chứa 1 viên sỏi Quan lớn tên `"x"` trị giá **10 điểm**), ô `6..10` là 5 ô dân của Người chơi 2 / Bot (mỗi ô dân khởi đầu có 5 viên sỏi nhỏ trị giá **1 điểm**).
- **Luật Rải quân, Ăn quân liên hoàn & Rải lại (Vay/Đổ dân)**:
  - Khi người chơi chọn 1 ô dân và hướng rải (`-1` hoặc `+1`), tay người chơi (`games/anquan/atlas0/hand/f04.png`) sẽ bốc toàn bộ sỏi và rải từng viên một theo chiều kim đồng hồ hoặc ngược lại.
  - Nếu viên cuối cùng rơi vào một ô mà ô kế tiếp có sỏi (và không phải ô Quan), tay tiếp tục bốc ô đó rải tiếp (`j1` -> `o1`).
  - Nếu ô kế tiếp trống (`I() == true`) và ô sau nữa có sỏi, người chơi được **ăn toàn bộ sỏi** trong ô đó (`d1` -> `f`), đồng thời nếu ô tiếp theo nữa lại trống cách 1 ô có sỏi thì được **ăn kép liên hoàn**!
  - Nếu đến lượt mà cả 5 ô dân bên mình đều trống (`arrayList.isEmpty()` tại dòng 600), hàm `n1(jVar)` tự động lấy 5 viên sỏi dân từ kho điểm của người chơi rải đều lại mỗi ô 1 viên để tiếp tục cuộc chơi.
- **Thuật toán AI Ô Ăn Quan (`s7.b.d(index, dir)` & `AnQuanScreen.b1`, dòng 431–449)**:
  - Class `s7.b` tạo một bản sao ảo của 12 ô trên bàn cờ (`s[] f70744a = new IntArray[12]`) và chạy mô phỏng đệ quy toàn bộ quá trình rải sỏi và ăn liên hoàn cho mọi cặp `(ô dân khả dĩ, hướng trái/phải)`.
  - Sau khi tính chính xác số điểm ăn được của từng phương án, AI sắp xếp giảm dần theo điểm số và chọn ngẫu nhiên 1 trong **Top 3 nước đi có điểm cao nhất** (`MathUtils.random(0, Math.min(3, moves.size()) - 1)`) để vừa thông minh vừa tự nhiên.

#### F. Cờ Tỷ Phú (`MonopolyScreen.java`, 1.206 dòng)
- Là mini-game đồ sộ nhất trong toàn bộ dự án (10 class trong `com.mygdx.screen.monopoly.*`), cài đặt đầy đủ 100% luật Monopoly quốc tế:
  - Khởi đầu tại ô `GO` với **$1.500**, vượt qua `GO` nhận **$200**.
  - Đầy đủ 8 nhóm màu bất động sản (Chiang Mai, Bangkok, Gold Coast, Melbourne, Sydney, Toronto, Montreal, Vancouver, Venice, Rome, Milan, Nice, Bordeaux, Paris, Kyoto, Osaka, Tokyo, Quảng Châu, Thượng Hải, Bắc Kinh, Las Vegas, New York), 4 Nhà ga (`Station 1..4`), 2 Nhà máy (`Electric`, `Water`), 16 thẻ Cơ hội (`mono_chance1..16`) và 16 thẻ Khí vận (`mono_chest1..16`).
  - Hỗ trợ **Đấu giá (Auction)** khi người chơi không mua đất, **Xây nhà đều (Uniform Building)** từ 1–4 nhà lên Khách sạn, **Thế chấp (Mortgage) & Chuộc lại (Redeem)** với ngân hàng, **Giao dịch (Trade)** đất/tiền giữa các người chơi, luật **Vào Tù** khi đổ 3 lần đôi liên tiếp, và xử lý **Phá sản (Bankruptcy)**.

---

## 7. Quản lý Trạng thái (State Management) & Lưu trữ Dữ liệu Cục bộ

### 7.1. Không sử dụng SQLite hay Room cho Trạng thái Game
Qua kiểm tra toàn bộ `classes5.dex`, ứng dụng **không sử dụng SQLite hay Room Database** cho dữ liệu người chơi (các bảng SQLite trong APK chỉ thuộc về Google Play Services Measurement, WorkManager và SDK quảng cáo). Toàn bộ trạng thái cài đặt và cờ mở khóa của ứng dụng được lưu trữ gọn nhẹ qua **Android `SharedPreferences`** (thông qua cả API gốc của Android và `Gdx.app.getPreferences(...)` của LibGDX).

### 7.2. Bảng Đặc tả Toàn bộ Các Tệp `SharedPreferences` & Keys

| Tên File SharedPreferences | Class truy cập | Tên Key | Kiểu dữ liệu | Giá trị Mặc định | Mục đích & Ý nghĩa Nghiệp vụ |
| :--- | :--- | :--- | :---: | :---: | :--- |
| **`game_settings`** | `f9.f` (`SettingsPreferences`)<br/>`p7.a` (`AndroidAdController`) | `sound` | `Boolean` | `true` | Bật/tắt hiệu ứng âm thanh (SFX) toàn cục |
| **`game_settings`** | `f9.f` | `music` | `Boolean` | `true` | Bật/tắt nhạc nền (`menu/music/music.mp3`) |
| **`game_settings`** | `f9.f` | `vibrate` | `Boolean` | `true` | Bật/tắt rung thiết bị (`Gdx.input.vibrate`) |
| **`game_settings`** | `f9.f`, `f9.c` | `language` | `String` | `"en"` (hoặc theo Locale máy) | Mã ngôn ngữ hiện tại (`en`, `vi`, `es`, `pt`, `fr`, `de`, `it`, `ru`, `ja`, `ko`, `hi`) |
| **`game_settings`** | `f9.f`, `p7.a` | `ads_removed` | `Boolean` | `false` | Cờ xác nhận đã mua gói xóa quảng cáo (`pack1`) |
| **`game_settings`** | `f9.f`, `p7.a` | `no_ad` | `Boolean` | `false` | Cờ đồng bộ trạng thái xóa quảng cáo |
| **`game_settings`** | `p7.a` (`k0()`, `h0()`) | `fullscreen_ad_show_count` | `Int` | `0` | Tổng số lần đã hiển thị quảng cáo toàn màn hình (Interstitial/AppOpen) |
| **`game_settings`** | `p7.a` (`k0()`) | `next_ad_show_threshold` | `Int` | `5` | Ngưỡng số lần xem quảng cáo tiếp theo sẽ tự động bật Popup mời mua gói No Ads |
| **`game_settings`** | `p7.a` (`k0()`) | `ad_threshold_step` | `Int` | `5` | Bước nhảy tăng dần (+3 mỗi lần) để tính ngưỡng bật Popup No Ads tiếp theo |
| **`Save`** *(Legacy)* | `p7.a` (`N()`, `b0()`) | `no_ad` | `String` | `""` | Khoá tương thích ngược lưu chuỗi `"true"` khi đã mua gói xóa quảng cáo |

### 7.3. Quản lý Trạng thái Tạm thời trong RAM (In-Memory State)
- `MenuScreen.D` (`float`): Lưu tọa độ cuộn `ScrollY` của danh sách 50 trò chơi trong phiên làm việc hiện tại.
- `r7.e.f70585g` (`int`, khởi tạo = `5`): Bộ đếm ngược số ván chơi hoàn thành trong phiên để kích hoạt `RateUsDialog` (`r7.i`).
- `com.mygdx.screen.a.f60799r` (`String`): Lưu chế độ chơi của màn hình hiện tại (`"bot"`, `"2player"`, `"3player"`, `"4player"`).
- `com.mygdx.screen.a.f60800s` (`int`): Lưu độ khó AI hoặc cấu hình phụ của màn hình hiện tại.

---

## 8. Mạng, Kết nối, Play Asset Delivery (PAD) & Firebase Remote Config

Mặc dù là một tựa game Offline (không có máy chủ đấu mạng nhiều người chơi qua Internet), `Board World` tích hợp **3 dịch vụ mạng đám mây quan trọng** của Google:

### 8.1. Google Play Asset Delivery (PAD) — Gói mở rộng `"pack0"` (`p7.c` & `q7.g`)
Để giữ dung lượng tải ban đầu của APK/AAB trên Google Play ở mức tối thiểu, nhà phát triển chỉ đóng gói sẵn **6 mini-game** (`crocodile`, `pirate`, `tiktaktoe`, `gobblet`, `connect4`, `popcorn`) vào thư mục `assets/` của Base APK. **44 mini-game còn lại** được tách vào gói tài nguyên on-demand tên là **`"pack0"`** (danh sách 249 tệp `.atlas`, `.png`, `.jpg`, `.ogg`, `.p` nằm trong `assets/atlas/pack0_files.txt`).

- **Cơ chế Kiểm tra & Định tuyến Đường dẫn (`q7.g.java` & `p7.c.java`)**:
  1. Khi khởi động, `q7.g.d()` đọc dòng đầu tiên của `atlas/pack0_files.txt` (`atlas/anquan0.atlas`) và kiểm tra xem tệp này có tồn tại sẵn trong `Gdx.files.internal(...)` hay không (dành cho bản build đầy đủ/dev).
  2. Nếu không có trong internal assets, `p7.c` sử dụng `AssetPackManagerFactory.getInstance(context)` để kiểm tra `getPackLocation("pack0")`.
  3. Nếu gói `"pack0"` đã được tải về máy, `AssetPackLocation.assetsPath()` trả về đường dẫn thư mục tuyệt đối trên bộ nhớ thiết bị, và `q7.g.f(String path)` sẽ tự động nạp tài nguyên của 44 game đó thông qua `Gdx.files.absolute(pack0RootPath + "/" + path)` thay vì `Gdx.files.internal(path)`!
  4. Nếu người dùng bấm vào một trong 44 game khi chưa tải `"pack0"`, `MenuScreen` mở `r7.b` (`Pack0DownloadDialog`) và gọi `AssetPackManager.fetch(Collections.singletonList("pack0"))`, theo dõi tiến trình thời gian thực qua `AssetPackStateUpdateListener` (`PENDING`, `DOWNLOADING`, `TRANSFERRING`, `COMPLETED`, `FAILED`, `WAITING_FOR_WIFI`).

### 8.2. Firebase Remote Config, Analytics & Crashlytics (`p7.b.java`)
Class `p7.b` (128 dòng) quản lý toàn bộ kết nối Firebase (với cấu hình trong `res/values/strings.xml`: `project_id = "zenboardworldgoh"`, `google_app_id = "1:405036351446:android:821bdbcab2aa6f327aae77"`):
- **Firebase Remote Config**:
  - Thời gian fetch tối thiểu: `3600` giây (1 giờ).
  - Giá trị mặc định khởi tạo qua `HashMap`:
    - Key: **`"interstitial_interval_seconds"`** -> Default Value: **`80L`** (80 giây giữa 2 lần hiển thị quảng cáo xen kẽ Interstitial).
  - Khi `fetchAndActivate()` hoàn tất, `p7.b` đọc `getLong("interstitial_interval_seconds")`; nếu giá trị hợp lệ nằm trong khoảng `(0, 500)`, hệ thống gọi callback cập nhật trực tiếp biến `p7.a.f69304n = seconds * 1000L`.
- **Firebase Analytics (`FirebaseAnalytics`)**:
  - Ghi nhận các sự kiện tùy chỉnh thông qua `p7.b.a(String eventName)` và `b(String key, String value)` khi người chơi chọn game hoặc tương tác.
- **Firebase Crashlytics (`FirebaseCrashlytics`)**:
  - Tự động thu thập stacktrace lỗi nghiêm trọng, đồng thời nhận các non-fatal exceptions từ bộ bảo vệ `MainLooper` (`p7.g`) thông qua `FirebaseCrashlytics.getInstance().recordException(th)`.

### 8.3. Google Play In-App Update (`p7.f.java`) & In-App Review (`p7.e.java`)
- **`p7.f` (`AndroidUpdateController`)**: Kiểm tra phiên bản mới trên Google Play qua `AppUpdateManager.getAppUpdateInfo()`. Nếu `updateAvailability() == UPDATE_AVAILABLE` và hỗ trợ `AppUpdateType.FLEXIBLE` (`0`), ứng dụng tự động tải bản cập nhật ngầm và khi đạt trạng thái `InstallStatus.DOWNLOADED` (`11`), hiển thị `r7.c` (`FlexibleUpdateReadyDialog`) trên màn hình game để người dùng bấm khởi động lại.
- **`p7.e` (`AndroidReviewController`)**: Sử dụng `ReviewManagerFactory.create(activity)` gọi `requestReviewFlow()` và `launchReviewFlow()`. Nếu người dùng đã đánh giá hoặc quota của Google Play bị giới hạn, nó tự động fallback sang mở trang Google Play Store (`https://play.google.com/store/apps/details?id=com.boardworld`).

---

## 9. Quảng cáo (Ads), Hệ thống Mediation (10 Ad Networks) & Tracking

Toàn bộ logic quảng cáo nằm trong class **`p7.a`** (`AndroidAdController`, 620 dòng), sử dụng **Google Mobile Ads Next-Gen SDK** (`com.google.android.libraries.ads.mobile.sdk.*`) kết hợp với **Google UMP (User Messaging Platform)** để xin quyền đồng ý GDPR/CCPA trước khi nạp quảng cáo.

### 9.1. Bảng Tổng hợp Toàn bộ Mã Đơn vị Quảng cáo (Ad Unit IDs) & Cấu hình

| Loại Quảng cáo | AdMob Ad Unit ID / Key | Biến/Phương thức trong `p7.a` | Cơ chế Hoạt động & Tần suất Hiển thị |
| :--- | :--- | :--- | :--- |
| **AdMob App ID** | `ca-app-pub-1015023790649631~1481078727` | `AndroidManifest.xml` | Định danh ứng dụng trên hệ thống AdMob |
| **App Open Ad** | `ca-app-pub-1015023790649631/4445771538` | `f69297g` / `Q()`, `g0()` | Hiển thị 1 lần khi vừa vào `MenuScreen` (`d()`) và mỗi khi người dùng mở lại app từ nền (`onWindowFocusChanged`), thời hạn hiệu lực cache **4 giờ** (`14.400.000 ms`) |
| **Adaptive Banner** | `ca-app-pub-1015023790649631/9167997051` | `f69294d` / `S()` | Neo cố định ở đáy màn hình (`FrameLayout`), tự động tính chiều rộng theo `DisplayMetrics` |
| **Interstitial Ad** | `ca-app-pub-1015023790649631/6541833715` | `f69295e` / `U()`, `a(Runnable)` | Hiển thị khi bấm **Replay** ở cuối ván chơi hoặc khi bấm **Yes** quay về `MenuScreen`, với điều kiện khoảng cách từ lần hiện trước $\ge$ **`80.000 ms` (80 giây)** (cấu hình qua Remote Config) |
| **Rewarded Ad** | `ca-app-pub-1015023790649631/3915670374` | `f69296f` / `W()`, `c(Runnable)` | Được nạp sẵn (`W()`) và tự động nạp lại khi đóng, sẵn sàng cho tính năng nhận thưởng |

### 9.2. Hệ sinh thái 10 Mạng Quảng cáo (Ad Mediation Networks)
Thông qua việc phân tích các package trong `classes.dex`–`classes6.dex` và các `MediationAdapter` trong `AndroidManifest.xml`, ứng dụng tích hợp hệ thống Mediation đồ sộ gồm **10 mạng quảng cáo**:
1. **Google AdMob / Google Mobile Ads Next-Gen SDK** (`com.google.android.libraries.ads.mobile.sdk`)
2. **AppLovin MAX** (`com.applovin.mediation.adapters.GoogleMediationAdapter`, SDK Key nhúng trong Manifest)
3. **IronSource / Unity LevelPlay** (`com.ironsource.adapters.custom.bmwf.BMWFCustomAdapter`, kèm **IronSource AdQuality SDK**)
4. **Unity Ads** (`com.google.ads.mediation.unity.UnityMediationAdapter`, `com.unity3d.ads`)
5. **Meta Audience Network (Facebook Ads)** (`com.google.ads.mediation.facebook.FacebookMediationAdapter`, `com.facebook.ads`)
6. **ByteDance Pangle (TikTok Ads)** (`com.google.ads.mediation.pangle.PangleMediationAdapter`, `com.bytedance.sdk.openadsdk` v8.2.0.4)
7. **Mintegral (MBridge)** (`com.google.ads.mediation.mintegral.MintegralMediationAdapter`, `com.mbridge.msdk`)
8. **Liftoff Monetize (Vungle)** (`com.google.ads.mediation.vungle.VungleMediationAdapter`, `com.vungle.ads`)
9. **InMobi** (`com.google.ads.mediation.inmobi.InMobiMediationAdapter`, `com.inmobi.ads`)
10. **DT Exchange (Fyber)** (`com.fyber.inneractive.sdk`)

Ngoài ra, ứng dụng còn tích hợp **TikTok Business AppEvents SDK** (`com.tiktok.TikTokBusinessSdk`) để đo lường chiến dịch User Acquisition (UA).

---

## 10. Thanh toán Trong Ứng dụng (Google Play Billing v9.1.0) & Logic Paywall

### 10.1. Kiến trúc Thanh toán (`p7.d.java` — `AndroidBillingController`)
Class `p7.d` (279 dòng) triển khai giao diện `n7.c` bằng thư viện **Google Play Billing Client v9.1.0**:
- **Loại sản phẩm (`ProductType`)**: `BillingClient.ProductType.INAPP` (Mua đứt 1 lần - One-time Purchase).
- **Mã Sản phẩm (Product ID / SKU)**: **`"pack1"`** (`p7.d.f69349a`, dòng 33).
- **Giá mặc định khi chưa nạp kịp từ Google Play**: **`"$1.99"`** (`this.f69354f = "$1.99"`).
- **Luồng Khởi tạo & Khôi phục Giao dịch Tự động (`q()`, `m()`, `o()`)**:
  1. Sau khi `AndroidLauncher` khởi tạo 500ms, `p7.d.q()` gọi `BillingClient.startConnection(...)` trên luồng nền.
  2. Ngay khi `onBillingSetupFinished` trả về `BillingResponseCode.OK`:
     - Gọi `o()` (`queryProductDetailsAsync` cho `"pack1"`) để lấy chuỗi giá bản địa hóa (`getOneTimePurchaseOfferDetails().getFormattedPrice()`) lưu vào `this.f69354f`.
     - Gọi `m()` (`queryPurchasesAsync` cho `ProductType.INAPP`) để kiểm tra lịch sử mua hàng của tài khoản Google Play hiện tại.
  3. Trong `k(Purchase)`: Nếu tìm thấy giao dịch `"pack1"` có `getPurchaseState() == Purchase.PurchaseState.PURCHASED`:
     - Nếu giao dịch chưa được xác nhận (`!purchase.isAcknowledged()`), gọi `BillingClient.acknowledgePurchase(...)`.
     - Gọi `p7.a.b0()` để kích hoạt trạng thái xóa quảng cáo vĩnh viễn.

### 10.2. Thuật toán Tự động Kích hoạt Popup "Remove Ads" (`p7.a.k0()`, dòng 583–605)
Ngoài việc người dùng chủ động bấm vào nút `btNoAd` trên `MenuScreen`, trò chơi còn có một thuật toán thông minh tự động mời mua gói xóa quảng cáo sau khi người chơi đã xem một số lượng quảng cáo toàn màn hình nhất định:
- Mỗi khi một quảng cáo toàn màn hình (Interstitial hoặc App Open) đóng lại, hàm `p7.a.k0()` tăng biến đếm `fullscreen_ad_show_count` lên `1`.
- Khi `fullscreen_ad_show_count >= next_ad_show_threshold`:
  - Hệ thống tính bước nhảy mới: `ad_threshold_step = ad_threshold_step + 3`.
  - Cập nhật ngưỡng tiếp theo: `next_ad_show_threshold = fullscreen_ad_show_threshold + ad_threshold_step`.
  - Như vậy, chuỗi số lần xem quảng cáo kích hoạt Popup mời mua No Ads tuân theo cấp số cộng bậc hai: **Lần thứ 5 -> Lần thứ 13 (+8) -> Lần thứ 24 (+11) -> Lần thứ 38 (+14) -> Lần thứ 55 (+17)...**
  - Khi đạt ngưỡng, `p7.a` đặt cờ `this.f69311u = true`, để ngay khi màn hình game render khung hình tiếp theo, `r7.j` (`RemoveAdsDialog`) sẽ tự động bật lên!


---

## 11. Đa ngôn ngữ (Localization - 11 Ngôn ngữ) & Cấu hình

### 11.1. Kiến trúc Quản lý Đa ngôn ngữ (`f9.c.java` & `assets/i18n/`)
Hệ thống bản địa hóa được cài đặt tại class **`f9.c`** (`I18nManager`), sử dụng `com.badlogic.gdx.utils.I18NBundle` đọc bộ tệp `assets/i18n/Bundle*.properties` (mỗi tệp gồm **430 dòng / khoảng 425 khóa chuỗi** dịch đầy đủ giao diện chung, luật chơi của từng mini-game, toàn bộ 32 thẻ Cơ hội/Khí vận và 28 ô đất Cờ Tỷ Phú, cùng thông báo tải gói `pack0`).

### 11.2. Bảng Ánh xạ 11 Ngôn ngữ Được Hỗ trợ (`r7.g.java` & `f9.c.java`)

| STT | Mã Locale (`f9.c`) | Ngôn ngữ | Tệp Tài nguyên trong `assets/i18n/` | Sprite Quốc kỳ trong `menu0.atlas` (`r7.g`) | Phông chữ (`BitmapFont`) |
| :---: | :---: | :--- | :--- | :--- | :--- |
| 1 | `en` | Tiếng Anh (Mặc định) | `Bundle.properties` | `menu/atlas0/menu/flag/lang_eng.png` | `font.fnt` / `font_line.fnt` |
| 2 | `vi` | Tiếng Việt | `Bundle_vi.properties` | `menu/atlas0/menu/flag/lang_vn.png` | `font_kr.fnt` |
| 3 | `es` | Tiếng Tây Ban Nha | `Bundle_es.properties` | `menu/atlas0/menu/flag/lang_spain.png` | `font.fnt` / `font_line.fnt` |
| 4 | `pt` | Tiếng Bồ Đào Nha | `Bundle_pt.properties` | `menu/atlas0/menu/flag/lang_port.png` | `font.fnt` / `font_line.fnt` |
| 5 | `fr` | Tiếng Pháp | `Bundle_fr.properties` | `menu/atlas0/menu/flag/lang_fran.png` | `font.fnt` / `font_line.fnt` |
| 6 | `de` | Tiếng Đức | `Bundle_de.properties` | `menu/atlas0/menu/flag/lang_ger.png` | `font.fnt` / `font_line.fnt` |
| 7 | `it` | Tiếng Ý | `Bundle_it.properties` | `menu/atlas0/menu/flag/lang_ita.png` | `font.fnt` / `font_line.fnt` |
| 8 | `ru` | Tiếng Nga | `Bundle_ru.properties` | `menu/atlas0/menu/flag/lang_rus.png` | `font_kr.fnt` |
| 9 | `ja` | Tiếng Nhật | `Bundle_ja.properties` | `menu/atlas0/menu/flag/lang_jap.png` | `font_kr.fnt` |
| 10 | `ko` | Tiếng Hàn | `Bundle_ko.properties` | `menu/atlas0/menu/flag/lang_kor.png` | `font_kr.fnt` |
| 11 | `hi` | Tiếng Hindi (Ấn Độ) | `Bundle_hi.properties` | `menu/atlas0/menu/flag/lang_india.png` | `font_kr.fnt` |

- **Cơ chế Tự động Chọn Font (`q7.d.h(String fontName)`)**:
  - Khi ngôn ngữ hiện tại không phải là bảng chữ cái Latin cơ bản (ví dụ `vi`, `ru`, `ja`, `ko`, `hi`), `q7.d` tự động chuyển hướng yêu cầu lấy `"font"` hoặc `"font_line"` sang bộ phông chữ đa ngôn ngữ **`font_kr.fnt`** (gồm 4 trang texture `font_kr1.png`..`font_kr4.png`) để hiển thị chính xác toàn bộ dấu tiếng Việt, chữ Kirin, Kanji/Kana, Hangul và Devanagari.

---

## 12. Đồ họa, Texture Atlas, Spine 2D, Box2D, Âm thanh & Cơ chế Mã hóa `"fire"`

### 12.1. Phân tích Cơ chế Bảo vệ Tài nguyên Đồ họa bằng Magic Header `"fire"` (`q7.h.java`)
Khi kiểm tra các tệp ảnh `.png` và `.jpg` trong `Decompiled/resources/assets/atlas/` hoặc `games/`, các trình xem ảnh thông thường có thể báo lỗi định dạng nếu tệp đã được đóng gói qua công cụ bảo vệ của nhà phát triển. Nguyên nhân nằm ở class **`q7.h`** (`EncryptedFileHandle`, 81 dòng):

```java
// Trích xuất logic từ q7/h.java (dòng 12-46)
public class h extends i3.a { // Kế thừa com.badlogic.gdx.files.FileHandle
    public static final byte[] f70268c = {102, 105, 114, 101}; // ASCII: "fire"

    @Override
    public InputStream read() {
        InputStream inputStreamRead = this.f70269b.read();
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStreamRead, 4);
        byte[] bArr = new byte[4];
        int i10 = pushbackInputStream.read(bArr);
        // Nếu 4 byte đầu tiên KHÔNG phải là "fire" (102, 105, 114, 101), đẩy trả lại stream
        if (i10 == 4 && !Arrays.equals(bArr, f70268c)) {
            pushbackInputStream.unread(bArr, 0, i10);
        }
        return pushbackInputStream;
    }
}
```
- **Cơ chế Hoạt động**:
  - Công cụ build của studio có thể chèn 4 byte tiền tố `0x66 0x69 0x72 0x65` (chuỗi ASCII **`"fire"`**) vào đầu tệp ảnh `.png`/`.jpg` để làm hỏng chữ ký tệp chuẩn (`89 50 4E 47` của PNG hoặc `FF D8 FF` của JPEG), ngăn chặn các công cụ quét/trích xuất ảnh tự động.
  - Khi trò chơi chạy, `q7.d` đăng ký hai bộ nạp tùy chỉnh là **`q7.e`** (`CustomTextureLoader`) và **`q7.f`** (`CustomTextureAtlasLoader`) vào `AssetManager`. Cả hai bộ nạp này đều bọc `FileHandle` gốc bằng `new q7.h(fileHandle)`.
  - Khi đọc luồng byte (`read()`), `q7.h` dùng `PushbackInputStream` đọc thử 4 byte đầu: nếu đúng là `"fire"`, nó bỏ qua 4 byte này và trả về phần luồng ảnh PNG/JPG chuẩn phía sau cho bộ giải mã OpenGL của LibGDX; nếu không có `"fire"`, nó `unread()` trả lại 4 byte đó để đọc bình thường!

### 12.2. Cấu trúc Texture Atlas & Spine 2D Skeleton
1. **Gói Khởi động (`first/`)**:
   - `first/atlas/loading.atlas` + `loading.png`: Chứa thanh tiến trình màn hình chờ.
   - `first/spine/logo/Logo.atlas` + `Logo.png` + `Logo.skel`: Hoạt ảnh xương 2D (**Spine 2D Runtime**) hiển thị logo `Board World` chuyển động mượt mà trên `LoadingScreen`.
2. **Gói Sảnh Chính (`atlas/menu0.atlas`)**:
   - Gồm 3 trang texture lớn `2048×2048` (`menu0.png`, `menu0-2.png`, `menu0-3.png`) định dạng `RGBA8888`, bộ lọc `MipMapLinearLinear, Linear`.
   - Chứa toàn bộ biểu tượng của 50 mini-game (`menu_icons_icon_*`), khung kệ gỗ (`menu_shelf`), các khung hộp thoại (`ui_popup_gameover`, `ui_popup_htp`, `ui_popup_small`, `ui_popup_title`), nút bấm (`ui_btn_btn_green1`, `btn_blue1`, `btn_oran1`, `btn_red2`), và cờ 11 quốc gia (`menu_flag_lang_*`).
3. **Các Gói Mini-Game Bundled (`atlas/`)**:
   - `connect40.atlas` (`connect40.png`)
   - `crocodile0.atlas` (`crocodile0.png`, `crocodile0-2.png`)
   - `gobblet0.atlas` (`gobblet0.png`)
   - `pirate0.atlas` (`pirate0.png`, `pirate0-2.png`)
   - `popcorn0.atlas` (`popcorn0.png`, `popcorn0-2.png`)
   - `tiktaktoe0.atlas` (`tiktaktoe0.png`)
4. **44 Gói Mini-Game Mở rộng (`pack0_files.txt`)**:
   - Từ `atlas/anquan0.atlas` đến `atlas/woodenmemory0.atlas`, cùng hiệu ứng hạt (`games/battleship/particle/ship_ex.p`, `games/jack/particle/cloudExplosion.p`).

### 12.3. Hệ thống Âm thanh & Ánh xạ Đuôi Mở rộng `.mp3` -> `.ogg` (`q7.d.java`)
Một chi tiết kỹ thuật rất thú vị trong `q7.d.s(String path)` và `q7.d.o(String path)`:
- Trong mã nguồn các màn hình game, lập trình viên gọi phát âm thanh bằng đuôi `.mp3`, ví dụ: `q7.d.i().s("menu/sound/pop.mp3").play()` hoặc `"games/anquan/sound/drop1.mp3"`.
- Tuy nhiên, toàn bộ tệp âm thanh thực tế trong `assets/` đều được nén ở định dạng **Ogg Vorbis (`.ogg`)** để tối ưu dung lượng và độ trễ giải mã trên Android!
- Hàm `q7.d` tự động thực hiện `path.replace(".mp3", ".ogg")` trước khi truy xuất từ `AssetManager`, sau đó bọc đối tượng `Sound` trong `q7.c` và `Music` trong `q7.b` để tự động kiểm tra `f9.f.e()` (Sound enabled) và `f9.f.d()` (Music enabled).

---

## 13. Thư viện Bên thứ ba (Third-Party SDKs) & Phụ thuộc

| Nhóm Chức năng | Tên Thư viện / SDK | Package / Phiên bản phát hiện | Mục đích sử dụng |
| :--- | :--- | :--- | :--- |
| **Game Engine** | **LibGDX** | `com.badlogic.gdx.*` | Engine đồ họa OpenGL ES 2.0, Scene2D UI, Audio, Input, Math |
| **Vật lý 2D** | **Box2D (LibGDX Extension)** | `com.badlogic.gdx.physics.box2d.*` | Mô phỏng vật lý va chạm trong Carrom, Hockey, Soccer, SlingPuck, Crokinole |
| **Hoạt ảnh Xương** | **Spine 2D Runtime** | `com.esotericsoftware.spine.*` | Render hoạt ảnh xương `.skel` cho Logo màn hình Loading |
| **Google Play Core** | **Play Asset Delivery (PAD)** | `com.google.android.play.core.assetpacks.*` | Tải gói tài nguyên on-demand `"pack0"` (44 mini-game) |
| **Google Play Core** | **Play In-App Update & Review** | `com.google.android.play.core.appupdate.*`, `review.*` | Cập nhật ứng dụng nền (Flexible) & đánh giá 5 sao trong app |
| **Thanh toán (IAP)** | **Google Play Billing** | `com.android.billingclient.api.*` (**v9.1.0**) | Mua và khôi phục gói xóa quảng cáo một lần (`"pack1"`) |
| **Quản lý Quyền riêng tư**| **Google UMP SDK** | `com.google.android.ump.*` | Hộp thoại xin quyền đồng ý GDPR/CCPA cho quảng cáo |
| **Quảng cáo Chính** | **Google Mobile Ads Next-Gen SDK**| `com.google.android.libraries.ads.mobile.sdk.*` | Quản lý trung tâm Banner, Interstitial, App Open, Rewarded Ads |
| **Ad Mediation (9 SDK)**| **AppLovin MAX, IronSource (LevelPlay + AdQuality), Unity Ads, Meta Audience Network, ByteDance Pangle (v8.2.0.4), Mintegral (MBridge), Liftoff (Vungle), InMobi, DT Exchange (Fyber)** | Xem chi tiết tại Mục 9.2 | Đấu giá thời gian thực (Bidding/Waterfall) tối ưu hóa doanh thu eCPM |
| **Analytics & Cloud** | **Firebase Suite** | `com.google.firebase.analytics`, `remoteconfig`, `crashlytics` | Đo lường hành vi, cấu hình từ xa (`interstitial_interval_seconds`), báo cáo lỗi |
| **Attribution / UA** | **TikTok Business SDK** | `com.tiktok.*` (`TikTokBusinessSdk`) | Theo dõi cài đặt và sự kiện quảng cáo chiến dịch TikTok |
| **Mạng & Tiện ích** | **OkHttp3, Okio, Guava, Kotlin Coroutines** | `okhttp3.*`, `okio.*`, `com.google.common.*`, `kotlinx.*` | Hạ tầng mạng cho Firebase và các SDK quảng cáo |

---

## 14. Xử lý Đa luồng (Threading), Bất đồng bộ & Bảo vệ Crash Loop

### 14.1. Mô hình Đa luồng Giữa Android UI Thread, Background Executor & OpenGL Thread
Trong ứng dụng LibGDX, mọi thao tác cập nhật Scene2D (`Stage`, `Actor`, `Texture`) bắt buộc phải chạy trên **OpenGL Rendering Thread (`GLThread`)**, trong khi Google Mobile Ads, Billing và Play Asset Delivery yêu cầu chạy trên **Android Main Thread (`UI Thread`)** hoặc **Background Worker Thread**:
1. **Khởi tạo Bất đồng bộ (`p7.a` & `p7.d`)**:
   - `p7.a` sử dụng `ExecutorService` (`Executors.newSingleThreadExecutor()`) để gọi `MobileAds.initialize()` trên luồng nền, tránh gây đơ màn hình khởi động (ANR).
   - Các thao tác hiển thị quảng cáo (`g0()`, `i0()`, `j0()`, `S()`) luôn được điều phối về luồng chính của Android bằng `this.f69291a.runOnUiThread(...)`.
2. **Đồng bộ Callback về OpenGL Thread (`Gdx.app.postRunnable`)**:
   - Khi người dùng đóng quảng cáo Interstitial hoặc khi trạng thái tải gói `pack0` thay đổi trên luồng Android (`p7.c`), callback cập nhật giao diện game luôn được đẩy sang OpenGL Thread thông qua `Gdx.app.postRunnable(runnable)` (`c3.i.f27912a.postRunnable(...)`), đảm bảo an toàn luồng (thread-safety) tuyệt đối cho контекст OpenGL.

### 14.2. Cơ chế Bảo vệ Vòng lặp Sự kiện `MainLooper` (`p7.g.java`)
Một điểm kỹ thuật rất đáng chú ý là class **`p7.g`** (43 dòng) được gọi ngay dòng đầu tiên của `AndroidLauncher.onCreate()`:
```java
// Trích xuất logic từ p7/g.java
public static void a() {
    new Handler(Looper.getMainLooper()).post(new Runnable() {
        @Override
        public void run() {
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    if (!p7.g.c(th)) {
                        throw th; // Ném lại các lỗi nghiêm trọng khác
                    }
                    // Nếu là lỗi "InputEvent ... recycled twice", ghi log lên Crashlytics và giữ app sống!
                    FirebaseCrashlytics.getInstance().recordException(th);
                }
            }
        }
    });
}
```
- **Hàm kiểm tra `p7.g.c(Throwable th)`**: Kiểm tra xem ngoại lệ có phải là `IllegalStateException` với thông điệp chứa cả hai cụm từ **`"InputEvent"`** và **`"recycled twice"`** hay không.
- **Ý nghĩa Kỹ thuật**: Trên một số thiết bị Android khi kết hợp `GLSurfaceView` của LibGDX (nhận cảm ứng đa điểm tốc độ cao trong các game như *Air Hockey*, *Sling Puck*, *Mole Smash*) với các lớp phủ WebView quảng cáo, Android có thể ném lỗi `IllegalStateException: Specified InputEvent ... has already been recycled twice`. Nhờ vòng lặp bảo vệ `Looper.loop()` trong `p7.g`, ngoại lệ này bị bắt gọn, gửi báo cáo non-fatal lên Crashlytics mà **không làm văng (crash) trò chơi của người dùng**!

---

## 15. Cơ chế Bảo mật, Chống Dịch ngược (R8/ProGuard) & Obfuscation

1. **Mức độ Làm rối Mã nguồn (Code Obfuscation)**:
   - Ứng dụng đã bật **R8 / ProGuard** khi đóng gói bản Release:
     - Các package tiện ích, cầu nối nền tảng, hộp thoại, và lớp hỗ trợ AI/vật lý được đổi tên thành các định danh ngắn 2 ký tự: `n7` đến `z7`, `a8` đến `z8`, `a9` đến `f9`.
     - Tên biến thành viên và phương thức nội bộ được rút gọn thành `a`, `b`, `c`... (JADX tự động đánh số lại như `f60782a`, `b1()`, `c1()`).
   - **Các phần KHÔNG bị làm rối**:
     - Toàn bộ 52 class màn hình trong `com.mygdx.screen.**` (`MenuScreen`, `LoadingScreen`, `AnQuanScreen`, `MonopolyScreen`...) và `com.mygdx.AssetPackController` được giữ nguyên tên gốc.
     - Toàn bộ chuỗi hằng số cấu hình, khóa `SharedPreferences`, mã đơn vị quảng cáo AdMob, và các câu lệnh ghi log tiếng Việt (`Log.d`, `Log.i`, `Log.w`, `Log.e`) vẫn giữ nguyên dạng văn bản thuần (plaintext).
2. **Bảo vệ Tài nguyên (`q7.h`)**:
   - Sử dụng cơ chế tiền tố 4 byte `"fire"` (`0x66 0x69 0x72 0x65`) thông qua `q7.h` như đã phân tích chi tiết ở Mục 12.1.
3. **Cấu hình Bảo mật Mạng (`res/xml/network_security_config.xml`)**:
   - Cho phép kết nối cleartext HTTP đối với `127.0.0.1` / `localhost` (phục vụ caching video cục bộ của các SDK quảng cáo như Mintegral/Vungle) và tin cậy chứng chỉ hệ thống (`@system`).

---

## 16. Phát hiện Mã thừa (Dead Code), Debug Logs & Dấu vết Nhà phát triển

Quá trình dịch ngược phát hiện nhiều dấu vết thú vị giúp xác định chính xác nguồn gốc và quy trình phát triển của dự án:

1. **Đường dẫn Máy tính Cá nhân của Lập trình viên bị rò rỉ trong Mã nguồn Sản xuất (`PirateScreen.java:552`)**:
   - Trong phương thức `PirateScreen.j1()` (một hàm công cụ căn chỉnh tọa độ khe cắm kiếm trên thùng gỗ), lập trình viên đã để sót đường dẫn tuyệt đối trên ổ cứng Windows cá nhân:
     ```java
     // com/mygdx/screen/pirate/PirateScreen.java - dòng 552
     c3.i.f27916e.a("c:/Users/anhdu/OneDrive/Documents/Libgdx2026/boardworld/assets/games/pirate/slots_config.json")
         .writeString(new com.badlogic.gdx.utils.q().k(arrayList), false);
     ```
   - Từ đường dẫn này, ta biết chính xác:
     - Tên người dùng Windows của tác giả: **`anhdu`**
     - Thư mục dự án: **`OneDrive/Documents/Libgdx2026/boardworld`**
2. **Hệ thống Log Debug Tiếng Việt Dày đặc trong Toàn bộ Package `p7.*` và `q7.*`**:
   - Nhà phát triển sử dụng rất nhiều `Log.d`/`Log.i`/`Log.w`/`Log.e` bằng tiếng Việt có dấu kèm biểu tượng cảm xúc (emoji) chưa được loại bỏ bởi ProGuard (`-assumenosideeffects class android.util.Log` chưa được cấu hình):
     - `p7.a` (`AdManager`): `"Bắt đầu quy trình khởi tạo Ads và UMP..."`, `"Không có mạng, bỏ qua khởi tạo Ads."`, `"Đang tải AppOpenAd..."`, `"AppOpenAd đã tải thành công!"`, `"Không thể hiển thị AppOpenAd vì đang có quảng cáo toàn màn hình khác hiển thị."`, `"Khởi tạo lại quảng cáo do có kết nối mạng."`
     - `p7.b` (`FirebaseManager`): `"Remote Config 'interstitial_interval_seconds' updated to: ..."`
     - `p7.c` (`AssetPack`): `"pack0 chưa cài → bắt đầu tải (size=..."`, `"pack0 DOWNLOADING: ..."`, `"pack0 COMPLETED — mở khóa 44 game!"`, `"pack0 WAITING_FOR_WIFI — cần xác nhận dùng dữ liệu di động"`
     - `p7.d` (`BillingManager`): `"Bắt đầu kết nối BillingClient..."`, `"Giao dịch đang chờ xử lý (Pending)..."`
     - `p7.g` (`CrashGuard`): `"Bắt được lỗi hệ thống Android (InputEvent recycled twice) - Đã chặn crash thành công!"`
3. **Danh sách 9 Tựa Game Khác Cùng Studio (`r7.h.java` — `MoreGamesDialog`)**:
   - Mảng hằng số `r7.h.f70615f` tiết lộ danh mục 9 sản phẩm anh em của nhà phát triển (GOH / Geda / Capybara Studio):
     1. `com.goh.chickenshooter`
     2. `game.capybara.adventure`
     3. `com.noithu`
     4. `game.relax.capybara`
     5. `com.geda.matino`
     6. `com.sort.perfect.satisplay`
     7. `com.matteo`
     8. `com.dinosaur.eggshoot`
     9. `game.barry.world.adventure`
4. **Chuỗi Hướng dẫn Dư thừa trong `Bundle.properties` cho các Mini-Game đã bị lược bỏ hoặc chưa đưa vào Menu**:
   - Trong `assets/i18n/Bundle.properties` và `Bundle_vi.properties`, có các khóa hướng dẫn của **8 trò chơi không xuất hiện trong mảng 50 game của `MenuScreen.B`**:
     - `mahjong_tut1..3` (Mạt chược Tre/Chấm)
     - `plinko_tut1..3` (Thả bóng Plinko - thậm chí vẫn còn icon `menu_icons_icon_plinko` trong `menu0.atlas`!)
     - `domino_tut1..4` (Cờ Domino)
     - `checkers_tut1..4` (Cờ Đam Checkers - vẫn còn icon `menu_icons_icon_checker` trong `menu0.atlas`!)
     - `duckandfriends_tut1` (Dùng vợt bắt Capybara)
     - `tictactoebolt_tut1..3` (Tic Tac Toe biến mất quân thứ 4)
     - `brainbolt_tut1..4` (Trí nhớ ánh sáng Brain Bolt)
     - `oddeven_tut1..5` (Chẵn Lẻ), `guesswho_tut1..4` (Đoán Nhân Vật), `rockpaperscissor_tut1` (Oẳn Tù Tì).

---

## 17. Tương thích Thiết bị, Màn hình & Quản lý Bộ nhớ (Memory/VRAM)

1. **Co giãn Tỷ lệ Màn hình Đa Thiết bị (`ExtendViewport` 1080×1920)**:
   - Mọi màn hình đều lấy chiều rộng thực tế `f60783b.i()` và chiều cao thực tế `f60783b.h()` để căn giữa bàn cờ (`setPosition(width / 2f, height / 2f, Align.center)`).
   - Các bàn cờ nằm ngang như *Ô Ăn Quan* (`AnQuanScreen`) hoặc *Carrom* xoay trực tiếp `Group` bàn cờ `-90°` quanh tâm, giúp hai người chơi ngồi đối diện nhau qua chiếc điện thoại đặt dọc có thể thao tác thuận tiện từ hai đầu màn hình.
2. **Quản lý Bộ nhớ Đồ họa (VRAM) & Vòng đời Asset (`q7.d.java`)**:
   - Nếu nạp đồng thời cả 50 bộ Texture Atlas (`2048×2048` RGBA8888 $\approx 16\text{ MB VRAM/trang}$) vào RAM, ứng dụng sẽ lập tức bị tràn bộ nhớ (`OutOfMemoryError`).
   - Để giải quyết, `q7.d` phân tách tài nguyên theo từng khóa trò chơi (`assets/atlas/game_assets.txt`):
     - Chỉ giữ thường trực gói `"first"` và `"menu"` trong VRAM.
     - Khi người chơi chọn một mini-game từ `MenuScreen`, hàm `q7.d.v(gameName)` chỉ nạp đúng file `<gameName>0.atlas` và các file âm thanh của riêng game đó.
     - Ngay khi người chơi thoát mini-game về lại `MenuScreen`, hàm **`q7.d.C(gameName)`** lập tức gọi `AssetManager.unload(...)` cho toàn bộ Texture, Atlas và Sound của mini-game vừa thoát, giải phóng hoàn toàn VRAM!

---

## 18. Luồng Dữ liệu Tổng thể (End-to-End Data Flow)

```mermaid
flowchart LR
    subgraph Storage["1. Lưu trữ Cục bộ & Tài nguyên"]
        APK["Base APK Assets<br/>(6 Games + menu0.atlas + i18n)"]
        PAD["Play Asset Delivery 'pack0'<br/>(44 Games trên bộ nhớ máy)"]
        Prefs[("SharedPreferences<br/>'game_settings' & 'Save'")]
    end

    subgraph Cloud["2. Dịch vụ Đám mây (Google / Ads)"]
        RC["Firebase Remote Config<br/>(interstitial_interval_seconds)"]
        Billing["Google Play Billing v9.1.0<br/>(INAPP SKU: 'pack1')"]
        AdSDK["Google Mobile Ads + UMP<br/>(10 Mediation Networks)"]
    end

    subgraph Bridge["3. Tầng Cầu nối & Giải mã (p7.* / q7.* / f9.*)"]
        FireDec["q7.h: Stream Stripper<br/>(Bóc 4 byte header 'fire')"]
        AssetMgr["q7.d & q7.g: AssetLoader<br/>(Internal vs Absolute Path)"]
        AdCtrl["p7.a: AndroidAdController<br/>(Quản lý Timer & Paywall)"]
        I18n["f9.c & f9.f: I18n & Settings"]
    end

    subgraph Engine["4. Tầng Lõi LibGDX & AI (com.mygdx.*)"]
        Menu["MenuScreen<br/>(Lưới 50 Game + PAD UI)"]
        GameScr["50 Mini-Game Screens<br/>(Scene2D + Box2D)"]
        AIBot["Hệ thống AI Bot<br/>(c9.b, y7.a, s7.b, morris.a, newton.a)"]
    end

    APK --> FireDec
    PAD --> FireDec
    FireDec --> AssetMgr
    AssetMgr --> Menu
    AssetMgr --> GameScr

    Prefs <--> I18n
    Prefs <--> AdCtrl
    RC -->|Cập nhật chu kỳ 80s| AdCtrl
    Billing -->|Xác nhận mua 'pack1'| AdCtrl
    AdSDK <--> AdCtrl

    I18n --> Menu
    I18n --> GameScr
    AdCtrl <-->|AppOpen / Banner / Interstitial / NoAds Popup| Menu
    AdCtrl <-->|Interstitial khi Replay/Back| GameScr
    GameScr <-->|Tính toán nước đi tối ưu| AIBot
```

---

## 19. Đánh giá Bảo mật (Security Audit) & Điểm yếu Kiểm tra Cục bộ

Dưới góc độ kiểm toán bảo mật ứng dụng di động (Mobile Application Security Audit), kiến trúc của `Board World` v1.65 tồn tại **4 điểm yếu bảo mật mức độ Trung bình–Cao** liên quan đến xác thực quyền sở hữu phía máy khách (Client-side Trust) và lộ thông tin cấu hình:

### 19.1. Lưu trữ Trạng thái Mua hàng IAP ("Remove Ads") Không Mã hóa trong `SharedPreferences`
- **Cơ chế trong mã nguồn (`p7.a.java` & `p7.d.java`)**:
  - Khi khởi tạo `p7.a` (`dòng 104–113`), trạng thái đã xóa quảng cáo (`this.f69303m`) được đọc trực tiếp từ `SharedPreferences` thuần văn bản:
    ```java
    boolean z10 = sharedPreferences.getBoolean("ads_removed", false)
               || sharedPreferences.getBoolean("no_ad", false)
               || "true".equals(activity.getSharedPreferences("Save", 0).getString("no_ad", ""));
    this.f69303m = z10;
    ```
  - Đáng chú ý hơn, trong `p7.d.m()` (`queryPurchasesAsync` khi kiểm tra lịch sử Google Play), nếu người dùng không mua hàng trên Google Play, hàm `k(Purchase)` chỉ đơn giản là không gọi `b0()`, nhưng **không bao giờ đặt lại (reset) cờ `ads_removed` về `false`** nếu cờ đó đã từng được bật trong `SharedPreferences`!
- **Tác động**: Trên thiết bị đã root hoặc thông qua chỉnh sửa tệp cấu hình cục bộ, nếu giá trị `ads_removed` hoặc `no_ad` bị thay đổi thành `true`, ứng dụng sẽ vĩnh viễn vô hiệu hóa toàn bộ Banner, Interstitial và App Open Ads mà không bị Google Play Billing ghi đè lại.
- **Khuyến nghị Khắc phục (Defensive Remediation)**:
  1. Sử dụng `EncryptedSharedPreferences` (Android Jetpack Security) kết hợp Android Keystore để lưu trữ các cờ nhạy cảm.
  2. Trong `p7.d.m()`, khi `queryPurchasesAsync` trả về danh sách rỗng (khi có kết nối Google Play hợp lệ), cần đồng bộ lại trạng thái `ads_removed = false` để đảm bảo nguồn sự thật (Source of Truth) luôn thuộc về `BillingClient`.
  3. Xác minh chữ ký điện tử RSA/ECDSA của `Purchase.getOriginalJson()` bằng `Purchase.getSignature()` với Public Key của Google Play Console trước khi chấp nhận giao dịch trong `p7.d.k()`.

### 19.2. Cơ chế Kiểm tra Gói Mở rộng Play Asset Delivery (`q7.g.d()`) Dựa trên Sự tồn tại của 1 Tệp Duy nhất
- **Cơ chế trong mã nguồn (`q7.g.java`, dòng 59–76)**:
  - Hàm `q7.g.d()` đọc dòng đầu tiên của `atlas/pack0_files.txt` (chính là `atlas/anquan0.atlas`) và kiểm tra `Gdx.files.internal(firstLine).exists()`. Nếu trả về `true`, biến `f70266d` được gán bằng `true`, khiến `p7.c.isPackReady()` luôn trả về `true` và bỏ qua toàn bộ kiểm tra `AssetPackManager`!
- **Khuyến nghị Khắc phục**: Kiểm tra tính toàn vẹn của gói tài nguyên bằng mã băm (SHA-256 manifest) hoặc kiểm tra sự tồn tại của tài nguyên cụ thể ngay trước khi khởi tạo từng `Screen` để tránh văng ứng dụng (`GdxRuntimeException: Couldn't load file`) nếu tệp `pack0` bị thiếu một phần.

### 19.3. Cơ chế Bảo vệ Tài nguyên `"fire"` (`q7.h`) Không Có Khóa Bí mật
- **Phân tích**: Việc chèn 4 byte hằng số `"fire"` vào đầu tệp chỉ là bước làm rối định dạng (Obfuscation), không phải mã hóa mật mã học (Encryption). Vì `q7.h` chỉ cắt bỏ 4 byte đầu tiên mà không thực hiện giải mã XOR hay AES-CTR, toàn bộ phần dữ liệu hình ảnh phía sau vẫn nằm ở dạng nguyên bản.
- **Khuyến nghị Khắc phục**: Nếu cần bảo vệ tài sản đồ họa độc quyền, nên kết hợp nén/mã hóa phần header PNG (64–128 byte đầu) bằng thuật toán đối xứng nhẹ (như ChaCha20 hoặc AES-CTR với khóa sinh động từ chữ ký chứng chỉ APK `PackageInfo.signingInfo`).

### 19.4. Rò rỉ Đường dẫn Máy tính Cá nhân & Log Tiếng Việt trên Bản Production
- **Phân tích**: Đường dẫn `c:/Users/anhdu/OneDrive/Documents/Libgdx2026/boardworld/...` trong `PirateScreen.java` và hàng chục dòng `Log.d`/`Log.e` trong `p7.*` giúp việc dịch ngược và phân tích luồng hoạt động của ứng dụng trở nên dễ dàng hơn rất nhiều.
- **Khuyến nghị Khắc phục**:
  - Xóa bỏ hàm debug `j1()` ghi tệp cục bộ trong `PirateScreen.java`.
  - Thêm cấu hình sau vào `proguard-rules.pro` để R8 tự động loại bỏ toàn bộ lệnh gọi `android.util.Log` khi build bản Release:
    ```proguard
    -assumenosideeffects class android.util.Log {
        public static int v(...);
        public static int d(...);
        public static int i(...);
        public static int w(...);
    }
    ```

---

## 20. Tổng kết, Đánh giá Chất lượng Mã nguồn & Đề xuất Cải tiến

### 20.1. Bảng Điểm Đánh giá Kiến trúc & Kỹ thuật

| Tiêu chí Đánh giá | Điểm số (Thang 10) | Nhận xét Chuyên môn |
| :--- | :---: | :--- |
| **Kiến trúc Phần mềm & Phân tách Nền tảng** | **9.0 / 10** | Tách biệt rất sạch sẽ giữa lõi LibGDX (`com.mygdx`) và tầng Android Native (`p7.*`) thông qua hệ thống Bridge Interface (`n7.*`). |
| **Độ phong phú Gameplay & Thuật toán AI** | **9.5 / 10** | 50 mini-game được hoàn thiện chỉn chu; các thuật toán AI cho *Ô Ăn Quan* (`s7.b`), *Connect 4* (`y7.a`), *Gobblet* (`gobblet.a`), *TicTacToe* (`c9.b`), *Morris* (`morris.a`) rất thông minh và có chiều sâu. |
| **Quản lý Bộ nhớ & Tối ưu Dung lượng (PAD)** | **9.0 / 10** | Áp dụng xuất sắc Google Play Asset Delivery (`pack0`) để giảm kích thước tải ban đầu và giải phóng VRAM (`q7.d.C`) ngay khi thoát từng mini-game. |
| **Ổn định Hệ thống & Chống Crash** | **9.0 / 10** | Có cơ chế `p7.g` bọc `MainLooper` chặn lỗi `InputEvent recycled twice` của Android/LibGDX và tích hợp đầy đủ Firebase Crashlytics. |
| **Thiết kế Giao diện & Trải nghiệm Người dùng (UX)** | **7.5 / 10** | Phong cách kệ gỗ thân thiện, hỗ trợ 11 ngôn ngữ, tuy nhiên danh sách 25 hàng (50 game) chưa có bộ lọc theo thể loại hoặc thanh tìm kiếm nhanh. |
| **Bảo mật & Chống Gian lận Cục bộ** | **6.0 / 10** | Cờ IAP lưu plaintext trong `SharedPreferences`, chưa xác thực chữ ký giao dịch và còn để lộ log/đường dẫn máy phát triển. |
| **ĐIỂM TỔNG HỢP** | **8.5 / 10** | **Một sản phẩm Offline Casual Board Game Collection có chất lượng kỹ thuật và độ hoàn thiện rất cao.** |

### 20.2. Đề xuất Lộ trình Nâng cấp (Actionable Recommendations)
1. **Về Giao diện & Trải nghiệm Người dùng (Đã được hiện thực hóa trong gói `Redesign/` đi kèm báo cáo này)**:
   - Bổ sung **Thanh lọc Thể loại (Category Filter Tabs)**: *Tất cả (50)*, *Đấu với Máy (:bot - 19)*, *2-4 Người chơi*, *Trò chơi Mới (:new - 16)*, và *Đã mở khóa (6)* giúp người chơi không phải cuộn thủ công qua 25 kệ gỗ.
   - Bổ sung **Hệ thống Lưu Thống kê Người chơi (Player Stats & Match History)** bằng SQLite/Room để ghi nhận tỷ lệ thắng/thua khi đấu với Bot và lịch sử điểm số giữa bạn bè (xem mô hình cơ sở dữ liệu mẫu trong gói `Demo Data/`).
2. **Về Bảo mật & Tối ưu Bản Build**:
   - Áp dụng xác thực chữ ký giao dịch IAP (`Purchase.getSignature()`) và đồng bộ cờ `ads_removed` mỗi lần `queryPurchasesAsync` hoàn tất.
   - Loại bỏ các tệp hướng dẫn dư thừa và bật quy tắc strip `android.util.Log` trong R8.
