package k8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static void a(Label label, float f10) {
        if (label.getWidth() <= 0.0f) {
            return;
        }
        label.setFontScale(f10);
        if (label.getWrap()) {
            while (f10 > 0.2f && label.getPrefHeight() > label.getHeight()) {
                f10 -= 0.05f;
                label.setFontScale(f10);
            }
            return;
        }
        float prefWidth = label.getPrefWidth();
        if (prefWidth > label.getWidth()) {
            label.setFontScale((f10 * label.getWidth()) / prefWidth);
        }
    }

    public static o7.a b(String str, String str2, Runnable runnable) {
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/" + str2 + ".png"), 200.0f, 100.0f, runnable);
        Label label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(0.8f);
        label.setAlignment(1);
        label.validate();
        if (label.getGlyphLayout().f33055d > 180.0f) {
            label.setFontScale(144.0f / label.getGlyphLayout().f33055d);
        }
        label.setSize(200.0f, 100.0f);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        return aVar;
    }

    public static Group c(int i10) {
        Group group = new Group();
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/price.png"));
        group.setSize(image.getWidth(), image.getHeight());
        Label label = new Label("$" + i10, new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setAlignment(1);
        label.setSize(group.getWidth(), group.getHeight());
        group.addActor(image);
        group.addActor(label);
        group.setTouchable(Touchable.disabled);
        return group;
    }

    public static void d(o7.a aVar) {
        Color colorValueOf = Color.valueOf("666666ff");
        com.badlogic.gdx.utils.b.C0105b<Actor> it = aVar.getChildren().iterator();
        while (it.hasNext()) {
            it.next().setColor(colorValueOf);
        }
        aVar.setTouchable(Touchable.disabled);
    }

    public static Image e(int i10) {
        return new Image(q7.d.i().p("games/monopoly/atlas0/pieces/player" + i10 + ".png"));
    }

    public static Group f(int i10) {
        Group group = new Group();
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/auction/tag" + i10 + ".png"));
        group.setSize(image.getWidth(), image.getHeight());
        Label label = new Label(f9.c.b("player") + " " + i10, new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setAlignment(1);
        label.setSize(group.getWidth(), group.getHeight());
        a(label, 0.8f);
        group.addActor(image);
        group.addActor(label);
        group.setTouchable(Touchable.disabled);
        return group;
    }
}
