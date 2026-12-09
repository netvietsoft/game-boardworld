package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Texture;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Texture f33230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f33231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f33232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33236g;

    public n() {
    }

    public void a(boolean z10, boolean z11) {
        if (z10) {
            float f10 = this.f33231b;
            this.f33231b = this.f33233d;
            this.f33233d = f10;
        }
        if (z11) {
            float f11 = this.f33232c;
            this.f33232c = this.f33234e;
            this.f33234e = f11;
        }
    }

    public int b() {
        return this.f33236g;
    }

    public int c() {
        return this.f33235f;
    }

    public int d() {
        return Math.round(this.f33231b * this.f33230a.S());
    }

    public int e() {
        return Math.round(this.f33232c * this.f33230a.Q());
    }

    public Texture f() {
        return this.f33230a;
    }

    public float g() {
        return this.f33231b;
    }

    public float h() {
        return this.f33233d;
    }

    public float i() {
        return this.f33232c;
    }

    public float j() {
        return this.f33234e;
    }

    public void k(float f10, float f11, float f12, float f13) {
        int iS = this.f33230a.S();
        int iQ = this.f33230a.Q();
        float f14 = iS;
        this.f33235f = Math.round(Math.abs(f12 - f10) * f14);
        float f15 = iQ;
        int iRound = Math.round(Math.abs(f13 - f11) * f15);
        this.f33236g = iRound;
        if (this.f33235f == 1 && iRound == 1) {
            float f16 = 0.25f / f14;
            f10 += f16;
            f12 -= f16;
            float f17 = 0.25f / f15;
            f11 += f17;
            f13 -= f17;
        }
        this.f33231b = f10;
        this.f33232c = f11;
        this.f33233d = f12;
        this.f33234e = f13;
    }

    public void l(int i10, int i11, int i12, int i13) {
        float fS = 1.0f / this.f33230a.S();
        float fQ = 1.0f / this.f33230a.Q();
        k(i10 * fS, i11 * fQ, (i10 + i12) * fS, (i11 + i13) * fQ);
        this.f33235f = Math.abs(i12);
        this.f33236g = Math.abs(i13);
    }

    public void m(n nVar) {
        this.f33230a = nVar.f33230a;
        k(nVar.f33231b, nVar.f33232c, nVar.f33233d, nVar.f33234e);
    }

    public void n(n nVar, int i10, int i11, int i12, int i13) {
        this.f33230a = nVar.f33230a;
        l(nVar.d() + i10, nVar.e() + i11, i12, i13);
    }

    public n(Texture texture) {
        if (texture == null) {
            throw new IllegalArgumentException("texture cannot be null.");
        }
        this.f33230a = texture;
        l(0, 0, texture.S(), texture.Q());
    }

    public n(Texture texture, int i10, int i11, int i12, int i13) {
        this.f33230a = texture;
        l(i10, i11, i12, i13);
    }

    public n(n nVar) {
        m(nVar);
    }

    public n(n nVar, int i10, int i11, int i12, int i13) {
        n(nVar, i10, i11, i12, i13);
    }
}
