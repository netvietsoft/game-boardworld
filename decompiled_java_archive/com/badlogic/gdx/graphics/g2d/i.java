package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
/* JADX INFO: loaded from: classes.dex */
public class i extends n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f33118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Color f33119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f33120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f33121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f33122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f33123m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f33124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f33125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f33126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f33127q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f33128r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f33129s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f33130t;

    public i() {
        this.f33118h = new float[20];
        this.f33119i = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.f33120j = Color.WHITE_FLOAT_BITS;
        this.f33128r = 1.0f;
        this.f33129s = 1.0f;
        this.f33130t = true;
        B(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public void A(float f10, float f11, float f12, float f13) {
        this.f33121k = f10;
        this.f33122l = f11;
        this.f33123m = f12;
        this.f33124n = f13;
        if (this.f33130t) {
            return;
        }
        if (this.f33127q != 0.0f || this.f33128r != 1.0f || this.f33129s != 1.0f) {
            this.f33130t = true;
            return;
        }
        float f14 = f12 + f10;
        float f15 = f13 + f11;
        float[] fArr = this.f33118h;
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[5] = f10;
        fArr[6] = f15;
        fArr[10] = f14;
        fArr[11] = f15;
        fArr[15] = f14;
        fArr[16] = f11;
    }

    public void B(float f10, float f11, float f12, float f13) {
        this.f33119i.set(f10, f11, f12, f13);
        float floatBits = this.f33119i.toFloatBits();
        this.f33120j = floatBits;
        float[] fArr = this.f33118h;
        fArr[2] = floatBits;
        fArr[7] = floatBits;
        fArr[12] = floatBits;
        fArr[17] = floatBits;
    }

    public void C(Color color) {
        this.f33119i.set(color);
        float floatBits = color.toFloatBits();
        this.f33120j = floatBits;
        float[] fArr = this.f33118h;
        fArr[2] = floatBits;
        fArr[7] = floatBits;
        fArr[12] = floatBits;
        fArr[17] = floatBits;
    }

    public void D(float f10, float f11) {
        this.f33125o = f10;
        this.f33126p = f11;
        this.f33130t = true;
    }

    public void E(float f10) {
        float f11 = this.f33120j;
        if (f10 != f11 || (f10 == 0.0f && f11 == 0.0f && Float.floatToIntBits(f10) != Float.floatToIntBits(this.f33120j))) {
            this.f33120j = f10;
            Color.abgr8888ToColor(this.f33119i, f10);
            float[] fArr = this.f33118h;
            fArr[2] = f10;
            fArr[7] = f10;
            fArr[12] = f10;
            fArr[17] = f10;
        }
    }

    public void F(float f10) {
        this.f33127q = f10;
        this.f33130t = true;
    }

    public void G(float f10) {
        this.f33128r = f10;
        this.f33129s = f10;
        this.f33130t = true;
    }

    public void H(float f10, float f11) {
        this.f33128r = f10;
        this.f33129s = f11;
        this.f33130t = true;
    }

    public void I(float f10, float f11) {
        this.f33123m = f10;
        this.f33124n = f11;
        if (this.f33130t) {
            return;
        }
        if (this.f33127q != 0.0f || this.f33128r != 1.0f || this.f33129s != 1.0f) {
            this.f33130t = true;
            return;
        }
        float f12 = this.f33121k;
        float f13 = f10 + f12;
        float f14 = this.f33122l;
        float f15 = f11 + f14;
        float[] fArr = this.f33118h;
        fArr[0] = f12;
        fArr[1] = f14;
        fArr[5] = f12;
        fArr[6] = f15;
        fArr[10] = f13;
        fArr[11] = f15;
        fArr[15] = f13;
        fArr[16] = f14;
    }

    public void J(float f10, float f11) {
        this.f33121k += f10;
        this.f33122l += f11;
        if (this.f33130t) {
            return;
        }
        if (this.f33127q != 0.0f || this.f33128r != 1.0f || this.f33129s != 1.0f) {
            this.f33130t = true;
            return;
        }
        float[] fArr = this.f33118h;
        fArr[0] = fArr[0] + f10;
        fArr[1] = fArr[1] + f11;
        fArr[5] = fArr[5] + f10;
        fArr[6] = fArr[6] + f11;
        fArr[10] = fArr[10] + f10;
        fArr[11] = fArr[11] + f11;
        fArr[15] = fArr[15] + f10;
        fArr[16] = fArr[16] + f11;
    }

    @Override // com.badlogic.gdx.graphics.g2d.n
    public void a(boolean z10, boolean z11) {
        super.a(z10, z11);
        float[] fArr = this.f33118h;
        if (z10) {
            float f10 = fArr[3];
            fArr[3] = fArr[13];
            fArr[13] = f10;
            float f11 = fArr[8];
            fArr[8] = fArr[18];
            fArr[18] = f11;
        }
        if (z11) {
            float f12 = fArr[4];
            fArr[4] = fArr[14];
            fArr[14] = f12;
            float f13 = fArr[9];
            fArr[9] = fArr[19];
            fArr[19] = f13;
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.n
    public void k(float f10, float f11, float f12, float f13) {
        super.k(f10, f11, f12, f13);
        float[] fArr = this.f33118h;
        fArr[3] = f10;
        fArr[4] = f13;
        fArr[8] = f10;
        fArr[9] = f11;
        fArr[13] = f12;
        fArr[14] = f11;
        fArr[18] = f12;
        fArr[19] = f13;
    }

    public void o(a aVar) {
        aVar.p(this.f33230a, u(), 0, 20);
    }

    public Color p() {
        return this.f33119i;
    }

    public float q() {
        return this.f33124n;
    }

    public float r() {
        return this.f33125o;
    }

    public float s() {
        return this.f33126p;
    }

    public float t() {
        return this.f33120j;
    }

    public float[] u() {
        if (this.f33130t) {
            this.f33130t = false;
            float[] fArr = this.f33118h;
            float f10 = -this.f33125o;
            float f11 = -this.f33126p;
            float f12 = this.f33123m + f10;
            float f13 = this.f33124n + f11;
            float f14 = this.f33121k - f10;
            float f15 = this.f33122l - f11;
            float f16 = this.f33128r;
            if (f16 != 1.0f || this.f33129s != 1.0f) {
                f10 *= f16;
                float f17 = this.f33129s;
                f11 *= f17;
                f12 *= f16;
                f13 *= f17;
            }
            float f18 = this.f33127q;
            if (f18 != 0.0f) {
                float fH = com.badlogic.gdx.math.f.h(f18);
                float fY = com.badlogic.gdx.math.f.y(this.f33127q);
                float f19 = f10 * fH;
                float f20 = f10 * fY;
                float f21 = f11 * fH;
                float f22 = f12 * fH;
                float f23 = fH * f13;
                float f24 = f13 * fY;
                float f25 = (f19 - (f11 * fY)) + f14;
                float f26 = f21 + f20 + f15;
                fArr[0] = f25;
                fArr[1] = f26;
                float f27 = (f19 - f24) + f14;
                float f28 = f20 + f23 + f15;
                fArr[5] = f27;
                fArr[6] = f28;
                float f29 = (f22 - f24) + f14;
                float f30 = f23 + (f12 * fY) + f15;
                fArr[10] = f29;
                fArr[11] = f30;
                fArr[15] = f25 + (f29 - f27);
                fArr[16] = f30 - (f28 - f26);
            } else {
                float f31 = f10 + f14;
                float f32 = f11 + f15;
                float f33 = f12 + f14;
                float f34 = f13 + f15;
                fArr[0] = f31;
                fArr[1] = f32;
                fArr[5] = f31;
                fArr[6] = f34;
                fArr[10] = f33;
                fArr[11] = f34;
                fArr[15] = f33;
                fArr[16] = f32;
            }
        }
        return this.f33118h;
    }

    public float v() {
        return this.f33123m;
    }

    public float w() {
        return this.f33121k;
    }

    public float x() {
        return this.f33122l;
    }

    public void y(boolean z10) {
        float[] fArr = this.f33118h;
        if (z10) {
            float f10 = fArr[4];
            fArr[4] = fArr[19];
            fArr[19] = fArr[14];
            fArr[14] = fArr[9];
            fArr[9] = f10;
            float f11 = fArr[3];
            fArr[3] = fArr[18];
            fArr[18] = fArr[13];
            fArr[13] = fArr[8];
            fArr[8] = f11;
            return;
        }
        float f12 = fArr[4];
        fArr[4] = fArr[9];
        fArr[9] = fArr[14];
        fArr[14] = fArr[19];
        fArr[19] = f12;
        float f13 = fArr[3];
        fArr[3] = fArr[8];
        fArr[8] = fArr[13];
        fArr[13] = fArr[18];
        fArr[18] = f13;
    }

    public void z(i iVar) {
        if (iVar == null) {
            throw new IllegalArgumentException("sprite cannot be null.");
        }
        System.arraycopy(iVar.f33118h, 0, this.f33118h, 0, 20);
        this.f33230a = iVar.f33230a;
        this.f33231b = iVar.f33231b;
        this.f33232c = iVar.f33232c;
        this.f33233d = iVar.f33233d;
        this.f33234e = iVar.f33234e;
        this.f33121k = iVar.f33121k;
        this.f33122l = iVar.f33122l;
        this.f33123m = iVar.f33123m;
        this.f33124n = iVar.f33124n;
        this.f33235f = iVar.f33235f;
        this.f33236g = iVar.f33236g;
        this.f33125o = iVar.f33125o;
        this.f33126p = iVar.f33126p;
        this.f33127q = iVar.f33127q;
        this.f33128r = iVar.f33128r;
        this.f33129s = iVar.f33129s;
        this.f33119i.set(iVar.f33119i);
        this.f33130t = iVar.f33130t;
    }

    public i(Texture texture) {
        this(texture, 0, 0, texture.S(), texture.Q());
    }

    public i(Texture texture, int i10, int i11, int i12, int i13) {
        this.f33118h = new float[20];
        this.f33119i = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.f33120j = Color.WHITE_FLOAT_BITS;
        this.f33128r = 1.0f;
        this.f33129s = 1.0f;
        this.f33130t = true;
        if (texture != null) {
            this.f33230a = texture;
            l(i10, i11, i12, i13);
            B(1.0f, 1.0f, 1.0f, 1.0f);
            I(Math.abs(i12), Math.abs(i13));
            D(this.f33123m / 2.0f, this.f33124n / 2.0f);
            return;
        }
        throw new IllegalArgumentException("texture cannot be null.");
    }

    public i(n nVar) {
        this.f33118h = new float[20];
        this.f33119i = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.f33120j = Color.WHITE_FLOAT_BITS;
        this.f33128r = 1.0f;
        this.f33129s = 1.0f;
        this.f33130t = true;
        m(nVar);
        B(1.0f, 1.0f, 1.0f, 1.0f);
        I(nVar.c(), nVar.b());
        D(this.f33123m / 2.0f, this.f33124n / 2.0f);
    }

    public i(i iVar) {
        this.f33118h = new float[20];
        this.f33119i = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.f33120j = Color.WHITE_FLOAT_BITS;
        this.f33128r = 1.0f;
        this.f33129s = 1.0f;
        this.f33130t = true;
        z(iVar);
    }
}
