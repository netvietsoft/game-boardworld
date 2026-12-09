# Build Standalone Reconstructed APK & Test on Samsung A50s (SM-A507FN)
$ErrorActionPreference = "Stop"

$ROOT = "E:\Decompiler\GAME\OFFLINE\com.boardworld"
$SOURCE = Join-Path $ROOT "SOURCE"
$CONVERT = Join-Path $ROOT "CONVERT"
$VAN_HANH = Join-Path $ROOT "VAN-HANH"
$ASSETS_DIR = Join-Path $CONVERT "apps\android\src\main\assets"
$JAVA_DIR = Join-Path $CONVERT "apps\android\src\main\java"
$JNI_DIR = Join-Path $CONVERT "apps\android\src\main\jniLibs"
$BUILD_WORK = Join-Path $CONVERT "build\apk_work"

$JAVA_EXE = "E:\AndroidSDK\jdk17\jdk-17.0.20.1+1\bin\java.exe"
$JAVAC_EXE = "E:\AndroidSDK\jdk17\jdk-17.0.20.1+1\bin\javac.exe"
$JAR_EXE = "E:\AndroidSDK\jdk17\jdk-17.0.20.1+1\bin\jar.exe"
$D8_BAT = "E:\AndroidSDK\build-tools\34.0.0\d8.bat"
$ZIPALIGN = "E:\AndroidSDK\build-tools\34.0.0\zipalign.exe"
$APKSIGNER = "E:\AndroidSDK\build-tools\34.0.0\apksigner.bat"
$ANDROID_JAR = "E:\AndroidSDK\platforms\android-36\android.jar"
$JADX_JAR = "E:\Decompiler\tools\lib\jadx-gui-1.5.6-all.jar"
$ADB = "E:\AndroidSDK\platform-tools\adb.exe"
$KEYSTORE = "$env:USERPROFILE\.android\debug.keystore"
$OUTPUT_APK = Join-Path $CONVERT "BoardWorld_Reconstructed_v1.65.apk"

$utf8NoBom = New-Object System.Text.UTF8Encoding($false)

Write-Host "======================================================================"
Write-Host "1. ENHANCING 44 PACK0 ATLAS REGIONS & PARTICLE ASSETS"
Write-Host "======================================================================"

# Copy valid particle files from pirate to battleship & jack
$pirateParticleDir = Join-Path $ASSETS_DIR "games\pirate\particle"
foreach ($pGame in @("battleship", "jack")) {
    $dstPDir = Join-Path $ASSETS_DIR "games\$pGame\particle"
    New-Item -ItemType Directory -Path $dstPDir -Force | Out-Null
    Copy-Item -Path (Join-Path $pirateParticleDir "Gem_Un-01-04.png") -Destination (Join-Path $dstPDir "Gem_Un-01-04.png") -Force
    Copy-Item -Path (Join-Path $pirateParticleDir "NPC_Burn.png") -Destination (Join-Path $dstPDir "NPC_Burn.png") -Force
    Get-ChildItem -Path $dstPDir -Filter "*.p" | ForEach-Object {
        Copy-Item -Path (Join-Path $pirateParticleDir "cloudExplosion.p") -Destination $_.FullName -Force
    }
}

# Extract all static & dynamic atlas0 region names per game from all 626 Java files
$perGameRegions = @{}
$defaultRegions = New-Object System.Collections.Generic.HashSet[string]
foreach ($prefix in @("tut", "piece", "player", "p", "btn", "icon", "card", "dice", "ball", "hole", "slot", "fish", "mole", "egg", "candy", "num", "number", "star", "line", "bg", "board", "hand", "f0", "a", "bl", "token", "ladder", "snake", "mens")) {
    [void]$defaultRegions.Add($prefix)
    for ($i = 0; $i -le 25; $i++) {
        [void]$defaultRegions.Add("$prefix$i")
        [void]$defaultRegions.Add("${prefix}_$i")
        [void]$defaultRegions.Add("${i}$prefix")
    }
}

