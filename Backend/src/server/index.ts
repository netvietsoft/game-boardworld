/**
 * NextAI Board World — Self-Hosted TypeScript + Node.js HTTP Server
 * Runs on free port in 1000..10000 (Target: 4590)
 * Serves REST API, Admin CMS Portal, and WebGame HTML5 hub
 */

import * as http from "http";
import * as fs from "fs";
import * as path from "path";
import { URL } from "url";
import { NextAiDatabaseEngine } from "../database/dbEngine";
import { renderBoardWorldCmsHtml } from "../cms/cmsPortal";
import { OFFICIAL_TEST_AD_CONFIG } from "../config/catalogData";

export interface ServerInstance {
  server: http.Server;
  db: NextAiDatabaseEngine;
  port: number;
}

const MIME_TYPES: Record<string, string> = {
  ".html": "text/html; charset=utf-8",
  ".js": "application/javascript; charset=utf-8",
  ".css": "text/css; charset=utf-8",
  ".json": "application/json; charset=utf-8",
  ".svg": "image/svg+xml",
  ".png": "image/png",
  ".jpg": "image/jpeg",
  ".jpeg": "image/jpeg",
  ".ogg": "audio/ogg",
  ".wav": "audio/wav",
  ".mp3": "audio/mpeg",
  ".txt": "text/plain; charset=utf-8"
};

function sendJson(res: http.ServerResponse, status: number, payload: unknown): void {
  const body = JSON.stringify(payload);
  res.writeHead(status, {
    "Content-Type": "application/json; charset=utf-8",
    "Access-Control-Allow-Origin": "*",
    "Access-Control-Allow-Methods": "GET, POST, PUT, PATCH, DELETE, OPTIONS",
    "Access-Control-Allow-Headers": "Content-Type, Authorization, X-NextAI-Client"
  });
  res.end(body);
}

function readJsonBody(req: http.IncomingMessage): Promise<Record<string, any>> {
  return new Promise((resolve) => {
    const chunks: Buffer[] = [];
    req.on("data", (chunk: Buffer) => chunks.push(chunk));
    req.on("end", () => {
      try {
        const raw = Buffer.concat(chunks).toString("utf-8").trim();
        resolve(raw ? JSON.parse(raw) : {});
      } catch {
        resolve({});
      }
    });
    req.on("error", () => resolve({}));
  });
}

