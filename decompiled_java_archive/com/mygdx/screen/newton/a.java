package com.mygdx.screen.newton;

import com.badlogic.gdx.math.f;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f61691a = new int[45];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<int[]> f61692b = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: com.mygdx.screen.newton.a$a, reason: collision with other inner class name */
    public class C1483a implements Comparator<c> {
        public C1483a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            float f10 = cVar.f61697b;
            float f11 = cVar2.f61697b;
            if (f10 < f11) {
                return 1;
            }
            if (f10 > f11) {
                return -1;
            }
            return Float.compare(cVar.f61698c, cVar2.f61698c);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f61695b;

        public b(int i10, boolean z10) {
            this.f61694a = i10;
            this.f61695b = z10;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f61696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f61697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f61698c;

        public c(b bVar) {
            this.f61696a = bVar;
        }
    }

    public a() {
        f();
    }

    public final void a(int[] iArr, int i10) {
        int iO = o(iArr, i10);
        if (iO <= 1) {
            return;
        }
        int i11 = iArr[i10];
        int i12 = 0;
        while (true) {
            int i13 = iO - 1;
            if (i12 >= i13) {
                iArr[(i13 * 5) + i10] = i11;
                return;
            } else {
                int i14 = (i12 * 5) + i10;
                i12++;
                iArr[i14] = iArr[(i12 * 5) + i10];
            }
        }
    }

    public boolean b(int i10, int i11) {
        return this.f61691a[i10] == i11;
    }

    public int[] c(int i10) {
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<int[]> bVar = this.f61692b;
            if (i11 >= bVar.f33589b) {
                return null;
            }
            int[] iArr = bVar.get(i11);
            int[] iArr2 = this.f61691a;
            if (iArr2[iArr[0]] == i10 && iArr2[iArr[1]] == i10 && iArr2[iArr[2]] == i10 && iArr2[iArr[3]] == i10) {
                return iArr;
            }
            i11++;
        }
    }

    public b d(int i10) {
        int i11 = i10 == 1 ? 2 : 1;
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b();
        for (int i12 = 0; i12 < 5; i12++) {
            if (e(i12) != -1) {
                bVar.a(j(i10, i11, i12, false));
            }
            if (b(i12, i10)) {
                bVar.a(j(i10, i11, i12, true));
            }
        }
        if (bVar.f33589b == 0) {
            return null;
        }
        bVar.sort(new C1483a());
        com.badlogic.gdx.utils.b bVar2 = new com.badlogic.gdx.utils.b();
        for (int i13 = 0; i13 < bVar.f33589b; i13++) {
            c cVar = (c) bVar.get(i13);
            if (cVar.f61697b == ((c) bVar.first()).f61697b && cVar.f61698c == ((c) bVar.first()).f61698c) {
                bVar2.a(cVar);
            }
        }
        return ((c) bVar2.get(f.u(0, bVar2.f33589b - 1))).f61696a;
    }

    public int e(int i10) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = (i11 * 5) + i10;
            if (this.f61691a[i12] == 0) {
                return i12;
            }
        }
        return -1;
    }

    public final void f() {
        int[][] iArr = {new int[]{1, 0}, new int[]{0, 1}, new int[]{1, 1}, new int[]{1, -1}};
        for (int i10 = 0; i10 < 9; i10++) {
            for (int i11 = 0; i11 < 5; i11++) {
                for (int i12 = 0; i12 < 4; i12++) {
                    int[] iArr2 = new int[4];
                    int i13 = 0;
                    while (true) {
                        if (i13 >= 4) {
                            this.f61692b.a(iArr2);
                            break;
                        }
                        int[] iArr3 = iArr[i12];
                        int i14 = (iArr3[0] * i13) + i11;
                        int i15 = (iArr3[1] * i13) + i10;
                        if (i14 < 0 || i14 >= 5 || i15 < 0 || i15 >= 9) {
                            break;
                        }
                        iArr2[i13] = (i15 * 5) + i14;
                        i13++;
                    }
                }
            }
        }
    }

    public boolean g() {
        for (int i10 = 0; i10 < 45; i10++) {
            if (this.f61691a[i10] == 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean h(int[] iArr, int i10) {
        return i10 < 5 || iArr[i10 - 5] != 0;
    }

    public final int i(int[] iArr, int i10, int[] iArr2, int i11) {
        int i12 = 0;
        boolean z10 = false;
        for (int i13 : iArr2) {
            if (i13 == i11) {
                z10 = true;
            }
            int i14 = iArr[i13];
            if (i14 == 0) {
                if (!h(iArr, i13)) {
                    return 0;
                }
            } else {
                if (i14 != i10) {
                    return 0;
                }
                i12++;
            }
        }
        if ((i12 < 4 || z10) && i12 != 0) {
            return (int) Math.pow(10.0d, i12 - 1);
        }
        return 0;
    }

    public final c j(int i10, int i11, int i12, boolean z10) {
        int iE;
        int[] iArr = new int[45];
        System.arraycopy(this.f61691a, 0, iArr, 0, 45);
        if (z10) {
            a(iArr, i12);
            iE = ((o(iArr, i12) - 1) * 5) + i12;
        } else {
            iE = e(i12);
            iArr[iE] = i10;
        }
        c cVar = new c(new b(i12, z10));
        cVar.f61697b = p(iArr, i10, iE);
        float fP = p(iArr, i11, iE);
        cVar.f61698c = fP;
        if (cVar.f61697b < 1000.0f && fP >= 100.0f) {
            cVar.f61697b = 0.0f;
        }
        return cVar;
    }

    public int k(int i10) {
        a(this.f61691a, i10);
        return ((o(this.f61691a, i10) - 1) * 5) + i10;
    }

    public void l() {
        for (int i10 = 0; i10 < 45; i10++) {
            this.f61691a[i10] = 0;
        }
    }

    public void m(int i10, int i11) {
        this.f61691a[i10] = i11;
    }

    public int n(int i10) {
        return o(this.f61691a, i10);
    }

    public final int o(int[] iArr, int i10) {
        int i11 = 0;
        while (i11 < 9 && iArr[(i11 * 5) + i10] != 0) {
            i11++;
        }
        return i11;
    }

    public final float p(int[] iArr, int i10, int i11) {
        float fI = 0.0f;
        int i12 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<int[]> bVar = this.f61692b;
            if (i12 >= bVar.f33589b) {
                return fI;
            }
            fI += i(iArr, i10, bVar.get(i12), i11);
            i12++;
        }
    }
}
