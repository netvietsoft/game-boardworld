package com.mygdx.screen.pushit;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.ChainShape;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PushItScreen extends BaseGameScreen {
    public static final String[] J = {"checker_blue", "checker_green", "checker_red", "checker_yell"};
    public static final String[] K = {"blue_turn", "green_turn", "red_turn", "yellow_turn"};
    public int A;
    public int B;
    public int C;
    public boolean D;
    public Group E;
    public Label F;
    public Group G;
    public Image H;
    public Label I;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61861v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public World f61862w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Body f61863x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Image f61864y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final List<g> f61865z;

    public class a extends Action {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            PushItScreen.this.i1(f10);
            return false;
        }
    }

    public class b implements com.mygdx.screen.pushit.a.b {
        public b() {
        }

        @Override // com.mygdx.screen.pushit.a.b
        public void a(int i10, int i11) {
            PushItScreen.this.b1(i10, i11);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f61868a;

        public c(g gVar) {
            this.f61868a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61868a.d();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f61870a;

        public d(g gVar) {
            this.f61870a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarC = this.f61870a.c();
            if (fVarC != null) {
                PushItScreen.this.e1(fVarC);
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f61872a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PushItScreen.this.q0();
                PushItScreen.this.h1();
            }
        }

        public e(List list) {
            this.f61872a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            PushItScreen.this.z0();
            new s8.a(PushItScreen.this.f60783b.i(), PushItScreen.this.f60783b.h(), PushItScreen.this.f60782a, this.f61872a, new a()).show(PushItScreen.this.f60784c);
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Image f61875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Body f61876b;

        public f(int i10, float f10, float f11) {
            Image image = new Image(q7.d.i().p("games/pushit/atlas0/" + PushItScreen.J[i10] + ".png"));
            this.f61875a = image;
            image.setOrigin(1);
            image.setPosition(f10, f11, 1);
            PushItScreen.this.f61861v.addActor(image);
            Body bodyA1 = PushItScreen.this.a1(f10, f11);
            this.f61876b = bodyA1;
            bodyA1.p(false);
        }

        public void a() {
            this.f61875a.remove();
            PushItScreen.this.f61862w.H(this.f61876b);
        }

        public void b() {
            this.f61875a.setPosition(this.f61876b.h().f33321x * 100.0f, this.f61876b.h().f33322y * 100.0f, 1);
            this.f61875a.setRotation(this.f61876b.d() * 57.295776f);
        }
    }

    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f61879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<f> f61880c = new ArrayList();

        public class a extends InputListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Vector2 f61882a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f61883b;

            public a(Vector2 vector2, f fVar) {
                this.f61882a = vector2;
                this.f61883b = fVar;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
                if (i10 != 0) {
                    return false;
                }
                this.f61882a.set(f10, f11);
                this.f61883b.f61875a.localToStageCoordinates(this.f61882a);
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
                if (i10 != 0) {
                    return;
                }
                Vector2 vector2Sub = this.f61883b.f61875a.localToStageCoordinates(new Vector2(f10, f11)).sub(this.f61882a);
                if (vector2Sub.len() <= 50.0f) {
                    return;
                }
                this.f61883b.f61875a.clearListeners();
                this.f61883b.f61875a.setTouchable(Touchable.disabled);
                this.f61883b.f61876b.p(true);
                Body body = this.f61883b.f61876b;
                body.a(vector2Sub.f33321x / 60.0f, vector2Sub.f33322y / 60.0f, body.j().f33321x, this.f61883b.f61876b.j().f33322y, true);
                q7.d.i().s("menu/sound/obj/quick1.mp3").play();
                PushItScreen.this.D = true;
            }
        }

        public g(int i10) {
            this.f61878a = i10;
            this.f61879b = i10 % 2 == 0;
        }

        public boolean a() {
            for (int i10 = 0; i10 < this.f61880c.size(); i10++) {
                if (this.f61880c.get(i10).f61876b.l()) {
                    return true;
                }
            }
            return false;
        }

        public void b() {
            for (int i10 = 0; i10 < this.f61880c.size(); i10++) {
                this.f61880c.get(i10).a();
            }
            this.f61880c.clear();
        }

        public f c() {
            f fVar = null;
            float f10 = Float.MAX_VALUE;
            for (int i10 = 0; i10 < this.f61880c.size(); i10++) {
                float fC1 = PushItScreen.this.c1(this.f61880c.get(i10));
                if (fC1 < f10) {
                    fVar = this.f61880c.get(i10);
                    f10 = fC1;
                }
            }
            return fVar;
        }

        public f d() {
            f fVar = PushItScreen.this.new f(this.f61878a, 540.0f, this.f61879b ? 200.0f : 1720.0f);
            this.f61880c.add(fVar);
            fVar.f61876b.p(false);
            Vector2 vector2 = new Vector2();
            fVar.f61875a.setTouchable(Touchable.enabled);
            fVar.f61875a.addListener(new a(vector2, fVar));
            return fVar;
        }

        public void e() {
            for (int i10 = 0; i10 < this.f61880c.size(); i10++) {
                this.f61880c.get(i10).b();
            }
        }
    }

    public PushItScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61865z = new ArrayList();
        this.A = 3;
        m3.a.a();
    }

    private void X0(float f10, float f11) {
        Group group = new Group();
        this.E = group;
        group.setSize(f10, 200.0f);
        this.E.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        this.E.setTouchable(Touchable.disabled);
        this.E.setVisible(false);
        float[][] fArr = {new float[]{20.0f, 0.0f}, new float[]{150.0f, 25.0f}, new float[]{20.0f, 180.0f}};
        for (int i10 = 0; i10 < 3; i10++) {
            float[] fArr2 = fArr[i10];
            Image image = new Image(q7.d.i().u());
            image.setSize(f10, fArr2[0]);
            image.setPosition(0.0f, fArr2[1]);
            image.setColor(Color.valueOf("000000b2"));
            this.E.addActor(image);
        }
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.F = label;
        label.setFontScale(2.0f);
        this.F.setAlignment(1);
        this.E.addActor(this.F);
        this.f60784c.addActor(this.E);
    }

    private void Y0() {
        World world = new World(new Vector2(0.0f, 0.0f), true);
        this.f61862w = world;
        Body bodyD = world.d(new BodyDef());
        ChainShape chainShape = new ChainShape();
        chainShape.F(new float[]{0.0f, 0.0f, 0.0f, 19.2f, 10.8f, 19.2f, 10.8f, 0.0f});
        m3.d dVar = new m3.d();
        dVar.f68076a = chainShape;
        bodyD.c(dVar);
        chainShape.dispose();
        this.f61863x = a1(540.0f, 960.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b1(int i10, int i11) {
        this.A = i11;
        for (int i12 = 0; i12 < i10; i12++) {
            this.f61865z.add(new g(i12));
        }
        h1();
    }

    private void f1(String str) {
        this.F.setText(f9.c.b(str));
        this.F.pack();
        this.F.setPosition(this.E.getWidth() / 2.0f, 100.0f, 1);
        this.E.toFront();
        this.E.clearActions();
        this.E.getColor().f32883a = 0.0f;
        this.E.setVisible(true);
        this.E.addAction(Actions.sequence(Actions.alpha(1.0f, 0.8f), Actions.delay(1.0f), Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1() {
        this.f61861v.setTouchable(Touchable.enabled);
        this.f61863x.q(0.0f, 0.0f);
        this.f61863x.o(0.0f);
        this.f61863x.r(5.4f, 9.6f, 0.0f);
        j1();
        for (int i10 = 0; i10 < this.f61865z.size(); i10++) {
            this.f61865z.get(i10).b();
        }
        this.B = 0;
        this.C = this.A * this.f61865z.size();
        d1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1(float f10) {
        World world = this.f61862w;
        if (world == null) {
            return;
        }
        world.K(Math.min(f10, 0.033333335f), 6, 2);
        j1();
        for (int i10 = 0; i10 < this.f61865z.size(); i10++) {
            this.f61865z.get(i10).e();
        }
        if (this.D && V0()) {
            U0();
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
        World world = this.f61862w;
        if (world != null) {
            world.dispose();
            this.f61862w = null;
        }
    }

    public final void U0() {
        this.D = false;
        this.B++;
        d1();
    }

    public final boolean V0() {
        if (this.f61863x.l()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f61865z.size(); i10++) {
            if (this.f61865z.get(i10).a()) {
                return false;
            }
        }
        return true;
    }

    public final void W0() {
        Group group = new Group();
        this.G = group;
        group.setTouchable(Touchable.disabled);
        this.G.setVisible(false);
        this.f61861v.addActor(this.G);
        Image image = new Image(q7.d.i().u());
        this.H = image;
        Color color = Color.WHITE;
        image.setColor(color);
        this.G.addActor(this.H);
        Label label = new Label("0M", new Label.LabelStyle(q7.d.i().h("font"), color));
        this.I = label;
        label.setFontScale(1.2f);
        this.G.addActor(this.I);
    }

    public final void Z0() {
        this.f61861v.setTouchable(Touchable.disabled);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f61865z.size(); i10++) {
            g gVar = this.f61865z.get(i10);
            f fVarC = gVar.c();
            arrayList.add(new int[]{gVar.f61878a, fVarC == null ? 9999 : Math.round(c1(fVarC))});
        }
        for (int i11 = 0; i11 < this.f61865z.size(); i11++) {
            this.f61861v.addAction(Actions.sequence(Actions.delay(i11 * 1.6f), Actions.run(new d(this.f61865z.get(i11)))));
        }
        g1(arrayList);
        this.f60784c.addAction(Actions.sequence(Actions.delay((this.f61865z.size() * 1.6f) + 0.5f), Actions.run(new e(arrayList))));
    }

    public final Body a1(float f10, float f11) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
        bodyDef.f33439k = true;
        bodyDef.f33434f = 1.0f;
        bodyDef.f33435g = 1.0f;
        bodyDef.f33430b.set(f10 / 100.0f, f11 / 100.0f);
        Body bodyD = this.f61862w.d(bodyDef);
        CircleShape circleShape = new CircleShape();
        circleShape.d(0.478f);
        m3.d dVar = new m3.d();
        dVar.f68076a = circleShape;
        dVar.f68079d = 0.5f;
        bodyD.c(dVar);
        circleShape.dispose();
        return bodyD;
    }

    public final float c1(f fVar) {
        float x10 = fVar.f61875a.getX(1) - this.f61864y.getX(1);
        float y10 = fVar.f61875a.getY(1) - this.f61864y.getY(1);
        return (float) Math.sqrt((x10 * x10) + (y10 * y10));
    }

    public final void d1() {
        int i10 = this.B;
        if (i10 >= this.C) {
            Z0();
            return;
        }
        g gVar = this.f61865z.get(i10 % this.f61865z.size());
        f1(K[gVar.f61878a]);
        this.f61861v.addAction(Actions.sequence(Actions.delay(0.9f), Actions.run(new c(gVar))));
    }

    public final void e1(f fVar) {
        float x10 = this.f61864y.getX(1);
        float y10 = this.f61864y.getY(1);
        float x11 = fVar.f61875a.getX(1);
        float y11 = fVar.f61875a.getY(1);
        float f10 = x11 - x10;
        float f11 = y11 - y10;
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        this.H.setSize(fSqrt, 20.0f);
        this.H.setOrigin(0.0f, 10.0f);
        this.H.setPosition(x10, y10 - 10.0f);
        this.H.setRotation(com.badlogic.gdx.math.f.a(f11, f10) * 57.295776f);
        this.I.setText(Math.round(fSqrt) + "M");
        this.I.pack();
        this.I.setPosition((x10 + x11) / 2.0f, ((y10 + y11) / 2.0f) + 20.0f, 1);
        this.G.clearActions();
        this.G.getColor().f32883a = 0.0f;
        this.G.setVisible(true);
        this.G.addAction(Actions.sequence(Actions.alpha(1.0f, 0.6f), Actions.delay(0.6f), Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
    }

    public final void g1(List<int[]> list) {
        for (int i10 = 1; i10 < list.size(); i10++) {
            int[] iArr = list.get(i10);
            int i11 = i10 - 1;
            while (i11 >= 0 && list.get(i11)[1] > iArr[1]) {
                list.set(i11 + 1, list.get(i11));
                i11--;
            }
            list.set(i11 + 1, iArr);
        }
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    public final void j1() {
        this.f61864y.setPosition(this.f61863x.h().f33321x * 100.0f, this.f61863x.h().f33322y * 100.0f, 1);
        this.f61864y.setRotation(this.f61863x.d() * 57.295776f);
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "pushit", 1).show(this.f60784c);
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
        this.f61861v = group;
        group.setSize(1080.0f, 1920.0f);
        this.f61861v.setTransform(false);
        this.f61861v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f61861v);
        Y0();
        Image image = new Image(q7.d.i().p("games/pushit/atlas0/target.png"));
        this.f61864y = image;
        image.setOrigin(1);
        this.f61864y.setTouchable(Touchable.disabled);
        this.f61861v.addActor(this.f61864y);
        j1();
        W0();
        X0(fI, fH);
        this.f61861v.addAction(new a());
        new com.mygdx.screen.pushit.a(fI, fH, new b()).show(this.f60784c);
    }
}
