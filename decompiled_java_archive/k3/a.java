package k3;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.s0;
import com.badlogic.gdx.utils.t0;
import d3.g;
import d3.h;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f66721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f66722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f66723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f66724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f66725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f66726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f66728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f66729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f66730j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f66731k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f66732l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f66733m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f66734n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f66735o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f66736p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f66737q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f66738r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f66739s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f66740t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Vector2 f66741u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Vector2 f66742v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Vector2 f66743w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Vector2 f66744x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final t0.a f66745y;

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    public class C1544a extends t0.a {
        public C1544a() {
        }

        @Override // com.badlogic.gdx.utils.t0.a, java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f66734n) {
                return;
            }
            c cVar = aVar.f66721a;
            Vector2 vector2 = aVar.f66741u;
            aVar.f66734n = cVar.longPress(vector2.f33321x, vector2.f33322y);
        }
    }

    public interface c {
        boolean fling(float f10, float f11, int i10);

        boolean longPress(float f10, float f11);

        boolean pan(float f10, float f11, float f12, float f13);

        boolean panStop(float f10, float f11, int i10, int i11);

        boolean pinch(Vector2 vector2, Vector2 vector3, Vector2 vector4, Vector2 vector5);

        void pinchStop();

        boolean tap(float f10, float f11, int i10, int i11);

        boolean touchDown(float f10, float f11, int i10, int i11);

        boolean zoom(float f10, float f11);
    }

    public static class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f66748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f66749c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f66750d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f66751e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f66752f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f66753g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f66747a = 10;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float[] f66754h = new float[10];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float[] f66755i = new float[10];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long[] f66756j = new long[10];

        public final float a(float[] fArr, int i10) {
            int iMin = Math.min(this.f66747a, i10);
            float f10 = 0.0f;
            for (int i11 = 0; i11 < iMin; i11++) {
                f10 += fArr[i11];
            }
            return f10 / iMin;
        }

        public final long b(long[] jArr, int i10) {
            int iMin = Math.min(this.f66747a, i10);
            long j10 = 0;
            for (int i11 = 0; i11 < iMin; i11++) {
                j10 += jArr[i11];
            }
            if (iMin == 0) {
                return 0L;
            }
            return j10 / ((long) iMin);
        }

        public float c() {
            float fA = a(this.f66754h, this.f66753g);
            float fB = b(this.f66756j, this.f66753g) / 1.0E9f;
            return fB == 0.0f ? 0.0f : fA / fB;
        }

        public float d() {
            float fA = a(this.f66755i, this.f66753g);
            float fB = b(this.f66756j, this.f66753g) / 1.0E9f;
            return fB == 0.0f ? 0.0f : fA / fB;
        }

        public void e(float f10, float f11, long j10) {
            this.f66748b = f10;
            this.f66749c = f11;
            this.f66750d = 0.0f;
            this.f66751e = 0.0f;
            this.f66753g = 0;
            for (int i10 = 0; i10 < this.f66747a; i10++) {
                this.f66754h[i10] = 0.0f;
                this.f66755i[i10] = 0.0f;
                this.f66756j[i10] = 0;
            }
            this.f66752f = j10;
        }

        public void f(float f10, float f11, long j10) {
            float f12 = f10 - this.f66748b;
            this.f66750d = f12;
            float f13 = f11 - this.f66749c;
            this.f66751e = f13;
            this.f66748b = f10;
            this.f66749c = f11;
            long j11 = j10 - this.f66752f;
            this.f66752f = j10;
            int i10 = this.f66753g;
            int i11 = i10 % this.f66747a;
            this.f66754h[i11] = f12;
            this.f66755i[i11] = f13;
            this.f66756j[i11] = j11;
            this.f66753g = i10 + 1;
        }
    }

    public a(float f10, float f11, float f12, float f13, c cVar) {
        this(f10, f10, f11, f12, f13, cVar);
    }

    public final boolean F(float f10, float f11, float f12, float f13) {
        return Math.abs(f10 - f12) < this.f66722b && Math.abs(f11 - f13) < this.f66723c;
    }

    public void G() {
        this.f66745y.cancel();
        this.f66740t = 0L;
        this.f66736p = false;
        this.f66727g = false;
        this.f66737q.f66752f = 0L;
    }

    public void H(float f10, float f11) {
        this.f66722b = f10;
        this.f66723c = f11;
    }

    public void I(float f10) {
        H(f10, f10);
    }

    public boolean J(float f10, float f11, int i10, int i11) {
        if (i10 > 1) {
            return false;
        }
        if (i10 == 0) {
            this.f66741u.set(f10, f11);
            long jC = g.f64390d.c();
            this.f66740t = jC;
            this.f66737q.e(f10, f11, jC);
            if (g.f64390d.m(1)) {
                this.f66727g = false;
                this.f66735o = true;
                this.f66743w.set(this.f66741u);
                this.f66744x.set(this.f66742v);
                this.f66745y.cancel();
            } else {
                this.f66727g = true;
                this.f66735o = false;
                this.f66734n = false;
                this.f66738r = f10;
                this.f66739s = f11;
                if (!this.f66745y.isScheduled()) {
                    t0.c(this.f66745y, this.f66725e);
                }
            }
        } else {
            this.f66742v.set(f10, f11);
            this.f66727g = false;
            this.f66735o = true;
            this.f66743w.set(this.f66741u);
            this.f66744x.set(this.f66742v);
            this.f66745y.cancel();
        }
        return this.f66721a.touchDown(f10, f11, i10, i11);
    }

    public boolean K(float f10, float f11, int i10) {
        if (i10 > 1 || this.f66734n) {
            return false;
        }
        if (i10 == 0) {
            this.f66741u.set(f10, f11);
        } else {
            this.f66742v.set(f10, f11);
        }
        if (this.f66735o) {
            return this.f66721a.zoom(this.f66743w.dst(this.f66744x), this.f66741u.dst(this.f66742v)) || this.f66721a.pinch(this.f66743w, this.f66744x, this.f66741u, this.f66742v);
        }
        this.f66737q.f(f10, f11, g.f64390d.c());
        if (this.f66727g && !F(f10, f11, this.f66738r, this.f66739s)) {
            this.f66745y.cancel();
            this.f66727g = false;
        }
        if (this.f66727g) {
            return false;
        }
        this.f66736p = true;
        c cVar = this.f66721a;
        d dVar = this.f66737q;
        return cVar.pan(f10, f11, dVar.f66750d, dVar.f66751e);
    }

    public boolean L(float f10, float f11, int i10, int i11) {
        if (i10 > 1) {
            return false;
        }
        if (this.f66727g && !F(f10, f11, this.f66738r, this.f66739s)) {
            this.f66727g = false;
        }
        boolean z10 = this.f66736p;
        this.f66736p = false;
        this.f66745y.cancel();
        if (this.f66734n) {
            return false;
        }
        if (this.f66727g) {
            if (this.f66732l != i11 || this.f66733m != i10 || s0.b() - this.f66729i > this.f66724d || !F(f10, f11, this.f66730j, this.f66731k)) {
                this.f66728h = 0;
            }
            this.f66728h++;
            this.f66729i = s0.b();
            this.f66730j = f10;
            this.f66731k = f11;
            this.f66732l = i11;
            this.f66733m = i10;
            this.f66740t = 0L;
            return this.f66721a.tap(f10, f11, this.f66728h, i11);
        }
        if (!this.f66735o) {
            boolean zPanStop = (!z10 || this.f66736p) ? false : this.f66721a.panStop(f10, f11, i10, i11);
            long jC = g.f64390d.c();
            if (jC - this.f66740t <= this.f66726f) {
                this.f66737q.f(f10, f11, jC);
                zPanStop = this.f66721a.fling(this.f66737q.c(), this.f66737q.d(), i11) || zPanStop;
            }
            this.f66740t = 0L;
            return zPanStop;
        }
        this.f66735o = false;
        this.f66721a.pinchStop();
        this.f66736p = true;
        if (i10 == 0) {
            d dVar = this.f66737q;
            Vector2 vector2 = this.f66742v;
            dVar.e(vector2.f33321x, vector2.f33322y, g.f64390d.c());
        } else {
            d dVar2 = this.f66737q;
            Vector2 vector3 = this.f66741u;
            dVar2.e(vector3.f33321x, vector3.f33322y, g.f64390d.c());
        }
        return false;
    }

    public void d() {
        this.f66745y.cancel();
        this.f66734n = true;
    }

    public boolean o() {
        return this.f66736p;
    }

    @Override // d3.h, d3.i
    public boolean touchCancelled(int i10, int i11, int i12, int i13) {
        d();
        return super.touchCancelled(i10, i11, i12, i13);
    }

    @Override // d3.h, d3.i
    public boolean touchDown(int i10, int i11, int i12, int i13) {
        return J(i10, i11, i12, i13);
    }

    @Override // d3.h, d3.i
    public boolean touchDragged(int i10, int i11, int i12) {
        return K(i10, i11, i12);
    }

    @Override // d3.h, d3.i
    public boolean touchUp(int i10, int i11, int i12, int i13) {
        return L(i10, i11, i12, i13);
    }

    public a(float f10, float f11, float f12, float f13, float f14, c cVar) {
        this.f66737q = new d();
        this.f66741u = new Vector2();
        this.f66742v = new Vector2();
        this.f66743w = new Vector2();
        this.f66744x = new Vector2();
        this.f66745y = new C1544a();
        if (cVar == null) {
            throw new IllegalArgumentException("listener cannot be null.");
        }
        this.f66722b = f10;
        this.f66723c = f11;
        this.f66724d = (long) (f12 * 1.0E9f);
        this.f66725e = f13;
        this.f66726f = (long) (f14 * 1.0E9f);
        this.f66721a = cVar;
    }

    public static class b implements c {
        @Override // k3.a.c
        public boolean fling(float f10, float f11, int i10) {
            return false;
        }

        @Override // k3.a.c
        public boolean longPress(float f10, float f11) {
            return false;
        }

        @Override // k3.a.c
        public boolean pan(float f10, float f11, float f12, float f13) {
            return false;
        }

        @Override // k3.a.c
        public boolean panStop(float f10, float f11, int i10, int i11) {
            return false;
        }

        @Override // k3.a.c
        public boolean pinch(Vector2 vector2, Vector2 vector3, Vector2 vector4, Vector2 vector5) {
            return false;
        }

        @Override // k3.a.c
        public boolean tap(float f10, float f11, int i10, int i11) {
            return false;
        }

        @Override // k3.a.c
        public boolean touchDown(float f10, float f11, int i10, int i11) {
            return false;
        }

        @Override // k3.a.c
        public boolean zoom(float f10, float f11) {
            return false;
        }

        @Override // k3.a.c
        public void pinchStop() {
        }
    }
}
