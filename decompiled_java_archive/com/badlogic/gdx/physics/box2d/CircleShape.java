package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;

/* JADX INFO: loaded from: classes3.dex */
public class CircleShape extends Shape {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f33444b = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Vector2 f33445c = new Vector2();

    public CircleShape() {
        this.f33487a = newCircleShape();
    }

    private native void jniSetPosition(long j10, float f10, float f11);

    private native long newCircleShape();

    public void o(Vector2 vector2) {
        jniSetPosition(this.f33487a, vector2.f33321x, vector2.f33322y);
    }
}
