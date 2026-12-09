# 03. Cờ Caro (3x3 / 5x5 / 7x7) (Tic Tac Toe)

- **Game ID**: `tiktaktoe`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `TiktaktoeScreen` (`packages: tiktaktoe`)
- **Web Engine Module**: `grid_ttt` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Minimax Alpha-Beta Pruning + Threat Heuristic (3x3, 5x5, 7x7)

## Luật Chơi (Rules)
Đặt quân X và O luân phiên trên bàn cờ 3x3 (3 quân liên tiếp) hoặc 5x5/7x7 (4-5 quân liên tiếp) để giành chiến thắng.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.