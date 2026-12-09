package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.w;
import com.ironsource.U3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Ellipse implements Serializable {
    private static final long serialVersionUID = 7381533206532032099L;
    public float height;
    public float width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f33307x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f33308y;

    public Ellipse() {
    }

    public float area() {
        return ((this.width * this.height) * 3.1415927f) / 4.0f;
    }

    public float circumference() {
        float f10 = this.width / 2.0f;
        float f11 = this.height / 2.0f;
        float f12 = f10 * 3.0f;
        return (f12 > f11 || f11 * 3.0f > f10) ? (float) ((((double) ((f10 + f11) * 3.0f)) - Math.sqrt((f12 + f11) * (f10 + (f11 * 3.0f)))) * 3.1415927410125732d) : (float) (Math.sqrt(((f10 * f10) + (f11 * f11)) / 2.0f) * 6.2831854820251465d);
    }

    public boolean contains(float f10, float f11) {
        float f12 = f10 - this.f33307x;
        float f13 = f11 - this.f33308y;
        float f14 = this.width;
        float f15 = (f12 * f12) / (((f14 * 0.5f) * f14) * 0.5f);
        float f16 = this.height;
        return f15 + ((f13 * f13) / (((f16 * 0.5f) * f16) * 0.5f)) <= 1.0f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Ellipse ellipse = (Ellipse) obj;
            if (this.f33307x == ellipse.f33307x && this.f33308y == ellipse.f33308y && this.width == ellipse.width && this.height == ellipse.height) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((w.c(this.height) + 53) * 53) + w.c(this.width)) * 53) + w.c(this.f33307x)) * 53) + w.c(this.f33308y);
    }

    public void set(float f10, float f11, float f12, float f13) {
        this.f33307x = f10;
        this.f33308y = f11;
        this.width = f12;
        this.height = f13;
    }

    public Ellipse setPosition(Vector2 vector2) {
        this.f33307x = vector2.f33321x;
        this.f33308y = vector2.f33322y;
        return this;
    }

    public Ellipse setSize(float f10, float f11) {
        this.width = f10;
        this.height = f11;
        return this;
    }

    public String toString() {
        return U3.j.f49341d + this.f33307x + "," + this.f33308y + "," + this.width + "," + this.height + U3.j.f49343e;
    }

    public Ellipse(Ellipse ellipse) {
        this.f33307x = ellipse.f33307x;
        this.f33308y = ellipse.f33308y;
        this.width = ellipse.width;
        this.height = ellipse.height;
    }

    public Ellipse setPosition(float f10, float f11) {
        this.f33307x = f10;
        this.f33308y = f11;
        return this;
    }

    public boolean contains(Vector2 vector2) {
        return contains(vector2.f33321x, vector2.f33322y);
    }

    public void set(Ellipse ellipse) {
        this.f33307x = ellipse.f33307x;
        this.f33308y = ellipse.f33308y;
        this.width = ellipse.width;
        this.height = ellipse.height;
    }

    public Ellipse(float f10, float f11, float f12, float f13) {
        this.f33307x = f10;
        this.f33308y = f11;
        this.width = f12;
        this.height = f13;
    }

    public void set(Circle circle) {
        this.f33307x = circle.f33305x;
        this.f33308y = circle.f33306y;
        float f10 = circle.radius;
        this.width = f10 * 2.0f;
        this.height = f10 * 2.0f;
    }

    public Ellipse(Vector2 vector2, float f10, float f11) {
        this.f33307x = vector2.f33321x;
        this.f33308y = vector2.f33322y;
        this.width = f10;
        this.height = f11;
    }

    public void set(Vector2 vector2, Vector2 vector3) {
        this.f33307x = vector2.f33321x;
        this.f33308y = vector2.f33322y;
        this.width = vector3.f33321x;
        this.height = vector3.f33322y;
    }

    public Ellipse(Vector2 vector2, Vector2 vector3) {
        this.f33307x = vector2.f33321x;
        this.f33308y = vector2.f33322y;
        this.width = vector3.f33321x;
        this.height = vector3.f33322y;
    }

    public Ellipse(Circle circle) {
        this.f33307x = circle.f33305x;
        this.f33308y = circle.f33306y;
        float f10 = circle.radius;
        this.width = f10 * 2.0f;
        this.height = f10 * 2.0f;
    }
}
