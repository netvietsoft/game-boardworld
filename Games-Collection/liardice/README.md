# 24. Xúc Xắc Nói Dối (Liar's Dice)

- **Game ID**: `liardice`
- **Category**: `DICE`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `LiarDiceScreen` (`packages: liardice,g8`)
- **Web Engine Module**: `shut_box` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Binomial Probability Bluffing & Call-Out Engine

## Luật Chơi (Rules)
Đoán tổng số lượng mặt xúc xắc ẩn dưới toàn bộ các cốc trên bàn. Tăng cược hoặc lật tẩy (Call Liar) khi nghi ngờ đối thủ nói dối!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.