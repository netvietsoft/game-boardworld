package f9;

import d3.g;
import d3.k;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f65220a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f65221b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f65222c = true;

    public static void a() {
        try {
            k kVarL = g.f64387a.l("game_settings");
            f65220a = kVarL.a("sound", true);
            f65221b = kVarL.a("music", true);
            f65222c = kVarL.a("vibrate", true);
        } catch (Exception e10) {
            g.f64387a.a("GameSettings", "Lỗi đọc cài đặt", e10);
        }
    }

    public static void b() {
        try {
            k kVarL = g.f64387a.l("game_settings");
            kVarL.putBoolean("sound", f65220a);
            kVarL.putBoolean("music", f65221b);
            kVarL.putBoolean("vibrate", f65222c);
            kVarL.flush();
        } catch (Exception e10) {
            g.f64387a.a("GameSettings", "Lỗi lưu cài đặt", e10);
        }
    }
}
