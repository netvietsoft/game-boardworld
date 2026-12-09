package o7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

/* JADX INFO: loaded from: classes5.dex */
public class d extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Label f68782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Label f68783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f68784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68785d = 0;

    public d(int i10, String str, float f10, String str2) {
        setSize(437.0f, 166.0f);
        setTouchable(Touchable.disabled);
        addActor(new Image(q7.d.i().p("menu/atlas0/new0/bar_c4.png")));
        n nVarP = q7.d.i().p(str);
        Actor image = new Image(nVarP);
        image.setSize(nVarP.c() * f10, nVarP.b() * f10);
        image.setPosition(100.0f, 88.0f, 1);
        addActor(image);
        BitmapFont bitmapFontH = q7.d.i().h("font");
        Color color = Color.WHITE;
        Label label = new Label("0", new Label.LabelStyle(bitmapFontH, color));
        this.f68782a = label;
        label.setFontScale(2.0f);
        label.setPosition(180.0f, 83.0f, 8);
        addActor(label);
        Label label2 = new Label(str2, new Label.LabelStyle(q7.d.i().h("font_line"), color));
        this.f68783b = label2;
        label2.setFontScale(1.1f);
        label2.setAlignment(1);
        label2.setPosition(218.5f, 166.0f, 4);
        addActor(label2);
        Image image2 = new Image(q7.d.i().p(i10 == 1 ? "menu/atlas0/new0/arrow_red.png" : "menu/atlas0/new0/arrow_yel.png"));
        this.f68784c = image2;
        image2.setPosition(218.5f, 256.0f, 4);
        float x10 = image2.getX();
        float y10 = image2.getY();
        image2.addAction(Actions.forever(Actions.sequence(Actions.parallel(Actions.moveTo(x10, 50.0f + y10, 0.4f), Actions.alpha(0.4f, 0.4f)), Actions.parallel(Actions.moveTo(x10, y10, 0.4f), Actions.alpha(1.0f, 0.4f)))));
        image2.setVisible(false);
        addActor(image2);
    }

    public void F(int i10) {
        this.f68785d = i10;
        this.f68782a.setText(String.valueOf(i10));
    }

    public void G(boolean z10) {
        this.f68784c.setVisible(z10);
    }

    public void o() {
        int i10 = this.f68785d + 1;
        this.f68785d = i10;
        this.f68782a.setText(String.valueOf(i10));
    }
}
