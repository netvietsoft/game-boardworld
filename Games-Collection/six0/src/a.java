package w8;

import com.badlogic.gdx.math.GridPoint2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[][] f72428a = new int[13][];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<GridPoint2> f72429b = new ArrayList();

    public a() {
        for (int i10 = 0; i10 < 13; i10++) {
            this.f72428a[i10] = new int[c(i10)];
        }
    }

    public static int c(int i10) {
        return i10 % 2 == 0 ? 6 : 7;
    }

    public static boolean g(GridPoint2 gridPoint2) {
        int i10;
        int i11 = gridPoint2.f33309x;
        return i11 >= 0 && (i10 = gridPoint2.f33310y) >= 0 && i10 < 13 && i11 < c(i10);
    }

    public static GridPoint2 k(GridPoint2 gridPoint2, int i10) {
        int i11 = gridPoint2.f33310y;
        int i12 = i11 % 2 == 0 ? 1 : 0;
        if (i10 == 0) {
            return new GridPoint2(gridPoint2.f33309x - 1, i11);
        }
        if (i10 == 1) {
            return new GridPoint2(gridPoint2.f33309x + 1, i11);
        }
        if (i10 == 2) {
            return new GridPoint2(gridPoint2.f33309x + (i12 == 0 ? -1 : 0), i11 - 1);
        }
        if (i10 == 3) {
            return new GridPoint2(gridPoint2.f33309x + i12, i11 - 1);
        }
        if (i10 != 4) {
            return new GridPoint2(gridPoint2.f33309x + i12, i11 + 1);
        }
        return new GridPoint2(gridPoint2.f33309x + (i12 == 0 ? -1 : 0), i11 + 1);
    }

    public static int n() {
        int iC = 0;
        for (int i10 = 0; i10 < 13; i10++) {
            iC += c(i10);
        }
        return iC;
    }

    public boolean a(GridPoint2 gridPoint2) {
        if (f(gridPoint2) != 0) {
            return false;
        }
        if (this.f72429b.isEmpty()) {
            return true;
        }
        for (int i10 = 0; i10 < 6; i10++) {
            if (f(k(gridPoint2, i10)) != 0) {
                return true;
            }
        }
        return false;
    }

    public final List<GridPoint2> b(GridPoint2 gridPoint2) {
        GridPoint2 gridPoint2K = k(gridPoint2, 5);
        if (!g(gridPoint2K)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 6; i10++) {
            GridPoint2 gridPoint2K2 = k(gridPoint2K, i10);
            if (!g(gridPoint2K2)) {
                return null;
            }
            arrayList.add(gridPoint2K2);
        }
        return arrayList;
    }

    public List<GridPoint2> d() {
        Iterator<GridPoint2> it = this.f72429b.iterator();
        while (it.hasNext()) {
            List<GridPoint2> listJ = j(it.next());
            if (listJ != null) {
                return listJ;
            }
        }
        return null;
    }

    public final List<GridPoint2> e(int i10, List<GridPoint2> list) {
        if (list == null) {
            return null;
        }
        Iterator<GridPoint2> it = list.iterator();
        while (it.hasNext()) {
            if (f(it.next()) != i10) {
                return null;
            }
        }
        return list;
    }

    public int f(GridPoint2 gridPoint2) {
        if (g(gridPoint2)) {
            return this.f72428a[gridPoint2.f33310y][gridPoint2.f33309x];
        }
        return 0;
    }

    public boolean h() {
        return this.f72429b.size() >= n();
    }

    public final List<GridPoint2> i(GridPoint2 gridPoint2, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GridPoint2(gridPoint2));
        while (arrayList.size() < i11) {
            gridPoint2 = k(gridPoint2, i10);
            if (!g(gridPoint2)) {
                return null;
            }
            arrayList.add(gridPoint2);
        }
        return arrayList;
    }

    public final List<GridPoint2> j(GridPoint2 gridPoint2) {
        int iF = f(gridPoint2);
        if (iF == 0) {
            return null;
        }
        List<GridPoint2> listE = e(iF, i(gridPoint2, 1, 6));
        if (listE == null) {
            listE = e(iF, i(gridPoint2, 4, 6));
        }
        if (listE == null) {
            listE = e(iF, i(gridPoint2, 5, 6));
        }
        if (listE == null) {
            listE = e(iF, o(gridPoint2, 5));
        }
        if (listE == null) {
            listE = e(iF, o(gridPoint2, 3));
        }
        return listE == null ? e(iF, b(gridPoint2)) : listE;
    }

    public void l(GridPoint2 gridPoint2, int i10) {
        this.f72428a[gridPoint2.f33310y][gridPoint2.f33309x] = i10;
        this.f72429b.add(new GridPoint2(gridPoint2));
    }

    public void m() {
        for (int i10 = 0; i10 < 13; i10++) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f72428a[i10];
                if (i11 < iArr.length) {
                    iArr[i11] = 0;
                    i11++;
                }
            }
        }
        this.f72429b.clear();
    }

    public final List<GridPoint2> o(GridPoint2 gridPoint2, int i10) {
        List<GridPoint2> listI;
        List<GridPoint2> listI2 = i(gridPoint2, 1, 3);
        if (listI2 == null || (listI = i(gridPoint2, i10, 3)) == null) {
            return null;
        }
        GridPoint2 gridPoint2K = k(k(gridPoint2, i10), 1);
        if (!g(gridPoint2K)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listI2);
        arrayList.addAll(listI);
        arrayList.add(gridPoint2K);
        return arrayList;
    }
}
