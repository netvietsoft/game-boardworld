package com.badlogic.gdx.utils;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C5139z5;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class c<K, V> implements Iterable<z.b<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K[] f33604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V[] f33605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient a f33608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient a f33609f;

    public static class a<K, V> implements Iterable<z.b<K, V>>, Iterator<z.b<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<K, V> f33610a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33612c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public z.b<K, V> f33611b = new z.b<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33613d = true;

        public a(c<K, V> cVar) {
            this.f33610a = cVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public z.b<K, V> next() {
            int i10 = this.f33612c;
            c<K, V> cVar = this.f33610a;
            if (i10 >= cVar.f33606c) {
                throw new NoSuchElementException(String.valueOf(this.f33612c));
            }
            if (!this.f33613d) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            z.b<K, V> bVar = this.f33611b;
            bVar.f33835a = cVar.f33604a[i10];
            V[] vArr = cVar.f33605b;
            this.f33612c = i10 + 1;
            bVar.f33836b = vArr[i10];
            return bVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33613d) {
                return this.f33612c < this.f33610a.f33606c;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.lang.Iterable
        public Iterator<z.b<K, V>> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i10 = this.f33612c - 1;
            this.f33612c = i10;
            this.f33610a.f(i10);
        }
    }

    public c() {
        this(true, 16);
    }

    public a<K, V> a() {
        if (i.f33637a) {
            return new a<>(this);
        }
        if (this.f33608e == null) {
            this.f33608e = new a(this);
            this.f33609f = new a(this);
        }
        a<K, V> aVar = this.f33608e;
        if (!aVar.f33613d) {
            aVar.f33612c = 0;
            aVar.f33613d = true;
            this.f33609f.f33613d = false;
            return aVar;
        }
        a<K, V> aVar2 = this.f33609f;
        aVar2.f33612c = 0;
        aVar2.f33613d = true;
        aVar.f33613d = false;
        return aVar2;
    }

    public V b(K k10) {
        return c(k10, null);
    }

    public V c(K k10, V v10) {
        K[] kArr = this.f33604a;
        int i10 = this.f33606c - 1;
        if (k10 == null) {
            while (i10 >= 0) {
                if (kArr[i10] == k10) {
                    return this.f33605b[i10];
                }
                i10--;
            }
        } else {
            while (i10 >= 0) {
                if (k10.equals(kArr[i10])) {
                    return this.f33605b[i10];
                }
                i10--;
            }
        }
        return v10;
    }

    public int d(K k10) {
        K[] kArr = this.f33604a;
        int i10 = 0;
        if (k10 == null) {
            int i11 = this.f33606c;
            while (i10 < i11) {
                if (kArr[i10] == k10) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int i12 = this.f33606c;
        while (i10 < i12) {
            if (k10.equals(kArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public int e(K k10, V v10) {
        int iD = d(k10);
        if (iD == -1) {
            int i10 = this.f33606c;
            if (i10 == this.f33604a.length) {
                k(Math.max(8, (int) (i10 * 1.75f)));
            }
            iD = this.f33606c;
            this.f33606c = iD + 1;
        }
        this.f33604a[iD] = k10;
        this.f33605b[iD] = v10;
        return iD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        int i10 = cVar.f33606c;
        int i11 = this.f33606c;
        if (i10 != i11) {
            return false;
        }
        K[] kArr = this.f33604a;
        V[] vArr = this.f33605b;
        for (int i12 = 0; i12 < i11; i12++) {
            K k10 = kArr[i12];
            V v10 = vArr[i12];
            if (v10 == null) {
                if (cVar.c(k10, z.f33820n) != null) {
                    return false;
                }
            } else if (!v10.equals(cVar.b(k10))) {
                return false;
            }
        }
        return true;
    }

    public void f(int i10) {
        int i11 = this.f33606c;
        if (i10 >= i11) {
            throw new IndexOutOfBoundsException(String.valueOf(i10));
        }
        K[] kArr = this.f33604a;
        int i12 = i11 - 1;
        this.f33606c = i12;
        if (this.f33607d) {
            int i13 = i10 + 1;
            System.arraycopy(kArr, i13, kArr, i10, i12 - i10);
            V[] vArr = this.f33605b;
            System.arraycopy(vArr, i13, vArr, i10, this.f33606c - i10);
        } else {
            kArr[i10] = kArr[i12];
            V[] vArr2 = this.f33605b;
            vArr2[i10] = vArr2[i12];
        }
        int i14 = this.f33606c;
        kArr[i14] = null;
        this.f33605b[i14] = null;
    }

    public int hashCode() {
        K[] kArr = this.f33604a;
        V[] vArr = this.f33605b;
        int i10 = this.f33606c;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            K k10 = kArr[i11];
            V v10 = vArr[i11];
            if (k10 != null) {
                iHashCode += k10.hashCode() * 31;
            }
            if (v10 != null) {
                iHashCode += v10.hashCode();
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<z.b<K, V>> iterator() {
        return a();
    }

    public void k(int i10) {
        this.f33604a = (K[]) Arrays.copyOf(this.f33604a, i10);
        this.f33605b = (V[]) Arrays.copyOf(this.f33605b, i10);
    }

    public String toString() {
        if (this.f33606c == 0) {
            return JsonUtils.EMPTY_JSON;
        }
        K[] kArr = this.f33604a;
        V[] vArr = this.f33605b;
        StringBuilder sb = new StringBuilder(32);
        sb.append('{');
        sb.append(kArr[0]);
        sb.append(C5139z5.U);
        sb.append(vArr[0]);
        for (int i10 = 1; i10 < this.f33606c; i10++) {
            sb.append(", ");
            sb.append(kArr[i10]);
            sb.append(C5139z5.U);
            sb.append(vArr[i10]);
        }
        sb.append('}');
        return sb.toString();
    }

    public c(boolean z10, int i10) {
        this(z10, i10, e.b(), e.b());
    }

    public c(boolean z10, int i10, e<K[]> eVar, e<V[]> eVar2) {
        this.f33607d = z10;
        this.f33604a = eVar.get(i10);
        this.f33605b = eVar2.get(i10);
    }
}
