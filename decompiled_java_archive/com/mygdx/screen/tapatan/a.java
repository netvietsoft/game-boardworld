package com.mygdx.screen.tapatan;

import com.badlogic.gdx.math.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f62266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[][] f62267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[][] f62268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[][] f62269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f62270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f62271g;

    /* JADX INFO: renamed from: com.mygdx.screen.tapatan.a$a, reason: collision with other inner class name */
    public class C1494a implements Comparator<b> {
        public C1494a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            float f10 = bVar.f62275c;
            float f11 = bVar2.f62275c;
            if (f10 < f11) {
                return 1;
            }
            if (f10 > f11) {
                return -1;
            }
            return Float.compare(bVar.f62276d, bVar2.f62276d);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f62275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f62276d;

        public b(int i10, int i11) {
            this.f62273a = i10;
            this.f62274b = i11;
        }
    }

    public a(int i10, int i11, int[][] iArr, int[][] iArr2) {
        this.f62269e = new int[][]{new int[i11], new int[i11]};
        this.f62265a = i10;
        this.f62266b = i11;
        this.f62267c = iArr;
        this.f62268d = iArr2;
        g();
    }

    public final boolean a(int i10, int i11) {
        for (int i12 : this.f62267c[i10]) {
            if (i12 == i11) {
                return true;
            }
        }
        return false;
    }

    public b b(int i10) {
        int i11 = i10 - 1;
        int i12 = i10 == 1 ? 2 : 1;
        ArrayList<b> arrayList = new ArrayList();
        for (int i13 = 0; i13 < this.f62266b; i13++) {
            Iterator<Integer> it = k(i11, i13).iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                b bVar = new b(i13, iIntValue);
                int[] iArr = this.f62269e[i11];
                int i14 = iArr[i13];
                iArr[i13] = iIntValue;
                this.f62271g = false;
                bVar.f62275c = h(i10);
                if (this.f62271g) {
                    bVar.f62276d = 0.0f;
                } else {
                    this.f62270f = false;
                    bVar.f62276d = h(i12);
                    if (this.f62270f) {
                        bVar.f62275c = 0.0f;
                    }
                }
                this.f62269e[i11][i13] = i14;
                arrayList.add(bVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Collections.sort(arrayList, new C1494a());
        b bVar2 = (b) arrayList.get(0);
        ArrayList arrayList2 = new ArrayList();
        for (b bVar3 : arrayList) {
            if (bVar3.f62275c == bVar2.f62275c && bVar3.f62276d == bVar2.f62276d) {
                arrayList2.add(bVar3);
            }
        }
        return (b) arrayList2.get(f.u(0, arrayList2.size() - 1));
    }

    public int[] c(int i10) {
        for (int[] iArr : this.f62268d) {
            for (int i11 : iArr) {
                if (f(i11) != i10) {
                }
            }
            return iArr;
        }
        return null;
    }

    public boolean d(int i10) {
        int i11 = i10 - 1;
        for (int i12 = 0; i12 < this.f62266b; i12++) {
            if (!k(i11, i12).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public boolean e(int i10, int i11, int i12) {
        if (f(i12) != 0) {
            return false;
        }
        int i13 = this.f62269e[i10][i11];
        if (i13 < 0) {
            return true;
        }
        return a(i13, i12);
    }

    public int f(int i10) {
        for (int i11 = 0; i11 < 2; i11++) {
            for (int i12 = 0; i12 < this.f62266b; i12++) {
                if (this.f62269e[i11][i12] == i10) {
                    return i11 + 1;
                }
            }
        }
        return 0;
    }

    public void g() {
        for (int i10 = 0; i10 < 2; i10++) {
            for (int i11 = 0; i11 < this.f62266b; i11++) {
                this.f62269e[i10][i11] = -1;
            }
        }
    }

    public final int h(int i10) {
        int i11 = 0;
        for (int[] iArr : this.f62268d) {
            i11 += i(i10, iArr);
        }
        return i11;
    }

    public final int i(int i10, int[] iArr) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            int iF = f(i13);
            if (iF != 0) {
                if (iF == i10) {
                    i12++;
                } else {
                    i11++;
                }
            }
        }
        if (i11 > 0 || i12 == 0) {
            return 0;
        }
        int length = iArr.length - i12;
        if (length == 1) {
            this.f62270f = true;
        }
        if (length == 0) {
            this.f62271g = true;
        }
        return (int) Math.pow(10.0d, i12 - 1);
    }

    public void j(int i10, int i11, int i12) {
        this.f62269e[i10][i11] = i12;
    }

    public List<Integer> k(int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < this.f62265a; i12++) {
            if (e(i10, i11, i12)) {
                arrayList.add(Integer.valueOf(i12));
            }
        }
        return arrayList;
    }
}
