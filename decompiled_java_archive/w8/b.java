package w8;

import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f72431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f72432c;

    public b(String str, float f10, float f11) {
        this.f72430a = str;
        setSize(150.3f, 170.09999f);
        setPosition(f10, f11);
        Actor image = new Image(d.i().p(str + "poly0.png"));
        image.setSize(150.3f, 170.09999f);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        addActor(image);
        Image image2 = new Image(d.i().p(str + "piece1.png"));
        this.f72431b = image2;
        image2.setSize(148.5f, 173.7f);
        image2.setOrigin(1);
        image2.setPosition(75.15f, 85.049995f, 1);
        image2.setTouchable(touchable);
        image2.setVisible(false);
        addActor(image2);
        Image image3 = new Image(d.i().p("games/six0/texture/glow.png"));
        this.f72432c = image3;
        image3.setSize(163.8f, 189.9f);
        image3.setPosition(75.15f, 85.049995f, 1);
        image3.setTouchable(touchable);
        image3.setVisible(false);
        addActor(image3);
    }

    public void F(int i10) {
        setTouchable(Touchable.disabled);
        this.f72431b.setDrawable(new TextureRegionDrawable(d.i().p(this.f72430a + "piece" + i10 + ".png")));
        this.f72431b.setSize(148.5f, 173.7f);
        this.f72431b.setVisible(true);
        this.f72431b.setScale(0.0f);
        this.f72431b.addAction(Actions.scaleTo(1.0f, 1.0f, 0.2f, com.badlogic.gdx.math.d.O));
        d.i().s("games/six0/sound/ev_hit_" + f.u(1, 3) + ".mp3").play();
    }

    public void o() {
        this.f72432c.setVisible(true);
    }

    public void reset() {
        this.f72431b.clearActions();
        this.f72431b.setVisible(false);
        this.f72431b.setScale(1.0f);
        this.f72432c.setVisible(false);
        setTouchable(Touchable.enabled);
    }
}
