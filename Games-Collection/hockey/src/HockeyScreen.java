package com.mygdx.screen.hockey;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.physics.box2d.joints.MouseJoint;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.m0;
import com.mygdx.screen.BaseGameScreen;
import n3.e;

/* JADX INFO: loaded from: classes5.dex */
public class HockeyScreen extends BaseGameScreen {
    public static final float[] R = {0.0f, 0.0f, 0.0f, 1920.0f, 368.0f, 1920.0f, 368.0f, 1829.0f, 117.0f, 1829.0f, 91.0f, 1818.0f, 75.0f, 1792.0f, 75.0f, 126.0f, 90.0f, 102.0f, 116.0f, 91.0f, 371.0f, 91.0f, 371.0f, 0.0f};
    public static final float[] S = {713.0f, 0.0f, 713.0f, 89.0f, 967.0f, 89.0f, 994.0f, 108.0f, 1003.0f, 128.0f, 1005.0f, 1787.0f, 991.0f, 1816.0f, 964.0f, 1828.0f, 712.0f, 1828.0f, 712.0f, 1920.0f, 1080.0f, 1920.0f, 1080.0f, 0.0f};
    public Body A;
    public Image B;
    public Image C;
    public Image D;
    public Fixture E;
    public Fixture F;
    public Fixture G;
    public final MouseJoint[] H;
    public int I;
    public int J;
    public Label K;
    public Label L;
    public int M;
    public int N;
    public boolean O;
    public final Vector2 P;
    public final Vector2 Q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public World f61230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Body f61231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Body f61232y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Body f61233z;

