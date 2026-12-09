package com.badlogic.gdx.physics.box2d.joints;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Joint;
import com.badlogic.gdx.physics.box2d.World;

/* JADX INFO: loaded from: classes3.dex */
public class WeldJoint extends Joint {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f33533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f33534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Vector2 f33535l;

    public WeldJoint(World world, long j10) {
        super(world, j10);
        this.f33533j = new float[2];
        this.f33534k = new Vector2();
        this.f33535l = new Vector2();
    }
}
