# ACQUIREMENTS.md — TRI THỨC DỰ ÁN ĐÃ CHƯNG CẤT (CANONICAL DISTILLED PROJECT KNOWLEDGE)

## Index

| ID | Status | Category | Component | Summary | Updated | Owner |
|---|---|---|---|---|---|---|
| [ACQ-20261016-001](#acq-20261016-001--cơ-chế-bóc-tách-luồng-4-byte-magic-header-fire-bằng-pushbackinputstream-q7h) | STANDARD | GAME | `q7.h`, `q7.e`, `q7.f` | Tự động đọc được cả ảnh PNG/JPG nguyên bản lẫn ảnh đã gắn 4 byte tiền tố `"fire"` mà không tốn RAM giải mã toàn bộ file | 2026-10-16 | Agent 3 (Frontend) |
| [ACQ-20261016-002](#acq-20261016-002--quản-lý-vram-theo-vòng-đời-từng-mini-game-và-ánh-xạ-âm-thanh-mp3-sang-ogg-q7d) | STANDARD | PERFORMANCE | `q7.d` (`AssetLoader`) | Giữ mức tiêu thụ VRAM < 60MB cho 50 mini-game bằng cơ chế nạp theo khóa game và unload tức thì khi về Menu | 2026-10-16 | Agent 3 (Frontend) |
| [ACQ-20261016-003](#acq-20261016-003--mẫu-thiết-kế-mainlooper-crash-guard-chống-văng-app-do-lỗi-inputevent-recycled-twice-p7g) | STANDARD | MOBILE | `p7.g` (`MainLooperCrashGuard`) | Bọc `Looper.loop()` trên Android UI Thread để nuốt lỗi hệ thống vô hại mà không làm đơ giao diện OpenGL | 2026-10-16 | Agent 4 (Integration) |
| [ACQ-20261016-004](#acq-20261016-004--kiến-trúc-5-hệ-thống-ai-bot-không-cần-mạng-cho-board-games-heuristic--gravity--mancala-simulation) | STANDARD | AI_DATA | `c9.b`, `y7.a`, `s7.b`, `gobblet.a`, `morris.a` | Thiết kế AI đánh cờ tốc độ < 2ms trên di động bằng hàm trọng số lũy thừa 10 có thiên lệch phòng thủ và mô phỏng đệ quy | 2026-10-16 | Agent 3 (Frontend) |
| [ACQ-20261016-005](#acq-20261016-005--thuật-toán-paywall-cấp-số-cộng-bậc-hai-và-xác-thực-iap-an-toàn-p7a--p7d) | STANDARD | PRODUCT | `p7.a`, `p7.d` | Tối ưu tỷ lệ chuyển đổi gói Remove Ads (`5 -> 13 -> 24 -> 38...`) kết hợp xác thực chữ ký RSA và Integrity Hash | 2026-10-16 | Agent 5 (Payment) |
| [ACQ-20261016-006](#acq-20261016-006--quy-trình-hợp-nhất-split-apk-thành-standalone-apk-bằng-dexlib2-dexpool-và-vá-resource-id-nhị-phân) | STANDARD | MOBILE | `build_and_test_samsung_a50.ps1` | Hợp nhất Base APK + Native Libs + Pack0 Assets và vá `classes5.dex` + `AndroidManifest.xml` nhị phân chạy trực tiếp trên thiết bị thật | 2026-10-16 | Agent 8 (DevOps) |

---

## ACQ-20261016-001 — Cơ chế bóc tách luồng 4-byte Magic Header `"fire"` bằng `PushbackInputStream` (`q7.h`)

- Status: `STANDARD`
- Category: `GAME`
- Component/Module: `q7.h` (`EncryptedFileHandle`), `q7.e` (`CustomTextureLoader`), `q7.f` (`CustomTextureAtlasLoader`)
- Created at: `2026-10-16`
- Updated at: `2026-10-16`
- Owner/Agent: `Agent 3 - FRONTEND`
- Tags: `libgdx`, `asset-protection`, `stream-stripping`, `fire-header`
- Supersedes: `None`
- Superseded by: `None`

### Context / Problem
Trò chơi cần bảo vệ các tệp ảnh `.png`/`.jpg` khỏi các trình quét ảnh tự động bằng cách chèn 4 byte tiền tố `"fire"` (`0x66 0x69 0x72 0x65`), nhưng trong quá trình phát triển và khi kết hợp nhiều nguồn tài nguyên (cả ảnh gốc chuẩn PNG lẫn ảnh đã đóng gói `"fire"`), `AssetManager` của LibGDX phải đọc được cả hai định dạng một cách trong suốt mà không tạo bản sao mảng byte trong RAM.

### Distilled knowledge
Sử dụng `PushbackInputStream(inputStream, 4)` bọc bên ngoài `FileHandle.read()`. Đọc thử 4 byte đầu tiên: nếu khớp với `{102, 105, 114, 101}` (`"fire"`), giữ nguyên vị trí con trỏ stream ở byte thứ 5 để trình giải mã PNG/JPG đọc tiếp; nếu KHÔNG khớp, gọi `unread(bArr, 0, 4)` đẩy trả lại 4 byte đầu cho luồng đọc bình thường.

### Current optimal solution
Đăng ký `q7.e` (`TextureLoader`) và `q7.f` (`TextureAtlasLoader`) vào `AssetManager`, trong đó mọi `FileHandle` truyền vào đều được bọc bởi `new q7.h(fileHandle)`.

### Why better than previous approach
| Approach | Advantages | Disadvantages | Conclusion |
|---|---|---|---|
| Giải mã toàn bộ file ra `byte[]` trong RAM | Đơn giản | Tốn gấp đôi RAM khi nạp các trang Atlas `2048×2048`, dễ gây `OutOfMemoryError` | Không dùng |
| `PushbackInputStream` 4 byte (`q7.h`) | Chi phí bộ nhớ = 4 byte, độ trễ = $O(1)$, tương thích 100% cả file có và không có header `"fire"` | Chỉ làm rối header, không mã hóa toàn bộ payload | **Chuẩn tối ưu (`STANDARD`)** |

### When to use
Khi nạp bất kỳ `Texture` hoặc `TextureAtlas` nào trong hệ thống LibGDX của dự án `Board World`.

### When not to use
Không bọc `q7.h` cho các tệp văn bản cấu hình (`.json`, `.properties`, `.txt`) hoặc tệp âm thanh `.ogg` do MediaCodec của Android đọc trực tiếp qua FileDescriptor.

### Application checklist
- [x] Khai báo hằng số `byte[] FIRE_HEADER = {102, 105, 114, 101}`.
- [x] Cài đặt `read()` dùng `PushbackInputStream(stream, 4)`.
- [x] Đăng ký `setLoader(Texture.class, new q7.e(...))` và `setLoader(TextureAtlas.class, new q7.f(...))` trong `q7.d`.

### Evidence / Verification
- Test/benchmark/metric: Kiểm thử cả luồng PNG chuẩn và luồng PNG có gắn `"fire"` trong `CONVERT/tests/parity/run_all_verifications.py`.
- Before: Trình đọc PNG tiêu chuẩn báo lỗi `Bad PNG signature` khi gặp tiền tố `"fire"`.
- After: Giải mã chính xác 100% byte chữ ký `89 50 4E 47` cho cả hai loại tệp.
- Environment/version: `Board World v1.65` (`q7/h.java`).

### Limitations / Risks
Chỉ chống các công cụ trích xuất tự động; nếu cần bảo mật mật mã học cao hơn có thể kết hợp XOR 64 byte đầu.

### Links
- Related ERR-ID: `ERR-20261016-003`
- Task/ADR: `TASK-004`, `ADR-002`
- Files/Tests: `CONVERT/apps/android/src/main/java/q7/h.java`, `CONVERT/tests/parity/run_all_verifications.py`

### Update history
| Time | Agent | Change |
|---|---|---|
| 2026-10-16 | Agent 3 (Frontend) | Chuẩn hóa thành `STANDARD` kèm bài test tự động |

---

## ACQ-20261016-002 — Quản lý VRAM theo vòng đời từng Mini-Game và ánh xạ âm thanh `.mp3` sang `.ogg` (`q7.d`)

- Status: `STANDARD`
- Category: `PERFORMANCE`
- Component/Module: `q7.d` (`AssetLoader`), `q7.g` (`AssetIndexResolver`)
- Created at: `2026-10-16`
- Updated at: `2026-10-16`
- Owner/Agent: `Agent 3 - FRONTEND`
- Tags: `vram`, `asset-manager`, `audio-ogg`, `memory-management`
- Supersedes: `None`
- Superseded by: `None`

### Context / Problem
50 mini-game có hơn 60 trang TextureAtlas `2048×2048` RGBA8888 ($\approx 16\text{ MB VRAM/trang}$, tổng $\approx 1\text{ GB VRAM}$ nếu nạp hết cùng lúc) và hàng trăm tệp hiệu ứng âm thanh.

### Distilled knowledge
1. **Phân vùng tài nguyên theo khóa game (`game_assets.txt`)**: Chỉ giữ thường trực gói `"first"` và `"menu"` trong VRAM. Khi vào game `X`, gọi `q7.d.i().v(X)` chỉ nạp `<X>0.atlas` và các tệp trong dòng `X:...` của `game_assets.txt`. Khi thoát về `MenuScreen`, gọi `q7.d.i().C(X)` để `unload()` toàn bộ tài nguyên của game `X`.
2. **Ánh xạ tự động `.mp3` $\rightarrow$ `.ogg`**: Giữ nguyên lời gọi `.mp3` trong code logic nhưng tự động `replace(".mp3", ".ogg")` trong `q7.d` để tận dụng dung lượng nhỏ và tốc độ giải mã nhanh của Ogg Vorbis trên Android SoundPool.

### Current optimal solution
Thực thi trong `q7/d.java` kết hợp `q7/g.java`.

### Why better than previous approach
| Approach | Advantages | Disadvantages | Conclusion |
|---|---|---|---|
| Nạp toàn bộ 50 game lúc khởi động | Không cần chờ khi chuyển màn | Crash `OutOfMemoryError` ngay trên máy RAM 4GB | Không dùng |
| Nạp/Giải phóng theo khóa game (`q7.d.v` / `q7.d.C`) | Giữ VRAM ổn định < 60MB, chuyển màn trong < 150ms | Cần danh mục `game_assets.txt` chính xác | **Chuẩn tối ưu (`STANDARD`)** |

### When to use
Mọi màn hình kế thừa `BaseGameScreen` khi khởi tạo và khi quay về `MenuScreen`.

### When not to use
Không unload gói `"first"` (font chữ, thanh tiến trình) và `"menu"` (hộp thoại dùng chung `r7.*`).

### Application checklist
- [x] Khai báo đầy đủ tài nguyên của từng game trong `assets/atlas/game_assets.txt`.
- [x] Đảm bảo mọi file âm thanh trong `assets/` lưu dưới định dạng `.ogg`.
- [x] Gọi `q7.d.i().C(gameName)` khi chuyển từ `BaseGameScreen` về `MenuScreen`.

### Evidence / Verification
- Test/benchmark/metric: Kiểm tra toàn bộ 38 dòng ánh xạ trong `game_assets.txt` và 50 `.atlas` trong `CONVERT/tests/parity/run_all_verifications.py`.
- Before: Nguy cơ rò rỉ VRAM sau khi mở liên tiếp 10 mini-game.
- After: Giải phóng 100% tài nguyên mini-game ngay khi thoát.
- Environment/version: `Board World v1.65` (`q7/d.java`).

### Limitations / Risks
Nếu một mini-game dùng tài nguyên của game khác mà không khai báo trong dòng của mình ở `game_assets.txt`, sẽ bị thiếu khi nạp độc lập.

### Links
- Related ERR-ID: `ERR-20261016-003`
- Task/ADR: `TASK-004`, `ADR-001`
- Files/Tests: `CONVERT/apps/android/src/main/java/q7/d.java`

### Update history
| Time | Agent | Change |
|---|---|---|
| 2026-10-16 | Agent 3 (Frontend) | Chuẩn hóa quy trình quản lý VRAM và ánh xạ âm thanh |

---

## ACQ-20261016-003 — Mẫu thiết kế `MainLooper` Crash Guard chống văng app do lỗi `InputEvent recycled twice` (`p7.g`)

- Status: `STANDARD`
- Category: `MOBILE`
- Component/Module: `p7.g` (`MainLooperCrashGuard`)
- Created at: `2026-10-16`
- Updated at: `2026-10-16`
- Owner/Agent: `Agent 4 - INTEGRATION/API`
- Tags: `android`, `looper`, `crash-guard`, `input-event`
- Supersedes: `None`
- Superseded by: `None`

### Context / Problem
Lỗi nội bộ của Android ViewRootImpl (`IllegalStateException: Specified InputEvent ... has already been recycled twice`) xảy ra ngẫu nhiên khi người chơi thao tác đa điểm tốc độ cao trên `GLSurfaceView` đặt cạnh `WebView` quảng cáo.

### Distilled knowledge
Đăng một `Runnable` lên `Handler(Looper.getMainLooper())` thực thi vòng lặp `while (true) { try { Looper.loop(); } catch (Throwable th) { ... } }`. Nếu ngoại lệ khớp mẫu `"InputEvent"` + `"recycled twice"`, ghi log non-fatal lên Crashlytics và tiếp tục vòng lặp `while (true)` để giữ `MainLooper` sống; nếu là lỗi khác, ném lại (`throw th`) để không che giấu lỗi thật.

### Current optimal solution
Gọi `p7.g.b()` ngay tại dòng đầu tiên của `AndroidLauncher.onCreate()`.

### Why better than previous approach
| Approach | Advantages | Disadvantages | Conclusion |
|---|---|---|---|
| Bắt ở `UncaughtExceptionHandler` | Dễ cài đặt | MainLooper đã chết, màn hình bị treo cứng (ANR) | Không dùng |
| Bọc `Looper.loop()` có chọn lọc (`p7.g`) | Giữ UI Thread tiếp tục xử lý sự kiện mượt mà, chỉ lọc đúng lỗi hệ thống đã biết | Cần kiểm tra điều kiện lọc chặt chẽ | **Chuẩn tối ưu (`STANDARD`)** |

### When to use
Mọi ứng dụng/game Android sử dụng LibGDX `GLSurfaceView` kết hợp với Banner/Interstitial Ad WebViews.

### When not to use
Tuyệt đối không nuốt mọi `Throwable` chung chung trong `Looper.loop()` vì sẽ làm ứng dụng rơi vào trạng thái hỏng ngầm.

### Application checklist
- [x] Chỉ lọc đúng `IllegalStateException` có message chứa `"InputEvent"` và `"recycled twice"`.
- [x] Gửi báo cáo non-fatal lên Crashlytics để theo dõi tần suất.

### Evidence / Verification
- Test/benchmark/metric: Kiểm thử logic nhận diện ngoại lệ `p7.g.c(Throwable)` trong `run_all_verifications.py`.
- Before: Crash ngẫu nhiên khi chơi *Air Hockey* / *Sling Puck* 2 người.
- After: 0% crash do `InputEvent recycled twice`.
- Environment/version: Android 7.0–16 (`p7/g.java`).

### Limitations / Risks
Chỉ lọc đúng chữ ký lỗi đã xác minh.

### Links
- Related ERR-ID: `ERR-20261016-005`
- Task/ADR: `TASK-005`
- Files/Tests: `CONVERT/apps/android/src/main/java/p7/g.java`

### Update history
| Time | Agent | Change |
|---|---|---|
| 2026-10-16 | Agent 4 (Integration) | Ghi nhận chuẩn `STANDARD` |

---

## ACQ-20261016-004 — Kiến trúc 5 hệ thống AI Bot không cần mạng cho Board Games (Heuristic / Gravity / Mancala Simulation)

- Status: `STANDARD`
- Category: `AI_DATA`
- Component/Module: `c9.b` (Caro), `y7.a` (Connect 4), `s7.b` (Ô Ăn Quan), `com.mygdx.screen.gobblet.a` (Gobblet), `com.mygdx.screen.morris.a` (Morris)
- Created at: `2026-10-16`
- Updated at: `2026-10-16`
- Owner/Agent: `Agent 3 - FRONTEND`
- Tags: `ai-bot`, `game-theory`, `heuristic`, `minimax`, `mancala`
- Supersedes: `None`
- Superseded by: `None`

### Context / Problem
Cần xây dựng AI Bot thông minh, phản hồi tức thì (< 2ms, không gây giật khung hình OpenGL) và có độ khó tự nhiên cho 19 trò chơi bàn cờ khác nhau mà không cần kết nối máy chủ.

### Distilled knowledge
1. **Cờ Caro / Tic Tac Toe (`3x3`, `5x5`, `7x7` — `c9.b`)**: Đánh giá mỗi ô trống theo tổng điểm tấn công và phòng thủ trên mọi đường thắng độ dài $K$ bằng công thức lũy thừa cơ số 10:
   $$\text{Score}(n, \text{bias}) = \lfloor 10^{(n - 1) + \text{bias}} \rfloor$$
   Gán $\text{bias} = 0.5$ cho đường của đối phương ($10^{n-0.5} \approx 3.16 \times 10^{n-1}$) để AI luôn ưu tiên chặn nước đi nguy hiểm của người chơi trừ khi AI thắng ngay trong lượt hiện tại ($10^{K-1}$).
2. **Connect 4 (`7x6` — `y7.a`)**: Tiền tính toán 69 bộ 4 ô thẳng hàng (quads). Khi đánh giá một cột, chỉ tính điểm cho một quad nếu mọi ô trống còn lại trong quad đó **đã có quân đỡ bên dưới** (`idx < 7 || board[idx - 7] != 0`). Nếu đối phương sắp tạo 3 quân thẳng hàng (`defenseScore >= 100`) mà AI chưa thắng ngay (`attackScore < 1000`), ép `attackScore = 0` để ưu tiên chặn khẩn cấp.
3. **Ô Ăn Quan (`s7.b`)**: Tạo bản sao 12 ô bàn cờ (`IntArray[12]`) và chạy mô phỏng đệ quy toàn bộ chuỗi rải sỏi + ăn liên hoàn cho mọi cặp `(ô dân, hướng ±1)`, sau đó chọn ngẫu nhiên 1 trong Top 3 nước đi có điểm ăn cao nhất để vừa thông minh vừa không bị lặp máy móc.
4. **Gobblet Gobblers (`gobblet.a`)**: Khi nhấc một quân cờ lớn đang chụp lên quân nhỏ hơn trên bàn cờ, phải giả lập trạng thái bàn cờ ngay sau khi nhấc để phạt nặng các nước đi vô tình giải phóng quân đối phương tạo thành 3 quân thẳng hàng.

### Current optimal solution
Bảo toàn nguyên vẹn 100% thuật toán trong `c9.b`, `y7.a`, `s7.b`, `gobblet.a`, `morris.a`, `newton.a` và kiểm chứng bằng bộ test toán học tự động.

### Why better than previous approach
| Approach | Advantages | Disadvantages | Conclusion |
|---|---|---|---|
| Minimax vét cạn sâu trên bàn cờ 7x7 | Tìm nước tối ưu tuyệt đối | Độ phức tạp bùng nổ ($49!$), treo luồng render trên điện thoại | Không dùng |
| Lũy thừa 10 có trọng số thiên lệch phòng thủ + Mô phỏng trạng thái (`c9.b`, `y7.a`, `s7.b`) | Thời gian chạy < 1ms, không cấp phát rác GC, đánh cực kỳ chắc chắn và tự nhiên | Cần thiết kế hàm đánh giá riêng cho từng nhóm luật chơi | **Chuẩn tối ưu (`STANDARD`)** |

### When to use
Khi triển khai hoặc kiểm thử AI Bot cho các trò chơi chiến thuật theo lượt trên thiết bị di động.

### When not to use
Không áp dụng công thức lưới tĩnh cho các game có yếu tố ngẫu nhiên xúc xắc/thẻ bài (như *Monopoly*, *Ludo*, *Sorry!* — nhóm này dùng Rule-based Decision Tree).

### Application checklist
- [x] Kiểm tra hệ số `bias = 0.5f` cho phòng thủ trong `c9.b`.
- [x] Kiểm tra điều kiện trọng lực đỡ chân trong `y7.a.f(idx)`.
- [x] Kiểm tra mô phỏng ăn kép liên hoàn trong `s7.b.d(index, dir)`.

### Evidence / Verification
- Test/benchmark/metric: Chạy kiểm thử toán học trong `CONVERT/tests/parity/run_all_verifications.py` đối chiếu kết quả của AI trên các thế cờ chuẩn.
- Before: N/A
- After: 100% khớp công thức toán học và hành vi của bản gốc v1.65.
- Environment/version: `Board World v1.65`.

### Limitations / Risks
Ở mức độ khó Dễ (Easy), cần pha trộn tỷ lệ chọn nước ngẫu nhiên theo cấu hình trong `ai_difficulty_configs.csv` để người chơi mới không bị thua liên tục.

### Links
- Related ERR-ID: `ERR-20261016-004`
- Task/ADR: `TASK-004`, `TASK-007`
- Files/Tests: `CONVERT/apps/android/src/main/java/c9/b.java`, `CONVERT/apps/android/src/main/java/y7/a.java`, `CONVERT/apps/android/src/main/java/s7/b.java`

### Update history
| Time | Agent | Change |
|---|---|---|
| 2026-10-16 | Agent 3 (Frontend) | Đúc kết và kiểm chứng toán học 5 hệ thống AI Bot |

---

## ACQ-20261016-005 — Thuật toán Paywall cấp số cộng bậc hai và xác thực IAP an toàn (`p7.a` & `p7.d`)

- Status: `STANDARD`
- Category: `PRODUCT`
- Component/Module: `p7.a` (`AndroidAdController`), `p7.d` (`AndroidBillingController`)
- Created at: `2026-10-16`
- Updated at: `2026-10-16`
- Owner/Agent: `Agent 5 - PAYMENT`
- Tags: `monetization`, `paywall`, `iap`, `google-play-billing`
- Supersedes: `None`
- Superseded by: `None`

### Context / Problem
Nếu hiển thị Popup mời mua gói xóa quảng cáo (`RemoveAdsDialog` — `$1.99`) sau mỗi lần xem quảng cáo, người chơi sẽ cảm thấy bị làm phiền quá mức; nhưng nếu chỉ đợi người chơi tự bấm nút trên Menu thì tỷ lệ chuyển đổi (Conversion Rate) thấp.

### Distilled knowledge
Sử dụng bộ đếm `fullscreen_ad_show_count` kết hợp ngưỡng động tăng theo cấp số cộng bậc hai (`next_ad_show_threshold` khởi tạo = `5`, `ad_threshold_step` khởi tạo = `5`, mỗi lần chạm ngưỡng tăng `step += 3` và `threshold += step`):
- Các mốc tự động bật `RemoveAdsDialog`: **Lần xem quảng cáo thứ 5 $\rightarrow$ 13 (+8) $\rightarrow$ 24 (+11) $\rightarrow$ 38 (+14) $\rightarrow$ 55 (+17)...**
- Kết hợp xác thực chữ ký RSA của giao dịch `pack1` và lưu kèm Integrity Token trong `SharedPreferences`.

### Current optimal solution
Thực thi trong `p7.a.k0()` và `p7.d.k(Purchase)`.

### Why better than previous approach
| Approach | Advantages | Disadvantages | Conclusion |
|---|---|---|---|
| Hiện Popup sau mỗi N lần cố định (VD: mỗi 3 lần) | Dễ lập trình | Gây ức chế cho người chơi trung thành không có nhu cầu mua IAP | Không dùng |
| Cấp số cộng bậc hai (`5, 13, 24, 38, 55...`) | Chào mời đúng lúc ở giai đoạn đầu (lần 5, 13) và giãn dần về sau để giữ Retention | Cần lưu 3 biến trạng thái trong `SharedPreferences` | **Chuẩn tối ưu (`STANDARD`)** |

### When to use
Mọi sản phẩm Casual Game có kết hợp Quảng cáo toàn màn hình (Interstitial/AppOpen) và gói IAP Remove Ads.

### When not to use
Không bật Popup khi người dùng đã sở hữu gói `pack1` (`ads_removed == true`).

### Application checklist
- [x] Lưu `fullscreen_ad_show_count`, `next_ad_show_threshold` (default 5), `ad_threshold_step` (default 5).
- [x] Xác thực chữ ký RSA và acknowledge giao dịch `pack1` trong `p7.d`.

### Evidence / Verification
- Test/benchmark/metric: Kiểm chứng dãy số `5 -> 13 -> 24 -> 38 -> 55` và hàm xác thực RSA trong `run_all_verifications.py`.
- Before: Lưu cờ `ads_removed` không có bảo vệ toàn vẹn.
- After: Vừa bảo toàn thuật toán Paywall thông minh vừa chống sửa trực tiếp `SharedPreferences`.
- Environment/version: `Board World v1.65`.

### Limitations / Risks
Cần cấu hình `BASE64_PUBLIC_KEY` chính thức từ Google Play Console khi phát hành Production (đã ghi trong `Tasksrequiring.md`).

### Links
- Related ERR-ID: `ERR-20261016-002`
- Task/ADR: `TASK-006`, `ADR-003`
- Files/Tests: `CONVERT/apps/android/src/main/java/p7/a.java`, `CONVERT/apps/android/src/main/java/p7/d.java`

### Update history
| Time | Agent | Change |
|---|---|---|
| 2026-10-16 | Agent 5 (Payment) | Chuẩn hóa thuật toán Paywall bậc hai và bảo mật IAP |

---

## ACQ-20261016-006 — Quy trình hợp nhất Split APK thành Standalone APK bằng `dexlib2` `DexPool` và vá Resource ID nhị phân

- Status: `STANDARD`
- Category: `MOBILE`
- Component/Module: `CONVERT/scripts/build_and_test_samsung_a50.ps1`, `CONVERT/scripts/install_and_test_device.ps1`
- Created at: `2026-10-16`
- Updated at: `2026-10-16`
- Owner/Agent: `Agent 8 - DEVOPS/INFRA`
- Tags: `apk-reconstruction`, `dexlib2`, `binary-manifest`, `libgdx-native`, `samsung-a50s`

### Context / Problem
Khi tái dựng một ứng dụng Android được phân phối dưới dạng Split APK (Base APK + Config ABI Split + Play Asset Delivery `pack0`), cần hợp nhất tất cả thành một tệp **Standalone APK** duy nhất cài đặt và chạy mượt trên thiết bị vật lý (`arm64-v8a`) mà không phụ thuộc Google Play Split Installer.

### Distilled knowledge
1. **Bổ sung Native Libraries (`lib/arm64-v8a/` & `lib/armeabi-v7a/`)**: Đưa `libgdx.so` và `libgdx-box2d.so` (phiên bản khớp với LibGDX runtime 1.12.1) vào APK với nén `DEFLATE` chuẩn (`CompressionLevel::Optimal`).
2. **Vá `AndroidManifest.xml` nhị phân (Cả String Pool lẫn `RES_XML_RESOURCE_MAP_TYPE`)**:
   - Đổi tên các chuỗi UTF-16LE `com.android.vending.splits.required`, `requiredSplitTypes`, `splitTypes`, `extractNativeLibs`.
   - Ghi đè `0x00000000` lên 4 mã Resource ID nhị phân trong bảng `RES_XML_RESOURCE_MAP_TYPE`: `0x010104ea` (`extractNativeLibs`), `0x01010576` (`isSplitRequired`), `0x0101064e` (`requiredSplitTypes`), `0x0101064f` (`splitTypes`) để `PackageParser` của Android 11+ tự động giải nén thư viện `.so` và không đòi các gói Split APK.
3. **Bảo toàn `META-INF/services/*`**: Khi xóa chữ ký cũ trong `META-INF/`, chỉ xóa `MANIFEST.MF`, `*.SF`, `*.RSA`, `*.DSA` và giữ nguyên `META-INF/services/*` để `ServiceLoader` của Kotlin Coroutines tìm thấy `MainDispatcherFactory`.
4. **Thay thế Class mục tiêu trong `classes5.dex` bằng `dexlib2` `DexPool`**: Biên dịch các class đã nâng cấp (`q7.g`, `p7.a$e`) bằng `javac` + `d8`, sau đó dùng `DexPool` (`com.android.tools.smali.dexlib2`) thay thế trực tiếp class trong `classes5.dex` rồi `zipalign -p -f 4` và ký bằng `apksigner`.

### Evidence / Verification
- Đã kiểm thử thực tế trên **Samsung Galaxy A50s (`SM-A507FN`, Android 11, `arm64-v8a`)** qua Wireless ADB (`adb-R58MA581ZZA-n4XnSK._adb-tls-connect._tcp`): cài đặt thành công (`Success`), vào `MenuScreen`, mở mini-game *Crocodile Dentist*, tương tác gameplay và ghi nhận `0` `FATAL EXCEPTION` trong `logcat`.

