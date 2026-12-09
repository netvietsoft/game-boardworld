package com.esotericsoftware.spine;

import com.badlogic.gdx.graphics.Color;

/* JADX INFO: loaded from: classes3.dex */
public class BoneData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BoneData f34418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f34419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f34421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f34422g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f34425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34426k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f34428m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f34430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34431p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f34423h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f34424i = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Inherit f34427l = Inherit.normal;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Color f34429n = new Color(0.61f, 0.61f, 0.61f, 1.0f);

    public enum Inherit {
        normal,
        onlyTranslation,
        noRotationOrReflection,
        noScale,
        noScaleOrReflection;

        public static final Inherit[] values = values();
    }

    public BoneData(int i10, String str, BoneData boneData) {
        if (i10 < 0) {
            throw new IllegalArgumentException("index must be >= 0.");
        }
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        this.f34416a = i10;
        this.f34417b = str;
        this.f34418c = boneData;
    }

    public String toString() {
        return this.f34417b;
    }
}
