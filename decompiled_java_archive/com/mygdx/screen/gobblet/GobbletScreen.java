package com.mygdx.screen.gobblet;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.mygdx.screen.TurnGameScreen;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class GobbletScreen extends TurnGameScreen {
    public static final float[][] G = {new float[]{500.0f, 70.0f, 0.0f}, new float[]{500.0f, 0.0f, 0.0f}, new float[]{330.0f, 70.0f, 1.0f}, new float[]{330.0f, 0.0f, 1.0f}, new float[]{100.0f, 70.0f, 2.0f}, new float[]{100.0f, 0.0f, 2.0f}};
    public Group A;
    public final com.badlogic.gdx.utils.b<b8.b> B;
    public final com.badlogic.gdx.utils.b<b8.a> C;
    public final com.badlogic.gdx.utils.b<b8.a> D;
    public com.mygdx.screen.gobblet.a E;
    public b8.a F;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61185y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Group f61186z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b8.a f61187a;

        public a(b8.a aVar) {
            this.f61187a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            GobbletScreen.this.X0(this.f61187a);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b8.a f61189a;

        public b(b8.a aVar) {
            this.f61189a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61189a.o(true);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61191a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                GobbletScreen.this.q0();
                GobbletScreen.this.c1();
            }
        }

        public c(int i10) {
            this.f61191a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb = new StringBuilder();
            sb.append("games/gobblet/atlas0/");
            sb.append(this.f61191a == 2 ? "red90" : "blue90");
            sb.append(".png");
            GobbletScreen.this.D0(this.f61191a, sb.toString(), 0.4f, new a());
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mygdx.screen.gobblet.a.b bVarB = GobbletScreen.this.E.b(GobbletScreen.this.H0());
            if (bVarB == null) {
                return;
            }
            GobbletScreen.this.Y0(bVarB.f61202a);
            GobbletScreen.this.Z0(bVarB.f61203b);
        }
    }

    public GobbletScreen(com.mygdx.b bVar) {
        super(bVar);
        this.B = new com.badlogic.gdx.utils.b<>();
        this.C = new com.badlogic.gdx.utils.b<>();
        this.D = new com.badlogic.gdx.utils.b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c1() {
        if (this.E == null) {
            this.E = new com.mygdx.screen.gobblet.a(this.B, this.C, this.D);
        }
        this.F = null;
        com.badlogic.gdx.utils.b.C0105b<b8.b> it = this.B.iterator();
        while (it.hasNext()) {
            it.next().f27795b = null;
        }
        a1(this.C, this.f61186z);
        a1(this.D, this.A);
        this.f60777v.G(false);
        this.f60778w.G(false);
        N0();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
        this.f60784c.getRoot().addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new d())));
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        this.f61185y.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void N0() {
        this.f61186z.setTouchable(this.f60779x == 0 ? Touchable.enabled : Touchable.disabled);
        this.A.setTouchable(this.f60779x == 1 ? Touchable.enabled : Touchable.disabled);
        super.N0();
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final Group U0(int i10, com.badlogic.gdx.utils.b<b8.a> bVar, float f10, float f11) {
        Group group = new Group();
        group.setSize(500.0f, 100.0f);
        group.setPosition(f10, f11);
        for (float[] fArr : G) {
            b8.a aVar = new b8.a(this, i10, (int) fArr[2]);
            aVar.setPosition(fArr[0] - (aVar.getWidth() / 2.0f), fArr[1]);
            bVar.a(aVar);
            group.addActor(aVar);
        }
        this.f61185y.addActor(group);
        return group;
    }

    public final void V0(int i10) {
        M0(false);
        I0();
        this.f60784c.getRoot().addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(i10))));
    }

    public final void W0(b8.a aVar, b8.b bVar) {
        float f10;
        aVar.o(false);
        Touchable touchable = Touchable.disabled;
        aVar.setTouchable(touchable);
        aVar.getParent().setTouchable(touchable);
        q7.d.i().s("menu/sound/obj/drop_ball.mp3").play();
        Vector2 vector2LocalToActorCoordinates = aVar.getParent().localToActorCoordinates(this.f61185y, new Vector2(aVar.getX(), aVar.getY()));
        this.f61185y.addActor(aVar);
        aVar.setPosition(vector2LocalToActorCoordinates.f33321x, vector2LocalToActorCoordinates.f33322y);
        int i10 = aVar.f27789b;
        if (i10 == 0) {
            f10 = 20.0f;
        } else {
            f10 = i10 == 1 ? 40.0f : 80.0f;
        }
        aVar.addAction(Actions.sequence(Actions.moveTo((bVar.getX() + 128.0f) - (aVar.getWidth() / 2.0f), (bVar.getY() + 128.0f) - f10, 0.4f), Actions.run(new a(aVar))));
    }

    public final void X0(b8.a aVar) {
        int i10 = aVar.f27788a;
        int[] iArrC = this.E.c(i10);
        if (iArrC == null) {
            if (this.E.d(i10 == 1 ? 2 : 1)) {
                V0(0);
                return;
            } else {
                K0();
                return;
            }
        }
        q7.d.i().s("menu/sound/obj/completed.mp3").play();
        (i10 == 1 ? this.f60777v : this.f60778w).o();
        for (int i11 = 0; i11 < iArrC.length; i11++) {
            b8.a aVar2 = this.B.get(iArrC[i11]).f27795b;
            aVar2.addAction(Actions.sequence(Actions.delay((i11 * 0.2f) + 0.2f), Actions.run(new b(aVar2))));
        }
        V0(i10);
    }

    public void Y0(b8.a aVar) {
        b8.a aVar2 = this.F;
        if (aVar2 != null) {
            aVar2.o(false);
        }
        aVar.o(true);
        this.F = aVar;
    }

    public void Z0(b8.b bVar) {
        if (this.E.e(this.F, bVar)) {
            b8.a aVar = this.F;
            this.F = null;
            this.E.i(aVar, bVar);
            W0(aVar, bVar);
        }
    }

    public final void a1(com.badlogic.gdx.utils.b<b8.a> bVar, Group group) {
        for (int i10 = 0; i10 < bVar.f33589b; i10++) {
            b8.a aVar = bVar.get(i10);
            aVar.clearActions();
            aVar.remove();
            group.addActor(aVar);
            float[] fArr = G[i10];
            aVar.setPosition(fArr[0] - (aVar.getWidth() / 2.0f), fArr[1]);
            aVar.setTouchable(Touchable.enabled);
            aVar.o(false);
            aVar.f27790c = null;
        }
    }

    public final void b1(o7.d dVar) {
        dVar.setOrigin(dVar.getWidth() / 2.0f, 0.0f);
        dVar.setScale(0.8f);
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        c1();
        super.h0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "gobblet", 3).show(this.f60784c);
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
        this.f61185y = group;
        group.setSize(1000.0f, 1000.0f);
        this.f61185y.setPosition(fI / 2.0f, (fH / 2.0f) + 50.0f, 1);
        Group group2 = this.f61185y;
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        this.f60784c.addActor(this.f61185y);
        Image image = new Image(q7.d.i().p("games/gobblet/atlas0/tttboard.png"));
        image.setPosition(500.0f, 500.0f, 1);
        image.setTouchable(touchable);
        this.f61185y.addActor(image);
        for (int i10 = 0; i10 < 3; i10++) {
            for (int i11 = 0; i11 < 3; i11++) {
                b8.b bVar = new b8.b(this, (i10 * 3) + i11);
                bVar.setPosition((i11 * 286.0f) + 86.0f, (914.0f - ((i10 + 1) * 256.0f)) - (i10 * 20.0f));
                this.B.a(bVar);
                this.f61185y.addActor(bVar);
            }
        }
        this.f61186z = U0(1, this.C, 0.0f, -300.0f);
        this.A = U0(2, this.D, 0.0f, 1000.0f);
        o7.d dVar = new o7.d(1, "games/gobblet/atlas0/blue90.png", 0.4f, f9.c.b("player") + " 1");
        this.f60777v = dVar;
        dVar.setPosition(1000.0f, -300.0f, 20);
        b1(this.f60777v);
        this.f61185y.addActor(this.f60777v);
        o7.d dVar2 = new o7.d(2, "games/gobblet/atlas0/red90.png", 0.4f, L0());
        this.f60778w = dVar2;
        dVar2.setPosition(1000.0f, 1050.0f, 20);
        b1(this.f60778w);
        this.f61185y.addActor(this.f60778w);
    }
}
