package com.mygdx.screen.pengoloo;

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
import com.mygdx.screen.TurnGameScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PengolooScreen extends TurnGameScreen {
    public static final float[] J = {68.0f, 219.0f, 382.0f, 547.0f, 700.0f, 875.0f};
    public static final float[] K = {76.0f, 81.0f, 82.0f, 81.0f, 81.0f, 77.0f};
    public final o8.a[] A;
    public final Image[] B;
    public final int[] C;
    public final boolean[] D;
    public o7.a E;
    public final int[] F;
    public int G;
    public boolean H;
    public final List<o8.a> I;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Image[] f61742z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f61743a;

        public a(boolean z10) {
            this.f61743a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.i1(this.f61743a);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.k1();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61746a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PengolooScreen.this.q0();
                PengolooScreen.this.t1();
            }
        }

        public c(int i10) {
            this.f61746a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.D0(this.f61746a, null, 0.0f, new a());
        }
    }

    public class d extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o8.a f61749a;

        public d(o8.a aVar) {
            this.f61749a = aVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            PengolooScreen.this.q1(this.f61749a);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.o1();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.s1();
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61753a;

        public g(Image image) {
            this.f61753a = image;
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.r1(this.f61753a, "xdice_ani_" + com.badlogic.gdx.math.f.u(1, 8));
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61756b;

        public h(Image image, int i10) {
            this.f61755a = image;
            this.f61756b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.r1(this.f61755a, "xdice_" + this.f61756b);
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o8.a f61758a;

        public i(o8.a aVar) {
            this.f61758a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.q1(this.f61758a);
        }
    }

    public class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o8.a f61760a;

        public j(o8.a aVar) {
            this.f61760a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.q1(this.f61760a);
        }
    }

    public class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o8.a f61762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f61763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f61764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f61765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f61766e;

        public k(o8.a aVar, boolean z10, boolean z11, int i10, int i11) {
            this.f61762a = aVar;
            this.f61763b = z10;
            this.f61764c = z11;
            this.f61765d = i10;
            this.f61766e = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            PengolooScreen.this.f1(this.f61762a, this.f61763b, this.f61764c, this.f61765d, this.f61766e);
        }
    }

    public class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o8.a f61768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f61769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f61770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f61771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f61772e;

        public l(o8.a aVar, boolean z10, boolean z11, int i10, int i11) {
            this.f61768a = aVar;
            this.f61769b = z10;
            this.f61770c = z11;
            this.f61771d = i10;
            this.f61772e = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61768a.o();
            if (this.f61769b) {
                PengolooScreen.this.u1(this.f61768a, this.f61770c, this.f61771d, this.f61772e);
            } else {
                PengolooScreen.this.i1(this.f61770c);
            }
        }
    }

    public PengolooScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61742z = new Image[2];
        this.A = new o8.a[12];
        this.B = new Image[2];
        this.C = new int[2];
        this.D = new boolean[2];
        this.F = new int[2];
        this.I = new ArrayList();
    }

    private void d1() {
        o7.d dVar = new o7.d(1, "games/pengoloo/atlas0/penguin.png", 0.4f, f9.c.b("player") + " 1");
        this.f60777v = dVar;
        l1(dVar, 0, -150.0f);
        o7.d dVar2 = new o7.d(2, "games/pengoloo/atlas0/penguin.png", 0.4f, L0());
        this.f60778w = dVar2;
        l1(dVar2, 1, 200.0f);
    }

    private void h1(int i10) {
        if (this.H) {
            return;
        }
        this.H = true;
        M0(false);
        G0().o();
        I0();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t1() {
        this.H = false;
        this.I.clear();
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        this.E.setVisible(false);
        this.f60777v.G(false);
        this.f60778w.G(false);
        m1();
        N0();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public float E0() {
        return 0.6f;
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
        o1();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        this.f61741y.setTouchable(z10 ? Touchable.childrenOnly : Touchable.disabled);
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void N0() {
        this.G = 2;
        super.N0();
        if (!J0() || this.f60779x == 0) {
            this.E.setVisible(true);
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void Z0() {
        ArrayList arrayList = new ArrayList();
        for (o8.a aVar : this.A) {
            if (!aVar.G()) {
                arrayList.add(aVar);
            }
        }
        Collections.shuffle(arrayList);
        this.I.remove(arrayList.get(0));
        this.I.remove(arrayList.get(1));
        o8.a aVarN1 = n1(this.C[0], (o8.a) arrayList.get(0));
        o8.a aVarN2 = n1(this.C[1], (o8.a) arrayList.get(1));
        this.f61741y.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new i(aVarN1))));
        this.f61741y.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new j(aVarN2))));
    }

    public final void a1() {
        o8.a aVar = new o8.a();
        float width = aVar.getWidth();
        float height = aVar.getHeight();
        float f10 = (1000.0f - ((6.0f * width) + 150.0f)) / 2.0f;
        float f11 = (((height * 2.0f) + 50.0f) / 2.0f) + 650.0f;
        int i10 = 0;
        while (i10 < 12) {
            o8.a aVar2 = i10 == 0 ? aVar : new o8.a();
            int i11 = i10 / 6;
            aVar2.setPosition(((i10 % 6) * (30.0f + width)) + f10, (f11 - ((i11 + 1) * height)) - (i11 * 50.0f));
            aVar2.H();
            aVar2.addListener(new d(aVar2));
            this.f61741y.addActor(aVar2);
            this.A[i10] = aVar2;
            i10++;
        }
    }

    public final void b1() {
        int i10 = 0;
        while (i10 < 2) {
            this.B[i10] = new Image(q7.d.i().p("games/pengoloo/atlas0/ani/xdice_1.png"));
            this.B[i10].setSize(150.0f, 150.0f);
            this.B[i10].setTouchable(Touchable.disabled);
            this.B[i10].setPosition((i10 == 0 ? -100.0f : 100.0f) + 500.0f, 1400.0f, 4);
            this.f61741y.addActor(this.B[i10]);
            i10++;
        }
    }

    public final void c1() {
        int i10 = 0;
        while (true) {
            int i11 = 2;
            if (i10 >= 2) {
                return;
            }
            this.f61742z[i10] = new Image(q7.d.i().p("games/pengoloo/atlas0/ice.png"));
            this.f61742z[i10].setTouchable(Touchable.disabled);
            Image image = this.f61742z[i10];
            float f10 = i10 == 0 ? 0.0f : 1100.0f;
            if (i10 == 0) {
                i11 = 4;
            }
            image.setPosition(500.0f, f10, i11);
            this.f61741y.addActor(this.f61742z[i10]);
            i10++;
        }
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final void e1() {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png");
        this.E = new o7.a(nVarP, nVarP.c(), nVarP.b(), new e());
        Label label = new Label(f9.c.b("roll"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        this.E.addActor(label);
        this.E.K(0.8f);
        this.E.setPosition(500.0f, 1250.0f, 4);
        this.E.setVisible(false);
        this.f61741y.addActor(this.E);
    }

    public final void f1(o8.a aVar, boolean z10, boolean z11, int i10, int i11) {
        q7.d.i().s(z10 ? "menu/sound/obj/sgoal.mp3" : "menu/sound/obj/wrong.mp3").play();
        this.f61741y.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new l(aVar, z10, z11, i10, i11))));
    }

    public final boolean g1(int i10) {
        for (int i11 = 0; i11 < 2; i11++) {
            if (i10 == this.C[i11]) {
                boolean[] zArr = this.D;
                if (!zArr[i11]) {
                    zArr[i11] = true;
                    this.B[i11].setColor(Color.GRAY);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        t1();
    }

    public final void i1(boolean z10) {
        G0().G(false);
        if (z10) {
            j1();
            this.f61741y.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new b())));
            return;
        }
        int[] iArr = this.F;
        int i10 = this.f60779x;
        if (iArr[i10] >= 6) {
            h1(i10 + 1);
        }
    }

    public final void j1() {
        for (o8.a aVar : this.A) {
            aVar.J(false);
            aVar.setTouchable(Touchable.disabled);
        }
    }

    public final void k1() {
        int[] iArr = this.F;
        int i10 = this.f60779x;
        if (iArr[i10] >= 6) {
            h1(i10 + 1);
        } else {
            K0();
        }
    }

    public final void l1(o7.d dVar, int i10, float f10) {
        dVar.setOrigin(dVar.getWidth() / 2.0f, 0.0f);
        dVar.setScale(0.8f);
        dVar.setPosition(this.f61741y.getX() + this.f61742z[i10].getX() + this.f61742z[i10].getWidth(), this.f61741y.getY() + this.f61742z[i10].getY() + f10, 20);
        this.f60784c.addActor(dVar);
    }

    public final void m1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 <= 6; i10++) {
            arrayList.add(Integer.valueOf(i10));
            arrayList.add(Integer.valueOf(i10));
        }
        Collections.shuffle(arrayList);
        for (int i11 = 0; i11 < 12; i11++) {
            this.A[i11].I(((Integer) arrayList.get(i11)).intValue());
        }
    }

    public final o8.a n1(int i10, o8.a aVar) {
        int iMin = Math.min(3, this.I.size());
        for (int i11 = 0; i11 < iMin; i11++) {
            o8.a aVar2 = this.I.get(i11);
            if (!aVar2.G() && aVar2.F() == i10) {
                this.I.remove(aVar2);
                return aVar2;
            }
        }
        return aVar;
    }

    public final void o1() {
        this.E.setVisible(false);
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        for (int i10 = 0; i10 < 2; i10++) {
            this.C[i10] = com.badlogic.gdx.math.f.u(1, 6);
            this.D[i10] = false;
            this.B[i10].setColor(Color.WHITE);
            p1(this.B[i10], this.C[i10]);
        }
        this.f61741y.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new f())));
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "pengoloo", 4).show(this.f60784c);
    }

    public final void p1(Image image, int i10) {
        float x10 = image.getX();
        float y10 = image.getY();
        SequenceAction sequenceActionSequence = Actions.sequence();
        for (int i11 = 0; i11 < 10; i11++) {
            sequenceActionSequence.addAction(Actions.run(new g(image)));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new h(image, i10)));
        image.clearActions();
        image.setPosition(x10, y10);
        image.addAction(Actions.parallel(sequenceActionSequence, Actions.sequence(Actions.moveTo(x10, 200.0f + y10), Actions.moveTo(x10, y10, 1.0f, com.badlogic.gdx.math.d.R))));
    }

    public final void q1(o8.a aVar) {
        if (this.G <= 0 || this.F[this.f60779x] >= 6) {
            return;
        }
        this.I.add(0, aVar);
        int i10 = this.G - 1;
        this.G = i10;
        boolean z10 = i10 <= 0;
        boolean zG1 = g1(aVar.F());
        int i11 = this.f60779x;
        int[] iArr = this.F;
        int i12 = iArr[i11];
        if (zG1) {
            iArr[i11] = i12 + 1;
        }
        aVar.setTouchable(Touchable.disabled);
        aVar.J(false);
        aVar.toFront();
        aVar.L();
        this.f61741y.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new k(aVar, zG1, z10, i11, i12))));
    }

    public final void r1(Image image, String str) {
        image.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/pengoloo/atlas0/ani/" + str + ".png")));
    }

    public final void s1() {
        if (J0() && this.f60779x == 1) {
            Z0();
            return;
        }
        for (o8.a aVar : this.A) {
            if (!aVar.G()) {
                aVar.J(true);
                aVar.setTouchable(Touchable.enabled);
            }
        }
    }

    public final void u1(o8.a aVar, boolean z10, int i10, int i11) {
        aVar.K(true);
        aVar.addAction(Actions.sequence(Actions.moveToAligned(this.f61742z[i10].getX() + J[i11] + 30.0f, this.f61742z[i10].getY() + K[i11], 4, 0.6f, com.badlogic.gdx.math.d.f33351e), Actions.run(new a(z10))));
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f61741y = group;
        group.setSize(1000.0f, 1100.0f);
        this.f61741y.setTransform(false);
        this.f61741y.setPosition(fI / 2.0f, (fH / 2.0f) - 200.0f, 1);
        this.f60784c.addActor(this.f61741y);
        c1();
        a1();
        b1();
        e1();
        d1();
    }
}
