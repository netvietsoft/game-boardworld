package com.mygdx.screen.woodenmemory;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.TurnGameScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class WoodenMemoryScreen extends TurnGameScreen {
    public static final float[] I = {190.0f, 461.0f, 737.0f, 337.0f, 596.0f, 838.0f, 86.0f, 336.0f, 593.0f, 193.0f, 735.0f, 464.0f};
    public static final float[] J = {311.0f, 191.0f, 313.0f, 434.0f, 439.0f, 568.0f, 568.0f, 669.0f, 668.0f, 831.0f, 834.0f, 944.0f};
    public Image A;
    public o7.a B;
    public final e9.a[] C;
    public final List<e9.a> D;
    public final int[] E;
    public int F;
    public int G;
    public boolean H;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f62336y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Group f62337z;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e9.a f62338a;

        public a(e9.a aVar) {
            this.f62338a = aVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            WoodenMemoryScreen.this.e1(this.f62338a);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WoodenMemoryScreen.this.i1();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WoodenMemoryScreen.this.k1();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WoodenMemoryScreen.this.l1("xdice_ani_" + com.badlogic.gdx.math.f.u(1, 8));
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62343a;

        public e(int i10) {
            this.f62343a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            WoodenMemoryScreen.this.l1("xdice_" + this.f62343a);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e9.a f62345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f62346b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                WoodenMemoryScreen.this.h1();
            }
        }

        public f(e9.a aVar, boolean z10) {
            this.f62345a = aVar;
            this.f62346b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f62345a.o();
            if (this.f62346b) {
                WoodenMemoryScreen.this.f1(this.f62345a);
            }
            WoodenMemoryScreen.this.f62336y.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new a())));
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62349a;

        public g(int i10) {
            this.f62349a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            WoodenMemoryScreen.this.Z0(this.f62349a);
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62351a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                WoodenMemoryScreen.this.q0();
                WoodenMemoryScreen.this.n1();
            }
        }

        public h(int i10) {
            this.f62351a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            WoodenMemoryScreen.this.D0(this.f62351a, null, 0.0f, new a());
        }
    }

    public WoodenMemoryScreen(com.mygdx.b bVar) {
        super(bVar);
        this.C = new e9.a[12];
        this.D = new ArrayList();
        this.E = new int[2];
    }

    private void a1() {
        Image image = new Image(q7.d.i().p("games/woodenmemory/atlas0/ani/xdice_1.png"));
        this.A = image;
        image.setSize(150.0f, 150.0f);
        this.A.setOrigin(1);
        this.A.setScale(1.6f);
        this.A.setTouchable(Touchable.disabled);
        this.A.setPosition(500.0f, 1200.0f, 4);
        this.f62336y.addActor(this.A);
    }

    private void b1() {
        Group group = new Group();
        this.f62337z = group;
        group.setSize(1000.0f, 1100.0f);
        this.f62337z.setTransform(false);
        this.f62337z.setTouchable(Touchable.disabled);
        this.f62336y.addActor(this.f62337z);
        n nVarP = q7.d.i().p("games/woodenmemory/atlas0/hole.png");
        for (int i10 = 0; i10 < 12; i10++) {
            Image image = new Image(nVarP);
            image.setTouchable(Touchable.disabled);
            image.setPosition(I[i10], J[i10]);
            this.f62337z.addActor(image);
        }
        for (int i11 = 0; i11 < 12; i11++) {
            e9.a aVar = new e9.a("games/woodenmemory/atlas0/", I[i11], J[i11]);
            aVar.addListener(new a(aVar));
            this.f62337z.addActor(aVar);
            this.C[i11] = aVar;
        }
    }

    private void c1() {
        o7.d dVar = new o7.d(1, "games/woodenmemory/atlas0/piece.png", 0.4f, f9.c.b("player") + " 1");
        this.f60777v = dVar;
        dVar.setOrigin(218.5f, 0.0f);
        this.f60777v.setScale(0.8f);
        this.f60777v.setPosition(420.0f, -50.0f, 16);
        this.f62336y.addActor(this.f60777v);
        o7.d dVar2 = new o7.d(2, "games/woodenmemory/atlas0/piece.png", 0.4f, L0());
        this.f60778w = dVar2;
        dVar2.setOrigin(218.5f, 0.0f);
        this.f60778w.setScale(0.8f);
        this.f60778w.setPosition(580.0f, -50.0f, 8);
        this.f62336y.addActor(this.f60778w);
    }

    private void d1() {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png");
        this.B = new o7.a(nVarP, nVarP.c(), nVarP.b(), new b());
        Label label = new Label(f9.c.b("roll"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        this.B.addActor(label);
        this.B.K(0.8f);
        this.B.setPosition(500.0f, 0.0f, 4);
        this.B.setVisible(false);
        this.f62336y.addActor(this.B);
    }

    private void g1() {
        if (this.H) {
            return;
        }
        int i10 = 1;
        this.H = true;
        G0().G(false);
        M0(false);
        int[] iArr = this.E;
        int i11 = iArr[0];
        int i12 = iArr[1];
        if (i11 == i12) {
            i10 = 0;
        } else if (i11 <= i12) {
            i10 = 2;
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new h(i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1() {
        if (this.D.isEmpty()) {
            g1();
        } else {
            K0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1() {
        this.B.setVisible(false);
        this.F = com.badlogic.gdx.math.f.u(1, 6);
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        j1(this.F);
        this.f62336y.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new c())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n1() {
        this.H = false;
        this.B.setVisible(false);
        this.f60777v.G(false);
        this.f60778w.G(false);
        for (int i10 = 0; i10 < 2; i10++) {
            this.E[i10] = 0;
        }
        this.f60777v.F(0);
        this.f60778w.F(0);
        m1();
        int i11 = this.G;
        this.f60779x = i11 % 2;
        this.G = i11 + 1;
        N0();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
        i1();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        this.f62337z.setTouchable(z10 ? Touchable.childrenOnly : Touchable.disabled);
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void N0() {
        M0(false);
        G0().G(true);
        if (J0() && this.f60779x == 1) {
            F0();
        } else {
            this.B.setVisible(true);
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void Z0(int i10) {
        q7.d.i().s("menu/sound/obj/drop_ball.mp3").play();
        int[] iArr = this.E;
        int i11 = iArr[i10] + 1;
        iArr[i10] = i11;
        (i10 == 0 ? this.f60777v : this.f60778w).F(i11);
    }

    public final void e1(e9.a aVar) {
        M0(false);
        aVar.toFront();
        aVar.I();
        boolean z10 = aVar.F() == this.F;
        q7.d.i().s(z10 ? "menu/sound/obj/sgoal.mp3" : "menu/sound/obj/wrong.mp3").play();
        this.f62336y.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f(aVar, z10))));
    }

    public final void f1(e9.a aVar) {
        this.D.remove(aVar);
        int i10 = this.f60779x;
        o7.d dVar = i10 == 0 ? this.f60777v : this.f60778w;
        aVar.addAction(Actions.parallel(Actions.moveToAligned(dVar.getX() + 218.5f, dVar.getY() + 132.8f, 4, 0.6f), Actions.scaleTo(0.6f, 0.6f, 0.6f), Actions.sequence(Actions.delay(0.6f), Actions.run(new g(i10)))));
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        n1();
    }

    public final void j1(int i10) {
        float x10 = this.A.getX();
        float y10 = this.A.getY();
        SequenceAction sequenceActionSequence = Actions.sequence();
        int iU = com.badlogic.gdx.math.f.u(10, 12);
        for (int i11 = 0; i11 < iU; i11++) {
            sequenceActionSequence.addAction(Actions.run(new d()));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new e(i10)));
        this.A.clearActions();
        this.A.setPosition(x10, y10);
        this.A.addAction(Actions.parallel(sequenceActionSequence, Actions.sequence(Actions.moveTo(x10, 200.0f + y10), Actions.moveTo(x10, y10, 1.0f, com.badlogic.gdx.math.d.R))));
    }

    public final void k1() {
        if (!J0() || this.f60779x != 1) {
            M0(true);
        } else {
            List<e9.a> list = this.D;
            e1(list.get(com.badlogic.gdx.math.f.t(list.size() - 1)));
        }
    }

    public final void l1(String str) {
        this.A.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/woodenmemory/atlas0/ani/" + str + ".png")));
    }

    public final void m1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 <= 6; i10++) {
            arrayList.add(Integer.valueOf(i10));
            arrayList.add(Integer.valueOf(i10));
        }
        Collections.shuffle(arrayList);
        this.D.clear();
        for (int i11 = 0; i11 < 12; i11++) {
            this.C[i11].G(((Integer) arrayList.get(i11)).intValue());
            this.D.add(this.C[i11]);
        }
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "woodenmemory", 3).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f62336y = group;
        group.setSize(1000.0f, 1100.0f);
        this.f62336y.setTransform(false);
        this.f62336y.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.f60784c.addActor(this.f62336y);
        Image image = new Image(q7.d.i().p("games/woodenmemory/atlas0/desk.png"));
        image.setTouchable(Touchable.disabled);
        image.setPosition(500.0f, 550.0f, 1);
        this.f62336y.addActor(image);
        b1();
        a1();
        d1();
        c1();
    }
}
