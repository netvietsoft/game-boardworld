package com.badlogic.gdx.utils;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C5139z5;
import com.ironsource.U3;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class x<K> implements Iterable<b<K>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K[] f33787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f33788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient a f33793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient a f33794i;

    public static class a<K> extends c<K> implements Iterable<b<K>>, Iterator<b<K>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b<K> f33795f;

        public a(x<K> xVar) {
            super(xVar);
            this.f33795f = new b<>();
        }

        @Override // com.badlogic.gdx.utils.x.c
        public /* bridge */ /* synthetic */ void c() {
            super.c();
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a<K> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b<K> next() {
            if (!this.f33798a) {
                throw new NoSuchElementException();
            }
            if (!this.f33802e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            x<K> xVar = this.f33799b;
            K[] kArr = xVar.f33787b;
            b<K> bVar = this.f33795f;
            int i10 = this.f33800c;
            bVar.f33796a = kArr[i10];
            bVar.f33797b = xVar.f33788c[i10];
            this.f33801d = i10;
            b();
            return this.f33795f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33802e) {
                return this.f33798a;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // com.badlogic.gdx.utils.x.c, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public K f33796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f33797b;

        public String toString() {
            return this.f33796a + U3.j.f49337b + this.f33797b;
        }
    }

    public static class c<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x<K> f33799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33801d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33802e = true;

        public c(x<K> xVar) {
            this.f33799b = xVar;
            c();
        }

        public void b() {
            int i10;
            K[] kArr = this.f33799b.f33787b;
            int length = kArr.length;
            do {
                i10 = this.f33800c + 1;
                this.f33800c = i10;
                if (i10 >= length) {
                    this.f33798a = false;
                    return;
                }
            } while (kArr[i10] == null);
            this.f33798a = true;
        }

        public void c() {
            this.f33801d = -1;
            this.f33800c = -1;
            b();
        }

        public void remove() {
            int i10 = this.f33801d;
            if (i10 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            x<K> xVar = this.f33799b;
            K[] kArr = xVar.f33787b;
            float[] fArr = xVar.f33788c;
            int i11 = xVar.f33792g;
            int i12 = i10 + 1;
            while (true) {
                int i13 = i12 & i11;
                K k10 = kArr[i13];
                if (k10 == null) {
                    break;
                }
                int iF = this.f33799b.f(k10);
                if (((i13 - iF) & i11) > ((i10 - iF) & i11)) {
                    kArr[i10] = k10;
                    fArr[i10] = fArr[i13];
                    i10 = i13;
                }
                i12 = i13 + 1;
            }
            kArr[i10] = null;
            this.f33799b.f33786a--;
            if (i10 != this.f33801d) {
                this.f33800c--;
            }
            this.f33801d = -1;
        }
    }

    public x() {
        this(51, 0.8f);
    }

    public boolean a(K k10) {
        return e(k10) >= 0;
    }

    public a<K> b() {
        if (i.f33637a) {
            return new a<>(this);
        }
        if (this.f33793h == null) {
            this.f33793h = new a(this);
            this.f33794i = new a(this);
        }
        a aVar = this.f33793h;
        if (aVar.f33802e) {
            this.f33794i.c();
            a<K> aVar2 = this.f33794i;
            aVar2.f33802e = true;
            this.f33793h.f33802e = false;
            return aVar2;
        }
        aVar.c();
        a<K> aVar3 = this.f33793h;
        aVar3.f33802e = true;
        this.f33794i.f33802e = false;
        return aVar3;
    }

    public float c(K k10, float f10) {
        int iE = e(k10);
        return iE < 0 ? f10 : this.f33788c[iE];
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a<K> iterator() {
        return b();
    }

    public int e(K k10) {
        if (k10 == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        K[] kArr = this.f33787b;
        int iF = f(k10);
        while (true) {
            K k11 = kArr[iF];
            if (k11 == null) {
                return -(iF + 1);
            }
            if (k11.equals(k10)) {
                return iF;
            }
            iF = (iF + 1) & this.f33792g;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (xVar.f33786a != this.f33786a) {
            return false;
        }
        K[] kArr = this.f33787b;
        float[] fArr = this.f33788c;
        int length = kArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            K k10 = kArr[i10];
            if (k10 != null) {
                float fC = xVar.c(k10, 0.0f);
                if ((fC == 0.0f && !xVar.a(k10)) || fC != fArr[i10]) {
                    return false;
                }
            }
        }
        return true;
    }

    public int f(K k10) {
        return (int) ((((long) k10.hashCode()) * (-7046029254386353131L)) >>> this.f33791f);
    }

    public int hashCode() {
        int iHashCode = this.f33786a;
        K[] kArr = this.f33787b;
        float[] fArr = this.f33788c;
        int length = kArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            K k10 = kArr[i10];
            if (k10 != null) {
                iHashCode += k10.hashCode() + w.c(fArr[i10]);
            }
        }
        return iHashCode;
    }

    public void k(K k10, float f10) {
        int iE = e(k10);
        if (iE >= 0) {
            this.f33788c[iE] = f10;
            return;
        }
        int i10 = -(iE + 1);
        K[] kArr = this.f33787b;
        kArr[i10] = k10;
        this.f33788c[i10] = f10;
        int i11 = this.f33786a + 1;
        this.f33786a = i11;
        if (i11 >= this.f33790e) {
            n(kArr.length << 1);
        }
    }

    public final void l(K k10, float f10) {
        K[] kArr = this.f33787b;
        int iF = f(k10);
        while (kArr[iF] != null) {
            iF = (iF + 1) & this.f33792g;
        }
        kArr[iF] = k10;
        this.f33788c[iF] = f10;
    }

    public final void n(int i10) {
        int length = this.f33787b.length;
        this.f33790e = (int) (i10 * this.f33789d);
        int i11 = i10 - 1;
        this.f33792g = i11;
        this.f33791f = Long.numberOfLeadingZeros(i11);
        K[] kArr = this.f33787b;
        float[] fArr = this.f33788c;
        this.f33787b = (K[]) new Object[i10];
        this.f33788c = new float[i10];
        if (this.f33786a > 0) {
            for (int i12 = 0; i12 < length; i12++) {
                K k10 = kArr[i12];
                if (k10 != null) {
                    l(k10, fArr[i12]);
                }
            }
        }
    }

    public final String o(String str, boolean z10) {
        int i10;
        if (this.f33786a == 0) {
            return z10 ? JsonUtils.EMPTY_JSON : "";
        }
        StringBuilder sb = new StringBuilder(32);
        if (z10) {
            sb.append('{');
        }
        K[] kArr = this.f33787b;
        float[] fArr = this.f33788c;
        int length = kArr.length;
        while (true) {
            i10 = length - 1;
            if (length > 0) {
                K k10 = kArr[i10];
                if (k10 != null) {
                    sb.append(k10);
                    sb.append(C5139z5.U);
                    sb.append(fArr[i10]);
                    break;
                }
                length = i10;
            } else {
                break;
            }
        }
        while (true) {
            int i11 = i10 - 1;
            if (i10 <= 0) {
                break;
            }
            K k11 = kArr[i11];
            if (k11 != null) {
                sb.append(str);
                sb.append(k11);
                sb.append(C5139z5.U);
                sb.append(fArr[i11]);
            }
            i10 = i11;
        }
        if (z10) {
            sb.append('}');
        }
        return sb.toString();
    }

    public String toString() {
        return o(", ", true);
    }

    public x(int i10, float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f10);
        }
        this.f33789d = f10;
        int iP = a0.p(i10, f10);
        this.f33790e = (int) (iP * f10);
        int i11 = iP - 1;
        this.f33792g = i11;
        this.f33791f = Long.numberOfLeadingZeros(i11);
        this.f33787b = (K[]) new Object[iP];
        this.f33788c = new float[iP];
    }
}
