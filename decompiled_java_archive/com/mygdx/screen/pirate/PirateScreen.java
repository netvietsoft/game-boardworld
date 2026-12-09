package com.mygdx.screen.pirate;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter;
import com.ironsource.U3;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mygdx.screen.BaseGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class PirateScreen extends BaseGameScreen {
    public static final float[][] P = {new float[]{1.0f, 0.0f, 152.0f, 765.0f, -95.0f, -8.0f}, new float[]{2.0f, 0.0f, 137.0f, 486.0f, -100.0f, -10.0f}, new float[]{3.0f, 0.0f, 183.0f, 193.0f, -113.0f, -5.0f}, new float[]{4.0f, 0.0f, 355.0f, 739.0f, -96.0f, -3.0f}, new float[]{5.0f, 0.0f, 343.0f, 451.0f, -93.0f, -13.0f}, new float[]{6.0f, 0.0f, 364.0f, 166.0f, -102.0f, -15.0f}, new float[]{1.0f, 1.0f, 785.0f, 765.0f, -95.0f, 0.0f}, new float[]{2.0f, 1.0f, 800.0f, 485.0f, -101.0f, -12.0f}, new float[]{3.0f, 1.0f, 762.0f, 194.0f, -108.0f, -12.0f}, new float[]{4.0f, 1.0f, 582.0f, 737.0f, -98.0f, -14.0f}, new float[]{5.0f, 1.0f, 595.0f, 452.0f, -94.0f, -17.0f}, new float[]{6.0f, 1.0f, 573.0f, 164.0f, -105.0f, -11.0f}};
    public static final float[][] Q = {new float[]{50.0f, 15.0f, 58.0f, 87.0f, 71.0f, 150.0f, 185.0f, 185.0f, 128.0f, -73.0f}, new float[]{64.0f, 9.0f, 58.0f, 99.0f, 57.0f, 154.0f, 170.0f, 184.0f, 112.0f, -74.0f}, new float[]{79.0f, 17.0f, 55.0f, 89.0f, 39.0f, 151.0f, 139.0f, 184.0f, 165.0f, -57.0f}, new float[]{57.0f, 17.0f, 63.0f, 98.0f, 68.0f, 150.0f, 139.0f, 184.0f, 165.0f, -57.0f}, new float[]{69.0f, 10.0f, 65.0f, 83.0f, 65.0f, 160.0f, 148.0f, 184.0f, 165.0f, -57.0f}, new float[]{75.0f, 21.0f, 62.0f, 95.0f, 57.0f, 147.0f, 139.0f, 184.0f, 165.0f, -57.0f}, new float[]{47.0f, 16.0f, 58.0f, 87.0f, 70.0f, 150.0f, 179.0f, 184.0f, 112.0f, -74.0f}, new float[]{63.0f, 6.0f, 57.0f, 83.0f, 56.0f, 154.0f, 165.0f, 184.0f, 118.0f, -75.0f}, new float[]{85.0f, 16.0f, 59.0f, 90.0f, 42.0f, 152.0f, 139.0f, 184.0f, 165.0f, -57.0f}, new float[]{55.0f, 18.0f, 61.0f, 89.0f, 68.0f, 155.0f, 139.0f, 184.0f, 165.0f, -57.0f}, new float[]{66.0f, 9.0f, 63.0f, 82.0f, 65.0f, 158.0f, 147.0f, 184.0f, 165.0f, -57.0f}, new float[]{72.0f, 25.0f, 60.0f, 89.0f, 53.0f, 153.0f, 139.0f, 184.0f, 165.0f, -57.0f}};
    public o7.e A;
    public com.badlogic.gdx.graphics.g2d.f B;
    public final SlotConfig[] C;
    public boolean D;
    public int E;
    public String F;
    public int G;
    public boolean H;
    public o7.a I;
    public o7.a J;
    public Label K;
    public final Vector2 L;
    public final Vector2 M;
    public final Vector2 N;
    public final Vector2 O;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61774v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Image f61775w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<p8.a> f61776x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<p8.a> f61777y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public o7.a f61778z;

    public static class SlotConfig {
        public int id;
        public float knifeX;
        public float knifeY;
        public float[] maskVertices;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f61779x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f61780y;
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PirateScreen.this.b1();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PirateScreen.this.a1();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PirateScreen.this.e1();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PirateScreen.this.f61775w.setZIndex(1);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p8.a f61785a;

        public e(p8.a aVar) {
            this.f61785a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61785a.R();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PirateScreen.this.O0();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PirateScreen.this.Z0();
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PirateScreen.this.f61775w.toFront();
        }
    }

    public class i implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PirateScreen.this.q0();
                PirateScreen.this.a1();
            }
        }

        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PirateScreen.this.B0(new a());
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PirateScreen.this.f1();
        }
    }

    public PirateScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61776x = new com.badlogic.gdx.utils.b<>();
        this.f61777y = new com.badlogic.gdx.utils.b<>();
        this.C = new SlotConfig[P.length];
        this.D = false;
        this.E = -1;
        this.F = "SLOT";
        this.G = 0;
        this.H = true;
        this.L = new Vector2();
        this.M = new Vector2();
        this.N = new Vector2();
        this.O = new Vector2();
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
    private void Q0() throws Throwable {
        com.badlogic.gdx.graphics.g2d.f fVar = new com.badlogic.gdx.graphics.g2d.f();
        this.B = fVar;
        fVar.J(d3.g.f64391e.a("games/pirate/particle/cloudExplosion.p"), d3.g.f64391e.a("games/pirate/particle"));
        this.B.S(1.3f);
        Group group = new Group();
        this.f61774v = group;
        group.setSize(1023.0f, 1065.0f);
        this.f61774v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61774v);
        Image image = new Image(q7.d.i().p("games/pirate/atlas0/barrel2.png"));
        image.setPosition(511.5f, 1095.0f, 2);
        this.f61774v.addActor(image);
        Image image2 = new Image(q7.d.i().p("games/pirate/atlas0/pirate1b.png"));
        this.f61775w = image2;
        image2.setOrigin(1);
        this.f61775w.setPosition(511.5f, 50.0f, 4);
        this.f61774v.addActor(this.f61775w);
        this.f61774v.addActor(new Image(q7.d.i().p("games/pirate/atlas0/barrel1.png")));
        if (this.f60786e == null) {
            this.f60786e = new ShapeRenderer();
        }
        Group group2 = new Group();
        group2.setSize(1023.0f, 1065.0f);
        int i10 = 0;
        while (true) {
            float[][] fArr = P;
            if (i10 >= fArr.length) {
                this.f61774v.addActor(group2);
                o7.e eVar = new o7.e(this.B);
                this.A = eVar;
                this.f61774v.addActor(eVar);
                return;
            }
            SlotConfig slotConfig = this.C[i10];
            float[] fArr2 = fArr[i10];
            p8.a aVar = new p8.a(this, i10, (int) fArr2[0], fArr2[1] == 1.0f, slotConfig.knifeX, slotConfig.knifeY, slotConfig.maskVertices, this.f60786e);
            aVar.setPosition(slotConfig.f61779x, slotConfig.f61780y);
            aVar.V();
            this.f61776x.a(aVar);
            this.f61777y.a(aVar);
            group2.addActor(aVar);
            i10++;
        }
    }

    private void S0(float f10) {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green3.png");
        this.f61778z = new o7.a(nVarP, nVarP.c(), nVarP.b(), new c());
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_start.png"));
        image.setPosition((nVarP.c() / 2.0f) + 10.0f, nVarP.b() / 2.0f, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        this.f61778z.addActor(image);
        this.f61778z.setPosition((f10 / 2.0f) - (nVarP.c() / 2.0f), 0.0f, 10);
        this.f61778z.setTouchable(touchable);
        this.f60784c.addActor(this.f61778z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1() {
        Y0();
        c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() {
        com.badlogic.gdx.utils.b.C0105b<p8.a> it = this.f61776x.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        com.badlogic.gdx.utils.b<p8.a> bVar = this.f61776x;
        bVar.get(com.badlogic.gdx.math.f.u(0, bVar.f33589b - 1)).T();
        this.f61774v.setTouchable(Touchable.enabled);
        P0();
        q7.d.i().s("games/pirate/sound/ready.mp3").play();
    }

    public final void N0(o7.a aVar, String str, float f10, float f11) {
        Label label = new Label(str, new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(0.8f);
        label.setAlignment(1);
        label.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
    }

    public final void O0() {
        this.f61778z.clearActions();
        this.f61778z.addAction(Actions.sequence(Actions.delay(0.1f), Actions.moveToAligned(this.f60783b.i() / 2.0f, 500.0f, 1, 0.2f), Actions.touchable(Touchable.enabled)));
    }

    public final void P0() {
        this.f61778z.setTouchable(Touchable.disabled);
        this.f61778z.clearActions();
        this.f61778z.addAction(Actions.sequence(Actions.delay(0.1f), Actions.moveToAligned((this.f60783b.i() / 2.0f) - (this.f61778z.getWidth() / 2.0f), 0.0f, 10, 0.2f)));
    }

    public final void R0() {
        if (d3.g.f64387a.getType() != Application.ApplicationType.Desktop) {
            return;
        }
        o7.a aVar = new o7.a(q7.d.i().l("shared/atlas0/bt128.png", 50, 50, 50, 50), 140.0f, 60.0f, new j());
        this.I = aVar;
        aVar.I().setColor(new Color(0.2f, 0.6f, 0.2f, 1.0f));
        this.I.setPosition(20.0f, 50.0f, 12);
        N0(this.I, "Edit", 140.0f, 60.0f);
        this.f60784c.addActor(this.I);
        o7.a aVar2 = new o7.a(q7.d.i().l("shared/atlas0/bt128.png", 50, 50, 50, 50), 140.0f, 60.0f, new a());
        this.J = aVar2;
        aVar2.I().setColor(new Color(0.8f, 0.3f, 0.2f, 1.0f));
        this.J.setPosition(180.0f, 50.0f, 12);
        this.J.setVisible(false);
        N0(this.J, "Save", 140.0f, 60.0f);
        this.f60784c.addActor(this.J);
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.YELLOW));
        this.K = label;
        label.setFontScale(0.6f);
        this.K.setAlignment(8);
        this.K.setPosition(20.0f, 125.0f);
        this.K.setVisible(false);
        this.f60784c.addActor(this.K);
    }

    public final void T0() {
        int i10;
        p8.a aVar = this.f61776x.get(this.E);
        float[] fArr = this.C[this.E].maskVertices;
        float width = aVar.getWidth();
        float height = aVar.getHeight();
        this.L.set(0.0f, 0.0f);
        this.M.set(width, 0.0f);
        this.N.set(width, height);
        this.O.set(0.0f, height);
        aVar.localToStageCoordinates(this.L);
        aVar.localToStageCoordinates(this.M);
        aVar.localToStageCoordinates(this.N);
        aVar.localToStageCoordinates(this.O);
        this.f60786e.E(this.f60784c.getCamera().f32909f);
        this.f60786e.F(ShapeRenderer.ShapeType.Line);
        this.f60786e.setColor(Color.RED);
        ShapeRenderer shapeRenderer = this.f60786e;
        Vector2 vector2 = this.L;
        float f10 = vector2.f33321x;
        float f11 = vector2.f33322y;
        Vector2 vector3 = this.M;
        shapeRenderer.I(f10, f11, vector3.f33321x, vector3.f33322y);
        ShapeRenderer shapeRenderer2 = this.f60786e;
        Vector2 vector4 = this.M;
        float f12 = vector4.f33321x;
        float f13 = vector4.f33322y;
        Vector2 vector5 = this.N;
        shapeRenderer2.I(f12, f13, vector5.f33321x, vector5.f33322y);
        ShapeRenderer shapeRenderer3 = this.f60786e;
        Vector2 vector6 = this.N;
        float f14 = vector6.f33321x;
        float f15 = vector6.f33322y;
        Vector2 vector7 = this.O;
        shapeRenderer3.I(f14, f15, vector7.f33321x, vector7.f33322y);
        ShapeRenderer shapeRenderer4 = this.f60786e;
        Vector2 vector8 = this.O;
        float f16 = vector8.f33321x;
        float f17 = vector8.f33322y;
        Vector2 vector9 = this.L;
        shapeRenderer4.I(f16, f17, vector9.f33321x, vector9.f33322y);
        int length = fArr.length / 2;
        this.f60786e.setColor(Color.GREEN);
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            int i13 = i12 % length;
            this.L.set(aVar.Q(i11), fArr[(i11 * 2) + 1]);
            this.M.set(aVar.Q(i13), fArr[(i13 * 2) + 1]);
            aVar.localToStageCoordinates(this.L);
            aVar.localToStageCoordinates(this.M);
            ShapeRenderer shapeRenderer5 = this.f60786e;
            Vector2 vector10 = this.L;
            float f18 = vector10.f33321x;
            float f19 = vector10.f33322y;
            Vector2 vector11 = this.M;
            shapeRenderer5.I(f18, f19, vector11.f33321x, vector11.f33322y);
            i11 = i12;
        }
        this.f60786e.a();
        if (!"MASK".equals(this.F) || (i10 = this.G) >= length) {
            return;
        }
        this.L.set(aVar.Q(i10), fArr[(this.G * 2) + 1]);
        aVar.localToStageCoordinates(this.L);
        this.f60786e.F(ShapeRenderer.ShapeType.Filled);
        this.f60786e.setColor(Color.YELLOW);
        ShapeRenderer shapeRenderer6 = this.f60786e;
        Vector2 vector12 = this.L;
        shapeRenderer6.K(vector12.f33321x - 5.0f, vector12.f33322y - 5.0f, 10.0f, 10.0f);
        this.f60786e.a();
        this.f60786e.F(ShapeRenderer.ShapeType.Line);
        this.f60786e.setColor(Color.RED);
        ShapeRenderer shapeRenderer7 = this.f60786e;
        Vector2 vector13 = this.L;
        shapeRenderer7.K(vector13.f33321x - 5.0f, vector13.f33322y - 5.0f, 10.0f, 10.0f);
        this.f60786e.a();
    }

    @Override // com.mygdx.screen.a
    public void U() {
        com.badlogic.gdx.graphics.g2d.f fVar = this.B;
        if (fVar != null) {
            fVar.dispose();
            this.B = null;
        }
    }

    public final void U0() {
        int i10 = 0;
        if (d3.g.f64390d.p(47)) {
            this.F = "SLOT";
            g1();
        } else if (d3.g.f64390d.p(39)) {
            this.F = "KNIFE";
            this.f61776x.get(this.E).W();
            g1();
        } else if (d3.g.f64390d.p(41)) {
            this.F = "MASK";
            this.G = 0;
            this.f61776x.get(this.E).W();
            g1();
        }
        if ("MASK".equals(this.F)) {
            int length = this.C[this.E].maskVertices.length / 2;
            for (int i11 = 0; i11 < 5 && i11 < length; i11++) {
                if (d3.g.f64390d.p(i11 + 7)) {
                    this.G = i11;
                    g1();
                }
            }
        }
        if (d3.g.f64390d.p(62)) {
            b1();
        }
        int i12 = (d3.g.f64390d.b(59) || d3.g.f64390d.b(60)) ? 10 : 1;
        int i13 = d3.g.f64390d.p(21) ? -i12 : d3.g.f64390d.p(22) ? i12 : 0;
        if (d3.g.f64390d.p(19)) {
            i10 = i12;
        } else if (d3.g.f64390d.p(20)) {
            i10 = -i12;
        }
        if (i13 == 0 && i10 == 0) {
            return;
        }
        p8.a aVar = this.f61776x.get(this.E);
        SlotConfig slotConfig = this.C[this.E];
        if ("SLOT".equals(this.F)) {
            aVar.moveBy(i13, i10);
            slotConfig.f61779x = aVar.getX();
            slotConfig.f61780y = aVar.getY();
        } else if ("KNIFE".equals(this.F)) {
            aVar.I(i13, i10);
            slotConfig.knifeX = aVar.L();
            slotConfig.knifeY = aVar.M();
        } else if ("MASK".equals(this.F)) {
            aVar.J(this.G, i13, i10);
        }
        g1();
    }

    public final void V0() {
        float[][] fArr;
        int i10 = 0;
        while (true) {
            fArr = P;
            if (i10 >= fArr.length) {
                break;
            }
            SlotConfig slotConfig = new SlotConfig();
            slotConfig.id = i10;
            float[] fArr2 = fArr[i10];
            slotConfig.f61779x = fArr2[2];
            slotConfig.f61780y = fArr2[3];
            slotConfig.knifeX = fArr2[4];
            slotConfig.knifeY = fArr2[5];
            slotConfig.maskVertices = (float[]) Q[i10].clone();
            this.C[i10] = slotConfig;
            i10++;
        }
        i3.a aVarA = d3.g.f64391e.a("games/pirate/slots_config.json");
        if (aVarA.c()) {
            try {
                Json json = new Json();
                json.setIgnoreUnknownFields(true);
                SlotConfig[] slotConfigArr = (SlotConfig[]) json.fromJson(SlotConfig[].class, aVarA.n(C.UTF8_NAME));
                if (slotConfigArr == null || slotConfigArr.length != fArr.length) {
                    return;
                }
                System.arraycopy(slotConfigArr, 0, this.C, 0, fArr.length);
                for (int i11 = 0; i11 < P.length; i11++) {
                    SlotConfig slotConfig2 = this.C[i11];
                    if (slotConfig2.maskVertices == null) {
                        slotConfig2.maskVertices = (float[]) Q[i11].clone();
                    }
                }
                d3.g.f64387a.log("PirateScreen", "Đã tải cấu hình slot từ games/pirate/slots_config.json");
            } catch (Exception e10) {
                d3.g.f64387a.a("PirateScreen", "Lỗi đọc slots_config.json, dùng mặc định.", e10);
            }
        }
    }

    public void W0() {
        q7.d.i().s("games/pirate/sound/ev_hit_" + com.badlogic.gdx.math.f.u(1, 3) + ".mp3").play();
        this.f60784c.getRoot().addAction(new o7.f(0.4f));
    }

    public void X0(p8.a aVar) {
        if (this.D) {
            this.E = this.f61776x.l(aVar, true);
            g1();
            return;
        }
        aVar.O();
        this.f61777y.a(aVar);
        if (aVar.P()) {
            this.f61774v.setTouchable(Touchable.disabled);
            this.f61774v.addAction(Actions.sequence(Actions.delay(0.2f), Actions.run(new g())));
        }
    }

    public final void Y0() {
        this.f61775w.clearActions();
        this.f61775w.addAction(Actions.sequence(Actions.parallel(Actions.moveToAligned(511.5f, 1065.0f, 4, 0.6f), Actions.rotateTo(0.0f, 0.6f)), Actions.run(new d()), Actions.moveToAligned(511.5f, 712.5f, 4, 0.2f)));
    }

    public final void Z0() {
        q7.d.i().s("menu/sound/boing.mp3").play();
        this.f61775w.clearActions();
        this.f61775w.addAction(Actions.sequence(Actions.moveToAligned(511.5f, this.f60783b.h(), 4, 0.2f), Actions.run(new h()), Actions.delay(0.2f), Actions.parallel(Actions.moveToAligned(511.5f, -150.0f, 4, 0.6f, com.badlogic.gdx.math.d.R), Actions.rotateTo(90.0f, 0.6f)), Actions.run(new i())));
    }

    public final void b1() {
        try {
            Json json = new Json();
            json.setOutputType(JsonWriter.OutputType.json);
            d3.g.f64391e.c("games/pirate/slots_config.json").s(json.prettyPrint(this.C), false, C.UTF8_NAME);
            d3.g.f64387a.log("PirateScreen", "Đã lưu cấu hình slot vào games/pirate/slots_config.json");
            this.K.setText("Da luu games/pirate/slots_config.json");
        } catch (Exception e10) {
            d3.g.f64387a.a("PirateScreen", "Lỗi lưu slots_config.json", e10);
            this.K.setText("Loi khi luu JSON!");
        }
    }

    public final void c1() {
        com.badlogic.gdx.utils.b.C0105b<p8.a> it = this.f61776x.iterator();
        while (it.hasNext()) {
            it.next().N();
        }
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<p8.a> bVar = this.f61777y;
            int i11 = bVar.f33589b;
            if (i10 >= i11) {
                this.f61774v.addAction(Actions.sequence(Actions.delay((i11 * 0.1f) + 0.6f), Actions.run(new f())));
                this.f61777y.clear();
                return;
            } else {
                this.f61774v.addAction(Actions.sequence(Actions.delay(i10 * 0.1f), Actions.run(new e(bVar.get(i10)))));
                i10++;
            }
        }
    }

    public void d1(float f10, float f11) {
        this.A.d(f10, f11);
    }

    @Override // com.mygdx.screen.a, d3.l
    public void e(float f10) {
        d3.g.f64393g.n(1024);
        super.e(f10);
        if (this.D) {
            if (d3.g.f64390d.p(35)) {
                this.H = !this.H;
                com.badlogic.gdx.utils.b.C0105b<p8.a> it = this.f61776x.iterator();
                while (it.hasNext()) {
                    it.next().S(this.H);
                }
            }
            if (this.E >= 0) {
                U0();
                T0();
            }
        }
    }

    public final void f1() {
        boolean z10 = !this.D;
        this.D = z10;
        this.J.setVisible(z10);
        this.K.setVisible(this.D);
        if (!this.D) {
            this.I.I().setColor(new Color(0.2f, 0.6f, 0.2f, 1.0f));
            this.E = -1;
            this.f61774v.setTouchable(Touchable.disabled);
            this.f61777y.clear();
            com.badlogic.gdx.utils.b.C0105b<p8.a> it = this.f61776x.iterator();
            while (it.hasNext()) {
                p8.a next = it.next();
                next.V();
                this.f61777y.a(next);
            }
            a1();
            return;
        }
        this.f61774v.clearActions();
        this.f60784c.getRoot().setPosition(0.0f, 0.0f);
        this.f61774v.setTouchable(Touchable.enabled);
        this.H = true;
        com.badlogic.gdx.utils.b.C0105b<p8.a> it2 = this.f61776x.iterator();
        while (it2.hasNext()) {
            p8.a next2 = it2.next();
            next2.setTouchable(Touchable.enabled);
            next2.S(true);
        }
        this.I.I().setColor(new Color(0.8f, 0.2f, 0.2f, 1.0f));
        this.E = -1;
        this.F = "SLOT";
        g1();
    }

    public final void g1() {
        String str;
        Label label = this.K;
        if (label == null) {
            return;
        }
        int i10 = this.E;
        if (i10 < 0) {
            label.setText("Che do Edit: bam vao khe bat ky de chon.");
            return;
        }
        SlotConfig slotConfig = this.C[i10];
        if ("MASK".equals(this.F)) {
            str = " dinh[" + this.G + U3.j.f49343e;
        } else {
            str = "";
        }
        this.K.setText("Slot [" + this.E + "] muc tieu: " + this.F + str + "  (x=" + ((int) slotConfig.f61779x) + ", y=" + ((int) slotConfig.f61780y) + ", knife=" + ((int) slotConfig.knifeX) + "," + ((int) slotConfig.knifeY) + ")\nPhim: S=Slot  K=Kiem  M=Mask (phim 0-4 chon dinh)  G=An/hien glow.\nMui ten de di chuyen (SHIFT=10px). SPACE hoac nut Save de luu JSON.");
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "pirate", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/pirate/texture/bg_pirate.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() throws Throwable {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        V0();
        Q0();
        S0(fI);
        R0();
        float f10 = fI / 2.0f;
        this.f61774v.setPosition(f10, fH, 1);
        this.f61774v.addAction(Actions.sequence(Actions.moveToAligned(f10, (fH / 2.0f) - 200.0f, 1, 0.4f, com.badlogic.gdx.math.d.R), Actions.run(new b())));
    }
}
