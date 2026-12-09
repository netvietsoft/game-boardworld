package com.badlogic.gdx.physics.box2d.joints;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Joint;
import com.badlogic.gdx.physics.box2d.World;

/* JADX INFO: loaded from: classes3.dex */
public class MouseJoint extends Joint {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f33518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f33519k;

    public MouseJoint(World world, long j10) {
        super(world, j10);
        this.f33518j = new float[2];
        this.f33519k = new Vector2();
    }

    private native void jniSetTarget(long j10, float f10, float f11);

    public void b(Vector2 vector2) {
        jniSetTarget(this.f33462a, vector2.f33321x, vector2.f33322y);
    }
}
