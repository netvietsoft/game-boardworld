/**
 * Upgrades boardworld-engine.js and all HTML5 Web Portal & 52 Standalone Game files
 * so every single one of the 52 games has authentic, game-specific interactive mechanics.
 */
const fs = require('fs');
const path = require('path');

const ROOT = 'E:\\Decompiler\\GAME\\OFFLINE\\com.boardworld';
const WEB_HUB = path.join(ROOT, 'WEB-GAME-HTML');
const WEB_APP = path.join(ROOT, 'CONVERT', 'apps', 'web');
const GAMES_TONG_HOP = path.join(ROOT, 'GAMES-TONG-HOP');
const GAMES_COL = path.join(ROOT, 'CONVERT', 'Games-Collection');

const engineJs = `/**
 * Board World v1.65 — Unified HTML5 Canvas & WebAudio Multi-Game Engine
 * Supports all 52 Reconstructed Board & Mini-Games (1P vs AI Bot & 2P Pass-and-Play)
 */
(function (global) {
  'use strict';

  function fillRoundRect(ctx, x, y, w, h, r) {
    const rad = Math.min(r || 12, w / 2, h / 2);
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

  class SoundFX {
    constructor(basePath) {
      this.basePath = basePath || 'assets/sounds/';
      this.enabled = true;
      this.ctx = null;
    }
    initCtx() {
      if (!this.ctx && (window.AudioContext || window.webkitAudioContext)) {
        this.ctx = new (window.AudioContext || window.webkitAudioContext)();
      }
      if (this.ctx && this.ctx.state === 'suspended') {
        this.ctx.resume();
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
    pop() { this.playTone(520, 0.09, 'triangle', 0.22); }
    drop() { this.playTone(300, 0.14, 'sine', 0.25); }
    dice() {
      this.playTone(640, 0.06, 'square', 0.12);
      setTimeout(() => this.playTone(780, 0.07, 'square', 0.12), 70);
    }
    win() {
      [523, 659, 784, 1046].forEach((f, i) => setTimeout(() => this.playTone(f, 0.18, 'triangle', 0.25), i * 110));
    }
    lose() {
      [392, 349, 311, 261].forEach((f, i) => setTimeout(() => this.playTone(f, 0.22, 'sawtooth', 0.2), i * 130));
    }
  }

  class BoardWorldInstance {
    constructor(canvas, gameMeta, options) {
      this.canvas = canvas;
      this.ctx = canvas.getContext('2d');
      this.game = Object.assign({}, gameMeta || {});
      this.game.ai = this.game.ai || this.game.ai_algorithm || 'Smart Heuristic AI';
      this.game.rules = this.game.rules || this.game.rules_vi || '';
      this.game.num = this.game.num || this.game.number || '01';
      this.mode = (options && options.mode) || '1p';
      this.sfx = (options && options.sfx) || new SoundFX(options && options.soundBase);
      this.onStatus = (options && options.onStatus) || function () {};
      this.onScore = (options && options.onScore) || function () {};
      this.running = true;
      this.turn = 1;
      this.scores = [0, 0];
      this.gameOver = false;
      this.winner = 0;
      this.aiTimer = null;
      this.rafId = null;

      this.iconImg = new Image();
      if (options && options.iconUrl) {
        this.iconImg.src = options.iconUrl;
      }

      this.subEngine = this.resolveSubEngine(this.game.id, this.game.engine);
      this.bindEvents();
      this.reset();
      this.loop();
    }

    resolveSubEngine(id, fallbackEngine) {
      if (id === 'checker') return 'checker';
      if (id === 'battleship') return 'battleship';
      if (id === 'molesmash' || id === 'mole' || id === 'fishing' || id === 'bigcatch' || id === 'hippo' || id === 'popcorn') return 'arcade_reflex';
      if (id === 'popit') return 'popit_nim';
      if (id === 'liardice') return 'liardice';
      if (id === 'doubleshutter') return 'doubleshutter';
      if (id === 'oldmaid') return 'oldmaid';
      if (id === 'popitmemory') return 'simon_memory';
      if (id === 'ponghauki') return 'ponghauki';
      if (id === 'carrom' || id === 'crokinole' || id === 'shuffleboard' || id === 'skillball' || id === 'golfball') return 'aim_shoot';
      return fallbackEngine || 'grid_ttt';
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
      const eng = this.subEngine;

      if (eng === 'grid_ttt') this.initTTT();
      else if (eng === 'connect4') this.initConnect4();
      else if (eng === 'gobblet') this.initGobblet();
      else if (eng === 'reversi') this.initReversi();
      else if (eng === 'checker') this.initChecker();
      else if (eng === 'anquan') this.initAnQuan();
      else if (eng === 'domino') this.initDomino();
      else if (eng === 'graph_mill') this.initGraphMill();
      else if (eng === 'ponghauki') this.initPongHauKi();
      else if (eng === 'dice_race') this.initDiceRace();
      else if (eng === 'shut_box') this.initShutBox();
      else if (eng === 'doubleshutter') this.initDoubleShutter();
      else if (eng === 'liardice') this.initLiarDice();
      else if (eng === 'press_luck') this.initPressLuck();
      else if (eng === 'popit_nim') this.initPopItNim();
      else if (eng === 'physics_sports') this.initPhysicsSports();
      else if (eng === 'aim_shoot') this.initAimShoot();
      else if (eng === 'battleship') this.initBattleship();
      else if (eng === 'arcade_reflex') this.initArcadeReflex();
      else if (eng === 'oldmaid') this.initOldMaid();
      else if (eng === 'simon_memory') this.initSimonMemory();
      else this.initMemoryGrid();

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
      this.turn = this.turn === 1 ? 2 : 1;
      this.updateHUD();
      if (this.turn === 2 && this.mode === '1p') {
        this.aiTimer = setTimeout(() => {
          if (!this.gameOver && this.running && this.turn === 2) {
            this.runAITurn();
          }
        }, 420);
      }
    }

    bindEvents() {
      const getPos = (e) => {
        const rect = this.canvas.getBoundingClientRect();
        const w = rect.width || this.canvas.width || 600;
        const h = rect.height || this.canvas.height || 640;
        return {
          x: (e.clientX - rect.left) * (this.canvas.width / w),
          y: (e.clientY - rect.top) * (this.canvas.height / h)
        };
      };
      this.canvas.onpointerdown = (e) => {
        const pos = getPos(e);
        if (this.gameOver) {
          this.reset();
          return;
        }
        const realtime = (this.subEngine === 'physics_sports' || this.subEngine === 'arcade_reflex');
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
      const eng = this.subEngine;
      if (eng === 'grid_ttt') this.clickTTT(x, y);
      else if (eng === 'connect4') this.clickConnect4(x, y);
      else if (eng === 'gobblet') this.clickGobblet(x, y);
      else if (eng === 'reversi') this.clickReversi(x, y);
      else if (eng === 'checker') this.clickChecker(x, y);
      else if (eng === 'anquan') this.clickAnQuan(x, y);
      else if (eng === 'domino') this.clickDomino(x, y);
      else if (eng === 'graph_mill') this.clickGraphMill(x, y);
      else if (eng === 'ponghauki') this.clickPongHauKi(x, y);
      else if (eng === 'dice_race') this.clickDiceRace(x, y);
      else if (eng === 'shut_box') this.clickShutBox(x, y);
      else if (eng === 'doubleshutter') this.clickDoubleShutter(x, y);
      else if (eng === 'liardice') this.clickLiarDice(x, y);
      else if (eng === 'press_luck') this.clickPressLuck(x, y);
      else if (eng === 'popit_nim') this.clickPopItNim(x, y);
      else if (eng === 'physics_sports') this.downPhysicsSports(x, y);
      else if (eng === 'aim_shoot') this.clickAimShoot(x, y);
      else if (eng === 'battleship') this.clickBattleship(x, y);
      else if (eng === 'arcade_reflex') this.clickArcadeReflex(x, y);
      else if (eng === 'oldmaid') this.clickOldMaid(x, y);
      else if (eng === 'simon_memory') this.clickSimonMemory(x, y);
      else this.clickMemoryGrid(x, y);
    }

    handlePointerMove(x, y) {
      if (this.subEngine === 'physics_sports') this.movePhysicsSports(x, y);
    }

    handlePointerUp(x, y) {
      if (this.subEngine === 'physics_sports') this.upPhysicsSports(x, y);
    }

    runAITurn() {
      const eng = this.subEngine;
      if (eng === 'grid_ttt') this.aiTTT();
      else if (eng === 'connect4') this.aiConnect4();
      else if (eng === 'gobblet') this.aiGobblet();
      else if (eng === 'reversi') this.aiReversi();
      else if (eng === 'checker') this.aiChecker();
      else if (eng === 'anquan') this.aiAnQuan();
      else if (eng === 'domino') this.aiDomino();
      else if (eng === 'graph_mill') this.aiGraphMill();
      else if (eng === 'ponghauki') this.aiPongHauKi();
      else if (eng === 'dice_race') this.aiDiceRace();
      else if (eng === 'shut_box') this.aiShutBox();
      else if (eng === 'doubleshutter') this.aiDoubleShutter();
      else if (eng === 'liardice') this.aiLiarDice();
      else if (eng === 'press_luck') this.aiPressLuck();
      else if (eng === 'popit_nim') this.aiPopItNim();
      else if (eng === 'aim_shoot') this.aiAimShoot();
      else if (eng === 'battleship') this.aiBattleship();
      else if (eng === 'oldmaid') this.aiOldMaid();
      else if (eng === 'simon_memory') this.aiSimonMemory();
      else if (eng === 'memory_grid') this.aiMemoryGrid();
    }

    // 1. TIC-TAC-TOE (3x3, 5x5, 7x7) / TAPATAN
    initTTT() {
      this.gridSize = this.tttCustomSize || (this.game.id === 'tiktaktoe' ? 5 : 3);
      this.winLen = this.gridSize >= 5 ? 4 : 3;
      this.board = Array(this.gridSize * this.gridSize).fill(0);
    }
    clickTTT(x, y) {
      if (this.game.id === 'tiktaktoe' && y > 560) {
        const sizes = [3, 5, 7];
        const bIdx = Math.floor((x - 90) / 145);
        if (bIdx >= 0 && bIdx < 3) {
          this.tttCustomSize = sizes[bIdx];
          this.sfx.pop();
          this.reset();
        }
        return;
      }
      const pad = 75, w = this.canvas.width - pad * 2, cell = w / this.gridSize;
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
      const pad = 75, w = this.canvas.width - pad * 2, cell = w / this.gridSize;
      ctx.fillStyle = '#3e2723';
      ctx.fillRect(pad - 10, 90, w + 20, w + 20);
      ctx.fillStyle = '#d7a86e';
      ctx.fillRect(pad, 100, w, w);
      ctx.strokeStyle = '#5d4037';
      ctx.lineWidth = 4;
      for (let i = 0; i <= this.gridSize; i++) {
        ctx.beginPath();
        ctx.moveTo(pad + i * cell, 100); ctx.lineTo(pad + i * cell, 100 + w);
        ctx.moveTo(pad, 100 + i * cell); ctx.lineTo(pad + w, 100 + i * cell);
        ctx.stroke();
      }
      for (let r = 0; r < this.gridSize; r++) {
        for (let c = 0; c < this.gridSize; c++) {
          const v = this.board[r * this.gridSize + c];
          const cx = pad + (c + 0.5) * cell, cy = 100 + (r + 0.5) * cell, rad = cell * 0.34;
          if (v === 1) {
            ctx.strokeStyle = '#1e88e5'; ctx.lineWidth = Math.max(4, cell * 0.1);
            ctx.beginPath(); ctx.arc(cx, cy, rad, 0, Math.PI * 2); ctx.stroke();
          } else if (v === 2) {
            ctx.strokeStyle = '#e53935'; ctx.lineWidth = Math.max(4, cell * 0.1);
            ctx.beginPath();
            ctx.moveTo(cx - rad, cy - rad); ctx.lineTo(cx + rad, cy + rad);
            ctx.moveTo(cx + rad, cy - rad); ctx.lineTo(cx - rad, cy + rad);
            ctx.stroke();
          }
        }
      }
      if (this.game.id === 'tiktaktoe') {
        const sizes = [3, 5, 7];
        sizes.forEach((sz, idx) => {
          const bx = 90 + idx * 145, by = 568;
          ctx.fillStyle = this.gridSize === sz ? '#2563eb' : '#334155';
          fillRoundRect(ctx, bx, by, 130, 44, 10);
          ctx.fillStyle = '#fff'; ctx.font = 'bold 15px sans-serif'; ctx.textAlign = 'center';
          ctx.fillText('Bàn ' + sz + 'x' + sz, bx + 65, by + 28);
        });
      }
    }

    // 2. CONNECT 4 / NEWTON GRAVITY ENGINE
    initConnect4() {
      this.c4Grid = Array.from({ length: 6 }, () => Array(7).fill(0));
    }
    clickConnect4(x, y) {
      const pad = 45, w = this.canvas.width - pad * 2, cell = w / 7;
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
      const pad = 45, w = this.canvas.width - pad * 2, cell = w / 7, h = cell * 6;
      ctx.fillStyle = this.game.id === 'newton' ? '#4e342e' : '#1565c0';
      fillRoundRect(ctx, pad - 10, 115, w + 20, h + 20, 16);
      for (let r = 0; r < 6; r++) {
        for (let c = 0; c < 7; c++) {
          const cx = pad + (c + 0.5) * cell, cy = 125 + (r + 0.5) * cell;
          const v = this.c4Grid[r][c];
          ctx.fillStyle = v === 1 ? '#38bdf8' : v === 2 ? '#ef4444' : '#0f172a';
          ctx.beginPath(); ctx.arc(cx, cy, cell * 0.39, 0, Math.PI * 2); ctx.fill();
        }
      }
      ctx.fillStyle = '#cbd5e1'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn vào cột bất kỳ (1 - 7) để thả quân xuống', 300, 595);
    }

    // 3. GOBBLET NESTED CUPS ENGINE
    initGobblet() {
      this.gobStacks = Array.from({ length: 9 }, () => []);
      this.gobSelSize = 3;
    }
    clickGobblet(x, y) {
      if (y > 540) {
        const idx = Math.floor((x - 75) / 150) + 1;
        if (idx >= 1 && idx <= 3) { this.gobSelSize = idx; this.sfx.pop(); }
        return;
      }
      const pad = 80, w = this.canvas.width - pad * 2, cell = w / 3;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 100) / cell);
      if (r < 0 || r >= 3 || c < 0 || c >= 3) return;
      const idx = r * 3 + c;
      const st = this.gobStacks[idx];
      const top = st.length ? st[st.length - 1] : null;
      if (top && top.size >= this.gobSelSize) return;
      st.push({ p: this.turn, size: this.gobSelSize });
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
          if (!top || top.size < sz) moves.push({ i, sz });
        }
      }
      if (!moves.length) { this.endMatch(0); return; }
      const m = moves[Math.floor(Math.random() * Math.min(4, moves.length))];
      this.gobStacks[m.i].push({ p: 2, size: m.sz });
      this.sfx.drop();
      const wnr = this.checkGobbletWin();
      if (wnr) { this.endMatch(wnr); return; }
      this.nextTurn();
    }
    drawGobblet(ctx) {
      const pad = 80, w = this.canvas.width - pad * 2, cell = w / 3;
      ctx.fillStyle = '#d7a86e';
      ctx.fillRect(pad, 100, w, w);
      ctx.strokeStyle = '#4e342e'; ctx.lineWidth = 5;
      for (let i = 0; i <= 3; i++) {
        ctx.beginPath();
        ctx.moveTo(pad + i * cell, 100); ctx.lineTo(pad + i * cell, 100 + w);
        ctx.moveTo(pad, 100 + i * cell); ctx.lineTo(pad + w, 100 + i * cell);
        ctx.stroke();
      }
      for (let i = 0; i < 9; i++) {
        const st = this.gobStacks[i];
        if (!st.length) continue;
        const top = st[st.length - 1];
        const r = Math.floor(i / 3), c = i % 3;
        const cx = pad + (c + 0.5) * cell, cy = 100 + (r + 0.5) * cell;
        const rad = top.size === 3 ? cell * 0.38 : top.size === 2 ? cell * 0.27 : cell * 0.17;
        ctx.fillStyle = top.p === 1 ? '#29b6f6' : '#ef5350';
        ctx.beginPath(); ctx.arc(cx, cy, rad, 0, Math.PI * 2); ctx.fill();
        ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.stroke();
      }
      const labels = ['Cốc Nhỏ (S)', 'Cốc Vừa (M)', 'Cốc Lớn (L)'];
      for (let s = 1; s <= 3; s++) {
        const bx = 75 + (s - 1) * 150, by = 555;
        ctx.fillStyle = this.gobSelSize === s ? '#2563eb' : '#334155';
        fillRoundRect(ctx, bx, by, 135, 48, 10);
        ctx.fillStyle = '#fff'; ctx.font = 'bold 15px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(labels[s - 1], bx + 67, by + 30);
      }
    }

    // 4. REVERSI (PUSH IT) ENGINE
    initReversi() {
      this.revGrid = Array.from({ length: 8 }, () => Array(8).fill(0));
      this.revGrid[3][3] = 1; this.revGrid[4][4] = 1;
      this.revGrid[3][4] = 2; this.revGrid[4][3] = 2;
    }
    getReversiFlips(r, c, p) {
      if (this.revGrid[r][c] !== 0) return [];
      const opp = p === 1 ? 2 : 1;
      const flips = [];
      const dirs = [[-1,-1],[-1,0],[-1,1],[0,-1],[0,1],[1,-1],[1,0],[1,1]];
      for (const [dr, dc] of dirs) {
        let nr = r + dr, nc = c + dc;
        const line = [];
        while (nr >= 0 && nr < 8 && nc >= 0 && nc < 8 && this.revGrid[nr][nc] === opp) {
          line.push([nr, nc]);
          nr += dr; nc += dc;
        }
        if (line.length && nr >= 0 && nr < 8 && nc >= 0 && nc < 8 && this.revGrid[nr][nc] === p) {
          flips.push(...line);
        }
      }
      return flips;
    }
    clickReversi(x, y) {
      const pad = 50, w = this.canvas.width - pad * 2, cell = w / 8;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 95) / cell);
      if (r < 0 || r >= 8 || c < 0 || c >= 8) return;
      const flips = this.getReversiFlips(r, c, this.turn);
      if (!flips.length) return;
      this.revGrid[r][c] = this.turn;
      flips.forEach(([fr, fc]) => { this.revGrid[fr][fc] = this.turn; });
      this.sfx.pop();
      this.finishReversiTurn();
    }
    finishReversiTurn() {
      let c1 = 0, c2 = 0, m1 = 0, m2 = 0;
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          if (this.revGrid[r][c] === 1) c1++;
          if (this.revGrid[r][c] === 2) c2++;
          if (this.getReversiFlips(r, c, 1).length) m1++;
          if (this.getReversiFlips(r, c, 2).length) m2++;
        }
      }
      if (m1 === 0 && m2 === 0) {
        this.endMatch(c1 > c2 ? 1 : c2 > c1 ? 2 : 0);
        return;
      }
      const nextP = this.turn === 1 ? 2 : 1;
      if ((nextP === 1 && m1 > 0) || (nextP === 2 && m2 > 0)) {
        this.nextTurn();
      } else if (this.turn === 2 && this.mode === '1p') {
        setTimeout(() => this.aiReversi(), 450);
      }
    }
    aiReversi() {
      let best = null, bestScore = -999;
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          const flips = this.getReversiFlips(r, c, 2);
          if (!flips.length) continue;
          let sc = flips.length;
          if ((r === 0 || r === 7) && (c === 0 || c === 7)) sc += 25;
          if (sc > bestScore) { bestScore = sc; best = { r, c, flips }; }
        }
      }
      if (best) {
        this.revGrid[best.r][best.c] = 2;
        best.flips.forEach(([fr, fc]) => { this.revGrid[fr][fc] = 2; });
        this.sfx.pop();
      }
      this.finishReversiTurn();
    }
    drawReversi(ctx) {
      const pad = 50, w = this.canvas.width - pad * 2, cell = w / 8;
      ctx.fillStyle = '#1b5e20';
      ctx.fillRect(pad, 95, w, w);
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          ctx.strokeStyle = 'rgba(255,255,255,0.18)';
          ctx.strokeRect(pad + c * cell, 95 + r * cell, cell, cell);
          const v = this.revGrid[r][c];
          const cx = pad + (c + 0.5) * cell, cy = 95 + (r + 0.5) * cell;
          if (v !== 0) {
            ctx.fillStyle = v === 1 ? '#29b6f6' : '#ef5350';
            ctx.beginPath(); ctx.arc(cx, cy, cell * 0.38, 0, Math.PI * 2); ctx.fill();
            ctx.strokeStyle = '#fff'; ctx.lineWidth = 2; ctx.stroke();
          } else if (this.getReversiFlips(r, c, this.turn).length > 0) {
            ctx.fillStyle = 'rgba(56, 189, 248, 0.45)';
            ctx.beginPath(); ctx.arc(cx, cy, cell * 0.18, 0, Math.PI * 2); ctx.fill();
          }
        }
      }
    }

    // 4B. DEDICATED INTERNATIONAL CHECKERS / DRAUGHTS ENGINE (52. checker)
    initChecker() {
      this.chkGrid = Array.from({ length: 8 }, () => Array(8).fill(null));
      for (let r = 0; r < 3; r++) {
        for (let c = 0; c < 8; c++) if ((r + c) % 2 === 1) this.chkGrid[r][c] = { p: 2, king: false };
      }
      for (let r = 5; r < 8; r++) {
        for (let c = 0; c < 8; c++) if ((r + c) % 2 === 1) this.chkGrid[r][c] = { p: 1, king: false };
      }
      this.chkSel = null;
    }
    getCheckerMoves(r, c) {
      const piece = this.chkGrid[r][c];
      if (!piece) return [];
      const dirs = [];
      if (piece.p === 1 || piece.king) dirs.push([-1, -1], [-1, 1]);
      if (piece.p === 2 || piece.king) dirs.push([1, -1], [1, 1]);
      const moves = [];
      for (const [dr, dc] of dirs) {
        const nr = r + dr, nc = c + dc;
        if (nr >= 0 && nr < 8 && nc >= 0 && nc < 8) {
          if (!this.chkGrid[nr][nc]) {
            moves.push({ r: nr, c: nc, jump: null });
          } else if (this.chkGrid[nr][nc].p !== piece.p) {
            const jr = r + dr * 2, jc = c + dc * 2;
            if (jr >= 0 && jr < 8 && jc >= 0 && jc < 8 && !this.chkGrid[jr][jc]) {
              moves.push({ r: jr, c: jc, jump: [nr, nc] });
            }
          }
        }
      }
      return moves;
    }
    clickChecker(x, y) {
      const pad = 50, w = this.canvas.width - pad * 2, cell = w / 8;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 95) / cell);
      if (r < 0 || r >= 8 || c < 0 || c >= 8) return;
      const cellPiece = this.chkGrid[r][c];
      if (cellPiece && cellPiece.p === this.turn) {
        this.chkSel = { r, c, moves: this.getCheckerMoves(r, c) };
        this.sfx.pop();
        return;
      }
      if (this.chkSel) {
        const m = this.chkSel.moves.find(mv => mv.r === r && mv.c === c);
        if (m) {
          this.executeCheckerMove(this.chkSel.r, this.chkSel.c, m);
          this.chkSel = null;
        }
      }
    }
    executeCheckerMove(sr, sc, m) {
      const piece = this.chkGrid[sr][sc];
      this.chkGrid[sr][sc] = null;
      this.chkGrid[m.r][m.c] = piece;
      if (m.jump) this.chkGrid[m.jump[0]][m.jump[1]] = null;
      if ((piece.p === 1 && m.r === 0) || (piece.p === 2 && m.r === 7)) piece.king = true;
      this.sfx.drop();
      let c1 = 0, c2 = 0;
      for (let r = 0; r < 8; r++) for (let c = 0; c < 8; c++) {
        if (this.chkGrid[r][c]?.p === 1) c1++;
        if (this.chkGrid[r][c]?.p === 2) c2++;
      }
      if (c1 === 0) { this.endMatch(2); return; }
      if (c2 === 0) { this.endMatch(1); return; }
      this.nextTurn();
    }
    aiChecker() {
      const allMoves = [];
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          if (this.chkGrid[r][c]?.p === 2) {
            this.getCheckerMoves(r, c).forEach(m => allMoves.push({ sr: r, sc: c, m }));
          }
        }
      }
      if (!allMoves.length) { this.endMatch(1); return; }
      const jumps = allMoves.filter(x => x.m.jump);
      const pick = jumps.length ? jumps[0] : allMoves[Math.floor(Math.random() * allMoves.length)];
      this.executeCheckerMove(pick.sr, pick.sc, pick.m);
    }
    drawChecker(ctx) {
      const pad = 50, w = this.canvas.width - pad * 2, cell = w / 8;
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          ctx.fillStyle = (r + c) % 2 === 0 ? '#f5deb3' : '#5d4037';
          ctx.fillRect(pad + c * cell, 95 + r * cell, cell, cell);
          const p = this.chkGrid[r][c];
          const cx = pad + (c + 0.5) * cell, cy = 95 + (r + 0.5) * cell;
          if (p) {
            ctx.fillStyle = p.p === 1 ? '#29b6f6' : '#ef5350';
            ctx.beginPath(); ctx.arc(cx, cy, cell * 0.38, 0, Math.PI * 2); ctx.fill();
            ctx.strokeStyle = (this.chkSel && this.chkSel.r === r && this.chkSel.c === c) ? '#facc15' : '#fff';
            ctx.lineWidth = 3; ctx.stroke();
            if (p.king) {
              ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
              ctx.fillText('👑', cx, cy + 6);
            }
          }
        }
      }
      if (this.chkSel) {
        this.chkSel.moves.forEach(m => {
          const cx = pad + (m.c + 0.5) * cell, cy = 95 + (m.r + 0.5) * cell;
          ctx.fillStyle = 'rgba(16, 185, 129, 0.75)';
          ctx.beginPath(); ctx.arc(cx, cy, cell * 0.22, 0, Math.PI * 2); ctx.fill();
        });
      }
      ctx.fillStyle = '#cbd5e1'; ctx.font = 'bold 15px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn chọn quân cờ của bạn rồi nhấn vào ô chấm xanh để đi / nhảy ăn quân', 300, 618);
    }

    // 5. Ô ĂN QUAN ENGINE
    initAnQuan() {
      this.aqPits = [5, 5, 5, 5, 5, 10, 5, 5, 5, 5, 5, 10];
      this.aqScore = [0, 0];
    }
    sowAnQuan(pitIdx) {
      let stones = this.aqPits[pitIdx];
      if (stones <= 0) return false;
      this.aqPits[pitIdx] = 0;
      let cur = pitIdx;
      while (stones > 0) {
        cur = (cur + 1) % 12;
        this.aqPits[cur]++;
        stones--;
      }
      const next = (cur + 1) % 12;
      const afterNext = (cur + 2) % 12;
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
      const startX = 112, cellW = 75;
      if (this.turn === 1 && y >= 325 && y <= 445) {
        const idx = Math.floor((x - startX) / cellW);
        if (idx >= 0 && idx < 5 && this.aqPits[idx] > 0) this.sowAnQuan(idx);
      } else if (this.turn === 2 && y >= 205 && y <= 325) {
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
      ctx.fillStyle = '#d7a86e';
      fillRoundRect(ctx, 35, 195, 530, 260, 18);
      ctx.strokeStyle = '#5d4037'; ctx.lineWidth = 4;
      ctx.strokeRect(35, 195, 530, 260);
      ctx.fillStyle = '#bcaaa4';
      ctx.fillRect(42, 210, 65, 230);
      ctx.fillRect(493, 210, 65, 230);
      ctx.fillStyle = '#3e2723'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Quan', 74, 310); ctx.fillText(String(this.aqPits[11]), 74, 340);
      ctx.fillText('Quan', 525, 310); ctx.fillText(String(this.aqPits[5]), 525, 340);
      for (let i = 0; i < 5; i++) {
        const bx = 112 + i * 75;
        ctx.fillStyle = '#efebe9'; ctx.fillRect(bx, 210, 70, 110);
        ctx.strokeRect(bx, 210, 70, 110);
        ctx.fillStyle = '#c62828'; ctx.font = 'bold 24px sans-serif';
        ctx.fillText(String(this.aqPits[10 - i]), bx + 35, 274);

        ctx.fillStyle = '#e3f2fd'; ctx.fillRect(bx, 330, 70, 110);
        ctx.strokeRect(bx, 330, 70, 110);
        ctx.fillStyle = '#1565c0';
        ctx.fillText(String(this.aqPits[i]), bx + 35, 394);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif';
      ctx.fillText('Điểm Ô Ăn Quan — 🔵 Xanh: ' + this.aqScore[0] + '  |  🔴 Đỏ: ' + this.aqScore[1], 300, 515);
      ctx.fillStyle = '#94a3b8'; ctx.font = '15px sans-serif';
      ctx.fillText('Nhấn vào 1 trong 5 ô dân hàng dưới (màu xanh) để rải quân', 300, 550);
    }

    // 6. DOMINOES ENGINE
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
      if (tile[1] === left) { this.domChain.unshift([tile[0], tile[1]]); }
      else if (tile[0] === left) { this.domChain.unshift([tile[1], tile[0]]); }
      else if (tile[0] === right) { this.domChain.push([tile[0], tile[1]]); }
      else if (tile[1] === right) { this.domChain.push([tile[1], tile[0]]); }
      else return false;
      hand.splice(idx, 1);
      this.sfx.drop();
      if (hand.length === 0) { this.endMatch(this.turn); return true; }
      this.nextTurn();
      return true;
    }
    clickDomino(x, y) {
      const hand = this.turn === 1 ? this.domHand1 : this.domHand2;
      if (y >= 460 && y <= 585) {
        const idx = Math.floor((x - 32) / 68);
        if (idx >= 0 && idx < hand.length) this.playDominoTile(hand, idx);
      } else if (y >= 380 && y < 455) {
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
      ctx.fillStyle = '#1b5e20';
      fillRoundRect(ctx, 25, 100, 550, 265, 16);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 15px sans-serif'; ctx.textAlign = 'center';
      const visibleChain = this.domChain.slice(-16);
      visibleChain.forEach((t, i) => {
        const row = Math.floor(i / 8), col = i % 8;
        const bx = 38 + col * 65, by = 145 + row * 70;
        ctx.fillStyle = '#fffde7'; fillRoundRect(ctx, bx, by, 58, 38, 6);
        ctx.strokeStyle = '#333'; ctx.strokeRect(bx, by, 58, 38);
        ctx.fillStyle = '#111'; ctx.fillText(t[0] + ' | ' + t[1], bx + 29, by + 24);
      });
      ctx.fillStyle = '#f59e0b'; fillRoundRect(ctx, 180, 390, 240, 48, 10);
      ctx.fillStyle = '#111'; ctx.font = 'bold 16px sans-serif';
      ctx.fillText('🎲 Rút Nọc (' + this.domPool.length + ') / Bỏ Lượt', 300, 420);
      const hand = this.turn === 1 || this.mode === '1p' ? this.domHand1 : this.domHand2;
      hand.slice(0, 8).forEach((t, i) => {
        const bx = 32 + i * 68, by = 470;
        const ok = this.canPlayDomino(t);
        ctx.fillStyle = ok ? '#ffffff' : '#94a3b8';
        fillRoundRect(ctx, bx, by, 60, 92, 8);
        ctx.strokeStyle = ok ? '#2563eb' : '#475569'; ctx.lineWidth = 3;
        ctx.strokeRect(bx, by, 60, 92);
        ctx.fillStyle = '#0f172a'; ctx.font = 'bold 20px sans-serif';
        ctx.fillText(String(t[0]), bx + 30, by + 34);
        ctx.fillText('—', bx + 30, by + 52);
        ctx.fillText(String(t[1]), bx + 30, by + 76);
      });
    }

    // 7. GRAPH STRATEGY (MORRIS / SIX0) & PONG HAU K'I
    initGraphMill() {
      this.gmNodes = [
        {x:150,y:150},{x:300,y:150},{x:450,y:150},
        {x:150,y:300},{x:300,y:300},{x:450,y:300},
        {x:150,y:450},{x:300,y:450},{x:450,y:450}
      ];
      this.gmOwner = Array(9).fill(0);
      this.gmLines = [[0,1,2],[3,4,5],[6,7,8],[0,3,6],[1,4,7],[2,5,8],[0,4,8],[2,4,6]];
    }
    clickGraphMill(x, y) {
      for (let i = 0; i < this.gmNodes.length; i++) {
        const n = this.gmNodes[i];
        if (Math.hypot(x - n.x, y - n.y) < 42 && this.gmOwner[i] === 0) {
          this.gmOwner[i] = this.turn;
          this.sfx.pop();
          for (const [a,b,c] of this.gmLines) {
            if (this.gmOwner[a] === this.turn && this.gmOwner[b] === this.turn && this.gmOwner[c] === this.turn) {
              this.endMatch(this.turn); return;
            }
          }
          if (this.gmOwner.every(v => v !== 0)) { this.endMatch(0); return; }
          this.nextTurn();
          return;
        }
      }
    }
    aiGraphMill() {
      const empties = [];
      this.gmOwner.forEach((v, i) => { if (v === 0) empties.push(i); });
      if (!empties.length) return;
      const pick = empties.includes(4) ? 4 : empties[Math.floor(Math.random() * empties.length)];
      this.clickGraphMill(this.gmNodes[pick].x, this.gmNodes[pick].y);
    }
    drawGraphMill(ctx) {
      ctx.fillStyle = '#d7a86e'; fillRoundRect(ctx, 90, 100, 420, 400, 18);
      ctx.strokeStyle = '#4e342e'; ctx.lineWidth = 5;
      for (const [a,b,c] of this.gmLines) {
        ctx.beginPath();
        ctx.moveTo(this.gmNodes[a].x, this.gmNodes[a].y);
        ctx.lineTo(this.gmNodes[c].x, this.gmNodes[c].y);
        ctx.stroke();
      }
      this.gmNodes.forEach((n, i) => {
        ctx.fillStyle = this.gmOwner[i] === 1 ? '#29b6f6' : this.gmOwner[i] === 2 ? '#ef5350' : '#3e2723';
        ctx.beginPath(); ctx.arc(n.x, n.y, 26, 0, Math.PI * 2); ctx.fill();
        ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.stroke();
      });
      ctx.fillStyle = '#cbd5e1'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn vào các giao điểm tròn trên bàn cờ để đặt quân', 300, 555);
    }

    // 7B. PONG HAU K'I (5-NODE SLIDE GRAPH)
    initPongHauKi() {
      this.phNodes = [
        {x:160,y:160}, {x:440,y:160},
        {x:300,y:310},
        {x:160,y:460}, {x:440,y:460}
      ];
      this.phEdges = [[0,2],[1,2],[3,2],[4,2],[0,3],[1,4],[3,4]];
      this.phState = [2, 2, 0, 1, 1];
    }
    canSlidePH(from, to) {
      return this.phEdges.some(([a, b]) => (a === from && b === to) || (a === to && b === from));
    }
    clickPongHauKi(x, y) {
      const emptyIdx = this.phState.indexOf(0);
      for (let i = 0; i < 5; i++) {
        const n = this.phNodes[i];
        if (Math.hypot(x - n.x, y - n.y) < 42 && this.phState[i] === this.turn) {
          if (this.canSlidePH(i, emptyIdx)) {
            this.phState[emptyIdx] = this.turn;
            this.phState[i] = 0;
            this.sfx.pop();
            const nextP = this.turn === 1 ? 2 : 1;
            const newEmpty = i;
            const hasMove = [0,1,2,3,4].some(idx => this.phState[idx] === nextP && this.canSlidePH(idx, newEmpty));
            if (!hasMove) { this.endMatch(this.turn); return; }
            this.nextTurn();
            return;
          }
        }
      }
    }
    aiPongHauKi() {
      const emptyIdx = this.phState.indexOf(0);
      const valid = [0,1,2,3,4].filter(i => this.phState[i] === 2 && this.canSlidePH(i, emptyIdx));
      if (!valid.length) { this.endMatch(1); return; }
      const pick = valid[Math.floor(Math.random() * valid.length)];
      this.clickPongHauKi(this.phNodes[pick].x, this.phNodes[pick].y);
    }
    drawPongHauKi(ctx) {
      ctx.fillStyle = '#d7a86e'; fillRoundRect(ctx, 90, 100, 420, 420, 18);
      ctx.strokeStyle = '#4e342e'; ctx.lineWidth = 6;
      this.phEdges.forEach(([a, b]) => {
        ctx.beginPath();
        ctx.moveTo(this.phNodes[a].x, this.phNodes[a].y);
        ctx.lineTo(this.phNodes[b].x, this.phNodes[b].y);
        ctx.stroke();
      });
      this.phNodes.forEach((n, i) => {
        ctx.fillStyle = this.phState[i] === 1 ? '#29b6f6' : this.phState[i] === 2 ? '#ef5350' : '#3e2723';
        ctx.beginPath(); ctx.arc(n.x, n.y, 32, 0, Math.PI * 2); ctx.fill();
        ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.stroke();
      });
      ctx.fillStyle = '#cbd5e1'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn vào quân của bạn để trượt sang đỉnh trống duy nhất', 300, 565);
    }

    // 8. DICE RACE & TRACK ENGINE
    initDiceRace() {
      this.drPos = [0, 0];
      this.drTarget = 30;
      this.drLastRoll = 1;
      this.drBoosts = { 4: 9, 8: 15, 13: 7, 18: 24, 22: 14, 27: 20 };
    }
    clickDiceRace() { this.rollDiceRace(); }
    rollDiceRace() {
      this.drLastRoll = Math.floor(Math.random() * 6) + 1;
      this.sfx.dice();
      const idx = this.turn - 1;
      let np = Math.min(this.drTarget, this.drPos[idx] + this.drLastRoll);
      if (this.drBoosts[np] !== undefined) np = this.drBoosts[np];
      this.drPos[idx] = np;
      if (np >= this.drTarget) { this.endMatch(this.turn); return; }
      this.nextTurn();
    }
    aiDiceRace() { this.rollDiceRace(); }
    drawDiceRace(ctx) {
      const cols = 6, pad = 55, cellW = 80, cellH = 68;
      for (let i = 1; i <= 30; i++) {
        const idx = i - 1;
        const r = 4 - Math.floor(idx / cols);
        const c = (Math.floor(idx / cols) % 2 === 0) ? (idx % cols) : (cols - 1 - (idx % cols));
        const bx = pad + c * cellW, by = 110 + r * cellH;
        ctx.fillStyle = this.drBoosts[i] > i ? '#a7f3d0' : this.drBoosts[i] < i ? '#fecaca' : ((i % 2 === 0) ? '#fde68a' : '#fef3c7');
        fillRoundRect(ctx, bx, by, cellW - 4, cellH - 4, 8);
        ctx.fillStyle = '#1e293b'; ctx.font = 'bold 13px sans-serif'; ctx.textAlign = 'left';
        ctx.fillText(String(i), bx + 6, by + 18);
        if (this.drBoosts[i] !== undefined) {
          ctx.fillStyle = this.drBoosts[i] > i ? '#047857' : '#b91c1c';
          ctx.fillText((this.drBoosts[i] > i ? '🪜→' : '🐍→') + this.drBoosts[i], bx + 8, by + 56);
        }
        if (this.drPos[0] === i) {
          ctx.fillStyle = '#2563eb'; ctx.beginPath(); ctx.arc(bx + 26, by + 36, 13, 0, Math.PI * 2); ctx.fill();
          ctx.strokeStyle = '#fff'; ctx.lineWidth = 2; ctx.stroke();
        }
        if (this.drPos[1] === i) {
          ctx.fillStyle = '#dc2626'; ctx.beginPath(); ctx.arc(bx + 54, by + 36, 13, 0, Math.PI * 2); ctx.fill();
          ctx.strokeStyle = '#fff'; ctx.lineWidth = 2; ctx.stroke();
        }
      }
      ctx.fillStyle = '#2563eb';
      fillRoundRect(ctx, 155, 485, 290, 72, 14);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 20px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('🎲 Đổ Xúc Xắc (Vừa đổ: ' + this.drLastRoll + ')', 300, 528);
      ctx.fillStyle = '#94a3b8'; ctx.font = '15px sans-serif';
      ctx.fillText('Vị trí hiện tại — 🔵 Xanh: Ô ' + this.drPos[0] + '/30  |  🔴 Đỏ: Ô ' + this.drPos[1] + '/30', 300, 590);
    }

    // 9. SHUT THE BOX
    initShutBox() {
      this.sbTiles = Array(9).fill(false);
      this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
      this.sbRem = this.sbRoll;
    }
    clickShutBox(x, y) {
      if (y >= 195 && y <= 345) {
        const idx = Math.floor((x - 36) / 58);
        const val = idx + 1;
        if (idx >= 0 && idx < 9 && !this.sbTiles[idx] && val <= this.sbRem) {
          this.sbTiles[idx] = true;
          this.sbRem -= val;
          this.sfx.pop();
          if (this.sbTiles.every(v => v)) { this.endMatch(this.turn); return; }
          if (this.sbRem === 0) {
            this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
            this.sbRem = this.sbRoll;
            this.sfx.dice();
          }
        }
      } else if (y >= 440) {
        this.nextTurn();
        this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
        this.sbRem = this.sbRoll;
      }
    }
    aiShutBox() {
      for (let i = 8; i >= 0; i--) {
        if (!this.sbTiles[i] && (i + 1) <= this.sbRem) {
          this.sbTiles[i] = true;
          this.sbRem -= (i + 1);
          this.sfx.pop();
        }
      }
      if (this.sbTiles.every(v => v)) { this.endMatch(2); return; }
      this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
      this.sbRem = this.sbRoll;
      this.nextTurn();
    }
    drawShutBox(ctx) {
      ctx.fillStyle = '#4e342e'; fillRoundRect(ctx, 25, 160, 550, 220, 16);
      for (let i = 0; i < 9; i++) {
        const bx = 36 + i * 58, by = 200;
        ctx.fillStyle = this.sbTiles[i] ? '#1e293b' : '#f59e0b';
        fillRoundRect(ctx, bx, by, 52, 130, 8);
        ctx.fillStyle = this.sbTiles[i] ? '#64748b' : '#111827';
        ctx.font = 'bold 26px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(this.sbTiles[i] ? '✓' : String(i + 1), bx + 26, by + 75);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 22px sans-serif';
      ctx.fillText('🎲 Tổng Xúc Xắc: ' + this.sbRoll + '  |  Còn Cần Lật: ' + this.sbRem, 300, 418);
      ctx.fillStyle = '#10b981'; fillRoundRect(ctx, 170, 455, 260, 58, 12);
      ctx.fillStyle = '#fff'; ctx.fillText('Kết Thúc Lượt & Đổ Tiếp', 300, 491);
    }

    // 9B. DOUBLE SHUTTER (2-TIER SHUT THE BOX)
    initDoubleShutter() {
      this.dsFront = Array(9).fill(false);
      this.dsBack = Array(9).fill(false);
      this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
      this.sbRem = this.sbRoll;
    }
    clickDoubleShutter(x, y) {
      const idx = Math.floor((x - 36) / 58);
      const val = idx + 1;
      if (idx >= 0 && idx < 9 && val <= this.sbRem) {
        if (y >= 245 && y <= 360 && !this.dsFront[idx]) {
          this.dsFront[idx] = true; this.sbRem -= val; this.sfx.pop();
        } else if (y >= 120 && y < 240 && this.dsFront[idx] && !this.dsBack[idx]) {
          this.dsBack[idx] = true; this.sbRem -= val; this.sfx.pop();
        }
        if (this.dsFront.every(Boolean) && this.dsBack.every(Boolean)) { this.endMatch(this.turn); return; }
        if (this.sbRem === 0) {
          this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
          this.sbRem = this.sbRoll; this.sfx.dice();
        }
      } else if (y >= 450) {
        this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
        this.sbRem = this.sbRoll;
        this.nextTurn();
      }
    }
    aiDoubleShutter() {
      for (let i = 8; i >= 0; i--) {
        const v = i + 1;
        if (!this.dsFront[i] && v <= this.sbRem) { this.dsFront[i] = true; this.sbRem -= v; }
        else if (this.dsFront[i] && !this.dsBack[i] && v <= this.sbRem) { this.dsBack[i] = true; this.sbRem -= v; }
      }
      this.sfx.pop();
      this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
      this.sbRem = this.sbRoll;
      this.nextTurn();
    }
    drawDoubleShutter(ctx) {
      ctx.fillStyle = '#4e342e'; fillRoundRect(ctx, 25, 110, 550, 265, 16);
      for (let i = 0; i < 9; i++) {
        const bx = 36 + i * 58;
        ctx.fillStyle = this.dsBack[i] ? '#1e293b' : (this.dsFront[i] ? '#38bdf8' : '#475569');
        fillRoundRect(ctx, bx, 125, 52, 105, 8);
        ctx.fillStyle = '#fff'; ctx.font = 'bold 22px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(this.dsBack[i] ? '✓' : String(i + 1), bx + 26, 185);

        ctx.fillStyle = this.dsFront[i] ? '#1e293b' : '#f59e0b';
        fillRoundRect(ctx, bx, 245, 52, 110, 8);
        ctx.fillStyle = this.dsFront[i] ? '#64748b' : '#111827';
        ctx.fillText(this.dsFront[i] ? '✓' : String(i + 1), bx + 26, 308);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 20px sans-serif';
      ctx.fillText('🎲 Tổng Xúc Xắc: ' + this.sbRoll + '  |  Còn Cần Lật: ' + this.sbRem, 300, 415);
      ctx.fillStyle = '#10b981'; fillRoundRect(ctx, 170, 455, 260, 58, 12);
      ctx.fillStyle = '#fff'; ctx.fillText('Kết Thúc Lượt & Đổ Tiếp', 300, 491);
    }

    // 9C. LIAR'S DICE (XÚC XẮC NÓI DỐI)
    initLiarDice() {
      this.ldDice1 = Array.from({ length: 5 }, () => Math.floor(Math.random() * 6) + 1);
      this.ldDice2 = Array.from({ length: 5 }, () => Math.floor(Math.random() * 6) + 1);
      this.ldBidQty = 2;
      this.ldBidFace = 3;
      this.ldRevealed = false;
    }
    clickLiarDice(x, y) {
      if (y >= 430 && y <= 500) {
        if (x < 300) {
          this.ldBidQty++;
          this.sfx.dice();
          this.nextTurn();
        } else {
          this.resolveLiarCall(this.turn);
        }
      }
    }
    resolveLiarCall(caller) {
      this.ldRevealed = true;
      const all = [...this.ldDice1, ...this.ldDice2];
      const count = all.filter(d => d === this.ldBidFace || d === 1).length;
      const bidValid = count >= this.ldBidQty;
      const bidder = caller === 1 ? 2 : 1;
      this.endMatch(bidValid ? bidder : caller);
    }
    aiLiarDice() {
      if (this.ldBidQty >= 5 || Math.random() < 0.35) {
        this.resolveLiarCall(2);
      } else {
        this.ldBidQty++;
        this.sfx.dice();
        this.nextTurn();
      }
    }
    drawLiarDice(ctx) {
      ctx.fillStyle = '#1e293b'; fillRoundRect(ctx, 40, 105, 520, 290, 18);
      ctx.fillStyle = '#38bdf8'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Cốc Xúc Xắc Của Bạn (5 viên):', 300, 145);
      this.ldDice1.forEach((v, i) => {
        const bx = 110 + i * 80, by = 165;
        ctx.fillStyle = '#f8fafc'; fillRoundRect(ctx, bx, by, 60, 60, 12);
        ctx.fillStyle = '#0f172a'; ctx.font = 'bold 28px sans-serif';
        ctx.fillText(String(v), bx + 30, by + 40);
      });
      ctx.fillStyle = '#f87171'; ctx.font = 'bold 18px sans-serif';
      ctx.fillText('Cốc Đối Thủ: ' + (this.ldRevealed ? this.ldDice2.join(' - ') : '❓ ❓ ❓ ❓ ❓'), 300, 275);
      ctx.fillStyle = '#fbbf24'; ctx.font = 'bold 22px sans-serif';
      ctx.fillText('Mức Cược Hiện Tại: Có ít nhất ' + this.ldBidQty + ' viên mặt [' + this.ldBidFace + '] (Mặt 1 tính là Wild)', 300, 345);

      ctx.fillStyle = '#2563eb'; fillRoundRect(ctx, 65, 435, 210, 60, 12);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif';
      ctx.fillText('🔼 Tăng Cược (+1)', 170, 472);

      ctx.fillStyle = '#ef4444'; fillRoundRect(ctx, 325, 435, 210, 60, 12);
      ctx.fillStyle = '#fff';
      ctx.fillText('🚨 Lật Tẩy (Call Liar!)', 430, 472);
    }

    // 10. PRESS-YOUR-LUCK ACTION TOYS
    initPressLuck() {
      this.plCount = 16;
      this.plUsed = Array(this.plCount).fill(false);
      this.plTrap = Math.floor(Math.random() * this.plCount);
      this.plBitten = -1;
    }
    clickPressLuck(x, y) {
      const pad = 95, cell = 105;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 130) / cell);
      if (r < 0 || r >= 4 || c < 0 || c >= 4) return;
      const idx = r * 4 + c;
      if (this.plUsed[idx]) return;
      this.TriggerPressLuck(idx);
    }
    TriggerPressLuck(idx) {
      this.plUsed[idx] = true;
      if (idx === this.plTrap) {
        this.plBitten = idx;
        this.sfx.lose();
        this.endMatch(this.turn === 1 ? 2 : 1);
        return;
      }
      this.sfx.pop();
      this.nextTurn();
    }
    aiPressLuck() {
      const avail = [];
      this.plUsed.forEach((u, i) => { if (!u) avail.push(i); });
      if (!avail.length) return;
      const pick = avail[Math.floor(Math.random() * avail.length)];
      this.TriggerPressLuck(pick);
    }
    drawPressLuck(ctx) {
      const pad = 95, cell = 105;
      const themeMap = {
        crocodile: { bg: '#064e3b', sym: '🦷', trap: '🐊💥' },
        pirate: { bg: '#451a03', sym: '🗡️', trap: '🏴‍☠️💥' },
        chicken: { bg: '#713f12', sym: '🥚', trap: '🐔' },
        sittingturkey: { bg: '#7c2d12', sym: '🪶', trap: '🦃' },
        pocky: { bg: '#831843', sym: '🥖', trap: '💔' },
        shakebite: { bg: '#3f2e21', sym: '🦴', trap: '🐶💢' },
        jack: { bg: '#3b0764', sym: '🎪', trap: '🤡💥' }
      };
      const theme = themeMap[this.game.id] || { bg: '#064e3b', sym: '🦷', trap: '💥' };
      ctx.fillStyle = theme.bg;
      fillRoundRect(ctx, pad - 18, 112, cell * 4 + 36, cell * 4 + 36, 22);
      for (let i = 0; i < 16; i++) {
        const r = Math.floor(i / 4), c = i % 4;
        const bx = pad + c * cell + 8, by = 130 + r * cell + 8;
        ctx.fillStyle = this.plBitten === i ? '#ef4444' : (this.plUsed[i] ? '#1f2937' : '#f8fafc');
        fillRoundRect(ctx, bx, by, cell - 16, cell - 16, 18);
        ctx.fillStyle = this.plBitten === i ? '#fff' : '#0f172a';
        ctx.font = 'bold 26px sans-serif'; ctx.textAlign = 'center';
        const icon = this.plBitten === i ? theme.trap : (this.plUsed[i] ? '✓' : theme.sym);
        ctx.fillText(icon, bx + (cell - 16) / 2, by + 54);
      }
      ctx.fillStyle = '#cbd5e1'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Lần lượt nhấn vào các ô trên bàn — Coi chừng trúng bẫy!', 300, 590);
    }

    // 10B. POP IT NIM DUEL (35. popit)
    initPopItNim() {
      this.nimRows = [
        [false, false, false],
        [false, false, false, false],
        [false, false, false, false, false],
        [false, false, false, false, false, false]
      ];
      this.nimActiveRow = -1;
      this.nimPoppedThisTurn = 0;
    }
    clickPopItNim(x, y) {
      if (y >= 490 && this.nimPoppedThisTurn > 0) {
        this.nimActiveRow = -1;
        this.nimPoppedThisTurn = 0;
        this.nextTurn();
        return;
      }
      const r = Math.floor((y - 125) / 82);
      if (r < 0 || r >= 4) return;
      if (this.nimActiveRow !== -1 && this.nimActiveRow !== r) return;
      const row = this.nimRows[r];
      const startX = 300 - (row.length * 76) / 2;
      const c = Math.floor((x - startX) / 76);
      if (c < 0 || c >= row.length || row[c]) return;
      row[c] = true;
      this.nimActiveRow = r;
      this.nimPoppedThisTurn++;
      this.sfx.pop();
      const rem = this.nimRows.flat().filter(v => !v).length;
      if (rem === 0) {
        // Last bubble popped loses!
        this.endMatch(this.turn === 1 ? 2 : 1);
      }
    }
    aiPopItNim() {
      for (let r = 0; r < 4; r++) {
        const unpopped = [];
        this.nimRows[r].forEach((v, c) => { if (!v) unpopped.push(c); });
        if (unpopped.length > 0) {
          this.nimRows[r][unpopped[0]] = true;
          this.sfx.pop();
          const rem = this.nimRows.flat().filter(v => !v).length;
          if (rem === 0) { this.endMatch(1); return; }
          break;
        }
      }
      this.nimActiveRow = -1;
      this.nimPoppedThisTurn = 0;
      this.nextTurn();
    }
    drawPopItNim(ctx) {
      const colors = ['#ec4899', '#f59e0b', '#10b981', '#3b82f6'];
      ctx.fillStyle = '#311042'; fillRoundRect(ctx, 55, 105, 490, 360, 24);
      this.nimRows.forEach((row, r) => {
        const startX = 300 - (row.length * 76) / 2;
        const cy = 160 + r * 82;
        row.forEach((popped, c) => {
          const cx = startX + c * 76 + 38;
          ctx.fillStyle = popped ? '#1e293b' : colors[r];
          ctx.beginPath(); ctx.arc(cx, cy, 28, 0, Math.PI * 2); ctx.fill();
          ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.stroke();
        });
      });
      ctx.fillStyle = this.nimPoppedThisTurn > 0 ? '#10b981' : '#475569';
      fillRoundRect(ctx, 180, 495, 240, 56, 14);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('✓ Xong Lượt Bấm (' + this.nimPoppedThisTurn + ')', 300, 530);
    }

    // 11. REAL-TIME 2D PHYSICS SPORTS (HOCKEY / SOCCER / SLINGPUCK)
    initPhysicsSports() {
      this.puck = { x: 300, y: 330, vx: 4.2, vy: -5.1, r: 20 };
      this.p1 = { x: 300, y: 510, r: 32 };
      this.p2 = { x: 300, y: 150, r: 32 };
      this.subScore = [0, 0];
    }
    downPhysicsSports(x, y) { this.movePhysicsSports(x, y); }
    movePhysicsSports(x, y) {
      if (y > 320) {
        this.p1.x = Math.max(95, Math.min(505, x));
        this.p1.y = Math.max(350, Math.min(545, y));
      } else if (this.mode === '2p') {
        this.p2.x = Math.max(95, Math.min(505, x));
        this.p2.y = Math.max(115, Math.min(310, y));
      }
    }
    upPhysicsSports() {}
    stepPhysicsSports() {
      if (this.gameOver) return;
      if (this.mode === '1p') {
        const dx = this.puck.x - this.p2.x;
        this.p2.x += Math.sign(dx) * Math.min(Math.abs(dx), 4.6);
        this.p2.x = Math.max(95, Math.min(505, this.p2.x));
      }
      this.puck.x += this.puck.vx;
      this.puck.y += this.puck.vy;

      if (this.puck.x < 85) { this.puck.x = 85; this.puck.vx *= -0.98; this.sfx.pop(); }
      if (this.puck.x > 515) { this.puck.x = 515; this.puck.vx *= -0.98; this.sfx.pop(); }

      if (this.puck.y < 105) {
        if (this.puck.x > 210 && this.puck.x < 390) {
          this.subScore[0]++;
          this.sfx.drop();
          if (this.subScore[0] >= 3) { this.endMatch(1); return; }
          this.puck = { x: 300, y: 330, vx: 3.8, vy: 4.8, r: 20 };
        } else {
          this.puck.y = 105; this.puck.vy *= -0.98;
        }
      }
      if (this.puck.y > 555) {
        if (this.puck.x > 210 && this.puck.x < 390) {
          this.subScore[1]++;
          this.sfx.drop();
          if (this.subScore[1] >= 3) { this.endMatch(2); return; }
          this.puck = { x: 300, y: 330, vx: -3.8, vy: -4.8, r: 20 };
        } else {
          this.puck.y = 555; this.puck.vy *= -0.98;
        }
      }

      for (const pad of [this.p1, this.p2]) {
        const dx = this.puck.x - pad.x, dy = this.puck.y - pad.y;
        const dist = Math.hypot(dx, dy);
        if (dist < this.puck.r + pad.r && dist > 0.01) {
          const nx = dx / dist, ny = dy / dist;
          this.puck.x = pad.x + nx * (this.puck.r + pad.r + 2);
          this.puck.y = pad.y + ny * (this.puck.r + pad.r + 2);
          this.puck.vx = nx * 7.8;
          this.puck.vy = ny * 7.8;
          this.sfx.pop();
        }
      }
    }
    drawPhysicsSports(ctx) {
      this.stepPhysicsSports();
      const isGrass = (this.game.id === 'soccer');
      const isWood = (this.game.id === 'slingpuck');
      ctx.fillStyle = isGrass ? '#14532d' : isWood ? '#5d4037' : '#0f172a';
      fillRoundRect(ctx, 65, 90, 470, 480, 16);
      ctx.strokeStyle = '#38bdf8'; ctx.lineWidth = 4;
      ctx.strokeRect(65, 90, 470, 480);
      ctx.beginPath(); ctx.moveTo(65, 330); ctx.lineTo(535, 330); ctx.stroke();
      ctx.beginPath(); ctx.arc(300, 330, 55, 0, Math.PI * 2); ctx.stroke();
      ctx.fillStyle = '#ef4444'; ctx.fillRect(210, 84, 180, 10);
      ctx.fillStyle = '#3b82f6'; ctx.fillRect(210, 566, 180, 10);
      ctx.fillStyle = '#3b82f6'; ctx.beginPath(); ctx.arc(this.p1.x, this.p1.y, this.p1.r, 0, Math.PI * 2); ctx.fill();
      ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.stroke();
      ctx.fillStyle = '#ef4444'; ctx.beginPath(); ctx.arc(this.p2.x, this.p2.y, this.p2.r, 0, Math.PI * 2); ctx.fill();
      ctx.stroke();
      ctx.fillStyle = '#facc15'; ctx.beginPath(); ctx.arc(this.puck.x, this.puck.y, this.puck.r, 0, Math.PI * 2); ctx.fill();
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Tỷ số Bàn: 🔵 Xanh ' + this.subScore[0] + ' — ' + this.subScore[1] + ' Đỏ 🔴 (Chạm 3 thắng)', 300, 608);
    }

    // 11B. TURN-BASED AIM & SHOOT PRECISION SPORTS (CARROM / CROKINOLE / SHUFFLEBOARD / SKILLBALL / GOLFBALL)
    initAimShoot() {
      this.asScore = [0, 0];
      this.asRound = 1;
      this.asBall = { x: 300, y: 500, vx: 0, vy: 0, moving: false };
      this.asTargets = [
        { x: 300, y: 170, r: 28, pts: 50, color: '#ef4444' },
        { x: 300, y: 170, r: 58, pts: 30, color: '#f59e0b' },
        { x: 300, y: 170, r: 92, pts: 15, color: '#3b82f6' }
      ];
    }
    clickAimShoot(x, y) {
      if (this.asBall.moving) return;
      const dx = x - this.asBall.x, dy = y - this.asBall.y;
      const dist = Math.max(10, Math.hypot(dx, dy));
      this.asBall.vx = (dx / dist) * 12;
      this.asBall.vy = (dy / dist) * 12;
      if (this.asBall.vy > -3) this.asBall.vy = -9;
      this.asBall.moving = true;
      this.sfx.pop();
    }
    aiAimShoot() {
      const tx = 285 + (Math.random() - 0.5) * 40;
      const ty = 160 + (Math.random() - 0.5) * 40;
      this.clickAimShoot(tx, ty);
    }
    drawAimShoot(ctx) {
      if (this.asBall.moving) {
        this.asBall.x += this.asBall.vx;
        this.asBall.y += this.asBall.vy;
        this.asBall.vx *= 0.94;
        this.asBall.vy *= 0.94;
        if (this.asBall.x < 90 || this.asBall.x > 510) this.asBall.vx *= -0.9;
        if (this.asBall.y < 110) this.asBall.vy *= -0.8;
        if (Math.hypot(this.asBall.vx, this.asBall.vy) < 0.35) {
          this.asBall.moving = false;
          const d = Math.hypot(this.asBall.x - 300, this.asBall.y - 170);
          let gained = d <= 28 ? 50 : d <= 58 ? 30 : d <= 92 ? 15 : 5;
          this.asScore[this.turn - 1] += gained;
          this.sfx.drop();
          if (this.asScore[this.turn - 1] >= 100) {
            this.endMatch(this.turn);
            return;
          }
          this.asBall = { x: 300, y: 500, vx: 0, vy: 0, moving: false };
          this.nextTurn();
        }
      }
      ctx.fillStyle = this.game.id === 'golfball' ? '#14532d' : '#78350f';
      fillRoundRect(ctx, 75, 95, 450, 455, 20);
      for (let i = this.asTargets.length - 1; i >= 0; i--) {
        const t = this.asTargets[i];
        ctx.fillStyle = t.color;
        ctx.beginPath(); ctx.arc(t.x, t.y, t.r, 0, Math.PI * 2); ctx.fill();
        ctx.strokeStyle = '#fff'; ctx.lineWidth = 2; ctx.stroke();
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(this.game.id === 'golfball' ? '⛳ LỖ GOLF (50đ)' : '🎯 TÂM 50Đ', 300, 176);

      ctx.fillStyle = this.turn === 1 ? '#38bdf8' : '#f87171';
      ctx.beginPath(); ctx.arc(this.asBall.x, this.asBall.y, 20, 0, Math.PI * 2); ctx.fill();
      ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.stroke();

      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif';
      ctx.fillText('Điểm Tích Lũy (Đạt 100đ thắng) — 🔵 Xanh: ' + this.asScore[0] + '  |  🔴 Đỏ: ' + this.asScore[1], 300, 590);
    }

    // 12A. BATTLESHIP NAVAL FLEET DUEL (28. battleship)
    initBattleship() {
      this.bsGrid1 = Array(25).fill(0); // Enemy board P1 shoots at
      this.bsGrid2 = Array(25).fill(0); // P1 board P2 shoots at
      const placeShips = (arr) => {
        let count = 0;
        while (count < 5) {
          const idx = Math.floor(Math.random() * 25);
          if (arr[idx] === 0) { arr[idx] = 1; count++; }
        }
      };
      placeShips(this.bsGrid1);
      placeShips(this.bsGrid2);
      this.bsHits = [0, 0];
    }
    clickBattleship(x, y) {
      const pad = 95, cell = 82;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 120) / cell);
      if (r < 0 || r >= 5 || c < 0 || c >= 5) return;
      const idx = r * 5 + c;
      const targetGrid = this.turn === 1 ? this.bsGrid1 : this.bsGrid2;
      if (targetGrid[idx] >= 2) return;
      if (targetGrid[idx] === 1) {
        targetGrid[idx] = 3; // Hit!
        this.bsHits[this.turn - 1]++;
        this.sfx.drop();
        if (this.bsHits[this.turn - 1] >= 5) { this.endMatch(this.turn); return; }
      } else {
        targetGrid[idx] = 2; // Miss!
        this.sfx.pop();
      }
      this.nextTurn();
    }
    aiBattleship() {
      const avail = [];
      this.bsGrid2.forEach((v, i) => { if (v < 2) avail.push(i); });
      if (!avail.length) return;
      const idx = avail[Math.floor(Math.random() * avail.length)];
      if (this.bsGrid2[idx] === 1) {
        this.bsGrid2[idx] = 3;
        this.bsHits[1]++;
        this.sfx.drop();
        if (this.bsHits[1] >= 5) { this.endMatch(2); return; }
      } else {
        this.bsGrid2[idx] = 2;
        this.sfx.pop();
      }
      this.nextTurn();
    }
    drawBattleship(ctx) {
      const pad = 95, cell = 82;
      const targetGrid = (this.turn === 1 || this.mode === '1p') ? this.bsGrid1 : this.bsGrid2;
      ctx.fillStyle = '#0c4a6e'; fillRoundRect(ctx, pad - 12, 108, cell * 5 + 24, cell * 5 + 24, 16);
      for (let i = 0; i < 25; i++) {
        const r = Math.floor(i / 5), c = i % 5;
        const bx = pad + c * cell + 4, by = 120 + r * cell + 4;
        const v = targetGrid[i];
        ctx.fillStyle = v === 3 ? '#ef4444' : v === 2 ? '#1e293b' : '#0284c7';
        fillRoundRect(ctx, bx, by, cell - 8, cell - 8, 10);
        ctx.fillStyle = '#fff'; ctx.font = 'bold 28px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(v === 3 ? '🚢💥' : v === 2 ? '🌊' : '🎯', bx + (cell - 8) / 2, by + 48);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Tàu địch đã bắn hạ (Diệt đủ 5 tàu thắng) — 🔵 Xanh: ' + this.bsHits[0] + '/5  |  🔴 Đỏ: ' + this.bsHits[1] + '/5', 300, 585);
    }

    // 12B. ARCADE REFLEX (WHACK-A-MOLE / FISHING / HUNGRY HIPPOS / POPCORN)
    initArcadeReflex() {
      this.arActiveIdx = Math.floor(Math.random() * 9);
      this.arScore = [0, 0];
      this.arTick = 0;
    }
    clickArcadeReflex(x, y) {
      const pad = 95, cell = 136;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 115) / cell);
      if (r < 0 || r >= 3 || c < 0 || c >= 3) return;
      const idx = r * 3 + c;
      if (idx === this.arActiveIdx) {
        const scorer = (this.mode === '2p' && this.turn === 2) ? 1 : 0;
        this.arScore[scorer]++;
        this.sfx.pop();
        this.arActiveIdx = Math.floor(Math.random() * 9);
        if (this.arScore[scorer] >= 8) { this.endMatch(scorer + 1); return; }
        if (this.mode === '2p') this.nextTurn();
      }
    }
    drawArcadeReflex(ctx) {
      this.arTick++;
      if (this.arTick % 55 === 0 && !this.gameOver) {
        if (this.mode === '1p' && Math.random() < 0.48) {
          this.arScore[1]++;
          if (this.arScore[1] >= 8) { this.endMatch(2); return; }
        }
        this.arActiveIdx = Math.floor(Math.random() * 9);
      }
      const iconMap = {
        molesmash: '🐹', mole: '🐹', fishing: '🐟', bigcatch: '🐠', hippo: '🟡', popcorn: '🍿'
      };
      const sym = iconMap[this.game.id] || '🐹';
      const pad = 95, cell = 136;
      for (let i = 0; i < 9; i++) {
        const r = Math.floor(i / 3), c = i % 3;
        const bx = pad + c * cell + 8, by = 115 + r * cell + 8;
        const active = (i === this.arActiveIdx);
        ctx.fillStyle = active ? '#f59e0b' : '#1e293b';
        fillRoundRect(ctx, bx, by, cell - 16, cell - 16, 22);
        ctx.strokeStyle = active ? '#fff' : '#475569'; ctx.lineWidth = 3;
        ctx.strokeRect(bx, by, cell - 16, cell - 16);
        if (active) {
          ctx.font = 'bold 48px sans-serif'; ctx.textAlign = 'center';
          ctx.fillText(sym, bx + (cell - 16) / 2, by + 76);
        }
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 19px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn thật nhanh vào mục tiêu! (Chạm 8 điểm thắng) — 🔵 ' + this.arScore[0] + ' : ' + this.arScore[1] + ' 🔴', 300, 580);
    }

    // 12C. OLD MAID CARD DRAW (34. oldmaid)
    initOldMaid() {
      this.omCards = ['🃏', '👑', '👑', '💎', '💎'].sort(() => Math.random() - 0.5);
      this.omPicked = Array(5).fill(false);
      this.omSafeScore = [0, 0];
    }
    clickOldMaid(x, y) {
      const idx = Math.floor((x - 55) / 98);
      if (idx < 0 || idx >= 5 || this.omPicked[idx]) return;
      this.omPicked[idx] = true;
      if (this.omCards[idx] === '🃏') {
        this.sfx.lose();
        this.endMatch(this.turn === 1 ? 2 : 1);
        return;
      }
      this.omSafeScore[this.turn - 1]++;
      this.sfx.pop();
      this.nextTurn();
    }
    aiOldMaid() {
      const avail = [];
      this.omPicked.forEach((p, i) => { if (!p) avail.push(i); });
      if (!avail.length) return;
      const idx = avail[Math.floor(Math.random() * avail.length)];
      this.clickOldMaid(60 + idx * 98, 280);
    }
    drawOldMaid(ctx) {
      for (let i = 0; i < 5; i++) {
        const bx = 55 + i * 98, by = 190;
        const open = this.omPicked[i] || this.gameOver;
        ctx.fillStyle = open ? (this.omCards[i] === '🃏' ? '#ef4444' : '#fef08a') : '#1e3a8a';
        fillRoundRect(ctx, bx, by, 86, 140, 12);
        ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.strokeRect(bx, by, 86, 140);
        ctx.fillStyle = open ? '#111' : '#93c5fd';
        ctx.font = 'bold 34px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(open ? this.omCards[i] : '🂠', bx + 43, by + 82);
      }
      ctx.fillStyle = '#cbd5e1'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Rút các lá bài ghép đôi — Ai rút phải quân Hề lẻ đôi (🃏) sẽ thua!', 300, 420);
    }

    // 12D. SIMON SEQUENCE MEMORY (33. popitmemory)
    initSimonMemory() {
      this.smTarget = Math.floor(Math.random() * 9);
      this.smScore = [0, 0];
    }
    clickSimonMemory(x, y) {
      const pad = 110, cell = 126;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 125) / cell);
      if (r < 0 || r >= 3 || c < 0 || c >= 3) return;
      const idx = r * 3 + c;
      if (idx === this.smTarget) {
        this.smScore[this.turn - 1]++;
        this.sfx.pop();
        if (this.smScore[this.turn - 1] >= 5) { this.endMatch(this.turn); return; }
        this.smTarget = Math.floor(Math.random() * 9);
        this.nextTurn();
      } else {
        this.sfx.lose();
        this.endMatch(this.turn === 1 ? 2 : 1);
      }
    }
    aiSimonMemory() {
      const r = Math.floor(this.smTarget / 3), c = this.smTarget % 3;
      this.clickSimonMemory(120 + c * 126, 135 + r * 126);
    }
    drawSimonMemory(ctx) {
      const pad = 110, cell = 126;
      for (let i = 0; i < 9; i++) {
        const r = Math.floor(i / 3), c = i % 3;
        const bx = pad + c * cell + 8, by = 125 + r * cell + 8;
        ctx.fillStyle = (i === this.smTarget) ? '#38bdf8' : '#334155';
        fillRoundRect(ctx, bx, by, cell - 16, cell - 16, 20);
        ctx.fillStyle = '#fff'; ctx.font = 'bold 28px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(i === this.smTarget ? '✨' : String(i + 1), bx + (cell - 16) / 2, by + 65);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 17px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn chính xác ô Pop It phát sáng ✨ (Đạt 5 điểm thắng): 🔵 ' + this.smScore[0] + ' — ' + this.smScore[1] + ' 🔴', 300, 565);
    }

    // 12E. PAIR MEMORY GRID (MEMOCARD / MEMORYCANDY / PENGOLOO / WOODENMEMORY)
    initMemoryGrid() {
      const symbols = this.game.id === 'memorycandy' ? ['🍬','🍭','🍫','🧁','🍩','🍪','🍮','🍰'] :
                      this.game.id === 'pengoloo' ? ['🐧','🥚','🔵','🔴','🟢','🟡','🟣','🟠'] :
                      ['🌟','🍎','💎','🍀','🦊','👑','🎵','🚀'];
      const deck = [...symbols, ...symbols].sort(() => Math.random() - 0.5);
      this.mgCards = deck.map(s => ({ sym: s, open: false, done: false }));
      this.mgPick = [];
      this.mgScore = [0, 0];
      this.mgLock = false;
    }
    clickMemoryGrid(x, y) {
      if (this.mgLock) return;
      const pad = 85, cell = 108;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 120) / cell);
      if (r < 0 || r >= 4 || c < 0 || c >= 4) return;
      this.flipMemoryCard(r * 4 + c);
    }
    flipMemoryCard(idx) {
      const card = this.mgCards[idx];
      if (!card || card.open || card.done) return;
      card.open = true;
      this.mgPick.push(idx);
      this.sfx.pop();
      if (this.mgPick.length === 2) {
        this.mgLock = true;
        const [a, b] = this.mgPick;
        setTimeout(() => {
          if (this.mgCards[a].sym === this.mgCards[b].sym) {
            this.mgCards[a].done = true;
            this.mgCards[b].done = true;
            this.mgScore[this.turn - 1]++;
            this.sfx.drop();
          } else {
            this.mgCards[a].open = false;
            this.mgCards[b].open = false;
          }
          this.mgPick = [];
          this.mgLock = false;
          if (this.mgCards.every(c => c.done)) {
            this.endMatch(this.mgScore[0] >= this.mgScore[1] ? 1 : 2);
            return;
          }
          this.nextTurn();
        }, 420);
      }
    }
    aiMemoryGrid() {
      const avail = [];
      this.mgCards.forEach((c, i) => { if (!c.open && !c.done) avail.push(i); });
      if (avail.length < 2) return;
      const a = avail[Math.floor(Math.random() * avail.length)];
      let b = avail[Math.floor(Math.random() * avail.length)];
      if (b === a) b = avail.find(x => x !== a);
      this.flipMemoryCard(a);
      setTimeout(() => { if (!this.gameOver) this.flipMemoryCard(b); }, 220);
    }
    drawMemoryGrid(ctx) {
      const pad = 85, cell = 108;
      for (let i = 0; i < 16; i++) {
        const r = Math.floor(i / 4), c = i % 4;
        const bx = pad + c * cell + 6, by = 120 + r * cell + 6;
        const card = this.mgCards[i];
        ctx.fillStyle = card.done ? '#065f46' : card.open ? '#fef08a' : '#1e3a8a';
        fillRoundRect(ctx, bx, by, cell - 12, cell - 12, 14);
        ctx.strokeStyle = '#60a5fa'; ctx.lineWidth = 3;
        ctx.strokeRect(bx, by, cell - 12, cell - 12);
        ctx.fillStyle = card.open || card.done ? '#111' : '#93c5fd';
        ctx.font = 'bold 34px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(card.open || card.done ? card.sym : '?', bx + (cell - 12) / 2, by + 60);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Điểm ghép cặp — 🔵 Xanh: ' + this.mgScore[0] + '  |  🔴 Đỏ: ' + this.mgScore[1], 300, 595);
    }

    // MAIN RENDER LOOP
    loop() {
      if (!this.running) return;
      const ctx = this.ctx;
      const W = this.canvas.width, H = this.canvas.height;

      const grad = ctx.createLinearGradient(0, 0, 0, H);
      grad.addColorStop(0, '#0f172a');
      grad.addColorStop(1, '#1e293b');
      ctx.fillStyle = grad;
      ctx.fillRect(0, 0, W, H);

      ctx.fillStyle = 'rgba(30, 41, 59, 0.92)';
      ctx.fillRect(0, 0, W, 76);
      if (this.iconImg && this.iconImg.complete && this.iconImg.naturalWidth > 0) {
        ctx.drawImage(this.iconImg, 16, 10, 56, 56);
      }
      ctx.fillStyle = '#f8fafc';
      ctx.font = 'bold 20px sans-serif';
      ctx.textAlign = 'left';
      ctx.fillText((this.game.title_vi || '') + ' (' + (this.game.title_en || '') + ')', 84, 34);
      ctx.fillStyle = '#94a3b8';
      ctx.font = '14px sans-serif';
      const aiDesc = String(this.game.ai || this.game.ai_algorithm || 'Heuristic AI').substring(0, 45);
      ctx.fillText('Chế độ: ' + (this.mode === '1p' ? '1P vs AI Bot' : '2P Hai Người') + '  |  AI: ' + aiDesc, 84, 58);

      const eng = this.subEngine;
      if (eng === 'grid_ttt') this.drawTTT(ctx);
      else if (eng === 'connect4') this.drawConnect4(ctx);
      else if (eng === 'gobblet') this.drawGobblet(ctx);
      else if (eng === 'reversi') this.drawReversi(ctx);
      else if (eng === 'checker') this.drawChecker(ctx);
      else if (eng === 'anquan') this.drawAnQuan(ctx);
      else if (eng === 'domino') this.drawDomino(ctx);
      else if (eng === 'graph_mill') this.drawGraphMill(ctx);
      else if (eng === 'ponghauki') this.drawPongHauKi(ctx);
      else if (eng === 'dice_race') this.drawDiceRace(ctx);
      else if (eng === 'shut_box') this.drawShutBox(ctx);
      else if (eng === 'doubleshutter') this.drawDoubleShutter(ctx);
      else if (eng === 'liardice') this.drawLiarDice(ctx);
      else if (eng === 'press_luck') this.drawPressLuck(ctx);
      else if (eng === 'popit_nim') this.drawPopItNim(ctx);
      else if (eng === 'physics_sports') this.drawPhysicsSports(ctx);
      else if (eng === 'aim_shoot') this.drawAimShoot(ctx);
      else if (eng === 'battleship') this.drawBattleship(ctx);
      else if (eng === 'arcade_reflex') this.drawArcadeReflex(ctx);
      else if (eng === 'oldmaid') this.drawOldMaid(ctx);
      else if (eng === 'simon_memory') this.drawSimonMemory(ctx);
      else this.drawMemoryGrid(ctx);

      if (this.gameOver) {
        ctx.fillStyle = 'rgba(15, 23, 42, 0.88)';
        fillRoundRect(ctx, 40, 220, W - 80, 190, 18);
        ctx.strokeStyle = '#f59e0b'; ctx.lineWidth = 4;
        ctx.strokeRect(40, 220, W - 80, 190);
        ctx.fillStyle = '#fbbf24'; ctx.font = 'bold 26px sans-serif'; ctx.textAlign = 'center';
        const winMsg = this.winner === 1 ? '🏆 NGƯỜI CHƠI 1 (XANH) THẮNG!' :
                       this.winner === 2 ? (this.mode === '1p' ? '🤖 BOT AI (ĐỎ) THẮNG!' : '🏆 NGƯỜI CHƠI 2 (ĐỎ) THẮNG!') :
                       '🤝 VÁN ĐẤU HÒA!';
        ctx.fillText(winMsg, W / 2, 295);
        ctx.fillStyle = '#e2e8f0'; ctx.font = 'bold 18px sans-serif';
        ctx.fillText('Nhấn vào bàn cờ để chơi ván mới!', W / 2, 355);
      }

      this.rafId = requestAnimationFrame(() => this.loop());
    }
  }

  global.BoardWorldEngine = {
    SoundFX: SoundFX,
    BoardWorldInstance: BoardWorldInstance
  };
})(window);
`;

