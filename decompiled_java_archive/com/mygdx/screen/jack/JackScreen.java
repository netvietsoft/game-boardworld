package com.mygdx.screen.jack;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class JackScreen extends BaseGameScreen {
    public static final float[][] I = {new float[]{71.0f, 363.0f, 0.0f}, new float[]{238.0f, 235.0f, 0.0f}, new float[]{440.0f, 180.0f, 0.0f}, new float[]{148.0f, 522.0f, 0.0f}, new float[]{240.0f, 418.0f, 0.0f}, new float[]{391.0f, 370.0f, 0.0f}, new float[]{892.0f, 349.0f, 1.0f}, new float[]{736.0f, 223.0f, 1.0f}, new float[]{568.0f, 180.0f, 1.0f}, new float[]{814.0f, 523.0f, 1.0f}, new float[]{723.0f, 414.0f, 1.0f}, new float[]{587.0f, 366.0f, 1.0f}};
    public o7.a A;
    public o7.e B;
    public com.badlogic.gdx.graphics.g2d.f C;
    public final List<f8.a> D;
    public int E;
    public int F;
    public float G;
    public boolean H;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61258v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61259w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Image f61260x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Image f61261y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Image f61262z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: com.mygdx.screen.jack.JackScreen$a$a, reason: collision with other inner class name */
        public class RunnableC1473a implements Runnable {
            public RunnableC1473a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                JackScreen.this.q0();
                JackScreen.this.X0();
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.B0(new RunnableC1473a());
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.X0();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.f1();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.e1();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.f61260x.setZIndex(1);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.f61262z.setRotation((JackScreen.this.G - 30.0f) - (JackScreen.this.F * 60.0f));
            JackScreen.this.f61262z.setVisible(true);
            q7.d.i().s("menu/sound/obj/completed.mp3").play();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.c1();
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.e1();
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.T0();
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JackScreen.this.f61260x.toFront();
        }
    }

    public JackScreen(com.mygdx.b bVar) {
        super(bVar);
        this.D = new ArrayList();
        this.E = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0() {
        this.H = false;
        this.E = -1;
        S0();
        Iterator<f8.a> it = this.D.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        ArrayList arrayList = new ArrayList(this.D);
        Collections.shuffle(arrayList);
        for (int i10 = 0; i10 < 10; i10++) {
            ((f8.a) arrayList.get(i10)).Q();
        }
        Y0();
        this.f61258v.setTouchable(Touchable.enabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new d())));
    }

    private void Z0() {
        if (this.E < 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (f8.a aVar : this.D) {
            if (aVar.M()) {
                arrayList.add(aVar);
            }
        }
        if (this.E == 0 || arrayList.isEmpty()) {
            P0();
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((f8.a) it.next()).R();
            }
        }
        this.E--;
    }

    private void a1() {
        if (this.E < 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (f8.a aVar : this.D) {
            if (!aVar.M()) {
                arrayList.add(aVar);
            }
        }
        if (this.E == 0 || arrayList.isEmpty()) {
            P0();
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((f8.a) it.next()).S();
            }
        }
        this.E--;
    }

    public final void P0() {
        Iterator<f8.a> it = this.D.iterator();
        while (it.hasNext()) {
            it.next().J();
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new h())));
    }

    public final void Q0() throws Throwable {
        com.badlogic.gdx.graphics.g2d.f fVar = new com.badlogic.gdx.graphics.g2d.f();
        this.C = fVar;
        fVar.J(q7.g.a("games/jack/particle/cloudExplosion.p"), q7.g.a("games/jack/particle"));
        this.C.S(1.3f);
        Group group = new Group();
        this.f61258v = group;
        group.setSize(1072.0f, 721.0f);
        this.f61258v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61258v);
        Image image = new Image(q7.d.i().p("games/jack/atlas0/dat_2.png"));
        image.setPosition(536.0f, 786.0f, 2);
        this.f61258v.addActor(image);
        Image image2 = new Image(q7.d.i().p("games/jack/atlas0/hamster.png"));
        this.f61260x = image2;
        image2.setOrigin(1);
        this.f61260x.setPosition(536.0f, 50.0f, 4);
        this.f61258v.addActor(this.f61260x);
        this.f61258v.addActor(new Image(q7.d.i().p("games/jack/atlas0/dat_hole.png")));
        if (this.f60786e == null) {
            this.f60786e = new ShapeRenderer();
        }
        Group group2 = new Group();
        group2.setSize(1072.0f, 721.0f);
        int i10 = 0;
        while (true) {
            float[][] fArr = I;
            if (i10 >= fArr.length) {
                this.f61258v.addActor(group2);
                o7.e eVar = new o7.e(this.C);
                this.B = eVar;
                this.f61258v.addActor(eVar);
                return;
            }
            f8.a aVar = new f8.a(this, i10, fArr[i10][2] == 1.0f, this.f60786e);
            float[] fArr2 = fArr[i10];
            aVar.setPosition(fArr2[0], fArr2[1]);
            this.D.add(aVar);
            group2.addActor(aVar);
            i10++;
        }
    }

    public final void R0(float f10, float f11) {
        Group group = new Group();
        this.f61259w = group;
        group.setSize(f10, f11);
        this.f61259w.setVisible(false);
        this.f60784c.addActor(this.f61259w);
        Image image = new Image(q7.d.i().u());
        image.setSize(f10, f11);
        image.setColor(new Color(128));
        this.f61259w.addActor(image);
        Image image2 = new Image(q7.d.i().p("games/jack/atlas0/spiner.png"));
        this.f61261y = image2;
        image2.setOrigin(1);
        this.f61261y.setRotation(30.0f);
        float f12 = f10 / 2.0f;
        float f13 = (f11 / 2.0f) + 100.0f;
        this.f61261y.setPosition(f12, f13, 1);
        Image image3 = this.f61261y;
        Touchable touchable = Touchable.disabled;
        image3.setTouchable(touchable);
        this.f61259w.addActor(this.f61261y);
        Image image4 = new Image(q7.d.i().p("games/jack/atlas0/line_eff.png"));
        this.f61262z = image4;
        image4.setOrigin(4);
        this.f61262z.setPosition(f12, f13, 4);
        this.f61262z.setTouchable(touchable);
        this.f61262z.setVisible(false);
        this.f61262z.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.5f, 0.2f), Actions.alpha(1.0f, 0.2f))));
        this.f61259w.addActor(this.f61262z);
        Image image5 = new Image(q7.d.i().p("games/jack/atlas0/arrowx.png"));
        image5.setOrigin(1);
        image5.setPosition(f12, f13, 1);
        image5.setTouchable(touchable);
        this.f61259w.addActor(image5);
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png");
        this.A = new o7.a(nVarP, nVarP.c(), nVarP.b(), new c());
        Label label = new Label(f9.c.b("spin"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(touchable);
        this.A.addActor(label);
        this.A.K(0.8f);
        this.A.setPosition(f12, 400.0f, 4);
        this.f61259w.addActor(this.A);
    }

    public final void S0() {
        this.f61260x.clearActions();
        this.f61260x.addAction(Actions.sequence(Actions.parallel(Actions.moveToAligned(536.0f, 721.0f, 4, 0.6f), Actions.rotateTo(0.0f, 0.6f)), Actions.run(new e()), Actions.moveToAligned(536.0f, 540.5f, 4, 0.2f)));
    }

    public final void T0() {
        q7.d.i().s("menu/sound/boing.mp3").play();
        this.f61260x.clearActions();
        this.f61260x.addAction(Actions.sequence(Actions.moveToAligned(536.0f, this.f60783b.h(), 4, 0.2f), Actions.run(new j()), Actions.delay(0.2f), Actions.parallel(Actions.moveToAligned(536.0f, -150.0f, 4, 0.6f, com.badlogic.gdx.math.d.R), Actions.rotateTo(90.0f, 0.6f)), Actions.run(new a())));
    }

    @Override // com.mygdx.screen.a
    public void U() {
        com.badlogic.gdx.graphics.g2d.f fVar = this.C;
        if (fVar != null) {
            fVar.dispose();
            this.C = null;
        }
    }

    public void U0() {
        q7.d.i().s("games/jack/sound/ev_hit_" + com.badlogic.gdx.math.f.u(1, 3) + ".mp3").play();
        this.f60784c.getRoot().addAction(new o7.f(0.4f));
    }

    public void V0(f8.a aVar) {
        if (this.H) {
            return;
        }
        Iterator<f8.a> it = this.D.iterator();
        while (it.hasNext()) {
            it.next().J();
        }
        boolean zL = aVar.L();
        aVar.O();
        if (!zL) {
            Z0();
            return;
        }
        this.H = true;
        this.E = -1;
        this.f61258v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.2f), Actions.run(new i())));
    }

    public void W0(f8.a aVar) {
        if (this.H) {
            return;
        }
        Iterator<f8.a> it = this.D.iterator();
        while (it.hasNext()) {
            it.next().J();
        }
        aVar.K();
        Y0();
        a1();
    }

    public final void Y0() {
        ArrayList arrayList = new ArrayList();
        for (f8.a aVar : this.D) {
            aVar.P(false);
            if (aVar.M()) {
                arrayList.add(aVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((f8.a) arrayList.get(com.badlogic.gdx.math.f.u(0, arrayList.size() - 1))).P(true);
    }

    public void b1(Vector2 vector2) {
        this.f61258v.stageToLocalCoordinates(vector2);
        this.B.d(vector2.f33321x, vector2.f33322y);
    }

    public final void c1() {
        d1();
        int i10 = this.F;
        if (i10 == 1) {
            this.E = 1;
            a1();
            return;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                e1();
                return;
            } else if (i10 != 5) {
                this.E = 2;
                Z0();
                return;
            }
        }
        this.E = 1;
        Z0();
    }

    public final void d1() {
        this.f61259w.clearActions();
        this.f61259w.getColor().f32883a = 1.0f;
        this.f61259w.addAction(Actions.sequence(Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
    }

    @Override // com.mygdx.screen.a, d3.l
    public void e(float f10) {
        d3.g.f64393g.n(1024);
        super.e(f10);
    }

    public final void e1() {
        this.f61262z.setVisible(false);
        this.A.setVisible(true);
        this.A.setTouchable(Touchable.enabled);
        this.f61259w.clearActions();
        this.f61259w.getColor().f32883a = 0.0f;
        this.f61259w.setVisible(true);
        this.f61259w.addAction(Actions.alpha(1.0f, 0.4f));
    }

    public final void f1() {
        this.A.setVisible(false);
        this.A.setTouchable(Touchable.disabled);
        int iU = com.badlogic.gdx.math.f.u(0, 5);
        this.F = iU;
        this.G = (iU * 60.0f) + com.badlogic.gdx.math.f.s(10.0f, 50.0f);
        Image image = this.f61261y;
        image.setRotation(image.getRotation() % 360.0f);
        this.f61261y.clearActions();
        this.f61261y.addAction(Actions.sequence(Actions.rotateTo((com.badlogic.gdx.math.f.u(3, 5) * 360.0f) + this.G, com.badlogic.gdx.math.f.s(3.0f, 4.0f), com.badlogic.gdx.math.d.f33356j), Actions.run(new f()), Actions.delay(1.0f), Actions.run(new g())));
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "jack", 3).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/jack/texture/bg_jack.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() throws Throwable {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Q0();
        R0(fI, fH);
        float f10 = fI / 2.0f;
        this.f61258v.setPosition(f10, fH, 1);
        this.f61258v.addAction(Actions.sequence(Actions.moveToAligned(f10, (fH / 2.0f) - 200.0f, 1, 0.4f, com.badlogic.gdx.math.d.R), Actions.run(new b())));
    }
}
