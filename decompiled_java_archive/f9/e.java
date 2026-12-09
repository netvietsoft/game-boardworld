package f9;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f65227a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f65228b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65229c = false;

    public static long b() {
        return System.nanoTime() / 1000000;
    }

    public int a() {
        long jB = this.f65228b;
        if (!this.f65229c && this.f65227a > 0) {
            jB += b() - this.f65227a;
        }
        return Math.max(0, Math.min((int) (jB / 1000), 21600));
    }

    public void c() {
        if (this.f65229c || this.f65227a <= 0) {
            return;
        }
        this.f65228b += b() - this.f65227a;
        this.f65229c = true;
    }

    public void d() {
        if (this.f65229c) {
            this.f65227a = b();
            this.f65229c = false;
        }
    }

    public void e() {
        this.f65227a = b();
        this.f65228b = 0L;
        this.f65229c = false;
    }
}
