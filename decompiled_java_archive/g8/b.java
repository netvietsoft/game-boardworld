package g8;

import com.badlogic.gdx.graphics.Color;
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
public class b extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mygdx.b f65555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f65557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f65558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f65559i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f65560j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.hide();
            b.this.f65555e.f60721b.a(b.this.f65560j);
        }
    }

    /* JADX INFO: renamed from: g8.b$b, reason: collision with other inner class name */
    public class RunnableC1530b implements Runnable {
        public RunnableC1530b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f65555e.f60724e.a();
        }
    }

    public b(float f10, float f11, com.mygdx.b bVar, String str, int i10, int i11, int i12, Runnable runnable) {
        super(f10, f11, 931.0f, 1256.0f);
        this.f65555e = bVar;
        this.f65556f = str;
        this.f65557g = i10;
        this.f65558h = i11;
        this.f65559i = i12;
        this.f65560j = runnable;
    }

    private o7.a L(String str, String str2, Runnable runnable) {
        o7.a aVar = new o7.a(d.i().p(str), 332.0f, 167.0f, runnable);
        Image image = new Image(d.i().p(str2));
        image.setPosition(166.0f, 83.5f, 1);
        image.setTouchable(Touchable.disabled);
        aVar.addActor(image);
        return aVar;
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    public final Group K(String str, int i10, float f10, float f11, int i11) {
        Group group = new Group();
        group.setSize(600.0f, 200.0f);
        group.setPosition(f10, f11, i11);
        group.setTouchable(Touchable.disabled);
        Label label = new Label(c.b(str), new Label.LabelStyle(d.i().h("font"), Color.valueOf("663300ff")));
        label.setFontScale(1.4f);
        label.pack();
        label.setPosition(300.0f, 200.0f, 2);
        group.addActor(label);
        Label label2 = new Label(i10 + " x", new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        label2.setFontScale(1.4f);
        label2.pack();
        label2.setPosition(250.0f, 0.0f, 20);
        group.addActor(label2);
        Image image = new Image(d.i().p("games/liardice/atlas0/dice/xdice_" + this.f65559i + ".png"));
        image.setSize(100.0f, 100.0f);
        image.setPosition(300.0f, 0.0f);
        group.addActor(image);
        return group;
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
        Actor image = new Image(d.i().p("menu/atlas0/ui/popup_htp.png"));
        image.setSize(f10, f11);
        group.addActor(image);
        Group group2 = new Group();
        group2.setSize(500.0f, 100.0f);
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        group2.setPosition(f12, 400.0f + f13, 1);
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        Color colorValueOf = Color.valueOf("ffff33ff");
        Label label = new Label(this.f65556f + " :", new Label.LabelStyle(d.i().h("font"), colorValueOf));
        label.setFontScale(1.4f);
        label.pack();
        if (label.getPrefWidth() > 350.0f) {
            label.setFontScale(490.0f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(0.0f, 50.0f, 8);
        group2.addActor(label);
        Label label2 = new Label(c.b("win"), new Label.LabelStyle(d.i().h("font"), colorValueOf));
        label2.setFontScale(1.4f);
        label2.pack();
        label2.setPosition(500.0f, 50.0f, 16);
        group2.addActor(label2);
        group.addActor(group2);
        group.addActor(K("current_bid", this.f65557g, f12, f13 + 50.0f, 4));
        group.addActor(K("the_dices_were", this.f65558h, f12, f13, 2));
        Actor actorL = L("menu/atlas0/ui/btn/btn_green1.png", "menu/atlas0/ui/ui_replay.png", new a());
        actorL.setPosition(f12 - 50.0f, 50.0f, 20);
        group.addActor(actorL);
        Actor actorL2 = L("menu/atlas0/ui/btn/btn_blue1.png", "menu/atlas0/ui/ui_rating.png", new RunnableC1530b());
        actorL2.setPosition(f12 + 50.0f, 50.0f, 12);
        group.addActor(actorL2);
        Actor image2 = new Image(d.i().p("menu/atlas0/ui/popup_title.png"));
        image2.setPosition(f12, f11, 1);
        image2.setTouchable(touchable);
        group.addActor(image2);
        Label label3 = new Label(c.b("game_over"), new Label.LabelStyle(d.i().h("font_line"), Color.WHITE));
        label3.setFontScale(2.0f);
        label3.setAlignment(1);
        label3.pack();
        if (label3.getPrefWidth() > 600.0f) {
            label3.setFontScale(1200.0f / label3.getPrefWidth());
            label3.pack();
        }
        label3.setPosition(f12, image2.getY() + 120.0f, 4);
        label3.setTouchable(touchable);
        group.addActor(label3);
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        d.i().s("menu/sound/gameover.mp3").play();
        int i10 = e.f70585g - 1;
        e.f70585g = i10;
        if (i10 == 0) {
            new i(getWidth(), getHeight(), this.f65555e).show(stage);
        }
    }
}
