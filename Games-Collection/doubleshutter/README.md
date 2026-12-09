# 23. Hộp Gỗ Hai Tầng (Double Shutter)

- **Game ID**: `doubleshutter`
- **Category**: `DICE`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `DoubleShutterScreen` (`packages: doubleshutter`)
- **Web Engine Module**: `shut_box` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Dual-Row Subset-Sum Optimizer

## Luật Chơi (Rules)
Phiên bản nâng cấp của Shut The Box với 2 hàng thẻ số lật liên hoàn: đóng thẻ hàng trước để mở khóa thẻ hàng sau!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.