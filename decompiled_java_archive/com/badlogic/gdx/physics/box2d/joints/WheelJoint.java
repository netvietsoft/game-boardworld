package com.badlogic.gdx.physics.box2d.joints;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Joint;
import com.badlogic.gdx.physics.box2d.World;

/* JADX INFO: loaded from: classes3.dex */
public class WheelJoint extends Joint {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f33536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f33537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Vector2 f33538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Vector2 f33539m;

    public WheelJoint(World world, long j10) {
        super(world, j10);
        this.f33536j = new float[2];
        this.f33537k = new Vector2();
        this.f33538l = new Vector2();
        this.f33539m = new Vector2();
    }
}
