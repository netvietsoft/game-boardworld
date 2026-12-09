# 06. Cờ Đô-Mi-Nô (Dominoes)

- **Game ID**: `domino`
- **Category**: `STRATEGY`
- **Players**: `1-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `DominoScreen` (`packages: domino`)
- **Web Engine Module**: `domino` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Greedy High-Pip Matching + Blocking Heuristic

## Luật Chơi (Rules)
Ghép các quân Domino có số chấm trùng với một trong hai đầu dây trên bàn. Ai hết quân trên tay trước hoặc ít điểm nhất khi tắc bàn sẽ thắng!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.