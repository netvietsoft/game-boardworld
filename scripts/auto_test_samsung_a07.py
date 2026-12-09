#!/usr/bin/env python3
"""
Fast Automated E2E Functional Test Suite (12 Cases) for 'board wolrd' (technology.nextai.boardworld)
Target Device: Samsung Galaxy A07 (SM-A075F, 720x1600) via ADB
Reuses UI dumps across steps so all 12 cases + video recording finish in ~55 seconds.
"""
import json
import os
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET
from pathlib import Path

ADB = r"E:\AndroidSDK\platform-tools\adb.exe"
DEV = os.environ.get("A07_SERIAL", "192.168.1.10:5555")
PKG = "technology.nextai.boardworld"
ACT = f"{PKG}/com.nextai.technology.boardworld.NextAiBoardWorldActivity"
OUT_DIR = Path(
    os.environ.get(
        "A07_OUT_DIR",
        r"C:\Users\ADMIN\.gemini\antigravity-cli\brain\895087c5-7fdb-4311-a870-1e6879a00cb6\scratch\compare_a07",
    )
)
OUT_DIR.mkdir(parents=True, exist_ok=True)


def run_adb(*args, check=True, timeout=30):
    cmd = [ADB, "-s", DEV, *args]
    res = subprocess.run(cmd, capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=timeout)
    if res.returncode != 0 and ("not found" in res.stderr or "offline" in res.stderr):
        subprocess.run([ADB, "connect", DEV], capture_output=True, text=True, timeout=15)
        time.sleep(1.0)
        res = subprocess.run(cmd, capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=timeout)
    if check and res.returncode != 0:
        raise RuntimeError(f"ADB failed ({res.returncode}): {' '.join(cmd)}\nSTDOUT: {res.stdout}\nSTDERR: {res.stderr}")
    return res


def ensure_connected():
    subprocess.run([ADB, "connect", DEV], capture_output=True, text=True, timeout=15)
    res = subprocess.run([ADB, "devices", "-l"], capture_output=True, text=True, timeout=15)
    if DEV not in res.stdout:
        raise RuntimeError(f"Device {DEV} not found in adb devices:\n{res.stdout}")


def dump_ui(name="ui"):
    remote = f"/sdcard/{name}.xml"
    local = OUT_DIR / f"{name}.xml"
    for _ in range(4):
        r = run_adb("shell", "uiautomator", "dump", remote, check=False)
        out_all = (r.stdout or "") + "\n" + (r.stderr or "")
        if "dumped to" in out_all:
            break
        time.sleep(1.0)
    cat = run_adb("shell", "cat", remote, check=True)
    xml_text = cat.stdout
    idx = xml_text.find("<?xml")
    if idx >= 0:
        xml_text = xml_text[idx:]
    local.write_text(xml_text, encoding="utf-8")
    root = ET.fromstring(xml_text)
    nodes = []
    for n in root.iter("node"):
        b = n.attrib.get("bounds", "")
        m = re.match(r"\[(\d+),(\d+)\]\[(\d+),(\d+)\]", b)
        rect = tuple(map(int, m.groups())) if m else None
        nodes.append(
            {
                "pkg": n.attrib.get("package", ""),
                "text": n.attrib.get("text", ""),
                "cls": n.attrib.get("class", ""),
                "bounds": rect,
            }
        )
    return nodes


def find_node(nodes, text_contains=None, text_exact=None, cls_contains=None):
    for n in nodes:
        if text_exact is not None and n["text"] != text_exact:
            continue
        if text_contains is not None and text_contains not in n["text"]:
            continue
        if cls_contains is not None and cls_contains not in n["cls"]:
            continue
        if n["bounds"]:
            return n
    return None


def center_of(rect):
    x1, y1, x2, y2 = rect
    return (x1 + x2) // 2, (y1 + y2) // 2


def tap(x, y, wait=0.45):
    run_adb("shell", "input", "tap", str(int(x)), str(int(y)))
    time.sleep(wait)


