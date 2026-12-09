package com.badlogic.gdx.math;
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Vector3[] f33336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f33337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Vector3 f33338f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Plane[] f33339a = new Plane[6];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Vector3[] f33340b = {new Vector3(), new Vector3(), new Vector3(), new Vector3(), new Vector3(), new Vector3(), new Vector3(), new Vector3()};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f33341c = new float[24];

    static {
        Vector3[] vector3Arr = {new Vector3(-1.0f, -1.0f, -1.0f), new Vector3(1.0f, -1.0f, -1.0f), new Vector3(1.0f, 1.0f, -1.0f), new Vector3(-1.0f, 1.0f, -1.0f), new Vector3(-1.0f, -1.0f, 1.0f), new Vector3(1.0f, -1.0f, 1.0f), new Vector3(1.0f, 1.0f, 1.0f), new Vector3(-1.0f, 1.0f, 1.0f)};
        f33336d = vector3Arr;
        f33337e = new float[24];
        int i10 = 0;
        for (Vector3 vector3 : vector3Arr) {
            float[] fArr = f33337e;
            fArr[i10] = vector3.f33323x;
            int i11 = i10 + 2;
            fArr[i10 + 1] = vector3.f33324y;
            i10 += 3;
            fArr[i11] = vector3.f33325z;
        }
        f33338f = new Vector3();
    }

    public b() {
        for (int i10 = 0; i10 < 6; i10++) {
            this.f33339a[i10] = new Plane(new Vector3(), 0.0f);
        }
    }

    public void a(Matrix4 matrix4) {
        float[] fArr = f33337e;
        System.arraycopy(fArr, 0, this.f33341c, 0, fArr.length);
        Matrix4.prj(matrix4.val, this.f33341c, 0, 8, 3);
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            Vector3 vector3 = this.f33340b[i11];
            float[] fArr2 = this.f33341c;
            vector3.f33323x = fArr2[i10];
            int i12 = i10 + 2;
            vector3.f33324y = fArr2[i10 + 1];
            i10 += 3;
            vector3.f33325z = fArr2[i12];
        }
        Plane plane = this.f33339a[0];
        Vector3[] vector3Arr = this.f33340b;
        plane.set(vector3Arr[1], vector3Arr[0], vector3Arr[2]);
        Plane plane2 = this.f33339a[1];
        Vector3[] vector3Arr2 = this.f33340b;
        plane2.set(vector3Arr2[4], vector3Arr2[5], vector3Arr2[7]);
        Plane plane3 = this.f33339a[2];
        Vector3[] vector3Arr3 = this.f33340b;
        plane3.set(vector3Arr3[0], vector3Arr3[4], vector3Arr3[3]);
        Plane plane4 = this.f33339a[3];
        Vector3[] vector3Arr4 = this.f33340b;
        plane4.set(vector3Arr4[5], vector3Arr4[1], vector3Arr4[6]);
        Plane plane5 = this.f33339a[4];
        Vector3[] vector3Arr5 = this.f33340b;
        plane5.set(vector3Arr5[2], vector3Arr5[3], vector3Arr5[6]);
        Plane plane6 = this.f33339a[5];
        Vector3[] vector3Arr6 = this.f33340b;
        plane6.set(vector3Arr6[4], vector3Arr6[0], vector3Arr6[1]);
    }
}