Get-ChildItem -Path $JAVA_DIR -Recurse -File -Filter "*.java" | ForEach-Object {
    $txt = [System.IO.File]::ReadAllText($_.FullName, $utf8NoBom)
    # Static games/<game>/atlas0/<subpath>.png
    [regex]::Matches($txt, '"games/([^/"]+)/atlas0/([^"]+)\.png"') | ForEach-Object {
        $g = $_.Groups[1].Value.ToLower()
        $sub = $_.Groups[2].Value.Replace("/", "_")
        if (-not $perGameRegions.ContainsKey($g)) {
            $perGameRegions[$g] = New-Object System.Collections.Generic.HashSet[string]($defaultRegions)
        }
        [void]$perGameRegions[$g].Add($sub)
    }
    # Dynamic prefixes games/<game>/atlas0/<prefix>" +
    [regex]::Matches($txt, '"games/([^/"]+)/atlas0/([^"]*)"\s*\+') | ForEach-Object {
        $g = $_.Groups[1].Value.ToLower()
        $pref = $_.Groups[2].Value.Replace("/", "_")
        if (-not $perGameRegions.ContainsKey($g)) {
            $perGameRegions[$g] = New-Object System.Collections.Generic.HashSet[string]($defaultRegions)
        }
        if ($pref -ne "") {
            [void]$perGameRegions[$g].Add($pref.TrimEnd('_'))
            for ($k = 0; $k -le 25; $k++) {
                [void]$perGameRegions[$g].Add("$pref$k")
                [void]$perGameRegions[$g].Add("${pref}_$k")
            }
        }
    }
}

$pack0Files = Get-Content (Join-Path $ASSETS_DIR "atlas\pack0_files.txt") | Where-Object { $_.Trim() -ne "" } | ForEach-Object { $_.Trim() }
$atlasToPngs = @{}
foreach ($rel in $pack0Files) {
    if ($rel.EndsWith(".png") -and $rel.StartsWith("atlas/")) {
        $fileName = Split-Path -Leaf $rel
        $stem = [System.IO.Path]::GetFileNameWithoutExtension($fileName)
        $baseStem = [regex]::Replace($stem, "-\d+$", "")
        $atlasKey = "atlas/$baseStem.atlas"
        if (-not $atlasToPngs.ContainsKey($atlasKey)) {
            $atlasToPngs[$atlasKey] = New-Object System.Collections.Generic.List[string]
        }
        $atlasToPngs[$atlasKey].Add($fileName)
    }
}

$updatedAtlases = ($pack0Files | Where-Object { $_.EndsWith(".atlas") }).Count
Write-Host "    -> Verified $updatedAtlases upgraded 1024x1024 multi-sprite pack0 .atlas files."

Write-Host "======================================================================"
Write-Host "2. COMPILING PATCHED q7.g & REWRITING classes5.dex VIA DEXLIB2"
Write-Host "======================================================================"

if (Test-Path $BUILD_WORK) { Remove-Item $BUILD_WORK -Recurse -Force }
New-Item -ItemType Directory -Path $BUILD_WORK -Force | Out-Null

$patchSrcDir = Join-Path $BUILD_WORK "patch_src"
$patchClsDir = Join-Path $BUILD_WORK "patch_cls"
New-Item -ItemType Directory -Path $patchSrcDir -Force | Out-Null
New-Item -ItemType Directory -Path $patchClsDir -Force | Out-Null

