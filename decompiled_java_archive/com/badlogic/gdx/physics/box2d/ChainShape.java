package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;

/* JADX INFO: loaded from: classes3.dex */
public class ChainShape extends Shape {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static float[] f33442c = new float[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33443b = false;

    public ChainShape() {
        this.f33487a = newChainShape();
    }

    private native void jniCreateChain(long j10, float[] fArr, int i10, int i11);

    private native void jniCreateLoop(long j10, float[] fArr, int i10, int i11);

    private native long newChainShape();

    public void F(float[] fArr) {
        jniCreateLoop(this.f33487a, fArr, 0, fArr.length / 2);
        this.f33443b = true;
    }

    public void G(Vector2[] vector2Arr) {
        int length = vector2Arr.length * 2;
        float[] fArr = new float[length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < vector2Arr.length * 2) {
            Vector2 vector2 = vector2Arr[i11];
            fArr[i10] = vector2.f33321x;
            fArr[i10 + 1] = vector2.f33322y;
            i10 += 2;
            i11++;
        }
        jniCreateLoop(this.f33487a, fArr, 0, length / 2);
        this.f33443b = true;
    }

    public void o(Vector2[] vector2Arr) {
        float[] fArr = new float[vector2Arr.length * 2];
        int i10 = 0;
        int i11 = 0;
        while (i10 < vector2Arr.length * 2) {
            Vector2 vector2 = vector2Arr[i11];
            fArr[i10] = vector2.f33321x;
            fArr[i10 + 1] = vector2.f33322y;
            i10 += 2;
            i11++;
        }
        jniCreateChain(this.f33487a, fArr, 0, vector2Arr.length);
        this.f33443b = false;
    }
}
