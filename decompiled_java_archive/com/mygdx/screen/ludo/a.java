package com.mygdx.screen.ludo;

import com.badlogic.gdx.math.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f61361a = {-1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f61362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f61365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f61366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f61367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f61368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f61369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f61370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f61371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InterfaceC1476a f61372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public InterfaceC1476a f61373m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public InterfaceC1476a f61374n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC1476a f61375o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public InterfaceC1476a f61376p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f61377q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f61378r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b f61379s;

    /* JADX INFO: renamed from: com.mygdx.screen.ludo.a$a, reason: collision with other inner class name */
    public interface InterfaceC1476a {
        void a(int i10);
    }

    public interface b {
        boolean a(int i10);
    }

    public interface c {
        void a(int i10, int i11);
    }

    public a(String str) {
        this.f61364d = str;
    }

    public void a() {
        if (j()) {
            this.f61371k.run();
        } else {
            e();
        }
    }

    public void b(int i10) {
        Iterator<Integer> it = g(i10).iterator();
        while (it.hasNext()) {
            h(it.next().intValue());
        }
    }

    public boolean c(int i10) {
        return this.f61361a[i10] + this.f61362b == 56;
    }

    public final boolean d(int i10) {
        if (i10 < 0 || i10 >= 56) {
            return false;
        }
        return this.f61378r.a(i10);
    }

    public void e() {
        this.f61370j.run();
    }

    public List<Integer> f() {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f61361a;
            if (i10 >= iArr.length) {
                return arrayList;
            }
            int i11 = iArr[i10];
            int i12 = this.f61362b;
            if (i11 + i12 <= 56 && (i12 == 6 || i11 != -1)) {
                arrayList.add(Integer.valueOf(i10));
            }
            i10++;
        }
    }

    public List<Integer> g(int i10) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (true) {
            int[] iArr = this.f61361a;
            if (i11 >= iArr.length) {
                return arrayList;
            }
            if (iArr[i11] == i10) {
                arrayList.add(Integer.valueOf(i11));
            }
            i11++;
        }
    }

    public final void h(int i10) {
        this.f61374n.a(this.f61361a[i10]);
        this.f61361a[i10] = -1;
        this.f61373m.a(i10);
    }

    public boolean i(int i10) {
        return k(this.f61361a[i10] + this.f61362b);
    }

    public final boolean j() {
        for (int i10 : this.f61361a) {
            if (i10 < 56) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(int i10) {
        if (i10 < 0 || i10 >= 56) {
            return false;
        }
        return this.f61379s.a(i10);
    }

    public void l(int i10) {
        if (this.f61362b == 6 || d(this.f61361a[i10])) {
            e();
        } else {
            m();
        }
        this.f61375o.a(this.f61361a[i10]);
    }

    public void m() {
        this.f61368h.run();
        this.f61366f.run();
    }

    public boolean n(int i10) {
        return d(this.f61361a[i10] + this.f61362b);
    }

    public void o(int i10) {
        this.f61361a = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f61361a[i11] = -1;
        }
        this.f61376p.a(i10);
    }

    public void p() {
        int iU = f.u(1, 6);
        this.f61362b = iU;
        if (iU == 6) {
            this.f61363c++;
        }
        this.f61365e.run();
    }

    public void q() {
        if (this.f61363c == 3) {
            m();
            return;
        }
        if (f().size() > 0) {
            this.f61369i.run();
        } else if (this.f61362b == 6) {
            e();
        } else {
            m();
        }
    }

    public void r(int i10) {
        int[] iArr = this.f61361a;
        int i11 = iArr[i10];
        if (i11 == -1) {
            this.f61374n.a(0);
            this.f61361a[i10] = 0;
            this.f61372l.a(i10);
        } else {
            iArr[i10] = this.f61362b + i11;
            this.f61377q.a(i10, i11 + 1);
            this.f61374n.a(i11);
        }
    }

    public void s(Runnable runnable) {
        this.f61363c = 0;
        this.f61366f = runnable;
        this.f61367g.run();
    }
}
