package com.badlogic.gdx.math;

import com.ironsource.U3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Matrix4 implements Serializable {
    public static final int M00 = 0;
    public static final int M01 = 4;
    public static final int M02 = 8;
    public static final int M03 = 12;
    public static final int M10 = 1;
    public static final int M11 = 5;
    public static final int M12 = 9;
    public static final int M13 = 13;
    public static final int M20 = 2;
    public static final int M21 = 6;
    public static final int M22 = 10;
    public static final int M23 = 14;
    public static final int M30 = 3;
    public static final int M31 = 7;
    public static final int M32 = 11;
    public static final int M33 = 15;
    private static final long serialVersionUID = -2717655254359579617L;
    public final float[] val;
    static final Quaternion quat = new Quaternion();
    static final Quaternion quat2 = new Quaternion();
    static final Vector3 l_vez = new Vector3();
    static final Vector3 l_vex = new Vector3();
    static final Vector3 l_vey = new Vector3();
    static final Vector3 tmpVec = new Vector3();
    static final Matrix4 tmpMat = new Matrix4();
    static final Vector3 right = new Vector3();
    static final Vector3 tmpForward = new Vector3();
    static final Vector3 tmpUp = new Vector3();

    public Matrix4() {
        float[] fArr = new float[16];
        this.val = fArr;
        fArr[0] = 1.0f;
        fArr[5] = 1.0f;
        fArr[10] = 1.0f;
        fArr[15] = 1.0f;
    }

    public static void mulVec(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = fArr[0] * f10;
        float f12 = fArr2[1];
        float f13 = f11 + (fArr[4] * f12);
        float f14 = fArr2[2];
        float f15 = f13 + (fArr[8] * f14) + fArr[12];
        float f16 = (fArr[1] * f10) + (fArr[5] * f12) + (fArr[9] * f14) + fArr[13];
        float f17 = (f10 * fArr[2]) + (f12 * fArr[6]) + (f14 * fArr[10]) + fArr[14];
        fArr2[0] = f15;
        fArr2[1] = f16;
        fArr2[2] = f17;
    }

    public static native void mulVec(float[] fArr, float[] fArr2, int i10, int i11, int i12);

    public static void prj(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = fArr[3] * f10;
        float f12 = fArr2[1];
        float f13 = f11 + (fArr[7] * f12);
        float f14 = fArr2[2];
        float f15 = 1.0f / ((f13 + (fArr[11] * f14)) + fArr[15]);
        float f16 = ((fArr[0] * f10) + (fArr[4] * f12) + (fArr[8] * f14) + fArr[12]) * f15;
        float f17 = ((fArr[1] * f10) + (fArr[5] * f12) + (fArr[9] * f14) + fArr[13]) * f15;
        float f18 = ((f10 * fArr[2]) + (f12 * fArr[6]) + (f14 * fArr[10]) + fArr[14]) * f15;
        fArr2[0] = f16;
        fArr2[1] = f17;
        fArr2[2] = f18;
    }

    public static native void prj(float[] fArr, float[] fArr2, int i10, int i11, int i12);

    public static void rot(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = fArr[0] * f10;
        float f12 = fArr2[1];
        float f13 = f11 + (fArr[4] * f12);
        float f14 = fArr2[2];
        float f15 = f13 + (fArr[8] * f14);
        float f16 = (fArr[1] * f10) + (fArr[5] * f12) + (fArr[9] * f14);
        float f17 = (f10 * fArr[2]) + (f12 * fArr[6]) + (f14 * fArr[10]);
        fArr2[0] = f15;
        fArr2[1] = f16;
        fArr2[2] = f17;
    }

    public static native void rot(float[] fArr, float[] fArr2, int i10, int i11, int i12);

    public Matrix4 avg(Matrix4 matrix4, float f10) {
        Vector3 vector3 = tmpVec;
        getScale(vector3);
        Vector3 vector4 = tmpForward;
        matrix4.getScale(vector4);
        Quaternion quaternion = quat;
        getRotation(quaternion);
        Quaternion quaternion2 = quat2;
        matrix4.getRotation(quaternion2);
        Vector3 vector5 = tmpUp;
        getTranslation(vector5);
        Vector3 vector6 = right;
        matrix4.getTranslation(vector6);
        Vector3 vector3Scl = vector3.m175scl(f10);
        float f11 = 1.0f - f10;
        setToScaling(vector3Scl.add(vector4.m175scl(f11)));
        rotate(quaternion.slerp(quaternion2, f11));
        setTranslation(vector5.m175scl(f10).add(vector6.m175scl(f11)));
        return this;
    }

    public Matrix4 cpy() {
        return new Matrix4(this);
    }

    public float det() {
        float[] fArr = this.val;
        float f10 = fArr[3];
        float f11 = fArr[6];
        float f12 = fArr[9];
        float f13 = fArr[12];
        float f14 = fArr[2];
        float f15 = fArr[7];
        float f16 = fArr[5];
        float f17 = fArr[10];
        float f18 = fArr[1];
        float f19 = fArr[11];
        float f20 = fArr[8];
        float f21 = fArr[13];
        float f22 = (((((((((f10 * f11) * f12) * f13) - (((f14 * f15) * f12) * f13)) - (((f10 * f16) * f17) * f13)) + (((f18 * f15) * f17) * f13)) + (((f14 * f16) * f19) * f13)) - (((f18 * f11) * f19) * f13)) - (((f10 * f11) * f20) * f21)) + (f14 * f15 * f20 * f21);
        float f23 = fArr[4];
        float f24 = fArr[0];
        float f25 = (((f22 + (((f10 * f23) * f17) * f21)) - (((f24 * f15) * f17) * f21)) - (((f14 * f23) * f19) * f21)) + (f24 * f11 * f19 * f21);
        float f26 = fArr[14];
        float f27 = fArr[15];
        return (((((((((((f25 + (((f10 * f16) * f20) * f26)) - (((f18 * f15) * f20) * f26)) - (((f10 * f23) * f12) * f26)) + (((f15 * f24) * f12) * f26)) + (((f18 * f23) * f19) * f26)) - (((f24 * f16) * f19) * f26)) - (((f14 * f16) * f20) * f27)) + (((f18 * f11) * f20) * f27)) + (((f14 * f23) * f12) * f27)) - (((f11 * f24) * f12) * f27)) - (((f18 * f23) * f17) * f27)) + (f24 * f16 * f17 * f27);
    }

    public float det3x3() {
        float[] fArr = this.val;
        float f10 = fArr[0];
        float f11 = fArr[5];
        float f12 = fArr[10];
        float f13 = fArr[4];
        float f14 = fArr[9];
        float f15 = fArr[2];
        float f16 = (f10 * f11 * f12) + (f13 * f14 * f15);
        float f17 = fArr[8];
        float f18 = fArr[1];
        float f19 = fArr[6];
        return (((f16 + ((f17 * f18) * f19)) - ((f10 * f14) * f19)) - ((f13 * f18) * f12)) - ((f17 * f11) * f15);
    }

    public void extract4x3Matrix(float[] fArr) {
        float[] fArr2 = this.val;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = fArr2[4];
        fArr[4] = fArr2[5];
        fArr[5] = fArr2[6];
        fArr[6] = fArr2[8];
        fArr[7] = fArr2[9];
        fArr[8] = fArr2[10];
        fArr[9] = fArr2[12];
        fArr[10] = fArr2[13];
        fArr[11] = fArr2[14];
    }

    public Quaternion getRotation(Quaternion quaternion, boolean z10) {
        return quaternion.setFromMatrix(z10, this);
    }

    public Vector3 getScale(Vector3 vector3) {
        return vector3.set(getScaleX(), getScaleY(), getScaleZ());
    }

    public float getScaleX() {
        return (f.l(this.val[4]) && f.l(this.val[8])) ? Math.abs(this.val[0]) : (float) Math.sqrt(getScaleXSquared());
    }

    public float getScaleXSquared() {
        float[] fArr = this.val;
        float f10 = fArr[0];
        float f11 = fArr[4];
        float f12 = fArr[8];
        return (f10 * f10) + (f11 * f11) + (f12 * f12);
    }

    public float getScaleY() {
        return (f.l(this.val[1]) && f.l(this.val[9])) ? Math.abs(this.val[5]) : (float) Math.sqrt(getScaleYSquared());
    }

    public float getScaleYSquared() {
        float[] fArr = this.val;
        float f10 = fArr[1];
        float f11 = fArr[5];
        float f12 = fArr[9];
        return (f10 * f10) + (f11 * f11) + (f12 * f12);
    }

    public float getScaleZ() {
        return (f.l(this.val[2]) && f.l(this.val[6])) ? Math.abs(this.val[10]) : (float) Math.sqrt(getScaleZSquared());
    }

    public float getScaleZSquared() {
        float[] fArr = this.val;
        float f10 = fArr[2];
        float f11 = fArr[6];
        float f12 = fArr[10];
        return (f10 * f10) + (f11 * f11) + (f12 * f12);
    }

    public Vector3 getTranslation(Vector3 vector3) {
        float[] fArr = this.val;
        vector3.f33323x = fArr[12];
        vector3.f33324y = fArr[13];
        vector3.f33325z = fArr[14];
        return vector3;
    }

    public float[] getValues() {
        return this.val;
    }

    public boolean hasRotationOrScaling() {
        return (f.i(this.val[0], 1.0f) && f.i(this.val[5], 1.0f) && f.i(this.val[10], 1.0f) && f.l(this.val[4]) && f.l(this.val[8]) && f.l(this.val[1]) && f.l(this.val[9]) && f.l(this.val[2]) && f.l(this.val[6])) ? false : true;
    }

    public Matrix4 idt() {
        float[] fArr = this.val;
        fArr[0] = 1.0f;
        fArr[4] = 0.0f;
        fArr[8] = 0.0f;
        fArr[12] = 0.0f;
        fArr[1] = 0.0f;
        fArr[5] = 1.0f;
        fArr[9] = 0.0f;
        fArr[13] = 0.0f;
        fArr[2] = 0.0f;
        fArr[6] = 0.0f;
        fArr[10] = 1.0f;
        fArr[14] = 0.0f;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 inv() {
        float[] fArr = this.val;
        float f10 = fArr[3];
        float f11 = fArr[6];
        float f12 = fArr[9];
        float f13 = fArr[12];
        float f14 = fArr[2];
        float f15 = fArr[7];
        float f16 = fArr[5];
        float f17 = fArr[10];
        float f18 = fArr[1];
        float f19 = fArr[11];
        float f20 = fArr[8];
        float f21 = fArr[13];
        float f22 = fArr[4];
        float f23 = fArr[0];
        float f24 = fArr[14];
        float f25 = fArr[15];
        float f26 = (((((((((((((((((((((((((f10 * f11) * f12) * f13) - (((f14 * f15) * f12) * f13)) - (((f10 * f16) * f17) * f13)) + (((f18 * f15) * f17) * f13)) + (((f14 * f16) * f19) * f13)) - (((f18 * f11) * f19) * f13)) - (((f10 * f11) * f20) * f21)) + (((f14 * f15) * f20) * f21)) + (((f10 * f22) * f17) * f21)) - (((f23 * f15) * f17) * f21)) - (((f14 * f22) * f19) * f21)) + (((f23 * f11) * f19) * f21)) + (((f10 * f16) * f20) * f24)) - (((f18 * f15) * f20) * f24)) - (((f10 * f22) * f12) * f24)) + (((f23 * f15) * f12) * f24)) + (((f18 * f22) * f19) * f24)) - (((f23 * f16) * f19) * f24)) - (((f14 * f16) * f20) * f25)) + (((f18 * f11) * f20) * f25)) + (((f14 * f22) * f12) * f25)) - (((f23 * f11) * f12) * f25)) - (((f18 * f22) * f17) * f25)) + (f23 * f16 * f17 * f25);
        if (f26 == 0.0f) {
            throw new RuntimeException("non-invertible matrix");
        }
        float f27 = ((((((f12 * f24) * f15) - ((f21 * f17) * f15)) + ((f21 * f11) * f19)) - ((f16 * f24) * f19)) - ((f12 * f11) * f25)) + (f16 * f17 * f25);
        float f28 = ((((((f13 * f17) * f15) - ((f20 * f24) * f15)) - ((f13 * f11) * f19)) + ((f22 * f24) * f19)) + ((f20 * f11) * f25)) - ((f22 * f17) * f25);
        float f29 = ((((((f20 * f21) * f15) - ((f13 * f12) * f15)) + ((f13 * f16) * f19)) - ((f22 * f21) * f19)) - ((f20 * f16) * f25)) + (f22 * f12 * f25);
        float f30 = ((((((f13 * f12) * f11) - ((f20 * f21) * f11)) - ((f13 * f16) * f17)) + ((f22 * f21) * f17)) + ((f20 * f16) * f24)) - ((f22 * f12) * f24);
        float f31 = ((((((f21 * f17) * f10) - ((f12 * f24) * f10)) - ((f21 * f14) * f19)) + ((f18 * f24) * f19)) + ((f12 * f14) * f25)) - ((f18 * f17) * f25);
        float f32 = ((((((f20 * f24) * f10) - ((f13 * f17) * f10)) + ((f13 * f14) * f19)) - ((f23 * f24) * f19)) - ((f20 * f14) * f25)) + (f23 * f17 * f25);
        float f33 = ((((((f13 * f12) * f10) - ((f20 * f21) * f10)) - ((f13 * f18) * f19)) + ((f23 * f21) * f19)) + ((f20 * f18) * f25)) - ((f23 * f12) * f25);
        float f34 = ((((((f20 * f21) * f14) - ((f13 * f12) * f14)) + ((f13 * f18) * f17)) - ((f23 * f21) * f17)) - ((f20 * f18) * f24)) + (f23 * f12 * f24);
        float f35 = ((((((f16 * f24) * f10) - ((f21 * f11) * f10)) + ((f21 * f14) * f15)) - ((f18 * f24) * f15)) - ((f16 * f14) * f25)) + (f18 * f11 * f25);
        float f36 = ((((((f13 * f11) * f10) - ((f22 * f24) * f10)) - ((f13 * f14) * f15)) + ((f23 * f24) * f15)) + ((f22 * f14) * f25)) - ((f23 * f11) * f25);
        float f37 = ((((((f22 * f21) * f10) - ((f13 * f16) * f10)) + ((f13 * f18) * f15)) - ((f23 * f21) * f15)) - ((f22 * f18) * f25)) + (f23 * f16 * f25);
        float f38 = ((((((f13 * f16) * f14) - ((f22 * f21) * f14)) - ((f13 * f18) * f11)) + ((f21 * f23) * f11)) + ((f22 * f18) * f24)) - ((f23 * f16) * f24);
        float f39 = ((((((f12 * f11) * f10) - ((f16 * f17) * f10)) - ((f12 * f14) * f15)) + ((f18 * f17) * f15)) + ((f16 * f14) * f19)) - ((f18 * f11) * f19);
        float f40 = ((((((f22 * f17) * f10) - ((f20 * f11) * f10)) + ((f20 * f14) * f15)) - ((f23 * f17) * f15)) - ((f22 * f14) * f19)) + (f23 * f11 * f19);
        float f41 = ((((((f20 * f16) * f10) - ((f22 * f12) * f10)) - ((f20 * f18) * f15)) + ((f23 * f12) * f15)) + ((f22 * f18) * f19)) - ((f23 * f16) * f19);
        float f42 = ((((((f22 * f12) * f14) - ((f20 * f16) * f14)) + ((f20 * f18) * f11)) - ((f12 * f23) * f11)) - ((f22 * f18) * f17)) + (f23 * f16 * f17);
        float f43 = 1.0f / f26;
        fArr[0] = f27 * f43;
        fArr[1] = f31 * f43;
        fArr[2] = f35 * f43;
        fArr[3] = f39 * f43;
        fArr[4] = f28 * f43;
        fArr[5] = f32 * f43;
        fArr[6] = f36 * f43;
        fArr[7] = f40 * f43;
        fArr[8] = f29 * f43;
        fArr[9] = f33 * f43;
        fArr[10] = f37 * f43;
        fArr[11] = f41 * f43;
        fArr[12] = f30 * f43;
        fArr[13] = f34 * f43;
        fArr[14] = f38 * f43;
        fArr[15] = f42 * f43;
        return this;
    }

    public Matrix4 lerp(Matrix4 matrix4, float f10) {
        for (int i10 = 0; i10 < 16; i10++) {
            float[] fArr = this.val;
            fArr[i10] = (fArr[i10] * (1.0f - f10)) + (matrix4.val[i10] * f10);
        }
        return this;
    }

    public Matrix4 mul(Matrix4 matrix4) {
        mul(this.val, matrix4.val);
        return this;
    }

    public Matrix4 mulLeft(Matrix4 matrix4) {
        Matrix4 matrix5 = tmpMat;
        matrix5.set(matrix4);
        mul(matrix5.val, this.val);
        return set(matrix5);
    }

    public Matrix4 rotate(Vector3 vector3, float f10) {
        if (f10 == 0.0f) {
            return this;
        }
        Quaternion quaternion = quat;
        quaternion.set(vector3, f10);
        return rotate(quaternion);
    }

    public Matrix4 rotateRad(Vector3 vector3, float f10) {
        if (f10 == 0.0f) {
            return this;
        }
        Quaternion quaternion = quat;
        quaternion.setFromAxisRad(vector3, f10);
        return rotate(quaternion);
    }

    public Matrix4 rotateTowardDirection(Vector3 vector3, Vector3 vector4) {
        Vector3 vector5 = l_vez;
        vector5.set(vector3).m174nor();
        Vector3 vector6 = l_vex;
        vector6.set(vector3).crs(vector4).m174nor();
        Vector3 vector7 = l_vey;
        vector7.set(vector6).crs(vector5).m174nor();
        float[] fArr = this.val;
        float f10 = fArr[0];
        float f11 = vector6.f33323x;
        float f12 = fArr[4];
        float f13 = vector6.f33324y;
        float f14 = fArr[8];
        float f15 = vector6.f33325z;
        float f16 = (f10 * f11) + (f12 * f13) + (f14 * f15);
        float f17 = vector7.f33323x;
        float f18 = vector7.f33324y;
        float f19 = vector7.f33325z;
        float f20 = (f10 * f17) + (f12 * f18) + (f14 * f19);
        float f21 = vector5.f33323x;
        float f22 = vector5.f33324y;
        float f23 = vector5.f33325z;
        float f24 = (f10 * (-f21)) + (f12 * (-f22)) + (f14 * (-f23));
        float f25 = fArr[1];
        float f26 = fArr[5];
        float f27 = fArr[9];
        float f28 = (f25 * f11) + (f26 * f13) + (f27 * f15);
        float f29 = (f25 * f17) + (f26 * f18) + (f27 * f19);
        float f30 = (f25 * (-f21)) + (f26 * (-f22)) + (f27 * (-f23));
        float f31 = fArr[2];
        float f32 = fArr[6];
        float f33 = fArr[10];
        float f34 = (f31 * f11) + (f32 * f13) + (f33 * f15);
        float f35 = (f31 * f17) + (f32 * f18) + (f33 * f19);
        float f36 = (f31 * (-f21)) + (f32 * (-f22)) + (f33 * (-f23));
        float f37 = fArr[3];
        float f38 = fArr[7];
        float f39 = fArr[11];
        fArr[0] = f16;
        fArr[1] = f28;
        fArr[2] = f34;
        fArr[3] = (f11 * f37) + (f13 * f38) + (f15 * f39);
        fArr[4] = f20;
        fArr[5] = f29;
        fArr[6] = f35;
        fArr[7] = (f17 * f37) + (f18 * f38) + (f19 * f39);
        fArr[8] = f24;
        fArr[9] = f30;
        fArr[10] = f36;
        fArr[11] = (f37 * (-f21)) + (f38 * (-f22)) + (f39 * (-f23));
        return this;
    }

    public Matrix4 rotateTowardTarget(Vector3 vector3, Vector3 vector4) {
        Vector3 vector5 = tmpVec;
        float f10 = vector3.f33323x;
        float[] fArr = this.val;
        vector5.set(f10 - fArr[12], vector3.f33324y - fArr[13], vector3.f33325z - fArr[14]);
        return rotateTowardDirection(vector5, vector4);
    }

    public Matrix4 scale(float f10, float f11, float f12) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * f10;
        fArr[4] = fArr[4] * f11;
        fArr[8] = fArr[8] * f12;
        fArr[1] = fArr[1] * f10;
        fArr[5] = fArr[5] * f11;
        fArr[9] = fArr[9] * f12;
        fArr[2] = fArr[2] * f10;
        fArr[6] = fArr[6] * f11;
        fArr[10] = fArr[10] * f12;
        fArr[3] = fArr[3] * f10;
        fArr[7] = fArr[7] * f11;
        fArr[11] = fArr[11] * f12;
        return this;
    }

    public Matrix4 scl(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * vector3.f33323x;
        fArr[5] = fArr[5] * vector3.f33324y;
        fArr[10] = fArr[10] * vector3.f33325z;
        return this;
    }

    public Matrix4 set(Matrix4 matrix4) {
        return set(matrix4.val);
    }

    public Matrix4 setAsAffine(Affine2 affine2) {
        float[] fArr = this.val;
        fArr[0] = affine2.m00;
        fArr[1] = affine2.m10;
        fArr[4] = affine2.m01;
        fArr[5] = affine2.m11;
        fArr[12] = affine2.m02;
        fArr[13] = affine2.m12;
        return this;
    }

    public Matrix4 setFromEulerAngles(float f10, float f11, float f12) {
        Quaternion quaternion = quat;
        quaternion.setEulerAngles(f10, f11, f12);
        return set(quaternion);
    }

    public Matrix4 setFromEulerAnglesRad(float f10, float f11, float f12) {
        Quaternion quaternion = quat;
        quaternion.setEulerAnglesRad(f10, f11, f12);
        return set(quaternion);
    }

    public Matrix4 setToLookAt(Vector3 vector3, Vector3 vector4) {
        Vector3 vector5 = l_vez;
        vector5.set(vector3).m174nor();
        Vector3 vector6 = l_vex;
        vector6.set(vector3).crs(vector4).m174nor();
        Vector3 vector7 = l_vey;
        vector7.set(vector6).crs(vector5).m174nor();
        idt();
        float[] fArr = this.val;
        fArr[0] = vector6.f33323x;
        fArr[4] = vector6.f33324y;
        fArr[8] = vector6.f33325z;
        fArr[1] = vector7.f33323x;
        fArr[5] = vector7.f33324y;
        fArr[9] = vector7.f33325z;
        fArr[2] = -vector5.f33323x;
        fArr[6] = -vector5.f33324y;
        fArr[10] = -vector5.f33325z;
        return this;
    }

    public Matrix4 setToOrtho(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f11 - f10;
        float f17 = f13 - f12;
        float f18 = f15 - f14;
        float f19 = (-(f11 + f10)) / f16;
        float f20 = (-(f13 + f12)) / f17;
        float[] fArr = this.val;
        fArr[0] = 2.0f / f16;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 2.0f / f17;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = (-2.0f) / f18;
        fArr[11] = 0.0f;
        fArr[12] = f19;
        fArr[13] = f20;
        fArr[14] = (-(f15 + f14)) / f18;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 setToOrtho2D(float f10, float f11, float f12, float f13) {
        setToOrtho(f10, f10 + f12, f11, f11 + f13, 0.0f, 1.0f);
        return this;
    }

    public Matrix4 setToProjection(float f10, float f11, float f12, float f13) {
        idt();
        float fTan = (float) (1.0d / Math.tan((((double) f12) * 0.017453292519943295d) / 2.0d));
        float f14 = f10 - f11;
        float f15 = (f11 + f10) / f14;
        float f16 = ((f11 * 2.0f) * f10) / f14;
        float[] fArr = this.val;
        fArr[0] = fTan / f13;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = fTan;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = f15;
        fArr[11] = -1.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = f16;
        fArr[15] = 0.0f;
        return this;
    }

    public Matrix4 setToRotation(Vector3 vector3, float f10) {
        if (f10 != 0.0f) {
            return set(quat.set(vector3, f10));
        }
        idt();
        return this;
    }

    public Matrix4 setToRotationRad(Vector3 vector3, float f10) {
        if (f10 != 0.0f) {
            return set(quat.setFromAxisRad(vector3, f10));
        }
        idt();
        return this;
    }

    public Matrix4 setToScaling(Vector3 vector3) {
        idt();
        float[] fArr = this.val;
        fArr[0] = vector3.f33323x;
        fArr[5] = vector3.f33324y;
        fArr[10] = vector3.f33325z;
        return this;
    }

    public Matrix4 setToTranslation(Vector3 vector3) {
        idt();
        float[] fArr = this.val;
        fArr[12] = vector3.f33323x;
        fArr[13] = vector3.f33324y;
        fArr[14] = vector3.f33325z;
        return this;
    }

    public Matrix4 setToTranslationAndScaling(Vector3 vector3, Vector3 vector4) {
        idt();
        float[] fArr = this.val;
        fArr[12] = vector3.f33323x;
        fArr[13] = vector3.f33324y;
        fArr[14] = vector3.f33325z;
        fArr[0] = vector4.f33323x;
        fArr[5] = vector4.f33324y;
        fArr[10] = vector4.f33325z;
        return this;
    }

    public Matrix4 setToWorld(Vector3 vector3, Vector3 vector4, Vector3 vector5) {
        Vector3 vector6 = tmpForward;
        vector6.set(vector4).m174nor();
        Vector3 vector7 = right;
        vector7.set(vector6).crs(vector5).m174nor();
        Vector3 vector8 = tmpUp;
        vector8.set(vector7).crs(vector6).m174nor();
        set(vector7, vector8, vector6.m175scl(-1.0f), vector3);
        return this;
    }

    public Matrix4 setTranslation(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[12] = vector3.f33323x;
        fArr[13] = vector3.f33324y;
        fArr[14] = vector3.f33325z;
        return this;
    }

    public Matrix4 toNormalMatrix() {
        float[] fArr = this.val;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        return inv().tra();
    }

    public String toString() {
        return U3.j.f49341d + this.val[0] + "|" + this.val[4] + "|" + this.val[8] + "|" + this.val[12] + "]\n[" + this.val[1] + "|" + this.val[5] + "|" + this.val[9] + "|" + this.val[13] + "]\n[" + this.val[2] + "|" + this.val[6] + "|" + this.val[10] + "|" + this.val[14] + "]\n[" + this.val[3] + "|" + this.val[7] + "|" + this.val[11] + "|" + this.val[15] + "]\n";
    }

    public Matrix4 tra() {
        float[] fArr = this.val;
        float f10 = fArr[4];
        float f11 = fArr[8];
        float f12 = fArr[12];
        float f13 = fArr[9];
        float f14 = fArr[13];
        float f15 = fArr[14];
        fArr[4] = fArr[1];
        fArr[8] = fArr[2];
        fArr[12] = fArr[3];
        fArr[1] = f10;
        fArr[9] = fArr[6];
        fArr[13] = fArr[7];
        fArr[2] = f11;
        fArr[6] = f13;
        fArr[14] = fArr[11];
        fArr[3] = f12;
        fArr[7] = f14;
        fArr[11] = f15;
        return this;
    }

    public Matrix4 translate(Vector3 vector3) {
        return translate(vector3.f33323x, vector3.f33324y, vector3.f33325z);
    }

    public Matrix4 trn(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[12] = fArr[12] + vector3.f33323x;
        fArr[13] = fArr[13] + vector3.f33324y;
        fArr[14] = fArr[14] + vector3.f33325z;
        return this;
    }

    public static float det(float[] fArr) {
        float f10 = fArr[3];
        float f11 = fArr[6];
        float f12 = fArr[9];
        float f13 = fArr[12];
        float f14 = fArr[2];
        float f15 = fArr[7];
        float f16 = fArr[5];
        float f17 = fArr[10];
        float f18 = fArr[1];
        float f19 = fArr[11];
        float f20 = fArr[8];
        float f21 = fArr[13];
        float f22 = (((((((((f10 * f11) * f12) * f13) - (((f14 * f15) * f12) * f13)) - (((f10 * f16) * f17) * f13)) + (((f18 * f15) * f17) * f13)) + (((f14 * f16) * f19) * f13)) - (((f18 * f11) * f19) * f13)) - (((f10 * f11) * f20) * f21)) + (f14 * f15 * f20 * f21);
        float f23 = fArr[4];
        float f24 = fArr[0];
        float f25 = (((f22 + (((f10 * f23) * f17) * f21)) - (((f24 * f15) * f17) * f21)) - (((f14 * f23) * f19) * f21)) + (f24 * f11 * f19 * f21);
        float f26 = fArr[14];
        float f27 = fArr[15];
        return (((((((((((f25 + (((f10 * f16) * f20) * f26)) - (((f18 * f15) * f20) * f26)) - (((f10 * f23) * f12) * f26)) + (((f15 * f24) * f12) * f26)) + (((f18 * f23) * f19) * f26)) - (((f24 * f16) * f19) * f26)) - (((f14 * f16) * f20) * f27)) + (((f18 * f11) * f20) * f27)) + (((f14 * f23) * f12) * f27)) - (((f11 * f24) * f12) * f27)) - (((f18 * f23) * f17) * f27)) + (f24 * f16 * f17 * f27);
    }

    public static void mul(float[] fArr, float[] fArr2) {
        float f10 = fArr[0];
        float f11 = fArr2[0];
        float f12 = fArr[4];
        float f13 = fArr2[1];
        float f14 = fArr[8];
        float f15 = fArr2[2];
        float f16 = fArr[12];
        float f17 = fArr2[3];
        float f18 = (f10 * f11) + (f12 * f13) + (f14 * f15) + (f16 * f17);
        float f19 = fArr2[4];
        float f20 = fArr2[5];
        float f21 = fArr2[6];
        float f22 = fArr2[7];
        float f23 = (f10 * f19) + (f12 * f20) + (f14 * f21) + (f16 * f22);
        float f24 = fArr2[8];
        float f25 = fArr2[9];
        float f26 = fArr2[10];
        float f27 = fArr2[11];
        float f28 = (f10 * f24) + (f12 * f25) + (f14 * f26) + (f16 * f27);
        float f29 = fArr2[12];
        float f30 = fArr2[13];
        float f31 = fArr2[14];
        float f32 = fArr2[15];
        float f33 = (f10 * f29) + (f12 * f30) + (f14 * f31) + (f16 * f32);
        float f34 = fArr[1];
        float f35 = fArr[5];
        float f36 = fArr[9];
        float f37 = fArr[13];
        float f38 = (f34 * f11) + (f35 * f13) + (f36 * f15) + (f37 * f17);
        float f39 = (f34 * f19) + (f35 * f20) + (f36 * f21) + (f37 * f22);
        float f40 = (f34 * f24) + (f35 * f25) + (f36 * f26) + (f37 * f27);
        float f41 = (f34 * f29) + (f35 * f30) + (f36 * f31) + (f37 * f32);
        float f42 = fArr[2];
        float f43 = fArr[6];
        float f44 = fArr[10];
        float f45 = fArr[14];
        float f46 = (f42 * f11) + (f43 * f13) + (f44 * f15) + (f45 * f17);
        float f47 = (f42 * f19) + (f43 * f20) + (f44 * f21) + (f45 * f22);
        float f48 = (f42 * f24) + (f43 * f25) + (f44 * f26) + (f45 * f27);
        float f49 = (f42 * f29) + (f43 * f30) + (f44 * f31) + (f45 * f32);
        float f50 = fArr[3];
        float f51 = fArr[7];
        float f52 = (f11 * f50) + (f13 * f51);
        float f53 = fArr[11];
        float f54 = f52 + (f15 * f53);
        float f55 = fArr[15];
        fArr[0] = f18;
        fArr[1] = f38;
        fArr[2] = f46;
        fArr[3] = f54 + (f17 * f55);
        fArr[4] = f23;
        fArr[5] = f39;
        fArr[6] = f47;
        fArr[7] = (f19 * f50) + (f20 * f51) + (f21 * f53) + (f22 * f55);
        fArr[8] = f28;
        fArr[9] = f40;
        fArr[10] = f48;
        fArr[11] = (f24 * f50) + (f25 * f51) + (f26 * f53) + (f27 * f55);
        fArr[12] = f33;
        fArr[13] = f41;
        fArr[14] = f49;
        fArr[15] = (f50 * f29) + (f51 * f30) + (f53 * f31) + (f55 * f32);
    }

    public Quaternion getRotation(Quaternion quaternion) {
        return quaternion.setFromMatrix(this);
    }

    public Matrix4 set(float[] fArr) {
        float[] fArr2 = this.val;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        return this;
    }

    public Matrix4 setToOrtho2D(float f10, float f11, float f12, float f13, float f14, float f15) {
        setToOrtho(f10, f10 + f12, f11, f11 + f13, f14, f15);
        return this;
    }

    public Matrix4 translate(float f10, float f11, float f12) {
        float[] fArr = this.val;
        fArr[12] = fArr[12] + (fArr[0] * f10) + (fArr[4] * f11) + (fArr[8] * f12);
        fArr[13] = fArr[13] + (fArr[1] * f10) + (fArr[5] * f11) + (fArr[9] * f12);
        fArr[14] = fArr[14] + (fArr[2] * f10) + (fArr[6] * f11) + (fArr[10] * f12);
        fArr[15] = fArr[15] + (fArr[3] * f10) + (fArr[7] * f11) + (fArr[11] * f12);
        return this;
    }

    public Matrix4 rotate(float f10, float f11, float f12, float f13) {
        if (f13 == 0.0f) {
            return this;
        }
        Quaternion quaternion = quat;
        quaternion.setFromAxis(f10, f11, f12, f13);
        return rotate(quaternion);
    }

    public Matrix4 rotateRad(float f10, float f11, float f12, float f13) {
        if (f13 == 0.0f) {
            return this;
        }
        Quaternion quaternion = quat;
        quaternion.setFromAxisRad(f10, f11, f12, f13);
        return rotate(quaternion);
    }

    public Matrix4 set(Quaternion quaternion) {
        return set(quaternion.f33316x, quaternion.f33317y, quaternion.f33318z, quaternion.f33315w);
    }

    public Matrix4 setToRotation(float f10, float f11, float f12, float f13) {
        if (f13 == 0.0f) {
            idt();
            return this;
        }
        return set(quat.setFromAxis(f10, f11, f12, f13));
    }

    public Matrix4 setToRotationRad(float f10, float f11, float f12, float f13) {
        if (f13 == 0.0f) {
            idt();
            return this;
        }
        return set(quat.setFromAxisRad(f10, f11, f12, f13));
    }

    public Matrix4 scl(float f10, float f11, float f12) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * f10;
        fArr[5] = fArr[5] * f11;
        fArr[10] = fArr[10] * f12;
        return this;
    }

    public Matrix4 set(float f10, float f11, float f12, float f13) {
        return set(0.0f, 0.0f, 0.0f, f10, f11, f12, f13);
    }

    public Matrix4 setTranslation(float f10, float f11, float f12) {
        float[] fArr = this.val;
        fArr[12] = f10;
        fArr[13] = f11;
        fArr[14] = f12;
        return this;
    }

    public Matrix4 trn(float f10, float f11, float f12) {
        float[] fArr = this.val;
        fArr[12] = fArr[12] + f10;
        fArr[13] = fArr[13] + f11;
        fArr[14] = fArr[14] + f12;
        return this;
    }

    public Matrix4 rotate(Quaternion quaternion) {
        float f10 = quaternion.f33316x;
        float f11 = quaternion.f33317y;
        float f12 = quaternion.f33318z;
        float f13 = quaternion.f33315w;
        float f14 = f10 * f10;
        float f15 = f10 * f11;
        float f16 = f10 * f12;
        float f17 = f10 * f13;
        float f18 = f11 * f11;
        float f19 = f11 * f12;
        float f20 = f11 * f13;
        float f21 = f12 * f12;
        float f22 = f12 * f13;
        float f23 = 1.0f - ((f18 + f21) * 2.0f);
        float f24 = (f15 - f22) * 2.0f;
        float f25 = (f16 + f20) * 2.0f;
        float f26 = (f15 + f22) * 2.0f;
        float f27 = 1.0f - ((f21 + f14) * 2.0f);
        float f28 = (f19 - f17) * 2.0f;
        float f29 = (f16 - f20) * 2.0f;
        float f30 = (f19 + f17) * 2.0f;
        float f31 = 1.0f - ((f14 + f18) * 2.0f);
        float[] fArr = this.val;
        float f32 = fArr[0];
        float f33 = fArr[4];
        float f34 = fArr[8];
        float f35 = (f32 * f23) + (f33 * f26) + (f34 * f29);
        float f36 = (f32 * f24) + (f33 * f27) + (f34 * f30);
        float f37 = (f32 * f25) + (f33 * f28) + (f34 * f31);
        float f38 = fArr[1];
        float f39 = fArr[5];
        float f40 = fArr[9];
        float f41 = (f38 * f23) + (f39 * f26) + (f40 * f29);
        float f42 = (f38 * f24) + (f39 * f27) + (f40 * f30);
        float f43 = (f38 * f25) + (f39 * f28) + (f40 * f31);
        float f44 = fArr[2];
        float f45 = fArr[6];
        float f46 = fArr[10];
        float f47 = (f44 * f23) + (f45 * f26) + (f46 * f29);
        float f48 = (f44 * f24) + (f45 * f27) + (f46 * f30);
        float f49 = (f44 * f25) + (f45 * f28) + (f46 * f31);
        float f50 = fArr[3];
        float f51 = fArr[7];
        float f52 = fArr[11];
        fArr[0] = f35;
        fArr[1] = f41;
        fArr[2] = f47;
        fArr[3] = (f23 * f50) + (f26 * f51) + (f29 * f52);
        fArr[4] = f36;
        fArr[5] = f42;
        fArr[6] = f48;
        fArr[7] = (f24 * f50) + (f27 * f51) + (f30 * f52);
        fArr[8] = f37;
        fArr[9] = f43;
        fArr[10] = f49;
        fArr[11] = (f50 * f25) + (f51 * f28) + (f52 * f31);
        return this;
    }

    public Matrix4 set(Vector3 vector3, Quaternion quaternion) {
        return set(vector3.f33323x, vector3.f33324y, vector3.f33325z, quaternion.f33316x, quaternion.f33317y, quaternion.f33318z, quaternion.f33315w);
    }

    public Matrix4 setToRotation(Vector3 vector3, Vector3 vector4) {
        return set(quat.setFromCross(vector3, vector4));
    }

    public Matrix4 setToScaling(float f10, float f11, float f12) {
        idt();
        float[] fArr = this.val;
        fArr[0] = f10;
        fArr[5] = f11;
        fArr[10] = f12;
        return this;
    }

    public Matrix4 setToTranslation(float f10, float f11, float f12) {
        idt();
        float[] fArr = this.val;
        fArr[12] = f10;
        fArr[13] = f11;
        fArr[14] = f12;
        return this;
    }

    public Matrix4 set(float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        float f17 = f13 * 2.0f;
        float f18 = f14 * 2.0f;
        float f19 = 2.0f * f15;
        float f20 = f16 * f17;
        float f21 = f16 * f18;
        float f22 = f16 * f19;
        float f23 = f17 * f13;
        float f24 = f13 * f18;
        float f25 = f13 * f19;
        float f26 = f18 * f14;
        float f27 = f14 * f19;
        float f28 = f19 * f15;
        float[] fArr = this.val;
        fArr[0] = 1.0f - (f26 + f28);
        fArr[4] = f24 - f22;
        fArr[8] = f25 + f21;
        fArr[12] = f10;
        fArr[1] = f24 + f22;
        fArr[5] = 1.0f - (f28 + f23);
        fArr[9] = f27 - f20;
        fArr[13] = f11;
        fArr[2] = f25 - f21;
        fArr[6] = f27 + f20;
        fArr[10] = 1.0f - (f23 + f26);
        fArr[14] = f12;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 setToRotation(float f10, float f11, float f12, float f13, float f14, float f15) {
        return set(quat.setFromCross(f10, f11, f12, f13, f14, f15));
    }

    public Matrix4(Matrix4 matrix4) {
        this.val = new float[16];
        set(matrix4);
    }

    public Matrix4 scl(float f10) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * f10;
        fArr[5] = fArr[5] * f10;
        fArr[10] = fArr[10] * f10;
        return this;
    }

    public Matrix4 setAsAffine(Matrix4 matrix4) {
        float[] fArr = this.val;
        float[] fArr2 = matrix4.val;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[4] = fArr2[4];
        fArr[5] = fArr2[5];
        fArr[12] = fArr2[12];
        fArr[13] = fArr2[13];
        return this;
    }

    public Matrix4 setToTranslationAndScaling(float f10, float f11, float f12, float f13, float f14, float f15) {
        idt();
        float[] fArr = this.val;
        fArr[12] = f10;
        fArr[13] = f11;
        fArr[14] = f12;
        fArr[0] = f13;
        fArr[5] = f14;
        fArr[10] = f15;
        return this;
    }

    public Matrix4(float[] fArr) {
        this.val = new float[16];
        set(fArr);
    }

    public Matrix4 avg(Matrix4[] matrix4Arr) {
        float length = 1.0f / matrix4Arr.length;
        Vector3 vector3 = tmpVec;
        Matrix4 matrix4 = matrix4Arr[0];
        Vector3 vector4 = tmpUp;
        vector3.set(matrix4.getScale(vector4).m175scl(length));
        quat.set(matrix4Arr[0].getRotation(quat2).exp(length));
        tmpForward.set(matrix4Arr[0].getTranslation(vector4).m175scl(length));
        for (int i10 = 1; i10 < matrix4Arr.length; i10++) {
            Vector3 vector5 = tmpVec;
            Matrix4 matrix5 = matrix4Arr[i10];
            Vector3 vector6 = tmpUp;
            vector5.add(matrix5.getScale(vector6).m175scl(length));
            quat.mul(matrix4Arr[i10].getRotation(quat2).exp(length));
            tmpForward.add(matrix4Arr[i10].getTranslation(vector6).m175scl(length));
        }
        Quaternion quaternion = quat;
        quaternion.nor();
        setToScaling(tmpVec);
        rotate(quaternion);
        setTranslation(tmpForward);
        return this;
    }

    public Matrix4(Quaternion quaternion) {
        this.val = new float[16];
        set(quaternion);
    }

    public Matrix4 setToLookAt(Vector3 vector3, Vector3 vector4, Vector3 vector5) {
        Vector3 vector6 = tmpVec;
        vector6.set(vector4).sub(vector3);
        setToLookAt(vector6, vector5);
        mul(tmpMat.setToTranslation(-vector3.f33323x, -vector3.f33324y, -vector3.f33325z));
        return this;
    }

    public Matrix4(Vector3 vector3, Quaternion quaternion, Vector3 vector4) {
        this.val = new float[16];
        set(vector3, quaternion, vector4);
    }

    public static boolean inv(float[] fArr) {
        float fDet = det(fArr);
        if (fDet == 0.0f) {
            return false;
        }
        float f10 = fArr[9];
        float f11 = fArr[14];
        float f12 = fArr[7];
        float f13 = fArr[13];
        float f14 = fArr[10];
        float f15 = fArr[6];
        float f16 = fArr[11];
        float f17 = fArr[5];
        float f18 = fArr[15];
        float f19 = ((((((f10 * f11) * f12) - ((f13 * f14) * f12)) + ((f13 * f15) * f16)) - ((f17 * f11) * f16)) - ((f10 * f15) * f18)) + (f17 * f14 * f18);
        float f20 = fArr[12];
        float f21 = fArr[8];
        float f22 = fArr[4];
        float f23 = ((((((f20 * f14) * f12) - ((f21 * f11) * f12)) - ((f20 * f15) * f16)) + ((f22 * f11) * f16)) + ((f21 * f15) * f18)) - ((f22 * f14) * f18);
        float f24 = ((((((f21 * f13) * f12) - ((f20 * f10) * f12)) + ((f20 * f17) * f16)) - ((f22 * f13) * f16)) - ((f21 * f17) * f18)) + (f22 * f10 * f18);
        float f25 = ((((((f20 * f10) * f15) - ((f21 * f13) * f15)) - ((f20 * f17) * f14)) + ((f22 * f13) * f14)) + ((f21 * f17) * f11)) - ((f22 * f10) * f11);
        float f26 = fArr[3];
        float f27 = fArr[2];
        float f28 = fArr[1];
        float f29 = ((((((f13 * f14) * f26) - ((f10 * f11) * f26)) - ((f13 * f27) * f16)) + ((f28 * f11) * f16)) + ((f10 * f27) * f18)) - ((f28 * f14) * f18);
        float f30 = fArr[0];
        float f31 = ((((((f21 * f11) * f26) - ((f20 * f14) * f26)) + ((f20 * f27) * f16)) - ((f30 * f11) * f16)) - ((f21 * f27) * f18)) + (f30 * f14 * f18);
        float f32 = ((((((f20 * f10) * f26) - ((f21 * f13) * f26)) - ((f20 * f28) * f16)) + ((f30 * f13) * f16)) + ((f21 * f28) * f18)) - ((f30 * f10) * f18);
        float f33 = ((((((f21 * f13) * f27) - ((f20 * f10) * f27)) + ((f20 * f28) * f14)) - ((f30 * f13) * f14)) - ((f21 * f28) * f11)) + (f30 * f10 * f11);
        float f34 = ((((((f17 * f11) * f26) - ((f13 * f15) * f26)) + ((f13 * f27) * f12)) - ((f28 * f11) * f12)) - ((f17 * f27) * f18)) + (f28 * f15 * f18);
        float f35 = ((((((f20 * f15) * f26) - ((f22 * f11) * f26)) - ((f20 * f27) * f12)) + ((f30 * f11) * f12)) + ((f22 * f27) * f18)) - ((f30 * f15) * f18);
        float f36 = ((((((f22 * f13) * f26) - ((f20 * f17) * f26)) + ((f20 * f28) * f12)) - ((f30 * f13) * f12)) - ((f22 * f28) * f18)) + (f30 * f17 * f18);
        float f37 = ((((((f20 * f17) * f27) - ((f22 * f13) * f27)) - ((f20 * f28) * f15)) + ((f13 * f30) * f15)) + ((f22 * f28) * f11)) - ((f30 * f17) * f11);
        float f38 = ((((((f10 * f15) * f26) - ((f17 * f14) * f26)) - ((f10 * f27) * f12)) + ((f28 * f14) * f12)) + ((f17 * f27) * f16)) - ((f28 * f15) * f16);
        float f39 = ((((((f22 * f14) * f26) - ((f21 * f15) * f26)) + ((f21 * f27) * f12)) - ((f30 * f14) * f12)) - ((f22 * f27) * f16)) + (f30 * f15 * f16);
        float f40 = ((((((f21 * f17) * f26) - ((f22 * f10) * f26)) - ((f21 * f28) * f12)) + ((f30 * f10) * f12)) + ((f22 * f28) * f16)) - ((f30 * f17) * f16);
        float f41 = ((((((f22 * f10) * f27) - ((f21 * f17) * f27)) + ((f21 * f28) * f15)) - ((f10 * f30) * f15)) - ((f22 * f28) * f14)) + (f30 * f17 * f14);
        float f42 = 1.0f / fDet;
        fArr[0] = f19 * f42;
        fArr[1] = f29 * f42;
        fArr[2] = f34 * f42;
        fArr[3] = f38 * f42;
        fArr[4] = f23 * f42;
        fArr[5] = f31 * f42;
        fArr[6] = f35 * f42;
        fArr[7] = f39 * f42;
        fArr[8] = f24 * f42;
        fArr[9] = f32 * f42;
        fArr[10] = f36 * f42;
        fArr[11] = f40 * f42;
        fArr[12] = f25 * f42;
        fArr[13] = f33 * f42;
        fArr[14] = f37 * f42;
        fArr[15] = f41 * f42;
        return true;
    }

    public Matrix4 setToProjection(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f14 * 2.0f;
        float f17 = f11 - f10;
        float f18 = f13 - f12;
        float f19 = (f11 + f10) / f17;
        float f20 = (f13 + f12) / f18;
        float f21 = f14 - f15;
        float f22 = (f15 + f14) / f21;
        float f23 = ((f15 * 2.0f) * f14) / f21;
        float[] fArr = this.val;
        fArr[0] = f16 / f17;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = f16 / f18;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = f19;
        fArr[9] = f20;
        fArr[10] = f22;
        fArr[11] = -1.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = f23;
        fArr[15] = 0.0f;
        return this;
    }

    public Matrix4 avg(Matrix4[] matrix4Arr, float[] fArr) {
        Vector3 vector3 = tmpVec;
        Matrix4 matrix4 = matrix4Arr[0];
        Vector3 vector4 = tmpUp;
        vector3.set(matrix4.getScale(vector4).m175scl(fArr[0]));
        quat.set(matrix4Arr[0].getRotation(quat2).exp(fArr[0]));
        tmpForward.set(matrix4Arr[0].getTranslation(vector4).m175scl(fArr[0]));
        for (int i10 = 1; i10 < matrix4Arr.length; i10++) {
            Vector3 vector5 = tmpVec;
            Matrix4 matrix5 = matrix4Arr[i10];
            Vector3 vector6 = tmpUp;
            vector5.add(matrix5.getScale(vector6).m175scl(fArr[i10]));
            quat.mul(matrix4Arr[i10].getRotation(quat2).exp(fArr[i10]));
            tmpForward.add(matrix4Arr[i10].getTranslation(vector6).m175scl(fArr[i10]));
        }
        Quaternion quaternion = quat;
        quaternion.nor();
        setToScaling(tmpVec);
        rotate(quaternion);
        setTranslation(tmpForward);
        return this;
    }

    public Matrix4 rotate(Vector3 vector3, Vector3 vector4) {
        return rotate(quat.setFromCross(vector3, vector4));
    }

    public Matrix4 set(Vector3 vector3, Quaternion quaternion, Vector3 vector4) {
        return set(vector3.f33323x, vector3.f33324y, vector3.f33325z, quaternion.f33316x, quaternion.f33317y, quaternion.f33318z, quaternion.f33315w, vector4.f33323x, vector4.f33324y, vector4.f33325z);
    }

    public Matrix4 set(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        float f20 = f13 * 2.0f;
        float f21 = f14 * 2.0f;
        float f22 = 2.0f * f15;
        float f23 = f16 * f20;
        float f24 = f16 * f21;
        float f25 = f16 * f22;
        float f26 = f20 * f13;
        float f27 = f13 * f21;
        float f28 = f13 * f22;
        float f29 = f21 * f14;
        float f30 = f14 * f22;
        float f31 = f22 * f15;
        float[] fArr = this.val;
        fArr[0] = (1.0f - (f29 + f31)) * f17;
        fArr[4] = (f27 - f25) * f18;
        fArr[8] = (f28 + f24) * f19;
        fArr[12] = f10;
        fArr[1] = (f27 + f25) * f17;
        fArr[5] = (1.0f - (f31 + f26)) * f18;
        fArr[9] = (f30 - f23) * f19;
        fArr[13] = f11;
        fArr[2] = f17 * (f28 - f24);
        fArr[6] = f18 * (f30 + f23);
        fArr[10] = (1.0f - (f26 + f29)) * f19;
        fArr[14] = f12;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 set(Vector3 vector3, Vector3 vector4, Vector3 vector5, Vector3 vector6) {
        float[] fArr = this.val;
        fArr[0] = vector3.f33323x;
        fArr[4] = vector3.f33324y;
        fArr[8] = vector3.f33325z;
        fArr[1] = vector4.f33323x;
        fArr[5] = vector4.f33324y;
        fArr[9] = vector4.f33325z;
        fArr[2] = vector5.f33323x;
        fArr[6] = vector5.f33324y;
        fArr[10] = vector5.f33325z;
        fArr[12] = vector6.f33323x;
        fArr[13] = vector6.f33324y;
        fArr[14] = vector6.f33325z;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 set(Matrix3 matrix3) {
        float[] fArr = this.val;
        float[] fArr2 = matrix3.val;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = 0.0f;
        fArr[4] = fArr2[3];
        fArr[5] = fArr2[4];
        fArr[6] = fArr2[5];
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = fArr2[6];
        fArr[13] = fArr2[7];
        fArr[14] = 0.0f;
        fArr[15] = fArr2[8];
        return this;
    }

    public Matrix4 set(Affine2 affine2) {
        float[] fArr = this.val;
        fArr[0] = affine2.m00;
        fArr[1] = affine2.m10;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = affine2.m01;
        fArr[5] = affine2.m11;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = affine2.m02;
        fArr[13] = affine2.m12;
        fArr[14] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }
}
