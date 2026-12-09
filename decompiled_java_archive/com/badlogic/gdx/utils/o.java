package com.badlogic.gdx.utils;

import com.applovin.shadow.okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f33692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33694c;

    public o() {
        this(true, 16);
    }

    public void a(float f10) {
        float[] fArrK = this.f33692a;
        int i10 = this.f33693b;
        if (i10 == fArrK.length) {
            fArrK = k(Math.max(8, (int) (i10 * 1.75f)));
        }
        int i11 = this.f33693b;
        this.f33693b = i11 + 1;
        fArrK[i11] = f10;
    }

    public void b(o oVar) {
        d(oVar.f33692a, 0, oVar.f33693b);
    }

    public void c(o oVar, int i10, int i11) {
        if (i10 + i11 <= oVar.f33693b) {
            d(oVar.f33692a, i10, i11);
            return;
        }
        throw new IllegalArgumentException("offset + length must be <= size: " + i10 + " + " + i11 + " <= " + oVar.f33693b);
    }

    public void d(float[] fArr, int i10, int i11) {
        float[] fArrK = this.f33692a;
        int i12 = this.f33693b + i11;
        if (i12 > fArrK.length) {
            fArrK = k(Math.max(Math.max(8, i12), (int) (this.f33693b * 1.75f)));
        }
        System.arraycopy(fArr, i10, fArrK, this.f33693b, i11);
        this.f33693b += i11;
    }

    public void e() {
        this.f33693b = 0;
    }

    public boolean equals(Object obj) {
        int i10;
        if (obj == this) {
            return true;
        }
        if (!this.f33694c || !(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!oVar.f33694c || (i10 = this.f33693b) != oVar.f33693b) {
            return false;
        }
        float[] fArr = this.f33692a;
        float[] fArr2 = oVar.f33692a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (fArr[i11] != fArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public float[] f(int i10) {
        if (i10 >= 0) {
            int i11 = this.f33693b + i10;
            if (i11 > this.f33692a.length) {
                k(Math.max(Math.max(8, i11), (int) (this.f33693b * 1.75f)));
            }
            return this.f33692a;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i10);
    }

    public float g() {
        if (this.f33693b != 0) {
            return this.f33692a[0];
        }
        throw new IllegalStateException("Array is empty.");
    }

    public float h(int i10) {
        if (i10 < this.f33693b) {
            return this.f33692a[i10];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33693b);
    }

    public int hashCode() {
        if (!this.f33694c) {
            return super.hashCode();
        }
        float[] fArr = this.f33692a;
        int i10 = this.f33693b;
        int iC = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            iC = (iC * 31) + w.c(fArr[i11]);
        }
        return iC;
    }

    public boolean i() {
        return this.f33693b > 0;
    }

    public void j(int i10, int i11) {
        int i12 = this.f33693b;
        if (i11 >= i12) {
            throw new IndexOutOfBoundsException("end can't be >= size: " + i11 + " >= " + this.f33693b);
        }
        if (i10 > i11) {
            throw new IndexOutOfBoundsException("start can't be > end: " + i10 + " > " + i11);
        }
        int i13 = (i11 - i10) + 1;
        int i14 = i12 - i13;
        if (this.f33694c) {
            float[] fArr = this.f33692a;
            int i15 = i13 + i10;
            System.arraycopy(fArr, i15, fArr, i10, i12 - i15);
        } else {
            int iMax = Math.max(i14, i11 + 1);
            float[] fArr2 = this.f33692a;
            System.arraycopy(fArr2, iMax, fArr2, i10, i12 - iMax);
        }
        this.f33693b = i14;
    }

    public float[] k(int i10) {
        float[] fArr = new float[i10];
        System.arraycopy(this.f33692a, 0, fArr, 0, Math.min(this.f33693b, i10));
        this.f33692a = fArr;
        return fArr;
    }

    public float[] l(int i10) {
        if (i10 >= 0) {
            if (i10 > this.f33692a.length) {
                k(Math.max(8, i10));
            }
            this.f33693b = i10;
            return this.f33692a;
        }
        throw new IllegalArgumentException("newSize must be >= 0: " + i10);
    }

    public float[] m() {
        int i10 = this.f33693b;
        float[] fArr = new float[i10];
        System.arraycopy(this.f33692a, 0, fArr, 0, i10);
        return fArr;
    }

    public void n(int i10) {
        if (i10 >= 0) {
            if (this.f33693b > i10) {
                this.f33693b = i10;
            }
        } else {
            throw new IllegalArgumentException("newSize must be >= 0: " + i10);
        }
    }

    public String toString() {
        if (this.f33693b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        float[] fArr = this.f33692a;
        StringBuilder sb = new StringBuilder(32);
        sb.append('[');
        sb.append(fArr[0]);
        for (int i10 = 1; i10 < this.f33693b; i10++) {
            sb.append(", ");
            sb.append(fArr[i10]);
        }
        sb.append(']');
        return sb.toString();
    }

    public o(int i10) {
        this(true, i10);
    }

    public o(boolean z10, int i10) {
        this.f33694c = z10;
        this.f33692a = new float[i10];
    }
}
