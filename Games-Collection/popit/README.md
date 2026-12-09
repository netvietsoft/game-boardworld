# 35. Bấm Bong Bóng Chiến Thuật (Pop It Nim Duel)

- **Game ID**: `popit`
- **Category**: `ACTION`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `PopitScreen` (`packages: popit`)
- **Web Engine Module**: `press_luck` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Nim-Sum XOR Optimal Row Bubble Popping AI

## Luật Chơi (Rules)
Mỗi lượt chọn 1 hàng và bấm nổ số lượng bong bóng tùy ý trên hàng đó. Ai buộc phải bấm quả bong bóng cuối cùng sẽ thua!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.