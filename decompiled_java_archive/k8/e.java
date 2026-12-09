package k8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f66774a;

        public a(Runnable runnable) {
            this.f66774a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f66774a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public static void a(Stage stage, String str, boolean z10, Runnable runnable) {
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        Group groupC = c(stage, runnable);
        groupC.setY(groupC.getY() + 200.0f);
        q7.d dVarI = q7.d.i();
        StringBuilder sb = new StringBuilder();
        sb.append("games/monopoly/atlas0/card/card_");
        sb.append(z10 ? "chest" : "chance");
        sb.append(".png");
        Image image = new Image(dVarI.p(sb.toString()));
        image.setPosition(0.0f, 0.0f, 1);
        groupC.addActor(image);
        Label label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font"), Color.BLACK));
        label.setWrap(true);
        label.setAlignment(1);
        label.setSize(image.getWidth() - 140.0f, image.getHeight() - 140.0f);
        h.a(label, 1.0f);
        label.setPosition(0.0f, 6.0f, 1);
        groupC.addActor(label);
    }

    public static void b(Stage stage, int i10, Runnable runnable) {
        q7.d.i().s("menu/sound/obj/wrong.mp3").play();
        Group groupC = c(stage, runnable);
        groupC.addActor(f("menu/texture/glow_red.png"));
        Image imageE = h.e(i10);
        imageE.setPosition(0.0f, 0.0f, 1);
        groupC.addActor(imageE);
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/jail.png"));
        image.setPosition(0.0f, 0.0f, 1);
        groupC.addActor(image);
    }

    public static Group c(Stage stage, Runnable runnable) {
        Group group = new Group();
        group.setPosition(stage.getWidth() / 2.0f, stage.getHeight() / 2.0f);
        group.setTouchable(Touchable.disabled);
        group.getColor().f32883a = 0.0f;
        group.addAction(Actions.sequence(Actions.fadeIn(0.4f), Actions.delay(1.6f), Actions.fadeOut(0.4f), Actions.run(new a(runnable)), Actions.removeActor()));
        stage.addActor(group);
        return group;
    }

    public static void d(Stage stage, int i10, int i11, int i12, Runnable runnable) {
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        Group groupC = c(stage, runnable);
        Image imageE = h.e(i10);
        imageE.setPosition(-265.0f, -98.5f);
        groupC.addActor(imageE);
        Image imageE2 = h.e(i11);
        imageE2.setPosition(173.0f, -98.5f);
        groupC.addActor(imageE2);
        Group groupC2 = h.c(i12);
        groupC2.setPosition(-91.0f, -18.5f);
        groupC.addActor(groupC2);
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/icon_trade.png"));
        image.setPosition(-129.0f, 71.5f);
        groupC.addActor(image);
    }

    public static void e(Stage stage, Runnable runnable) {
        Group groupC = c(stage, runnable);
        groupC.addActor(f("menu/texture/glow_yel.png"));
        Image image = new Image(q7.d.i().p("games/monopoly/texture/isalary.png"));
        image.setPosition(0.0f, 0.0f, 1);
        groupC.addActor(image);
    }

    public static Image f(String str) {
        Image image = new Image(q7.d.i().p(str));
        image.setPosition(0.0f, 0.0f, 1);
        image.setOrigin(1);
        image.addAction(Actions.forever(Actions.rotateBy(360.0f, 2.0f)));
        return image;
    }

    public static void g(Stage stage, boolean z10, Runnable runnable) {
        q7.d.i().s(z10 ? "menu/sound/obj/sgoal.mp3" : "menu/sound/obj/wrong.mp3").play();
        Group groupC = c(stage, runnable);
        groupC.addActor(f("menu/texture/glow_yel.png"));
        Image image = new Image(q7.d.i().p(z10 ? "games/monopoly/texture/deal.png" : "games/monopoly/atlas0/disagree.png"));
        image.setPosition(0.0f, 0.0f, 1);
        groupC.addActor(image);
    }
}
