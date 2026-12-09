package com.esotericsoftware.spine;

/* JADX INFO: loaded from: classes3.dex */
public class PathConstraintData extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<BoneData> f34432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f34433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PositionMode f34434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SpacingMode f34435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RotateMode f34436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f34437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f34438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f34440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f34441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f34442n;

    public enum PositionMode {
        fixed,
        percent;

        public static final PositionMode[] values = values();
    }

    public enum RotateMode {
        tangent,
        chain,
        chainScale;

        public static final RotateMode[] values = values();
    }

    public enum SpacingMode {
        length,
        fixed,
        percent,
        proportional;

        public static final SpacingMode[] values = values();
    }

    public PathConstraintData(String str) {
        super(str);
        this.f34432d = new com.badlogic.gdx.utils.b<>();
    }
}
