package com.mygdx.screen.battleship;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.f;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[][] f60994a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 10, 10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<com.mygdx.screen.battleship.c> f60995b = new ArrayList();

    /* JADX INFO: renamed from: com.mygdx.screen.battleship.a$a, reason: collision with other inner class name */
    public class C1465a implements com.mygdx.screen.battleship.c.b {
        public C1465a() {
        }

        @Override // com.mygdx.screen.battleship.c.b
        public boolean a(int i10, int i11) {
            if (!a.this.g(i10, i11)) {
                return false;
            }
            a.this.f60994a[i10][i11] = 1;
            return false;
        }
    }

    public class b implements com.mygdx.screen.battleship.c.b {
        public b() {
        }

        @Override // com.mygdx.screen.battleship.c.b
        public boolean a(int i10, int i11) {
            return (a.this.g(i10, i11) && a.this.f60994a[i10][i11] == 0) ? false : true;
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f60998a;

        public c(List list) {
            this.f60998a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.d(this.f60998a);
        }
    }

    public class d implements com.mygdx.screen.battleship.c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f61000a;

        public d(List list) {
            this.f61000a = list;
        }

        @Override // com.mygdx.screen.battleship.c.b
        public boolean a(int i10, int i11) {
            this.f61000a.remove(new GridPoint2(i10, i11));
            return false;
        }
    }

    public class e implements com.mygdx.screen.battleship.c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61003b;

        public e(int i10, int i11) {
            this.f61002a = i10;
            this.f61003b = i11;
        }

        @Override // com.mygdx.screen.battleship.c.b
        public boolean a(int i10, int i11) {
            return i10 == this.f61002a && i11 == this.f61003b;
        }
    }

    public void b(com.mygdx.screen.battleship.c cVar) {
        if (!this.f60995b.contains(cVar)) {
            this.f60995b.add(cVar);
        }
        j();
    }

    public void c() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList.add(new com.mygdx.screen.battleship.c(1));
        }
        for (int i11 = 0; i11 < 3; i11++) {
            arrayList.add(new com.mygdx.screen.battleship.c(2));
        }
        for (int i12 = 0; i12 < 2; i12++) {
            arrayList.add(new com.mygdx.screen.battleship.c(3));
        }
        arrayList.add(new com.mygdx.screen.battleship.c(4));
        d(arrayList);
    }

    public void d(List<com.mygdx.screen.battleship.c> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 10; i10++) {
            for (int i11 = 0; i11 < 10; i11++) {
                arrayList.add(new GridPoint2(i10, i11));
            }
        }
        Collections.shuffle(arrayList);
        for (int i12 = 0; i12 < list.size(); i12++) {
            i(list.get(i12), arrayList, 0, new c(list));
        }
    }

    public void e() {
        this.f60994a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 10, 10);
        this.f60995b.clear();
    }

    public com.mygdx.screen.battleship.c f(int i10, int i11) {
        for (int i12 = 0; i12 < this.f60995b.size(); i12++) {
            com.mygdx.screen.battleship.c cVar = this.f60995b.get(i12);
            if (!cVar.b(new e(i10, i11))) {
                return cVar;
            }
        }
        return null;
    }

    public boolean g(int i10, int i11) {
        return i10 >= 0 && i11 >= 0 && i10 < 10 && i11 < 10;
    }

    public void h(com.mygdx.screen.battleship.c cVar) {
        this.f60995b.remove(cVar);
        j();
    }

    public final void i(com.mygdx.screen.battleship.c cVar, List<GridPoint2> list, int i10, Runnable runnable) {
        if (i10 > 1) {
            runnable.run();
        }
        cVar.f61024d = f.u(0, 1) == 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            GridPoint2 gridPoint2 = list.get(i11);
            cVar.d(gridPoint2.f33309x, gridPoint2.f33310y);
            if (k(cVar)) {
                cVar.a(new d(list));
                b(cVar);
                return;
            }
        }
        cVar.f61024d = !cVar.f61024d;
        i(cVar, list, i10 + 1, runnable);
    }

    public void j() {
        this.f60994a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 10, 10);
        for (int i10 = 0; i10 < this.f60995b.size(); i10++) {
            this.f60995b.get(i10).a(new C1465a());
        }
    }

    public boolean k(com.mygdx.screen.battleship.c cVar) {
        return cVar.b(new b());
    }
}
