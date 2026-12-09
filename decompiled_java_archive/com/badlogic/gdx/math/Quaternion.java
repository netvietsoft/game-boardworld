package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.w;
import com.ironsource.U3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Quaternion implements Serializable {
    private static final long serialVersionUID = -7661875440774897168L;
    private static Quaternion tmp1 = new Quaternion(0.0f, 0.0f, 0.0f, 0.0f);
    private static Quaternion tmp2 = new Quaternion(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f33315w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f33316x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f33317y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f33318z;

    public Quaternion(float f10, float f11, float f12, float f13) {
        set(f10, f11, f12, f13);
    }

    public static final float dot(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return (f10 * f14) + (f11 * f15) + (f12 * f16) + (f13 * f17);
    }

    public static final float len(float f10, float f11, float f12, float f13) {
        return (float) Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12) + (f13 * f13));
    }

    public static final float len2(float f10, float f11, float f12, float f13) {
        return (f10 * f10) + (f11 * f11) + (f12 * f12) + (f13 * f13);
    }

    public Quaternion add(Quaternion quaternion) {
        this.f33316x += quaternion.f33316x;
        this.f33317y += quaternion.f33317y;
        this.f33318z += quaternion.f33318z;
        this.f33315w += quaternion.f33315w;
        return this;
    }

    public Quaternion conjugate() {
        this.f33316x = -this.f33316x;
        this.f33317y = -this.f33317y;
        this.f33318z = -this.f33318z;
        return this;
    }

    public Quaternion cpy() {
        return new Quaternion(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Quaternion)) {
            return false;
        }
        Quaternion quaternion = (Quaternion) obj;
        return w.c(this.f33315w) == w.c(quaternion.f33315w) && w.c(this.f33316x) == w.c(quaternion.f33316x) && w.c(this.f33317y) == w.c(quaternion.f33317y) && w.c(this.f33318z) == w.c(quaternion.f33318z);
    }

    public Quaternion exp(float f10) {
        float fLen = len();
        double d10 = fLen;
        float fPow = (float) Math.pow(d10, f10);
        float fAcos = (float) Math.acos(this.f33315w / fLen);
        float fSin = ((double) Math.abs(fAcos)) < 0.001d ? (fPow * f10) / fLen : (float) ((((double) fPow) * Math.sin(f10 * fAcos)) / (d10 * Math.sin(fAcos)));
        this.f33315w = (float) (((double) fPow) * Math.cos(f10 * fAcos));
        this.f33316x *= fSin;
        this.f33317y *= fSin;
        this.f33318z *= fSin;
        nor();
        return this;
    }

    public float getAngle() {
        return getAngleRad() * 57.295776f;
    }

    public float getAngleAround(float f10, float f11, float f12) {
        return getAngleAroundRad(f10, f11, f12) * 57.295776f;
    }

    public float getAngleAroundRad(float f10, float f11, float f12) {
        float fDot = Vector3.dot(this.f33316x, this.f33317y, this.f33318z, f10, f11, f12);
        float fLen2 = len2(f10 * fDot, f11 * fDot, f12 * fDot, this.f33315w);
        if (f.l(fLen2)) {
            return 0.0f;
        }
        return (float) (Math.acos(f.e((float) (((double) (fDot < 0.0f ? -this.f33315w : this.f33315w)) / Math.sqrt(fLen2)), -1.0f, 1.0f)) * 2.0d);
    }

    public float getAngleRad() {
        float fLen = this.f33315w;
        if (fLen > 1.0f) {
            fLen /= len();
        }
        return (float) (Math.acos(fLen) * 2.0d);
    }

    public float getAxisAngle(Vector3 vector3) {
        return getAxisAngleRad(vector3) * 57.295776f;
    }

    public float getAxisAngleRad(Vector3 vector3) {
        if (this.f33315w > 1.0f) {
            nor();
        }
        float fAcos = (float) (Math.acos(this.f33315w) * 2.0d);
        float f10 = this.f33315w;
        double dSqrt = Math.sqrt(1.0f - (f10 * f10));
        if (dSqrt < 9.999999974752427E-7d) {
            vector3.f33323x = this.f33316x;
            vector3.f33324y = this.f33317y;
            vector3.f33325z = this.f33318z;
            return fAcos;
        }
        vector3.f33323x = (float) (((double) this.f33316x) / dSqrt);
        vector3.f33324y = (float) (((double) this.f33317y) / dSqrt);
        vector3.f33325z = (float) (((double) this.f33318z) / dSqrt);
        return fAcos;
    }

    public int getGimbalPole() {
        float f10 = (this.f33317y * this.f33316x) + (this.f33318z * this.f33315w);
        if (f10 > 0.499f) {
            return 1;
        }
        return f10 < -0.499f ? -1 : 0;
    }

    public float getPitch() {
        return getPitchRad() * 57.295776f;
    }

    public float getPitchRad() {
        int gimbalPole = getGimbalPole();
        return gimbalPole == 0 ? (float) Math.asin(f.e(((this.f33315w * this.f33316x) - (this.f33318z * this.f33317y)) * 2.0f, -1.0f, 1.0f)) : gimbalPole * 3.1415927f * 0.5f;
    }

    public float getRoll() {
        return getRollRad() * 57.295776f;
    }

    public float getRollRad() {
        int gimbalPole = getGimbalPole();
        if (gimbalPole != 0) {
            return gimbalPole * 2.0f * f.a(this.f33317y, this.f33315w);
        }
        float f10 = this.f33315w;
        float f11 = this.f33318z;
        float f12 = this.f33317y;
        float f13 = this.f33316x;
        return f.a(((f10 * f11) + (f12 * f13)) * 2.0f, 1.0f - (((f13 * f13) + (f11 * f11)) * 2.0f));
    }

    public void getSwingTwist(float f10, float f11, float f12, Quaternion quaternion, Quaternion quaternion2) {
        float fDot = Vector3.dot(this.f33316x, this.f33317y, this.f33318z, f10, f11, f12);
        quaternion2.set(f10 * fDot, f11 * fDot, f12 * fDot, this.f33315w).nor();
        if (fDot < 0.0f) {
            quaternion2.mul(-1.0f);
        }
        quaternion.set(quaternion2).conjugate().mulLeft(this);
    }

    public float getYaw() {
        return getYawRad() * 57.295776f;
    }

    public float getYawRad() {
        if (getGimbalPole() != 0) {
            return 0.0f;
        }
        float f10 = this.f33317y;
        float f11 = this.f33315w * f10;
        float f12 = this.f33316x;
        return f.a((f11 + (this.f33318z * f12)) * 2.0f, 1.0f - (((f10 * f10) + (f12 * f12)) * 2.0f));
    }

    public int hashCode() {
        return ((((((w.c(this.f33315w) + 31) * 31) + w.c(this.f33316x)) * 31) + w.c(this.f33317y)) * 31) + w.c(this.f33318z);
    }

    public Quaternion idt() {
        return set(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public boolean isIdentity() {
        return f.l(this.f33316x) && f.l(this.f33317y) && f.l(this.f33318z) && f.i(this.f33315w, 1.0f);
    }

    public Quaternion mul(Quaternion quaternion) {
        float f10 = this.f33315w;
        float f11 = quaternion.f33316x;
        float f12 = this.f33316x;
        float f13 = quaternion.f33315w;
        float f14 = this.f33317y;
        float f15 = quaternion.f33318z;
        float f16 = this.f33318z;
        float f17 = quaternion.f33317y;
        this.f33316x = (((f10 * f11) + (f12 * f13)) + (f14 * f15)) - (f16 * f17);
        this.f33317y = (((f10 * f17) + (f14 * f13)) + (f16 * f11)) - (f12 * f15);
        this.f33318z = (((f10 * f15) + (f16 * f13)) + (f12 * f17)) - (f14 * f11);
        this.f33315w = (((f10 * f13) - (f12 * f11)) - (f14 * f17)) - (f16 * f15);
        return this;
    }

    public Quaternion mulLeft(Quaternion quaternion) {
        float f10 = quaternion.f33315w;
        float f11 = this.f33316x;
        float f12 = quaternion.f33316x;
        float f13 = this.f33315w;
        float f14 = quaternion.f33317y;
        float f15 = this.f33318z;
        float f16 = quaternion.f33318z;
        float f17 = this.f33317y;
        this.f33316x = (((f10 * f11) + (f12 * f13)) + (f14 * f15)) - (f16 * f17);
        this.f33317y = (((f10 * f17) + (f14 * f13)) + (f16 * f11)) - (f12 * f15);
        this.f33318z = (((f10 * f15) + (f16 * f13)) + (f12 * f17)) - (f14 * f11);
        this.f33315w = (((f10 * f13) - (f12 * f11)) - (f14 * f17)) - (f16 * f15);
        return this;
    }

    public Quaternion nor() {
        float fLen2 = len2();
        if (fLen2 != 0.0f && !f.i(fLen2, 1.0f)) {
            float fSqrt = (float) Math.sqrt(fLen2);
            this.f33315w /= fSqrt;
            this.f33316x /= fSqrt;
            this.f33317y /= fSqrt;
            this.f33318z /= fSqrt;
        }
        return this;
    }

    public Quaternion set(float f10, float f11, float f12, float f13) {
        this.f33316x = f10;
        this.f33317y = f11;
        this.f33318z = f12;
        this.f33315w = f13;
        return this;
    }

    public Quaternion setEulerAngles(float f10, float f11, float f12) {
        return setEulerAnglesRad(f10 * 0.017453292f, f11 * 0.017453292f, f12 * 0.017453292f);
    }

    public Quaternion setEulerAnglesRad(float f10, float f11, float f12) {
        double d10 = f12 * 0.5f;
        float fSin = (float) Math.sin(d10);
        float fCos = (float) Math.cos(d10);
        double d11 = f11 * 0.5f;
        float fSin2 = (float) Math.sin(d11);
        float fCos2 = (float) Math.cos(d11);
        double d12 = f10 * 0.5f;
        float fSin3 = (float) Math.sin(d12);
        float fCos3 = (float) Math.cos(d12);
        float f13 = fCos3 * fSin2;
        float f14 = fSin3 * fCos2;
        float f15 = fCos3 * fCos2;
        float f16 = fSin3 * fSin2;
        this.f33316x = (f13 * fCos) + (f14 * fSin);
        this.f33317y = (f14 * fCos) - (f13 * fSin);
        this.f33318z = (f15 * fSin) - (f16 * fCos);
        this.f33315w = (f15 * fCos) + (f16 * fSin);
        return this;
    }

    public Quaternion setFromAxes(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        return setFromAxes(false, f10, f11, f12, f13, f14, f15, f16, f17, f18);
    }

    public Quaternion setFromAxis(Vector3 vector3, float f10) {
        return setFromAxis(vector3.f33323x, vector3.f33324y, vector3.f33325z, f10);
    }

    public Quaternion setFromAxisRad(Vector3 vector3, float f10) {
        return setFromAxisRad(vector3.f33323x, vector3.f33324y, vector3.f33325z, f10);
    }

    public Quaternion setFromCross(Vector3 vector3, Vector3 vector4) {
        float fAcos = (float) Math.acos(f.e(vector3.dot(vector4), -1.0f, 1.0f));
        float f10 = vector3.f33324y;
        float f11 = vector4.f33325z;
        float f12 = vector3.f33325z;
        float f13 = vector4.f33324y;
        float f14 = vector4.f33323x;
        float f15 = vector3.f33323x;
        return setFromAxisRad((f10 * f11) - (f12 * f13), (f12 * f14) - (f11 * f15), (f15 * f13) - (f10 * f14), fAcos);
    }

    public Quaternion setFromMatrix(boolean z10, Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        return setFromAxes(z10, fArr[0], fArr[4], fArr[8], fArr[1], fArr[5], fArr[9], fArr[2], fArr[6], fArr[10]);
    }

    public Quaternion slerp(Quaternion quaternion, float f10) {
        float f11 = (this.f33316x * quaternion.f33316x) + (this.f33317y * quaternion.f33317y) + (this.f33318z * quaternion.f33318z) + (this.f33315w * quaternion.f33315w);
        if (f11 < 0.0f) {
            f11 = -f11;
        }
        float fSin = 1.0f - f10;
        if (1.0f - f11 > 0.1d) {
            float fAcos = (float) Math.acos(f11);
            float fSin2 = 1.0f / ((float) Math.sin(fAcos));
            fSin = ((float) Math.sin(fSin * fAcos)) * fSin2;
            f10 = ((float) Math.sin(f10 * fAcos)) * fSin2;
        }
        if (f11 < 0.0f) {
            f10 = -f10;
        }
        this.f33316x = (this.f33316x * fSin) + (quaternion.f33316x * f10);
        this.f33317y = (this.f33317y * fSin) + (quaternion.f33317y * f10);
        this.f33318z = (this.f33318z * fSin) + (quaternion.f33318z * f10);
        this.f33315w = (fSin * this.f33315w) + (f10 * quaternion.f33315w);
        return this;
    }

    public void toMatrix(float[] fArr) {
        float f10 = this.f33316x;
        float f11 = f10 * f10;
        float f12 = this.f33317y;
        float f13 = f10 * f12;
        float f14 = this.f33318z;
        float f15 = f10 * f14;
        float f16 = this.f33315w;
        float f17 = f10 * f16;
        float f18 = f12 * f12;
        float f19 = f12 * f14;
        float f20 = f12 * f16;
        float f21 = f14 * f14;
        float f22 = f14 * f16;
        fArr[0] = 1.0f - ((f18 + f21) * 2.0f);
        fArr[4] = (f13 - f22) * 2.0f;
        fArr[8] = (f15 + f20) * 2.0f;
        fArr[12] = 0.0f;
        fArr[1] = (f13 + f22) * 2.0f;
        fArr[5] = 1.0f - ((f21 + f11) * 2.0f);
        fArr[9] = (f19 - f17) * 2.0f;
        fArr[13] = 0.0f;
        fArr[2] = (f15 - f20) * 2.0f;
        fArr[6] = (f19 + f17) * 2.0f;
        fArr[10] = 1.0f - ((f11 + f18) * 2.0f);
        fArr[14] = 0.0f;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
    }

    public String toString() {
        return U3.j.f49341d + this.f33316x + "|" + this.f33317y + "|" + this.f33318z + "|" + this.f33315w + U3.j.f49343e;
    }

    public Vector3 transform(Vector3 vector3) {
        tmp2.set(this);
        tmp2.conjugate();
        tmp2.mulLeft(tmp1.set(vector3.f33323x, vector3.f33324y, vector3.f33325z, 0.0f)).mulLeft(this);
        Quaternion quaternion = tmp2;
        vector3.f33323x = quaternion.f33316x;
        vector3.f33324y = quaternion.f33317y;
        vector3.f33325z = quaternion.f33318z;
        return vector3;
    }

    public float dot(Quaternion quaternion) {
        return (this.f33316x * quaternion.f33316x) + (this.f33317y * quaternion.f33317y) + (this.f33318z * quaternion.f33318z) + (this.f33315w * quaternion.f33315w);
    }

    public float getAngleAround(Vector3 vector3) {
        return getAngleAround(vector3.f33323x, vector3.f33324y, vector3.f33325z);
    }

    public boolean isIdentity(float f10) {
        return f.m(this.f33316x, f10) && f.m(this.f33317y, f10) && f.m(this.f33318z, f10) && f.j(this.f33315w, 1.0f, f10);
    }

    public float len() {
        float f10 = this.f33316x;
        float f11 = this.f33317y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f33318z;
        float f14 = f12 + (f13 * f13);
        float f15 = this.f33315w;
        return (float) Math.sqrt(f14 + (f15 * f15));
    }

    public float len2() {
        float f10 = this.f33316x;
        float f11 = this.f33317y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f33318z;
        float f14 = f12 + (f13 * f13);
        float f15 = this.f33315w;
        return f14 + (f15 * f15);
    }

    public Quaternion setFromAxes(boolean z10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        if (z10) {
            float fLen = 1.0f / Vector3.len(f10, f11, f12);
            float fLen2 = 1.0f / Vector3.len(f13, f14, f15);
            float fLen3 = 1.0f / Vector3.len(f16, f17, f18);
            f10 *= fLen;
            f11 *= fLen;
            f12 *= fLen;
            f13 *= fLen2;
            f14 *= fLen2;
            f15 *= fLen2;
            f16 *= fLen3;
            f17 *= fLen3;
            f18 *= fLen3;
        }
        float f19 = f10 + f14 + f18;
        if (f19 >= 0.0f) {
            float fSqrt = (float) Math.sqrt(f19 + 1.0f);
            this.f33315w = fSqrt * 0.5f;
            float f20 = 0.5f / fSqrt;
            this.f33316x = (f17 - f15) * f20;
            this.f33317y = (f12 - f16) * f20;
            this.f33318z = (f13 - f11) * f20;
            return this;
        }
        if (f10 > f14 && f10 > f18) {
            float fSqrt2 = (float) Math.sqrt(((((double) f10) + 1.0d) - ((double) f14)) - ((double) f18));
            this.f33316x = fSqrt2 * 0.5f;
            float f21 = 0.5f / fSqrt2;
            this.f33317y = (f13 + f11) * f21;
            this.f33318z = (f12 + f16) * f21;
            this.f33315w = (f17 - f15) * f21;
            return this;
        }
        if (f14 > f18) {
            float fSqrt3 = (float) Math.sqrt(((((double) f14) + 1.0d) - ((double) f10)) - ((double) f18));
            this.f33317y = fSqrt3 * 0.5f;
            float f22 = 0.5f / fSqrt3;
            this.f33316x = (f13 + f11) * f22;
            this.f33318z = (f17 + f15) * f22;
            this.f33315w = (f12 - f16) * f22;
            return this;
        }
        float fSqrt4 = (float) Math.sqrt(((((double) f18) + 1.0d) - ((double) f10)) - ((double) f14));
        this.f33318z = fSqrt4 * 0.5f;
        float f23 = 0.5f / fSqrt4;
        this.f33316x = (f12 + f16) * f23;
        this.f33317y = (f17 + f15) * f23;
        this.f33315w = (f13 - f11) * f23;
        return this;
    }

    public Quaternion setFromAxis(float f10, float f11, float f12, float f13) {
        return setFromAxisRad(f10, f11, f12, f13 * 0.017453292f);
    }

    public Quaternion setFromAxisRad(float f10, float f11, float f12, float f13) {
        float fLen = Vector3.len(f10, f11, f12);
        if (fLen == 0.0f) {
            return idt();
        }
        float f14 = 1.0f / fLen;
        double d10 = (f13 < 0.0f ? 6.2831855f - ((-f13) % 6.2831855f) : f13 % 6.2831855f) / 2.0f;
        float fSin = (float) Math.sin(d10);
        return set(f10 * f14 * fSin, f11 * f14 * fSin, f14 * f12 * fSin, (float) Math.cos(d10)).nor();
    }

    public Quaternion setFromMatrix(Matrix4 matrix4) {
        return setFromMatrix(false, matrix4);
    }

    public Quaternion() {
        idt();
    }

    public float dot(float f10, float f11, float f12, float f13) {
        return (this.f33316x * f10) + (this.f33317y * f11) + (this.f33318z * f12) + (this.f33315w * f13);
    }

    public Quaternion setFromMatrix(boolean z10, Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        return setFromAxes(z10, fArr[0], fArr[3], fArr[6], fArr[1], fArr[4], fArr[7], fArr[2], fArr[5], fArr[8]);
    }

    public Quaternion setFromCross(float f10, float f11, float f12, float f13, float f14, float f15) {
        return setFromAxisRad((f11 * f15) - (f12 * f14), (f12 * f13) - (f15 * f10), (f10 * f14) - (f11 * f13), (float) Math.acos(f.e(Vector3.dot(f10, f11, f12, f13, f14, f15), -1.0f, 1.0f)));
    }

    public Quaternion setFromMatrix(Matrix3 matrix3) {
        return setFromMatrix(false, matrix3);
    }

    public Quaternion(Quaternion quaternion) {
        set(quaternion);
    }

    public Quaternion add(float f10, float f11, float f12, float f13) {
        this.f33316x += f10;
        this.f33317y += f11;
        this.f33318z += f12;
        this.f33315w += f13;
        return this;
    }

    public float getAngleAroundRad(Vector3 vector3) {
        return getAngleAroundRad(vector3.f33323x, vector3.f33324y, vector3.f33325z);
    }

    public void getSwingTwist(Vector3 vector3, Quaternion quaternion, Quaternion quaternion2) {
        getSwingTwist(vector3.f33323x, vector3.f33324y, vector3.f33325z, quaternion, quaternion2);
    }

    public Quaternion set(Quaternion quaternion) {
        return set(quaternion.f33316x, quaternion.f33317y, quaternion.f33318z, quaternion.f33315w);
    }

    public Quaternion mul(float f10, float f11, float f12, float f13) {
        float f14 = this.f33315w;
        float f15 = this.f33316x;
        float f16 = this.f33317y;
        float f17 = this.f33318z;
        this.f33316x = (((f14 * f10) + (f15 * f13)) + (f16 * f12)) - (f17 * f11);
        this.f33317y = (((f14 * f11) + (f16 * f13)) + (f17 * f10)) - (f15 * f12);
        this.f33318z = (((f14 * f12) + (f17 * f13)) + (f15 * f11)) - (f16 * f10);
        this.f33315w = (((f14 * f13) - (f15 * f10)) - (f16 * f11)) - (f17 * f12);
        return this;
    }

    public Quaternion mulLeft(float f10, float f11, float f12, float f13) {
        float f14 = this.f33316x;
        float f15 = this.f33315w;
        float f16 = this.f33318z;
        float f17 = this.f33317y;
        this.f33316x = (((f13 * f14) + (f10 * f15)) + (f11 * f16)) - (f12 * f17);
        this.f33317y = (((f13 * f17) + (f11 * f15)) + (f12 * f14)) - (f10 * f16);
        this.f33318z = (((f13 * f16) + (f12 * f15)) + (f10 * f17)) - (f11 * f14);
        this.f33315w = (((f13 * f15) - (f10 * f14)) - (f11 * f17)) - (f12 * f16);
        return this;
    }

    public Quaternion set(Vector3 vector3, float f10) {
        return setFromAxis(vector3.f33323x, vector3.f33324y, vector3.f33325z, f10);
    }

    public Quaternion(Vector3 vector3, float f10) {
        set(vector3, f10);
    }

    public Quaternion slerp(Quaternion[] quaternionArr) {
        float length = 1.0f / quaternionArr.length;
        set(quaternionArr[0]).exp(length);
        for (int i10 = 1; i10 < quaternionArr.length; i10++) {
            mul(tmp1.set(quaternionArr[i10]).exp(length));
        }
        nor();
        return this;
    }

    public Quaternion mul(float f10) {
        this.f33316x *= f10;
        this.f33317y *= f10;
        this.f33318z *= f10;
        this.f33315w *= f10;
        return this;
    }

    public Quaternion slerp(Quaternion[] quaternionArr, float[] fArr) {
        set(quaternionArr[0]).exp(fArr[0]);
        for (int i10 = 1; i10 < quaternionArr.length; i10++) {
            mul(tmp1.set(quaternionArr[i10]).exp(fArr[i10]));
        }
        nor();
        return this;
    }
}
