#!/usr/bin/env python3
"""
Test & Screen Capture/Recording Script for Original Game (com.boardworld v1.65)
Target Device: Samsung Galaxy A07 (SM-A075F, 720x1600) via ADB
"""
import os
import subprocess
import sys
import time
from pathlib import Path

ADB = r"E:\AndroidSDK\platform-tools\adb.exe"
DEV = os.environ.get("A07_SERIAL", "192.168.1.10:5555")
PKG = "com.boardworld"
ACT = f"{PKG}/com.mygdx.android.AndroidLauncher"
OUT_DIR = Path(
    os.environ.get(
        "COMPARE_OUT_DIR",
        r"C:\Users\ADMIN\.gemini\antigravity-cli\brain\895087c5-7fdb-4311-a870-1e6879a00cb6\scratch\compare_a07",
    )
)
OUT_DIR.mkdir(parents=True, exist_ok=True)


def run_adb(*args, check=True, timeout=30):
    cmd = [ADB, "-s", DEV, *args]
    res = subprocess.run(cmd, capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=timeout)
    if check and res.returncode != 0:
        raise RuntimeError(f"ADB failed ({res.returncode}): {' '.join(cmd)}\nSTDOUT: {res.stdout}\nSTDERR: {res.stderr}")
    return res


def ensure_connected():
    subprocess.run([ADB, "connect", DEV], capture_output=True, text=True, timeout=15)
    res = subprocess.run([ADB, "devices", "-l"], capture_output=True, text=True, timeout=15)
    if DEV not in res.stdout:
        raise RuntimeError(f"Device {DEV} not found:\n{res.stdout}")


def screenshot(filename):
    remote = f"/sdcard/{filename}"
    local = OUT_DIR / filename
    run_adb("shell", "screencap", "-p", remote)
    run_adb("pull", remote, str(local))
    run_adb("shell", "rm", "-f", remote, check=False)
    print(f"[SHOT] {local} ({local.stat().st_size} bytes)")
    return str(local)


def main():
    ensure_connected()
    run_adb("shell", "input", "keyevent", "KEYCODE_WAKEUP")
    run_adb("shell", "wm", "dismiss-keyguard")
    run_adb("shell", "am", "force-stop", PKG)
    run_adb("logcat", "-c")

    # Start screenrecord in background (45s max)
    rec_proc = subprocess.Popen(
        [ADB, "-s", DEV, "shell", "screenrecord", "--bit-rate", "4000000", "--time-limit", "45", "/sdcard/orig_demo.mp4"],
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
    )
    time.sleep(1.0)

    print("[ORIG] Launching com.boardworld...")
    launch = run_adb("shell", "am", "start", "-W", "-n", ACT)
    print(launch.stdout.strip())
    time.sleep(10.0)

    pid = run_adb("shell", "pidof", PKG, check=False).stdout.strip()
    print(f"[ORIG] PID after launch: {pid}")
    screenshot("orig_01_menu.png")

    # Tap first game on shelf 1 (Crocodile Dentist) at (190, 680)
    print("[ORIG] Tapping Shelf 1 Left (Crocodile Dentist) at (190, 680)...")
    run_adb("shell", "input", "tap", "190", "680")
    time.sleep(3.5)
    screenshot("orig_02_crocodile_htp.png")

    # Close HOW TO PLAY popup (red X at 612, 405), then tap START (360, 1265)
    print("[ORIG] Closing HOW TO PLAY popup (612, 405) & tapping START (360, 1265)...")
    run_adb("shell", "input", "tap", "612", "405")
    time.sleep(2.0)
    run_adb("shell", "input", "tap", "360", "1265")
    time.sleep(3.0)
    screenshot("orig_03_crocodile_play.png")

    # Press a couple of crocodile teeth
    run_adb("shell", "input", "tap", "280", "1050")
    time.sleep(1.5)
    run_adb("shell", "input", "tap", "430", "1050")
    time.sleep(2.0)
    screenshot("orig_04_crocodile_bitten_or_active.png")

    # Tap Home button at top-right (665, 55) to return to shelf menu
    print("[ORIG] Returning to Menu (665, 55) & opening Tic-Tac-Toe (190, 1040)...")
    run_adb("shell", "input", "tap", "665", "55")
    time.sleep(3.0)
    # Tap Tic-Tac-Toe on Shelf 2 Left (190, 1040)
    run_adb("shell", "input", "tap", "190", "1040")
    time.sleep(3.0)
    screenshot("orig_05_ttt_popup.png")
    # Tap VS Computer button (left button on mode popup ~240, 860)
    run_adb("shell", "input", "tap", "240", "860")
    time.sleep(3.0)
    screenshot("orig_06_ttt_play.png")

    # Stop screenrecord cleanly (SIGINT via pkill -2 on device)
    run_adb("shell", "pkill", "-2", "screenrecord", check=False)
    try:
        rec_proc.wait(timeout=10)
    except subprocess.TimeoutExpired:
        rec_proc.kill()
    time.sleep(1.5)

    local_mp4 = OUT_DIR / "orig_demo.mp4"
    pull_r = run_adb("pull", "/sdcard/orig_demo.mp4", str(local_mp4), check=False)
    run_adb("shell", "rm", "-f", "/sdcard/orig_demo.mp4", check=False)
    if local_mp4.exists():
        print(f"[VIDEO] {local_mp4} ({local_mp4.stat().st_size} bytes)")
    else:
        print(f"[VIDEO WARN] Could not pull orig_demo.mp4: {pull_r.stderr}")

    log = run_adb("logcat", "-d", timeout=30).stdout
    (OUT_DIR / "orig_logcat.txt").write_text(log, encoding="utf-8")
    fatals = [l for l in log.splitlines() if "FATAL EXCEPTION" in l]
    print(f"[ORIG] Final PID: {run_adb('shell', 'pidof', PKG, check=False).stdout.strip()} | Fatal exceptions: {len(fatals)}")
    if fatals:
        for f in fatals[:5]:
            print("  FATAL:", f)
    return 0


if __name__ == "__main__":
    sys.exit(main())
