package com.badlogic.gdx.utils;

import com.applovin.shadow.okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f33718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33720c;

    public s() {
        this(true, 16);
    }

    public void a(int i10) {
        int[] iArrJ = this.f33718a;
        int i11 = this.f33719b;
        if (i11 == iArrJ.length) {
            iArrJ = j(Math.max(8, (int) (i11 * 1.75f)));
        }
        int i12 = this.f33719b;
        this.f33719b = i12 + 1;
        iArrJ[i12] = i10;
    }

    public void b(int i10, int i11) {
        int[] iArrJ = this.f33718a;
        int i12 = this.f33719b;
        if (i12 + 1 >= iArrJ.length) {
            iArrJ = j(Math.max(8, (int) (i12 * 1.75f)));
        }
        int i13 = this.f33719b;
        iArrJ[i13] = i10;
        iArrJ[i13 + 1] = i11;
        this.f33719b = i13 + 2;
    }

    public void c() {
        this.f33719b = 0;
    }

    public int[] d(int i10) {
        if (i10 >= 0) {
            int i11 = this.f33719b + i10;
            if (i11 > this.f33718a.length) {
                j(Math.max(Math.max(8, i11), (int) (this.f33719b * 1.75f)));
            }
            return this.f33718a;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i10);
    }

    public int e(int i10) {
        if (i10 < this.f33719b) {
            return this.f33718a[i10];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33719b);
    }

    public boolean equals(Object obj) {
        int i10;
        if (obj == this) {
            return true;
        }
        if (!this.f33720c || !(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (!sVar.f33720c || (i10 = this.f33719b) != sVar.f33719b) {
            return false;
        }
        int[] iArr = this.f33718a;
        int[] iArr2 = sVar.f33718a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public void f(int i10, int i11) {
        int i12 = this.f33719b;
        if (i10 > i12) {
            throw new IndexOutOfBoundsException("index can't be > size: " + i10 + " > " + this.f33719b);
        }
        int[] iArrJ = this.f33718a;
        if (i12 == iArrJ.length) {
            iArrJ = j(Math.max(8, (int) (i12 * 1.75f)));
        }
        if (this.f33720c) {
            System.arraycopy(iArrJ, i10, iArrJ, i10 + 1, this.f33719b - i10);
        } else {
            iArrJ[this.f33719b] = iArrJ[i10];
        }
        this.f33719b++;
        iArrJ[i10] = i11;
    }

    public int g() {
        return this.f33718a[this.f33719b - 1];
    }

    public int h() {
        int[] iArr = this.f33718a;
        int i10 = this.f33719b - 1;
        this.f33719b = i10;
        return iArr[i10];
    }

    public int hashCode() {
        if (!this.f33720c) {
            return super.hashCode();
        }
        int[] iArr = this.f33718a;
        int i10 = this.f33719b;
        int i11 = 1;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    public int i(int i10) {
        int i11 = this.f33719b;
        if (i10 >= i11) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33719b);
        }
        int[] iArr = this.f33718a;
        int i12 = iArr[i10];
        int i13 = i11 - 1;
        this.f33719b = i13;
        if (this.f33720c) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, i13 - i10);
            return i12;
        }
        iArr[i10] = iArr[i13];
        return i12;
    }

    public int[] j(int i10) {
        int[] iArr = new int[i10];
        System.arraycopy(this.f33718a, 0, iArr, 0, Math.min(this.f33719b, i10));
        this.f33718a = iArr;
        return iArr;
    }

    public void k(int i10, int i11) {
        if (i10 < this.f33719b) {
            this.f33718a[i10] = i11;
            return;
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33719b);
    }

    public int[] l(int i10) {
        if (i10 >= 0) {
            if (i10 > this.f33718a.length) {
                j(Math.max(8, i10));
            }
            this.f33719b = i10;
            return this.f33718a;
        }
        throw new IllegalArgumentException("newSize must be >= 0: " + i10);
    }

    public int[] m() {
        int i10 = this.f33719b;
        int[] iArr = new int[i10];
        System.arraycopy(this.f33718a, 0, iArr, 0, i10);
        return iArr;
    }

    public String toString() {
        if (this.f33719b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        int[] iArr = this.f33718a;
        StringBuilder sb = new StringBuilder(32);
        sb.append('[');
        sb.append(iArr[0]);
        for (int i10 = 1; i10 < this.f33719b; i10++) {
            sb.append(", ");
            sb.append(iArr[i10]);
        }
        sb.append(']');
        return sb.toString();
    }

    public s(int i10) {
        this(true, i10);
    }

    public s(boolean z10, int i10) {
        this.f33720c = z10;
        this.f33718a = new int[i10];
    }

    public s(s sVar) {
        this.f33720c = sVar.f33720c;
        int i10 = sVar.f33719b;
        this.f33719b = i10;
        int[] iArr = new int[i10];
        this.f33718a = iArr;
        System.arraycopy(sVar.f33718a, 0, iArr, 0, i10);
    }
}
