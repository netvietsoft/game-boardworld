# Install BoardWorld_Reconstructed_v1.65.apk onto Samsung A50 (SM-A507FN) and Run Live E2E Tests
$ErrorActionPreference = "Stop"

$ADB = "E:\AndroidSDK\platform-tools\adb.exe"
$APK = "E:\Decompiler\GAME\OFFLINE\com.boardworld\CONVERT\BoardWorld_Reconstructed_v1.65.apk"
$PROOF_DIR = "E:\Decompiler\GAME\OFFLINE\com.boardworld\VAN-HANH\PHAN-BIEN\BANG-CHUNG-XAC-MINH"

& $ADB start-server
$dev = $null
for ($attempt = 1; $attempt -le 5; $attempt++) {
    Start-Sleep -Seconds 4
    & $ADB mdns services | Out-Null
    $devList = & $ADB devices
    Write-Host ($devList -join "`n")
    $dev = ($devList | Select-String "\s+device$" | ForEach-Object { ($_ -split "\s+")[0] } | Select-Object -First 1)
    if ($dev) { break }
}
if (-not $dev) {
    throw "No connected Android device found!"
}
Write-Host "Target Device: $dev"

# Ensure screen is awake & unlocked
& $ADB -s $dev shell input keyevent KEYCODE_WAKEUP
& $ADB -s $dev shell wm dismiss-keyguard

# Force-stop running instance & install APK if not yet installed
& $ADB -s $dev shell am force-stop com.boardworld 2>&1 | Out-Null
$existingPkg = & $ADB -s $dev shell pm path com.boardworld 2>&1
if (($existingPkg -join "`n") -notmatch "package:") {
    Write-Host "Installing $APK onto $dev..."
    $installOut = & $ADB -s $dev install -r $APK 2>&1
    Write-Host ($installOut -join "`n")
    if (($installOut -join "`n") -notmatch "Success") {
        throw "APK installation failed!"
    }
} else {
    Write-Host "APK already installed on $dev ($existingPkg)"
}

# Clear logcat & launch com.boardworld/com.mygdx.android.AndroidLauncher
& $ADB -s $dev logcat -c
Write-Host "Launching com.boardworld/com.mygdx.android.AndroidLauncher..."
& $ADB -s $dev shell am start -n com.boardworld/com.mygdx.android.AndroidLauncher

# Wait for LoadingScreen -> MenuScreen transition (14 seconds on Samsung A50s)
Start-Sleep -Seconds 14

# Capture MenuScreen screenshot via binary adb pull
$menuShot = Join-Path $PROOF_DIR "samsung_a50_live_menu.png"
& $ADB -s $dev shell screencap -p /sdcard/bw_menu.png
& $ADB -s $dev pull /sdcard/bw_menu.png $menuShot | Out-Null
Write-Host "Captured MenuScreen screenshot: $menuShot ($((Get-Item $menuShot).Length) bytes)"

# Tap on Crocodile Dentist on Shelf 1 (x=280, y=1050 on 1080x2340 screen) and wait 4 seconds
Write-Host "Tapping into Crocodile Dentist (280, 1050) on Samsung A50s..."
& $ADB -s $dev shell input tap 280 1050
Start-Sleep -Seconds 4
$game1Shot = Join-Path $PROOF_DIR "samsung_a50_live_game1.png"
& $ADB -s $dev shell screencap -p /sdcard/bw_game1.png
& $ADB -s $dev pull /sdcard/bw_game1.png $game1Shot | Out-Null
Write-Host "Captured Mini-Game 1 screenshot: $game1Shot ($((Get-Item $game1Shot).Length) bytes)"

# Dismiss CÁCH CHƠI popup (x=855, y=615), tap BẮT ĐẦU (x=500, y=1850), and tap crocodile teeth
Write-Host "Closing tutorial popup (855, 615), tapping BAT DAU (500, 1850), and pressing crocodile teeth..."
& $ADB -s $dev shell input tap 855 615
Start-Sleep -Seconds 2
& $ADB -s $dev shell input tap 500 1850
Start-Sleep -Seconds 3
& $ADB -s $dev shell input tap 400 1450
Start-Sleep -Seconds 3
$game2Shot = Join-Path $PROOF_DIR "samsung_a50_live_game2.png"
& $ADB -s $dev shell screencap -p /sdcard/bw_game2.png
& $ADB -s $dev pull /sdcard/bw_game2.png $game2Shot | Out-Null
Write-Host "Captured Gameplay screenshot: $game2Shot ($((Get-Item $game2Shot).Length) bytes)"

& $ADB -s $dev shell rm -f /sdcard/bw_menu.png /sdcard/bw_game1.png /sdcard/bw_game2.png

# Check logcat for crashes or AssetLoader status
$log1 = & $ADB -s $dev logcat -d
$logFile = Join-Path $PROOF_DIR "samsung_a50_live_logcat.txt"
$utf8NoBom = New-Object System.Text.UTF8Encoding($false)
[System.IO.File]::WriteAllText($logFile, ($log1 -join "`n"), $utf8NoBom)

$fatal1 = ($log1 | Select-String "FATAL EXCEPTION")
Write-Host "Fatal exceptions after launch & gameplay: $($fatal1.Count)"
if ($fatal1.Count -gt 0) {
    $log1 | Select-String "FATAL EXCEPTION" -Context 0,25 | ForEach-Object { Write-Host $_.ToString() }
}
$assetLogs = ($log1 | Select-String "AssetLoader|AssetPaths|AndroidLauncher|Billing|pack0|LibGDX")
$assetLogs | Select-Object -First 30 | ForEach-Object { Write-Host "  [LOG] $($_.Line)" }
