# 32. Cờ Trí Nhớ Gỗ Màu (Wooden Memory Chess)

- **Game ID**: `woodenmemory`
- **Category**: `MEMORY`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `WoodenMemoryScreen` (`packages: woodenmemory`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Color-Tip Peg Memory Recall AI

## Luật Chơi (Rules)
Đổ xúc xắc màu rồi rút chốt gỗ trên bàn tròn có chân sơn đúng màu vừa đổ!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.