package com.badlogic.gdx.math;
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final u A;
    public static final v B;
    public static final w C;
    public static final u D;
    public static final v E;
    public static final w F;
    public static final d G;
    public static final d H;
    public static final d I;
    public static final r J;
    public static final s K;
    public static final t L;
    public static final a0 M;
    public static final b0 N;
    public static final c0 O;
    public static final o P;
    public static final p Q;
    public static final q R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f33347a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f33348b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f33349c = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f33350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f33351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f33352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f33353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y f33354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z f33355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z f33356j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f33357k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f33358l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final x f33359m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final y f33360n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final z f33361o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f33362p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f33363q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x f33364r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final y f33365s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final z f33366t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final x f33367u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final y f33368v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final z f33369w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f33370x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final d f33371y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final d f33372z;

    public class a extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return 1.0f - com.badlogic.gdx.math.f.g(f10 * 1.5707964f);
        }
    }

    public static class a0 extends d {
        public final float S;

        public a0(float f10) {
            this.S = f10 * 2.0f;
        }

        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            if (f10 <= 0.5f) {
                float f11 = f10 * 2.0f;
                float f12 = this.S;
                return ((f11 * f11) * (((1.0f + f12) * f11) - f12)) / 2.0f;
            }
            float f13 = (f10 - 1.0f) * 2.0f;
            float f14 = this.S;
            return (((f13 * f13) * (((f14 + 1.0f) * f13) + f14)) / 2.0f) + 1.0f;
        }
    }

    public class b extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return com.badlogic.gdx.math.f.x(f10 * 1.5707964f);
        }
    }

    public static class b0 extends d {
        public final float S;

        public b0(float f10) {
            this.S = f10;
        }

        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            float f11 = this.S;
            return f10 * f10 * (((1.0f + f11) * f10) - f11);
        }
    }

    public class c extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            if (f10 <= 0.5f) {
                float f11 = f10 * 2.0f;
                return (1.0f - ((float) Math.sqrt(1.0f - (f11 * f11)))) / 2.0f;
            }
            float f12 = (f10 - 1.0f) * 2.0f;
            return (((float) Math.sqrt(1.0f - (f12 * f12))) + 1.0f) / 2.0f;
        }
    }

    public static class c0 extends d {
        public final float S;

        public c0(float f10) {
            this.S = f10;
        }

        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            float f11 = f10 - 1.0f;
            float f12 = this.S;
            return (f11 * f11 * (((f12 + 1.0f) * f11) + f12)) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: com.badlogic.gdx.math.d$d, reason: collision with other inner class name */
    public class C0104d extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return 1.0f - ((float) Math.sqrt(1.0f - (f10 * f10)));
        }
    }

    public class e extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            float f11 = f10 - 1.0f;
            return (float) Math.sqrt(1.0f - (f11 * f11));
        }
    }

    public class f extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return f10;
        }
    }

    public class g extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return f10 * f10 * (3.0f - (f10 * 2.0f));
        }
    }

    public class h extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            float f11 = f10 * f10 * (3.0f - (f10 * 2.0f));
            return f11 * f11 * (3.0f - (f11 * 2.0f));
        }
    }

    public class i extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return f10 * f10 * f10 * ((f10 * ((6.0f * f10) - 15.0f)) + 10.0f);
        }
    }

    public class j extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return f10 < 1.0E-6f ? 0.0f : (float) Math.sqrt(f10);
        }
    }

    public class k extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            if (f10 < 1.0E-6f) {
                return 0.0f;
            }
            if (f10 > 1.0f) {
                return 1.0f;
            }
            return 1.0f - ((float) Math.sqrt(-(f10 - 1.0f)));
        }
    }

    public class l extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return (float) Math.cbrt(f10);
        }
    }

    public class m extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return 1.0f - ((float) Math.cbrt(-(f10 - 1.0f)));
        }
    }

    public class n extends d {
        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return (1.0f - com.badlogic.gdx.math.f.g(f10 * 3.1415927f)) / 2.0f;
        }
    }

    public static class o extends q {
        public o(int i10) {
            super(i10);
        }

        @Override // com.badlogic.gdx.math.d.q, com.badlogic.gdx.math.d
        public float a(float f10) {
            return f10 <= 0.5f ? (1.0f - c(1.0f - (f10 * 2.0f))) / 2.0f : (c((f10 * 2.0f) - 1.0f) / 2.0f) + 0.5f;
        }

        public final float c(float f10) {
            float f11 = this.S[0];
            float f12 = (f11 / 2.0f) + f10;
            return f12 < f11 ? (f12 / (f11 / 2.0f)) - 1.0f : super.a(f10);
        }
    }

    public static class p extends q {
        public p(int i10) {
            super(i10);
        }

        @Override // com.badlogic.gdx.math.d.q, com.badlogic.gdx.math.d
        public float a(float f10) {
            return 1.0f - super.a(1.0f - f10);
        }
    }

    public static class q extends d {
        public final float[] S;
        public final float[] T;

        public q(int i10) {
            if (i10 < 2 || i10 > 5) {
                throw new IllegalArgumentException("bounces cannot be < 2 or > 5: " + i10);
            }
            float[] fArr = new float[i10];
            this.S = fArr;
            float[] fArr2 = new float[i10];
            this.T = fArr2;
            fArr2[0] = 1.0f;
            if (i10 == 2) {
                fArr[0] = 0.6f;
                fArr[1] = 0.4f;
                fArr2[1] = 0.33f;
            } else if (i10 == 3) {
                fArr[0] = 0.4f;
                fArr[1] = 0.4f;
                fArr[2] = 0.2f;
                fArr2[1] = 0.33f;
                fArr2[2] = 0.1f;
            } else if (i10 == 4) {
                fArr[0] = 0.34f;
                fArr[1] = 0.34f;
                fArr[2] = 0.2f;
                fArr[3] = 0.15f;
                fArr2[1] = 0.26f;
                fArr2[2] = 0.11f;
                fArr2[3] = 0.03f;
            } else if (i10 == 5) {
                fArr[0] = 0.3f;
                fArr[1] = 0.3f;
                fArr[2] = 0.2f;
                fArr[3] = 0.1f;
                fArr[4] = 0.1f;
                fArr2[1] = 0.45f;
                fArr2[2] = 0.3f;
                fArr2[3] = 0.15f;
                fArr2[4] = 0.06f;
            }
            fArr[0] = fArr[0] * 2.0f;
        }

        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            if (f10 == 1.0f) {
                return 1.0f;
            }
            float[] fArr = this.S;
            float f11 = f10 + (fArr[0] / 2.0f);
            int length = fArr.length;
            float f12 = 0.0f;
            float f13 = 0.0f;
            for (int i10 = 0; i10 < length; i10++) {
                f13 = this.S[i10];
                if (f11 <= f13) {
                    f12 = this.T[i10];
                    break;
                }
                f11 -= f13;
            }
            float f14 = f11 / f13;
            float f15 = (4.0f / f13) * f12 * f14;
            return 1.0f - ((f15 - (f14 * f15)) * f13);
        }
    }

    public static class r extends d {
        public final float S;
        public final float T;
        public final float U;
        public final float V;

        public r(float f10, float f11, int i10, float f12) {
            this.S = f10;
            this.T = f11;
            this.U = f12;
            this.V = i10 * 3.1415927f * (i10 % 2 == 0 ? 1 : -1);
        }

        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            if (f10 <= 0.5f) {
                float f11 = f10 * 2.0f;
                return ((((float) Math.pow(this.S, this.T * (f11 - 1.0f))) * com.badlogic.gdx.math.f.x(f11 * this.V)) * this.U) / 2.0f;
            }
            float f12 = (1.0f - f10) * 2.0f;
            return 1.0f - (((((float) Math.pow(this.S, this.T * (f12 - 1.0f))) * com.badlogic.gdx.math.f.x(f12 * this.V)) * this.U) / 2.0f);
        }
    }

    public static class s extends r {
        public s(float f10, float f11, int i10, float f12) {
            super(f10, f11, i10, f12);
        }

        @Override // com.badlogic.gdx.math.d.r, com.badlogic.gdx.math.d
        public float a(float f10) {
            if (f10 >= 0.99d) {
                return 1.0f;
            }
            return ((float) Math.pow(this.S, this.T * (f10 - 1.0f))) * com.badlogic.gdx.math.f.x(f10 * this.V) * this.U;
        }
    }

    public static class t extends r {
        public t(float f10, float f11, int i10, float f12) {
            super(f10, f11, i10, f12);
        }

        @Override // com.badlogic.gdx.math.d.r, com.badlogic.gdx.math.d
        public float a(float f10) {
            if (f10 == 0.0f) {
                return 0.0f;
            }
            float f11 = 1.0f - f10;
            return 1.0f - ((((float) Math.pow(this.S, this.T * (f11 - 1.0f))) * com.badlogic.gdx.math.f.x(f11 * this.V)) * this.U);
        }
    }

    public static class u extends d {
        public final float S;
        public final float T;
        public final float U;
        public final float V;

        public u(float f10, float f11) {
            this.S = f10;
            this.T = f11;
            float fPow = (float) Math.pow(f10, -f11);
            this.U = fPow;
            this.V = 1.0f / (1.0f - fPow);
        }

        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            return (f10 <= 0.5f ? (((float) Math.pow(this.S, this.T * ((f10 * 2.0f) - 1.0f))) - this.U) * this.V : 2.0f - ((((float) Math.pow(this.S, (-this.T) * ((f10 * 2.0f) - 1.0f))) - this.U) * this.V)) / 2.0f;
        }
    }

    public static class v extends u {
        public v(float f10, float f11) {
            super(f10, f11);
        }

        @Override // com.badlogic.gdx.math.d.u, com.badlogic.gdx.math.d
        public float a(float f10) {
            return (((float) Math.pow(this.S, this.T * (f10 - 1.0f))) - this.U) * this.V;
        }
    }

    public static class w extends u {
        public w(float f10, float f11) {
            super(f10, f11);
        }

        @Override // com.badlogic.gdx.math.d.u, com.badlogic.gdx.math.d
        public float a(float f10) {
            return 1.0f - ((((float) Math.pow(this.S, (-this.T) * f10)) - this.U) * this.V);
        }
    }

    public static class x extends d {
        public final int S;

        public x(int i10) {
            this.S = i10;
        }

        @Override // com.badlogic.gdx.math.d
        public float a(float f10) {
            if (f10 <= 0.5f) {
                return ((float) Math.pow(f10 * 2.0f, this.S)) / 2.0f;
            }
            return (((float) Math.pow((f10 - 1.0f) * 2.0f, this.S)) / (this.S % 2 == 0 ? -2 : 2)) + 1.0f;
        }
    }

    public static class y extends x {
        public y(int i10) {
            super(i10);
        }

        @Override // com.badlogic.gdx.math.d.x, com.badlogic.gdx.math.d
        public float a(float f10) {
            return (float) Math.pow(f10, this.S);
        }
    }

    public static class z extends x {
        public z(int i10) {
            super(i10);
        }

        @Override // com.badlogic.gdx.math.d.x, com.badlogic.gdx.math.d
        public float a(float f10) {
            return (((float) Math.pow(f10 - 1.0f, this.S)) * (this.S % 2 == 0 ? -1 : 1)) + 1.0f;
        }
    }

    static {
        i iVar = new i();
        f33350d = iVar;
        f33351e = iVar;
        f33352f = new x(2);
        y yVar = new y(2);
        f33353g = yVar;
        f33354h = yVar;
        z zVar = new z(2);
        f33355i = zVar;
        f33356j = zVar;
        f33357k = new j();
        f33358l = new k();
        f33359m = new x(3);
        f33360n = new y(3);
        f33361o = new z(3);
        f33362p = new l();
        f33363q = new m();
        f33364r = new x(4);
        f33365s = new y(4);
        f33366t = new z(4);
        f33367u = new x(5);
        f33368v = new y(5);
        f33369w = new z(5);
        f33370x = new n();
        f33371y = new a();
        f33372z = new b();
        A = new u(2.0f, 10.0f);
        B = new v(2.0f, 10.0f);
        C = new w(2.0f, 10.0f);
        D = new u(2.0f, 5.0f);
        E = new v(2.0f, 5.0f);
        F = new w(2.0f, 5.0f);
        G = new c();
        H = new C0104d();
        I = new e();
        J = new r(2.0f, 10.0f, 7, 1.0f);
        K = new s(2.0f, 10.0f, 6, 1.0f);
        L = new t(2.0f, 10.0f, 7, 1.0f);
        M = new a0(1.5f);
        N = new b0(2.0f);
        O = new c0(2.0f);
        P = new o(4);
        Q = new p(4);
        R = new q(4);
    }

    public abstract float a(float f10);

    public float b(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * a(f12));
    }
}
