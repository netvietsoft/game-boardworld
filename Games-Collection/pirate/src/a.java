package p8;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.pirate.PirateScreen;
import d3.g;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f70150n = {"blue", "cyan", "red"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PirateScreen f70151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f70152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f70154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ShapeRenderer f70155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f70156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f70157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f70158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Image f70159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Image f70160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f70161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f70162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f70163m;

    /* JADX INFO: renamed from: p8.a$a, reason: collision with other inner class name */
    public class C1601a extends Image {
        public C1601a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Image, com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
        public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
            a.this.H(aVar);
            super.draw(aVar, f10);
            a.this.K(aVar);
        }
    }

    public class b extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PirateScreen f70165a;

        public b(PirateScreen pirateScreen) {
            this.f70165a = pirateScreen;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            this.f70165a.X0(a.this);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f70151a.W0();
        }
    }

    public a(PirateScreen pirateScreen, int i10, int i11, boolean z10, float f10, float f11, float[] fArr, ShapeRenderer shapeRenderer) {
        this.f70151a = pirateScreen;
        this.f70152b = i10;
        this.f70153c = i11;
        this.f70154d = z10;
        this.f70157g = f10;
        this.f70158h = f11;
        this.f70156f = fArr;
        this.f70155e = shapeRenderer;
        n nVarP = d.i().p("games/pirate/atlas0/slot_" + i11 + ".png");
        if (z10) {
            n nVar = new n(nVarP);
            nVar.a(true, false);
            nVarP = nVar;
        }
        setSize(nVarP.c(), nVarP.b());
        C1601a c1601a = new C1601a();
        this.f70160j = c1601a;
        Touchable touchable = Touchable.disabled;
        c1601a.setTouchable(touchable);
        addActor(c1601a);
        Image image = new Image(nVarP);
        this.f70159i = image;
        image.setTouchable(touchable);
        addActor(image);
        addListener(new b(pirateScreen));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(com.badlogic.gdx.graphics.g2d.a aVar) {
        aVar.a();
        int i10 = this.f70152b + 1;
        g.f64393g.b(2960);
        g.f64393g.y(519, i10, 255);
        g.f64393g.g0(7680, 7680, 7681);
        g.f64393g.a(false, false, false, false);
        this.f70155e.E(aVar.q());
        this.f70155e.A(aVar.t());
        this.f70155e.F(ShapeRenderer.ShapeType.Filled);
        int length = this.f70156f.length / 2;
        int i11 = 1;
        while (i11 < length - 1) {
            ShapeRenderer shapeRenderer = this.f70155e;
            float fQ = Q(0);
            float f10 = this.f70156f[1];
            float fQ2 = Q(i11);
            float f11 = this.f70156f[(i11 * 2) + 1];
            i11++;
            shapeRenderer.Q(fQ, f10, fQ2, f11, Q(i11), this.f70156f[(i11 * 2) + 1]);
        }
        this.f70155e.a();
        g.f64393g.a(true, true, true, true);
        g.f64393g.y(517, i10, 255);
        g.f64393g.g0(7680, 7680, 7680);
        aVar.C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(com.badlogic.gdx.graphics.g2d.a aVar) {
        aVar.a();
        g.f64393g.R(2960);
        aVar.C();
    }

    public void I(float f10, float f11) {
        float f12 = this.f70157g;
        if (this.f70154d) {
            f10 = -f10;
        }
        this.f70157g = f12 + f10;
        this.f70158h += f11;
        X();
        W();
    }

    public void J(int i10, float f10, float f11) {
        int i11 = i10 * 2;
        float[] fArr = this.f70156f;
        if (i11 >= fArr.length) {
            return;
        }
        float f12 = fArr[i11];
        if (this.f70154d) {
            f10 = -f10;
        }
        fArr[i11] = f12 + f10;
        int i12 = i11 + 1;
        fArr[i12] = fArr[i12] + f11;
    }

    public float L() {
        return this.f70157g;
    }

    public float M() {
        return this.f70158h;
    }

    public void N() {
        this.f70159i.setVisible(false);
    }

    public void O() {
        setTouchable(Touchable.disabled);
        this.f70159i.setVisible(false);
        d.i().s("games/pirate/sound/ev_throw_" + f.u(1, 3) + ".mp3").play();
        this.f70160j.clearActions();
        this.f70160j.setVisible(true);
        this.f70160j.setScale(0.0f);
        this.f70160j.setPosition(this.f70163m, this.f70158h);
        this.f70160j.addAction(Actions.sequence(Actions.scaleTo(1.0f, 1.0f, 0.2f, com.badlogic.gdx.math.d.O), Actions.moveTo(this.f70162l, this.f70158h, 0.1f), Actions.run(new c())));
    }

    public boolean P() {
        return this.f70161k;
    }

    public float Q(int i10) {
        return this.f70154d ? getWidth() - this.f70156f[i10 * 2] : this.f70156f[i10 * 2];
    }

    public void R() {
        if (this.f70160j.isVisible()) {
            d.i().s("menu/sound/obj/quick1.mp3").play();
            this.f70160j.clearActions();
            this.f70160j.addAction(Actions.sequence(Actions.moveTo(this.f70163m, this.f70158h, 0.1f), Actions.scaleTo(0.0f, 0.0f, 0.2f, com.badlogic.gdx.math.d.N), Actions.visible(false)));
            this.f70151a.d1(getX() + (this.f70154d ? getWidth() + 36.0f : -36.0f), getY() + 77.0f);
        }
    }

    public void S(boolean z10) {
        this.f70159i.setVisible(z10);
    }

    public void T() {
        this.f70161k = true;
    }

    public final void U(String str) {
        n nVarP = d.i().p("games/pirate/atlas0/sword_" + str + "/sword_" + str + this.f70153c + ".png");
        if (this.f70154d) {
            n nVar = new n(nVarP);
            nVar.a(true, false);
            nVarP = nVar;
        }
        this.f70160j.setDrawable(new TextureRegionDrawable(nVarP));
        this.f70160j.setSize(nVarP.c(), nVarP.b());
        this.f70160j.setOrigin(1);
        X();
    }

    public void V() {
        setTouchable(Touchable.disabled);
        U("blue");
        this.f70160j.setVisible(true);
        this.f70160j.setScale(1.0f);
        this.f70160j.setPosition(this.f70162l, this.f70158h);
        this.f70159i.setVisible(false);
    }

    public void W() {
        this.f70160j.clearActions();
        this.f70160j.setVisible(true);
        this.f70160j.setScale(1.0f);
        this.f70160j.setPosition(this.f70162l, this.f70158h);
    }

    public final void X() {
        float width = this.f70154d ? (getWidth() - this.f70157g) - this.f70160j.getWidth() : this.f70157g;
        this.f70162l = width;
        this.f70163m = width + (this.f70154d ? 100.0f : -100.0f);
    }

    public void reset() {
        this.f70161k = false;
        setTouchable(Touchable.enabled);
        U(f70150n[f.u(0, 2)]);
        this.f70160j.setVisible(false);
        this.f70160j.setScale(1.0f);
        this.f70159i.setVisible(true);
    }
}