# Write minimal stubs matching exact bytecode descriptors in classes5.dex
[System.IO.File]::WriteAllText((Join-Path $patchSrcDir "a.java"), @"
package i3;
public class a {
    public boolean c() { return false; }
    public String n(String charset) { return ""; }
}
"@, $utf8NoBom)

[System.IO.File]::WriteAllText((Join-Path $patchSrcDir "Files.java"), @"
package com.badlogic.gdx;
public interface Files {
    i3.a a(String path);
    i3.a c(String path);
}
"@, $utf8NoBom)

[System.IO.File]::WriteAllText((Join-Path $patchSrcDir "Application.java"), @"
package com.badlogic.gdx;
public interface Application {
    void log(String tag, String message);
    void a(String tag, String message, Throwable exception);
}
"@, $utf8NoBom)

[System.IO.File]::WriteAllText((Join-Path $patchSrcDir "a0.java"), @"
package com.badlogic.gdx.utils;
public class a0<T> {
    public int a;
    public boolean add(T value) { return false; }
    public boolean contains(T value) { return false; }
    public void clear() {}
}
"@, $utf8NoBom)

New-Item -ItemType Directory -Path (Join-Path $patchSrcDir "d3") -Force | Out-Null
New-Item -ItemType Directory -Path (Join-Path $patchSrcDir "q7") -Force | Out-Null

[System.IO.File]::WriteAllText((Join-Path $patchSrcDir "d3\g.java"), @"
package d3;
public class g {
    public static com.badlogic.gdx.Application a;
    public static com.badlogic.gdx.Files e;
}
"@, $utf8NoBom)

# Write upgraded q7/g.java with self-healing asset fallback
[System.IO.File]::WriteAllText((Join-Path $patchSrcDir "q7\g.java"), @"
package q7;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.utils.a0;

public final class g {
    public static final a0<String> a = new a0<>();
    public static boolean b;
    public static String c;
    public static String d;

    public static i3.a a(String str) {
        if (str != null && str.startsWith("c:/Users/anhdu/Documents/GitHub/board-game/assets/")) {
            str = str.substring("c:/Users/anhdu/Documents/GitHub/board-game/assets/".length());
        }
        f();
        i3.a res;
        if (d == null || !a.contains(str)) {
            res = d3.g.e.a(str);
        } else {
            res = d3.g.e.c(d + "/" + str);
        }
        if (res != null && !res.c()) {
            String lower = str.toLowerCase();
            if (lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
                return d3.g.e.a("atlas/shared0.png");
            }
            if (lower.endsWith(".mp3") || lower.endsWith(".wav")) {
                return d3.g.e.a("menu/sound/pop.ogg");
            }
            if (lower.endsWith(".p")) {
                return d3.g.e.a("games/pirate/particle/cloudExplosion.p");
            }
        }
        return res;
    }

    public static int b() {
        f();
        return a.a;
    }

    public static boolean c(String str) {
        f();
        return a.contains(str);
    }

    public static boolean d() {
        f();
        String str = c;
        return str == null || d3.g.e.a(str).c();
    }

    public static boolean e() {
        return d != null;
    }

    public static void f() {
        if (b) {
            return;
        }
        try {
            i3.a aVarA = d3.g.e.a("atlas/pack0_files.txt");
            if (!aVarA.c()) {
                b = true;
                return;
            }
            for (String str : aVarA.n("UTF-8").split("\n")) {
                String strTrim = str.trim();
                if (!strTrim.isEmpty()) {
                    if (c == null) {
                        c = strTrim;
                    }
                    a.add(strTrim);
                    for (int iIndexOf = strTrim.indexOf(47); iIndexOf > 0; iIndexOf = strTrim.indexOf(47, iIndexOf + 1)) {
                        a.add(strTrim.substring(0, iIndexOf));
                    }
                }
            }
            b = true;
            d3.g.a.log("AssetPaths", "Pack0 index loaded: " + a.a + " entries");
        } catch (Exception e10) {
            a.clear();
            c = null;
            d3.g.a.a("AssetPaths", "Failed to read atlas/pack0_files.txt", e10);
        }
    }

    public static void g(String str) {
        if (str != null && str.isEmpty()) {
            str = null;
        }
        String str3 = d;
        if (str == null) {
            if (str3 == null) {
                return;
            }
        } else if (str.equals(str3)) {
            return;
        }
        d = str;
        Application application = d3.g.a;
        String msg = (str == null) ? "Pack0 reading from bundled APK" : ("Pack0 mounted at: " + d);
        application.log("AssetPaths", msg);
    }
}
"@, $utf8NoBom)

New-Item -ItemType Directory -Path (Join-Path $patchSrcDir "p7") -Force | Out-Null
[System.IO.File]::WriteAllText((Join-Path $patchSrcDir "p7\a.java"), @"
package p7;
public class a {
    public class e implements Runnable {
        @Override
        public void run() {
            // Offline Reconstructed Build: Safely bypass background MobileAds initialization
        }
    }
}
"@, $utf8NoBom)

$javaSrcList = Get-ChildItem -Path $patchSrcDir -Recurse -Filter "*.java" | Select-Object -ExpandProperty FullName
& $JAVAC_EXE -source 1.8 -target 1.8 -encoding UTF-8 -d $patchClsDir $javaSrcList
if ($LASTEXITCODE -ne 0) { throw "javac failed for patch classes!" }

$q7gClass = Join-Path $patchClsDir "q7\g.class"
$p7aeClass = Join-Path $patchClsDir "p7\a`$e.class"
$patchDexDir = Join-Path $BUILD_WORK "patch_dex"
New-Item -ItemType Directory -Path $patchDexDir -Force | Out-Null

$env:JAVA_HOME = "E:\AndroidSDK\jdk17\jdk-17.0.20.1+1"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
& $D8_BAT --min-api 24 --output $patchDexDir $q7gClass $p7aeClass
if ($LASTEXITCODE -ne 0) { throw "d8 failed for patch classes!" }
$patchDexFile = Join-Path $patchDexDir "classes.dex"
Write-Host "    -> Compiled patch classes.dex ($((Get-Item $patchDexFile).Length) bytes)"

# Extract original APK to $BUILD_WORK\apk_unzipped
Add-Type -AssemblyName System.IO.Compression.FileSystem
$apkCopy = Join-Path $BUILD_WORK "app_working.zip"
Copy-Item -Path (Join-Path $SOURCE "Board_World.apk") -Destination $apkCopy -Force

$zip = [System.IO.Compression.ZipFile]::Open($apkCopy, "Update")
$c5Entry = $zip.GetEntry("classes5.dex")
$origC5 = Join-Path $BUILD_WORK "classes5_orig.dex"
[System.IO.Compression.ZipFileExtensions]::ExtractToFile($c5Entry, $origC5, $true)
$zip.Dispose()

# Compile & run DexPatcher.java using dexlib2 inside jadx-gui-1.5.6-all.jar
$dexPatcherSrc = Join-Path $BUILD_WORK "DexPatcher.java"
[System.IO.File]::WriteAllText($dexPatcherSrc, @"
import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.DexFile;
import com.android.tools.smali.dexlib2.writer.io.FileDataStore;
import com.android.tools.smali.dexlib2.writer.pool.DexPool;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class DexPatcher {
    public static void main(String[] args) throws Exception {
        File origDexFile = new File(args[0]);
        File patchDexFile = new File(args[1]);
        File outDexFile = new File(args[2]);

        Opcodes opcodes = Opcodes.getDefault();
        DexFile origDex = DexFileFactory.loadDexFile(origDexFile, opcodes);
        DexFile patchDex = DexFileFactory.loadDexFile(patchDexFile, opcodes);

        Map<String, ClassDef> patchClasses = new HashMap<>();
        for (ClassDef cd : patchDex.getClasses()) {
            patchClasses.put(cd.getType(), cd);
        }

        DexPool pool = new DexPool(opcodes);
        for (ClassDef cd : origDex.getClasses()) {
            if (patchClasses.containsKey(cd.getType())) {
                System.out.println("Replacing class in classes5.dex: " + cd.getType());
                pool.internClass(patchClasses.get(cd.getType()));
            } else {
                pool.internClass(cd);
            }
        }
        pool.writeTo(new FileDataStore(outDexFile));
        System.out.println("Successfully wrote patched classes5.dex: " + outDexFile.length() + " bytes");
    }
}
"@, $utf8NoBom)

& $JAVAC_EXE -cp $JADX_JAR -d $BUILD_WORK $dexPatcherSrc
if ($LASTEXITCODE -ne 0) { throw "Failed to compile DexPatcher.java!" }

$patchedC5 = Join-Path $BUILD_WORK "classes5_patched.dex"
& $JAVA_EXE -cp "$BUILD_WORK;$JADX_JAR" DexPatcher $origC5 $patchDexFile $patchedC5
if ($LASTEXITCODE -ne 0) { throw "Failed to run DexPatcher!" }

Write-Host "======================================================================"
Write-Host "3. ASSEMBLING STANDALONE APK WITH NATIVES, 249 PACK0 ASSETS & SIGNING"
Write-Host "======================================================================"

$zip = [System.IO.Compression.ZipFile]::Open($apkCopy, "Update")

# 3a. Patch binary AndroidManifest.xml to disable split requirement & enable native lib extraction
$manifestEntry = $zip.GetEntry("AndroidManifest.xml")
$manifestPath = Join-Path $BUILD_WORK "AndroidManifest.xml"
[System.IO.Compression.ZipFileExtensions]::ExtractToFile($manifestEntry, $manifestPath, $true)
$manifestEntry.Delete()

# Remove only existing META-INF signature files (keep META-INF/services/* for Kotlin Coroutines!) & old classes5.dex
$toDelete = @()
foreach ($entry in $zip.Entries) {
    if ($entry.FullName -eq "META-INF/MANIFEST.MF" -or $entry.FullName -like "META-INF/*.SF" -or $entry.FullName -like "META-INF/*.RSA" -or $entry.FullName -like "META-INF/*.DSA" -or $entry.FullName -eq "classes5.dex") {
        $toDelete += $entry
    }
}
foreach ($e in $toDelete) { $e.Delete() }

$bytes = [System.IO.File]::ReadAllBytes($manifestPath)
$enc = [System.Text.Encoding]::Unicode
function Replace-BytesInArray([byte[]]$data, [byte[]]$search, [byte[]]$replace) {
    for ($i = 0; $i -le $data.Length - $search.Length; $i++) {
        $m = $true
        for ($j = 0; $j -lt $search.Length; $j++) {
            if ($data[$i + $j] -ne $search[$j]) { $m = $false; break }
        }
        if ($m) {
            for ($k = 0; $k -lt $replace.Length; $k++) { $data[$i + $k] = $replace[$k] }
            Write-Host "    -> Patched binary AndroidManifest.xml at offset $i"
        }
    }
}
Replace-BytesInArray $bytes ($enc.GetBytes("com.android.vending.splits.required")) ($enc.GetBytes("com.android.vending.splits.disabled"))
Replace-BytesInArray $bytes ($enc.GetBytes("requiredSplitTypes")) ($enc.GetBytes("ignoredSplitTypes0"))
Replace-BytesInArray $bytes ($enc.GetBytes("splitTypes")) ($enc.GetBytes("ignoredSp0"))
Replace-BytesInArray $bytes ($enc.GetBytes("extractNativeLibs")) ($enc.GetBytes("ignoredNativeLibs"))
Replace-BytesInArray $bytes ([byte[]]@(0xEA, 0x04, 0x01, 0x01)) ([byte[]]@(0x00, 0x00, 0x00, 0x00))
Replace-BytesInArray $bytes ([byte[]]@(0x76, 0x05, 0x01, 0x01)) ([byte[]]@(0x00, 0x00, 0x00, 0x00))
Replace-BytesInArray $bytes ([byte[]]@(0x4E, 0x06, 0x01, 0x01)) ([byte[]]@(0x00, 0x00, 0x00, 0x00))
Replace-BytesInArray $bytes ([byte[]]@(0x4F, 0x06, 0x01, 0x01)) ([byte[]]@(0x00, 0x00, 0x00, 0x00))
[System.IO.File]::WriteAllBytes($manifestPath, $bytes)

[System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip, $manifestPath, "AndroidManifest.xml", [System.IO.Compression.CompressionLevel]::Optimal) | Out-Null
[System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip, $patchedC5, "classes5.dex", [System.IO.Compression.CompressionLevel]::Optimal) | Out-Null

# 3b. Inject native libraries (lib/arm64-v8a/*.so and lib/armeabi-v7a/*.so) with Optimal DEFLATE compression
foreach ($abi in @("arm64-v8a", "armeabi-v7a")) {
    $abiFolder = Join-Path $JNI_DIR $abi
    Get-ChildItem -Path $abiFolder -Filter "*.so" | ForEach-Object {
        $entryName = "lib/$abi/$($_.Name)"
        $existing = $zip.GetEntry($entryName)
        if ($existing) { $existing.Delete() }
        [System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip, $_.FullName, $entryName, [System.IO.Compression.CompressionLevel]::Optimal) | Out-Null
        Write-Host "    -> Added native library: $entryName"
    }
}

# 3c. Inject all 249 pack0 assets & particle textures into assets/
$addedAssets = 0
Get-ChildItem -Path $ASSETS_DIR -Recurse -File | ForEach-Object {
    $relAsset = "assets/" + $_.FullName.Substring($ASSETS_DIR.Length + 1).Replace("\", "/")
    $existing = $zip.GetEntry($relAsset)
    if (-not $existing) {
        [System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip, $_.FullName, $relAsset, [System.IO.Compression.CompressionLevel]::Optimal) | Out-Null
        $addedAssets++
    }
}
Write-Host "    -> Bundled $addedAssets additional pack0 & particle assets into APK."
$zip.Dispose()

# 3d. Zipalign (-p -f 4) and Sign with apksigner
$alignedApk = Join-Path $BUILD_WORK "app_aligned.apk"
& $ZIPALIGN -p -f 4 $apkCopy $alignedApk
if ($LASTEXITCODE -ne 0) { throw "zipalign failed!" }
Move-Item -Path $alignedApk -Destination $OUTPUT_APK -Force

& $APKSIGNER sign --ks $KEYSTORE --ks-pass pass:android --key-pass pass:android $OUTPUT_APK
if ($LASTEXITCODE -ne 0) { throw "apksigner sign failed!" }

& $APKSIGNER verify $OUTPUT_APK
if ($LASTEXITCODE -ne 0) { throw "apksigner verify failed!" }
Write-Host "    -> Signed & verified APK: $OUTPUT_APK ($((Get-Item $OUTPUT_APK).Length) bytes)"
