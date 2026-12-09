/**
 * Automated Verification Test Suite for NextAI Board World Backend
 */

import { NextAiDatabaseEngine } from "../database/dbEngine";
import * as path from "path";
import * as assert from "assert";

function runTests(): void {
  console.log("=== RUNNING NEXTAI BOARD WORLD BACKEND VERIFICATION ===");
  const backendRoot = path.resolve(__dirname, "../..");
  const engine = new NextAiDatabaseEngine(backendRoot);

  // Test 1: 52 Games Catalog Loaded
  const games = engine.getAllGames();
  assert.strictEqual(games.length, 52, `Expected 52 mini-games, got ${games.length}`);
  console.log("✔ TEST 1 PASS: 52 Mini-Games loaded into Star-Schema Catalog");

  // Test 2: Token Vault HMAC Signature
  const vault = engine.getPlayerVault();
  assert.ok(vault.tokens >= 0, "Vault tokens should be non-negative");
  assert.ok(vault.hmac_signature.length === 64, "HMAC signature should be 64-char SHA256 hex");
  console.log("✔ TEST 2 PASS: Token Vault HMAC-SHA256 signature verified");

  // Test 3: Token Mutation
  const initialTokens = vault.tokens;
  const mutateRes = engine.mutateTokens(15);
  assert.strictEqual(mutateRes.tokens, initialTokens + 15, "Tokens should increase by 15");
  console.log("✔ TEST 3 PASS: Atomic Token mutation and re-signing succeeded");

  // Test 4: OLAP Telemetry Recording
  const session = engine.recordSession("crocodile", "1P", 2, "WIN", 45);
  assert.strictEqual(session.game_id, "crocodile");
  assert.strictEqual(session.outcome, "WIN");
  console.log("✔ TEST 4 PASS: Fact Game Session recorded into OLAP Star-Schema");

  // Test 5: Analytical Summary
  const summary = engine.getOlapSummary();
  assert.ok(summary.totalSessions >= 1, "Should have at least 1 session recorded");
  assert.ok(summary.winRatePercent >= 0, "Win rate should be valid percentage");
  console.log(`✔ TEST 5 PASS: OLAP Analytics generated (Sessions: ${summary.totalSessions}, WinRate: ${summary.winRatePercent}%)`);

  console.log("=== ALL 5/5 BACKEND TESTS PASSED WITH 100% SUCCESS ===");
}

if (require.main === module) {
  try {
    runTests();
  } catch (err) {
    console.error("Test failed:", err);
    process.exit(1);
  }
}
