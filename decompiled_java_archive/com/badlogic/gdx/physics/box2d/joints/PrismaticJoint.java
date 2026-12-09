package com.badlogic.gdx.physics.box2d.joints;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Joint;
import com.badlogic.gdx.physics.box2d.World;

/* JADX INFO: loaded from: classes3.dex */
public class PrismaticJoint extends Joint {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f33520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f33521k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Vector2 f33522l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Vector2 f33523m;

    public PrismaticJoint(World world, long j10) {
        super(world, j10);
        this.f33520j = new float[2];
        this.f33521k = new Vector2();
        this.f33522l = new Vector2();
        this.f33523m = new Vector2();
    }
}
