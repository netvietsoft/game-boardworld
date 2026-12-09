package com.mygdx.screen.soccer;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.ChainShape;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mygdx.screen.BaseGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class SoccerScreen extends BaseGameScreen {
    public static final float[] N = {41.0f, 150.0f, 41.0f, 1673.0f, 324.0f, 1673.0f, 324.0f, 1825.0f, 739.0f, 1825.0f, 739.0f, 1673.0f, 1033.0f, 1674.0f, 1033.0f, 150.0f, 740.0f, 150.0f, 740.0f, 0.0f, 322.0f, 0.0f, 322.0f, 150.0f};
    public static final float[][] O = {new float[]{537.5f, 300.0f}, new float[]{237.5f, 350.0f}, new float[]{837.5f, 350.0f}, new float[]{537.5f, 500.0f}, new float[]{537.5f, 700.0f}};
    public Fixture A;
    public Image B;
    public final com.mygdx.screen.soccer.a[] C;
    public final com.mygdx.screen.soccer.a[] D;
    public int E;
    public int F;
    public int G;
    public Label H;
    public Label I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f62080v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public World f62081w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Body f62082x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Fixture f62083y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Fixture f62084z;

    public class a extends Action {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            SoccerScreen.this.a1(f10);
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
            Fixture fixtureA = contact.a();
            Fixture fixtureB = contact.b();
            if (fixtureA == SoccerScreen.this.f62083y || fixtureB == SoccerScreen.this.f62083y) {
                if (fixtureA == SoccerScreen.this.f62083y) {
                    fixtureA = fixtureB;
                }
                if (fixtureA == SoccerScreen.this.f62084z) {
                    SoccerScreen.this.M = 1;
                    return;
                }
                if (fixtureA == SoccerScreen.this.A) {
                    SoccerScreen.this.M = 2;
                    return;
                }
                if (fixtureA.c()) {
                    return;
                }
                q7.d.i().s("games/soccer/sound/ev_hit_" + f.u(1, 3) + ".mp3").play();
            }
        }
    }

    public class c implements com.mygdx.screen.soccer.a.b {
        public c() {
        }

        @Override // com.mygdx.screen.soccer.a.b
        public void a(com.mygdx.screen.soccer.a aVar, Vector2 vector2) {
            SoccerScreen.this.Y0(aVar, vector2);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SoccerScreen.this.L = true;
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62089a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SoccerScreen.this.q0();
                SoccerScreen.this.Z0();
            }
        }

        public e(int i10) {
            this.f62089a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SoccerScreen.this.D0(this.f62089a, null, 0.0f, new a());
        }
    }

    public SoccerScreen(com.mygdx.b bVar) {
        super(bVar);
        this.C = new com.mygdx.screen.soccer.a[5];
        this.D = new com.mygdx.screen.soccer.a[5];
        this.J = 1;
        m3.a.a();
    }

    private boolean O0() {
        if (this.f62082x.l()) {
            return false;
        }
        for (int i10 = 0; i10 < 5; i10++) {
            if (this.C[i10].f62092a.l() || this.D[i10].f62092a.l()) {
                return false;
            }
        }
        return true;
    }

    private void P0() {
        c cVar = new c();
        int i10 = 0;
        while (true) {
            float[][] fArr = O;
            if (i10 >= fArr.length) {
                Image image = new Image(q7.d.i().p("games/soccer/atlas0/ball.png"));
                this.B = image;
                image.setOrigin(1);
                this.B.setTouchable(Touchable.disabled);
                this.f62080v.addActor(this.B);
                b1();
                return;
            }
            float[] fArr2 = fArr[i10];
            float f10 = fArr2[0];
            float f11 = fArr2[1];
            this.C[i10] = new com.mygdx.screen.soccer.a("player1.png", V0(f10, f11), f10, f11, cVar);
            this.f62080v.addActor(this.C[i10]);
            float f12 = 1075.0f - f10;
            float f13 = 1825.0f - f11;
            this.D[i10] = new com.mygdx.screen.soccer.a("player2.png", V0(f12, f13), f12, f13, cVar);
            this.f62080v.addActor(this.D[i10]);
            i10++;
        }
    }

    private void R0() {
        World world = new World(new Vector2(0.0f, 0.0f), true);
        this.f62081w = world;
        Body bodyD = world.d(new BodyDef());
        bodyD.s("wall");
        float[] fArr = new float[N.length];
        int i10 = 0;
        while (true) {
            float[] fArr2 = N;
            if (i10 >= fArr2.length) {
                ChainShape chainShape = new ChainShape();
                chainShape.F(fArr);
                m3.d dVar = new m3.d();
                dVar.f68076a = chainShape;
                dVar.f68077b = 10.0f;
                dVar.f68078c = 1.0f;
                bodyD.c(dVar);
                chainShape.dispose();
                this.f62084z = U0(300.5f, -30.0f);
                this.A = U0(300.5f, 1725.0f);
                BodyDef bodyDef = new BodyDef();
                bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
                bodyDef.f33439k = true;
                bodyDef.f33434f = 2.0f;
                bodyDef.f33435g = 2.0f;
                bodyDef.f33430b.set(5.375f, 9.125f);
                Body bodyD2 = this.f62081w.d(bodyDef);
                this.f62082x = bodyD2;
                bodyD2.s("ball");
                CircleShape circleShape = new CircleShape();
                circleShape.d(0.37335998f);
                m3.d dVar2 = new m3.d();
                dVar2.f68076a = circleShape;
                dVar2.f68079d = 1.0f;
                this.f62083y = this.f62082x.c(dVar2);
                circleShape.dispose();
                this.f62081w.J(new b());
                return;
            }
            fArr[i10] = fArr2[i10] / 100.0f;
            i10++;
        }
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
    private Label S0(int i10, float f10, float f11) {
        Group group = new Group();
        group.setSize(700.0f, 200.0f);
        group.setOrigin(1);
        group.setRotation(f11);
        group.setPosition(537.5f, f10, 1);
        group.setTouchable(Touchable.disabled);
        this.f62080v.addActor(group);
        Color color = new Color(76);
        Label label = new Label(f9.c.b("player") + " " + i10, new Label.LabelStyle(q7.d.i().h("font"), color));
        label.setFontScale(2.0f);
        label.pack();
        label.setPosition(350.0f, 200.0f, 2);
        group.addActor(label);
        Label label2 = new Label("0", new Label.LabelStyle(q7.d.i().h("font"), color));
        label2.setFontScale(3.0f);
        label2.pack();
        label2.setPosition(350.0f, 100.0f, 2);
        group.addActor(label2);
        return label2;
    }

    private void T0() {
        this.H = S0(1, 612.5f, 0.0f);
        this.I = S0(2, 1212.5f, 180.0f);
    }

    private Fixture U0(float f10, float f11) {
        Body bodyD = this.f62081w.d(new BodyDef());
        bodyD.s("goal");
        PolygonShape polygonShape = new PolygonShape();
        polygonShape.F(2.67f, 0.65f, new Vector2((f10 + 267.0f) / 100.0f, (f11 + 65.0f) / 100.0f), 0.0f);
        m3.d dVar = new m3.d();
        dVar.f68076a = polygonShape;
        dVar.f68080e = true;
        Fixture fixtureC = bodyD.c(dVar);
        polygonShape.dispose();
        return fixtureC;
    }

    private void W0() {
        this.L = false;
        this.J = this.J == 1 ? 2 : 1;
        c1();
    }

    private void X0(int i10) {
        this.K = true;
        int i11 = i10 == 1 ? 2 : 1;
        q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        if (i11 == 1) {
            int i12 = this.E + 1;
            this.E = i12;
            d1(this.H, i12);
        } else {
            int i13 = this.F + 1;
            this.F = i13;
            d1(this.I, i13);
        }
        for (int i14 = 0; i14 < 5; i14++) {
            this.C[i14].N();
            this.D[i14].N();
        }
        this.f60784c.cancelTouchFocus();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new e(i11))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z0() {
        this.K = false;
        this.L = false;
        this.M = 0;
        this.f62082x.q(0.0f, 0.0f);
        this.f62082x.o(0.0f);
        this.f62082x.r(5.375f, 9.125f, 0.0f);
        for (int i10 = 0; i10 < 5; i10++) {
            this.C[i10].L(100.0f);
            this.D[i10].L(100.0f);
        }
        b1();
        int i11 = this.G + 1;
        this.G = i11;
        this.J = i11 % 2 == 0 ? 2 : 1;
        c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(float f10) {
        World world = this.f62081w;
        if (world == null) {
            return;
        }
        world.K(Math.min(f10, 0.033333335f), 8, 3);
        b1();
        if (this.K) {
            return;
        }
        int i10 = this.M;
        if (i10 > 0) {
            this.M = 0;
            X0(i10);
        } else if (this.L && O0()) {
            W0();
        }
    }

    private void b1() {
        for (int i10 = 0; i10 < 5; i10++) {
            this.C[i10].M(100.0f);
            this.D[i10].M(100.0f);
        }
        this.B.setPosition(this.f62082x.h().f33321x * 100.0f, this.f62082x.h().f33322y * 100.0f, 1);
        this.B.setRotation(this.f62082x.d() * 57.295776f);
    }

    private void c1() {
        int i10 = this.J;
        com.mygdx.screen.soccer.a[] aVarArr = i10 == 1 ? this.C : this.D;
        com.mygdx.screen.soccer.a[] aVarArr2 = i10 == 1 ? this.D : this.C;
        for (int i11 = 0; i11 < 5; i11++) {
            aVarArr[i11].O();
            aVarArr2[i11].N();
        }
    }

    private void d1(Label label, int i10) {
        label.setText(String.valueOf(i10));
        label.pack();
        label.setPosition(350.0f, 100.0f, 2);
    }

    public final void Q0() {
        Image image = new Image(q7.d.i().p("games/soccer/atlas0/goal.png"));
        image.setPosition(567.5f, -30.0f, 4);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        this.f62080v.addActor(image);
        Image image2 = new Image(q7.d.i().p("games/soccer/atlas0/goal.png"));
        image2.setOrigin(1);
        image2.setScale(1.0f, -1.0f);
        image2.setPosition(567.5f, 1649.0f, 4);
        image2.setTouchable(touchable);
        this.f62080v.addActor(image2);
    }

    @Override // com.mygdx.screen.a
    public void U() {
        World world = this.f62081w;
        if (world != null) {
            world.dispose();
            this.f62081w = null;
        }
    }

    public final Body V0(float f10, float f11) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
        bodyDef.f33439k = true;
        bodyDef.f33434f = 2.0f;
        bodyDef.f33435g = 2.0f;
        bodyDef.f33430b.set(f10 / 100.0f, f11 / 100.0f);
        Body bodyD = this.f62081w.d(bodyDef);
        bodyD.s("striker");
        CircleShape circleShape = new CircleShape();
        circleShape.d(0.5101f);
        m3.d dVar = new m3.d();
        dVar.f68076a = circleShape;
        dVar.f68077b = 10.0f;
        dVar.f68078c = 1.0f;
        dVar.f68079d = 1.0f;
        bodyD.c(dVar);
        circleShape.dispose();
        return bodyD;
    }

    public final void Y0(com.mygdx.screen.soccer.a aVar, Vector2 vector2) {
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        aVar.f62092a.p(true);
        Body body = aVar.f62092a;
        body.a((vector2.f33321x * 6.0f) / 60.0f, (vector2.f33322y * 6.0f) / 60.0f, body.j().f33321x, aVar.f62092a.j().f33322y, true);
        com.mygdx.screen.soccer.a[] aVarArr = this.J == 1 ? this.C : this.D;
        for (int i10 = 0; i10 < 5; i10++) {
            aVarArr[i10].N();
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new d())));
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        Z0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "soccer", "soccerstarts", 3).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/soccer/texture/bgGame.png";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f62080v = group;
        group.setSize(1075.0f, 1825.0f);
        this.f62080v.setTransform(false);
        this.f62080v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f62080v);
        this.f62080v.addActor(new Image(q7.d.i().p("games/soccer/atlas0/board.png")));
        T0();
        Q0();
        R0();
        P0();
        this.f62080v.addAction(new a());
    }
}
