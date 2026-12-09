# ĐẶC TẢ GIAO DIỆN NGƯỜI DÙNG (UI/UX SCREEN SPECS) — BOARD WORLD v1.65

> **Độ phân giải Thiết kế Chuẩn (Virtual Viewport):** `1080 × 1920 px` (`ExtendViewport` - Tỷ lệ 9:16 Dọc)  
> **Engine Hiển thị:** LibGDX Scene2D (`Stage`, `Group`, `PolygonSpriteBatch`) + Android `RelativeLayout` (chứa Adaptive Banner Ad)  
> **Tài nguyên Atlas Chính:** `assets/atlas/menu0.atlas` (3 trang `2048×2048` RGBA8888: `menu0.png`, `menu0-2.png`, `menu0-3.png`)

---

## 1. Kiến trúc Khung Hiển thị Hệ thống (`AndroidLauncher.java`)

Trong `com.mygdx.android.AndroidLauncher.d()` (dòng 36–74), giao diện Android Native được khởi tạo bằng mã Java thuần (không dùng `setContentView(R.layout.*)`):

```
RelativeLayout (MATCH_PARENT x MATCH_PARENT)
├── [Top/Center] LibGDX GLSurfaceView (MATCH_PARENT x MATCH_PARENT, layout_above="@+id/ad_container")
│   └── Background Color: #775334 (Nâu gỗ)
│   └── LibGDX Stage (ExtendViewport: minWorldWidth=1080f, minWorldHeight=1920f)
└── [Bottom] FrameLayout (WRAP_CONTENT x WRAP_CONTENT, ALIGN_PARENT_BOTTOM, CENTER_HORIZONTAL)
    └── AdMob Adaptive Banner View (ca-app-pub-1015023790649631/9167997051)
        └── Tự động ẩn (View.GONE) khi người chơi mua gói IAP "pack1" (Remove Ads)
```

---

## 2. Đặc tả Chi tiết Từng Màn hình (Screen Specifications)

### 2.1. Màn hình Khởi động — `LoadingScreen` (`com.mygdx.screen.LoadingScreen`)
- **Tài nguyên sử dụng**:
  - `first/atlas/loading.atlas` (`loading.png`)
  - `first/spine/logo/Logo.atlas` + `Logo.skel` (Hoạt ảnh xương 2D Spine)
  - `first/font/font.fnt`, `first/font/font_line.fnt`, `first/font/font_kr.fnt`
- **Bố cục & Tọa độ (`1080 × 1920`)**:
  - **Nền (Background)**: Phủ màu nâu gỗ `#775334` + hình nền sảnh.
  - **Spine Logo Actor**: Đặt tại tâm màn hình `(540, 1120)`, phát animation xuất hiện logo *Board World*.
  - **Thanh Tiến trình (Progress Bar)**: Đặt tại `(540, 380)`, chiều rộng tối đa `581 px`, chiều cao `82 px` (`ui_dl_bar` / `ui_dl_bar_2`), cập nhật mượt theo `q7.d.i().l()` (`AssetManager.getProgress()`).
- **Hành vi chuyển cảnh**: Khi `q7.d.i().B()` trả về `true`, chuyển sang `MenuScreen` và gọi `p7.a.d()` hiển thị App Open Ad.

### 2.2. Màn hình Sảnh Chính — `MenuScreen` (`com.mygdx.screen.MenuScreen`)
- **Nền cuộn vô tận**: Ghép nối `menu/texture/bg_menu.jpg` ở đỉnh và lặp lại `menu/texture/bg_loop.jpg` theo chiều dọc của `ScrollPane`.
- **Thanh Công cụ Phía trên (Top Action Bar — `y = top - 110 px`)**:
  - **Nút More Games** (`menu_ui_moregames`, `142 × 143 px`): Đặt tại `(100, top - 110)`. Hiệu ứng lắc xoay góc `±10°` lặp vô tận để thu hút sự chú ý, mở `r7.h` (`MoreGamesDialog`).
  - **Nút No Ads** (`menu_ui_noads`, `142 × 143 px`): Đặt tại `(260, top - 110)`. Tự động ẩn nếu `ads_removed == true`. Khi bấm mở `r7.j` (`RemoveAdsDialog`).
  - **Nút Chọn Ngôn ngữ** (`ui_ui_language`, `78 × 82 px` trên nền nút tròn): Đặt tại `(width - 240, top - 100)`, mở `r7.g` (`LanguageSelectorDialog`).
  - **Nút Cài đặt / DropMenu** (`ui_ui_settings`, `84 × 88 px`): Đặt tại `(width - 100, top - 100)`, xổ thanh trượt `o7.c` (`ui_ui_dropmenu`, `117 × 450 px`) chứa 3 công tắc: Âm thanh (`ui_sound_on/off`), Nhạc nền (`ui_music_on/off`), Rung (`ui_vibra_on/off`).
