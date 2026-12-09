package com.badlogic.gdx.math;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Plane implements Serializable {
    private static final long serialVersionUID = -1240652082930747866L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33314d;
    public final Vector3 normal;

    public enum PlaneSide {
        OnPlane,
        Back,
        Front
    }

    public Plane() {
        this.normal = new Vector3();
        this.f33314d = 0.0f;
    }

    public float distance(Vector3 vector3) {
        return this.normal.dot(vector3) + this.f33314d;
    }

    public float getD() {
        return this.f33314d;
    }

    public Vector3 getNormal() {
        return this.normal;
    }

    public boolean isFrontFacing(Vector3 vector3) {
        return this.normal.dot(vector3) <= 0.0f;
    }

    public void set(Vector3 vector3, Vector3 vector4, Vector3 vector5) {
        this.normal.set(vector3).sub(vector4).crs(vector4.f33323x - vector5.f33323x, vector4.f33324y - vector5.f33324y, vector4.f33325z - vector5.f33325z).m174nor();
        this.f33314d = -vector3.dot(this.normal);
    }

    public PlaneSide testPoint(Vector3 vector3) {
        float fDot = this.normal.dot(vector3) + this.f33314d;
        if (fDot == 0.0f) {
            return PlaneSide.OnPlane;
        }
        return fDot < 0.0f ? PlaneSide.Back : PlaneSide.Front;
    }

    public String toString() {
        return this.normal.toString() + ", " + this.f33314d;
    }

    public void set(float f10, float f11, float f12, float f13) {
        this.normal.set(f10, f11, f12);
        this.f33314d = f13;
    }

    public Plane(Vector3 vector3, float f10) {
        Vector3 vector4 = new Vector3();
        this.normal = vector4;
        this.f33314d = 0.0f;
        vector4.set(vector3).m174nor();
        this.f33314d = f10;
    }

    public void set(Vector3 vector3, Vector3 vector4) {
        this.normal.set(vector4);
        this.f33314d = -vector3.dot(vector4);
    }

    public PlaneSide testPoint(float f10, float f11, float f12) {
        float fDot = this.normal.dot(f10, f11, f12) + this.f33314d;
        if (fDot == 0.0f) {
            return PlaneSide.OnPlane;
        }
        if (fDot < 0.0f) {
            return PlaneSide.Back;
        }
        return PlaneSide.Front;
    }

    public void set(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.normal.set(f13, f14, f15);
        this.f33314d = -((f10 * f13) + (f11 * f14) + (f12 * f15));
    }

    public Plane(Vector3 vector3, Vector3 vector4) {
        Vector3 vector5 = new Vector3();
        this.normal = vector5;
        this.f33314d = 0.0f;
        vector5.set(vector3).m174nor();
        this.f33314d = -vector5.dot(vector4);
    }

    public void set(Plane plane) {
        this.normal.set(plane.normal);
        this.f33314d = plane.f33314d;
    }

    public Plane(Vector3 vector3, Vector3 vector4, Vector3 vector5) {
        this.normal = new Vector3();
        this.f33314d = 0.0f;
        set(vector3, vector4, vector5);
    }
}
