package c9;

import com.badlogic.gdx.math.GridPoint2;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[][] f27999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<Integer, List<List<GridPoint2>>> f28000d = new HashMap();

    public class a implements Comparator<c> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar2.f28005c, cVar.f28005c);
        }
    }

    /* JADX INFO: renamed from: c9.b$b, reason: collision with other inner class name */
    public class C0074b implements Comparator<c> {
        public C0074b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f28004b, cVar2.f28004b);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final GridPoint2 f28003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28005c;

        public c(GridPoint2 gridPoint2, int i10, int i11) {
            this.f28003a = gridPoint2;
            this.f28004b = i10;
            this.f28005c = i11;
        }
    }

    public b(int i10, int i11) {
        this.f27997a = i10;
        this.f27998b = i11;
        this.f27999c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i10);
    }

    public final List<List<GridPoint2>> a() {
        ArrayList arrayList = new ArrayList();
        int[][] iArr = {new int[]{1, 0}, new int[]{0, 1}, new int[]{1, 1}, new int[]{1, -1}};
        for (int i10 = 0; i10 < 4; i10++) {
            int[] iArr2 = iArr[i10];
            for (int i11 = 0; i11 < this.f27997a; i11++) {
                for (int i12 = 0; i12 < this.f27997a; i12++) {
                    List<GridPoint2> listL = l(new GridPoint2(i11, i12), iArr2[0], iArr2[1]);
                    if (listL != null) {
                        arrayList.add(listL);
                    }
                }
            }
        }
        return arrayList;
    }

    public GridPoint2 b() {
        int iH = h(1, 0.5f);
        int iH2 = h(2, 0.0f);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f27997a; i10++) {
            for (int i11 = 0; i11 < this.f27997a; i11++) {
                GridPoint2 gridPoint2 = new GridPoint2(i10, i11);
                if (f(gridPoint2) == 0) {
                    c cVar = new c(gridPoint2, e(1, gridPoint2, 2) + iH, e(2, gridPoint2, 2) + iH2);
                    if (cVar.f28005c > cVar.f28004b) {
                        arrayList.add(cVar);
                    } else {
                        arrayList2.add(cVar);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            Collections.shuffle(arrayList2);
            Collections.sort(arrayList2, new C0074b());
            return ((c) arrayList2.get(0)).f28003a;
        }
        Collections.shuffle(arrayList);
        Collections.sort(arrayList, new a());
        return ((c) arrayList.get(0)).f28003a;
    }

    public List<GridPoint2> c(int i10) {
        for (List<GridPoint2> list : a()) {
            if (d(i10, list) == this.f27998b) {
                return list;
            }
        }
        return null;
    }

    public final int d(int i10, List<GridPoint2> list) {
        int i11 = 0;
        for (GridPoint2 gridPoint2 : list) {
            if (f(gridPoint2) != 0) {
                if (f(gridPoint2) != i10) {
                    return 0;
                }
                i11++;
            }
        }
        return i11;
    }

    public final int e(int i10, GridPoint2 gridPoint2, int i11) {
        int iJ = 0;
        for (List<GridPoint2> list : this.f28000d.get(Integer.valueOf(i10))) {
            if (list.contains(gridPoint2)) {
                int iD = d(i10, list);
                iJ = i10 == i11 ? iJ + (j(iD + 1, 0.0f) - j(iD, 0.0f)) : iJ - j(iD, 0.5f);
            }
        }
        return iJ;
    }

    public final int f(GridPoint2 gridPoint2) {
        return this.f27999c[gridPoint2.f33309x][gridPoint2.f33310y];
    }

    public final boolean g(GridPoint2 gridPoint2) {
        int i10;
        int i11;
        int i12 = gridPoint2.f33309x;
        return i12 >= 0 && i12 < (i10 = this.f27997a) && (i11 = gridPoint2.f33310y) >= 0 && i11 < i10;
    }

    public final int h(int i10, float f10) {
        ArrayList arrayList = new ArrayList();
        int iJ = 0;
        for (List<GridPoint2> list : a()) {
            Iterator<GridPoint2> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    arrayList.add(list);
                    iJ += j(d(i10, list), f10);
                    break;
                }
                GridPoint2 next = it.next();
                if (f(next) != 0 && f(next) != i10) {
                    break;
                }
            }
        }
        this.f28000d.put(Integer.valueOf(i10), arrayList);
        return iJ;
    }

    public boolean i() {
        for (int i10 = 0; i10 < this.f27997a; i10++) {
            for (int i11 = 0; i11 < this.f27997a; i11++) {
                if (this.f27999c[i10][i11] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int j(int i10, float f10) {
        if (i10 == 0) {
            return 0;
        }
        return (int) Math.pow(10.0d, (i10 - 1) + f10);
    }

    public void k(int i10, int i11, int i12) {
        this.f27999c[i11][i12] = i10;
    }

    public final List<GridPoint2> l(GridPoint2 gridPoint2, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        GridPoint2 gridPoint3 = new GridPoint2(gridPoint2);
        while (g(gridPoint3)) {
            arrayList.add(new GridPoint2(gridPoint3));
            if (arrayList.size() == this.f27998b) {
                return arrayList;
            }
            gridPoint3.add(i10, i11);
        }
        return null;
    }
}
