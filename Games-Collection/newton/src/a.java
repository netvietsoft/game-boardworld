package m8;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f68141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f68142b;

    /* JADX INFO: renamed from: m8.a$a, reason: collision with other inner class name */
    public class RunnableC1558a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f68143a;

        public RunnableC1558a(Runnable runnable) {
            this.f68143a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.H(false);
            this.f68143a.run();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f68145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f68146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Runnable f68147c;

        public b(float f10, float f11, Runnable runnable) {
            this.f68145a = f10;
            this.f68146b = f11;
            this.f68147c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.o(this.f68145a, this.f68146b, this.f68147c);
        }
    }

    public a(int i10) {
        this.f68142b = i10;
        setSize(91.0f, 91.0f);
        Touchable touchable = Touchable.disabled;
        setTouchable(touchable);
        d dVarI = d.i();
        StringBuilder sb = new StringBuilder();
        sb.append("games/newton/atlas0/");
        sb.append(i10 == 1 ? "ball_red.png" : "ball_yel.png");
        Actor image = new Image(dVarI.p(sb.toString()));
        image.setTouchable(touchable);
        addActor(image);
        Image image2 = new Image(d.i().p("games/newton/atlas0/ball_glow.png"));
        this.f68141a = image2;
        image2.setPosition(45.5f, 45.5f, 1);
        image2.setTouchable(touchable);
        image2.setVisible(false);
        addActor(image2);
    }

    public int F() {
        return this.f68142b;
    }

    public void G(float f10, float f11) {
        d.i().s("games/newton/sound/drop2.mp3").play();
        clearActions();
        addAction(Actions.moveToAligned(f10, f11, 1, 0.2f));
    }

    public void H(boolean z10) {
        this.f68141a.setVisible(z10);
    }

    public void I(float f10, float f11, float f12, Runnable runnable) {
        clearActions();
        addAction(Actions.sequence(Actions.moveTo(getX(), f10, 0.6f), Actions.run(new b(f11, f12, runnable))));
    }

    public void o(float f10, float f11, Runnable runnable) {
        d.i().s("games/newton/sound/drop2.mp3").play();
        clearActions();
        addAction(Actions.sequence(Actions.moveToAligned(f10, f11, 1, 0.6f, com.badlogic.gdx.math.d.R), Actions.run(new RunnableC1558a(runnable))));
    }
}
