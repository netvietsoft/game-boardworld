package d9;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.tiktok.util.TTConst;
/* JADX INFO: loaded from: classes5.dex */
public class e extends Group {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Color f64436d = Color.valueOf("666666ff");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Group f64437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f64438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o7.a f64439c;

    public e(int i10, String str, boolean z10, Runnable runnable) {
        Group group = new Group();
        this.f64437a = group;
        setSize(300.0f, 130.0f);
        setTransform(false);
        Image image = new Image(q7.d.i().p("games/trouble/atlas0/a" + (i10 + 1) + ".png"));
        group.setSize(image.getWidth(), image.getHeight());
        group.setOrigin(image.getWidth() / 2.0f, 0.0f);
        group.setPosition(0.0f, 65.0f, 8);
        Touchable touchable = Touchable.disabled;
        group.setTouchable(touchable);
        addActor(group);
        Image image2 = new Image(q7.d.i().p("games/trouble/atlas0/glow.png"));
        this.f64438b = image2;
        image2.setPosition(image.getWidth() / 2.0f, image.getHeight() / 2.0f, 1);
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image2.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.5f, 0.2f, dVar), Actions.alpha(1.0f, 0.2f, dVar))));
        image2.setVisible(false);
        group.addActor(image2);
        group.addActor(image);
        BitmapFont bitmapFontH = q7.d.i().h("font");
        Color color = Color.WHITE;
        Label label = new Label(str, new Label.LabelStyle(bitmapFontH, color));
        label.setFontScale(1.0f);
        label.pack();
        if (label.getPrefWidth() > 230.0f) {
            label.setFontScale(230.0f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(70.0f, 65.0f, 8);
        label.setTouchable(touchable);
        addActor(label);
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_oran1.png");
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), runnable);
        this.f64439c = aVar;
        Label label2 = new Label(f9.c.b(TTConst.TRACK_TYPE_AUTO), new Label.LabelStyle(q7.d.i().h("font"), color));
        label2.setFontScale(1.4f);
        label2.pack();
        label2.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label2.setTouchable(touchable);
        aVar.addActor(label2);
        aVar.K(0.7f);
        if (z10) {
            aVar.setPosition(150.0f, 130.0f, 4);
        } else {
            aVar.setPosition(150.0f, 0.0f, 2);
        }
        addActor(aVar);
        F(false);
    }

    public void F(boolean z10) {
        Color color = z10 ? Color.WHITE : f64436d;
        com.badlogic.gdx.utils.b.C0105b<Actor> it = this.f64439c.getChildren().iterator();
        while (it.hasNext()) {
            it.next().setColor(color);
        }
    }

    public void G() {
        this.f64438b.setVisible(true);
        this.f64437a.setScale(1.4f);
        this.f64437a.addAction(Actions.scaleTo(1.0f, 1.0f, 0.4f, com.badlogic.gdx.math.d.N));
    }

    public void H() {
        this.f64438b.setVisible(false);
    }

    public void o() {
        this.f64439c.setVisible(false);
    }
}
