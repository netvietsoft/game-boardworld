# 26. Cờ Thẻ Bài Sorry! (Sorry! Board Game)

- **Game ID**: `sorry`
- **Category**: `DICE`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `SorryScreen` (`packages: sorry,b9`)
- **Web Engine Module**: `dice_race` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Card-Driven Movement, Slide Track & Sorry! Swap AI

## Luật Chơi (Rules)
Rút thẻ bài số (1..12 và thẻ Sorry!) để di chuyển quân cờ, trượt trên đường tăng tốc và đổi chỗ quân đối phương!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.