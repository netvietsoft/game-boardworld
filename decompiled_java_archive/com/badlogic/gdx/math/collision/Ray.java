package com.badlogic.gdx.math.collision;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.ironsource.U3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Ray implements Serializable {
    private static final long serialVersionUID = -620692054835390878L;
    static Vector3 tmp = new Vector3();
    public final Vector3 direction;
    public final Vector3 origin;

    public Ray() {
        this.origin = new Vector3();
        this.direction = new Vector3();
    }

    public Ray cpy() {
        return new Ray(this.origin, this.direction);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Ray ray = (Ray) obj;
            if (this.direction.equals(ray.direction) && this.origin.equals(ray.origin)) {
                return true;
            }
        }
        return false;
    }

    public Vector3 getEndPoint(Vector3 vector3, float f10) {
        return vector3.set(this.direction).m175scl(f10).add(this.origin);
    }

    public int hashCode() {
        return ((this.direction.hashCode() + 73) * 73) + this.origin.hashCode();
    }

    public Ray mul(Matrix4 matrix4) {
        tmp.set(this.origin).add(this.direction);
        tmp.mul(matrix4);
        this.origin.mul(matrix4);
        this.direction.set(tmp.sub(this.origin)).m174nor();
        return this;
    }

    public Ray set(Vector3 vector3, Vector3 vector4) {
        this.origin.set(vector3);
        this.direction.set(vector4).m174nor();
        return this;
    }

    public String toString() {
        return "ray [" + this.origin + ":" + this.direction + U3.j.f49343e;
    }

    public Ray set(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.origin.set(f10, f11, f12);
        this.direction.set(f13, f14, f15).m174nor();
        return this;
    }

    public Ray(Vector3 vector3, Vector3 vector4) {
        Vector3 vector5 = new Vector3();
        this.origin = vector5;
        Vector3 vector6 = new Vector3();
        this.direction = vector6;
        vector5.set(vector3);
        vector6.set(vector4).m174nor();
    }

    public Ray set(Ray ray) {
        this.origin.set(ray.origin);
        this.direction.set(ray.direction).m174nor();
        return this;
    }
}
