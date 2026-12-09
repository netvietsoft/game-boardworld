package a8;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Group f3994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f3995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f3996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3998e;

    /* JADX INFO: renamed from: a8.a$a, reason: collision with other inner class name */
    public class RunnableC0001a implements Runnable {
        public RunnableC0001a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.i().s("games/fishing/sound/snake_roll.mp3").play();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f4000a;

        public b(Runnable runnable) {
            this.f4000a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.setVisible(false);
            this.f4000a.run();
        }
    }

    public a(String str, float f10, float f11) {
        setSize(992.0f, 1363.0f);
        setPosition(f10, f11);
        setTouchable(Touchable.disabled);
        setVisible(false);
        addActor(new Image(d.i().p(str + "can_cau1.png")));
        Image image = new Image(d.i().p(str + "day_cau.png"));
        this.f3995b = image;
        image.setOrigin(0.0f, image.getHeight() / 2.0f);
        addActor(image);
        Group group = new Group();
        this.f3994a = group;
        group.setSize(48.0f, 77.0f);
        group.setPosition(970.0f, 400.0f, 1);
        group.addActor(new Image(d.i().p(str + "moc_cau.png")));
        addActor(group);
        this.f3997d = group.getX();
        this.f3998e = group.getY();
        Image image2 = new Image(d.i().p(str + "ca/ca1.png"));
        this.f3996c = image2;
        image2.setOrigin(1);
        image2.setVisible(false);
        group.addActor(image2);
    }

    private void I() {
        Vector2 vector2 = new Vector2(this.f3994a.getX(1) - 970.0f, this.f3994a.getY(1) - 1354.0f);
        Image image = this.f3995b;
        image.setPosition(970.0f, 1354.0f - (image.getHeight() / 2.0f));
        this.f3995b.setWidth(vector2.len());
        this.f3995b.setRotation(vector2.angleDeg());
    }

    public boolean F() {
        return this.f3996c.isVisible();
    }

    public void G(String str, float f10) {
        clearActions();
        this.f3994a.clearActions();
        setVisible(false);
        this.f3994a.setPosition(this.f3997d, this.f3998e);
        this.f3996c.setVisible(false);
        n nVarP = d.i().p(str);
        this.f3996c.setDrawable(new TextureRegionDrawable(nVarP));
        this.f3996c.setSize(nVarP.c(), nVarP.b());
        this.f3996c.setOrigin(1);
        this.f3996c.setScale(f10, 1.0f);
        this.f3996c.setPosition(24.0f, 10.0f, 2);
    }

    public void H() {
        this.f3996c.setVisible(true);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        super.act(f10);
        I();
    }

    public void o(Runnable runnable, Runnable runnable2) {
        setVisible(true);
        this.f3994a.clearActions();
        this.f3994a.addAction(Actions.sequence(Actions.moveTo(this.f3997d, 1263.0f, 0.4f), Actions.run(new RunnableC0001a()), Actions.moveTo(this.f3997d, this.f3998e, 0.4f), Actions.run(runnable), Actions.moveTo(this.f3997d, 1263.0f, 0.4f), Actions.run(new b(runnable2))));
    }
}
