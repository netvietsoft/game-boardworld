package f9;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f65226a;

    public static void a() {
        if (f65226a == null) {
            return;
        }
        e3.a aVarK = q7.d.i().k(f65226a);
        if (!b.f65221b) {
            aVarK.pause();
        } else {
            if (aVarK.isPlaying()) {
                return;
            }
            aVarK.play();
        }
    }

    public static void b(String str) {
        if (!str.equals(f65226a)) {
            if (f65226a != null) {
                q7.d.i().k(f65226a).stop();
            }
            f65226a = str;
            q7.d.i().k(f65226a).s(true);
        }
        a();
    }
}
