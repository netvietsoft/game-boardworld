const fs = require('fs');
const path = require('path');

const ROOT = 'E:/Decompiler/GAME/OFFLINE/com.boardworld';
const WEB_DIR = path.join(ROOT, 'WEB-GAME-HTML');
const APP_WEB_DIR = path.join(ROOT, 'CONVERT/apps/web');
const TONG_HOP_DIR = path.join(ROOT, 'GAMES-TONG-HOP');
const COLLECTION_DIR = path.join(ROOT, 'CONVERT/Games-Collection');

// Load catalog from catalog.json and write data/catalog.js for synchronous script loading
const rawCatalog = fs.readFileSync(path.join(WEB_DIR, 'catalog.json'), 'utf8').replace(/^\uFEFF/, '');
const CATALOG = JSON.parse(rawCatalog);

for (const dir of [WEB_DIR, APP_WEB_DIR]) {
  const dataDir = path.join(dir, 'data');
  fs.mkdirSync(dataDir, { recursive: true });
  fs.writeFileSync(path.join(dataDir, 'catalog.js'), 'window.BOARDWORLD_CATALOG = ' + JSON.stringify(CATALOG, null, 2) + ';\n', 'utf8');
}

// 1. Sync WEB-GAME-HTML -> CONVERT/apps/web
fs.copyFileSync(path.join(WEB_DIR, 'index.html'), path.join(APP_WEB_DIR, 'index.html'));
fs.copyFileSync(path.join(WEB_DIR, 'engine/boardworld-engine.js'), path.join(APP_WEB_DIR, 'engine/boardworld-engine.js'));
console.log('[SYNC] Updated CONVERT/apps/web/index.html, data/catalog.js, and engine/boardworld-engine.js');

const UI_ICONS = [
  'btn_red2.png', 'btn_green1.png', 'btn_blue1.png', 'btn_com.png', 'btn_multi.png',
  'ui_home.png', 'ui_replay.png', 'ui_htp.png', 'ui_quit.png', 'ui_sound_on.png', 'ui_sound_off.png',
  'popup_small.png', 'popup_title.png', 'popup_title2.png', 'popup_gameover.png', 'popup_htp.png',
  'shelf.png', 'new_icon.png', 'boardworld_logo.png', 'checker_white.png', 'checker_black.png', 'hand.png'
];

function buildStandalonePortraitHtml(game) {
  const metaJson = JSON.stringify(game, null, 2);
  return `<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
  <title>${game.num}. ${game.title_vi} (${game.title_en}) — Board World Mobile Portrait</title>
  <link rel="icon" type="image/png" href="assets/icon.png" />
  <style>
    * { box-sizing: border-box; margin: 0; padding: 0; user-select: none; -webkit-user-select: none; }
    html, body {
      width: 100%; height: 100%; overflow: hidden;
      background: #120904 url('assets/backgrounds/bg_brownwood.jpg') center center / cover no-repeat;
      font-family: 'Segoe UI', Roboto, Helvetica, Arial, sans-serif;
      display: flex; align-items: center; justify-content: center;
    }
    body::before {
      content: ''; position: fixed; inset: 0;
      background: rgba(12, 6, 2, 0.78);
      backdrop-filter: blur(14px); -webkit-backdrop-filter: blur(14px);
      z-index: 0;
    }
    #mobileFrame {
      position: relative; z-index: 1;
      height: 100vh; width: calc(100vh * 9 / 16); max-width: 100vw;
      aspect-ratio: 9 / 16;
      background: #1e1008;
      box-shadow: 0 0 60px rgba(0,0,0,0.95), 0 0 0 3px rgba(120,65,24,0.85);
      overflow: hidden;
      display: flex; flex-direction: column;
    }
    @media (max-aspect-ratio: 9/16) {
      #mobileFrame { width: 100vw; height: 100vh; box-shadow: none; }
    }
    .ingame-top-bar {
      position: absolute; top: 1.2%; left: 2.8%; right: 2.8%; height: 7.5%;
      display: flex; align-items: center; justify-content: space-between;
      z-index: 35; pointer-events: none;
    }
    .ingame-top-bar > * { pointer-events: auto; }
    .ingame-btn {
      position: relative; height: 100%; aspect-ratio: 1 / 1; cursor: pointer;
      display: flex; align-items: center; justify-content: center;
      transition: transform 0.12s ease; text-decoration: none;
    }
    .ingame-btn:active { transform: scale(0.90); }
    .ingame-btn .btn-base {
      position: absolute; inset: 0; width: 100%; height: 100%; object-fit: contain;
      filter: drop-shadow(0 4px 6px rgba(0,0,0,0.6));
    }
    .ingame-btn .btn-glyph {
      position: relative; width: 60%; height: 60%; object-fit: contain; z-index: 2;
    }
    .ingame-right-group { display: flex; align-items: center; gap: 8px; height: 100%; }
    .mode-switch-group {
      display: flex; align-items: center; gap: 4px;
      background: rgba(25, 12, 5, 0.85);
      border: 2px solid rgba(251, 191, 36, 0.65);
      border-radius: 999px; padding: 3px 6px;
      box-shadow: 0 4px 10px rgba(0,0,0,0.55);
    }
    .mode-pill-btn {
      border: none; background: transparent; color: #fde68a;
      font-weight: 800; font-size: 11px; padding: 5px 10px;
      border-radius: 999px; cursor: pointer;
    }
    .mode-pill-btn.active {
      background: linear-gradient(180deg, #f59e0b, #b45309); color: #fff;
    }
    #gameCanvas {
      width: 100%; height: 100%; display: block; touch-action: none; cursor: pointer;
    }
    .sr-telemetry { position: absolute; width: 1px; height: 1px; overflow: hidden; opacity: 0; pointer-events: none; }
  </style>
</head>
<body>
  <div id="mobileFrame">
    <div class="ingame-top-bar">
      <a class="ingame-btn" href="../../WEB-GAME-HTML/index.html" title="Về Kệ Game">
        <img class="btn-base" src="assets/icons/btn_red2.png" alt="btn" />
        <img class="btn-glyph" src="assets/icons/ui_home.png" alt="Home" />
      </a>
      <div class="mode-switch-group">
        <button id="btn1P" class="mode-pill-btn active" onclick="setMode('1p')">🤖 1P VS COM</button>
        <button id="btn2P" class="mode-pill-btn" onclick="setMode('2p')">👥 2P MULTI</button>
      </div>
      <div class="ingame-right-group">
        <div class="ingame-btn" onclick="instance.reset()" title="Chơi Lại">
          <img class="btn-base" src="assets/icons/btn_red2.png" alt="btn" />
          <img class="btn-glyph" src="assets/icons/ui_replay.png" alt="Replay" />
        </div>
      </div>
    </div>
    <canvas id="gameCanvas" width="720" height="1280"></canvas>
    <div class="sr-telemetry">
      <span id="statusText"></span>
      <span id="scoreText"></span>
    </div>
  </div>
  <script src="engine/boardworld-engine.js"></script>
  <script>
    const gameMeta = ${metaJson};
    const canvas = document.getElementById('gameCanvas');
    const instance = new BoardWorldEngine.BoardWorldInstance(canvas, gameMeta, {
      mode: '1p',
      iconUrl: 'assets/icon.png',
      onStatus: (txt) => { document.getElementById('statusText').textContent = txt; },
      onScore: (s1, s2) => { document.getElementById('scoreText').textContent = s1 + ' - ' + s2; }
    });
    function setMode(m) {
      document.getElementById('btn1P').classList.toggle('active', m === '1p');
      document.getElementById('btn2P').classList.toggle('active', m === '2p');
      instance.setMode(m);
    }
  </script>
</body>
</html>`;
}

