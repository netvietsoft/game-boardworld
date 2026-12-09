package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.Vector2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Vector2 f33658a = new Vector2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j0 f33659b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j0 f33660c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j0 f33661d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j0 f33662e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j0 f33663f = new e();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j0 f33664g = new f();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j0 f33665h = new g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j0 f33666i = new h();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final j0 f33667j = new i();

    public class a extends j0 {
        @Override // com.badlogic.gdx.utils.j0
        public Vector2 a(float f10, float f11, float f12, float f13) {
            float f14 = f13 / f12 > f11 / f10 ? f12 / f10 : f13 / f11;
            Vector2 vector2 = j0.f33658a;
            vector2.f33321x = f10 * f14;
            vector2.f33322y = f11 * f14;
            return vector2;
        }
    }

    public class b extends j0 {
        @Override // com.badlogic.gdx.utils.j0
        public Vector2 a(float f10, float f11, float f12, float f13) {
            float f14 = f13 / f12 > f11 / f10 ? f12 / f10 : f13 / f11;
            if (f14 > 1.0f) {
                f14 = 1.0f;
            }
            Vector2 vector2 = j0.f33658a;
            vector2.f33321x = f10 * f14;
            vector2.f33322y = f11 * f14;
            return vector2;
        }
    }

    public class c extends j0 {
        @Override // com.badlogic.gdx.utils.j0
        public Vector2 a(float f10, float f11, float f12, float f13) {
            float f14 = f13 / f12 < f11 / f10 ? f12 / f10 : f13 / f11;
            Vector2 vector2 = j0.f33658a;
            vector2.f33321x = f10 * f14;
            vector2.f33322y = f11 * f14;
            return vector2;
        }
    }

    public class d extends j0 {
        @Override // com.badlogic.gdx.utils.j0
        public Vector2 a(float f10, float f11, float f12, float f13) {
            float f14 = f12 / f10;
            Vector2 vector2 = j0.f33658a;
            vector2.f33321x = f10 * f14;
            vector2.f33322y = f11 * f14;
            return vector2;
        }
    }

    public class e extends j0 {
        @Override // com.badlogic.gdx.utils.j0
        public Vector2 a(float f10, float f11, float f12, float f13) {
            float f14 = f13 / f11;
            Vector2 vector2 = j0.f33658a;
            vector2.f33321x = f10 * f14;
            vector2.f33322y = f11 * f14;
            return vector2;
        }
    }

    public class f extends j0 {
        @Override // com.badlogic.gdx.utils.j0
        public Vector2 a(float f10, float f11, float f12, float f13) {
            Vector2 vector2 = j0.f33658a;
            vector2.f33321x = f12;
            vector2.f33322y = f13;
            return vector2;
        }
    }

    public class g extends j0 {
        @Override // com.badlogic.gdx.utils.j0
        public Vector2 a(float f10, float f11, float f12, float f13) {
            Vector2 vector2 = j0.f33658a;
            vector2.f33321x = f12;
            vector2.f33322y = f11;
            return vector2;
        }
    }

    public class h extends j0 {
        @Override // com.badlogic.gdx.utils.j0
        public Vector2 a(float f10, float f11, float f12, float f13) {
            Vector2 vector2 = j0.f33658a;
            vector2.f33321x = f10;
            vector2.f33322y = f13;
            return vector2;
        }
    }

    public class i extends j0 {
        @Override // com.badlogic.gdx.utils.j0
        public Vector2 a(float f10, float f11, float f12, float f13) {
            Vector2 vector2 = j0.f33658a;
            vector2.f33321x = f10;
            vector2.f33322y = f11;
            return vector2;
        }
    }

    public abstract Vector2 a(float f10, float f11, float f12, float f13);
}
