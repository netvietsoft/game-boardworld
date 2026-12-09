/**
 * Deep Asset Decoder, Atlas Sprite Cropper, Playing Card Generator & 52-Game Thumbnail Builder
 * Uses real Chromium via Playwright + HTML5 Canvas to:
 * 1. Strip 4-byte "fire" (0x66697265) and 3-byte "zen" (0x7A656E) prefixes from all PNG/JPG assets
 * 2. Extract dice/atlas/textures.png+.atlas and new0/atlas/aTextures.png+.atlas from SOURCE/base_1.33.apk
 * 3. Parse LibGDX .atlas files and crop every individual sprite region (handling rotate: true & rotate: 90/270)
 * 4. Generate 52 high-resolution 480x300 composite game thumbnails (thumb_<id>.png) using bg_menu.jpg + shelf.png + 3D icon_<id>.png
 * 5. Generate 54 high-resolution playing cards (1_Club..13_Spade, joker, backside) and board textures to replace 7,165-byte placeholders
 * 6. Synchronize all valid assets across WEB-GAME-HTML, CONVERT/apps/web, GAMES-TONG-HOP, and CONVERT/Games-Collection
 */
const fs = require('fs');
const path = require('path');
const zlib = require('zlib');
const { chromium } = require('playwright');

const ROOT = 'E:\\Decompiler\\GAME\\OFFLINE\\com.boardworld';
const ANDROID_ASSETS = path.join(ROOT, 'CONVERT', 'apps', 'android', 'src', 'main', 'assets');
const WEB_HTML_DIR = path.join(ROOT, 'WEB-GAME-HTML');
const CONVERT_WEB_DIR = path.join(ROOT, 'CONVERT', 'apps', 'web');
const GAMES_TONG_HOP = path.join(ROOT, 'GAMES-TONG-HOP');
const GAMES_COLLECTION = path.join(ROOT, 'CONVERT', 'Games-Collection');
const APK_133 = path.join(ROOT, 'SOURCE', 'base_1.33.apk');

