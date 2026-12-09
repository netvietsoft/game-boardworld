package com.mygdx.screen.battleship;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BattleShipScreen extends BaseGameScreen {
    public Image A;
    public g B;
    public g C;
    public int D;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f60959v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public com.badlogic.gdx.graphics.g2d.f f60960w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public u7.b f60961x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public u7.b f60962y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Label f60963z;

    public class a extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u7.b f60964a;

        public a(u7.b bVar) {
            this.f60964a = bVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            return i10 == 0;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return;
            }
            int iJ = this.f60964a.J(f10);
            int iK = this.f60964a.K(f11);
            g gVar = this.f60964a == BattleShipScreen.this.f60961x ? BattleShipScreen.this.B : BattleShipScreen.this.C;
            if (gVar == null || !gVar.f60981a.g(iJ, iK)) {
                return;
            }
            gVar.b(new GridPoint2(iJ, iK));
        }
    }

    public class b implements f9.a<com.mygdx.screen.battleship.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f60966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f60967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f60968c;

        public class a implements f9.a<com.mygdx.screen.battleship.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.mygdx.screen.battleship.a f60970a;

            public a(com.mygdx.screen.battleship.a aVar) {
                this.f60970a = aVar;
            }

            @Override // f9.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(com.mygdx.screen.battleship.a aVar) {
                BattleShipScreen.this.c1(this.f60970a, aVar, false);
            }
        }

        public b(boolean z10, float f10, float f11) {
            this.f60966a = z10;
            this.f60967b = f10;
            this.f60968c = f11;
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(com.mygdx.screen.battleship.a aVar) {
            if (this.f60966a) {
                com.mygdx.screen.battleship.a aVar2 = new com.mygdx.screen.battleship.a();
                aVar2.c();
                BattleShipScreen.this.c1(aVar, aVar2, true);
                return;
            }
            BattleShipScreen.this.a1(new com.mygdx.screen.battleship.b(this.f60967b, this.f60968c, f9.c.b("player") + " 2", new a(aVar)));
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f60972a;

        public c(g gVar) {
            this.f60972a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            BattleShipScreen.this.V0(this.f60972a);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f60974a;

        public d(g gVar) {
            this.f60974a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f60974a.f60982b.setTouchable(Touchable.enabled);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f60976a;

        public e(g gVar) {
            this.f60976a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            GridPoint2 gridPoint2D = this.f60976a.d();
            if (gridPoint2D != null) {
                this.f60976a.b(gridPoint2D);
            }
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f60978a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BattleShipScreen.this.q0();
                BattleShipScreen.this.b1();
            }
        }

        public f(int i10) {
            this.f60978a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BattleShipScreen.this.z0();
            new u7.a(BattleShipScreen.this.f60783b.i(), BattleShipScreen.this.f60783b.h(), BattleShipScreen.this.f60782a, this.f60978a, new a()).show(BattleShipScreen.this.f60784c);
        }
    }

    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.mygdx.screen.battleship.a f60981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u7.b f60982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f60983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<GridPoint2> f60984d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<GridPoint2> f60985e = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<com.mygdx.screen.battleship.c> f60986f = new ArrayList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final com.mygdx.screen.battleship.c[] f60987g = new com.mygdx.screen.battleship.c[u7.b.f71534d.length];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Runnable f60988h;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BattleShipScreen.this.Z0();
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ g f60991a;

            public b(g gVar) {
                this.f60991a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                BattleShipScreen.this.d1(this.f60991a);
            }
        }

        public class c implements com.mygdx.screen.battleship.c.b {
            public c() {
            }

            @Override // com.mygdx.screen.battleship.c.b
            public boolean a(int i10, int i11) {
                if (!g.this.f60981a.g(i10, i11)) {
                    return false;
                }
                GridPoint2 gridPoint2 = new GridPoint2(i10, i11);
                if (!g.this.f60984d.contains(gridPoint2)) {
                    return false;
                }
                g.this.f60984d.remove(gridPoint2);
                g.this.f60982b.F(i10, i11);
                return false;
            }
        }

        public g(com.mygdx.screen.battleship.a aVar, u7.b bVar, boolean z10) {
            this.f60981a = aVar;
            this.f60982b = bVar;
            this.f60983c = z10;
            ArrayList arrayList = new ArrayList(aVar.f60995b);
            int i10 = 0;
            while (true) {
                int[] iArr = u7.b.f71534d;
                if (i10 >= iArr.length) {
                    break;
                }
                this.f60987g[i10] = i(arrayList, iArr[i10]);
                bVar.H(bVar.f71536b[i10], this.f60987g[i10]);
                i10++;
            }
            for (int i11 = 0; i11 < 10; i11++) {
                for (int i12 = 0; i12 < 10; i12++) {
                    this.f60984d.add(new GridPoint2(i11, i12));
                }
            }
        }

        public final List<GridPoint2> a(GridPoint2 gridPoint2) {
            ArrayList arrayList = new ArrayList(Arrays.asList(new GridPoint2(gridPoint2.f33309x, gridPoint2.f33310y + 1), new GridPoint2(gridPoint2.f33309x, gridPoint2.f33310y - 1), new GridPoint2(gridPoint2.f33309x + 1, gridPoint2.f33310y), new GridPoint2(gridPoint2.f33309x - 1, gridPoint2.f33310y)));
            Collections.shuffle(arrayList);
            return arrayList;
        }

        public void b(GridPoint2 gridPoint2) {
            if (this.f60984d.contains(gridPoint2)) {
                this.f60984d.remove(gridPoint2);
                this.f60982b.setTouchable(Touchable.disabled);
                com.mygdx.screen.battleship.c cVarF = this.f60981a.f(gridPoint2.f33309x, gridPoint2.f33310y);
                if (cVarF != null) {
                    e(cVarF, gridPoint2);
                } else {
                    this.f60982b.F(gridPoint2.f33309x, gridPoint2.f33310y);
                    BattleShipScreen.this.f60784c.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new a())));
                }
            }
        }

        public final List<GridPoint2> c() {
            GridPoint2 gridPoint2;
            GridPoint2 gridPoint3;
            int iMin = 10;
            int iMax = 0;
            int iMax2 = 0;
            int iMin2 = 10;
            for (int i10 = 0; i10 < this.f60985e.size(); i10++) {
                GridPoint2 gridPoint4 = this.f60985e.get(i10);
                iMin = Math.min(gridPoint4.f33309x, iMin);
                iMin2 = Math.min(gridPoint4.f33310y, iMin2);
                iMax = Math.max(gridPoint4.f33309x, iMax);
                iMax2 = Math.max(gridPoint4.f33310y, iMax2);
            }
            if (iMin == iMax) {
                gridPoint2 = new GridPoint2(iMin, iMin2 - 1);
                gridPoint3 = new GridPoint2(iMax, iMax2 + 1);
            } else {
                gridPoint2 = new GridPoint2(iMin - 1, iMin2);
                gridPoint3 = new GridPoint2(iMax + 1, iMax2);
            }
            ArrayList arrayList = new ArrayList(Arrays.asList(gridPoint2, gridPoint3));
            Collections.shuffle(arrayList);
            return arrayList;
        }

        public GridPoint2 d() {
            if (this.f60985e.size() > 0) {
                return f();
            }
            List<GridPoint2> list = this.f60984d;
            return list.get(com.badlogic.gdx.math.f.u(0, list.size() - 1));
        }

        public final void e(com.mygdx.screen.battleship.c cVar, GridPoint2 gridPoint2) {
            this.f60985e.add(gridPoint2);
            List<GridPoint2> listC = cVar.c();
            if (this.f60985e.containsAll(listC)) {
                h(cVar);
                this.f60985e.removeAll(listC);
            }
            this.f60982b.G(gridPoint2.f33309x, gridPoint2.f33310y);
            if (this.f60986f.size() >= u7.b.f71534d.length) {
                BattleShipScreen.this.f60784c.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new b(this))));
            } else {
                this.f60988h.run();
            }
        }

        public final GridPoint2 f() {
            List<GridPoint2> listA = this.f60985e.size() == 1 ? a(this.f60985e.get(0)) : c();
            for (int i10 = 0; i10 < listA.size(); i10++) {
                if (this.f60984d.contains(listA.get(i10))) {
                    return listA.get(i10);
                }
            }
            return null;
        }

        public void g() {
            for (Image image : this.f60982b.f71536b) {
                image.setVisible(true);
            }
        }

        public final void h(com.mygdx.screen.battleship.c cVar) {
            cVar.a(new c());
            int i10 = 0;
            while (true) {
                com.mygdx.screen.battleship.c[] cVarArr = this.f60987g;
                if (i10 >= cVarArr.length) {
                    this.f60986f.add(cVar);
                    return;
                } else {
                    if (cVarArr[i10] == cVar) {
                        this.f60982b.f71536b[i10].setVisible(true);
                    }
                    i10++;
                }
            }
        }

        public final com.mygdx.screen.battleship.c i(List<com.mygdx.screen.battleship.c> list, int i10) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (list.get(i11).f61021a == i10) {
                    return list.remove(i11);
                }
            }
            return null;
        }
    }

    public BattleShipScreen(com.mygdx.b bVar) {
        super(bVar);
        this.D = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z0() {
        int i10 = this.D + 1;
        this.D = i10;
        if (i10 > 2) {
            this.D = 1;
        }
        Y0();
    }

    @Override // com.mygdx.screen.a
    public void U() {
        com.badlogic.gdx.graphics.g2d.f fVar = this.f60960w;
        if (fVar != null) {
            fVar.dispose();
            this.f60960w = null;
        }
    }

    public final void V0(g gVar) {
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new e(gVar))));
    }

    public final u7.b W0(float f10) {
        u7.b bVar = new u7.b(this.f60960w);
        bVar.setPosition(f10, 95.0f);
        bVar.setTouchable(Touchable.disabled);
        bVar.addListener(new a(bVar));
        this.f60959v.addActor(bVar);
        return bVar;
    }

    public final Label X0(String str, float f10) {
        Label label = new Label(str, new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setPosition(f10, 875.0f);
        label.setTouchable(Touchable.disabled);
        return label;
    }

    public final void Y0() {
        this.A.addAction(Actions.scaleTo(this.D == 1 ? 1.0f : -1.0f, 1.0f, 0.4f));
        int i10 = this.D;
        g gVar = i10 == 1 ? this.B : this.C;
        g gVar2 = i10 == 1 ? this.C : this.B;
        if (gVar.f60983c) {
            gVar2.f60988h = new c(gVar2);
            V0(gVar2);
        } else {
            gVar2.f60982b.setTouchable(Touchable.enabled);
            gVar2.f60988h = new d(gVar2);
        }
    }

    public final void a1(com.mygdx.screen.battleship.b bVar) {
        this.f60784c.getRoot().addActorAfter(this.f60959v, bVar);
    }

    public final void b1() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        a1(new com.mygdx.screen.battleship.b(fI, fH, f9.c.b("player") + " 1", new b("bot".equals(Y()), fI, fH)));
    }

    public final void c1(com.mygdx.screen.battleship.a aVar, com.mygdx.screen.battleship.a aVar2, boolean z10) {
        this.f60961x.I();
        this.f60962y.I();
        this.B = new g(aVar, this.f60961x, false);
        this.C = new g(aVar2, this.f60962y, z10);
        Label label = this.f60963z;
        StringBuilder sb = new StringBuilder();
        sb.append(f9.c.b(z10 ? "bot" : "player"));
        sb.append(z10 ? "" : " 2");
        label.setText(sb.toString());
        if (z10) {
            this.B.g();
        }
        Y0();
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final void d1(g gVar) {
        int i10 = gVar == this.B ? 2 : 1;
        u7.b bVar = this.f60961x;
        Touchable touchable = Touchable.disabled;
        bVar.setTouchable(touchable);
        this.f60962y.setTouchable(touchable);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f(i10))));
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "battleship", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() throws Throwable {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        com.badlogic.gdx.graphics.g2d.f fVar = new com.badlogic.gdx.graphics.g2d.f();
        this.f60960w = fVar;
        fVar.J(q7.g.a("games/battleship/particle/ship_ex.p"), q7.g.a("games/battleship/particle"));
        Group group = new Group();
        this.f60959v = group;
        group.setSize(1756.0f, 1019.0f);
        this.f60959v.setRotation(-90.0f);
        this.f60959v.setPosition((fI / 2.0f) - 509.5f, (fH / 2.0f) + 878.0f);
        this.f60784c.addActor(this.f60959v);
        Image image = new Image(q7.d.i().p("games/battleship/texture/board.png"));
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        this.f60959v.addActor(image);
        this.f60961x = W0(88.0f);
        this.f60962y = W0(938.0f);
        this.f60959v.addActor(X0(f9.c.b("player") + " 1", 88.0f));
        Label labelX0 = X0(f9.c.b("player") + " 2", 938.0f);
        this.f60963z = labelX0;
        this.f60959v.addActor(labelX0);
        Image image2 = new Image(q7.d.i().p("menu/atlas0/ui/ui_sidescroll.png"));
        this.A = image2;
        image2.setOrigin(1);
        this.A.setPosition(878.0f, 509.5f, 1);
        this.A.setTouchable(touchable);
        this.f60959v.addActor(this.A);
        b1();
    }
}
