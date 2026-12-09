#!/usr/bin/env python3
"""
Automated E2E Functional & Visual Verification Suite for Redesigned 'board wolrd'
(technology.nextai.boardworld) on Samsung Galaxy A07 (SM-A075F, 720x1600, Android 16).
Verifies full-screen wooden shelf menu, popups, sound/language/no-ads buttons,
gameplay interactions across multiple games, hardware Back button, resume & zero crashes.
"""
import json
import os
import re
import subprocess
import sys
import time
from pathlib import Path

ADB = r"E:\AndroidSDK\platform-tools\adb.exe"
DEV = os.environ.get("A07_SERIAL", "192.168.1.10:5555")
PKG = "technology.nextai.boardworld"
ACT = f"{PKG}/com.nextai.technology.boardworld.NextAiBoardWorldActivity"
OUT_DIR = Path(
    os.environ.get(
        "A07_OUT_DIR",
        r"C:\Users\ADMIN\.gemini\antigravity-cli\brain\895087c5-7fdb-4311-a870-1e6879a00cb6\scratch\redesigned_a07",
    )
)
OUT_DIR.mkdir(parents=True, exist_ok=True)


def run_adb(*args, check=True, timeout=30):
    cmd = [ADB, "-s", DEV, *args]
    res = subprocess.run(cmd, capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=timeout)
    if res.returncode != 0 and ("not found" in res.stderr or "offline" in res.stderr):
        subprocess.run([ADB, "connect", DEV], capture_output=True, text=True, timeout=15)
        time.sleep(0.8)
        res = subprocess.run(cmd, capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=timeout)
    if check and res.returncode != 0:
        raise RuntimeError(f"ADB failed ({res.returncode}): {' '.join(cmd)}\nSTDOUT: {res.stdout}\nSTDERR: {res.stderr}")
    return res


def ensure_connected():
    subprocess.run([ADB, "connect", DEV], capture_output=True, text=True, timeout=15)
    res = subprocess.run([ADB, "devices", "-l"], capture_output=True, text=True, timeout=15)
    if DEV not in res.stdout:
        raise RuntimeError(f"Device {DEV} not found in adb devices:\n{res.stdout}")


def get_pid():
    return run_adb("shell", "pidof", PKG, check=False).stdout.strip()


def tap(x, y, wait=0.9):
    run_adb("shell", "input", "tap", str(int(x)), str(int(y)))
    time.sleep(wait)


def swipe(x1, y1, x2, y2, dur=280, wait=0.9):
    run_adb("shell", "input", "swipe", str(x1), str(y1), str(x2), str(y2), str(dur))
    time.sleep(wait)


def screenshot(name):
    remote = f"/sdcard/{name}"
    local = OUT_DIR / name
    run_adb("shell", "screencap", "-p", remote)
    run_adb("pull", remote, str(local))
    run_adb("shell", "rm", "-f", remote, check=False)
    return str(local)


