package com.badlogic.gdx.utils;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C5139z5;
import com.ironsource.U3;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class y<K> implements Iterable<b<K>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K[] f33804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f33805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient a f33810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient a f33811i;

    public static class a<K> extends c<K> implements Iterable<b<K>>, Iterator<b<K>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b<K> f33812f;

        public a(y<K> yVar) {
            super(yVar);
            this.f33812f = new b<>();
        }

        @Override // com.badlogic.gdx.utils.y.c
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
            if (!this.f33815a) {
                throw new NoSuchElementException();
            }
            if (!this.f33819e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            y<K> yVar = this.f33816b;
            K[] kArr = yVar.f33804b;
            b<K> bVar = this.f33812f;
            int i10 = this.f33817c;
            bVar.f33813a = kArr[i10];
            bVar.f33814b = yVar.f33805c[i10];
            this.f33818d = i10;
            b();
            return this.f33812f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33819e) {
                return this.f33815a;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // com.badlogic.gdx.utils.y.c, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public K f33813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33814b;

        public String toString() {
            return this.f33813a + U3.j.f49337b + this.f33814b;
        }
    }

    public static class c<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y<K> f33816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33817c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33818d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33819e = true;

        public c(y<K> yVar) {
            this.f33816b = yVar;
            c();
        }

        public void b() {
            int i10;
            K[] kArr = this.f33816b.f33804b;
            int length = kArr.length;
            do {
                i10 = this.f33817c + 1;
                this.f33817c = i10;
                if (i10 >= length) {
                    this.f33815a = false;
                    return;
                }
            } while (kArr[i10] == null);
            this.f33815a = true;
        }

        public void c() {
            this.f33818d = -1;
            this.f33817c = -1;
            b();
        }

        public void remove() {
            int i10 = this.f33818d;
            if (i10 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            y<K> yVar = this.f33816b;
            K[] kArr = yVar.f33804b;
            int[] iArr = yVar.f33805c;
            int i11 = yVar.f33809g;
            int i12 = i10 + 1;
            while (true) {
                int i13 = i12 & i11;
                K k10 = kArr[i13];
                if (k10 == null) {
                    break;
                }
                int iF = this.f33816b.f(k10);
                if (((i13 - iF) & i11) > ((i10 - iF) & i11)) {
                    kArr[i10] = k10;
                    iArr[i10] = iArr[i13];
                    i10 = i13;
                }
                i12 = i13 + 1;
            }
            kArr[i10] = null;
            this.f33816b.f33803a--;
            if (i10 != this.f33818d) {
                this.f33817c--;
            }
            this.f33818d = -1;
        }
    }

    public y() {
        this(51, 0.8f);
    }

    public boolean a(K k10) {
        return e(k10) >= 0;
    }

    public a<K> b() {
        if (i.f33637a) {
            return new a<>(this);
        }
        if (this.f33810h == null) {
            this.f33810h = new a(this);
            this.f33811i = new a(this);
        }
        a aVar = this.f33810h;
        if (aVar.f33819e) {
            this.f33811i.c();
            a<K> aVar2 = this.f33811i;
            aVar2.f33819e = true;
            this.f33810h.f33819e = false;
            return aVar2;
        }
        aVar.c();
        a<K> aVar3 = this.f33810h;
        aVar3.f33819e = true;
        this.f33811i.f33819e = false;
        return aVar3;
    }

    public int c(K k10, int i10) {
        int iE = e(k10);
        return iE < 0 ? i10 : this.f33805c[iE];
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
        K[] kArr = this.f33804b;
        int iF = f(k10);
        while (true) {
            K k11 = kArr[iF];
            if (k11 == null) {
                return -(iF + 1);
            }
            if (k11.equals(k10)) {
                return iF;
            }
            iF = (iF + 1) & this.f33809g;
        }
    }

    public boolean equals(Object obj) {
        int iC;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (yVar.f33803a != this.f33803a) {
            return false;
        }
        K[] kArr = this.f33804b;
        int[] iArr = this.f33805c;
        int length = kArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            K k10 = kArr[i10];
            if (k10 != null && (((iC = yVar.c(k10, 0)) == 0 && !yVar.a(k10)) || iC != iArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public int f(K k10) {
        return (int) ((((long) k10.hashCode()) * (-7046029254386353131L)) >>> this.f33808f);
    }

    public int hashCode() {
        int iHashCode = this.f33803a;
        K[] kArr = this.f33804b;
        int[] iArr = this.f33805c;
        int length = kArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            K k10 = kArr[i10];
            if (k10 != null) {
                iHashCode += k10.hashCode() + iArr[i10];
            }
        }
        return iHashCode;
    }

    public void k(K k10, int i10) {
        int iE = e(k10);
        if (iE >= 0) {
            this.f33805c[iE] = i10;
            return;
        }
        int i11 = -(iE + 1);
        K[] kArr = this.f33804b;
        kArr[i11] = k10;
        this.f33805c[i11] = i10;
        int i12 = this.f33803a + 1;
        this.f33803a = i12;
        if (i12 >= this.f33807e) {
            n(kArr.length << 1);
        }
    }

    public final void l(K k10, int i10) {
        K[] kArr = this.f33804b;
        int iF = f(k10);
        while (kArr[iF] != null) {
            iF = (iF + 1) & this.f33809g;
        }
        kArr[iF] = k10;
        this.f33805c[iF] = i10;
    }

    public final void n(int i10) {
        int length = this.f33804b.length;
        this.f33807e = (int) (i10 * this.f33806d);
        int i11 = i10 - 1;
        this.f33809g = i11;
        this.f33808f = Long.numberOfLeadingZeros(i11);
        K[] kArr = this.f33804b;
        int[] iArr = this.f33805c;
        this.f33804b = (K[]) new Object[i10];
        this.f33805c = new int[i10];
        if (this.f33803a > 0) {
            for (int i12 = 0; i12 < length; i12++) {
                K k10 = kArr[i12];
                if (k10 != null) {
                    l(k10, iArr[i12]);
                }
            }
        }
    }

    public final String o(String str, boolean z10) {
        int i10;
        if (this.f33803a == 0) {
            return z10 ? JsonUtils.EMPTY_JSON : "";
        }
        StringBuilder sb = new StringBuilder(32);
        if (z10) {
            sb.append('{');
        }
        K[] kArr = this.f33804b;
        int[] iArr = this.f33805c;
        int length = kArr.length;
        while (true) {
            i10 = length - 1;
            if (length > 0) {
                K k10 = kArr[i10];
                if (k10 != null) {
                    sb.append(k10);
                    sb.append(C5139z5.U);
                    sb.append(iArr[i10]);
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
                sb.append(iArr[i11]);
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

    public y(int i10, float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f10);
        }
        this.f33806d = f10;
        int iP = a0.p(i10, f10);
        this.f33807e = (int) (iP * f10);
        int i11 = iP - 1;
        this.f33809g = i11;
        this.f33808f = Long.numberOfLeadingZeros(i11);
        this.f33804b = (K[]) new Object[iP];
        this.f33805c = new int[iP];
    }
}
