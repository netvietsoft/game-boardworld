package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;

/* JADX INFO: loaded from: classes3.dex */
public class PolygonShape extends Shape {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static float[] f33486b = new float[2];

    public PolygonShape() {
        this.f33487a = newPolygonShape();
    }

    private native void jniSet(long j10, float[] fArr, int i10, int i11);

    private native void jniSetAsBox(long j10, float f10, float f11, float f12, float f13, float f14);

    private native long newPolygonShape();

    public void F(float f10, float f11, Vector2 vector2, float f12) {
        jniSetAsBox(this.f33487a, f10, f11, vector2.f33321x, vector2.f33322y, f12);
    }

    public void o(float[] fArr) {
        jniSet(this.f33487a, fArr, 0, fArr.length);
    }
}
