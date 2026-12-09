package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static final boolean a(int i10) {
        return (i10 & 4) != 0;
    }

    public static final boolean b(int i10) {
        return (i10 & 8) == 0 && (i10 & 16) == 0;
    }

    public static final boolean c(int i10) {
        return (i10 & 2) == 0 && (i10 & 4) == 0;
    }

    public static final boolean d(int i10) {
        return (i10 & 8) != 0;
    }

    public static final boolean e(int i10) {
        return (i10 & 16) != 0;
    }

    public static final boolean f(int i10) {
        return (i10 & 2) != 0;
    }
}
