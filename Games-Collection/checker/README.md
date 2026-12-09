# 52. Cờ Đam Quốc Tế (Checkers / Draughts)

- **Game ID**: `checker`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `CheckerScreen` (`packages: u8`)
- **Web Engine Module**: `reversi` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Diagonal Jump & King Promotion Minimax AI

## Luật Chơi (Rules)
Di chuyển chéo và nhảy qua quân đối phương để ăn quân. Đưa quân tới hàng cuối để phong Vua (King) và quét sạch bàn cờ!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.