# 43. Gà Tây Nhảy Lò Xo (Sitting Turkey)

- **Game ID**: `sittingturkey`
- **Category**: `ACTION`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `SittingTurkeyScreen` (`packages: sittingturkey,v8`)
- **Web Engine Module**: `press_luck` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Trigger Avoidance Turn AI

## Luật Chơi (Rules)
Lần lượt đặt phụ kiện/nhấn lò xo mà không làm chú Gà Tây giật mình nhảy tung lên!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.