// Write updated boardworld-engine.js to WEB-GAME-HTML, CONVERT/apps/web, GAMES-TONG-HOP/*, and CONVERT/Games-Collection/*
for (const dir of [WEB_HUB, WEB_APP]) {
  fs.writeFileSync(path.join(dir, 'engine', 'boardworld-engine.js'), engineJs, 'utf8');
}
for (const base of [GAMES_TONG_HOP, GAMES_COL]) {
  for (const sub of fs.readdirSync(base)) {
    const p = path.join(base, sub);
    if (fs.statSync(p).isDirectory()) {
      fs.writeFileSync(path.join(p, 'engine', 'boardworld-engine.js'), engineJs, 'utf8');
    }
  }
}

// Also add ?game=<id> auto-open support to WEB-GAME-HTML/index.html and CONVERT/apps/web/index.html
for (const dir of [WEB_HUB, WEB_APP]) {
  const idxPath = path.join(dir, 'index.html');
  let html = fs.readFileSync(idxPath, 'utf8');
  html = html.replace(
    /renderGrid\(\);\s*<\/script>/,
    `renderGrid();
    try {
      const initGame = new URLSearchParams(window.location.search).get('game') || (window.location.hash ? window.location.hash.replace('#', '') : '');
      if (initGame) openGame(initGame);
      window.addEventListener('hashchange', () => {
        const hg = window.location.hash ? window.location.hash.replace('#', '') : '';
        if (hg) openGame(hg);
      });
    } catch (e) {}
  </script>`
  );
  fs.writeFileSync(idxPath, html, 'utf8');
}

console.log('Updated boardworld-engine.js across all 106 targets and added ?game=<id> deep-link support!');
