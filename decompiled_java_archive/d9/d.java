package d9;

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
    public final Image f64431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f64432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f64433c;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f64434a;

        public a(Runnable runnable) {
            this.f64434a = runnable;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            this.f64434a.run();
        }
    }

    public d(int i10, float f10, float f11, Runnable runnable) {
        this.f64432b = f10;
        this.f64433c = f11;
        Actor image = new Image(q7.d.i().p("games/trouble/atlas0/a" + (i10 + 1) + ".png"));
        setSize(image.getWidth(), image.getHeight());
        setOrigin(getWidth() / 2.0f, 0.0f);
        setPosition(f10, f11);
        setTransform(false);
        Image image2 = new Image(q7.d.i().p("games/trouble/atlas0/glow.png"));
        this.f64431a = image2;
        image2.setPosition(getWidth() / 2.0f, getHeight() / 2.0f, 1);
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image2.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.5f, 0.2f, dVar), Actions.alpha(1.0f, 0.2f, dVar))));
        image2.setVisible(false);
        addActor(image2);
        image.setTouchable(touchable);
        addActor(image);
        setTouchable(touchable);
        addListener(new a(runnable));
    }

    public void F() {
        clearActions();
        G(false);
        setPosition(this.f64432b, this.f64433c);
    }

    public void G(boolean z10) {
        this.f64431a.setVisible(z10);
        setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
    }

    public void o() {
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        clearActions();
        addAction(Actions.moveTo(this.f64432b, this.f64433c, 0.4f));
    }
}
