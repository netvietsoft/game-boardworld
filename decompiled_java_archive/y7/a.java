package y7;

import com.badlogic.gdx.math.f;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f73411a = new int[42];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<int[]> f73412b = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: y7.a$a, reason: collision with other inner class name */
    public class C1667a implements Comparator<b> {
        public C1667a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            float f10 = bVar.f73415b;
            float f11 = bVar2.f73415b;
            if (f10 < f11) {
                return 1;
            }
            if (f10 > f11) {
                return -1;
            }
            return Float.compare(bVar.f73416c, bVar2.f73416c);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f73415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f73416c;

        public b(int i10) {
            this.f73414a = i10;
        }
    }

    public a() {
        d();
        h();
    }

    public int[] a(int i10) {
        com.badlogic.gdx.utils.b.C0105b<int[]> it = this.f73412b.iterator();
        while (it.hasNext()) {
            int[] next = it.next();
            int[] iArr = this.f73411a;
            if (iArr[next[0]] == i10 && iArr[next[1]] == i10 && iArr[next[2]] == i10 && iArr[next[3]] == i10) {
                return next;
            }
        }
        return null;
    }

    public int b(int i10) {
        int i11 = i10 == 1 ? 2 : 1;
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b();
        for (int i12 = 0; i12 < 7; i12++) {
            int iC = c(i12);
            if (iC != -1) {
                this.f73411a[iC] = i10;
                b bVar2 = new b(iC);
                bVar2.f73415b = j(i10, iC);
                float fJ = j(i11, iC);
                bVar2.f73416c = fJ;
                if (bVar2.f73415b < 1000.0f && fJ >= 100.0f) {
                    bVar2.f73415b = 0.0f;
                }
                this.f73411a[iC] = 0;
                bVar.a(bVar2);
            }
        }
        if (bVar.f33589b == 0) {
            return -1;
        }
        bVar.sort(new C1667a());
        com.badlogic.gdx.utils.b bVar3 = new com.badlogic.gdx.utils.b();
        for (int i13 = 0; i13 < bVar.f33589b; i13++) {
            b bVar4 = (b) bVar.get(i13);
            if (bVar4.f73415b == ((b) bVar.first()).f73415b && bVar4.f73416c == ((b) bVar.first()).f73416c) {
                bVar3.a(bVar4);
            }
        }
        return ((b) bVar3.get(f.u(0, bVar3.f33589b - 1))).f73414a;
    }

    public int c(int i10) {
        if (i10 >= 0 && i10 < 7) {
            for (int i11 = 0; i11 < 6; i11++) {
                int i12 = (i11 * 7) + i10;
                if (this.f73411a[i12] == 0) {
                    return i12;
                }
            }
        }
        return -1;
    }

    public final void d() {
        for (int i10 = 0; i10 < 6; i10++) {
            for (int i11 = 0; i11 <= 3; i11++) {
                int i12 = (i10 * 7) + i11;
                this.f73412b.a(new int[]{i12, i12 + 1, i12 + 2, i12 + 3});
            }
        }
        for (int i13 = 0; i13 < 7; i13++) {
            for (int i14 = 0; i14 <= 2; i14++) {
                int i15 = (i14 * 7) + i13;
                this.f73412b.a(new int[]{i15, i15 + 7, i15 + 14, i15 + 21});
            }
        }
        for (int i16 = 0; i16 <= 2; i16++) {
            for (int i17 = 0; i17 <= 3; i17++) {
                int i18 = (i16 * 7) + i17;
                this.f73412b.a(new int[]{i18, i18 + 8, i18 + 16, i18 + 24});
            }
        }
        for (int i19 = 3; i19 < 6; i19++) {
            for (int i20 = 0; i20 <= 3; i20++) {
                int i21 = (i19 * 7) + i20;
                this.f73412b.a(new int[]{i21, i21 - 6, i21 - 12, i21 - 18});
            }
        }
    }

    public boolean e() {
        for (int i10 = 0; i10 < 42; i10++) {
            if (this.f73411a[i10] == 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean f(int i10) {
        return i10 < 7 || this.f73411a[i10 - 7] != 0;
    }

    public final int g(int i10, int[] iArr, int i11) {
        int i12 = 0;
        boolean z10 = false;
        for (int i13 : iArr) {
            if (i13 == i11) {
                z10 = true;
            }
            int i14 = this.f73411a[i13];
            if (i14 == 0) {
                if (!f(i13)) {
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

    public void h() {
        for (int i10 = 0; i10 < 42; i10++) {
            this.f73411a[i10] = 0;
        }
    }

    public void i(int i10, int i11) {
        if (i10 < 0 || i10 >= 42) {
            return;
        }
        this.f73411a[i10] = i11;
    }

    public final float j(int i10, int i11) {
        float fG = 0.0f;
        int i12 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<int[]> bVar = this.f73412b;
            if (i12 >= bVar.f33589b) {
                return fG;
            }
            fG += g(i10, bVar.get(i12), i11);
            i12++;
        }
    }
}
