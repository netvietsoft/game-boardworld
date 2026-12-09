# 31. Chim Cánh Cụt Giấu Trứng (Pengoloo)

- **Game ID**: `pengoloo`
- **Category**: `MEMORY`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `PengolooScreen` (`packages: pengoloo,o8`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Color Dice + Penguin Egg Memory AI

## Luật Chơi (Rules)
Đổ 2 xúc xắc màu sắc rồi nhấc các chú chim cánh cụt lên để tìm quả trứng có màu trùng với xúc xắc! Ai thu thập đủ 6 chim cánh cụt trước sẽ thắng.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.