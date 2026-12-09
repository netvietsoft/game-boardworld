# 19. Cờ Hùm Pong Hau K'i (Pong Hau K'i)

- **Game ID**: `ponghauki`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `PonghaukiScreen` (`packages: ponghauki`)
- **Web Engine Module**: `graph_mill` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Graph Mobility Minimax (Khóa kín đường đi đối phương)

## Luật Chơi (Rules)
Trượt 2 quân cờ giữa 5 đỉnh trên bàn cờ sao cho đối phương không còn đỉnh trống hợp lệ nào để di chuyển!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.