package com.badlogic.gdx.utils;

import com.applovin.shadow.okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f33686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33688c;

    public m0() {
        this(true, 16);
    }

    public void a(int i10) {
        short[] sArrH = this.f33686a;
        int i11 = this.f33687b;
        if (i11 == sArrH.length) {
            sArrH = h(Math.max(8, (int) (i11 * 1.75f)));
        }
        int i12 = this.f33687b;
        this.f33687b = i12 + 1;
        sArrH[i12] = (short) i10;
    }

    public void b(short s10) {
        short[] sArrH = this.f33686a;
        int i10 = this.f33687b;
        if (i10 == sArrH.length) {
            sArrH = h(Math.max(8, (int) (i10 * 1.75f)));
        }
        int i11 = this.f33687b;
        this.f33687b = i11 + 1;
        sArrH[i11] = s10;
    }

    public void c() {
        this.f33687b = 0;
    }

    public short[] d(int i10) {
        if (i10 >= 0) {
            int i11 = this.f33687b + i10;
            if (i11 > this.f33686a.length) {
                h(Math.max(Math.max(8, i11), (int) (this.f33687b * 1.75f)));
            }
            return this.f33686a;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i10);
    }

    public short e() {
        if (this.f33687b != 0) {
            return this.f33686a[0];
        }
        throw new IllegalStateException("Array is empty.");
    }

    public boolean equals(Object obj) {
        int i10;
        if (obj == this) {
            return true;
        }
        if (!this.f33688c || !(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        if (!m0Var.f33688c || (i10 = this.f33687b) != m0Var.f33687b) {
            return false;
        }
        short[] sArr = this.f33686a;
        short[] sArr2 = m0Var.f33686a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (sArr[i11] != sArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public short f(int i10) {
        if (i10 < this.f33687b) {
            return this.f33686a[i10];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33687b);
    }

    public short g(int i10) {
        int i11 = this.f33687b;
        if (i10 >= i11) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33687b);
        }
        short[] sArr = this.f33686a;
        short s10 = sArr[i10];
        int i12 = i11 - 1;
        this.f33687b = i12;
        if (this.f33688c) {
            System.arraycopy(sArr, i10 + 1, sArr, i10, i12 - i10);
            return s10;
        }
        sArr[i10] = sArr[i12];
        return s10;
    }

    public short[] h(int i10) {
        short[] sArr = new short[i10];
        System.arraycopy(this.f33686a, 0, sArr, 0, Math.min(this.f33687b, i10));
        this.f33686a = sArr;
        return sArr;
    }

    public int hashCode() {
        if (!this.f33688c) {
            return super.hashCode();
        }
        short[] sArr = this.f33686a;
        int i10 = this.f33687b;
        int i11 = 1;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + sArr[i12];
        }
        return i11;
    }

    public short[] i(int i10) {
        if (i10 >= 0) {
            if (i10 > this.f33686a.length) {
                h(Math.max(8, i10));
            }
            this.f33687b = i10;
            return this.f33686a;
        }
        throw new IllegalArgumentException("newSize must be >= 0: " + i10);
    }

    public String toString() {
        if (this.f33687b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        short[] sArr = this.f33686a;
        StringBuilder sb = new StringBuilder(32);
        sb.append('[');
        sb.append((int) sArr[0]);
        for (int i10 = 1; i10 < this.f33687b; i10++) {
            sb.append(", ");
            sb.append((int) sArr[i10]);
        }
        sb.append(']');
        return sb.toString();
    }

    public m0(int i10) {
        this(true, i10);
    }

    public m0(boolean z10, int i10) {
        this.f33688c = z10;
        this.f33686a = new short[i10];
    }
}
