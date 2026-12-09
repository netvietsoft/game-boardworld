package com.badlogic.gdx.physics.box2d;

import m3.h;

/* JADX INFO: loaded from: classes3.dex */
public class Contact {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f33446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public World f33447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f33448c = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f33449d = new float[8];

    public Contact(World world, long j10) {
        this.f33446a = j10;
        this.f33447b = world;
    }

    private native long jniGetFixtureA(long j10);

    private native long jniGetFixtureB(long j10);

    public Fixture a() {
        return this.f33447b.f33492e.b(jniGetFixtureA(this.f33446a));
    }

    public Fixture b() {
        return this.f33447b.f33492e.b(jniGetFixtureB(this.f33446a));
    }
}
