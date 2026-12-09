package b9;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
/* JADX INFO: loaded from: classes5.dex */
public class d extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f27821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f27822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f27823c;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f27824a;

        public a(Runnable runnable) {
            this.f27824a = runnable;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            this.f27824a.run();
        }
    }

    public d(String str, Runnable runnable) {
        Actor image = new Image(q7.d.i().p("games/sorry/atlas0/pieces/piece_" + str + ".png"));
        setSize(image.getWidth(), image.getHeight());
        setOrigin(getWidth() / 2.0f, 0.0f);
        setScale(0.5f);
        Image image2 = new Image(q7.d.i().p("games/sorry/atlas0/pieces/piece_glow.png"));
        this.f27821a = image2;
        image2.setPosition(getWidth() / 2.0f, getHeight() / 2.0f, 1);
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image2.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.5f, 0.4f, dVar), Actions.alpha(1.0f, 0.4f, dVar))));
        image2.setVisible(false);
        addActor(image2);
        image.setTouchable(touchable);
        addActor(image);
        setTouchable(touchable);
        addListener(new a(runnable));
    }

    public void F() {
        this.f27821a.setVisible(true);
        setTouchable(Touchable.enabled);
    }

    public void G() {
        clearActions();
        o();
        setScale(0.5f);
        setPosition(this.f27822b, this.f27823c, 4);
    }

    public void H(float f10, float f11) {
        this.f27822b = f10;
        this.f27823c = f11;
    }

    public void o() {
        this.f27821a.setVisible(false);
        setTouchable(Touchable.disabled);
    }
}
