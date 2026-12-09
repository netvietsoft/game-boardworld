package d8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f64402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f64403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Label f64404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f64405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f64406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f64407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f64408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f64409i;

    /* JADX INFO: renamed from: d8.a$a, reason: collision with other inner class name */
    public class RunnableC1512a implements Runnable {
        public RunnableC1512a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.N("back" + a.this.f64407g);
            a.this.f64404d.setVisible(true);
        }
    }

    public a(String str, float f10, float f11) {
        this.f64401a = str;
        this.f64405e = f10;
        this.f64406f = f11;
        setSize(125.0f, 106.0f);
        setOrigin(1);
        setPosition(f10, f11);
        Touchable touchable = Touchable.disabled;
        setTouchable(touchable);
        Image image = new Image();
        this.f64402b = image;
        image.setTouchable(touchable);
        addActor(image);
        Image image2 = new Image(d.i().p(str + "candy_glow.png"));
        this.f64403c = image2;
        image2.setTouchable(touchable);
        image2.setPosition(62.5f, 53.0f, 1);
        image2.setVisible(false);
        addActor(image2);
        Label label = new Label("", new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        this.f64404d = label;
        label.setFontScale(1.3f);
        label.setAlignment(1);
        label.setTouchable(touchable);
        label.setVisible(false);
        addActor(label);
    }

    public void H(Runnable runnable) {
        this.f64409i = true;
        clearActions();
        addAction(Actions.sequence(Actions.scaleTo(1.0f, 0.0f, 0.2f), Actions.run(new RunnableC1512a()), Actions.scaleTo(1.0f, 1.0f, 0.2f), Actions.delay(0.6f), Actions.run(runnable)));
    }

    public void I(float f10, float f11, Runnable runnable) {
        clearActions();
        addAction(Actions.sequence(Actions.parallel(Actions.moveToAligned(f10, f11, 1, 1.0f), Actions.scaleTo(0.0f, 0.0f, 1.0f, com.badlogic.gdx.math.d.N)), Actions.run(runnable)));
    }

    public int J() {
        return this.f64407g;
    }

    public int K() {
        return this.f64408h;
    }

    public boolean L() {
        return this.f64409i;
    }

    public void M(int i10) {
        this.f64407g = i10;
        this.f64408h = f.u(1, 4);
        this.f64409i = false;
        clearActions();
        setPosition(this.f64405e, this.f64406f);
        setScale(1.0f);
        setTouchable(Touchable.disabled);
        N("candy" + i10);
        this.f64403c.setVisible(false);
        this.f64404d.setText(String.valueOf(this.f64408h));
        this.f64404d.pack();
        this.f64404d.setPosition(62.5f, 63.0f, 1);
        this.f64404d.setVisible(false);
    }

    public final void N(String str) {
        this.f64402b.setDrawable(new TextureRegionDrawable(d.i().p(this.f64401a + str + ".png")));
        this.f64402b.setSize(125.0f, 106.0f);
    }

    public void O(boolean z10) {
        this.f64403c.setVisible(z10);
        setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
    }
}
