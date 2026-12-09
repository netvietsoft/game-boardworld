# 08. Cờ Cá Ngựa (Ludo Classic)

- **Game ID**: `ludo`
- **Category**: `DICE`
- **Players**: `2-4P` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: `LudoScreen` (`packages: ludo,h8`)
- **Web Engine Module**: `dice_race` (`engine/boardworld-engine.js`)
- **AI / Bot Heuristic**: Priority Token Advancement (Ưu tiên đá quân đối phương > Ra quân khi đổ 6 > Về đích)

## Luật Chơi (Rules)
Đổ xúc xắc (ra 6 để xuất quân) và di chuyển 4 quân cá ngựa vòng quanh bàn cờ về chuồng đích trước đối thủ.

## Cấu Trúc Thư Mục
- `index.html`: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- `src/`: Mã nguồn Java (`LibGDX`) đã khôi phục 100% của trò chơi.
- `assets/`: Tài nguyên hình ảnh (`icon.png`, `.atlas`, `.png`), âm thanh (`.ogg`/`.mp3`) và hiệu ứng của trò chơi.
- `game.json`: Hồ sơ cấu hình kỹ thuật và thuật toán AI.