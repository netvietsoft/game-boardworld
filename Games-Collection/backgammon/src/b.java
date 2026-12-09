package t7;

import com.badlogic.gdx.graphics.Color;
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
    public final com.mygdx.b f71319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f71320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f71321g;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.hide();
            b.this.f71319e.f60721b.a(b.this.f71321g);
        }
    }

    /* JADX INFO: renamed from: t7.b$b, reason: collision with other inner class name */
    public class RunnableC1630b implements Runnable {
        public RunnableC1630b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f71319e.f60724e.a();
        }
    }

    public b(float f10, float f11, com.mygdx.b bVar, boolean z10, Runnable runnable) {
        super(f10, f11, 748.0f, 853.0f);
        this.f71319e = bVar;
        this.f71320f = z10;
        this.f71321g = runnable;
    }

    private o7.a K(String str, String str2, Runnable runnable) {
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

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
        Group group2 = new Group();
        group2.setSize(853.0f, 748.0f);
        group2.setOrigin(1);
        group2.setRotation(-90.0f);
        group2.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        group.addActor(group2);
        group2.addActor(new Image(d.i().p("menu/atlas0/ui/popup_gameover.png")));
        o7.a aVarK = K("menu/atlas0/ui/btn/btn_green1.png", "menu/atlas0/ui/ui_replay.png", new a());
        aVarK.setPosition(376.5f, 50.0f, 20);
        group2.addActor(aVarK);
        o7.a aVarK2 = K("menu/atlas0/ui/btn/btn_blue1.png", "menu/atlas0/ui/ui_rating.png", new RunnableC1630b());
        aVarK2.setPosition(476.5f, 50.0f, 12);
        group2.addActor(aVarK2);
        Image image = new Image(d.i().p("menu/atlas0/ui/popup_title.png"));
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
        d dVarI = d.i();
        StringBuilder sb = new StringBuilder();
        sb.append("menu/atlas0/new0/checker_");
        sb.append(this.f71320f ? "white" : "black");
        sb.append(".png");
        Image image2 = new Image(dVarI.p(sb.toString()));
        image2.setOrigin(1);
        image2.setScale(1.6f);
        image2.setPosition(346.5f, 474.0f, 1);
        image2.setTouchable(touchable);
        group2.addActor(image2);
        Label label2 = new Label(c.b("win"), new Label.LabelStyle(d.i().h("font"), new Color(-39169)));
        label2.setFontScale(1.3f);
        label2.setPosition(466.5f, 474.0f, 8);
        label2.setTouchable(touchable);
        group2.addActor(label2);
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        d.i().s("menu/sound/gameover.mp3").play();
        int i10 = e.f70585g - 1;
        e.f70585g = i10;
        if (i10 == 0) {
            new i(getWidth(), getHeight(), this.f71319e).show(stage);
        }
    }
}
