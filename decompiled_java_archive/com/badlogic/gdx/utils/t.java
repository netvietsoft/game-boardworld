package com.badlogic.gdx.utils;

import com.ironsource.U3;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class t<V> implements Iterable<b<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f33722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V[] f33723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f33724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f33726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient a f33730j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient a f33731k;

    public static class a<V> extends c<V> implements Iterable<b<V>>, Iterator<b<V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b<V> f33732f;

        public a(t tVar) {
            super(tVar);
            this.f33732f = new b<>();
        }

        @Override // com.badlogic.gdx.utils.t.c
        public /* bridge */ /* synthetic */ void c() {
            super.c();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b<V> next() {
            if (!this.f33735a) {
                throw new NoSuchElementException();
            }
            if (!this.f33739e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            t<V> tVar = this.f33736b;
            int[] iArr = tVar.f33722b;
            int i10 = this.f33737c;
            if (i10 == -1) {
                b<V> bVar = this.f33732f;
                bVar.f33733a = 0;
                bVar.f33734b = tVar.f33724d;
            } else {
                b<V> bVar2 = this.f33732f;
                bVar2.f33733a = iArr[i10];
                bVar2.f33734b = tVar.f33723c[i10];
            }
            this.f33738d = i10;
            b();
            return this.f33732f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33739e) {
                return this.f33735a;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.lang.Iterable
        public Iterator<b<V>> iterator() {
            return this;
        }

        @Override // com.badlogic.gdx.utils.t.c, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f33734b;

        public String toString() {
            return this.f33733a + U3.j.f49337b + this.f33734b;
        }
    }

    public static class c<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t<V> f33736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33739e = true;

        public c(t<V> tVar) {
            this.f33736b = tVar;
            c();
        }

        public void b() {
            int i10;
            int[] iArr = this.f33736b.f33722b;
            int length = iArr.length;
            do {
                i10 = this.f33737c + 1;
                this.f33737c = i10;
                if (i10 >= length) {
                    this.f33735a = false;
                    return;
                }
            } while (iArr[i10] == 0);
            this.f33735a = true;
        }

        public void c() {
            this.f33738d = -2;
            this.f33737c = -1;
            if (this.f33736b.f33725e) {
                this.f33735a = true;
            } else {
                b();
            }
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0023  */
        /* JADX WARN: Code duplicated, block: B:13:0x0031  */
        /* JADX WARN: Code duplicated, block: B:17:0x0043  */
        /* JADX WARN: Code duplicated, block: B:20:0x0055  */
        /* JADX WARN: Code duplicated, block: B:22:0x003b A[EDGE_INSN: B:22:0x003b->B:15:0x003b BREAK  A[LOOP:0: B:9:0x001e->B:14:0x0038], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:24:0x0038 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0012 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        public void remove() {
            int[] iArr;
            V[] vArr;
            int i10;
            int i11;
            int i12;
            int i13;
            int iD;
            int i14 = this.f33738d;
            if (i14 == -1) {
                t<V> tVar = this.f33736b;
                if (tVar.f33725e) {
                    tVar.f33725e = false;
                    tVar.f33724d = null;
                } else {
                    if (i14 >= 0) {
                        throw new IllegalStateException("next must be called before remove.");
                    }
                    t<V> tVar2 = this.f33736b;
                    iArr = tVar2.f33722b;
                    vArr = tVar2.f33723c;
                    i10 = tVar2.f33729i;
                    i11 = i14 + 1;
                    while (true) {
                        i12 = i11 & i10;
                        i13 = iArr[i12];
                        if (i13 != 0) {
                            break;
                        }
                        iD = this.f33736b.d(i13);
                        if (((i12 - iD) & i10) > ((i14 - iD) & i10)) {
                            iArr[i14] = i13;
                            vArr[i14] = vArr[i12];
                            i14 = i12;
                        }
                        i11 = i12 + 1;
                    }
                    iArr[i14] = 0;
                    vArr[i14] = null;
                    if (i14 != this.f33738d) {
                        this.f33737c--;
                    }
                }
            } else {
                if (i14 >= 0) {
                    throw new IllegalStateException("next must be called before remove.");
                }
                t<V> tVar3 = this.f33736b;
                iArr = tVar3.f33722b;
                vArr = tVar3.f33723c;
                i10 = tVar3.f33729i;
                i11 = i14 + 1;
                while (true) {
                    i12 = i11 & i10;
                    i13 = iArr[i12];
                    if (i13 != 0) {
                        break;
                        break;
                    }
                    iD = this.f33736b.d(i13);
                    if (((i12 - iD) & i10) > ((i14 - iD) & i10)) {
                        iArr[i14] = i13;
                        vArr[i14] = vArr[i12];
                        i14 = i12;
                    }
                    i11 = i12 + 1;
                }
                iArr[i14] = 0;
                vArr[i14] = null;
                if (i14 != this.f33738d) {
                    this.f33737c--;
                }
            }
            this.f33738d = -2;
            this.f33736b.f33721a--;
        }
    }

    public t() {
        this(51, 0.8f);
    }

    public a<V> a() {
        if (i.f33637a) {
            return new a<>(this);
        }
        if (this.f33730j == null) {
            this.f33730j = new a(this);
            this.f33731k = new a(this);
        }
        a aVar = this.f33730j;
        if (aVar.f33739e) {
            this.f33731k.c();
            a<V> aVar2 = this.f33731k;
            aVar2.f33739e = true;
            this.f33730j.f33739e = false;
            return aVar2;
        }
        aVar.c();
        a<V> aVar3 = this.f33730j;
        aVar3.f33739e = true;
        this.f33731k.f33739e = false;
        return aVar3;
    }

    public V b(int i10, V v10) {
        if (i10 != 0) {
            int iC = c(i10);
            if (iC >= 0) {
                return this.f33723c[iC];
            }
        } else if (this.f33725e) {
            return this.f33724d;
        }
        return v10;
    }

    public final int c(int i10) {
        int[] iArr = this.f33722b;
        int iD = d(i10);
        while (true) {
            int i11 = iArr[iD];
            if (i11 == 0) {
                return -(iD + 1);
            }
            if (i11 == i10) {
                return iD;
            }
            iD = (iD + 1) & this.f33729i;
        }
    }

    public int d(int i10) {
        return (int) ((((long) i10) * (-7046029254386353131L)) >>> this.f33728h);
    }

    public V e(int i10, V v10) {
        if (i10 == 0) {
            V v11 = this.f33724d;
            this.f33724d = v10;
            if (!this.f33725e) {
                this.f33725e = true;
                this.f33721a++;
            }
            return v11;
        }
        int iC = c(i10);
        if (iC >= 0) {
            V[] vArr = this.f33723c;
            V v12 = vArr[iC];
            vArr[iC] = v10;
            return v12;
        }
        int i11 = -(iC + 1);
        int[] iArr = this.f33722b;
        iArr[i11] = i10;
        this.f33723c[i11] = v10;
        int i12 = this.f33721a + 1;
        this.f33721a = i12;
        if (i12 < this.f33727g) {
            return null;
        }
        k(iArr.length << 1);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (tVar.f33721a != this.f33721a) {
            return false;
        }
        boolean z10 = tVar.f33725e;
        boolean z11 = this.f33725e;
        if (z10 != z11) {
            return false;
        }
        if (z11) {
            V v10 = tVar.f33724d;
            if (v10 == null) {
                if (this.f33724d != null) {
                    return false;
                }
            } else if (!v10.equals(this.f33724d)) {
                return false;
            }
        }
        int[] iArr = this.f33722b;
        V[] vArr = this.f33723c;
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                V v11 = vArr[i10];
                if (v11 == null) {
                    if (tVar.b(i11, z.f33820n) != null) {
                        return false;
                    }
                } else if (!v11.equals(tVar.get(i11))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void f(int i10, V v10) {
        int[] iArr = this.f33722b;
        int iD = d(i10);
        while (iArr[iD] != 0) {
            iD = (iD + 1) & this.f33729i;
        }
        iArr[iD] = i10;
        this.f33723c[iD] = v10;
    }

    public V get(int i10) {
        if (i10 == 0) {
            if (this.f33725e) {
                return this.f33724d;
            }
            return null;
        }
        int iC = c(i10);
        if (iC >= 0) {
            return this.f33723c[iC];
        }
        return null;
    }

    public int hashCode() {
        V v10;
        int iHashCode = this.f33721a;
        if (this.f33725e && (v10 = this.f33724d) != null) {
            iHashCode += v10.hashCode();
        }
        int[] iArr = this.f33722b;
        V[] vArr = this.f33723c;
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                iHashCode += i11 * 31;
                V v11 = vArr[i10];
                if (v11 != null) {
                    iHashCode += v11.hashCode();
                }
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<b<V>> iterator() {
        return a();
    }

    public final void k(int i10) {
        int length = this.f33722b.length;
        this.f33727g = (int) (i10 * this.f33726f);
        int i11 = i10 - 1;
        this.f33729i = i11;
        this.f33728h = Long.numberOfLeadingZeros(i11);
        int[] iArr = this.f33722b;
        V[] vArr = this.f33723c;
        this.f33722b = new int[i10];
        this.f33723c = (V[]) new Object[i10];
        if (this.f33721a > 0) {
            for (int i12 = 0; i12 < length; i12++) {
                int i13 = iArr[i12];
                if (i13 != 0) {
                    f(i13, vArr[i12]);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[EDGE_INSN: B:21:0x0048->B:15:0x003e BREAK  A[LOOP:0: B:9:0x0029->B:13:0x0031]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003e -> B:16:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.String toString() {
        /*
            r7 = this;
            int r0 = r7.f33721a
            if (r0 != 0) goto L7
            java.lang.String r0 = "[]"
            return r0
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 32
            r0.<init>(r1)
            r1 = 91
            r0.append(r1)
            int[] r1 = r7.f33722b
            V[] r2 = r7.f33723c
            int r3 = r1.length
            boolean r4 = r7.f33725e
            r5 = 61
            if (r4 == 0) goto L29
            java.lang.String r4 = "0="
            r0.append(r4)
            V r4 = r7.f33724d
            r0.append(r4)
            goto L3f
        L29:
            int r4 = r3 + (-1)
            if (r3 <= 0) goto L3e
            r3 = r1[r4]
            if (r3 != 0) goto L33
            r3 = r4
            goto L29
        L33:
            r0.append(r3)
            r0.append(r5)
            r3 = r2[r4]
            r0.append(r3)
        L3e:
            r3 = r4
        L3f:
            int r4 = r3 + (-1)
            if (r3 <= 0) goto L59
            r3 = r1[r4]
            if (r3 != 0) goto L48
            goto L3e
        L48:
            java.lang.String r6 = ", "
            r0.append(r6)
            r0.append(r3)
            r0.append(r5)
            r3 = r2[r4]
            r0.append(r3)
            goto L3e
        L59:
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.t.toString():java.lang.String");
    }

    public t(int i10, float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f10);
        }
        this.f33726f = f10;
        int iP = a0.p(i10, f10);
        this.f33727g = (int) (iP * f10);
        int i11 = iP - 1;
        this.f33729i = i11;
        this.f33728h = Long.numberOfLeadingZeros(i11);
        this.f33722b = new int[iP];
        this.f33723c = (V[]) new Object[iP];
    }
}
