package j8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import q7.d;
import r7.e;
import r7.i;

/* JADX INFO: loaded from: classes5.dex */
public class a extends o7.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Color f66668i = new Color(-39169);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mygdx.b f66669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f66670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Runnable f66672h;

    /* JADX INFO: renamed from: j8.a$a, reason: collision with other inner class name */
    public class RunnableC1543a implements Runnable {
        public RunnableC1543a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f66669e.f60721b.a(a.this.f66672h);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f66669e.f60724e.a();
        }
    }

    public class c extends TemporalAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Label f66675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f66676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f66677c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f10, Label label, String str, int i10) {
            super(f10);
            this.f66675a = label;
            this.f66676b = str;
            this.f66677c = i10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
        public void update(float f10) {
            this.f66675a.setText(this.f66676b + ": " + ((int) (this.f66677c * f10)));
        }
    }

    public a(float f10, float f11, com.mygdx.b bVar, int i10, int i11, Runnable runnable) {
        super(f10, f11, 748.0f, 853.0f);
        this.f66669e = bVar;
        this.f66670f = i10;
        this.f66671g = i11;
        this.f66672h = runnable;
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

    public final Label L(String str, int i10, float f10, int i11) {
        Label label = new Label(str + ": 0", new Label.LabelStyle(d.i().h("font"), f66668i));
        label.setFontScale(1.5f);
        label.setAlignment(1);
        label.setSize(400.0f, 60.0f);
        label.setPosition(426.5f, f10, i11);
        label.setTouchable(Touchable.disabled);
        label.addAction(new c(0.6f, label, str, i10));
        return label;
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
        o7.a aVarK = K("menu/atlas0/ui/btn/btn_green1.png", "menu/atlas0/ui/ui_replay.png", new RunnableC1543a());
        aVarK.setPosition(376.5f, 50.0f, 20);
        group2.addActor(aVarK);
        o7.a aVarK2 = K("menu/atlas0/ui/btn/btn_blue1.png", "menu/atlas0/ui/ui_rating.png", new b());
        aVarK2.setPosition(476.5f, 50.0f, 12);
        group2.addActor(aVarK2);
        Image image = new Image(d.i().p("menu/atlas0/ui/popup_title.png"));
        image.setPosition(426.5f, 748.0f, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group2.addActor(image);
        Label label = new Label(f9.c.b("game_over"), new Label.LabelStyle(d.i().h("font_line"), Color.WHITE));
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
        group2.addActor(L(f9.c.b("player") + " 1", this.f66670f, 474.0f, 4));
        group2.addActor(L(f9.c.b("player") + " 2", this.f66671g, 424.0f, 2));
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        d.i().s("menu/sound/gameover.mp3").play();
        int i10 = e.f70585g - 1;
        e.f70585g = i10;
        if (i10 == 0) {
            new i(getWidth(), getHeight(), this.f66669e).show(stage);
        }
    }
}
