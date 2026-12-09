# 18. Cờ Ba Quân Tapatan (Tapatan)

- **Game ID**: `tapatan`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `TapatanScreen` (`packages: tapatan`)
- **Web Engine Module**: `grid_ttt` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Drop Phase + Slide Phase Minimax Lookahead

## Luật Chơi (Rules)
Mỗi người có 3 quân cờ. Sau khi đặt hết 3 quân lên bàn, lần lượt trượt quân dọc theo các đường nối để tạo thành hàng 3 quân thẳng hàng.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.