package k8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f66783e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.hide();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f66785a;

        public b(Runnable runnable) {
            this.f66785a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f66785a.run();
        }
    }

    public g(float f10, float f11, String str, float f12) {
        super(f10, f11, 792.0f, 695.0f);
        J(str, f12);
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    public void I(float f10) {
        addAction(Actions.sequence(Actions.delay(f10), Actions.run(new a())));
    }

    public final void J(String str, float f10) {
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/popup_title2.png"));
        image.setPosition(396.0f, 725.0f, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        this.f68777a.addActor(image);
        Label label = new Label(str, new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(f10);
        label.setAlignment(1);
        label.pack();
        if (label.getPrefWidth() > 600.0f) {
            label.setFontScale((f10 * 600.0f) / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(396.0f, ((image.getHeight() / 2.0f) + 725.0f) - 30.0f, 2);
        label.setTouchable(touchable);
        this.f68777a.addActor(label);
        Image image2 = new Image(q7.d.i().p("menu/atlas0/ui/popup_small.png"));
        image2.setTouchable(touchable);
        this.f68777a.addActor(image2);
    }

    public void K(Runnable runnable) {
        this.f66783e = runnable;
    }

    @Override // o7.b
    public void hide() {
        Stage stage = getStage();
        super.hide();
        Runnable runnable = this.f66783e;
        if (runnable == null || stage == null) {
            return;
        }
        this.f66783e = null;
        stage.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new b(runnable))));
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        this.f68777a.clearActions();
        this.f68777a.setScale(0.0f);
        this.f68777a.addAction(Actions.scaleTo(1.3f, 1.3f, 0.3f, com.badlogic.gdx.math.d.O));
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
    }
}