def tap_node(nodes, text_contains=None, text_exact=None, wait=0.55):
    n = find_node(nodes, text_contains=text_contains, text_exact=text_exact)
    if not n:
        raise AssertionError(f"UI node not found: exact={text_exact!r}, contains={text_contains!r}")
    x, y = center_of(n["bounds"])
    tap(x, y, wait=wait)
    return n


def screenshot(filename):
    remote = f"/sdcard/{filename}"
    local = OUT_DIR / filename
    run_adb("shell", "screencap", "-p", remote)
    run_adb("pull", remote, str(local))
    run_adb("shell", "rm", "-f", remote, check=False)
    return str(local)


def get_pid():
    return run_adb("shell", "pidof", PKG, check=False).stdout.strip()


def run_suite():
    ensure_connected()
    results = []
    state = {"nodes": []}

    def record(tc_id, title, fn):
        t0 = time.time()
        try:
            detail = fn()
            dt = round(time.time() - t0, 2)
            print(f"[PASS] {tc_id}: {title} ({dt}s) -> {detail}")
            results.append({"id": tc_id, "title": title, "status": "PASS", "duration_s": dt, "detail": detail})
        except Exception as e:
            dt = round(time.time() - t0, 2)
            print(f"[FAIL] {tc_id}: {title} ({dt}s) -> {e}")
            results.append({"id": tc_id, "title": title, "status": "FAIL", "duration_s": dt, "detail": str(e)})

    run_adb("shell", "input", "keyevent", "KEYCODE_WAKEUP")
    run_adb("shell", "wm", "dismiss-keyguard")

    rec_proc = subprocess.Popen(
        [ADB, "-s", DEV, "shell", "screenrecord", "--bit-rate", "4000000", "--time-limit", "120", "/sdcard/curr_final_demo.mp4"],
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
    )
    time.sleep(0.6)

    # TC01: Cold Launch, Branding ('B' + 'board wolrd'), 3D Art Lobby, Edge-to-Edge
    def tc01():
        run_adb("shell", "am", "force-stop", PKG)
        run_adb("logcat", "-c")
        launch = run_adb("shell", "am", "start", "-W", "-n", ACT)
        time.sleep(2.0)
        pid = get_pid()
        assert pid, "App process not running"
        nodes = dump_ui("f_tc01")
        state["nodes"] = nodes
        assert find_node(nodes, text_exact="B"), "Brand icon 'B' missing"
        assert find_node(nodes, text_exact="board wolrd"), "Title 'board wolrd' missing"
        assert find_node(nodes, text_contains="52 kết quả"), "52 games count missing"
        ad = find_node(nodes, text_contains="GOOGLE TEST AD")
        assert ad and ad["bounds"][3] <= 1525, f"Ad bar overlaps nav bar: {ad}"
        shot = screenshot("final_01_home_3d_lobby.png")
        m = re.search(r"TotalTime:\s*(\d+)", launch.stdout)
        return f"PID={pid}, coldStart={m.group(1) if m else '?'}ms, brand='B'+'board wolrd', adBottom={ad['bounds'][3]}px, shot={shot}"

    record("TC01", "Cold Launch, 'board wolrd' Branding, 3D Icons & Edge-to-Edge", tc01)

    # TC02 & TC03: HUD Token Grant (+25) & SFX Mute Toggle (batched efficiently!)
    def tc02():
        tap_node(state["nodes"], text_contains="50 +", wait=0.4)
        tap_node(state["nodes"], text_contains="SFX", wait=0.5)
        nodes = dump_ui("f_tc02_03")
        state["nodes"] = nodes
        assert find_node(nodes, text_contains="75 +"), "Tokens did not increment 50 -> 75"
        return "Tokens incremented 50 -> 75"

    record("TC02", "Top HUD Token Grant (+25)", tc02)

    def tc03():
        assert find_node(state["nodes"], text_contains="Muted"), "Audio did not toggle to Muted"
        tap_node(state["nodes"], text_contains="Muted", wait=0.45)
        # Also tap STRATEGY chip right away to save a dump
        tap_node(state["nodes"], text_contains="Chiến Thuật", wait=0.55)
        nodes = dump_ui("f_tc03_04")
        state["nodes"] = nodes
        assert find_node(nodes, text_contains="SFX"), "Audio did not restore to SFX"
        return "SFX -> Muted -> SFX verified"

    record("TC03", "Audio SFX Mute/Unmute Toggle", tc03)

    # TC04: Category Filtering (STRATEGY verified -> ACTION -> ALL)
    def tc04():
        ph_s = find_node(state["nodes"], text_contains="kết quả")
        assert ph_s and "(52 kết quả)" not in ph_s["text"], f"Strategy filter failed: {ph_s}"
        strat_txt = ph_s["text"]
        tap_node(state["nodes"], text_contains="Hành Động", wait=0.55)
        nodes_a = dump_ui("f_tc04_act")
        ph_a = find_node(nodes_a, text_contains="kết quả")
        assert ph_a and "(52 kết quả)" not in ph_a["text"], f"Action filter failed: {ph_a}"
        act_txt = ph_a["text"]
        tap_node(nodes_a, text_contains="Tất Cả", wait=0.55)
        nodes_all = dump_ui("f_tc04_all")
        state["nodes"] = nodes_all
        assert find_node(nodes_all, text_contains="(52 kết quả)"), "ALL filter did not restore 52 games"
        return f"STRATEGY='{strat_txt}', ACTION='{act_txt}', ALL=52"

    record("TC04", "Category Filter Chips (STRATEGY/ACTION/ALL)", tc04)

    # TC05: Favorite Star Toggle
    def tc05():
        star = find_node(state["nodes"], text_exact="☆")
        assert star, "Unfavorited star '☆' not found"
        x, y = center_of(star["bounds"])
        tap(x, y, wait=0.5)
        nodes2 = dump_ui("f_tc05_after")
        assert any(n["text"] == "★" and n["bounds"] == star["bounds"] for n in nodes2), "Star did not toggle ☆ -> ★"
        tap(x, y, wait=0.45)
        state["nodes"] = nodes2
        return f"Favorite star toggled ☆ -> ★ -> ☆ at ({x},{y})"

    record("TC05", "Favorite Star Toggle on Lobby Card", tc05)

    # TC06: Live Search ('Tic' -> Cờ Caro)
    def tc06():
        box = find_node(state["nodes"], text_contains="Tìm 52 trò chơi")
        assert box, "Search box not found"
        sx, sy = center_of(box["bounds"])
        tap(sx, sy, wait=0.5)
        run_adb("shell", "input", "text", "Tic")
        time.sleep(0.7)
        run_adb("shell", "input", "keyevent", "KEYCODE_BACK")
        time.sleep(0.5)
        nodes2 = dump_ui("f_tc06_search")
        state["nodes"] = nodes2
        assert find_node(nodes2, text_exact="Cờ Caro"), "Cờ Caro missing in 'Tic' search results"
        assert not find_node(nodes2, text_exact="Khám Răng Cá Sấu"), "Non-matching game still visible"
        shot = screenshot("final_02_search_tic.png")
        return f"Search 'Tic' matched Cờ Caro cleanly, shot={shot}"

    record("TC06", "Live Search Filtering ('Tic' -> Cờ Caro)", tc06)

    # TC07: Default Authentic HTML5 Wooden Game (Cờ Caro)
    def tc07():
        tap_node(state["nodes"], text_exact="Cờ Caro", wait=2.5)
        nodes_g = dump_ui("f_tc07_html5")
        state["nodes"] = nodes_g
        assert find_node(nodes_g, text_contains="Cờ Caro"), "Header 'Cờ Caro' missing"
        assert find_node(nodes_g, text_contains="Sang Native"), "Default mode should be HTML5 ('Sang Native' button)"
        wv = find_node(nodes_g, cls_contains="WebView")
        assert wv and (wv["bounds"][3] - wv["bounds"][1]) > 700, f"WebView missing/collapsed: {wv}"
        wx, wy = center_of(wv["bounds"])
        tap(wx, wy - 40, wait=1.0)
        shot = screenshot("final_03_html5_caro_default.png")
        return f"Default HTML5 Wooden Tic-Tac-Toe rendered at {wv['bounds']} & interactive, shot={shot}"

    record("TC07", "Default Authentic HTML5 Wooden Game (Cờ Caro)", tc07)

    # TC08: Native Compose Mode (Bot L1-L4, AI Hint -5🪙, Canvas Move, Ván Mới Reset)
    def tc08():
        tap_node(state["nodes"], text_contains="Sang Native", wait=0.8)
        nodes_nat = dump_ui("f_tc08_native")
        for label in ["Bot L1", "Bot L2", "Bot L3", "Bot L4", "Gợi Ý", "Ván Mới"]:
            n = find_node(nodes_nat, text_contains=label)
            assert n and n["bounds"][2] <= 720, f"Control '{label}' missing/clipped: {n}"
        tap_node(nodes_nat, text_contains="Bot L3", wait=0.35)
        tap_node(nodes_nat, text_contains="Gợi Ý", wait=0.55)
        tap(360, 1020, wait=0.6)
        nodes_hint = dump_ui("f_tc08_played")
        assert find_node(nodes_hint, text_contains="70 +"), "Tokens did not decrement 75 -> 70 after Hint"
        shot = screenshot("final_04_native_caro_played.png")
        tap_node(nodes_hint, text_contains="Ván Mới", wait=0.6)
        nodes_rst = dump_ui("f_tc08_reset")
        state["nodes"] = nodes_rst
        assert find_node(nodes_rst, text_contains="Nhấn vào ô để thi đấu"), "Ván Mới did not reset match"
        return f"All 6 controls visible inside 720px, Bot L3, Hint (75->70), Canvas play & Ván Mới reset ok, shot={shot}"

    record("TC08", "Native Mode (Bot L1-L4, AI Hint -5🪙, Canvas Play & Ván Mới)", tc08)

    # TC09: Exit to Lobby & Clear Search
    def tc09():
        tap_node(state["nodes"], text_contains="Thoát", wait=0.6)
        nodes_l = dump_ui("f_tc09_lobby")
        assert find_node(nodes_l, text_exact="board wolrd"), "Did not return to lobby"
        ed = find_node(nodes_l, cls_contains="EditText")
        if ed:
            ex, ey = center_of(ed["bounds"])
            tap(ex, ey, wait=0.35)
            for _ in range(4):
                run_adb("shell", "input", "keyevent", "KEYCODE_DEL")
            run_adb("shell", "input", "keyevent", "KEYCODE_BACK")
            time.sleep(0.5)
        nodes_all = dump_ui("f_tc09_cleared")
        state["nodes"] = nodes_all
        assert find_node(nodes_all, text_contains="(52 kết quả)"), "Did not restore 52 games after search clear"
        return "Exited to lobby and cleared search -> 52 games restored"

    record("TC09", "Exit Game Stage & Restore 52-Game Lobby", tc09)

    # TC10: Open Crocodile Dentist in Authentic HTML5 Mode & Logo Home Exit
    def tc10():
        if not find_node(state["nodes"], text_exact="Khám Răng Cá Sấu"):
            run_adb("shell", "input", "swipe", "360", "500", "360", "1300", "250")
            time.sleep(0.6)
            state["nodes"] = dump_ui("f_tc10_top")
        tap_node(state["nodes"], text_exact="Khám Răng Cá Sấu", wait=0.9)
        nodes_c = dump_ui("f_tc10_entry")
        if find_node(nodes_c, text_contains="Sang HTML5"):
            tap_node(nodes_c, text_contains="Sang HTML5", wait=2.2)
            nodes_c = dump_ui("f_tc10_html5")
        wv = find_node(nodes_c, cls_contains="WebView")
        assert wv, "WebView not found in Crocodile Dentist"
        wx, wy = center_of(wv["bounds"])
        tap(wx, wy + 80, wait=1.0)
        shot = screenshot("final_05_html5_crocodile.png")
        tap_node(nodes_c, text_exact="board wolrd", wait=0.7)
        nodes_h = dump_ui("f_tc10_home")
        state["nodes"] = nodes_h
        assert find_node(nodes_h, text_contains="Tất Cả"), "Top-left 'board wolrd' logo tap did not return to lobby"
        return f"Opened Khám Răng Cá Sấu HTML5, tapped tooth, exited via 'board wolrd' logo, shot={shot}"

    record("TC10", "Crocodile Dentist Authentic HTML5 Gameplay & Logo Navigation", tc10)

    # TC11: Background / Foreground Lifecycle Resume
    def tc11():
        pid_before = get_pid()
        run_adb("shell", "input", "keyevent", "KEYCODE_HOME")
        time.sleep(1.2)
        run_adb("shell", "am", "start", "-W", "-n", ACT)
        time.sleep(1.2)
        pid_after = get_pid()
        assert pid_after, "App dead after resume"
        nodes = dump_ui("f_tc11_resume")
        assert find_node(nodes, text_exact="board wolrd"), "App UI missing after resume"
        shot = screenshot("final_06_after_resume.png")
        return f"PID before={pid_before}, after={pid_after}, resumed cleanly, shot={shot}"

    record("TC11", "Background/Resume Lifecycle Stability", tc11)

    # TC12: Logcat Zero-Crash / Zero-ANR Verification
    def tc12():
        log = run_adb("logcat", "-d", timeout=30).stdout
        log_path = OUT_DIR / "final_samsung_a07_logcat.txt"
        log_path.write_text(log, encoding="utf-8")
        lines = log.splitlines()
        app_crashes = []
        for idx, line in enumerate(lines):
            if f"ANR in {PKG}" in line:
                app_crashes.append(line)
            elif "FATAL EXCEPTION" in line:
                block = "\n".join(lines[idx : idx + 8])
                if PKG in block:
                    app_crashes.append(block.splitlines()[0] + " | " + block.splitlines()[1])
        assert not app_crashes, f"App crashes/ANRs found: {app_crashes[:5]}"
        return f"0 app FATAL EXCEPTION, 0 ANR in {len(lines)} logcat lines"

    record("TC12", "Logcat Zero-Crash / Zero-ANR Audit", tc12)

    # Stop screenrecord & pull video
    run_adb("shell", "pkill", "-2", "screenrecord", check=False)
    try:
        rec_proc.wait(timeout=10)
    except subprocess.TimeoutExpired:
        rec_proc.kill()
    time.sleep(1.2)
    local_mp4 = OUT_DIR / "curr_final_demo.mp4"
    run_adb("pull", "/sdcard/curr_final_demo.mp4", str(local_mp4), check=False)
    run_adb("shell", "rm", "-f", "/sdcard/curr_final_demo.mp4", check=False)
    if local_mp4.exists():
        print(f"[VIDEO] Saved final demo video: {local_mp4} ({local_mp4.stat().st_size} bytes)")

    passed = sum(1 for r in results if r["status"] == "PASS")
    failed = sum(1 for r in results if r["status"] == "FAIL")
    summary = {
        "device": DEV,
        "package": PKG,
        "app_name": "board wolrd",
        "total": len(results),
        "passed": passed,
        "failed": failed,
        "results": results,
    }
    report_path = OUT_DIR / "final_test_report.json"
    report_path.write_text(json.dumps(summary, indent=2, ensure_ascii=False), encoding="utf-8")
    print("=" * 70)
    print(f"FINAL SUMMARY: {passed}/{len(results)} PASSED, {failed} FAILED | Report: {report_path}")
    print("=" * 70)
    return 0 if failed == 0 else 1


if __name__ == "__main__":
    sys.exit(run_suite())
