package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.o;
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Vector3 f33373a = new Vector3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Vector3 f33374b = new Vector3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Vector3 f33375c = new Vector3();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f33376d = new o();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f33377e = new o();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Vector2 f33378f = new Vector2();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Vector2 f33379g = new Vector2();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Vector2 f33380h = new Vector2();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Vector2 f33381i = new Vector2();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Vector2 f33382j = new Vector2();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Vector2 f33383k = new Vector2();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Vector2 f33384l = new Vector2();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Vector2 f33385m = new Vector2();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Vector2 f33386n = new Vector2();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Plane f33387o = new Plane(new Vector3(), 0.0f);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Vector3 f33388p = new Vector3();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Vector3 f33389q = new Vector3();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Vector3 f33390r = new Vector3();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Vector3 f33391s = new Vector3();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Vector3 f33392t = new Vector3();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Vector3 f33393u = new Vector3();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static Vector3 f33394v = new Vector3();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Vector3 f33395w = new Vector3();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Vector3 f33396x = new Vector3();

    public static class a {
    }

    public static boolean a(Vector3[] vector3Arr, Vector3[] vector3Arr2, Vector3[] vector3Arr3) {
        for (Vector3 vector3 : vector3Arr) {
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (Vector3 vector4 : vector3Arr2) {
                float fDot = vector4.dot(vector3);
                fMin2 = Math.min(fMin2, fDot);
                fMax2 = Math.max(fMax2, fDot);
            }
            for (Vector3 vector5 : vector3Arr3) {
                float fDot2 = vector5.dot(vector3);
                fMin = Math.min(fMin, fDot2);
                fMax = Math.max(fMax, fDot2);
            }
            if (fMax2 < fMin || fMax < fMin2) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(g gVar, g gVar2) {
        return c(gVar, gVar2, null);
    }

    public static boolean c(g gVar, g gVar2, a aVar) {
        return e(gVar.b(), gVar2.b(), aVar);
    }

    public static boolean d(float[] fArr, int i10, int i11, float[] fArr2, int i12, int i13, a aVar) {
        boolean zF = f(fArr2, i12, i13, fArr, i10, i11, aVar, true);
        if (zF) {
            zF = f(fArr, i10, i11, fArr2, i12, i13, aVar, false);
        }
        return zF;
    }

    public static boolean e(float[] fArr, float[] fArr2, a aVar) {
        return d(fArr, 0, fArr.length, fArr2, 0, fArr2.length, aVar);
    }

    public static boolean f(float[] fArr, int i10, int i11, float[] fArr2, int i12, int i13, a aVar, boolean z10) {
        int i14 = i10 + i11;
        int i15 = i12 + i13;
        int i16 = i10;
        while (i16 < i14) {
            float f10 = fArr[i16];
            float f11 = fArr[i16 + 1];
            int i17 = i16 + 2;
            float f12 = fArr[i17 % i11];
            float f13 = f11 - fArr[(i16 + 3) % i11];
            float f14 = -(f10 - f12);
            float fLen = Vector2.len(f13, f14);
            float f15 = f13 / fLen;
            float f16 = f14 / fLen;
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i18 = i10; i18 < i14; i18 += 2) {
                float f17 = (fArr[i18] * f15) + (fArr[i18 + 1] * f16);
                fMin2 = Math.min(fMin2, f17);
                fMax2 = Math.max(fMax2, f17);
            }
            for (int i19 = i12; i19 < i15; i19 += 2) {
                float f18 = (fArr2[i19] * f15) + (fArr2[i19 + 1] * f16);
                fMin = Math.min(fMin, f18);
                fMax = Math.max(fMax, f18);
            }
            if (fMax2 < fMin || fMax < fMin2) {
                return false;
            }
            i16 = i17;
        }
        return true;
    }
}
