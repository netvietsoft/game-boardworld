package r7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public class e extends o7.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f70585g = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mygdx.b f70586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f70587f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.hide();
            e.this.f70586e.f60721b.a(e.this.f70587f);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f70586e.f60724e.a();
        }
    }

    public e(float f10, float f11, com.mygdx.b bVar, Runnable runnable) {
        super(f10, f11, 792.0f, 695.0f);
        this.f70586e = bVar;
        this.f70587f = runnable;
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
        Actor image = new Image(q7.d.i().p("menu/atlas0/ui/popup_title.png"));
        float f12 = f10 / 2.0f;
        image.setPosition(f12, f11, 4);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group.addActor(image);
        Label label = new Label(f9.c.b("game_over"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(2.0f);
        label.setAlignment(1);
        label.pack();
        if (label.getPrefWidth() > 600.0f) {
            label.setFontScale(1200.0f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(f12, f11 + 120.0f, 4);
        label.setTouchable(touchable);
        group.addActor(label);
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png"), 332.0f, 167.0f, new a());
        Image image2 = new Image(q7.d.i().p("menu/atlas0/ui/ui_replay.png"));
        image2.setPosition(166.0f, 83.5f, 1);
        image2.setTouchable(touchable);
        aVar.addActor(image2);
        aVar.setPosition(f12 - 50.0f, 0.0f, 20);
        group.addActor(aVar);
        o7.a aVar2 = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_blue1.png"), 332.0f, 167.0f, new b());
        Image image3 = new Image(q7.d.i().p("menu/atlas0/ui/ui_rating.png"));
        image3.setPosition(166.0f, 83.5f, 1);
        image3.setTouchable(touchable);
        aVar2.addActor(image3);
        aVar2.setPosition(f12 + 50.0f, 0.0f, 12);
        group.addActor(aVar2);
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        q7.d.i().s("menu/sound/gameover.mp3").play();
        int i10 = f70585g - 1;
        f70585g = i10;
        if (i10 == 0) {
            new i(getWidth(), getHeight(), this.f70586e).show(stage);
        }
    }
}
