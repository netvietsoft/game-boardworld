package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public static int a(float f10) {
        return Float.floatToIntBits(f10);
    }

    public static int b(float f10) {
        int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        return iFloatToRawIntBits | (((int) ((iFloatToRawIntBits >>> 24) * 1.003937f)) << 24);
    }

    public static int c(float f10) {
        return Float.floatToRawIntBits(f10);
    }

    public static float d(int i10) {
        return Float.intBitsToFloat(i10 & (-16777217));
    }
}
