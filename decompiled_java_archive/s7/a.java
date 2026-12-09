package s7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import f9.c;
import q7.d;
import r7.e;
import r7.i;

/* JADX INFO: loaded from: classes5.dex */
public class a extends o7.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Color f70738h = new Color(-39169);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mygdx.b f70739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f70740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f70741g;

    /* JADX INFO: renamed from: s7.a$a, reason: collision with other inner class name */
    public class RunnableC1620a implements Runnable {
        public RunnableC1620a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f70739e.f60721b.a(a.this.f70741g);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f70739e.f60724e.a();
        }
    }

    public a(float f10, float f11, com.mygdx.b bVar, int i10, Runnable runnable) {
        super(f10, f11, 748.0f, 853.0f);
        this.f70739e = bVar;
        this.f70740f = i10;
        this.f70741g = runnable;
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    public final o7.a K(String str, String str2, Runnable runnable) {
        o7.a aVar = new o7.a(d.i().p(str), 332.0f, 167.0f, runnable);
        Image image = new Image(d.i().p(str2));
        image.setPosition(166.0f, 83.5f, 1);
        image.setTouchable(Touchable.disabled);
        aVar.addActor(image);
        return aVar;
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
        Group group2 = new Group();
        group2.setSize(853.0f, 748.0f);
        group2.setOrigin(1);
        group2.setRotation(-90.0f);
        group2.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        group.addActor(group2);
        group2.addActor(new Image(d.i().p("menu/atlas0/ui/popup_gameover.png")));
        Actor actorK = K("menu/atlas0/ui/btn/btn_green1.png", "menu/atlas0/ui/ui_replay.png", new RunnableC1620a());
        actorK.setPosition(376.5f, 50.0f, 20);
        group2.addActor(actorK);
        Actor actorK2 = K("menu/atlas0/ui/btn/btn_blue1.png", "menu/atlas0/ui/ui_rating.png", new b());
        actorK2.setPosition(476.5f, 50.0f, 12);
        group2.addActor(actorK2);
        Actor image = new Image(d.i().p("menu/atlas0/ui/popup_title.png"));
        image.setPosition(426.5f, 748.0f, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group2.addActor(image);
        Label label = new Label(c.b("game_over"), new Label.LabelStyle(d.i().h("font_line"), Color.WHITE));
        label.setFontScale(2.0f);
        label.setAlignment(1);
        label.pack();
        if (label.getPrefWidth() > 600.0f) {
            label.setFontScale(1200.0f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(426.5f, image.getY() + 120.0f, 4);
        label.setTouchable(touchable);
        group2.addActor(label);
        if (this.f70740f == 0) {
            Label label2 = new Label(c.b("draw"), new Label.LabelStyle(d.i().h("font"), f70738h));
            label2.setFontScale(2.0f);
            label2.setAlignment(1);
            label2.pack();
            label2.setPosition(426.5f, 474.0f, 1);
            label2.setTouchable(touchable);
            group2.addActor(label2);
            return;
        }
        Group group3 = new Group();
        group3.setSize(653.0f, 80.0f);
        group3.setPosition(426.5f, 474.0f, 1);
        group3.setTouchable(touchable);
        group2.addActor(group3);
        String str = c.b("player") + " " + this.f70740f;
        BitmapFont bitmapFontH = d.i().h("font");
        Color color = f70738h;
        Label label3 = new Label(str, new Label.LabelStyle(bitmapFontH, color));
        label3.setFontScale(1.3f);
        label3.setPosition(330.0f, 40.0f, 16);
        group3.addActor(label3);
        Label label4 = new Label(c.b("win"), new Label.LabelStyle(d.i().h("font"), color));
        label4.setFontScale(1.3f);
        label4.setPosition(653.0f, 40.0f, 16);
        group3.addActor(label4);
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        d.i().s("menu/sound/gameover.mp3").play();
        int i10 = e.f70585g - 1;
        e.f70585g = i10;
        if (i10 == 0) {
            new i(getWidth(), getHeight(), this.f70739e).show(stage);
        }
    }
}
