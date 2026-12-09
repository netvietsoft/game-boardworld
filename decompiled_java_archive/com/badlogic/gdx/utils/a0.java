package com.badlogic.gdx.utils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class a0<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T[] f33576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f33577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient a f33581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient a f33582h;

    public static class a<K> implements Iterable<K>, Iterator<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a0<K> f33584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33586d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33587e = true;

        public a(a0<K> a0Var) {
            this.f33584b = a0Var;
            d();
        }

        public final void b() {
            int i10;
            K[] kArr = this.f33584b.f33576b;
            int length = kArr.length;
            do {
                i10 = this.f33585c + 1;
                this.f33585c = i10;
                if (i10 >= length) {
                    this.f33583a = false;
                    return;
                }
            } while (kArr[i10] == null);
            this.f33583a = true;
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a<K> iterator() {
            return this;
        }

        public void d() {
            this.f33586d = -1;
            this.f33585c = -1;
            b();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33587e) {
                return this.f33583a;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public K next() {
            if (!this.f33583a) {
                throw new NoSuchElementException();
            }
            if (!this.f33587e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            K[] kArr = this.f33584b.f33576b;
            int i10 = this.f33585c;
            K k10 = kArr[i10];
            this.f33586d = i10;
            b();
            return k10;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i10 = this.f33586d;
            if (i10 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            a0<K> a0Var = this.f33584b;
            K[] kArr = a0Var.f33576b;
            int i11 = a0Var.f33580f;
            int i12 = i10 + 1;
            while (true) {
                int i13 = i12 & i11;
                K k10 = kArr[i13];
                if (k10 == null) {
                    break;
                }
                int iN = this.f33584b.n(k10);
                if (((i13 - iN) & i11) > ((i10 - iN) & i11)) {
                    kArr[i10] = k10;
                    i10 = i13;
                }
                i12 = i13 + 1;
            }
            kArr[i10] = null;
            this.f33584b.f33575a--;
            if (i10 != this.f33586d) {
                this.f33585c--;
            }
            this.f33586d = -1;
        }
    }

    public a0() {
        this(51, 0.8f);
    }

    public static int p(int i10, float f10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be >= 0: " + i10);
        }
        int iP = com.badlogic.gdx.math.f.p(Math.max(2, (int) Math.ceil(i10 / f10)));
        if (iP <= 1073741824) {
            return iP;
        }
        throw new IllegalArgumentException("The required capacity is too large: " + i10);
    }

    public boolean a(T... tArr) {
        return b(tArr, 0, tArr.length);
    }

    public boolean add(T t10) {
        int iL = l(t10);
        if (iL >= 0) {
            return false;
        }
        T[] tArr = this.f33576b;
        tArr[-(iL + 1)] = t10;
        int i10 = this.f33575a + 1;
        this.f33575a = i10;
        if (i10 >= this.f33578d) {
            o(tArr.length << 1);
        }
        return true;
    }

    public boolean b(T[] tArr, int i10, int i11) {
        e(i11);
        int i12 = this.f33575a;
        int i13 = i11 + i10;
        while (i10 < i13) {
            add(tArr[i10]);
            i10++;
        }
        return i12 != this.f33575a;
    }

    public final void c(T t10) {
        T[] tArr = this.f33576b;
        int iN = n(t10);
        while (tArr[iN] != null) {
            iN = (iN + 1) & this.f33580f;
        }
        tArr[iN] = t10;
    }

    public void clear() {
        if (this.f33575a == 0) {
            return;
        }
        this.f33575a = 0;
        Arrays.fill(this.f33576b, (Object) null);
    }

    public boolean contains(T t10) {
        return l(t10) >= 0;
    }

    public void d(int i10) {
        int iP = p(i10, this.f33577c);
        if (this.f33576b.length <= iP) {
            clear();
        } else {
            this.f33575a = 0;
            o(iP);
        }
    }

    public void e(int i10) {
        int iP = p(this.f33575a + i10, this.f33577c);
        if (this.f33576b.length < iP) {
            o(iP);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (a0Var.f33575a != this.f33575a) {
            return false;
        }
        for (T t10 : this.f33576b) {
            if (t10 != null && !a0Var.contains(t10)) {
                return false;
            }
        }
        return true;
    }

    public T f(T t10) {
        int iL = l(t10);
        if (iL < 0) {
            return null;
        }
        return this.f33576b[iL];
    }

    public T first() {
        for (T t10 : this.f33576b) {
            if (t10 != null) {
                return t10;
            }
        }
        throw new IllegalStateException("ObjectSet is empty.");
    }

    public int hashCode() {
        int iHashCode = this.f33575a;
        for (T t10 : this.f33576b) {
            if (t10 != null) {
                iHashCode += t10.hashCode();
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a<T> iterator() {
        if (i.f33637a) {
            return new a<>(this);
        }
        if (this.f33581g == null) {
            this.f33581g = new a(this);
            this.f33582h = new a(this);
        }
        a aVar = this.f33581g;
        if (aVar.f33587e) {
            this.f33582h.d();
            a<T> aVar2 = this.f33582h;
            aVar2.f33587e = true;
            this.f33581g.f33587e = false;
            return aVar2;
        }
        aVar.d();
        a<T> aVar3 = this.f33581g;
        aVar3.f33587e = true;
        this.f33582h.f33587e = false;
        return aVar3;
    }

    public int l(T t10) {
        if (t10 == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        T[] tArr = this.f33576b;
        int iN = n(t10);
        while (true) {
            T t11 = tArr[iN];
            if (t11 == null) {
                return -(iN + 1);
            }
            if (t11.equals(t10)) {
                return iN;
            }
            iN = (iN + 1) & this.f33580f;
        }
    }

    public int n(T t10) {
        return (int) ((((long) t10.hashCode()) * (-7046029254386353131L)) >>> this.f33579e);
    }

    public final void o(int i10) {
        int length = this.f33576b.length;
        this.f33578d = (int) (i10 * this.f33577c);
        int i11 = i10 - 1;
        this.f33580f = i11;
        this.f33579e = Long.numberOfLeadingZeros(i11);
        T[] tArr = this.f33576b;
        this.f33576b = (T[]) new Object[i10];
        if (this.f33575a > 0) {
            for (int i12 = 0; i12 < length; i12++) {
                T t10 = tArr[i12];
                if (t10 != null) {
                    c(t10);
                }
            }
        }
    }

    public String r(String str) {
        int i10;
        if (this.f33575a == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(32);
        Object[] objArr = this.f33576b;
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
                return sb.toString();
            }
            Object obj2 = objArr[i11];
            if (obj2 != null) {
                sb.append(str);
                if (obj2 == this) {
                    obj2 = "(this)";
                }
                sb.append(obj2);
            }
            i10 = i11;
        }
    }

    public boolean remove(T t10) {
        int iL = l(t10);
        if (iL < 0) {
            return false;
        }
        T[] tArr = this.f33576b;
        int i10 = this.f33580f;
        int i11 = iL + 1;
        while (true) {
            int i12 = i11 & i10;
            T t11 = tArr[i12];
            if (t11 == null) {
                tArr[iL] = null;
                this.f33575a--;
                return true;
            }
            int iN = n(t11);
            if (((i12 - iN) & i10) > ((iL - iN) & i10)) {
                tArr[iL] = t11;
                iL = i12;
            }
            i11 = i12 + 1;
        }
    }

    public String toString() {
        return '{' + r(", ") + '}';
    }

    public a0(int i10) {
        this(i10, 0.8f);
    }

    public a0(int i10, float f10) {
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f33577c = f10;
            int iP = p(i10, f10);
            this.f33578d = (int) (iP * f10);
            int i11 = iP - 1;
            this.f33580f = i11;
            this.f33579e = Long.numberOfLeadingZeros(i11);
            this.f33576b = (T[]) new Object[iP];
            return;
        }
        throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f10);
    }
}
