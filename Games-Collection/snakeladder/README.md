# 10. Rắn Leo Thang (Snakes & Ladders)

- **Game ID**: `snakeladder`
- **Category**: `DICE`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `SnakeLadderScreen` (`packages: snakeladder,a9`)
- **Web Engine Module**: `dice_race` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Dice Roll & Automatic Ladder Climb / Snake Slide

## Luật Chơi (Rules)
Đổ xúc xắc để tiến từ ô 1 đến ô 100. Gặp chân thang sẽ được leo lên nhanh, gặp đầu rắn sẽ bị tuột xuống!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.