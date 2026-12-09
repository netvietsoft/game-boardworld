package e8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import f9.c;
import q7.d;
import r7.e;
import r7.i;

/* JADX INFO: loaded from: classes5.dex */
public class a extends o7.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f64552h = {"1st", "2nd", "3rd", "4th", "5th"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Color f64553i = new Color(-39169);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mygdx.b f64554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f64555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f64556g;

    /* JADX INFO: renamed from: e8.a$a, reason: collision with other inner class name */
    public class RunnableC1517a implements Runnable {
        public RunnableC1517a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f64554e.f60721b.a(a.this.f64556g);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f64554e.f60724e.a();
        }
    }

    public a(float f10, float f11, com.mygdx.b bVar, int[] iArr, Runnable runnable) {
        super(f10, f11, 931.0f, 1256.0f);
        this.f64554e = bVar;
        this.f64555f = iArr;
        this.f64556g = runnable;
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

    public final Group K(int i10, int i11) {
        Group group = new Group();
        group.setSize(631.0f, 160.0f);
        group.setTouchable(Touchable.disabled);
        Label label = new Label(c.b("player"), new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(250.0f, 80.0f, 16);
        group.addActor(label);
        n nVarP = d.i().p("games/horserace/atlas0/token" + i10 + ".png");
        Image image = new Image(nVarP);
        image.setSize((((float) nVarP.c()) * 150.0f) / ((float) nVarP.b()), 150.0f);
        image.setPosition(300.0f, 80.0f, 1);
        group.addActor(image);
        Label label2 = new Label(f64552h[i11], new Label.LabelStyle(d.i().h("font"), f64553i));
        label2.setFontScale(1.3f);
        label2.pack();
        label2.setPosition(631.0f, 80.0f, 16);
        group.addActor(label2);
        return group;
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
        Actor image = new Image(d.i().p("menu/atlas0/ui/popup_htp.png"));
        image.setSize(f10, f11);
        group.addActor(image);
        float length = (f11 / 2.0f) + (((this.f64555f.length - 1) * 160.0f) / 2.0f) + 50.0f;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f64555f;
            if (i10 >= iArr.length) {
                break;
            }
            Actor actorK = K(iArr[i10], i10);
            float f12 = f10 / 2.0f;
            actorK.setPosition(f12, 50.0f, 4);
            actorK.addAction(Actions.moveTo(f12 - 315.5f, (length - (i10 * 160.0f)) - 80.0f, 0.4f));
            group.addActor(actorK);
            i10++;
        }
        Actor actorL = L("menu/atlas0/ui/btn/btn_green1.png", "menu/atlas0/ui/ui_replay.png", new RunnableC1517a());
        float f13 = f10 / 2.0f;
        actorL.setPosition(f13 - 50.0f, 50.0f, 20);
        group.addActor(actorL);
        Actor actorL2 = L("menu/atlas0/ui/btn/btn_blue1.png", "menu/atlas0/ui/ui_rating.png", new b());
        actorL2.setPosition(f13 + 50.0f, 50.0f, 12);
        group.addActor(actorL2);
        Actor image2 = new Image(d.i().p("menu/atlas0/ui/popup_title.png"));
        image2.setPosition(f13, f11, 1);
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        group.addActor(image2);
        Label label = new Label(c.b("game_over"), new Label.LabelStyle(d.i().h("font_line"), Color.WHITE));
        label.setFontScale(2.0f);
        label.setAlignment(1);
        label.pack();
        if (label.getPrefWidth() > 600.0f) {
            label.setFontScale(1200.0f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(f13, image2.getY() + 120.0f, 4);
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
            new i(getWidth(), getHeight(), this.f64554e).show(stage);
        }
    }
}
