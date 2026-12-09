package com.badlogic.gdx.utils;

import com.ironsource.U3;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class v<V> implements Iterable<b<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f33768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V[] f33769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f33770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f33772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient a f33776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient a f33777k;

    public static class a<V> extends c<V> implements Iterable<b<V>>, Iterator<b<V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b<V> f33778f;

        public a(v vVar) {
            super(vVar);
            this.f33778f = new b<>();
        }

        @Override // com.badlogic.gdx.utils.v.c
        public /* bridge */ /* synthetic */ void c() {
            super.c();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b<V> next() {
            if (!this.f33781a) {
                throw new NoSuchElementException();
            }
            if (!this.f33785e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            v<V> vVar = this.f33782b;
            long[] jArr = vVar.f33768b;
            int i10 = this.f33783c;
            if (i10 == -1) {
                b<V> bVar = this.f33778f;
                bVar.f33779a = 0L;
                bVar.f33780b = vVar.f33770d;
            } else {
                b<V> bVar2 = this.f33778f;
                bVar2.f33779a = jArr[i10];
                bVar2.f33780b = vVar.f33769c[i10];
            }
            this.f33784d = i10;
            b();
            return this.f33778f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f33785e) {
                return this.f33781a;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.lang.Iterable
        public Iterator<b<V>> iterator() {
            return this;
        }

        @Override // com.badlogic.gdx.utils.v.c, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f33779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f33780b;

        public String toString() {
            return this.f33779a + U3.j.f49337b + this.f33780b;
        }
    }

    public static class c<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v<V> f33782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33784d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33785e = true;

        public c(v<V> vVar) {
            this.f33782b = vVar;
            c();
        }

        public void b() {
            int i10;
            long[] jArr = this.f33782b.f33768b;
            int length = jArr.length;
            do {
                i10 = this.f33783c + 1;
                this.f33783c = i10;
                if (i10 >= length) {
                    this.f33781a = false;
                    return;
                }
            } while (jArr[i10] == 0);
            this.f33781a = true;
        }

        public void c() {
            this.f33784d = -2;
            this.f33783c = -1;
            if (this.f33782b.f33771e) {
                this.f33781a = true;
            } else {
                b();
            }
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0027  */
        /* JADX WARN: Code duplicated, block: B:13:0x0035  */
        /* JADX WARN: Code duplicated, block: B:17:0x0047  */
        /* JADX WARN: Code duplicated, block: B:20:0x0059  */
        /* JADX WARN: Code duplicated, block: B:22:0x003f A[EDGE_INSN: B:22:0x003f->B:15:0x003f BREAK  A[LOOP:0: B:9:0x001e->B:14:0x003c], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:24:0x003c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0012 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        public void remove() {
            long[] jArr;
            V[] vArr;
            int i10;
            int i11;
            int i12;
            long j10;
            int iE;
            int i13 = this.f33784d;
            if (i13 == -1) {
                v<V> vVar = this.f33782b;
                if (vVar.f33771e) {
                    vVar.f33771e = false;
                    vVar.f33770d = null;
                } else {
                    if (i13 >= 0) {
                        throw new IllegalStateException("next must be called before remove.");
                    }
                    v<V> vVar2 = this.f33782b;
                    jArr = vVar2.f33768b;
                    vArr = vVar2.f33769c;
                    i10 = vVar2.f33775i;
                    i11 = i13 + 1;
                    while (true) {
                        i12 = i11 & i10;
                        j10 = jArr[i12];
                        if (j10 != 0) {
                            break;
                        }
                        iE = this.f33782b.e(j10);
                        if (((i12 - iE) & i10) > ((i13 - iE) & i10)) {
                            jArr[i13] = j10;
                            vArr[i13] = vArr[i12];
                            i13 = i12;
                        }
                        i11 = i12 + 1;
                    }
                    jArr[i13] = 0;
                    vArr[i13] = null;
                    if (i13 != this.f33784d) {
                        this.f33783c--;
                    }
                }
            } else {
                if (i13 >= 0) {
                    throw new IllegalStateException("next must be called before remove.");
                }
                v<V> vVar3 = this.f33782b;
                jArr = vVar3.f33768b;
                vArr = vVar3.f33769c;
                i10 = vVar3.f33775i;
                i11 = i13 + 1;
                while (true) {
                    i12 = i11 & i10;
                    j10 = jArr[i12];
                    if (j10 != 0) {
                        break;
                        break;
                    }
                    iE = this.f33782b.e(j10);
                    if (((i12 - iE) & i10) > ((i13 - iE) & i10)) {
                        jArr[i13] = j10;
                        vArr[i13] = vArr[i12];
                        i13 = i12;
                    }
                    i11 = i12 + 1;
                }
                jArr[i13] = 0;
                vArr[i13] = null;
                if (i13 != this.f33784d) {
                    this.f33783c--;
                }
            }
            this.f33784d = -2;
            this.f33782b.f33767a--;
        }
    }

    public v() {
        this(51, 0.8f);
    }

    public a<V> a() {
        if (i.f33637a) {
            return new a<>(this);
        }
        if (this.f33776j == null) {
            this.f33776j = new a(this);
            this.f33777k = new a(this);
        }
        a aVar = this.f33776j;
        if (aVar.f33785e) {
            this.f33777k.c();
            a<V> aVar2 = this.f33777k;
            aVar2.f33785e = true;
            this.f33776j.f33785e = false;
            return aVar2;
        }
        aVar.c();
        a<V> aVar3 = this.f33776j;
        aVar3.f33785e = true;
        this.f33777k.f33785e = false;
        return aVar3;
    }

    public V b(long j10) {
        if (j10 == 0) {
            if (this.f33771e) {
                return this.f33770d;
            }
            return null;
        }
        int iD = d(j10);
        if (iD >= 0) {
            return this.f33769c[iD];
        }
        return null;
    }

    public V c(long j10, V v10) {
        if (j10 != 0) {
            int iD = d(j10);
            if (iD >= 0) {
                return this.f33769c[iD];
            }
        } else if (this.f33771e) {
            return this.f33770d;
        }
        return v10;
    }

    public final int d(long j10) {
        long[] jArr = this.f33768b;
        int iE = e(j10);
        while (true) {
            long j11 = jArr[iE];
            if (j11 == 0) {
                return -(iE + 1);
            }
            if (j11 == j10) {
                return iE;
            }
            iE = (iE + 1) & this.f33775i;
        }
    }

    public int e(long j10) {
        return (int) (((j10 ^ (j10 >>> 32)) * (-7046029254386353131L)) >>> this.f33774h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (vVar.f33767a != this.f33767a) {
            return false;
        }
        boolean z10 = vVar.f33771e;
        boolean z11 = this.f33771e;
        if (z10 != z11) {
            return false;
        }
        if (z11) {
            V v10 = vVar.f33770d;
            if (v10 == null) {
                if (this.f33770d != null) {
                    return false;
                }
            } else if (!v10.equals(this.f33770d)) {
                return false;
            }
        }
        long[] jArr = this.f33768b;
        V[] vArr = this.f33769c;
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                V v11 = vArr[i10];
                if (v11 == null) {
                    if (vVar.c(j10, z.f33820n) != null) {
                        return false;
                    }
                } else if (!v11.equals(vVar.b(j10))) {
                    return false;
                }
            }
        }
        return true;
    }

    public V f(long j10, V v10) {
        if (j10 == 0) {
            V v11 = this.f33770d;
            this.f33770d = v10;
            if (!this.f33771e) {
                this.f33771e = true;
                this.f33767a++;
            }
            return v11;
        }
        int iD = d(j10);
        if (iD >= 0) {
            V[] vArr = this.f33769c;
            V v12 = vArr[iD];
            vArr[iD] = v10;
            return v12;
        }
        int i10 = -(iD + 1);
        long[] jArr = this.f33768b;
        jArr[i10] = j10;
        this.f33769c[i10] = v10;
        int i11 = this.f33767a + 1;
        this.f33767a = i11;
        if (i11 < this.f33773g) {
            return null;
        }
        n(jArr.length << 1);
        return null;
    }

    public int hashCode() {
        V v10;
        int iHashCode = this.f33767a;
        if (this.f33771e && (v10 = this.f33770d) != null) {
            iHashCode += v10.hashCode();
        }
        long[] jArr = this.f33768b;
        V[] vArr = this.f33769c;
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                iHashCode = (int) (((long) iHashCode) + (j10 * 31));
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

    public final void k(long j10, V v10) {
        long[] jArr = this.f33768b;
        int iE = e(j10);
        while (jArr[iE] != 0) {
            iE = (iE + 1) & this.f33775i;
        }
        jArr[iE] = j10;
        this.f33769c[iE] = v10;
    }

    public V l(long j10) {
        if (j10 == 0) {
            if (!this.f33771e) {
                return null;
            }
            this.f33771e = false;
            V v10 = this.f33770d;
            this.f33770d = null;
            this.f33767a--;
            return v10;
        }
        int iD = d(j10);
        if (iD < 0) {
            return null;
        }
        long[] jArr = this.f33768b;
        V[] vArr = this.f33769c;
        V v11 = vArr[iD];
        int i10 = this.f33775i;
        int i11 = iD + 1;
        while (true) {
            int i12 = i11 & i10;
            long j11 = jArr[i12];
            if (j11 == 0) {
                jArr[iD] = 0;
                vArr[iD] = null;
                this.f33767a--;
                return v11;
            }
            int iE = e(j11);
            if (((i12 - iE) & i10) > ((iD - iE) & i10)) {
                jArr[iD] = j11;
                vArr[iD] = vArr[i12];
                iD = i12;
            }
            i11 = i12 + 1;
        }
    }

    public final void n(int i10) {
        int length = this.f33768b.length;
        this.f33773g = (int) (i10 * this.f33772f);
        int i11 = i10 - 1;
        this.f33775i = i11;
        this.f33774h = Long.numberOfLeadingZeros(i11);
        long[] jArr = this.f33768b;
        V[] vArr = this.f33769c;
        this.f33768b = new long[i10];
        this.f33769c = (V[]) new Object[i10];
        if (this.f33767a > 0) {
            for (int i12 = 0; i12 < length; i12++) {
                long j10 = jArr[i12];
                if (j10 != 0) {
                    k(j10, vArr[i12]);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[EDGE_INSN: B:21:0x004e->B:15:0x0042 BREAK  A[LOOP:0: B:9:0x002b->B:13:0x0035]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0042 -> B:16:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.String toString() {
        /*
            r10 = this;
            int r0 = r10.f33767a
            if (r0 != 0) goto L7
            java.lang.String r0 = "[]"
            return r0
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 32
            r0.<init>(r1)
            r1 = 91
            r0.append(r1)
            long[] r1 = r10.f33768b
            V[] r2 = r10.f33769c
            int r3 = r1.length
            boolean r4 = r10.f33771e
            r5 = 61
            r6 = 0
            if (r4 == 0) goto L2b
            java.lang.String r4 = "0="
            r0.append(r4)
            V r4 = r10.f33770d
            r0.append(r4)
            goto L43
        L2b:
            int r4 = r3 + (-1)
            if (r3 <= 0) goto L42
            r8 = r1[r4]
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r3 != 0) goto L37
            r3 = r4
            goto L2b
        L37:
            r0.append(r8)
            r0.append(r5)
            r3 = r2[r4]
            r0.append(r3)
        L42:
            r3 = r4
        L43:
            int r4 = r3 + (-1)
            if (r3 <= 0) goto L5f
            r8 = r1[r4]
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r3 != 0) goto L4e
            goto L42
        L4e:
            java.lang.String r3 = ", "
            r0.append(r3)
            r0.append(r8)
            r0.append(r5)
            r3 = r2[r4]
            r0.append(r3)
            goto L42
        L5f:
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.v.toString():java.lang.String");
    }

    public v(int i10) {
        this(i10, 0.8f);
    }

    public v(int i10, float f10) {
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f33772f = f10;
            int iP = a0.p(i10, f10);
            this.f33773g = (int) (iP * f10);
            int i11 = iP - 1;
            this.f33775i = i11;
            this.f33774h = Long.numberOfLeadingZeros(i11);
            this.f33768b = new long[iP];
            this.f33769c = (V[]) new Object[iP];
            return;
        }
        throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f10);
    }
}
