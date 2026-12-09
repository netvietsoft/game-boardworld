package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;
import m3.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Joint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f33462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final World f33463b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f33466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f33467f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f33464c = new float[2];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Vector2 f33468g = new Vector2();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Vector2 f33469h = new Vector2();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Vector2 f33470i = new Vector2();

    public Joint(World world, long j10) {
        this.f33463b = world;
        this.f33462a = j10;
    }

    public void a(Object obj) {
        this.f33465d = obj;
    }
}
