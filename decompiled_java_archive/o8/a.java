package o8;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f68811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f68812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f68813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f68814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f68815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f68817g;

    public a() {
        Image image = new Image(d.i().p("games/pengoloo/atlas0/penguin.png"));
        setSize(image.getWidth(), image.getHeight());
        setTransform(false);
        Image image2 = new Image(d.i().p("games/pengoloo/atlas0/egg1.png"));
        this.f68811a = image2;
        image2.setPosition(getWidth() / 2.0f, 0.0f, 4);
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        addActor(image2);
        this.f68812b = image;
        image.setTouchable(touchable);
        addActor(image);
        Image image3 = new Image(d.i().p("games/pengoloo/texture/glow.png"));
        this.f68813c = image3;
        image3.setPosition(getWidth() / 2.0f, 0.0f, 4);
        image3.setTouchable(touchable);
        image3.setVisible(false);
        addActor(image3);
    }

    public int F() {
        return this.f68816f;
    }

    public boolean G() {
        return this.f68817g;
    }

    public void H() {
        this.f68814d = getX();
        this.f68815e = getY();
    }

    public void I(int i10) {
        this.f68816f = i10;
        this.f68817g = false;
        clearActions();
        this.f68812b.clearActions();
        this.f68811a.setDrawable(new TextureRegionDrawable(d.i().p("games/pengoloo/atlas0/egg" + i10 + ".png")));
        setPosition(this.f68814d, this.f68815e);
        this.f68812b.setPosition(0.0f, 0.0f);
        J(false);
        setTouchable(Touchable.disabled);
    }

    public void J(boolean z10) {
        this.f68813c.setVisible(z10);
    }

    public void K(boolean z10) {
        this.f68817g = z10;
    }

    public void L() {
        this.f68812b.clearActions();
        this.f68812b.addAction(Actions.moveTo(0.0f, 150.0f, 0.6f));
    }

    public void o() {
        this.f68812b.clearActions();
        this.f68812b.addAction(Actions.moveTo(0.0f, 0.0f, 0.6f));
    }
}
