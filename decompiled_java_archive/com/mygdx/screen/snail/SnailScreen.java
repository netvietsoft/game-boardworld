package com.mygdx.screen.snail;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SnailScreen extends BaseGameScreen {
    public static final float[] C = {70.0f, 80.0f, 100.0f, 120.0f, 130.0f, 150.0f};
    public static final float[] D = {175.0f, 325.0f, 475.0f, 625.0f, 755.0f, 881.0f};
    public static final float[] E = {53.0f, 50.0f, 45.0f, 40.0f, 37.0f, 33.0f};
    public static final float[][] F = {new float[]{48.0f, 175.0f, 1.0f}, new float[]{61.0f, 322.0f, 0.9f}, new float[]{72.0f, 476.0f, 0.85f}, new float[]{88.0f, 626.0f, 0.8f}, new float[]{102.0f, 758.0f, 0.75f}, new float[]{118.0f, 879.0f, 0.7f}};
    public final List<Integer> A;
    public boolean B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f62012v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Image f62013w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Image f62014x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public o7.a f62015y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final z8.b[] f62016z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnailScreen.this.V0();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f62019b;

        public b(int i10, int i11) {
            this.f62018a = i10;
            this.f62019b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnailScreen.this.X0(this.f62018a, this.f62019b);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f62021a;

        public c(Image image) {
            this.f62021a = image;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnailScreen.this.Y0(this.f62021a, "xdice_ani_" + com.badlogic.gdx.math.f.u(1, 8));
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f62023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f62024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Runnable f62025c;

        public d(Image image, int i10, Runnable runnable) {
            this.f62023a = image;
            this.f62024b = i10;
            this.f62025c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnailScreen.this.Y0(this.f62023a, "xdice_" + this.f62024b);
            Runnable runnable = this.f62025c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z8.b f62027a;

        public e(z8.b bVar) {
            this.f62027a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnailScreen.this.U0(this.f62027a);
        }
    }

    public class f implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SnailScreen.this.q0();
                SnailScreen.this.a1();
            }
        }

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnailScreen.this.z0();
            new z8.a(SnailScreen.this.f60783b.i(), SnailScreen.this.f60783b.h(), SnailScreen.this.f60782a, "games/snail/atlas0/", SnailScreen.this.A, new a()).show(SnailScreen.this.f60784c);
        }
    }

    public SnailScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f62016z = new z8.b[6];
        this.A = new ArrayList();
    }

    private void R0() {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png");
        this.f62015y = new o7.a(nVarP, nVarP.c(), nVarP.b(), new a());
        Label label = new Label(f9.c.b("roll"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        this.f62015y.addActor(label);
        this.f62015y.K(0.8f);
        this.f62015y.setPosition(960.0f, 30.0f, 4);
        this.f62015y.setVisible(false);
        this.f62012v.addActor(this.f62015y);
    }

    private void S0() {
        if (this.B) {
            return;
        }
        int i10 = 0;
        for (z8.b bVar : this.f62016z) {
            if (bVar.I()) {
                i10++;
            }
        }
        if (i10 < 5) {
            b1();
            return;
        }
        this.B = true;
        this.f62012v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        this.f62015y.setVisible(false);
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        int iU2 = com.badlogic.gdx.math.f.u(1, 6);
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        W0(this.f62013w, iU, new b(iU, iU2));
        W0(this.f62014x, iU2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y0(Image image, String str) {
        image.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/snail/atlas0/ani/" + str + ".png")));
        image.setSize(150.0f, 150.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1() {
        this.B = false;
        this.A.clear();
        this.f62012v.setTouchable(Touchable.enabled);
        for (z8.b bVar : this.f62016z) {
            bVar.reset();
        }
        b1();
    }

    private void b1() {
        this.f62015y.setVisible(true);
    }

    public final Image Q0(float f10) {
        Image image = new Image(q7.d.i().p("games/snail/atlas0/ani/xdice_1.png"));
        image.setSize(150.0f, 150.0f);
        image.setTouchable(Touchable.disabled);
        image.setPosition(f10, 30.0f, 4);
        this.f62012v.addActor(image);
        return image;
    }

    public final int T0(int i10, int i11) {
        z8.b bVar = this.f62016z[i10];
        int iH = bVar.H();
        if (iH >= 8) {
            return 0;
        }
        if (iH + i11 > 8) {
            i11 = 8 - iH;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 1; i12 <= i11; i12++) {
            arrayList.add(Z0(i10, iH + i12));
        }
        bVar.J(arrayList, new e(bVar));
        return 1;
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U0(z8.b bVar) {
        if (bVar.H() >= 8) {
            for (int i10 = 0; i10 < 6; i10++) {
                if (this.f62016z[i10] == bVar) {
                    this.A.add(Integer.valueOf(i10));
                }
            }
            bVar.G();
        }
        S0();
    }

    public final void W0(Image image, int i10, Runnable runnable) {
        float x10 = image.getX();
        float y10 = image.getY();
        SequenceAction sequenceActionSequence = Actions.sequence();
        int iU = com.badlogic.gdx.math.f.u(10, 12);
        for (int i11 = 0; i11 < iU; i11++) {
            sequenceActionSequence.addAction(Actions.run(new c(image)));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new d(image, i10, runnable)));
        image.clearActions();
        image.setPosition(x10, y10);
        image.addAction(Actions.parallel(sequenceActionSequence, Actions.sequence(Actions.moveTo(x10, 200.0f + y10), Actions.moveTo(x10, y10, 1.0f, com.badlogic.gdx.math.d.R))));
    }

    public final void X0(int i10, int i11) {
        int i12 = i10 - 1;
        int i13 = i11 - 1;
        if ((i12 == i13 ? T0(i12, 2) : T0(i12, 1) + T0(i13, 1)) == 0) {
            b1();
        }
    }

    public final Vector2 Z0(int i10, int i11) {
        return new Vector2(C[i10] + (i11 * (E[i10] + 150.0f)) + 75.0f, D[i10] + 10.0f);
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        a1();
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "snail", 3).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f62012v = group;
        group.setSize(1920.0f, 1080.0f);
        this.f62012v.setOrigin(1);
        this.f62012v.setRotation(-90.0f);
        this.f62012v.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        Group group2 = this.f62012v;
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        this.f60784c.addActor(this.f62012v);
        Image image = new Image(q7.d.i().p("games/snail/atlas0/board.png"));
        image.setTouchable(touchable);
        this.f62012v.addActor(image);
        for (int i10 = 5; i10 >= 0; i10--) {
            z8.b[] bVarArr = this.f62016z;
            float[] fArr = F[i10];
            bVarArr[i10] = new z8.b("games/snail/atlas0/", i10, fArr[0], fArr[1], fArr[2]);
            this.f62012v.addActor(this.f62016z[i10]);
        }
        this.f62013w = Q0(860.0f);
        this.f62014x = Q0(1060.0f);
        R0();
    }
}
