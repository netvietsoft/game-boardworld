package com.mygdx.screen.hippo;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public class HippoScreen extends BaseGameScreen {
    public static final float[] G = {317.0f, 478.0f, 647.0f, 454.0f, 368.0f, 525.0f, 816.0f, 700.0f, 871.0f, 168.0f, 217.0f, 290.0f};
    public static final float[] H = {60.0f, 54.0f, 65.0f, -155.0f, -56.0f, -57.0f, 27.0f, -65.0f, -99.0f, 51.0f, -50.0f, -159.0f};
    public static final int[] I = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3};
    public static final int[] J = {-1, 2, 3, -2, 0, 1};
    public Image A;
    public o7.a B;
    public final d8.a[] C;
    public int D;
    public int E;
    public boolean F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61206v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61207w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Image f61208x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Image f61209y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Image f61210z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HippoScreen.this.h1("head1");
            HippoScreen.this.Y0();
        }
    }

    public class b implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                HippoScreen.this.q0();
                HippoScreen.this.f61207w.setTouchable(Touchable.childrenOnly);
                HippoScreen.this.i1();
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HippoScreen.this.B0(new a());
        }
    }

    public class c extends ClickListener {
        public c() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            HippoScreen.this.l1();
        }
    }

    public class d extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d8.a f61215a;

        public d(d8.a aVar) {
            this.f61215a = aVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            HippoScreen.this.d1(this.f61215a);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HippoScreen.this.e1();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HippoScreen.this.g1("xdice_ani_" + com.badlogic.gdx.math.f.u(1, 8));
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61219a;

        public g(int i10) {
            this.f61219a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            HippoScreen.this.g1("xdice_" + this.f61219a);
            HippoScreen.this.f1(this.f61219a);
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d8.a f61221a;

        public h(d8.a aVar) {
            this.f61221a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            HippoScreen.this.j1(this.f61221a);
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d8.a f61223a;

        public i(d8.a aVar) {
            this.f61223a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            HippoScreen.this.E = this.f61223a.K();
            HippoScreen.this.h1("head2");
            HippoScreen.this.f61209y.setTouchable(Touchable.enabled);
            HippoScreen.this.f61210z.setVisible(true);
            q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HippoScreen.this.k1();
        }
    }

    public class k extends TemporalAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f61226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f61227b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(float f10, float f11, float f12) {
            super(f10);
            this.f61226a = f11;
            this.f61227b = f12;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
        public void end() {
            HippoScreen.this.f61209y.setPosition(this.f61226a, this.f61227b);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
        public void update(float f10) {
            HippoScreen.this.f61209y.setPosition(this.f61226a + com.badlogic.gdx.math.f.s(-3.0f, 3.0f), this.f61227b + com.badlogic.gdx.math.f.s(-3.0f, 3.0f));
        }
    }

    public HippoScreen(com.mygdx.b bVar) {
        super(bVar);
        this.C = new d8.a[12];
    }

    private void V0() {
        Image image = new Image(q7.d.i().p("games/hippo/atlas0/dice/xdice_1.png"));
        this.A = image;
        image.setSize(150.0f, 150.0f);
        this.A.setOrigin(1);
        this.A.setScale(1.3f);
        this.A.setTouchable(Touchable.disabled);
        this.A.setPosition(574.5f, -300.0f, 4);
        this.f61206v.addActor(this.A);
    }

    private void X0() {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png");
        this.B = new o7.a(nVarP, nVarP.c(), nVarP.b(), new e());
        Label label = new Label(f9.c.b("roll"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        this.B.addActor(label);
        this.B.K(0.8f);
        this.B.setPosition(574.5f, -100.0f, 4);
        this.B.setVisible(false);
        this.f61206v.addActor(this.B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y0() {
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.2f), Actions.run(new b())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() {
        this.B.setVisible(false);
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        float x10 = this.A.getX();
        float y10 = this.A.getY();
        SequenceAction sequenceActionSequence = Actions.sequence();
        int iU2 = com.badlogic.gdx.math.f.u(10, 12);
        for (int i10 = 0; i10 < iU2; i10++) {
            sequenceActionSequence.addAction(Actions.run(new f()));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new g(iU)));
        this.A.clearActions();
        this.A.setPosition(x10, y10);
        this.A.addAction(Actions.parallel(sequenceActionSequence, Actions.sequence(Actions.moveTo(x10, 200.0f + y10), Actions.moveTo(x10, y10, 1.0f, com.badlogic.gdx.math.d.R))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1(int i10) {
        int i11 = J[i10 - 1];
        if (i11 == -2) {
            b1();
        } else {
            a1(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1(String str) {
        this.A.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/hippo/atlas0/dice/" + str + ".png")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1() {
        this.F = false;
        this.E = 0;
        this.f61209y.clearActions();
        this.f61209y.setScale(1.0f);
        this.f61209y.setTouchable(Touchable.disabled);
        h1("head2");
        this.f61210z.setVisible(false);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 12; i10++) {
            arrayList.add(Integer.valueOf(I[i10]));
        }
        Collections.shuffle(arrayList);
        this.D = 0;
        for (int i11 = 0; i11 < 12; i11++) {
            this.C[i11].M(((Integer) arrayList.get(i11)).intValue());
            this.D += this.C[i11].K();
        }
        this.D -= com.badlogic.gdx.math.f.u(5, 10);
        b1();
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U0() {
        Group group = new Group();
        this.f61207w = group;
        group.setSize(1149.0f, 829.0f);
        this.f61207w.setTransform(false);
        this.f61207w.setTouchable(Touchable.childrenOnly);
        this.f61206v.addActor(this.f61207w);
        for (int i10 = 0; i10 < 12; i10++) {
            d8.a aVar = new d8.a("games/hippo/atlas0/", G[i10], H[i10]);
            aVar.addListener(new d(aVar));
            this.f61207w.addActor(aVar);
            this.C[i10] = aVar;
        }
    }

    public final void W0() {
        Image image = new Image(q7.d.i().p("games/hippo/atlas0/head2.png"));
        this.f61209y = image;
        image.setSize(678.0f, 635.0f);
        this.f61209y.setOrigin(4);
        this.f61209y.setPosition(574.5f, 829.0f, 1);
        this.f61209y.setTouchable(Touchable.disabled);
        this.f61209y.addListener(new c());
        this.f61206v.addActor(this.f61209y);
    }

    public final void Z0() {
        if (this.F) {
            return;
        }
        this.F = true;
        Group group = this.f61207w;
        Touchable touchable = Touchable.disabled;
        group.setTouchable(touchable);
        this.f61209y.setTouchable(touchable);
        this.f61210z.setVisible(false);
        float x10 = this.f61209y.getX();
        float y10 = this.f61209y.getY();
        this.f61209y.clearActions();
        this.f61209y.addAction(Actions.sequence(Actions.parallel(new k(1.0f, x10, y10), Actions.scaleTo(1.3f, 1.3f, 1.0f, com.badlogic.gdx.math.d.f33347a)), Actions.run(new a())));
    }

    public final void a1(int i10) {
        boolean z10 = false;
        for (d8.a aVar : this.C) {
            if (!aVar.L() && (i10 == -1 || aVar.J() == i10)) {
                z10 = true;
                aVar.O(true);
            }
        }
        if (z10) {
            return;
        }
        b1();
    }

    public final void b1() {
        this.B.setVisible(true);
    }

    public final void c1() {
        for (d8.a aVar : this.C) {
            aVar.O(false);
        }
    }

    public final void d1(d8.a aVar) {
        c1();
        aVar.toFront();
        aVar.H(new h(aVar));
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        i1();
    }

    public final void h1(String str) {
        this.f61209y.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/hippo/atlas0/" + str + ".png")));
        this.f61209y.setSize(678.0f, 635.0f);
    }

    public final void j1(d8.a aVar) {
        h1("head1");
        aVar.I(575.0f, 767.0f, new i(aVar));
    }

    public final void k1() {
        if (this.D <= 0) {
            Z0();
        } else if (this.E <= 0) {
            this.f61209y.setTouchable(Touchable.disabled);
            this.f61210z.setVisible(false);
            b1();
        }
    }

    public final void l1() {
        this.D--;
        int i10 = this.E - 1;
        this.E = i10;
        this.f61209y.setTouchable(i10 > 0 ? Touchable.enabled : Touchable.disabled);
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        this.f61209y.clearActions();
        this.f61209y.addAction(Actions.sequence(Actions.scaleTo(1.0f, 0.5f, 0.1f), Actions.scaleTo(1.0f, 1.0f, 0.1f), Actions.run(new j())));
        this.f61208x.clearActions();
        this.f61208x.addAction(Actions.sequence(Actions.scaleTo(1.3f, 1.0f, 0.1f), Actions.scaleTo(1.0f, 1.0f, 0.1f)));
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "hippo", 3).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/hippo/texture/bg.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61206v = group;
        group.setSize(1149.0f, 829.0f);
        this.f61206v.setTransform(false);
        this.f61206v.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.f60784c.addActor(this.f61206v);
        Image image = new Image(q7.d.i().p("games/hippo/atlas0/than.png"));
        this.f61208x = image;
        image.setOrigin(4);
        Image image2 = this.f61208x;
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        this.f61206v.addActor(this.f61208x);
        W0();
        U0();
        V0();
        X0();
        Image image3 = new Image(q7.d.i().p("menu/atlas0/hand.png"));
        this.f61210z = image3;
        image3.setTouchable(touchable);
        this.f61210z.setPosition(605.0f, 763.0f);
        this.f61210z.setVisible(false);
        Image image4 = this.f61210z;
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image4.addAction(Actions.forever(Actions.sequence(Actions.moveTo(705.0f, 763.0f, 0.4f, dVar), Actions.moveTo(605.0f, 763.0f, 0.4f, dVar))));
        this.f61206v.addActor(this.f61210z);
    }
}
