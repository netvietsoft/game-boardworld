package d9;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import java.util.List;
import r7.i;

/* JADX INFO: loaded from: classes5.dex */
public class c extends o7.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Color f64424h = new Color(-39169);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f64425i = {"1ts", "2nd", "3rd", "4th", "5th"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mygdx.b f64426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<Integer> f64427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f64428g;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.hide();
            c.this.f64426e.f60721b.a(c.this.f64428g);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f64426e.f60724e.a();
        }
    }

    public c(float f10, float f11, com.mygdx.b bVar, List<Integer> list, Runnable runnable) {
        super(f10, f11, 931.0f, 1256.0f);
        this.f64426e = bVar;
        this.f64427f = list;
        this.f64428g = runnable;
    }

    private void K(Group group, float f10, float f11) {
        int size = this.f64427f.size();
        float f12 = f10 - 300.0f;
        float f13 = 80.0f;
        float f14 = (size * 80.0f) + ((size - 1) * 50.0f);
        float f15 = 2.0f;
        float f16 = (f11 / 2.0f) + 50.0f;
        float f17 = (f10 - f12) / 2.0f;
        int i10 = 0;
        while (i10 < size) {
            Group group2 = new Group();
            group2.setSize(f12, f13);
            group2.setTouchable(Touchable.disabled);
            float f18 = f13;
            float f19 = f15;
            Label label = new Label(f9.c.b("player"), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
            label.setFontScale(1.3f);
            label.pack();
            label.setPosition(250.0f, 40.0f, 16);
            group2.addActor(label);
            Image image = new Image(q7.d.i().p("games/trouble/atlas0/a" + (this.f64427f.get(i10).intValue() + 1) + ".png"));
            image.setPosition(300.0f, 40.0f, 1);
            group2.addActor(image);
            String[] strArr = f64425i;
            Label label2 = new Label(strArr[Math.min(i10, strArr.length - 1)], new Label.LabelStyle(q7.d.i().h("font"), f64424h));
            label2.setFontScale(1.3f);
            label2.pack();
            label2.setPosition(f12, 40.0f, 16);
            group2.addActor(label2);
            group2.setPosition(f17, 50.0f);
            group2.addAction(Actions.moveTo(f17, (((f14 / f19) + f16) - (i10 * 130.0f)) - f18, 0.4f));
            group.addActor(group2);
            i10++;
            f13 = f18;
            f15 = f19;
        }
    }

    private o7.a L(String str, String str2, Runnable runnable) {
        o7.a aVar = new o7.a(q7.d.i().p(str), 332.0f, 167.0f, runnable);
        Image image = new Image(q7.d.i().p(str2));
        image.setPosition(166.0f, 83.5f, 1);
        image.setTouchable(Touchable.disabled);
        aVar.addActor(image);
        return aVar;
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
        Actor image = new Image(q7.d.i().p("menu/atlas0/ui/popup_htp.png"));
        image.setSize(f10, f11);
        group.addActor(image);
        K(group, f10, f11);
        Actor actorL = L("menu/atlas0/ui/btn/btn_green1.png", "menu/atlas0/ui/ui_replay.png", new a());
        float f12 = f10 / 2.0f;
        actorL.setPosition(f12 - 50.0f, 50.0f, 20);
        group.addActor(actorL);
        Actor actorL2 = L("menu/atlas0/ui/btn/btn_blue1.png", "menu/atlas0/ui/ui_rating.png", new b());
        actorL2.setPosition(f12 + 50.0f, 50.0f, 12);
        group.addActor(actorL2);
        Actor image2 = new Image(q7.d.i().p("menu/atlas0/ui/popup_title.png"));
        image2.setPosition(f12, f11, 1);
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        group.addActor(image2);
        Label label = new Label(f9.c.b("game_over"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(2.0f);
        label.setAlignment(1);
        label.pack();
        if (label.getPrefWidth() > 600.0f) {
            label.setFontScale(1200.0f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(f12, image2.getY() + 120.0f, 4);
        label.setTouchable(touchable);
        group.addActor(label);
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        q7.d.i().s("menu/sound/gameover.mp3").play();
        int i10 = r7.e.f70585g - 1;
        r7.e.f70585g = i10;
        if (i10 == 0) {
            new i(getWidth(), getHeight(), this.f64426e).show(stage);
        }
    }
}
