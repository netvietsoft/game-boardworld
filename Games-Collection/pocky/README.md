# 44. Rút Que Bánh Pocky (Pocky Stick Pull)

- **Game ID**: `pocky`
- **Category**: `ACTION`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `PockyScreen` (`packages: pocky`)
- **Web Engine Module**: `press_luck` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Hidden Short-Stick Probability AI

## Luật Chơi (Rules)
Lần lượt rút từng que bánh Pocky khỏi hộp. Ai rút phải que bánh bị gãy ngắn sẽ thua cuộc!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.