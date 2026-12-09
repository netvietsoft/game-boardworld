package com.badlogic.gdx.utils;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static o0 f33695c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r0 f33696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f33697b;

    public static o0 a() {
        if (f33695c == null) {
            f33695c = new o0();
        }
        return f33695c;
    }

    public void b(Object[] objArr, int i10, int i11) {
        if (this.f33697b == null) {
            this.f33697b = new j();
        }
        this.f33697b.c(objArr, i10, i11);
    }

    public <T> void c(T[] tArr, Comparator<? super T> comparator, int i10, int i11) {
        if (this.f33696a == null) {
            this.f33696a = new r0();
        }
        this.f33696a.c(tArr, comparator, i10, i11);
    }
}