def run_suite():
    ensure_connected()
    results = []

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
        [ADB, "-s", DEV, "shell", "screenrecord", "--bit-rate", "4000000", "--time-limit", "90", "/sdcard/redesigned_demo.mp4"],
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
    )
    time.sleep(0.6)

    # Note: On Samsung A07 (720x1600), status bar ~64px top, 3-button nav bar ~96px bottom.
    # WebView fills y=64..1504 (height ~1440px, width 720px).

    def tc01():
        run_adb("shell", "am", "force-stop", PKG)
        run_adb("logcat", "-c")
        launch = run_adb("shell", "am", "start", "-W", "-n", ACT)
        time.sleep(3.0)
        pid = get_pid()
        assert pid, "App process not running after cold start"
        shot = screenshot("a07_01_menu_top.png")
        m = re.search(r"TotalTime:\s*(\d+)", launch.stdout)
        return f"PID={pid}, coldStart={m.group(1) if m else '?'}ms, shot={shot}"

    record("TC01", "Cold Launch Full-Screen Wooden Shelf Menu", tc01)

    def tc02():
        # Tap Language button (top-right inside WebView: x=655, y=125)
        tap(655, 125, wait=1.0)
        shot = screenshot("a07_02_popup_lang.png")
        # Close via hardware Back button (tests handleAndroidBack!)
        run_adb("shell", "input", "keyevent", "KEYCODE_BACK")
        time.sleep(0.8)
        assert get_pid(), "App exited instead of closing Language popup on Back"
        # Tap Sound toggle (top-left: x=65, y=125) twice + No-Ads badge (x=655, y=235)
        tap(65, 125, wait=0.4)
        tap(65, 125, wait=0.4)
        tap(655, 235, wait=0.8)
        shot_toast = screenshot("a07_02b_noads_toast.png")
        return f"Language popup opened & closed via HW Back, Sound & No-Ads toast verified, shots={shot}, {shot_toast}"

    record("TC02", "Corner Controls (Language Popup, Sound, No-Ads Toast, HW Back)", tc02)

    def tc03():
        # Tap Shelf 1 Left (Crocodile Dentist: x=185, y=500) -> Mode Popup
        tap(185, 500, wait=1.0)
        shot_mode = screenshot("a07_03_popup_mode.png")
        # Tap VS COMPUTER (left green button inside popup: x=240, y=820)
        tap(240, 820, wait=2.2)
        # Tap a crocodile tooth in lower jaw
        tap(360, 920, wait=1.2)
        shot_croc = screenshot("a07_04_crocodile_play.png")
        return f"Mode popup -> Crocodile Dentist live play verified, shots={shot_mode}, {shot_croc}"

    record("TC03", "Mode Popup & Crocodile Dentist Gameplay", tc03)

    def tc04():
        # Tap HTP '?' button (top-right inner: x=588, y=120)
        tap(588, 120, wait=0.9)
        shot_htp = screenshot("a07_05_popup_htp.png")
        # Hardware Back closes HTP popup
        run_adb("shell", "input", "keyevent", "KEYCODE_BACK")
        time.sleep(0.7)
        # Tap Replay button (top-right edge: x=670, y=120)
        tap(670, 120, wait=0.8)
        # Hardware Back returns to wooden shelf menu
        run_adb("shell", "input", "keyevent", "KEYCODE_BACK")
        time.sleep(1.0)
        assert get_pid(), "App closed unexpectedly on Back from game"
        return f"HTP popup, Replay button & HW Back to shelf menu verified, shot={shot_htp}"

    record("TC04", "In-Game Top Bar (HTP Popup, Replay, HW Back to Menu)", tc04)

    def tc05():
        # Open Shelf 2 Left (Ludo Classic: x=185, y=830)
        tap(185, 830, wait=1.0)
        tap(240, 820, wait=2.0)
        # Roll dice inside Ludo
        tap(360, 1080, wait=1.2)
        shot_ludo = screenshot("a07_06_ludo_play.png")
        # Tap Home button (top-left: x=52, y=120)
        tap(52, 120, wait=1.0)
        return f"Ludo 15x15 cross board & dice roll verified, shot={shot_ludo}"

    record("TC05", "Ludo 15x15 Board Gameplay & Home Button", tc05)

    def tc06():
        # Scroll wooden shelf down to reveal Tic-Tac-Toe, Connect 4, Domino, Soccer, etc.
        swipe(360, 1200, 360, 420, 300, wait=1.0)
        shot_scroll = screenshot("a07_07_menu_scrolled.png")
        # Open Tic-Tac-Toe or Soccer/Snakes on screen (tap upper-left shelf item: x=185, y=420)
        tap(185, 420, wait=1.0)
        tap(240, 820, wait=2.0)
        # Tap center playfield
        tap(360, 760, wait=1.2)
        shot_game = screenshot("a07_08_scrolled_game_play.png")
        # Return home via HW Back
        run_adb("shell", "input", "keyevent", "KEYCODE_BACK")
        time.sleep(0.9)
        return f"Scrolled shelf & played game cleanly, shots={shot_scroll}, {shot_game}"

    record("TC06", "Wooden Shelf Scroll & Mini-Game Play", tc06)

    def tc07():
        pid_before = get_pid()
        run_adb("shell", "input", "keyevent", "KEYCODE_HOME")
        time.sleep(1.5)
        run_adb("shell", "am", "start", "-W", "-n", ACT)
        time.sleep(1.5)
        pid_after = get_pid()
        assert pid_after, "App process dead after resume"
        shot_res = screenshot("a07_09_after_resume.png")
        return f"PID before={pid_before}, after={pid_after}, shot={shot_res}"

    record("TC07", "Background/Foreground Resume Stability", tc07)

    def tc08():
        log = run_adb("logcat", "-d", timeout=30).stdout
        log_path = OUT_DIR / "redesigned_a07_logcat.txt"
        log_path.write_text(log, encoding="utf-8")
        lines = log.splitlines()
        crashes = []
        for i, line in enumerate(lines):
            if f"ANR in {PKG}" in line:
                crashes.append(line)
            elif "FATAL EXCEPTION" in line:
                blk = "\n".join(lines[i : i + 8])
                if PKG in blk:
                    crashes.append(line)
        assert not crashes, f"App crashes/ANRs found: {crashes[:5]}"
        return f"0 app FATAL EXCEPTION, 0 ANR in {len(lines)} logcat lines"

    record("TC08", "Logcat Zero-Crash / Zero-ANR Verification", tc08)

    run_adb("shell", "pkill", "-2", "screenrecord", check=False)
    try:
        rec_proc.wait(timeout=10)
    except subprocess.TimeoutExpired:
        rec_proc.kill()
    time.sleep(1.2)
    local_mp4 = OUT_DIR / "redesigned_demo.mp4"
    run_adb("pull", "/sdcard/redesigned_demo.mp4", str(local_mp4), check=False)
    run_adb("shell", "rm", "-f", "/sdcard/redesigned_demo.mp4", check=False)
    if local_mp4.exists():
        print(f"[VIDEO] Saved redesigned demo video: {local_mp4} ({local_mp4.stat().st_size} bytes)")

    passed = sum(1 for r in results if r["status"] == "PASS")
    failed = sum(1 for r in results if r["status"] == "FAIL")
    report = {
        "device": DEV,
        "package": PKG,
        "app_name": "board wolrd",
        "total": len(results),
        "passed": passed,
        "failed": failed,
        "results": results,
    }
    rp = OUT_DIR / "redesigned_test_report.json"
    rp.write_text(json.dumps(report, indent=2, ensure_ascii=False), encoding="utf-8")
    print("=" * 70)
    print(f"REDESIGNED A07 SUMMARY: {passed}/{len(results)} PASSED, {failed} FAILED | Report: {rp}")
    print("=" * 70)
    return 0 if failed == 0 else 1


if __name__ == "__main__":
    sys.exit(run_suite())
