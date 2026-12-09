package com.esotericsoftware.spine;

import com.badlogic.gdx.graphics.Color;

/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BoneData f34659c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Color f34661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f34662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BlendMode f34663g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Color f34660d = new Color(1.0f, 1.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34664h = true;

    public q(int i10, String str, BoneData boneData) {
        if (i10 < 0) {
            throw new IllegalArgumentException("index must be >= 0.");
        }
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (boneData == null) {
            throw new IllegalArgumentException("boneData cannot be null.");
        }
        this.f34657a = i10;
        this.f34658b = str;
        this.f34659c = boneData;
    }

    public BlendMode a() {
        return this.f34663g;
    }

    public String toString() {
        return this.f34658b;
    }
}
