# 36. Hộp Bắp Rang Nổ (Popcorn Pop)

- **Game ID**: `popcorn`
- **Category**: `ACTION`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `PopCornScreen` (`packages: popcorn`)
- **Web Engine Module**: `press_luck` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Timed Catch & Bomb Avoidance AI

## Luật Chơi (Rules)
Thu thập những hạt bắp rang vàng ươm bắn ra từ hộp và né những hạt bắp cháy nổ!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.