/**
 * NextAI Board World — LiveOps Admin CMS & OLAP Analytical Portal
 * Pure HTML/CSS/JS without external CDN dependencies
 */

import { NextAiDatabaseEngine } from "../database/dbEngine";
import { OFFICIAL_TEST_AD_CONFIG } from "../config/catalogData";

export function renderBoardWorldCmsHtml(engine: NextAiDatabaseEngine): string {
  const games = engine.getAllGames();
  const summary = engine.getOlapSummary();
  const vault = engine.getPlayerVault();
  const remoteConfig = engine.getRemoteConfig();

  const gameRows = games
    .map(
      (g) => `
    <tr>
      <td style="font-weight:700; color:#38BDF8;">#${g.num}</td>
      <td>
        <div style="font-weight:600; color:#F8FAFC;">${g.title_vi}</div>
        <div style="font-size:11px; color:#94A3B8;">${g.title_en} (${g.pkg})</div>
      </td>
      <td><span class="badge ${g.category.toLowerCase()}">${g.category}</span></td>
      <td>${g.players}</td>
      <td><span style="color:#10B981; font-weight:700;">ELO ${g.initialElo}</span></td>
      <td style="font-size:11px; color:#94A3B8; max-width:260px;">${g.ai}</td>
      <td><a href="/play?game=${g.id}" target="_blank" class="play-btn">🎮 Play HTML5</a></td>
    </tr>`
    )
    .join("");

  return `<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>NextAI Board World Studio — Admin CMS & OLAP Portal</title>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <style>
    * { box-sizing: border-box; margin:0; padding:0; font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif; }
    body { background: #0B1120; color: #F1F5F9; min-height: 100vh; padding: 24px; }
    .header { display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #1E293B; padding-bottom: 18px; margin-bottom: 24px; }
    .brand { display: flex; align-items: center; gap: 14px; }
    .brand-icon { width: 44px; height: 44px; background: linear-gradient(135deg, #6366F1, #10B981); border-radius: 12px; display: flex; align-items: center; justify-content: center; font-weight: 900; font-size: 22px; color: white; }
    .kpi-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 16px; margin-bottom: 28px; }
    .kpi-card { background: #1E293B; border: 1px solid rgba(255,255,255,0.06); border-radius: 14px; padding: 18px; position: relative; overflow: hidden; }
    .kpi-card::before { content:''; position: absolute; top:0; left:0; width: 4px; height: 100%; background: #6366F1; }
    .kpi-val { font-size: 26px; font-weight: 800; color: #F8FAFC; margin-top: 6px; }
    .kpi-label { font-size: 12px; color: #94A3B8; text-transform: uppercase; font-weight: 600; letter-spacing: 0.5px; }
    .card { background: #1E293B; border: 1px solid rgba(255,255,255,0.06); border-radius: 14px; padding: 20px; margin-bottom: 24px; }
    .card-title { font-size: 16px; font-weight: 700; color: #F8FAFC; margin-bottom: 14px; display: flex; justify-content: space-between; }
    table { width: 100%; border-collapse: collapse; font-size: 13px; }
    th { text-align: left; padding: 10px 12px; background: #0F172A; color: #94A3B8; font-weight: 600; }
    td { padding: 12px; border-bottom: 1px solid #334155; }
    tr:hover { background: rgba(99, 102, 241, 0.05); }
    .badge { padding: 4px 8px; border-radius: 6px; font-size: 11px; font-weight: 700; }
    .badge.action { background: rgba(239, 68, 68, 0.2); color: #F87171; }
    .badge.strategy { background: rgba(99, 102, 241, 0.2); color: #818CF8; }
    .badge.classic { background: rgba(16, 185, 129, 0.2); color: #34D399; }
    .badge.casual { background: rgba(245, 158, 11, 0.2); color: #FBBF24; }
    .play-btn { background: #334155; color: #38BDF8; text-decoration: none; padding: 6px 10px; border-radius: 6px; font-size: 11px; font-weight: 600; transition: background 0.2s; }
    .play-btn:hover { background: #6366F1; color: white; }
    .ad-box { background: #0F172A; padding: 12px; border-radius: 8px; font-family: monospace; font-size: 12px; color: #34D399; margin-top: 8px; }
  </style>
</head>
<body>
  <div class="header">
    <div class="brand">
      <div class="brand-icon">N</div>
      <div>
        <h1 style="font-size: 20px; font-weight:800; color: white;">NEXTAI BOARD WORLD STUDIO</h1>
        <p style="font-size: 12px; color: #94A3B8;">52 Mini-Games • Relational & OLAP Star-Schema Server v1.65</p>
      </div>
    </div>
    <div>
      <a href="/play" target="_blank" style="background:#10B981; color:white; padding:8px 16px; border-radius:8px; text-decoration:none; font-weight:bold; font-size:13px;">🚀 Mở Cổng Web Game 52 Trò Chơi</a>
    </div>
  </div>

  <div class="kpi-grid">
    <div class="kpi-card" style="border-left-color:#38BDF8;">
      <div class="kpi-label">Tổng Số Mini-Games</div>
      <div class="kpi-val">${games.length} Trò Chơi</div>
    </div>
    <div class="kpi-card" style="border-left-color:#10B981;">
      <div class="kpi-label">Tổng Lượt Chơi (Sessions)</div>
      <div class="kpi-val">${summary.totalSessions}</div>
    </div>
    <div class="kpi-card" style="border-left-color:#F59E0B;">
      <div class="kpi-label">Tỷ Lệ Thắng (Win Rate)</div>
      <div class="kpi-val">${summary.winRatePercent}%</div>
    </div>
    <div class="kpi-card" style="border-left-color:#EC4899;">
      <div class="kpi-label">Số Dư Token Vault</div>
      <div class="kpi-val">🪙 ${vault.tokens}</div>
    </div>
    <div class="kpi-card" style="border-left-color:#8B5CF6;">
      <div class="kpi-label">Quảng Cáo Test Google</div>
      <div class="kpi-val" style="color:#34D399; font-size:16px; margin-top:10px;">ACTIVE (100% Sandbox)</div>
    </div>
  </div>

  <div class="card">
    <div class="card-title">
      <span>🛡️ Google AdMob Test Ad Units (Official Google Sandbox)</span>
      <span style="font-size:12px; color:#10B981;">Zero Violation Policy</span>
    </div>
    <div style="display:grid; grid-template-columns: repeat(auto-fit, minmax(280px, 1fr)); gap: 12px;">
      <div>
        <div style="font-size:11px; color:#94A3B8;">AdMob Application ID:</div>
        <div class="ad-box">${OFFICIAL_TEST_AD_CONFIG.applicationId}</div>
      </div>
      <div>
        <div style="font-size:11px; color:#94A3B8;">Adaptive Banner Test ID:</div>
        <div class="ad-box">${OFFICIAL_TEST_AD_CONFIG.bannerAdaptive}</div>
      </div>
      <div>
        <div style="font-size:11px; color:#94A3B8;">Interstitial Test ID:</div>
        <div class="ad-box">${OFFICIAL_TEST_AD_CONFIG.interstitial}</div>
      </div>
      <div>
        <div style="font-size:11px; color:#94A3B8;">Rewarded Video Test ID:</div>
        <div class="ad-box">${OFFICIAL_TEST_AD_CONFIG.rewarded}</div>
      </div>
    </div>
  </div>

  <div class="card">
    <div class="card-title">
      <span>📦 Danh Mục 52 Trò Chơi Dân Gian & Chiến Thuật (NextAI Board World Catalog)</span>
      <span style="font-size:12px; color:#94A3B8;">Cập nhật tức thì với CSDL Star-Schema</span>
    </div>
    <div style="overflow-x:auto;">
      <table>
        <thead>
          <tr>
            <th>Mã</th>
            <th>Tên Trò Chơi</th>
            <th>Thể Loại</th>
            <th>Số Người</th>
            <th>Độ Khó ELO</th>
            <th>Thuật Toán Trí Tuệ Nhân Tạo (AI)</th>
            <th>Hành Động</th>
          </tr>
        </thead>
        <tbody>
          ${gameRows}
        </tbody>
      </table>
    </div>
  </div>
</body>
</html>`;
}
