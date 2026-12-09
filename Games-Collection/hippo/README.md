# 41. Hà Mã Đói Ăn Bi (Hungry Hippos)

- **Game ID**: `hippo`
- **Category**: `ACTION`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `HippoScreen` (`packages: hippo`)
- **Web Engine Module**: `press_luck` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: High-Frequency Chomp Timing AI

## Luật Chơi (Rules)
Nhấn liên tục để chú Hà Mã của bạn vươn cổ đớp thật nhiều viên bi lăn giữa sân (đặc biệt là bi vàng nhiều điểm)!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.