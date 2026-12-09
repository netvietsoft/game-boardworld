package z8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import f9.c;
import java.util.List;
import q7.d;
import r7.e;
import r7.i;

/* JADX INFO: loaded from: classes5.dex */
public class a extends o7.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Color f73704i = new Color(-39169);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f73705j = {"1st", "2nd", "3rd", "4th", "5th"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mygdx.b f73706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<Integer> f73708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Runnable f73709h;

    /* JADX INFO: renamed from: z8.a$a, reason: collision with other inner class name */
    public class RunnableC1677a implements Runnable {
        public RunnableC1677a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f73706e.f60721b.a(a.this.f73709h);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f73706e.f60724e.a();
        }
    }

    public a(float f10, float f11, com.mygdx.b bVar, String str, List<Integer> list, Runnable runnable) {
        super(f10, f11, 1004.8f, 744.8f);
        this.f73706e = bVar;
        this.f73707f = str;
        this.f73708g = list;
        this.f73709h = runnable;
        this.f68777a.moveBy(-50.0f, 0.0f);
    }

    private o7.a M(String str, String str2, Runnable runnable) {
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

    public final Group K(int i10, int i11) {
        Group group = new Group();
        group.setSize(631.0f, 80.0f);
        group.setTouchable(Touchable.disabled);
        Label label = new Label(c.b("player"), new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        label.setFontScale(1.3f);
        label.setAlignment(16);
        label.pack();
        label.setPosition(250.0f, 40.0f, 16);
        group.addActor(label);
        Image image = new Image(d.i().p(this.f73707f + "turtle" + i11 + ".png"));
        image.setSize(180.0f, 139.2f);
        image.setPosition(330.0f, 40.0f, 1);
        group.addActor(image);
        Label label2 = new Label(f73705j[i10], new Label.LabelStyle(d.i().h("font"), f73704i));
        label2.setFontScale(1.3f);
        label2.setAlignment(16);
        label2.pack();
        label2.setPosition(631.0f, 40.0f, 16);
        group.addActor(label2);
        return group;
    }

    public final void L(Group group) {
        int iMin = Math.min(this.f73708g.size(), f73705j.length);
        float f10 = (iMin * 80.0f) + ((iMin - 1) * 50.0f);
        int i10 = 0;
        while (i10 < iMin) {
            Group groupK = K(i10, this.f73708g.get(i10).intValue());
            int i11 = i10 + 1;
            groupK.setPosition(150.0f, ((678.0f + (f10 / 2.0f)) - (i11 * 80.0f)) - (i10 * 50.0f));
            group.addActor(groupK);
            i10 = i11;
        }
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
        Group group2 = new Group();
        group2.setSize(931.0f, 1256.0f);
        group2.setOrigin(1);
        group2.setRotation(-90.0f);
        group2.setScale(0.8f);
        group2.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        group.addActor(group2);
        Actor image = new Image(d.i().p("menu/atlas0/ui/popup_htp.png"));
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group2.addActor(image);
        L(group2);
        Actor actorM = M("menu/atlas0/ui/btn/btn_green1.png", "menu/atlas0/ui/ui_replay.png", new RunnableC1677a());
        actorM.setPosition(415.5f, 50.0f, 20);
        group2.addActor(actorM);
        Actor actorM2 = M("menu/atlas0/ui/btn/btn_blue1.png", "menu/atlas0/ui/ui_rating.png", new b());
        actorM2.setPosition(515.5f, 50.0f, 12);
        group2.addActor(actorM2);
        Actor image2 = new Image(d.i().p("menu/atlas0/ui/popup_title.png"));
        image2.setPosition(465.5f, 1256.0f, 1);
        image2.setTouchable(touchable);
        group2.addActor(image2);
        Label label = new Label(c.b("game_over"), new Label.LabelStyle(d.i().h("font_line"), Color.WHITE));
        label.setFontScale(2.0f);
        label.setAlignment(1);
        label.pack();
        label.setPosition(465.5f, image2.getY() + 120.0f, 4);
        label.setTouchable(touchable);
        group2.addActor(label);
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        d.i().s("menu/sound/gameover.mp3").play();
        int i10 = e.f70585g - 1;
        e.f70585g = i10;
        if (i10 == 0) {
            new i(getWidth(), getHeight(), this.f73706e).show(stage);
        }
    }
}
