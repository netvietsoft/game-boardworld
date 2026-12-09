# 29. Lật Thẻ Trí Nhớ (Memo Card Match)

- **Game ID**: `memocard`
- **Category**: `MEMORY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `MemoCardScreen` (`packages: memocard`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Bounded Working-Memory Card Recall AI

## Luật Chơi (Rules)
Lật 2 lá bài mỗi lượt để tìm cặp hình giống nhau. Tìm đúng cặp sẽ được ghi điểm và đi tiếp lượt nữa!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.