# 27. Đua Ngựa Xúc Xắc (Horse Race)

- **Game ID**: `horserace`
- **Category**: `DICE`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `HorseRaceScreen` (`packages: horserace,e8`)
- **Web Engine Module**: `dice_race` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Multi-Track Dice Advancement Engine

## Luật Chơi (Rules)
Đổ xúc xắc đưa chú ngựa của bạn vượt rào về đích nhanh nhất trên đường đua.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.