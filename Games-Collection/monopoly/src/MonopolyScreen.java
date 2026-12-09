package com.mygdx.screen.monopoly;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mygdx.screen.BaseGameScreen;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class MonopolyScreen extends BaseGameScreen {
    public static final float[][] T = {new float[0], new float[]{-30.0f, 0.0f}, new float[]{-20.0f, -10.0f}, new float[]{0.0f, -20.0f}, new float[]{0.0f, 0.0f}, new float[]{20.0f, -20.0f}, new float[]{10.0f, -10.0f}};
    public static final Comparator<Actor> U = new k0();
    public final com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> A;
    public com.mygdx.screen.monopoly.e B;
    public int C;
    public final k8.f[] D;
    public final Image[] E;
    public Group F;
    public final com.badlogic.gdx.utils.b<o7.a> G;
    public o7.a H;
    public Group I;
    public Image J;
    public Image K;
    public Image L;
    public Image M;
    public boolean N;
    public int O;
    public boolean P;
    public final com.badlogic.gdx.utils.b<Integer> Q;
    public final com.badlogic.gdx.utils.b<Integer> R;
    public Group S;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61466v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61467w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.mygdx.screen.monopoly.f[] f61468x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.badlogic.gdx.utils.z<String, com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f>> f61469y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> f61470z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.x1();
        }
    }

    public class a0 implements f9.a<com.mygdx.screen.monopoly.f> {
        public a0() {
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(com.mygdx.screen.monopoly.f fVar) {
            MonopolyScreen.this.n1(fVar);
        }
    }

    public class b implements f9.a<Integer> {
        public b() {
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) {
            MonopolyScreen.this.B1(num.intValue());
            MonopolyScreen.this.b2();
        }
    }

    public class b0 implements Runnable {
        public b0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.B.M();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61475a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MonopolyScreen.this.f60782a.e(new MonopolyScreen(MonopolyScreen.this.f60782a));
            }
        }

        public c(int i10) {
            this.f61475a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.D0(this.f61475a, "games/monopoly/atlas0/pieces/player" + this.f61475a + ".png", 1.0f, new a());
        }
    }

    public class c0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.b f61478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.f f61479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.badlogic.gdx.utils.b f61480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f61481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Runnable f61482e;

        public c0(com.mygdx.screen.monopoly.b bVar, com.mygdx.screen.monopoly.f fVar, com.badlogic.gdx.utils.b bVar2, int i10, Runnable runnable) {
            this.f61478a = bVar;
            this.f61479b = fVar;
            this.f61480c = bVar2;
            this.f61481d = i10;
            this.f61482e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.C1(this.f61478a, this.f61479b, this.f61480c, this.f61481d, this.f61482e);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.mygdx.screen.monopoly.e) MonopolyScreen.this.f61470z.get(MonopolyScreen.this.C)).H();
        }
    }

    public class d0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.b f61485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.e f61486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.badlogic.gdx.utils.b f61487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.badlogic.gdx.utils.b f61488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f61489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Runnable f61490f;

        public d0(com.mygdx.screen.monopoly.b bVar, com.mygdx.screen.monopoly.e eVar, com.badlogic.gdx.utils.b bVar2, com.badlogic.gdx.utils.b bVar3, int i10, Runnable runnable) {
            this.f61485a = bVar;
            this.f61486b = eVar;
            this.f61487c = bVar2;
            this.f61488d = bVar3;
            this.f61489e = i10;
            this.f61490f = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mygdx.screen.monopoly.i.e(MonopolyScreen.this, this.f61485a.f61583b, this.f61486b.f61583b, this.f61487c, this.f61488d, this.f61489e, 0);
            k8.e.g(MonopolyScreen.this.f60784c, true, this.f61490f);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61492a;

        public e(Image image) {
            this.f61492a = image;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61492a.setDrawable(new TextureRegionDrawable(q7.d.i().p("menu/atlas0/xingau/dice_ani_" + com.badlogic.gdx.math.f.u(1, 8) + ".png")));
        }
    }

    public class e0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f61494a;

        public e0(Runnable runnable) {
            this.f61494a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            k8.e.g(MonopolyScreen.this.f60784c, false, this.f61494a);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61497b;

        public f(Image image, int i10) {
            this.f61496a = image;
            this.f61497b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61496a.setDrawable(new TextureRegionDrawable(q7.d.i().p("menu/atlas0/xingau/dice_" + this.f61497b + ".png")));
        }
    }

    public class f0 implements Runnable {
        public f0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.X1();
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.e f61500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.e f61502c;

        public g(com.mygdx.screen.monopoly.e eVar, int i10, com.mygdx.screen.monopoly.e eVar2) {
            this.f61500a = eVar;
            this.f61501b = i10;
            this.f61502c = eVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61500a.f(-this.f61501b);
            this.f61502c.f(this.f61501b);
            this.f61500a.o();
        }
    }

    public class g0 implements Runnable {
        public g0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.Q1();
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.e f61505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61506b;

        public h(com.mygdx.screen.monopoly.e eVar, int i10) {
            this.f61505a = eVar;
            this.f61506b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61505a.f(-this.f61506b);
            this.f61505a.o();
        }
    }

    public class h0 implements Runnable {
        public h0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.U1();
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.f f61509a;

        public i(com.mygdx.screen.monopoly.f fVar) {
            this.f61509a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen monopolyScreen = MonopolyScreen.this;
            int i10 = monopolyScreen.B.f61583b;
            com.mygdx.screen.monopoly.f fVar = this.f61509a;
            monopolyScreen.J1(i10, fVar, fVar.f61616b.f61576b);
        }
    }

    public class i0 implements Runnable {
        public i0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.Z1();
        }
    }

    public class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.f f61512a;

        public j(com.mygdx.screen.monopoly.f fVar) {
            this.f61512a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.I1(this.f61512a);
        }
    }

    public class j0 extends ClickListener {
        public j0() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            if (MonopolyScreen.this.N) {
                MonopolyScreen.this.D1();
            }
        }
    }

    public class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.f f61515a;

        public k(com.mygdx.screen.monopoly.f fVar) {
            this.f61515a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.L1(this.f61515a);
        }
    }

    public class k0 implements Comparator<Actor> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Actor actor, Actor actor2) {
            return Float.compare(actor2.getY(), actor.getY());
        }
    }

    public class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.f f61518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f61519c;

        public l(int i10, com.mygdx.screen.monopoly.f fVar, int i11) {
            this.f61517a = i10;
            this.f61518b = fVar;
            this.f61519c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.z1(this.f61517a).i(this.f61518b, this.f61519c);
        }
    }

    public class l0 extends Group {
        public l0() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
        public void act(float f10) {
            super.act(f10);
            getChildren().sort(MonopolyScreen.U);
        }
    }

    public class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.e f61522a;

        public m(com.mygdx.screen.monopoly.e eVar) {
            this.f61522a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mygdx.screen.monopoly.e eVar = this.f61522a;
            eVar.f61594m = false;
            eVar.f(-50);
        }
    }

    public class n implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.e f61524a;

        public n(com.mygdx.screen.monopoly.e eVar) {
            this.f61524a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mygdx.screen.monopoly.e eVar = this.f61524a;
            eVar.f61592k--;
            eVar.f61594m = false;
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.e f61528a;

        public q(com.mygdx.screen.monopoly.e eVar) {
            this.f61528a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61528a.n();
        }
    }

    public class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Group f61530a;

        public r(Group group) {
            this.f61530a = group;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61530a.remove();
            if (MonopolyScreen.this.S == this.f61530a) {
                MonopolyScreen.this.S = null;
            }
        }
    }

    public class s implements com.mygdx.screen.monopoly.g.c {
        public s() {
        }

        @Override // com.mygdx.screen.monopoly.g.c
        public boolean a(com.mygdx.screen.monopoly.f fVar) {
            if (MonopolyScreen.this.B.f61589h < fVar.f61616b.f61577c) {
                return false;
            }
            MonopolyScreen monopolyScreen = MonopolyScreen.this;
            return monopolyScreen.g1(fVar, monopolyScreen.B);
        }
    }

    public class t implements f9.a<com.mygdx.screen.monopoly.f> {
        public t() {
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(com.mygdx.screen.monopoly.f fVar) {
            MonopolyScreen.this.l1(fVar);
        }
    }

    public class u implements com.mygdx.screen.monopoly.g.c {
        public u() {
        }

        @Override // com.mygdx.screen.monopoly.g.c
        public boolean a(com.mygdx.screen.monopoly.f fVar) {
            MonopolyScreen monopolyScreen = MonopolyScreen.this;
            return monopolyScreen.h1(fVar, monopolyScreen.B);
        }
    }

    public class v implements Runnable {
        public v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MonopolyScreen.this.K1();
        }
    }

    public class w implements f9.a<com.mygdx.screen.monopoly.f> {
        public w() {
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(com.mygdx.screen.monopoly.f fVar) {
            MonopolyScreen.this.o1(fVar);
        }
    }

    public class x implements com.mygdx.screen.monopoly.g.c {
        public x() {
        }

        @Override // com.mygdx.screen.monopoly.g.c
        public boolean a(com.mygdx.screen.monopoly.f fVar) {
            return fVar.f61619e == 0 && !fVar.f61620f;
        }
    }

    public class y implements f9.a<com.mygdx.screen.monopoly.f> {
        public y() {
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(com.mygdx.screen.monopoly.f fVar) {
            MonopolyScreen.this.m1(fVar);
        }
    }

    public class z implements com.mygdx.screen.monopoly.g.c {
        public z() {
        }

        @Override // com.mygdx.screen.monopoly.g.c
        public boolean a(com.mygdx.screen.monopoly.f fVar) {
            return fVar.f61620f && MonopolyScreen.this.B.f61589h >= ((int) (((float) fVar.f61616b.f61578d) * 1.1f));
        }
    }

    public MonopolyScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61468x = new com.mygdx.screen.monopoly.f[40];
        this.f61469y = new com.badlogic.gdx.utils.z<>();
        this.f61470z = new com.badlogic.gdx.utils.b<>();
        this.A = new com.badlogic.gdx.utils.b<>();
        this.D = new k8.f[7];
        this.E = new Image[7];
        this.G = new com.badlogic.gdx.utils.b<>();
        this.Q = new com.badlogic.gdx.utils.b<>();
        this.R = new com.badlogic.gdx.utils.b<>();
    }

    private void b1() {
        Group group = new Group();
        this.I = group;
        group.setSize(272.0f, 144.0f);
        this.I.setPosition(540.0f, -200.0f, 2);
        this.f61466v.addActor(this.I);
        Image image = new Image(q7.d.i().p("games/monopoly/texture/dice_glow.png"));
        this.L = image;
        image.setPosition(136.0f, 72.0f, 1);
        this.L.setVisible(false);
        this.I.addActor(this.L);
        this.I.addActor(new Image(q7.d.i().p("games/monopoly/atlas0/dice/dice_slot.png")));
        this.J = u1(76.0f);
        this.K = u1(196.0f);
        Image image2 = new Image(q7.d.i().p("games/monopoly/atlas0/dice/pointer.png"));
        this.M = image2;
        image2.setOrigin(1);
        this.M.setScale(1.0f, -1.0f);
        this.M.setPosition(136.0f, 0.0f, 2);
        float y10 = this.M.getY();
        Image image3 = this.M;
        image3.addAction(Actions.forever(Actions.sequence(Actions.moveTo(image3.getX(), y10 - 60.0f, 0.6f), Actions.moveTo(this.M.getX(), y10, 0.6f))));
        this.M.setVisible(false);
        this.I.addActor(this.M);
        this.I.addListener(new j0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b2() {
        this.Q.clear();
        this.R.clear();
        for (int i10 = 1; i10 <= 16; i10++) {
            this.Q.a(Integer.valueOf(i10));
            this.R.a(Integer.valueOf(i10));
        }
        this.Q.B();
        this.R.B();
        this.A.clear();
        this.A.b(this.f61470z);
        this.f61466v.setTouchable(Touchable.enabled);
        this.C = 0;
        this.f61470z.get(0).M();
    }

    private void e1() {
        l0 l0Var = new l0();
        l0Var.setTouchable(Touchable.disabled);
        this.f61466v.addActor(l0Var);
        for (int i10 = 1; i10 <= 6; i10++) {
            Image image = new Image(q7.d.i().p("games/monopoly/atlas0/pieces/player" + i10 + ".png"));
            image.setOrigin(image.getWidth() / 2.0f, 0.0f);
            image.setScale(0.5f);
            float[] fArr = T[i10];
            image.setPosition(fArr[0] + 973.0f, fArr[1] + 124.0f, 4);
            image.setVisible(false);
            this.E[i10] = image;
            l0Var.addActor(image);
        }
    }

    private void f1() {
        Group group = new Group();
        this.f61467w = group;
        group.setSize(1080.0f, 1131.0f);
        this.f61466v.addActor(this.f61467w);
        for (int i10 = 0; i10 < 40; i10++) {
            com.mygdx.screen.monopoly.f fVar = new com.mygdx.screen.monopoly.f(i10);
            this.f61468x[i10] = fVar;
            this.f61467w.addActor(fVar);
            com.mygdx.screen.monopoly.d.a aVar = fVar.f61616b;
            if (aVar.f61576b > 0 && !aVar.f61575a.equals(FirebaseAnalytics.Param.TAX)) {
                fVar.f61626l = new k(fVar);
            }
            String strA = com.mygdx.screen.monopoly.d.a(fVar.f61616b.f61575a);
            if (strA != null) {
                if (!this.f61469y.c(strA)) {
                    this.f61469y.r(strA, new com.badlogic.gdx.utils.b<>());
                }
                this.f61469y.f(strA).a(fVar);
            }
        }
    }

    private void p1(int i10) {
        this.f61466v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(i10))));
    }

    private Image u1(float f10) {
        Image image = new Image(q7.d.i().p("menu/atlas0/xingau/dice_1.png"));
        image.setSize(150.0f, 150.0f);
        image.setOrigin(1);
        image.setPosition(f10, 68.0f, 1);
        image.setTouchable(Touchable.disabled);
        this.I.addActor(image);
        return image;
    }

    public com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> A1() {
        return this.f61470z;
    }

    public final void B1(int i10) {
        boolean zEquals = "bot".equals(Y());
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> bVar = this.f61470z;
        k8.f fVar = this.D[1];
        Image image = this.E[1];
        float[] fArr = T[1];
        int i11 = 0;
        bVar.a(new com.mygdx.screen.monopoly.e(this, 1, fVar, image, fArr[0], fArr[1]));
        for (int i12 = 2; i12 <= i10; i12++) {
            if (zEquals) {
                com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> bVar2 = this.f61470z;
                k8.f fVar2 = this.D[i12];
                Image image2 = this.E[i12];
                float[] fArr2 = T[i12];
                bVar2.a(new com.mygdx.screen.monopoly.b(this, i12, fVar2, image2, fArr2[0], fArr2[1]));
            } else {
                com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> bVar3 = this.f61470z;
                k8.f fVar3 = this.D[i12];
                Image image3 = this.E[i12];
                float[] fArr3 = T[i12];
                bVar3.a(new com.mygdx.screen.monopoly.e(this, i12, fVar3, image3, fArr3[0], fArr3[1]));
            }
        }
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> bVar4 = this.f61470z;
            if (i11 >= bVar4.f33589b) {
                return;
            }
            if (bVar4.get(i11).f61596o) {
                this.D[this.f61470z.get(i11).f61583b].setVisible(true);
            }
            i11++;
        }
    }

    public final void C1(com.mygdx.screen.monopoly.b bVar, com.mygdx.screen.monopoly.f fVar, com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar2, int i10, Runnable runnable) {
        com.mygdx.screen.monopoly.e eVarZ1 = z1(fVar.f61618d);
        com.badlogic.gdx.utils.b bVar3 = new com.badlogic.gdx.utils.b();
        if (eVarZ1 == null || eVarZ1.f61595n) {
            runnable.run();
            return;
        }
        if (!eVarZ1.f61596o) {
            new k8.i(this.f60783b.i(), this.f60783b.h(), this, bVar.f61583b, eVarZ1.f61583b, bVar3, bVar2, i10, 0, new d0(bVar, eVarZ1, bVar3, bVar2, i10, runnable), new e0(runnable)).show(this.f60784c);
        } else if (com.mygdx.screen.monopoly.i.d(this, bVar2, eVarZ1.f61583b) > i10 || eVarZ1.m(fVar) > 0.5f) {
            k8.e.g(this.f60784c, false, runnable);
        } else {
            com.mygdx.screen.monopoly.i.e(this, bVar.f61583b, eVarZ1.f61583b, bVar3, bVar2, i10, 0);
            k8.e.g(this.f60784c, true, runnable);
        }
    }

    public void D1() {
        G1(false);
        E1(false);
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        int iU2 = com.badlogic.gdx.math.f.u(1, 6);
        this.P = iU == iU2;
        this.O = iU + iU2;
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        H1(this.J, iU);
        H1(this.K, iU2);
        this.f60784c.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new d())));
    }

    public void E1(boolean z10) {
        c2(this.F, z10 ? Color.WHITE : Color.GRAY);
        this.F.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
    }

    public void F1(com.mygdx.screen.monopoly.e eVar) {
        this.B = eVar;
    }

    public void G1(boolean z10) {
        this.N = z10;
        this.L.setVisible(z10);
        this.M.setVisible(z10);
    }

    public final void H1(Image image, int i10) {
        float x10 = image.getX();
        float y10 = image.getY();
        image.clearActions();
        image.addAction(Actions.sequence(Actions.repeat(com.badlogic.gdx.math.f.u(10, 12), Actions.sequence(Actions.run(new e(image)), Actions.delay(0.1f))), Actions.run(new f(image, i10))));
        image.addAction(Actions.sequence(Actions.moveTo(x10, 200.0f + y10), Actions.moveTo(x10, y10, 1.0f, com.badlogic.gdx.math.d.R)));
    }

    public void I1(com.mygdx.screen.monopoly.f fVar) {
        new com.mygdx.screen.monopoly.a(this.f60783b.i(), this.f60783b.h(), this, fVar).show(this.f60784c);
    }

    public void J1(int i10, com.mygdx.screen.monopoly.f fVar, int i11) {
        k8.a aVar = new k8.a(this.f60783b.i(), this.f60783b.h(), i10, fVar.f61615a, i11);
        aVar.K(new l(i10, fVar, i11));
        aVar.show(this.f60784c);
        this.B.o();
    }

    public final void K1() {
        Y1("build", "games/monopoly/atlas0/icon_house.png", i1(), new s(), new t());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void L1(com.mygdx.screen.monopoly.f fVar) {
        Group group = this.S;
        if (group != null) {
            group.remove();
        }
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group2 = new Group();
        group2.setSize(fI, fH);
        this.S = group2;
        com.mygdx.screen.monopoly.c cVar = new com.mygdx.screen.monopoly.c(fVar.f61615a);
        cVar.setScale(1.8f);
        float f10 = fI / 2.0f;
        float f11 = (fH / 2.0f) + 200.0f;
        cVar.setPosition(f10, f11, 1);
        group2.addActor(cVar);
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_red2.png"), 144.0f, 145.0f, new r(group2));
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_quit.png"));
        image.setPosition(72.0f, 72.5f, 1);
        image.setTouchable(Touchable.disabled);
        aVar.addActor(image);
        aVar.setPosition(f10, (f11 - 383.4f) - 30.0f, 2);
        group2.addActor(aVar);
        this.f60784c.addActor(group2);
    }

    public void M1(String str, boolean z10, Runnable runnable) {
        k8.e.a(this.f60784c, str, z10, runnable);
    }

    public void N1() {
        this.H.setVisible(true);
    }

    public void O1(int i10, Runnable runnable) {
        k8.e.b(this.f60784c, i10, runnable);
    }

    public void P1(com.mygdx.screen.monopoly.e eVar) {
        new k8.b(this.f60783b.i(), this.f60783b.h(), eVar.f61583b, eVar.f61590i < 2, eVar.f61592k > 0, new m(eVar), new n(eVar), new o()).show(this.f60784c);
    }

    public final void Q1() {
        Y1("mortgage", "games/monopoly/atlas0/mortgaged.png", this.B.f61593l, new x(), new y());
    }

    public void R1(com.mygdx.screen.monopoly.e eVar) {
        new k8.j(this.f60783b.i(), this.f60783b.h(), eVar.f61583b, eVar.f61589h, eVar.q() >= 0, new p(), new q(eVar)).show(this.f60784c);
    }

    public void S1(com.mygdx.screen.monopoly.e eVar, com.mygdx.screen.monopoly.e eVar2, com.mygdx.screen.monopoly.f fVar) {
        int i10 = fVar.f61619e;
        com.mygdx.screen.monopoly.d.a aVar = fVar.f61616b;
        int i11 = aVar.f61579e[i10];
        String str = aVar.f61575a;
        if (i10 == 0 && com.mygdx.screen.monopoly.d.c(str) && eVar2.m(fVar) >= 1.0f) {
            i11 *= 2;
        }
        if (str.equals("electric") || str.equals("water")) {
            i11 = eVar2.w() ? this.O * 10 : this.O * 4;
        }
        if (str.equals("station")) {
            i11 = fVar.f61616b.f61579e[eVar2.J()] * (eVar.f61597p ? 2 : 1);
        }
        k8.e.d(this.f60784c, eVar.f61583b, eVar2.f61583b, i11, new g(eVar, i11, eVar2));
    }

    public void T1(com.mygdx.screen.monopoly.e eVar, int i10) {
        k8.k kVar = new k8.k(this.f60783b.i(), this.f60783b.h(), eVar.f61583b, i10);
        kVar.K(new h(eVar, i10));
        kVar.show(this.f60784c);
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U1() {
        Y1("redeem", "games/monopoly/atlas0/mortgaged.png", this.B.f61593l, new z(), new a0());
    }

    public void V1() {
        k8.e.e(this.f60784c, null);
    }

    public void W1(com.mygdx.screen.monopoly.f fVar) {
        new com.mygdx.screen.monopoly.h(this.f60783b.i(), this.f60783b.h(), fVar.f61615a, new i(fVar), new j(fVar)).show(this.f60784c);
    }

    public final void X1() {
        Y1("sell", "games/monopoly/atlas0/icon_house.png", i1(), new u(), new w());
    }

    public void Y0(com.mygdx.screen.monopoly.b bVar, com.mygdx.screen.monopoly.f fVar, Runnable runnable) {
        com.badlogic.gdx.utils.b bVar2 = new com.badlogic.gdx.utils.b();
        bVar2.a(fVar);
        float fS = com.badlogic.gdx.math.f.s(0.8f, 1.1f);
        if (bVar.f61589h > 1000) {
            fS = com.badlogic.gdx.math.f.s(1.0f, 1.2f);
        }
        if (bVar.f61589h > 2000) {
            fS = com.badlogic.gdx.math.f.s(1.1f, 1.3f);
        }
        int iD = (int) (com.mygdx.screen.monopoly.i.d(this, bVar2, fVar.f61618d) * fS);
        if (bVar.f61589h <= iD) {
            runnable.run();
        } else {
            this.f60784c.addAction(Actions.sequence(Actions.delay(3.0f), Actions.run(new c0(bVar, fVar, bVar2, iD, runnable))));
        }
    }

    public final void Y1(String str, String str2, com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar, com.mygdx.screen.monopoly.g.c cVar, f9.a<com.mygdx.screen.monopoly.f> aVar) {
        new com.mygdx.screen.monopoly.g(this.f60783b.i(), this.f60783b.h(), str, str2, this.f61467w, bVar, cVar, aVar, new b0()).show(this.f60784c);
    }

    public final void Z0() {
        Group group = new Group();
        this.F = group;
        group.setSize(1080.0f, 117.0f);
        this.F.setPosition(540.0f, 0.0f, 2);
        this.f61466v.addActor(this.F);
        this.F.addActor(new Image(q7.d.i().p("games/monopoly/atlas0/player/middlebar.png")));
        String[][] strArr = {new String[]{"build", "btn_blue1"}, new String[]{"sell", "btn_green1"}, new String[]{"mortgage", "btn_blue1"}, new String[]{"redeem", "btn_green1"}, new String[]{"trade", "btn_oran1"}};
        Runnable[] runnableArr = {new v(), new f0(), new g0(), new h0(), new i0()};
        for (int i10 = 0; i10 < 5; i10++) {
            String[] strArr2 = strArr[i10];
            o7.a aVarB = k8.h.b(strArr2[0], strArr2[1], runnableArr[i10]);
            aVarB.setPosition(20.0f + (i10 * 210.0f), 8.5f);
            this.G.a(aVarB);
            this.F.addActor(aVarB);
        }
    }

    public final void Z1() {
        new k8.l(this.f60783b.i(), this.f60783b.h(), this).show(this.f60784c);
    }

    public final void a1() {
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/card/chest.png"));
        image.setOrigin(1);
        image.setRotation(45.0f);
        image.setPosition(390.0f, 732.0f, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        this.f61466v.addActor(image);
        Image image2 = new Image(q7.d.i().p("games/monopoly/atlas0/card/chance.png"));
        image2.setOrigin(1);
        image2.setRotation(45.0f);
        image2.setPosition(701.0f, 424.0f, 1);
        image2.setTouchable(touchable);
        this.f61466v.addActor(image2);
    }

    public com.mygdx.screen.monopoly.f a2(int i10) {
        return this.f61468x[i10];
    }

    public final void c1() {
        o7.a aVarB = k8.h.b("done", "btn_green1", new a());
        this.H = aVarB;
        aVarB.setPosition(444.0f, -489.0f);
        this.H.setVisible(false);
        this.f61466v.addActor(this.H);
    }

    public final void c2(Actor actor, Color color) {
        actor.setColor(color);
        if (actor instanceof Group) {
            com.badlogic.gdx.utils.b.C0105b<Actor> it = ((Group) actor).getChildren().iterator();
            while (it.hasNext()) {
                c2(it.next(), color);
            }
        }
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final void d1() {
        for (int i10 = 1; i10 <= 6; i10++) {
            k8.f fVar = new k8.f(i10, false);
            int i11 = i10 - 1;
            int i12 = i11 / 2;
            fVar.setPosition(29.0f + ((i11 % 2) * 686.0f), ((-127.0f) - ((i12 + 1) * 132.0f)) - (i12 * 20.0f));
            fVar.setVisible(false);
            this.D[i10] = fVar;
            this.f61466v.addActor(fVar);
        }
    }

    public boolean g1(com.mygdx.screen.monopoly.f fVar, com.mygdx.screen.monopoly.e eVar) {
        if (!com.mygdx.screen.monopoly.d.c(fVar.f61616b.f61575a)) {
            return false;
        }
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVarJ1 = j1(com.mygdx.screen.monopoly.d.a(fVar.f61616b.f61575a));
        int iMin = 5;
        for (int i10 = 0; i10 < bVarJ1.f33589b; i10++) {
            com.mygdx.screen.monopoly.f fVar2 = bVarJ1.get(i10);
            if (fVar2.f61618d != eVar.f61583b || fVar2.f61620f) {
                return false;
            }
            iMin = Math.min(fVar2.f61619e, iMin);
        }
        return iMin < 5 && fVar.f61619e <= iMin;
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        new k8.d(this.f60783b.i(), this.f60783b.h(), new b()).show(this.f60784c);
        super.h0();
    }

    public boolean h1(com.mygdx.screen.monopoly.f fVar, com.mygdx.screen.monopoly.e eVar) {
        int iA;
        return com.mygdx.screen.monopoly.d.c(fVar.f61616b.f61575a) && (iA = eVar.A(fVar)) > 0 && fVar.f61619e >= iA;
    }

    public final com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> i1() {
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar = new com.badlogic.gdx.utils.b<>();
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar2 = this.B.f61593l;
            if (i10 >= bVar2.f33589b) {
                return bVar;
            }
            if (com.mygdx.screen.monopoly.d.c(bVar2.get(i10).f61616b.f61575a)) {
                bVar.a(this.B.f61593l.get(i10));
            }
            i10++;
        }
    }

    public com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> j1(String str) {
        if (str == null) {
            return null;
        }
        return this.f61469y.f(str);
    }

    public com.mygdx.screen.monopoly.e k1() {
        return this.B;
    }

    public void l1(com.mygdx.screen.monopoly.f fVar) {
        fVar.K(fVar.f61619e + 1);
        z1(fVar.f61618d).f(-fVar.f61616b.f61577c);
    }

    public void m1(com.mygdx.screen.monopoly.f fVar) {
        fVar.L(true);
        z1(fVar.f61618d).f(fVar.f61616b.f61578d);
    }

    public void n1(com.mygdx.screen.monopoly.f fVar) {
        fVar.L(false);
        z1(fVar.f61618d).f(-((int) (fVar.f61616b.f61578d * 1.1f)));
    }

    public void o1(com.mygdx.screen.monopoly.f fVar) {
        fVar.K(fVar.f61619e - 1);
        z1(fVar.f61618d).f(fVar.f61616b.f61577c);
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "monopoly", "mono", 16).show(this.f60784c);
    }

    public int q1() {
        return this.O;
    }

    public void r1() {
        this.H.setVisible(false);
    }

    public boolean s1() {
        return this.P;
    }

    public boolean t1() {
        return this.H.isVisible();
    }

    public int v1() {
        Integer numFirst = this.Q.first();
        int iIntValue = numFirst.intValue();
        this.Q.t(0);
        this.Q.a(numFirst);
        return iIntValue;
    }

    public int w1() {
        Integer numFirst = this.R.first();
        int iIntValue = numFirst.intValue();
        this.R.t(0);
        this.R.a(numFirst);
        return iIntValue;
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    public void x1() {
        this.H.setVisible(false);
        E1(false);
        this.f61470z.get(this.C).B();
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> bVar = this.A;
        if (bVar.f33589b <= 1) {
            p1(bVar.first().f61583b);
            return;
        }
        int i10 = this.C + 1;
        this.C = i10;
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> bVar2 = this.f61470z;
        if (i10 >= bVar2.f33589b) {
            this.C = 0;
        }
        if (bVar2.get(this.C).f61595n) {
            x1();
        } else {
            this.f61470z.get(this.C).M();
        }
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f61466v = group;
        group.setSize(1080.0f, 1131.0f);
        this.f61466v.setPosition(fI / 2.0f, (fH / 2.0f) + 200.0f, 1);
        this.f61466v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61466v);
        this.f61466v.addActor(new Image(q7.d.i().p("games/monopoly/atlas0/board/board.png")));
        f1();
        a1();
        Z0();
        d1();
        b1();
        e1();
        c1();
        E1(false);
    }

    public void y1(com.mygdx.screen.monopoly.e eVar) {
        this.A.v(eVar, true);
    }

    public com.mygdx.screen.monopoly.e z1(int i10) {
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> bVar = this.f61470z;
            if (i11 >= bVar.f33589b) {
                return null;
            }
            if (bVar.get(i11).f61583b == i10) {
                return this.f61470z.get(i11);
            }
            i11++;
        }
    }
}
