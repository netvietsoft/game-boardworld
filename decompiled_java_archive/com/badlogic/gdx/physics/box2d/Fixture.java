package com.badlogic.gdx.physics.box2d;

import m3.c;

/* JADX INFO: loaded from: classes3.dex */
public class Fixture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Body f33455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f33456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Shape f33457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f33459e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33460f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final short[] f33461g = new short[3];

    public Fixture(Body body, long j10) {
        this.f33455a = body;
        this.f33456b = j10;
    }

    private native void jniGetFilterData(long j10, short[] sArr);

    private native boolean jniIsSensor(long j10);

    public Body a() {
        return this.f33455a;
    }

    public c b() {
        if (this.f33460f) {
            jniGetFilterData(this.f33456b, this.f33461g);
            c cVar = this.f33459e;
            short[] sArr = this.f33461g;
            cVar.f68074b = sArr[0];
            cVar.f68073a = sArr[1];
            cVar.f68075c = sArr[2];
            this.f33460f = false;
        }
        return this.f33459e;
    }

    public boolean c() {
        return jniIsSensor(this.f33456b);
    }

    public void d(Body body, long j10) {
        this.f33455a = body;
        this.f33456b = j10;
        this.f33457c = null;
        this.f33458d = null;
        this.f33460f = true;
    }

    public void e(Object obj) {
        this.f33458d = obj;
    }
}
