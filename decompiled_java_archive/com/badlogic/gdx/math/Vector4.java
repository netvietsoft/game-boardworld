package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.w;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Vector4 implements Serializable, h<Vector4> {
    private static final long serialVersionUID = -5394070284130414492L;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f33326w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f33327x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f33328y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f33329z;
    public static final Vector4 X = new Vector4(1.0f, 0.0f, 0.0f, 0.0f);
    public static final Vector4 Y = new Vector4(0.0f, 1.0f, 0.0f, 0.0f);
    public static final Vector4 Z = new Vector4(0.0f, 0.0f, 1.0f, 0.0f);
    public static final Vector4 W = new Vector4(0.0f, 0.0f, 0.0f, 1.0f);
    public static final Vector4 Zero = new Vector4(0.0f, 0.0f, 0.0f, 0.0f);
    public static final Vector4 One = new Vector4(1.0f, 1.0f, 1.0f, 1.0f);

    public Vector4() {
    }

    public static float dot(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return (f10 * f14) + (f11 * f15) + (f12 * f16) + (f13 * f17);
    }

    public static float dst2(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = f14 - f10;
        float f19 = f15 - f11;
        float f20 = f16 - f12;
        float f21 = f17 - f13;
        return (f18 * f18) + (f19 * f19) + (f20 * f20) + (f21 * f21);
    }

    public static float len(float f10, float f11, float f12, float f13) {
        return (float) Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12) + (f13 * f13));
    }

    public static float len2(float f10, float f11, float f12, float f13) {
        return (f10 * f10) + (f11 * f11) + (f12 * f12) + (f13 * f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vector4 vector4 = (Vector4) obj;
        return w.a(this.f33327x) == w.a(vector4.f33327x) && w.a(this.f33328y) == w.a(vector4.f33328y) && w.a(this.f33329z) == w.a(vector4.f33329z) && w.a(this.f33326w) == w.a(vector4.f33326w);
    }

    public Vector4 fromString(String str) {
        int iIndexOf = str.indexOf(44, 1);
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(44, i10);
        int i11 = iIndexOf2 + 1;
        int iIndexOf3 = str.indexOf(44, i11);
        if (iIndexOf != -1 && iIndexOf2 != -1 && str.charAt(0) == '(' && str.charAt(str.length() - 1) == ')') {
            try {
                return set(Float.parseFloat(str.substring(1, iIndexOf)), Float.parseFloat(str.substring(i10, iIndexOf2)), Float.parseFloat(str.substring(i11, iIndexOf3)), Float.parseFloat(str.substring(iIndexOf3 + 1, str.length() - 1)));
            } catch (NumberFormatException unused) {
            }
        }
        throw new GdxRuntimeException("Malformed Vector4: " + str);
    }

    public int hashCode() {
        return ((((((w.a(this.f33327x) + 31) * 31) + w.a(this.f33328y)) * 31) + w.a(this.f33329z)) * 31) + w.a(this.f33326w);
    }

    public boolean idt(Vector4 vector4) {
        return this.f33327x == vector4.f33327x && this.f33328y == vector4.f33328y && this.f33329z == vector4.f33329z && this.f33326w == vector4.f33326w;
    }

    public boolean isUnit() {
        return isUnit(1.0E-9f);
    }

    public boolean isZero() {
        return this.f33327x == 0.0f && this.f33328y == 0.0f && this.f33329z == 0.0f && this.f33326w == 0.0f;
    }

    public String toString() {
        return "(" + this.f33327x + "," + this.f33328y + "," + this.f33329z + "," + this.f33326w + ")";
    }

    public Vector4(float f10, float f11, float f12, float f13) {
        set(f10, f11, f12, f13);
    }

    public static float dst(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = f14 - f10;
        float f19 = f15 - f11;
        float f20 = f16 - f12;
        float f21 = f17 - f13;
        return (float) Math.sqrt((f18 * f18) + (f19 * f19) + (f20 * f20) + (f21 * f21));
    }

    public Vector4 add(Vector4 vector4) {
        return add(vector4.f33327x, vector4.f33328y, vector4.f33329z, vector4.f33326w);
    }

    /* JADX INFO: renamed from: clamp, reason: merged with bridge method [inline-methods] */
    public Vector4 m180clamp(float f10, float f11) {
        float fLen2 = len2();
        if (fLen2 != 0.0f) {
            float f12 = f11 * f11;
            if (fLen2 > f12) {
                return m185scl((float) Math.sqrt(f12 / fLen2));
            }
            float f13 = f10 * f10;
            if (fLen2 < f13) {
                return m185scl((float) Math.sqrt(f13 / fLen2));
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: cpy, reason: merged with bridge method [inline-methods] */
    public Vector4 m181cpy() {
        return new Vector4(this);
    }

    public boolean epsilonEquals(Vector4 vector4, float f10) {
        return vector4 != null && Math.abs(vector4.f33327x - this.f33327x) <= f10 && Math.abs(vector4.f33328y - this.f33328y) <= f10 && Math.abs(vector4.f33329z - this.f33329z) <= f10 && Math.abs(vector4.f33326w - this.f33326w) <= f10;
    }

    public boolean hasOppositeDirection(Vector4 vector4) {
        return dot(vector4) < 0.0f;
    }

    public boolean hasSameDirection(Vector4 vector4) {
        return dot(vector4) > 0.0f;
    }

    public Vector4 interpolate(Vector4 vector4, float f10, d dVar) {
        return lerp(vector4, dVar.a(f10));
    }

    public boolean isUnit(float f10) {
        return Math.abs(len2() - 1.0f) < f10;
    }

    public boolean isZero(float f10) {
        return len2() < f10;
    }

    public float len() {
        float f10 = this.f33327x;
        float f11 = this.f33328y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f33329z;
        float f14 = f12 + (f13 * f13);
        float f15 = this.f33326w;
        return (float) Math.sqrt(f14 + (f15 * f15));
    }

    public float len2() {
        float f10 = this.f33327x;
        float f11 = this.f33328y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f33329z;
        float f14 = f12 + (f13 * f13);
        float f15 = this.f33326w;
        return f14 + (f15 * f15);
    }

    public Vector4 lerp(Vector4 vector4, float f10) {
        float f11 = this.f33327x;
        this.f33327x = f11 + ((vector4.f33327x - f11) * f10);
        float f12 = this.f33328y;
        this.f33328y = f12 + ((vector4.f33328y - f12) * f10);
        float f13 = this.f33329z;
        this.f33329z = f13 + ((vector4.f33329z - f13) * f10);
        float f14 = this.f33326w;
        this.f33326w = f14 + (f10 * (vector4.f33326w - f14));
        return this;
    }

    /* JADX INFO: renamed from: limit, reason: merged with bridge method [inline-methods] */
    public Vector4 m182limit(float f10) {
        return m183limit2(f10 * f10);
    }

    /* JADX INFO: renamed from: limit2, reason: merged with bridge method [inline-methods] */
    public Vector4 m183limit2(float f10) {
        float fLen2 = len2();
        if (fLen2 > f10) {
            m185scl((float) Math.sqrt(f10 / fLen2));
        }
        return this;
    }

    /* JADX INFO: renamed from: nor, reason: merged with bridge method [inline-methods] */
    public Vector4 m184nor() {
        float fLen2 = len2();
        return (fLen2 == 0.0f || fLen2 == 1.0f) ? this : m185scl(1.0f / ((float) Math.sqrt(fLen2)));
    }

    public Vector4 set(float f10, float f11, float f12, float f13) {
        this.f33327x = f10;
        this.f33328y = f11;
        this.f33329z = f12;
        this.f33326w = f13;
        return this;
    }

    /* JADX INFO: renamed from: setLength, reason: merged with bridge method [inline-methods] */
    public Vector4 m186setLength(float f10) {
        return m187setLength2(f10 * f10);
    }

    /* JADX INFO: renamed from: setLength2, reason: merged with bridge method [inline-methods] */
    public Vector4 m187setLength2(float f10) {
        float fLen2 = len2();
        return (fLen2 == 0.0f || fLen2 == f10) ? this : m185scl((float) Math.sqrt(f10 / fLen2));
    }

    /* JADX INFO: renamed from: setToRandomDirection, reason: merged with bridge method [inline-methods] */
    public Vector4 m188setToRandomDirection() {
        float fQ;
        float fQ2;
        float f10;
        while (true) {
            fQ = (f.q() - 0.5f) * 2.0f;
            fQ2 = (f.q() - 0.5f) * 2.0f;
            f10 = (fQ * fQ) + (fQ2 * fQ2);
            if (f10 < 1.0f && f10 != 0.0f) {
                break;
            }
        }
        double d10 = f10;
        float fSqrt = (float) Math.sqrt((Math.log(d10) * (-2.0d)) / d10);
        this.f33327x = fQ * fSqrt;
        this.f33328y = fQ2 * fSqrt;
        while (true) {
            float fQ3 = (f.q() - 0.5f) * 2.0f;
            float fQ4 = (f.q() - 0.5f) * 2.0f;
            float f11 = (fQ3 * fQ3) + (fQ4 * fQ4);
            if (f11 < 1.0f && f11 != 0.0f) {
                double d11 = f11;
                float fSqrt2 = (float) Math.sqrt((Math.log(d11) * (-2.0d)) / d11);
                this.f33329z = fQ3 * fSqrt2;
                this.f33326w = fQ4 * fSqrt2;
                return m184nor();
            }
        }
    }

    /* JADX INFO: renamed from: setZero, reason: merged with bridge method [inline-methods] */
    public Vector4 m189setZero() {
        this.f33327x = 0.0f;
        this.f33328y = 0.0f;
        this.f33329z = 0.0f;
        this.f33326w = 0.0f;
        return this;
    }

    public Vector4 sub(Vector4 vector4) {
        return sub(vector4.f33327x, vector4.f33328y, vector4.f33329z, vector4.f33326w);
    }

    public Vector4 add(float f10, float f11, float f12, float f13) {
        return set(this.f33327x + f10, this.f33328y + f11, this.f33329z + f12, this.f33326w + f13);
    }

    public float dot(Vector4 vector4) {
        return (this.f33327x * vector4.f33327x) + (this.f33328y * vector4.f33328y) + (this.f33329z * vector4.f33329z) + (this.f33326w * vector4.f33326w);
    }

    public float dst(Vector4 vector4) {
        float f10 = vector4.f33327x - this.f33327x;
        float f11 = vector4.f33328y - this.f33328y;
        float f12 = vector4.f33329z - this.f33329z;
        float f13 = vector4.f33326w - this.f33326w;
        return (float) Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12) + (f13 * f13));
    }

    public float dst2(Vector4 vector4) {
        float f10 = vector4.f33327x - this.f33327x;
        float f11 = vector4.f33328y - this.f33328y;
        float f12 = vector4.f33329z - this.f33329z;
        float f13 = vector4.f33326w - this.f33326w;
        return (f10 * f10) + (f11 * f11) + (f12 * f12) + (f13 * f13);
    }

    public boolean isCollinear(Vector4 vector4, float f10) {
        return isOnLine(vector4, f10) && hasSameDirection(vector4);
    }

    public boolean isCollinearOpposite(Vector4 vector4, float f10) {
        return isOnLine(vector4, f10) && hasOppositeDirection(vector4);
    }

    public boolean isOnLine(Vector4 vector4, float f10) {
        float f11;
        int i10;
        float f12;
        float f13;
        boolean zM = f.m(this.f33327x, f10);
        float f14 = 0.0f;
        if (zM) {
            if (!f.m(vector4.f33327x, f10)) {
                return false;
            }
            i10 = 0;
            f11 = 0.0f;
        } else {
            f11 = this.f33327x / vector4.f33327x;
            i10 = 1;
        }
        if (f.m(this.f33328y, f10)) {
            if (!f.m(vector4.f33328y, f10)) {
                return false;
            }
            f12 = 0.0f;
        } else {
            f12 = this.f33328y / vector4.f33328y;
            i10 |= 2;
        }
        if (f.m(this.f33329z, f10)) {
            if (!f.m(vector4.f33329z, f10)) {
                return false;
            }
            f13 = 0.0f;
        } else {
            f13 = this.f33329z / vector4.f33329z;
            i10 |= 4;
        }
        if (f.m(this.f33326w, f10)) {
            if (!f.m(vector4.f33326w, f10)) {
                return false;
            }
        } else {
            f14 = this.f33326w / vector4.f33326w;
            i10 |= 8;
        }
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 8:
                return true;
            case 3:
                return f.j(f11, f12, f10);
            case 5:
                return f.j(f11, f13, f10);
            case 6:
                return f.j(f12, f13, f10);
            case 7:
                return f.j(f11, f12, f10) && f.j(f11, f13, f10);
            case 9:
                return f.j(f11, f14, f10);
            case 10:
                return f.j(f12, f14, f10);
            case 11:
                return f.j(f11, f12, f10) && f.j(f11, f14, f10);
            case 12:
                return f.j(f13, f14, f10);
            case 13:
                return f.j(f11, f13, f10) && f.j(f11, f14, f10);
            case 14:
                return f.j(f12, f13, f10) && f.j(f12, f14, f10);
            default:
                return f.j(f11, f12, f10) && f.j(f11, f13, f10) && f.j(f11, f14, f10);
        }
    }

    public boolean isPerpendicular(Vector4 vector4) {
        return f.l(dot(vector4));
    }

    public Vector4 mulAdd(Vector4 vector4, float f10) {
        this.f33327x += vector4.f33327x * f10;
        this.f33328y += vector4.f33328y * f10;
        this.f33329z += vector4.f33329z * f10;
        this.f33326w += vector4.f33326w * f10;
        return this;
    }

    /* JADX INFO: renamed from: scl, reason: merged with bridge method [inline-methods] */
    public Vector4 m185scl(float f10) {
        return set(this.f33327x * f10, this.f33328y * f10, this.f33329z * f10, this.f33326w * f10);
    }

    public Vector4 sub(float f10, float f11, float f12, float f13) {
        return set(this.f33327x - f10, this.f33328y - f11, this.f33329z - f12, this.f33326w - f13);
    }

    public Vector4(Vector4 vector4) {
        set(vector4.f33327x, vector4.f33328y, vector4.f33329z, vector4.f33326w);
    }

    public Vector4 add(float f10) {
        return set(this.f33327x + f10, this.f33328y + f10, this.f33329z + f10, this.f33326w + f10);
    }

    public float dot(float f10, float f11, float f12, float f13) {
        return (this.f33327x * f10) + (this.f33328y * f11) + (this.f33329z * f12) + (this.f33326w * f13);
    }

    public boolean isCollinear(Vector4 vector4) {
        return isOnLine(vector4) && hasSameDirection(vector4);
    }

    public boolean isCollinearOpposite(Vector4 vector4) {
        return isOnLine(vector4) && hasOppositeDirection(vector4);
    }

    public boolean isPerpendicular(Vector4 vector4, float f10) {
        return f.m(dot(vector4), f10);
    }

    public Vector4 scl(Vector4 vector4) {
        return set(this.f33327x * vector4.f33327x, this.f33328y * vector4.f33328y, this.f33329z * vector4.f33329z, this.f33326w * vector4.f33326w);
    }

    public Vector4 sub(float f10) {
        return set(this.f33327x - f10, this.f33328y - f10, this.f33329z - f10, this.f33326w - f10);
    }

    public Vector4 scl(float f10, float f11, float f12, float f13) {
        return set(this.f33327x * f10, this.f33328y * f11, this.f33329z * f12, this.f33326w * f13);
    }

    public Vector4(float[] fArr) {
        set(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    public boolean epsilonEquals(float f10, float f11, float f12, float f13, float f14) {
        return Math.abs(f10 - this.f33327x) <= f14 && Math.abs(f11 - this.f33328y) <= f14 && Math.abs(f12 - this.f33329z) <= f14 && Math.abs(f13 - this.f33326w) <= f14;
    }

    public Vector4 set(Vector4 vector4) {
        return set(vector4.f33327x, vector4.f33328y, vector4.f33329z, vector4.f33326w);
    }

    public float dst2(float f10, float f11, float f12, float f13) {
        float f14 = f10 - this.f33327x;
        float f15 = f11 - this.f33328y;
        float f16 = f12 - this.f33329z;
        float f17 = f13 - this.f33326w;
        return (f14 * f14) + (f15 * f15) + (f16 * f16) + (f17 * f17);
    }

    public Vector4 mulAdd(Vector4 vector4, Vector4 vector5) {
        this.f33327x += vector4.f33327x * vector5.f33327x;
        this.f33328y += vector4.f33328y * vector5.f33328y;
        this.f33329z += vector4.f33329z * vector5.f33329z;
        this.f33326w += vector4.f33326w * vector5.f33326w;
        return this;
    }

    public Vector4 set(float[] fArr) {
        return set(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    public Vector4(Vector2 vector2, float f10, float f11) {
        set(vector2.f33321x, vector2.f33322y, f10, f11);
    }

    public float dst(float f10, float f11, float f12, float f13) {
        float f14 = f10 - this.f33327x;
        float f15 = f11 - this.f33328y;
        float f16 = f12 - this.f33329z;
        float f17 = f13 - this.f33326w;
        return (float) Math.sqrt((f14 * f14) + (f15 * f15) + (f16 * f16) + (f17 * f17));
    }

    public Vector4 set(Vector2 vector2, float f10, float f11) {
        return set(vector2.f33321x, vector2.f33322y, f10, f11);
    }

    public Vector4 set(Vector3 vector3, float f10) {
        return set(vector3.f33323x, vector3.f33324y, vector3.f33325z, f10);
    }

    public Vector4(Vector3 vector3, float f10) {
        set(vector3.f33323x, vector3.f33324y, vector3.f33325z, f10);
    }

    public boolean epsilonEquals(Vector4 vector4) {
        return epsilonEquals(vector4, 1.0E-6f);
    }

    public boolean epsilonEquals(float f10, float f11, float f12, float f13) {
        return epsilonEquals(f10, f11, f12, f13, 1.0E-6f);
    }

    public boolean isOnLine(Vector4 vector4) {
        return isOnLine(vector4, 1.0E-6f);
    }
}
