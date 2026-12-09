package com.badlogic.gdx.physics.box2d.joints;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Joint;
import com.badlogic.gdx.physics.box2d.World;

/* JADX INFO: loaded from: classes3.dex */
public class MotorJoint extends Joint {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f33516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f33517k;

    public MotorJoint(World world, long j10) {
        super(world, j10);
        this.f33516j = new float[2];
        this.f33517k = new Vector2();
    }
}
