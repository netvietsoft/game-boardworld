package com.badlogic.gdx.math;
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Vector2 f33342a = new Vector2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Vector2 f33343b = new Vector2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Vector2 f33344c = new Vector2();

    public static boolean a(float[] fArr, int i10, int i11) {
        if (i11 <= 2) {
            return false;
        }
        int i12 = i11 + i10;
        int i13 = i12 - 2;
        float f10 = fArr[i13];
        float f11 = fArr[i12 - 1];
        float f12 = 0.0f;
        while (i10 <= i13) {
            float f13 = fArr[i10];
            float f14 = fArr[i10 + 1];
            f12 += (f10 * f14) - (f11 * f13);
            i10 += 2;
            f10 = f13;
            f11 = f14;
        }
        return f12 < 0.0f;
    }
}
