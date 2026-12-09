package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;

/* JADX INFO: loaded from: classes3.dex */
public class Manifold {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f33475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a[] f33476b = {new a(), new a()};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Vector2 f33477c = new Vector2();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Vector2 f33478d = new Vector2();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f33479e = new int[2];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f33480f = new float[4];

    public enum ManifoldType {
        Circle,
        FaceA,
        FaceB
    }

    public class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f33482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f33483c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Vector2 f33481a = new Vector2();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33484d = 0;

        public a() {
        }

        public String toString() {
            return "id: " + this.f33484d + ", " + this.f33481a + ", " + this.f33482b + ", " + this.f33483c;
        }
    }

    public Manifold(long j10) {
        this.f33475a = j10;
    }
}
