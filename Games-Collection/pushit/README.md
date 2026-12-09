# 20. Cờ Lật Quân (Push It / Reversi)

- **Game ID**: `pushit`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `PushItScreen` (`packages: pushit,s8`)
- **Web Engine Module**: `reversi` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Positional Weight Matrix (Ưu tiên 4 góc + biên) + Flip Count

## Luật Chơi (Rules)
Đặt quân cờ kẹp hàng quân đối phương ở giữa theo chiều ngang, dọc hoặc chéo để lật toàn bộ chúng sang màu của bạn!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.