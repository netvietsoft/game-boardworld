# 51. Tháp Cân Bằng Newton (Newton Gravity Drop)

- **Game ID**: `newton`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `NewtonScreen` (`packages: newton,m8`)
- **Web Engine Module**: `connect4` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Column Alignment & Gravity Drop AI

## Luật Chơi (Rules)
Thả các viên bi màu từ đỉnh tháp xuống các cột để xếp thành hàng 4 viên bi cùng màu!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.