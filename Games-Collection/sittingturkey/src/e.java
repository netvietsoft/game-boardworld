package v8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public class e extends r7.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Color f71752j = new Color(-39169);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f71753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f71754i;

    public e(float f10, float f11, com.mygdx.b bVar, String str, String str2, Runnable runnable) {
        super(f10, f11, bVar, runnable);
        this.f71753h = str;
        this.f71754i = str2;
        this.f68777a.setRotation(-90.0f);
    }

    @Override // r7.e, o7.b
    public void o(Group group, float f10, float f11) {
        Actor image = new Image(q7.d.i().p("menu/atlas0/ui/popup_gameover.png"));
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        image.setPosition(f12, f13, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group.addActor(image);
        super.o(group, f10, f11);
        if ("draw".equals(this.f71754i)) {
            Label label = new Label(f9.c.b("draw"), new Label.LabelStyle(q7.d.i().h("font"), f71752j));
            label.setFontScale(2.0f);
            label.setAlignment(1);
            label.setPosition(f12, f13 + 100.0f, 1);
            label.setTouchable(touchable);
            group.addActor(label);
            return;
        }
        Group group2 = new Group();
        group2.setTouchable(touchable);
        group.addActor(group2);
        Image image2 = new Image(q7.d.i().p("menu/texture/glow_yel.png"));
        image2.setOrigin(1);
        float f14 = f13 + 100.0f;
        image2.setPosition(f12, f14, 1);
        image2.addAction(Actions.forever(Actions.sequence(Actions.rotateTo(360.0f, 3.0f), Actions.rotateTo(0.0f))));
        group2.addActor(image2);
        n nVarP = q7.d.i().p(this.f71753h + "card/card_" + this.f71754i + ".png");
        Image image3 = new Image(nVarP);
        image3.setSize(((float) nVarP.c()) * 1.3f, ((float) nVarP.b()) * 1.3f);
        image3.setPosition(f12, f14, 1);
        group2.addActor(image3);
    }
}
