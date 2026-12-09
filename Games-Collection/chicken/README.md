# 42. Gà Mái Đẻ Trứng (Clucking Chicken)

- **Game ID**: `chicken`
- **Category**: `ACTION`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `ChickenScreen` (`packages: chicken`)
- **Web Engine Module**: `press_luck` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Nest Pump & Egg Collection AI

## Luật Chơi (Rules)
Nhấn vào chú gà mái theo số lần xúc xắc và chờ xem gà có đẻ trứng vàng may mắn cho bạn hay không!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.