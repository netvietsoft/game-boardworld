package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Color f33062x = new Color();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Texture f33063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f33072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f33073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f33074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f33075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f33076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f33077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f33078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f33079q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f33080r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Color f33081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f33082t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f33083u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f33084v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f33085w;

    public e(n nVar, int i10, int i11, int i12, int i13) {
        this.f33079q = new float[180];
        this.f33081s = new Color(Color.WHITE);
        this.f33082t = -1.0f;
        this.f33083u = -1.0f;
        this.f33084v = -1.0f;
        this.f33085w = -1.0f;
        if (nVar == null) {
            throw new IllegalArgumentException("region cannot be null.");
        }
        int iC = (nVar.c() - i10) - i11;
        int iB = (nVar.b() - i12) - i13;
        n[] nVarArr = new n[9];
        if (i12 > 0) {
            if (i10 > 0) {
                nVarArr[0] = new n(nVar, 0, 0, i10, i12);
            }
            if (iC > 0) {
                nVarArr[1] = new n(nVar, i10, 0, iC, i12);
            }
            if (i11 > 0) {
                nVarArr[2] = new n(nVar, i10 + iC, 0, i11, i12);
            }
        }
        if (iB > 0) {
            if (i10 > 0) {
                nVarArr[3] = new n(nVar, 0, i12, i10, iB);
            }
            if (iC > 0) {
                nVarArr[4] = new n(nVar, i10, i12, iC, iB);
            }
            if (i11 > 0) {
                nVarArr[5] = new n(nVar, i10 + iC, i12, i11, iB);
            }
        }
        if (i13 > 0) {
            if (i10 > 0) {
                nVarArr[6] = new n(nVar, 0, i12 + iB, i10, i13);
            }
            if (iC > 0) {
                nVarArr[7] = new n(nVar, i10, i12 + iB, iC, i13);
            }
            if (i11 > 0) {
                nVarArr[8] = new n(nVar, i10 + iC, i12 + iB, i11, i13);
            }
        }
        if (i10 == 0 && iC == 0) {
            nVarArr[1] = nVarArr[2];
            nVarArr[4] = nVarArr[5];
            nVarArr[7] = nVarArr[8];
            nVarArr[2] = null;
            nVarArr[5] = null;
            nVarArr[8] = null;
        }
        if (i12 == 0 && iB == 0) {
            nVarArr[3] = nVarArr[6];
            nVarArr[4] = nVarArr[7];
            nVarArr[5] = nVarArr[8];
            nVarArr[6] = null;
            nVarArr[7] = null;
            nVarArr[8] = null;
        }
        n(nVarArr);
    }

    public final int a(n nVar, boolean z10, boolean z11) {
        Texture texture = this.f33063a;
        if (texture == null) {
            this.f33063a = nVar.f();
        } else if (texture != nVar.f()) {
            throw new IllegalArgumentException("All regions must be from the same texture.");
        }
        float f10 = nVar.f33231b;
        float f11 = nVar.f33234e;
        float f12 = nVar.f33233d;
        float f13 = nVar.f33232c;
        Texture.TextureFilter textureFilterO = this.f33063a.o();
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
        if (textureFilterO == textureFilter || this.f33063a.G() == textureFilter) {
            if (z10) {
                float fS = 0.5f / this.f33063a.S();
                f10 += fS;
                f12 -= fS;
            }
            if (z11) {
                float fQ = 0.5f / this.f33063a.Q();
                f11 -= fQ;
                f13 += fQ;
            }
        }
        float[] fArr = this.f33079q;
        int i10 = this.f33080r;
        fArr[i10 + 3] = f10;
        fArr[i10 + 4] = f11;
        fArr[i10 + 8] = f10;
        fArr[i10 + 9] = f13;
        fArr[i10 + 13] = f12;
        fArr[i10 + 14] = f13;
        fArr[i10 + 18] = f12;
        fArr[i10 + 19] = f11;
        this.f33080r = i10 + 20;
        return i10;
    }

    public void b(a aVar, float f10, float f11, float f12, float f13) {
        o(aVar, f10, f11, f12, f13);
        aVar.p(this.f33063a, this.f33079q, 0, this.f33080r);
    }

    public void c(a aVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        o(aVar, f10, f11, f14, f15);
        float f19 = f10 + f12;
        float f20 = f11 + f13;
        int i10 = this.f33080r;
        float[] fArr = this.f33079q;
        if (f18 != 0.0f) {
            for (int i11 = 0; i11 < i10; i11 += 5) {
                float f21 = (fArr[i11] - f19) * f16;
                int i12 = i11 + 1;
                float f22 = (fArr[i12] - f20) * f17;
                float fH = com.badlogic.gdx.math.f.h(f18);
                float fY = com.badlogic.gdx.math.f.y(f18);
                fArr[i11] = ((fH * f21) - (fY * f22)) + f19;
                fArr[i12] = (fY * f21) + (fH * f22) + f20;
            }
        } else if (f16 != 1.0f || f17 != 1.0f) {
            for (int i13 = 0; i13 < i10; i13 += 5) {
                fArr[i13] = ((fArr[i13] - f19) * f16) + f19;
                int i14 = i13 + 1;
                fArr[i14] = ((fArr[i14] - f20) * f17) + f20;
            }
        }
        aVar.p(this.f33063a, fArr, 0, i10);
    }

    public float d() {
        return this.f33078p;
    }

    public float e() {
        return this.f33073k;
    }

    public float f() {
        float f10 = this.f33085w;
        return f10 == -1.0f ? d() : f10;
    }

    public float g() {
        float f10 = this.f33082t;
        return f10 == -1.0f ? e() : f10;
    }

    public float h() {
        float f10 = this.f33083u;
        return f10 == -1.0f ? j() : f10;
    }

    public float i() {
        float f10 = this.f33084v;
        return f10 == -1.0f ? k() : f10;
    }

    public float j() {
        return this.f33074l;
    }

    public float k() {
        return this.f33077o;
    }

    public float l() {
        return this.f33077o + this.f33076n + this.f33078p;
    }

    public float m() {
        return this.f33073k + this.f33075m + this.f33074l;
    }

    public final void n(n[] nVarArr) {
        n nVar = nVarArr[6];
        if (nVar != null) {
            this.f33064b = a(nVar, false, false);
            this.f33073k = nVarArr[6].c();
            this.f33078p = nVarArr[6].b();
        } else {
            this.f33064b = -1;
        }
        n nVar2 = nVarArr[7];
        if (nVar2 != null) {
            this.f33065c = a(nVar2, (nVarArr[6] == null && nVarArr[8] == null) ? false : true, false);
            this.f33075m = Math.max(this.f33075m, nVarArr[7].c());
            this.f33078p = Math.max(this.f33078p, nVarArr[7].b());
        } else {
            this.f33065c = -1;
        }
        n nVar3 = nVarArr[8];
        if (nVar3 != null) {
            this.f33066d = a(nVar3, false, false);
            this.f33074l = Math.max(this.f33074l, nVarArr[8].c());
            this.f33078p = Math.max(this.f33078p, nVarArr[8].b());
        } else {
            this.f33066d = -1;
        }
        n nVar4 = nVarArr[3];
        if (nVar4 != null) {
            this.f33067e = a(nVar4, false, (nVarArr[0] == null && nVarArr[6] == null) ? false : true);
            this.f33073k = Math.max(this.f33073k, nVarArr[3].c());
            this.f33076n = Math.max(this.f33076n, nVarArr[3].b());
        } else {
            this.f33067e = -1;
        }
        n nVar5 = nVarArr[4];
        if (nVar5 != null) {
            this.f33068f = a(nVar5, (nVarArr[3] == null && nVarArr[5] == null) ? false : true, (nVarArr[1] == null && nVarArr[7] == null) ? false : true);
            this.f33075m = Math.max(this.f33075m, nVarArr[4].c());
            this.f33076n = Math.max(this.f33076n, nVarArr[4].b());
        } else {
            this.f33068f = -1;
        }
        n nVar6 = nVarArr[5];
        if (nVar6 != null) {
            this.f33069g = a(nVar6, false, (nVarArr[2] == null && nVarArr[8] == null) ? false : true);
            this.f33074l = Math.max(this.f33074l, nVarArr[5].c());
            this.f33076n = Math.max(this.f33076n, nVarArr[5].b());
        } else {
            this.f33069g = -1;
        }
        n nVar7 = nVarArr[0];
        if (nVar7 != null) {
            this.f33070h = a(nVar7, false, false);
            this.f33073k = Math.max(this.f33073k, nVarArr[0].c());
            this.f33077o = Math.max(this.f33077o, nVarArr[0].b());
        } else {
            this.f33070h = -1;
        }
        n nVar8 = nVarArr[1];
        if (nVar8 != null) {
            this.f33071i = a(nVar8, (nVarArr[0] == null && nVarArr[2] == null) ? false : true, false);
            this.f33075m = Math.max(this.f33075m, nVarArr[1].c());
            this.f33077o = Math.max(this.f33077o, nVarArr[1].b());
        } else {
            this.f33071i = -1;
        }
        n nVar9 = nVarArr[2];
        if (nVar9 != null) {
            this.f33072j = a(nVar9, false, false);
            this.f33074l = Math.max(this.f33074l, nVarArr[2].c());
            this.f33077o = Math.max(this.f33077o, nVarArr[2].b());
        } else {
            this.f33072j = -1;
        }
        int i10 = this.f33080r;
        float[] fArr = this.f33079q;
        if (i10 < fArr.length) {
            float[] fArr2 = new float[i10];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f33079q = fArr2;
        }
    }

    public final void o(a aVar, float f10, float f11, float f12, float f13) {
        float f14;
        float f15;
        float f16;
        float f17 = this.f33073k;
        float f18 = f10 + f17;
        float f19 = this.f33078p;
        float f20 = f11 + f19;
        float f21 = this.f33074l;
        float f22 = (f12 - f21) - f17;
        float f23 = this.f33077o;
        float f24 = (f13 - f23) - f19;
        float f25 = (f10 + f12) - f21;
        float f26 = (f11 + f13) - f23;
        float floatBits = f33062x.set(this.f33081s).mul(aVar.getColor()).toFloatBits();
        int i10 = this.f33064b;
        if (i10 != -1) {
            q(i10, f10, f11, this.f33073k, this.f33078p, floatBits);
        }
        int i11 = this.f33065c;
        if (i11 != -1) {
            q(i11, f18, f11, f22, this.f33078p, floatBits);
        }
        int i12 = this.f33066d;
        if (i12 != -1) {
            q(i12, f25, f11, this.f33074l, this.f33078p, floatBits);
        }
        int i13 = this.f33067e;
        if (i13 != -1) {
            f14 = f20;
            f15 = f24;
            q(i13, f10, f14, this.f33073k, f15, floatBits);
        } else {
            f14 = f20;
            f15 = f24;
        }
        int i14 = this.f33068f;
        if (i14 != -1) {
            q(i14, f18, f14, f22, f15, floatBits);
        }
        int i15 = this.f33069g;
        if (i15 != -1) {
            q(i15, f25, f14, this.f33074l, f15, floatBits);
        }
        int i16 = this.f33070h;
        if (i16 != -1) {
            f16 = f26;
            q(i16, f10, f16, this.f33073k, this.f33077o, floatBits);
        } else {
            f16 = f26;
        }
        int i17 = this.f33071i;
        if (i17 != -1) {
            q(i17, f18, f16, f22, this.f33077o, floatBits);
        }
        int i18 = this.f33072j;
        if (i18 != -1) {
            q(i18, f25, f16, this.f33074l, this.f33077o, floatBits);
        }
    }

    public void p(float f10, float f11) {
        this.f33073k *= f10;
        this.f33074l *= f10;
        this.f33077o *= f11;
        this.f33078p *= f11;
        this.f33075m *= f10;
        this.f33076n *= f11;
        float f12 = this.f33082t;
        if (f12 != -1.0f) {
            this.f33082t = f12 * f10;
        }
        float f13 = this.f33083u;
        if (f13 != -1.0f) {
            this.f33083u = f13 * f10;
        }
        float f14 = this.f33084v;
        if (f14 != -1.0f) {
            this.f33084v = f14 * f11;
        }
        float f15 = this.f33085w;
        if (f15 != -1.0f) {
            this.f33085w = f15 * f11;
        }
    }

    public final void q(int i10, float f10, float f11, float f12, float f13, float f14) {
        float f15 = f12 + f10;
        float f16 = f13 + f11;
        float[] fArr = this.f33079q;
        fArr[i10] = f10;
        fArr[i10 + 1] = f11;
        fArr[i10 + 2] = f14;
        fArr[i10 + 5] = f10;
        fArr[i10 + 6] = f16;
        fArr[i10 + 7] = f14;
        fArr[i10 + 10] = f15;
        fArr[i10 + 11] = f16;
        fArr[i10 + 12] = f14;
        fArr[i10 + 15] = f15;
        fArr[i10 + 16] = f11;
        fArr[i10 + 17] = f14;
    }

    public void r(float f10, float f11, float f12, float f13) {
        this.f33082t = f10;
        this.f33083u = f11;
        this.f33084v = f12;
        this.f33085w = f13;
    }

    public e(n nVar) {
        this.f33079q = new float[180];
        this.f33081s = new Color(Color.WHITE);
        this.f33082t = -1.0f;
        this.f33083u = -1.0f;
        this.f33084v = -1.0f;
        this.f33085w = -1.0f;
        n(new n[]{null, null, null, null, nVar, null, null, null, null});
    }

    public e(e eVar, Color color) {
        this.f33079q = new float[180];
        Color color2 = new Color(Color.WHITE);
        this.f33081s = color2;
        this.f33082t = -1.0f;
        this.f33083u = -1.0f;
        this.f33084v = -1.0f;
        this.f33085w = -1.0f;
        this.f33063a = eVar.f33063a;
        this.f33064b = eVar.f33064b;
        this.f33065c = eVar.f33065c;
        this.f33066d = eVar.f33066d;
        this.f33067e = eVar.f33067e;
        this.f33068f = eVar.f33068f;
        this.f33069g = eVar.f33069g;
        this.f33070h = eVar.f33070h;
        this.f33071i = eVar.f33071i;
        this.f33072j = eVar.f33072j;
        this.f33073k = eVar.f33073k;
        this.f33074l = eVar.f33074l;
        this.f33075m = eVar.f33075m;
        this.f33076n = eVar.f33076n;
        this.f33077o = eVar.f33077o;
        this.f33078p = eVar.f33078p;
        this.f33082t = eVar.f33082t;
        this.f33084v = eVar.f33084v;
        this.f33085w = eVar.f33085w;
        this.f33083u = eVar.f33083u;
        float[] fArr = new float[eVar.f33079q.length];
        this.f33079q = fArr;
        float[] fArr2 = eVar.f33079q;
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
        this.f33080r = eVar.f33080r;
        color2.set(color);
    }
}
