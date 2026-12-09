package com.badlogic.gdx.math.collision;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.ironsource.U3;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BoundingBox implements Serializable {
    private static final long serialVersionUID = -1286036817192127343L;
    private static final Vector3 tmpVector = new Vector3();
    public final Vector3 min = new Vector3();
    public final Vector3 max = new Vector3();
    private final Vector3 cnt = new Vector3();
    private final Vector3 dim = new Vector3();

    public BoundingBox() {
        clr();
    }

    public static final float max(float f10, float f11) {
        return f10 > f11 ? f10 : f11;
    }

    public static final float min(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    public BoundingBox clr() {
        return set(this.min.set(0.0f, 0.0f, 0.0f), this.max.set(0.0f, 0.0f, 0.0f));
    }

    public boolean contains(BoundingBox boundingBox) {
        if (!isValid()) {
            return true;
        }
        Vector3 vector3 = this.min;
        float f10 = vector3.f33323x;
        Vector3 vector4 = boundingBox.min;
        if (f10 > vector4.f33323x || vector3.f33324y > vector4.f33324y || vector3.f33325z > vector4.f33325z) {
            return false;
        }
        Vector3 vector5 = this.max;
        float f11 = vector5.f33323x;
        Vector3 vector6 = boundingBox.max;
        return f11 >= vector6.f33323x && vector5.f33324y >= vector6.f33324y && vector5.f33325z >= vector6.f33325z;
    }

    public BoundingBox ext(Vector3 vector3) {
        Vector3 vector4 = this.min;
        Vector3 vector5 = vector4.set(min(vector4.f33323x, vector3.f33323x), min(this.min.f33324y, vector3.f33324y), min(this.min.f33325z, vector3.f33325z));
        Vector3 vector6 = this.max;
        return set(vector5, vector6.set(Math.max(vector6.f33323x, vector3.f33323x), Math.max(this.max.f33324y, vector3.f33324y), Math.max(this.max.f33325z, vector3.f33325z)));
    }

    public Vector3 getCenter(Vector3 vector3) {
        return vector3.set(this.cnt);
    }

    public float getCenterX() {
        return this.cnt.f33323x;
    }

    public float getCenterY() {
        return this.cnt.f33324y;
    }

    public float getCenterZ() {
        return this.cnt.f33325z;
    }

    public Vector3 getCorner000(Vector3 vector3) {
        Vector3 vector4 = this.min;
        return vector3.set(vector4.f33323x, vector4.f33324y, vector4.f33325z);
    }

    public Vector3 getCorner001(Vector3 vector3) {
        Vector3 vector4 = this.min;
        return vector3.set(vector4.f33323x, vector4.f33324y, this.max.f33325z);
    }

    public Vector3 getCorner010(Vector3 vector3) {
        Vector3 vector4 = this.min;
        return vector3.set(vector4.f33323x, this.max.f33324y, vector4.f33325z);
    }

    public Vector3 getCorner011(Vector3 vector3) {
        float f10 = this.min.f33323x;
        Vector3 vector4 = this.max;
        return vector3.set(f10, vector4.f33324y, vector4.f33325z);
    }

    public Vector3 getCorner100(Vector3 vector3) {
        float f10 = this.max.f33323x;
        Vector3 vector4 = this.min;
        return vector3.set(f10, vector4.f33324y, vector4.f33325z);
    }

    public Vector3 getCorner101(Vector3 vector3) {
        Vector3 vector4 = this.max;
        return vector3.set(vector4.f33323x, this.min.f33324y, vector4.f33325z);
    }

    public Vector3 getCorner110(Vector3 vector3) {
        Vector3 vector4 = this.max;
        return vector3.set(vector4.f33323x, vector4.f33324y, this.min.f33325z);
    }

    public Vector3 getCorner111(Vector3 vector3) {
        Vector3 vector4 = this.max;
        return vector3.set(vector4.f33323x, vector4.f33324y, vector4.f33325z);
    }

    public float getDepth() {
        return this.dim.f33325z;
    }

    public Vector3 getDimensions(Vector3 vector3) {
        return vector3.set(this.dim);
    }

    public float getHeight() {
        return this.dim.f33324y;
    }

    public Vector3 getMax(Vector3 vector3) {
        return vector3.set(this.max);
    }

    public Vector3 getMin(Vector3 vector3) {
        return vector3.set(this.min);
    }

    public float getWidth() {
        return this.dim.f33323x;
    }

    public BoundingBox inf() {
        this.min.set(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
        this.max.set(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        this.cnt.set(0.0f, 0.0f, 0.0f);
        this.dim.set(0.0f, 0.0f, 0.0f);
        return this;
    }

    public boolean intersects(BoundingBox boundingBox) {
        if (isValid()) {
            return Math.abs(this.cnt.f33323x - boundingBox.cnt.f33323x) <= (this.dim.f33323x / 2.0f) + (boundingBox.dim.f33323x / 2.0f) && Math.abs(this.cnt.f33324y - boundingBox.cnt.f33324y) <= (this.dim.f33324y / 2.0f) + (boundingBox.dim.f33324y / 2.0f) && Math.abs(this.cnt.f33325z - boundingBox.cnt.f33325z) <= (this.dim.f33325z / 2.0f) + (boundingBox.dim.f33325z / 2.0f);
        }
        return false;
    }

    public boolean isValid() {
        Vector3 vector3 = this.min;
        float f10 = vector3.f33323x;
        Vector3 vector4 = this.max;
        return f10 <= vector4.f33323x && vector3.f33324y <= vector4.f33324y && vector3.f33325z <= vector4.f33325z;
    }

    public BoundingBox mul(Matrix4 matrix4) {
        Vector3 vector3 = this.min;
        float f10 = vector3.f33323x;
        float f11 = vector3.f33324y;
        float f12 = vector3.f33325z;
        Vector3 vector4 = this.max;
        float f13 = vector4.f33323x;
        float f14 = vector4.f33324y;
        float f15 = vector4.f33325z;
        inf();
        Vector3 vector5 = tmpVector;
        ext(vector5.set(f10, f11, f12).mul(matrix4));
        ext(vector5.set(f10, f11, f15).mul(matrix4));
        ext(vector5.set(f10, f14, f12).mul(matrix4));
        ext(vector5.set(f10, f14, f15).mul(matrix4));
        ext(vector5.set(f13, f11, f12).mul(matrix4));
        ext(vector5.set(f13, f11, f15).mul(matrix4));
        ext(vector5.set(f13, f14, f12).mul(matrix4));
        ext(vector5.set(f13, f14, f15).mul(matrix4));
        return this;
    }

    public BoundingBox set(BoundingBox boundingBox) {
        return set(boundingBox.min, boundingBox.max);
    }

    public String toString() {
        return U3.j.f49341d + this.min + "|" + this.max + U3.j.f49343e;
    }

    public void update() {
        this.cnt.set(this.min).add(this.max).m175scl(0.5f);
        this.dim.set(this.max).sub(this.min);
    }

    public boolean contains(OrientedBoundingBox orientedBoundingBox) {
        Vector3 vector3 = tmpVector;
        return contains(orientedBoundingBox.getCorner000(vector3)) && contains(orientedBoundingBox.getCorner001(vector3)) && contains(orientedBoundingBox.getCorner010(vector3)) && contains(orientedBoundingBox.getCorner011(vector3)) && contains(orientedBoundingBox.getCorner100(vector3)) && contains(orientedBoundingBox.getCorner101(vector3)) && contains(orientedBoundingBox.getCorner110(vector3)) && contains(orientedBoundingBox.getCorner111(vector3));
    }

    public BoundingBox set(Vector3 vector3, Vector3 vector4) {
        Vector3 vector5 = this.min;
        float f10 = vector3.f33323x;
        float f11 = vector4.f33323x;
        if (f10 >= f11) {
            f10 = f11;
        }
        float f12 = vector3.f33324y;
        float f13 = vector4.f33324y;
        if (f12 >= f13) {
            f12 = f13;
        }
        float f14 = vector3.f33325z;
        float f15 = vector4.f33325z;
        if (f14 >= f15) {
            f14 = f15;
        }
        vector5.set(f10, f12, f14);
        Vector3 vector6 = this.max;
        float f16 = vector3.f33323x;
        float f17 = vector4.f33323x;
        if (f16 <= f17) {
            f16 = f17;
        }
        float f18 = vector3.f33324y;
        float f19 = vector4.f33324y;
        if (f18 <= f19) {
            f18 = f19;
        }
        float f20 = vector3.f33325z;
        float f21 = vector4.f33325z;
        if (f20 <= f21) {
            f20 = f21;
        }
        vector6.set(f16, f18, f20);
        update();
        return this;
    }

    public BoundingBox ext(BoundingBox boundingBox) {
        Vector3 vector3 = this.min;
        Vector3 vector4 = vector3.set(min(vector3.f33323x, boundingBox.min.f33323x), min(this.min.f33324y, boundingBox.min.f33324y), min(this.min.f33325z, boundingBox.min.f33325z));
        Vector3 vector5 = this.max;
        return set(vector4, vector5.set(max(vector5.f33323x, boundingBox.max.f33323x), max(this.max.f33324y, boundingBox.max.f33324y), max(this.max.f33325z, boundingBox.max.f33325z)));
    }

    public boolean contains(Vector3 vector3) {
        Vector3 vector4 = this.min;
        float f10 = vector4.f33323x;
        float f11 = vector3.f33323x;
        if (f10 > f11) {
            return false;
        }
        Vector3 vector5 = this.max;
        if (vector5.f33323x < f11) {
            return false;
        }
        float f12 = vector4.f33324y;
        float f13 = vector3.f33324y;
        if (f12 > f13 || vector5.f33324y < f13) {
            return false;
        }
        float f14 = vector4.f33325z;
        float f15 = vector3.f33325z;
        return f14 <= f15 && vector5.f33325z >= f15;
    }

    public BoundingBox(BoundingBox boundingBox) {
        set(boundingBox);
    }

    public BoundingBox ext(Vector3 vector3, float f10) {
        Vector3 vector4 = this.min;
        Vector3 vector5 = vector4.set(min(vector4.f33323x, vector3.f33323x - f10), min(this.min.f33324y, vector3.f33324y - f10), min(this.min.f33325z, vector3.f33325z - f10));
        Vector3 vector6 = this.max;
        return set(vector5, vector6.set(max(vector6.f33323x, vector3.f33323x + f10), max(this.max.f33324y, vector3.f33324y + f10), max(this.max.f33325z, vector3.f33325z + f10)));
    }

    public BoundingBox set(Vector3[] vector3Arr) {
        inf();
        for (Vector3 vector3 : vector3Arr) {
            ext(vector3);
        }
        return this;
    }

    public BoundingBox ext(BoundingBox boundingBox, Matrix4 matrix4) {
        Vector3 vector3 = tmpVector;
        Vector3 vector4 = boundingBox.min;
        ext(vector3.set(vector4.f33323x, vector4.f33324y, vector4.f33325z).mul(matrix4));
        Vector3 vector5 = boundingBox.min;
        ext(vector3.set(vector5.f33323x, vector5.f33324y, boundingBox.max.f33325z).mul(matrix4));
        Vector3 vector6 = boundingBox.min;
        ext(vector3.set(vector6.f33323x, boundingBox.max.f33324y, vector6.f33325z).mul(matrix4));
        float f10 = boundingBox.min.f33323x;
        Vector3 vector7 = boundingBox.max;
        ext(vector3.set(f10, vector7.f33324y, vector7.f33325z).mul(matrix4));
        float f11 = boundingBox.max.f33323x;
        Vector3 vector8 = boundingBox.min;
        ext(vector3.set(f11, vector8.f33324y, vector8.f33325z).mul(matrix4));
        Vector3 vector9 = boundingBox.max;
        ext(vector3.set(vector9.f33323x, boundingBox.min.f33324y, vector9.f33325z).mul(matrix4));
        Vector3 vector10 = boundingBox.max;
        ext(vector3.set(vector10.f33323x, vector10.f33324y, boundingBox.min.f33325z).mul(matrix4));
        Vector3 vector11 = boundingBox.max;
        ext(vector3.set(vector11.f33323x, vector11.f33324y, vector11.f33325z).mul(matrix4));
        return this;
    }

    public BoundingBox set(List<Vector3> list) {
        inf();
        Iterator<Vector3> it = list.iterator();
        while (it.hasNext()) {
            ext(it.next());
        }
        return this;
    }

    public BoundingBox(Vector3 vector3, Vector3 vector4) {
        set(vector3, vector4);
    }

    public BoundingBox ext(float f10, float f11, float f12) {
        Vector3 vector3 = this.min;
        Vector3 vector4 = vector3.set(min(vector3.f33323x, f10), min(this.min.f33324y, f11), min(this.min.f33325z, f12));
        Vector3 vector5 = this.max;
        return set(vector4, vector5.set(max(vector5.f33323x, f10), max(this.max.f33324y, f11), max(this.max.f33325z, f12)));
    }
}
