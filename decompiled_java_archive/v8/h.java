package v8;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
/* JADX INFO: loaded from: classes5.dex */
public class h extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f71772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f71774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f71775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f71776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f71777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f71778h;

    public h(String str, int i10) {
        this.f71771a = str;
        this.f71773c = i10;
        setSize(214.0f, 277.0f);
        Touchable touchable = Touchable.disabled;
        setTouchable(touchable);
        Actor image = new Image(q7.d.i().p(str + "popup_card.png"));
        image.setTouchable(touchable);
        addActor(image);
        Image image2 = new Image(q7.d.i().p(str + "popup_target.png"));
        this.f71772b = image2;
        image2.setSize(102.0f, 102.0f);
        image2.setOrigin(1);
        image2.setTouchable(touchable);
        image2.setPosition(107.0f, 307.0f, 4);
        addActor(image2);
    }

    public void F() {
        this.f71776f = null;
        this.f71778h = 0;
        clearListeners();
        setTouchable(Touchable.disabled);
        G(false);
    }

    public void G(boolean z10) {
        this.f71777g = z10;
        this.f71772b.clearActions();
        if (!z10) {
            this.f71772b.setScale(1.0f);
            H("popup_target");
        } else {
            this.f71772b.setScale(0.0f);
            H("chip_target");
            this.f71772b.addAction(Actions.scaleTo(1.0f, 1.0f, 0.4f, com.badlogic.gdx.math.d.O));
        }
    }

    public final void H(String str) {
        this.f71772b.setDrawable(new TextureRegionDrawable(q7.d.i().p(this.f71771a + str + ".png")));
    }

    public int o() {
        return this.f71773c;
    }
}
