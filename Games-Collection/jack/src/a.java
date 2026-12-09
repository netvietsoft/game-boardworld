package f8;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.m0;
import com.mygdx.screen.jack.JackScreen;
import d3.g;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[] f65201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final m0 f65202j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JackScreen f65203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ShapeRenderer f65204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Image f65206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Image f65207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Image f65208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f65209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f65210h;

    /* JADX INFO: renamed from: f8.a$a, reason: collision with other inner class name */
    public class C1522a extends Image {
        public C1522a(n nVar) {
            super(nVar);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Image, com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
        public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
            a.this.H(aVar);
            super.draw(aVar, f10);
            a.this.I(aVar);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JackScreen f65212a;

        public b(JackScreen jackScreen) {
            this.f65212a = jackScreen;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f65212a.W0(a.this);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JackScreen f65214a;

        public c(JackScreen jackScreen) {
            this.f65214a = jackScreen;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f65214a.V0(a.this);
        }
    }

    public class d extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f65216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f65217b;

        public d(Image image, Runnable runnable) {
            this.f65216a = image;
            this.f65217b = runnable;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            this.f65216a.setVisible(false);
            this.f65217b.run();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f65203a.U0();
        }
    }

    static {
        float[] fArr = {24.0f, 26.0f, 5.0f, 43.0f, 35.0f, 16.0f, 45.0f, 11.0f, 61.0f, 11.0f, 71.0f, 13.0f, 82.0f, 20.0f, 89.0f, 29.0f, 93.0f, 38.0f, 94.0f, 46.0f, 94.0f, 54.0f, 92.0f, 63.0f, 85.0f, 76.0f, 102.0f, 78.0f, 142.0f, -93.0f, 76.0f, -130.0f, -7.0f, 33.0f};
        f65201i = fArr;
        f65202j = new com.badlogic.gdx.math.a().c(fArr);
    }

    public a(JackScreen jackScreen, int i10, boolean z10, ShapeRenderer shapeRenderer) {
        this.f65203a = jackScreen;
        this.f65205c = i10;
        this.f65204b = shapeRenderer;
        setSize(101.0f, 98.0f);
        setOrigin(1);
        if (z10) {
            setScaleX(-1.0f);
        }
        addActor(new Image(q7.d.i().p("games/jack/atlas0/hole_left.png")));
        C1522a c1522a = new C1522a(q7.d.i().p("games/jack/atlas0/carrot1.png"));
        this.f65206d = c1522a;
        c1522a.setOrigin(1);
        c1522a.setPosition(-64.0f, -18.0f);
        c1522a.setTouchable(Touchable.disabled);
        c1522a.setVisible(false);
        addActor(c1522a);
        this.f65207e = N(new b(jackScreen));
        this.f65208f = N(new c(jackScreen));
    }

    public final void H(com.badlogic.gdx.graphics.g2d.a aVar) {
        aVar.a();
        int i10 = this.f65205c + 1;
        g.f64393g.b(2960);
        g.f64393g.y(519, i10, 255);
        g.f64393g.g0(7680, 7680, 7681);
        int i11 = 0;
        g.f64393g.a(false, false, false, false);
        this.f65204b.E(aVar.q());
        this.f65204b.A(aVar.t());
        this.f65204b.F(ShapeRenderer.ShapeType.Filled);
        while (true) {
            m0 m0Var = f65202j;
            if (i11 >= m0Var.f33687b) {
                this.f65204b.a();
                g.f64393g.a(true, true, true, true);
                g.f64393g.y(517, i10, 255);
                g.f64393g.g0(7680, 7680, 7680);
                aVar.C();
                return;
            }
            int iF = m0Var.f(i11) * 2;
            int iF2 = m0Var.f(i11 + 1) * 2;
            int iF3 = m0Var.f(i11 + 2) * 2;
            ShapeRenderer shapeRenderer = this.f65204b;
            float[] fArr = f65201i;
            shapeRenderer.Q(fArr[iF], fArr[iF + 1], fArr[iF2], fArr[iF2 + 1], fArr[iF3], fArr[iF3 + 1]);
            i11 += 3;
        }
    }

    public final void I(com.badlogic.gdx.graphics.g2d.a aVar) {
        aVar.a();
        g.f64393g.R(2960);
        aVar.C();
    }

    public void J() {
        this.f65207e.setVisible(false);
        this.f65208f.setVisible(false);
    }

    public void K() {
        this.f65210h = true;
        q7.d.i().s("games/jack/sound/ev_throw_" + f.u(1, 3) + ".mp3").play();
        this.f65206d.clearActions();
        this.f65206d.setVisible(true);
        this.f65206d.setScale(0.0f);
        this.f65206d.setPosition(-164.0f, 82.0f);
        this.f65206d.addAction(Actions.sequence(Actions.scaleTo(1.0f, 1.0f, 0.2f, com.badlogic.gdx.math.d.O), Actions.moveTo(-64.0f, -18.0f, 0.1f), Actions.run(new e())));
    }

    public boolean L() {
        return this.f65209g;
    }

    public boolean M() {
        return this.f65210h;
    }

    public final Image N(Runnable runnable) {
        Image image = new Image(q7.d.i().p("games/jack/atlas0/effect0.png"));
        image.setPosition(50.5f, 49.0f, 1);
        image.setVisible(false);
        image.addListener(new d(image, runnable));
        addActor(image);
        return image;
    }

    public void O() {
        this.f65210h = false;
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        this.f65206d.clearActions();
        this.f65206d.addAction(Actions.sequence(Actions.moveTo(-164.0f, 82.0f, 0.1f), Actions.scaleTo(0.0f, 0.0f, 0.2f, com.badlogic.gdx.math.d.N), Actions.visible(false)));
        this.f65203a.b1(localToStageCoordinates(new Vector2(-38.0f, 121.0f)));
    }

    public void P(boolean z10) {
        this.f65209g = z10;
    }

    public void Q() {
        this.f65210h = true;
        this.f65206d.clearActions();
        this.f65206d.setVisible(true);
        this.f65206d.setScale(1.0f);
        this.f65206d.setPosition(-64.0f, -18.0f);
    }

    public void R() {
        this.f65208f.setVisible(true);
    }

    public void S() {
        this.f65207e.setVisible(true);
    }

    public void reset() {
        this.f65209g = false;
        this.f65210h = false;
        this.f65206d.clearActions();
        this.f65206d.setVisible(false);
        this.f65206d.setScale(1.0f);
        this.f65206d.setPosition(-64.0f, -18.0f);
        J();
    }
}
