package com.mygdx;

import com.mygdx.screen.LoadingScreen;
import d3.f;
import d3.g;
import d3.l;
import java.util.HashMap;
import n7.c;
import n7.d;
import n7.e;
import n7.h;
import n7.i;
import n7.j;

/* JADX INFO: loaded from: classes5.dex */
public class b extends f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f60718j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f60719k = "1.0.0";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Thread f60720l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n7.a f60721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f60722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n7.b f60723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f60724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f60725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AssetPackController f60726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f60727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f60728i;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f60729a;

        public a(l lVar) {
            this.f60729a = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.e(this.f60729a);
        }
    }

    /* JADX INFO: renamed from: com.mygdx.b$b, reason: collision with other inner class name */
    public class RunnableC1455b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f60731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l f60732b;

        /* JADX INFO: renamed from: com.mygdx.b$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l lVar = b.this.f60728i;
                RunnableC1455b runnableC1455b = RunnableC1455b.this;
                if (lVar == runnableC1455b.f60731a) {
                    b.this.f60728i = null;
                    RunnableC1455b.this.f60732b.dispose();
                    RunnableC1455b runnableC1455b2 = RunnableC1455b.this;
                    b.super.e(runnableC1455b2.f60731a);
                }
            }
        }

        public RunnableC1455b(l lVar, l lVar2) {
            this.f60731a = lVar;
            this.f60732b = lVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.f64387a.m(new a());
        }
    }

    public b() {
        this(new c(), new e(), new d(), new n7.g(), false, "1.0.0");
    }

    @Override // d3.c
    public void c() {
        f60720l = Thread.currentThread();
        this.f60723d.initialize();
        h hVar = this.f60722c;
        if (hVar != null) {
            hVar.initialize();
        }
        if (f60718j) {
            g.f64387a.q(3);
        } else {
            g.f64387a.q(0);
        }
        HashMap map = new HashMap();
        map.put("debug_mode", String.valueOf(f60718j));
        map.put("version", f60719k);
        this.f60723d.b("game_launch", map);
        f9.c.f();
        f9.b.a();
        e(new LoadingScreen(this));
    }

    @Override // d3.f, d3.c
    public void dispose() {
        super.dispose();
        q7.d.i().e();
    }

    @Override // d3.f
    public void e(l lVar) {
        if (f60720l != null && Thread.currentThread() != f60720l) {
            g.f64387a.m(new a(lVar));
            return;
        }
        if (lVar != a()) {
            l lVar2 = this.f60728i;
            if (lVar2 == null || lVar2 != lVar) {
                l lVarA = a();
                if ((lVarA instanceof com.mygdx.screen.a) && lVar != null) {
                    this.f60728i = lVar;
                    ((com.mygdx.screen.a) lVarA).b0(new RunnableC1455b(lVar, lVarA));
                } else {
                    this.f60728i = null;
                    if (lVarA != null) {
                        lVarA.dispose();
                    }
                    super.e(lVar);
                }
            }
        }
    }

    public String i() {
        return this.f60727h;
    }

    public void j(String str) {
        this.f60727h = str;
    }

    public final void k(String str) {
        n7.b bVar = this.f60723d;
        if (bVar == null) {
            return;
        }
        bVar.e("pack_state", str);
        this.f60723d.e("pack_root", q7.g.e() ? "mounted" : "null");
        this.f60723d.e("pack_index", String.valueOf(q7.g.b()));
    }

    public boolean l() {
        if (q7.g.d()) {
            k("bundled");
            return true;
        }
        this.f60726g.A();
        boolean z10 = this.f60726g.getState() == AssetPackController.State.READY;
        q7.g.g(z10 ? this.f60726g.u() : null);
        k(this.f60726g.getState().name());
        return z10;
    }

    public b(n7.a aVar, h hVar, n7.b bVar, j jVar, boolean z10, String str) {
        this(aVar, hVar, bVar, jVar, new n7.f(), z10, str);
    }

    public b(n7.a aVar, h hVar, n7.b bVar, j jVar, i iVar, boolean z10, String str) {
        this(aVar, hVar, bVar, jVar, iVar, new com.mygdx.a(), z10, str);
    }

    public b(n7.a aVar, h hVar, n7.b bVar, j jVar, i iVar, AssetPackController assetPackController, boolean z10, String str) {
        this.f60727h = "unknown";
        this.f60728i = null;
        this.f60721b = aVar;
        this.f60722c = hVar;
        this.f60723d = bVar;
        this.f60724e = jVar;
        this.f60725f = iVar;
        this.f60726g = assetPackController;
        f60718j = z10;
        f60719k = str;
    }
}
