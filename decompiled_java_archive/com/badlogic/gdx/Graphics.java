package com.badlogic.gdx;

/* JADX INFO: loaded from: classes.dex */
public interface Graphics {

    public enum GraphicsType {
        AndroidGL,
        LWJGL,
        WebGL,
        iOSGL,
        JGLFW,
        Mock,
        LWJGL3
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32773b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32774c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32775d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32776e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f32777f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f32778g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f32779h;

        public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
            this.f32772a = i10;
            this.f32773b = i11;
            this.f32774c = i12;
            this.f32775d = i13;
            this.f32776e = i14;
            this.f32777f = i15;
            this.f32778g = i16;
            this.f32779h = z10;
        }

        public String toString() {
            return "r: " + this.f32772a + ", g: " + this.f32773b + ", b: " + this.f32774c + ", a: " + this.f32775d + ", depth: " + this.f32776e + ", stencil: " + this.f32777f + ", num samples: " + this.f32778g + ", coverage sampling: " + this.f32779h;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32783d;

        public b(int i10, int i11, int i12, int i13) {
            this.f32780a = i10;
            this.f32781b = i11;
            this.f32782c = i12;
            this.f32783d = i13;
        }

        public String toString() {
            return this.f32780a + "x" + this.f32781b + ", bpp: " + this.f32783d + ", hz: " + this.f32782c;
        }
    }

    int a();

    boolean b(String str);

    a c();

    int d();

    float e();

    int f();

    void g();

    int getHeight();

    int getWidth();

    b h();

    boolean i();
}
