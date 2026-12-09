package w7;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.math.d;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
/* JADX INFO: loaded from: classes5.dex */
public class a extends Image {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Body f72424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f72425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f72426d;

    /* JADX INFO: renamed from: w7.a$a, reason: collision with other inner class name */
    public class RunnableC1654a implements Runnable {
        public RunnableC1654a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.o();
        }
    }

    public a(n nVar, Body body, int i10, float f10, float f11) {
        super(nVar);
        this.f72424b = body;
        this.f72423a = i10;
        this.f72425c = f10;
        this.f72426d = f11;
        setSize(66.0f, 66.0f);
        setOrigin(1);
        setPosition(f10, f11, 1);
        setTouchable(Touchable.disabled);
        body.n(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        this.f72424b.r((getX() + 33.0f) / 100.0f, (getY() + 33.0f) / 100.0f, getRotation() * 0.017453292f);
        this.f72424b.q(0.0f, 0.0f);
        this.f72424b.o(0.0f);
        this.f72424b.n(true);
    }

    public void F() {
        clearActions();
        setVisible(true);
        getColor().f32883a = 1.0f;
        addAction(Actions.sequence(Actions.moveToAligned(this.f72425c, this.f72426d, 1, 0.6f), Actions.run(new RunnableC1654a())));
    }

    public void G(float f10, float f11) {
        this.f72424b.q(0.0f, 0.0f);
        this.f72424b.o(0.0f);
        this.f72424b.n(false);
        clearActions();
        addAction(Actions.sequence(Actions.moveToAligned(f10, f11, 1, 0.4f, d.R), Actions.alpha(0.0f, 0.4f), Actions.visible(false), Actions.alpha(1.0f)));
    }

    public void H(float f10, float f11, Runnable runnable) {
        clearActions();
        setVisible(true);
        getColor().f32883a = 1.0f;
        addAction(Actions.sequence(Actions.moveToAligned(f10, f11, 1, 0.4f), Actions.visible(false), Actions.run(runnable)));
    }

    public void I() {
        if (this.f72424b.k()) {
            setPosition(this.f72424b.h().f33321x * 100.0f, this.f72424b.h().f33322y * 100.0f, 1);
            setRotation(this.f72424b.d() * 57.295776f);
        }
    }

    public void reset() {
        clearActions();
        setVisible(true);
        getColor().f32883a = 1.0f;
        setPosition(this.f72425c, this.f72426d, 1);
        o();
    }
}
