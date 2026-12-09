package com.mygdx.screen.liardice;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class LiarDiceScreen extends BaseGameScreen {
    public boolean A;
    public boolean B;
    public g8.a C;
    public g8.a D;
    public g8.a E;
    public Group F;
    public Group G;
    public Group H;
    public Label I;
    public Label J;
    public Image K;
    public s L;
    public s M;
    public Label N;
    public Image O;
    public o7.a P;
    public String[] Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61274v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public o7.g f61275w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public o7.a f61276x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public g8.a f61277y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public o7.a f61278z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen.this.O.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/liardice/atlas0/dice/xdice_" + LiarDiceScreen.this.M.f61303a + ".png")));
            LiarDiceScreen.this.O.setSize(175.0f, 175.0f);
            LiarDiceScreen.this.O.setPosition(98.5f, 95.0f, 1);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LiarDiceScreen.this.S > 0 && LiarDiceScreen.this.L.f61303a == LiarDiceScreen.this.T && LiarDiceScreen.this.M.f61303a == LiarDiceScreen.this.U) {
                LiarDiceScreen.this.U1(f9.c.b("the_same_bit"), null);
                return;
            }
            LiarDiceScreen liarDiceScreen = LiarDiceScreen.this;
            liarDiceScreen.T = liarDiceScreen.L.f61303a;
            LiarDiceScreen liarDiceScreen2 = LiarDiceScreen.this;
            liarDiceScreen2.U = liarDiceScreen2.M.f61303a;
            LiarDiceScreen.this.L1();
            LiarDiceScreen liarDiceScreen3 = LiarDiceScreen.this;
            liarDiceScreen3.v1(liarDiceScreen3.R);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f61281a;

        public c(s sVar) {
            this.f61281a = sVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61281a.b();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f61283a;

        public d(s sVar) {
            this.f61283a = sVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61283a.a();
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Group f61285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f61286b;

        public e(Group group, Runnable runnable) {
            this.f61285a = group;
            this.f61286b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61285a.addAction(Actions.sequence(Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
            Runnable runnable = this.f61286b;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen.this.P1();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen.this.C.H();
            LiarDiceScreen.this.D.H();
            LiarDiceScreen.this.E.H();
            LiarDiceScreen.this.W1();
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iR1;
            LiarDiceScreen liarDiceScreen = LiarDiceScreen.this;
            if (liarDiceScreen.V < LiarDiceScreen.this.T) {
                iR1 = LiarDiceScreen.this.R;
            } else {
                LiarDiceScreen liarDiceScreen2 = LiarDiceScreen.this;
                iR1 = liarDiceScreen2.R1(liarDiceScreen2.R);
            }
            liarDiceScreen.J1(iR1);
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f61291a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LiarDiceScreen.this.q0();
                LiarDiceScreen.this.M1();
            }
        }

        public i(String str) {
            this.f61291a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen.this.z0();
            new g8.b(LiarDiceScreen.this.f60783b.i(), LiarDiceScreen.this.f60783b.h(), LiarDiceScreen.this.f60782a, this.f61291a, LiarDiceScreen.this.T, LiarDiceScreen.this.V, LiarDiceScreen.this.U, new a()).show(LiarDiceScreen.this.f60784c);
        }
    }

    public class j extends ClickListener {
        public j() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            LiarDiceScreen.this.f61277y.toggle();
            if (!LiarDiceScreen.this.f61277y.f65553h || LiarDiceScreen.this.B) {
                return;
            }
            LiarDiceScreen.this.B = true;
            LiarDiceScreen liarDiceScreen = LiarDiceScreen.this;
            liarDiceScreen.T1(liarDiceScreen.f61278z);
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen liarDiceScreen = LiarDiceScreen.this;
            liarDiceScreen.K1(liarDiceScreen.f61276x);
            LiarDiceScreen.this.f61275w.K();
            LiarDiceScreen.this.Y1();
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen liarDiceScreen = LiarDiceScreen.this;
            liarDiceScreen.K1(liarDiceScreen.f61278z);
            LiarDiceScreen.this.X1();
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen.this.f61277y.L();
            LiarDiceScreen.this.f61277y.setTouchable(Touchable.enabled);
            LiarDiceScreen.this.f61277y.M();
        }
    }

    public class n extends ClickListener {
        public n() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            LiarDiceScreen.this.C.toggle();
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen.this.N1();
            LiarDiceScreen liarDiceScreen = LiarDiceScreen.this;
            liarDiceScreen.K1(liarDiceScreen.f61276x);
            LiarDiceScreen.this.f61275w.K();
            LiarDiceScreen.this.O1();
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen.this.V1();
        }
    }

    public class q implements Runnable {
        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen.this.N.setText(String.valueOf(LiarDiceScreen.this.L.f61303a));
            LiarDiceScreen.this.N.pack();
            LiarDiceScreen.this.N.setPosition(98.5f, 95.0f, 1);
        }
    }

    public class r implements Runnable {
        public r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LiarDiceScreen.this.L1();
            LiarDiceScreen liarDiceScreen = LiarDiceScreen.this;
            liarDiceScreen.H1(liarDiceScreen.R);
        }
    }

    public class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f61304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Runnable f61306d;

        public s() {
        }

        public void a() {
            int i10 = this.f61303a - 1;
            this.f61303a = i10;
            if (i10 < this.f61304b) {
                this.f61303a = this.f61305c;
            }
            this.f61306d.run();
        }

        public void b() {
            int i10 = this.f61303a + 1;
            this.f61303a = i10;
            if (i10 > this.f61305c) {
                this.f61303a = this.f61304b;
            }
            this.f61306d.run();
        }

        public void c(int i10, int i11, int i12) {
            this.f61304b = i11;
            this.f61305c = i12;
            this.f61303a = i10;
            this.f61306d.run();
        }

        public /* synthetic */ s(LiarDiceScreen liarDiceScreen, j jVar) {
            this();
        }
    }

    public LiarDiceScreen(com.mygdx.b bVar) {
        super(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P1() {
        this.S++;
        int i10 = this.R + 1;
        this.R = i10;
        if (i10 > 3) {
            this.R = 1;
        }
        if (this.R == 1) {
            V1();
        } else {
            w1();
        }
    }

    public final g8.a A1(String str, float f10, float f11) {
        g8.a aVar = new g8.a(str);
        aVar.setOrigin(325.5f, 0.0f);
        aVar.setScale(0.6f);
        aVar.setPosition(f10, f11, 1);
        aVar.G();
        aVar.K(5);
        this.f61274v.addActor(aVar);
        return aVar;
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
    public final Group B1(boolean z10) {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        group.setSize(fI, 200.0f);
        group.setTransform(true);
        group.setPosition(fI / 2.0f, (fH / 2.0f) + 300.0f, 4);
        group.setTouchable(Touchable.disabled);
        group.setVisible(false);
        u1(group, 20.0f, 0.0f);
        u1(group, 150.0f, 25.0f);
        u1(group, 20.0f, 180.0f);
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(1.6f);
        group.addActor(label);
        if (z10) {
            this.I = label;
            Image image = new Image();
            this.K = image;
            group.addActor(image);
        } else {
            this.J = label;
        }
        this.f60784c.addActor(group);
        return group;
    }

    public final void C1() {
        float fI = this.f60783b.i();
        Group group = new Group();
        this.F = group;
        group.setSize(1080.0f, 631.0f);
        this.F.setTransform(false);
        this.F.setPosition((fI - 1080.0f) / 2.0f, -631.0f);
        Group group2 = this.F;
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        this.f61274v.addActor(this.F);
        this.F.addActor(new Image(q7.d.i().p("games/liardice/atlas0/panel_roc.png")));
        Label label = new Label(f9.c.b("your_turn"), new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("ffffccff")));
        label.setFontScale(1.4f);
        label.pack();
        if (label.getPrefWidth() > 400.0f) {
            label.setFontScale(560.0f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(16.0f, 508.0f);
        this.F.addActor(label);
        j jVar = null;
        s sVar = new s(this, jVar);
        this.L = sVar;
        Group groupD1 = D1(sVar);
        groupD1.setPosition(136.0f, 257.0f);
        Label label2 = new Label("3", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.N = label2;
        label2.setFontScale(2.5f);
        this.N.setTouchable(touchable);
        groupD1.addActor(this.N);
        this.L.f61306d = new q();
        o7.a aVarG1 = G1("challenge", new r());
        this.P = aVarG1;
        aVarG1.setPosition(98.5f, -20.0f, 2);
        groupD1.addActor(this.P);
        this.F.addActor(groupD1);
        s sVar2 = new s(this, jVar);
        this.M = sVar2;
        Group groupD2 = D1(sVar2);
        groupD2.setPosition(716.0f, 258.0f);
        Image image = new Image();
        this.O = image;
        image.setTouchable(touchable);
        groupD2.addActor(this.O);
        this.M.f61306d = new a();
        o7.a aVarG2 = G1("bid", new b());
        aVarG2.setPosition(98.5f, -20.0f, 2);
        groupD2.addActor(aVarG2);
        this.F.addActor(groupD2);
    }

    public final Group D1(s sVar) {
        Group group = new Group();
        group.setSize(197.0f, 190.0f);
        group.addActor(new Image(q7.d.i().p("games/liardice/atlas0/slot_dice.png")));
        com.badlogic.gdx.graphics.g2d.n nVarP = q7.d.i().p("menu/atlas0/ui/ui_sidescroll.png");
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), new c(sVar));
        aVar.setPosition(217.0f, 95.0f, 8);
        group.addActor(aVar);
        com.badlogic.gdx.graphics.g2d.n nVar = new com.badlogic.gdx.graphics.g2d.n(nVarP);
        nVar.a(true, false);
        o7.a aVar2 = new o7.a(nVar, nVarP.c(), nVarP.b(), new d(sVar));
        aVar2.setPosition(-20.0f, 95.0f, 16);
        group.addActor(aVar2);
        return group;
    }

    public final void E1() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        g8.a aVar = new g8.a("red");
        this.f61277y = aVar;
        float f10 = fI / 2.0f;
        float f11 = fH / 2.0f;
        aVar.setPosition(f10, f11, 1);
        this.f61277y.G();
        this.f61277y.K(5);
        this.f61277y.setTouchable(Touchable.disabled);
        this.f61277y.addListener(new j());
        this.f61274v.addActor(this.f61277y);
        o7.g gVar = new o7.g("amount", 1, 5, 5, 0.2f);
        this.f61275w = gVar;
        gVar.H(f10, f11);
        this.f61274v.addActor(this.f61275w);
        o7.a aVarF1 = F1(new k());
        this.f61276x = aVarF1;
        Q1(aVarF1, f10 - (aVarF1.getWidth() / 2.0f), 500.0f - (this.f61276x.getHeight() / 2.0f));
        this.f61274v.addActor(this.f61276x);
        o7.a aVarG1 = G1("new_game", new l());
        this.f61278z = aVarG1;
        Q1(aVarG1, f10 - (aVarG1.getWidth() / 2.0f), 300.0f);
        this.f61274v.addActor(this.f61278z);
        X1();
    }

    public final o7.a F1(Runnable runnable) {
        com.badlogic.gdx.graphics.g2d.n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green3.png");
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), runnable);
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_start.png"));
        image.setPosition((nVarP.c() / 2.0f) + 10.0f, nVarP.b() / 2.0f, 1);
        image.setTouchable(Touchable.disabled);
        aVar.addActor(image);
        return aVar;
    }

    public final o7.a G1(String str, Runnable runnable) {
        com.badlogic.gdx.graphics.g2d.n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_oran1.png");
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), runnable);
        Label label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.pack();
        if (label.getPrefWidth() > nVarP.c() - 40.0f) {
            label.setFontScale((nVarP.c() - 40.0f) / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        return aVar;
    }

    public final void H1(int i10) {
        U1(this.Q[i10 - 1] + " " + f9.c.b("challenge") + " " + this.Q[R1(i10) - 1], new g());
    }

    public final void I1(Group group, Runnable runnable) {
        group.clearActions();
        group.getColor().f32883a = 0.0f;
        group.setVisible(true);
        group.addAction(Actions.alpha(1.0f, 0.8f));
        this.f60784c.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new e(group, runnable))));
    }

    public final void J1(int i10) {
        String str = this.Q[i10 - 1];
        this.f61274v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new i(str))));
    }

    public final void K1(o7.a aVar) {
        float[] fArr = (float[]) aVar.getUserObject();
        aVar.setTouchable(Touchable.disabled);
        aVar.clearActions();
        aVar.addAction(Actions.sequence(Actions.delay(0.1f), Actions.moveTo(fArr[0], -aVar.getHeight(), 0.2f)));
    }

    public final void L1() {
        this.F.setTouchable(Touchable.disabled);
        this.F.clearActions();
        this.F.addAction(Actions.sequence(Actions.delay(0.1f), Actions.moveTo(this.F.getX(), -631.0f, 0.2f)));
    }

    public final void M1() {
        this.f61274v.setTouchable(Touchable.enabled);
        N1();
        T1(this.f61276x);
        this.f61275w.J();
    }

    public final void N1() {
        this.R = 1;
        this.U = 2;
        this.T = 1;
        this.S = 0;
        this.C.o();
        this.D.o();
        this.E.o();
    }

    public final void O1() {
        int i10 = this.f61275w.f68800k;
        this.W = i10;
        this.X = i10 * 3;
        g8.a[] aVarArr = {this.C, this.D, this.E};
        q7.d.i().s("games/liardice/sound/diceshake.mp3").play();
        for (int i11 = 0; i11 < 3; i11++) {
            g8.a aVar = aVarArr[i11];
            aVar.K(this.W);
            aVar.L();
            aVar.J();
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new p())));
    }

    public final void Q1(o7.a aVar, float f10, float f11) {
        aVar.setUserObject(new float[]{f10, f11});
        aVar.setPosition(f10, -aVar.getHeight());
        aVar.setTouchable(Touchable.disabled);
    }

    public final int R1(int i10) {
        int i11 = i10 - 1;
        if (i11 < 1) {
            return 3;
        }
        return i11;
    }

    public final void S1(String str, int i10, Runnable runnable) {
        this.I.setText(str);
        this.I.pack();
        this.K.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/liardice/atlas0/dice/xdice_" + i10 + ".png")));
        this.K.setSize(120.0f, 120.0f);
        float width = (this.G.getWidth() - ((this.I.getWidth() + 50.0f) + 120.0f)) / 2.0f;
        this.I.setPosition(width, 100.0f, 8);
        this.K.setPosition(width + this.I.getWidth() + 50.0f, 100.0f, 8);
        I1(this.G, runnable);
    }

    public final void T1(o7.a aVar) {
        float[] fArr = (float[]) aVar.getUserObject();
        aVar.clearActions();
        aVar.addAction(Actions.sequence(Actions.delay(0.1f), Actions.moveTo(fArr[0], fArr[1], 0.2f), Actions.touchable(Touchable.enabled)));
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U1(String str, Runnable runnable) {
        this.J.setText(str);
        this.J.pack();
        this.J.setPosition(this.H.getWidth() / 2.0f, 100.0f, 1);
        I1(this.H, runnable);
    }

    public final void V1() {
        this.F.clearActions();
        this.F.addAction(Actions.sequence(Actions.delay(0.1f), Actions.moveTo(this.F.getX(), 0.0f, 0.2f), Actions.touchable(Touchable.enabled)));
        s sVar = this.L;
        int i10 = this.T;
        sVar.c(i10, i10, this.X);
        s sVar2 = this.M;
        int i11 = this.U;
        sVar2.c(i11, i11, 6);
        this.P.setVisible(this.S > 0);
        g8.a aVar = this.C;
        if (aVar.f65553h) {
            return;
        }
        aVar.M();
    }

    public final void W1() {
        this.V = this.C.F(this.U) + this.D.F(this.U) + this.E.F(this.U);
        S1(f9.c.b("there_are").replace("%", String.valueOf(this.V)), this.U, new h());
    }

    public final void X1() {
        T1(this.f61276x);
        this.f61275w.J();
        this.f61277y.setTouchable(Touchable.disabled);
        this.f61277y.I();
    }

    public final void Y1() {
        this.B = false;
        this.f61277y.K(this.f61275w.f68800k);
        if (this.A) {
            this.f61277y.o();
        }
        this.A = true;
        q7.d.i().s("games/liardice/sound/diceshake.mp3").play();
        this.f61277y.J();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new m())));
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return !"bot".equals(Y());
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "liardice", 7).show(this.f60784c);
    }

    public final void u1(Group group, float f10, float f11) {
        Image image = new Image(q7.d.i().u());
        image.setSize(group.getWidth(), f10);
        image.setPosition(0.0f, f11);
        image.setColor(Color.valueOf("000000b2"));
        group.addActor(image);
    }

    public final void v1(int i10) {
        S1(this.Q[i10 - 1] + " " + f9.c.b("bid") + " " + this.T, this.U, new f());
    }

    public final void w1() {
        if (x1()) {
            H1(this.R);
            return;
        }
        int iU = this.U;
        if (com.badlogic.gdx.math.f.u(1, 3) == 1) {
            iU = com.badlogic.gdx.math.f.u(this.U, 6);
        }
        int iY1 = y1();
        if (iY1 == this.T && this.U == iU) {
            iY1++;
        }
        this.U = iU;
        this.T = iY1;
        v1(this.R);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/liardice/texture/bg_liardice.jpg";
    }

    public final boolean x1() {
        float f10 = (this.T * 1.0f) / this.X;
        if (f10 <= 0.2f) {
            return com.badlogic.gdx.math.f.u(1, 10) == 1;
        }
        if (f10 <= 0.4f) {
            return com.badlogic.gdx.math.f.u(1, 8) == 1;
        }
        if (f10 <= 0.5f) {
            return com.badlogic.gdx.math.f.u(1, 4) == 1;
        }
        if (f10 <= 0.7f) {
            return com.badlogic.gdx.math.f.u(1, 3) == 1;
        }
        return f10 > 0.85f || com.badlogic.gdx.math.f.u(1, 2) == 1;
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61274v = group;
        group.setSize(this.f60783b.i(), this.f60783b.h());
        this.f61274v.setTransform(false);
        this.f60784c.addActor(this.f61274v);
        if ("bot".equals(Y())) {
            z1();
        } else {
            E1();
        }
    }

    public final int y1() {
        for (int i10 = this.X - this.T; i10 > 0; i10--) {
            if (com.badlogic.gdx.math.f.u(1, (i10 * 5) + 1) == 1) {
                return this.T + i10;
            }
        }
        return this.T;
    }

    public final void z1() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        this.Q = new String[]{f9.c.b("you"), "GREEN", "BLUE"};
        float f10 = fI / 2.0f;
        float f11 = fH / 2.0f;
        float f12 = f11 + 350.0f;
        this.D = A1("blue", f10 - 350.0f, f12);
        this.E = A1("green", 350.0f + f10, f12);
        g8.a aVarA1 = A1("red", f10, 100.0f + f11);
        this.C = aVarA1;
        aVarA1.addListener(new n());
        o7.a aVarF1 = F1(new o());
        this.f61276x = aVarF1;
        Q1(aVarF1, f10 - (aVarF1.getWidth() / 2.0f), 500.0f - (this.f61276x.getHeight() / 2.0f));
        this.f61274v.addActor(this.f61276x);
        o7.g gVar = new o7.g("amount", 1, 5, 5, 0.2f);
        this.f61275w = gVar;
        gVar.H(f10, f11);
        this.f61274v.addActor(this.f61275w);
        C1();
        this.G = B1(true);
        this.H = B1(false);
        M1();
    }
}
