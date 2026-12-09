package e9;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f64569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f64570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f64572e;

    public a(String str, float f10, float f11) {
        this.f64568a = str;
        this.f64570c = f10;
        this.f64571d = f11;
        setSize(81.0f, 81.0f);
        setOrigin(40.5f, 0.0f);
        setPosition(f10, f11);
        Image image = new Image();
        this.f64569b = image;
        image.setTouchable(Touchable.disabled);
        addActor(image);
        o();
    }

    public int F() {
        return this.f64572e;
    }

    public void G(int i10) {
        this.f64572e = i10;
        clearActions();
        setPosition(this.f64570c, this.f64571d);
        setScale(1.0f);
        o();
    }

    public final void H(String str) {
        n nVarP = d.i().p(this.f64568a + str + ".png");
        this.f64569b.setDrawable(new TextureRegionDrawable(nVarP));
        this.f64569b.setSize((float) nVarP.c(), (float) nVarP.b());
        this.f64569b.setPosition(40.5f, -10.0f, 4);
    }

    public void I() {
        H("piece" + this.f64572e);
    }

    public void o() {
        H("piece");
    }
}
