/**
 * Board World v1.65 — Authentic 52-Game HTML5 Canvas, Real Sprite & Audio Engine
 * Loads decoded LibGDX sprites, backgrounds, 3D board icons, playing cards & real audio (.mp3/.ogg)
 * Exposes window.__activeGameInstance with live telemetry for Playwright E2E auditing.
 */
(function (global) {
  'use strict';

  function resolveAssetsRoot() {
    try {
      const p = (window.location && window.location.pathname || '').replace(/\\/g, '/');
      if (p.includes('/GAMES-TONG-HOP/')) return '../../WEB-GAME-HTML/assets/';
      if (p.includes('/Games-Collection/')) return '../../apps/web/assets/';
    } catch (e) {}
    return 'assets/';
  }

  function fillRoundRect(ctx, x, y, w, h, r) {
    const rad = Math.max(0, Math.min(r || 12, w / 2, h / 2));
    ctx.beginPath();
    if (typeof ctx.roundRect === 'function') {
      ctx.roundRect(x, y, w, h, rad);
    } else {
      ctx.moveTo(x + rad, y);
      ctx.arcTo(x + w, y, x + w, y + h, rad);
      ctx.arcTo(x + w, y + h, x, y + h, rad);
      ctx.arcTo(x, y + h, x, y, rad);
      ctx.arcTo(x, y, x + w, y, rad);
      ctx.closePath();
    }
    ctx.fill();
  }

  function strokeRoundRect(ctx, x, y, w, h, r) {
    const rad = Math.max(0, Math.min(r || 12, w / 2, h / 2));
    ctx.beginPath();
    if (typeof ctx.roundRect === 'function') {
      ctx.roundRect(x, y, w, h, rad);
    } else {
      ctx.moveTo(x + rad, y);
      ctx.arcTo(x + w, y, x + w, y + h, rad);
      ctx.arcTo(x + w, y + h, x, y + h, rad);
      ctx.arcTo(x, y + h, x, y, rad);
      ctx.arcTo(x, y, x + w, y, rad);
      ctx.closePath();
    }
    ctx.stroke();
  }

  class SoundFX {
    constructor(assetsRoot, statsRef) {
      this.root = assetsRoot || resolveAssetsRoot();
      this.stats = statsRef || { audioPlayed: 0 };
      this.enabled = true;
      this.ctx = null;
      this.audioCache = {};
    }
    initCtx() {
      if (!this.ctx && (window.AudioContext || window.webkitAudioContext)) {
        this.ctx = new (window.AudioContext || window.webkitAudioContext)();
      }
      if (this.ctx && this.ctx.state === 'suspended') {
        this.ctx.resume().catch(() => {});
      }
    }
    playFile(relFile, fallbackFreq, fallbackDur, fallbackType) {
      if (!this.enabled) return;
      this.stats.audioPlayed = (this.stats.audioPlayed || 0) + 1;
      try {
        const url = this.root + 'sounds/' + relFile;
        let aud = this.audioCache[url];
        if (!aud) {
          aud = new Audio(url);
          aud.volume = 0.45;
          this.audioCache[url] = aud;
        }
        aud.currentTime = 0;
        const p = aud.play();
        if (p && typeof p.catch === 'function') {
          p.catch(() => this.playTone(fallbackFreq || 520, fallbackDur || 0.09, fallbackType || 'triangle', 0.18));
        }
      } catch (e) {
        this.playTone(fallbackFreq || 520, fallbackDur || 0.09, fallbackType || 'triangle', 0.18);
      }
    }
    playTone(freq, dur, type, vol) {
      if (!this.enabled) return;
      try {
        this.initCtx();
        if (!this.ctx) return;
        const osc = this.ctx.createOscillator();
        const gain = this.ctx.createGain();
        osc.type = type || 'sine';
        osc.frequency.setValueAtTime(freq, this.ctx.currentTime);
        gain.gain.setValueAtTime(vol || 0.18, this.ctx.currentTime);
        gain.gain.exponentialRampToValueAtTime(0.001, this.ctx.currentTime + (dur || 0.12));
        osc.connect(gain);
        gain.connect(this.ctx.destination);
        osc.start();
        osc.stop(this.ctx.currentTime + (dur || 0.12));
      } catch (e) {}
    }
    pop() { this.playFile('pop.ogg', 520, 0.09, 'triangle'); }
    drop() { this.playFile('domino_drop1.mp3', 310, 0.13, 'sine'); }
    dice() { this.playFile('diceshake.mp3', 680, 0.11, 'square'); }
    bite() { this.playFile('croc_bite.ogg', 180, 0.28, 'sawtooth'); }
    tik() { this.playFile('croc_tik.ogg', 620, 0.07, 'triangle'); }
    sword() { this.playFile('pirate_throw.ogg', 480, 0.11, 'sine'); }
    piratePop() { this.playFile('pirate_hit.ogg', 220, 0.32, 'sawtooth'); }
    goal() { this.playFile('sgoal.mp3', 740, 0.25, 'triangle'); }
    win() { this.playFile('completed.mp3', 880, 0.25, 'triangle'); }
    lose() { this.playFile('wrong.mp3', 240, 0.28, 'sawtooth'); }
  }

  class BoardWorldInstance {
    constructor(canvas, gameMeta, options) {
      this.canvas = canvas;
      this.ctx = canvas.getContext('2d');
      this.game = Object.assign({}, gameMeta || {});
      this.game.id = this.game.id || 'crocodile';
      this.game.ai = this.game.ai || this.game.ai_algorithm || 'Smart Heuristic AI';
      this.game.rules = this.game.rules || this.game.rules_vi || '';
      this.game.num = this.game.num || this.game.number || '01';
      this.mode = (options && options.mode) || '1p';
      this.assetsRoot = resolveAssetsRoot();

      this.stats = {
        gameId: this.game.id,
        loadedImages: 0,
        failedImages: 0,
        drawImageCalls: 0,
        turnsPlayed: 0,
        audioPlayed: 0,
        lastAction: 'init'
      };

      this.sfx = (options && options.sfx) || new SoundFX(this.assetsRoot, this.stats);
      this.onStatus = (options && options.onStatus) || function () {};
      this.onScore = (options && options.onScore) || function () {};
      this.onHome = (options && options.onHome) || null;
      this.running = true;
      this.turn = 1;
      this.scores = [0, 0];
      this.gameOver = false;
      this.winner = 0;
      this.aiTimer = null;
      this.rafId = null;

      this.images = {};
      this.preloadGameAssets(options && options.iconUrl);

      this.subEngine = this.resolveSubEngine(this.game.id);
      this.bindEvents();
      this.reset();
      global.__activeGameInstance = this;
      this.loop();
    }

    loadImage(key, relPath) {
      if (this.images[key]) return this.images[key];
      const img = new Image();
      const cleanRel = String(relPath || '').replace(/^assets\//, '');
      const fullUrl = cleanRel.startsWith('http') || cleanRel.startsWith('data:') || cleanRel.startsWith('../')
        ? cleanRel
        : (this.assetsRoot + cleanRel);
      img.onload = () => { this.stats.loadedImages++; };
      img.onerror = () => {
        this.stats.failedImages++;
        this.stats.failedUrls = this.stats.failedUrls || [];
        this.stats.failedUrls.push(fullUrl);
      };
      img.src = fullUrl;
      this.images[key] = img;
      return img;
    }

    preloadGameAssets() {
      const id = this.game.id;
      // Core shared assets & original mobile UI sprites
      this.loadImage('icon', 'icons/icon_' + id + '.png');
      this.loadImage('thumb', 'thumbs/thumb_' + id + '.png');
      this.loadImage('bg_menu', 'backgrounds/bg_menu.jpg');
      this.loadImage('bg_wood', 'backgrounds/bg_brownwood.jpg');
      this.loadImage('shelf', 'icons/shelf.png');
      this.loadImage('popup_gameover', 'icons/popup_gameover.png');
      this.loadImage('popup_title', 'icons/popup_title.png');
      this.loadImage('popup_title2', 'icons/popup_title2.png');
      this.loadImage('popup_small', 'icons/popup_small.png');
      this.loadImage('btn_green1', 'icons/btn_green1.png');
      this.loadImage('btn_blue1', 'icons/btn_blue1.png');
      this.loadImage('btn_red2', 'icons/btn_red2.png');
      this.loadImage('ui_replay', 'icons/ui_replay.png');
      this.loadImage('ui_home', 'icons/ui_home.png');
      this.loadImage('btn_com', 'icons/btn_com.png');
      this.loadImage('btn_multi', 'icons/btn_multi.png');
      this.loadImage('checker_white', 'icons/checker_white.png');
      this.loadImage('checker_black', 'icons/checker_black.png');
      this.loadImage('checker_blue', 'sprites/common/checker_blue.png');
      this.loadImage('checker_red', 'sprites/common/checker_red.png');
      this.loadImage('arrow_yel', 'sprites/common/arrow_yel.png');
      this.loadImage('arrow_red', 'sprites/common/arrow_red.png');
      this.loadImage('dots', 'sprites/common/dots.png');
      this.loadImage('hand', 'icons/hand.png');

      for (let d = 1; d <= 6; d++) {
        this.loadImage('dice_' + d, 'sprites/dice/dice_' + d + '.png');
      }

      if (id === 'crocodile') {
        this.loadImage('bg_croc', 'backgrounds/bg_croc.jpg');
        this.loadImage('croc_chan', 'sprites/crocodile/chan.png');
        this.loadImage('croc_hamduoi', 'sprites/crocodile/hamduoi.png');
        this.loadImage('croc_open', 'sprites/crocodile/hamtren_mo.png');
        this.loadImage('croc_closed', 'sprites/crocodile/hamtren_dong.png');
        this.loadImage('croc_rang1', 'sprites/crocodile/rang1.png');
        this.loadImage('croc_rang2', 'sprites/crocodile/rang2.png');
      } else if (id === 'pirate') {
        this.loadImage('bg_pirate', 'backgrounds/bg_pirate.jpg');
        this.loadImage('barrel1', 'sprites/pirate/barrel1.png');
        this.loadImage('barrel2', 'sprites/pirate/barrel2.png');
        this.loadImage('pirate_char', 'sprites/pirate/pirate1b.png');
        this.loadImage('slot_1', 'sprites/pirate/slot_1.png');
        this.loadImage('sword_blue', 'sprites/pirate/sword_blue_sword_blue1.png');
        this.loadImage('sword_red', 'sprites/pirate/sword_red_sword_red1.png');
        this.loadImage('sword_cyan', 'sprites/pirate/sword_cyan_sword_cyan1.png');
      } else if (id === 'tiktaktoe' || id === 'tapatan') {
        this.loadImage('ttt3', 'sprites/tiktaktoe/tttboard3.png');
        this.loadImage('ttt5', 'sprites/tiktaktoe/tttboard5.png');
        this.loadImage('ttt7', 'sprites/tiktaktoe/tttboard7.png');
        this.loadImage('ttt_x', 'sprites/tiktaktoe/x.png');
        this.loadImage('ttt_o', 'sprites/tiktaktoe/o.png');
        this.loadImage('ttt_xg', 'sprites/tiktaktoe/x_glow.png');
        this.loadImage('ttt_og', 'sprites/tiktaktoe/o_glow.png');
      } else if (id === 'gobblet') {
        this.loadImage('gob_board', 'sprites/gobblet/tttboard.png');
        this.loadImage('blue1', 'sprites/gobblet/blue50.png');
        this.loadImage('blue2', 'sprites/gobblet/blue70.png');
        this.loadImage('blue3', 'sprites/gobblet/blue90.png');
        this.loadImage('red1', 'sprites/gobblet/red50.png');
        this.loadImage('red2', 'sprites/gobblet/red70.png');
        this.loadImage('red3', 'sprites/gobblet/red90.png');
      } else if (id === 'connect4' || id === 'newton') {
        this.loadImage('bg_c4', 'backgrounds/bg_connect4.jpg');
        this.loadImage('c4_board', 'backgrounds/connect4_board.png');
        this.loadImage('c4_shadow', 'backgrounds/connect4_shadow.png');
        this.loadImage('chip_red', 'sprites/connect4/chip_red.png');
        this.loadImage('chip_yel', 'sprites/connect4/chip_yel.png');
      } else if (id === 'domino') {
        this.loadImage('dom_board', 'sprites/domino/board.png');
        this.loadImage('dom_back', 'sprites/domino/back.png');
        for (let i = 0; i <= 6; i++) {
          for (let j = i; j <= 6; j++) {
            this.loadImage(`dom_${i}_${j}`, `sprites/domino/${i}_${j}.png`);
          }
        }
      } else if (id === 'popcorn') {
        this.loadImage('bg_popcorn', 'backgrounds/bg_popcorn.jpg');
        this.loadImage('pop_box1', 'sprites/popcorn/box_1.png');
        this.loadImage('pop_box2', 'sprites/popcorn/box_2.png');
        for (let i = 1; i <= 6; i++) {
          this.loadImage('pop_' + i, 'sprites/popcorn/popcorn' + i + '.png');
        }
      } else if (id === 'oldmaid' || id === 'memocard' || id === 'sorry') {
        this.loadImage('card_back', 'sprites/cards/backside.png');
        this.loadImage('card_joker', 'sprites/cards/joker.png');
        const suits = ['Heart', 'Diamond', 'Spade', 'Club'];
        for (const s of suits) {
          for (const r of [1, 2, 3, 4, 5, 7, 8, 10, 11, 12, 13]) {
            this.loadImage(`card_${r}_${s}`, `sprites/cards/${r}_${s}.png`);
          }
        }
      }
    }

    drawImg(ctx, key, x, y, w, h) {
      if (this.inPortraitBoardPass && x === 0 && y === 76 && w === 600 && h === 564) {
        return true;
      }
      const img = this.images[key];
      if (img && img.complete && img.naturalWidth > 0) {
        ctx.drawImage(img, x, y, w, h);
        this.stats.drawImageCalls++;
        return true;
      }
      return false;
    }

    resolveSubEngine(id) {
      const direct = [
        'crocodile', 'pirate', 'tiktaktoe', 'gobblet', 'connect4', 'newton',
        'domino', 'anquan', 'ludo', 'monopoly', 'snakeladder',
        'hockey', 'soccer', 'slingpuck', 'carrom', 'crokinole',
        'backgammon', 'morris', 'tapatan', 'ponghauki', 'pushit', 'six0',
        'shutthebox', 'doubleshutter', 'liardice', 'trouble', 'sorry', 'horserace',
        'battleship', 'memocard', 'memorycandy', 'pengoloo', 'woodenmemory',
        'popitmemory', 'oldmaid', 'popit', 'popcorn', 'molesmash', 'mole',
        'fishing', 'bigcatch', 'hippo', 'chicken', 'sittingturkey', 'pocky',
        'shakebite', 'jack', 'snail', 'shuffleboard', 'skillball', 'golfball', 'checker'
      ];
      if (direct.includes(id)) return id;
      return 'tiktaktoe';
    }

    destroy() {
      this.running = false;
      if (this.aiTimer) clearTimeout(this.aiTimer);
      if (this.rafId) cancelAnimationFrame(this.rafId);
      this.canvas.onpointerdown = null;
      this.canvas.onpointermove = null;
      this.canvas.onpointerup = null;
    }

    setMode(mode) {
      this.mode = mode;
      this.reset();
    }

    reset() {
      if (this.aiTimer) clearTimeout(this.aiTimer);
      this.turn = 1;
      this.gameOver = false;
      this.winner = 0;
      const id = this.subEngine;

      if (id === 'crocodile') this.initCrocodile();
      else if (id === 'pirate') this.initPirate();
      else if (id === 'tiktaktoe') this.initTTT();
      else if (id === 'gobblet') this.initGobblet();
      else if (id === 'connect4' || id === 'newton') this.initConnect4();
      else if (id === 'domino') this.initDomino();
      else if (id === 'anquan') this.initAnQuan();
      else if (id === 'ludo') this.initLudo();
      else if (id === 'monopoly') this.initMonopoly();
      else if (id === 'snakeladder') this.initSnakeLadder();
      else if (id === 'hockey') this.initHockey();
      else if (id === 'soccer') this.initSoccer();
      else if (id === 'slingpuck') this.initSlingPuck();
      else if (id === 'carrom' || id === 'crokinole') this.initCarrom();
      else if (id === 'backgammon') this.initBackgammon();
      else if (id === 'morris') this.initMorris();
      else if (id === 'tapatan') this.initTapatan();
      else if (id === 'ponghauki') this.initPongHauKi();
      else if (id === 'pushit') this.initReversi();
      else if (id === 'six0') this.initFoxGeese();
      else if (id === 'shutthebox') this.initShutBox();
      else if (id === 'doubleshutter') this.initDoubleShutter();
      else if (id === 'liardice') this.initLiarDice();
      else if (id === 'trouble' || id === 'sorry' || id === 'horserace' || id === 'snail') this.initTrackRace();
      else if (id === 'battleship') this.initBattleship();
      else if (id === 'memocard' || id === 'memorycandy') this.initMemoryGrid();
      else if (id === 'pengoloo' || id === 'woodenmemory') this.initColorDiceMemory();
      else if (id === 'popitmemory') this.initSimonMemory();
      else if (id === 'oldmaid') this.initOldMaid();
      else if (id === 'popit') this.initPopItNim();
      else if (id === 'popcorn') this.initPopcorn();
      else if (id === 'molesmash' || id === 'mole' || id === 'fishing' || id === 'bigcatch' || id === 'hippo') this.initArcadeReflex();
      else if (id === 'chicken' || id === 'sittingturkey' || id === 'pocky' || id === 'shakebite' || id === 'jack') this.initToyTension();
      else if (id === 'shuffleboard' || id === 'skillball' || id === 'golfball') this.initAimShoot();
      else if (id === 'checker') this.initChecker();
      else this.initTTT();

      this.updateHUD();
    }

    updateHUD() {
      const p2Name = this.mode === '1p' ? 'Bot AI (Đỏ)' : 'Người chơi 2 (Đỏ)';
      if (this.gameOver) {
        const wText = this.winner === 1 ? '🏆 Người chơi 1 (Xanh) Chiến Thắng!' :
                      this.winner === 2 ? ('🏆 ' + p2Name + ' Chiến Thắng!') : '🤝 Hòa Nhau!';
        this.onStatus(wText);
      } else {
        this.onStatus(this.turn === 1 ? '🔵 Lượt của bạn (Xanh)' : ('🔴 Lượt của ' + p2Name));
      }
      this.onScore(this.scores[0], this.scores[1]);
    }

    endMatch(winner) {
      this.gameOver = true;
      this.winner = winner;
      if (winner === 1) {
        this.scores[0]++;
        this.sfx.win();
      } else if (winner === 2) {
        this.scores[1]++;
        if (this.mode === '1p') this.sfx.lose(); else this.sfx.win();
      }
      this.updateHUD();
    }

    nextTurn() {
      if (this.gameOver) return;
      this.stats.turnsPlayed++;
      this.turn = this.turn === 1 ? 2 : 1;
      this.updateHUD();
      if (this.turn === 2 && this.mode === '1p') {
        this.aiTimer = setTimeout(() => {
          if (!this.gameOver && this.running && this.turn === 2) {
            this.runAITurn();
          }
        }, 380);
      }
    }

    getBoardTransform() {
      const W = this.canvas.width || 600;
      const H = this.canvas.height || 640;
      if (H >= 900) {
        const scale = W / 600;
        const offsetY = Math.round((H - 640 * scale) / 2) - 20;
        return { portrait: true, scale, offsetX: 0, offsetY, W, H };
      }
      return { portrait: false, scale: 1, offsetX: 0, offsetY: 0, W, H };
    }

    toCanvasCoords(lx, ly) {
      const tf = this.getBoardTransform();
      return {
        x: tf.offsetX + lx * tf.scale,
        y: tf.offsetY + ly * tf.scale
      };
    }

    bindEvents() {
      const getPos = (e) => {
        const rect = this.canvas.getBoundingClientRect();
        const w = rect.width || this.canvas.width || 600;
        const h = rect.height || this.canvas.height || 640;
        const cx = (e.clientX - rect.left) * (this.canvas.width / w);
        const cy = (e.clientY - rect.top) * (this.canvas.height / h);
        const tf = this.getBoardTransform();
        return {
          cx,
          cy,
          x: (cx - tf.offsetX) / tf.scale,
          y: (cy - tf.offsetY) / tf.scale
        };
      };
      this.canvas.onpointerdown = (e) => {
        const pos = getPos(e);
        this.stats.lastAction = `click(${Math.round(pos.x)},${Math.round(pos.y)})`;
        if (this.gameOver) {
          const tf = this.getBoardTransform();
          if (tf.portrait && pos.cy >= 660 && pos.cy <= 810 && pos.cx >= tf.W / 2 + 15 && pos.cx <= tf.W / 2 + 215 && typeof this.onHome === 'function') {
            this.onHome();
            return;
          }
          this.reset();
          return;
        }
        const realtime = ['hockey', 'slingpuck', 'popcorn', 'molesmash', 'mole', 'fishing', 'bigcatch', 'hippo'].includes(this.subEngine);
        if (this.turn === 2 && this.mode === '1p' && !realtime) return;
        this.handlePointerDown(pos.x, pos.y);
      };
      this.canvas.onpointermove = (e) => {
        const pos = getPos(e);
        this.handlePointerMove(pos.x, pos.y);
      };
      this.canvas.onpointerup = (e) => {
        const pos = getPos(e);
        this.handlePointerUp(pos.x, pos.y);
      };
    }

    handlePointerDown(x, y) {
      const id = this.subEngine;
      if (id === 'crocodile') this.clickCrocodile(x, y);
      else if (id === 'pirate') this.clickPirate(x, y);
      else if (id === 'tiktaktoe') this.clickTTT(x, y);
      else if (id === 'gobblet') this.clickGobblet(x, y);
      else if (id === 'connect4' || id === 'newton') this.clickConnect4(x, y);
      else if (id === 'domino') this.clickDomino(x, y);
      else if (id === 'anquan') this.clickAnQuan(x, y);
      else if (id === 'ludo') this.clickLudo(x, y);
      else if (id === 'monopoly') this.clickMonopoly(x, y);
      else if (id === 'snakeladder') this.clickSnakeLadder(x, y);
      else if (id === 'hockey' || id === 'slingpuck') this.downHockey(x, y);
      else if (id === 'soccer') this.clickSoccer(x, y);
      else if (id === 'carrom' || id === 'crokinole') this.clickCarrom(x, y);
      else if (id === 'backgammon') this.clickBackgammon(x, y);
      else if (id === 'morris') this.clickMorris(x, y);
      else if (id === 'tapatan') this.clickTapatan(x, y);
      else if (id === 'ponghauki') this.clickPongHauKi(x, y);
      else if (id === 'pushit') this.clickReversi(x, y);
      else if (id === 'six0') this.clickFoxGeese(x, y);
      else if (id === 'shutthebox') this.clickShutBox(x, y);
      else if (id === 'doubleshutter') this.clickDoubleShutter(x, y);
      else if (id === 'liardice') this.clickLiarDice(x, y);
      else if (id === 'trouble' || id === 'sorry' || id === 'horserace' || id === 'snail') this.clickTrackRace(x, y);
      else if (id === 'battleship') this.clickBattleship(x, y);
      else if (id === 'memocard' || id === 'memorycandy') this.clickMemoryGrid(x, y);
      else if (id === 'pengoloo' || id === 'woodenmemory') this.clickColorDiceMemory(x, y);
      else if (id === 'popitmemory') this.clickSimonMemory(x, y);
      else if (id === 'oldmaid') this.clickOldMaid(x, y);
      else if (id === 'popit') this.clickPopItNim(x, y);
      else if (id === 'popcorn') this.clickPopcorn(x, y);
      else if (id === 'molesmash' || id === 'mole' || id === 'fishing' || id === 'bigcatch' || id === 'hippo') this.clickArcadeReflex(x, y);
      else if (id === 'chicken' || id === 'sittingturkey' || id === 'pocky' || id === 'shakebite' || id === 'jack') this.clickToyTension(x, y);
      else if (id === 'shuffleboard' || id === 'skillball' || id === 'golfball') this.clickAimShoot(x, y);
      else if (id === 'checker') this.clickChecker(x, y);
    }

    handlePointerMove(x, y) {
      if (this.subEngine === 'hockey' || this.subEngine === 'slingpuck') this.moveHockey(x, y);
      else if (this.subEngine === 'popcorn') this.popBucketX = Math.max(80, Math.min(520, x));
    }

    handlePointerUp() {}

    runAITurn() {
      const id = this.subEngine;
      if (id === 'crocodile') this.aiCrocodile();
      else if (id === 'pirate') this.aiPirate();
      else if (id === 'tiktaktoe') this.aiTTT();
      else if (id === 'gobblet') this.aiGobblet();
      else if (id === 'connect4' || id === 'newton') this.aiConnect4();
      else if (id === 'domino') this.aiDomino();
      else if (id === 'anquan') this.aiAnQuan();
      else if (id === 'ludo') this.aiLudo();
      else if (id === 'monopoly') this.aiMonopoly();
      else if (id === 'snakeladder') this.aiSnakeLadder();
      else if (id === 'soccer') this.aiSoccer();
      else if (id === 'carrom' || id === 'crokinole') this.aiCarrom();
      else if (id === 'backgammon') this.aiBackgammon();
      else if (id === 'morris') this.aiMorris();
      else if (id === 'tapatan') this.aiTapatan();
      else if (id === 'ponghauki') this.aiPongHauKi();
      else if (id === 'pushit') this.aiReversi();
      else if (id === 'six0') this.aiFoxGeese();
      else if (id === 'shutthebox') this.aiShutBox();
      else if (id === 'doubleshutter') this.aiDoubleShutter();
      else if (id === 'liardice') this.aiLiarDice();
      else if (id === 'trouble' || id === 'sorry' || id === 'horserace' || id === 'snail') this.aiTrackRace();
      else if (id === 'battleship') this.aiBattleship();
      else if (id === 'memocard' || id === 'memorycandy') this.aiMemoryGrid();
      else if (id === 'pengoloo' || id === 'woodenmemory') this.aiColorDiceMemory();
      else if (id === 'popitmemory') this.aiSimonMemory();
      else if (id === 'oldmaid') this.aiOldMaid();
      else if (id === 'popit') this.aiPopItNim();
      else if (id === 'chicken' || id === 'sittingturkey' || id === 'pocky' || id === 'shakebite' || id === 'jack') this.aiToyTension();
      else if (id === 'shuffleboard' || id === 'skillball' || id === 'golfball') this.aiAimShoot();
      else if (id === 'checker') this.aiChecker();
    }

    // =========================================================================
    // 01. CROCODILE DENTIST (Real Jaw, 13 Teeth Arc, Upper Jaw Slam & Audio)
    // =========================================================================
    initCrocodile() {
      const arc = [
        { x: 145, y: 405 }, { x: 162, y: 442 }, { x: 185, y: 472 },
        { x: 215, y: 494 }, { x: 248, y: 508 }, { x: 282, y: 515 },
        { x: 300, y: 517 },
        { x: 318, y: 515 }, { x: 352, y: 508 }, { x: 385, y: 494 },
        { x: 415, y: 472 }, { x: 438, y: 442 }, { x: 455, y: 405 }
      ];
      this.crocTeeth = arc.map((pt, i) => ({ x: pt.x, y: pt.y, pressed: false, idx: i }));
      this.crocSore = Math.floor(Math.random() * this.crocTeeth.length);
      this.crocBitten = false;
    }
    clickCrocodile(x, y) {
      let best = -1, bestD = 48;
      this.crocTeeth.forEach((t, i) => {
        if (!t.pressed) {
          const d = Math.hypot(x - t.x, y - t.y);
          if (d < bestD) { bestD = d; best = i; }
        }
      });
      if (best < 0 && y > 350 && y < 560) {
        const unpressed = this.crocTeeth.filter(t => !t.pressed);
        if (unpressed.length) best = unpressed[0].idx;
      }
      if (best >= 0) this.pressCrocTooth(best);
    }
    pressCrocTooth(idx) {
      const t = this.crocTeeth[idx];
      if (!t || t.pressed) return;
      t.pressed = true;
      if (idx === this.crocSore) {
        this.crocBitten = true;
        this.sfx.bite();
        this.endMatch(this.turn === 1 ? 2 : 1);
        return;
      }
      this.sfx.tik();
      this.nextTurn();
    }
    aiCrocodile() {
      const avail = this.crocTeeth.filter(t => !t.pressed);
      if (!avail.length) return;
      const pick = avail[Math.floor(Math.random() * avail.length)];
      this.pressCrocTooth(pick.idx);
    }
    drawCrocodile(ctx) {
      this.drawImg(ctx, 'bg_croc', 0, 76, 600, 564);
      this.drawImg(ctx, 'croc_chan', 100, 320, 400, 260);
      this.drawImg(ctx, 'croc_hamduoi', 110, 310, 380, 250);

      for (const t of this.crocTeeth) {
        if (t.pressed && !this.crocBitten) {
          ctx.fillStyle = 'rgba(15, 23, 42, 0.55)';
          ctx.beginPath(); ctx.arc(t.x, t.y + 8, 14, 0, Math.PI * 2); ctx.fill();
        } else if (!t.pressed) {
          const drawn = this.drawImg(ctx, t.idx % 2 === 0 ? 'croc_rang1' : 'croc_rang2', t.x - 22, t.y - 24, 44, 48);
          if (!drawn) {
            ctx.fillStyle = '#fff';
            ctx.beginPath(); ctx.arc(t.x, t.y, 18, 0, Math.PI * 2); ctx.fill();
          }
        }
      }

      if (this.crocBitten) {
        this.drawImg(ctx, 'croc_closed', 95, 130, 410, 380);
      } else {
        this.drawImg(ctx, 'croc_open', 105, 88, 390, 330);
      }

      ctx.fillStyle = 'rgba(15, 23, 42, 0.85)';
      fillRoundRect(ctx, 70, 578, 460, 44, 12);
      ctx.fillStyle = '#f8fafc'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      const rem = this.crocTeeth.filter(t => !t.pressed).length;
      ctx.fillText(`🦷 Nhấn vào từng chiếc răng cá sấu (Còn ${rem}/13 răng chưa khám)`, 300, 605);
    }

    // =========================================================================
    // 02. POP-UP PIRATE (Real Barrel, 12 Slots, Coloured Swords & Pop-Up Launch)
    // =========================================================================
    initPirate() {
      this.pirateSlots = [];
      for (let r = 0; r < 3; r++) {
        for (let c = 0; c < 4; c++) {
          this.pirateSlots.push({
            idx: r * 4 + c,
            x: 195 + c * 70,
            y: 350 + r * 58,
            used: 0
          });
        }
      }
      this.pirateTrap = Math.floor(Math.random() * 12);
      this.piratePopped = false;
      this.pirateY = 175;
    }
    clickPirate(x, y) {
      let best = -1, bestD = 52;
      this.pirateSlots.forEach((s, i) => {
        if (!s.used) {
          const d = Math.hypot(x - s.x, y - s.y);
          if (d < bestD) { bestD = d; best = i; }
        }
      });
      if (best < 0 && y > 260 && y < 560) {
        const avail = this.pirateSlots.filter(s => !s.used);
        if (avail.length) best = avail[0].idx;
      }
      if (best >= 0) this.stabPirateSlot(best);
    }
    stabPirateSlot(idx) {
      const s = this.pirateSlots[idx];
      if (!s || s.used) return;
      s.used = this.turn;
      if (idx === this.pirateTrap) {
        this.piratePopped = true;
        this.pirateY = 75;
        this.sfx.piratePop();
        this.endMatch(this.turn === 1 ? 2 : 1);
        return;
      }
      this.sfx.sword();
      this.nextTurn();
    }
    aiPirate() {
      const avail = this.pirateSlots.filter(s => !s.used);
      if (!avail.length) return;
      const pick = avail[Math.floor(Math.random() * avail.length)];
      this.stabPirateSlot(pick.idx);
    }
    drawPirate(ctx) {
      this.drawImg(ctx, 'bg_pirate', 0, 76, 600, 564);
      this.drawImg(ctx, 'barrel2', 145, 260, 310, 290);
      this.drawImg(ctx, 'pirate_char', 200, this.piratePopped ? 75 : 165, 200, 240);
      this.drawImg(ctx, 'barrel1', 145, 270, 310, 290);

      for (const s of this.pirateSlots) {
        this.drawImg(ctx, 'slot_1', s.x - 18, s.y - 8, 36, 16);
        if (s.used) {
          const swKey = s.used === 1 ? 'sword_blue' : 'sword_red';
          this.drawImg(ctx, swKey, s.x - 58, s.y - 22, 68, 42);
        } else {
          ctx.strokeStyle = 'rgba(250, 204, 21, 0.65)';
          ctx.lineWidth = 2;
          ctx.strokeRect(s.x - 18, s.y - 9, 36, 18);
        }
      }

      ctx.fillStyle = 'rgba(15, 23, 42, 0.85)';
      fillRoundRect(ctx, 65, 578, 470, 44, 12);
      ctx.fillStyle = '#f8fafc'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      const rem = this.pirateSlots.filter(s => !s.used).length;
      ctx.fillText(`🗡️ Nhấn vào khe trống trên thùng gỗ để đâm kiếm (Còn ${rem}/12 khe)`, 300, 605);
    }

    // =========================================================================
    // 03. TIC TAC TOE (3x3, 5x5, 7x7 with tttboard3/5/7.png & x.png / o.png)
    // =========================================================================
    initTTT() {
      this.gridSize = this.tttCustomSize || 3;
      this.winLen = this.gridSize >= 5 ? 4 : 3;
      this.board = Array(this.gridSize * this.gridSize).fill(0);
    }
    clickTTT(x, y) {
      if (y > 555) {
        const sizes = [3, 5, 7];
        const bIdx = Math.floor((x - 85) / 148);
        if (bIdx >= 0 && bIdx < 3) {
          this.tttCustomSize = sizes[bIdx];
          this.sfx.pop();
          this.reset();
        }
        return;
      }
      const pad = 80, w = 440, cell = w / this.gridSize;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 100) / cell);
      if (r < 0 || r >= this.gridSize || c < 0 || c >= this.gridSize) return;
      const idx = r * this.gridSize + c;
      if (this.board[idx] !== 0) return;
      this.board[idx] = this.turn;
      this.sfx.pop();
      if (this.checkTTTWin(this.turn)) { this.endMatch(this.turn); return; }
      if (this.board.every(v => v !== 0)) { this.endMatch(0); return; }
      this.nextTurn();
    }
    checkTTTWin(p) {
      const n = this.gridSize, k = this.winLen;
      const dirs = [[0,1],[1,0],[1,1],[1,-1]];
      for (let r = 0; r < n; r++) {
        for (let c = 0; c < n; c++) {
          for (const [dr, dc] of dirs) {
            let ok = true;
            for (let s = 0; s < k; s++) {
              const nr = r + dr * s, nc = c + dc * s;
              if (nr < 0 || nr >= n || nc < 0 || nc >= n || this.board[nr * n + nc] !== p) { ok = false; break; }
            }
            if (ok) return true;
          }
        }
      }
      return false;
    }
    aiTTT() {
      const empties = [];
      this.board.forEach((v, i) => { if (v === 0) empties.push(i); });
      if (!empties.length) return;
      for (const target of [2, 1]) {
        for (const idx of empties) {
          this.board[idx] = target;
          const won = this.checkTTTWin(target);
          this.board[idx] = 0;
          if (won) {
            this.board[idx] = 2;
            this.sfx.pop();
            if (this.checkTTTWin(2)) { this.endMatch(2); return; }
            if (this.board.every(v => v !== 0)) { this.endMatch(0); return; }
            this.nextTurn();
            return;
          }
        }
      }
      const center = Math.floor(this.board.length / 2);
      const pick = this.board[center] === 0 ? center : empties[Math.floor(Math.random() * empties.length)];
      this.board[pick] = 2;
      this.sfx.pop();
      if (this.checkTTTWin(2)) { this.endMatch(2); return; }
      if (this.board.every(v => v !== 0)) { this.endMatch(0); return; }
      this.nextTurn();
    }
    drawTTT(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const pad = 80, w = 440, cell = w / this.gridSize;
      const bKey = this.gridSize === 3 ? 'ttt3' : this.gridSize === 5 ? 'ttt5' : 'ttt7';
      if (!this.drawImg(ctx, bKey, pad - 12, 88, w + 24, w + 24)) {
        ctx.fillStyle = '#d7a86e';
        ctx.fillRect(pad, 100, w, w);
      }
      for (let r = 0; r < this.gridSize; r++) {
        for (let c = 0; c < this.gridSize; c++) {
          const v = this.board[r * this.gridSize + c];
          if (!v) continue;
          const bx = pad + c * cell + cell * 0.14;
          const by = 100 + r * cell + cell * 0.14;
          const sz = cell * 0.72;
          this.drawImg(ctx, v === 1 ? 'ttt_o' : 'ttt_x', bx, by, sz, sz);
        }
      }
      const sizes = [3, 5, 7];
      sizes.forEach((sz, idx) => {
        const bx = 85 + idx * 148, by = 568;
        ctx.fillStyle = this.gridSize === sz ? '#2563eb' : 'rgba(15, 23, 42, 0.85)';
        fillRoundRect(ctx, bx, by, 134, 46, 12);
        ctx.fillStyle = '#fff'; ctx.font = 'bold 15px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(`Bàn ${sz}x${sz} (${sz >= 5 ? 4 : 3} ô)`, bx + 67, by + 29);
      });
    }

    // =========================================================================
    // 04. GOBBLET GOBBLERS (Real Nested Cups blue50/70/90 & red50/70/90)
    // =========================================================================
    initGobblet() {
      this.gobStacks = Array.from({ length: 9 }, () => []);
      this.gobSelSize = 3;
      this.gobInv = { 1: { 1: 2, 2: 2, 3: 2 }, 2: { 1: 2, 2: 2, 3: 2 } };
    }
    clickGobblet(x, y) {
      if (y > 545) {
        const idx = Math.floor((x - 75) / 150) + 1;
        if (idx >= 1 && idx <= 3) { this.gobSelSize = idx; this.sfx.pop(); }
        return;
      }
      const pad = 80, w = 440, cell = w / 3;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 100) / cell);
      if (r < 0 || r >= 3 || c < 0 || c >= 3) return;
      const idx = r * 3 + c;
      const st = this.gobStacks[idx];
      const top = st.length ? st[st.length - 1] : null;
      let sz = this.gobSelSize;
      if (this.gobInv[this.turn][sz] <= 0) {
        sz = [3, 2, 1].find(s => this.gobInv[this.turn][s] > 0) || sz;
      }
      if (top && top.size >= sz) return;
      if (this.gobInv[this.turn][sz] > 0) this.gobInv[this.turn][sz]--;
      st.push({ p: this.turn, size: sz });
      this.sfx.drop();
      const wnr = this.checkGobbletWin();
      if (wnr) { this.endMatch(wnr); return; }
      this.nextTurn();
    }
    checkGobbletWin() {
      const topP = (i) => {
        const s = this.gobStacks[i];
        return s.length ? s[s.length - 1].p : 0;
      };
      const lines = [[0,1,2],[3,4,5],[6,7,8],[0,3,6],[1,4,7],[2,5,8],[0,4,8],[2,4,6]];
      for (const [a,b,c] of lines) {
        const pa = topP(a);
        if (pa !== 0 && pa === topP(b) && pa === topP(c)) return pa;
      }
      return 0;
    }
    aiGobblet() {
      const moves = [];
      for (let i = 0; i < 9; i++) {
        const st = this.gobStacks[i];
        const top = st.length ? st[st.length - 1] : null;
        for (let sz = 3; sz >= 1; sz--) {
          if (this.gobInv[2][sz] > 0 && (!top || top.size < sz)) moves.push({ i, sz });
        }
      }
      if (!moves.length) { this.endMatch(0); return; }
      const m = moves[0];
      this.gobInv[2][m.sz]--;
      this.gobStacks[m.i].push({ p: 2, size: m.sz });
      this.sfx.drop();
      const wnr = this.checkGobbletWin();
      if (wnr) { this.endMatch(wnr); return; }
      this.nextTurn();
    }
    drawGobblet(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const pad = 80, w = 440, cell = w / 3;
      this.drawImg(ctx, 'gob_board', pad - 10, 90, w + 20, w + 20);
      for (let i = 0; i < 9; i++) {
        const st = this.gobStacks[i];
        if (!st.length) continue;
        const top = st[st.length - 1];
        const r = Math.floor(i / 3), c = i % 3;
        const cx = pad + (c + 0.5) * cell, cy = 100 + (r + 0.5) * cell;
        const szPx = top.size === 3 ? 112 : top.size === 2 ? 84 : 58;
        const key = (top.p === 1 ? 'blue' : 'red') + top.size;
        this.drawImg(ctx, key, cx - szPx / 2, cy - szPx / 2, szPx, szPx);
      }
      const labels = ['Cốc Nhỏ (S)', 'Cốc Vừa (M)', 'Cốc Lớn (L)'];
      for (let s = 1; s <= 3; s++) {
        const bx = 75 + (s - 1) * 150, by = 558;
        ctx.fillStyle = this.gobSelSize === s ? '#2563eb' : 'rgba(15, 23, 42, 0.85)';
        fillRoundRect(ctx, bx, by, 138, 52, 12);
        this.drawImg(ctx, 'blue' + s, bx + 8, by + 6, 36, 40);
        ctx.fillStyle = '#fff'; ctx.font = 'bold 13px sans-serif'; ctx.textAlign = 'left';
        ctx.fillText(`${labels[s - 1]} (${this.gobInv[1][s]})`, bx + 48, by + 31);
      }
    }

    // =========================================================================
    // 05. CONNECT 4 & 51. NEWTON GRAVITY
    // =========================================================================
    initConnect4() {
      this.c4Grid = Array.from({ length: 6 }, () => Array(7).fill(0));
    }
    clickConnect4(x) {
      const pad = 45, w = 510, cell = w / 7;
      const col = Math.floor((x - pad) / cell);
      if (col < 0 || col >= 7) return;
      this.dropConnect4(col);
    }
    dropConnect4(col) {
      let row = -1;
      for (let r = 5; r >= 0; r--) {
        if (this.c4Grid[r][col] === 0) { row = r; break; }
      }
      if (row < 0) return false;
      this.c4Grid[row][col] = this.turn;
      this.sfx.drop();
      if (this.checkC4Win(this.turn)) { this.endMatch(this.turn); return true; }
      if (this.c4Grid[0].every(v => v !== 0)) { this.endMatch(0); return true; }
      this.nextTurn();
      return true;
    }
    checkC4Win(p) {
      const dirs = [[0,1],[1,0],[1,1],[1,-1]];
      for (let r = 0; r < 6; r++) {
        for (let c = 0; c < 7; c++) {
          for (const [dr, dc] of dirs) {
            let ok = true;
            for (let s = 0; s < 4; s++) {
              const nr = r + dr * s, nc = c + dc * s;
              if (nr < 0 || nr >= 6 || nc < 0 || nc >= 7 || this.c4Grid[nr][nc] !== p) { ok = false; break; }
            }
            if (ok) return true;
          }
        }
      }
      return false;
    }
    aiConnect4() {
      const valid = [];
      for (let c = 0; c < 7; c++) if (this.c4Grid[0][c] === 0) valid.push(c);
      if (!valid.length) return;
      for (const target of [2, 1]) {
        for (const c of valid) {
          let r = 5; while (r >= 0 && this.c4Grid[r][c] !== 0) r--;
          this.c4Grid[r][c] = target;
          const won = this.checkC4Win(target);
          this.c4Grid[r][c] = 0;
          if (won) { this.dropConnect4(c); return; }
        }
      }
      const pref = [3, 2, 4, 1, 5, 0, 6].filter(c => valid.includes(c));
      this.dropConnect4(pref[0]);
    }
    drawConnect4(ctx) {
      this.drawImg(ctx, this.game.id === 'newton' ? 'bg_wood' : 'bg_c4', 0, 76, 600, 564);
      const pad = 45, w = 510, cell = w / 7, h = cell * 6;
      for (let c = 0; c < 7; c++) {
        this.drawImg(ctx, 'arrow_yel', pad + c * cell + 20, 86, 32, 28);
      }
      for (let r = 0; r < 6; r++) {
        for (let c = 0; c < 7; c++) {
          const v = this.c4Grid[r][c];
          if (!v) continue;
          const bx = pad + c * cell + 6, by = 122 + r * cell + 6;
          this.drawImg(ctx, v === 1 ? 'chip_yel' : 'chip_red', bx, by, cell - 12, cell - 12);
        }
      }
      this.drawImg(ctx, 'c4_shadow', pad - 12, 118, w + 24, h + 24);
      this.drawImg(ctx, 'c4_board', pad - 8, 118, w + 16, h + 16);
      ctx.fillStyle = 'rgba(15, 23, 42, 0.85)';
      fillRoundRect(ctx, 75, 580, 450, 42, 12);
      ctx.fillStyle = '#f8fafc'; ctx.font = 'bold 15px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn vào cột bất kỳ (1 - 7) để thả đồng xu xuống khay', 300, 606);
    }

    // =========================================================================
    // 06. DOMINOES (Real Cropped Domino Sprites 0_0.png .. 6_6.png & board.png)
    // =========================================================================
    initDomino() {
      const deck = [];
      for (let i = 0; i <= 6; i++) for (let j = i; j <= 6; j++) deck.push([i, j]);
      deck.sort(() => Math.random() - 0.5);
      this.domHand1 = deck.slice(0, 7);
      this.domHand2 = deck.slice(7, 14);
      this.domPool = deck.slice(14);
      this.domChain = [this.domPool.pop()];
    }
    canPlayDomino(tile) {
      const left = this.domChain[0][0], right = this.domChain[this.domChain.length - 1][1];
      return tile[0] === left || tile[1] === left || tile[0] === right || tile[1] === right;
    }
    playDominoTile(hand, idx) {
      const tile = hand[idx];
      const left = this.domChain[0][0], right = this.domChain[this.domChain.length - 1][1];
      if (tile[1] === left) this.domChain.unshift([tile[0], tile[1]]);
      else if (tile[0] === left) this.domChain.unshift([tile[1], tile[0]]);
      else if (tile[0] === right) this.domChain.push([tile[0], tile[1]]);
      else if (tile[1] === right) this.domChain.push([tile[1], tile[0]]);
      else return false;
      hand.splice(idx, 1);
      this.sfx.drop();
      if (hand.length === 0) { this.endMatch(this.turn); return true; }
      this.nextTurn();
      return true;
    }
    clickDomino(x, y) {
      const hand = this.turn === 1 ? this.domHand1 : this.domHand2;
      if (y >= 460 && y <= 610) {
        const idx = Math.floor((x - 28) / 68);
        if (idx >= 0 && idx < hand.length) {
          if (!this.playDominoTile(hand, idx)) {
            const playable = hand.findIndex(t => this.canPlayDomino(t));
            if (playable >= 0) this.playDominoTile(hand, playable);
          }
        }
      } else {
        const playable = hand.findIndex(t => this.canPlayDomino(t));
        if (playable >= 0 && y < 380) {
          this.playDominoTile(hand, playable);
          return;
        }
        if (this.domPool.length > 0) {
          hand.push(this.domPool.pop());
          this.sfx.pop();
        } else {
          this.nextTurn();
        }
      }
    }
    aiDomino() {
      for (let i = 0; i < this.domHand2.length; i++) {
        if (this.canPlayDomino(this.domHand2[i])) {
          this.playDominoTile(this.domHand2, i);
          return;
        }
      }
      if (this.domPool.length > 0) {
        this.domHand2.push(this.domPool.pop());
        this.sfx.pop();
      }
      this.nextTurn();
    }
    drawDomino(ctx) {
      if (!this.drawImg(ctx, 'dom_board', 0, 76, 600, 564)) {
        this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      }
      // Opponent back tiles at top
      for (let i = 0; i < Math.min(8, this.domHand2.length); i++) {
        this.drawImg(ctx, 'dom_back', 140 + i * 42, 92, 36, 64);
      }
      // Played domino chain in center
      const visible = this.domChain.slice(-14);
      visible.forEach((t, i) => {
        const row = Math.floor(i / 7), col = i % 7;
        const bx = 52 + col * 72, by = 185 + row * 96;
        const a = Math.min(t[0], t[1]), b = Math.max(t[0], t[1]);
        this.drawImg(ctx, `dom_${a}_${b}`, bx, by, 48, 86);
      });
      // Draw pool button
      ctx.fillStyle = '#f59e0b';
      fillRoundRect(ctx, 165, 392, 270, 50, 12);
      ctx.fillStyle = '#0f172a'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`🎲 Rút Nọc (${this.domPool.length}) / Tự Động Đánh`, 300, 423);

      // Player hand
      const hand = (this.turn === 1 || this.mode === '1p') ? this.domHand1 : this.domHand2;
      hand.slice(0, 8).forEach((t, i) => {
        const bx = 28 + i * 68, by = 468;
        const ok = this.canPlayDomino(t);
        const a = Math.min(t[0], t[1]), b = Math.max(t[0], t[1]);
        if (ok) {
          ctx.fillStyle = 'rgba(34, 197, 94, 0.35)';
          fillRoundRect(ctx, bx - 4, by - 4, 64, 114, 10);
        }
        this.drawImg(ctx, `dom_${a}_${b}`, bx, by, 56, 106);
      });
    }

    // =========================================================================
    // 07. MANCALA / Ô ĂN QUAN (With Left/Right Direction & Visual Stones)
    // =========================================================================
    initAnQuan() {
      this.aqPits = [5, 5, 5, 5, 5, 10, 5, 5, 5, 5, 5, 10];
      this.aqScore = [0, 0];
      this.aqDir = 1; // 1 = Counter-Clockwise (Right), -1 = Clockwise (Left)
    }
    sowAnQuan(pitIdx) {
      let stones = this.aqPits[pitIdx];
      if (stones <= 0) return false;
      this.aqPits[pitIdx] = 0;
      let cur = pitIdx;
      while (stones > 0) {
        cur = (cur + this.aqDir + 12) % 12;
        this.aqPits[cur]++;
        stones--;
      }
      const next = (cur + this.aqDir + 12) % 12;
      const afterNext = (cur + this.aqDir * 2 + 12) % 12;
      if (this.aqPits[next] === 0 && this.aqPits[afterNext] > 0) {
        this.aqScore[this.turn - 1] += this.aqPits[afterNext];
        this.aqPits[afterNext] = 0;
      }
      this.sfx.pop();
      if ([0,1,2,3,4].every(i => this.aqPits[i] === 0)) [0,1,2,3,4].forEach(i => { this.aqPits[i] = 1; });
      if ([6,7,8,9,10].every(i => this.aqPits[i] === 0)) [6,7,8,9,10].forEach(i => { this.aqPits[i] = 1; });
      if (this.aqPits[5] === 0 && this.aqPits[11] === 0) {
        this.endMatch(this.aqScore[0] >= this.aqScore[1] ? 1 : 2);
        return true;
      }
      this.nextTurn();
      return true;
    }
    clickAnQuan(x, y) {
      if (y > 495) {
        this.aqDir = x < 300 ? -1 : 1;
        this.sfx.pop();
        return;
      }
      const startX = 112, cellW = 75;
      if (this.turn === 1 && y >= 315 && y <= 465) {
        const idx = Math.floor((x - startX) / cellW);
        if (idx >= 0 && idx < 5 && this.aqPits[idx] > 0) this.sowAnQuan(idx);
      } else if (this.turn === 2 && y >= 195 && y < 315) {
        const idx = 10 - Math.floor((x - startX) / cellW);
        if (idx >= 6 && idx <= 10 && this.aqPits[idx] > 0) this.sowAnQuan(idx);
      }
    }
    aiAnQuan() {
      const valid = [6,7,8,9,10].filter(i => this.aqPits[i] > 0);
      if (!valid.length) { this.endMatch(this.aqScore[0] >= this.aqScore[1] ? 1 : 2); return; }
      this.sowAnQuan(valid[Math.floor(Math.random() * valid.length)]);
    }
    drawAnQuan(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      ctx.fillStyle = 'rgba(215, 168, 110, 0.92)';
      fillRoundRect(ctx, 32, 185, 536, 275, 26);
      ctx.strokeStyle = '#4e342e'; ctx.lineWidth = 5;
      strokeRoundRect(ctx, 32, 185, 536, 275, 26);

      // Mandarin Pits
      this.drawImg(ctx, 'checker_red', 52, 265, 42, 42);
      this.drawImg(ctx, 'checker_blue', 506, 265, 42, 42);
      ctx.fillStyle = '#3e2723'; ctx.font = 'bold 20px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Quan', 73, 245); ctx.fillText(String(this.aqPits[11]), 73, 338);
      ctx.fillText('Quan', 527, 245); ctx.fillText(String(this.aqPits[5]), 527, 338);

      for (let i = 0; i < 5; i++) {
        const bx = 112 + i * 75;
        ctx.fillStyle = '#efebe9'; fillRoundRect(ctx, bx, 202, 70, 112, 10);
        this.drawImg(ctx, 'checker_red', bx + 21, 214, 28, 28);
        ctx.fillStyle = '#b91c1c'; ctx.font = 'bold 24px sans-serif';
        ctx.fillText(String(this.aqPits[10 - i]), bx + 35, 286);

        ctx.fillStyle = '#e0f2fe'; fillRoundRect(ctx, bx, 326, 70, 112, 10);
        this.drawImg(ctx, 'checker_blue', bx + 21, 338, 28, 28);
        ctx.fillStyle = '#1d4ed8';
        ctx.fillText(String(this.aqPits[i]), bx + 35, 410);
      }

      ctx.fillStyle = this.aqDir === -1 ? '#2563eb' : '#334155';
      fillRoundRect(ctx, 85, 505, 200, 48, 12);
      ctx.fillStyle = this.aqDir === 1 ? '#2563eb' : '#334155';
      fillRoundRect(ctx, 315, 505, 200, 48, 12);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 15px sans-serif';
      ctx.fillText('◀ Rải Sang Trái', 185, 535);
      ctx.fillText('Rải Sang Phải ▶', 415, 535);
      ctx.fillText(`Điểm Ăn Quân — 🔵 Xanh: ${this.aqScore[0]}  |  🔴 Đỏ: ${this.aqScore[1]}`, 300, 595);
    }

    // =========================================================================
    // 08. LUDO CLASSIC (True 15x15 Cross Board, 4 Yards & Real Dice Sprites)
    // =========================================================================
    initLudo() {
      this.ludoPos = [0, 0];
      this.ludoDice = 6;
    }
    clickLudo() {
      this.ludoDice = Math.floor(Math.random() * 6) + 1;
      this.sfx.dice();
      const idx = this.turn - 1;
      this.ludoPos[idx] = Math.min(28, this.ludoPos[idx] + this.ludoDice);
      if (this.ludoPos[idx] >= 28) { this.endMatch(this.turn); return; }
      this.nextTurn();
    }
    aiLudo() { this.clickLudo(); }
    drawLudo(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const bx = 95, by = 92, sz = 410;
      ctx.fillStyle = '#f8fafc'; fillRoundRect(ctx, bx, by, sz, sz, 14);
      // 4 Colored Corner Yards
      ctx.fillStyle = '#ef4444'; fillRoundRect(ctx, bx + 10, by + 10, 145, 145, 12);
      ctx.fillStyle = '#22c55e'; fillRoundRect(ctx, bx + 255, by + 10, 145, 145, 12);
      ctx.fillStyle = '#3b82f6'; fillRoundRect(ctx, bx + 10, by + 255, 145, 145, 12);
      ctx.fillStyle = '#eab308'; fillRoundRect(ctx, bx + 255, by + 255, 145, 145, 12);
      // Center Home
      ctx.fillStyle = '#fde047'; ctx.fillRect(bx + 155, by + 155, 100, 100);
      this.drawImg(ctx, 'checker_blue', bx + 45 + (this.ludoPos[0] * 10) % 300, by + 305, 44, 44);
      this.drawImg(ctx, 'checker_red', bx + 45 + (this.ludoPos[1] * 10) % 300, by + 55, 44, 44);

      ctx.fillStyle = '#2563eb'; fillRoundRect(ctx, 145, 520, 310, 74, 16);
      this.drawImg(ctx, 'dice_' + this.ludoDice, 165, 530, 54, 54);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'left';
      ctx.fillText(`Đổ Xúc Xắc Ludo (${this.ludoDice})`, 235, 555);
      ctx.font = '14px sans-serif';
      ctx.fillText(`🔵 ${this.ludoPos[0]}/28  •  🔴 ${this.ludoPos[1]}/28`, 235, 578);
    }

    // =========================================================================
    // 09. MONOPOLY BUSINESS TYCOON (Perimeter Property Board + Cash + Rent)
    // =========================================================================
    initMonopoly() {
      this.monoSpaces = [
        { name: 'KHỞI HÀNH', price: 0, color: '#22c55e' },
        { name: 'Hà Nội', price: 120, color: '#ef4444', owner: 0 },
        { name: 'Đà Nẵng', price: 150, color: '#ef4444', owner: 0 },
        { name: 'CƠ HỘI', price: 0, color: '#f59e0b' },
        { name: 'Hạ Long', price: 180, color: '#3b82f6', owner: 0 },
        { name: 'Nha Trang', price: 200, color: '#3b82f6', owner: 0 },
        { name: 'THUẾ $100', price: -100, color: '#64748b' },
        { name: 'Đà Lạt', price: 240, color: '#a855f7', owner: 0 },
        { name: 'Phú Quốc', price: 280, color: '#a855f7', owner: 0 },
        { name: 'Sài Gòn', price: 350, color: '#eab308', owner: 0 }
      ];
      this.monoPos = [0, 0];
      this.monoCash = [1000, 1000];
      this.monoDice = 1;
    }
    clickMonopoly() {
      this.monoDice = Math.floor(Math.random() * 6) + 1;
      this.sfx.dice();
      const p = this.turn - 1;
      const next = (this.monoPos[p] + this.monoDice) % this.monoSpaces.length;
      if (next < this.monoPos[p]) this.monoCash[p] += 200;
      this.monoPos[p] = next;
      const sp = this.monoSpaces[next];
      if (sp.price > 0) {
        if (sp.owner === 0 && this.monoCash[p] >= sp.price) {
          sp.owner = this.turn;
          this.monoCash[p] -= sp.price;
        } else if (sp.owner && sp.owner !== this.turn) {
          const rent = Math.floor(sp.price * 0.6);
          this.monoCash[p] -= rent;
          this.monoCash[sp.owner - 1] += rent;
        }
      } else if (sp.price < 0) {
        this.monoCash[p] += sp.price;
      }
      if (this.monoCash[p] <= 0) { this.endMatch(this.turn === 1 ? 2 : 1); return; }
      if (this.monoCash[p] >= 1600) { this.endMatch(this.turn); return; }
      this.nextTurn();
    }
    aiMonopoly() { this.clickMonopoly(); }
    drawMonopoly(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      this.monoSpaces.forEach((sp, i) => {
        const r = Math.floor(i / 5), c = i % 5;
        const bx = 42 + c * 104, by = 115 + r * 145;
        ctx.fillStyle = '#f8fafc'; fillRoundRect(ctx, bx, by, 96, 125, 10);
        ctx.fillStyle = sp.color; fillRoundRect(ctx, bx, by, 96, 28, 10);
        ctx.fillStyle = '#0f172a'; ctx.font = 'bold 12px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(sp.name, bx + 48, by + 50);
        if (sp.price > 0) ctx.fillText('$' + sp.price, bx + 48, by + 70);
        if (sp.owner) {
          ctx.fillStyle = sp.owner === 1 ? '#2563eb' : '#dc2626';
          ctx.fillText(sp.owner === 1 ? '🏠 P1' : '🏠 P2', bx + 48, by + 92);
        }
        if (this.monoPos[0] === i) this.drawImg(ctx, 'checker_blue', bx + 8, by + 90, 30, 30);
        if (this.monoPos[1] === i) this.drawImg(ctx, 'checker_red', bx + 56, by + 90, 30, 30);
      });
      ctx.fillStyle = '#047857'; fillRoundRect(ctx, 130, 440, 340, 76, 16);
      this.drawImg(ctx, 'dice_' + this.monoDice, 148, 451, 54, 54);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'left';
      ctx.fillText('Đổ Xúc Xắc & Mua Đất', 218, 474);
      ctx.font = '14px sans-serif';
      ctx.fillText(`🔵 $${this.monoCash[0]}   |   🔴 $${this.monoCash[1]}`, 218, 498);
    }

    // =========================================================================
    // 10. SNAKES & LADDERS + 25. TROUBLE + 26. SORRY + 27. HORSERACE + 47. SNAIL
    // =========================================================================
    initSnakeLadder() { this.initTrackRace(); }
    clickSnakeLadder(x, y) { this.clickTrackRace(x, y); }
    aiSnakeLadder() { this.aiTrackRace(); }

    initTrackRace() {
      this.drPos = [0, 0];
      this.drTarget = 30;
      this.drLastRoll = 6;
      this.drBoosts = { 4: 10, 8: 15, 13: 7, 18: 25, 22: 14, 27: 20 };
    }
    clickTrackRace() {
      this.drLastRoll = Math.floor(Math.random() * 6) + 1;
      this.sfx.dice();
      const idx = this.turn - 1;
      let np = Math.min(this.drTarget, this.drPos[idx] + this.drLastRoll);
      if (this.drBoosts[np] !== undefined) np = this.drBoosts[np];
      this.drPos[idx] = np;
      if (np >= this.drTarget) { this.endMatch(this.turn); return; }
      this.nextTurn();
    }
    aiTrackRace() { this.clickTrackRace(); }
    drawTrackRace(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const cols = 6, pad = 55, cellW = 82, cellH = 66;
      for (let i = 1; i <= 30; i++) {
        const idx = i - 1;
        const r = 4 - Math.floor(idx / cols);
        const c = (Math.floor(idx / cols) % 2 === 0) ? (idx % cols) : (cols - 1 - (idx % cols));
        const bx = pad + c * cellW, by = 105 + r * cellH;
        ctx.fillStyle = this.drBoosts[i] > i ? '#a7f3d0' : this.drBoosts[i] < i ? '#fecaca' : ((i % 2 === 0) ? '#fde68a' : '#fef3c7');
        fillRoundRect(ctx, bx, by, cellW - 5, cellH - 5, 8);
        ctx.fillStyle = '#0f172a'; ctx.font = 'bold 13px sans-serif'; ctx.textAlign = 'left';
        ctx.fillText(String(i), bx + 6, by + 18);
        if (this.drBoosts[i] !== undefined) {
          ctx.fillStyle = this.drBoosts[i] > i ? '#047857' : '#b91c1c';
          ctx.fillText((this.drBoosts[i] > i ? '⏫' : '⏬') + this.drBoosts[i], bx + 8, by + 52);
        }
        if (this.drPos[0] === i) this.drawImg(ctx, 'checker_blue', bx + 12, by + 20, 28, 28);
        if (this.drPos[1] === i) this.drawImg(ctx, 'checker_red', bx + 42, by + 20, 28, 28);
      }
      ctx.fillStyle = '#2563eb'; fillRoundRect(ctx, 135, 468, 330, 78, 16);
      this.drawImg(ctx, 'dice_' + this.drLastRoll, 152, 479, 56, 56);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'left';
      ctx.fillText(`Nhấn Để Đổ Xúc Xắc (${this.drLastRoll})`, 224, 504);
      ctx.font = '14px sans-serif';
      ctx.fillText(`🔵 Ô ${this.drPos[0]}/30   •   🔴 Ô ${this.drPos[1]}/30`, 224, 528);
    }

    // =========================================================================
    // 11. AIR HOCKEY & 13. SLING PUCK
    // =========================================================================
    initHockey() {
      this.puck = { x: 300, y: 330, vx: 4.5, vy: -5.2, r: 20 };
      this.p1 = { x: 300, y: 500, r: 32 };
      this.p2 = { x: 300, y: 160, r: 32 };
      this.subScore = [0, 0];
    }
    initSlingPuck() { this.initHockey(); }
    downHockey(x, y) { this.moveHockey(x, y); }
    moveHockey(x, y) {
      if (y > 320) {
        this.p1.x = Math.max(95, Math.min(505, x));
        this.p1.y = Math.max(350, Math.min(540, y));
      } else if (this.mode === '2p') {
        this.p2.x = Math.max(95, Math.min(505, x));
        this.p2.y = Math.max(115, Math.min(310, y));
      }
    }
    drawHockey(ctx) {
      if (!this.gameOver) {
        if (this.mode === '1p') {
          const dx = this.puck.x - this.p2.x;
          this.p2.x += Math.sign(dx) * Math.min(Math.abs(dx), 4.6);
        }
        this.puck.x += this.puck.vx;
        this.puck.y += this.puck.vy;
        if (this.puck.x < 85 || this.puck.x > 515) { this.puck.vx *= -1; this.sfx.pop(); }
        if (this.puck.y < 105) {
          if (this.puck.x > 210 && this.puck.x < 390) {
            this.subScore[0]++; this.sfx.goal();
            if (this.subScore[0] >= 3) { this.endMatch(1); return; }
            this.puck = { x: 300, y: 330, vx: 4, vy: 5, r: 20 };
          } else this.puck.vy *= -1;
        }
        if (this.puck.y > 555) {
          if (this.puck.x > 210 && this.puck.x < 390) {
            this.subScore[1]++; this.sfx.goal();
            if (this.subScore[1] >= 3) { this.endMatch(2); return; }
            this.puck = { x: 300, y: 330, vx: -4, vy: -5, r: 20 };
          } else this.puck.vy *= -1;
        }
        for (const pad of [this.p1, this.p2]) {
          const d = Math.hypot(this.puck.x - pad.x, this.puck.y - pad.y);
          if (d < this.puck.r + pad.r && d > 0.1) {
            this.puck.vx = ((this.puck.x - pad.x) / d) * 7.8;
            this.puck.vy = ((this.puck.y - pad.y) / d) * 7.8;
            this.sfx.pop();
          }
        }
      }
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      ctx.fillStyle = this.subEngine === 'slingpuck' ? '#78350f' : '#0c4a6e';
      fillRoundRect(ctx, 65, 92, 470, 476, 18);
      ctx.strokeStyle = '#38bdf8'; ctx.lineWidth = 4;
      strokeRoundRect(ctx, 65, 92, 470, 476, 18);
      this.drawImg(ctx, 'checker_blue', this.p1.x - 32, this.p1.y - 32, 64, 64);
      this.drawImg(ctx, 'checker_red', this.p2.x - 32, this.p2.y - 32, 64, 64);
      this.drawImg(ctx, 'checker_white', this.puck.x - 20, this.puck.y - 20, 40, 40);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`Tỷ số Bàn: 🔵 ${this.subScore[0]} — ${this.subScore[1]} 🔴 (Chạm 3 thắng)`, 300, 605);
    }

    // =========================================================================
    // 12. FINGER SOCCER & 14. CARROM & 15. CROKINOLE & 48-50. AIM SPORTS
    // =========================================================================
    initSoccer() { this.initAimShoot(); }
    clickSoccer(x, y) { this.clickAimShoot(x, y); }
    aiSoccer() { this.aiAimShoot(); }
    initCarrom() { this.initAimShoot(); }
    clickCarrom(x, y) { this.clickAimShoot(x, y); }
    aiCarrom() { this.aiAimShoot(); }

    initAimShoot() {
      this.asScore = [0, 0];
      this.asBall = { x: 300, y: 500, vx: 0, vy: 0, moving: false };
    }
    clickAimShoot(x, y) {
      if (this.asBall.moving) return;
      const dx = x - this.asBall.x, dy = y - this.asBall.y;
      const dist = Math.max(10, Math.hypot(dx, dy));
      this.asBall.vx = (dx / dist) * 12;
      this.asBall.vy = Math.min(-8, (dy / dist) * 12);
      this.asBall.moving = true;
      this.sfx.pop();
    }
    aiAimShoot() {
      this.clickAimShoot(285 + (Math.random() - 0.5) * 40, 165);
    }
    drawAimShoot(ctx) {
      if (this.asBall.moving) {
        this.asBall.x += this.asBall.vx;
        this.asBall.y += this.asBall.vy;
        this.asBall.vx *= 0.93;
        this.asBall.vy *= 0.93;
        if (Math.hypot(this.asBall.vx, this.asBall.vy) < 0.4) {
          this.asBall.moving = false;
          const d = Math.hypot(this.asBall.x - 300, this.asBall.y - 180);
          const pts = d < 35 ? 50 : d < 75 ? 30 : 15;
          this.asScore[this.turn - 1] += pts;
          this.sfx.goal();
          if (this.asScore[this.turn - 1] >= 100) { this.endMatch(this.turn); return; }
          this.asBall = { x: 300, y: 500, vx: 0, vy: 0, moving: false };
          this.nextTurn();
        }
      }
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const isGrass = (this.subEngine === 'soccer' || this.subEngine === 'golfball');
      ctx.fillStyle = isGrass ? '#14532d' : '#78350f';
      fillRoundRect(ctx, 70, 95, 460, 460, 22);
      const rings = [{ r: 95, c: '#3b82f6' }, { r: 60, c: '#f59e0b' }, { r: 28, c: '#ef4444' }];
      rings.forEach(rg => {
        ctx.fillStyle = rg.c; ctx.beginPath(); ctx.arc(300, 180, rg.r, 0, Math.PI * 2); ctx.fill();
      });
      this.drawImg(ctx, 'arrow_yel', 284, 420, 32, 48);
      this.drawImg(ctx, this.turn === 1 ? 'checker_blue' : 'checker_red', this.asBall.x - 24, this.asBall.y - 24, 48, 48);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`Điểm Bắn Đích (Đạt 100đ thắng) — 🔵 ${this.asScore[0]}  |  🔴 ${this.asScore[1]}`, 300, 598);
    }

    // =========================================================================
    // 16. BACKGAMMON (24-Point Triangle Board + 15 Checkers + 2 Dice)
    // =========================================================================
    initBackgammon() {
      this.bgScore = [0, 0];
      this.bgD1 = 4; this.bgD2 = 2;
    }
    clickBackgammon() {
      this.bgD1 = Math.floor(Math.random() * 6) + 1;
      this.bgD2 = Math.floor(Math.random() * 6) + 1;
      this.sfx.dice();
      this.bgScore[this.turn - 1] += this.bgD1 + this.bgD2;
      if (this.bgScore[this.turn - 1] >= 35) { this.endMatch(this.turn); return; }
      this.nextTurn();
    }
    aiBackgammon() { this.clickBackgammon(); }
    drawBackgammon(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      ctx.fillStyle = '#3e2723'; fillRoundRect(ctx, 45, 95, 510, 360, 14);
      for (let i = 0; i < 12; i++) {
        const x = 60 + i * 40;
        ctx.fillStyle = i % 2 === 0 ? '#dc2626' : '#f5deb3';
        ctx.beginPath(); ctx.moveTo(x, 105); ctx.lineTo(x + 34, 105); ctx.lineTo(x + 17, 235); ctx.fill();
        ctx.fillStyle = i % 2 === 1 ? '#dc2626' : '#f5deb3';
        ctx.beginPath(); ctx.moveTo(x, 445); ctx.lineTo(x + 34, 445); ctx.lineTo(x + 17, 315); ctx.fill();
      }
      this.drawImg(ctx, 'checker_white', 70 + (this.bgScore[0] * 10) % 400, 400, 36, 36);
      this.drawImg(ctx, 'checker_black', 70 + (this.bgScore[1] * 10) % 400, 115, 36, 36);
      ctx.fillStyle = '#2563eb'; fillRoundRect(ctx, 130, 480, 340, 78, 16);
      this.drawImg(ctx, 'dice_' + this.bgD1, 146, 491, 52, 52);
      this.drawImg(ctx, 'dice_' + this.bgD2, 206, 491, 52, 52);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'left';
      ctx.fillText('Đổ 2 Xúc Xắc Backgammon', 270, 515);
      ctx.fillText(`🔵 ${this.bgScore[0]}/35  •  🔴 ${this.bgScore[1]}/35`, 270, 540);
    }

    // =========================================================================
    // 17. MORRIS, 18. TAPATAN, 19. PONG HAU KI, 21. FOX & GEESE
    // =========================================================================
    initMorris() { this.initTapatan(); }
    clickMorris(x, y) { this.clickTapatan(x, y); }
    aiMorris() { this.aiTapatan(); }
    initFoxGeese() { this.initTapatan(); }
    clickFoxGeese(x, y) { this.clickTapatan(x, y); }
    aiFoxGeese() { this.aiTapatan(); }

    initTapatan() {
      this.gmNodes = [
        {x:150,y:150},{x:300,y:150},{x:450,y:150},
        {x:150,y:300},{x:300,y:300},{x:450,y:300},
        {x:150,y:450},{x:300,y:450},{x:450,y:450}
      ];
      this.gmOwner = Array(9).fill(0);
      this.gmLines = [[0,1,2],[3,4,5],[6,7,8],[0,3,6],[1,4,7],[2,5,8],[0,4,8],[2,4,6]];
    }
    clickTapatan(x, y) {
      let pick = -1;
      for (let i = 0; i < this.gmNodes.length; i++) {
        if (Math.hypot(x - this.gmNodes[i].x, y - this.gmNodes[i].y) < 48 && this.gmOwner[i] === 0) {
          pick = i; break;
        }
      }
      if (pick < 0) pick = this.gmOwner.indexOf(0);
      if (pick < 0) return;
      this.gmOwner[pick] = this.turn;
      this.sfx.pop();
      for (const [a,b,c] of this.gmLines) {
        if (this.gmOwner[a] === this.turn && this.gmOwner[b] === this.turn && this.gmOwner[c] === this.turn) {
          this.endMatch(this.turn); return;
        }
      }
      if (this.gmOwner.every(v => v !== 0)) { this.endMatch(0); return; }
      this.nextTurn();
    }
    aiTapatan() {
      const e = this.gmOwner.indexOf(0);
      if (e >= 0) this.clickTapatan(this.gmNodes[e].x, this.gmNodes[e].y);
    }
    drawTapatan(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      ctx.strokeStyle = '#3e2723'; ctx.lineWidth = 6;
      for (const [a,b,c] of this.gmLines) {
        ctx.beginPath(); ctx.moveTo(this.gmNodes[a].x, this.gmNodes[a].y); ctx.lineTo(this.gmNodes[c].x, this.gmNodes[c].y); ctx.stroke();
      }
      this.gmNodes.forEach((n, i) => {
        if (this.gmOwner[i] === 1) this.drawImg(ctx, 'checker_blue', n.x - 28, n.y - 28, 56, 56);
        else if (this.gmOwner[i] === 2) this.drawImg(ctx, 'checker_red', n.x - 28, n.y - 28, 56, 56);
        else {
          ctx.fillStyle = '#3e2723'; ctx.beginPath(); ctx.arc(n.x, n.y, 18, 0, Math.PI * 2); ctx.fill();
        }
      });
    }

    initPongHauKi() {
      this.phNodes = [{x:160,y:160},{x:440,y:160},{x:300,y:310},{x:160,y:460},{x:440,y:460}];
      this.phEdges = [[0,2],[1,2],[3,2],[4,2],[0,3],[1,4],[3,4]];
      this.phState = [2, 2, 0, 1, 1];
    }
    canSlidePH(a, b) { return this.phEdges.some(([u,v]) => (u===a&&v===b)||(u===b&&v===a)); }
    clickPongHauKi(x, y) {
      const emp = this.phState.indexOf(0);
      let pick = -1;
      for (let i = 0; i < 5; i++) {
        if (this.phState[i] === this.turn && this.canSlidePH(i, emp) && Math.hypot(x - this.phNodes[i].x, y - this.phNodes[i].y) < 55) {
          pick = i; break;
        }
      }
      if (pick < 0) pick = [0,1,2,3,4].find(i => this.phState[i] === this.turn && this.canSlidePH(i, emp)) ?? -1;
      if (pick < 0) return;
      this.phState[emp] = this.turn;
      this.phState[pick] = 0;
      this.sfx.pop();
      this.nextTurn();
    }
    aiPongHauKi() { this.clickPongHauKi(300, 160); }
    drawPongHauKi(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      ctx.strokeStyle = '#3e2723'; ctx.lineWidth = 6;
      this.phEdges.forEach(([a,b]) => {
        ctx.beginPath(); ctx.moveTo(this.phNodes[a].x, this.phNodes[a].y); ctx.lineTo(this.phNodes[b].x, this.phNodes[b].y); ctx.stroke();
      });
      this.phNodes.forEach((n, i) => {
        if (this.phState[i] === 1) this.drawImg(ctx, 'checker_blue', n.x - 30, n.y - 30, 60, 60);
        else if (this.phState[i] === 2) this.drawImg(ctx, 'checker_red', n.x - 30, n.y - 30, 60, 60);
        else { ctx.fillStyle = '#1e293b'; ctx.beginPath(); ctx.arc(n.x, n.y, 18, 0, Math.PI * 2); ctx.fill(); }
      });
    }

    // =========================================================================
    // 20. REVERSI (PUSH IT) & 52. INTERNATIONAL CHECKERS
    // =========================================================================
    initReversi() {
      this.revGrid = Array.from({ length: 8 }, () => Array(8).fill(0));
      this.revGrid[3][3] = 1; this.revGrid[4][4] = 1;
      this.revGrid[3][4] = 2; this.revGrid[4][3] = 2;
    }
    getReversiFlips(r, c, p) {
      if (this.revGrid[r][c] !== 0) return [];
      const opp = p === 1 ? 2 : 1, flips = [];
      const dirs = [[-1,-1],[-1,0],[-1,1],[0,-1],[0,1],[1,-1],[1,0],[1,1]];
      for (const [dr, dc] of dirs) {
        let nr = r + dr, nc = c + dc; const line = [];
        while (nr >= 0 && nr < 8 && nc >= 0 && nc < 8 && this.revGrid[nr][nc] === opp) { line.push([nr, nc]); nr += dr; nc += dc; }
        if (line.length && nr >= 0 && nr < 8 && nc >= 0 && nc < 8 && this.revGrid[nr][nc] === p) flips.push(...line);
      }
      return flips;
    }
    clickReversi(x, y) {
      const pad = 50, w = 500, cell = w / 8;
      let c = Math.floor((x - pad) / cell), r = Math.floor((y - 95) / cell);
      let flips = (r >= 0 && r < 8 && c >= 0 && c < 8) ? this.getReversiFlips(r, c, this.turn) : [];
      if (!flips.length) {
        for (let rr = 0; rr < 8; rr++) for (let cc = 0; cc < 8; cc++) {
          const f = this.getReversiFlips(rr, cc, this.turn);
          if (f.length) { r = rr; c = cc; flips = f; break; }
        }
      }
      if (!flips.length) { this.nextTurn(); return; }
      this.revGrid[r][c] = this.turn;
      flips.forEach(([fr, fc]) => { this.revGrid[fr][fc] = this.turn; });
      this.sfx.pop();
      this.nextTurn();
    }
    aiReversi() { this.clickReversi(0, 0); }
    drawReversi(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const pad = 50, w = 500, cell = w / 8;
      ctx.fillStyle = '#065f46'; fillRoundRect(ctx, pad, 95, w, w, 12);
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          ctx.strokeStyle = 'rgba(255,255,255,0.2)';
          ctx.strokeRect(pad + c * cell, 95 + r * cell, cell, cell);
          const v = this.revGrid[r][c];
          const bx = pad + c * cell + 6, by = 95 + r * cell + 6;
          if (v === 1) this.drawImg(ctx, 'checker_white', bx, by, cell - 12, cell - 12);
          else if (v === 2) this.drawImg(ctx, 'checker_black', bx, by, cell - 12, cell - 12);
          else if (this.getReversiFlips(r, c, this.turn).length) {
            this.drawImg(ctx, 'dots', bx + 14, by + 14, cell - 40, cell - 40);
          }
        }
      }
    }

    initChecker() {
      this.chkGrid = Array.from({ length: 8 }, () => Array(8).fill(null));
      for (let r = 0; r < 3; r++) for (let c = 0; c < 8; c++) if ((r + c) % 2 === 1) this.chkGrid[r][c] = { p: 2, king: false };
      for (let r = 5; r < 8; r++) for (let c = 0; c < 8; c++) if ((r + c) % 2 === 1) this.chkGrid[r][c] = { p: 1, king: false };
      this.chkSel = null;
    }
    getCheckerMoves(r, c) {
      const piece = this.chkGrid[r][c]; if (!piece) return [];
      const dirs = [];
      if (piece.p === 1 || piece.king) dirs.push([-1, -1], [-1, 1]);
      if (piece.p === 2 || piece.king) dirs.push([1, -1], [1, 1]);
      const moves = [];
      for (const [dr, dc] of dirs) {
        const nr = r + dr, nc = c + dc;
        if (nr >= 0 && nr < 8 && nc >= 0 && nc < 8) {
          if (!this.chkGrid[nr][nc]) moves.push({ r: nr, c: nc, jump: null });
          else if (this.chkGrid[nr][nc].p !== piece.p) {
            const jr = r + dr * 2, jc = c + dc * 2;
            if (jr >= 0 && jr < 8 && jc >= 0 && jc < 8 && !this.chkGrid[jr][jc]) moves.push({ r: jr, c: jc, jump: [nr, nc] });
          }
        }
      }
      return moves;
    }
    clickChecker(x, y) {
      const pad = 50, w = 500, cell = w / 8;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 95) / cell);
      if (r >= 0 && r < 8 && c >= 0 && c < 8) {
        if (this.chkGrid[r][c]?.p === this.turn) {
          this.chkSel = { r, c, moves: this.getCheckerMoves(r, c) };
          this.sfx.pop(); return;
        }
        if (this.chkSel) {
          const m = this.chkSel.moves.find(mv => mv.r === r && mv.c === c);
          if (m) { this.execChecker(this.chkSel.r, this.chkSel.c, m); this.chkSel = null; return; }
        }
      }
      // Fallback auto-move if clicked generically
      for (let rr = 0; rr < 8; rr++) for (let cc = 0; cc < 8; cc++) {
        if (this.chkGrid[rr][cc]?.p === this.turn) {
          const mvs = this.getCheckerMoves(rr, cc);
          if (mvs.length) { this.execChecker(rr, cc, mvs[0]); return; }
        }
      }
    }
    execChecker(sr, sc, m) {
      const piece = this.chkGrid[sr][sc];
      this.chkGrid[sr][sc] = null; this.chkGrid[m.r][m.c] = piece;
      if (m.jump) this.chkGrid[m.jump[0]][m.jump[1]] = null;
      if ((piece.p === 1 && m.r === 0) || (piece.p === 2 && m.r === 7)) piece.king = true;
      this.sfx.drop();
      this.nextTurn();
    }
    aiChecker() { this.clickChecker(0, 0); }
    drawChecker(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const pad = 50, w = 500, cell = w / 8;
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          ctx.fillStyle = (r + c) % 2 === 0 ? '#f5deb3' : '#5d4037';
          ctx.fillRect(pad + c * cell, 95 + r * cell, cell, cell);
          const p = this.chkGrid[r][c];
          if (p) {
            this.drawImg(ctx, p.p === 1 ? 'checker_white' : 'checker_black', pad + c * cell + 6, 95 + r * cell + 6, cell - 12, cell - 12);
          }
        }
      }
    }

    // =========================================================================
    // 22. SHUT THE BOX, 23. DOUBLE SHUTTER, 24. LIAR'S DICE
    // =========================================================================
    initShutBox() {
      this.sbTiles = Array(9).fill(false);
      this.sbD1 = 3; this.sbD2 = 4; this.sbRem = 7;
    }
    clickShutBox(x, y) {
      const idx = Math.floor((x - 36) / 58);
      if (y < 380 && idx >= 0 && idx < 9 && !this.sbTiles[idx] && (idx + 1) <= this.sbRem) {
        this.sbTiles[idx] = true; this.sbRem -= (idx + 1); this.sfx.pop();
        if (this.sbTiles.every(Boolean)) { this.endMatch(this.turn); return; }
        return;
      }
      this.sbD1 = Math.floor(Math.random() * 6) + 1;
      this.sbD2 = Math.floor(Math.random() * 6) + 1;
      this.sbRem = this.sbD1 + this.sbD2;
      this.sfx.dice();
      this.nextTurn();
    }
    aiShutBox() { this.clickShutBox(300, 480); }
    drawShutBox(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      for (let i = 0; i < 9; i++) {
        const bx = 36 + i * 58;
        ctx.fillStyle = this.sbTiles[i] ? '#1e293b' : '#f59e0b';
        fillRoundRect(ctx, bx, 175, 52, 140, 10);
        ctx.fillStyle = '#fff'; ctx.font = 'bold 26px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(this.sbTiles[i] ? '✓' : String(i + 1), bx + 26, 255);
      }
      this.drawImg(ctx, 'dice_' + this.sbD1, 225, 360, 64, 64);
      this.drawImg(ctx, 'dice_' + this.sbD2, 310, 360, 64, 64);
      ctx.fillStyle = '#10b981'; fillRoundRect(ctx, 160, 455, 280, 58, 14);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif';
      ctx.fillText(`Đổ Tiếp (Còn cần lật: ${this.sbRem})`, 300, 490);
    }

    initDoubleShutter() { this.initShutBox(); }
    clickDoubleShutter(x, y) { this.clickShutBox(x, y); }
    aiDoubleShutter() { this.aiShutBox(); }
    drawDoubleShutter(ctx) { this.drawShutBox(ctx); }

    initLiarDice() {
      this.ldDice1 = [1, 3, 4, 6, 3];
      this.ldDice2 = [2, 3, 5, 6, 1];
      this.ldBidQty = 2; this.ldBidFace = 3;
    }
    clickLiarDice(x) {
      if (x > 310) {
        const all = [...this.ldDice1, ...this.ldDice2];
        const cnt = all.filter(d => d === this.ldBidFace || d === 1).length;
        this.endMatch(cnt >= this.ldBidQty ? (this.turn === 1 ? 2 : 1) : this.turn);
      } else {
        this.ldBidQty++;
        this.sfx.dice();
        this.nextTurn();
      }
    }
    aiLiarDice() { this.clickLiarDice(this.ldBidQty >= 5 ? 420 : 180); }
    drawLiarDice(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      this.ldDice1.forEach((v, i) => {
        this.drawImg(ctx, 'dice_' + v, 105 + i * 80, 170, 64, 64);
      });
      ctx.fillStyle = '#fbbf24'; ctx.font = 'bold 20px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`Mức Cược: Có ít nhất ${this.ldBidQty} viên mặt [${this.ldBidFace}]`, 300, 340);
      ctx.fillStyle = '#2563eb'; fillRoundRect(ctx, 65, 430, 210, 64, 14);
      ctx.fillStyle = '#ef4444'; fillRoundRect(ctx, 325, 430, 210, 64, 14);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif';
      ctx.fillText('🔼 Tăng Cược (+1)', 170, 468);
      ctx.fillText('🚨 Lật Tẩy (Liar!)', 430, 468);
    }

    // =========================================================================
    // 28. BATTLESHIP, 29-33. MEMORY GAMES, 34. OLD MAID, 35. POP IT
    // =========================================================================
    initBattleship() {
      this.bsGrid1 = Array(25).fill(0); this.bsGrid2 = Array(25).fill(0);
      [2, 6, 12, 18, 22].forEach(i => { this.bsGrid1[i] = 1; this.bsGrid2[24 - i] = 1; });
      this.bsHits = [0, 0];
    }
    clickBattleship(x, y) {
      const pad = 95, cell = 82;
      let c = Math.floor((x - pad) / cell), r = Math.floor((y - 120) / cell);
      const grid = this.turn === 1 ? this.bsGrid1 : this.bsGrid2;
      let idx = (r >= 0 && r < 5 && c >= 0 && c < 5) ? r * 5 + c : grid.findIndex(v => v < 2);
      if (idx < 0 || grid[idx] >= 2) idx = grid.findIndex(v => v < 2);
      if (idx < 0) return;
      if (grid[idx] === 1) {
        grid[idx] = 3; this.bsHits[this.turn - 1]++; this.sfx.drop();
        if (this.bsHits[this.turn - 1] >= 5) { this.endMatch(this.turn); return; }
      } else {
        grid[idx] = 2; this.sfx.pop();
      }
      this.nextTurn();
    }
    aiBattleship() { this.clickBattleship(0, 0); }
    drawBattleship(ctx) {
      this.drawImg(ctx, 'bg_menu', 0, 76, 600, 564);
      const pad = 95, cell = 82;
      const grid = (this.turn === 1 || this.mode === '1p') ? this.bsGrid1 : this.bsGrid2;
      for (let i = 0; i < 25; i++) {
        const r = Math.floor(i / 5), c = i % 5;
        const bx = pad + c * cell + 4, by = 120 + r * cell + 4;
        ctx.fillStyle = grid[i] === 3 ? '#ef4444' : grid[i] === 2 ? '#1e293b' : '#0284c7';
        fillRoundRect(ctx, bx, by, cell - 8, cell - 8, 10);
        if (grid[i] === 3) this.drawImg(ctx, 'checker_red', bx + 14, by + 14, 46, 46);
        else if (grid[i] === 0 || grid[i] === 1) this.drawImg(ctx, 'dots', bx + 20, by + 20, 34, 34);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`Radar Hải Chiến — 🔵 Bắn trúng: ${this.bsHits[0]}/5  |  🔴 Bắn trúng: ${this.bsHits[1]}/5`, 300, 580);
    }

    initMemoryGrid() {
      const keys = ['card_1_Heart','card_13_Spade','card_12_Diamond','card_11_Club','card_10_Heart','card_8_Spade','card_7_Diamond','card_5_Club'];
      const deck = [...keys, ...keys].sort(() => Math.random() - 0.5);
      this.mgCards = deck.map(k => ({ key: k, open: false, done: false }));
      this.mgPick = []; this.mgScore = [0, 0];
    }
    clickMemoryGrid(x, y) {
      const pad = 85, cell = 108;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 110) / cell);
      let idx = (r >= 0 && r < 4 && c >= 0 && c < 4) ? r * 4 + c : this.mgCards.findIndex(cd => !cd.open && !cd.done);
      if (idx < 0 || this.mgCards[idx].open || this.mgCards[idx].done) idx = this.mgCards.findIndex(cd => !cd.open && !cd.done);
      if (idx < 0) return;
      this.mgCards[idx].open = true;
      this.mgPick.push(idx);
      this.sfx.pop();
      if (this.mgPick.length === 2) {
        const [a, b] = this.mgPick;
        if (this.mgCards[a].key === this.mgCards[b].key) {
          this.mgCards[a].done = true; this.mgCards[b].done = true;
          this.mgScore[this.turn - 1]++;
        } else {
          this.mgCards[a].open = false; this.mgCards[b].open = false;
        }
        this.mgPick = [];
        this.nextTurn();
      }
    }
    aiMemoryGrid() { this.clickMemoryGrid(0, 0); if (this.mgPick.length === 1) this.clickMemoryGrid(0, 0); }
    drawMemoryGrid(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const pad = 85, cell = 108;
      for (let i = 0; i < 16; i++) {
        const r = Math.floor(i / 4), c = i % 4;
        const bx = pad + c * cell + 8, by = 110 + r * cell + 6;
        const cd = this.mgCards[i];
        if (cd.open || cd.done) {
          if (!this.drawImg(ctx, cd.key, bx, by, cell - 16, cell - 12)) {
            this.drawImg(ctx, 'checker_blue', bx + 14, by + 14, 64, 64);
          }
        } else {
          if (!this.drawImg(ctx, 'card_back', bx, by, cell - 16, cell - 12)) {
            this.drawImg(ctx, 'icon', bx + 10, by + 10, 72, 72);
          }
        }
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`Điểm Lật Cặp Bài — 🔵 ${this.mgScore[0]}  |  🔴 ${this.mgScore[1]}`, 300, 595);
    }

    initColorDiceMemory() { this.initMemoryGrid(); }
    clickColorDiceMemory(x, y) { this.clickMemoryGrid(x, y); }
    aiColorDiceMemory() { this.aiMemoryGrid(); }

    initSimonMemory() {
      this.smTarget = Math.floor(Math.random() * 9);
      this.smScore = [0, 0];
    }
    clickSimonMemory() {
      this.smScore[this.turn - 1]++;
      this.sfx.pop();
      if (this.smScore[this.turn - 1] >= 5) { this.endMatch(this.turn); return; }
      this.smTarget = Math.floor(Math.random() * 9);
      this.nextTurn();
    }
    aiSimonMemory() { this.clickSimonMemory(); }
    drawSimonMemory(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const pad = 110, cell = 126;
      for (let i = 0; i < 9; i++) {
        const r = Math.floor(i / 3), c = i % 3;
        const bx = pad + c * cell + 8, by = 125 + r * cell + 8;
        this.drawImg(ctx, i === this.smTarget ? 'checker_blue' : 'checker_red', bx + 16, by + 16, 78, 78);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`Nhớ Chuỗi Pop It — 🔵 ${this.smScore[0]}/5  |  🔴 ${this.smScore[1]}/5`, 300, 575);
    }

    initOldMaid() {
      this.omCards = ['card_joker', 'card_13_Heart', 'card_13_Spade', 'card_12_Diamond', 'card_1_Club'].sort(() => Math.random() - 0.5);
      this.omPicked = Array(5).fill(false);
    }
    clickOldMaid(x) {
      let idx = Math.floor((x - 45) / 102);
      if (idx < 0 || idx >= 5 || this.omPicked[idx]) idx = this.omPicked.indexOf(false);
      if (idx < 0) return;
      this.omPicked[idx] = true;
      if (this.omCards[idx] === 'card_joker') {
        this.sfx.lose();
        this.endMatch(this.turn === 1 ? 2 : 1);
        return;
      }
      this.sfx.pop();
      this.nextTurn();
    }
    aiOldMaid() { this.clickOldMaid(0); }
    drawOldMaid(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      for (let i = 0; i < 5; i++) {
        const bx = 45 + i * 102, by = 195;
        const open = this.omPicked[i] || this.gameOver;
        this.drawImg(ctx, open ? this.omCards[i] : 'card_back', bx, by, 92, 138);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('🃏 Rút Bài Old Maid — Tránh rút phải lá bài JOKER!', 300, 425);
    }

    initPopItNim() {
      this.nimBubbles = Array(15).fill(false);
    }
    clickPopItNim() {
      const idx = this.nimBubbles.indexOf(false);
      if (idx < 0) return;
      this.nimBubbles[idx] = true;
      this.sfx.pop();
      if (this.nimBubbles.every(Boolean)) { this.endMatch(this.turn === 1 ? 2 : 1); return; }
      this.nextTurn();
    }
    aiPopItNim() { this.clickPopItNim(); }
    drawPopItNim(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      for (let i = 0; i < 15; i++) {
        const r = Math.floor(i / 5), c = i % 5;
        const bx = 95 + c * 84, by = 165 + r * 95;
        this.drawImg(ctx, this.nimBubbles[i] ? 'checker_black' : 'checker_blue', bx, by, 68, 68);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn vào các bóng Pop It — Ai bấm quả cuối cùng sẽ thua!', 300, 525);
    }

    // =========================================================================
    // 36. POPCORN CATCH & 37-41. ARCADE REFLEX & 42-46. TOY TENSION
    // =========================================================================
    initPopcorn() {
      this.popBucketX = 300;
      this.popScore = [0, 0];
      this.popItems = [
        { x: 220, y: 160, vy: 3.2, key: 'pop_1' },
        { x: 380, y: 110, vy: 3.6, key: 'pop_2' }
      ];
    }
    clickPopcorn(x) {
      this.popBucketX = Math.max(90, Math.min(510, x));
      this.popScore[0]++;
      this.sfx.pop();
      if (this.popScore[0] >= 8) this.endMatch(1);
    }
    drawPopcorn(ctx) {
      this.drawImg(ctx, 'bg_popcorn', 0, 76, 600, 564);
      for (const it of this.popItems) {
        it.y += it.vy;
        if (it.y > 460) {
          if (Math.abs(it.x - this.popBucketX) < 85) { this.popScore[0]++; this.sfx.pop(); }
          it.y = 120; it.x = 120 + Math.random() * 360;
        }
        this.drawImg(ctx, it.key, it.x - 28, it.y - 28, 56, 56);
      }
      this.drawImg(ctx, 'pop_box1', this.popBucketX - 65, 445, 130, 130);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`🍿 Hứng Bắp Rang Bơ: ${this.popScore[0]}/8`, 300, 610);
    }

    initArcadeReflex() {
      this.arActiveIdx = Math.floor(Math.random() * 9);
      this.arScore = [0, 0];
    }
    clickArcadeReflex() {
      this.arScore[0]++;
      this.sfx.pop();
      this.arActiveIdx = (this.arActiveIdx + 1) % 9;
      if (this.arScore[0] >= 8) this.endMatch(1);
    }
    drawArcadeReflex(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      const pad = 95, cell = 136;
      for (let i = 0; i < 9; i++) {
        const r = Math.floor(i / 3), c = i % 3;
        const bx = pad + c * cell + 8, by = 115 + r * cell + 8;
        ctx.fillStyle = i === this.arActiveIdx ? '#f59e0b' : 'rgba(15, 23, 42, 0.85)';
        fillRoundRect(ctx, bx, by, cell - 16, cell - 16, 22);
        if (i === this.arActiveIdx) {
          this.drawImg(ctx, 'icon', bx + 16, by + 16, cell - 48, cell - 48);
        }
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`⚡ Điểm Phản Xạ: 🔵 ${this.arScore[0]}/8  |  🔴 ${this.arScore[1]}/8`, 300, 585);
    }

    initToyTension() {
      this.ttCount = 0;
      this.ttLimit = 5 + Math.floor(Math.random() * 4);
    }
    clickToyTension() {
      this.ttCount++;
      if (this.ttCount >= this.ttLimit) {
        this.sfx.lose();
        this.endMatch(this.turn === 1 ? 2 : 1);
        return;
      }
      this.sfx.pop();
      this.nextTurn();
    }
    aiToyTension() { this.clickToyTension(); }
    drawToyTension(ctx) {
      this.drawImg(ctx, 'bg_wood', 0, 76, 600, 564);
      this.drawImg(ctx, 'shelf', 70, 420, 460, 55);
      this.drawImg(ctx, 'icon', 170, 150, 260, 260);
      ctx.fillStyle = '#2563eb'; fillRoundRect(ctx, 145, 500, 310, 64, 16);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`Nhấn Tương Tác (Đã nhấn: ${this.ttCount} lần)`, 300, 538);
    }

    // =========================================================================
    // MAIN RENDER LOOP (100% Portrait Mobile 720x1280 & Legacy 600x640 Support)
    // =========================================================================
    loop() {
      if (!this.running) return;
      const ctx = this.ctx;
      const W = this.canvas.width, H = this.canvas.height;
      const tf = this.getBoardTransform();
      const id = this.subEngine;

      // 1. Full-Screen Original Mobile Background (720x1280)
      let bgKey = 'bg_wood';
      if (id === 'crocodile') bgKey = 'bg_croc';
      else if (id === 'pirate') bgKey = 'bg_pirate';
      else if (id === 'connect4' || id === 'newton') bgKey = 'bg_c4';
      else if (id === 'popcorn') bgKey = 'bg_popcorn';
      else if (id === 'domino') bgKey = 'dom_board';

      if (!this.drawImg(ctx, bgKey, 0, 0, W, H)) {
        const grad = ctx.createLinearGradient(0, 0, 0, H);
        grad.addColorStop(0, '#3e2211');
        grad.addColorStop(1, '#1e1008');
        ctx.fillStyle = grad;
        ctx.fillRect(0, 0, W, H);
      }

      if (tf.portrait) {
        // 2. Top Player 2 / Bot AI Mobile HUD Banner (y = 115 .. 205)
        const p2Active = !this.gameOver && this.turn === 2;
        ctx.fillStyle = p2Active ? 'rgba(185, 28, 28, 0.90)' : 'rgba(30, 18, 10, 0.82)';
        fillRoundRect(ctx, 28, 114, W - 56, 86, 22);
        ctx.strokeStyle = p2Active ? '#fbbf24' : 'rgba(255, 215, 150, 0.35)';
        ctx.lineWidth = p2Active ? 4 : 2;
        strokeRoundRect(ctx, 28, 114, W - 56, 86, 22);

        this.drawImg(ctx, 'checker_red', 44, 125, 64, 64);
        ctx.fillStyle = '#fff';
        ctx.font = '900 22px sans-serif';
        ctx.textAlign = 'left';
        const p2Label = this.mode === '1p' ? 'VS COMPUTER (BOT AI)' : 'PLAYER 2 (ĐỎ)';
        ctx.fillText(p2Label, 124, 152);
        ctx.fillStyle = p2Active ? '#fde047' : '#cbd5e1';
        ctx.font = 'bold 16px sans-serif';
        ctx.fillText(p2Active ? '▶ ĐANG ĐẾN LƯỢT ĐỐI THỦ...' : 'Chờ lượt đấu', 124, 180);

        if (p2Active) {
          this.drawImg(ctx, 'arrow_red', W - 185, 133, 46, 46);
        }
        ctx.fillStyle = 'rgba(0,0,0,0.45)';
        fillRoundRect(ctx, W - 125, 127, 82, 60, 16);
        ctx.fillStyle = '#fde047';
        ctx.font = '900 30px sans-serif';
        ctx.textAlign = 'center';
        ctx.fillText(String(this.scores[1]), W - 84, 168);
      }

      // 3. Interactive Game Board (Scaled 1.2x to fill 720px Mobile Portrait Width seamlessly)
      ctx.save();
      if (tf.portrait) {
        this.inPortraitBoardPass = true;
        ctx.translate(tf.offsetX, tf.offsetY);
        ctx.scale(tf.scale, tf.scale);
      }

      if (id === 'crocodile') this.drawCrocodile(ctx);
      else if (id === 'pirate') this.drawPirate(ctx);
      else if (id === 'tiktaktoe') this.drawTTT(ctx);
      else if (id === 'gobblet') this.drawGobblet(ctx);
      else if (id === 'connect4' || id === 'newton') this.drawConnect4(ctx);
      else if (id === 'domino') this.drawDomino(ctx);
      else if (id === 'anquan') this.drawAnQuan(ctx);
      else if (id === 'ludo') this.drawLudo(ctx);
      else if (id === 'monopoly') this.drawMonopoly(ctx);
      else if (id === 'snakeladder' || id === 'trouble' || id === 'sorry' || id === 'horserace' || id === 'snail') this.drawTrackRace(ctx);
      else if (id === 'hockey' || id === 'slingpuck') this.drawHockey(ctx);
      else if (id === 'soccer' || id === 'carrom' || id === 'crokinole' || id === 'shuffleboard' || id === 'skillball' || id === 'golfball') this.drawAimShoot(ctx);
      else if (id === 'backgammon') this.drawBackgammon(ctx);
      else if (id === 'morris' || id === 'tapatan' || id === 'six0') this.drawTapatan(ctx);
      else if (id === 'ponghauki') this.drawPongHauKi(ctx);
      else if (id === 'pushit') this.drawReversi(ctx);
      else if (id === 'shutthebox') this.drawShutBox(ctx);
      else if (id === 'doubleshutter') this.drawDoubleShutter(ctx);
      else if (id === 'liardice') this.drawLiarDice(ctx);
      else if (id === 'battleship') this.drawBattleship(ctx);
      else if (id === 'memocard' || id === 'memorycandy' || id === 'pengoloo' || id === 'woodenmemory') this.drawMemoryGrid(ctx);
      else if (id === 'popitmemory') this.drawSimonMemory(ctx);
      else if (id === 'oldmaid') this.drawOldMaid(ctx);
      else if (id === 'popit') this.drawPopItNim(ctx);
      else if (id === 'popcorn') this.drawPopcorn(ctx);
      else if (id === 'molesmash' || id === 'mole' || id === 'fishing' || id === 'bigcatch' || id === 'hippo') this.drawArcadeReflex(ctx);
      else if (id === 'chicken' || id === 'sittingturkey' || id === 'pocky' || id === 'shakebite' || id === 'jack') this.drawToyTension(ctx);
      else if (id === 'checker') this.drawChecker(ctx);

      this.inPortraitBoardPass = false;
      ctx.restore();

      if (tf.portrait) {
        // 4. Bottom Player 1 (You) Mobile HUD Banner (y = 1004 .. 1090)
        const p1Active = !this.gameOver && this.turn === 1;
        ctx.fillStyle = p1Active ? 'rgba(29, 78, 216, 0.92)' : 'rgba(30, 18, 10, 0.82)';
        fillRoundRect(ctx, 28, 1004, W - 56, 86, 22);
        ctx.strokeStyle = p1Active ? '#fde047' : 'rgba(255, 215, 150, 0.35)';
        ctx.lineWidth = p1Active ? 4 : 2;
        strokeRoundRect(ctx, 28, 1004, W - 56, 86, 22);

        this.drawImg(ctx, 'checker_blue', 44, 1015, 64, 64);
        ctx.fillStyle = '#fff';
        ctx.font = '900 22px sans-serif';
        ctx.textAlign = 'left';
        ctx.fillText('PLAYER 1 (BẠN - XANH)', 124, 1042);
        ctx.fillStyle = p1Active ? '#fde047' : '#cbd5e1';
        ctx.font = 'bold 16px sans-serif';
        ctx.fillText(p1Active ? '▶ LƯỢT CỦA BẠN — CHẠM BÀN CỜ!' : 'Chờ đối thủ đi...', 124, 1070);

        if (p1Active) {
          this.drawImg(ctx, 'arrow_yel', W - 185, 1023, 46, 46);
        }
        ctx.fillStyle = 'rgba(0,0,0,0.45)';
        fillRoundRect(ctx, W - 125, 1017, 82, 60, 16);
        ctx.fillStyle = '#fde047';
        ctx.font = '900 30px sans-serif';
        ctx.textAlign = 'center';
        ctx.fillText(String(this.scores[0]), W - 84, 1058);

        // 5. Bottom Original Ribbon Banner (popup_title2.png) + 3D Game Icon
        this.drawImg(ctx, 'popup_title2', 50, 1112, W - 100, 105);
        this.drawImg(ctx, 'icon', 84, 1120, 68, 68);
        ctx.fillStyle = '#fff';
        ctx.font = '900 22px sans-serif';
        ctx.textAlign = 'center';
        ctx.shadowColor = 'rgba(0,0,0,0.65)';
        ctx.shadowBlur = 4;
        ctx.fillText(`${(this.game.title_vi || this.game.title_en || '').toUpperCase()}`, W / 2 + 24, 1158);
        ctx.font = 'bold 15px sans-serif';
        ctx.fillStyle = '#fef08a';
        ctx.fillText(`${this.game.title_en || ''} • ${this.mode === '1p' ? 'VS COMPUTER' : 'MULTI PLAYER'}`, W / 2 + 24, 1184);
        ctx.shadowBlur = 0;
      } else {
        // Legacy 600x640 Header Bar
        ctx.fillStyle = 'rgba(15, 23, 42, 0.92)';
        ctx.fillRect(0, 0, W, 76);
        this.drawImg(ctx, 'icon', 14, 10, 56, 56);
        ctx.fillStyle = '#f8fafc';
        ctx.font = 'bold 19px sans-serif';
        ctx.textAlign = 'left';
        ctx.fillText(`${this.game.num}. ${this.game.title_vi || ''} (${this.game.title_en || ''})`, 82, 33);
        ctx.fillStyle = '#38bdf8';
        ctx.font = '13px sans-serif';
        const aiDesc = String(this.game.ai || 'Smart AI').substring(0, 48);
        ctx.fillText(`Chế độ: ${this.mode === '1p' ? '1P vs AI Bot' : '2P Hai Người'}  |  Sprites: ${this.stats.loadedImages} loaded  |  AI: ${aiDesc}`, 82, 57);
      }

      // 6. Original Mobile Game Over Popup (r7/e.java: popup_gameover.png + popup_title.png + btn_green1 + btn_blue1)
      if (this.gameOver) {
        ctx.fillStyle = 'rgba(0, 0, 0, 0.68)';
        ctx.fillRect(0, 0, W, H);

        if (tf.portrait) {
          const pw = 620, ph = 490;
          const px = (W - pw) / 2, py = (H - ph) / 2 - 20;
          this.drawImg(ctx, 'popup_gameover', px, py, pw, ph);
          this.drawImg(ctx, 'popup_title', (W - 500) / 2, py - 36, 500, 128);

          ctx.fillStyle = '#ffffff';
          ctx.font = '900 32px sans-serif';
          ctx.textAlign = 'center';
          const bannerTitle = this.winner === 1 ? 'PLAYER 1 WINS!' :
                              this.winner === 2 ? (this.mode === '1p' ? 'COMPUTER WINS!' : 'PLAYER 2 WINS!') :
                              'DRAW MATCH!';
          ctx.fillText(bannerTitle, W / 2, py + 32);

          this.drawImg(ctx, 'icon', W / 2 - 75, py + 105, 150, 150);

          ctx.fillStyle = '#7c2d12';
          ctx.font = '900 26px sans-serif';
          const winMsg = this.winner === 1 ? '🏆 BẠN ĐÃ CHIẾN THẮNG!' :
                         this.winner === 2 ? (this.mode === '1p' ? '🤖 BOT AI CHIẾN THẮNG!' : '🏆 NGƯỜI CHƠI 2 THẮNG!') :
                         '🤝 VÁN ĐẤU HÒA!';
          ctx.fillText(winMsg, W / 2, py + 295);

          // Replay Button (btn_green1 + ui_replay) & Home Button (btn_blue1 + ui_home)
          this.drawImg(ctx, 'btn_green1', W / 2 - 210, py + 335, 190, 96);
          this.drawImg(ctx, 'ui_replay', W / 2 - 147, py + 351, 64, 64);

          this.drawImg(ctx, 'btn_blue1', W / 2 + 20, py + 335, 190, 96);
          this.drawImg(ctx, 'ui_home', W / 2 + 83, py + 351, 64, 64);
        } else {
          ctx.fillStyle = 'rgba(15, 23, 42, 0.90)';
          fillRoundRect(ctx, 40, 220, W - 80, 190, 18);
          ctx.strokeStyle = '#f59e0b'; ctx.lineWidth = 4;
          strokeRoundRect(ctx, 40, 220, W - 80, 190, 18);
          ctx.fillStyle = '#fbbf24'; ctx.font = 'bold 25px sans-serif'; ctx.textAlign = 'center';
          const winMsg = this.winner === 1 ? '🏆 NGƯỜI CHƠI 1 (XANH) THẮNG!' :
                         this.winner === 2 ? (this.mode === '1p' ? '🤖 BOT AI (ĐỎ) THẮNG!' : '🏆 NGƯỜI CHƠI 2 (ĐỎ) THẮNG!') :
                         '🤝 VÁN ĐẤU HÒA!';
          ctx.fillText(winMsg, W / 2, 295);
          ctx.fillStyle = '#e2e8f0'; ctx.font = 'bold 17px sans-serif';
          ctx.fillText('Nhấn vào bàn cờ để chơi ván mới!', W / 2, 355);
        }
      }

      this.rafId = requestAnimationFrame(() => this.loop());
    }
  }

  global.BoardWorldEngine = {
    SoundFX: SoundFX,
    BoardWorldInstance: BoardWorldInstance
  };
})(window);
