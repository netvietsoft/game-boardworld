package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.ironsource.U3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class Affine2 implements Serializable {
    private static final long serialVersionUID = 1524569123485049187L;
    public float m00 = 1.0f;
    public float m01 = 0.0f;
    public float m02 = 0.0f;
    public float m10 = 0.0f;
    public float m11 = 1.0f;
    public float m12 = 0.0f;

    public Affine2() {
    }

    public void applyTo(Vector2 vector2) {
        float f10 = vector2.f33321x;
        float f11 = vector2.f33322y;
        vector2.f33321x = (this.m00 * f10) + (this.m01 * f11) + this.m02;
        vector2.f33322y = (this.m10 * f10) + (this.m11 * f11) + this.m12;
    }

    public float det() {
        return (this.m00 * this.m11) - (this.m01 * this.m10);
    }

    public Vector2 getTranslation(Vector2 vector2) {
        vector2.f33321x = this.m02;
        vector2.f33322y = this.m12;
        return vector2;
    }

    public Affine2 idt() {
        this.m00 = 1.0f;
        this.m01 = 0.0f;
        this.m02 = 0.0f;
        this.m10 = 0.0f;
        this.m11 = 1.0f;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 inv() {
        float fDet = det();
        if (fDet == 0.0f) {
            throw new GdxRuntimeException("Can't invert a singular affine matrix");
        }
        float f10 = 1.0f / fDet;
        float f11 = this.m11;
        float f12 = this.m01;
        float f13 = -f12;
        float f14 = this.m12;
        float f15 = this.m02;
        float f16 = this.m10;
        float f17 = -f16;
        float f18 = this.m00;
        this.m00 = f11 * f10;
        this.m01 = f13 * f10;
        this.m02 = ((f12 * f14) - (f11 * f15)) * f10;
        this.m10 = f17 * f10;
        this.m11 = f18 * f10;
        this.m12 = f10 * ((f16 * f15) - (f14 * f18));
        return this;
    }

    public boolean isIdt() {
        return this.m00 == 1.0f && this.m02 == 0.0f && this.m12 == 0.0f && this.m11 == 1.0f && this.m01 == 0.0f && this.m10 == 0.0f;
    }

    public boolean isTranslation() {
        return this.m00 == 1.0f && this.m11 == 1.0f && this.m01 == 0.0f && this.m10 == 0.0f;
    }

    public Affine2 mul(Affine2 affine2) {
        float f10 = this.m00;
        float f11 = affine2.m00;
        float f12 = this.m01;
        float f13 = affine2.m10;
        float f14 = (f10 * f11) + (f12 * f13);
        float f15 = affine2.m01;
        float f16 = affine2.m11;
        float f17 = (f10 * f15) + (f12 * f16);
        float f18 = affine2.m02;
        float f19 = affine2.m12;
        float f20 = (f10 * f18) + (f12 * f19) + this.m02;
        float f21 = this.m10;
        float f22 = this.m11;
        float f23 = (f11 * f21) + (f13 * f22);
        float f24 = (f15 * f21) + (f16 * f22);
        float f25 = (f21 * f18) + (f22 * f19) + this.m12;
        this.m00 = f14;
        this.m01 = f17;
        this.m02 = f20;
        this.m10 = f23;
        this.m11 = f24;
        this.m12 = f25;
        return this;
    }

    public Affine2 preMul(Affine2 affine2) {
        float f10 = affine2.m00;
        float f11 = this.m00;
        float f12 = affine2.m01;
        float f13 = this.m10;
        float f14 = (f10 * f11) + (f12 * f13);
        float f15 = this.m01;
        float f16 = this.m11;
        float f17 = (f10 * f15) + (f12 * f16);
        float f18 = this.m02;
        float f19 = this.m12;
        float f20 = (f10 * f18) + (f12 * f19) + affine2.m02;
        float f21 = affine2.m10;
        float f22 = affine2.m11;
        float f23 = (f11 * f21) + (f13 * f22);
        float f24 = (f15 * f21) + (f16 * f22);
        float f25 = (f21 * f18) + (f22 * f19) + affine2.m12;
        this.m00 = f14;
        this.m01 = f17;
        this.m02 = f20;
        this.m10 = f23;
        this.m11 = f24;
        this.m12 = f25;
        return this;
    }

    public Affine2 preRotate(float f10) {
        if (f10 == 0.0f) {
            return this;
        }
        float fH = f.h(f10);
        float fY = f.y(f10);
        float f11 = this.m00;
        float f12 = this.m10;
        float f13 = (fH * f11) - (fY * f12);
        float f14 = this.m01;
        float f15 = this.m11;
        float f16 = (fH * f14) - (fY * f15);
        float f17 = this.m02;
        float f18 = this.m12;
        this.m00 = f13;
        this.m01 = f16;
        this.m02 = (fH * f17) - (fY * f18);
        this.m10 = (f11 * fY) + (f12 * fH);
        this.m11 = (f14 * fY) + (f15 * fH);
        this.m12 = (fY * f17) + (fH * f18);
        return this;
    }

    public Affine2 preRotateRad(float f10) {
        if (f10 == 0.0f) {
            return this;
        }
        float fG = f.g(f10);
        float fX = f.x(f10);
        float f11 = this.m00;
        float f12 = this.m10;
        float f13 = (fG * f11) - (fX * f12);
        float f14 = this.m01;
        float f15 = this.m11;
        float f16 = (fG * f14) - (fX * f15);
        float f17 = this.m02;
        float f18 = this.m12;
        this.m00 = f13;
        this.m01 = f16;
        this.m02 = (fG * f17) - (fX * f18);
        this.m10 = (f11 * fX) + (f12 * fG);
        this.m11 = (f14 * fX) + (f15 * fG);
        this.m12 = (fX * f17) + (fG * f18);
        return this;
    }

    public Affine2 preScale(float f10, float f11) {
        this.m00 *= f10;
        this.m01 *= f10;
        this.m02 *= f10;
        this.m10 *= f11;
        this.m11 *= f11;
        this.m12 *= f11;
        return this;
    }

    public Affine2 preShear(float f10, float f11) {
        float f12 = this.m00;
        float f13 = this.m10;
        float f14 = (f10 * f13) + f12;
        float f15 = this.m01;
        float f16 = this.m11;
        float f17 = (f10 * f16) + f15;
        float f18 = this.m02;
        float f19 = this.m12;
        this.m00 = f14;
        this.m01 = f17;
        this.m02 = (f10 * f19) + f18;
        this.m10 = f13 + (f12 * f11);
        this.m11 = f16 + (f15 * f11);
        this.m12 = f19 + (f11 * f18);
        return this;
    }

    public Affine2 preTranslate(float f10, float f11) {
        this.m02 += f10;
        this.m12 += f11;
        return this;
    }

    public Affine2 rotate(float f10) {
        if (f10 == 0.0f) {
            return this;
        }
        float fH = f.h(f10);
        float fY = f.y(f10);
        float f11 = this.m00;
        float f12 = this.m01;
        float f13 = (f11 * fH) + (f12 * fY);
        float f14 = -fY;
        float f15 = (f11 * f14) + (f12 * fH);
        float f16 = this.m10;
        float f17 = this.m11;
        this.m00 = f13;
        this.m01 = f15;
        this.m10 = (f16 * fH) + (fY * f17);
        this.m11 = (f16 * f14) + (f17 * fH);
        return this;
    }

    public Affine2 rotateRad(float f10) {
        if (f10 == 0.0f) {
            return this;
        }
        float fG = f.g(f10);
        float fX = f.x(f10);
        float f11 = this.m00;
        float f12 = this.m01;
        float f13 = (f11 * fG) + (f12 * fX);
        float f14 = -fX;
        float f15 = (f11 * f14) + (f12 * fG);
        float f16 = this.m10;
        float f17 = this.m11;
        this.m00 = f13;
        this.m01 = f15;
        this.m10 = (f16 * fG) + (fX * f17);
        this.m11 = (f16 * f14) + (f17 * fG);
        return this;
    }

    public Affine2 scale(float f10, float f11) {
        this.m00 *= f10;
        this.m01 *= f11;
        this.m10 *= f10;
        this.m11 *= f11;
        return this;
    }

    public Affine2 set(Affine2 affine2) {
        this.m00 = affine2.m00;
        this.m01 = affine2.m01;
        this.m02 = affine2.m02;
        this.m10 = affine2.m10;
        this.m11 = affine2.m11;
        this.m12 = affine2.m12;
        return this;
    }

    public Affine2 setToProduct(Affine2 affine2, Affine2 affine3) {
        float f10 = affine2.m00 * affine3.m00;
        float f11 = affine2.m01;
        float f12 = affine3.m10;
        this.m00 = f10 + (f11 * f12);
        float f13 = affine2.m00;
        float f14 = affine3.m01 * f13;
        float f15 = affine3.m11;
        this.m01 = f14 + (f11 * f15);
        float f16 = f13 * affine3.m02;
        float f17 = affine2.m01;
        float f18 = affine3.m12;
        this.m02 = f16 + (f17 * f18) + affine2.m02;
        float f19 = affine2.m10 * affine3.m00;
        float f20 = affine2.m11;
        this.m10 = f19 + (f12 * f20);
        float f21 = affine2.m10;
        this.m11 = (affine3.m01 * f21) + (f20 * f15);
        this.m12 = (f21 * affine3.m02) + (affine2.m11 * f18) + affine2.m12;
        return this;
    }

    public Affine2 setToRotation(float f10) {
        float fH = f.h(f10);
        float fY = f.y(f10);
        this.m00 = fH;
        this.m01 = -fY;
        this.m02 = 0.0f;
        this.m10 = fY;
        this.m11 = fH;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 setToRotationRad(float f10) {
        float fG = f.g(f10);
        float fX = f.x(f10);
        this.m00 = fG;
        this.m01 = -fX;
        this.m02 = 0.0f;
        this.m10 = fX;
        this.m11 = fG;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 setToScaling(float f10, float f11) {
        this.m00 = f10;
        this.m01 = 0.0f;
        this.m02 = 0.0f;
        this.m10 = 0.0f;
        this.m11 = f11;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 setToShearing(float f10, float f11) {
        this.m00 = 1.0f;
        this.m01 = f10;
        this.m02 = 0.0f;
        this.m10 = f11;
        this.m11 = 1.0f;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 setToTranslation(float f10, float f11) {
        this.m00 = 1.0f;
        this.m01 = 0.0f;
        this.m02 = f10;
        this.m10 = 0.0f;
        this.m11 = 1.0f;
        this.m12 = f11;
        return this;
    }

    public Affine2 setToTrnRotRadScl(float f10, float f11, float f12, float f13, float f14) {
        this.m02 = f10;
        this.m12 = f11;
        if (f12 == 0.0f) {
            this.m00 = f13;
            this.m01 = 0.0f;
            this.m10 = 0.0f;
            this.m11 = f14;
            return this;
        }
        float fX = f.x(f12);
        float fG = f.g(f12);
        this.m00 = fG * f13;
        this.m01 = (-fX) * f14;
        this.m10 = fX * f13;
        this.m11 = fG * f14;
        return this;
    }

    public Affine2 setToTrnRotScl(float f10, float f11, float f12, float f13, float f14) {
        this.m02 = f10;
        this.m12 = f11;
        if (f12 == 0.0f) {
            this.m00 = f13;
            this.m01 = 0.0f;
            this.m10 = 0.0f;
            this.m11 = f14;
            return this;
        }
        float fY = f.y(f12);
        float fH = f.h(f12);
        this.m00 = fH * f13;
        this.m01 = (-fY) * f14;
        this.m10 = fY * f13;
        this.m11 = fH * f14;
        return this;
    }

    public Affine2 setToTrnScl(float f10, float f11, float f12, float f13) {
        this.m00 = f12;
        this.m01 = 0.0f;
        this.m02 = f10;
        this.m10 = 0.0f;
        this.m11 = f13;
        this.m12 = f11;
        return this;
    }

    public Affine2 shear(float f10, float f11) {
        float f12 = this.m00;
        float f13 = this.m01;
        this.m00 = (f11 * f13) + f12;
        this.m01 = f13 + (f12 * f10);
        float f14 = this.m10;
        float f15 = this.m11;
        this.m10 = (f11 * f15) + f14;
        this.m11 = f15 + (f10 * f14);
        return this;
    }

    public String toString() {
        return U3.j.f49341d + this.m00 + "|" + this.m01 + "|" + this.m02 + "]\n[" + this.m10 + "|" + this.m11 + "|" + this.m12 + "]\n[0.0|0.0|0.1]";
    }

    public Affine2 translate(float f10, float f11) {
        this.m02 += (this.m00 * f10) + (this.m01 * f11);
        this.m12 += (this.m10 * f10) + (this.m11 * f11);
        return this;
    }

    public Affine2 preTranslate(Vector2 vector2) {
        return preTranslate(vector2.f33321x, vector2.f33322y);
    }

    public Affine2 translate(Vector2 vector2) {
        return translate(vector2.f33321x, vector2.f33322y);
    }

    public Affine2(Affine2 affine2) {
        set(affine2);
    }

    public Affine2 scale(Vector2 vector2) {
        return scale(vector2.f33321x, vector2.f33322y);
    }

    public Affine2 preScale(Vector2 vector2) {
        return preScale(vector2.f33321x, vector2.f33322y);
    }

    public Affine2 set(Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        this.m00 = fArr[0];
        this.m01 = fArr[3];
        this.m02 = fArr[6];
        this.m10 = fArr[1];
        this.m11 = fArr[4];
        this.m12 = fArr[7];
        return this;
    }

    public Affine2 setToScaling(Vector2 vector2) {
        return setToScaling(vector2.f33321x, vector2.f33322y);
    }

    public Affine2 setToShearing(Vector2 vector2) {
        return setToShearing(vector2.f33321x, vector2.f33322y);
    }

    public Affine2 setToTranslation(Vector2 vector2) {
        return setToTranslation(vector2.f33321x, vector2.f33322y);
    }

    public Affine2 setToTrnScl(Vector2 vector2, Vector2 vector3) {
        return setToTrnScl(vector2.f33321x, vector2.f33322y, vector3.f33321x, vector3.f33322y);
    }

    public Affine2 shear(Vector2 vector2) {
        return shear(vector2.f33321x, vector2.f33322y);
    }

    public Affine2 setToRotation(float f10, float f11) {
        this.m00 = f10;
        this.m01 = -f11;
        this.m02 = 0.0f;
        this.m10 = f11;
        this.m11 = f10;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 preShear(Vector2 vector2) {
        return preShear(vector2.f33321x, vector2.f33322y);
    }

    public Affine2 setToTrnRotRadScl(Vector2 vector2, float f10, Vector2 vector3) {
        return setToTrnRotRadScl(vector2.f33321x, vector2.f33322y, f10, vector3.f33321x, vector3.f33322y);
    }

    public Affine2 setToTrnRotScl(Vector2 vector2, float f10, Vector2 vector3) {
        return setToTrnRotScl(vector2.f33321x, vector2.f33322y, f10, vector3.f33321x, vector3.f33322y);
    }

    public Affine2 set(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        this.m00 = fArr[0];
        this.m01 = fArr[4];
        this.m02 = fArr[12];
        this.m10 = fArr[1];
        this.m11 = fArr[5];
        this.m12 = fArr[13];
        return this;
    }
}
