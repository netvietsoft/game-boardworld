package a8;

import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.fishing.FishingScreen;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FishingScreen f4002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f4004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.a f4005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4007f;

    public class a extends ClickListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            b.this.J();
        }
    }

    /* JADX INFO: renamed from: a8.b$b, reason: collision with other inner class name */
    public class RunnableC0002b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f4009a;

        public RunnableC0002b(int i10) {
            this.f4009a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.M(this.f4009a);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.L();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.K();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f4005d.F()) {
                return;
            }
            b.this.setTouchable(Touchable.enabled);
        }
    }

    public b(FishingScreen fishingScreen, String str, float f10, float f11) {
        this.f4002a = fishingScreen;
        this.f4003b = str;
        setSize(129.0f, 132.0f);
        setPosition(f10, f11);
        Actor image = new Image(q7.d.i().p(str + "lo_cau_ca.png"));
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        addActor(image);
        Image image2 = new Image(q7.d.i().p(str + "ca/ca1_0.png"));
        this.f4004c = image2;
        image2.setOrigin(1);
        image2.setTouchable(touchable);
        addActor(image2);
        a8.a aVar = new a8.a(str, -903.0f, -275.0f);
        this.f4005d = aVar;
        addActor(aVar);
        addListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (this.f4007f != 2) {
            return;
        }
        this.f4004c.setVisible(false);
        this.f4004c.clearActions();
        q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        this.f4005d.H();
        this.f4002a.H0();
    }

    public final void J() {
        setTouchable(Touchable.disabled);
        this.f4005d.o(new d(), new e());
    }

    public final void L() {
        SequenceAction sequenceActionSequence = Actions.sequence(Actions.delay(f.s(0.3f, 1.3f)));
        int i10 = 0;
        int[] iArr = {0, 1, 2, 2, 1, 0};
        while (i10 < 6) {
            sequenceActionSequence.addAction(Actions.run(new RunnableC0002b(iArr[i10])));
            sequenceActionSequence.addAction(Actions.delay(i10 == 2 ? 0.4f : 0.1f));
            i10++;
        }
        sequenceActionSequence.addAction(Actions.run(new c()));
        this.f4004c.addAction(sequenceActionSequence);
    }

    public final void M(int i10) {
        this.f4007f = i10;
        this.f4004c.setDrawable(new TextureRegionDrawable(q7.d.i().p(this.f4003b + "ca/ca" + this.f4006e + "_" + i10 + ".png")));
        this.f4004c.setSize(129.0f, 132.0f);
    }

    public void reset() {
        this.f4006e = f.u(1, 4);
        float fU = (f.u(0, 1) * 2.0f) - 1.0f;
        this.f4004c.setVisible(true);
        this.f4004c.clearActions();
        this.f4004c.setScale(fU, 1.0f);
        M(0);
        this.f4005d.G(this.f4003b + "ca/ca" + this.f4006e + ".png", fU);
        setTouchable(Touchable.enabled);
        L();
    }
}
