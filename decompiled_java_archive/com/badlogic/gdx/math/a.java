package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.m0;
import com.badlogic.gdx.utils.s;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short[] f33331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f33332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33333d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f33330a = new m0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f33334e = new s();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m0 f33335f = new m0();

    public static int b(float f10, float f11, float f12, float f13, float f14, float f15) {
        return (int) Math.signum((f10 * (f15 - f13)) + (f12 * (f11 - f15)) + (f14 * (f13 - f11)));
    }

    public final int a(int i10) {
        short[] sArr = this.f33331b;
        int i11 = sArr[i(i10)] * 2;
        int i12 = sArr[i10] * 2;
        int i13 = sArr[h(i10)] * 2;
        float[] fArr = this.f33332c;
        return b(fArr[i11], fArr[i11 + 1], fArr[i12], fArr[i12 + 1], fArr[i13], fArr[i13 + 1]);
    }

    public m0 c(float[] fArr) {
        return d(fArr, 0, fArr.length);
    }

    public m0 d(float[] fArr, int i10, int i11) {
        this.f33332c = fArr;
        int i12 = i11 / 2;
        this.f33333d = i12;
        int i13 = i10 / 2;
        m0 m0Var = this.f33330a;
        m0Var.c();
        m0Var.d(i12);
        m0Var.f33687b = i12;
        short[] sArr = m0Var.f33686a;
        this.f33331b = sArr;
        if (c.a(fArr, i10, i11)) {
            for (short s10 = 0; s10 < i12; s10 = (short) (s10 + 1)) {
                sArr[s10] = (short) (i13 + s10);
            }
        } else {
            int i14 = i12 - 1;
            for (int i15 = 0; i15 < i12; i15++) {
                sArr[i15] = (short) ((i13 + i14) - i15);
            }
        }
        s sVar = this.f33334e;
        sVar.c();
        sVar.d(i12);
        for (int i16 = 0; i16 < i12; i16++) {
            sVar.a(a(i16));
        }
        m0 m0Var2 = this.f33335f;
        m0Var2.c();
        m0Var2.d(Math.max(0, i12 - 2) * 3);
        j();
        return m0Var2;
    }

    public final void e(int i10) {
        short[] sArr = this.f33331b;
        m0 m0Var = this.f33335f;
        m0Var.b(sArr[i(i10)]);
        m0Var.b(sArr[i10]);
        m0Var.b(sArr[h(i10)]);
        this.f33330a.g(i10);
        this.f33334e.i(i10);
        this.f33333d--;
    }

    public final int f() {
        int i10 = this.f33333d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (g(i11)) {
                return i11;
            }
        }
        int[] iArr = this.f33334e.f33718a;
        for (int i12 = 0; i12 < i10; i12++) {
            if (iArr[i12] != -1) {
                return i12;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g(int i10) {
        float f10;
        float f11;
        int i11;
        float f12;
        int[] iArr = this.f33334e.f33718a;
        if (iArr[i10] == -1) {
            return false;
        }
        int i12 = i(i10);
        int iH = h(i10);
        short[] sArr = this.f33331b;
        int i13 = sArr[i12] * 2;
        int i14 = sArr[i10] * 2;
        int i15 = sArr[iH] * 2;
        float[] fArr = this.f33332c;
        float f13 = fArr[i13];
        int i16 = 1;
        float f14 = fArr[i13 + 1];
        float f15 = fArr[i14];
        float f16 = fArr[i14 + 1];
        float f17 = fArr[i15];
        float f18 = fArr[i15 + 1];
        int iH2 = h(iH);
        while (iH2 != i12) {
            if (iArr[iH2] != i16) {
                int i17 = sArr[iH2] * 2;
                float f19 = fArr[i17];
                float f20 = fArr[i17 + i16];
                float f21 = f13;
                i11 = i16;
                float f22 = f17;
                float f23 = f18;
                int iB = b(f22, f23, f21, f14, f19, f20);
                f17 = f22;
                f13 = f21;
                f18 = f23;
                f12 = f14;
                if (iB >= 0) {
                    float f24 = f15;
                    float f25 = f16;
                    int iB2 = b(f13, f12, f24, f25, f19, f20);
                    f10 = f24;
                    f11 = f25;
                    if (iB2 >= 0 && b(f10, f11, f17, f18, f19, f20) >= 0) {
                        return false;
                    }
                } else {
                    f10 = f15;
                    f11 = f16;
                }
            } else {
                f10 = f15;
                f11 = f16;
                i11 = i16;
                f12 = f14;
            }
            iH2 = h(iH2);
            f14 = f12;
            f15 = f10;
            f16 = f11;
            i16 = i11;
        }
        return i16;
    }

    public final int h(int i10) {
        return (i10 + 1) % this.f33333d;
    }

    public final int i(int i10) {
        if (i10 == 0) {
            i10 = this.f33333d;
        }
        return i10 - 1;
    }

    public final void j() {
        int i10;
        int[] iArr = this.f33334e.f33718a;
        while (true) {
            i10 = this.f33333d;
            int i11 = 0;
            if (i10 <= 3) {
                break;
            }
            int iF = f();
            e(iF);
            int i12 = i(iF);
            if (iF != this.f33333d) {
                i11 = iF;
            }
            iArr[i12] = a(i12);
            iArr[i11] = a(i11);
        }
        if (i10 == 3) {
            m0 m0Var = this.f33335f;
            short[] sArr = this.f33331b;
            m0Var.b(sArr[0]);
            m0Var.b(sArr[1]);
            m0Var.b(sArr[2]);
        }
    }
}
