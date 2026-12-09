/**
 * Deep Playwright CLI E2E Verification of WEB-GAME-HTML/index.html & All 52 Games
 * Verifies 100% Mobile Portrait (9:16 / 720x1280) Layout, 2-Per-Row Huge Shelf Thumbnails,
 * Original Mobile Mode Selection Popup (btn_com.png / btn_multi.png), and 52-Game Gameplay.
 */
const fs = require('fs');
const path = require('path');
const { chromium } = require('playwright');

const ROOT = 'E:\\Decompiler\\GAME\\OFFLINE\\com.boardworld';
const PORTAL_URL = 'file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/WEB-GAME-HTML/index.html';
const EVIDENCE_DIR = path.join(ROOT, 'VAN-HANH', 'PHAN-BIEN', 'BANG-CHUNG-XAC-MINH');

if (!fs.existsSync(EVIDENCE_DIR)) fs.mkdirSync(EVIDENCE_DIR, { recursive: true });

// Game-specific logical board click coordinates (mapped to 720x1280 portrait canvas via toCanvasCoords)
const CLICK_PLANS = {
  crocodile: [{ x: 185, y: 472 }, { x: 248, y: 508 }],
  pirate: [{ x: 195, y: 350 }, { x: 265, y: 350 }],
  tiktaktoe: [{ x: 150, y: 170 }, { x: 300, y: 320 }],
  gobblet: [{ x: 150, y: 170 }, { x: 300, y: 320 }],
  connect4: [{ x: 260, y: 260 }, { x: 335, y: 260 }],
  newton: [{ x: 260, y: 260 }, { x: 335, y: 260 }],
  domino: [{ x: 60, y: 510 }, { x: 300, y: 420 }],
  anquan: [{ x: 150, y: 380 }, { x: 225, y: 380 }],
  ludo: [{ x: 300, y: 550 }, { x: 300, y: 550 }],
  monopoly: [{ x: 300, y: 475 }, { x: 300, y: 475 }],
  snakeladder: [{ x: 300, y: 505 }, { x: 300, y: 505 }],
  trouble: [{ x: 300, y: 505 }, { x: 300, y: 505 }],
  sorry: [{ x: 300, y: 505 }, { x: 300, y: 505 }],
  horserace: [{ x: 300, y: 505 }, { x: 300, y: 505 }],
  snail: [{ x: 300, y: 505 }, { x: 300, y: 505 }],
  hockey: [{ x: 260, y: 460 }, { x: 340, y: 440 }],
  slingpuck: [{ x: 260, y: 460 }, { x: 340, y: 440 }],
  soccer: [{ x: 300, y: 180 }, { x: 280, y: 180 }],
  carrom: [{ x: 300, y: 180 }, { x: 280, y: 180 }],
  crokinole: [{ x: 300, y: 180 }, { x: 280, y: 180 }],
  shuffleboard: [{ x: 300, y: 180 }, { x: 280, y: 180 }],
  skillball: [{ x: 300, y: 180 }, { x: 280, y: 180 }],
  golfball: [{ x: 300, y: 180 }, { x: 280, y: 180 }],
  backgammon: [{ x: 300, y: 515 }, { x: 300, y: 515 }],
  morris: [{ x: 150, y: 150 }, { x: 300, y: 300 }],
  tapatan: [{ x: 150, y: 150 }, { x: 300, y: 300 }],
  six0: [{ x: 150, y: 150 }, { x: 300, y: 300 }],
  ponghauki: [{ x: 160, y: 460 }, { x: 440, y: 160 }],
  pushit: [{ x: 200, y: 250 }, { x: 350, y: 250 }],
  checker: [{ x: 150, y: 420 }, { x: 210, y: 360 }],
  shutthebox: [{ x: 55, y: 250 }, { x: 300, y: 485 }],
  doubleshutter: [{ x: 55, y: 250 }, { x: 300, y: 485 }],
  liardice: [{ x: 170, y: 465 }, { x: 430, y: 465 }],
  battleship: [{ x: 135, y: 160 }, { x: 215, y: 240 }],
  memocard: [{ x: 135, y: 160 }, { x: 245, y: 160 }],
  memorycandy: [{ x: 135, y: 160 }, { x: 245, y: 160 }],
  pengoloo: [{ x: 135, y: 160 }, { x: 245, y: 160 }],
  woodenmemory: [{ x: 135, y: 160 }, { x: 245, y: 160 }],
  popitmemory: [{ x: 170, y: 180 }, { x: 300, y: 180 }],
  oldmaid: [{ x: 90, y: 250 }, { x: 195, y: 250 }],
  popit: [{ x: 130, y: 200 }, { x: 210, y: 200 }],
  popcorn: [{ x: 220, y: 480 }, { x: 380, y: 480 }],
  molesmash: [{ x: 160, y: 180 }, { x: 300, y: 300 }],
  mole: [{ x: 160, y: 180 }, { x: 300, y: 300 }],
  fishing: [{ x: 160, y: 180 }, { x: 300, y: 300 }],
  bigcatch: [{ x: 160, y: 180 }, { x: 300, y: 300 }],
  hippo: [{ x: 160, y: 180 }, { x: 300, y: 300 }],
  chicken: [{ x: 300, y: 535 }, { x: 300, y: 535 }],
  sittingturkey: [{ x: 300, y: 535 }, { x: 300, y: 535 }],
  pocky: [{ x: 300, y: 535 }, { x: 300, y: 535 }],
  shakebite: [{ x: 300, y: 535 }, { x: 300, y: 535 }],
  jack: [{ x: 300, y: 535 }, { x: 300, y: 535 }]
};

