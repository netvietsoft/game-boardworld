package com.mygdx.screen.slingpuck;

import androidx.media3.common.PlaybackException;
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
import m3.d;

/* JADX INFO: loaded from: classes5.dex */
public class SlingPuckScreen extends BaseGameScreen {
    public static final float[] I = {36.0f, 40.0f, 37.0f, 1882.0f, 1044.0f, 1882.0f, 1045.0f, 40.0f};
    public static final float[] J = {274.0f, 407.0f, 540.0f, 673.0f, 806.0f};
    public final com.badlogic.gdx.utils.b<y8.a> A;
    public final com.badlogic.gdx.utils.b<y8.a> B;
    public int C;
    public int D;
    public Label E;
    public Label F;
    public boolean G;
    public int H;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f62002v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public World f62003w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Body f62004x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final y8.a[] f62005y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final y8.a[] f62006z;

    public class a extends Action {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            SlingPuckScreen.this.W0(f10);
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
            SlingPuckScreen.this.T0(contact.a(), contact.b(), false);
        }

        @Override // m3.b
        public void c(Contact contact, ContactImpulse contactImpulse) {
        }

        @Override // m3.b
        public void d(Contact contact) {
            SlingPuckScreen.this.T0(contact.a(), contact.b(), true);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62009a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SlingPuckScreen.this.q0();
                SlingPuckScreen.this.V0();
            }
        }

        public c(int i10) {
            this.f62009a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SlingPuckScreen.this.D0(this.f62009a, null, 0.0f, new a());
        }
    }

    public SlingPuckScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f62005y = new y8.a[5];
        this.f62006z = new y8.a[5];
        this.A = new com.badlogic.gdx.utils.b<>();
        this.B = new com.badlogic.gdx.utils.b<>();
        m3.a.a();
    }

    private void J0() {
        World world = new World(new Vector2(0.0f, 0.0f), true);
        this.f62003w = world;
        Body bodyD = world.d(new BodyDef());
        this.f62004x = bodyD;
        bodyD.s("wall");
        float[] fArr = new float[I.length];
        int i10 = 0;
        while (true) {
            float[] fArr2 = I;
            if (i10 >= fArr2.length) {
                ChainShape chainShape = new ChainShape();
                chainShape.F(fArr);
                d dVar = new d();
                dVar.f68076a = chainShape;
                this.f62004x.c(dVar);
                chainShape.dispose();
                N0(this.f62004x, 43.0f, 935.0f, 462.0f, 985.0f, false);
                N0(this.f62004x, 618.0f, 936.0f, 1037.0f, 986.0f, false);
                N0(P0(1), 290.0f, 880.0f, 790.0f, 920.0f, true);
                N0(P0(2), 290.0f, 1000.0f, 790.0f, 1040.0f, true);
                this.f62003w.J(new b());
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
    private Label L0(int i10, float f10, float f11) {
        Group group = new Group();
        group.setSize(700.0f, 200.0f);
        group.setOrigin(1);
        group.setRotation(f11);
        group.setPosition(540.0f, f10, 1);
        group.setTouchable(Touchable.disabled);
        this.f62002v.addActor(group);
        Color color = new Color(PlaybackException.ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED);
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

    private void M0() {
        this.E = L0(1, 660.0f, 0.0f);
        this.F = L0(2, 1260.0f, 180.0f);
    }

    private Body O0(float f10, float f11) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
        bodyDef.f33434f = 1.0f;
        bodyDef.f33435g = 1.0f;
        bodyDef.f33436h = false;
        bodyDef.f33430b.set(f10 / 100.0f, f11 / 100.0f);
        Body bodyD = this.f62003w.d(bodyDef);
        CircleShape circleShape = new CircleShape();
        circleShape.d(0.565f);
        d dVar = new d();
        dVar.f68076a = circleShape;
        dVar.f68079d = 1.0f;
        bodyD.c(dVar);
        circleShape.dispose();
        return bodyD;
    }

    private void Q0(int i10) {
        this.G = true;
        if (i10 == 1) {
            int i11 = this.C + 1;
            this.C = i11;
            X0(this.E, i11);
        } else {
            int i12 = this.D + 1;
            this.D = i12;
            X0(this.F, i12);
        }
        this.f62002v.setTouchable(Touchable.disabled);
        this.f60784c.cancelTouchFocus();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        this.G = true;
        this.A.clear();
        this.B.clear();
        for (int i10 = 0; i10 < J.length; i10++) {
            this.A.a(this.f62005y[i10]);
            this.B.a(this.f62006z[i10]);
            this.f62005y[i10].reset();
            this.f62006z[i10].reset();
        }
        this.H = 0;
        this.G = false;
        this.f62002v.setTouchable(Touchable.enabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W0(float f10) {
        int i10;
        World world = this.f62003w;
        if (world == null) {
            return;
        }
        world.K(Math.min(f10, 0.033333335f), 6, 2);
        for (int i11 = 0; i11 < J.length; i11++) {
            this.f62005y[i11].O();
            this.f62006z[i11].O();
        }
        if (this.G || (i10 = this.H) <= 0) {
            return;
        }
        this.H = 0;
        Q0(i10);
    }

    private void X0(Label label, int i10) {
        label.setText(String.valueOf(i10));
        label.pack();
        label.setPosition(350.0f, 100.0f, 2);
    }

    public final void K0() {
        int i10 = 0;
        while (true) {
            float[] fArr = J;
            if (i10 >= fArr.length) {
                return;
            }
            this.f62005y[i10] = S0("puck1.png", fArr[i10], 250.0f);
            this.f62006z[i10] = S0("puck2.png", fArr[i10], 1670.0f);
            i10++;
        }
    }

    public final void N0(Body body, float f10, float f11, float f12, float f13, boolean z10) {
        PolygonShape polygonShape = new PolygonShape();
        polygonShape.F(((f12 - f10) / 2.0f) / 100.0f, ((f13 - f11) / 2.0f) / 100.0f, new Vector2(((f10 + f12) / 2.0f) / 100.0f, ((f11 + f13) / 2.0f) / 100.0f), 0.0f);
        d dVar = new d();
        dVar.f68076a = polygonShape;
        dVar.f68080e = z10;
        body.c(dVar);
        polygonShape.dispose();
    }

    public final Body P0(int i10) {
        Body bodyD = this.f62003w.d(new BodyDef());
        bodyD.s(Integer.valueOf(i10));
        return bodyD;
    }

    public final void R0(int i10, y8.a aVar) {
        if (this.G) {
            return;
        }
        com.badlogic.gdx.utils.b<y8.a> bVar = i10 == 1 ? this.A : this.B;
        com.badlogic.gdx.utils.b<y8.a> bVar2 = i10 == 1 ? this.B : this.A;
        if (bVar.f(aVar, true)) {
            return;
        }
        bVar.a(aVar);
        bVar2.v(aVar, true);
        if (bVar2.f33589b <= 0) {
            this.H = i10 == 1 ? 2 : 1;
        }
    }

    public final y8.a S0(String str, float f10, float f11) {
        y8.a aVar = new y8.a(q7.d.i().p("games/slingpuck/atlas0/" + str), this.f62003w, this.f62004x, O0(f10, f11), f10, f11);
        aVar.f73417a.s(aVar);
        this.f62002v.addActor(aVar);
        return aVar;
    }

    public final void T0(Fixture fixture, Fixture fixture2, boolean z10) {
        y8.a aVar;
        Object objI = fixture.a().i();
        Object objI2 = fixture2.a().i();
        if (objI instanceof y8.a) {
            aVar = (y8.a) objI;
        } else {
            aVar = objI2 instanceof y8.a ? (y8.a) objI2 : null;
        }
        if (aVar == null) {
            return;
        }
        if (objI == aVar) {
            objI = objI2;
        }
        if (objI instanceof Integer) {
            R0(z10 ? ((Integer) objI).intValue() : U0(aVar), aVar);
            return;
        }
        if (!z10 || fixture.c() || fixture2.c()) {
            return;
        }
        q7.d.i().s("games/slingpuck/sound/drop" + f.u(1, 2) + ".mp3").play();
    }

    @Override // com.mygdx.screen.a
    public void U() {
        World world = this.f62003w;
        if (world != null) {
            world.dispose();
            this.f62003w = null;
        }
    }

    public final int U0(y8.a aVar) {
        return aVar.f73417a.h().f33322y * 100.0f < 960.0f ? 1 : 2;
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        V0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "slingpuck", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f62002v = group;
        group.setSize(1080.0f, 1920.0f);
        this.f62002v.setTransform(false);
        this.f62002v.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.f60784c.addActor(this.f62002v);
        this.f62002v.addActor(new Image(q7.d.i().p("games/slingpuck/texture/bg_slingpuck.jpg")));
        M0();
        Image image = new Image(q7.d.i().p("games/slingpuck/atlas0/middle_bar.png"));
        image.setPosition(540.0f, 960.0f, 1);
        image.setTouchable(Touchable.disabled);
        this.f62002v.addActor(image);
        J0();
        K0();
        this.f62002v.addAction(new a());
    }
}
