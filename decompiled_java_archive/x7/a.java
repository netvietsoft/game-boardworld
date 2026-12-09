package x7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Color f73037h = new Color(-3394561);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f73039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f73040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Image f73041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Label f73042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Actor f73044g;

    public a(String str) {
        this.f73038a = str;
        setSize(115.0f, 215.0f);
        setTransform(false);
        Touchable touchable = Touchable.disabled;
        setTouchable(touchable);
        Image image = new Image();
        this.f73039b = image;
        image.setTouchable(touchable);
        addActor(image);
        Image image2 = new Image(d.i().p(str + "piece.png"));
        this.f73040c = image2;
        image2.setTouchable(touchable);
        addActor(image2);
        Image image3 = new Image(d.i().p(str + "glow.png"));
        this.f73041d = image3;
        image3.setTouchable(touchable);
        image3.setPosition(54.5f, 225.0f, 2);
        image3.setVisible(false);
        addActor(image3);
        Label label = new Label("", new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        this.f73042e = label;
        label.setFontScale(2.0f);
        label.setAlignment(1);
        label.setTouchable(touchable);
        label.setVisible(false);
        addActor(label);
    }

    public int F() {
        return this.f73043f;
    }

    public Actor G() {
        return this.f73044g;
    }

    public void H(Runnable runnable, Runnable runnable2) {
        this.f73040c.clearActions();
        this.f73040c.addAction(Actions.sequence(Actions.moveTo(0.0f, 100.0f, 0.4f), Actions.run(runnable), Actions.delay(1.0f), Actions.moveTo(0.0f, 0.0f, 0.4f), Actions.run(runnable2)));
    }

    public void I(float f10, Runnable runnable) {
        clearActions();
        Action actionMoveToAligned = Actions.moveToAligned(this.f73044g.getX() + (this.f73044g.getWidth() / 2.0f), this.f73044g.getY() + 30.0f, 4, f10, com.badlogic.gdx.math.d.f33351e);
        if (runnable != null) {
            actionMoveToAligned = Actions.sequence(actionMoveToAligned, Actions.run(runnable));
        }
        addAction(actionMoveToAligned);
    }

    public void J(int i10) {
        this.f73043f = i10;
        clearActions();
        this.f73040c.clearActions();
        this.f73040c.setPosition(0.0f, 0.0f);
        this.f73042e.clearActions();
        this.f73042e.setVisible(false);
        this.f73041d.setVisible(false);
        setTouchable(Touchable.disabled);
        K(i10);
        this.f73042e.setColor(i10 == 2 ? f73037h : Color.WHITE);
        this.f73042e.setText("+" + i10);
        this.f73042e.pack();
        this.f73042e.setPosition(57.5f, 100.0f, 4);
    }

    public final void K(int i10) {
        if (i10 <= 0) {
            this.f73039b.setVisible(false);
            return;
        }
        n nVarP = d.i().p(this.f73038a + "egg_" + i10 + ".png");
        this.f73039b.setDrawable(new TextureRegionDrawable(nVarP));
        this.f73039b.setSize((float) nVarP.c(), (float) nVarP.b());
        this.f73039b.setPosition(57.5f, 0.0f, 4);
        this.f73039b.setVisible(true);
    }

    public void L(boolean z10) {
        this.f73041d.setVisible(z10);
        setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
    }

    public void M(Actor actor) {
        this.f73044g = actor;
    }

    public void N() {
        d.i().s("menu/sound/obj/sgoal.mp3").play();
        this.f73042e.clearActions();
        this.f73042e.setVisible(true);
        this.f73042e.getColor().f32883a = 0.0f;
        this.f73042e.setPosition(57.5f, 100.0f, 4);
        this.f73042e.addAction(Actions.sequence(Actions.parallel(Actions.moveBy(0.0f, 130.0f, 0.6f), Actions.alpha(1.0f, 0.6f)), Actions.delay(1.0f), Actions.visible(false)));
    }

    public void o() {
        this.f73043f = 0;
        K(0);
    }
}
