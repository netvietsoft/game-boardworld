package com.mygdx.screen.crocodile;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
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
public class CrocodileScreen extends BaseGameScreen {
    public static final String[] D = {"games/crocodile/sound/start1.mp3", "games/crocodile/sound/start2.mp3"};
    public static final float[][] E = {new float[]{273.0f, 175.0f}, new float[]{386.0f, 174.0f}, new float[]{168.0f, 191.0f}, new float[]{494.0f, 190.0f}, new float[]{77.0f, 250.0f}, new float[]{584.0f, 250.0f}, new float[]{88.0f, 360.0f}, new float[]{563.0f, 361.0f}, new float[]{116.0f, 465.0f}, new float[]{535.0f, 459.0f}};
    public o7.g A;
    public o7.a B;
    public float C;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61103v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Image f61104w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<i> f61105x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<i> f61106y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public o7.g f61107z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrocodileScreen.this.U0();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrocodileScreen.this.A.F(1, CrocodileScreen.this.f61107z.f68800k - 1);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrocodileScreen.this.V0();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrocodileScreen.this.X0(true, true);
            CrocodileScreen.this.f61103v.setTouchable(Touchable.enabled);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrocodileScreen.this.X0(false, true);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrocodileScreen.this.X0(true, true);
            CrocodileScreen.this.f61103v.setTouchable(Touchable.enabled);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrocodileScreen.this.X0(false, true);
        }
    }

    public class h implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                CrocodileScreen.this.q0();
                CrocodileScreen.this.U0();
            }
        }

        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrocodileScreen.this.B0(new a());
        }
    }

    public class i extends Image {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61117a;

        public class a extends ClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CrocodileScreen f61119a;

            public a(CrocodileScreen crocodileScreen) {
                this.f61119a = crocodileScreen;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                i iVar = i.this;
                CrocodileScreen.this.T0(iVar);
            }
        }

        public i() {
            super(q7.d.i().p("games/crocodile/atlas0/rang1.png"));
            this.f61117a = false;
            addListener(new a(CrocodileScreen.this));
        }

        public void d() {
            setTouchable(Touchable.disabled);
            setDrawable(new TextureRegionDrawable(q7.d.i().p("games/crocodile/atlas0/rang2.png")));
        }

        public void reset() {
            this.f61117a = false;
            setTouchable(Touchable.enabled);
            setDrawable(new TextureRegionDrawable(q7.d.i().p("games/crocodile/atlas0/rang1.png")));
        }
    }

    public CrocodileScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61105x = new com.badlogic.gdx.utils.b<>();
        this.f61106y = new com.badlogic.gdx.utils.b<>();
    }

    private void R0() {
        com.badlogic.gdx.utils.b.C0105b<i> it = this.f61106y.iterator();
        while (it.hasNext()) {
            if (it.next().f61117a) {
                N0();
                return;
            }
        }
        S0();
    }

    private void S0() {
        this.f61103v.setTouchable(Touchable.disabled);
        this.f61103v.addAction(Actions.sequence(Actions.delay(0.2f), Actions.run(new g()), Actions.delay(0.6f), Actions.run(new h())));
    }

    public final void N0() {
        this.f61103v.setTouchable(Touchable.disabled);
        this.f61103v.addAction(Actions.sequence(Actions.delay(0.2f), Actions.run(new e()), Actions.delay(0.6f), Actions.run(new f())));
    }

    public final void O0(float f10) {
        Group group = new Group();
        this.f61103v = group;
        group.setSize(777.0f, 738.0f);
        this.f61103v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61103v);
        Image image = new Image(q7.d.i().p("games/crocodile/atlas0/chan.png"));
        image.setPosition(388.5f, 369.0f, 4);
        this.f61103v.addActor(image);
        this.f61103v.addActor(new Image(q7.d.i().p("games/crocodile/atlas0/hamduoi.png")));
        Group group2 = new Group();
        group2.setSize(777.0f, 738.0f);
        for (int length = E.length - 1; length >= 0; length--) {
            i iVar = new i();
            float[] fArr = E[length];
            iVar.setPosition(fArr[0], fArr[1]);
            this.f61105x.a(iVar);
            group2.addActor(iVar);
        }
        this.f61103v.addActor(group2);
        Image image2 = new Image();
        this.f61104w = image2;
        this.f61103v.addActor(image2);
        X0(false, false);
    }

    public final void P0(float f10, float f11) {
        o7.g gVar = new o7.g("teeth", 2, 10, 10, 0.0f);
        this.f61107z = gVar;
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        gVar.H(f12, 650.0f + f13);
        this.f60784c.addActor(this.f61107z);
        o7.g gVar2 = new o7.g("penalty", 1, 9, 1, 0.2f);
        this.A = gVar2;
        gVar2.H(f12, f13 + 500.0f);
        this.f60784c.addActor(this.A);
        this.f61107z.f68801l = new b();
    }

    public final void Q0(float f10) {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_oran3.png");
        this.B = new o7.a(nVarP, nVarP.c(), nVarP.b(), new c());
        Label label = new Label(f9.c.b("start"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setAlignment(1);
        label.setSize(nVarP.c(), nVarP.b());
        Touchable touchable = Touchable.disabled;
        label.setTouchable(touchable);
        this.B.addActor(label);
        this.C = 500.0f;
        this.B.setPosition((f10 / 2.0f) - (nVarP.c() / 2.0f), 0.0f, 10);
        this.B.setTouchable(touchable);
        this.f60784c.addActor(this.B);
    }

    public final void T0(i iVar) {
        iVar.d();
        q7.d.i().s("games/crocodile/sound/tik.mp3").play();
        this.f61106y.v(iVar, true);
        if (iVar.f61117a) {
            R0();
        } else if (com.badlogic.gdx.math.f.u(1, 3) == 1) {
            q7.d.i().s(D[com.badlogic.gdx.math.f.u(0, 1)]).play();
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U0() {
        this.f61107z.J();
        this.A.J();
        this.B.clearActions();
        this.B.addAction(Actions.sequence(Actions.delay(0.1f), Actions.moveToAligned(this.f60783b.i() / 2.0f, this.C, 1, 0.2f), Actions.touchable(Touchable.enabled)));
    }

    public final void V0() {
        W0(this.f61107z.f68800k, this.A.f68800k);
        this.f61107z.K();
        this.A.K();
        this.B.setTouchable(Touchable.disabled);
        this.B.clearActions();
        this.B.addAction(Actions.sequence(Actions.delay(0.1f), Actions.moveToAligned((this.f60783b.i() / 2.0f) - (this.B.getWidth() / 2.0f), 0.0f, 10, 0.2f)));
        this.f61103v.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new d())));
    }

    public final void W0(int i10, int i11) {
        int i12;
        this.f61106y.clear();
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b(this.f61105x);
        bVar.B();
        com.badlogic.gdx.utils.b.C0105b<i> it = this.f61105x.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            i next = it.next();
            next.reset();
            next.setVisible(false);
        }
        for (int i13 = 0; i13 < i10; i13++) {
            i iVar = (i) bVar.get(i13);
            iVar.setVisible(true);
            this.f61106y.a(iVar);
        }
        for (i12 = 0; i12 < i11; i12++) {
            this.f61106y.get(i12).f61117a = true;
        }
    }

    public final void X0(boolean z10, boolean z11) {
        n nVarP = q7.d.i().p(z10 ? "games/crocodile/atlas0/hamtren_mo.png" : "games/crocodile/atlas0/hamtren_dong.png");
        this.f61104w.setDrawable(new TextureRegionDrawable(nVarP));
        this.f61104w.setSize(nVarP.c(), nVarP.b());
        this.f61104w.setPosition(388.5f, z10 ? 450.0f : 100.0f, 4);
        if (z10) {
            this.f61104w.toBack();
        } else {
            this.f61104w.toFront();
        }
        if (z11) {
            if (z10) {
                q7.d.i().s(D[com.badlogic.gdx.math.f.u(0, 1)]).play();
                return;
            }
            q7.d.i().s("games/crocodile/sound/bite.mp3").play();
            com.mygdx.screen.a.t0(100);
            this.f60784c.getRoot().addAction(new o7.f(0.4f));
        }
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "crocodile", 3).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/crocodile/texture/bg_croc.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        O0(fH);
        P0(fI, fH);
        Q0(fI);
        float f10 = fI / 2.0f;
        this.f61103v.setPosition(f10, fH, 1);
        this.f61103v.addAction(Actions.sequence(Actions.moveToAligned(f10, (fH / 2.0f) - 300.0f, 1, 0.4f, com.badlogic.gdx.math.d.R), Actions.run(new a())));
    }
}
