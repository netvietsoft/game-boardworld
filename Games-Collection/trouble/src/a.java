package d9;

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
    public static final Color f64411i = new Color(-39169);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f64412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f64413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Runnable f64414h;

    /* JADX INFO: renamed from: d9.a$a, reason: collision with other inner class name */
    public class RunnableC1513a implements Runnable {
        public RunnableC1513a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f64413g.run();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f64414h.run();
        }
    }

    public a(float f10, float f11, int i10, Runnable runnable, Runnable runnable2) {
        super(f10, f11, "menu/atlas0/popup_small.png");
        this.f64412f = i10;
        this.f64413g = runnable;
        this.f64414h = runnable2;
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
        Color color = f64411i;
        Label label = new Label(strB, new Label.LabelStyle(bitmapFontH, color));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(220.0f, 40.0f, 16);
        group2.addActor(label);
        Image image = new Image(q7.d.i().p("games/trouble/atlas0/a" + (this.f64412f + 1) + ".png"));
        image.setPosition(300.0f, 0.0f, 4);
        group2.addActor(image);
        Label label2 = new Label(f9.c.b("completed"), new Label.LabelStyle(q7.d.i().h("font"), color));
        label2.setFontScale(1.5f);
        label2.setAlignment(1);
        M(label2, 400.0f, 1.5f);
        label2.setPosition(150.0f, -100.0f, 2);
        group2.addActor(label2);
        Actor actorQ = Q("menu/atlas0/ui/btn/btn_green1.png", "stop", new RunnableC1513a());
        actorQ.setPosition(f12 - 30.0f, 0.0f, 16);
        group.addActor(actorQ);
        Actor actorQ2 = Q("menu/atlas0/ui/btn/btn_green1.png", "continue", new b());
        actorQ2.setPosition(f12 + 30.0f, 0.0f, 8);
        group.addActor(actorQ2);
    }
}
