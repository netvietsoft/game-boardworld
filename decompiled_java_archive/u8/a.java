package u8;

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
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f71542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f71543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Body f71544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f71545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f71546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f71547g;

    public a(String str, Body body) {
        this.f71541a = str;
        this.f71544d = body;
        setSize(81.0f, 87.0f);
        setOrigin(1);
        Image image = new Image(d.i().p(str + "checker_blue.png"));
        this.f71542b = image;
        image.setSize(81.0f, 87.0f);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        addActor(image);
        Image image2 = new Image(d.i().p("menu/atlas0/hand.png"));
        this.f71543c = image2;
        image2.setOrigin(10);
        image2.setScale(0.6f);
        image2.setTouchable(touchable);
        addActor(image2);
    }

    private void Q(boolean z10) {
        this.f71543c.clearActions();
        this.f71543c.setVisible(z10);
        if (z10) {
            this.f71543c.setPosition(40.5f, 53.5f, 10);
            float x10 = this.f71543c.getX();
            float y10 = this.f71543c.getY();
            Image image = this.f71543c;
            DelayAction delayActionDelay = Actions.delay(0.6f);
            MoveToAction moveToActionMoveTo = Actions.moveTo(x10, y10);
            com.badlogic.gdx.math.d.z zVar = com.badlogic.gdx.math.d.f33356j;
            image.addAction(Actions.forever(Actions.sequence(delayActionDelay, moveToActionMoveTo, Actions.moveTo(x10, 300.0f + y10, 0.1f, zVar), Actions.delay(0.6f), Actions.moveTo(x10, y10, 0.6f, zVar))));
        }
    }

    public void F(float f10, float f11) {
        this.f71547g = true;
        this.f71544d.n(false);
        d.i().s("menu/sound/dropx" + f.u(1, 2) + ".mp3").play();
        clearActions();
        addAction(Actions.sequence(Actions.moveToAligned(f10, f11, 1, 0.6f, com.badlogic.gdx.math.d.R), Actions.delay(1.0f), Actions.visible(false)));
    }

    public void G(float f10, float f11) {
        if (this.f71546f) {
            return;
        }
        setPosition(f10, f11, 1);
    }

    public Body H() {
        return this.f71544d;
    }

    public int I() {
        return this.f71545e;
    }

    public boolean J() {
        return this.f71547g;
    }

    public boolean K() {
        return this.f71546f;
    }

    public boolean L() {
        if (this.f71544d.k()) {
            return !this.f71544d.l();
        }
        return this.f71547g && !isVisible();
    }

    public void M(int i10) {
        this.f71545e = 0;
        this.f71546f = false;
        this.f71547g = false;
        clearActions();
        setRotation(0.0f);
        setVisible(true);
        setTouchable(Touchable.enabled);
        Image image = this.f71542b;
        d dVarI = d.i();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f71541a);
        sb.append(i10 == 1 ? "checker_blue.png" : "checker_red.png");
        image.setDrawable(new TextureRegionDrawable(dVarI.p(sb.toString())));
        this.f71542b.setSize(81.0f, 87.0f);
        this.f71544d.n(false);
        Q(true);
    }

    public void N(boolean z10) {
        if (this.f71546f) {
            return;
        }
        Q(z10);
    }

    public void O(int i10) {
        this.f71545e = i10;
    }

    public void P(Vector2 vector2) {
        this.f71546f = true;
        clearActions();
        setTouchable(Touchable.disabled);
        Q(false);
        d.i().s("menu/sound/obj/quick1.mp3").play();
        this.f71544d.n(true);
        this.f71544d.r(getX(1) / 100.0f, getY(1) / 100.0f, 0.0f);
        this.f71544d.q(0.0f, 0.0f);
        this.f71544d.o(0.0f);
        Body body = this.f71544d;
        body.a(vector2.f33321x / 60.0f, vector2.f33322y / 60.0f, body.j().f33321x, this.f71544d.j().f33322y, true);
    }

    public void R() {
        if (this.f71546f && this.f71544d.k()) {
            setPosition(this.f71544d.h().f33321x * 100.0f, this.f71544d.h().f33322y * 100.0f, 1);
            setRotation(this.f71544d.d() * 57.295776f);
        }
    }

    public void o() {
        this.f71544d.n(false);
        clearActions();
        remove();
    }
}
