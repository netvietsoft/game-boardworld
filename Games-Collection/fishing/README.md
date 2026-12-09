# 39. Câu Cá Đại Dương (Ocean Fishing)

- **Game ID**: `fishing`
- **Category**: `ACTION`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `FishingScreen` (`packages: fishing,a8`)
- **Web Engine Module**: `memory_grid` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Hook Trajectory & High-Value Fish Targeting AI

## Luật Chơi (Rules)
Thả lưỡi câu đúng thời điểm để câu được những chú cá lớn nhiều điểm nhất dưới đáy biển!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.