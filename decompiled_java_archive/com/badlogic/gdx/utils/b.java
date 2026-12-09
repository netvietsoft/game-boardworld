package com.badlogic.gdx.utils;

import com.applovin.shadow.okhttp3.HttpUrl;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class b<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f33588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient a<T> f33591d;

    public static class a<T> implements Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T> f33592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f33593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient C0105b<T> f33594c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public transient C0105b<T> f33595d;

        public a(b<T> bVar) {
            this(bVar, true);
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0105b<T> iterator() {
            if (i.f33637a) {
                return new C0105b<>(this.f33592a, this.f33593b);
            }
            if (this.f33594c == null) {
                this.f33594c = new C0105b<>(this.f33592a, this.f33593b);
                this.f33595d = new C0105b<>(this.f33592a, this.f33593b);
            }
            C0105b<T> c0105b = this.f33594c;
            if (!c0105b.f33599d) {
                c0105b.f33598c = 0;
                c0105b.f33599d = true;
                this.f33595d.f33599d = false;
                return c0105b;
            }
            C0105b<T> c0105b2 = this.f33595d;
            c0105b2.f33598c = 0;
            c0105b2.f33599d = true;
            c0105b.f33599d = false;
            return c0105b2;
        }

        public a(b<T> bVar, boolean z10) {
            this.f33592a = bVar;
            this.f33593b = z10;
        }
    }

    /* JADX INFO: renamed from: com.badlogic.gdx.utils.b$b, reason: collision with other inner class name */
    public static class C0105b<T> implements Iterator<T>, Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T> f33596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f33597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33599d = true;

        public C0105b(b<T> bVar, boolean z10) {
            this.f33596a = bVar;
            this.f33597b = z10;
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0105b<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33599d) {
                return this.f33598c < this.f33596a.f33589b;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public T next() {
            int i10 = this.f33598c;
            b<T> bVar = this.f33596a;
            if (i10 >= bVar.f33589b) {
                throw new NoSuchElementException(String.valueOf(this.f33598c));
            }
            if (!this.f33599d) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            T[] tArr = bVar.f33588a;
            this.f33598c = i10 + 1;
            return tArr[i10];
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f33597b) {
                throw new GdxRuntimeException("Remove not allowed.");
            }
            int i10 = this.f33598c - 1;
            this.f33598c = i10;
            this.f33596a.t(i10);
        }
    }

    public b() {
        this(true, 16);
    }

    public static <T> b<T> H(T... tArr) {
        return new b<>(tArr);
    }

    public T[] A() {
        int length = this.f33588a.length;
        int i10 = this.f33589b;
        if (length != i10) {
            w(i10);
        }
        return this.f33588a;
    }

    public void B() {
        T[] tArr = this.f33588a;
        for (int i10 = this.f33589b - 1; i10 >= 0; i10--) {
            int iT = com.badlogic.gdx.math.f.t(i10);
            T t10 = tArr[i10];
            tArr[i10] = tArr[iT];
            tArr[iT] = t10;
        }
    }

    public void C() {
        o0.a().b(this.f33588a, 0, this.f33589b);
    }

    public void D(int i10, int i11) {
        int i12 = this.f33589b;
        if (i10 >= i12) {
            throw new IndexOutOfBoundsException("first can't be >= size: " + i10 + " >= " + this.f33589b);
        }
        if (i11 < i12) {
            T[] tArr = this.f33588a;
            T t10 = tArr[i10];
            tArr[i10] = tArr[i11];
            tArr[i11] = t10;
            return;
        }
        throw new IndexOutOfBoundsException("second can't be >= size: " + i11 + " >= " + this.f33589b);
    }

    public T[] E(e<T[]> eVar) {
        T[] tArr = eVar.get(this.f33589b);
        System.arraycopy(this.f33588a, 0, tArr, 0, this.f33589b);
        return tArr;
    }

    public String F(String str) {
        if (this.f33589b == 0) {
            return "";
        }
        T[] tArr = this.f33588a;
        StringBuilder sb = new StringBuilder(32);
        sb.append(tArr[0]);
        for (int i10 = 1; i10 < this.f33589b; i10++) {
            sb.append(str);
            sb.append(tArr[i10]);
        }
        return sb.toString();
    }

    public void G(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("newSize must be >= 0: " + i10);
        }
        if (this.f33589b <= i10) {
            return;
        }
        for (int i11 = i10; i11 < this.f33589b; i11++) {
            this.f33588a[i11] = null;
        }
        this.f33589b = i10;
    }

    public void a(T t10) {
        T[] tArrW = this.f33588a;
        int i10 = this.f33589b;
        if (i10 == tArrW.length) {
            tArrW = w(Math.max(8, (int) (i10 * 1.75f)));
        }
        int i11 = this.f33589b;
        this.f33589b = i11 + 1;
        tArrW[i11] = t10;
    }

    public void b(b<? extends T> bVar) {
        e(bVar.f33588a, 0, bVar.f33589b);
    }

    public void c(b<? extends T> bVar, int i10, int i11) {
        if (i10 + i11 <= bVar.f33589b) {
            e(bVar.f33588a, i10, i11);
            return;
        }
        throw new IllegalArgumentException("start + count must be <= size: " + i10 + " + " + i11 + " <= " + bVar.f33589b);
    }

    public void clear() {
        Arrays.fill(this.f33588a, 0, this.f33589b, (Object) null);
        this.f33589b = 0;
    }

    public void d(T... tArr) {
        e(tArr, 0, tArr.length);
    }

    public void e(T[] tArr, int i10, int i11) {
        T[] tArrW = this.f33588a;
        int i12 = this.f33589b + i11;
        if (i12 > tArrW.length) {
            tArrW = w(Math.max(Math.max(8, i12), (int) (this.f33589b * 1.75f)));
        }
        System.arraycopy(tArr, i10, tArrW, this.f33589b, i11);
        this.f33589b = i12;
    }

    public boolean equals(Object obj) {
        int i10;
        if (obj == this) {
            return true;
        }
        if (!this.f33590c || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!bVar.f33590c || (i10 = this.f33589b) != bVar.f33589b) {
            return false;
        }
        T[] tArr = this.f33588a;
        T[] tArr2 = bVar.f33588a;
        for (int i11 = 0; i11 < i10; i11++) {
            T t10 = tArr[i11];
            T t11 = tArr2[i11];
            if (t10 == null) {
                if (t11 != null) {
                    return false;
                }
            } else {
                if (!t10.equals(t11)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean f(T t10, boolean z10) {
        T[] tArr = this.f33588a;
        int i10 = this.f33589b - 1;
        if (z10 || t10 == null) {
            while (i10 >= 0) {
                int i11 = i10 - 1;
                if (tArr[i10] == t10) {
                    return true;
                }
                i10 = i11;
            }
            return false;
        }
        while (i10 >= 0) {
            int i12 = i10 - 1;
            if (t10.equals(tArr[i10])) {
                return true;
            }
            i10 = i12;
        }
        return false;
    }

    public T first() {
        if (this.f33589b != 0) {
            return this.f33588a[0];
        }
        throw new IllegalStateException("Array is empty.");
    }

    public T get(int i10) {
        if (i10 < this.f33589b) {
            return this.f33588a[i10];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33589b);
    }

    public int hashCode() {
        if (!this.f33590c) {
            return super.hashCode();
        }
        T[] tArr = this.f33588a;
        int i10 = this.f33589b;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode *= 31;
            T t10 = tArr[i11];
            if (t10 != null) {
                iHashCode += t10.hashCode();
            }
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.f33589b == 0;
    }

    public T[] k(int i10) {
        if (i10 >= 0) {
            int i11 = this.f33589b + i10;
            if (i11 > this.f33588a.length) {
                w(Math.max(Math.max(8, i11), (int) (this.f33589b * 1.75f)));
            }
            return this.f33588a;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i10);
    }

    public int l(T t10, boolean z10) {
        T[] tArr = this.f33588a;
        int i10 = 0;
        if (z10 || t10 == null) {
            int i11 = this.f33589b;
            while (i10 < i11) {
                if (tArr[i10] == t10) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int i12 = this.f33589b;
        while (i10 < i12) {
            if (t10.equals(tArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public void n(int i10, T t10) {
        int i11 = this.f33589b;
        if (i10 > i11) {
            throw new IndexOutOfBoundsException("index can't be > size: " + i10 + " > " + this.f33589b);
        }
        T[] tArrW = this.f33588a;
        if (i11 == tArrW.length) {
            tArrW = w(Math.max(8, (int) (i11 * 1.75f)));
        }
        if (this.f33590c) {
            System.arraycopy(tArrW, i10, tArrW, i10 + 1, this.f33589b - i10);
        } else {
            tArrW[this.f33589b] = tArrW[i10];
        }
        this.f33589b++;
        tArrW[i10] = t10;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C0105b<T> iterator() {
        if (i.f33637a) {
            return new C0105b<>(this, true);
        }
        if (this.f33591d == null) {
            this.f33591d = new a<>(this);
        }
        return this.f33591d.iterator();
    }

    public boolean p() {
        return this.f33589b > 0;
    }

    public T peek() {
        int i10 = this.f33589b;
        if (i10 != 0) {
            return this.f33588a[i10 - 1];
        }
        throw new IllegalStateException("Array is empty.");
    }

    public T pop() {
        int i10 = this.f33589b;
        if (i10 == 0) {
            throw new IllegalStateException("Array is empty.");
        }
        int i11 = i10 - 1;
        this.f33589b = i11;
        T[] tArr = this.f33588a;
        T t10 = tArr[i11];
        tArr[i11] = null;
        return t10;
    }

    public T r() {
        int i10 = this.f33589b;
        if (i10 == 0) {
            return null;
        }
        return this.f33588a[com.badlogic.gdx.math.f.u(0, i10 - 1)];
    }

    public boolean s(b<? extends T> bVar, boolean z10) {
        int i10;
        int i11 = this.f33589b;
        T[] tArr = this.f33588a;
        if (z10) {
            int i12 = bVar.f33589b;
            i10 = i11;
            for (int i13 = 0; i13 < i12; i13++) {
                T t10 = bVar.get(i13);
                for (int i14 = 0; i14 < i10; i14++) {
                    if (t10 == tArr[i14]) {
                        t(i14);
                        i10--;
                        break;
                    }
                }
            }
        } else {
            int i15 = bVar.f33589b;
            i10 = i11;
            for (int i16 = 0; i16 < i15; i16++) {
                T t11 = bVar.get(i16);
                for (int i17 = 0; i17 < i10; i17++) {
                    if (t11.equals(tArr[i17])) {
                        t(i17);
                        i10--;
                        break;
                    }
                }
            }
        }
        return i10 != i11;
    }

    public void sort(Comparator<? super T> comparator) {
        o0.a().c(this.f33588a, comparator, 0, this.f33589b);
    }

    public T t(int i10) {
        int i11 = this.f33589b;
        if (i10 >= i11) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33589b);
        }
        T[] tArr = this.f33588a;
        T t10 = tArr[i10];
        int i12 = i11 - 1;
        this.f33589b = i12;
        if (this.f33590c) {
            System.arraycopy(tArr, i10 + 1, tArr, i10, i12 - i10);
        } else {
            tArr[i10] = tArr[i12];
        }
        tArr[this.f33589b] = null;
        return t10;
    }

    public T[] toArray() {
        return (T[]) Arrays.copyOf(this.f33588a, this.f33589b);
    }

    public String toString() {
        if (this.f33589b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        T[] tArr = this.f33588a;
        StringBuilder sb = new StringBuilder(32);
        sb.append('[');
        sb.append(tArr[0]);
        for (int i10 = 1; i10 < this.f33589b; i10++) {
            sb.append(", ");
            sb.append(tArr[i10]);
        }
        sb.append(']');
        return sb.toString();
    }

    public void u(int i10, int i11) {
        int i12 = this.f33589b;
        if (i11 >= i12) {
            throw new IndexOutOfBoundsException("end can't be >= size: " + i11 + " >= " + this.f33589b);
        }
        if (i10 > i11) {
            throw new IndexOutOfBoundsException("start can't be > end: " + i10 + " > " + i11);
        }
        T[] tArr = this.f33588a;
        int i13 = (i11 - i10) + 1;
        int i14 = i12 - i13;
        if (this.f33590c) {
            int i15 = i13 + i10;
            System.arraycopy(tArr, i15, tArr, i10, i12 - i15);
        } else {
            int iMax = Math.max(i14, i11 + 1);
            System.arraycopy(tArr, iMax, tArr, i10, i12 - iMax);
        }
        for (int i16 = i14; i16 < i12; i16++) {
            tArr[i16] = null;
        }
        this.f33589b = i14;
    }

    public boolean v(T t10, boolean z10) {
        T[] tArr = this.f33588a;
        if (z10 || t10 == null) {
            int i10 = this.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (tArr[i11] == t10) {
                    t(i11);
                    return true;
                }
            }
        } else {
            int i12 = this.f33589b;
            for (int i13 = 0; i13 < i12; i13++) {
                if (t10.equals(tArr[i13])) {
                    t(i13);
                    return true;
                }
            }
        }
        return false;
    }

    public T[] w(int i10) {
        T[] tArr = (T[]) Arrays.copyOf(this.f33588a, i10);
        this.f33588a = tArr;
        return tArr;
    }

    public void x() {
        T[] tArr = this.f33588a;
        int i10 = this.f33589b;
        int i11 = i10 - 1;
        int i12 = i10 / 2;
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i11 - i13;
            T t10 = tArr[i13];
            tArr[i13] = tArr[i14];
            tArr[i14] = t10;
        }
    }

    public void y(int i10, T t10) {
        if (i10 < this.f33589b) {
            this.f33588a[i10] = t10;
            return;
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33589b);
    }

    public T[] z(int i10) {
        G(i10);
        if (i10 > this.f33588a.length) {
            w(Math.max(8, i10));
        }
        this.f33589b = i10;
        return this.f33588a;
    }

    public b(int i10) {
        this(true, i10);
    }

    public b(boolean z10, int i10) {
        this(z10, i10, e.b());
    }

    public b(boolean z10, int i10, e<T[]> eVar) {
        this.f33590c = z10;
        this.f33588a = eVar.get(i10);
    }

    public b(e<T[]> eVar) {
        this(true, 16, eVar);
    }

    public b(b<? extends T> bVar) {
        this.f33588a = (T[]) Arrays.copyOf(bVar.f33588a, bVar.f33589b);
        this.f33590c = bVar.f33590c;
        this.f33589b = bVar.f33589b;
    }

    public b(T[] tArr) {
        this(true, tArr, 0, tArr.length);
    }

    public b(boolean z10, T[] tArr, int i10, int i11) {
        this.f33588a = (T[]) Arrays.copyOfRange(tArr, i10, i10 + i11);
        this.f33590c = z10;
        this.f33589b = i11;
    }
}
