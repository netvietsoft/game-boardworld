# 14. Bida Đĩa Carrom (Carrom Board)

- **Game ID**: `carrom`
- **Category**: `ACTION`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `CarromScreen` (`packages: carrom`)
- **Web Engine Module**: `physics_sports` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Raycast Pocket Angle Calculation & Queen Priority

## Luật Chơi (Rules)
Dùng quân cái (Striker) búng các quân cờ cùng màu và quân Hậu đỏ (Queen) rơi vào 4 lỗ ở 4 góc bàn.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.