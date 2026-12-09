package com.badlogic.gdx.graphics;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.Ray;
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vector3 f32904a = new Vector3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Vector3 f32905b = new Vector3(0.0f, 0.0f, -1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Vector3 f32906c = new Vector3(0.0f, 1.0f, 0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix4 f32907d = new Matrix4();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix4 f32908e = new Matrix4();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix4 f32909f = new Matrix4();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix4 f32910g = new Matrix4();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32911h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f32912i = 100.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32913j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32914k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.badlogic.gdx.math.b f32915l = new com.badlogic.gdx.math.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Vector3 f32916m = new Vector3();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ray f32917n = new Ray(new Vector3(), new Vector3());

    public Vector3 a(Vector3 vector3, float f10, float f11, float f12, float f13) {
        vector3.prj(this.f32909f);
        vector3.f33323x = ((f12 * (vector3.f33323x + 1.0f)) / 2.0f) + f10;
        vector3.f33324y = ((f13 * (vector3.f33324y + 1.0f)) / 2.0f) + f11;
        vector3.f33325z = (vector3.f33325z + 1.0f) / 2.0f;
        return vector3;
    }

    public Vector3 b(Vector3 vector3, float f10, float f11, float f12, float f13) {
        float f14 = vector3.f33323x - f10;
        float height = (d3.g.f64388b.getHeight() - vector3.f33324y) - f11;
        vector3.f33323x = ((f14 * 2.0f) / f12) - 1.0f;
        vector3.f33324y = ((height * 2.0f) / f13) - 1.0f;
        vector3.f33325z = (vector3.f33325z * 2.0f) - 1.0f;
        vector3.prj(this.f32910g);
        return vector3;
    }

    public abstract void c();
}
