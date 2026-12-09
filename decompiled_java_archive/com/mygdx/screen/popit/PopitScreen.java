package com.mygdx.screen.popit;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mygdx.screen.BaseGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class PopitScreen extends BaseGameScreen {
    public static final String[] F = {"1", "4", "2", "3", CampaignEx.CLICKMODE_ON};
    public static final String[] G = {CampaignEx.CLICKMODE_ON, "3", "2", "4", "1"};
    public static final float[] H = {55.0f, 170.0f, 285.0f, 400.0f, 515.0f};
    public static final float[] I = {20.0f, 135.0f, 250.0f, 370.0f, 485.0f};
    public Image A;
    public Image B;
    public o7.a C;
    public Group D;
    public Label E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61819v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public g f61820w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public g f61821x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f61822y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Image f61823z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61825b;

        public a(Image image, int i10) {
            this.f61824a = image;
            this.f61825b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            PopitScreen.this.g1(this.f61824a, "dice_ani_" + this.f61825b);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61828b;

        public b(Image image, int i10) {
            this.f61827a = image;
            this.f61828b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            PopitScreen.this.g1(this.f61827a, "dice_" + this.f61828b);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopitScreen.this.e1();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopitScreen.this.C.setVisible(true);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61833b;

        public e(int i10, int i11) {
            this.f61832a = i10;
            this.f61833b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVarY0 = PopitScreen.this.Y0();
            int i10 = this.f61832a;
            int i11 = this.f61833b;
            gVarY0.c(i10 + i11, i10, i11);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61835a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PopitScreen.this.q0();
                PopitScreen.this.f61819v.setTouchable(Touchable.enabled);
                PopitScreen.this.i1();
            }
        }

        public f(int i10) {
            this.f61835a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            PopitScreen.this.D0(this.f61835a, null, 0.0f, new a());
        }
    }

    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<h> f61839b = new com.badlogic.gdx.utils.b<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<h> f61840c = new com.badlogic.gdx.utils.b<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f61841d;

        public g(int i10) {
            this.f61838a = i10;
        }

        public void a(int i10, int i11) {
            int i12 = this.f61841d;
            int i13 = i12 - 49;
            if (i13 != i10 && i13 != i11) {
                PopitScreen.this.b1(this);
                return;
            }
            h hVar = this.f61839b.get(i12);
            hVar.setTouchable(Touchable.enabled);
            this.f61840c.a(hVar);
            PopitScreen.this.d1(this);
            this.f61841d++;
        }

        public void b() {
            this.f61840c.clear();
            this.f61841d = 0;
            com.badlogic.gdx.utils.b.C0105b<h> it = this.f61839b.iterator();
            while (it.hasNext()) {
                h next = it.next();
                next.setTouchable(Touchable.disabled);
                next.d(true);
            }
        }

        public void c(int i10, int i11, int i12) {
            this.f61840c.clear();
            int i13 = this.f61841d;
            if (i13 >= 50) {
                a(i11, i12);
                return;
            }
            int i14 = i10 + i13;
            this.f61841d = i14;
            if (i14 > 50) {
                this.f61841d = 50;
            }
            while (i13 < this.f61841d) {
                this.f61839b.get(i13).setTouchable(Touchable.enabled);
                this.f61840c.a(this.f61839b.get(i13));
                i13++;
            }
            PopitScreen.this.d1(this);
        }
    }

    public class h extends Image {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f61843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f61844b;

        public class a extends ClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PopitScreen f61846a;

            public a(PopitScreen popitScreen) {
                this.f61846a = popitScreen;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                h hVar = h.this;
                PopitScreen.this.c1(hVar);
            }
        }

        public h(String str, String str2) {
            super(q7.d.i().p("games/popit/atlas0/" + str2 + ".png"));
            this.f61844b = str;
            this.f61843a = str2;
            setSize(104.0f, 104.0f);
            setTouchable(Touchable.disabled);
            addListener(new a(PopitScreen.this));
        }

        public void d(boolean z10) {
            TextureRegionDrawable textureRegionDrawable = (TextureRegionDrawable) getDrawable();
            q7.d dVarI = q7.d.i();
            StringBuilder sb = new StringBuilder();
            sb.append("games/popit/atlas0/");
            sb.append(z10 ? this.f61843a : this.f61844b);
            sb.append(".png");
            textureRegionDrawable.setRegion(dVarI.p(sb.toString()));
        }
    }

    public PopitScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61822y = 1;
    }

    private void R0() {
        this.f61823z = S0(398.0f);
        this.A = S0(678.0f);
    }

    private void W0() {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_oran3.png");
        float fC = nVarP.c();
        float fB = nVarP.b();
        this.C = new o7.a(nVarP, fC, fB, new c());
        Label label = new Label(f9.c.b("roll"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.setAlignment(1);
        label.validate();
        float f10 = fC - 40.0f;
        if (label.getGlyphLayout().f33055d > f10) {
            label.setFontScale((f10 * 1.3f) / label.getGlyphLayout().f33055d);
        }
        label.setSize(fC, fB);
        label.setTouchable(Touchable.disabled);
        this.C.addActor(label);
        this.C.setPosition(538.0f, 804.0f, 1);
        this.C.setVisible(false);
        this.f61819v.addActor(this.C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() {
        this.C.setVisible(false);
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        this.f61819v.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new e(f1(this.f61823z), f1(this.A)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1() {
        this.f61822y = 1;
        this.f61820w.b();
        this.f61821x.b();
        this.B.setVisible(false);
        this.B.clearActions();
        this.C.setVisible(false);
        j1();
    }

    public final void P0(float f10, float f11, float f12) {
        Image image = new Image(q7.d.i().u());
        image.setSize(f10, f11);
        image.setPosition(0.0f, f12);
        image.setColor(Color.valueOf("000000b2"));
        this.D.addActor(image);
    }

    public final com.badlogic.gdx.utils.b<h> Q0(float f10, int i10) {
        com.badlogic.gdx.utils.b<h> bVar = new com.badlogic.gdx.utils.b<>();
        for (int i11 = 0; i11 < 3; i11++) {
            h hVar = new h("x0", "x1");
            hVar.setPosition(i10 == 8 ? 65.0f + f10 : f10 - 65.0f, 914.0f - (i11 * 100.0f), 1);
            this.f61819v.addActor(hVar);
            bVar.a(hVar);
        }
        return bVar;
    }

    public final Image S0(float f10) {
        Image image = new Image(q7.d.i().p("menu/atlas0/xingau/dice_1.png"));
        image.setPosition(f10, 804.0f, 1);
        image.setTouchable(Touchable.disabled);
        this.f61819v.addActor(image);
        return image;
    }

    public final void T0() {
        Image image = new Image(q7.d.i().p("menu/atlas0/hand.png"));
        this.B = image;
        image.setOrigin(10);
        this.B.setScale(0.6f);
        this.B.setTouchable(Touchable.disabled);
        this.B.setVisible(false);
        this.f61819v.addActor(this.B);
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U0(float f10) {
        Group group = new Group();
        this.D = group;
        group.setSize(f10, 200.0f);
        this.D.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.D.setTouchable(Touchable.disabled);
        this.D.setVisible(false);
        this.f60784c.addActor(this.D);
        P0(f10, 20.0f, 0.0f);
        P0(f10, 150.0f, 25.0f);
        P0(f10, 20.0f, 180.0f);
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.E = label;
        label.setFontScale(2.0f);
        this.D.addActor(this.E);
    }

    public final void V0() {
        for (int i10 = 0; i10 < 5; i10++) {
            StringBuilder sb = new StringBuilder();
            String[] strArr = F;
            sb.append(strArr[i10]);
            sb.append("0");
            com.badlogic.gdx.utils.b<h> bVarX0 = X0(sb.toString(), strArr[i10] + "1", H[i10], true);
            int i11 = i10 % 2;
            if (i11 == 1) {
                bVarX0.x();
            }
            this.f61820w.f61839b.b(bVarX0);
            StringBuilder sb2 = new StringBuilder();
            String[] strArr2 = G;
            sb2.append(strArr2[i10]);
            sb2.append("0");
            com.badlogic.gdx.utils.b<h> bVarX1 = X0(sb2.toString(), strArr2[i10] + "1", 1608.0f - I[i10], false);
            if (i11 == 0) {
                bVarX1.x();
            }
            this.f61821x.f61839b.b(bVarX1);
        }
        com.badlogic.gdx.utils.b<h> bVarQ0 = Q0(888.0f, 8);
        bVarQ0.x();
        this.f61820w.f61839b.b(bVarQ0);
        this.f61821x.f61839b.b(Q0(188.0f, 16));
    }

    public final com.badlogic.gdx.utils.b<h> X0(String str, String str2, float f10, boolean z10) {
        com.badlogic.gdx.utils.b<h> bVar = new com.badlogic.gdx.utils.b<>();
        for (int i10 = 0; i10 < 10; i10++) {
            h hVar = new h(str, str2);
            hVar.setPosition(38.0f + (i10 * 100.0f) + 50.0f, z10 ? 50.0f + f10 : f10 - 50.0f, 1);
            this.f61819v.addActor(hVar);
            bVar.a(hVar);
        }
        return bVar;
    }

    public final g Y0() {
        return this.f61822y == 1 ? this.f61820w : this.f61821x;
    }

    public final void Z0(int i10) {
        this.f61819v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f(i10))));
    }

    public final Action a1(float f10, float f11, float f12) {
        return Actions.moveTo(f10, f11 - this.B.getHeight(), f12);
    }

    public final void b1(g gVar) {
        if (gVar.f61841d >= 53) {
            Z0(gVar.f61838a);
        } else {
            this.f61822y = this.f61822y == 1 ? 2 : 1;
            j1();
        }
    }

    public final void c1(h hVar) {
        hVar.setTouchable(Touchable.disabled);
        hVar.d(false);
        q7.d.i().s("games/popit/sound/bubble.mp3").play();
        com.mygdx.screen.a.t0(50);
        g gVarY0 = Y0();
        gVarY0.f61840c.v(hVar, true);
        d1(gVarY0);
        if (gVarY0.f61840c.f33589b == 0) {
            b1(gVarY0);
        }
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final void d1(g gVar) {
        com.badlogic.gdx.utils.b<h> bVar = gVar.f61840c;
        if (bVar.f33589b == 0) {
            this.B.setVisible(false);
            this.B.clearActions();
            return;
        }
        h hVar = bVar.get(0);
        float x10 = hVar.getX() + (hVar.getWidth() / 2.0f);
        float y10 = hVar.getY() + (hVar.getHeight() / 2.0f);
        this.B.clearActions();
        this.B.setVisible(true);
        this.B.toFront();
        this.B.addAction(Actions.forever(Actions.sequence(a1(x10, y10, 0.4f), a1(x10 + 100.0f, y10 - 100.0f, 0.4f))));
    }

    public final int f1(Image image) {
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        SequenceAction sequenceActionSequence = Actions.sequence();
        for (int i10 = 1; i10 <= 10; i10++) {
            sequenceActionSequence.addAction(Actions.run(new a(image, i10)));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new b(image, iU)));
        image.addAction(sequenceActionSequence);
        float x10 = image.getX();
        float y10 = image.getY();
        image.addAction(Actions.sequence(Actions.moveTo(x10, 200.0f + y10), Actions.moveTo(x10, y10, 1.0f, com.badlogic.gdx.math.d.R)));
        return iU;
    }

    public final void g1(Image image, String str) {
        ((TextureRegionDrawable) image.getDrawable()).setRegion(q7.d.i().p("menu/atlas0/xingau/" + str + ".png"));
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        i1();
    }

    public final void h1(String str) {
        this.E.setText(f9.c.b(str));
        this.E.pack();
        this.E.setPosition(this.D.getWidth() / 2.0f, 100.0f, 1);
        this.D.clearActions();
        this.D.getColor().f32883a = 0.0f;
        this.D.setVisible(true);
        this.D.addAction(Actions.sequence(Actions.alpha(1.0f, 0.8f), Actions.delay(1.0f), Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
    }

    public final void j1() {
        h1(this.f61822y == 1 ? "player1_turn" : "player2_turn");
        this.f61819v.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new d())));
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "popit", 2).show(this.f60784c);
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
        this.f61819v = group;
        group.setSize(1076.0f, 1608.0f);
        this.f61819v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f61819v);
        this.f61819v.addActor(new Image(q7.d.i().p("games/popit/texture/board.png")));
        this.f61820w = new g(1);
        this.f61821x = new g(2);
        V0();
        R0();
        T0();
        W0();
        U0(fI);
    }
}
