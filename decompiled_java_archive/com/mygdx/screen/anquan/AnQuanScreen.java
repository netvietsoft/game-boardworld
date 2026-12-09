package com.mygdx.screen.anquan;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AnQuanScreen extends BaseGameScreen {
    public static final float[][] B = {new float[]{428.0f, 263.0f}, new float[]{651.0f, 255.0f}, new float[]{856.0f, 258.0f}, new float[]{1072.0f, 261.0f}, new float[]{1280.0f, 268.0f}};
    public static final float[][] C = {new float[]{1281.0f, 548.0f}, new float[]{1067.0f, 536.0f}, new float[]{860.0f, 544.0f}, new float[]{644.0f, 539.0f}, new float[]{427.0f, 537.0f}};
    public static final float[] D = {1491.0f, 414.0f};
    public static final float[] E = {213.0f, 403.0f};
    public static final float[] F = {838.0f, 88.0f};
    public static final float[] G = {825.0f, 856.0f};
    public int A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f60828v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final com.mygdx.screen.anquan.a[] f60829w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j f60830x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public j f60831y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public j f60832z;

    public class a implements com.mygdx.screen.anquan.a.d {
        public a() {
        }

        @Override // com.mygdx.screen.anquan.a.d
        public void a(com.mygdx.screen.anquan.a aVar, int i10) {
            AnQuanScreen.this.h1();
            AnQuanScreen anQuanScreen = AnQuanScreen.this;
            anQuanScreen.o1(anQuanScreen.f60832z, AnQuanScreen.this.i1(aVar), i10);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i10 = 0; i10 < AnQuanScreen.this.f60829w.length; i10++) {
                if (AnQuanScreen.this.f60829w[i10] != null) {
                    AnQuanScreen.this.f60829w[i10].L(false);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AnQuanScreen.this.f60829w[5].I() && AnQuanScreen.this.f60829w[11].I()) {
                AnQuanScreen.this.e1();
            } else {
                AnQuanScreen anQuanScreen = AnQuanScreen.this;
                anQuanScreen.q1(anQuanScreen.f60832z == AnQuanScreen.this.f60830x ? AnQuanScreen.this.f60831y : AnQuanScreen.this.f60830x);
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f60836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f60837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f60838c;

        public d(j jVar, int i10, int i11) {
            this.f60836a = jVar;
            this.f60837b = i10;
            this.f60838c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f60836a.f60864f.clear();
            AnQuanScreen.this.f60829w[this.f60837b].G(this.f60836a.f60864f);
            this.f60836a.e("f04");
            AnQuanScreen.this.j1(this.f60836a, this.f60837b, this.f60838c);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f60840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Actor f60841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ j f60842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f60843d;

        public e(int i10, Actor actor, j jVar, int i11) {
            this.f60840a = i10;
            this.f60841b = actor;
            this.f60842c = jVar;
            this.f60843d = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            AnQuanScreen.this.f60829w[this.f60840a].F(this.f60841b);
            AnQuanScreen.this.j1(this.f60842c, this.f60840a, this.f60843d);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f60845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f60846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f60847c;

        public class a implements Runnable {

            /* JADX INFO: renamed from: com.mygdx.screen.anquan.AnQuanScreen$f$a$a, reason: collision with other inner class name */
            public class RunnableC1462a implements Runnable {
                public RunnableC1462a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    f fVar = f.this;
                    AnQuanScreen anQuanScreen = AnQuanScreen.this;
                    anQuanScreen.d1(fVar.f60845a, anQuanScreen.l1(fVar.f60846b, fVar.f60847c), f.this.f60847c);
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f60845a.e("f04");
                com.mygdx.screen.anquan.a[] aVarArr = AnQuanScreen.this.f60829w;
                f fVar = f.this;
                aVarArr[fVar.f60846b].G(fVar.f60845a.f60865g);
                f.this.f60845a.h();
                q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
                AnQuanScreen.this.f60828v.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new RunnableC1462a())));
            }
        }

        public f(j jVar, int i10, int i11) {
            this.f60845a = jVar;
            this.f60846b = i10;
            this.f60847c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f60845a.e("f02");
            q7.d.i().s("menu/sound/obj/hit_ball.mp3").play();
            AnQuanScreen.this.g1(this.f60845a, this.f60846b, new a());
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f60851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f60852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f60853c;

        public g(j jVar, int i10, List list) {
            this.f60851a = jVar;
            this.f60852b = i10;
            this.f60853c = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            AnQuanScreen.this.f60829w[this.f60851a.b(this.f60852b)].F((Actor) this.f60853c.get(this.f60852b));
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f60855a;

        public h(j jVar) {
            this.f60855a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AnQuanScreen.this.q1(this.f60855a);
        }
    }

    public class i implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnQuanScreen.this.q0();
                AnQuanScreen.this.p1();
            }
        }

        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = AnQuanScreen.this.f60830x.f60866h > AnQuanScreen.this.f60831y.f60866h ? 1 : 0;
            if (AnQuanScreen.this.f60830x.f60866h < AnQuanScreen.this.f60831y.f60866h) {
                i10 = 2;
            }
            AnQuanScreen.this.z0();
            new s7.a(AnQuanScreen.this.f60783b.i(), AnQuanScreen.this.f60783b.h(), AnQuanScreen.this.f60782a, i10, new a()).show(AnQuanScreen.this.f60784c);
        }
    }

    public class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f60860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Image f60861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f60862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Label f60863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<Actor> f60864f = new ArrayList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final List<Actor> f60865g = new ArrayList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f60866h;

        public class a extends TemporalAction {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f60868a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f60869b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f10, int i10, int i11) {
                super(f10);
                this.f60868a = i10;
                this.f60869b = i11;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
            public void update(float f10) {
                j jVar = j.this;
                int i10 = this.f60868a;
                jVar.f(i10 + Math.round((this.f60869b - i10) * f10));
            }
        }

        public j(int i10, boolean z10) {
            this.f60859a = i10;
            this.f60860b = z10;
            float f10 = i10 == 1 ? 1.0f : -1.0f;
            this.f60862d = f10;
            float[] fArr = i10 == 1 ? AnQuanScreen.F : AnQuanScreen.G;
            Image image = new Image(q7.d.i().p("games/anquan/atlas0/cover.png"));
            image.setPosition(fArr[0], fArr[1]);
            Touchable touchable = Touchable.disabled;
            image.setTouchable(touchable);
            AnQuanScreen.this.f60828v.addActor(image);
            Label label = new Label("0", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
            this.f60863e = label;
            label.setTouchable(touchable);
            AnQuanScreen.this.f60828v.addActor(label);
            f(0);
            Image image2 = new Image(q7.d.i().p("games/anquan/atlas0/hand/f04.png"));
            this.f60861c = image2;
            image2.setOrigin(1);
            image2.setScale(f10, 1.0f);
            image2.setVisible(false);
            image2.setTouchable(touchable);
            AnQuanScreen.this.f60828v.addActor(image2);
        }

        public int b(int i10) {
            return this.f60859a == 1 ? i10 : i10 + 6;
        }

        public void c() {
            for (int i10 = 0; i10 < 5; i10++) {
                AnQuanScreen.this.f60829w[b(i10)].G(this.f60865g);
            }
            h();
        }

        public void d() {
            this.f60864f.clear();
            this.f60865g.clear();
            this.f60866h = 0;
            f(0);
            this.f60861c.setVisible(false);
        }

        public void e(String str) {
            this.f60861c.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/anquan/atlas0/hand/" + str + ".png")));
        }

        public final void f(int i10) {
            float[] fArr = this.f60859a == 1 ? AnQuanScreen.F : AnQuanScreen.G;
            this.f60863e.setText(String.valueOf(i10));
            this.f60863e.pack();
            this.f60863e.setPosition(fArr[0] + 126.0f, fArr[1] + 67.5f, 1);
        }

        public void g(boolean z10) {
            this.f60861c.setVisible(z10);
            if (z10) {
                this.f60861c.toFront();
                e("f02");
            }
        }

        public void h() {
            int i10 = this.f60866h;
            this.f60866h = 0;
            for (int i11 = 0; i11 < this.f60865g.size(); i11++) {
                this.f60866h += "x".equals(this.f60865g.get(i11).getName()) ? 10 : 1;
            }
            int i12 = this.f60866h;
            this.f60863e.clearActions();
            this.f60863e.addAction(new a(0.6f, i10, i12));
        }
    }

    public AnQuanScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f60829w = new com.mygdx.screen.anquan.a[12];
    }

    private void c1() {
        for (int i10 = 0; i10 < 5; i10++) {
            com.mygdx.screen.anquan.a[] aVarArr = this.f60829w;
            float[] fArr = B[i10];
            aVarArr[i10] = k1(false, false, fArr[0], fArr[1]);
            float[] fArr2 = C[i10];
            this.f60829w[i10 + 6] = k1(false, true, fArr2[0], fArr2[1]);
        }
        com.mygdx.screen.anquan.a[] aVarArr2 = this.f60829w;
        float[] fArr3 = D;
        aVarArr2[5] = k1(true, false, fArr3[0], fArr3[1]);
        com.mygdx.screen.anquan.a[] aVarArr3 = this.f60829w;
        float[] fArr4 = E;
        aVarArr3[11] = k1(true, true, fArr4[0], fArr4[1]);
        this.f60830x.f60861c.toFront();
        this.f60831y.f60861c.toFront();
    }

    private void m1() {
        this.f60832z.f60861c.setVisible(false);
        this.f60828v.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(new c())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p1() {
        this.A++;
        int i10 = 0;
        while (true) {
            com.mygdx.screen.anquan.a[] aVarArr = this.f60829w;
            if (i10 >= aVarArr.length) {
                break;
            }
            aVarArr[i10].reset();
            i10++;
        }
        this.f60830x.d();
        this.f60831y.d();
        this.f60828v.setTouchable(Touchable.enabled);
        q1(this.A % 2 == 0 ? this.f60831y : this.f60830x);
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void b1(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            int iIntValue = list.get(i10).intValue();
            arrayList.add(new int[]{iIntValue, -1, new s7.b(this.f60829w).d(iIntValue, -1)});
            arrayList.add(new int[]{iIntValue, 1, new s7.b(this.f60829w).d(iIntValue, 1)});
        }
        for (int i11 = 1; i11 < arrayList.size(); i11++) {
            int[] iArr = (int[]) arrayList.get(i11);
            int i12 = i11 - 1;
            while (i12 >= 0 && ((int[]) arrayList.get(i12))[2] < iArr[2]) {
                arrayList.set(i12 + 1, (int[]) arrayList.get(i12));
                i12--;
            }
            arrayList.set(i12 + 1, iArr);
        }
        int[] iArr2 = (int[]) arrayList.get(com.badlogic.gdx.math.f.u(0, Math.min(3, arrayList.size()) - 1));
        o1(this.f60832z, iArr2[0], iArr2[1]);
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final void d1(j jVar, int i10, int i11) {
        int iL1 = l1(i10, i11);
        if (this.f60829w[i10].N() > 0 || this.f60829w[iL1].I()) {
            m1();
        } else {
            jVar.e("f02");
            g1(jVar, i10, new f(jVar, iL1, i11));
        }
    }

    public final void e1() {
        this.f60828v.setTouchable(Touchable.disabled);
        this.f60830x.c();
        this.f60831y.c();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new i())));
    }

    public final void f1(j jVar, int i10, Runnable runnable) {
        com.mygdx.screen.anquan.a aVar = this.f60829w[i10];
        jVar.f60861c.clearActions();
        jVar.f60861c.addAction(Actions.sequence(Actions.moveToAligned(aVar.getX() + 100.0f, aVar.getY() + 140.0f, 1, 0.4f, com.badlogic.gdx.math.d.f33351e), Actions.run(runnable)));
    }

    public final void g1(j jVar, int i10, Runnable runnable) {
        com.mygdx.screen.anquan.a aVar = this.f60829w[i10];
        jVar.g(true);
        jVar.f60861c.clearActions();
        jVar.f60861c.setScale(0.0f);
        Image image = jVar.f60861c;
        float f10 = jVar.f60862d;
        image.addAction(Actions.sequence(Actions.parallel(Actions.scaleTo(f10, f10, 0.4f, com.badlogic.gdx.math.d.O), Actions.moveToAligned(aVar.getX() + 100.0f, aVar.getY() + 140.0f, 1, 0.4f, com.badlogic.gdx.math.d.f33351e)), Actions.run(runnable)));
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        p1();
    }

    public final void h1() {
        int i10 = 0;
        while (true) {
            com.mygdx.screen.anquan.a[] aVarArr = this.f60829w;
            if (i10 >= aVarArr.length) {
                return;
            }
            aVarArr[i10].M(false);
            this.f60829w[i10].L(false);
            i10++;
        }
    }

    public final int i1(com.mygdx.screen.anquan.a aVar) {
        int i10 = 0;
        while (true) {
            com.mygdx.screen.anquan.a[] aVarArr = this.f60829w;
            if (i10 >= aVarArr.length) {
                return -1;
            }
            if (aVarArr[i10] == aVar) {
                return i10;
            }
            i10++;
        }
    }

    public final void j1(j jVar, int i10, int i11) {
        if (jVar.f60864f.isEmpty()) {
            o1(jVar, l1(i10, i11), i11);
            return;
        }
        Actor actorRemove = jVar.f60864f.remove(0);
        int iL1 = l1(i10, i11);
        f1(jVar, iL1, new e(iL1, actorRemove, jVar, i11));
    }

    public final com.mygdx.screen.anquan.a k1(boolean z10, boolean z11, float f10, float f11) {
        com.mygdx.screen.anquan.a aVar = new com.mygdx.screen.anquan.a(z10, z11, f10, f11, new a(), new b());
        this.f60828v.addActor(aVar);
        return aVar;
    }

    public final int l1(int i10, int i11) {
        int length;
        int length2;
        if (i11 == 1) {
            length = i10 + 1;
            length2 = this.f60829w.length;
        } else {
            com.mygdx.screen.anquan.a[] aVarArr = this.f60829w;
            length = (i10 + aVarArr.length) - 1;
            length2 = aVarArr.length;
        }
        return length % length2;
    }

    public final void n1(j jVar) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jVar.f60865g.size(); i10++) {
            Actor actor = jVar.f60865g.get(i10);
            if (!"x".equals(actor.getName())) {
                arrayList.add(actor);
            }
        }
        if (arrayList.size() < 5) {
            m1();
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(0, 5));
        jVar.f60865g.removeAll(arrayList2);
        jVar.h();
        for (int i11 = 0; i11 < 5; i11++) {
            this.f60828v.addAction(Actions.sequence(Actions.delay(i11 * 0.2f), Actions.run(new g(jVar, i11, arrayList2))));
        }
        this.f60828v.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new h(jVar))));
    }

    public final void o1(j jVar, int i10, int i11) {
        com.mygdx.screen.anquan.a aVar = this.f60829w[i10];
        if (aVar.f60873a) {
            q7.d.i().s("menu/sound/obj/wrong.mp3").play();
            m1();
        } else if (aVar.I()) {
            d1(jVar, i10, i11);
        } else {
            jVar.g(true);
            f1(jVar, i10, new d(jVar, i10, i11));
        }
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "anquan", 5).show(this.f60784c);
    }

    public final void q1(j jVar) {
        this.f60832z = jVar;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 5; i10++) {
            int iB = jVar.b(i10);
            if (this.f60829w[iB].N() > 0) {
                arrayList.add(Integer.valueOf(iB));
            }
        }
        if (arrayList.isEmpty()) {
            n1(jVar);
        } else {
            if (jVar.f60860b) {
                b1(arrayList);
                return;
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f60829w[arrayList.get(i11).intValue()].M(true);
            }
        }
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
        this.f60828v = group;
        group.setSize(1920.0f, 1080.0f);
        this.f60828v.setOrigin(0.0f, 0.0f);
        this.f60828v.setRotation(-90.0f);
        this.f60828v.setPosition((fI / 2.0f) - 540.0f, (fH / 2.0f) + 960.0f);
        this.f60784c.addActor(this.f60828v);
        Image image = new Image(q7.d.i().p("games/anquan/texture/board.jpg"));
        image.setPosition(960.0f, 540.0f, 1);
        image.setTouchable(Touchable.disabled);
        this.f60828v.addActor(image);
        this.f60830x = new j(1, false);
        this.f60831y = new j(2, "bot".equals(Y()));
        c1();
    }
}
