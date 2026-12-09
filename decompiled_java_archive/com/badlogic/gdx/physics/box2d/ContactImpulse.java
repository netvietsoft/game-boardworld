package com.badlogic.gdx.physics.box2d;

/* JADX INFO: loaded from: classes3.dex */
public class ContactImpulse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final World f33450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f33451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f33452c = new float[2];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f33453d = new float[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f33454e = new float[2];

    public ContactImpulse(World world, long j10) {
        this.f33450a = world;
        this.f33451b = j10;
    }

    private native void jniGetNormalImpulses(long j10, float[] fArr);

    public float[] a() {
        jniGetNormalImpulses(this.f33451b, this.f33453d);
        return this.f33453d;
    }
}
