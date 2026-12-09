package com.mygdx.screen.shakebite;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class ShakeBiteScreen extends BaseGameScreen {
    public static final float[][] F = {new float[]{443.0f, 1119.0f, 10.0f}, new float[]{504.0f, 1064.0f, 3.0f}, new float[]{582.0f, 1060.0f, 0.0f}, new float[]{698.0f, 1058.0f, 5.0f}, new float[]{712.0f, 1054.0f, -10.0f}, new float[]{466.0f, 1008.0f, 12.0f}, new float[]{531.0f, 969.0f, 8.0f}, new float[]{586.0f, 935.0f, 0.0f}, new float[]{675.0f, 974.0f, 0.0f}, new float[]{705.0f, 964.0f, -7.0f}, new float[]{468.0f, 879.0f, 0.0f}, new float[]{585.0f, 830.0f, 0.0f}, new float[]{706.0f, 858.0f, 0.0f}};
    public Image A;
    public Image B;
    public o7.a C;
    public final t8.a[] D;
    public boolean E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61889v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61890w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Group f61891x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Image f61892y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Image f61893z;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t8.a f61894a;

        public a(t8.a aVar) {
            this.f61894a = aVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            ShakeBiteScreen.this.T0(this.f61894a);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShakeBiteScreen.this.V0();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShakeBiteScreen.this.Y0("xdice_ani_" + com.badlogic.gdx.math.f.u(1, 8));
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61898a;

        public d(int i10) {
            this.f61898a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ShakeBiteScreen.this.Y0("xdice_" + this.f61898a);
            ShakeBiteScreen.this.W0(this.f61898a);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t8.a f61900a;

        public e(t8.a aVar) {
            this.f61900a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f61900a.H()) {
                ShakeBiteScreen.this.a1();
            } else {
                ShakeBiteScreen.this.X0(this.f61900a);
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShakeBiteScreen.this.S0();
        }
    }

    public class g implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ShakeBiteScreen.this.q0();
                ShakeBiteScreen.this.U0();
            }
        }

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShakeBiteScreen.this.B0(new a());
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShakeBiteScreen.this.Z0();
        }
    }

    public ShakeBiteScreen(com.mygdx.b bVar) {
        super(bVar);
        this.D = new t8.a[F.length];
    }

    private void Q0() {
        Image image = new Image(q7.d.i().p("games/shakebite/atlas0/dice/xdice_1.png"));
        this.B = image;
        image.setSize(150.0f, 150.0f);
        this.B.setOrigin(1);
        this.B.setScale(1.3f);
        this.B.setTouchable(Touchable.disabled);
        this.B.setPosition(420.5f, -300.0f, 4);
        this.f61889v.addActor(this.B);
    }

    private void R0() {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png");
        this.C = new o7.a(nVarP, nVarP.c(), nVarP.b(), new b());
        Label label = new Label(f9.c.b("roll"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        this.C.addActor(label);
        this.C.K(0.8f);
        this.C.setPosition(420.5f, -100.0f, 4);
        this.C.setVisible(false);
        this.f61889v.addActor(this.C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0() {
        this.C.setVisible(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0() {
        this.f61892y.setVisible(false);
        this.f61893z.setVisible(true);
        this.A.setVisible(true);
        this.f61890w.setVisible(true);
        for (t8.a aVar : this.D) {
            aVar.F(this.f61890w);
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new h())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        this.C.setVisible(false);
        int iU = com.badlogic.gdx.math.f.u(1, 3);
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        float x10 = this.B.getX();
        float y10 = this.B.getY();
        SequenceAction sequenceActionSequence = Actions.sequence();
        int iU2 = com.badlogic.gdx.math.f.u(10, 12);
        for (int i10 = 0; i10 < iU2; i10++) {
            sequenceActionSequence.addAction(Actions.run(new c()));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new d(iU)));
        this.B.clearActions();
        this.B.setPosition(x10, y10);
        this.B.addAction(Actions.parallel(sequenceActionSequence, Actions.sequence(Actions.moveTo(x10, 200.0f + y10), Actions.moveTo(x10, y10, 1.0f, com.badlogic.gdx.math.d.R))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W0(int i10) {
        boolean z10 = false;
        for (t8.a aVar : this.D) {
            if (aVar.getParent() == this.f61890w && aVar.G() == i10) {
                aVar.J();
                z10 = true;
            }
        }
        if (z10) {
            return;
        }
        S0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y0(String str) {
        this.B.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/shakebite/atlas0/dice/" + str + ".png")));
        this.B.setSize(150.0f, 150.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z0() {
        this.E = false;
        for (t8.a aVar : this.D) {
            aVar.reset();
        }
        t8.a[] aVarArr = this.D;
        aVarArr[com.badlogic.gdx.math.f.u(0, aVarArr.length - 1)].M();
        for (t8.a aVar2 : this.D) {
            this.f61890w.addActor(aVar2);
        }
        S0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1() {
        this.E = true;
        this.f61892y.setVisible(true);
        this.f61893z.setVisible(false);
        this.A.setVisible(false);
        this.f61890w.setVisible(false);
        this.f60784c.getRoot().addAction(new o7.f(0.4f));
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.2f), Actions.run(new g())));
    }

    public final void P0() {
        Group group = new Group();
        this.f61890w = group;
        group.setSize(841.0f, 1084.0f);
        this.f61890w.setTransform(false);
        this.f61890w.setPosition(-277.0f, -754.0f);
        this.f61889v.addActor(this.f61890w);
        int i10 = 0;
        while (true) {
            float[][] fArr = F;
            if (i10 >= fArr.length) {
                return;
            }
            float[] fArr2 = fArr[i10];
            t8.a aVar = new t8.a("games/shakebite/atlas0/", i10, fArr2[0], fArr2[1], fArr2[2]);
            aVar.addListener(new a(aVar));
            this.f61890w.addActor(aVar);
            this.D[i10] = aVar;
            i10++;
        }
    }

    public final void T0(t8.a aVar) {
        if (this.E) {
            return;
        }
        for (t8.a aVar2 : this.D) {
            aVar2.I();
        }
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        aVar.K(new e(aVar));
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void X0(t8.a aVar) {
        aVar.N(this.f61891x, 420.5f, new f());
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        Z0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "shakebite", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/shakebite/texture/bg_sharkbite.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61889v = group;
        group.setSize(841.0f, 1084.0f);
        this.f61889v.setTransform(false);
        this.f61889v.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.f60784c.addActor(this.f61889v);
        Image image = new Image(q7.d.i().p("games/shakebite/atlas0/ham_dong.png"));
        this.f61892y = image;
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        this.f61892y.setVisible(false);
        this.f61889v.addActor(this.f61892y);
        Image image2 = new Image(q7.d.i().p("games/shakebite/atlas0/ham_mo_sau.png"));
        this.f61893z = image2;
        image2.setTouchable(touchable);
        this.f61889v.addActor(this.f61893z);
        P0();
        Image image3 = new Image(q7.d.i().p("games/shakebite/atlas0/ham_mo_truoc.png"));
        this.A = image3;
        image3.setTouchable(touchable);
        this.f61889v.addActor(this.A);
        Group group2 = new Group();
        this.f61891x = group2;
        group2.setTransform(false);
        this.f61891x.setTouchable(touchable);
        this.f61889v.addActor(this.f61891x);
        Q0();
        R0();
    }
}
