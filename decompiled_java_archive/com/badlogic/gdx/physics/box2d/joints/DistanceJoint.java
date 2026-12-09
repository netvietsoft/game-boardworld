package com.badlogic.gdx.physics.box2d.joints;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Joint;
import com.badlogic.gdx.physics.box2d.World;

/* JADX INFO: loaded from: classes3.dex */
public class DistanceJoint extends Joint {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f33508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f33509k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Vector2 f33510l;

    public DistanceJoint(World world, long j10) {
        super(world, j10);
        this.f33508j = new float[2];
        this.f33509k = new Vector2();
        this.f33510l = new Vector2();
    }
}
