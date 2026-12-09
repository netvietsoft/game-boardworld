# 16. Cờ Backgammon (Backgammon)

- **Game ID**: `backgammon`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `BgScreen` (`packages: backgammon,t7`)
- **Web Engine Module**: `dice_race` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Pip-Count & Blot Hitting / Point Making Heuristic

## Luật Chơi (Rules)
Đổ 2 xúc xắc để di chuyển 15 quân cờ dọc theo 24 mũi tam giác về sân nhà và rút hết quân ra khỏi bàn trước đối thủ.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.