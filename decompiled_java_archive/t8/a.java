package t8;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f71324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f71325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f71327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f71328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f71329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f71330g;

    /* JADX INFO: renamed from: t8.a$a, reason: collision with other inner class name */
    public class RunnableC1631a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Group f71331a;

        public RunnableC1631a(Group group) {
            this.f71331a = group;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.L(this.f71331a);
        }
    }

    public a(String str, int i10, float f10, float f11, float f12) {
        this.f71325b = i10;
        int iU = f.u(1, 3);
        this.f71326c = iU;
        setSize(126.0f, 368.0f);
        setOrigin(4);
        setPosition(f10, f11);
        setRotation(f12);
        this.f71327d = f10;
        this.f71328e = f11;
        this.f71329f = f12;
        Actor image = new Image(d.i().p(str + "bone" + iU + ".png"));
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        addActor(image);
        Image image2 = new Image(d.i().p(str + "bone_highlight.png"));
        this.f71324a = image2;
        image2.setPosition(63.0f, 184.0f, 1);
        image2.setTouchable(touchable);
        image2.setVisible(false);
        addActor(image2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(Group group) {
        if (getParent() == group) {
            return;
        }
        Vector2 vector2LocalToStageCoordinates = getParent().localToStageCoordinates(new Vector2(getX(), getY()));
        group.stageToLocalCoordinates(vector2LocalToStageCoordinates);
        group.addActor(this);
        setPosition(vector2LocalToStageCoordinates.f33321x, vector2LocalToStageCoordinates.f33322y);
    }

    public void F(Group group) {
        clearActions();
        setTouchable(Touchable.disabled);
        addAction(Actions.sequence(Actions.delay(f.s(0.0f, 0.2f)), Actions.parallel(Actions.moveBy(0.0f, f.s(700.0f, 1000.0f), 0.2f, com.badlogic.gdx.math.d.f33356j), Actions.rotateTo(0.0f, 0.2f)), Actions.run(new RunnableC1631a(group)), Actions.parallel(Actions.moveTo(this.f71327d, this.f71328e, 0.2f), Actions.rotateTo(this.f71329f, 0.2f))));
    }

    public int G() {
        return this.f71326c;
    }

    public boolean H() {
        return this.f71330g;
    }

    public void I() {
        this.f71324a.setVisible(false);
        setTouchable(Touchable.disabled);
    }

    public void J() {
        this.f71324a.setVisible(true);
        setTouchable(Touchable.enabled);
    }

    public void K(Runnable runnable) {
        toFront();
        addAction(Actions.sequence(Actions.parallel(Actions.moveTo(this.f71327d, this.f71328e + 700.0f, 0.2f, com.badlogic.gdx.math.d.f33356j), Actions.rotateTo(0.0f, 0.2f)), Actions.run(runnable)));
    }

    public void M() {
        this.f71330g = true;
    }

    public void N(Group group, float f10, Runnable runnable) {
        L(group);
        addAction(Actions.sequence(Actions.parallel(Actions.moveToAligned(f10 + f.s(-300.0f, 300.0f), 100.0f - (this.f71325b * 20.0f), 4, 0.4f), Actions.rotateTo(-90.0f, 0.4f)), Actions.run(runnable)));
    }

    public void reset() {
        this.f71330g = false;
        clearActions();
        I();
    }
}
