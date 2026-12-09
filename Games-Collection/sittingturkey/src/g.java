package v8;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.mygdx.screen.sittingturkey.SittingTurkeyScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SittingTurkeyScreen f71757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Group f71758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<v8.c> f71760d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f71761e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.h();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v8.c f71763a;

        public b(v8.c cVar) {
            this.f71763a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.g(this.f71763a);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v8.c f71765a;

        public c(v8.c cVar) {
            this.f71765a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f(this.f71765a);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.l();
        }
    }

    public class e implements f9.a<Void> {
        public e() {
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Void r10) {
            g.this.t();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f71757a.Z0();
        }
    }

    /* JADX INFO: renamed from: v8.g$g, reason: collision with other inner class name */
    public class C1650g implements Comparator<v8.c> {
        public C1650g() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(v8.c cVar, v8.c cVar2) {
            return cVar2.f71742l.i() - cVar.f71742l.i();
        }
    }

    public g(SittingTurkeyScreen sittingTurkeyScreen, Group group, String str) {
        this.f71757a = sittingTurkeyScreen;
        this.f71758b = group;
        this.f71759c = str;
    }

    public void d(v8.c cVar) {
        this.f71760d.add(cVar);
        cVar.f71741k = this;
        SittingTurkeyScreen.b1(cVar, this.f71758b);
    }

    public v8.c e() {
        Iterator<v8.c> it = this.f71760d.iterator();
        while (it.hasNext()) {
            it.next().f71742l.j();
        }
        Collections.sort(this.f71760d, new C1650g());
        return v().get(0);
    }

    public void f(v8.c cVar) {
        if (cVar.f71742l.l()) {
            cVar.f71742l.n();
        }
        p(2.0f);
    }

    public void g(v8.c cVar) {
        r(new c(cVar), 1.0f);
    }

    public final void h() {
        Iterator<v8.c> it = this.f71760d.iterator();
        while (it.hasNext()) {
            v8.a.g(this, it.next());
        }
        i(e());
    }

    public void i(v8.c cVar) {
        this.f71760d.remove(cVar);
        cVar.S();
        cVar.f71741k = null;
        this.f71757a.P0().e(cVar, new b(cVar));
    }

    public void j() {
        for (int i10 = 0; i10 < 3; i10++) {
            d(this.f71757a.P0().g());
        }
        n();
    }

    public String k() {
        return this.f71759c;
    }

    public final void l() {
        this.f71757a.T0();
        if (this.f71757a.X0()) {
            return;
        }
        if (this.f71757a.P0().f()) {
            this.f71757a.P0().j(new e());
        } else {
            t();
        }
    }

    public void m(v8.c cVar) {
        int iIndexOf = this.f71760d.indexOf(cVar);
        float size = ((this.f71760d.size() - 1) * 40.0f) / 2.0f;
        cVar.clearActions();
        float width = this.f71758b.getWidth() / 2.0f;
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33351e;
        cVar.addAction(Actions.parallel(Actions.moveToAligned(width, -30.0f, 4, 0.4f, dVar), Actions.rotateTo((iIndexOf * 40.0f) - size, 0.4f, dVar), Actions.scaleTo(0.9f, 0.9f, 0.4f, dVar)));
    }

    public void n() {
        Iterator<v8.c> it = this.f71760d.iterator();
        while (it.hasNext()) {
            m(it.next());
        }
    }

    public void o() {
        this.f71760d.clear();
        this.f71761e = null;
    }

    public void p(float f10) {
        r(new d(), f10);
    }

    public void q() {
        Runnable runnable = this.f71761e;
        if (runnable != null) {
            runnable.run();
        }
        this.f71761e = null;
    }

    public void r(Runnable runnable, float f10) {
        this.f71758b.addAction(Actions.sequence(Actions.delay(f10), Actions.run(runnable)));
    }

    public void s(Runnable runnable) {
        this.f71761e = runnable;
    }

    public final void t() {
        v8.c cVarG = this.f71757a.P0().g();
        if (cVarG != null) {
            d(cVarG);
            n();
        }
        r(new f(), 1.0f);
    }

    public void u() {
        q();
        r(new a(), 1.0f);
    }

    public List<v8.c> v() {
        ArrayList arrayList = new ArrayList();
        for (v8.c cVar : this.f71760d) {
            v8.a aVar = cVar.f71742l;
            if (aVar != null && aVar.l()) {
                arrayList.add(cVar);
            }
        }
        return arrayList.isEmpty() ? this.f71760d : arrayList;
    }
}