let updatedFolders = 0;
for (const baseDir of [TONG_HOP_DIR, COLLECTION_DIR]) {
  if (!fs.existsSync(baseDir)) continue;
  for (const game of CATALOG) {
    let gameDir = path.join(baseDir, `${game.num}_${game.id}`);
    if (!fs.existsSync(gameDir)) {
      gameDir = path.join(baseDir, game.id);
    }
    if (!fs.existsSync(gameDir)) continue;

    // Update engine/boardworld-engine.js
    const engDir = path.join(gameDir, 'engine');
    fs.mkdirSync(engDir, { recursive: true });
    fs.copyFileSync(path.join(WEB_DIR, 'engine/boardworld-engine.js'), path.join(engDir, 'boardworld-engine.js'));

    // Ensure UI icons exist in assets/icons/
    const iconsDir = path.join(gameDir, 'assets/icons');
    fs.mkdirSync(iconsDir, { recursive: true });
    for (const iconFile of UI_ICONS) {
      const srcIcon = path.join(WEB_DIR, 'assets/icons', iconFile);
      if (fs.existsSync(srcIcon)) {
        fs.copyFileSync(srcIcon, path.join(iconsDir, iconFile));
      }
    }
    const gameIconSrc = path.join(WEB_DIR, 'assets/icons', `icon_${game.id}.png`);
    if (fs.existsSync(gameIconSrc)) {
      fs.copyFileSync(gameIconSrc, path.join(iconsDir, `icon_${game.id}.png`));
      fs.copyFileSync(gameIconSrc, path.join(gameDir, 'assets/icon.png'));
    }

    // Ensure backgrounds/bg_brownwood.jpg exists for CSS backdrop
    const bgDir = path.join(gameDir, 'assets/backgrounds');
    fs.mkdirSync(bgDir, { recursive: true });
    const bgWoodSrc = path.join(WEB_DIR, 'assets/backgrounds/bg_brownwood.jpg');
    if (fs.existsSync(bgWoodSrc)) {
      fs.copyFileSync(bgWoodSrc, path.join(bgDir, 'bg_brownwood.jpg'));
    }

    // Write 9:16 mobile portrait index.html
    fs.writeFileSync(path.join(gameDir, 'index.html'), buildStandalonePortraitHtml(game), 'utf8');
    updatedFolders++;
  }
}

console.log(`[SYNC] Updated ${updatedFolders} standalone game folders to 9:16 Mobile Portrait (720x1280)!`);
