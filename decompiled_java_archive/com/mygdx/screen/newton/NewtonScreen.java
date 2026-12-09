package com.mygdx.screen.newton;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.TurnGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class NewtonScreen extends TurnGameScreen {
    public com.mygdx.screen.newton.a A;
    public m8.a B;
    public final m8.a[] C;
    public final com.badlogic.gdx.utils.b<Image> D;
    public int E;
    public boolean F;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61681y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Group f61682z;

    public class a extends ClickListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0 || !NewtonScreen.this.F) {
                return false;
            }
            NewtonScreen newtonScreen = NewtonScreen.this;
            newtonScreen.E = newtonScreen.l1(f10);
            if (NewtonScreen.this.A.e(NewtonScreen.this.E) == -1) {
                return false;
            }
            NewtonScreen newtonScreen2 = NewtonScreen.this;
            newtonScreen2.B = newtonScreen2.k1(newtonScreen2.E);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (NewtonScreen.this.B == null) {
                return;
            }
            NewtonScreen newtonScreen = NewtonScreen.this;
            newtonScreen.E = newtonScreen.l1(f10);
            m8.a aVar = NewtonScreen.this.B;
            NewtonScreen newtonScreen2 = NewtonScreen.this;
            aVar.setX(newtonScreen2.j1(newtonScreen2.E), 1);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            int iE;
            if (NewtonScreen.this.B == null || (iE = NewtonScreen.this.A.e(NewtonScreen.this.E)) == -1) {
                return;
            }
            NewtonScreen.this.n1(iE);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NewtonScreen.this.i1();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NewtonScreen.this.i1();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61686a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NewtonScreen.this.q0();
                NewtonScreen.this.r1();
            }
        }

        public d(int i10) {
            this.f61686a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            NewtonScreen newtonScreen = NewtonScreen.this;
            int i10 = this.f61686a;
            StringBuilder sb = new StringBuilder();
            sb.append("games/newton/atlas0/");
            sb.append(this.f61686a == 2 ? "ball_yel.png" : "ball_red.png");
            newtonScreen.D0(i10, sb.toString(), 1.0f, new a());
        }
    }

    public class e extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m8.a f61689a;

        public e(m8.a aVar) {
            this.f61689a = aVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            if (NewtonScreen.this.F && this.f61689a.F() == NewtonScreen.this.H0()) {
                for (int i10 = 0; i10 < 5; i10++) {
                    if (NewtonScreen.this.C[i10] == this.f61689a) {
                        NewtonScreen.this.m1(i10);
                        return;
                    }
                }
            }
        }
    }

    public NewtonScreen(com.mygdx.b bVar) {
        super(bVar);
        this.C = new m8.a[45];
        this.D = new com.badlogic.gdx.utils.b<>();
        this.F = true;
    }

    private void h1() {
        o7.d dVar = new o7.d(1, "games/newton/atlas0/ball_red.png", 0.6f, f9.c.b("player") + " 1");
        this.f60777v = dVar;
        dVar.setPosition(0.0f, 1322.0f, 12);
        this.f61681y.addActor(this.f60777v);
        o7.d dVar2 = new o7.d(2, "games/newton/atlas0/ball_yel.png", 0.6f, L0());
        this.f60778w = dVar2;
        dVar2.setPosition(1080.0f, 1322.0f, 20);
        this.f61681y.addActor(this.f60778w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1() {
        s1();
        int iH0 = H0();
        int[] iArrC = this.A.c(iH0);
        if (iArrC == null) {
            if (!this.A.g()) {
                K0();
                return;
            } else {
                I0();
                o1(0);
                return;
            }
        }
        q7.d.i().s("games/newton/sound/completed.mp3").play();
        p1(iArrC);
        (iH0 == 1 ? this.f60777v : this.f60778w).o();
        I0();
        o1(iH0);
    }

    private void p1(int[] iArr) {
        int i10 = 0;
        while (i10 < iArr.length - 1) {
            Vector2 vector2Q1 = q1(iArr[i10]);
            int i11 = i10 + 1;
            Vector2 vector2Q2 = q1(iArr[i11]);
            float f10 = vector2Q2.f33321x - vector2Q1.f33321x;
            float f11 = vector2Q2.f33322y - vector2Q1.f33322y;
            Image image = new Image(q7.d.i().u());
            image.setSize((float) Math.sqrt((f10 * f10) + (f11 * f11)), 16.0f);
            image.setOrigin(0.0f, 8.0f);
            image.setRotation(f.b(f11, f10));
            image.setPosition(vector2Q1.f33321x, vector2Q1.f33322y - 8.0f);
            image.setScaleX(0.0f);
            image.setTouchable(Touchable.disabled);
            image.addAction(Actions.sequence(Actions.delay(i10 * 0.2f), Actions.scaleTo(1.0f, 1.0f, 0.2f)));
            this.D.a(image);
            this.f61681y.addActor(image);
            i10 = i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r1() {
        com.badlogic.gdx.utils.b<Image> bVar;
        this.A.l();
        this.f61682z.clearChildren();
        int i10 = 0;
        while (true) {
            m8.a[] aVarArr = this.C;
            if (i10 >= aVarArr.length) {
                break;
            }
            aVarArr[i10] = null;
            i10++;
        }
        int i11 = 0;
        while (true) {
            bVar = this.D;
            if (i11 >= bVar.f33589b) {
                break;
            }
            bVar.get(i11).remove();
            i11++;
        }
        bVar.clear();
        this.B = null;
        o7.d dVar = this.f60777v;
        if (dVar != null) {
            dVar.G(false);
        }
        o7.d dVar2 = this.f60778w;
        if (dVar2 != null) {
            dVar2.G(false);
        }
        N0();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
        com.mygdx.screen.newton.a.b bVarD = this.A.d(H0());
        if (bVarD == null) {
            return;
        }
        if (bVarD.f61695b) {
            m1(bVarD.f61694a);
        } else {
            this.B = k1(bVarD.f61694a);
            n1(this.A.e(bVarD.f61694a));
        }
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        this.F = z10;
        this.f61681y.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void f1() {
        for (int i10 = 0; i10 < 5; i10++) {
            Image image = new Image(q7.d.i().p("games/newton/atlas0/arrow_white.png"));
            image.setTouchable(Touchable.disabled);
            image.setPosition(j1(i10), 1152.0f, 2);
            this.f61681y.addActor(image);
        }
    }

    public final void g1() {
        this.f61681y.setTouchable(Touchable.enabled);
        this.f61681y.addListener(new a());
    }

    public final float j1(int i10) {
        return (i10 * 170.0f) + 150.0f + 45.0f;
    }

    public final m8.a k1(int i10) {
        m8.a aVar = new m8.a(H0());
        aVar.setPosition(j1(i10), 1152.0f, 4);
        aVar.addListener(new e(aVar));
        this.f61682z.addActor(aVar);
        return aVar;
    }

    public final int l1(float f10) {
        float f11 = Float.MAX_VALUE;
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            float fAbs = Math.abs(f10 - j1(i11));
            if (fAbs < f11) {
                i10 = i11;
                f11 = fAbs;
            }
        }
        return i10;
    }

    public final void m1(int i10) {
        int i11 = 0;
        M0(false);
        int iN = this.A.n(i10);
        m8.a aVar = this.C[i10];
        aVar.H(true);
        while (i11 < iN - 1) {
            m8.a[] aVarArr = this.C;
            int i12 = i11 + 1;
            m8.a aVar2 = aVarArr[(i12 * 5) + i10];
            int i13 = (i11 * 5) + i10;
            aVarArr[i13] = aVar2;
            Vector2 vector2Q1 = q1(i13);
            aVar2.G(vector2Q1.f33321x, vector2Q1.f33322y);
            i11 = i12;
        }
        int iK = this.A.k(i10);
        this.C[iK] = aVar;
        Vector2 vector2Q2 = q1(iK);
        aVar.toFront();
        aVar.I(1200.0f, vector2Q2.f33321x, vector2Q2.f33322y, new c());
    }

    public final void n1(int i10) {
        M0(false);
        m8.a aVar = this.B;
        this.B = null;
        this.A.m(i10, H0());
        this.C[i10] = aVar;
        Vector2 vector2Q1 = q1(i10);
        aVar.setX(vector2Q1.f33321x, 1);
        aVar.o(vector2Q1.f33321x, vector2Q1.f33322y, new b());
    }

    public final void o1(int i10) {
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new d(i10))));
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "newton", 3).show(this.f60784c);
    }

    public final Vector2 q1(int i10) {
        return new Vector2(j1(i10 % 5), ((i10 / 5) * 90.0f) + 270.0f + 45.0f);
    }

    public final void s1() {
        int i10 = 0;
        while (true) {
            m8.a[] aVarArr = this.C;
            if (i10 >= aVarArr.length) {
                return;
            }
            m8.a aVar = aVarArr[i10];
            if (aVar != null) {
                aVar.setTouchable(i10 < 5 ? Touchable.enabled : Touchable.disabled);
            }
            i10++;
        }
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_connect4.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        this.A = new com.mygdx.screen.newton.a();
        Group group = new Group();
        this.f61681y = group;
        group.setSize(1080.0f, 1122.0f);
        this.f61681y.setTransform(false);
        this.f61681y.setPosition(this.f60783b.i() / 2.0f, (this.f60783b.h() / 2.0f) - 200.0f, 1);
        this.f60784c.addActor(this.f61681y);
        Image image = new Image(q7.d.i().p("games/newton/atlas0/board_back.png"));
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        this.f61681y.addActor(image);
        Group group2 = new Group();
        this.f61682z = group2;
        group2.setSize(1080.0f, 1122.0f);
        this.f61682z.setTransform(false);
        this.f61682z.setTouchable(Touchable.childrenOnly);
        this.f61681y.addActor(this.f61682z);
        Image image2 = new Image(q7.d.i().p("games/newton/atlas0/board_front.png"));
        image2.setTouchable(touchable);
        this.f61681y.addActor(image2);
        f1();
        h1();
        g1();
        r1();
    }
}