const GAMES_META = [
  { num: '01', id: 'crocodile', title: 'Crocodile Dentist', vi: 'Khám Răng Cá Sấu', cat: 'Action / Party', bg: ['#14532d', '#064e3b'], accent: '#22c55e' },
  { num: '02', id: 'pirate', title: 'Pop-Up Pirate', vi: 'Đâm Hải Tặc', cat: 'Action / Party', bg: ['#7c2d12', '#451a03'], accent: '#f97316' },
  { num: '03', id: 'tiktaktoe', title: 'Tic Tac Toe', vi: 'Cờ Ca-rô 3x3 / 5x5', cat: 'Board / Strategy', bg: ['#78350f', '#451a03'], accent: '#f59e0b' },
  { num: '04', id: 'gobblet', title: 'Gobblet Gobblers', vi: 'Cờ Cá Lớn Nuốt Cá Bé', cat: 'Board / Strategy', bg: ['#1e3a8a', '#172554'], accent: '#38bdf8' },
  { num: '05', id: 'connect4', title: 'Four in a Row', vi: 'Cờ Thả 4 Quân (Connect 4)', cat: 'Board / Strategy', bg: ['#1d4ed8', '#1e1b4b'], accent: '#facc15' },
  { num: '06', id: 'domino', title: 'Dominoes', vi: 'Cờ Domino', cat: 'Board / Strategy', bg: ['#065f46', '#022c22'], accent: '#34d399' },
  { num: '07', id: 'anquan', title: 'Mancala (Ô Ăn Quan)', vi: 'Ô Ăn Quan Dân Gian', cat: 'Board / Strategy', bg: ['#92400e', '#451a03'], accent: '#fbbf24' },
  { num: '08', id: 'ludo', title: 'Ludo Classic', vi: 'Cờ Cá Ngựa Ludo', cat: 'Dice / Board', bg: ['#1e40af', '#7f1d1d'], accent: '#fde047' },
  { num: '09', id: 'monopoly', title: 'Business Tycoon', vi: 'Cờ Tỷ Phú', cat: 'Dice / Board', bg: ['#047857', '#064e3b'], accent: '#6ee7b7' },
  { num: '10', id: 'snakeladder', title: 'Snakes & Ladders', vi: 'Cờ Rắn Leo Thang', cat: 'Dice / Board', bg: ['#4338ca', '#1e1b4b'], accent: '#a78bfa' },
  { num: '11', id: 'hockey', title: 'Air Hockey', vi: 'Khúc Côn Cầu Trên Bàn', cat: 'Sports / Physics', bg: ['#0369a1', '#0c4a6e'], accent: '#38bdf8' },
  { num: '12', id: 'soccer', title: 'Finger Soccer', vi: 'Bóng Đá Bàn', cat: 'Sports / Physics', bg: ['#15803d', '#052e16'], accent: '#4ade80' },
  { num: '13', id: 'slingpuck', title: 'Sling Puck (Super Winner)', vi: 'Bắn Đĩa Dây Thun', cat: 'Sports / Physics', bg: ['#9a3412', '#431407'], accent: '#fb923c' },
  { num: '14', id: 'carrom', title: 'Carrom Disc Pool', vi: 'Bàn Búng Đĩa Carrom', cat: 'Sports / Physics', bg: ['#b45309', '#451a03'], accent: '#fcd34d' },
  { num: '15', id: 'crokinole', title: 'Crokinole', vi: 'Búng Đĩa Vòng Tròn Crokinole', cat: 'Sports / Physics', bg: ['#991b1b', '#450a0a'], accent: '#f87171' },
  { num: '16', id: 'backgammon', title: 'Backgammon', vi: 'Cờ Tào Cáo Backgammon', cat: 'Board / Strategy', bg: ['#6b21a8', '#2e1065'], accent: '#c084fc' },
  { num: '17', id: 'morris', title: "Nine Men's Morris", vi: 'Cờ Chín Quân (Morris)', cat: 'Board / Strategy', bg: ['#854d0e', '#422006'], accent: '#facc15' },
  { num: '18', id: 'tapatan', title: 'Tapatan', vi: 'Cờ Ba Quân Tapatan', cat: 'Board / Strategy', bg: ['#9d174d', '#500724'], accent: '#f472b6' },
  { num: '19', id: 'ponghauki', title: 'Pong Hau Ki', vi: 'Cờ Gánh / Cờ Vây Chặn', cat: 'Board / Strategy', bg: ['#115e59', '#042f2e'], accent: '#2dd4bf' },
  { num: '20', id: 'pushit', title: 'Reversi / Othello', vi: 'Cờ Lật Quân Reversi', cat: 'Board / Strategy', bg: ['#065f46', '#022c22'], accent: '#10b981' },
  { num: '21', id: 'six0', title: 'Fox and Geese', vi: 'Cáo Và Ngỗng (33 Điểm)', cat: 'Board / Strategy', bg: ['#7c2d12', '#431407'], accent: '#fb923c' },
  { num: '22', id: 'shutthebox', title: 'Shut The Box', vi: 'Đóng Hộp Số Xúc Xắc', cat: 'Dice / Math', bg: ['#14532d', '#052e16'], accent: '#86efac' },
  { num: '23', id: 'doubleshutter', title: 'Double Shutter', vi: 'Đóng Hộp Số Kép 2 Tầng', cat: 'Dice / Math', bg: ['#7f1d1d', '#450a0a'], accent: '#fca5a5' },
  { num: '24', id: 'liardice', title: "Liar's Dice", vi: 'Xúc Xắc Nói Dối', cat: 'Dice / Bluff', bg: ['#312e81', '#1e1b4b'], accent: '#818cf8' },
  { num: '25', id: 'trouble', title: 'Pop-O-Matic Trouble', vi: 'Cờ Nhấn Xúc Xắc Trouble', cat: 'Dice / Board', bg: ['#0284c7', '#082f49'], accent: '#38bdf8' },
  { num: '26', id: 'sorry', title: 'Sorry! Board Game', vi: 'Cờ Trượt Sorry!', cat: 'Card / Board', bg: ['#dc2626', '#450a0a'], accent: '#fde047' },
  { num: '27', id: 'horserace', title: 'Horse Race Derby', vi: 'Đua Ngựa Vượt Rào', cat: 'Dice / Racing', bg: ['#15803d', '#052e16'], accent: '#bef264' },
  { num: '28', id: 'battleship', title: 'Sea Battle Radar', vi: 'Bắn Tàu Chiến Trên Biển', cat: 'Strategy / Grid', bg: ['#0f172a', '#0369a1'], accent: '#38bdf8' },
  { num: '29', id: 'memocard', title: 'Memory Cards', vi: 'Lật Bài Trí Nhớ', cat: 'Memory / Card', bg: ['#6d28d9', '#2e1065'], accent: '#ddd6fe' },
  { num: '30', id: 'memorycandy', title: 'Memory Candy', vi: 'Ghép Kẹo Ngọt Trí Nhớ', cat: 'Memory / Card', bg: ['#be185d', '#500724'], accent: '#fbcfe8' },
  { num: '31', id: 'pengoloo', title: 'Pengoloo', vi: 'Chim Cánh Cụt Tìm Trứng Màu', cat: 'Memory / Dice', bg: ['#0284c7', '#0c4a6e'], accent: '#bae6fd' },
  { num: '32', id: 'woodenmemory', title: 'Wooden Memory Chess', vi: 'Cờ Gỗ Nhớ Màu Xúc Xắc', cat: 'Memory / Dice', bg: ['#a16207', '#422006'], accent: '#fef08a' },
  { num: '33', id: 'popitmemory', title: 'Pop It Memory', vi: 'Nhớ Chuỗi Bấm Pop It', cat: 'Memory / Action', bg: ['#7e22ce', '#3b0764'], accent: '#e879f9' },
  { num: '34', id: 'oldmaid', title: 'Old Maid Card Game', vi: 'Bài Rút Quân Joker', cat: 'Card / Party', bg: ['#991b1b', '#450a0a'], accent: '#fca5a5' },
  { num: '35', id: 'popit', title: 'Pop It Fidget Duel', vi: 'Đấu Trí Bấm Bong Bóng Pop It', cat: 'Action / Strategy', bg: ['#db2777', '#500724'], accent: '#f472b6' },
  { num: '36', id: 'popcorn', title: 'Popcorn Catch', vi: 'Hứng Bắp Rang Bơ Nổ', cat: 'Action / Arcade', bg: ['#dc2626', '#7c2d12'], accent: '#fde047' },
  { num: '37', id: 'molesmash', title: 'Mole Smash', vi: 'Đập Chuột Chũi Đội Nón', cat: 'Action / Reflex', bg: ['#3f6212', '#1a2e05'], accent: '#a3e635' },
  { num: '38', id: 'mole', title: 'Whack A Mole', vi: 'Đập Chuột Chũi Cổ Điển', cat: 'Action / Reflex', bg: ['#854d0e', '#422006'], accent: '#facc15' },
  { num: '39', id: 'fishing', title: 'Deep Sea Fishing', vi: 'Câu Cá Đại Dương', cat: 'Action / Arcade', bg: ['#0369a1', '#082f49'], accent: '#7dd3fc' },
  { num: '40', id: 'bigcatch', title: 'Let’s Go Fishin’', vi: 'Hồ Câu Cá Xoay Tròn', cat: 'Action / Party', bg: ['#0891b2', '#164e63'], accent: '#67e8f9' },
  { num: '41', id: 'hippo', title: 'Hungry Hippos', vi: 'Hà Mã Đớp Bi', cat: 'Action / Party', bg: ['#0d9488', '#134e4a'], accent: '#5eead4' },
  { num: '42', id: 'chicken', title: 'Lucky Chicken', vi: 'Gà Đẻ Trứng Vàng', cat: 'Action / Party', bg: ['#ca8a04', '#422006'], accent: '#fde047' },
  { num: '43', id: 'sittingturkey', title: 'Sitting Turkey', vi: 'Gà Tây Giữ Thăng Bằng', cat: 'Action / Party', bg: ['#b45309', '#451a03'], accent: '#fdba74' },
  { num: '44', id: 'pocky', title: 'Shocking Pocky', vi: 'Rút Bánh Que Pocky', cat: 'Action / Party', bg: ['#b91c1c', '#450a0a'], accent: '#fecaca' },
  { num: '45', id: 'shakebite', title: 'Beware of the Dog', vi: 'Gắp Xương Chó Ngủ', cat: 'Action / Party', bg: ['#78350f', '#451a03'], accent: '#fcd34d' },
  { num: '46', id: 'jack', title: 'Jumping Jack', vi: 'Hộp Hề Lò Xo Bật Nhảy', cat: 'Action / Party', bg: ['#6d28d9', '#2e1065'], accent: '#c4b5fd' },
  { num: '47', id: 'snail', title: 'Snail’s Pace Race', vi: 'Đua Ốc Sên Xúc Xắc Màu', cat: 'Dice / Racing', bg: ['#15803d', '#14532d'], accent: '#86efac' },
  { num: '48', id: 'shuffleboard', title: 'Table Shuffleboard', vi: 'Trượt Đĩa Gỗ Shuffleboard', cat: 'Sports / Physics', bg: ['#92400e', '#451a03'], accent: '#fcd34d' },
  { num: '49', id: 'skillball', title: 'Skee-Ball Arcade', vi: 'Lăn Bóng Vào Lỗ Tính Điểm', cat: 'Sports / Physics', bg: ['#be123c', '#4c0519'], accent: '#fda4af' },
  { num: '50', id: 'golfball', title: 'Mini Golf Master', vi: 'Đánh Golf Mini Vượt Chướng Ngại', cat: 'Sports / Physics', bg: ['#166534', '#052e16'], accent: '#4ade80' },
  { num: '51', id: 'newton', title: "Newton's Gravity", vi: 'Tháp Cân Bằng Trọng Lực', cat: 'Board / Strategy', bg: ['#4338ca', '#1e1b4b'], accent: '#a5b4fc' },
  { num: '52', id: 'checker', title: 'Checkers (Draughts)', vi: 'Cờ Đam Quốc Tế 8x8', cat: 'Board / Strategy', bg: ['#7f1d1d', '#1f2937'], accent: '#f87171' }
];

