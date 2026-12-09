package com.badlogic.gdx.utils;

import com.applovin.shadow.okhttp3.HttpUrl;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class i0<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f33638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient a f33642e;

    public static class a<T> implements Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i0<T> f33643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f33644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f33645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f33646d;

        public a(i0<T> i0Var) {
            this(i0Var, true);
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            if (i.f33637a) {
                return new b(this.f33643a, this.f33644b);
            }
            if (this.f33645c == null) {
                this.f33645c = new b(this.f33643a, this.f33644b);
                this.f33646d = new b(this.f33643a, this.f33644b);
            }
            b bVar = this.f33645c;
            if (!bVar.f33650d) {
                bVar.f33649c = 0;
                bVar.f33650d = true;
                this.f33646d.f33650d = false;
                return bVar;
            }
            b bVar2 = this.f33646d;
            bVar2.f33649c = 0;
            bVar2.f33650d = true;
            bVar.f33650d = false;
            return bVar2;
        }

        public a(i0<T> i0Var, boolean z10) {
            this.f33643a = i0Var;
            this.f33644b = z10;
        }
    }

    public static class b<T> implements Iterator<T>, Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i0<T> f33647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f33648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33650d = true;

        public b(i0<T> i0Var, boolean z10) {
            this.f33647a = i0Var;
            this.f33648b = z10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33650d) {
                return this.f33649c < this.f33647a.f33641d;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public T next() {
            int i10 = this.f33649c;
            i0<T> i0Var = this.f33647a;
            if (i10 >= i0Var.f33641d) {
                throw new NoSuchElementException(String.valueOf(this.f33649c));
            }
            if (!this.f33650d) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            this.f33649c = i10 + 1;
            return i0Var.get(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f33648b) {
                throw new GdxRuntimeException("Remove not allowed.");
            }
            int i10 = this.f33649c - 1;
            this.f33649c = i10;
            this.f33647a.b(i10);
        }
    }

    public i0() {
        this(16);
    }

    public void addLast(T t10) {
        T[] tArr = this.f33638a;
        if (this.f33641d == tArr.length) {
            c(tArr.length << 1);
            tArr = this.f33638a;
        }
        int i10 = this.f33640c;
        int i11 = i10 + 1;
        this.f33640c = i11;
        tArr[i10] = t10;
        if (i11 == tArr.length) {
            this.f33640c = 0;
        }
        this.f33641d++;
    }

    public T b(int i10) {
        T t10;
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("index can't be < 0: " + i10);
        }
        if (i10 >= this.f33641d) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33641d);
        }
        T[] tArr = this.f33638a;
        int i11 = this.f33639b;
        int i12 = this.f33640c;
        int i13 = i10 + i11;
        if (i11 < i12) {
            t10 = tArr[i13];
            System.arraycopy(tArr, i13 + 1, tArr, i13, i12 - i13);
            tArr[i12] = null;
            this.f33640c--;
        } else if (i13 >= tArr.length) {
            int length = i13 - tArr.length;
            t10 = tArr[length];
            System.arraycopy(tArr, length + 1, tArr, length, i12 - length);
            this.f33640c--;
        } else {
            T t11 = tArr[i13];
            System.arraycopy(tArr, i11, tArr, i11 + 1, i13 - i11);
            tArr[i11] = null;
            int i14 = this.f33639b + 1;
            this.f33639b = i14;
            if (i14 == tArr.length) {
                this.f33639b = 0;
            }
            t10 = t11;
        }
        this.f33641d--;
        return t10;
    }

    public void c(int i10) {
        T[] tArr = this.f33638a;
        int i11 = this.f33639b;
        int i12 = this.f33640c;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i10);
        if (i11 < i12) {
            System.arraycopy(tArr, i11, tArr2, 0, i12 - i11);
        } else if (this.f33641d > 0) {
            int length = tArr.length - i11;
            System.arraycopy(tArr, i11, tArr2, 0, length);
            System.arraycopy(tArr, 0, tArr2, length, i12);
        }
        this.f33638a = tArr2;
        this.f33639b = 0;
        this.f33640c = this.f33641d;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0038  */
    /* JADX WARN: Code duplicated, block: B:26:0x003b  */
    /* JADX WARN: Code duplicated, block: B:34:0x003c A[SYNTHETIC] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        int i10 = this.f33641d;
        if (i0Var.f33641d != i10) {
            return false;
        }
        T[] tArr = this.f33638a;
        int length = tArr.length;
        T[] tArr2 = i0Var.f33638a;
        int length2 = tArr2.length;
        int i11 = this.f33639b;
        int i12 = i0Var.f33639b;
        for (int i13 = 0; i13 < i10; i13++) {
            T t10 = tArr[i11];
            T t11 = tArr2[i12];
            if (t10 == null) {
                if (t11 != null) {
                    return false;
                }
                i11++;
                i12++;
                if (i11 == length) {
                    i11 = 0;
                }
                if (i12 == length2) {
                    i12 = 0;
                }
            } else {
                if (!t10.equals(t11)) {
                    return false;
                }
                i11++;
                i12++;
                if (i11 == length) {
                    i11 = 0;
                }
                if (i12 == length2) {
                    i12 = 0;
                }
            }
        }
        return true;
    }

    public T get(int i10) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("index can't be < 0: " + i10);
        }
        if (i10 < this.f33641d) {
            T[] tArr = this.f33638a;
            int length = this.f33639b + i10;
            if (length >= tArr.length) {
                length -= tArr.length;
            }
            return tArr[length];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i10 + " >= " + this.f33641d);
    }

    public int hashCode() {
        int i10 = this.f33641d;
        T[] tArr = this.f33638a;
        int length = tArr.length;
        int i11 = this.f33639b;
        int iHashCode = i10 + 1;
        for (int i12 = 0; i12 < i10; i12++) {
            T t10 = tArr[i11];
            iHashCode *= 31;
            if (t10 != null) {
                iHashCode += t10.hashCode();
            }
            i11++;
            if (i11 == length) {
                i11 = 0;
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        if (i.f33637a) {
            return new b(this, true);
        }
        if (this.f33642e == null) {
            this.f33642e = new a(this);
        }
        return this.f33642e.iterator();
    }

    public String toString() {
        if (this.f33641d == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        T[] tArr = this.f33638a;
        int length = this.f33639b;
        int i10 = this.f33640c;
        StringBuilder sb = new StringBuilder(64);
        sb.append('[');
        sb.append(tArr[length]);
        while (true) {
            length = (length + 1) % tArr.length;
            if (length == i10) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(tArr[length]);
        }
    }

    public i0(int i10) {
        this(i10, e.b());
    }

    public i0(int i10, e<T[]> eVar) {
        this.f33639b = 0;
        this.f33640c = 0;
        this.f33641d = 0;
        this.f33638a = eVar.get(i10);
    }
}
