# 22. Hộp Gỗ Lật Số (Shut The Box)

- **Game ID**: `shutthebox`
- **Category**: `DICE`
- **Players**: `1-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `ShutTheBoxScreen` (`packages: shutthebox`)
- **Web Engine Module**: `shut_box` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Subset-Sum Tile Flipping Optimizer (Ưu tiên đóng số lớn)

## Luật Chơi (Rules)
Đổ 2 xúc xắc và lật úp các thẻ gỗ từ 1 đến 9 có tổng bằng tổng điểm xúc xắc. Ai có tổng các thẻ còn mở thấp nhất sẽ thắng!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.