// Strip "fire" (0x66 0x69 0x72 0x65) or "zen" (0x7A 0x65 0x6E) prefix from a Buffer
function stripCustomHeader(buf) {
  if (!buf || buf.length < 8) return buf;
  if (buf[0] === 0x66 && buf[1] === 0x69 && buf[2] === 0x72 && buf[3] === 0x65) {
    return buf.slice(4);
  }
  if (buf[0] === 0x7a && buf[1] === 0x65 && buf[2] === 0x6e) {
    return buf.slice(3);
  }
  return buf;
}

function isValidImageBuffer(buf) {
  if (!buf || buf.length < 8) return false;
  // PNG
  if (buf[0] === 0x89 && buf[1] === 0x50 && buf[2] === 0x4E && buf[3] === 0x47) return 'png';
  // JPG
  if (buf[0] === 0xFF && buf[1] === 0xD8 && buf[2] === 0xFF) return 'jpg';
  return false;
}

// Extract specific entries from a ZIP/APK file
function extractFromZip(zipPath, targetPaths) {
  const result = {};
  if (!fs.existsSync(zipPath)) return result;
  const buf = fs.readFileSync(zipPath);
  // Find End of Central Directory (0x06054b50)
  let eocdOffset = -1;
  for (let i = buf.length - 22; i >= Math.max(0, buf.length - 65557); i--) {
    if (buf.readUInt32LE(i) === 0x06054b50) {
      eocdOffset = i;
      break;
    }
  }
  if (eocdOffset < 0) return result;
  const cdEntries = buf.readUInt16LE(eocdOffset + 10);
  const cdOffset = buf.readUInt32LE(eocdOffset + 16);
  let pos = cdOffset;
  const wanted = new Set(targetPaths);
  for (let i = 0; i < cdEntries; i++) {
    if (buf.readUInt32LE(pos) !== 0x02014b50) break;
    const compMethod = buf.readUInt16LE(pos + 10);
    const compSize = buf.readUInt32LE(pos + 20);
    const fnLen = buf.readUInt16LE(pos + 28);
    const extraLen = buf.readUInt16LE(pos + 30);
    const commentLen = buf.readUInt16LE(pos + 32);
    const localHeaderOffset = buf.readUInt32LE(pos + 42);
    const name = buf.slice(pos + 46, pos + 46 + fnLen).toString('utf8');
    pos += 46 + fnLen + extraLen + commentLen;
    if (wanted.has(name)) {
      const lFnLen = buf.readUInt16LE(localHeaderOffset + 26);
      const lExtraLen = buf.readUInt16LE(localHeaderOffset + 28);
      const dataStart = localHeaderOffset + 30 + lFnLen + lExtraLen;
      const compData = buf.slice(dataStart, dataStart + compSize);
      let raw = compMethod === 0 ? compData : zlib.inflateRawSync(compData);
      result[name] = stripCustomHeader(raw);
    }
  }
  return result;
}

