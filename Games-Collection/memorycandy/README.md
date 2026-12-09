# 30. Kẹo Ngọt Trí Nhớ (Memory Candy)

- **Game ID**: `memorycandy`
- **Category**: `MEMORY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `MemoryCandyScreen` (`packages: memorycandy`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Candy Pair Memory Recall AI

## Luật Chơi (Rules)
Ghi nhớ vị trí các viên kẹo ngọt đầy màu sắc và lật mở từng cặp giống nhau để giành điểm cao nhất.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.