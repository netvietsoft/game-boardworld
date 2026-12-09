package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.w;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Vector3 implements Serializable, h<Vector3> {
    private static final long serialVersionUID = 3840054589595372522L;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f33323x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f33324y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f33325z;
    public static final Vector3 X = new Vector3(1.0f, 0.0f, 0.0f);
    public static final Vector3 Y = new Vector3(0.0f, 1.0f, 0.0f);
    public static final Vector3 Z = new Vector3(0.0f, 0.0f, 1.0f);
    public static final Vector3 Zero = new Vector3(0.0f, 0.0f, 0.0f);
    public static final Vector3 One = new Vector3(1.0f, 1.0f, 1.0f);
    private static final Matrix4 tmpMat = new Matrix4();

    public Vector3() {
    }

    public static float dot(float f10, float f11, float f12, float f13, float f14, float f15) {
        return (f10 * f13) + (f11 * f14) + (f12 * f15);
    }

    public static float dst2(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f13 - f10;
        float f17 = f14 - f11;
        float f18 = f15 - f12;
        return (f16 * f16) + (f17 * f17) + (f18 * f18);
    }

    public static float len(float f10, float f11, float f12) {
        return (float) Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12));
    }

    public static float len2(float f10, float f11, float f12) {
        return (f10 * f10) + (f11 * f11) + (f12 * f12);
    }

    public Vector3 crs(Vector3 vector3) {
        float f10 = this.f33324y;
        float f11 = vector3.f33325z;
        float f12 = this.f33325z;
        float f13 = vector3.f33324y;
        float f14 = (f10 * f11) - (f12 * f13);
        float f15 = vector3.f33323x;
        float f16 = this.f33323x;
        return set(f14, (f12 * f15) - (f11 * f16), (f16 * f13) - (f10 * f15));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vector3 vector3 = (Vector3) obj;
        return w.a(this.f33323x) == w.a(vector3.f33323x) && w.a(this.f33324y) == w.a(vector3.f33324y) && w.a(this.f33325z) == w.a(vector3.f33325z);
    }

    public Vector3 fromString(String str) {
        int iIndexOf = str.indexOf(44, 1);
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(44, i10);
        if (iIndexOf != -1 && iIndexOf2 != -1 && str.charAt(0) == '(' && str.charAt(str.length() - 1) == ')') {
            try {
                return set(Float.parseFloat(str.substring(1, iIndexOf)), Float.parseFloat(str.substring(i10, iIndexOf2)), Float.parseFloat(str.substring(iIndexOf2 + 1, str.length() - 1)));
            } catch (NumberFormatException unused) {
            }
        }
        throw new GdxRuntimeException("Malformed Vector3: " + str);
    }

    public int hashCode() {
        return ((((w.a(this.f33323x) + 31) * 31) + w.a(this.f33324y)) * 31) + w.a(this.f33325z);
    }

    public boolean idt(Vector3 vector3) {
        return this.f33323x == vector3.f33323x && this.f33324y == vector3.f33324y && this.f33325z == vector3.f33325z;
    }

    public boolean isUnit() {
        return isUnit(1.0E-9f);
    }

    public boolean isZero() {
        return this.f33323x == 0.0f && this.f33324y == 0.0f && this.f33325z == 0.0f;
    }

    public Vector3 mul(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f10 = this.f33323x;
        float f11 = fArr[0] * f10;
        float f12 = this.f33324y;
        float f13 = f11 + (fArr[4] * f12);
        float f14 = this.f33325z;
        return set(f13 + (fArr[8] * f14) + fArr[12], (fArr[1] * f10) + (fArr[5] * f12) + (fArr[9] * f14) + fArr[13], (f10 * fArr[2]) + (f12 * fArr[6]) + (f14 * fArr[10]) + fArr[14]);
    }

    public Vector3 mul4x3(float[] fArr) {
        float f10 = this.f33323x;
        float f11 = fArr[0] * f10;
        float f12 = this.f33324y;
        float f13 = f11 + (fArr[3] * f12);
        float f14 = this.f33325z;
        return set(f13 + (fArr[6] * f14) + fArr[9], (fArr[1] * f10) + (fArr[4] * f12) + (fArr[7] * f14) + fArr[10], (f10 * fArr[2]) + (f12 * fArr[5]) + (f14 * fArr[8]) + fArr[11]);
    }

    public Vector3 prj(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f10 = this.f33323x;
        float f11 = fArr[3] * f10;
        float f12 = this.f33324y;
        float f13 = f11 + (fArr[7] * f12);
        float f14 = this.f33325z;
        float f15 = 1.0f / ((f13 + (fArr[11] * f14)) + fArr[15]);
        return set(((fArr[0] * f10) + (fArr[4] * f12) + (fArr[8] * f14) + fArr[12]) * f15, ((fArr[1] * f10) + (fArr[5] * f12) + (fArr[9] * f14) + fArr[13]) * f15, ((f10 * fArr[2]) + (f12 * fArr[6]) + (f14 * fArr[10]) + fArr[14]) * f15);
    }

    public Vector3 rot(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f10 = this.f33323x;
        float f11 = fArr[0] * f10;
        float f12 = this.f33324y;
        float f13 = f11 + (fArr[4] * f12);
        float f14 = this.f33325z;
        return set(f13 + (fArr[8] * f14), (fArr[1] * f10) + (fArr[5] * f12) + (fArr[9] * f14), (f10 * fArr[2]) + (f12 * fArr[6]) + (f14 * fArr[10]));
    }

    public Vector3 rotate(float f10, float f11, float f12, float f13) {
        return mul(tmpMat.setToRotation(f11, f12, f13, f10));
    }

    public Vector3 rotateRad(float f10, float f11, float f12, float f13) {
        return mul(tmpMat.setToRotationRad(f11, f12, f13, f10));
    }

    public Vector3 setFromSpherical(float f10, float f11) {
        float fG = f.g(f11);
        float fX = f.x(f11);
        return set(f.g(f10) * fX, f.x(f10) * fX, fG);
    }

    public Vector3 slerp(Vector3 vector3, float f10) {
        float fDot = dot(vector3);
        double d10 = fDot;
        if (d10 > 0.9995d || d10 < -0.9995d) {
            return lerp(vector3, f10);
        }
        double dAcos = ((float) Math.acos(d10)) * f10;
        float fSin = (float) Math.sin(dAcos);
        float f11 = vector3.f33323x - (this.f33323x * fDot);
        float f12 = vector3.f33324y - (this.f33324y * fDot);
        float f13 = vector3.f33325z - (this.f33325z * fDot);
        float f14 = (f11 * f11) + (f12 * f12) + (f13 * f13);
        float fSqrt = fSin * (f14 >= 1.0E-4f ? 1.0f / ((float) Math.sqrt(f14)) : 1.0f);
        return m175scl((float) Math.cos(dAcos)).add(f11 * fSqrt, f12 * fSqrt, f13 * fSqrt).m174nor();
    }

    public String toString() {
        return "(" + this.f33323x + "," + this.f33324y + "," + this.f33325z + ")";
    }

    public Vector3 traMul(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f10 = this.f33323x;
        float f11 = fArr[0] * f10;
        float f12 = this.f33324y;
        float f13 = f11 + (fArr[1] * f12);
        float f14 = this.f33325z;
        return set(f13 + (fArr[2] * f14) + fArr[3], (fArr[4] * f10) + (fArr[5] * f12) + (fArr[6] * f14) + fArr[7], (f10 * fArr[8]) + (f12 * fArr[9]) + (f14 * fArr[10]) + fArr[11]);
    }

    public Vector3 unrotate(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f10 = this.f33323x;
        float f11 = fArr[0] * f10;
        float f12 = this.f33324y;
        float f13 = f11 + (fArr[1] * f12);
        float f14 = this.f33325z;
        return set(f13 + (fArr[2] * f14), (fArr[4] * f10) + (fArr[5] * f12) + (fArr[6] * f14), (f10 * fArr[8]) + (f12 * fArr[9]) + (f14 * fArr[10]));
    }

    public Vector3 untransform(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f10 = this.f33323x;
        float f11 = fArr[12];
        float f12 = f10 - f11;
        this.f33323x = f12;
        float f13 = this.f33324y - f11;
        this.f33324y = f13;
        float f14 = this.f33325z - f11;
        this.f33325z = f14;
        return set((fArr[0] * f12) + (fArr[1] * f13) + (fArr[2] * f14), (fArr[4] * f12) + (fArr[5] * f13) + (fArr[6] * f14), (f12 * fArr[8]) + (f13 * fArr[9]) + (f14 * fArr[10]));
    }

    public Vector3(float f10, float f11, float f12) {
        set(f10, f11, f12);
    }

    public static float dst(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f13 - f10;
        float f17 = f14 - f11;
        float f18 = f15 - f12;
        return (float) Math.sqrt((f16 * f16) + (f17 * f17) + (f18 * f18));
    }

    public Vector3 add(Vector3 vector3) {
        return add(vector3.f33323x, vector3.f33324y, vector3.f33325z);
    }

    /* JADX INFO: renamed from: clamp, reason: merged with bridge method [inline-methods] */
    public Vector3 m170clamp(float f10, float f11) {
        float fLen2 = len2();
        if (fLen2 != 0.0f) {
            float f12 = f11 * f11;
            if (fLen2 > f12) {
                return m175scl((float) Math.sqrt(f12 / fLen2));
            }
            float f13 = f10 * f10;
            if (fLen2 < f13) {
                return m175scl((float) Math.sqrt(f13 / fLen2));
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: cpy, reason: merged with bridge method [inline-methods] */
    public Vector3 m171cpy() {
        return new Vector3(this);
    }

    public Vector3 crs(float f10, float f11, float f12) {
        float f13 = this.f33324y;
        float f14 = this.f33325z;
        float f15 = (f13 * f12) - (f14 * f11);
        float f16 = this.f33323x;
        return set(f15, (f14 * f10) - (f12 * f16), (f16 * f11) - (f13 * f10));
    }

    public boolean epsilonEquals(Vector3 vector3, float f10) {
        return vector3 != null && Math.abs(vector3.f33323x - this.f33323x) <= f10 && Math.abs(vector3.f33324y - this.f33324y) <= f10 && Math.abs(vector3.f33325z - this.f33325z) <= f10;
    }

    public boolean hasOppositeDirection(Vector3 vector3) {
        return dot(vector3) < 0.0f;
    }

    public boolean hasSameDirection(Vector3 vector3) {
        return dot(vector3) > 0.0f;
    }

    public Vector3 interpolate(Vector3 vector3, float f10, d dVar) {
        return lerp(vector3, dVar.b(0.0f, 1.0f, f10));
    }

    public boolean isUnit(float f10) {
        return Math.abs(len2() - 1.0f) < f10;
    }

    public boolean isZero(float f10) {
        return len2() < f10;
    }

    public float len() {
        float f10 = this.f33323x;
        float f11 = this.f33324y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f33325z;
        return (float) Math.sqrt(f12 + (f13 * f13));
    }

    public float len2() {
        float f10 = this.f33323x;
        float f11 = this.f33324y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f33325z;
        return f12 + (f13 * f13);
    }

    public Vector3 lerp(Vector3 vector3, float f10) {
        float f11 = this.f33323x;
        this.f33323x = f11 + ((vector3.f33323x - f11) * f10);
        float f12 = this.f33324y;
        this.f33324y = f12 + ((vector3.f33324y - f12) * f10);
        float f13 = this.f33325z;
        this.f33325z = f13 + (f10 * (vector3.f33325z - f13));
        return this;
    }

    /* JADX INFO: renamed from: limit, reason: merged with bridge method [inline-methods] */
    public Vector3 m172limit(float f10) {
        return m173limit2(f10 * f10);
    }

    /* JADX INFO: renamed from: limit2, reason: merged with bridge method [inline-methods] */
    public Vector3 m173limit2(float f10) {
        float fLen2 = len2();
        if (fLen2 > f10) {
            m175scl((float) Math.sqrt(f10 / fLen2));
        }
        return this;
    }

    /* JADX INFO: renamed from: nor, reason: merged with bridge method [inline-methods] */
    public Vector3 m174nor() {
        float fLen2 = len2();
        return (fLen2 == 0.0f || fLen2 == 1.0f) ? this : m175scl(1.0f / ((float) Math.sqrt(fLen2)));
    }

    public Vector3 rotate(Vector3 vector3, float f10) {
        Matrix4 matrix4 = tmpMat;
        matrix4.setToRotation(vector3, f10);
        return mul(matrix4);
    }

    public Vector3 rotateRad(Vector3 vector3, float f10) {
        Matrix4 matrix4 = tmpMat;
        matrix4.setToRotationRad(vector3, f10);
        return mul(matrix4);
    }

    public Vector3 set(float f10, float f11, float f12) {
        this.f33323x = f10;
        this.f33324y = f11;
        this.f33325z = f12;
        return this;
    }

    /* JADX INFO: renamed from: setLength, reason: merged with bridge method [inline-methods] */
    public Vector3 m176setLength(float f10) {
        return m177setLength2(f10 * f10);
    }

    /* JADX INFO: renamed from: setLength2, reason: merged with bridge method [inline-methods] */
    public Vector3 m177setLength2(float f10) {
        float fLen2 = len2();
        return (fLen2 == 0.0f || fLen2 == f10) ? this : m175scl((float) Math.sqrt(f10 / fLen2));
    }

    /* JADX INFO: renamed from: setToRandomDirection, reason: merged with bridge method [inline-methods] */
    public Vector3 m178setToRandomDirection() {
        return setFromSpherical(f.q() * 6.2831855f, (float) Math.acos((f.q() * 2.0f) - 1.0f));
    }

    /* JADX INFO: renamed from: setZero, reason: merged with bridge method [inline-methods] */
    public Vector3 m179setZero() {
        this.f33323x = 0.0f;
        this.f33324y = 0.0f;
        this.f33325z = 0.0f;
        return this;
    }

    public Vector3 sub(Vector3 vector3) {
        return sub(vector3.f33323x, vector3.f33324y, vector3.f33325z);
    }

    public Vector3 add(float f10, float f11, float f12) {
        return set(this.f33323x + f10, this.f33324y + f11, this.f33325z + f12);
    }

    public float dot(Vector3 vector3) {
        return (this.f33323x * vector3.f33323x) + (this.f33324y * vector3.f33324y) + (this.f33325z * vector3.f33325z);
    }

    public float dst(Vector3 vector3) {
        float f10 = vector3.f33323x - this.f33323x;
        float f11 = vector3.f33324y - this.f33324y;
        float f12 = vector3.f33325z - this.f33325z;
        return (float) Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12));
    }

    public float dst2(Vector3 vector3) {
        float f10 = vector3.f33323x - this.f33323x;
        float f11 = vector3.f33324y - this.f33324y;
        float f12 = vector3.f33325z - this.f33325z;
        return (f10 * f10) + (f11 * f11) + (f12 * f12);
    }

    public boolean isCollinear(Vector3 vector3, float f10) {
        return isOnLine(vector3, f10) && hasSameDirection(vector3);
    }

    public boolean isCollinearOpposite(Vector3 vector3, float f10) {
        return isOnLine(vector3, f10) && hasOppositeDirection(vector3);
    }

    public boolean isOnLine(Vector3 vector3, float f10) {
        float f11 = this.f33324y;
        float f12 = vector3.f33325z;
        float f13 = this.f33325z;
        float f14 = vector3.f33324y;
        float f15 = (f11 * f12) - (f13 * f14);
        float f16 = vector3.f33323x;
        float f17 = this.f33323x;
        return len2(f15, (f13 * f16) - (f12 * f17), (f17 * f14) - (f11 * f16)) <= f10;
    }

    public boolean isPerpendicular(Vector3 vector3) {
        return f.l(dot(vector3));
    }

    public Vector3 mul(Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        float f10 = this.f33323x;
        float f11 = fArr[0] * f10;
        float f12 = this.f33324y;
        float f13 = f11 + (fArr[3] * f12);
        float f14 = this.f33325z;
        return set(f13 + (fArr[6] * f14), (fArr[1] * f10) + (fArr[4] * f12) + (fArr[7] * f14), (f10 * fArr[2]) + (f12 * fArr[5]) + (f14 * fArr[8]));
    }

    public Vector3 mulAdd(Vector3 vector3, float f10) {
        this.f33323x += vector3.f33323x * f10;
        this.f33324y += vector3.f33324y * f10;
        this.f33325z += vector3.f33325z * f10;
        return this;
    }

    /* JADX INFO: renamed from: scl, reason: merged with bridge method [inline-methods] */
    public Vector3 m175scl(float f10) {
        return set(this.f33323x * f10, this.f33324y * f10, this.f33325z * f10);
    }

    public Vector3 sub(float f10, float f11, float f12) {
        return set(this.f33323x - f10, this.f33324y - f11, this.f33325z - f12);
    }

    public Vector3 traMul(Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        float f10 = this.f33323x;
        float f11 = fArr[0] * f10;
        float f12 = this.f33324y;
        float f13 = f11 + (fArr[1] * f12);
        float f14 = this.f33325z;
        return set(f13 + (fArr[2] * f14), (fArr[3] * f10) + (fArr[4] * f12) + (fArr[5] * f14), (f10 * fArr[6]) + (f12 * fArr[7]) + (f14 * fArr[8]));
    }

    public Vector3(Vector3 vector3) {
        set(vector3);
    }

    public Vector3 add(float f10) {
        return set(this.f33323x + f10, this.f33324y + f10, this.f33325z + f10);
    }

    public float dot(float f10, float f11, float f12) {
        return (this.f33323x * f10) + (this.f33324y * f11) + (this.f33325z * f12);
    }

    public boolean isCollinear(Vector3 vector3) {
        return isOnLine(vector3) && hasSameDirection(vector3);
    }

    public boolean isCollinearOpposite(Vector3 vector3) {
        return isOnLine(vector3) && hasOppositeDirection(vector3);
    }

    public boolean isOnLine(Vector3 vector3) {
        float f10 = this.f33324y;
        float f11 = vector3.f33325z;
        float f12 = this.f33325z;
        float f13 = vector3.f33324y;
        float f14 = (f10 * f11) - (f12 * f13);
        float f15 = vector3.f33323x;
        float f16 = this.f33323x;
        return len2(f14, (f12 * f15) - (f11 * f16), (f16 * f13) - (f10 * f15)) <= 1.0E-6f;
    }

    public boolean isPerpendicular(Vector3 vector3, float f10) {
        return f.m(dot(vector3), f10);
    }

    public Vector3 scl(Vector3 vector3) {
        return set(this.f33323x * vector3.f33323x, this.f33324y * vector3.f33324y, this.f33325z * vector3.f33325z);
    }

    public Vector3 sub(float f10) {
        return set(this.f33323x - f10, this.f33324y - f10, this.f33325z - f10);
    }

    public boolean epsilonEquals(float f10, float f11, float f12, float f13) {
        return Math.abs(f10 - this.f33323x) <= f13 && Math.abs(f11 - this.f33324y) <= f13 && Math.abs(f12 - this.f33325z) <= f13;
    }

    public Vector3 mul(Quaternion quaternion) {
        return quaternion.transform(this);
    }

    public Vector3 scl(float f10, float f11, float f12) {
        return set(this.f33323x * f10, this.f33324y * f11, this.f33325z * f12);
    }

    public Vector3 set(Vector3 vector3) {
        return set(vector3.f33323x, vector3.f33324y, vector3.f33325z);
    }

    public Vector3(float[] fArr) {
        set(fArr[0], fArr[1], fArr[2]);
    }

    public float dst2(float f10, float f11, float f12) {
        float f13 = f10 - this.f33323x;
        float f14 = f11 - this.f33324y;
        float f15 = f12 - this.f33325z;
        return (f13 * f13) + (f14 * f14) + (f15 * f15);
    }

    public Vector3 mulAdd(Vector3 vector3, Vector3 vector4) {
        this.f33323x += vector3.f33323x * vector4.f33323x;
        this.f33324y += vector3.f33324y * vector4.f33324y;
        this.f33325z += vector3.f33325z * vector4.f33325z;
        return this;
    }

    public Vector3 set(float[] fArr) {
        return set(fArr[0], fArr[1], fArr[2]);
    }

    public float dst(float f10, float f11, float f12) {
        float f13 = f10 - this.f33323x;
        float f14 = f11 - this.f33324y;
        float f15 = f12 - this.f33325z;
        return (float) Math.sqrt((f13 * f13) + (f14 * f14) + (f15 * f15));
    }

    public Vector3 set(Vector2 vector2, float f10) {
        return set(vector2.f33321x, vector2.f33322y, f10);
    }

    public Vector3(Vector2 vector2, float f10) {
        set(vector2.f33321x, vector2.f33322y, f10);
    }

    public boolean epsilonEquals(Vector3 vector3) {
        return epsilonEquals(vector3, 1.0E-6f);
    }

    public boolean epsilonEquals(float f10, float f11, float f12) {
        return epsilonEquals(f10, f11, f12, 1.0E-6f);
    }
}