// Parse LibGDX .atlas text into pages and regions
function parseLibGdxAtlas(atlasText) {
  const lines = atlasText.replace(/\r/g, '').split('\n');
  const pages = [];
  let currentPage = null;
  let currentRegion = null;

  for (let rawLine of lines) {
    const line = rawLine.trimEnd();
    if (!line.trim()) {
      currentPage = null;
      currentRegion = null;
      continue;
    }
    if (!currentPage) {
      currentPage = { file: line.trim(), regions: [] };
      pages.push(currentPage);
      continue;
    }
    const isIndented = rawLine.startsWith(' ') || rawLine.startsWith('\t');
    if (!isIndented && !line.includes(':')) {
      currentRegion = { name: line.trim(), rotate: false, x: 0, y: 0, w: 0, h: 0, index: -1 };
      currentPage.regions.push(currentRegion);
      continue;
    }
    const colonIdx = line.indexOf(':');
    if (colonIdx > 0) {
      const key = line.slice(0, colonIdx).trim();
      const val = line.slice(colonIdx + 1).trim();
      if (currentRegion) {
        if (key === 'rotate') {
          currentRegion.rotate = (val === 'true' || val === '90' || val === '270');
          currentRegion.rotateDeg = val === '270' ? 270 : (currentRegion.rotate ? 90 : 0);
        } else if (key === 'xy') {
          const [x, y] = val.split(',').map(s => parseInt(s.trim(), 10));
          currentRegion.x = x; currentRegion.y = y;
        } else if (key === 'size') {
          const [w, h] = val.split(',').map(s => parseInt(s.trim(), 10));
          currentRegion.w = w; currentRegion.h = h;
        } else if (key === 'index') {
          currentRegion.index = parseInt(val, 10);
        }
      }
    }
  }
  return pages;
}

function ensureDir(d) {
  if (!fs.existsSync(d)) fs.mkdirSync(d, { recursive: true });
}

function walkFiles(dir, fileList = []) {
  if (!fs.existsSync(dir)) return fileList;
  for (const entry of fs.readdirSync(dir, { withFileTypes: true })) {
    const full = path.join(dir, entry.name);
    if (entry.isDirectory()) walkFiles(full, fileList);
    else fileList.push(full);
  }
  return fileList;
}

