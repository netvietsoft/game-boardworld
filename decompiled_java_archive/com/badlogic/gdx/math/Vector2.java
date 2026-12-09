package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.w;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Vector2 implements Serializable, h<Vector2> {
    private static final long serialVersionUID = 913902788239530931L;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f33321x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f33322y;
    public static final Vector2 X = new Vector2(1.0f, 0.0f);
    public static final Vector2 Y = new Vector2(0.0f, 1.0f);
    public static final Vector2 Zero = new Vector2(0.0f, 0.0f);
    public static final Vector2 One = new Vector2(1.0f, 1.0f);

    public Vector2() {
    }

    public static float dot(float f10, float f11, float f12, float f13) {
        return (f10 * f12) + (f11 * f13);
    }

    public static float dst2(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        return (f14 * f14) + (f15 * f15);
    }

    public static float len(float f10, float f11) {
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    public static float len2(float f10, float f11) {
        return (f10 * f10) + (f11 * f11);
    }

    @Deprecated
    public float angle() {
        float fAtan2 = ((float) Math.atan2(this.f33322y, this.f33321x)) * 57.295776f;
        return fAtan2 < 0.0f ? fAtan2 + 360.0f : fAtan2;
    }

    public float angleDeg() {
        float fAtan2 = ((float) Math.atan2(this.f33322y, this.f33321x)) * 57.295776f;
        return fAtan2 < 0.0f ? fAtan2 + 360.0f : fAtan2;
    }

    public float angleRad() {
        return (float) Math.atan2(this.f33322y, this.f33321x);
    }

    public float crs(Vector2 vector2) {
        return (this.f33321x * vector2.f33322y) - (this.f33322y * vector2.f33321x);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vector2 vector2 = (Vector2) obj;
        return w.a(this.f33321x) == w.a(vector2.f33321x) && w.a(this.f33322y) == w.a(vector2.f33322y);
    }

    public Vector2 fromString(String str) {
        int iIndexOf = str.indexOf(44, 1);
        if (iIndexOf != -1 && str.charAt(0) == '(' && str.charAt(str.length() - 1) == ')') {
            try {
                return set(Float.parseFloat(str.substring(1, iIndexOf)), Float.parseFloat(str.substring(iIndexOf + 1, str.length() - 1)));
            } catch (NumberFormatException unused) {
            }
        }
        throw new GdxRuntimeException("Malformed Vector2: " + str);
    }

    public int hashCode() {
        return ((w.a(this.f33321x) + 31) * 31) + w.a(this.f33322y);
    }

    public boolean idt(Vector2 vector2) {
        return this.f33321x == vector2.f33321x && this.f33322y == vector2.f33322y;
    }

    public boolean isUnit() {
        return isUnit(1.0E-9f);
    }

    public boolean isZero() {
        return this.f33321x == 0.0f && this.f33322y == 0.0f;
    }

    public Vector2 mul(Matrix3 matrix3) {
        float f10 = this.f33321x;
        float[] fArr = matrix3.val;
        float f11 = fArr[0] * f10;
        float f12 = this.f33322y;
        float f13 = f11 + (fArr[3] * f12) + fArr[6];
        float f14 = (f10 * fArr[1]) + (f12 * fArr[4]) + fArr[7];
        this.f33321x = f13;
        this.f33322y = f14;
        return this;
    }

    @Deprecated
    public Vector2 rotate(float f10) {
        return rotateRad(f10 * 0.017453292f);
    }

    public Vector2 rotate90(int i10) {
        float f10 = this.f33321x;
        if (i10 >= 0) {
            this.f33321x = -this.f33322y;
            this.f33322y = f10;
            return this;
        }
        this.f33321x = this.f33322y;
        this.f33322y = -f10;
        return this;
    }

    @Deprecated
    public Vector2 rotateAround(Vector2 vector2, float f10) {
        return sub(vector2).rotateDeg(f10).add(vector2);
    }

    public Vector2 rotateAroundDeg(Vector2 vector2, float f10) {
        return sub(vector2).rotateDeg(f10).add(vector2);
    }

    public Vector2 rotateAroundRad(Vector2 vector2, float f10) {
        return sub(vector2).rotateRad(f10).add(vector2);
    }

    public Vector2 rotateDeg(float f10) {
        return rotateRad(f10 * 0.017453292f);
    }

    public Vector2 rotateRad(float f10) {
        double d10 = f10;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f11 = this.f33321x;
        float f12 = this.f33322y;
        this.f33321x = (f11 * fCos) - (f12 * fSin);
        this.f33322y = (f11 * fSin) + (f12 * fCos);
        return this;
    }

    @Deprecated
    public Vector2 setAngle(float f10) {
        return setAngleRad(f10 * 0.017453292f);
    }

    public Vector2 setAngleDeg(float f10) {
        return setAngleRad(f10 * 0.017453292f);
    }

    public Vector2 setAngleRad(float f10) {
        set(len(), 0.0f);
        rotateRad(f10);
        return this;
    }

    public String toString() {
        return "(" + this.f33321x + "," + this.f33322y + ")";
    }

    public Vector2(float f10, float f11) {
        this.f33321x = f10;
        this.f33322y = f11;
    }

    public static float dst(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        return (float) Math.sqrt((f14 * f14) + (f15 * f15));
    }

    public Vector2 add(Vector2 vector2) {
        this.f33321x += vector2.f33321x;
        this.f33322y += vector2.f33322y;
        return this;
    }

    @Deprecated
    public float angle(Vector2 vector2) {
        return ((float) Math.atan2(crs(vector2), dot(vector2))) * 57.295776f;
    }

    public float angleDeg(Vector2 vector2) {
        float fAtan2 = ((float) Math.atan2(vector2.crs(this), vector2.dot(this))) * 57.295776f;
        return fAtan2 < 0.0f ? fAtan2 + 360.0f : fAtan2;
    }

    public float angleRad(Vector2 vector2) {
        return (float) Math.atan2(vector2.crs(this), vector2.dot(this));
    }

    /* JADX INFO: renamed from: clamp, reason: merged with bridge method [inline-methods] */
    public Vector2 m160clamp(float f10, float f11) {
        float fLen2 = len2();
        if (fLen2 != 0.0f) {
            float f12 = f11 * f11;
            if (fLen2 > f12) {
                return m165scl((float) Math.sqrt(f12 / fLen2));
            }
            float f13 = f10 * f10;
            if (fLen2 < f13) {
                return m165scl((float) Math.sqrt(f13 / fLen2));
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: cpy, reason: merged with bridge method [inline-methods] */
    public Vector2 m161cpy() {
        return new Vector2(this);
    }

    public float crs(float f10, float f11) {
        return (this.f33321x * f11) - (this.f33322y * f10);
    }

    public boolean epsilonEquals(Vector2 vector2, float f10) {
        return vector2 != null && Math.abs(vector2.f33321x - this.f33321x) <= f10 && Math.abs(vector2.f33322y - this.f33322y) <= f10;
    }

    public boolean hasOppositeDirection(Vector2 vector2) {
        return dot(vector2) < 0.0f;
    }

    public boolean hasSameDirection(Vector2 vector2) {
        return dot(vector2) > 0.0f;
    }

    public Vector2 interpolate(Vector2 vector2, float f10, d dVar) {
        return lerp(vector2, dVar.a(f10));
    }

    public boolean isUnit(float f10) {
        return Math.abs(len2() - 1.0f) < f10;
    }

    public boolean isZero(float f10) {
        return len2() < f10;
    }

    public float len() {
        float f10 = this.f33321x;
        float f11 = this.f33322y;
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    public float len2() {
        float f10 = this.f33321x;
        float f11 = this.f33322y;
        return (f10 * f10) + (f11 * f11);
    }

    public Vector2 lerp(Vector2 vector2, float f10) {
        float f11 = 1.0f - f10;
        this.f33321x = (this.f33321x * f11) + (vector2.f33321x * f10);
        this.f33322y = (this.f33322y * f11) + (vector2.f33322y * f10);
        return this;
    }

    /* JADX INFO: renamed from: limit, reason: merged with bridge method [inline-methods] */
    public Vector2 m162limit(float f10) {
        return m163limit2(f10 * f10);
    }

    /* JADX INFO: renamed from: limit2, reason: merged with bridge method [inline-methods] */
    public Vector2 m163limit2(float f10) {
        float fLen2 = len2();
        return fLen2 > f10 ? m165scl((float) Math.sqrt(f10 / fLen2)) : this;
    }

    /* JADX INFO: renamed from: nor, reason: merged with bridge method [inline-methods] */
    public Vector2 m164nor() {
        float fLen = len();
        if (fLen != 0.0f) {
            this.f33321x /= fLen;
            this.f33322y /= fLen;
        }
        return this;
    }

    public Vector2 set(Vector2 vector2) {
        this.f33321x = vector2.f33321x;
        this.f33322y = vector2.f33322y;
        return this;
    }

    /* JADX INFO: renamed from: setLength, reason: merged with bridge method [inline-methods] */
    public Vector2 m166setLength(float f10) {
        return m167setLength2(f10 * f10);
    }

    /* JADX INFO: renamed from: setLength2, reason: merged with bridge method [inline-methods] */
    public Vector2 m167setLength2(float f10) {
        float fLen2 = len2();
        return (fLen2 == 0.0f || fLen2 == f10) ? this : m165scl((float) Math.sqrt(f10 / fLen2));
    }

    /* JADX INFO: renamed from: setToRandomDirection, reason: merged with bridge method [inline-methods] */
    public Vector2 m168setToRandomDirection() {
        float fS = f.s(0.0f, 6.2831855f);
        return set(f.g(fS), f.x(fS));
    }

    /* JADX INFO: renamed from: setZero, reason: merged with bridge method [inline-methods] */
    public Vector2 m169setZero() {
        this.f33321x = 0.0f;
        this.f33322y = 0.0f;
        return this;
    }

    public Vector2 sub(Vector2 vector2) {
        this.f33321x -= vector2.f33321x;
        this.f33322y -= vector2.f33322y;
        return this;
    }

    public static float angleDeg(float f10, float f11) {
        float fAtan2 = ((float) Math.atan2(f11, f10)) * 57.295776f;
        return fAtan2 < 0.0f ? fAtan2 + 360.0f : fAtan2;
    }

    public static float angleRad(float f10, float f11) {
        return (float) Math.atan2(f11, f10);
    }

    public float dot(Vector2 vector2) {
        return (this.f33321x * vector2.f33321x) + (this.f33322y * vector2.f33322y);
    }

    public float dst(Vector2 vector2) {
        float f10 = vector2.f33321x - this.f33321x;
        float f11 = vector2.f33322y - this.f33322y;
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    public float dst2(Vector2 vector2) {
        float f10 = vector2.f33321x - this.f33321x;
        float f11 = vector2.f33322y - this.f33322y;
        return (f10 * f10) + (f11 * f11);
    }

    public boolean isCollinear(Vector2 vector2, float f10) {
        return isOnLine(vector2, f10) && dot(vector2) > 0.0f;
    }

    public boolean isCollinearOpposite(Vector2 vector2, float f10) {
        return isOnLine(vector2, f10) && dot(vector2) < 0.0f;
    }

    public boolean isOnLine(Vector2 vector2) {
        return f.l((this.f33321x * vector2.f33322y) - (this.f33322y * vector2.f33321x));
    }

    public boolean isPerpendicular(Vector2 vector2) {
        return f.l(dot(vector2));
    }

    public Vector2 mulAdd(Vector2 vector2, float f10) {
        this.f33321x += vector2.f33321x * f10;
        this.f33322y += vector2.f33322y * f10;
        return this;
    }

    /* JADX INFO: renamed from: scl, reason: merged with bridge method [inline-methods] */
    public Vector2 m165scl(float f10) {
        this.f33321x *= f10;
        this.f33322y *= f10;
        return this;
    }

    public Vector2 add(float f10, float f11) {
        this.f33321x += f10;
        this.f33322y += f11;
        return this;
    }

    public float dot(float f10, float f11) {
        return (this.f33321x * f10) + (this.f33322y * f11);
    }

    public boolean epsilonEquals(float f10, float f11, float f12) {
        return Math.abs(f10 - this.f33321x) <= f12 && Math.abs(f11 - this.f33322y) <= f12;
    }

    public boolean isCollinear(Vector2 vector2) {
        return isOnLine(vector2) && dot(vector2) > 0.0f;
    }

    public boolean isCollinearOpposite(Vector2 vector2) {
        return isOnLine(vector2) && dot(vector2) < 0.0f;
    }

    public boolean isOnLine(Vector2 vector2, float f10) {
        return f.m((this.f33321x * vector2.f33322y) - (this.f33322y * vector2.f33321x), f10);
    }

    public boolean isPerpendicular(Vector2 vector2, float f10) {
        return f.m(dot(vector2), f10);
    }

    public Vector2 set(float f10, float f11) {
        this.f33321x = f10;
        this.f33322y = f11;
        return this;
    }

    public Vector2 sub(float f10, float f11) {
        this.f33321x -= f10;
        this.f33322y -= f11;
        return this;
    }

    public Vector2(Vector2 vector2) {
        set(vector2);
    }

    public float dst2(float f10, float f11) {
        float f12 = f10 - this.f33321x;
        float f13 = f11 - this.f33322y;
        return (f12 * f12) + (f13 * f13);
    }

    public Vector2 mulAdd(Vector2 vector2, Vector2 vector3) {
        this.f33321x += vector2.f33321x * vector3.f33321x;
        this.f33322y += vector2.f33322y * vector3.f33322y;
        return this;
    }

    public Vector2 scl(float f10, float f11) {
        this.f33321x *= f10;
        this.f33322y *= f11;
        return this;
    }

    public float dst(float f10, float f11) {
        float f12 = f10 - this.f33321x;
        float f13 = f11 - this.f33322y;
        return (float) Math.sqrt((f12 * f12) + (f13 * f13));
    }

    public boolean epsilonEquals(Vector2 vector2) {
        return epsilonEquals(vector2, 1.0E-6f);
    }

    public boolean epsilonEquals(float f10, float f11) {
        return epsilonEquals(f10, f11, 1.0E-6f);
    }

    public Vector2 scl(Vector2 vector2) {
        this.f33321x *= vector2.f33321x;
        this.f33322y *= vector2.f33322y;
        return this;
    }
}
