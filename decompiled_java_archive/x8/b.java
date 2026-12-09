package x8;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.DelayAction;
import com.badlogic.gdx.scenes.scene2d.actions.MoveToAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f73057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f73058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Image f73059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Body f73060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73061f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f73062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f73063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f73064i;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.i().s("menu/sound/obj/quick1.mp3").play();
        }
    }

    /* JADX INFO: renamed from: x8.b$b, reason: collision with other inner class name */
    public class RunnableC1660b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Vector2 f73066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f73067b;

        public RunnableC1660b(Vector2 vector2, Runnable runnable) {
            this.f73066a = vector2;
            this.f73067b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f73059d.setVisible(false);
            b.this.J(this.f73066a, this.f73067b);
        }
    }

    public b(String str, Body body, boolean z10) {
        Image image;
        this.f73056a = str;
        this.f73060e = body;
        setSize(80.0f, 80.0f);
        setOrigin(1);
        Image image2 = new Image(d.i().p(str + "balls/ball1.png"));
        this.f73057b = image2;
        image2.setSize(80.0f, 80.0f);
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        addActor(image2);
        Image image3 = new Image(d.i().p("menu/atlas0/hand.png"));
        this.f73058c = image3;
        image3.setOrigin(10);
        image3.setScale(0.6f);
        image3.setTouchable(touchable);
        image3.setPosition(40.0f, 50.0f, 10);
        addActor(image3);
        if (z10) {
            image = new Image(d.i().p(str + "club.png"));
        } else {
            image = null;
        }
        this.f73059d = image;
        if (image != null) {
            image.setOrigin(18);
            image.setTouchable(touchable);
            image.setVisible(false);
            addActor(image);
        }
    }

    private void T(boolean z10) {
        this.f73058c.clearActions();
        this.f73058c.setVisible(z10);
        if (z10) {
            this.f73058c.setPosition(40.0f, 50.0f, 10);
            float x10 = this.f73058c.getX();
            float y10 = this.f73058c.getY();
            Image image = this.f73058c;
            DelayAction delayActionDelay = Actions.delay(0.6f);
            MoveToAction moveToActionMoveTo = Actions.moveTo(x10, y10);
            com.badlogic.gdx.math.d.z zVar = com.badlogic.gdx.math.d.f33356j;
            image.addAction(Actions.forever(Actions.sequence(delayActionDelay, moveToActionMoveTo, Actions.moveTo(x10, 300.0f + y10, 0.1f, zVar), Actions.moveTo(x10, y10, 0.6f, zVar))));
        }
    }

    public void G() {
        this.f73060e.n(false);
        clearActions();
        remove();
    }

    public void H() {
        this.f73060e.n(false);
        clearActions();
        setVisible(false);
    }

    public void I(int i10, float f10, float f11) {
        this.f73062g = i10;
        this.f73064i = true;
        this.f73060e.n(false);
        d.i().s("menu/sound/dropx" + f.u(1, 2) + ".mp3").play();
        clearActions();
        addAction(Actions.sequence(Actions.moveToAligned(f10, f11, 1, 0.6f, com.badlogic.gdx.math.d.R), Actions.delay(1.0f), Actions.visible(false)));
    }

    public final void J(Vector2 vector2, Runnable runnable) {
        this.f73060e.n(true);
        this.f73060e.r(getX(1) / 100.0f, getY(1) / 100.0f, 0.0f);
        this.f73060e.q(0.0f, 0.0f);
        this.f73060e.o(0.0f);
        Body body = this.f73060e;
        body.a(vector2.f33321x / 60.0f, vector2.f33322y / 60.0f, body.j().f33321x, this.f73060e.j().f33322y, true);
        runnable.run();
    }

    public void K(float f10, float f11) {
        if (this.f73063h) {
            return;
        }
        setPosition(f10, f11, 1);
    }

    public Body L() {
        return this.f73060e;
    }

    public int M() {
        return this.f73062g;
    }

    public boolean N() {
        return this.f73064i;
    }

    public boolean O() {
        return this.f73063h;
    }

    public boolean P() {
        return !this.f73060e.k() ? !isVisible() : !this.f73060e.l();
    }

    public void Q(int i10) {
        this.f73061f = i10;
        this.f73062g = 0;
        this.f73063h = false;
        this.f73064i = false;
        clearActions();
        setScale(1.0f);
        setRotation(0.0f);
        setVisible(true);
        setTouchable(Touchable.enabled);
        this.f73057b.setDrawable(new TextureRegionDrawable(d.i().p(this.f73056a + "balls/ball" + i10 + ".png")));
        this.f73060e.n(false);
        T(true);
    }

    public void R(boolean z10) {
        if (this.f73063h) {
            return;
        }
        T(z10);
    }

    public void S(Vector2 vector2, float f10, Runnable runnable) {
        this.f73063h = true;
        clearActions();
        setTouchable(Touchable.disabled);
        T(false);
        if (this.f73059d == null) {
            d.i().s("menu/sound/obj/quick1.mp3").play();
            J(vector2, runnable);
            return;
        }
        float fMin = Math.min(1.0f, f10 / 1000.0f);
        this.f73059d.setVisible(true);
        this.f73059d.setRotation(0.0f);
        this.f73059d.clearActions();
        this.f73059d.addAction(Actions.sequence(Actions.rotateTo((60.0f * fMin) + 10.0f, fMin * 0.6f), Actions.run(new a()), Actions.rotateTo(0.0f, 0.1f, com.badlogic.gdx.math.d.f33354h), Actions.run(new RunnableC1660b(vector2, runnable))));
    }

    public void U() {
        if (this.f73063h && this.f73060e.k()) {
            setPosition(this.f73060e.h().f33321x * 100.0f, this.f73060e.h().f33322y * 100.0f, 1);
            setRotation(this.f73060e.d() * 57.295776f);
        }
    }
}
