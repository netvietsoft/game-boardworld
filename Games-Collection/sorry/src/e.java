package b9;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public class e extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f27826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f27827b;

    public e(String str, String str2) {
        setSize(350.0f, 150.0f);
        setTransform(false);
        Image image = new Image(q7.d.i().p("games/sorry/atlas0/pieces/piece_" + str + ".png"));
        this.f27826a = image;
        image.setOrigin(image.getWidth() / 2.0f, 0.0f);
        image.setPosition(0.0f, 75.0f, 8);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        Image image2 = new Image(q7.d.i().p("games/sorry/atlas0/pieces/piece_glow.png"));
        this.f27827b = image2;
        image2.setOrigin(image2.getWidth() / 2.0f, 0.0f);
        image2.setPosition(image.getX() + (image.getWidth() / 2.0f), image.getY(), 4);
        image2.setTouchable(touchable);
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image2.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.5f, 0.4f, dVar), Actions.alpha(1.0f, 0.4f, dVar))));
        image2.setVisible(false);
        addActor(image2);
        addActor(image);
        Label label = new Label(str2, new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(1.2f);
        label.pack();
        if (label.getPrefWidth() > 250.0f) {
            label.setFontScale(300.0f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(130.0f, 50.0f);
        label.setTouchable(touchable);
        addActor(label);
    }

    public static String o(boolean z10, int i10) {
        StringBuilder sb = new StringBuilder();
        sb.append(f9.c.b(z10 ? "bot" : "player"));
        sb.append(" ");
        sb.append(i10);
        return sb.toString();
    }

    public void F() {
        this.f27827b.setVisible(true);
        this.f27827b.setScale(0.0f);
        Image image = this.f27827b;
        com.badlogic.gdx.math.d.c0 c0Var = com.badlogic.gdx.math.d.O;
        image.addAction(Actions.scaleTo(1.0f, 1.0f, 0.4f, c0Var));
        this.f27826a.setScale(0.0f);
        this.f27826a.addAction(Actions.scaleTo(1.0f, 1.0f, 0.4f, c0Var));
    }

    public void G() {
        this.f27827b.setVisible(false);
    }
}
