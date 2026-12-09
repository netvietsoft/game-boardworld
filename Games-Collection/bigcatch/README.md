# 40. Hồ Câu Cá Quay Tròn (Big Catch Toy)

- **Game ID**: `bigcatch`
- **Category**: `ACTION`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `BigCatchScreen` (`packages: bigcatch,v7`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Mouth-Open Timing Catch AI

## Luật Chơi (Rules)
Canh đúng lúc những chú cá trong hồ quay mở miệng để nhấc cần câu chúng lên giỏ!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.