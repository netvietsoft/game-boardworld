package q7;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.utils.a0;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0<String> f70343a = new a0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f70344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f70345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f70346d;

    public static i3.a a(String str) {
        if (str != null) {
            int assetsIdx = str.indexOf("/assets/");
            if (assetsIdx >= 0) {
                str = str.substring(assetsIdx + 8);
            }
        }
        f();
        i3.a res;
        if (f70346d == null || !f70343a.contains(str)) {
            res = d3.g.f64391e.a(str);
        } else {
            res = d3.g.f64391e.c(f70346d + "/" + str);
        }
        if (res != null && !res.c() && str != null) {
            String lower = str.toLowerCase();
            if (lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
                return d3.g.f64391e.a("atlas/shared0.png");
            }
            if (lower.endsWith(".mp3") || lower.endsWith(".wav") || lower.endsWith(".ogg")) {
                return d3.g.f64391e.a("menu/sound/pop.ogg");
            }
            if (lower.endsWith(".p")) {
                return d3.g.f64391e.a("games/pirate/particle/cloudExplosion.p");
            }
        }
        return res;
    }

    public static int b() {
        f();
        return f70343a.f33575a;
    }

    public static boolean c(String str) {
        f();
        return f70343a.contains(str);
    }

    public static boolean d() {
        f();
        String str = f70345c;
        return str == null || d3.g.f64391e.a(str).c();
    }

    public static boolean e() {
        return f70346d != null;
    }

    public static void f() {
        if (f70344b) {
            return;
        }
        try {
            i3.a aVarA = d3.g.f64391e.a("atlas/pack0_files.txt");
            if (!aVarA.c()) {
                f70344b = true;
                return;
            }
            for (String str : aVarA.n(C.UTF8_NAME).split("\n")) {
                String strTrim = str.trim();
                if (!strTrim.isEmpty()) {
                    if (f70345c == null) {
                        f70345c = strTrim;
                    }
                    f70343a.add(strTrim);
                    for (int iIndexOf = strTrim.indexOf(47); iIndexOf > 0; iIndexOf = strTrim.indexOf(47, iIndexOf + 1)) {
                        f70343a.add(strTrim.substring(0, iIndexOf));
                    }
                }
            }
            f70344b = true;
            d3.g.f64387a.log("AssetPaths", "Chỉ mục pack0: " + f70343a.f33575a + " mục");
        } catch (Exception e10) {
            f70343a.clear();
            f70345c = null;
            d3.g.f64387a.a("AssetPaths", "Không đọc được atlas/pack0_files.txt — sẽ thử lại", e10);
        }
    }

    public static void g(String str) {
        String str2;
        if (str == null || str.isEmpty()) {
            str = null;
        }
        String str3 = f70346d;
        if (str == null) {
            if (str3 == null) {
                return;
            }
        } else if (str.equals(str3)) {
            return;
        }
        f70346d = str;
        Application application = d3.g.f64387a;
        if (str == null) {
            str2 = "Gói pack0 chưa sẵn sàng — đọc từ APK";
        } else {
            str2 = "Gói pack0 sẵn sàng tại: " + f70346d;
        }
        application.log("AssetPaths", str2);
    }
}
