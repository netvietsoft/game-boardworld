package q8;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f70349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f70350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f70353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f70354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f70355g;

    /* JADX INFO: renamed from: q8.a$a, reason: collision with other inner class name */
    public class RunnableC1608a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Group f70356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f70357b;

        public RunnableC1608a(Group group, Runnable runnable) {
            this.f70356a = group;
            this.f70357b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.K(this.f70356a);
            this.f70357b.run();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f70359a;

        public b(Runnable runnable) {
            this.f70359a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f70359a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Group f70361a;

        public c(Group group) {
            this.f70361a = group;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.K(this.f70361a);
            a.this.M(this.f70361a, 0.2f, com.badlogic.gdx.math.d.R, null);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Group f70363a;

        public d(Group group) {
            this.f70363a = group;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.K(this.f70363a);
        }
    }

    public a(String str, int i10, float f10, float f11, float f12) {
        this.f70351c = i10;
        setSize(118.0f, 916.0f);
        setOrigin(4);
        setPosition(f10, f11, 4);
        setRotation(f12);
        this.f70352d = getX();
        this.f70353e = getY();
        this.f70354f = f12;
        Actor image = new Image(q7.d.i().p(str + "pocky" + f.u(0, 3) + ".png"));
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        addActor(image);
        Image image2 = new Image(q7.d.i().p(str + "chosen.png"));
        this.f70349a = image2;
        image2.setTouchable(touchable);
        image2.setVisible(false);
        addActor(image2);
        Image image3 = new Image(q7.d.i().p(str + "string.png"));
        this.f70350b = image3;
        image3.setTouchable(touchable);
        image3.setVisible(false);
        addActor(image3);
    }

    public void F(Group group) {
        clearActions();
        setTouchable(Touchable.disabled);
        addAction(Actions.sequence(Actions.delay(f.s(0.0f, 0.2f)), Actions.parallel(Actions.moveBy(0.0f, f.s(700.0f, 1000.0f), 0.2f, com.badlogic.gdx.math.d.f33356j), Actions.rotateTo(0.0f, 0.2f)), Actions.run(new d(group)), Actions.parallel(Actions.moveTo(this.f70352d, this.f70353e, 0.2f), Actions.rotateTo(this.f70354f, 0.2f))));
    }

    public Vector2 G(Group group) {
        return group.stageToLocalCoordinates(localToStageCoordinates(new Vector2(59.0f, 50.0f)));
    }

    public boolean H() {
        return this.f70355g;
    }

    public void I(Group group) {
        toFront();
        addAction(Actions.sequence(Actions.parallel(Actions.moveTo(this.f70352d, this.f70353e + f.s(700.0f, 1000.0f), 0.2f, com.badlogic.gdx.math.d.f33356j), Actions.rotateTo(f.s(-30.0f, 30.0f), 0.2f)), Actions.run(new c(group))));
    }

    public void J(Group group, Runnable runnable) {
        toFront();
        addAction(Actions.sequence(Actions.parallel(Actions.moveTo(this.f70352d, this.f70353e + 700.0f, 0.2f, com.badlogic.gdx.math.d.f33356j), Actions.rotateTo(0.0f, 0.2f)), Actions.run(new RunnableC1608a(group, runnable))));
    }

    public final void K(Group group) {
        if (getParent() == group) {
            return;
        }
        Vector2 vector2LocalToStageCoordinates = getParent().localToStageCoordinates(new Vector2(getX(), getY()));
        group.stageToLocalCoordinates(vector2LocalToStageCoordinates);
        group.addActor(this);
        setPosition(vector2LocalToStageCoordinates.f33321x, vector2LocalToStageCoordinates.f33322y);
    }

    public void L() {
        this.f70355g = true;
        this.f70350b.setVisible(true);
    }

    public void M(Group group, float f10, com.badlogic.gdx.math.d dVar, Runnable runnable) {
        addAction(Actions.sequence(Actions.parallel(Actions.moveToAligned((group.getWidth() / 2.0f) + f.s(-300.0f, 300.0f), 300.0f - (this.f70351c * 20.0f), 4, f10, dVar), Actions.rotateTo(-90.0f, f10, dVar)), Actions.run(new b(runnable))));
    }

    public void reset() {
        this.f70355g = false;
        this.f70350b.setVisible(false);
        this.f70349a.setVisible(true);
        clearActions();
        setTouchable(Touchable.enabled);
    }
}
