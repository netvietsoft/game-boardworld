package com.mygdx.screen.ludo;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.MoveToAction;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class LudoScreen extends BaseGameScreen {
    public static final String[] B = {"red", "green", "yellow", "blue"};
    public static final String[] C = {"red", "green", "yel", "blue"};
    public Label A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61308v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List<d> f61309w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f61310x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f61311y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Group f61312z;

    public class a implements com.mygdx.screen.ludo.b.InterfaceC1477b {
        public a() {
        }

        @Override // com.mygdx.screen.ludo.b.InterfaceC1477b
        public void a(int i10, int i11) {
            LudoScreen.this.f1(i10, i11);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LudoScreen ludoScreen = LudoScreen.this;
            ludoScreen.f61310x = (ludoScreen.f61310x + 1) % LudoScreen.this.f61309w.size();
            LudoScreen.this.l1();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f61315a;

        public class a implements Runnable {

            /* JADX INFO: renamed from: com.mygdx.screen.ludo.LudoScreen$c$a$a, reason: collision with other inner class name */
            public class RunnableC1474a implements Runnable {
                public RunnableC1474a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    LudoScreen.this.q0();
                    LudoScreen.this.j1();
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LudoScreen.this.D0(1, "games/ludo/atlas0/piece_" + c.this.f61315a + ".png", 1.0f, new RunnableC1474a());
            }
        }

        public c(String str) {
            this.f61315a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            LudoScreen.this.f61312z.toFront();
            LudoScreen.this.f61312z.clearActions();
            LudoScreen.this.f61312z.getColor().f32883a = 0.0f;
            LudoScreen.this.f61312z.setVisible(true);
            LudoScreen.this.f61312z.addAction(Actions.sequence(Actions.alpha(1.0f, 0.8f), Actions.delay(1.0f), Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
            LudoScreen.this.f60784c.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new a())));
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f61320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f61321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f61322d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.mygdx.screen.ludo.a f61323e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final h8.b f61324f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Image[] f61325g = new Image[4];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Image[] f61326h = new Image[4];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f61327i;

        public class a implements com.mygdx.screen.ludo.a.c {
            public a() {
            }

            @Override // com.mygdx.screen.ludo.a.c
            public void a(int i10, int i11) {
                d dVar = d.this;
                dVar.f(i10, i11, (dVar.f61323e.f61362b + i11) - 1);
            }
        }

        public class b implements com.mygdx.screen.ludo.a.InterfaceC1476a {
            public b() {
            }

            @Override // com.mygdx.screen.ludo.a.InterfaceC1476a
            public void a(int i10) {
                d.this.d(i10);
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.b();
            }
        }

        /* JADX INFO: renamed from: com.mygdx.screen.ludo.LudoScreen$d$d, reason: collision with other inner class name */
        public class C1475d implements com.mygdx.screen.ludo.a.InterfaceC1476a {
            public C1475d() {
            }

            @Override // com.mygdx.screen.ludo.a.InterfaceC1476a
            public void a(int i10) {
                d dVar = d.this;
                LudoScreen.this.a1(dVar.f61320b, i10);
            }
        }

        public class e implements com.mygdx.screen.ludo.a.InterfaceC1476a {
            public e() {
            }

            @Override // com.mygdx.screen.ludo.a.InterfaceC1476a
            public void a(int i10) {
                d dVar = d.this;
                LudoScreen.this.i1(dVar, i10);
                d dVar2 = d.this;
                LudoScreen.this.a1(dVar2.f61320b, i10);
            }
        }

        public class f implements com.mygdx.screen.ludo.a.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f61334a;

            public f(d dVar) {
                this.f61334a = dVar;
            }

            @Override // com.mygdx.screen.ludo.a.b
            public boolean a(int i10) {
                return LudoScreen.this.d1(this.f61334a, i10);
            }
        }

        public class g implements com.mygdx.screen.ludo.a.b {
            public g() {
            }

            @Override // com.mygdx.screen.ludo.a.b
            public boolean a(int i10) {
                int iB = h8.a.b(d.this.f61320b, i10);
                return iB >= 0 && LudoScreen.this.h1(iB);
            }
        }

        public class h implements Runnable {
            public h() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                LudoScreen.this.g1(dVar.f61321c);
            }
        }

        public class i implements Runnable {
            public i() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f61323e.p();
            }
        }

        public class j implements Runnable {
            public j() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f61323e.p();
            }
        }

        public class k implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LudoScreen f61340a;

            public k(LudoScreen ludoScreen) {
                this.f61340a = ludoScreen;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.e();
                d.this.f61323e.p();
            }
        }

        public class l implements Runnable {
            public l() {
            }

            @Override // java.lang.Runnable
            public void run() {
                q7.d.i().s("menu/sound/obj/hit_ball.mp3").play();
            }
        }

        public class m implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f61343a;

            public m(int i10) {
                this.f61343a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.c(this.f61343a);
            }
        }

        public class n implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f61345a;

            public n(int i10) {
                this.f61345a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f61323e.l(this.f61345a);
            }
        }

        public class o implements Runnable {
            public o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
                d dVar = d.this;
                LudoScreen.this.a1(dVar.f61320b, 56);
                d.this.f61323e.a();
            }
        }

        public class p implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LudoScreen f61348a;

            public p(LudoScreen ludoScreen) {
                this.f61348a = ludoScreen;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                dVar.k(!dVar.f61327i);
            }
        }

        public class q extends ClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LudoScreen f61350a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f61351b;

            public q(LudoScreen ludoScreen, int i10) {
                this.f61350a = ludoScreen;
                this.f61351b = i10;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                d.this.j(this.f61351b);
            }
        }

        public class r implements com.mygdx.screen.ludo.a.InterfaceC1476a {
            public r() {
            }

            @Override // com.mygdx.screen.ludo.a.InterfaceC1476a
            public void a(int i10) {
                d.this.i(i10);
            }
        }

        public class s implements Runnable {

            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    d.this.f61323e.p();
                }
            }

            public s() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f61324f.N();
                d dVar = d.this;
                if (dVar.f61322d) {
                    LudoScreen.this.f60784c.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new a())));
                } else {
                    dVar.b();
                }
            }
        }

        public class t implements Runnable {

            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.f61323e.f().size() <= 0) {
                        q7.d.i().s("menu/sound/obj/wrong.mp3").play();
                    }
                    d.this.f61323e.q();
                }
            }

            public t() {
            }

            @Override // java.lang.Runnable
            public void run() {
                q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
                d dVar = d.this;
                dVar.f61324f.H(dVar.f61323e.f61362b, new a());
            }
        }

        public class u implements Runnable {
            public u() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f61324f.O();
                d.this.e();
            }
        }

        public class v implements Runnable {
            public v() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.m();
            }
        }

        public class w implements com.mygdx.screen.ludo.a.InterfaceC1476a {
            public w() {
            }

            @Override // com.mygdx.screen.ludo.a.InterfaceC1476a
            public void a(int i10) {
                q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
                d.this.f(i10, 0, 0);
            }
        }

        public d(int i10, boolean z10) {
            this.f61319a = i10;
            String str = LudoScreen.B[i10];
            this.f61320b = str;
            String str2 = LudoScreen.C[i10];
            this.f61321c = str2;
            this.f61322d = z10;
            this.f61323e = new com.mygdx.screen.ludo.a(str);
            h8.b bVar = new h8.b(str2, i10 == 1 || i10 == 2, new k(LudoScreen.this), new p(LudoScreen.this));
            this.f61324f = bVar;
            float[] fArr = h8.a.f65886j[i10];
            bVar.setPosition(fArr[0], fArr[1]);
            LudoScreen.this.f61308v.addActor(bVar);
            for (int i11 = 0; i11 < 4; i11++) {
                Image image = new Image(q7.d.i().p("games/ludo/atlas0/piece_glow.png"));
                image.setOrigin(1);
                image.setVisible(false);
                Touchable touchable = Touchable.disabled;
                image.setTouchable(touchable);
                LudoScreen.this.f61308v.addActor(image);
                this.f61326h[i11] = image;
                Image image2 = new Image(q7.d.i().p("games/ludo/atlas0/piece_" + this.f61321c + ".png"));
                image2.setOrigin(image2.getWidth() / 2.0f, 0.0f);
                image2.setScale(0.7f);
                image2.setTouchable(touchable);
                image2.addListener(new q(LudoScreen.this, i11));
                LudoScreen.this.f61308v.addActor(image2);
                this.f61325g[i11] = image2;
            }
            n();
        }

        public final int a(List<Integer> list) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (this.f61323e.c(iIntValue)) {
                    return iIntValue;
                }
            }
            Iterator<Integer> it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = it2.next().intValue();
                if (this.f61323e.n(iIntValue2)) {
                    return iIntValue2;
                }
            }
            Iterator<Integer> it3 = list.iterator();
            while (it3.hasNext()) {
                int iIntValue3 = it3.next().intValue();
                if (this.f61323e.i(iIntValue3)) {
                    return iIntValue3;
                }
            }
            Iterator<Integer> it4 = list.iterator();
            while (it4.hasNext()) {
                int iIntValue4 = it4.next().intValue();
                if (this.f61323e.f61361a[iIntValue4] == -1) {
                    return iIntValue4;
                }
            }
            return list.get(com.badlogic.gdx.math.f.u(0, list.size() - 1)).intValue();
        }

        public void b() {
            if (this.f61322d) {
                LudoScreen.this.f60784c.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new i())));
                return;
            }
            l();
            if (this.f61327i) {
                e();
                LudoScreen.this.f60784c.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new j())));
            }
        }

        public void c(int i10) {
            Vector2 vector2E1 = LudoScreen.this.e1(this.f61320b, 56);
            this.f61325g[i10].addAction(Actions.sequence(Actions.moveToAligned(vector2E1.f33321x, vector2E1.f33322y, 4, 0.2f, com.badlogic.gdx.math.d.f33351e), Actions.run(new o())));
        }

        public void d(int i10) {
            float[] fArr = h8.a.f65883g[this.f61319a];
            float f10 = fArr[0];
            float f11 = fArr[1];
            float[] fArr2 = h8.a.f65884h[i10];
            float f12 = f10 + fArr2[0] + 30.0f;
            float f13 = f11 + fArr2[1];
            this.f61325g[i10].clearActions();
            this.f61325g[i10].addAction(Actions.parallel(g(f12, f13, 0.2f), Actions.scaleTo(0.7f, 0.7f, 0.2f)));
            q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        }

        public void e() {
            this.f61324f.L(false);
            this.f61324f.M(false);
        }

        public void f(int i10, int i11, int i12) {
            Image image = this.f61325g[i10];
            image.toFront();
            image.setScale(0.7f);
            SequenceAction sequenceActionSequence = Actions.sequence();
            int i13 = i12 == 56 ? i12 - 1 : i12;
            while (i11 <= i13) {
                Vector2 vector2E1 = LudoScreen.this.e1(this.f61320b, i11);
                sequenceActionSequence.addAction(Actions.moveToAligned(vector2E1.f33321x, vector2E1.f33322y, 4, 0.2f, com.badlogic.gdx.math.d.f33351e));
                sequenceActionSequence.addAction(Actions.run(new l()));
                i11++;
            }
            if (i12 == 56) {
                sequenceActionSequence.addAction(Actions.run(new m(i10)));
            } else {
                sequenceActionSequence.addAction(Actions.run(new n(i10)));
            }
            image.addAction(sequenceActionSequence);
        }

        public final MoveToAction g(float f10, float f11, float f12) {
            MoveToAction moveToAction = (MoveToAction) Actions.action(MoveToAction.class);
            moveToAction.setPosition(f10, f11, 4);
            moveToAction.setDuration(f12);
            moveToAction.setInterpolation(com.badlogic.gdx.math.d.f33351e);
            return moveToAction;
        }

        public final void h(int i10) {
            this.f61326h[i10].setScale(this.f61325g[i10].getScaleX(), this.f61325g[i10].getScaleY());
            this.f61326h[i10].setPosition(this.f61325g[i10].getX() + (this.f61325g[i10].getWidth() / 2.0f), this.f61325g[i10].getY() + ((this.f61325g[i10].getHeight() * this.f61325g[i10].getScaleY()) / 2.0f), 1);
            this.f61326h[i10].toFront();
            this.f61325g[i10].toFront();
        }

        public void i(int i10) {
            float[] fArr = h8.a.f65883g[this.f61319a];
            float f10 = fArr[0];
            float f11 = fArr[1];
            for (int i11 = 0; i11 < 4; i11++) {
                this.f61325g[i11].clearActions();
                this.f61326h[i11].setVisible(false);
                if (i11 >= i10) {
                    this.f61325g[i11].setVisible(false);
                } else {
                    this.f61325g[i11].setVisible(true);
                    this.f61325g[i11].setScale(0.7f);
                    this.f61325g[i11].setTouchable(Touchable.disabled);
                    Image image = this.f61325g[i11];
                    float[] fArr2 = h8.a.f65885i[i11];
                    image.setPosition(fArr2[0] + f10, fArr2[1] + f11);
                }
            }
            this.f61324f.O();
            e();
            k(this.f61327i);
            this.f61324f.J(!this.f61322d);
        }

        public void j(int i10) {
            for (int i11 = 0; i11 < 4; i11++) {
                this.f61326h[i11].setVisible(false);
                this.f61325g[i11].setTouchable(Touchable.disabled);
            }
            this.f61323e.r(i10);
        }

        public void k(boolean z10) {
            this.f61327i = z10;
            this.f61324f.I(z10);
            if (this.f61327i && this.f61324f.G()) {
                e();
                this.f61323e.p();
            }
        }

        public void l() {
            this.f61324f.L(true);
            this.f61324f.M(true);
        }

        public void m() {
            List<Integer> listF = this.f61323e.f();
            if (listF.size() == 1) {
                j(listF.get(0).intValue());
                return;
            }
            if (this.f61322d) {
                j(a(listF));
                return;
            }
            Iterator<Integer> it = listF.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                this.f61326h[iIntValue].setVisible(true);
                h(iIntValue);
                this.f61325g[iIntValue].setTouchable(Touchable.enabled);
                this.f61325g[iIntValue].toFront();
            }
        }

        public final void n() {
            this.f61323e.f61376p = new r();
            this.f61323e.f61367g = new s();
            this.f61323e.f61365e = new t();
            this.f61323e.f61368h = new u();
            this.f61323e.f61369i = new v();
            this.f61323e.f61372l = new w();
            this.f61323e.f61377q = new a();
            this.f61323e.f61373m = new b();
            this.f61323e.f61370j = new c();
            this.f61323e.f61374n = new C1475d();
            this.f61323e.f61375o = new e();
            this.f61323e.f61378r = new f(this);
            this.f61323e.f61379s = new g();
            this.f61323e.f61371k = new h();
        }
    }

    public LudoScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61309w = new ArrayList();
        this.f61310x = 0;
        this.f61311y = 4;
    }

    private void b1(float f10, float f11) {
        Group group = new Group();
        this.f61312z = group;
        group.setSize(f10, 200.0f);
        float f12 = f10 / 2.0f;
        this.f61312z.setPosition(f12, f11 / 2.0f, 1);
        this.f61312z.setTouchable(Touchable.disabled);
        this.f61312z.setVisible(false);
        float[][] fArr = {new float[]{20.0f, 0.0f}, new float[]{150.0f, 25.0f}, new float[]{20.0f, 180.0f}};
        for (int i10 = 0; i10 < 3; i10++) {
            float[] fArr2 = fArr[i10];
            Image image = new Image(q7.d.i().u());
            image.setSize(f10, fArr2[0]);
            image.setPosition(0.0f, fArr2[1]);
            image.setColor(Color.valueOf("000000b2"));
            this.f61312z.addActor(image);
        }
        Label label = new Label(f9.c.b("game_over"), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.A = label;
        label.setFontScale(2.0f);
        this.A.pack();
        this.A.setPosition(f12, 100.0f, 1);
        this.f61312z.addActor(this.A);
        this.f60784c.addActor(this.f61312z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1() {
        this.f61308v.setTouchable(Touchable.enabled);
        for (int i10 = 0; i10 < this.f61309w.size(); i10++) {
            this.f61309w.get(i10).f61323e.o(this.f61311y);
        }
        l1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l1() {
        this.f61309w.get(this.f61310x).f61323e.s(new b());
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void a1(String str, int i10) {
        if (i10 < 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int iB = h8.a.b(str, i10);
        if (iB >= 0) {
            for (int i11 = 0; i11 < this.f61309w.size(); i11++) {
                d dVar = this.f61309w.get(i11);
                int iK1 = k1(dVar, iB);
                if (iK1 != -1) {
                    Iterator<Integer> it = dVar.f61323e.g(iK1).iterator();
                    while (it.hasNext()) {
                        arrayList.add(dVar.f61325g[it.next().intValue()]);
                    }
                }
            }
        } else {
            d dVarC1 = c1(str);
            Iterator<Integer> it2 = dVarC1.f61323e.g(i10).iterator();
            while (it2.hasNext()) {
                arrayList.add(dVarC1.f61325g[it2.next().intValue()]);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Vector2 vector2E1 = e1(str, i10);
        float fMin = (((3 - Math.min(arrayList.size(), 3)) * 0.25f) + 0.5f) * 0.7f;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            Image image = (Image) arrayList.get(i12);
            image.setScale(fMin);
            if (arrayList.size() == 1) {
                image.setPosition(vector2E1.f33321x, vector2E1.f33322y, 4);
            } else {
                image.setPosition((vector2E1.f33321x - 10.0f) + ((i12 % 2) * 20.0f), vector2E1.f33322y + ((i12 / 2) * 20.0f), 4);
            }
        }
    }

    public final d c1(String str) {
        for (int i10 = 0; i10 < this.f61309w.size(); i10++) {
            if (this.f61309w.get(i10).f61320b.equals(str)) {
                return this.f61309w.get(i10);
            }
        }
        return null;
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final boolean d1(d dVar, int i10) {
        int iK1;
        int iB = h8.a.b(dVar.f61320b, i10);
        if (iB >= 0 && !h1(iB)) {
            for (int i11 = 0; i11 < this.f61309w.size(); i11++) {
                d dVar2 = this.f61309w.get(i11);
                if (dVar2 != dVar && (iK1 = k1(dVar2, iB)) != -1 && dVar2.f61323e.g(iK1).size() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Vector2 e1(String str, int i10) {
        int iB = h8.a.b(str, i10);
        float[] fArr = iB >= 0 ? h8.a.f65877a[iB] : h8.a.a(str)[i10 - 51];
        return new Vector2(fArr[0] + 35.0f, fArr[1]);
    }

    public final void f1(int i10, int i11) {
        this.f61311y = i11;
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
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            int iIntValue = ((Integer) arrayList.get(i12)).intValue();
            this.f61309w.add(new d(iIntValue, zEquals && iIntValue != 0));
        }
        j1();
    }

    public final void g1(String str) {
        this.f61308v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(str))));
    }

    public final boolean h1(int i10) {
        for (int i11 : h8.a.f65878b) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public final void i1(d dVar, int i10) {
        int iK1;
        int iB = h8.a.b(dVar.f61320b, i10);
        if (iB < 0 || h1(iB)) {
            return;
        }
        for (int i11 = 0; i11 < this.f61309w.size(); i11++) {
            d dVar2 = this.f61309w.get(i11);
            if (dVar2 != dVar && (iK1 = k1(dVar2, iB)) != -1) {
                dVar2.f61323e.b(iK1);
            }
        }
    }

    public final int k1(d dVar, int i10) {
        int iC = ((i10 - h8.a.c(dVar.f61320b)) + 52) % 52;
        if (iC <= 50) {
            return iC;
        }
        return -1;
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "ludo", 5).show(this.f60784c);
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
        this.f61308v = group;
        group.setSize(1080.0f, 1104.0f);
        this.f61308v.setTransform(false);
        this.f61308v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f61308v);
        Image image = new Image(q7.d.i().p("games/ludo/atlas0/board_ludo.png"));
        image.setPosition(540.0f, 552.0f, 1);
        this.f61308v.addActor(image);
        b1(fI, fH);
        new com.mygdx.screen.ludo.b(fI, fH, new a()).show(this.f60784c);
    }
}
