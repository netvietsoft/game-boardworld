package v7;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.bigcatch.BigCatchScreen;
import d3.g;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[][] f71670j = {new float[]{55.0f, -60.0f}, new float[]{60.0f, -132.0f}, new float[]{63.0f, -203.0f}, new float[]{62.0f, -277.0f}, new float[]{63.0f, -345.0f}, new float[]{66.0f, -429.0f}, new float[]{68.0f, -507.0f}};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float[] f71671k = {380.0f, 320.0f, 240.0f, 160.0f, 80.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigCatchScreen f71672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ShapeRenderer f71673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Group f71675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Image[] f71676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Image f71677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f71678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f71679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f71680i;

    /* JADX INFO: renamed from: v7.a$a, reason: collision with other inner class name */
    public class C1640a extends Group {
        public C1640a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
        public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
            a.this.K(aVar);
            super.draw(aVar, f10);
            a.this.M(aVar);
        }
    }

    public class b extends ClickListener {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            a.this.N();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.P();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.L();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.setVisible(false);
            a.this.f71672a.H0();
        }
    }

    public a(BigCatchScreen bigCatchScreen, String str, int i10, float f10, float f11, ShapeRenderer shapeRenderer) {
        Image[] imageArr = new Image[f71670j.length];
        this.f71676e = imageArr;
        this.f71680i = 2;
        this.f71672a = bigCatchScreen;
        this.f71673b = shapeRenderer;
        this.f71674c = i10;
        setSize(300.0f, 300.0f);
        setOrigin(1);
        setPosition(f10, f11);
        C1640a c1640a = new C1640a();
        this.f71675d = c1640a;
        c1640a.setSize(277.0f, 306.0f);
        c1640a.setPosition(150.0f, 150.0f, 1);
        c1640a.setTouchable(Touchable.disabled);
        addActor(c1640a);
        this.f71678g = c1640a.getY();
        for (int length = imageArr.length - 1; length >= 0; length--) {
            Image image = new Image(q7.d.i().p(str + (length + 2) + ".png"));
            float[] fArr = f71670j[length];
            image.setPosition(fArr[0], fArr[1]);
            this.f71676e[length] = image;
            this.f71675d.addActor(image);
        }
        this.f71675d.addActor(new Image(q7.d.i().p(str + "1.png")));
        Image image2 = new Image(q7.d.i().p(str + "rod_red.png"));
        this.f71677f = image2;
        image2.setPosition(161.0f, -143.0f);
        image2.setTouchable(Touchable.disabled);
        image2.setVisible(false);
        addActor(image2);
        this.f71679h = image2.getY();
        addListener(new b());
    }

    private void layout() {
        Image[] imageArr;
        int i10 = 0;
        while (true) {
            imageArr = this.f71676e;
            if (i10 >= imageArr.length) {
                break;
            }
            Image image = imageArr[i10];
            float[] fArr = f71670j[i10];
            image.setPosition(fArr[0], fArr[1]);
            i10++;
        }
        float f10 = f71671k[this.f71680i - 2];
        imageArr[5].moveBy(0.0f, f10);
        this.f71676e[6].moveBy(0.0f, f10);
        for (int i11 = 0; i11 <= 4; i11++) {
            this.f71676e[i11].setVisible(this.f71680i >= i11 + 3);
        }
    }

    public final void K(com.badlogic.gdx.graphics.g2d.a aVar) {
        aVar.a();
        int i10 = this.f71674c + 1;
        g.f64393g.b(2960);
        g.f64393g.y(519, i10, 255);
        g.f64393g.g0(7680, 7680, 7681);
        g.f64393g.a(false, false, false, false);
        this.f71673b.E(aVar.q());
        this.f71673b.A(aVar.t());
        this.f71673b.F(ShapeRenderer.ShapeType.Filled);
        this.f71673b.K(0.0f, -600.0f, 300.0f, 600.0f);
        this.f71673b.a();
        g.f64393g.a(true, true, true, true);
        g.f64393g.y(517, i10, 255);
        g.f64393g.g0(7680, 7680, 7680);
        aVar.C();
    }

    public final void L() {
        if (O()) {
            this.f71672a.J0();
        } else {
            addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new e())));
        }
    }

    public final void M(com.badlogic.gdx.graphics.g2d.a aVar) {
        aVar.a();
        g.f64393g.R(2960);
        aVar.C();
    }

    public final void N() {
        this.f71672a.I0();
        q7.d.i().s("games/bigcatch/sound/select2.mp3").play();
        setTouchable(Touchable.disabled);
        layout();
        this.f71677f.setY(this.f71679h + 300.0f);
        this.f71677f.setVisible(true);
        Image image = this.f71677f;
        image.addAction(Actions.sequence(Actions.moveTo(image.getX(), this.f71679h, 1.0f), Actions.run(new c())));
    }

    public boolean O() {
        return this.f71680i == 7;
    }

    public final void P() {
        q7.d.i().s("games/bigcatch/sound/boing1.mp3").play();
        Image image = this.f71677f;
        image.addAction(Actions.moveTo(image.getX(), this.f71679h + 600.0f, 0.4f));
        Group group = this.f71675d;
        group.addAction(Actions.sequence(Actions.moveTo(group.getX(), this.f71678g + 600.0f, 0.4f), Actions.run(new d())));
    }

    public void Q(int i10) {
        this.f71680i = i10;
    }

    public void reset() {
        clearActions();
        this.f71675d.clearActions();
        this.f71677f.clearActions();
        setVisible(true);
        setTouchable(Touchable.enabled);
        setScaleX((f.u(0, 1) * 2.0f) - 1.0f);
        this.f71675d.setY(this.f71678g);
        this.f71677f.setY(this.f71679h);
        this.f71677f.setVisible(false);
        for (int i10 = 0; i10 <= 4; i10++) {
            this.f71676e[i10].setVisible(false);
        }
    }
}
