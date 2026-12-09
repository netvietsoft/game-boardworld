package com.badlogic.gdx.utils;

import com.applovin.shadow.okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 {
    public static void a(float f10, float f11, float f12, float f13) {
        b(f10, f11, f12, f13, false);
    }

    public static void b(float f10, float f11, float f12, float f13, boolean z10) {
        c(f10, f11, f12, f13, z10, false);
    }

    public static void c(float f10, float f11, float f12, float f13, boolean z10, boolean z11) {
        d3.g.f64393g.D(f10, f11, f12, f13);
        int i10 = z10 ? 16640 : Http2.INITIAL_MAX_FRAME_SIZE;
        if (z11 && d3.g.f64388b.c().f32779h) {
            i10 |= 32768;
        }
        d3.g.f64393g.n(i10);
    }
}
