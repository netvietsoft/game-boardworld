package com.badlogic.gdx.math.collision;

import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.w;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Sphere implements Serializable {
    private static final float PI_4_3 = 4.1887903f;
    private static final long serialVersionUID = -6487336868908521596L;
    public final Vector3 center;
    public float radius;

    public Sphere(Vector3 vector3, float f10) {
        this.center = new Vector3(vector3);
        this.radius = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Sphere sphere = (Sphere) obj;
            if (this.radius == sphere.radius && this.center.equals(sphere.center)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.center.hashCode() + 71) * 71) + w.c(this.radius);
    }

    public boolean overlaps(Sphere sphere) {
        float fDst2 = this.center.dst2(sphere.center);
        float f10 = this.radius;
        float f11 = sphere.radius;
        return fDst2 < (f10 + f11) * (f10 + f11);
    }

    public float surfaceArea() {
        float f10 = this.radius;
        return 12.566371f * f10 * f10;
    }

    public float volume() {
        float f10 = this.radius;
        return PI_4_3 * f10 * f10 * f10;
    }
}
