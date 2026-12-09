# 11. Khúc Côn Cầu Trên Bàn (Air Hockey)

- **Game ID**: `hockey`
- **Category**: `ACTION`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `HockeyScreen` (`packages: hockey`)
- **Web Engine Module**: `physics_sports` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Box2D Predictive Puck Interception & Velocity Strike

## Luật Chơi (Rules)
Điều khiển tay cầm đánh đĩa puck trượt trên mặt bàn băng vào khung thành đối phương. Ai ghi đủ 5 bàn trước sẽ thắng!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.