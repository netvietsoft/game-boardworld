package o7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Group f68777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f68778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68779c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Group f68780d;

    public class a extends ClickListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            if (b.this.F()) {
                b.this.hide();
            }
        }
    }

    public b(float f10, float f11, float f12, float f13) {
        setSize(f10, f11);
        setTouchable(Touchable.enabled);
        Image image = new Image(q7.d.i().u());
        this.f68778b = image;
        image.setSize(f10, f11);
        image.setColor(0.0f, 0.0f, 0.0f, 0.7529412f);
        image.addListener(new a());
        addActor(image);
        Group group = new Group();
        this.f68777a = group;
        group.setSize(f12, f13);
        group.setTransform(true);
        group.setOrigin(f12 / 2.0f, f13 / 2.0f);
        group.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        addActor(group);
    }

    public boolean F() {
        return true;
    }

    public boolean G() {
        return false;
    }

    public void H(String str) {
        Group group = this.f68780d;
        if (group != null) {
            group.remove();
        }
        float width = getWidth() - 100.0f;
        Group group2 = new Group();
        this.f68780d = group2;
        group2.setSize(width, 90.0f);
        this.f68780d.setPosition(getWidth() / 2.0f, getHeight() - 120.0f, 1);
        this.f68780d.setOrigin(1);
        this.f68780d.setScale(0.0f);
        this.f68780d.setTouchable(Touchable.disabled);
        Image image = new Image(q7.d.i().l("shared/atlas0/bt128.png", 50, 50, 50, 50));
        image.setSize(width, 90.0f);
        image.setColor(0.0f, 0.0f, 0.0f, 0.85f);
        this.f68780d.addActor(image);
        Label label = new Label(str, new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(0.6f);
        label.setAlignment(1);
        label.setWrap(true);
        label.setSize(width - 40.0f, 90.0f);
        label.setPosition(20.0f, 0.0f);
        this.f68780d.addActor(label);
        addActor(this.f68780d);
        this.f68780d.toFront();
        this.f68780d.addAction(Actions.sequence(Actions.scaleTo(1.0f, 1.0f, 0.2f, com.badlogic.gdx.math.d.O), Actions.delay(1.8f), Actions.scaleTo(0.0f, 0.0f, 0.15f), Actions.removeActor()));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        super.act(f10);
        if (!G() || getParent() == null || getParent().getChildren().peek() == this) {
            return;
        }
        toFront();
    }

    public void hide() {
        setTouchable(Touchable.disabled);
        this.f68777a.clearActions();
        addAction(Actions.sequence(Actions.fadeOut(0.4f), Actions.removeActor()));
    }

    public abstract void o(Group group, float f10, float f11);

    public void show(Stage stage) {
        this.f68777a.clearActions();
        if (!this.f68779c) {
            Group group = this.f68777a;
            o(group, group.getWidth(), this.f68777a.getHeight());
            this.f68779c = true;
        }
        stage.addActor(this);
        getColor().f32883a = 1.0f;
        setTouchable(Touchable.enabled);
        this.f68777a.setScale(0.0f);
        this.f68777a.addAction(Actions.scaleTo(1.0f, 1.0f, 0.3f, com.badlogic.gdx.math.d.O));
    }
}
