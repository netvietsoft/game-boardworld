# 46. Hộp Hề Bật Nắp (Jack-in-the-Box)

- **Game ID**: `jack`
- **Category**: `ACTION`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `JackScreen` (`packages: jack,f8`)
- **Web Engine Module**: `press_luck` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Crank Turn Risk Evaluation AI

## Luật Chơi (Rules)
Quay tay cầm hộp nhạc theo số lượt chỉ định. Ai làm chú hề Jack bật tung nắp hộp ra ngoài sẽ thua!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.