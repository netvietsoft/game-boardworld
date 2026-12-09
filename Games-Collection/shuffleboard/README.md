# 48. Trượt Đĩa Shuffleboard (Shuffleboard)

- **Game ID**: `shuffleboard`
- **Category**: `ACTION`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `ShuffleBoardScreen` (`packages: shuffleboard`)
- **Web Engine Module**: `physics_sports` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Friction Calibration & High-Zone Stopping AI

## Luật Chơi (Rules)
Vuốt đẩy đĩa trượt dọc theo mặt bàn gỗ dài sao cho đĩa dừng lại ở vạch điểm cao nhất ở cuối bàn mà không rơi xuống rãnh!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.