package com.mygdx.screen.trouble;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.s;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TroubleScreen extends BaseGameScreen {
    public final List<j> A;
    public final List<Integer> B;
    public int C;
    public int D;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f62294v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Image f62295w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public o7.a f62296x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f62297y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f62298z;

    public class a implements com.mygdx.screen.trouble.a.b {
        public a() {
        }

        @Override // com.mygdx.screen.trouble.a.b
        public void a(int i10, int i11) {
            TroubleScreen.this.b1(i10, i11);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((j) TroubleScreen.this.A.get(TroubleScreen.this.C)).l();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TroubleScreen.this.f1();
            TroubleScreen.this.k1();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62302a;

        public d(int i10) {
            this.f62302a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            TroubleScreen.this.i1("dice_ani_" + this.f62302a);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62304a;

        public e(int i10) {
            this.f62304a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            TroubleScreen.this.i1("dice_" + this.f62304a);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f62306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f62307b;

        public f(j jVar, int i10) {
            this.f62306a = jVar;
            this.f62307b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f62306a.m(this.f62307b);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TroubleScreen.this.c1();
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TroubleScreen.this.f1();
            TroubleScreen.this.k1();
        }
    }

    public class i implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TroubleScreen.this.q0();
                TroubleScreen.this.j1();
            }
        }

        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TroubleScreen.this.z0();
            new d9.c(TroubleScreen.this.f60783b.i(), TroubleScreen.this.f60783b.h(), TroubleScreen.this.f60782a, new ArrayList(TroubleScreen.this.B), new a()).show(TroubleScreen.this.f60784c);
        }
    }

    public class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f62314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d9.e f62315c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final d9.d[] f62316d = new d9.d[4];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f62317e = new int[4];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f62318f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f62319g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f62320h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f62321i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Runnable f62322j;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ TroubleScreen f62324a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f62325b;

            public a(TroubleScreen troubleScreen, int i10) {
                this.f62324a = troubleScreen;
                this.f62325b = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.n(this.f62325b);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ TroubleScreen f62327a;

            public b(TroubleScreen troubleScreen) {
                this.f62327a = troubleScreen;
            }

            @Override // java.lang.Runnable
            public void run() {
                j jVar = j.this;
                jVar.o(!jVar.f62318f);
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                q7.d.i().s("menu/sound/obj/hit_ball.mp3").play();
            }
        }

        public class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62330a;

            public d(int i10) {
                this.f62330a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.f(this.f62330a);
            }
        }

        public j(int i10, int i11, boolean z10) {
            this.f62313a = i11;
            this.f62314b = z10;
            float[] fArr = d9.b.f64421e[i11];
            for (int i12 = 0; i12 < 4; i12++) {
                float[] fArr2 = d9.b.f64422f[i11][i12];
                this.f62316d[i12] = new d9.d(i11, fArr[0] + fArr2[0], fArr[1] + fArr2[1], new a(TroubleScreen.this, i12));
                TroubleScreen.this.f62294v.addActor(this.f62316d[i12]);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(f9.c.b(z10 ? "bot" : "player"));
            sb.append(" ");
            sb.append(i10);
            d9.e eVar = new d9.e(i11, sb.toString(), i11 == 1 || i11 == 2, new b(TroubleScreen.this));
            this.f62315c = eVar;
            float[] fArr3 = d9.b.f64423g[i11];
            eVar.setPosition(fArr3[0], fArr3[1]);
            if (z10) {
                eVar.o();
            }
            TroubleScreen.this.f62294v.addActor(eVar);
        }

        public void b(int i10) {
            int iH = h(i10);
            if (iH < 0) {
                return;
            }
            this.f62317e[iH] = -1;
            this.f62316d[iH].o();
        }

        public void c(s sVar) {
            for (int i10 = 0; i10 < sVar.f33719b; i10++) {
                if (this.f62317e[sVar.e(i10)] < 0) {
                    n(sVar.e(i10));
                    return;
                }
            }
            int i11 = 0;
            while (true) {
                int i12 = sVar.f33719b;
                if (i11 >= i12) {
                    n(sVar.e(com.badlogic.gdx.math.f.u(0, i12 - 1)));
                    return;
                }
                int iE = sVar.e(i11);
                if (TroubleScreen.this.d1(this, d9.b.c(this.f62313a, this.f62317e[iE] + this.f62321i))) {
                    n(iE);
                    return;
                }
                i11++;
            }
        }

        public final boolean d() {
            for (int i10 = 0; i10 < TroubleScreen.this.D; i10++) {
                if (h(d9.b.c(this.f62313a, 31 - i10)) < 0) {
                    return false;
                }
            }
            return true;
        }

        public final void e(int i10, int i11, int i12) {
            d9.d dVar = this.f62316d[i10];
            dVar.toFront();
            SequenceAction sequenceActionSequence = Actions.sequence();
            while (i11 <= i12) {
                float[] fArrA = d9.b.a(this.f62313a, i11);
                sequenceActionSequence.addAction(Actions.moveToAligned(fArrA[0], fArrA[1] - 24.0f, 4, 0.2f, com.badlogic.gdx.math.d.f33351e));
                sequenceActionSequence.addAction(Actions.run(new c()));
                i11++;
            }
            sequenceActionSequence.addAction(Actions.run(new d(i10)));
            dVar.clearActions();
            dVar.addAction(sequenceActionSequence);
        }

        public final void f(int i10) {
            int iC = d9.b.c(this.f62313a, this.f62317e[i10]);
            TroubleScreen.this.e1(this, iC);
            if (d()) {
                this.f62319g = true;
                this.f62320h = false;
                this.f62315c.H();
                TroubleScreen.this.g1(this);
                return;
            }
            if (this.f62321i == 6 || d9.b.b(iC)) {
                p(this.f62322j);
            } else {
                g();
            }
        }

        public void g() {
            this.f62320h = false;
            this.f62315c.H();
            TroubleScreen.this.f62294v.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(this.f62322j)));
        }

        public int h(int i10) {
            for (int i11 = 0; i11 < TroubleScreen.this.D; i11++) {
                int i12 = this.f62317e[i11];
                if (i12 >= 0 && d9.b.c(this.f62313a, i12) == i10) {
                    return i11;
                }
            }
            return -1;
        }

        public final boolean i(int i10) {
            int i11 = this.f62317e[i10];
            if (i11 < 0) {
                return this.f62321i == 6 && h(d9.b.c(this.f62313a, 0)) < 0;
            }
            int i12 = i11 + this.f62321i;
            if (i12 >= 32) {
                return false;
            }
            for (int i13 = 0; i13 < TroubleScreen.this.D; i13++) {
                if (this.f62317e[i13] == i12) {
                    return false;
                }
            }
            return true;
        }

        public s j() {
            s sVar = new s();
            for (int i10 = 0; i10 < TroubleScreen.this.D; i10++) {
                if (i(i10)) {
                    sVar.a(i10);
                }
            }
            return sVar;
        }

        public void k() {
            this.f62318f = false;
            this.f62319g = false;
            this.f62320h = false;
            this.f62315c.F(false);
            this.f62315c.H();
            int i10 = 0;
            while (i10 < 4) {
                this.f62317e[i10] = -1;
                this.f62316d[i10].F();
                this.f62316d[i10].setVisible(i10 < TroubleScreen.this.D);
                i10++;
            }
        }

        public void l() {
            TroubleScreen.this.h1(this);
        }

        public void m(int i10) {
            this.f62321i = i10;
            s sVarJ = j();
            int i11 = sVarJ.f33719b;
            if (i11 <= 0) {
                q7.d.i().s("menu/sound/obj/wrong.mp3").play();
                if (this.f62321i == 6) {
                    p(this.f62322j);
                    return;
                } else {
                    g();
                    return;
                }
            }
            if (i11 == 1) {
                n(sVarJ.e(0));
            } else {
                if (this.f62314b) {
                    c(sVarJ);
                    return;
                }
                for (int i12 = 0; i12 < sVarJ.f33719b; i12++) {
                    this.f62316d[sVarJ.e(i12)].G(true);
                }
            }
        }

        public void n(int i10) {
            for (int i11 = 0; i11 < 4; i11++) {
                this.f62316d[i11].G(false);
            }
            int[] iArr = this.f62317e;
            int i12 = iArr[i10];
            if (i12 < 0) {
                q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
                this.f62317e[i10] = 0;
                e(i10, 0, 0);
            } else {
                int i13 = i12 + 1;
                int i14 = i12 + this.f62321i;
                iArr[i10] = i14;
                e(i10, i13, i14);
            }
        }

        public void o(boolean z10) {
            this.f62318f = z10;
            this.f62315c.F(z10);
            if (this.f62320h && this.f62318f && TroubleScreen.this.f62296x.isVisible()) {
                l();
            }
        }

        public void p(Runnable runnable) {
            if (this.f62319g) {
                runnable.run();
                return;
            }
            this.f62322j = runnable;
            this.f62320h = true;
            this.f62315c.G();
            if (this.f62314b || this.f62318f) {
                l();
            } else {
                TroubleScreen.this.f62296x.setVisible(true);
            }
        }
    }

    public TroubleScreen(com.mygdx.b bVar) {
        super(bVar);
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.D = 4;
    }

    private void a1() {
        this.f62297y = 482.5f;
        this.f62298z = 478.5f;
        Image image = new Image(q7.d.i().p("menu/atlas0/xingau/dice_1.png"));
        this.f62295w = image;
        image.setSize(150.0f, 150.0f);
        this.f62295w.setOrigin(1);
        this.f62295w.setPosition(this.f62297y, this.f62298z);
        Image image2 = this.f62295w;
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        this.f62294v.addActor(this.f62295w);
        this.f62296x = new o7.a(new TextureRegionDrawable(q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png")).getRegion(), 332.0f, 167.0f, new b());
        Label label = new Label(f9.c.b("roll"), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(166.0f, 83.5f, 1);
        label.setTouchable(touchable);
        this.f62296x.addActor(label);
        this.f62296x.K(0.8f);
        this.f62296x.setPosition(557.5f, 553.5f, 1);
        this.f62296x.setVisible(false);
        this.f62294v.addActor(this.f62296x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b1(int i10, int i11) {
        this.D = i11;
        boolean zEquals = "bot".equals(Y());
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        if (i10 == 2) {
            arrayList.add(2);
        } else {
            if (i10 > 1) {
                arrayList.add(1);
            }
            if (i10 > 2) {
                arrayList.add(2);
            }
            if (i10 > 3) {
                arrayList.add(3);
            }
        }
        int i12 = 0;
        while (i12 < arrayList.size()) {
            int i13 = i12 + 1;
            this.A.add(new j(i13, ((Integer) arrayList.get(i12)).intValue(), zEquals && i12 > 0));
            i12 = i13;
        }
        j1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c1() {
        this.f62294v.setTouchable(Touchable.disabled);
        this.f62296x.setVisible(false);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new i())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1() {
        this.C = (this.C + 1) % this.A.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1(String str) {
        this.f62295w.setDrawable(new TextureRegionDrawable(q7.d.i().p("menu/atlas0/xingau/" + str + ".png")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1() {
        this.B.clear();
        this.f62294v.setTouchable(Touchable.enabled);
        for (int i10 = 0; i10 < this.A.size(); i10++) {
            this.A.get(i10).k();
        }
        k1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k1() {
        this.A.get(this.C).p(new c());
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final boolean d1(j jVar, int i10) {
        for (int i11 = 0; i11 < this.A.size(); i11++) {
            j jVar2 = this.A.get(i11);
            if (jVar2 != jVar && jVar2.h(i10) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final void e1(j jVar, int i10) {
        for (int i11 = 0; i11 < this.A.size(); i11++) {
            j jVar2 = this.A.get(i11);
            if (jVar2 != jVar) {
                jVar2.b(i10);
            }
        }
    }

    public final void g1(j jVar) {
        this.B.add(Integer.valueOf(jVar.f62313a));
        if (this.B.size() >= this.A.size() - 1) {
            c1();
        } else {
            new d9.a(this.f60783b.i(), this.f60783b.h(), jVar.f62313a, new g(), new h()).show(this.f60784c);
        }
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
    }

    public final void h1(j jVar) {
        this.f62296x.setVisible(false);
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        SequenceAction sequenceActionSequence = Actions.sequence();
        for (int i10 = 1; i10 <= 10; i10++) {
            sequenceActionSequence.addAction(Actions.run(new d(i10)));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new e(iU)));
        this.f62295w.clearActions();
        this.f62295w.setPosition(this.f62297y, this.f62298z);
        this.f62295w.addAction(Actions.sequence(Actions.parallel(sequenceActionSequence, Actions.sequence(Actions.moveTo(this.f62297y, this.f62298z + 200.0f), Actions.moveTo(this.f62297y, this.f62298z, 1.0f, com.badlogic.gdx.math.d.R))), Actions.run(new f(jVar, iU))));
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "trouble", 5).show(this.f60784c);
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
        this.f62294v = group;
        group.setSize(1115.0f, 1107.0f);
        this.f62294v.setTransform(false);
        this.f62294v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f62294v);
        Image image = new Image(q7.d.i().p("games/trouble/atlas0/board.png"));
        image.setPosition(557.5f, 553.5f, 1);
        image.setTouchable(Touchable.disabled);
        this.f62294v.addActor(image);
        a1();
        new com.mygdx.screen.trouble.a(fI, fH, new a()).show(this.f60784c);
    }
}
