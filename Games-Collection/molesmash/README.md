# 37. Búa Đập Chuột Chũi (Mole Smash)

- **Game ID**: `molesmash`
- **Category**: `ACTION`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `MoleSmashScreen` (`packages: molesmash`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Reaction-Delay Whack-a-Mole Bot

## Luật Chơi (Rules)
Dùng búa đập thật nhanh những chú chuột chũi đội mũ đúng màu của bạn khi chúng nhô lên khỏi hang!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.