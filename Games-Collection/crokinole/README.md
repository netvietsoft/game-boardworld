# 15. Búng Đĩa Tròn Crokinole (Crokinole)

- **Game ID**: `crokinole`
- **Category**: `ACTION`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `CrokinoleScreen` (`packages: crokinole`)
- **Web Engine Module**: `physics_sports` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Center Bullseye (20-pt) & Opponent Knock-out AI

## Luật Chơi (Rules)
Búng đĩa trượt vào vùng tâm 20 điểm và đẩy đĩa đối phương ra vùng điểm thấp hơn ở rìa bàn tròn.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.