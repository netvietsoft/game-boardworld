package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.w;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Circle implements Serializable {
    public float radius;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f33305x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f33306y;

    public Circle() {
    }

    public float area() {
        float f10 = this.radius;
        return f10 * f10 * 3.1415927f;
    }

    public float circumference() {
        return this.radius * 6.2831855f;
    }

    public boolean contains(float f10, float f11) {
        float f12 = this.f33305x - f10;
        float f13 = this.f33306y - f11;
        float f14 = (f12 * f12) + (f13 * f13);
        float f15 = this.radius;
        return f14 <= f15 * f15;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Circle circle = (Circle) obj;
            if (this.f33305x == circle.f33305x && this.f33306y == circle.f33306y && this.radius == circle.radius) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((w.c(this.radius) + 41) * 41) + w.c(this.f33305x)) * 41) + w.c(this.f33306y);
    }

    public boolean overlaps(Circle circle) {
        float f10 = this.f33305x - circle.f33305x;
        float f11 = this.f33306y - circle.f33306y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.radius + circle.radius;
        return f12 < f13 * f13;
    }

    public void set(float f10, float f11, float f12) {
        this.f33305x = f10;
        this.f33306y = f11;
        this.radius = f12;
    }

    public void setPosition(Vector2 vector2) {
        this.f33305x = vector2.f33321x;
        this.f33306y = vector2.f33322y;
    }

    public void setRadius(float f10) {
        this.radius = f10;
    }

    public void setX(float f10) {
        this.f33305x = f10;
    }

    public void setY(float f10) {
        this.f33306y = f10;
    }

    public String toString() {
        return this.f33305x + "," + this.f33306y + "," + this.radius;
    }

    public Circle(float f10, float f11, float f12) {
        this.f33305x = f10;
        this.f33306y = f11;
        this.radius = f12;
    }

    public void setPosition(float f10, float f11) {
        this.f33305x = f10;
        this.f33306y = f11;
    }

    public boolean contains(Vector2 vector2) {
        float f10 = this.f33305x - vector2.f33321x;
        float f11 = this.f33306y - vector2.f33322y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.radius;
        return f12 <= f13 * f13;
    }

    public void set(Vector2 vector2, float f10) {
        this.f33305x = vector2.f33321x;
        this.f33306y = vector2.f33322y;
        this.radius = f10;
    }

    public Circle(Vector2 vector2, float f10) {
        this.f33305x = vector2.f33321x;
        this.f33306y = vector2.f33322y;
        this.radius = f10;
    }

    public boolean contains(Circle circle) {
        float f10 = this.radius;
        float f11 = circle.radius;
        float f12 = f10 - f11;
        if (f12 < 0.0f) {
            return false;
        }
        float f13 = this.f33305x - circle.f33305x;
        float f14 = this.f33306y - circle.f33306y;
        float f15 = (f13 * f13) + (f14 * f14);
        float f16 = f10 + f11;
        return f12 * f12 >= f15 && f15 < f16 * f16;
    }

    public void set(Circle circle) {
        this.f33305x = circle.f33305x;
        this.f33306y = circle.f33306y;
        this.radius = circle.radius;
    }

    public Circle(Circle circle) {
        this.f33305x = circle.f33305x;
        this.f33306y = circle.f33306y;
        this.radius = circle.radius;
    }

    public void set(Vector2 vector2, Vector2 vector3) {
        float f10 = vector2.f33321x;
        this.f33305x = f10;
        float f11 = vector2.f33322y;
        this.f33306y = f11;
        this.radius = Vector2.len(f10 - vector3.f33321x, f11 - vector3.f33322y);
    }

    public Circle(Vector2 vector2, Vector2 vector3) {
        float f10 = vector2.f33321x;
        this.f33305x = f10;
        float f11 = vector2.f33322y;
        this.f33306y = f11;
        this.radius = Vector2.len(f10 - vector3.f33321x, f11 - vector3.f33322y);
    }
}
