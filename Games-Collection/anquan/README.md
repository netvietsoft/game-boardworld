# 07. Ô Ăn Quan Dân Gian (Mandarin Square Capturing)

- **Game ID**: `anquan`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `AnQuanScreen` (`packages: anquan`)
- **Web Engine Module**: `anquan` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Greedy Multi-Sow Simulation (Tối ưu nước rải quân ăn nhiều dân & quan nhất)

## Luật Chơi (Rules)
Rải quân từ một ô dân theo chiều kim đồng hồ hoặc ngược lại. Nếu sau viên cuối cùng có 1 ô trống rồi đến ô có quân thì được ăn toàn bộ số quân ở ô đó!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.