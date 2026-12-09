package com.badlogic.gdx.graphics;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
/* JADX INFO: loaded from: classes.dex */
public class g extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f32927o = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Vector3 f32928p = new Vector3();

    public g() {
        this.f32911h = 0.0f;
    }

    @Override // com.badlogic.gdx.graphics.a
    public void c() {
        d(true);
    }

    public void d(boolean z10) {
        Matrix4 matrix4 = this.f32907d;
        float f10 = this.f32927o;
        float f11 = this.f32913j;
        float f12 = this.f32914k;
        matrix4.setToOrtho(((-f11) * f10) / 2.0f, (f11 / 2.0f) * f10, (-(f12 / 2.0f)) * f10, (f10 * f12) / 2.0f, this.f32911h, this.f32912i);
        this.f32908e.setToLookAt(this.f32905b, this.f32906c);
        Matrix4 matrix5 = this.f32908e;
        Vector3 vector3 = this.f32904a;
        matrix5.translate(-vector3.f33323x, -vector3.f33324y, -vector3.f33325z);
        this.f32909f.set(this.f32907d);
        Matrix4.mul(this.f32909f.val, this.f32908e.val);
        if (z10) {
            this.f32910g.set(this.f32909f);
            Matrix4.inv(this.f32910g.val);
            this.f32915l.a(this.f32910g);
        }
    }
}
