package e8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f64560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Label f64561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f64563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f64564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f64565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f64566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f64567i;

    public b(int i10) {
        this.f64559a = i10;
        setTouchable(Touchable.disabled);
        Actor image = new Image(d.i().p("games/horserace/atlas0/lane.png"));
        setSize(image.getWidth(), image.getHeight());
        this.f64562d = image.getHeight();
        addActor(image);
        Image image2 = new Image(d.i().p("games/horserace/atlas0/token" + i10 + ".png"));
        this.f64560b = image2;
        image2.setPosition(getWidth() / 2.0f, 0.0f, 1);
        addActor(image2);
        Label label = new Label("finish", new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        this.f64561c = label;
        label.setAlignment(1);
        label.pack();
        label.setPosition(getWidth() / 2.0f, getHeight(), 1);
        label.getColor().f32883a = 0.0f;
        addActor(label);
    }

    public final void F() {
        this.f64565g = f.s(20.0f, 140.0f);
        this.f64566h = f.s(0.4f, 0.8f);
        this.f64567i = 0.0f;
    }

    public void G() {
        this.f64563e = true;
        F();
    }

    public final void H() {
        this.f64561c.addAction(Actions.sequence(Actions.parallel(Actions.alpha(1.0f, 0.8f), Actions.moveTo(this.f64561c.getX(), this.f64561c.getY() + 100.0f, 0.8f)), Actions.delay(1.0f), Actions.alpha(0.0f, 0.6f)));
    }

    public boolean I(float f10) {
        if (!this.f64563e) {
            return false;
        }
        float f11 = this.f64567i + f10;
        this.f64567i = f11;
        if (f11 >= this.f64566h) {
            this.f64564f = this.f64565g;
            F();
        }
        float fN = f.n(this.f64564f, this.f64565g, this.f64567i / this.f64566h);
        Image image = this.f64560b;
        image.setY(image.getY() + (f10 * fN));
        if (this.f64560b.getY(1) < this.f64562d) {
            return false;
        }
        this.f64563e = false;
        H();
        return true;
    }

    public int o() {
        return this.f64559a;
    }

    public void reset() {
        this.f64563e = false;
        this.f64560b.clearActions();
        this.f64561c.clearActions();
        this.f64560b.setPosition(getWidth() / 2.0f, 0.0f, 1);
        this.f64561c.getColor().f32883a = 0.0f;
        this.f64561c.setPosition(getWidth() / 2.0f, getHeight(), 1);
        this.f64564f = 50.0f;
        this.f64565g = 50.0f;
        this.f64566h = 0.0f;
        this.f64567i = 0.0f;
    }
}
