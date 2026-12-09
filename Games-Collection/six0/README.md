# 21. Cờ Cáo Và Ngỗng (Fox & Geese (Six0))

- **Game ID**: `six0`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `SixScreen` (`packages: six0,w8`)
- **Web Engine Module**: `graph_mill` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Asymmetric Capture vs Encirclement Minimax

## Luật Chơi (Rules)
Trò chơi chiến thuật bất đối xứng trên bàn chữ thập: Cáo nhảy qua Ngỗng để ăn quân, trong khi đàn Ngỗng phối hợp bao vây khóa chặt Cáo.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.