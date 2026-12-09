package com.badlogic.gdx.graphics;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.ironsource.U3;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterable<k>, Comparable<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k[] f33293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f33295c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33296d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33297e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a<k> f33298f;

    public static class a<T> implements Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T[] f33299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f33300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f33301c;

        public a(T[] tArr) {
            this.f33299a = tArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            if (com.badlogic.gdx.utils.i.f33637a) {
                return new b(this.f33299a);
            }
            if (this.f33300b == null) {
                this.f33300b = new b(this.f33299a);
                this.f33301c = new b(this.f33299a);
            }
            b bVar = this.f33300b;
            if (!bVar.f33304c) {
                bVar.f33303b = 0;
                bVar.f33304c = true;
                this.f33301c.f33304c = false;
                return bVar;
            }
            b bVar2 = this.f33301c;
            bVar2.f33303b = 0;
            bVar2.f33304c = true;
            bVar.f33304c = false;
            return bVar2;
        }
    }

    public static class b<T> implements Iterator<T>, Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T[] f33302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33304c = true;

        public b(T[] tArr) {
            this.f33302a = tArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33304c) {
                return this.f33303b < this.f33302a.length;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public T next() {
            int i10 = this.f33303b;
            T[] tArr = this.f33302a;
            if (i10 >= tArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f33303b));
            }
            if (!this.f33304c) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            this.f33303b = i10 + 1;
            return tArr[i10];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new GdxRuntimeException("Remove not allowed.");
        }
    }

    public l(k... kVarArr) {
        if (kVarArr.length == 0) {
            throw new IllegalArgumentException("attributes must be >= 1");
        }
        k[] kVarArr2 = new k[kVarArr.length];
        for (int i10 = 0; i10 < kVarArr.length; i10++) {
            kVarArr2[i10] = kVarArr[i10];
        }
        this.f33293a = kVarArr2;
        this.f33294b = a();
    }

    public final int a() {
        int i10 = 0;
        int iC = 0;
        while (true) {
            k[] kVarArr = this.f33293a;
            if (i10 >= kVarArr.length) {
                return iC;
            }
            k kVar = kVarArr[i10];
            kVar.f33289e = iC;
            iC += kVar.c();
            i10++;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        k[] kVarArr = this.f33293a;
        int length = kVarArr.length;
        k[] kVarArr2 = lVar.f33293a;
        if (length != kVarArr2.length) {
            return kVarArr.length - kVarArr2.length;
        }
        long jE = e();
        long jE2 = lVar.e();
        if (jE != jE2) {
            return jE < jE2 ? -1 : 1;
        }
        for (int length2 = this.f33293a.length - 1; length2 >= 0; length2--) {
            k kVar = this.f33293a[length2];
            k kVar2 = lVar.f33293a[length2];
            int i10 = kVar.f33285a;
            int i11 = kVar2.f33285a;
            if (i10 != i11) {
                return i10 - i11;
            }
            int i12 = kVar.f33291g;
            int i13 = kVar2.f33291g;
            if (i12 != i13) {
                return i12 - i13;
            }
            int i14 = kVar.f33286b;
            int i15 = kVar2.f33286b;
            if (i14 != i15) {
                return i14 - i15;
            }
            boolean z10 = kVar.f33287c;
            if (z10 != kVar2.f33287c) {
                return z10 ? 1 : -1;
            }
            int i16 = kVar.f33288d;
            int i17 = kVar2.f33288d;
            if (i16 != i17) {
                return i16 - i17;
            }
        }
        return 0;
    }

    public k d(int i10) {
        return this.f33293a[i10];
    }

    public long e() {
        if (this.f33295c == -1) {
            long j10 = 0;
            int i10 = 0;
            while (true) {
                k[] kVarArr = this.f33293a;
                if (i10 >= kVarArr.length) {
                    break;
                }
                j10 |= (long) kVarArr[i10].f33285a;
                i10++;
            }
            this.f33295c = j10;
        }
        return this.f33295c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f33293a.length != lVar.f33293a.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            k[] kVarArr = this.f33293a;
            if (i10 >= kVarArr.length) {
                return true;
            }
            if (!kVarArr[i10].a(lVar.f33293a[i10])) {
                return false;
            }
            i10++;
        }
    }

    public int hashCode() {
        long length = this.f33293a.length * 61;
        int i10 = 0;
        while (true) {
            k[] kVarArr = this.f33293a;
            if (i10 >= kVarArr.length) {
                return (int) (length ^ (length >> 32));
            }
            length = (length * 61) + ((long) kVarArr[i10].hashCode());
            i10++;
        }
    }

    @Override // java.lang.Iterable
    public Iterator<k> iterator() {
        if (this.f33298f == null) {
            this.f33298f = new a<>(this.f33293a);
        }
        return this.f33298f.iterator();
    }

    public int size() {
        return this.f33293a.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(U3.j.f49341d);
        for (int i10 = 0; i10 < this.f33293a.length; i10++) {
            sb.append("(");
            sb.append(this.f33293a[i10].f33290f);
            sb.append(", ");
            sb.append(this.f33293a[i10].f33285a);
            sb.append(", ");
            sb.append(this.f33293a[i10].f33286b);
            sb.append(", ");
            sb.append(this.f33293a[i10].f33289e);
            sb.append(")");
            sb.append("\n");
        }
        sb.append(U3.j.f49343e);
        return sb.toString();
    }
}
