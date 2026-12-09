# 17. Cờ Chín Quân (Nine Men's Morris)

- **Game ID**: `morris`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `MensMorrisScreen` (`packages: morris`)
- **Web Engine Module**: `graph_mill` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Mill Formation (3-in-a-row) & Piece Blockade AI

## Luật Chơi (Rules)
Đặt và di chuyển 9 quân cờ trên các giao điểm. Mỗi khi tạo thành hàng 3 quân (Mill), bạn được bắt 1 quân của đối phương!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.