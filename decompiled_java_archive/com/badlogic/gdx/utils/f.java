package com.badlogic.gdx.utils;

import com.applovin.shadow.okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean[] f33629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33631c;

    public f() {
        this(true, 16);
    }

    public boolean a(int i10) {
        int i11 = this.f33630b;
        if (i10 >= i11) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33630b);
        }
        boolean[] zArr = this.f33629a;
        boolean z10 = zArr[i10];
        int i12 = i11 - 1;
        this.f33630b = i12;
        if (this.f33631c) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, i12 - i10);
            return z10;
        }
        zArr[i10] = zArr[i12];
        return z10;
    }

    public boolean[] b(int i10) {
        boolean[] zArr = new boolean[i10];
        System.arraycopy(this.f33629a, 0, zArr, 0, Math.min(this.f33630b, i10));
        this.f33629a = zArr;
        return zArr;
    }

    public boolean[] c(int i10) {
        if (i10 >= 0) {
            if (i10 > this.f33629a.length) {
                b(Math.max(8, i10));
            }
            this.f33630b = i10;
            return this.f33629a;
        }
        throw new IllegalArgumentException("newSize must be >= 0: " + i10);
    }

    public boolean equals(Object obj) {
        int i10;
        if (obj == this) {
            return true;
        }
        if (!this.f33631c || !(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!fVar.f33631c || (i10 = this.f33630b) != fVar.f33630b) {
            return false;
        }
        boolean[] zArr = this.f33629a;
        boolean[] zArr2 = fVar.f33629a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (zArr[i11] != zArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (!this.f33631c) {
            return super.hashCode();
        }
        boolean[] zArr = this.f33629a;
        int i10 = this.f33630b;
        int i11 = 1;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + (zArr[i12] ? 1231 : 1237);
        }
        return i11;
    }

    public String toString() {
        if (this.f33630b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        boolean[] zArr = this.f33629a;
        StringBuilder sb = new StringBuilder(32);
        sb.append('[');
        sb.append(zArr[0]);
        for (int i10 = 1; i10 < this.f33630b; i10++) {
            sb.append(", ");
            sb.append(zArr[i10]);
        }
        sb.append(']');
        return sb.toString();
    }

    public f(boolean z10, int i10) {
        this.f33631c = z10;
        this.f33629a = new boolean[i10];
    }
}
