package com.badlogic.gdx.math;
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f33399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f33400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f33401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f33405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f33406h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f33407i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f33408j = true;

    public g(float[] fArr) {
        if (fArr.length < 6) {
            throw new IllegalArgumentException("polygons must contain at least 3 points.");
        }
        this.f33399a = fArr;
    }

    public boolean a(float f10, float f11) {
        float[] fArrB = b();
        int length = fArrB.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            float f12 = fArrB[i10];
            float f13 = fArrB[i10 + 1];
            int i12 = i10 + 2;
            float f14 = fArrB[i12 % length];
            float f15 = fArrB[(i10 + 3) % length];
            if (((f13 <= f11 && f11 < f15) || (f15 <= f11 && f11 < f13)) && f10 < (((f14 - f12) / (f15 - f13)) * (f11 - f13)) + f12) {
                i11++;
            }
            i10 = i12;
        }
        return (i11 & 1) == 1;
    }

    public float[] b() {
        if (!this.f33408j) {
            return this.f33400b;
        }
        this.f33408j = false;
        float[] fArr = this.f33399a;
        float[] fArr2 = this.f33400b;
        if (fArr2 == null || fArr2.length != fArr.length) {
            this.f33400b = new float[fArr.length];
        }
        float[] fArr3 = this.f33400b;
        float f10 = this.f33401c;
        float f11 = this.f33402d;
        float f12 = this.f33403e;
        float f13 = this.f33404f;
        float f14 = this.f33406h;
        float f15 = this.f33407i;
        boolean z10 = (f14 == 1.0f && f15 == 1.0f) ? false : true;
        float f16 = this.f33405g;
        float fH = f.h(f16);
        float fY = f.y(f16);
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10 += 2) {
            float f17 = fArr[i10] - f12;
            int i11 = i10 + 1;
            float f18 = fArr[i11] - f13;
            if (z10) {
                f17 *= f14;
                f18 *= f15;
            }
            if (f16 != 0.0f) {
                float f19 = (fH * f17) - (fY * f18);
                f18 = (f17 * fY) + (f18 * fH);
                f17 = f19;
            }
            fArr3[i10] = f17 + f10 + f12;
            fArr3[i11] = f11 + f18 + f13;
        }
        return fArr3;
    }

    public void c(float f10, float f11) {
        this.f33401c = f10;
        this.f33402d = f11;
        this.f33408j = true;
    }
}
