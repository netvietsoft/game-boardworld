package z8;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import java.util.List;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f73712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f73713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f73714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f73716e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f73712a.setVisible(true);
        }
    }

    /* JADX INFO: renamed from: z8.b$b, reason: collision with other inner class name */
    public class RunnableC1678b implements Runnable {
        public RunnableC1678b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.i().s("menu/sound/obj/drop_ball.mp3").play();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f73719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f73720b;

        public c(int i10, Runnable runnable) {
            this.f73719a = i10;
            this.f73720b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f73712a.setVisible(false);
            b.F(b.this, this.f73719a);
            this.f73720b.run();
        }
    }

    public b(String str, int i10, float f10, float f11, float f12) {
        setSize(225.0f, 174.0f);
        setOrigin(4);
        setScale(f12);
        setPosition(f10, f11);
        setTouchable(Touchable.disabled);
        this.f73713b = f10;
        this.f73714c = f11;
        addActor(new Image(d.i().p(str + "turtle" + i10 + ".png")));
        d dVarI = d.i();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("effectx.png");
        Image image = new Image(dVarI.p(sb.toString()));
        this.f73712a = image;
        image.setPosition(112.5f, 87.0f, 1);
        image.setVisible(false);
        addActor(image);
    }

    public static /* synthetic */ int F(b bVar, int i10) {
        int i11 = bVar.f73715d + i10;
        bVar.f73715d = i11;
        return i11;
    }

    public void G() {
        this.f73716e = true;
        d.i().s("menu/sound/obj/sgoal.mp3").play();
    }

    public int H() {
        return this.f73715d;
    }

    public boolean I() {
        return this.f73716e;
    }

    public void J(List<Vector2> list, Runnable runnable) {
        SequenceAction sequenceActionSequence = Actions.sequence(Actions.delay(0.6f), Actions.run(new a()));
        for (Vector2 vector2 : list) {
            sequenceActionSequence.addAction(Actions.run(new RunnableC1678b()));
            sequenceActionSequence.addAction(Actions.moveToAligned(vector2.f33321x, vector2.f33322y, 4, 0.2f));
            sequenceActionSequence.addAction(Actions.delay(0.2f));
        }
        sequenceActionSequence.addAction(Actions.run(new c(list.size(), runnable)));
        clearActions();
        addAction(sequenceActionSequence);
    }

    public void reset() {
        clearActions();
        setPosition(this.f73713b, this.f73714c);
        this.f73715d = 0;
        this.f73716e = false;
        this.f73712a.setVisible(false);
    }
}
