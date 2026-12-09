package com.mygdx.screen.morris;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.TurnGameScreen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MensMorrisScreen extends TurnGameScreen {
    public static final float[] J = {-100.0f, 1246.0f};
    public float[][] A;
    public float B;
    public float C;
    public final List<Image> D;
    public final List<List<h>> E;
    public h F;
    public boolean G;
    public boolean H;
    public final List<h> I;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61644y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public com.mygdx.screen.morris.a f61645z;

    public class a implements com.mygdx.screen.morris.b.InterfaceC1482b {
        public a() {
        }

        @Override // com.mygdx.screen.morris.b.InterfaceC1482b
        public void a(int i10) {
            MensMorrisScreen.this.V0(i10);
        }
    }

    public class b extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61647a;

        public b(int i10) {
            this.f61647a = i10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            MensMorrisScreen.this.h1(this.f61647a);
        }
    }

    public class c extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f61649a;

        public c(h hVar) {
            this.f61649a = hVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            MensMorrisScreen.this.g1(this.f61649a);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MensMorrisScreen.this.F0();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MensMorrisScreen.this.f1();
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f61653a;

        public f(h hVar) {
            this.f61653a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61653a.f61661d.clearActions();
            this.f61653a.f61660c.setVisible(false);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61655a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MensMorrisScreen.this.q0();
                MensMorrisScreen.this.o1();
            }
        }

        public g(int i10) {
            this.f61655a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string;
            if (this.f61655a == 0) {
                string = null;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("menu/atlas0/new0/");
                sb.append(this.f61655a == 1 ? "checker_white.png" : "checker_black.png");
                string = sb.toString();
            }
            MensMorrisScreen.this.D0(this.f61655a, string, 0.6f, new a());
        }
    }

    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Group f61660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Image f61661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Image f61662e;

        public h(int i10, int i11, Group group, Image image, Image image2) {
            this.f61658a = i10;
            this.f61659b = i11;
            this.f61660c = group;
            this.f61661d = image;
            this.f61662e = image2;
        }
    }

    public MensMorrisScreen(com.mygdx.b bVar) {
        super(bVar);
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.I = new ArrayList();
    }

    private void d1(int i10) {
        q7.d.i().s("menu/sound/obj/completed.mp3").play();
        if (i10 != 0) {
            G0().G(false);
        }
        if (i10 == 1) {
            this.f60777v.o();
        } else if (i10 == 2) {
            this.f60778w.o();
        }
        I0();
        this.G = false;
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new g(i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o1() {
        this.f61645z.o();
        this.F = null;
        this.H = false;
        this.I.clear();
        Y0();
        for (int i10 = 0; i10 < 2; i10++) {
            for (h hVar : this.E.get(i10)) {
                hVar.f61660c.clearActions();
                hVar.f61661d.clearActions();
                hVar.f61661d.setScale(1.0f);
                hVar.f61660c.setVisible(true);
                hVar.f61660c.setTouchable(Touchable.disabled);
                hVar.f61662e.setVisible(false);
                hVar.f61660c.setPosition(i1(hVar.f61659b), j1(i10, hVar.f61659b), 1);
            }
        }
        N0();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public float E0() {
        return 0.6f;
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
        com.mygdx.screen.morris.a.b bVarE = this.f61645z.e(H0());
        if (bVarE == null) {
            f1();
            return;
        }
        h hVarE1 = e1(this.f60779x);
        if (hVarE1 == null) {
            hVarE1 = this.E.get(this.f60779x).get(bVarE.f61674a);
        }
        this.G = false;
        b1(hVarE1, bVarE.f61675b);
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        this.G = z10;
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void N0() {
        G0().G(true);
        boolean z10 = J0() && this.f60779x == 1;
        this.F = null;
        Y0();
        h hVarE1 = e1(this.f60779x);
        if (hVarE1 != null) {
            k1(hVarE1, !z10);
        } else {
            c1(!z10);
        }
        this.G = !z10;
        if (z10) {
            this.f61644y.addAction(Actions.sequence(Actions.delay(E0()), Actions.run(new d())));
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void V0(int i10) {
        int[][] iArr;
        int[][] iArr2;
        if (i10 == 6) {
            this.A = l8.a.f67893a;
            iArr2 = l8.a.f67894b;
            iArr = l8.a.f67895c;
        } else {
            this.A = l8.a.f67896d;
            int[][] iArr3 = i10 == 9 ? l8.a.f67897e : l8.a.f67899g;
            iArr = i10 == 9 ? l8.a.f67898f : l8.a.f67900h;
            iArr2 = iArr3;
        }
        this.B = 154.5f;
        this.C = 201.0f;
        Image image = new Image(q7.d.i().p("games/morris/atlas0/" + i10 + "mens.png"));
        image.setPosition(551.0f, 598.0f, 1);
        image.setTouchable(Touchable.disabled);
        this.f61644y.addActor(image);
        this.f61645z = new com.mygdx.screen.morris.a(this.A.length, i10, iArr2, iArr);
        X0();
        W0(i10);
        o1();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void W0(int i10) {
        int i11 = 0;
        while (i11 < 2) {
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < i10; i12++) {
                Group group = new Group();
                q7.d dVarI = q7.d.i();
                StringBuilder sb = new StringBuilder();
                sb.append("menu/atlas0/new0/");
                sb.append(i11 == 0 ? "checker_white.png" : "checker_black.png");
                Image image = new Image(dVarI.p(sb.toString()));
                group.setSize(image.getWidth(), image.getHeight());
                group.setOrigin(1);
                Image image2 = new Image(q7.d.i().p("menu/atlas0/new0/glow1.png"));
                image2.setSize(image2.getWidth() * 0.7f, image2.getHeight() * 0.7f);
                image2.setOrigin(1);
                image2.setPosition(group.getWidth() / 2.0f, group.getHeight() / 2.0f, 1);
                image2.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.4f, 0.6f), Actions.alpha(1.0f, 0.6f))));
                image2.setVisible(false);
                Touchable touchable = Touchable.disabled;
                image2.setTouchable(touchable);
                image.setOrigin(1);
                image.setTouchable(touchable);
                group.addActor(image2);
                group.addActor(image);
                h hVar = new h(i11, i12, group, image, image2);
                group.addListener(new c(hVar));
                group.setTouchable(touchable);
                this.f61644y.addActor(group);
                arrayList.add(hVar);
            }
            this.E.add(arrayList);
            i11++;
        }
    }

    public final void X0() {
        for (int i10 = 0; i10 < this.A.length; i10++) {
            Image image = new Image(q7.d.i().p("menu/atlas0/new0/glowx.png"));
            image.setSize(150.0f, 150.0f);
            image.setOrigin(1);
            image.setPosition(m1(i10), n1(i10), 1);
            image.addAction(Actions.forever(Actions.rotateBy(360.0f, 1.0f)));
            image.setVisible(false);
            image.setTouchable(Touchable.disabled);
            image.addListener(new b(i10));
            this.f61644y.addActor(image);
            this.D.add(image);
        }
    }

    public final void Y0() {
        Z0();
        for (int i10 = 0; i10 < 2; i10++) {
            Iterator<h> it = this.E.get(i10).iterator();
            while (it.hasNext()) {
                it.next().f61662e.setVisible(false);
            }
        }
    }

    public final void Z0() {
        for (Image image : this.D) {
            image.setVisible(false);
            image.setTouchable(Touchable.disabled);
        }
    }

    public final void a1(h hVar) {
        this.H = false;
        this.G = false;
        for (h hVar2 : this.I) {
            hVar2.f61662e.setVisible(false);
            hVar2.f61660c.setTouchable(Touchable.disabled);
        }
        this.I.clear();
        this.f61645z.d(hVar.f61658a, hVar.f61659b);
        Image image = hVar.f61661d;
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image.addAction(Actions.forever(Actions.sequence(Actions.scaleTo(1.0f, 0.0f, 0.2f, dVar), Actions.scaleTo(1.0f, 1.0f, 0.2f, dVar))));
        hVar.f61660c.clearActions();
        Group group = hVar.f61660c;
        group.addAction(Actions.sequence(Actions.moveToAligned(-100.0f, group.getY(1), 1, 1.0f, dVar), Actions.run(new f(hVar))));
        if (this.f61645z.l(hVar.f61658a) <= 2) {
            d1(H0());
        } else {
            K0();
        }
    }

    public final void b1(h hVar, int i10) {
        q7.d.i().s("menu/sound/obj/drop_ball.mp3").play();
        this.f61645z.r(hVar.f61658a, hVar.f61659b, i10);
        hVar.f61662e.setVisible(false);
        hVar.f61660c.toFront();
        hVar.f61660c.clearActions();
        hVar.f61660c.addAction(Actions.sequence(Actions.moveToAligned(m1(i10), n1(i10), 1, 0.4f, com.badlogic.gdx.math.d.f33351e), Actions.run(new e())));
    }

    public final void c1(boolean z10) {
        for (h hVar : this.E.get(this.f60779x)) {
            hVar.f61660c.setTouchable((!z10 || this.f61645z.g(hVar.f61658a, hVar.f61659b)) ? Touchable.disabled : Touchable.enabled);
        }
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final h e1(int i10) {
        for (h hVar : this.E.get(i10)) {
            if (!this.f61645z.g(i10, hVar.f61659b) && this.f61645z.s(i10, hVar.f61659b) < 0) {
                return hVar;
            }
        }
        return null;
    }

    public final void f1() {
        int iH0 = H0();
        int i10 = iH0 == 1 ? 2 : 1;
        if (this.f61645z.f(iH0) != null) {
            q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
            l1(iH0, i10);
        } else if (this.f61645z.h(i10)) {
            d1(0);
        } else {
            K0();
        }
    }

    public final void g1(h hVar) {
        if (this.G) {
            if (this.H) {
                if (this.I.contains(hVar)) {
                    a1(hVar);
                }
            } else {
                int i10 = hVar.f61658a;
                int i11 = this.f60779x;
                if (i10 == i11 && e1(i11) == null) {
                    k1(hVar, true);
                }
            }
        }
    }

    public final void h1(int i10) {
        h hVar;
        if (!this.G || this.H || (hVar = this.F) == null || !this.f61645z.k(hVar.f61658a, hVar.f61659b, i10)) {
            return;
        }
        this.G = false;
        Y0();
        Iterator<h> it = this.E.get(this.f60779x).iterator();
        while (it.hasNext()) {
            it.next().f61660c.setTouchable(Touchable.disabled);
        }
        b1(this.F, i10);
    }

    public final float i1(int i10) {
        return (((i10 % 6) + 0.5f) * 83.333336f) + 50.0f;
    }

    public final float j1(int i10, int i11) {
        return J[i10] + (i11 / 6 == 0 ? 75.0f : 25.0f);
    }

    public final void k1(h hVar, boolean z10) {
        h hVar2 = this.F;
        if (hVar2 != null) {
            hVar2.f61662e.setVisible(false);
        }
        this.F = hVar;
        hVar.f61662e.setVisible(true);
        hVar.f61660c.toFront();
        Z0();
        if (z10) {
            Iterator<Integer> it = this.f61645z.t(hVar.f61658a, hVar.f61659b).iterator();
            while (it.hasNext()) {
                Image image = this.D.get(it.next().intValue());
                image.setVisible(true);
                image.setTouchable(Touchable.enabled);
            }
        }
    }

    public final void l1(int i10, int i11) {
        List<Integer> listN = this.f61645z.n(i11);
        if (listN.isEmpty()) {
            K0();
            return;
        }
        if (J0() && this.f60779x == 1) {
            a1(this.E.get(i11 - 1).get(this.f61645z.a(i10, i11, listN)));
            return;
        }
        this.H = true;
        this.G = true;
        this.I.clear();
        for (int i12 = 0; i12 < listN.size(); i12++) {
            h hVar = this.E.get(i11 - 1).get(listN.get(i12).intValue());
            this.I.add(hVar);
            hVar.f61662e.setVisible(true);
            hVar.f61660c.setTouchable(Touchable.enabled);
        }
    }

    public final float m1(int i10) {
        return this.B + this.A[i10][0];
    }

    public final float n1(int i10) {
        return this.C + this.A[i10][1];
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "morris", 5).show(this.f60784c);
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
        this.f61644y = group;
        group.setSize(1102.0f, 1196.0f);
        this.f61644y.setTransform(false);
        this.f61644y.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f61644y);
        this.f61644y.addActor(new Image(q7.d.i().p("games/morris/atlas0/board.png")));
        o7.d dVar = new o7.d(1, "menu/atlas0/new0/checker_white.png", 0.8f, f9.c.b("player") + " 1");
        this.f60777v = dVar;
        dVar.setPosition(this.f61644y.getX() + 1102.0f, this.f61644y.getY() - 200.0f, 20);
        this.f60784c.addActor(this.f60777v);
        o7.d dVar2 = new o7.d(2, "menu/atlas0/new0/checker_black.png", 0.8f, L0());
        this.f60778w = dVar2;
        dVar2.setPosition(this.f61644y.getX() + 1102.0f, this.f61644y.getY() + 1196.0f, 20);
        this.f60784c.addActor(this.f60778w);
        new com.mygdx.screen.morris.b(fI, fH, new a()).show(this.f60784c);
    }
}
