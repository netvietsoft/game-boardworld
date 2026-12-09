package com.mygdx.screen.oldmaid;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.MoveToAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class OldMaidScreen extends BaseGameScreen {
    public n8.c A;
    public n8.c B;
    public final List<n8.c> C;
    public final List<n8.c> D;
    public int E;
    public boolean F;
    public Image G;
    public Label H;
    public float I;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61699v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List<n8.b> f61700w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List<n8.b> f61701x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public n8.c f61702y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public n8.c f61703z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n8.c f61704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n8.c f61705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Runnable f61706c;

        /* JADX INFO: renamed from: com.mygdx.screen.oldmaid.OldMaidScreen$a$a, reason: collision with other inner class name */
        public class RunnableC1484a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n8.b f61708a;

            public RunnableC1484a(n8.b bVar) {
                this.f61708a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                OldMaidScreen.this.p1(aVar.f61705b, aVar.f61704a, this.f61708a, aVar.f61706c);
                a.this.f61704a.G();
            }
        }

        public a(n8.c cVar, n8.c cVar2, Runnable runnable) {
            this.f61704a = cVar;
            this.f61705b = cVar2;
            this.f61706c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61704a.V(10.0f);
            n8.b bVarP = this.f61704a.P();
            OldMaidScreen.this.g1(this.f61704a, this.f61705b, bVarP, new RunnableC1484a(bVarP));
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n8.c f61710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f61711b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f61711b.run();
            }
        }

        public b(n8.c cVar, Runnable runnable) {
            this.f61710a = cVar;
            this.f61711b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OldMaidScreen.this.n1(this.f61710a)) {
                q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
            }
            OldMaidScreen.this.f60784c.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new a())));
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OldMaidScreen.this.e1();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OldMaidScreen.this.q0();
            OldMaidScreen.this.t1();
        }
    }

    public class e implements com.mygdx.screen.oldmaid.a.c {
        public e() {
        }

        @Override // com.mygdx.screen.oldmaid.a.c
        public void a(int i10, boolean z10) {
            OldMaidScreen.this.c1(i10, z10);
            OldMaidScreen.this.t1();
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n8.c f61717a;

        public f(n8.c cVar) {
            this.f61717a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            OldMaidScreen.this.m1(this.f61717a);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i10 = 0; i10 < OldMaidScreen.this.f61701x.size(); i10++) {
                ((n8.b) OldMaidScreen.this.f61701x.get(i10)).addAction(Actions.sequence(Actions.delay(com.badlogic.gdx.math.f.s(0.1f, 0.6f)), n8.c.K(139.0f, 184.5f, 0.4f)));
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OldMaidScreen.this.r1();
        }
    }

    public class i implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OldMaidScreen.this.o1();
            }
        }

        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i10 = 0; i10 < OldMaidScreen.this.C.size(); i10++) {
                ((n8.c) OldMaidScreen.this.C.get(i10)).H();
            }
            OldMaidScreen.this.f60784c.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new a())));
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OldMaidScreen.this.o1();
        }
    }

    public class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n8.b f61724a;

        public k(n8.b bVar) {
            this.f61724a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            n8.b.G(this.f61724a, OldMaidScreen.this.f61699v);
        }
    }

    public class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61726a;

        public l(int i10) {
            this.f61726a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            OldMaidScreen.this.s1(this.f61726a);
        }
    }

    public class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n8.c f61728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n8.c f61729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Runnable f61730c;

        public class a implements Runnable {

            /* JADX INFO: renamed from: com.mygdx.screen.oldmaid.OldMaidScreen$m$a$a, reason: collision with other inner class name */
            public class C1485a extends ClickListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ n8.b f61733a;

                public C1485a(n8.b bVar) {
                    this.f61733a = bVar;
                }

                @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
                public void clicked(InputEvent inputEvent, float f10, float f11) {
                    m mVar = m.this;
                    OldMaidScreen.this.l1(mVar.f61729b, mVar.f61728a, this.f61733a, mVar.f61730c);
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                m.this.f61728a.V(20.0f);
                for (int i10 = 0; i10 < m.this.f61728a.f68336c.size(); i10++) {
                    n8.b bVar = m.this.f61728a.f68336c.get(i10);
                    bVar.addListener(new C1485a(bVar));
                }
            }
        }

        public m(n8.c cVar, n8.c cVar2, Runnable runnable) {
            this.f61728a = cVar;
            this.f61729b = cVar2;
            this.f61730c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            OldMaidScreen.this.j1();
            this.f61728a.toFront();
            this.f61728a.M(OldMaidScreen.this.f60783b.i() / 2.0f, OldMaidScreen.this.f60783b.h() / 2.0f);
            this.f61728a.T();
            OldMaidScreen.this.f60784c.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new a())));
        }
    }

    public OldMaidScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61700w = new ArrayList();
        this.f61701x = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
        this.E = 0;
        this.F = true;
    }

    private void a1(float f10, float f11) {
        Image image = new Image(q7.d.i().u());
        this.G = image;
        image.setSize(f10, f11);
        this.G.setColor(0.0f, 0.0f, 0.0f, 0.0f);
        this.G.setVisible(false);
        Image image2 = this.G;
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        this.f60784c.addActor(this.G);
        Label label = new Label(f9.c.b("select_a_card"), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.H = label;
        label.setFontScale(1.6f);
        this.H.pack();
        this.I = (f10 / 2.0f) - (this.H.getPrefWidth() / 2.0f);
        this.H.setPosition(f10, f11 - 400.0f);
        this.H.setVisible(false);
        this.H.setTouchable(touchable);
        this.f60784c.addActor(this.H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.D.size(); i10++) {
            arrayList.add(this.D.get(i10).f68335b);
        }
        z0();
        new n8.a(this.f60783b.i(), this.f60783b.h(), this.f60782a, arrayList, new d()).show(this.f60784c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t1() {
        this.D.clear();
        this.f61701x.clear();
        this.f61701x.addAll(this.f61700w);
        Collections.shuffle(this.f61701x);
        for (int i10 = 0; i10 < this.f61700w.size(); i10++) {
            n8.b bVar = this.f61700w.get(i10);
            bVar.clearActions();
            bVar.clearListeners();
            bVar.H();
            bVar.setScale(1.0f);
            bVar.setRotation(0.0f);
            bVar.setOrigin(bVar.getWidth() / 2.0f, bVar.getHeight() / 2.0f);
            this.f61699v.addActor(bVar);
            bVar.setPosition(139.0f, 184.5f, 1);
        }
        for (int i11 = 0; i11 < this.C.size(); i11++) {
            this.C.get(i11).R(this.F);
        }
        q1();
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void Z0(n8.c cVar, n8.c cVar2, Runnable runnable) {
        cVar2.T();
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.3f), Actions.run(new a(cVar2, cVar, runnable))));
    }

    public final n8.c b1(boolean z10, String str, float f10, float f11, float f12, float f13, float f14, int i10) {
        n8.c cVar = new n8.c(z10, str, f10, f11);
        cVar.setPosition(f12, f13, i10);
        cVar.setRotation(f14);
        cVar.J();
        this.f60784c.addActor(cVar);
        return cVar;
    }

    public final void c1(int i10, boolean z10) {
        this.F = z10;
        this.C.clear();
        this.E = 0;
        if (i10 == 4) {
            this.C.add(this.f61702y);
            this.C.add(this.f61703z);
            this.C.add(this.A);
            this.C.add(this.B);
        } else {
            this.C.add(this.f61702y);
            this.C.add(this.A);
        }
        for (int i11 = 0; i11 < this.C.size(); i11++) {
            n8.c cVar = this.C.get(i11);
            cVar.f68339f = new f(cVar);
        }
    }

    public final void d1(n8.c cVar, n8.b bVar, float f10, float f11) {
        bVar.toFront();
        Vector2 vector2StageToLocalCoordinates = cVar.stageToLocalCoordinates(new Vector2((this.f60783b.i() / 2.0f) + f10, this.f60783b.h() / 2.0f));
        if (cVar.f68334a) {
            bVar.o(true, 0.8f);
        } else {
            bVar.addAction(Actions.scaleTo(0.8f, 0.8f, 0.4f));
        }
        MoveToAction moveToActionK = n8.c.K(vector2StageToLocalCoordinates.f33321x, vector2StageToLocalCoordinates.f33322y, 0.4f);
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33351e;
        moveToActionK.setInterpolation(dVar);
        bVar.addAction(Actions.sequence(Actions.parallel(moveToActionK, Actions.rotateTo(f11, 0.4f, dVar)), Actions.run(new k(bVar))));
    }

    public final int f1(int i10) {
        int size = i10 - 1;
        if (size < 0) {
            size = this.C.size() - 1;
        }
        while (this.C.get(size).N()) {
            size--;
            if (size < 0) {
                size = this.C.size() - 1;
            }
        }
        return size;
    }

    public final void g1(n8.c cVar, n8.c cVar2, n8.b bVar, Runnable runnable) {
        Image image = cVar.f68340g;
        image.toFront();
        Vector2 vector2StageToLocalCoordinates = cVar.stageToLocalCoordinates(cVar2.localToStageCoordinates(new Vector2(250.0f, 100.0f)));
        image.setPosition(vector2StageToLocalCoordinates.f33321x, vector2StageToLocalCoordinates.f33322y, 1);
        image.setVisible(true);
        image.addAction(Actions.sequence(Actions.moveToAligned(vector2StageToLocalCoordinates.f33321x, 100.0f, 1, 0.6f), Actions.moveToAligned(500.0f, 100.0f, 1, 1.0f), n8.c.K(bVar.getX() + bVar.getOriginX(), bVar.getY() + bVar.getOriginY(), 0.4f), Actions.visible(false), Actions.run(runnable)));
    }

    public final void h1(n8.c cVar, n8.c cVar2, Runnable runnable) {
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new m(cVar2, cVar, runnable))));
    }

    public final void i1() {
        this.G.clearActions();
        this.G.addAction(Actions.sequence(Actions.alpha(0.0f, 0.6f), Actions.visible(false)));
        this.H.clearActions();
        this.H.addAction(Actions.sequence(Actions.moveTo(this.f60783b.i(), this.H.getY(), 0.4f), Actions.visible(false)));
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    public final void j1() {
        this.G.setVisible(true);
        this.G.toFront();
        this.G.clearActions();
        this.G.addAction(Actions.alpha(0.6f, 0.6f));
        this.H.setVisible(true);
        this.H.toFront();
        this.H.clearActions();
        this.H.setX(this.f60783b.i());
        Label label = this.H;
        label.addAction(Actions.moveTo(this.I, label.getY(), 0.4f));
    }

    public final void k1(String str) {
        n8.b bVar = new n8.b(str);
        bVar.setPosition(139.0f, 184.5f, 1);
        this.f61700w.add(bVar);
        this.f61699v.addActor(bVar);
    }

    public final void l1(n8.c cVar, n8.c cVar2, n8.b bVar, Runnable runnable) {
        for (int i10 = 0; i10 < cVar2.f68336c.size(); i10++) {
            cVar2.f68336c.get(i10).clearListeners();
        }
        cVar2.L();
        cVar2.Q(bVar);
        cVar2.G();
        p1(cVar, cVar2, bVar, runnable);
        i1();
    }

    public final void m1(n8.c cVar) {
        if (this.D.isEmpty()) {
            this.E = this.C.indexOf(cVar);
        }
        this.D.add(cVar);
        cVar.X(this.D.size());
        if (this.D.size() >= this.C.size() - 1) {
            for (int i10 = 0; i10 < this.C.size(); i10++) {
                n8.c cVar2 = this.C.get(i10);
                if (!this.D.contains(cVar2)) {
                    this.D.add(cVar2);
                    cVar2.X(this.D.size());
                    cVar2.S();
                }
            }
        }
        if (this.D.size() >= this.C.size()) {
            this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c())));
        }
    }

    public final boolean n1(n8.c cVar) {
        List<n8.b> listI = cVar.I();
        if (listI == null) {
            return false;
        }
        cVar.Q(listI.get(0));
        cVar.Q(listI.get(1));
        cVar.G();
        float fU = com.badlogic.gdx.math.f.u(-3, 3) * 20.0f;
        d1(cVar, listI.get(0), -50.0f, fU);
        d1(cVar, listI.get(1), 50.0f, fU);
        cVar.V(10.0f);
        return true;
    }

    public final void o1() {
        boolean z10 = false;
        for (int i10 = 0; i10 < this.C.size(); i10++) {
            if (n1(this.C.get(i10))) {
                z10 = true;
            }
        }
        if (z10) {
            this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new j())));
        } else {
            s1(1);
        }
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "oldmaid", 4).show(this.f60784c);
    }

    public final void p1(n8.c cVar, n8.c cVar2, n8.b bVar, Runnable runnable) {
        cVar.W(bVar);
        n8.b.G(bVar, cVar);
        cVar.V(10.0f);
        cVar2.V(10.0f);
        MoveToAction moveToActionK = n8.c.K(250.0f, cVar.f68334a ? 100.0f : 200.0f, 0.4f);
        moveToActionK.setInterpolation(com.badlogic.gdx.math.d.f33351e);
        bVar.addAction(moveToActionK);
        bVar.o(!cVar.f68334a, 1.0f);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new b(cVar, runnable))));
    }

    public final void q1() {
        int size = this.f61701x.size() / 2;
        int i10 = 0;
        while (i10 < this.f61701x.size()) {
            this.f61701x.get(i10).addAction(n8.c.K((i10 < size ? -200.0f : 200.0f) + 139.0f, 184.5f, 0.4f));
            i10++;
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new g())));
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.8f), Actions.run(new h())));
    }

    public final void r1() {
        int size = this.E;
        int i10 = 0;
        while (!this.f61701x.isEmpty()) {
            List<n8.b> list = this.f61701x;
            this.C.get(size).F(list.remove(list.size() - 1), i10 * 0.1f);
            i10++;
            size = (size + 1) % this.C.size();
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay((i10 * 0.1f) + 1.0f), Actions.run(new i())));
    }

    public final void s1(int i10) {
        if (this.D.size() >= this.C.size()) {
            return;
        }
        int i11 = i10 + 1;
        if (i11 >= this.C.size()) {
            i11 = 0;
        }
        l lVar = new l(i11);
        n8.c cVar = this.C.get(i10);
        if (cVar.N()) {
            s1(i11);
            return;
        }
        n8.c cVar2 = this.C.get(f1(i10));
        if (cVar.f68334a) {
            Z0(cVar, cVar2, lVar);
        } else {
            h1(cVar, cVar2, lVar);
        }
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f61699v = group;
        group.setSize(278.0f, 369.0f);
        this.f61699v.setTransform(false);
        float f10 = fI / 2.0f;
        float f11 = fH / 2.0f;
        this.f61699v.setPosition(f10, f11, 1);
        this.f60784c.addActor(this.f61699v);
        for (int i10 = 1; i10 <= 13; i10++) {
            k1(i10 + "_Club");
            k1(i10 + "_Diamond");
            k1(i10 + "_Heart");
            k1(i10 + "_Spade");
        }
        k1("joker");
        this.f61702y = b1(false, "red", 0.0f, 100.0f, f10, 0.0f, 0.0f, 4);
        this.f61703z = b1(true, "blue", 90.0f, 100.0f, 100.0f, f11, -90.0f, 1);
        this.A = b1(true, "yel", 180.0f, 140.0f, f10, fH - 100.0f, 180.0f, 1);
        this.B = b1(true, "green", -90.0f, 100.0f, fI - 100.0f, f11, 90.0f, 1);
        a1(fI, fH);
        new com.mygdx.screen.oldmaid.a(fI, fH, new e()).show(this.f60784c);
    }
}
