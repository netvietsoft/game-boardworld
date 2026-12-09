# 04. Cờ Cốc Lồng Nhau (Gobblet Gobblers)

- **Game ID**: `gobblet`
- **Category**: `STRATEGY`
- **Players**: `1-2P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `GobbletScreen` (`packages: gobblet,b8`)
- **Web Engine Module**: `gobblet` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Minimax Nesting Stack Evaluation (Small/Medium/Large Cups)

## Luật Chơi (Rules)
Mỗi bên có các cốc kích thước Nhỏ, Vừa, Lớn. Cốc lớn hơn có thể úp đè lên cốc nhỏ hơn. Xếp 3 cốc cùng màu thẳng hàng để thắng!

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.