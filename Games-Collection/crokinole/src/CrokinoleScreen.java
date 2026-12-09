package com.mygdx.screen.crokinole;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.mygdx.screen.TurnGameScreen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CrokinoleScreen extends TurnGameScreen {
    public static final float[][] K = {new float[]{479.0f, 425.0f}, new float[]{606.0f, 427.0f}, new float[]{695.0f, 517.0f}, new float[]{694.0f, 644.0f}, new float[]{603.0f, 734.0f}, new float[]{476.0f, 733.0f}, new float[]{388.0f, 642.0f}, new float[]{389.0f, 515.0f}};
    public static final float[] L = {-210.0f, 1182.0f};
    public final List<List<com.mygdx.screen.crokinole.a>> A;
    public final List<List<com.mygdx.screen.crokinole.a>> B;
    public final Group[] C;
    public final Image[] D;
    public final float[] E;
    public final int[] F;
    public com.mygdx.screen.crokinole.a G;
    public int H;
    public boolean I;
    public com.mygdx.screen.crokinole.a J;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61121y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public World f61122z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61123a;

        /* JADX INFO: renamed from: com.mygdx.screen.crokinole.CrokinoleScreen$a$a, reason: collision with other inner class name */
        public class RunnableC1469a implements Runnable {
            public RunnableC1469a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                CrokinoleScreen.this.q0();
                CrokinoleScreen.this.o1();
            }
        }

        public a(int i10) {
            this.f61123a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string;
            if (this.f61123a == 0) {
                string = null;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("menu/atlas0/new0/");
                sb.append(this.f61123a == 1 ? "checker_white.png" : "checker_black.png");
                string = sb.toString();
            }
            CrokinoleScreen.this.D0(this.f61123a, string, 0.6f, new RunnableC1469a());
        }
    }

    public class b extends Action {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            CrokinoleScreen.this.p1(f10);
            return false;
        }
    }

    public class c implements m3.b {
        public c() {
        }

        @Override // m3.b
        public void a(Contact contact, Manifold manifold) {
        }

        @Override // m3.b
        public void b(Contact contact) {
        }

        @Override // m3.b
        public void c(Contact contact, ContactImpulse contactImpulse) {
            float[] fArrA = contactImpulse.a();
            float f10 = 0.0f;
            for (float f11 : fArrA) {
                f10 += f11;
            }
            if (f10 > 1.0f) {
                q7.d.i().s("games/crokinole/sound/drop1.mp3").play();
            }
        }

        @Override // m3.b
        public void d(Contact contact) {
        }
    }

    public class d implements com.mygdx.screen.crokinole.a.b {
        public d() {
        }

        @Override // com.mygdx.screen.crokinole.a.b
        public void a(com.mygdx.screen.crokinole.a aVar, Vector2 vector2) {
            CrokinoleScreen.this.n1(aVar, vector2);
        }
    }

    public class e extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61129a;

        public e(int i10) {
            this.f61129a = i10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            CrokinoleScreen.this.m1(this.f61129a, f10);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (i10 != 0) {
                return;
            }
            CrokinoleScreen.this.m1(this.f61129a, f10);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.crokinole.a f61131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61132b;

        public f(com.mygdx.screen.crokinole.a aVar, int i10) {
            this.f61131a = aVar;
            this.f61132b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61131a.K();
            CrokinoleScreen.this.C[this.f61132b].setVisible(true);
            CrokinoleScreen.this.C[this.f61132b].toFront();
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.crokinole.a f61134a;

        public g(com.mygdx.screen.crokinole.a aVar) {
            this.f61134a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61134a.setVisible(false);
        }
    }

    public class h extends TemporalAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o7.d f61136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f61138c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f10, o7.d dVar, int i10, int i11) {
            super(f10);
            this.f61136a = dVar;
            this.f61137b = i10;
            this.f61138c = i11;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
        public void update(float f10) {
            o7.d dVar = this.f61136a;
            int i10 = this.f61137b;
            dVar.F(i10 + ((int) ((this.f61138c - i10) * f10)));
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.crokinole.a f61140a;

        public i(com.mygdx.screen.crokinole.a aVar) {
            this.f61140a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mygdx.screen.crokinole.a aVar = this.f61140a;
            if (aVar.f61155m <= 0) {
                CrokinoleScreen crokinoleScreen = CrokinoleScreen.this;
                crokinoleScreen.Y0(aVar, crokinoleScreen.l1(aVar));
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrokinoleScreen.this.i1();
        }
    }

    public CrokinoleScreen(com.mygdx.b bVar) {
        super(bVar);
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new Group[2];
        this.D = new Image[2];
        this.E = new float[]{0.5f, 0.5f};
        this.F = new int[2];
        m3.a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1() {
        int[] iArr = this.F;
        int i10 = iArr[0];
        int i11 = iArr[1];
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new a(i10 != i11 ? i10 <= i11 ? 2 : 1 : 0))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o1() {
        this.I = false;
        this.G = null;
        this.J = null;
        for (int i10 = 0; i10 < 2; i10++) {
            this.F[i10] = 0;
            this.C[i10].setVisible(false);
            this.E[i10] = 0.5f;
            this.D[i10].setPosition(225.0f, 25.0f, 1);
            this.B.get(i10).clear();
            this.B.get(i10).addAll(this.A.get(i10));
            Iterator<com.mygdx.screen.crokinole.a> it = this.A.get(i10).iterator();
            while (it.hasNext()) {
                it.next().reset();
            }
        }
        this.f60777v.F(0);
        this.f60778w.F(0);
        this.f60777v.G(false);
        this.f60778w.G(false);
        int i11 = this.H + 1;
        this.H = i11;
        this.f60779x = i11 % 2 == 0 ? 1 : 0;
        N0();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void K0() {
        this.G = null;
        if (this.B.get(0).isEmpty() && this.B.get(1).isEmpty()) {
            j1();
            return;
        }
        G0().G(false);
        this.f60779x = (this.f60779x + 1) % 2;
        N0();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        this.f61121y.setTouchable(z10 ? Touchable.childrenOnly : Touchable.disabled);
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void N0() {
        int i10 = this.f60779x;
        G0().G(true);
        com.mygdx.screen.crokinole.a aVarRemove = this.B.get(i10).remove(0);
        this.J = aVarRemove;
        aVarRemove.toFront();
        float f10 = (this.E[i10] * 750.0f) + 150.0f;
        float f11 = f10 - 538.0f;
        float fSqrt = (float) Math.sqrt(Math.max(0.0f, 270400.0f - (f11 * f11)));
        com.mygdx.screen.crokinole.a aVar = this.J;
        if (i10 == 0) {
            fSqrt = -fSqrt;
        }
        aVar.addAction(Actions.sequence(Actions.moveToAligned(f10, fSqrt + 582.0f, 1, 0.4f), Actions.run(new f(aVar, i10))));
    }

    @Override // com.mygdx.screen.a
    public void U() {
        World world = this.f61122z;
        if (world != null) {
            world.dispose();
            this.f61122z = null;
        }
    }

    public final void Y0(com.mygdx.screen.crokinole.a aVar, int i10) {
        if (i10 <= 0) {
            return;
        }
        aVar.L();
        aVar.setRotation(0.0f);
        aVar.O(i10);
        int i11 = aVar.f61144b;
        int[] iArr = this.F;
        int i12 = iArr[i11];
        int i13 = i10 + i12;
        iArr[i11] = i13;
        Z0(i11 == 0 ? this.f60777v : this.f60778w, i12, i13);
    }

    public final void Z0(o7.d dVar, int i10, int i11) {
        dVar.addAction(new h(1.0f, dVar, i10, i11));
    }

    public final void a1() {
        this.f61122z = new World(new Vector2(0.0f, 0.0f), true);
        for (float[] fArr : K) {
            Body bodyD = this.f61122z.d(new BodyDef());
            CircleShape circleShape = new CircleShape();
            circleShape.d(0.1f);
            circleShape.o(new Vector2(fArr[0] / 100.0f, fArr[1] / 100.0f));
            m3.d dVar = new m3.d();
            dVar.f68076a = circleShape;
            dVar.f68077b = 1.0f;
            dVar.f68078c = 0.5f;
            bodyD.c(dVar);
            circleShape.dispose();
        }
        this.f61122z.J(new c());
    }

    public final void b1() {
        d dVar = new d();
        int i10 = 0;
        while (i10 < 2) {
            String str = i10 == 0 ? "checker_white.png" : "checker_black.png";
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < 8; i11++) {
                com.mygdx.screen.crokinole.a aVar = new com.mygdx.screen.crokinole.a(i10, str, d1(), dVar);
                float f10 = ((i11 % 4) * 70.0f) + 171.0f;
                aVar.f61145c = f10;
                float f11 = L[i10] + 150.0f + (i11 / 4 == 0 ? 30.0f : -30.0f);
                aVar.f61146d = f11;
                aVar.setPosition(f10, f11, 1);
                this.f61121y.addActor(aVar);
                arrayList.add(aVar);
            }
            this.A.add(arrayList);
            this.B.add(new ArrayList());
            c1(i10);
            i10++;
        }
        o7.d dVar2 = new o7.d(1, "menu/atlas0/new0/checker_white.png", 0.6f, f9.c.b("player") + " 1");
        this.f60777v = dVar2;
        float x10 = this.f61121y.getX() + 1051.0f;
        float y10 = this.f61121y.getY();
        float[] fArr = L;
        dVar2.setPosition(x10, y10 + fArr[0] + 150.0f, 16);
        this.f60784c.addActor(this.f60777v);
        o7.d dVar3 = new o7.d(2, "menu/atlas0/new0/checker_black.png", 0.6f, f9.c.b("player") + " 2");
        this.f60778w = dVar3;
        dVar3.setPosition(this.f61121y.getX() + 1051.0f, this.f61121y.getY() + fArr[1] + 150.0f, 16);
        this.f60784c.addActor(this.f60778w);
    }

    public final void c1(int i10) {
        Group group = new Group();
        group.setSize(450.0f, 50.0f);
        group.setPosition(551.0f, L[i10], 4);
        group.setVisible(false);
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_dropmenu.png"));
        image.setSize(50.0f, 450.0f);
        image.setOrigin(1);
        image.setRotation(90.0f);
        image.setPosition(225.0f, 25.0f, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group.addActor(image);
        Image image2 = new Image(q7.d.i().p(i10 == 0 ? "menu/atlas0/new0/checker_white.png" : "menu/atlas0/new0/checker_black.png"));
        image2.setOrigin(1);
        image2.setScale(0.8f);
        image2.setPosition(225.0f, 25.0f, 1);
        image2.setTouchable(touchable);
        group.addActor(image2);
        group.addListener(new e(i10));
        this.f61121y.addActor(group);
        this.C[i10] = group;
        this.D[i10] = image2;
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final Body d1() {
        BodyDef bodyDef = new BodyDef();
        bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
        bodyDef.f33434f = 2.0f;
        bodyDef.f33435g = 2.0f;
        bodyDef.f33440l = false;
        Body bodyD = this.f61122z.d(bodyDef);
        CircleShape circleShape = new CircleShape();
        circleShape.d(0.3f);
        m3.d dVar = new m3.d();
        dVar.f68076a = circleShape;
        dVar.f68077b = 10.0f;
        dVar.f68078c = 1.0f;
        dVar.f68079d = 1.0f;
        bodyD.c(dVar);
        circleShape.dispose();
        return bodyD;
    }

    public final com.mygdx.screen.crokinole.a e1(int i10) {
        com.mygdx.screen.crokinole.a aVar = this.J;
        if (aVar == null || aVar.f61144b != i10) {
            return null;
        }
        return aVar;
    }

    public final float f1(com.mygdx.screen.crokinole.a aVar) {
        float x10 = aVar.getX(1) - 538.0f;
        float y10 = aVar.getY(1) - 582.0f;
        return (float) Math.sqrt((x10 * x10) + (y10 * y10));
    }

    public final void g1(com.mygdx.screen.crokinole.a aVar) {
        aVar.L();
        q7.d.i().s("games/crokinole/sound/drop2.mp3").play();
        aVar.addAction(Actions.sequence(Actions.moveToAligned(535.0f, 580.0f, 1, 0.4f, com.badlogic.gdx.math.d.R), Actions.delay(0.6f), Actions.run(new g(aVar))));
        Y0(aVar, 20);
        K0();
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        o1();
    }

    public final void h1(com.mygdx.screen.crokinole.a aVar) {
        Vector2 vector2M166setLength = new Vector2(aVar.f61143a.g()).m166setLength(50.0f);
        aVar.L();
        q7.d.i().s("games/crokinole/sound/drop2.mp3").play();
        aVar.addAction(Actions.moveToAligned(aVar.getX(1) + vector2M166setLength.f33321x, aVar.getY(1) + vector2M166setLength.f33322y, 1, 0.4f, com.badlogic.gdx.math.d.R));
        K0();
    }

    public final void j1() {
        this.I = true;
        this.f60777v.G(false);
        this.f60778w.G(false);
        for (int i10 = 0; i10 < 2; i10++) {
            List<com.mygdx.screen.crokinole.a> list = this.A.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                this.f61121y.addAction(Actions.sequence(Actions.delay(i11 * 0.2f), Actions.run(new i(list.get(i11)))));
            }
        }
        this.f61121y.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new j())));
    }

    public final void k1(com.mygdx.screen.crokinole.a aVar, int i10) {
        float f10 = (this.E[i10] * 750.0f) + 150.0f;
        float f11 = f10 - 538.0f;
        float fSqrt = (float) Math.sqrt(Math.max(0.0f, 270400.0f - (f11 * f11)));
        if (i10 == 0) {
            fSqrt = -fSqrt;
        }
        aVar.setPosition(f10, fSqrt + 582.0f, 1);
    }

    public final int l1(com.mygdx.screen.crokinole.a aVar) {
        float fF1 = f1(aVar);
        if (fF1 <= 169.03f) {
            return 15;
        }
        if (fF1 <= 336.29f) {
            return 10;
        }
        return fF1 <= 503.25f ? 5 : 0;
    }

    public final void m1(int i10, float f10) {
        float fMax = Math.max(0.0f, Math.min(450.0f, f10));
        this.D[i10].setPosition(fMax, 25.0f, 1);
        this.E[i10] = fMax / 450.0f;
        com.mygdx.screen.crokinole.a aVarE1 = this.G == null ? e1(i10) : null;
        if (aVarE1 != null) {
            k1(aVarE1, i10);
        }
    }

    public final void n1(com.mygdx.screen.crokinole.a aVar, Vector2 vector2) {
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        aVar.N(vector2, 100.0f);
        this.G = aVar;
        this.J = null;
        this.C[this.f60779x].setVisible(false);
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "crokinole", 4).show(this.f60784c);
    }

    public final void p1(float f10) {
        com.mygdx.screen.crokinole.a aVar;
        World world = this.f61122z;
        if (world == null) {
            return;
        }
        world.K(Math.min(f10, 0.033333335f), 8, 3);
        for (int i10 = 0; i10 < 2; i10++) {
            Iterator<com.mygdx.screen.crokinole.a> it = this.A.get(i10).iterator();
            while (it.hasNext()) {
                it.next().P(100.0f);
            }
        }
        if (this.I || (aVar = this.G) == null) {
            return;
        }
        float fF1 = f1(aVar);
        if (fF1 > 540.0f) {
            h1(aVar);
            return;
        }
        if (fF1 <= 32.89f && aVar.f61143a.g().len() <= 3.0f) {
            g1(aVar);
        } else {
            if (aVar.f61143a.l()) {
                return;
            }
            K0();
        }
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
        this.f61121y = group;
        group.setSize(1075.0f, 1132.0f);
        this.f61121y.setTransform(false);
        this.f61121y.setPosition(fI / 2.0f, (fH / 2.0f) - 50.0f, 1);
        this.f60784c.addActor(this.f61121y);
        Image image = new Image(q7.d.i().p("games/crokinole/atlas0/board.png"));
        image.setTouchable(Touchable.disabled);
        this.f61121y.addActor(image);
        a1();
        b1();
        this.f61121y.addAction(new b());
    }
}
