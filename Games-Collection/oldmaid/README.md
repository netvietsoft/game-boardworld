# 34. Bài Rút Quân Lẻ Đôi (Old Maid Card Game)

- **Game ID**: `oldmaid`
- **Category**: `MEMORY`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `OldMaidScreen` (`packages: n8`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Pair Discard & Random Card Draw Engine

## Luật Chơi (Rules)
Hạ toàn bộ các cặp bài giống nhau trên tay và lần lượt rút bài của người bên cạnh. Đừng để mình là người cuối cùng giữ lá bài lẻ (Old Maid)!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.