const fs = require('fs');
const { chromium } = require('playwright');

(async () => {
  const raw = fs.readFileSync('E:\\Decompiler\\GAME\\OFFLINE\\com.boardworld\\CONVERT\\apps\\android\\src\\main\\assets\\first\\spine\\logo\\Logo.png');
  const clean = (raw[0] === 0x66 && raw[1] === 0x69 && raw[2] === 0x72 && raw[3] === 0x65) ? raw.slice(4) : raw;
  fs.writeFileSync('E:\\Decompiler\\GAME\\OFFLINE\\com.boardworld\\WEB-GAME-HTML\\assets\\icons\\logo_atlas.png', clean);

  const browser = await chromium.launch({
    executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe',
    headless: true
  });
  const page = await browser.newPage();
  const dUrl = 'data:image/png;base64,' + clean.toString('base64');
  const b64 = await page.evaluate(async (src) => {
    const img = new Image();
    await new Promise(r => { img.onload = r; img.src = src; });
    const c = document.createElement('canvas');
    c.width = 860; c.height = 460;
    const ctx = c.getContext('2d');
    const drawRot90 = (sx, sy, sw, sh, dx, dy, dw, dh) => {
      ctx.save();
      ctx.translate(dx + dw / 2, dy + dh / 2);
      ctx.rotate(Math.PI / 2);
      ctx.drawImage(img, sx, sy, sh, sw, -dh / 2, -dw / 2, dh, dw);
      ctx.restore();
    };
    // halo: bounds 809,27,616,484
    ctx.drawImage(img, 809, 27, 616, 484, 120, 0, 620, 450);
    // board: bounds 0,86,809,425
    ctx.drawImage(img, 0, 86, 809, 425, 25, 25, 810, 425);
    // chessman 1 & 2
    drawRot90(426, 0, 86, 140, 80, 10, 76, 125);
    drawRot90(566, 5, 81, 117, 710, 20, 72, 105);
    // B-O-A-R-D
    ctx.drawImage(img, 1425, 149, 191, 190, 95, 72, 145, 145);
    ctx.drawImage(img, 1616, 170, 178, 169, 232, 82, 135, 130);
    drawRot90(1794, 18, 155, 166, 358, 78, 125, 135);
    drawRot90(1616, 12, 158, 176, 474, 76, 125, 140);
    drawRot90(1794, 173, 166, 174, 592, 74, 132, 140);
    // WORLD: bounds 1425,339,552,172
    ctx.drawImage(img, 1425, 339, 552, 172, 165, 215, 530, 165);
    // dice: bounds 1425,16,133,151 (rotate:90)
    drawRot90(1425, 16, 133, 151, 680, 195, 110, 125);
    return c.toDataURL('image/png').split(',')[1];
  }, dUrl);
  const outBuf = Buffer.from(b64, 'base64');
  fs.writeFileSync('E:\\Decompiler\\GAME\\OFFLINE\\com.boardworld\\WEB-GAME-HTML\\assets\\icons\\boardworld_logo.png', outBuf);
  fs.writeFileSync('E:\\Decompiler\\GAME\\OFFLINE\\com.boardworld\\CONVERT\\apps\\web\\assets\\icons\\boardworld_logo.png', outBuf);
  await browser.close();
  console.log('Rendered boardworld_logo.png successfully!');
})();