- **Lưới Kệ Gỗ 50 Trò Chơi (`ScrollPane` -> `WidgetGroup`)**:
  - Gồm **25 hàng kệ gỗ** (`menu_shelf`, kích thước `1080 × 185 px`), khoảng cách dọc giữa các hàng là `420 px`.
  - Mỗi kệ gỗ chứa **2 biểu tượng trò chơi** đặt tại tọa độ ngang `x1 = 280 px` (cột trái) và `x2 = 800 px` (cột phải):
    - Kích thước biểu tượng game trung bình: `390 × 410 px` đến `550 × 390 px` (thu nhỏ tỷ lệ `scale = 0.78f` khi đặt lên kệ).
    - **Huy hiệu `:new`**: Gắn sprite `new_icon` (`126 × 118 px`) ở góc trên phải của biểu tượng game (áp dụng cho 16 game từ hàng 18 đến hàng 25).
    - **Trạng thái Khóa PAD (`pack0` chưa tải)**: 44 game thuộc `pack0` được phủ màu tint `#666666FF` (`MenuScreen.C`) và gắn biểu tượng đám mây tải xuống `ui_ui_download` (`125 × 128 px`) ở góc dưới phải.
- **Nút Cuộn Nhanh Xuống Dưới (`menu_scroll_down`, `95 × 77 px`)**: Nổi ở góc dưới bên phải `(width - 90, 140)`, nhấp nhô lên xuống giúp người chơi cuộn nhanh xuống các kệ game bên dưới.

### 2.3. Màn hình Chơi Game Chung — `BaseGameScreen` & `TurnGameScreen`
- **Thanh Điều khiển Trong Game (`o7.c` — Top DropMenu)**:
  - Nút mở rộng góc trên bên phải hoặc bên trái (`100 × 100 px`), khi bấm trượt xuống thanh `ui_ui_dropmenu` (`117 × 450 px`) gồm:
    1. **Home** (`ui_ui_home`, `86 × 86 px`) -> Mở `r7.a` (`ConfirmBackMenuDialog`).
    2. **Replay** (`ui_ui_replay`, `93 × 112 px`) -> Chơi lại ván mới (kèm kiểm tra Interstitial Ad 80s).
    3. **How To Play** (`ui_ui_htp`, `112 × 112 px`) -> Mở `r7.f` (`HowToPlayDialog`).
    4. **Sound / Music / Vibrate Toggles**.
- **Thẻ Lượt Người Chơi (`o7.f` — `PlayerTurnCard`)**:
  - Đặt ở 2 cạnh trên/dưới (cho chế độ 2P đối kháng dọc) hoặc 4 góc màn hình (cho chế độ 4P như Ludo, Monopoly, Crocodile, Pirate).
  - Hiển thị avatar màu người chơi (Xanh lá, Đỏ, Xanh dương, Vàng), nhãn lượt chơi (`YOUR TURN`, `BOT`, `PLAYER 1'S TURN`) và thanh đếm ngược 10 giây (trong `TurnGameScreen`).

---

## 3. Đặc tả Kích thước & Tọa độ Các Hộp thoại (Modal Dialogs — `o7.b` & `r7.*`)

Mọi hộp thoại kế thừa `o7.b` đều có lớp nền đen mờ `rgba(0, 0, 0, 0.80)` phủ kín Viewport và hiệu ứng mở `Actions.scaleTo(1.0f, 1.0f, 0.35f, Interpolation.swingOut)`:

