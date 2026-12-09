package z7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Color f73695i = Color.valueOf("666666ff");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f73696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f73697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f73699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f73700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f73701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f73702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f73703h;

    public a(String str, int i10, boolean z10) {
        this.f73698c = i10;
        this.f73699d = z10;
        this.f73703h = z10;
        setSize(106.0f, 200.0f);
        setTransform(false);
        d dVarI = d.i();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(z10 ? "numder_up_red.png" : "number_up.png");
        Image image = new Image(dVarI.p(sb.toString()));
        this.f73696a = image;
        image.setX(-8.0f);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        addActor(image);
        d dVarI2 = d.i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(z10 ? "vi_" : "red_");
        sb2.append(i10);
        sb2.append(".png");
        Image image2 = new Image(dVarI2.p(sb2.toString()));
        this.f73697b = image2;
        image2.setPosition(53.0f, 100.0f, 1);
        image2.setTouchable(touchable);
        addActor(image2);
    }

    public boolean F() {
        return (this.f73702g || this.f73703h) ? false : true;
    }

    public void G() {
        this.f73700e = getX();
        this.f73701f = getY();
    }

    public void H() {
        setTouchable(Touchable.disabled);
        J(false);
    }

    public void I() {
        setTouchable(Touchable.enabled);
        J(true);
    }

    public final void J(boolean z10) {
        Color color = z10 ? Color.WHITE : f73695i;
        this.f73696a.clearActions();
        this.f73697b.clearActions();
        this.f73696a.addAction(Actions.color(color, 0.4f));
        this.f73697b.addAction(Actions.color(color, 0.4f));
    }

    public void K() {
        this.f73703h = false;
    }

    public void o() {
        this.f73702g = true;
        H();
        addAction(Actions.moveTo(this.f73700e, this.f73701f - 100.0f, 0.4f));
    }

    public void reset() {
        this.f73702g = false;
        this.f73703h = this.f73699d;
        clearActions();
        setPosition(this.f73700e, this.f73701f);
        setTouchable(Touchable.disabled);
        J(true);
    }
}