    public class a extends Action {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            HockeyScreen.this.i1(f10);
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
            if (fixtureA == HockeyScreen.this.G || fixtureB == HockeyScreen.this.G) {
                if (fixtureA == HockeyScreen.this.G) {
                    fixtureA = fixtureB;
                }
                if (fixtureA == HockeyScreen.this.E) {
                    HockeyScreen.this.N = 2;
                    return;
                }
                if (fixtureA == HockeyScreen.this.F) {
                    HockeyScreen.this.N = 1;
                    return;
                }
                if (fixtureA.c()) {
                    return;
                }
                if (!"img".equals(fixtureA.a().i())) {
                    q7.d.i().s("games/hockey/sound/hit_ball.mp3").play();
                    return;
                }
                q7.d.i().s("games/hockey/sound/ev_hit_" + f.u(1, 3) + ".mp3").play();
            }
        }
    }

    public class c extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Body f61238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Image f61239d;

        public c(int i10, Body body, Image image) {
            this.f61237b = i10;
            this.f61238c = body;
            this.f61239d = image;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (!HockeyScreen.this.O || HockeyScreen.this.H[this.f61237b] != null) {
                return false;
            }
            this.f61236a = i10;
            e eVar = new e();
            eVar.f68270g = 5000.0f;
            eVar.f68271h = 1.0f;
            eVar.f68269f = 5000.0f;
            eVar.f33474d = true;
            eVar.f33472b = HockeyScreen.this.f61231x;
            eVar.f33473c = this.f61238c;
            Vector2 vector2T0 = HockeyScreen.this.T0(this.f61239d, f10, f11);
            eVar.f68268e.set(vector2T0.f33321x / 100.0f, vector2T0.f33322y / 100.0f);
            HockeyScreen.this.H[this.f61237b] = (MouseJoint) HockeyScreen.this.f61230w.o(eVar);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (HockeyScreen.this.H[this.f61237b] == null || i10 != this.f61236a) {
                return;
            }
            Vector2 vector2T0 = HockeyScreen.this.T0(this.f61239d, f10, f11);
            HockeyScreen.this.H[this.f61237b].b(HockeyScreen.this.Q.set(vector2T0.f33321x / 100.0f, vector2T0.f33322y / 100.0f));
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            MouseJoint[] mouseJointArr = HockeyScreen.this.H;
            int i12 = this.f61237b;
            if (mouseJointArr[i12] == null || i10 != this.f61236a) {
                return;
            }
            HockeyScreen.this.e1(i12);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61241a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                HockeyScreen.this.q0();
                HockeyScreen.this.h1();
            }
        }

        public d(int i10) {
            this.f61241a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            HockeyScreen.this.D0(this.f61241a, null, 0.0f, new a());
        }
    }

    public HockeyScreen(com.mygdx.b bVar) {
        super(bVar);
        this.H = new MouseJoint[2];
        this.P = new Vector2();
        this.Q = new Vector2();
        m3.a.a();
    }

    private void V0() {
        this.f61230w = new World(new Vector2(0.0f, 0.0f), true);
        Body bodyD = this.f61230w.d(new BodyDef());
        this.f61231x = bodyD;
        bodyD.s("img");
        b1(this.f61231x, R);
        b1(this.f61231x, S);
        Body bodyD2 = this.f61230w.d(new BodyDef());
        bodyD2.s("mid");
        d1(bodyD2, 0.0f, 955.0f, 1080.0f, 10.0f);
        d1(bodyD2, -10.0f, -25.0f, 1080.0f, 10.0f);
        d1(bodyD2, -18.0f, 1930.0f, 1080.0f, 10.0f);
        this.E = Z0(290.0f, -200.0f);
        this.F = Z0(290.0f, 2020.0f);
        this.f61230w.J(new b());
        this.f61232y = c1(540.0f, 200.0f);
        this.f61233z = c1(540.0f, 1720.0f);
        this.A = a1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1() {
        g1(this.f61232y, 540.0f, 200.0f, true);
        g1(this.f61233z, 540.0f, 1720.0f, true);
        int i10 = this.M;
        float f10 = i10 == 0 ? 460.0f : 1460.0f;
        this.M = (i10 + 1) % 2;
        g1(this.A, 540.0f, f10, true);
        k1();
        this.N = 0;
        this.O = true;
        this.f61229v.setTouchable(Touchable.enabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1(float f10) {
        World world = this.f61230w;
        if (world == null) {
            return;
        }
        world.K(Math.min(f10, 0.033333335f), 8, 3);
        k1();
        int i10 = this.N;
        if (i10 <= 0 || !this.O) {
            return;
        }
        this.N = 0;
        f1(i10);
    }

    public final Vector2 T0(Actor actor, float f10, float f11) {
        return actor.localToActorCoordinates(this.f61229v, this.P.set(f10, f11));
    }

    @Override // com.mygdx.screen.a
    public void U() {
        World world = this.f61230w;
        if (world != null) {
            world.dispose();
            this.f61230w = null;
        }
    }

    public final void U0() {
        this.B = Y0("striker_green.png", this.f61232y, 0);
        this.C = Y0("striker_red.png", this.f61233z, 1);
        Image image = new Image(q7.d.i().p("games/hockey/atlas0/puck.png"));
        this.D = image;
        image.setTouchable(Touchable.disabled);
        this.f61229v.addActor(this.D);
        k1();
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
    public final Label W0(int i10, float f10, float f11) {
        Group group = new Group();
        group.setSize(700.0f, 200.0f);
        group.setOrigin(1);
        group.setRotation(f11);
        group.setPosition(540.0f, f10, 1);
        group.setTouchable(Touchable.disabled);
        this.f61229v.addActor(group);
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

    public final void X0() {
        this.K = W0(1, 660.0f, 0.0f);
        this.L = W0(2, 1260.0f, 180.0f);
    }

    public final Image Y0(String str, Body body, int i10) {
        Image image = new Image(q7.d.i().p("games/hockey/atlas0/" + str));
        this.f61229v.addActor(image);
        image.addListener(new c(i10, body, image));
        return image;
    }

    public final Fixture Z0(float f10, float f11) {
        Body bodyD = this.f61230w.d(new BodyDef());
        bodyD.s("goal");
        PolygonShape polygonShape = new PolygonShape();
        polygonShape.F(2.5f, 0.5f, new Vector2((f10 + 250.0f) / 100.0f, (f11 + 50.0f) / 100.0f), 0.0f);
        m3.d dVar = new m3.d();
        dVar.f68076a = polygonShape;
        dVar.f68080e = true;
        Fixture fixtureC = bodyD.c(dVar);
        polygonShape.dispose();
        return fixtureC;
    }

    public final Body a1() {
        BodyDef bodyDef = new BodyDef();
        bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
        bodyDef.f33438j = true;
        bodyDef.f33439k = true;
        bodyDef.f33436h = false;
        bodyDef.f33434f = 1.0f;
        bodyDef.f33435g = 1.0f;
        bodyDef.f33440l = false;
        bodyDef.f33430b.set(5.4f, 4.6f);
        Body bodyD = this.f61230w.d(bodyDef);
        bodyD.s("ball");
        CircleShape circleShape = new CircleShape();
        circleShape.d(0.6f);
        m3.d dVar = new m3.d();
        dVar.f68076a = circleShape;
        dVar.f68079d = 3.0f;
        dVar.f68077b = 1.0f;
        dVar.f68078c = 1.0f;
        this.G = bodyD.c(dVar);
        circleShape.dispose();
        return bodyD;
    }

    public final void b1(Body body, float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            fArr2[i10] = fArr[i10] / 100.0f;
        }
        m0 m0VarC = new com.badlogic.gdx.math.a().c(fArr2);
        PolygonShape polygonShape = new PolygonShape();
        float[] fArr3 = new float[6];
        for (int i11 = 0; i11 < m0VarC.f33687b; i11 += 3) {
            for (int i12 = 0; i12 < 3; i12++) {
                int iF = m0VarC.f(i11 + i12) * 2;
                int i13 = i12 * 2;
                fArr3[i13] = fArr2[iF];
                fArr3[i13 + 1] = fArr2[iF + 1];
            }
            polygonShape.o(fArr3);
            body.b(polygonShape, 0.0f);
        }
        polygonShape.dispose();
    }

    public final Body c1(float f10, float f11) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
        bodyDef.f33438j = true;
        bodyDef.f33439k = true;
        bodyDef.f33436h = false;
        bodyDef.f33430b.set(f10 / 100.0f, f11 / 100.0f);
        Body bodyD = this.f61230w.d(bodyDef);
        bodyD.s("striker");
        CircleShape circleShape = new CircleShape();
        circleShape.d(0.9f);
        m3.d dVar = new m3.d();
        dVar.f68076a = circleShape;
        dVar.f68077b = 1.0f;
        dVar.f68078c = 0.0f;
        dVar.f68079d = 1.0f;
        dVar.f68081f.f68073a = (short) 2;
        bodyD.c(dVar);
        circleShape.dispose();
        return bodyD;
    }

    public final void d1(Body body, float f10, float f11, float f12, float f13) {
        PolygonShape polygonShape = new PolygonShape();
        float f14 = f12 / 2.0f;
        float f15 = f13 / 2.0f;
        polygonShape.F(f14 / 100.0f, f15 / 100.0f, new Vector2((f10 + f14) / 100.0f, (f11 + f15) / 100.0f), 0.0f);
        m3.d dVar = new m3.d();
        dVar.f68076a = polygonShape;
        dVar.f68081f.f68074b = (short) 2;
        body.c(dVar);
        polygonShape.dispose();
    }

    public final void e1(int i10) {
        MouseJoint mouseJoint = this.H[i10];
        if (mouseJoint != null) {
            this.f61230w.I(mouseJoint);
            this.H[i10] = null;
        }
    }

    public final void f1(int i10) {
        this.O = false;
        q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        if (i10 == 1) {
            int i11 = this.I + 1;
            this.I = i11;
            l1(this.K, i11);
        } else {
            int i12 = this.J + 1;
            this.J = i12;
            l1(this.L, i12);
        }
        e1(0);
        e1(1);
        this.f61232y.n(false);
        this.f61233z.n(false);
        this.A.n(false);
        this.f61229v.setTouchable(Touchable.disabled);
        this.f60784c.cancelTouchFocus();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new d(i10))));
    }

    public final void g1(Body body, float f10, float f11, boolean z10) {
        body.q(0.0f, 0.0f);
        body.o(0.0f);
        body.r(f10 / 100.0f, f11 / 100.0f, 0.0f);
        body.n(z10);
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        h1();
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    public final void j1(Image image, Body body) {
        image.setPosition(body.h().f33321x * 100.0f, body.h().f33322y * 100.0f, 1);
    }

    public final void k1() {
        j1(this.B, this.f61232y);
        j1(this.C, this.f61233z);
        j1(this.D, this.A);
    }

    public final void l1(Label label, int i10) {
        label.setText(String.valueOf(i10));
        label.pack();
        label.setPosition(350.0f, 100.0f, 2);
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "hockey", 2).show(this.f60784c);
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
        this.f61229v = group;
        group.setSize(1080.0f, 1920.0f);
        this.f61229v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f61229v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61229v);
        this.f61229v.addActor(new Image(q7.d.i().p("games/hockey/texture/bg_hockey.jpg")));
        X0();
        V0();
        U0();
        this.f61229v.addAction(new a());
    }
}
