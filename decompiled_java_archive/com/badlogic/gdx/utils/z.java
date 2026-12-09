package com.badlogic.gdx.utils;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C5139z5;
import com.ironsource.U3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class z<K, V> implements Iterable<b<K, V>> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f33820n = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K[] f33822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V[] f33823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient a f33828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient a f33829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient e f33830j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient e f33831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient c f33832l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public transient c f33833m;

    public static class a<K, V> extends d<K, V, b<K, V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b<K, V> f33834f;

        public a(z<K, V> zVar) {
            super(zVar);
            this.f33834f = new b<>();
        }

        @Override // com.badlogic.gdx.utils.z.d
        public /* bridge */ /* synthetic */ void c() {
            super.c();
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a<K, V> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b<K, V> next() {
            if (!this.f33837a) {
                throw new NoSuchElementException();
            }
            if (!this.f33841e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            z<K, V> zVar = this.f33838b;
            K[] kArr = zVar.f33822b;
            b<K, V> bVar = this.f33834f;
            int i10 = this.f33839c;
            bVar.f33835a = kArr[i10];
            bVar.f33836b = zVar.f33823c[i10];
            this.f33840d = i10;
            b();
            return this.f33834f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33841e) {
                return this.f33837a;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // com.badlogic.gdx.utils.z.d, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public K f33835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f33836b;

        public String toString() {
            return this.f33835a + U3.j.f49337b + this.f33836b;
        }
    }

    public static class c<K> extends d<K, Object, K> {
        public c(z<K, ?> zVar) {
            super(zVar);
        }

        @Override // com.badlogic.gdx.utils.z.d
        public /* bridge */ /* synthetic */ void c() {
            super.c();
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public c<K> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33841e) {
                return this.f33837a;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        public K next() {
            if (!this.f33837a) {
                throw new NoSuchElementException();
            }
            if (!this.f33841e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            K[] kArr = this.f33838b.f33822b;
            int i10 = this.f33839c;
            K k10 = kArr[i10];
            this.f33840d = i10;
            b();
            return k10;
        }

        @Override // com.badlogic.gdx.utils.z.d, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static abstract class d<K, V, I> implements Iterable<I>, Iterator<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z<K, V> f33838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33840d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33841e = true;

        public d(z<K, V> zVar) {
            this.f33838b = zVar;
            c();
        }

        public void b() {
            int i10;
            K[] kArr = this.f33838b.f33822b;
            int length = kArr.length;
            do {
                i10 = this.f33839c + 1;
                this.f33839c = i10;
                if (i10 >= length) {
                    this.f33837a = false;
                    return;
                }
            } while (kArr[i10] == null);
            this.f33837a = true;
        }

        public void c() {
            this.f33840d = -1;
            this.f33839c = -1;
            b();
        }

        public void remove() {
            int i10 = this.f33840d;
            if (i10 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            z<K, V> zVar = this.f33838b;
            K[] kArr = zVar.f33822b;
            V[] vArr = zVar.f33823c;
            int i11 = zVar.f33827g;
            int i12 = i10 + 1;
            while (true) {
                int i13 = i12 & i11;
                K k10 = kArr[i13];
                if (k10 == null) {
                    break;
                }
                int iP = this.f33838b.p(k10);
                if (((i13 - iP) & i11) > ((i10 - iP) & i11)) {
                    kArr[i10] = k10;
                    vArr[i10] = vArr[i13];
                    i10 = i13;
                }
                i12 = i13 + 1;
            }
            kArr[i10] = null;
            vArr[i10] = null;
            this.f33838b.f33821a--;
            if (i10 != this.f33840d) {
                this.f33839c--;
            }
            this.f33840d = -1;
        }
    }

    public static class e<V> extends d<Object, V, V> {
        public e(z<?, V> zVar) {
            super(zVar);
        }

        @Override // com.badlogic.gdx.utils.z.d
        public /* bridge */ /* synthetic */ void c() {
            super.c();
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public e<V> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33841e) {
                return this.f33837a;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        public V next() {
            if (!this.f33837a) {
                throw new NoSuchElementException();
            }
            if (!this.f33841e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            V[] vArr = this.f33838b.f33823c;
            int i10 = this.f33839c;
            V v10 = vArr[i10];
            this.f33840d = i10;
            b();
            return v10;
        }

        @Override // com.badlogic.gdx.utils.z.d, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public z() {
        this(51, 0.8f);
    }

    public void b(int i10) {
        int iP = a0.p(i10, this.f33824d);
        if (this.f33822b.length <= iP) {
            clear();
        } else {
            this.f33821a = 0;
            u(iP);
        }
    }

    public boolean c(K k10) {
        return o(k10) >= 0;
    }

    public void clear() {
        if (this.f33821a == 0) {
            return;
        }
        this.f33821a = 0;
        Arrays.fill(this.f33822b, (Object) null);
        Arrays.fill(this.f33823c, (Object) null);
    }

    public a<K, V> d() {
        if (i.f33637a) {
            return new a<>(this);
        }
        if (this.f33828h == null) {
            this.f33828h = new a(this);
            this.f33829i = new a(this);
        }
        a aVar = this.f33828h;
        if (aVar.f33841e) {
            this.f33829i.c();
            a<K, V> aVar2 = this.f33829i;
            aVar2.f33841e = true;
            this.f33828h.f33841e = false;
            return aVar2;
        }
        aVar.c();
        a<K, V> aVar3 = this.f33828h;
        aVar3.f33841e = true;
        this.f33829i.f33841e = false;
        return aVar3;
    }

    public K e(Object obj, boolean z10) {
        V[] vArr = this.f33823c;
        if (obj == null) {
            K[] kArr = this.f33822b;
            for (int length = vArr.length - 1; length >= 0; length--) {
                K k10 = kArr[length];
                if (k10 != null && vArr[length] == null) {
                    return k10;
                }
            }
            return null;
        }
        if (z10) {
            for (int length2 = vArr.length - 1; length2 >= 0; length2--) {
                if (vArr[length2] == obj) {
                    return this.f33822b[length2];
                }
            }
            return null;
        }
        for (int length3 = vArr.length - 1; length3 >= 0; length3--) {
            if (obj.equals(vArr[length3])) {
                return this.f33822b[length3];
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (zVar.f33821a != this.f33821a) {
            return false;
        }
        K[] kArr = this.f33822b;
        V[] vArr = this.f33823c;
        int length = kArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            K k10 = kArr[i10];
            if (k10 != null) {
                V v10 = vArr[i10];
                if (v10 == null) {
                    if (zVar.k(k10, f33820n) != null) {
                        return false;
                    }
                } else if (!v10.equals(zVar.f(k10))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends K> V f(T t10) {
        int iO = o(t10);
        if (iO < 0) {
            return null;
        }
        return this.f33823c[iO];
    }

    public int hashCode() {
        int iHashCode = this.f33821a;
        K[] kArr = this.f33822b;
        V[] vArr = this.f33823c;
        int length = kArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            K k10 = kArr[i10];
            if (k10 != null) {
                iHashCode += k10.hashCode();
                V v10 = vArr[i10];
                if (v10 != null) {
                    iHashCode += v10.hashCode();
                }
            }
        }
        return iHashCode;
    }

    public V k(K k10, V v10) {
        int iO = o(k10);
        return iO < 0 ? v10 : this.f33823c[iO];
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public a<K, V> iterator() {
        return d();
    }

    public c<K> n() {
        if (i.f33637a) {
            return new c<>(this);
        }
        if (this.f33832l == null) {
            this.f33832l = new c(this);
            this.f33833m = new c(this);
        }
        c cVar = this.f33832l;
        if (cVar.f33841e) {
            this.f33833m.c();
            c<K> cVar2 = this.f33833m;
            cVar2.f33841e = true;
            this.f33832l.f33841e = false;
            return cVar2;
        }
        cVar.c();
        c<K> cVar3 = this.f33832l;
        cVar3.f33841e = true;
        this.f33833m.f33841e = false;
        return cVar3;
    }

    public int o(K k10) {
        if (k10 == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        K[] kArr = this.f33822b;
        int iP = p(k10);
        while (true) {
            K k11 = kArr[iP];
            if (k11 == null) {
                return -(iP + 1);
            }
            if (k11.equals(k10)) {
                return iP;
            }
            iP = (iP + 1) & this.f33827g;
        }
    }

    public int p(K k10) {
        return (int) ((((long) k10.hashCode()) * (-7046029254386353131L)) >>> this.f33826f);
    }

    public V r(K k10, V v10) {
        int iO = o(k10);
        if (iO >= 0) {
            V[] vArr = this.f33823c;
            V v11 = vArr[iO];
            vArr[iO] = v10;
            return v11;
        }
        int i10 = -(iO + 1);
        K[] kArr = this.f33822b;
        kArr[i10] = k10;
        this.f33823c[i10] = v10;
        int i11 = this.f33821a + 1;
        this.f33821a = i11;
        if (i11 < this.f33825e) {
            return null;
        }
        u(kArr.length << 1);
        return null;
    }

    public final void s(K k10, V v10) {
        K[] kArr = this.f33822b;
        int iP = p(k10);
        while (kArr[iP] != null) {
            iP = (iP + 1) & this.f33827g;
        }
        kArr[iP] = k10;
        this.f33823c[iP] = v10;
    }

    public V t(K k10) {
        int iO = o(k10);
        if (iO < 0) {
            return null;
        }
        K[] kArr = this.f33822b;
        V[] vArr = this.f33823c;
        V v10 = vArr[iO];
        int i10 = this.f33827g;
        int i11 = iO + 1;
        while (true) {
            int i12 = i11 & i10;
            K k11 = kArr[i12];
            if (k11 == null) {
                kArr[iO] = null;
                vArr[iO] = null;
                this.f33821a--;
                return v10;
            }
            int iP = p(k11);
            if (((i12 - iP) & i10) > ((iO - iP) & i10)) {
                kArr[iO] = k11;
                vArr[iO] = vArr[i12];
                iO = i12;
            }
            i11 = i12 + 1;
        }
    }

    public String toString() {
        return v(", ", true);
    }

    public final void u(int i10) {
        int length = this.f33822b.length;
        this.f33825e = (int) (i10 * this.f33824d);
        int i11 = i10 - 1;
        this.f33827g = i11;
        this.f33826f = Long.numberOfLeadingZeros(i11);
        K[] kArr = this.f33822b;
        V[] vArr = this.f33823c;
        this.f33822b = (K[]) new Object[i10];
        this.f33823c = (V[]) new Object[i10];
        if (this.f33821a > 0) {
            for (int i12 = 0; i12 < length; i12++) {
                K k10 = kArr[i12];
                if (k10 != null) {
                    s(k10, vArr[i12]);
                }
            }
        }
    }

    public String v(String str, boolean z10) {
        int i10;
        if (this.f33821a == 0) {
            return z10 ? JsonUtils.EMPTY_JSON : "";
        }
        StringBuilder sb = new StringBuilder(32);
        if (z10) {
            sb.append('{');
        }
        Object[] objArr = this.f33822b;
        Object[] objArr2 = this.f33823c;
        int length = objArr.length;
        while (true) {
            i10 = length - 1;
            if (length > 0) {
                Object obj = objArr[i10];
                if (obj != null) {
                    if (obj == this) {
                        obj = "(this)";
                    }
                    sb.append(obj);
                    sb.append(C5139z5.U);
                    Object obj2 = objArr2[i10];
                    if (obj2 == this) {
                        obj2 = "(this)";
                    }
                    sb.append(obj2);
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
            Object obj3 = objArr[i11];
            if (obj3 != null) {
                sb.append(str);
                if (obj3 == this) {
                    obj3 = "(this)";
                }
                sb.append(obj3);
                sb.append(C5139z5.U);
                Object obj4 = objArr2[i11];
                if (obj4 == this) {
                    obj4 = "(this)";
                }
                sb.append(obj4);
            }
            i10 = i11;
        }
        if (z10) {
            sb.append('}');
        }
        return sb.toString();
    }

    public e<V> w() {
        if (i.f33637a) {
            return new e<>(this);
        }
        if (this.f33830j == null) {
            this.f33830j = new e(this);
            this.f33831k = new e(this);
        }
        e eVar = this.f33830j;
        if (eVar.f33841e) {
            this.f33831k.c();
            e<V> eVar2 = this.f33831k;
            eVar2.f33841e = true;
            this.f33830j.f33841e = false;
            return eVar2;
        }
        eVar.c();
        e<V> eVar3 = this.f33830j;
        eVar3.f33841e = true;
        this.f33831k.f33841e = false;
        return eVar3;
    }

    public z(int i10) {
        this(i10, 0.8f);
    }

    public z(int i10, float f10) {
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f33824d = f10;
            int iP = a0.p(i10, f10);
            this.f33825e = (int) (iP * f10);
            int i11 = iP - 1;
            this.f33827g = i11;
            this.f33826f = Long.numberOfLeadingZeros(i11);
            this.f33822b = (K[]) new Object[iP];
            this.f33823c = (V[]) new Object[iP];
            return;
        }
        throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f10);
    }
}
