# 25. Cờ Bấm Xúc Xắc Trouble (Pop-O-Matic Trouble)

- **Game ID**: `trouble`
- **Category**: `DICE`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `TroubleScreen` (`packages: trouble,d9`)
- **Web Engine Module**: `dice_race` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Pop-O-Matic Dice Dome & Safe Home Entry AI

## Luật Chơi (Rules)
Nhấn lồng xúc xắc ở giữa bàn để đua 4 quân cờ về đích. Đáp trúng ô đối phương sẽ đá quân họ về vạch xuất phát!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.