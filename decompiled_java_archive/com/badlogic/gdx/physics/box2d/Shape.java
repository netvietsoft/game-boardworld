package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.utils.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Shape implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f33487a;

    public enum Type {
        Circle,
        Edge,
        Polygon,
        Chain
    }

    private native void jniDispose(long j10);

    private native void jniSetRadius(long j10, float f10);

    public void d(float f10) {
        jniSetRadius(this.f33487a, f10);
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        jniDispose(this.f33487a);
    }
}
