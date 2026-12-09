# 28. Hải Chiến Bắn Tàu (Battleship Fleet)

- **Game ID**: `battleship`
- **Category**: `MEMORY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `BattleShipScreen` (`packages: battleship,u7`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Hunt-and-Target Parity Grid Search AI

## Luật Chơi (Rules)
Bố trí hạm đội tàu ngầm và khu trục hạm trên lưới tọa độ, sau đó luân phiên khai hỏa tìm diệt toàn bộ tàu của đối phương!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.