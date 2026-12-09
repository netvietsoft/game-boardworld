package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;
/* JADX INFO: loaded from: classes3.dex */
public class BodyDef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BodyType f33429a = BodyType.StaticBody;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Vector2 f33430b = new Vector2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f33431c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Vector2 f33432d = new Vector2();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33433e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33434f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f33435g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33436h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33437i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f33438j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f33439k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f33440l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f33441m = 1.0f;

    public enum BodyType {
        StaticBody(0),
        KinematicBody(1),
        DynamicBody(2);

        private int value;

        BodyType(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }
    }
}
