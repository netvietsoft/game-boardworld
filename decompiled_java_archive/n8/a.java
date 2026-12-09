package n8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import java.util.List;
import q7.d;
import r7.e;
import r7.i;

/* JADX INFO: loaded from: classes5.dex */
public class a extends o7.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Color f68322h = new Color(-39169);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f68323i = {"1ts", "2nd", "3rd", "4th", "5th"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mygdx.b f68324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<String> f68325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f68326g;

    /* JADX INFO: renamed from: n8.a$a, reason: collision with other inner class name */
    public class RunnableC1562a implements Runnable {
        public RunnableC1562a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f68324e.f60721b.a(a.this.f68326g);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f68324e.f60724e.a();
        }
    }

    public a(float f10, float f11, com.mygdx.b bVar, List<String> list, Runnable runnable) {
        super(f10, f11, 931.0f, 1256.0f);
        this.f68324e = bVar;
        this.f68325f = list;
        this.f68326g = runnable;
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

    public final void K(Group group, float f10, float f11) {
        int size = this.f68325f.size();
        float f12 = 300.0f;
        float f13 = f10 - 300.0f;
        float f14 = 80.0f;
        float f15 = (size * 80.0f) + ((size - 1) * 50.0f);
        float f16 = 2.0f;
        float f17 = (f11 / 2.0f) + 50.0f;
        float f18 = (f10 - f13) / 2.0f;
        int i10 = 0;
        while (i10 < size) {
            Group group2 = new Group();
            group2.setSize(f13, f14);
            group2.setTouchable(Touchable.disabled);
            float f19 = f14;
            float f20 = f16;
            Label label = new Label(f9.c.b("player"), new Label.LabelStyle(d.i().h("font"), Color.WHITE));
            label.setFontScale(1.3f);
            label.pack();
            label.setPosition(230.0f, 40.0f, 16);
            group2.addActor(label);
            Image image = new Image(d.i().p("games/oldmaid/texture/pieces/piece_" + this.f68325f.get(i10) + ".png"));
            image.setPosition(f12, 40.0f, 1);
            group2.addActor(image);
            Label label2 = new Label(f68323i[i10], new Label.LabelStyle(d.i().h("font"), f68322h));
            label2.setFontScale(1.3f);
            label2.pack();
            label2.setPosition(f13, 40.0f, 16);
            group2.addActor(label2);
            group2.setPosition(f18, 50.0f);
            group2.addAction(Actions.moveTo(f18, (((f15 / f20) + f17) - (i10 * 130.0f)) - f19, 0.4f));
            group.addActor(group2);
            i10++;
            f14 = f19;
            f16 = f20;
            f12 = 300.0f;
        }
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
        Actor image = new Image(d.i().p("menu/atlas0/ui/popup_htp.png"));
        image.setSize(f10, f11);
        group.addActor(image);
        K(group, f10, f11);
        Actor actorL = L("menu/atlas0/ui/btn/btn_green1.png", "menu/atlas0/ui/ui_replay.png", new RunnableC1562a());
        float f12 = f10 / 2.0f;
        actorL.setPosition(f12 - 50.0f, 50.0f, 20);
        group.addActor(actorL);
        Actor actorL2 = L("menu/atlas0/ui/btn/btn_blue1.png", "menu/atlas0/ui/ui_rating.png", new b());
        actorL2.setPosition(f12 + 50.0f, 50.0f, 12);
        group.addActor(actorL2);
        Actor image2 = new Image(d.i().p("menu/atlas0/ui/popup_title.png"));
        image2.setPosition(f12, f11, 1);
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        group.addActor(image2);
        Label label = new Label(f9.c.b("game_over"), new Label.LabelStyle(d.i().h("font_line"), Color.WHITE));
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
        d.i().s("menu/sound/gameover.mp3").play();
        int i10 = e.f70585g - 1;
        e.f70585g = i10;
        if (i10 == 0) {
            new i(getWidth(), getHeight(), this.f68324e).show(stage);
        }
    }
}
