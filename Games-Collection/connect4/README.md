# 05. Cờ Thả Xu 4 Hàng (Connect 4)

- **Game ID**: `connect4`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `Connect4Screen` (`packages: connect4`)
- **Web Engine Module**: `connect4` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Minimax Depth-5 + Window-4 Heuristic Evaluation

## Luật Chơi (Rules)
Thả đồng xu vào 1 trong 7 cột. Đồng xu rơi xuống ô trống thấp nhất. Ai xếp được 4 đồng xu cùng màu liên tiếp (ngang, dọc, chéo) trước sẽ thắng!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.