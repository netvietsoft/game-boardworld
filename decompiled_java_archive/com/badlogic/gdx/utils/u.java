package com.badlogic.gdx.utils;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f33754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f33756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient a f33760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient a f33761i;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u f33763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33766e = true;

        public a(u uVar) {
            this.f33763b = uVar;
            c();
        }

        public void a() {
            int i10;
            int[] iArr = this.f33763b.f33754b;
            int length = iArr.length;
            do {
                i10 = this.f33764c + 1;
                this.f33764c = i10;
                if (i10 >= length) {
                    this.f33762a = false;
                    return;
                }
            } while (iArr[i10] == 0);
            this.f33762a = true;
        }

        public int b() {
            if (!this.f33762a) {
                throw new NoSuchElementException();
            }
            if (!this.f33766e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            int i10 = this.f33764c;
            int i11 = i10 == -1 ? 0 : this.f33763b.f33754b[i10];
            this.f33765d = i10;
            a();
            return i11;
        }

        public void c() {
            this.f33765d = -2;
            this.f33764c = -1;
            if (this.f33763b.f33755c) {
                this.f33762a = true;
            } else {
                a();
            }
        }
    }

    public u() {
        this(51, 0.8f);
    }

    public boolean a(int i10) {
        if (i10 == 0) {
            if (this.f33755c) {
                return false;
            }
            this.f33755c = true;
            this.f33753a++;
            return true;
        }
        int iE = e(i10);
        if (iE >= 0) {
            return false;
        }
        int i11 = -(iE + 1);
        int[] iArr = this.f33754b;
        iArr[i11] = i10;
        int i12 = this.f33753a + 1;
        this.f33753a = i12;
        if (i12 >= this.f33757e) {
            h(iArr.length << 1);
        }
        return true;
    }

    public final void b(int i10) {
        int[] iArr = this.f33754b;
        int iF = f(i10);
        while (iArr[iF] != 0) {
            iF = (iF + 1) & this.f33759g;
        }
        iArr[iF] = i10;
    }

    public boolean c(int i10) {
        if (i10 == 0) {
            return this.f33755c;
        }
        return e(i10) >= 0;
    }

    public a d() {
        if (i.f33637a) {
            return new a(this);
        }
        if (this.f33760h == null) {
            this.f33760h = new a(this);
            this.f33761i = new a(this);
        }
        a aVar = this.f33760h;
        if (aVar.f33766e) {
            this.f33761i.c();
            a aVar2 = this.f33761i;
            aVar2.f33766e = true;
            this.f33760h.f33766e = false;
            return aVar2;
        }
        aVar.c();
        a aVar3 = this.f33760h;
        aVar3.f33766e = true;
        this.f33761i.f33766e = false;
        return aVar3;
    }

    public final int e(int i10) {
        int[] iArr = this.f33754b;
        int iF = f(i10);
        while (true) {
            int i11 = iArr[iF];
            if (i11 == 0) {
                return -(iF + 1);
            }
            if (i11 == i10) {
                return iF;
            }
            iF = (iF + 1) & this.f33759g;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (uVar.f33753a != this.f33753a || uVar.f33755c != this.f33755c) {
            return false;
        }
        for (int i10 : this.f33754b) {
            if (i10 != 0 && !uVar.c(i10)) {
                return false;
            }
        }
        return true;
    }

    public int f(int i10) {
        return (int) ((((long) i10) * (-7046029254386353131L)) >>> this.f33758f);
    }

    public boolean g(int i10) {
        if (i10 == 0) {
            if (!this.f33755c) {
                return false;
            }
            this.f33755c = false;
            this.f33753a--;
            return true;
        }
        int iE = e(i10);
        if (iE < 0) {
            return false;
        }
        int[] iArr = this.f33754b;
        int i11 = this.f33759g;
        int i12 = iE + 1;
        while (true) {
            int i13 = i12 & i11;
            int i14 = iArr[i13];
            if (i14 == 0) {
                iArr[iE] = 0;
                this.f33753a--;
                return true;
            }
            int iF = f(i14);
            if (((i13 - iF) & i11) > ((iE - iF) & i11)) {
                iArr[iE] = i14;
                iE = i13;
            }
            i12 = i13 + 1;
        }
    }

    public final void h(int i10) {
        int length = this.f33754b.length;
        this.f33757e = (int) (i10 * this.f33756d);
        int i11 = i10 - 1;
        this.f33759g = i11;
        this.f33758f = Long.numberOfLeadingZeros(i11);
        int[] iArr = this.f33754b;
        this.f33754b = new int[i10];
        if (this.f33753a > 0) {
            for (int i12 = 0; i12 < length; i12++) {
                int i13 = iArr[i12];
                if (i13 != 0) {
                    b(i13);
                }
            }
        }
    }

    public int hashCode() {
        int i10 = this.f33753a;
        for (int i11 : this.f33754b) {
            if (i11 != 0) {
                i10 += i11;
            }
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037 A[EDGE_INSN: B:21:0x0037->B:15:0x002d BREAK  A[LOOP:0: B:9:0x0020->B:13:0x0028]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:16:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.String toString() {
        /*
            r5 = this;
            int r0 = r5.f33753a
            if (r0 != 0) goto L7
            java.lang.String r0 = "[]"
            return r0
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 32
            r0.<init>(r1)
            r1 = 91
            r0.append(r1)
            int[] r1 = r5.f33754b
            int r2 = r1.length
            boolean r3 = r5.f33755c
            if (r3 == 0) goto L20
            java.lang.String r3 = "0"
            r0.append(r3)
            goto L2e
        L20:
            int r3 = r2 + (-1)
            if (r2 <= 0) goto L2d
            r2 = r1[r3]
            if (r2 != 0) goto L2a
            r2 = r3
            goto L20
        L2a:
            r0.append(r2)
        L2d:
            r2 = r3
        L2e:
            int r3 = r2 + (-1)
            if (r2 <= 0) goto L40
            r2 = r1[r3]
            if (r2 != 0) goto L37
            goto L2d
        L37:
            java.lang.String r4 = ", "
            r0.append(r4)
            r0.append(r2)
            goto L2d
        L40:
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.u.toString():java.lang.String");
    }

    public u(int i10, float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f10);
        }
        this.f33756d = f10;
        int iP = a0.p(i10, f10);
        this.f33757e = (int) (iP * f10);
        int i11 = iP - 1;
        this.f33759g = i11;
        this.f33758f = Long.numberOfLeadingZeros(i11);
        this.f33754b = new int[iP];
    }
}
