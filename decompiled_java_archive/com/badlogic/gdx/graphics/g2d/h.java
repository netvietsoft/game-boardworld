package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Matrix4;
/* JADX INFO: loaded from: classes.dex */
public class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mesh f33093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f33094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short[] f33095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Texture f33098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f33099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f33100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix4 f33102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix4 f33103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Matrix4 f33104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f33105m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33106n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33107o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f33108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final j3.l f33110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j3.l f33111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f33112t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Color f33113u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f33114v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f33115w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f33116x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f33117y;

    public h() {
        this(2000, null);
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void A(Matrix4 matrix4) {
        if (this.f33101i) {
            flush();
        }
        this.f33102j.set(matrix4);
        if (this.f33101i) {
            F();
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void C() {
        if (this.f33101i) {
            throw new IllegalStateException("PolygonSpriteBatch.end must be called before begin.");
        }
        this.f33115w = 0;
        d3.g.f64393g.f0(false);
        j3.l lVar = this.f33111s;
        if (lVar != null) {
            lVar.u();
        } else {
            this.f33110r.u();
        }
        F();
        this.f33101i = true;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void D(Texture texture, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        if (!this.f33101i) {
            throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
        }
        short[] sArr = this.f33095c;
        float[] fArr = this.f33094b;
        if (texture != this.f33098f) {
            G(texture);
        } else if (this.f33097e + 6 > sArr.length || this.f33096d + 20 > fArr.length) {
            flush();
        }
        int i10 = this.f33097e;
        int i11 = this.f33096d;
        int i12 = i11 / 5;
        short s10 = (short) i12;
        sArr[i10] = s10;
        sArr[i10 + 1] = (short) (i12 + 1);
        short s11 = (short) (i12 + 2);
        sArr[i10 + 2] = s11;
        sArr[i10 + 3] = s11;
        sArr[i10 + 4] = (short) (i12 + 3);
        sArr[i10 + 5] = s10;
        this.f33097e = i10 + 6;
        float f18 = f12 + f10;
        float f19 = f13 + f11;
        float f20 = this.f33114v;
        fArr[i11] = f10;
        fArr[i11 + 1] = f11;
        fArr[i11 + 2] = f20;
        fArr[i11 + 3] = f14;
        fArr[i11 + 4] = f15;
        fArr[i11 + 5] = f10;
        fArr[i11 + 6] = f19;
        fArr[i11 + 7] = f20;
        fArr[i11 + 8] = f14;
        fArr[i11 + 9] = f17;
        fArr[i11 + 10] = f18;
        fArr[i11 + 11] = f19;
        fArr[i11 + 12] = f20;
        fArr[i11 + 13] = f16;
        fArr[i11 + 14] = f17;
        fArr[i11 + 15] = f18;
        fArr[i11 + 16] = f11;
        fArr[i11 + 17] = f20;
        fArr[i11 + 18] = f16;
        fArr[i11 + 19] = f15;
        this.f33096d = i11 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void E(Matrix4 matrix4) {
        if (this.f33101i) {
            flush();
        }
        this.f33103k.set(matrix4);
        if (this.f33101i) {
            F();
        }
    }

    public void F() {
        this.f33104l.set(this.f33103k).mul(this.f33102j);
        j3.l lVar = this.f33111s;
        if (lVar != null) {
            lVar.Y("u_projTrans", this.f33104l);
            this.f33111s.b0("u_texture", 0);
        } else {
            this.f33110r.Y("u_projTrans", this.f33104l);
            this.f33110r.b0("u_texture", 0);
        }
    }

    public void G(Texture texture) {
        flush();
        this.f33098f = texture;
        this.f33099g = 1.0f / texture.S();
        this.f33100h = 1.0f / texture.Q();
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void a() {
        if (!this.f33101i) {
            throw new IllegalStateException("PolygonSpriteBatch.begin must be called before end.");
        }
        if (this.f33096d > 0) {
            flush();
        }
        this.f33098f = null;
        this.f33101i = false;
        com.badlogic.gdx.graphics.d dVar = d3.g.f64393g;
        dVar.f0(true);
        if (o()) {
            dVar.R(3042);
        }
    }

    public void d(Texture texture, float[] fArr, int i10, int i11, short[] sArr, int i12, int i13) {
        if (!this.f33101i) {
            throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
        }
        short[] sArr2 = this.f33095c;
        float[] fArr2 = this.f33094b;
        if (texture != this.f33098f) {
            G(texture);
        } else if (this.f33097e + i13 > sArr2.length || this.f33096d + i11 > fArr2.length) {
            flush();
        }
        int i14 = this.f33097e;
        int i15 = this.f33096d;
        int i16 = i15 / 5;
        int i17 = i13 + i12;
        while (i12 < i17) {
            sArr2[i14] = (short) (sArr[i12] + i16);
            i12++;
            i14++;
        }
        this.f33097e = i14;
        System.arraycopy(fArr, i10, fArr2, i15, i11);
        this.f33096d += i11;
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        j3.l lVar;
        this.f33093a.dispose();
        if (!this.f33112t || (lVar = this.f33110r) == null) {
            return;
        }
        lVar.dispose();
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void flush() {
        if (this.f33096d == 0) {
            return;
        }
        this.f33115w++;
        this.f33116x++;
        int i10 = this.f33097e;
        if (i10 > this.f33117y) {
            this.f33117y = i10;
        }
        this.f33098f.u();
        Mesh mesh = this.f33093a;
        mesh.T(this.f33094b, 0, this.f33096d);
        mesh.S(this.f33095c, 0, i10);
        if (this.f33105m) {
            d3.g.f64393g.R(3042);
        } else {
            d3.g.f64393g.b(3042);
            int i11 = this.f33106n;
            if (i11 != -1) {
                d3.g.f64393g.Z(i11, this.f33107o, this.f33108p, this.f33109q);
            }
        }
        j3.l lVar = this.f33111s;
        if (lVar == null) {
            lVar = this.f33110r;
        }
        mesh.P(lVar, 4, 0, i10);
        this.f33096d = 0;
        this.f33097e = 0;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void g(int i10, int i11) {
        j(i10, i11, i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public Color getColor() {
        return this.f33113u;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void h(n nVar, float f10, float f11, float f12, float f13) {
        if (!this.f33101i) {
            throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
        }
        short[] sArr = this.f33095c;
        float[] fArr = this.f33094b;
        Texture texture = nVar.f33230a;
        if (texture != this.f33098f) {
            G(texture);
        } else if (this.f33097e + 6 > sArr.length || this.f33096d + 20 > fArr.length) {
            flush();
        }
        int i10 = this.f33097e;
        int i11 = this.f33096d;
        int i12 = i11 / 5;
        short s10 = (short) i12;
        sArr[i10] = s10;
        sArr[i10 + 1] = (short) (i12 + 1);
        short s11 = (short) (i12 + 2);
        sArr[i10 + 2] = s11;
        sArr[i10 + 3] = s11;
        sArr[i10 + 4] = (short) (i12 + 3);
        sArr[i10 + 5] = s10;
        this.f33097e = i10 + 6;
        float f14 = f12 + f10;
        float f15 = f13 + f11;
        float f16 = nVar.f33231b;
        float f17 = nVar.f33234e;
        float f18 = nVar.f33233d;
        float f19 = nVar.f33232c;
        float f20 = this.f33114v;
        fArr[i11] = f10;
        fArr[i11 + 1] = f11;
        fArr[i11 + 2] = f20;
        fArr[i11 + 3] = f16;
        fArr[i11 + 4] = f17;
        fArr[i11 + 5] = f10;
        fArr[i11 + 6] = f15;
        fArr[i11 + 7] = f20;
        fArr[i11 + 8] = f16;
        fArr[i11 + 9] = f19;
        fArr[i11 + 10] = f14;
        fArr[i11 + 11] = f15;
        fArr[i11 + 12] = f20;
        fArr[i11 + 13] = f18;
        fArr[i11 + 14] = f19;
        fArr[i11 + 15] = f14;
        fArr[i11 + 16] = f11;
        fArr[i11 + 17] = f20;
        fArr[i11 + 18] = f18;
        fArr[i11 + 19] = f17;
        this.f33096d = i11 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void j(int i10, int i11, int i12, int i13) {
        if (this.f33106n == i10 && this.f33107o == i11 && this.f33108p == i12 && this.f33109q == i13) {
            return;
        }
        flush();
        this.f33106n = i10;
        this.f33107o = i11;
        this.f33108p = i12;
        this.f33109q = i13;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void m(float f10) {
        Color.abgr8888ToColor(this.f33113u, f10);
        this.f33114v = f10;
    }

    public boolean o() {
        return !this.f33105m;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b A[LOOP:0: B:16:0x0059->B:17:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[SYNTHETIC] */
    @Override // com.badlogic.gdx.graphics.g2d.a
    public void p(Texture texture, float[] fArr, int i10, int i11) {
        int iMin;
        int i12;
        int i13;
        short s10;
        int i14;
        int i15;
        if (!this.f33101i) {
            throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
        }
        short[] sArr = this.f33095c;
        float[] fArr2 = this.f33094b;
        int i16 = (i11 / 20) * 6;
        if (texture != this.f33098f) {
            G(texture);
            iMin = Math.min(Math.min(i11, fArr2.length - (fArr2.length % 20)), (sArr.length / 6) * 20);
            i12 = iMin / 20;
        } else {
            if (this.f33097e + i16 > sArr.length || this.f33096d + i11 > fArr2.length) {
                flush();
                iMin = Math.min(Math.min(i11, fArr2.length - (fArr2.length % 20)), (sArr.length / 6) * 20);
                i12 = iMin / 20;
            } else {
                iMin = i11;
            }
            i13 = this.f33096d;
            s10 = (short) (i13 / 5);
            i14 = this.f33097e;
            i15 = i16 + i14;
            while (i14 < i15) {
                sArr[i14] = s10;
                sArr[i14 + 1] = (short) (s10 + 1);
                short s11 = (short) (s10 + 2);
                sArr[i14 + 2] = s11;
                sArr[i14 + 3] = s11;
                sArr[i14 + 4] = (short) (s10 + 3);
                sArr[i14 + 5] = s10;
                i14 += 6;
                s10 = (short) (s10 + 4);
            }
            while (true) {
                System.arraycopy(fArr, i10, fArr2, i13, iMin);
                this.f33096d = i13 + iMin;
                this.f33097e = i14;
                i11 -= iMin;
                if (i11 == 0) {
                    return;
                }
                i10 += iMin;
                flush();
                i13 = 0;
                if (iMin > i11) {
                    iMin = Math.min(i11, (sArr.length / 6) * 20);
                    i14 = (iMin / 20) * 6;
                }
            }
        }
        i16 = i12 * 6;
        i13 = this.f33096d;
        s10 = (short) (i13 / 5);
        i14 = this.f33097e;
        i15 = i16 + i14;
        while (i14 < i15) {
            sArr[i14] = s10;
            sArr[i14 + 1] = (short) (s10 + 1);
            short s12 = (short) (s10 + 2);
            sArr[i14 + 2] = s12;
            sArr[i14 + 3] = s12;
            sArr[i14 + 4] = (short) (s10 + 3);
            sArr[i14 + 5] = s10;
            i14 += 6;
            s10 = (short) (s10 + 4);
        }
        while (true) {
            System.arraycopy(fArr, i10, fArr2, i13, iMin);
            this.f33096d = i13 + iMin;
            this.f33097e = i14;
            i11 -= iMin;
            if (i11 == 0) {
                return;
            }
            i10 += iMin;
            flush();
            i13 = 0;
            if (iMin > i11) {
                iMin = Math.min(i11, (sArr.length / 6) * 20);
                i14 = (iMin / 20) * 6;
            }
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public Matrix4 q() {
        return this.f33103k;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void setColor(Color color) {
        this.f33113u.set(color);
        this.f33114v = color.toFloatBits();
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public Matrix4 t() {
        return this.f33102j;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void v(n nVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        if (!this.f33101i) {
            throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
        }
        short[] sArr = this.f33095c;
        float[] fArr = this.f33094b;
        Texture texture = nVar.f33230a;
        if (texture != this.f33098f) {
            G(texture);
        } else if (this.f33097e + 6 > sArr.length || this.f33096d + 20 > fArr.length) {
            flush();
        }
        int i10 = this.f33097e;
        int i11 = this.f33096d / 5;
        short s10 = (short) i11;
        sArr[i10] = s10;
        sArr[i10 + 1] = (short) (i11 + 1);
        short s11 = (short) (i11 + 2);
        sArr[i10 + 2] = s11;
        sArr[i10 + 3] = s11;
        sArr[i10 + 4] = (short) (i11 + 3);
        sArr[i10 + 5] = s10;
        this.f33097e = i10 + 6;
        float f26 = f10 + f12;
        float f27 = f11 + f13;
        float f28 = -f12;
        float f29 = -f13;
        float f30 = f14 - f12;
        float f31 = f15 - f13;
        if (f16 != 1.0f || f17 != 1.0f) {
            f28 *= f16;
            f29 *= f17;
            f30 *= f16;
            f31 *= f17;
        }
        if (f18 != 0.0f) {
            float fH = com.badlogic.gdx.math.f.h(f18);
            float fY = com.badlogic.gdx.math.f.y(f18);
            float f32 = fH * f28;
            f20 = f32 - (fY * f29);
            float f33 = f28 * fY;
            float f34 = (f29 * fH) + f33;
            float f35 = fY * f31;
            f19 = f32 - f35;
            float f36 = f31 * fH;
            f23 = f33 + f36;
            float f37 = (fH * f30) - f35;
            float f38 = f36 + (fY * f30);
            f22 = f38 - (f23 - f34);
            f25 = (f37 - f19) + f20;
            f30 = f37;
            f21 = f34;
            f24 = f38;
        } else {
            f19 = f28;
            f20 = f19;
            f21 = f29;
            f22 = f21;
            f23 = f31;
            f24 = f23;
            f25 = f30;
        }
        float f39 = f20 + f26;
        float f40 = f21 + f27;
        float f41 = f19 + f26;
        float f42 = f23 + f27;
        float f43 = f30 + f26;
        float f44 = f24 + f27;
        float f45 = f25 + f26;
        float f46 = f22 + f27;
        float f47 = nVar.f33231b;
        float f48 = nVar.f33234e;
        float f49 = nVar.f33233d;
        float f50 = nVar.f33232c;
        float f51 = this.f33114v;
        int i12 = this.f33096d;
        fArr[i12] = f39;
        fArr[i12 + 1] = f40;
        fArr[i12 + 2] = f51;
        fArr[i12 + 3] = f47;
        fArr[i12 + 4] = f48;
        fArr[i12 + 5] = f41;
        fArr[i12 + 6] = f42;
        fArr[i12 + 7] = f51;
        fArr[i12 + 8] = f47;
        fArr[i12 + 9] = f50;
        fArr[i12 + 10] = f43;
        fArr[i12 + 11] = f44;
        fArr[i12 + 12] = f51;
        fArr[i12 + 13] = f49;
        fArr[i12 + 14] = f50;
        fArr[i12 + 15] = f45;
        fArr[i12 + 16] = f46;
        fArr[i12 + 17] = f51;
        fArr[i12 + 18] = f49;
        fArr[i12 + 19] = f48;
        this.f33096d = i12 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public float z() {
        return this.f33114v;
    }

    public h(int i10, j3.l lVar) {
        this(i10, i10 * 2, lVar);
    }

    public h(int i10, int i11, j3.l lVar) {
        this.f33099g = 0.0f;
        this.f33100h = 0.0f;
        this.f33102j = new Matrix4();
        Matrix4 matrix4 = new Matrix4();
        this.f33103k = matrix4;
        this.f33104l = new Matrix4();
        this.f33106n = 770;
        this.f33107o = 771;
        this.f33108p = 770;
        this.f33109q = 771;
        this.f33113u = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.f33114v = Color.WHITE_FLOAT_BITS;
        this.f33115w = 0;
        this.f33116x = 0;
        this.f33117y = 0;
        if (i10 <= 32767) {
            int i12 = i11 * 3;
            this.f33093a = new Mesh(d3.g.f64395i != null ? Mesh.VertexDataType.VertexBufferObjectWithVAO : Mesh.VertexDataType.VertexArray, false, i10, i12, new com.badlogic.gdx.graphics.k(1, 2, "a_position"), new com.badlogic.gdx.graphics.k(4, 4, "a_color"), new com.badlogic.gdx.graphics.k(16, 2, "a_texCoord0"));
            this.f33094b = new float[i10 * 5];
            this.f33095c = new short[i12];
            if (lVar == null) {
                this.f33110r = j.d();
                this.f33112t = true;
            } else {
                this.f33110r = lVar;
            }
            matrix4.setToOrtho2D(0.0f, 0.0f, d3.g.f64388b.getWidth(), d3.g.f64388b.getHeight());
            return;
        }
        throw new IllegalArgumentException("Can't have more than 32767 vertices per batch: " + i10);
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void setColor(float f10, float f11, float f12, float f13) {
        this.f33113u.set(f10, f11, f12, f13);
        this.f33114v = this.f33113u.toFloatBits();
    }
}