export function createBoardWorldServer(backendRootDir?: string): {
  server: http.Server;
  db: NextAiDatabaseEngine;
  getBoundPort: () => number;
  setBoundPort: (p: number) => void;
} {
  const backendRoot = backendRootDir || path.resolve(__dirname, "../..");
  const convertRoot = path.resolve(backendRoot, "..");
  const workspaceRoot = path.resolve(convertRoot, "..");
  const webGameDir = path.join(workspaceRoot, "WEB-GAME-HTML");

  const engine = new NextAiDatabaseEngine(backendRoot);
  let boundPort = 4590;

  const server = http.createServer(async (req, res) => {
    if (req.method === "OPTIONS") {
      res.writeHead(204, {
        "Access-Control-Allow-Origin": "*",
        "Access-Control-Allow-Methods": "GET, POST, PUT, PATCH, DELETE, OPTIONS",
        "Access-Control-Allow-Headers": "Content-Type, Authorization, X-NextAI-Client"
      });
      res.end();
      return;
    }

    const parsedUrl = new URL(req.url || "/", `http://localhost:${boundPort}`);
    const pathname = parsedUrl.pathname;

    try {
      // 1. Health check
      if (pathname === "/api/v1/health" && req.method === "GET") {
        const summary = engine.getOlapSummary();
        sendJson(res, 200, {
          status: "ok",
          service: "NextAI Board World Studio Backend",
          version: "1.65.0",
          port: boundPort,
          activeMiniGames: engine.getAllGames().length,
          olapSummary: summary,
          timestamp: new Date().toISOString()
        });
        return;
      }

      // 2. Catalog
      if (pathname === "/api/v1/catalog" && req.method === "GET") {
        sendJson(res, 200, {
          success: true,
          count: engine.getAllGames().length,
          games: engine.getAllGames()
        });
        return;
      }

      // 3. Game by ID
      if (pathname.startsWith("/api/v1/game/") && req.method === "GET") {
        const id = pathname.replace("/api/v1/game/", "");
        const game = engine.getGameById(id);
        if (!game) {
          sendJson(res, 404, { success: false, error: "Game not found" });
          return;
        }
        sendJson(res, 200, { success: true, game });
        return;
      }

      // 4. Remote Config
      if (pathname === "/api/v1/remote-config" && req.method === "GET") {
        sendJson(res, 200, {
          success: true,
          configs: engine.getRemoteConfig(),
          ads: OFFICIAL_TEST_AD_CONFIG
        });
        return;
      }

      // 5. GeoIP Mock
      if ((pathname === "/country" || pathname === "/api/v1/geoip/country") && req.method === "GET") {
        sendJson(res, 200, {
          country_code: "VN",
          country_name: "Vietnam",
          city: "Hanoi",
          ip: "192.168.1.2",
          tier: "TIER_2"
        });
        return;
      }

      // 6. Token Vault
      if (pathname === "/api/v1/vault/balance" && req.method === "GET") {
        sendJson(res, 200, { success: true, vault: engine.getPlayerVault() });
        return;
      }

      if (pathname === "/api/v1/vault/spend" && req.method === "POST") {
        const body = await readJsonBody(req);
        const amount = Number(body.amount) || 5;
        const result = engine.mutateTokens(-amount);
        sendJson(res, result.success ? 200 : 400, result);
        return;
      }

      if (pathname === "/api/v1/vault/grant" && req.method === "POST") {
        const body = await readJsonBody(req);
        const amount = Number(body.amount) || 10;
        const result = engine.mutateTokens(amount);
        sendJson(res, 200, result);
        return;
      }

      // 7. Telemetry & Analytics
      if (pathname === "/api/v1/telemetry/session" && req.method === "POST") {
        const body = await readJsonBody(req);
        const record = engine.recordSession(
          body.game_id || "crocodile",
          body.mode || "1P",
          Number(body.difficulty) || 2,
          body.outcome || "WIN",
          Number(body.duration_sec) || 30,
          body.country_iso || "VN"
        );
        sendJson(res, 201, { success: true, record });
        return;
      }

      if (pathname === "/api/v1/telemetry/ad" && req.method === "POST") {
        const body = await readJsonBody(req);
        const record = engine.recordAdImpression(body.format || "BANNER", body.country_iso || "VN");
        sendJson(res, 201, { success: true, record });
        return;
      }

      // 8. Admin CMS Portal
      if (pathname === "/cms" && req.method === "GET") {
        const html = renderBoardWorldCmsHtml(engine);
        res.writeHead(200, { "Content-Type": "text/html; charset=utf-8" });
        res.end(html);
        return;
      }

      // 9. Web Game Portal Serving
      if (pathname === "/" || pathname === "/play") {
        const indexPath = path.join(webGameDir, "index.html");
        if (fs.existsSync(indexPath)) {
          const content = fs.readFileSync(indexPath);
          res.writeHead(200, { "Content-Type": "text/html; charset=utf-8" });
          res.end(content);
          return;
        }
      }

      // Static assets from WEB-GAME-HTML
      const sanitizedRelPath = pathname.replace(/^\/+/, "");
      const potentialFilePath = path.join(webGameDir, sanitizedRelPath);
      if (fs.existsSync(potentialFilePath) && fs.statSync(potentialFilePath).isFile()) {
        const ext = path.extname(potentialFilePath).toLowerCase();
        const mime = MIME_TYPES[ext] || "application/octet-stream";
        const content = fs.readFileSync(potentialFilePath);
        res.writeHead(200, { "Content-Type": mime });
        res.end(content);
        return;
      }

      sendJson(res, 404, { error: "Route not found", path: pathname });
    } catch (err: any) {
      sendJson(res, 500, { error: "Internal server error", message: err?.message || String(err) });
    }
  });

  return {
    server,
    db: engine,
    getBoundPort: () => boundPort,
    setBoundPort: (p: number) => {
      boundPort = p;
    }
  };
}

async function findAvailablePort(startPort: number, maxPort: number): Promise<number> {
  const isPortAvailable = (p: number): Promise<boolean> => {
    return new Promise((resolve) => {
      const tester = http.createServer();
      tester.once("error", () => resolve(false));
      tester.once("listening", () => {
        tester.close(() => resolve(true));
      });
      tester.listen(p, "0.0.0.0");
    });
  };

  for (let port = startPort; port <= maxPort; port++) {
    const ok = await isPortAvailable(port);
    if (ok) return port;
  }
  return startPort;
}

export async function startServer(preferredPort = 4590): Promise<ServerInstance> {
  const chosenPort = await findAvailablePort(preferredPort, 9999);
  const { server, db, setBoundPort } = createBoardWorldServer();
  setBoundPort(chosenPort);

  return new Promise((resolve) => {
    server.listen(chosenPort, "0.0.0.0", () => {
      console.log(`[NextAI Board World Studio] HTTP Server running on http://localhost:${chosenPort}`);
      console.log(`  - API Health: http://localhost:${chosenPort}/api/v1/health`);
      console.log(`  - CMS Portal: http://localhost:${chosenPort}/cms`);
      console.log(`  - WebGame 52: http://localhost:${chosenPort}/play`);
      resolve({ server, db, port: chosenPort });
    });
  });
}

if (require.main === module) {
  startServer().catch((err) => {
    console.error("[NextAI] Fatal server startup error:", err);
    process.exit(1);
  });
}