async function main() {
  console.log('=== [1/6] Stripping "fire" and "zen" headers across all asset directories ===');
  const rootsToClean = [WEB_HTML_DIR, CONVERT_WEB_DIR, GAMES_TONG_HOP, GAMES_COLLECTION];
  let strippedCount = 0;
  for (const r of rootsToClean) {
    const files = walkFiles(r);
    for (const f of files) {
      const ext = path.extname(f).toLowerCase();
      if (ext === '.png' || ext === '.jpg' || ext === '.jpeg') {
        const raw = fs.readFileSync(f);
        const clean = stripCustomHeader(raw);
        if (clean.length !== raw.length) {
          fs.writeFileSync(f, clean);
          strippedCount++;
        }
      }
    }
  }
  console.log(`Stripped custom headers from ${strippedCount} existing files.`);

  console.log('=== [2/6] Extracting dice & new0 atlases from SOURCE/base_1.33.apk ===');
  const apkExtracted = extractFromZip(APK_133, [
    'assets/dice/atlas/textures.atlas',
    'assets/dice/atlas/textures.png',
    'assets/new0/atlas/aTextures.atlas',
    'assets/new0/atlas/aTextures.png',
    'assets/pirate/slots_config.json'
  ]);
  console.log('Extracted from base_1.33.apk:', Object.keys(apkExtracted));

  // Prepare output directories in WEB-GAME-HTML/assets
  const webAssetsDir = path.join(WEB_HTML_DIR, 'assets');
  const thumbsDir = path.join(webAssetsDir, 'thumbs');
  const iconsDir = path.join(webAssetsDir, 'icons');
  const bgsDir = path.join(webAssetsDir, 'backgrounds');
  const spritesDir = path.join(webAssetsDir, 'sprites');
  const soundsDir = path.join(webAssetsDir, 'sounds');
  const cardsDir = path.join(spritesDir, 'cards');
  [webAssetsDir, thumbsDir, iconsDir, bgsDir, spritesDir, soundsDir, cardsDir].forEach(ensureDir);

  // Copy all menu/icons/*.png (already valid PNGs, strip header just in case)
  const srcIconsDir = path.join(ANDROID_ASSETS, 'menu', 'icons');
  if (fs.existsSync(srcIconsDir)) {
    for (const fn of fs.readdirSync(srcIconsDir)) {
      if (fn.endsWith('.png') || fn.endsWith('.jpg')) {
        const buf = stripCustomHeader(fs.readFileSync(path.join(srcIconsDir, fn)));
        fs.writeFileSync(path.join(iconsDir, fn), buf);
      }
    }
  }

  // Copy and decode genuine background images
  const bgSources = [
    { src: path.join(ANDROID_ASSETS, 'menu', 'texture', 'bg_menu.jpg'), dst: 'bg_menu.jpg' },
    { src: path.join(ANDROID_ASSETS, 'menu', 'texture', 'bg_brownwood.jpg'), dst: 'bg_brownwood.jpg' },
    { src: path.join(ANDROID_ASSETS, 'menu', 'texture', 'bg_connect4.jpg'), dst: 'bg_connect4.jpg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'crocodile', 'texture', 'bg_croc.jpg'), dst: 'bg_croc.jpg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'pirate', 'texture', 'bg_pirate.jpg'), dst: 'bg_pirate.jpg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'popcorn', 'texture', 'bg.jpg'), dst: 'bg_popcorn.jpg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'connect4', 'texture', 'board.png'), dst: 'connect4_board.png' },
    { src: path.join(ANDROID_ASSETS, 'games', 'connect4', 'texture', 'board_shadow.png'), dst: 'connect4_shadow.png' },
    { src: path.join(ANDROID_ASSETS, 'games', 'gobblet', 'texture', 'glow.png'), dst: 'gobblet_glow.png' }
  ];
  for (const item of bgSources) {
    if (fs.existsSync(item.src)) {
      const clean = stripCustomHeader(fs.readFileSync(item.src));
      if (isValidImageBuffer(clean)) {
        fs.writeFileSync(path.join(bgsDir, item.dst), clean);
      }
    }
  }

  // Copy real sound files (.mp3 & .ogg) to WEB-GAME-HTML/assets/sounds
  const soundCopyList = [
    { src: path.join(ANDROID_ASSETS, 'sounds', 'click.mp3'), dst: 'click.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'win.mp3'), dst: 'win.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'lose.mp3'), dst: 'lose.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'Pop_A.mp3'), dst: 'pop_a.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'Pop_B.mp3'), dst: 'pop_b.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'Pop_C.mp3'), dst: 'pop_c.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'Alert_Appear.mp3'), dst: 'alert.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'Unlock.mp3'), dst: 'unlock.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'dice1.mp3'), dst: 'dice1.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'dice2.mp3'), dst: 'dice2.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'dice3.mp3'), dst: 'dice3.mp3' },
    { src: path.join(ANDROID_ASSETS, 'sounds', 'pen.mp3'), dst: 'pen.mp3' },
    { src: path.join(ANDROID_ASSETS, 'games', 'crocodile', 'sound', 'bite.ogg'), dst: 'croc_bite.ogg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'crocodile', 'sound', 'tik.ogg'), dst: 'croc_tik.ogg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'crocodile', 'sound', 'start1.ogg'), dst: 'croc_start.ogg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'pirate', 'sound', 'ev_hit_1.ogg'), dst: 'pirate_hit.ogg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'pirate', 'sound', 'ev_throw_1.ogg'), dst: 'pirate_throw.ogg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'pirate', 'sound', 'ready.ogg'), dst: 'pirate_ready.ogg' },
    { src: path.join(ANDROID_ASSETS, 'games', 'domino', 'sound', 'drop1.mp3'), dst: 'domino_drop1.mp3' },
    { src: path.join(ANDROID_ASSETS, 'games', 'domino', 'sound', 'drop2.mp3'), dst: 'domino_drop2.mp3' }
  ];
  for (const s of soundCopyList) {
    if (fs.existsSync(s.src)) {
      fs.copyFileSync(s.src, path.join(soundsDir, s.dst));
    }
  }

  console.log('=== [3/6] Launching Headless Chromium via Playwright to crop Atlases & render Thumbnails/Cards ===');
  const browser = await chromium.launch({
    executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe',
    headless: true
  });
  const page = await browser.newPage();
  await page.setContent('<!DOCTYPE html><html><head><meta charset="utf-8"></head><body><canvas id="c"></canvas></body></html>');

  // Helper to crop all regions of an atlas in browser canvas
  async function cropAtlasInBrowser(gameFolder, atlasText, pageBuffersMap) {
    const outDir = path.join(spritesDir, gameFolder);
    ensureDir(outDir);
    const pages = parseLibGdxAtlas(atlasText);
    let totalCropped = 0;

    for (const p of pages) {
      const imgBuf = pageBuffersMap[p.file];
      if (!imgBuf) {
        console.warn(`Missing page buffer for ${p.file} in ${gameFolder}`);
        continue;
      }
      const mime = isValidImageBuffer(imgBuf) === 'jpg' ? 'image/jpeg' : 'image/png';
      const dataUrl = `data:${mime};base64,${imgBuf.toString('base64')}`;

      const croppedList = await page.evaluate(async ({ dataUrl, regions }) => {
        const img = new Image();
        await new Promise((res, rej) => { img.onload = res; img.onerror = rej; img.src = dataUrl; });
        const results = [];
        for (const r of regions) {
          const canvas = document.createElement('canvas');
          canvas.width = r.w;
          canvas.height = r.h;
          const ctx = canvas.getContext('2d');
          if (r.rotate) {
            // In LibGDX, rotate: true stores a WxH region rotated 90 deg CCW (so on sheet it occupies H width and W height)
            ctx.save();
            ctx.translate(r.w / 2, r.h / 2);
            ctx.rotate(Math.PI / 2);
            ctx.drawImage(img, r.x, r.y, r.h, r.w, -r.h / 2, -r.w / 2, r.h, r.w);
            ctx.restore();
          } else {
            ctx.drawImage(img, r.x, r.y, r.w, r.h, 0, 0, r.w, r.h);
          }
          const safeName = r.index >= 0 ? `${r.name}_${r.index}` : r.name;
          results.push({
            name: safeName.replace(/[\/\\]/g, '_'),
            b64: canvas.toDataURL('image/png').split(',')[1]
          });
        }
        return results;
      }, { dataUrl, regions: p.regions });

      for (const item of croppedList) {
        fs.writeFileSync(path.join(outDir, `${item.name}.png`), Buffer.from(item.b64, 'base64'));
        totalCropped++;
      }
    }
    return totalCropped;
  }

  // Define all atlases to crop
  const atlasJobs = [
    {
      name: 'crocodile',
      atlasPath: path.join(ANDROID_ASSETS, 'atlas', 'crocodile0.atlas'),
      dir: path.join(ANDROID_ASSETS, 'atlas')
    },
    {
      name: 'pirate',
      atlasPath: path.join(ANDROID_ASSETS, 'atlas', 'pirate0.atlas'),
      dir: path.join(ANDROID_ASSETS, 'atlas')
    },
    {
      name: 'tiktaktoe',
      atlasPath: path.join(ANDROID_ASSETS, 'atlas', 'tiktaktoe0.atlas'),
      dir: path.join(ANDROID_ASSETS, 'atlas')
    },
    {
      name: 'gobblet',
      atlasPath: path.join(ANDROID_ASSETS, 'atlas', 'gobblet0.atlas'),
      dir: path.join(ANDROID_ASSETS, 'atlas')
    },
    {
      name: 'connect4',
      atlasPath: path.join(ANDROID_ASSETS, 'atlas', 'connect40.atlas'),
      dir: path.join(ANDROID_ASSETS, 'atlas')
    },
    {
      name: 'popcorn',
      atlasPath: path.join(ANDROID_ASSETS, 'atlas', 'popcorn0.atlas'),
      dir: path.join(ANDROID_ASSETS, 'atlas')
    },
    {
      name: 'domino',
      atlasPath: path.join(ANDROID_ASSETS, 'games', 'domino', 'atlas', 'atlas0.atlas'),
      dir: path.join(ANDROID_ASSETS, 'games', 'domino', 'atlas')
    }
  ];

  for (const job of atlasJobs) {
    if (!fs.existsSync(job.atlasPath)) continue;
    const atlasText = fs.readFileSync(job.atlasPath, 'utf8');
    const pages = parseLibGdxAtlas(atlasText);
    const pageBuffers = {};
    for (const p of pages) {
      const pPath = path.join(job.dir, p.file);
      if (fs.existsSync(pPath)) {
        pageBuffers[p.file] = stripCustomHeader(fs.readFileSync(pPath));
      }
    }
    const cnt = await cropAtlasInBrowser(job.name, atlasText, pageBuffers);
    console.log(`Cropped ${cnt} sprites for [${job.name}]`);
  }

  // Also crop dice and new0 from base_1.33.apk
  if (apkExtracted['assets/dice/atlas/textures.atlas'] && apkExtracted['assets/dice/atlas/textures.png']) {
    const cnt = await cropAtlasInBrowser(
      'dice',
      apkExtracted['assets/dice/atlas/textures.atlas'].toString('utf8'),
      { 'textures.png': apkExtracted['assets/dice/atlas/textures.png'] }
    );
    console.log(`Cropped ${cnt} sprites for [dice] from base_1.33.apk`);
  }
  if (apkExtracted['assets/new0/atlas/aTextures.atlas'] && apkExtracted['assets/new0/atlas/aTextures.png']) {
    const cnt = await cropAtlasInBrowser(
      'common',
      apkExtracted['assets/new0/atlas/aTextures.atlas'].toString('utf8'),
      { 'aTextures.png': apkExtracted['assets/new0/atlas/aTextures.png'] }
    );
    console.log(`Cropped ${cnt} sprites for [common] from base_1.33.apk`);
  }

  console.log('=== [4/6] Generating 52 High-Resolution 480x300 Game Thumbnails ===');
  const bgMenuBuf = stripCustomHeader(fs.readFileSync(path.join(ANDROID_ASSETS, 'menu', 'texture', 'bg_menu.jpg')));
  const shelfBuf = stripCustomHeader(fs.readFileSync(path.join(ANDROID_ASSETS, 'menu', 'icons', 'shelf.png')));
  const bgMenuDataUrl = `data:image/jpeg;base64,${bgMenuBuf.toString('base64')}`;
  const shelfDataUrl = `data:image/png;base64,${shelfBuf.toString('base64')}`;

  for (const g of GAMES_META) {
    const iconPath = path.join(iconsDir, `icon_${g.id}.png`);
    const iconBuf = fs.existsSync(iconPath) ? fs.readFileSync(iconPath) : null;
    const iconDataUrl = iconBuf ? `data:image/png;base64,${iconBuf.toString('base64')}` : null;

    const thumbB64 = await page.evaluate(async ({ g, bgMenuDataUrl, shelfDataUrl, iconDataUrl }) => {
      const loadImg = (src) => new Promise((res, rej) => {
        if (!src) return res(null);
        const im = new Image();
        im.onload = () => res(im);
        im.onerror = () => res(null);
        im.src = src;
      });
      const [bgImg, shelfImg, iconImg] = await Promise.all([
        loadImg(bgMenuDataUrl),
        loadImg(shelfDataUrl),
        loadImg(iconDataUrl)
      ]);
      const W = 480, H = 300;
      const canvas = document.createElement('canvas');
      canvas.width = W;
      canvas.height = H;
      const ctx = canvas.getContext('2d');

      // Rich themed background gradient + subtle wood texture overlay
      const grad = ctx.createLinearGradient(0, 0, W, H);
      grad.addColorStop(0, g.bg[0]);
      grad.addColorStop(1, g.bg[1]);
      ctx.fillStyle = grad;
      ctx.fillRect(0, 0, W, H);

      if (bgImg) {
        ctx.save();
        ctx.globalAlpha = 0.22;
        ctx.drawImage(bgImg, 0, 0, W, H);
        ctx.restore();
      }

      // Radial spotlight behind the 3D board icon
      const rad = ctx.createRadialGradient(W * 0.5, H * 0.46, 15, W * 0.5, H * 0.46, 210);
      rad.addColorStop(0, g.accent + '66');
      rad.addColorStop(0.6, g.accent + '18');
      rad.addColorStop(1, 'transparent');
      ctx.fillStyle = rad;
      ctx.fillRect(0, 0, W, H);

      // Draw wooden shelf near bottom
      if (shelfImg) {
        ctx.save();
        ctx.shadowColor = 'rgba(0,0,0,0.55)';
        ctx.shadowBlur = 16;
        ctx.shadowOffsetY = 8;
        ctx.drawImage(shelfImg, 30, H - 78, W - 60, 52);
        ctx.restore();
      }

      // Draw the 3D game board illustration centered on the shelf
      if (iconImg) {
        const maxW = 290, maxH = 225;
        const scale = Math.min(maxW / iconImg.width, maxH / iconImg.height);
        const dw = iconImg.width * scale;
        const dh = iconImg.height * scale;
        const dx = (W - dw) / 2;
        const dy = (H - 52) - dh + 14;
        ctx.save();
        ctx.shadowColor = 'rgba(0,0,0,0.65)';
        ctx.shadowBlur = 22;
        ctx.shadowOffsetY = 10;
        ctx.drawImage(iconImg, dx, dy, dw, dh);
        ctx.restore();
      }

      // Top-left number badge (#01 .. #52)
      ctx.save();
      ctx.fillStyle = 'rgba(15, 23, 42, 0.82)';
      ctx.strokeStyle = g.accent;
      ctx.lineWidth = 2;
      ctx.beginPath();
      ctx.roundRect(14, 14, 64, 32, 10);
      ctx.fill();
      ctx.stroke();
      ctx.fillStyle = '#f8fafc';
      ctx.font = '900 15px "Segoe UI", sans-serif';
      ctx.textAlign = 'center';
      ctx.textBaseline = 'middle';
      ctx.fillText(`#${g.num}`, 46, 30);
      ctx.restore();

      // Top-right 1P/2P badge
      ctx.save();
      ctx.fillStyle = 'rgba(15, 23, 42, 0.82)';
      ctx.strokeStyle = 'rgba(255,255,255,0.25)';
      ctx.lineWidth = 1.5;
      ctx.beginPath();
      ctx.roundRect(W - 118, 14, 104, 30, 10);
      ctx.fill();
      ctx.stroke();
      ctx.fillStyle = g.accent;
      ctx.font = '800 12px "Segoe UI", sans-serif';
      ctx.textAlign = 'center';
      ctx.textBaseline = 'middle';
      ctx.fillText('1P AI • 2P VS', W - 66, 29);
      ctx.restore();

      // Bottom glossy title strip
      const botGrad = ctx.createLinearGradient(0, H - 56, 0, H);
      botGrad.addColorStop(0, 'rgba(9, 13, 24, 0.0)');
      botGrad.addColorStop(0.35, 'rgba(9, 13, 24, 0.86)');
      botGrad.addColorStop(1, 'rgba(9, 13, 24, 0.96)');
      ctx.fillStyle = botGrad;
      ctx.fillRect(0, H - 56, W, 56);

      ctx.fillStyle = '#ffffff';
      ctx.font = '800 18px "Segoe UI", sans-serif';
      ctx.textAlign = 'center';
      ctx.fillText(g.title, W / 2, H - 15);

      return canvas.toDataURL('image/png').split(',')[1];
    }, { g, bgMenuDataUrl, shelfDataUrl, iconDataUrl });

    const outBuf = Buffer.from(thumbB64, 'base64');
    fs.writeFileSync(path.join(thumbsDir, `thumb_${g.id}.png`), outBuf);
  }
  console.log('Generated all 52 composite 480x300 thumbnails in WEB-GAME-HTML/assets/thumbs/');

  console.log('=== [5/6] Generating 54 High-Res Playing Cards & Board Textures to Replace 7,165B Placeholders ===');
  const cardFiles = await page.evaluate(() => {
    const suits = [
      { name: 'Club', sym: '♣', color: '#1e293b' },
      { name: 'Diamond', sym: '♦', color: '#dc2626' },
      { name: 'Heart', sym: '♥', color: '#dc2626' },
      { name: 'Spade', sym: '♠', color: '#1e293b' }
    ];
    const ranks = [
      { n: 1, label: 'A' }, { n: 2, label: '2' }, { n: 3, label: '3' }, { n: 4, label: '4' },
      { n: 5, label: '5' }, { n: 6, label: '6' }, { n: 7, label: '7' }, { n: 8, label: '8' },
      { n: 9, label: '9' }, { n: 10, label: '10' }, { n: 11, label: 'J' }, { n: 12, label: 'Q' }, { n: 13, label: 'K' }
    ];
    const out = [];
    const W = 180, H = 252;

    for (const s of suits) {
      for (const r of ranks) {
        const c = document.createElement('canvas');
        c.width = W; c.height = H;
        const ctx = c.getContext('2d');
        // Card body
        ctx.fillStyle = '#ffffff';
        ctx.strokeStyle = '#cbd5e1';
        ctx.lineWidth = 4;
        ctx.beginPath();
        ctx.roundRect(2, 2, W - 4, H - 4, 14);
        ctx.fill();
        ctx.stroke();

        // Inner subtle border
        ctx.strokeStyle = s.color + '33';
        ctx.lineWidth = 1.5;
        ctx.beginPath();
        ctx.roundRect(10, 10, W - 20, H - 20, 10);
        ctx.stroke();

        // Top-left & bottom-right indices
        ctx.fillStyle = s.color;
        ctx.font = '900 26px "Segoe UI", sans-serif';
        ctx.textAlign = 'center';
        ctx.fillText(r.label, 28, 36);
        ctx.font = '24px "Segoe UI", sans-serif';
        ctx.fillText(s.sym, 28, 60);

        ctx.save();
        ctx.translate(W - 28, H - 36);
        ctx.rotate(Math.PI);
        ctx.font = '900 26px "Segoe UI", sans-serif';
        ctx.fillText(r.label, 0, 0);
        ctx.font = '24px "Segoe UI", sans-serif';
        ctx.fillText(s.sym, 0, 24);
        ctx.restore();

        // Center artwork
        ctx.font = '84px "Segoe UI", sans-serif';
        ctx.textAlign = 'center';
        ctx.textBaseline = 'middle';
        ctx.fillText(s.sym, W / 2, H / 2);

        if (r.n >= 11 || r.n === 1) {
          ctx.font = '900 28px "Segoe UI", sans-serif';
          ctx.fillStyle = '#ffffff';
          ctx.fillText(r.label, W / 2, H / 2 + 2);
        }

        out.push({ fn: `${r.n}_${s.name}.png`, b64: c.toDataURL('image/png').split(',')[1] });
      }
    }

    // Joker card
    {
      const c = document.createElement('canvas');
      c.width = W; c.height = H;
      const ctx = c.getContext('2d');
      const g = ctx.createLinearGradient(0, 0, W, H);
      g.addColorStop(0, '#fffbeb');
      g.addColorStop(1, '#fef3c7');
      ctx.fillStyle = g;
      ctx.strokeStyle = '#f59e0b';
      ctx.lineWidth = 5;
      ctx.beginPath();
      ctx.roundRect(2, 2, W - 4, H - 4, 14);
      ctx.fill();
      ctx.stroke();

      ctx.fillStyle = '#dc2626';
      ctx.font = '900 22px "Segoe UI", sans-serif';
      ctx.textAlign = 'center';
      ctx.fillText('JOKER', W / 2, 36);
      ctx.fillStyle = '#7c2d12';
      ctx.font = '72px "Segoe UI", sans-serif';
      ctx.fillText('🃏', W / 2, H / 2 + 6);
      ctx.fillStyle = '#b45309';
      ctx.font = '800 18px "Segoe UI", sans-serif';
      ctx.fillText('OLD MAID', W / 2, H - 28);
      out.push({ fn: 'joker.png', b64: c.toDataURL('image/png').split(',')[1] });
    }

    // Backside card
    {
      const c = document.createElement('canvas');
      c.width = W; c.height = H;
      const ctx = c.getContext('2d');
      ctx.fillStyle = '#ffffff';
      ctx.beginPath();
      ctx.roundRect(2, 2, W - 4, H - 4, 14);
      ctx.fill();
      const g = ctx.createLinearGradient(10, 10, W - 10, H - 10);
      g.addColorStop(0, '#1e3a8a');
      g.addColorStop(1, '#991b1b');
      ctx.fillStyle = g;
      ctx.beginPath();
      ctx.roundRect(10, 10, W - 20, H - 20, 10);
      ctx.fill();
      ctx.strokeStyle = '#fbbf24';
      ctx.lineWidth = 2;
      ctx.strokeRect(18, 18, W - 36, H - 36);
      ctx.fillStyle = '#fbbf24';
      ctx.font = '900 22px "Segoe UI", sans-serif';
      ctx.textAlign = 'center';
      ctx.fillText('BOARD', W / 2, H / 2 - 10);
      ctx.fillText('WORLD', W / 2, H / 2 + 18);
      out.push({ fn: 'backside.png', b64: c.toDataURL('image/png').split(',')[1] });
    }

    return out;
  });

  for (const card of cardFiles) {
    fs.writeFileSync(path.join(cardsDir, card.fn), Buffer.from(card.b64, 'base64'));
  }
  console.log(`Generated ${cardFiles.length} playing card PNGs in WEB-GAME-HTML/assets/sprites/cards/`);

  // Replace any 7,165-byte placeholder images in GAMES-TONG-HOP and CONVERT/Games-Collection
  const boardJpgB64 = await page.evaluate(async ({ bgMenuDataUrl }) => {
    const im = new Image();
    await new Promise(r => { im.onload = r; im.src = bgMenuDataUrl; });
    const c = document.createElement('canvas');
    c.width = 640; c.height = 640;
    const ctx = c.getContext('2d');
    ctx.drawImage(im, 0, 0, 640, 640);
    return c.toDataURL('image/jpeg', 0.9).split(',')[1];
  }, { bgMenuDataUrl });
  const validBoardJpg = Buffer.from(boardJpgB64, 'base64');

  await browser.close();

  console.log('=== [6/6] Synchronizing all assets across GAMES-TONG-HOP & CONVERT/apps/web ===');
  let replacedPlaceholders = 0;
  for (const collectionRoot of [GAMES_TONG_HOP, GAMES_COLLECTION]) {
    if (!fs.existsSync(collectionRoot)) continue;
    for (const g of GAMES_META) {
      const gDir = path.join(collectionRoot, `${g.num}_${g.id}`);
      if (!fs.existsSync(gDir)) continue;
      const gAssets = path.join(gDir, 'assets');
      ensureDir(gAssets);

      // Copy thumb.png and icon.png into each standalone game folder
      const thumbSrc = path.join(thumbsDir, `thumb_${g.id}.png`);
      if (fs.existsSync(thumbSrc)) {
        fs.copyFileSync(thumbSrc, path.join(gAssets, 'thumb.png'));
      }
      const iconSrc = path.join(iconsDir, `icon_${g.id}.png`);
      if (fs.existsSync(iconSrc)) {
        fs.copyFileSync(iconSrc, path.join(gAssets, `icon_${g.id}.png`));
      }

      // Copy oldmaid cards if this is 34_oldmaid
      if (g.id === 'oldmaid') {
        const omCardsDir = path.join(gAssets, 'oldmaid', 'texture', 'cards');
        ensureDir(omCardsDir);
        for (const card of cardFiles) {
          fs.writeFileSync(path.join(omCardsDir, card.fn), Buffer.from(card.b64, 'base64'));
          replacedPlaceholders++;
        }
      }

      // Scan all files in gAssets for any remaining 7,161 or 7,165 byte placeholder
      for (const f of walkFiles(gAssets)) {
        const ext = path.extname(f).toLowerCase();
        const st = fs.statSync(f);
        if ((ext === '.jpg' || ext === '.jpeg') && (st.size === 7165 || st.size === 7161)) {
          fs.writeFileSync(f, validBoardJpg);
          replacedPlaceholders++;
        } else if (ext === '.png' && (st.size === 7165 || st.size === 7161) && path.basename(f) !== 'shared0.png') {
          if (fs.existsSync(thumbSrc)) {
            fs.copyFileSync(thumbSrc, f);
            replacedPlaceholders++;
          }
        }
      }
    }
  }

  // Mirror WEB-GAME-HTML/assets to CONVERT/apps/web/assets
  function copyDirRecursive(src, dest) {
    ensureDir(dest);
    for (const entry of fs.readdirSync(src, { withFileTypes: true })) {
      const sPath = path.join(src, entry.name);
      const dPath = path.join(dest, entry.name);
      if (entry.isDirectory()) copyDirRecursive(sPath, dPath);
      else fs.copyFileSync(sPath, dPath);
    }
  }
  copyDirRecursive(webAssetsDir, path.join(CONVERT_WEB_DIR, 'assets'));
  console.log(`Replaced ${replacedPlaceholders} placeholder files and mirrored all assets to CONVERT/apps/web/assets.`);
}

main().catch(err => {
  console.error(err);
  process.exit(1);
});
