package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.ironsource.U3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Matrix3 implements Serializable {
    public static final int M00 = 0;
    public static final int M01 = 3;
    public static final int M02 = 6;
    public static final int M10 = 1;
    public static final int M11 = 4;
    public static final int M12 = 7;
    public static final int M20 = 2;
    public static final int M21 = 5;
    public static final int M22 = 8;
    private static final long serialVersionUID = 7907569533774959788L;
    private float[] tmp;
    public float[] val;

    public Matrix3() {
        this.val = new float[9];
        float[] fArr = new float[9];
        this.tmp = fArr;
        fArr[8] = 1.0f;
        idt();
    }

    public float det() {
        float[] fArr = this.val;
        float f10 = fArr[0];
        float f11 = fArr[4];
        float f12 = fArr[8];
        float f13 = fArr[3];
        float f14 = fArr[7];
        float f15 = fArr[2];
        float f16 = (f10 * f11 * f12) + (f13 * f14 * f15);
        float f17 = fArr[6];
        float f18 = fArr[1];
        float f19 = fArr[5];
        return (((f16 + ((f17 * f18) * f19)) - ((f10 * f14) * f19)) - ((f13 * f18) * f12)) - ((f17 * f11) * f15);
    }

    public float getRotation() {
        float[] fArr = this.val;
        return ((float) Math.atan2(fArr[1], fArr[0])) * 57.295776f;
    }

    public float getRotationRad() {
        float[] fArr = this.val;
        return (float) Math.atan2(fArr[1], fArr[0]);
    }

    public Vector2 getScale(Vector2 vector2) {
        float[] fArr = this.val;
        float f10 = fArr[0];
        float f11 = fArr[3];
        vector2.f33321x = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        float f12 = fArr[1];
        float f13 = fArr[4];
        vector2.f33322y = (float) Math.sqrt((f12 * f12) + (f13 * f13));
        return vector2;
    }

    public Vector2 getTranslation(Vector2 vector2) {
        float[] fArr = this.val;
        vector2.f33321x = fArr[6];
        vector2.f33322y = fArr[7];
        return vector2;
    }

    public float[] getValues() {
        return this.val;
    }

    public Matrix3 idt() {
        float[] fArr = this.val;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 inv() {
        float fDet = det();
        if (fDet == 0.0f) {
            throw new GdxRuntimeException("Can't invert a singular matrix");
        }
        float f10 = 1.0f / fDet;
        float[] fArr = this.val;
        float f11 = fArr[4];
        float f12 = fArr[8];
        float f13 = fArr[5];
        float f14 = fArr[7];
        float f15 = (f11 * f12) - (f13 * f14);
        float f16 = fArr[2];
        float f17 = fArr[1];
        float f18 = (f16 * f14) - (f17 * f12);
        float f19 = (f17 * f13) - (f16 * f11);
        float f20 = fArr[6];
        float f21 = fArr[3];
        float f22 = (f13 * f20) - (f21 * f12);
        float f23 = fArr[0];
        float f24 = (f12 * f23) - (f16 * f20);
        float f25 = (f16 * f21) - (f13 * f23);
        float f26 = (f21 * f14) - (f11 * f20);
        fArr[0] = f15 * f10;
        fArr[1] = f18 * f10;
        fArr[2] = f19 * f10;
        fArr[3] = f22 * f10;
        fArr[4] = f24 * f10;
        fArr[5] = f25 * f10;
        fArr[6] = f26 * f10;
        fArr[7] = ((f20 * f17) - (f14 * f23)) * f10;
        fArr[8] = f10 * ((f23 * f11) - (f17 * f21));
        return this;
    }

    public Matrix3 mul(Matrix3 matrix3) {
        float[] fArr = this.val;
        float f10 = fArr[0];
        float[] fArr2 = matrix3.val;
        float f11 = fArr2[0];
        float f12 = fArr[3];
        float f13 = fArr2[1];
        float f14 = fArr[6];
        float f15 = fArr2[2];
        float f16 = (f10 * f11) + (f12 * f13) + (f14 * f15);
        float f17 = fArr2[3];
        float f18 = fArr2[4];
        float f19 = fArr2[5];
        float f20 = (f10 * f17) + (f12 * f18) + (f14 * f19);
        float f21 = fArr2[6];
        float f22 = fArr2[7];
        float f23 = fArr2[8];
        float f24 = (f10 * f21) + (f12 * f22) + (f14 * f23);
        float f25 = fArr[1];
        float f26 = fArr[4];
        float f27 = fArr[7];
        float f28 = (f25 * f11) + (f26 * f13) + (f27 * f15);
        float f29 = (f25 * f17) + (f26 * f18) + (f27 * f19);
        float f30 = (f25 * f21) + (f26 * f22) + (f27 * f23);
        float f31 = fArr[2];
        float f32 = fArr[5];
        float f33 = (f11 * f31) + (f13 * f32);
        float f34 = fArr[8];
        fArr[0] = f16;
        fArr[1] = f28;
        fArr[2] = f33 + (f15 * f34);
        fArr[3] = f20;
        fArr[4] = f29;
        fArr[5] = (f17 * f31) + (f18 * f32) + (f19 * f34);
        fArr[6] = f24;
        fArr[7] = f30;
        fArr[8] = (f31 * f21) + (f32 * f22) + (f34 * f23);
        return this;
    }

    public Matrix3 mulLeft(Matrix3 matrix3) {
        float[] fArr = this.val;
        float[] fArr2 = matrix3.val;
        float f10 = fArr2[0];
        float f11 = fArr[0];
        float f12 = fArr2[3];
        float f13 = fArr[1];
        float f14 = fArr2[6];
        float f15 = fArr[2];
        float f16 = (f10 * f11) + (f12 * f13) + (f14 * f15);
        float f17 = fArr[3];
        float f18 = fArr[4];
        float f19 = fArr[5];
        float f20 = (f10 * f17) + (f12 * f18) + (f14 * f19);
        float f21 = fArr[6];
        float f22 = fArr[7];
        float f23 = fArr[8];
        float f24 = (f10 * f21) + (f12 * f22) + (f14 * f23);
        float f25 = fArr2[1];
        float f26 = fArr2[4];
        float f27 = fArr2[7];
        float f28 = (f25 * f11) + (f26 * f13) + (f27 * f15);
        float f29 = (f25 * f17) + (f26 * f18) + (f27 * f19);
        float f30 = (f25 * f21) + (f26 * f22) + (f27 * f23);
        float f31 = fArr2[2];
        float f32 = fArr2[5];
        float f33 = fArr2[8];
        fArr[0] = f16;
        fArr[1] = f28;
        fArr[2] = (f11 * f31) + (f13 * f32) + (f15 * f33);
        fArr[3] = f20;
        fArr[4] = f29;
        fArr[5] = (f17 * f31) + (f18 * f32) + (f19 * f33);
        fArr[6] = f24;
        fArr[7] = f30;
        fArr[8] = (f31 * f21) + (f32 * f22) + (f33 * f23);
        return this;
    }

    public Matrix3 rotate(float f10) {
        return rotateRad(f10 * 0.017453292f);
    }

    public Matrix3 rotateRad(float f10) {
        if (f10 == 0.0f) {
            return this;
        }
        double d10 = f10;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float[] fArr = this.tmp;
        fArr[0] = fCos;
        fArr[1] = fSin;
        fArr[3] = -fSin;
        fArr[4] = fCos;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3 scale(float f10, float f11) {
        float[] fArr = this.tmp;
        fArr[0] = f10;
        fArr[1] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = f11;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3 scl(float f10) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * f10;
        fArr[4] = fArr[4] * f10;
        return this;
    }

    public Matrix3 set(Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        float[] fArr2 = this.val;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        return this;
    }

    public Matrix3 setToRotation(float f10) {
        return setToRotationRad(f10 * 0.017453292f);
    }

    public Matrix3 setToRotationRad(float f10) {
        double d10 = f10;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float[] fArr = this.val;
        fArr[0] = fCos;
        fArr[1] = fSin;
        fArr[2] = 0.0f;
        fArr[3] = -fSin;
        fArr[4] = fCos;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 setToScaling(float f10, float f11) {
        float[] fArr = this.val;
        fArr[0] = f10;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = f11;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 setToTranslation(float f10, float f11) {
        float[] fArr = this.val;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[5] = 0.0f;
        fArr[6] = f10;
        fArr[7] = f11;
        fArr[8] = 1.0f;
        return this;
    }

    public String toString() {
        float[] fArr = this.val;
        return U3.j.f49341d + fArr[0] + "|" + fArr[3] + "|" + fArr[6] + "]\n[" + fArr[1] + "|" + fArr[4] + "|" + fArr[7] + "]\n[" + fArr[2] + "|" + fArr[5] + "|" + fArr[8] + U3.j.f49343e;
    }

    public Matrix3 translate(float f10, float f11) {
        float[] fArr = this.tmp;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[6] = f10;
        fArr[7] = f11;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3 transpose() {
        float[] fArr = this.val;
        float f10 = fArr[1];
        float f11 = fArr[2];
        float f12 = fArr[3];
        float f13 = fArr[5];
        float f14 = fArr[6];
        float f15 = fArr[7];
        fArr[3] = f10;
        fArr[6] = f11;
        fArr[1] = f12;
        fArr[7] = f13;
        fArr[2] = f14;
        fArr[5] = f15;
        return this;
    }

    public Matrix3 trn(Vector2 vector2) {
        float[] fArr = this.val;
        fArr[6] = fArr[6] + vector2.f33321x;
        fArr[7] = fArr[7] + vector2.f33322y;
        return this;
    }

    public Matrix3 set(Affine2 affine2) {
        float[] fArr = this.val;
        fArr[0] = affine2.m00;
        fArr[1] = affine2.m10;
        fArr[2] = 0.0f;
        fArr[3] = affine2.m01;
        fArr[4] = affine2.m11;
        fArr[5] = 0.0f;
        fArr[6] = affine2.m02;
        fArr[7] = affine2.m12;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 setToRotation(Vector3 vector3, float f10) {
        return setToRotation(vector3, f.h(f10), f.y(f10));
    }

    public Matrix3 scl(Vector2 vector2) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * vector2.f33321x;
        fArr[4] = fArr[4] * vector2.f33322y;
        return this;
    }

    public Matrix3 setToRotation(Vector3 vector3, float f10, float f11) {
        float[] fArr = this.val;
        float f12 = 1.0f - f10;
        float f13 = vector3.f33323x;
        fArr[0] = (f12 * f13 * f13) + f10;
        float f14 = vector3.f33324y;
        float f15 = vector3.f33325z;
        fArr[3] = ((f12 * f13) * f14) - (f15 * f11);
        fArr[6] = (f12 * f15 * f13) + (f14 * f11);
        fArr[1] = (f12 * f13 * f14) + (f15 * f11);
        fArr[4] = (f12 * f14 * f14) + f10;
        fArr[7] = ((f12 * f14) * f15) - (f13 * f11);
        fArr[2] = ((f12 * f15) * f13) - (f14 * f11);
        fArr[5] = (f14 * f12 * f15) + (f13 * f11);
        fArr[8] = (f12 * f15 * f15) + f10;
        return this;
    }

    public Matrix3 trn(float f10, float f11) {
        float[] fArr = this.val;
        fArr[6] = fArr[6] + f10;
        fArr[7] = fArr[7] + f11;
        return this;
    }

    public Matrix3 scl(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * vector3.f33323x;
        fArr[4] = fArr[4] * vector3.f33324y;
        return this;
    }

    public Matrix3 trn(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[6] = fArr[6] + vector3.f33323x;
        fArr[7] = fArr[7] + vector3.f33324y;
        return this;
    }

    public Matrix3(Matrix3 matrix3) {
        this.val = new float[9];
        float[] fArr = new float[9];
        this.tmp = fArr;
        fArr[8] = 1.0f;
        set(matrix3);
    }

    public Matrix3 scale(Vector2 vector2) {
        float[] fArr = this.tmp;
        fArr[0] = vector2.f33321x;
        fArr[1] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = vector2.f33322y;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3 translate(Vector2 vector2) {
        float[] fArr = this.tmp;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[6] = vector2.f33321x;
        fArr[7] = vector2.f33322y;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3(float[] fArr) {
        this.val = new float[9];
        float[] fArr2 = new float[9];
        this.tmp = fArr2;
        fArr2[8] = 1.0f;
        set(fArr);
    }

    public Matrix3 setToScaling(Vector2 vector2) {
        float[] fArr = this.val;
        fArr[0] = vector2.f33321x;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = vector2.f33322y;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 setToTranslation(Vector2 vector2) {
        float[] fArr = this.val;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[5] = 0.0f;
        fArr[6] = vector2.f33321x;
        fArr[7] = vector2.f33322y;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 set(Matrix4 matrix4) {
        float[] fArr = this.val;
        float[] fArr2 = matrix4.val;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = fArr2[4];
        fArr[4] = fArr2[5];
        fArr[5] = fArr2[6];
        fArr[6] = fArr2[8];
        fArr[7] = fArr2[9];
        fArr[8] = fArr2[10];
        return this;
    }

    private static void mul(float[] fArr, float[] fArr2) {
        float f10 = fArr[0];
        float f11 = fArr2[0];
        float f12 = fArr[3];
        float f13 = fArr2[1];
        float f14 = fArr[6];
        float f15 = fArr2[2];
        float f16 = (f10 * f11) + (f12 * f13) + (f14 * f15);
        float f17 = fArr2[3];
        float f18 = fArr2[4];
        float f19 = fArr2[5];
        float f20 = (f10 * f17) + (f12 * f18) + (f14 * f19);
        float f21 = fArr2[6];
        float f22 = fArr2[7];
        float f23 = fArr2[8];
        float f24 = (f10 * f21) + (f12 * f22) + (f14 * f23);
        float f25 = fArr[1];
        float f26 = fArr[4];
        float f27 = fArr[7];
        float f28 = (f25 * f11) + (f26 * f13) + (f27 * f15);
        float f29 = (f25 * f17) + (f26 * f18) + (f27 * f19);
        float f30 = (f25 * f21) + (f26 * f22) + (f27 * f23);
        float f31 = fArr[2];
        float f32 = fArr[5];
        float f33 = (f11 * f31) + (f13 * f32);
        float f34 = fArr[8];
        fArr[0] = f16;
        fArr[1] = f28;
        fArr[2] = f33 + (f15 * f34);
        fArr[3] = f20;
        fArr[4] = f29;
        fArr[5] = (f17 * f31) + (f18 * f32) + (f19 * f34);
        fArr[6] = f24;
        fArr[7] = f30;
        fArr[8] = (f31 * f21) + (f32 * f22) + (f34 * f23);
    }

    public Matrix3 set(float[] fArr) {
        float[] fArr2 = this.val;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        return this;
    }
}
