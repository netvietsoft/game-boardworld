package b9;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public class a extends r7.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Color f27798i = new Color(-39169);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f27800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Runnable f27801h;

    /* JADX INFO: renamed from: b9.a$a, reason: collision with other inner class name */
    public class RunnableC0068a implements Runnable {
        public RunnableC0068a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f27800g.run();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f27801h.run();
        }
    }

    public a(float f10, float f11, String str, Runnable runnable, Runnable runnable2) {
        super(f10, f11, "menu/atlas0/popup_small.png");
        this.f27799f = str;
        this.f27800g = runnable;
        this.f27801h = runnable2;
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        Group group2 = new Group();
        group2.setSize(300.0f, 80.0f);
        float f12 = f10 / 2.0f;
        group2.setPosition(f12, (f11 / 2.0f) + 100.0f, 1);
        group2.setTouchable(Touchable.disabled);
        group.addActor(group2);
        String strB = f9.c.b("player");
        BitmapFont bitmapFontH = q7.d.i().h("font");
        Color color = f27798i;
        Label label = new Label(strB, new Label.LabelStyle(bitmapFontH, color));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(0.0f, 40.0f, 8);
        group2.addActor(label);
        Image image = new Image(q7.d.i().p("games/sorry/atlas0/pieces/piece_" + this.f27799f + ".png"));
        image.setPosition(300.0f, 0.0f, 4);
        group2.addActor(image);
        Label label2 = new Label(f9.c.b("completed"), new Label.LabelStyle(q7.d.i().h("font"), color));
        label2.setFontScale(1.5f);
        label2.setAlignment(1);
        M(label2, 400.0f, 1.5f);
        label2.setPosition(150.0f, -100.0f, 2);
        group2.addActor(label2);
        Actor actorQ = Q("menu/atlas0/ui/btn/btn_green1.png", "stop", new RunnableC0068a());
        actorQ.setPosition(f12 - 30.0f, 0.0f, 16);
        group.addActor(actorQ);
        Actor actorQ2 = Q("menu/atlas0/ui/btn/btn_green1.png", "continue", new b());
        actorQ2.setPosition(f12 + 30.0f, 0.0f, 8);
        group.addActor(actorQ2);
    }
}