| Hộp thoại | Class | Sprite Khung Nền (`menu0.atlas`) | Kích thước Khung | Các Thành phần Nút Bấm & Điều khiển Chính |
| :--- | :---: | :--- | :---: | :--- |
| **Chọn Chế độ (Bot/2P)** | `r7.d` | `ui_popup_small` | `792 × 695 px` | Tiêu đề `ui_popup_title2` (`754×172`), 2 nút chế độ (`vs_computer`, `multi_players`) + 3 mức độ khó AI (Dễ / Thường / Khó) |
| **Hướng dẫn Luật chơi** | `r7.f` | `ui_popup_htp` | `931 × 1256 px` | Tiêu đề `HOW TO PLAY` (`ui_popup_title` `939×298`), khung ảnh minh họa `tut1..N.png`, văn bản luật chơi tự động xuống dòng, nút mũi tên chuyển trang (`ui_ui_sidescroll` `98×143`), nút đóng (`ui_btn_btn_red2` `144×145`) |
| **Kết thúc Ván chơi** | `r7.e` / `s7.a` | `ui_popup_gameover` | `853 × 748 px` | Tiêu đề `GAME OVER`, kết quả (`WIN` / `LOSE` / `DRAW`), nút Chơi lại (`ui_btn_btn_green1` `332×167` + `ui_ui_replay`), nút Đánh giá (`ui_btn_btn_blue1` `332×167` + `ui_ui_rating`) |
| **Xóa Quảng cáo (IAP)** | `r7.j` | `menu_noads` | `764 × 646 px` | Biểu ngữ `"No annoying ads! Fun board games only."`, nút Mua (`btn_green1` `332×167`) hiển thị giá từ Google Play (`$1.99`), nút đóng (`btn_red2`) |
| **Tải Gói 44 Game (PAD)**| `r7.b` | `ui_popup_small` | `792 × 695 px` | Biểu tượng tải, thanh tiến trình `ui_dl_bar` (`581×82`) + `ui_dl_bar_2` (`553×54`), nhãn phần trăm & dung lượng MB, nút `DOWNLOAD` / `RETRY` / `USE MOBILE DATA` |
| **Chọn Ngôn ngữ** | `r7.g` | `ui_popup_htp` | `931 × 1256 px` | Lưới 11 lá cờ quốc gia (`196 × 196 px` mỗi cờ) + dấu tích xanh `ui_ui_check` (`129 × 118 px`) tại ngôn ngữ đang chọn |
| **Xác nhận Về Menu** | `r7.a` | `ui_popup_small` | `792 × 695 px` | Câu hỏi `"Would you like to back menu?"`, nút `Yes` (`btn_green1` `332×167`) và `No` (`btn_oran1` `332×167`) |

---

## 4. Cải tiến UX/UI trong Bản Prototype Redesign (`Redesign/index.html`)

Trong bản nguyên mẫu tương tác `Redesign/index.html`, chúng tôi giữ nguyên tinh thần đồ họa ấm cúng (Warm Wood & Tactile Board Game UI) của bản gốc v1.65 nhưng nâng cấp 4 trải nghiệm quan trọng:
1. **Thanh Lọc Nhanh & Tìm Kiếm 50 Trò Chơi (Instant Search & Category Filter Bar)**:
   - Cho phép lọc tức thì theo: **Tất cả (50)**, **Có sẵn trong APK (6)**, **Đấu với Máy AI (`:bot` - 19)**, **Trò chơi Mới (`:new` - 16)**, và **44 Game Gói Mở rộng (`pack0`)**, khắc phục hoàn toàn nhược điểm phải cuộn qua 25 hàng kệ gỗ.
2. **Trình Mô phỏng Play Asset Delivery (`pack0`) & IAP Paywall Trực quan**:
   - Cho phép bật/tắt trạng thái tải gói `pack0` (mở khóa 44 game) và mô phỏng luồng thanh toán gói `pack1` (`$1.99`) kèm bộ đếm ngưỡng quảng cáo `fullscreen_ad_show_count` (`5 -> 13 -> 24...`).
3. **Chuyển đổi Ngôn ngữ Thời gian thực (Tiếng Việt / Tiếng Anh & 11 Ngôn ngữ)**:
   - Tích hợp trực tiếp dữ liệu từ `Bundle_vi.properties` và `Bundle.properties`.
4. **3 Mini-Game Chơi Được Trực Tiếp (Playable Interactive Demos)**:
   - **Tic Tac Toe (`3x3`, `5x5`, `7x7`)**: Tích hợp nguyên bản thuật toán AI trọng số lũy thừa 10 của class `c9.b`.
   - **Connect 4 (`7x6`)**: Tích hợp nguyên bản thuật toán AI kiểm tra trọng lực 69 bộ 4 ô của class `y7.a`.
   - **Cá Sấu Cắn Tay (`CrocodileScreen` - 13 răng) & Đâm Hải Tặc (`PirateScreen` - 12 khe kiếm)**: Tích hợp đúng tọa độ từ `slots_config.json`.
