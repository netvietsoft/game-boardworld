# 13. Bắn Đĩa Dây Thun (Sling Puck)

- **Game ID**: `slingpuck`
- **Category**: `ACTION`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `SlingPuckScreen` (`packages: slingpuck`)
- **Web Engine Module**: `physics_sports` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Elastic Slingshot Aiming toward Center Gate

## Luật Chơi (Rules)
Kéo các quân gỗ về phía dây thun và bắn xuyên qua khe cửa hẹp ở giữa sang hết phần sân đối phương để chiến thắng!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.