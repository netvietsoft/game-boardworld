package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.w;
import com.ironsource.U3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle implements Serializable {
    private static final long serialVersionUID = 5733252015138115702L;
    public static final Rectangle tmp = new Rectangle();
    public static final Rectangle tmp2 = new Rectangle();
    public float height;
    public float width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f33319x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f33320y;

    public Rectangle() {
    }

    public float area() {
        return this.width * this.height;
    }

    public boolean contains(float f10, float f11) {
        float f12 = this.f33319x;
        if (f12 > f10 || f12 + this.width < f10) {
            return false;
        }
        float f13 = this.f33320y;
        return f13 <= f11 && f13 + this.height >= f11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Rectangle rectangle = (Rectangle) obj;
        return w.c(this.height) == w.c(rectangle.height) && w.c(this.width) == w.c(rectangle.width) && w.c(this.f33319x) == w.c(rectangle.f33319x) && w.c(this.f33320y) == w.c(rectangle.f33320y);
    }

    public Rectangle fitInside(Rectangle rectangle) {
        float aspectRatio = getAspectRatio();
        if (aspectRatio < rectangle.getAspectRatio()) {
            float f10 = rectangle.height;
            setSize(aspectRatio * f10, f10);
        } else {
            float f11 = rectangle.width;
            setSize(f11, f11 / aspectRatio);
        }
        setPosition((rectangle.f33319x + (rectangle.width / 2.0f)) - (this.width / 2.0f), (rectangle.f33320y + (rectangle.height / 2.0f)) - (this.height / 2.0f));
        return this;
    }

    public Rectangle fitOutside(Rectangle rectangle) {
        float aspectRatio = getAspectRatio();
        if (aspectRatio > rectangle.getAspectRatio()) {
            float f10 = rectangle.height;
            setSize(aspectRatio * f10, f10);
        } else {
            float f11 = rectangle.width;
            setSize(f11, f11 / aspectRatio);
        }
        setPosition((rectangle.f33319x + (rectangle.width / 2.0f)) - (this.width / 2.0f), (rectangle.f33320y + (rectangle.height / 2.0f)) - (this.height / 2.0f));
        return this;
    }

    public Rectangle fromString(String str) {
        int iIndexOf = str.indexOf(44, 1);
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(44, i10);
        int i11 = iIndexOf2 + 1;
        int iIndexOf3 = str.indexOf(44, i11);
        if (iIndexOf != -1 && iIndexOf2 != -1 && iIndexOf3 != -1 && str.charAt(0) == '[' && str.charAt(str.length() - 1) == ']') {
            try {
                return set(Float.parseFloat(str.substring(1, iIndexOf)), Float.parseFloat(str.substring(i10, iIndexOf2)), Float.parseFloat(str.substring(i11, iIndexOf3)), Float.parseFloat(str.substring(iIndexOf3 + 1, str.length() - 1)));
            } catch (NumberFormatException unused) {
            }
        }
        throw new GdxRuntimeException("Malformed Rectangle: " + str);
    }

    public float getAspectRatio() {
        float f10 = this.height;
        if (f10 == 0.0f) {
            return Float.NaN;
        }
        return this.width / f10;
    }

    public Vector2 getCenter(Vector2 vector2) {
        vector2.f33321x = this.f33319x + (this.width / 2.0f);
        vector2.f33322y = this.f33320y + (this.height / 2.0f);
        return vector2;
    }

    public float getHeight() {
        return this.height;
    }

    public Vector2 getPosition(Vector2 vector2) {
        return vector2.set(this.f33319x, this.f33320y);
    }

    public Vector2 getSize(Vector2 vector2) {
        return vector2.set(this.width, this.height);
    }

    public float getWidth() {
        return this.width;
    }

    public float getX() {
        return this.f33319x;
    }

    public float getY() {
        return this.f33320y;
    }

    public int hashCode() {
        return ((((((w.c(this.height) + 31) * 31) + w.c(this.width)) * 31) + w.c(this.f33319x)) * 31) + w.c(this.f33320y);
    }

    public Rectangle merge(Rectangle rectangle) {
        float fMin = Math.min(this.f33319x, rectangle.f33319x);
        float fMax = Math.max(this.f33319x + this.width, rectangle.f33319x + rectangle.width);
        this.f33319x = fMin;
        this.width = fMax - fMin;
        float fMin2 = Math.min(this.f33320y, rectangle.f33320y);
        float fMax2 = Math.max(this.f33320y + this.height, rectangle.f33320y + rectangle.height);
        this.f33320y = fMin2;
        this.height = fMax2 - fMin2;
        return this;
    }

    public boolean overlaps(Rectangle rectangle) {
        float f10 = this.f33319x;
        float f11 = rectangle.f33319x;
        if (f10 >= rectangle.width + f11 || f10 + this.width <= f11) {
            return false;
        }
        float f12 = this.f33320y;
        float f13 = rectangle.f33320y;
        return f12 < rectangle.height + f13 && f12 + this.height > f13;
    }

    public float perimeter() {
        return (this.width + this.height) * 2.0f;
    }

    public Rectangle set(float f10, float f11, float f12, float f13) {
        this.f33319x = f10;
        this.f33320y = f11;
        this.width = f12;
        this.height = f13;
        return this;
    }

    public Rectangle setCenter(float f10, float f11) {
        setPosition(f10 - (this.width / 2.0f), f11 - (this.height / 2.0f));
        return this;
    }

    public Rectangle setHeight(float f10) {
        this.height = f10;
        return this;
    }

    public Rectangle setPosition(Vector2 vector2) {
        this.f33319x = vector2.f33321x;
        this.f33320y = vector2.f33322y;
        return this;
    }

    public Rectangle setSize(float f10, float f11) {
        this.width = f10;
        this.height = f11;
        return this;
    }

    public Rectangle setWidth(float f10) {
        this.width = f10;
        return this;
    }

    public Rectangle setX(float f10) {
        this.f33319x = f10;
        return this;
    }

    public Rectangle setY(float f10) {
        this.f33320y = f10;
        return this;
    }

    public String toString() {
        return U3.j.f49341d + this.f33319x + "," + this.f33320y + "," + this.width + "," + this.height + U3.j.f49343e;
    }

    public Rectangle(float f10, float f11, float f12, float f13) {
        this.f33319x = f10;
        this.f33320y = f11;
        this.width = f12;
        this.height = f13;
    }

    public boolean contains(Vector2 vector2) {
        return contains(vector2.f33321x, vector2.f33322y);
    }

    public Rectangle setCenter(Vector2 vector2) {
        setPosition(vector2.f33321x - (this.width / 2.0f), vector2.f33322y - (this.height / 2.0f));
        return this;
    }

    public boolean contains(Circle circle) {
        float f10 = circle.f33305x;
        float f11 = circle.radius;
        float f12 = f10 - f11;
        float f13 = this.f33319x;
        if (f12 < f13 || f10 + f11 > f13 + this.width) {
            return false;
        }
        float f14 = circle.f33306y;
        float f15 = f14 - f11;
        float f16 = this.f33320y;
        return f15 >= f16 && f14 + f11 <= f16 + this.height;
    }

    public Rectangle setPosition(float f10, float f11) {
        this.f33319x = f10;
        this.f33320y = f11;
        return this;
    }

    public Rectangle setSize(float f10) {
        this.width = f10;
        this.height = f10;
        return this;
    }

    public boolean contains(Rectangle rectangle) {
        float f10 = rectangle.f33319x;
        float f11 = rectangle.width + f10;
        float f12 = rectangle.f33320y;
        float f13 = rectangle.height + f12;
        float f14 = this.f33319x;
        if (f10 <= f14) {
            return false;
        }
        float f15 = this.width;
        if (f10 >= f14 + f15 || f11 <= f14 || f11 >= f14 + f15) {
            return false;
        }
        float f16 = this.f33320y;
        if (f12 <= f16) {
            return false;
        }
        float f17 = this.height;
        return f12 < f16 + f17 && f13 > f16 && f13 < f16 + f17;
    }

    public Rectangle set(Rectangle rectangle) {
        this.f33319x = rectangle.f33319x;
        this.f33320y = rectangle.f33320y;
        this.width = rectangle.width;
        this.height = rectangle.height;
        return this;
    }

    public Rectangle(Rectangle rectangle) {
        this.f33319x = rectangle.f33319x;
        this.f33320y = rectangle.f33320y;
        this.width = rectangle.width;
        this.height = rectangle.height;
    }

    public Rectangle merge(float f10, float f11) {
        float fMin = Math.min(this.f33319x, f10);
        float fMax = Math.max(this.f33319x + this.width, f10);
        this.f33319x = fMin;
        this.width = fMax - fMin;
        float fMin2 = Math.min(this.f33320y, f11);
        float fMax2 = Math.max(this.f33320y + this.height, f11);
        this.f33320y = fMin2;
        this.height = fMax2 - fMin2;
        return this;
    }

    public Rectangle merge(Vector2 vector2) {
        return merge(vector2.f33321x, vector2.f33322y);
    }

    public Rectangle merge(Vector2[] vector2Arr) {
        float fMin = this.f33319x;
        float fMax = this.width + fMin;
        float fMin2 = this.f33320y;
        float fMax2 = this.height + fMin2;
        for (Vector2 vector2 : vector2Arr) {
            fMin = Math.min(fMin, vector2.f33321x);
            fMax = Math.max(fMax, vector2.f33321x);
            fMin2 = Math.min(fMin2, vector2.f33322y);
            fMax2 = Math.max(fMax2, vector2.f33322y);
        }
        this.f33319x = fMin;
        this.width = fMax - fMin;
        this.f33320y = fMin2;
        this.height = fMax2 - fMin2;
        return this;
    }
}
