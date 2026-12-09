# 02. Đâm Hải Tặc (Pirate Pop-Up)

- **Game ID**: `pirate`
- **Category**: `ACTION`
- **Players**: `1-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `PirateScreen` (`packages: pirate,p8`)
- **Web Engine Module**: `press_luck` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Xác suất khe thùng thuốc súng + Bot chọn khe trống

## Luật Chơi (Rules)
Lần lượt cắm kiếm vào các khe trên thùng gỗ. Người cắm trúng khe kích hoạt khiến Hải Tặc bay lên sẽ thua!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.