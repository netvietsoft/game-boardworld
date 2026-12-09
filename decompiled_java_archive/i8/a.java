package i8;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.m0;
import com.mygdx.screen.mole.MoleScreen;
import d3.g;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float[] f66173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m0 f66174i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MoleScreen f66175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f66176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ShapeRenderer f66177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Image f66179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Image f66180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f66181g = 0;

    /* JADX INFO: renamed from: i8.a$a, reason: collision with other inner class name */
    public class C1539a extends Image {
        public C1539a(n nVar) {
            super(nVar);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Image, com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
        public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
            a.this.L(aVar);
            super.draw(aVar, f10);
            a.this.P(aVar);
        }
    }

    public class b extends ClickListener {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            a.this.S();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.T();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.O();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f66175a.T0();
            a.this.N();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.O();
        }
    }

    static {
        float[] fArr = {96.0f, 30.0f, 124.0f, 30.0f, 150.0f, 34.0f, 174.0f, 43.0f, 189.0f, 52.0f, 203.0f, 65.0f, 209.0f, 77.0f, 209.0f, 87.0f, 226.0f, 87.0f, 226.0f, -130.0f, -1.0f, -118.0f, 0.0f, 87.0f, 17.0f, 87.0f, 19.0f, 76.0f, 30.0f, 59.0f, 40.0f, 51.0f, 57.0f, 40.0f, 73.0f, 35.0f};
        f66173h = fArr;
        f66174i = new com.badlogic.gdx.math.a().c(fArr);
    }

    public a(MoleScreen moleScreen, String str, int i10, float f10, float f11, ShapeRenderer shapeRenderer) {
        this.f66175a = moleScreen;
        this.f66176b = str;
        this.f66178d = i10;
        this.f66177c = shapeRenderer;
        setSize(226.0f, 153.0f);
        setPosition(f10, f11);
        Actor image = new Image(q7.d.i().p(str + "buc_2.png"));
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        addActor(image);
        C1539a c1539a = new C1539a(q7.d.i().p(str + "kat1.png"));
        this.f66179e = c1539a;
        c1539a.setSize(197.0f, 215.0f);
        c1539a.setPosition(14.5f, -70.0f);
        addActor(c1539a);
        Actor image2 = new Image(q7.d.i().p(str + "buc_1.png"));
        image2.setTouchable(touchable);
        addActor(image2);
        Image image3 = new Image(q7.d.i().p(str + "hammer.png"));
        this.f66180f = image3;
        image3.setOrigin(20);
        image3.setPosition(88.0f, 200.0f);
        image3.setTouchable(touchable);
        image3.setVisible(false);
        addActor(image3);
        addListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(com.badlogic.gdx.graphics.g2d.a aVar) {
        aVar.a();
        int i10 = this.f66178d + 1;
        g.f64393g.b(2960);
        g.f64393g.y(519, i10, 255);
        g.f64393g.g0(7680, 7680, 7681);
        int i11 = 0;
        g.f64393g.a(false, false, false, false);
        this.f66177c.E(aVar.q());
        this.f66177c.A(aVar.t());
        this.f66177c.F(ShapeRenderer.ShapeType.Filled);
        while (true) {
            m0 m0Var = f66174i;
            if (i11 >= m0Var.f33687b) {
                this.f66177c.a();
                g.f64393g.a(true, true, true, true);
                g.f64393g.y(517, i10, 255);
                g.f64393g.g0(7680, 7680, 7680);
                aVar.C();
                return;
            }
            int iF = m0Var.f(i11) * 2;
            int iF2 = m0Var.f(i11 + 1) * 2;
            int iF3 = m0Var.f(i11 + 2) * 2;
            ShapeRenderer shapeRenderer = this.f66177c;
            float[] fArr = f66173h;
            shapeRenderer.Q(fArr[iF], fArr[iF + 1], fArr[iF2], fArr[iF2 + 1], fArr[iF3], fArr[iF3 + 1]);
            i11 += 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        if (this.f66181g == 1) {
            M();
        } else {
            setTouchable(Touchable.enabled);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        R("kat2");
        this.f66181g = 0;
        this.f66179e.addAction(Actions.moveTo(14.5f, -70.0f, 0.2f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(com.badlogic.gdx.graphics.g2d.a aVar) {
        aVar.a();
        g.f64393g.R(2960);
        aVar.C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        R("kat1");
        this.f66181g = 1;
        this.f66179e.addAction(Actions.moveTo(14.5f, 30.0f, 0.2f));
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
    }

    public final void M() {
        R("kat" + com.badlogic.gdx.math.f.u(3, 4));
        this.f66181g = 2;
        q7.d.i().s("menu/sound/boing.mp3").play();
        this.f66179e.clearActions();
        setTouchable(Touchable.disabled);
        this.f66175a.O0();
        this.f66179e.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f())));
    }

    public boolean Q() {
        return this.f66181g == 0;
    }

    public final void R(String str) {
        this.f66179e.setDrawable(new TextureRegionDrawable(q7.d.i().p(this.f66176b + str + ".png")));
        this.f66179e.setSize(197.0f, 215.0f);
    }

    public final void S() {
        this.f66180f.setRotation(0.0f);
        this.f66180f.setVisible(true);
        setTouchable(Touchable.disabled);
        this.f66180f.clearActions();
        this.f66180f.addAction(Actions.sequence(Actions.rotateTo(50.0f, 0.1f, com.badlogic.gdx.math.d.f33354h), Actions.run(new e()), Actions.delay(0.4f), Actions.visible(false)));
    }

    public void reset() {
        this.f66179e.clearActions();
        this.f66180f.clearActions();
        this.f66180f.setVisible(false);
        this.f66179e.setPosition(14.5f, -70.0f);
        R("kat2");
        this.f66181g = 0;
        setTouchable(Touchable.enabled);
    }

    public void start() {
        this.f66179e.clearActions();
        setTouchable(Touchable.enabled);
        this.f66179e.addAction(Actions.sequence(Actions.delay(com.badlogic.gdx.math.f.s(0.6f, 1.3f)), Actions.run(new c()), Actions.delay(0.8f), Actions.run(new d())));
    }
}
