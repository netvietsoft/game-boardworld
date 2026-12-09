package com.mygdx.screen.carrom;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.ChainShape;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mygdx.screen.BaseGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class CarromScreen extends BaseGameScreen {
    public static final float[] L = {51.0f, 162.0f, 51.0f, 1005.0f, 61.0f, 1032.0f, 83.0f, 1055.0f, 116.0f, 1067.0f, 966.0f, 1067.0f, 999.0f, 1053.0f, 1020.0f, 1028.0f, 1027.0f, 1000.0f, 1027.0f, 163.0f, 1018.0f, 133.0f, 994.0f, 109.0f, 963.0f, 98.0f, 112.0f, 98.0f, 81.0f, 111.0f, 61.0f, 133.0f};
    public static final float[][] M = {new float[]{113.0f, 159.0f}, new float[]{117.0f, 1008.0f}, new float[]{969.0f, 1006.0f}, new float[]{965.0f, 157.0f}};
    public static final float[][] N = {new float[]{0.0f, 60.0f}, new float[]{50.0f, 90.0f}, new float[]{50.0f, -30.0f}, new float[]{50.0f, -90.0f}, new float[]{100.0f, 0.0f}, new float[]{-50.0f, 90.0f}, new float[]{-50.0f, -30.0f}, new float[]{-50.0f, -90.0f}, new float[]{-100.0f, 0.0f}};
    public static final float[][] O = {new float[]{0.0f, -60.0f}, new float[]{0.0f, -120.0f}, new float[]{0.0f, 120.0f}, new float[]{50.0f, 30.0f}, new float[]{100.0f, 60.0f}, new float[]{100.0f, -60.0f}, new float[]{-50.0f, 30.0f}, new float[]{-100.0f, 60.0f}, new float[]{-100.0f, -60.0f}};
    public i A;
    public final com.badlogic.gdx.utils.b<w7.a> B;
    public final com.badlogic.gdx.utils.b<Object[]> C;
    public float[] D;
    public int E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public final com.badlogic.gdx.utils.b<w7.a> J;
    public final com.badlogic.gdx.utils.b<w7.a> K;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61034v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public World f61035w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public w7.a f61036x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i f61037y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public i f61038z;

    public class a extends Action {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            CarromScreen.this.k1(f10);
            return false;
        }
    }

    public class b implements m3.b {
        public b() {
        }

        @Override // m3.b
        public void a(Contact contact, Manifold manifold) {
        }

        @Override // m3.b
        public void b(Contact contact) {
        }

        @Override // m3.b
        public void c(Contact contact, ContactImpulse contactImpulse) {
        }

        @Override // m3.b
        public void d(Contact contact) {
            CarromScreen.this.b1(contact.a(), contact.b());
        }
    }

    public class c implements com.mygdx.screen.carrom.a.b {
        public c() {
        }

        @Override // com.mygdx.screen.carrom.a.b
        public void a(Vector2 vector2) {
            CarromScreen.this.i1(vector2);
        }
    }

    public class d extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f61042a;

        public d(i iVar) {
            this.f61042a = iVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            this.f61042a.d(f10);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (i10 != 0) {
                return;
            }
            this.f61042a.d(f10);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f61044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ w7.a f61045b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f61044a.f61062i.a(eVar.f61045b);
                e.this.f61044a.f();
                q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
            }
        }

        public e(i iVar, w7.a aVar) {
            this.f61044a = iVar;
            this.f61045b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Vector2 vector2P0 = CarromScreen.this.P0(this.f61044a.f61057d);
            this.f61045b.H(vector2P0.f33321x, vector2P0.f33322y, new a());
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f61048a;

        public f(i iVar) {
            this.f61048a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61048a.f61058e.setVisible(true);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61050a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                CarromScreen.this.q0();
                CarromScreen.this.j1();
            }
        }

        public g(int i10) {
            this.f61050a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            CarromScreen.this.D0(this.f61050a, null, 0.0f, new a());
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CarromScreen.this.Z0();
        }
    }

    public class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Group f61055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Image f61056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Image f61057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Image f61058e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Label f61059f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final com.mygdx.screen.carrom.a f61060g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<w7.a> f61061h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<w7.a> f61062i = new com.badlogic.gdx.utils.b<>();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<w7.a> f61063j = new com.badlogic.gdx.utils.b<>();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public w7.a f61064k;

        public i(int i10, Group group, Image image, Image image2, Image image3, Label label, com.mygdx.screen.carrom.a aVar, com.badlogic.gdx.utils.b<w7.a> bVar) {
            this.f61054a = i10;
            this.f61055b = group;
            this.f61056c = image;
            this.f61057d = image2;
            this.f61058e = image3;
            this.f61059f = label;
            this.f61060g = aVar;
            this.f61061h = bVar;
        }

        public void a() {
            com.badlogic.gdx.utils.b<w7.a> bVar = this.f61062i;
            if (bVar.f33589b <= 0) {
                return;
            }
            bVar.t(0).F();
            f();
        }

        public void b() {
            this.f61055b.setTouchable(Touchable.disabled);
            this.f61056c.setVisible(false);
        }

        public void c() {
            this.f61055b.setTouchable(Touchable.enabled);
            this.f61056c.setVisible(true);
            this.f61056c.setPosition(275.0f, 75.0f, 1);
        }

        public void d(float f10) {
            float fE = com.badlogic.gdx.math.f.e(f10, 0.0f, 550.0f);
            this.f61056c.setPosition(fE, 75.0f, 1);
            this.f61060g.T(((fE / 550.0f) * 540.0f) + 268.5f);
            com.mygdx.screen.carrom.a aVar = this.f61060g;
            aVar.U(CarromScreen.this.X0(aVar.O(), this.f61060g.P()));
        }

        public boolean e() {
            return this.f61062i.f33589b + this.f61063j.f33589b >= this.f61061h.f33589b;
        }

        public void f() {
            this.f61059f.setText(String.valueOf(this.f61062i.f33589b));
            this.f61059f.pack();
            this.f61059f.setPosition(100.0f, 40.0f, 8);
        }

        public void g() {
            int i10 = 0;
            this.f61058e.setVisible(false);
            this.f61064k = null;
            this.f61062i.clear();
            this.f61063j.clear();
            while (true) {
                com.badlogic.gdx.utils.b<w7.a> bVar = this.f61061h;
                if (i10 >= bVar.f33589b) {
                    f();
                    return;
                } else {
                    bVar.get(i10).reset();
                    i10++;
                }
            }
        }
    }

    public CarromScreen(com.mygdx.b bVar) {
        super(bVar);
        this.B = new com.badlogic.gdx.utils.b<>();
        this.C = new com.badlogic.gdx.utils.b<>();
        this.J = new com.badlogic.gdx.utils.b<>();
        this.K = new com.badlogic.gdx.utils.b<>();
        m3.a.a();
    }

    private void Q0() {
        World world = new World(new Vector2(0.0f, 0.0f), true);
        this.f61035w = world;
        Body bodyD = world.d(new BodyDef());
        bodyD.s("wall");
        float[] fArr = new float[L.length];
        int i10 = 0;
        while (true) {
            float[] fArr2 = L;
            if (i10 >= fArr2.length) {
                break;
            }
            fArr[i10] = fArr2[i10] / 100.0f;
            i10++;
        }
        ChainShape chainShape = new ChainShape();
        chainShape.F(fArr);
        m3.d dVar = new m3.d();
        dVar.f68076a = chainShape;
        dVar.f68079d = 100.0f;
        dVar.f68077b = 100.0f;
        dVar.f68078c = 1.0f;
        bodyD.c(dVar);
        chainShape.dispose();
        for (float[] fArr3 : M) {
            Body bodyD2 = this.f61035w.d(new BodyDef());
            bodyD2.s(fArr3);
            CircleShape circleShape = new CircleShape();
            circleShape.d(0.2f);
            circleShape.o(new Vector2(fArr3[0] / 100.0f, fArr3[1] / 100.0f));
            m3.d dVar2 = new m3.d();
            dVar2.f68076a = circleShape;
            dVar2.f68080e = true;
            bodyD2.c(dVar2);
            circleShape.dispose();
        }
        this.f61035w.J(new b());
    }

    private void R0() {
        CarromScreen carromScreen = this;
        carromScreen.f61036x = Y0("queen.png", 0, 538.5f, 546.5f, false);
        for (float[] fArr : N) {
            carromScreen.J.a(carromScreen.Y0("black.png", 1, 538.5f + fArr[0], 546.5f + fArr[1], true));
        }
        float[][] fArr2 = O;
        int length = fArr2.length;
        int i10 = 0;
        while (i10 < length) {
            float[] fArr3 = fArr2[i10];
            carromScreen.K.a(carromScreen.Y0("white.png", 2, 538.5f + fArr3[0], 546.5f + fArr3[1], true));
            i10++;
            carromScreen = this;
        }
    }

    private void a1() {
        i iVar = this.A;
        i iVar2 = this.f61037y;
        if (iVar == iVar2) {
            iVar2 = this.f61038z;
        }
        m1(iVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1(Vector2 vector2) {
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        Body body = this.A.f61060g.f61066a;
        body.a((vector2.f33321x * 6.0f) / 60.0f, (vector2.f33322y * 6.0f) / 60.0f, body.j().f33321x, this.A.f61060g.f61066a.j().f33322y, true);
        this.A.b();
        this.I = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1() {
        this.E++;
        this.G = false;
        this.F = false;
        this.H = false;
        this.I = false;
        this.B.clear();
        this.C.clear();
        this.f61036x.reset();
        this.f61037y.g();
        this.f61038z.g();
        this.f61037y.f61060g.S();
        this.f61038z.f61060g.S();
        this.f61037y.b();
        this.f61038z.b();
        this.f61034v.setTouchable(Touchable.enabled);
        m1(this.E % 2 == 0 ? this.f61038z : this.f61037y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k1(float f10) {
        World world = this.f61035w;
        if (world == null) {
            return;
        }
        world.K(Math.min(f10, 0.033333335f), 6, 2);
        this.f61036x.I();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<w7.a> bVar = this.J;
            if (i11 >= bVar.f33589b) {
                break;
            }
            bVar.get(i11).I();
            i11++;
        }
        while (true) {
            com.badlogic.gdx.utils.b<w7.a> bVar2 = this.K;
            if (i10 >= bVar2.f33589b) {
                break;
            }
            bVar2.get(i10).I();
            i10++;
        }
        this.f61037y.f61060g.V();
        this.f61038z.f61060g.V();
        g1();
        if (this.I && this.A.f61060g.f61066a.k() && !this.A.f61060g.f61066a.l()) {
            Z0();
        }
    }

    public final void N0() {
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<w7.a> bVar = this.B;
            if (i10 >= bVar.f33589b) {
                bVar.clear();
                return;
            } else {
                bVar.get(i10).F();
                i10++;
            }
        }
    }

    public final void O0() {
        V0();
        i iVar = this.A;
        if (iVar.f61064k != null && !this.F) {
            if (iVar.f61063j.f33589b <= 0) {
                q7.d.i().s("menu/sound/obj/wrong.mp3").play();
                h1(this.A, null);
                N0();
                this.f61036x.F();
                a1();
                return;
            }
            this.F = true;
        }
        if (!this.F && (this.f61037y.e() || this.f61038z.e())) {
            N0();
            a1();
            return;
        }
        n1(this.f61037y);
        n1(this.f61038z);
        T0(this.f61037y);
        T0(this.f61038z);
        if (this.G) {
            return;
        }
        this.B.clear();
        i iVar2 = this.A;
        if (iVar2.f61063j.f33589b > 0) {
            m1(iVar2);
        } else {
            a1();
        }
    }

    public final Vector2 P0(Actor actor) {
        Vector2 vector2 = new Vector2(actor.getWidth() / 2.0f, actor.getHeight() / 2.0f);
        actor.localToAscendantCoordinates(this.f61034v, vector2);
        return vector2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final i S0(int i10) {
        float f10 = i10 == 1 ? 240.0f : 893.0f;
        com.mygdx.screen.carrom.a aVar = new com.mygdx.screen.carrom.a("striker" + i10 + ".png", U0(538.5f, f10, 38.0f, true), 538.5f, f10, new c());
        aVar.f61066a.s(aVar);
        this.f61034v.addActor(aVar);
        Group group = new Group();
        group.setSize(550.0f, 150.0f);
        group.setPosition(538.5f, i10 == 1 ? -50.0f : 1143.0f, i10 == 1 ? 2 : 4);
        Touchable touchable = Touchable.disabled;
        group.setTouchable(touchable);
        this.f61034v.addActor(group);
        Actor image = new Image(q7.d.i().p("games/carrom/atlas0/bar.png"));
        image.setPosition(275.0f, 75.0f, 1);
        image.setTouchable(touchable);
        group.addActor(image);
        Image image2 = new Image(q7.d.i().p("games/carrom/atlas0/striker" + i10 + ".png"));
        image2.setPosition(275.0f, 75.0f, 1);
        image2.setTouchable(touchable);
        image2.setVisible(false);
        group.addActor(image2);
        Group group2 = new Group();
        group2.setSize(250.0f, 80.0f);
        group2.setPosition(275.0f, 150.0f, 4);
        group2.setTouchable(touchable);
        group.addActor(group2);
        q7.d dVarI = q7.d.i();
        StringBuilder sb = new StringBuilder();
        sb.append("games/carrom/atlas0/");
        sb.append(i10 == 1 ? "black.png" : "white.png");
        Image image3 = new Image(dVarI.p(sb.toString()));
        group2.addActor(image3);
        Label label = new Label("0", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(1.4f);
        label.pack();
        label.setPosition(100.0f, 40.0f, 8);
        group2.addActor(label);
        Image image4 = new Image(q7.d.i().p("games/carrom/atlas0/queen.png"));
        image4.setPosition(250.0f, 40.0f, 16);
        image4.setVisible(false);
        image4.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.6f, 0.6f), Actions.alpha(1.0f, 0.6f))));
        group2.addActor(image4);
        i iVar = new i(i10, group, image2, image3, image4, label, aVar, i10 == 1 ? this.J : this.K);
        group.addListener(new d(iVar));
        return iVar;
    }

    public final void T0(i iVar) {
        if (!iVar.e() || this.G) {
            return;
        }
        this.G = true;
        int i10 = iVar.f61054a;
        this.f61034v.setTouchable(Touchable.disabled);
        this.f60784c.cancelTouchFocus();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new g(i10))));
    }

    @Override // com.mygdx.screen.a
    public void U() {
        World world = this.f61035w;
        if (world != null) {
            world.dispose();
            this.f61035w = null;
        }
    }

    public final Body U0(float f10, float f11, float f12, boolean z10) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
        bodyDef.f33439k = true;
        bodyDef.f33434f = 2.0f;
        bodyDef.f33435g = 2.0f;
        bodyDef.f33436h = z10;
        bodyDef.f33430b.set(f10 / 100.0f, f11 / 100.0f);
        Body bodyD = this.f61035w.d(bodyDef);
        CircleShape circleShape = new CircleShape();
        circleShape.d(f12 / 100.0f);
        m3.d dVar = new m3.d();
        dVar.f68076a = circleShape;
        dVar.f68079d = 1.0f;
        dVar.f68077b = 100.0f;
        dVar.f68078c = 1.0f;
        bodyD.c(dVar);
        circleShape.dispose();
        return bodyD;
    }

    public final void V0() {
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<w7.a> bVar = this.B;
            if (i10 >= bVar.f33589b) {
                return;
            }
            w7.a aVar = bVar.get(i10);
            int i11 = aVar.f72423a;
            if (i11 == 1) {
                this.f61037y.f61063j.a(aVar);
            } else if (i11 == 2) {
                this.f61038z.f61063j.a(aVar);
            }
            i10++;
        }
    }

    public final boolean W0(Object obj) {
        return (obj instanceof w7.a) && ((w7.a) obj).f72423a != 0;
    }

    public final boolean X0(float f10, float f11) {
        if (this.D == null) {
            return false;
        }
        int i10 = 0;
        while (true) {
            float[] fArr = this.D;
            if (i10 >= fArr.length) {
                return true;
            }
            float f12 = fArr[i10] - f10;
            float f13 = fArr[i10 + 1] - f11;
            if ((f12 * f12) + (f13 * f13) < 4225.0f) {
                return false;
            }
            i10 += 2;
        }
    }

    public final w7.a Y0(String str, int i10, float f10, float f11, boolean z10) {
        w7.a aVar = new w7.a(q7.d.i().p("games/carrom/atlas0/" + str), U0(f10, f11, 27.0f, z10), i10, f10, f11);
        aVar.f72424b.s(aVar);
        this.f61034v.addActor(aVar);
        return aVar;
    }

    public final void Z0() {
        if (this.I) {
            this.I = false;
            this.A.f61060g.S();
            d1();
        }
    }

    public final void b1(Fixture fixture, Fixture fixture2) {
        Object obj;
        Object objI = fixture.a().i();
        Object objI2 = fixture2.a().i();
        if (objI instanceof float[]) {
            obj = objI;
        } else {
            obj = objI2 instanceof float[] ? objI2 : null;
        }
        if (obj != null) {
            if (obj == objI) {
                objI = objI2;
            }
            if ((objI instanceof w7.a) || (objI instanceof com.mygdx.screen.carrom.a)) {
                this.C.a(new Object[]{objI, obj});
                return;
            }
            return;
        }
        if (fixture.c() || fixture2.c()) {
            return;
        }
        if (W0(objI) || W0(objI2)) {
            q7.d.i().s("games/carrom/sound/drop1.mp3").play();
        }
    }

    public final void c1() {
        q7.d.i().s("menu/sound/obj/wrong.mp3").play();
        this.H = true;
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new h())));
    }

    public final void d1() {
        this.f61037y.f61063j.clear();
        this.f61038z.f61063j.clear();
        if (!this.H) {
            if (this.B.f(this.f61036x, true)) {
                f1();
                return;
            } else {
                O0();
                return;
            }
        }
        this.H = false;
        i iVar = this.A;
        if (iVar.f61064k != null && !this.F) {
            h1(iVar, null);
            this.f61036x.F();
        }
        N0();
        this.A.a();
        a1();
    }

    public final int e1(w7.a aVar, int i10) {
        this.D[i10] = aVar.getX() + 33.0f;
        this.D[i10 + 1] = aVar.getY() + 33.0f;
        return i10 + 2;
    }

    public final void f1() {
        V0();
        h1(this.A, this.f61036x);
        if (this.A.f61063j.f33589b > 0) {
            this.F = true;
        }
        n1(this.f61037y);
        n1(this.f61038z);
        T0(this.f61037y);
        T0(this.f61038z);
        if (this.G) {
            return;
        }
        this.B.clear();
        m1(this.A);
    }

    public final void g1() {
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<Object[]> bVar = this.C;
            if (i10 >= bVar.f33589b) {
                bVar.clear();
                return;
            }
            Object[] objArr = bVar.get(i10);
            float[] fArr = (float[]) objArr[1];
            Object obj = objArr[0];
            if (obj instanceof com.mygdx.screen.carrom.a) {
                com.mygdx.screen.carrom.a aVar = (com.mygdx.screen.carrom.a) obj;
                if (aVar.f61066a.k()) {
                    aVar.Q(fArr[0], fArr[1]);
                    c1();
                }
            } else {
                w7.a aVar2 = (w7.a) obj;
                if (aVar2.f72424b.k()) {
                    aVar2.G(fArr[0], fArr[1]);
                    q7.d.i().s("games/carrom/sound/drop2.mp3").play();
                    this.B.a(aVar2);
                }
            }
            i10++;
        }
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        j1();
    }

    public final void h1(i iVar, w7.a aVar) {
        iVar.f61064k = aVar;
        if (aVar == null) {
            iVar.f61058e.setVisible(false);
        } else {
            Vector2 vector2P0 = P0(iVar.f61058e);
            aVar.H(vector2P0.f33321x, vector2P0.f33322y, new f(iVar));
        }
    }

    public final void l1() {
        this.D = new float[(this.J.f33589b + 1 + this.K.f33589b) * 2];
        int i10 = 0;
        int iE1 = e1(this.f61036x, 0);
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<w7.a> bVar = this.J;
            if (i11 >= bVar.f33589b) {
                break;
            }
            iE1 = e1(bVar.get(i11), iE1);
            i11++;
        }
        while (true) {
            com.badlogic.gdx.utils.b<w7.a> bVar2 = this.K;
            if (i10 >= bVar2.f33589b) {
                return;
            }
            iE1 = e1(bVar2.get(i10), iE1);
            i10++;
        }
    }

    public final void m1(i iVar) {
        this.A = iVar;
        l1();
        iVar.c();
        iVar.f61060g.start();
        com.mygdx.screen.carrom.a aVar = iVar.f61060g;
        aVar.U(X0(aVar.f61067b, aVar.f61068c));
    }

    public final void n1(i iVar) {
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<w7.a> bVar = iVar.f61063j;
            if (i10 >= bVar.f33589b) {
                return;
            }
            this.f61034v.addAction(Actions.sequence(Actions.delay(i10 * 0.1f), Actions.run(new e(iVar, bVar.get(i10)))));
            i10++;
        }
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "carrom", 5).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61034v = group;
        group.setSize(1077.0f, 1093.0f);
        this.f61034v.setTransform(false);
        this.f61034v.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.f60784c.addActor(this.f61034v);
        Image image = new Image(q7.d.i().p("games/carrom/atlas0/boardx.png"));
        image.setTouchable(Touchable.disabled);
        this.f61034v.addActor(image);
        Q0();
        R0();
        this.f61037y = S0(1);
        this.f61038z = S0(2);
        this.f61034v.addAction(new a());
    }
}
