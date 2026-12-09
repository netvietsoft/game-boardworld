# 33. Trí Nhớ Pop It (Pop It Memory)

- **Game ID**: `popitmemory`
- **Category**: `MEMORY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `PopitMemoryScreen` (`packages: popitmemory,r8`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Sequence Pattern Memory AI

## Luật Chơi (Rules)
Quan sát thứ tự các nút bong bóng Pop It phát sáng và nhấn lại chính xác theo đúng trình tự!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.