# 49. Lăn Bi Vào Lỗ Điểm (Skee-Ball / Skill Ball)

- **Game ID**: `skillball`
- **Category**: `ACTION`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `SkillBallScreen` (`packages: skillball`)
- **Web Engine Module**: `physics_sports` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Ramp Launch Velocity & 100-pt Ring Targeting AI

## Luật Chơi (Rules)
Căn góc và lực vuốt để lăn bóng bay qua dốc nhảy rơi vào các vòng tròn 50-100 điểm!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.