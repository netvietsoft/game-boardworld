package v8;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.mygdx.screen.sittingturkey.SittingTurkeyScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f71707f = {13, 11, 3, 1, 1, 1, 2, 2, 1, 3, 3, 1, 6, 1, 1, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Group f71708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Group f71709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Group f71710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<v8.c> f71711d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<v8.c> f71712e = new ArrayList();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v8.c f71713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f71714b;

        public a(v8.c cVar, Runnable runnable) {
            this.f71713a = cVar;
            this.f71714b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.k(this.f71713a, this.f71714b);
        }
    }

    /* JADX INFO: renamed from: v8.b$b, reason: collision with other inner class name */
    public class RunnableC1649b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v8.c f71716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Actor f71717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Runnable f71718c;

        /* JADX INFO: renamed from: v8.b$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC1649b.this.f71717b.setVisible(false);
            }
        }

        public RunnableC1649b(v8.c cVar, Actor actor, Runnable runnable) {
            this.f71716a = cVar;
            this.f71717b = actor;
            this.f71718c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f71716a.N();
            this.f71716a.T();
            b.this.i(new a(), 0.4f);
            this.f71718c.run();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v8.c f71721a;

        public c(v8.c cVar) {
            this.f71721a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f71721a.S();
            this.f71721a.I();
            this.f71721a.N();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f9.a f71723a;

        public d(f9.a aVar) {
            this.f71723a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.d(this.f71723a);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v8.c f71725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f71726b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f71725a.N();
            }
        }

        public e(v8.c cVar, float f10) {
            this.f71725a = cVar;
            this.f71726b = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f71725a.clearActions();
            this.f71725a.addAction(Actions.moveTo(this.f71726b, 0.0f, 0.4f));
            b.this.i(new a(), 0.4f);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f9.a f71729a;

        public f(f9.a aVar) {
            this.f71729a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Collections.shuffle(b.this.f71712e);
            Iterator<v8.c> it = b.this.f71712e.iterator();
            while (it.hasNext()) {
                it.next().setVisible(false);
            }
            b.this.f71712e.get(0).setVisible(true);
            this.f71729a.accept(null);
        }
    }

    public b(String str, Group group, Group group2, Group group3) {
        this.f71708a = group;
        this.f71709b = group2;
        this.f71710c = group3;
        for (int i10 = 0; i10 < f71707f.length; i10++) {
            for (int i11 = 0; i11 < f71707f[i10]; i11++) {
                this.f71711d.add(new v8.c(str, "action/", "card_back1", "action" + i10, null, group, 4));
            }
        }
    }

    public void c() {
        if (this.f71710c.getChildren().f33589b <= 1) {
            return;
        }
        this.f71710c.getChildren().peek().setVisible(true);
    }

    public final void d(f9.a<Void> aVar) {
        int i10 = 0;
        while (i10 < this.f71712e.size()) {
            i(new e(this.f71712e.get(i10), i10 == 0 ? -100.0f : 100.0f), i10 * 0.1f);
            i10++;
        }
        i(new f(aVar), (this.f71712e.size() * 0.1f) + 1.0f);
    }

    public void e(v8.c cVar, Runnable runnable) {
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        cVar.V();
        SittingTurkeyScreen.b1(cVar, this.f71709b);
        cVar.clearActions();
        float width = this.f71709b.getWidth() / 2.0f;
        float height = this.f71709b.getHeight() / 2.0f;
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33351e;
        cVar.addAction(Actions.sequence(Actions.parallel(Actions.moveToAligned(width, height, 1, 0.4f, dVar), Actions.rotateTo(0.0f, 0.4f, dVar), Actions.scaleTo(1.0f, 1.0f, 0.4f, dVar)), Actions.run(new a(cVar, runnable))));
    }

    public boolean f() {
        return this.f71712e.isEmpty();
    }

    public v8.c g() {
        if (this.f71712e.isEmpty()) {
            return null;
        }
        v8.c cVarRemove = this.f71712e.remove(0);
        if (!this.f71712e.isEmpty()) {
            this.f71712e.get(0).setVisible(true);
        }
        return cVarRemove;
    }

    public void h() {
        Iterator<v8.c> it = this.f71711d.iterator();
        while (it.hasNext()) {
            it.next().O();
        }
        while (this.f71710c.getChildren().f33589b > 1) {
            this.f71710c.getChildren().peek().remove();
        }
        this.f71712e.clear();
        this.f71712e.addAll(this.f71711d);
        Collections.shuffle(this.f71712e);
        this.f71712e.get(0).setVisible(true);
    }

    public void i(Runnable runnable, float f10) {
        this.f71708a.addAction(Actions.sequence(Actions.delay(f10), Actions.run(runnable)));
    }

    public void j(f9.a<Void> aVar) {
        this.f71712e.clear();
        for (v8.c cVar : this.f71711d) {
            if (cVar.f71741k == null && !cVar.f71740j) {
                this.f71712e.add(cVar);
            }
        }
        for (int i10 = 0; i10 < this.f71712e.size(); i10++) {
            v8.c cVar2 = this.f71712e.get(i10);
            SittingTurkeyScreen.b1(cVar2, this.f71708a);
            cVar2.setVisible(true);
            i(new c(cVar2), i10 * 0.1f);
        }
        i(new d(aVar), (this.f71712e.size() * 0.1f) + 0.5f);
    }

    public final void k(v8.c cVar, Runnable runnable) {
        cVar.P();
        Actor actorPeek = this.f71710c.getChildren().peek();
        SittingTurkeyScreen.b1(cVar, this.f71710c);
        i(new RunnableC1649b(cVar, actorPeek, runnable), 1.0f);
    }
}
