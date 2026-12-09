package com.mygdx.screen.shuffleboard;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.BaseGameScreen;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ShuffleBoardScreen extends BaseGameScreen {
    public Label A;
    public World B;
    public final List<List<u8.a>> C;
    public final Image[][] D;
    public u8.a E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61906v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61907w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Group f61908x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61909y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Group f61910z;

    public class a extends Action {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            ShuffleBoardScreen.this.i1(f10);
            return false;
        }
    }

    public class b extends ClickListener {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            if (ShuffleBoardScreen.this.E != null) {
                ShuffleBoardScreen.this.E.N(false);
            }
            ShuffleBoardScreen.this.X0(f10);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            ShuffleBoardScreen.this.X0(f10);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (ShuffleBoardScreen.this.E != null) {
                ShuffleBoardScreen.this.E.N(true);
            }
        }
    }

    public class c extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Vector2 f61913a = new Vector2();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u8.a f61914b;

        public c(u8.a aVar) {
            this.f61914b = aVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            this.f61913a.set(f10, f11);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            Vector2 vector2Sub = new Vector2(f10, f11).sub(this.f61913a);
            float fLen = vector2Sub.len();
            if (fLen < 50.0f) {
                return;
            }
            vector2Sub.m166setLength(fLen * 2.0f);
            ShuffleBoardScreen.this.d1(this.f61914b, vector2Sub);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShuffleBoardScreen.this.J = true;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShuffleBoardScreen.this.J = true;
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61918a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ShuffleBoardScreen.this.q0();
                ShuffleBoardScreen.this.g1();
            }
        }

        public f(int i10) {
            this.f61918a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ShuffleBoardScreen shuffleBoardScreen = ShuffleBoardScreen.this;
            int i10 = this.f61918a;
            StringBuilder sb = new StringBuilder();
            sb.append("games/shuffleboard/atlas0/");
            sb.append(this.f61918a == 1 ? "checker_blue.png" : "checker_red.png");
            shuffleBoardScreen.D0(i10, sb.toString(), 1.0f, new a());
        }
    }

    public ShuffleBoardScreen(com.mygdx.b bVar) {
        super(bVar);
        this.C = new ArrayList();
        this.D = (Image[][]) Array.newInstance((Class<?>) Image.class, 2, 3);
    }

    private void Y0() {
        this.I = true;
        int i10 = 0;
        this.H = false;
        int[] iArr = new int[2];
        for (int i11 = 0; i11 < 2; i11++) {
            List<u8.a> list = this.C.get(i11);
            for (int i12 = 0; i12 < list.size(); i12++) {
                u8.a aVar = list.get(i12);
                aVar.O(b1(aVar));
                iArr[i11] = iArr[i11] + aVar.I();
                f1(aVar, i12);
            }
        }
        int i13 = iArr[0];
        int i14 = iArr[1];
        if (i13 > i14) {
            i10 = 1;
        } else if (i13 < i14) {
            i10 = 2;
        }
        c1(f9.c.b("game_over"));
        this.f61910z.clearActions();
        this.f61910z.getColor().f32883a = 0.0f;
        this.f61910z.setVisible(true);
        this.f61910z.addAction(Actions.sequence(Actions.alpha(1.0f, 0.8f), Actions.delay(1.0f), Actions.alpha(0.0f, 0.4f)));
        this.f60784c.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new f(i10))));
    }

    private void c1(String str) {
        this.A.setText(str);
        this.A.pack();
        this.A.setPosition(this.f61910z.getWidth() / 2.0f, 100.0f, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1() {
        Iterator<List<u8.a>> it = this.C.iterator();
        while (it.hasNext()) {
            for (u8.a aVar : it.next()) {
                aVar.o();
                this.B.H(aVar.H());
            }
        }
        this.C.clear();
        for (int i10 = 0; i10 < 2; i10++) {
            this.C.add(new ArrayList());
        }
        for (int i11 = 0; i11 < 2; i11++) {
            for (int i12 = 0; i12 < 3; i12++) {
                this.D[i11][i12].setVisible(true);
            }
        }
        this.F = 1;
        this.G = 0;
        this.H = false;
        this.I = false;
        this.E = null;
        U0();
        a1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1(float f10) {
        World world = this.B;
        if (world == null) {
            return;
        }
        world.K(Math.min(f10, 0.033333335f), 8, 3);
        for (List<u8.a> list : this.C) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                list.get(i10).R();
            }
        }
        u8.a aVar = this.E;
        if (aVar != null && !aVar.K()) {
            this.E.G(this.f61908x.getX() + this.f61909y.getX(1), this.f61908x.getY() + this.f61909y.getY(1));
        }
        V0();
        j1(f10);
        if (this.H && !this.I && O0()) {
            if (this.G >= 6) {
                Y0();
                return;
            }
            this.F = (this.F % 2) + 1;
            a1();
            T0();
        }
    }

    public final void M0(float f10, float f11, float f12, Color color) {
        Image image = new Image(q7.d.i().u());
        image.setSize(f10, f11);
        image.setPosition(0.0f, f12);
        image.setColor(color);
        this.f61910z.addActor(image);
    }

    public final void N0(String str, float f10, float f11, int i10) {
        Image image = new Image(q7.d.i().p("games/shuffleboard/atlas0/" + str));
        image.setPosition(f10, f11, i10);
        image.setTouchable(Touchable.disabled);
        this.f61906v.addActor(image);
    }

    public final boolean O0() {
        for (List<u8.a> list : this.C) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (!list.get(i10).L()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void P0() {
        N0("mark.png", 540.0f, 2980.0f, 4);
        N0("mark13.png", 540.0f, 3130.0f, 1);
        N0("mark.png", 540.0f, 2680.0f, 4);
        N0("mark2.png", 540.0f, 2830.0f, 1);
        N0("mark1.png", 540.0f, 2470.0f, 1);
    }

    public final void Q0() {
        float fI = this.f60783b.i();
        Group group = new Group();
        this.f61910z = group;
        group.setSize(fI, 200.0f);
        this.f61910z.setTransform(false);
        this.f61910z.setTouchable(Touchable.disabled);
        this.f61910z.setPosition(540.0f, 1000.0f, 1);
        this.f61910z.setVisible(false);
        this.f61906v.addActor(this.f61910z);
        Color color = new Color(178);
        M0(fI, 20.0f, 0.0f, color);
        M0(fI, 150.0f, 25.0f, color);
        M0(fI, 20.0f, 180.0f, color);
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.A = label;
        label.setFontScale(2.0f);
        this.A.setAlignment(1);
        this.f61910z.addActor(this.A);
    }

    public final void R0() {
        Group group = new Group();
        this.f61908x = group;
        group.setSize(600.0f, 100.0f);
        this.f61908x.setTransform(false);
        this.f61908x.setPosition(240.0f, 360.0f);
        this.f61906v.addActor(this.f61908x);
        Group group2 = new Group();
        this.f61909y = group2;
        group2.setSize(100.0f, 100.0f);
        this.f61909y.setTransform(false);
        this.f61909y.setPosition(300.0f, 50.0f, 1);
        this.f61908x.addActor(this.f61909y);
        Image image = new Image(q7.d.i().p("games/shuffleboard/atlas0/fx_direction2.png"));
        image.setPosition(100.0f, 50.0f, 8);
        this.f61909y.addActor(image);
        Image image2 = new Image(q7.d.i().p("games/shuffleboard/atlas0/fx_direction2.png"));
        image2.setOrigin(1);
        image2.setScaleX(-1.0f);
        image2.setPosition(0.0f, 50.0f, 16);
        this.f61909y.addActor(image2);
        this.f61909y.addListener(new b());
    }

    public final void S0() {
        int i10 = 0;
        while (i10 < 2) {
            String str = i10 == 0 ? "checker_blue.png" : "checker_red.png";
            float f10 = i10 == 0 ? 120.0f : 960.0f;
            for (int i11 = 0; i11 < 3; i11++) {
                Image image = new Image(q7.d.i().p("games/shuffleboard/atlas0/" + str));
                image.setTouchable(Touchable.disabled);
                image.setPosition(f10, (((float) (2 - i11)) * 100.0f) + 200.0f + 50.0f, 1);
                this.f61906v.addActor(image);
                this.D[i10][i11] = image;
            }
            i10++;
        }
    }

    public final void T0() {
        this.J = false;
        Group group = this.f61906v;
        group.addAction(Actions.sequence(Actions.moveTo(group.getX(), 0.0f, 0.4f), Actions.run(new e())));
    }

    @Override // com.mygdx.screen.a
    public void U() {
        World world = this.B;
        if (world != null) {
            world.dispose();
            this.B = null;
        }
    }

    public final void U0() {
        this.J = false;
        this.f61906v.clearActions();
        Group group = this.f61906v;
        group.addAction(Actions.sequence(Actions.moveTo(group.getX(), h1(), 1.0f), Actions.moveTo(this.f61906v.getX(), 0.0f, 1.0f), Actions.run(new d())));
    }

    public final void V0() {
        for (List<u8.a> list : this.C) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                u8.a aVar = list.get(i10);
                if (!aVar.J() && aVar.H().k() && aVar.H().l()) {
                    float x10 = aVar.getX(1);
                    float y10 = aVar.getY(1);
                    if (x10 < 190.0f || x10 > 890.0f || y10 < 150.0f || y10 > 3300.0f) {
                        float f10 = x10 - 40.5f;
                        float f11 = y10 - 43.5f;
                        if (f10 < 190.0f) {
                            f10 = 109.0f;
                        }
                        float f12 = 81.0f + f10 <= 890.0f ? f10 : 890.0f;
                        if (f11 < 150.0f) {
                            f11 = 63.0f;
                        }
                        aVar.F(f12 + 40.5f, (87.0f + f11 <= 3300.0f ? f11 : 3300.0f) + 43.5f);
                    }
                }
            }
        }
    }

    public final Body W0() {
        BodyDef bodyDef = new BodyDef();
        bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
        bodyDef.f33434f = 1.0f;
        bodyDef.f33435g = 1.0f;
        bodyDef.f33440l = false;
        Body bodyD = this.B.d(bodyDef);
        CircleShape circleShape = new CircleShape();
        circleShape.d(0.3f);
        m3.d dVar = new m3.d();
        dVar.f68076a = circleShape;
        dVar.f68079d = 1.0f;
        dVar.f68077b = 1.0f;
        dVar.f68078c = 0.5f;
        bodyD.c(dVar);
        circleShape.dispose();
        return bodyD;
    }

    public final void X0(float f10) {
        this.f61909y.setX(Math.min(600.0f, Math.max(0.0f, this.f61909y.getX(1) + (f10 - 50.0f))), 1);
    }

    public final void Z0() {
        this.f61910z.clearActions();
        this.f61910z.addAction(Actions.alpha(0.0f, 0.4f));
    }

    public final void a1() {
        u8.a aVar = new u8.a("games/shuffleboard/atlas0/", W0());
        aVar.addListener(new c(aVar));
        this.f61907w.addActor(aVar);
        aVar.M(this.F);
        this.E = aVar;
        List<u8.a> list = this.C.get(this.F - 1);
        list.add(aVar);
        this.G++;
        this.D[this.F - 1][list.size() - 1].setVisible(false);
        this.f61909y.setVisible(true);
        this.f61909y.setPosition(300.0f, 50.0f, 1);
        this.H = false;
        c1(f9.c.b("player" + this.F + "_turn"));
        e1();
    }

    public final int b1(u8.a aVar) {
        if (aVar.J()) {
            return 0;
        }
        float x10 = aVar.getX(1);
        float y10 = aVar.getY(1);
        if (x10 < 215.0f || x10 > 865.0f || y10 < 2980.0f || y10 > 3280.0f) {
            return (x10 < 215.0f || x10 > 865.0f || y10 < 2680.0f || y10 > 2980.0f) ? 1 : 2;
        }
        return 3;
    }

    public final void d1(u8.a aVar, Vector2 vector2) {
        this.f61909y.setVisible(false);
        Z0();
        aVar.P(vector2);
        this.H = true;
    }

    public final void e1() {
        this.f61910z.clearActions();
        this.f61910z.getColor().f32883a = 0.0f;
        this.f61910z.setVisible(true);
        this.f61910z.addAction(Actions.alpha(1.0f, 0.8f));
    }

    public final void f1(u8.a aVar, int i10) {
        q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        Label label = new Label("+" + aVar.I(), new Label.LabelStyle(q7.d.i().h("font"), new Color(-10079233)));
        label.setAlignment(1);
        label.pack();
        label.setPosition(aVar.getX(1), aVar.getY(1), 1);
        label.getColor().f32883a = 0.0f;
        label.setTouchable(Touchable.disabled);
        this.f61906v.addActor(label);
        label.addAction(Actions.sequence(Actions.delay(i10 * 0.2f), Actions.parallel(Actions.moveBy(0.0f, 100.0f, 0.6f), Actions.alpha(1.0f, 0.6f)), Actions.delay(1.0f), Actions.alpha(0.0f, 0.6f), Actions.removeActor()));
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        g1();
    }

    public final float h1() {
        return this.f60783b.h() - 3470.0f;
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    public final void j1(float f10) {
        if (!this.J || this.E == null) {
            return;
        }
        float fMax = Math.max(h1(), Math.min(0.0f, (this.f60783b.h() / 2.0f) - this.E.getY(1)));
        Group group = this.f61906v;
        group.setY(group.getY() + ((fMax - this.f61906v.getY()) * Math.min(1.0f, f10 * 5.0f)));
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "shuffleboard", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        m3.a.a();
        Group group = new Group();
        this.f61906v = group;
        group.setSize(1080.0f, 3470.0f);
        this.f61906v.setTransform(false);
        this.f61906v.setPosition((this.f60783b.i() - 1080.0f) / 2.0f, 0.0f);
        this.f60784c.addActor(this.f61906v);
        Image image = new Image(q7.d.i().p("games/shuffleboard/texture/bg_shfboard.jpg"));
        image.setSize(1080.0f, 3470.0f);
        image.setTouchable(Touchable.disabled);
        this.f61906v.addActor(image);
        P0();
        this.B = new World(new Vector2(0.0f, 0.0f), true);
        R0();
        Group group2 = new Group();
        this.f61907w = group2;
        group2.setSize(1080.0f, 3470.0f);
        this.f61907w.setTransform(false);
        this.f61907w.setTouchable(Touchable.childrenOnly);
        this.f61906v.addActor(this.f61907w);
        Q0();
        S0();
        this.f60784c.addAction(new a());
    }
}
