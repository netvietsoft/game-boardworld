package com.mygdx.screen.morris;

import com.badlogic.gdx.math.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[][] f61666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[][] f61667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[][] f61668e = new int[2][];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[][] f61669f = new boolean[2][];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61670g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f61671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f61672i;

    /* JADX INFO: renamed from: com.mygdx.screen.morris.a$a, reason: collision with other inner class name */
    public class C1481a implements Comparator<b> {
        public C1481a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            float f10 = bVar.f61676c;
            float f11 = bVar2.f61676c;
            if (f10 < f11) {
                return 1;
            }
            if (f10 > f11) {
                return -1;
            }
            return Float.compare(bVar.f61677d, bVar2.f61677d);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f61676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f61677d;

        public b(int i10, int i11) {
            this.f61674a = i10;
            this.f61675b = i11;
        }
    }

    public a(int i10, int i11, int[][] iArr, int[][] iArr2) {
        this.f61664a = i10;
        this.f61665b = i11;
        this.f61666c = iArr;
        this.f61667d = iArr2;
        for (int i12 = 0; i12 < 2; i12++) {
            this.f61668e[i12] = new int[i11];
            this.f61669f[i12] = new boolean[i11];
        }
        o();
    }

    public static boolean c(int[] iArr, int i10) {
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public int a(int i10, int i11, List<Integer> list) {
        int i12 = i11 - 1;
        int iIntValue = list.get(0).intValue();
        int i13 = Integer.MIN_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            int iIntValue2 = list.get(i14).intValue();
            int[] iArr = this.f61668e[i12];
            int i15 = iArr[iIntValue2];
            iArr[iIntValue2] = -1;
            int iP = p(i10);
            this.f61668e[i12][iIntValue2] = i15;
            if (iP > i13) {
                iIntValue = iIntValue2;
                i13 = iP;
            }
        }
        return iIntValue;
    }

    public final boolean b(int i10, int i11) {
        for (int i12 : this.f61666c[i10]) {
            if (i12 == i11) {
                return true;
            }
        }
        return false;
    }

    public void d(int i10, int i11) {
        this.f61669f[i10][i11] = true;
        this.f61668e[i10][i11] = -1;
    }

    public b e(int i10) {
        int i11 = i10 - 1;
        int i12 = i10 == 1 ? 2 : 1;
        int i13 = this.f61670g;
        ArrayList<b> arrayList = new ArrayList();
        for (int i14 = 0; i14 < this.f61665b; i14++) {
            Iterator<Integer> it = t(i11, i14).iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                b bVar = new b(i14, iIntValue);
                int[] iArr = this.f61668e[i11];
                int i15 = iArr[i14];
                iArr[i14] = iIntValue;
                this.f61670g = iIntValue;
                this.f61672i = false;
                bVar.f61676c = p(i10);
                if (this.f61672i) {
                    bVar.f61677d = 0.0f;
                } else {
                    this.f61671h = false;
                    bVar.f61677d = p(i12);
                    if (this.f61671h) {
                        bVar.f61676c = 0.0f;
                    }
                }
                this.f61668e[i11][i14] = i15;
                arrayList.add(bVar);
            }
        }
        this.f61670g = i13;
        if (arrayList.isEmpty()) {
            return null;
        }
        Collections.sort(arrayList, new C1481a());
        b bVar2 = (b) arrayList.get(0);
        ArrayList arrayList2 = new ArrayList();
        for (b bVar3 : arrayList) {
            if (bVar3.f61676c == bVar2.f61676c && bVar3.f61677d == bVar2.f61677d) {
                arrayList2.add(bVar3);
            }
        }
        return (b) arrayList2.get(f.u(0, arrayList2.size() - 1));
    }

    public int[] f(int i10) {
        for (int[] iArr : this.f61667d) {
            if (c(iArr, this.f61670g) && i(iArr, i10)) {
                return iArr;
            }
        }
        return null;
    }

    public boolean g(int i10, int i11) {
        return this.f61669f[i10][i11];
    }

    public boolean h(int i10) {
        int i11 = i10 - 1;
        for (int i12 = 0; i12 < this.f61665b; i12++) {
            if (!t(i11, i12).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final boolean i(int[] iArr, int i10) {
        for (int i11 : iArr) {
            if (m(i11) != i10) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(int i10, int i11) {
        for (int[] iArr : this.f61667d) {
            if (c(iArr, i10) && i(iArr, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean k(int i10, int i11, int i12) {
        if (this.f61669f[i10][i11] || m(i12) != 0) {
            return false;
        }
        int i13 = this.f61668e[i10][i11];
        if (i13 >= 0 && l(i10) > 3) {
            return b(i13, i12);
        }
        return true;
    }

    public int l(int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f61665b; i12++) {
            if (!this.f61669f[i10][i12]) {
                i11++;
            }
        }
        return i11;
    }

    public int m(int i10) {
        for (int i11 = 0; i11 < 2; i11++) {
            for (int i12 = 0; i12 < this.f61665b; i12++) {
                if (!this.f61669f[i11][i12] && this.f61668e[i11][i12] == i10) {
                    return i11 + 1;
                }
            }
        }
        return 0;
    }

    public List<Integer> n(int i10) {
        int i11;
        int i12 = i10 - 1;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i13 = 0; i13 < this.f61665b; i13++) {
            if (!this.f61669f[i12][i13] && (i11 = this.f61668e[i12][i13]) >= 0) {
                if (j(i11, i10)) {
                    arrayList2.add(Integer.valueOf(i13));
                } else {
                    arrayList.add(Integer.valueOf(i13));
                }
            }
        }
        return arrayList.isEmpty() ? arrayList2 : arrayList;
    }

    public void o() {
        this.f61670g = -1;
        for (int i10 = 0; i10 < 2; i10++) {
            for (int i11 = 0; i11 < this.f61665b; i11++) {
                this.f61668e[i10][i11] = -1;
                this.f61669f[i10][i11] = false;
            }
        }
    }

    public final int p(int i10) {
        int iQ = 0;
        for (int[] iArr : this.f61667d) {
            iQ += q(i10, iArr);
        }
        return iQ;
    }

    public final int q(int i10, int[] iArr) {
        int i11 = 0;
        for (int i12 : iArr) {
            int iM = m(i12);
            if (iM != 0) {
                if (iM != i10) {
                    return 0;
                }
                i11++;
            }
        }
        if (i11 == 0) {
            return 0;
        }
        int length = iArr.length - i11;
        if (length == 0 && !c(iArr, this.f61670g)) {
            return 0;
        }
        if (length == 1) {
            this.f61671h = true;
        }
        if (length == 0) {
            this.f61672i = true;
        }
        return (int) Math.pow(10.0d, i11 - 1);
    }

    public void r(int i10, int i11, int i12) {
        this.f61668e[i10][i11] = i12;
        this.f61670g = i12;
    }

    public int s(int i10, int i11) {
        return this.f61668e[i10][i11];
    }

    public List<Integer> t(int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < this.f61664a; i12++) {
            if (k(i10, i11, i12)) {
                arrayList.add(Integer.valueOf(i12));
            }
        }
        return arrayList;
    }
}
