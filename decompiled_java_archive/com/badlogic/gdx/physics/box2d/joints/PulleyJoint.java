package com.badlogic.gdx.physics.box2d.joints;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Joint;
import com.badlogic.gdx.physics.box2d.World;

/* JADX INFO: loaded from: classes3.dex */
public class PulleyJoint extends Joint {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f33524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f33525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Vector2 f33526l;

    public PulleyJoint(World world, long j10) {
        super(world, j10);
        this.f33524j = new float[2];
        this.f33525k = new Vector2();
        this.f33526l = new Vector2();
    }
}
