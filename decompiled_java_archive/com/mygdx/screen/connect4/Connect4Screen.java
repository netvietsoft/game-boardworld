package com.mygdx.screen.connect4;

import com.badlogic.gdx.graphics.Color;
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
public class Connect4Screen extends TurnGameScreen {
    public Image A;
    public Group B;
    public Image C;
    public Image D;
    public y7.a E;
    public final Vector2[] F;
    public final Image[] G;
    public final com.badlogic.gdx.utils.b<Image> H;
    public boolean I;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61091y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Image f61092z;

    public class a extends ClickListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0 || !Connect4Screen.this.f1()) {
                return false;
            }
            Connect4Screen.this.g1(f10);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (Connect4Screen.this.f1()) {
                Connect4Screen.this.g1(f10);
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (Connect4Screen.this.f1()) {
                Connect4Screen.this.A.setVisible(false);
                int iC = Connect4Screen.this.E.c(Connect4Screen.this.e1(f10));
                if (iC != -1) {
                    Connect4Screen.this.h1(iC);
                }
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Vector2 f61094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f61096c;

        public b(Vector2 vector2, int i10, int i11) {
            this.f61094a = vector2;
            this.f61095b = i10;
            this.f61096c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Connect4Screen.this.D != null) {
                Connect4Screen.this.D.remove();
                Connect4Screen.this.B.addActor(Connect4Screen.this.D);
                Image image = Connect4Screen.this.D;
                Vector2 vector2 = this.f61094a;
                image.setPosition(vector2.f33321x, vector2.f33322y, 1);
                Connect4Screen.this.G[this.f61095b] = Connect4Screen.this.D;
                Connect4Screen.this.D = null;
            }
            Connect4Screen.this.d1(this.f61096c);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61098a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Connect4Screen.this.q0();
                Connect4Screen.this.j1();
            }
        }

        public c(int i10) {
            this.f61098a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = this.f61098a;
            Connect4Screen.this.D0(i10, i10 == 1 ? "games/connect4/atlas0/chip_red.png" : "games/connect4/atlas0/chip_yel.png", 0.4f, new a());
        }
    }

    public class d implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Connect4Screen.this.q0();
                Connect4Screen.this.j1();
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Connect4Screen.this.D0(0, "games/connect4/atlas0/chip_red.png", 0.4f, new a());
        }
    }

    public Connect4Screen(com.mygdx.b bVar) {
        super(bVar);
        this.F = new Vector2[42];
        this.G = new Image[42];
        this.H = new com.badlogic.gdx.utils.b<>();
        this.I = true;
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
        int iB = this.E.b(H0());
        if (iB != -1) {
            h1(iB);
        }
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        this.I = z10;
        this.f61091y.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void N0() {
        Image image = this.D;
        if (image != null) {
            image.remove();
        }
        Image image2 = new Image(q7.d.i().p(this.f60779x == 0 ? "games/connect4/atlas0/chip_red.png" : "games/connect4/atlas0/chip_yel.png"));
        this.D = image2;
        image2.setPosition(540.0f, 1348.0f, 4);
        this.D.setTouchable(Touchable.disabled);
        this.f61091y.addActor(this.D);
        super.N0();
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void d1(int i10) {
        int[] iArrA = this.E.a(i10);
        if (iArrA != null) {
            q7.d.i().s("games/connect4/sound/completed.mp3").play();
            (i10 == 1 ? this.f60777v : this.f60778w).o();
            i1(iArrA);
            I0();
            this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(i10))));
            return;
        }
        if (!this.E.e()) {
            K0();
        } else {
            I0();
            this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new d())));
        }
    }

    public final int e1(float f10) {
        float f11 = Float.MAX_VALUE;
        int i10 = 0;
        for (int i11 = 0; i11 < 7; i11++) {
            float fAbs = Math.abs(f10 - this.F[i11].f33321x);
            if (fAbs < f11) {
                i10 = i11;
                f11 = fAbs;
            }
        }
        return i10;
    }

    public boolean f1() {
        return this.I;
    }

    public final void g1(float f10) {
        float f11 = this.F[e1(f10)].f33321x;
        this.A.setX(f11, 1);
        this.A.setVisible(true);
        Image image = this.D;
        if (image != null) {
            image.setX(f11, 1);
        }
    }

    public final void h1(int i10) {
        M0(false);
        this.A.setVisible(false);
        int iH0 = H0();
        this.E.i(i10, iH0);
        Vector2 vector2 = this.F[i10];
        float f10 = vector2.f33321x;
        if (this.D == null) {
            Image image = new Image(q7.d.i().p(iH0 == 1 ? "games/connect4/atlas0/chip_red.png" : "games/connect4/atlas0/chip_yel.png"));
            this.D = image;
            this.f61091y.addActor(image);
        }
        this.D.setPosition(f10, 1348.0f, 4);
        q7.d.i().s("games/connect4/sound/drop2.mp3").play();
        this.D.addAction(Actions.sequence(Actions.moveToAligned(vector2.f33321x, vector2.f33322y, 1, 0.6f, com.badlogic.gdx.math.d.R), Actions.run(new b(vector2, i10, iH0))));
    }

    public final void i1(int[] iArr) {
        int i10 = 0;
        while (i10 < iArr.length - 1) {
            Vector2[] vector2Arr = this.F;
            Vector2 vector2 = vector2Arr[iArr[i10]];
            int i11 = i10 + 1;
            Vector2 vector3 = vector2Arr[iArr[i11]];
            float f10 = vector3.f33321x - vector2.f33321x;
            float f11 = vector3.f33322y - vector2.f33322y;
            Image image = new Image(q7.d.i().u());
            image.setSize((float) Math.sqrt((f10 * f10) + (f11 * f11)), 16.0f);
            image.setOrigin(0.0f, 8.0f);
            image.setRotation(f.b(f11, f10));
            image.setPosition(vector2.f33321x, vector2.f33322y - 8.0f);
            image.setScaleX(0.0f);
            image.setTouchable(Touchable.disabled);
            image.addAction(Actions.sequence(Actions.delay(i10 * 0.2f), Actions.scaleTo(1.0f, 1.0f, 0.2f)));
            this.H.a(image);
            this.f61091y.addActor(image);
            i10 = i11;
        }
    }

    public final void j1() {
        com.badlogic.gdx.utils.b<Image> bVar;
        this.E.h();
        this.B.clearChildren();
        int i10 = 0;
        while (true) {
            Image[] imageArr = this.G;
            if (i10 >= imageArr.length) {
                break;
            }
            imageArr[i10] = null;
            i10++;
        }
        int i11 = 0;
        while (true) {
            bVar = this.H;
            if (i11 >= bVar.f33589b) {
                break;
            }
            bVar.get(i11).remove();
            i11++;
        }
        bVar.clear();
        Image image = this.D;
        if (image != null) {
            image.remove();
            this.D = null;
        }
        this.A.setVisible(false);
        o7.d dVar = this.f60777v;
        if (dVar != null) {
            dVar.G(false);
        }
        o7.d dVar2 = this.f60778w;
        if (dVar2 != null) {
            dVar2.G(false);
        }
        M0(true);
        N0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "connect4", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_connect4.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        this.E = new y7.a();
        for (int i10 = 0; i10 < 6; i10++) {
            for (int i11 = 0; i11 < 7; i11++) {
                this.F[(i10 * 7) + i11] = new Vector2((i11 * 139.0f) + 71.0f + 50.0f, (i10 * 137.0f) + 462.0f + 50.0f);
            }
        }
        Group group = new Group();
        this.f61091y = group;
        group.setSize(1080.0f, 1318.0f);
        this.f61091y.setPosition(fI / 2.0f, (fH / 2.0f) - 400.0f, 1);
        this.f60784c.addActor(this.f61091y);
        Image image = new Image(q7.d.i().p("games/connect4/texture/board_shadow.png"));
        this.f61092z = image;
        image.setPosition(540.0f, 659.0f, 1);
        Image image2 = this.f61092z;
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        this.f61091y.addActor(this.f61092z);
        Image image3 = new Image(q7.d.i().u());
        this.A = image3;
        image3.setSize(120.0f, 850.0f);
        this.A.setColor(Color.valueOf("27272780"));
        this.A.setPosition(540.0f, 450.0f, 4);
        this.A.setVisible(false);
        this.A.setTouchable(touchable);
        this.f61091y.addActor(this.A);
        Group group2 = new Group();
        this.B = group2;
        group2.setSize(1080.0f, 1318.0f);
        this.f61091y.addActor(this.B);
        Image image4 = new Image(q7.d.i().p("games/connect4/texture/board.png"));
        this.C = image4;
        image4.setPosition(540.0f, 659.0f, 1);
        this.C.setTouchable(touchable);
        this.f61091y.addActor(this.C);
        this.f61091y.setTouchable(Touchable.enabled);
        this.f61091y.addListener(new a());
        o7.d dVar = new o7.d(1, "games/connect4/atlas0/chip_red.png", 0.6f, f9.c.b("player") + " 1");
        this.f60777v = dVar;
        dVar.setPosition(0.0f, 1518.0f, 12);
        this.f61091y.addActor(this.f60777v);
        o7.d dVar2 = new o7.d(2, "games/connect4/atlas0/chip_yel.png", 0.6f, L0());
        this.f60778w = dVar2;
        dVar2.setPosition(1080.0f, 1518.0f, 20);
        this.f61091y.addActor(this.f60778w);
        j1();
    }
}
