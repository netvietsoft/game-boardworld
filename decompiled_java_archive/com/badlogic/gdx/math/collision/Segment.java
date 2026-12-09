package com.badlogic.gdx.math.collision;

import com.badlogic.gdx.math.Vector3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Segment implements Serializable {
    private static final long serialVersionUID = 2739667069736519602L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vector3 f33345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Vector3 f33346b;

    public Segment(Vector3 vector3, Vector3 vector4) {
        Vector3 vector5 = new Vector3();
        this.f33345a = vector5;
        Vector3 vector6 = new Vector3();
        this.f33346b = vector6;
        vector5.set(vector3);
        vector6.set(vector4);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Segment segment = (Segment) obj;
            if (this.f33345a.equals(segment.f33345a) && this.f33346b.equals(segment.f33346b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f33345a.hashCode() + 71) * 71) + this.f33346b.hashCode();
    }

    public float len() {
        return this.f33345a.dst(this.f33346b);
    }

    public float len2() {
        return this.f33345a.dst2(this.f33346b);
    }

    public Segment(float f10, float f11, float f12, float f13, float f14, float f15) {
        Vector3 vector3 = new Vector3();
        this.f33345a = vector3;
        Vector3 vector4 = new Vector3();
        this.f33346b = vector4;
        vector3.set(f10, f11, f12);
        vector4.set(f13, f14, f15);
    }
}
