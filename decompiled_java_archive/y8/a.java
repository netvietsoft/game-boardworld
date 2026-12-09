package y8;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.physics.box2d.joints.MouseJoint;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import n3.e;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Image {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Body f73417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f73418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f73419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final World f73420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Body f73421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MouseJoint f73422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f73423g;

    /* JADX INFO: renamed from: y8.a$a, reason: collision with other inner class name */
    public class C1668a extends InputListener {

        /* JADX INFO: renamed from: y8.a$a$a, reason: collision with other inner class name */
        public class RunnableC1669a implements Runnable {
            public RunnableC1669a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.N();
            }
        }

        public C1668a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (a.this.f73422f != null) {
                return false;
            }
            a.this.f73423g = i10;
            a aVar = a.this;
            aVar.M(aVar.L(f10, f11));
            a.this.clearActions();
            a.this.addAction(Actions.sequence(Actions.delay(0.2f), Actions.run(new RunnableC1669a())));
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (a.this.f73422f == null || a.this.f73423g != i10) {
                return;
            }
            a.this.f73422f.b(a.this.L(f10, f11).m165scl(0.01f));
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (a.this.f73422f == null || a.this.f73423g != i10) {
                return;
            }
            d.i().s("menu/sound/obj/quick1.mp3").play();
            a.this.N();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            aVar.f73417a.r(aVar.f73418b / 100.0f, a.this.f73419c / 100.0f, a.this.getRotation() * 0.017453292f);
            a.this.f73417a.n(true);
            a.this.setTouchable(Touchable.enabled);
        }
    }

    public a(n nVar, World world, Body body, Body body2, float f10, float f11) {
        super(nVar);
        this.f73420d = world;
        this.f73421e = body;
        this.f73417a = body2;
        this.f73418b = f10;
        this.f73419c = f11;
        setOrigin(1);
        setPosition(f10, f11, 1);
        addListener(new C1668a());
    }

    public final Vector2 L(float f10, float f11) {
        return getParent().stageToLocalCoordinates(localToStageCoordinates(new Vector2(f10, f11)));
    }

    public final void M(Vector2 vector2) {
        e eVar = new e();
        eVar.f68270g = 30.0f;
        eVar.f68271h = 0.8f;
        eVar.f68269f = 140.0f;
        eVar.f33474d = true;
        eVar.f33472b = this.f73421e;
        eVar.f33473c = this.f73417a;
        eVar.f68268e.set(vector2.f33321x / 100.0f, vector2.f33322y / 100.0f);
        this.f73417a.p(true);
        this.f73422f = (MouseJoint) this.f73420d.o(eVar);
    }

    public final void N() {
        MouseJoint mouseJoint = this.f73422f;
        if (mouseJoint == null) {
            return;
        }
        this.f73420d.I(mouseJoint);
        this.f73422f = null;
    }

    public void O() {
        if (this.f73417a.k()) {
            setPosition(this.f73417a.h().f33321x * 100.0f, this.f73417a.h().f33322y * 100.0f, 1);
            setRotation(this.f73417a.d() * 57.295776f);
        }
    }

    public void reset() {
        N();
        clearActions();
        this.f73417a.q(0.0f, 0.0f);
        this.f73417a.o(0.0f);
        this.f73417a.n(false);
        setTouchable(Touchable.disabled);
        addAction(Actions.sequence(Actions.moveToAligned(this.f73418b, this.f73419c, 1, 0.4f), Actions.run(new b())));
    }
}
