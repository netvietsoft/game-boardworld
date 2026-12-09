package com.mygdx.screen.tiktaktoe;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.TurnGameScreen;
import java.lang.reflect.Array;
import java.util.List;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class TiktaktoeScreen extends TurnGameScreen {
    public Group A;
    public d[][] B;
    public c9.b C;
    public int D;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f62280y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Image f62281z;

    public class a implements f9.a<Integer> {
        public a() {
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) {
            TiktaktoeScreen.this.X0(num.intValue());
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f62283a;

        public b(d dVar) {
            this.f62283a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f62283a.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/tiktaktoe/atlas0/" + this.f62283a.f62290c + "_glow.png")));
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62285a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TiktaktoeScreen.this.q0();
                TiktaktoeScreen tiktaktoeScreen = TiktaktoeScreen.this;
                tiktaktoeScreen.X0(tiktaktoeScreen.D);
            }
        }

        public c(int i10) {
            this.f62285a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb = new StringBuilder();
            sb.append("games/tiktaktoe/atlas0/");
            sb.append(this.f62285a == 2 ? "o" : "x");
            sb.append(".png");
            TiktaktoeScreen.this.D0(this.f62285a, sb.toString(), 0.4f, new a());
        }
    }

    public class d extends Image {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f62290c;

        public class a extends ClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ TiktaktoeScreen f62292a;

            public a(TiktaktoeScreen tiktaktoeScreen) {
                this.f62292a = tiktaktoeScreen;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                d dVar = d.this;
                TiktaktoeScreen.this.W0(dVar);
            }
        }

        public d(int i10, int i11, float f10, float f11) {
            this.f62288a = i10;
            this.f62289b = i11;
            setSize(f10, f11);
            setOrigin(1);
            addListener(new a(TiktaktoeScreen.this));
        }
    }

    public TiktaktoeScreen(com.mygdx.b bVar) {
        super(bVar);
        this.D = 3;
    }

    private void V0(int i10) {
        M0(false);
        I0();
        this.f60784c.getRoot().addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(i10))));
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
        GridPoint2 gridPoint2B = this.C.b();
        W0(this.B[gridPoint2B.f33309x][gridPoint2B.f33310y]);
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        this.A.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068 A[LOOP:1: B:23:0x0064->B:25:0x0068, LOOP_END] */
    public final void T0() {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        int i10;
        float f16;
        int i11;
        int i12 = this.D;
        float f17 = i12 == 3 ? 1.0f : i12 == 5 ? 0.66f : 0.47f;
        float f18 = i12 == 3 ? 40.0f : 18.0f;
        if (i12 != 3) {
            if (i12 == 5) {
                f11 = 2.0f;
            } else {
                f10 = 6.0f;
            }
            f12 = 244.0f * f17;
            f13 = f17 * 269.0f;
            f14 = (i12 * f12) + ((i12 - 1) * f18);
            f15 = (i12 * f13) + ((i12 - 1) * f11);
            this.A.clearChildren();
            int i13 = this.D;
            this.B = (d[][]) Array.newInstance((Class<?>) d.class, i13, i13);
            i10 = 0;
            while (i10 < this.D) {
                f16 = f12;
                for (i11 = 0; i11 < this.D; i11++) {
                    d dVar = new d(i11, (this.D - 1) - i10, f16, f13);
                    dVar.setPosition((500.0f - (f14 / 2.0f)) + (i11 * (f16 + f18)), (((f15 / 2.0f) + 510.0f) - ((i10 + 1) * f13)) - (i10 * f11));
                    this.B[dVar.f62288a][dVar.f62289b] = dVar;
                    this.A.addActor(dVar);
                }
                i10++;
                f12 = f16;
            }
        }
        f10 = 20.0f;
        f11 = f10;
        f12 = 244.0f * f17;
        f13 = f17 * 269.0f;
        f14 = (i12 * f12) + ((i12 - 1) * f18);
        f15 = (i12 * f13) + ((i12 - 1) * f11);
        this.A.clearChildren();
        int i14 = this.D;
        this.B = (d[][]) Array.newInstance((Class<?>) d.class, i14, i14);
        i10 = 0;
        while (i10 < this.D) {
            f16 = f12;
            while (i11 < this.D) {
                d dVar2 = new d(i11, (this.D - 1) - i10, f16, f13);
                dVar2.setPosition((500.0f - (f14 / 2.0f)) + (i11 * (f16 + f18)), (((f15 / 2.0f) + 510.0f) - ((i10 + 1) * f13)) - (i10 * f11));
                this.B[dVar2.f62288a][dVar2.f62289b] = dVar2;
                this.A.addActor(dVar2);
            }
            i10++;
            f12 = f16;
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U0() {
        n region = ((TextureRegionDrawable) this.f62281z.getDrawable()).getRegion();
        this.f62281z.setSize(region.c(), region.b());
        this.f62281z.setPosition(500.0f, 500.0f, 1);
    }

    public final void W0(d dVar) {
        dVar.setTouchable(Touchable.disabled);
        q7.d.i().s("menu/sound/obj/drop_ball.mp3").play();
        int iH0 = H0();
        dVar.f62290c = iH0 == 1 ? "x" : "o";
        dVar.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/tiktaktoe/atlas0/" + dVar.f62290c + ".png")));
        dVar.setScale(0.0f);
        dVar.addAction(Actions.scaleTo(1.0f, 1.0f, 0.2f, com.badlogic.gdx.math.d.O));
        this.C.k(iH0, dVar.f62288a, dVar.f62289b);
        List<GridPoint2> listC = this.C.c(iH0);
        if (listC != null) {
            Y0(listC, iH0);
        } else if (this.C.i()) {
            V0(0);
        } else {
            K0();
        }
    }

    public final void X0(int i10) {
        this.D = i10;
        int i11 = 3;
        if (i10 != 3) {
            i11 = 5;
            if (i10 == 5) {
                i11 = 4;
            }
        }
        this.C = new c9.b(i10, i11);
        this.f62281z.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/tiktaktoe/atlas0/tttboard" + this.D + ".png")));
        U0();
        T0();
        this.f60777v.G(false);
        this.f60778w.G(false);
        N0();
    }

    public final void Y0(List<GridPoint2> list, int i10) {
        q7.d.i().s("menu/sound/obj/completed.mp3").play();
        (i10 == 1 ? this.f60777v : this.f60778w).o();
        for (int i11 = 0; i11 < list.size(); i11++) {
            GridPoint2 gridPoint2 = list.get(i11);
            d dVar = this.B[gridPoint2.f33309x][gridPoint2.f33310y];
            dVar.addAction(Actions.sequence(Actions.delay((i11 * 0.2f) + 0.2f), Actions.run(new b(dVar))));
        }
        V0(i10);
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        new c9.a(this.f60783b.i(), this.f60783b.h(), new a()).show(this.f60784c);
        super.h0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "tiktaktoe", 1).show(this.f60784c);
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
        this.f62280y = group;
        group.setSize(1000.0f, 1000.0f);
        this.f62280y.setPosition(fI / 2.0f, (fH / 2.0f) + 100.0f, 1);
        this.f60784c.addActor(this.f62280y);
        Image image = new Image(q7.d.i().p("games/tiktaktoe/atlas0/tttboard3.png"));
        this.f62281z = image;
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        this.f62280y.addActor(this.f62281z);
        U0();
        Group group2 = new Group();
        this.A = group2;
        group2.setSize(1000.0f, 1000.0f);
        this.A.setTouchable(touchable);
        this.f62280y.addActor(this.A);
        o7.d dVar = new o7.d(1, "games/tiktaktoe/atlas0/x.png", 0.5f, f9.c.b("player") + " 1");
        this.f60777v = dVar;
        dVar.setPosition(0.0f, -300.0f);
        this.f62280y.addActor(this.f60777v);
        o7.d dVar2 = new o7.d(2, "games/tiktaktoe/atlas0/o.png", 0.5f, L0());
        this.f60778w = dVar2;
        dVar2.setPosition(1000.0f, -300.0f, 20);
        this.f62280y.addActor(this.f60778w);
    }
}