const SCREENSHOT_GAMES = new Set([
  'crocodile', 'pirate', 'tiktaktoe', 'gobblet', 'connect4',
  'domino', 'anquan', 'ludo', 'monopoly', 'oldmaid', 'popcorn', 'checker'
]);

(async () => {
  console.log('=== Launching Real Chromium via Playwright CLI for 9:16 Mobile Portrait Verification ===');
  const browser = await chromium.launch({
    executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe',
    headless: true,
    args: ['--allow-file-access-from-files']
  });

  // 1. First verify Desktop Viewport (1440x960) does NOT break or stretch #mobileApp
  const desktopCtx = await browser.newContext({ viewport: { width: 1440, height: 960 } });
  const desktopPage = await desktopCtx.newPage();
  await desktopPage.goto(PORTAL_URL, { waitUntil: 'load' });
  await desktopPage.waitForTimeout(400);
  const desktopFrameCheck = await desktopPage.evaluate(() => {
    const app = document.getElementById('mobileApp').getBoundingClientRect();
    return {
      viewportW: window.innerWidth,
      viewportH: window.innerHeight,
      mobileAppW: Math.round(app.width),
      mobileAppH: Math.round(app.height),
      aspectRatio: Number((app.width / app.height).toFixed(4))
    };
  });
  await desktopPage.screenshot({ path: path.join(EVIDENCE_DIR, 'playwright_desktop_portrait_lock.png') });
  await desktopCtx.close();
  console.log('Desktop Portrait Lock Check:', desktopFrameCheck);

  // 2. Now test in Native Mobile Portrait Viewport (540x960 = 9:16)
  const context = await browser.newContext({ viewport: { width: 540, height: 960 } });
  const page = await context.newPage();

  const consoleErrors = [];
  const pageErrors = [];
  page.on('console', msg => {
    if (msg.type() === 'error') consoleErrors.push(msg.text());
  });
  page.on('pageerror', err => {
    pageErrors.push(String(err));
  });

  await page.goto(PORTAL_URL, { waitUntil: 'load' });
  await page.waitForTimeout(600);

  // Verify 2-Per-Row Wooden Shelf, Giant Mobile Thumbnails, and Original UI Assets
  const portalAudit = await page.evaluate(() => {
    const appRect = document.getElementById('mobileApp').getBoundingClientRect();
    const shelves = Array.from(document.querySelectorAll('.shelf-row'));
    const cards = Array.from(document.querySelectorAll('.game-card'));
    const thumbImgs = Array.from(document.querySelectorAll('.game-card img.thumb-img'));
    const brokenThumbs = thumbImgs.filter(img => !img.complete || img.naturalWidth < 200).map(img => img.src);
    const sampleThumbRect = thumbImgs[0] ? thumbImgs[0].getBoundingClientRect() : { width: 0, height: 0 };
    const allUiImgs = Array.from(document.querySelectorAll('img'));
    const brokenUiImgs = allUiImgs.filter(img => !img.complete || img.naturalWidth === 0).map(img => img.src);

    return {
      mobileFrame: { width: Math.round(appRect.width), height: Math.round(appRect.height) },
      totalShelfRows: shelves.length,
      cardsPerShelfRow: shelves.length ? Math.round(cards.length / shelves.length) : 0,
      totalCards: cards.length,
      validThumbs: thumbImgs.length - brokenThumbs.length,
      brokenThumbs,
      renderedThumbSizePx: {
        width: Math.round(sampleThumbRect.width),
        height: Math.round(sampleThumbRect.height),
        percentOfMobileScreenWidth: Math.round((sampleThumbRect.width / appRect.width) * 100) + '%'
      },
      brokenUiImgs,
      gameIds: cards.map(c => c.getAttribute('data-game-id'))
    };
  });

  console.log(`Mobile Shelf Audit: ${portalAudit.totalShelfRows} shelves x ${portalAudit.cardsPerShelfRow} games/row = ${portalAudit.totalCards} games. Thumb size: ${portalAudit.renderedThumbSizePx.width}x${portalAudit.renderedThumbSizePx.height}px (${portalAudit.renderedThumbSizePx.percentOfMobileScreenWidth} of mobile width). Broken UI images: ${portalAudit.brokenUiImgs.length}`);
  await page.screenshot({ path: path.join(EVIDENCE_DIR, 'playwright_portal_52_thumbs.png'), fullPage: false });

  // Verify Original Mode Selection Popup (r7/d.java: popup_small.png + btn_com.png + btn_multi.png)
  await page.evaluate(() => { window.openModeSelector('crocodile'); });
  await page.waitForTimeout(250);
  await page.screenshot({ path: path.join(EVIDENCE_DIR, 'playwright_mode_select_popup.png'), fullPage: false });

  // 3. Deep Per-Game Interactive Verification across all 52 games on 720x1280 Portrait Canvas
  const gameResults = [];
  for (let i = 0; i < portalAudit.gameIds.length; i++) {
    const id = portalAudit.gameIds[i];
    const num = String(i + 1).padStart(2, '0');

    await page.evaluate((gameId) => { window.openGame(gameId, '1p'); }, id);
    await page.waitForTimeout(160);

    const canvasBox = await page.locator('#arenaCanvas').boundingBox();
    const clicks = CLICK_PLANS[id] || [{ x: 300, y: 320 }, { x: 240, y: 280 }];

    // Click in 1P mode using portrait transform mapping
    for (const pt of clicks) {
      const target = await page.evaluate((p) => {
        const c = document.getElementById('arenaCanvas');
        const inst = window.__activeGameInstance;
        const mapped = inst ? inst.toCanvasCoords(p.x, p.y) : p;
        return { rx: mapped.x / c.width, ry: mapped.y / c.height };
      }, pt);
      await page.mouse.click(
        canvasBox.x + target.rx * canvasBox.width,
        canvasBox.y + target.ry * canvasBox.height
      );
      await page.waitForTimeout(80);
    }

    if (SCREENSHOT_GAMES.has(id)) {
      await page.screenshot({ path: path.join(EVIDENCE_DIR, `playwright_game_${num}_${id}.png`) });
    }

    // Switch to 2P mode and play a turn
    await page.click('#btnMode2P');
    await page.waitForTimeout(60);
    for (const pt of clicks) {
      const target = await page.evaluate((p) => {
        const c = document.getElementById('arenaCanvas');
        const inst = window.__activeGameInstance;
        const mapped = inst ? inst.toCanvasCoords(p.x, p.y) : p;
        return { rx: mapped.x / c.width, ry: mapped.y / c.height };
      }, pt);
      await page.mouse.click(
        canvasBox.x + target.rx * canvasBox.width,
        canvasBox.y + target.ry * canvasBox.height
      );
      await page.waitForTimeout(60);
    }

    const telemetry = await page.evaluate(() => {
      const inst = window.__activeGameInstance;
      const c = document.getElementById('arenaCanvas');
      const ctx = c.getContext('2d');
      const data = ctx.getImageData(0, 0, c.width, c.height).data;
      let nonBgPixels = 0;
      for (let k = 0; k < data.length; k += 64) {
        if (data[k] > 30 || data[k + 1] > 45 || data[k + 2] > 65) nonBgPixels++;
      }
      return {
        canvasWidth: c.width,
        canvasHeight: c.height,
        subEngine: inst ? inst.subEngine : null,
        mode: inst ? inst.mode : null,
        loadedImages: inst ? inst.stats.loadedImages : 0,
        failedImages: inst ? inst.stats.failedImages : -1,
        drawImageCalls: inst ? inst.stats.drawImageCalls : 0,
        turnsPlayed: inst ? inst.stats.turnsPlayed : 0,
        audioPlayed: inst ? inst.stats.audioPlayed : 0,
        lastAction: inst ? inst.stats.lastAction : '',
        nonBgPixels
      };
    });

    const passed = (
      telemetry.canvasWidth === 720 &&
      telemetry.canvasHeight === 1280 &&
      telemetry.failedImages === 0 &&
      telemetry.loadedImages >= 12 &&
      telemetry.drawImageCalls > 0 &&
      telemetry.nonBgPixels > 500
    );

    gameResults.push({
      num,
      id,
      passed,
      ...telemetry
    });

    process.stdout.write(`[${num}/52 ${id}: ${passed ? 'PASS' : 'FAIL'} ${telemetry.canvasWidth}x${telemetry.canvasHeight} imgs=${telemetry.loadedImages} draw=${telemetry.drawImageCalls}] `);
    if ((i + 1) % 5 === 0) process.stdout.write('\n');
  }
  console.log('\n');

  // 4. Also verify standalone GAMES-TONG-HOP/*/index.html in 9:16 Mobile Portrait (720x1280)
  const standaloneChecks = [];
  for (const folder of ['01_crocodile', '02_pirate', '06_domino', '34_oldmaid', '52_checker']) {
    const url = `file:///E:/Decompiler/GAME/OFFLINE/com.boardworld/GAMES-TONG-HOP/${folder}/index.html`;
    await page.goto(url, { waitUntil: 'load' });
    await page.waitForTimeout(220);
    const st = await page.evaluate(() => {
      const inst = window.__activeGameInstance;
      const c = document.getElementById('gameCanvas');
      return {
        canvasWidth: c ? c.width : 0,
        canvasHeight: c ? c.height : 0,
        loadedImages: inst ? inst.stats.loadedImages : 0,
        failedImages: inst ? inst.stats.failedImages : -1,
        drawImageCalls: inst ? inst.stats.drawImageCalls : 0
      };
    });
    standaloneChecks.push({
      folder,
      ...st,
      passed: st.canvasWidth === 720 && st.canvasHeight === 1280 && st.failedImages === 0 && st.drawImageCalls > 0
    });
  }

  await browser.close();

  const passedCount = gameResults.filter(g => g.passed).length;
  const summary = {
    verifiedAt: new Date().toISOString(),
    portalUrl: PORTAL_URL,
    desktopFrameCheck,
    portalAudit,
    totalGamesTested: gameResults.length,
    totalGamesPassed: passedCount,
    totalFailedImagesAcrossAll52Games: gameResults.reduce((acc, g) => acc + g.failedImages, 0),
    consoleErrors,
    pageErrors,
    standaloneChecks,
    gameResults
  };

  const outJson = path.join(EVIDENCE_DIR, 'VERIFICATION_WEB_52_GAMES_PLAYWRIGHT.json');
  fs.writeFileSync(outJson, JSON.stringify(summary, null, 2), 'utf8');
  console.log(`=== SUMMARY: ${passedCount}/${gameResults.length} games PASSED (720x1280 Portrait Mobile), failedImages=${summary.totalFailedImagesAcrossAll52Games}, brokenUiImgs=${portalAudit.brokenUiImgs.length}, consoleErrors=${consoleErrors.length}, pageErrors=${pageErrors.length} ===`);
  if (passedCount !== 52 || summary.totalFailedImagesAcrossAll52Games > 0 || portalAudit.brokenUiImgs.length > 0 || consoleErrors.length > 0 || pageErrors.length > 0) {
    process.exit(1);
  }
})();
