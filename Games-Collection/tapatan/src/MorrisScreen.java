package com.mygdx.screen.tapatan;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.TurnGameScreen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MorrisScreen extends TurnGameScreen {
    public float A;
    public com.mygdx.screen.tapatan.a B;
    public g C;
    public float D;
    public float E;
    public final List<Image> F;
    public final List<List<h>> G;
    public h H;
    public boolean I;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f62237y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f62238z;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62239a;

        public a(int i10) {
            this.f62239a = i10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            MorrisScreen.this.j1(this.f62239a);
        }
    }

    public class b extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f62241a;

        public b(h hVar) {
            this.f62241a = hVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            MorrisScreen.this.i1(this.f62241a);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MorrisScreen.this.F0();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MorrisScreen.this.h1();
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f62245a;

        public e(h hVar) {
            this.f62245a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f62245a.f62259d.setVisible(true);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62247a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MorrisScreen.this.q0();
                MorrisScreen.this.q1();
            }
        }

        public f(int i10) {
            this.f62247a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = this.f62247a;
            MorrisScreen.this.D0(this.f62247a, i10 == 0 ? null : MorrisScreen.this.Y0(i10), 0.6f, new a());
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f62250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f62251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f62252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[][] f62253d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[][] f62254e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[][] f62255f;

        public g(String str, float f10, float f11, float[][] fArr, int[][] iArr, int[][] iArr2) {
            this.f62250a = str;
            this.f62251b = f10;
            this.f62252c = f11;
            this.f62253d = fArr;
            this.f62254e = iArr;
            this.f62255f = iArr2;
        }
    }

    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Group f62258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Image f62259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f62260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f62261f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f62262g = -1;

        public h(int i10, int i11, Group group, Image image) {
            this.f62256a = i10;
            this.f62257b = i11;
            this.f62258c = group;
            this.f62259d = image;
        }
    }

    public MorrisScreen(com.mygdx.b bVar) {
        super(bVar);
        this.F = new ArrayList();
        this.G = new ArrayList();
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
    private void V0() {
        for (int i10 = 0; i10 < 2; i10++) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < l1(); i11++) {
                Group group = new Group();
                Image image = new Image(q7.d.i().p(g1()));
                image.setOrigin(1);
                image.addAction(Actions.forever(Actions.rotateBy(360.0f, 1.0f)));
                Image image2 = new Image(q7.d.i().p(Y0(i10 + 1)));
                group.setSize(image2.getWidth(), image2.getHeight());
                group.setOrigin(1);
                image.setPosition(group.getWidth() / 2.0f, group.getHeight() / 2.0f, 1);
                image.setVisible(false);
                Touchable touchable = Touchable.disabled;
                image.setTouchable(touchable);
                image2.setTouchable(touchable);
                group.addActor(image);
                group.addActor(image2);
                h hVar = new h(i10, i11, group, image);
                group.addListener(new b(hVar));
                group.setTouchable(touchable);
                group.setVisible(false);
                this.f62237y.addActor(group);
                arrayList.add(hVar);
            }
            this.G.add(arrayList);
        }
    }

    private void W0() {
        for (int i10 = 0; i10 < this.C.f62253d.length; i10++) {
            Image image = new Image(q7.d.i().p(n1()));
            image.setOrigin(1);
            image.setPosition(o1(i10), p1(i10), 1);
            image.addAction(Actions.forever(Actions.rotateBy(360.0f, 1.0f)));
            image.setVisible(false);
            image.setTouchable(Touchable.disabled);
            image.addListener(new a(i10));
            this.f62237y.addActor(image);
            this.F.add(image);
        }
    }

    private void a1() {
        b1();
        for (int i10 = 0; i10 < 2; i10++) {
            Iterator<h> it = this.G.get(i10).iterator();
            while (it.hasNext()) {
                it.next().f62259d.setVisible(false);
            }
        }
    }

    private void b1() {
        for (Image image : this.F) {
            image.setVisible(false);
            image.setTouchable(Touchable.disabled);
        }
    }

    private void d1(boolean z10) {
        Iterator<h> it = this.G.get(this.f60779x).iterator();
        while (it.hasNext()) {
            it.next().f62258c.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
        }
    }

    private void e1(int i10) {
        q7.d.i().s("menu/sound/obj/completed.mp3").play();
        if (i10 != 0) {
            G0().G(false);
        }
        if (i10 == 1) {
            this.f60777v.o();
        } else if (i10 == 2) {
            this.f60778w.o();
        }
        I0();
        M0(false);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f(i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1() {
        int iH0 = H0();
        int i10 = iH0 == 1 ? 2 : 1;
        if (!s1()) {
            if (this.B.d(i10)) {
                e1(iH0);
                return;
            } else {
                K0();
                return;
            }
        }
        int[] iArrC = this.B.c(iH0);
        if (iArrC == null) {
            if (this.B.d(i10)) {
                e1(0);
                return;
            } else {
                K0();
                return;
            }
        }
        for (int i11 = 0; i11 < iArrC.length; i11++) {
            h hVarK1 = k1(iH0, iArrC[i11]);
            if (hVarK1 != null) {
                hVarK1.f62258c.addAction(Actions.sequence(Actions.delay((i11 * 0.2f) + 0.2f), Actions.run(new e(hVarK1))));
            }
        }
        e1(iH0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1(int i10) {
        h hVar;
        if (this.I && (hVar = this.H) != null && this.B.e(hVar.f62256a, hVar.f62257b, i10)) {
            this.I = false;
            a1();
            Iterator<h> it = this.G.get(this.f60779x).iterator();
            while (it.hasNext()) {
                it.next().f62258c.setTouchable(Touchable.disabled);
            }
            c1(this.H, i10);
        }
    }

    private float o1(int i10) {
        return this.D + this.C.f62253d[i10][0];
    }

    private float p1(int i10) {
        return this.E + this.C.f62253d[i10][1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q1() {
        this.B.g();
        this.H = null;
        a1();
        int i10 = 0;
        while (i10 < 2) {
            for (int i11 = 0; i11 < l1(); i11++) {
                h hVar = this.G.get(i10).get(i11);
                hVar.f62262g = -1;
                hVar.f62259d.setVisible(false);
                hVar.f62258c.setVisible(false);
                float fL1 = (this.f62238z / 2.0f) + ((i11 - ((l1() - 1) / 2.0f)) * 120.0f);
                hVar.f62260e = fL1;
                float f10 = i10 == 0 ? -150.0f : this.A + 150.0f;
                hVar.f62261f = f10;
                hVar.f62258c.setPosition(fL1, f10, 1);
            }
            i10++;
        }
        N0();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
        com.mygdx.screen.tapatan.a.b bVarB = this.B.b(H0());
        if (bVarB == null) {
            h1();
            return;
        }
        h hVarF1 = f1(H0());
        if (hVarF1 == null) {
            hVarF1 = this.G.get(this.f60779x).get(bVarB.f62273a);
        }
        this.I = false;
        c1(hVarF1, bVarB.f62274b);
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        this.I = z10;
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void N0() {
        G0().G(true);
        boolean z10 = J0() && this.f60779x == 1;
        this.H = null;
        a1();
        h hVarF1 = f1(H0());
        if (hVarF1 != null) {
            m1(hVarF1, !z10);
        } else {
            d1(!z10);
        }
        this.I = !z10;
        if (z10) {
            this.f62237y.addAction(Actions.sequence(Actions.delay(E0()), Actions.run(new c())));
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public abstract String U0();

    public final void X0() {
        Group group = this.f62237y;
        if (group == null) {
            return;
        }
        group.setPosition(this.f60783b.i() / 2.0f, (this.f60783b.h() / 2.0f) + 50.0f, 1);
    }

    public abstract String Y0(int i10);

    public abstract void Z0();

    @Override // com.mygdx.screen.a, d3.l
    public void b(int i10, int i11) {
        super.b(i10, i11);
        X0();
    }

    public final void c1(h hVar, int i10) {
        q7.d.i().s("menu/sound/obj/drop_ball.mp3").play();
        this.B.j(hVar.f62256a, hVar.f62257b, i10);
        hVar.f62262g = i10;
        hVar.f62259d.setVisible(false);
        hVar.f62258c.setVisible(true);
        hVar.f62258c.toFront();
        hVar.f62258c.clearActions();
        hVar.f62258c.addAction(Actions.sequence(Actions.moveToAligned(o1(i10), p1(i10) - 20.0f, 1, 0.4f, com.badlogic.gdx.math.d.f33351e), Actions.run(new d())));
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final h f1(int i10) {
        for (h hVar : this.G.get(i10 - 1)) {
            if (hVar.f62262g < 0) {
                return hVar;
            }
        }
        return null;
    }

    public abstract String g1();

    public final void i1(h hVar) {
        if (this.I && hVar.f62256a == this.f60779x && f1(H0()) == null) {
            m1(hVar, true);
        }
    }

    public final h k1(int i10, int i11) {
        for (h hVar : this.G.get(i10 - 1)) {
            if (hVar.f62262g == i11) {
                return hVar;
            }
        }
        return null;
    }

    public abstract int l1();

    public final void m1(h hVar, boolean z10) {
        h hVar2 = this.H;
        if (hVar2 != null) {
            hVar2.f62259d.setVisible(false);
        }
        this.H = hVar;
        hVar.f62259d.setVisible(true);
        hVar.f62258c.toFront();
        b1();
        if (z10) {
            Iterator<Integer> it = this.B.k(hVar.f62256a, hVar.f62257b).iterator();
            while (it.hasNext()) {
                Image image = this.F.get(it.next().intValue());
                image.setVisible(true);
                image.setTouchable(Touchable.enabled);
            }
        }
    }

    public abstract String n1();

    public void r1(g gVar) {
        this.C = gVar;
        String str = gVar.f62250a;
        float f10 = str == null ? this.f62238z : gVar.f62251b;
        float f11 = str == null ? this.A : gVar.f62252c;
        this.D = (this.f62238z - f10) / 2.0f;
        this.E = (this.A - f11) / 2.0f;
        if (str != null) {
            Image image = new Image(q7.d.i().p(gVar.f62250a));
            image.setPosition(this.f62238z / 2.0f, this.A / 2.0f, 1);
            image.setTouchable(Touchable.disabled);
            this.f62237y.addActor(image);
        }
        this.B = new com.mygdx.screen.tapatan.a(gVar.f62253d.length, l1(), gVar.f62254e, gVar.f62255f);
        W0();
        V0();
        q1();
    }

    public abstract boolean s1();

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        n nVarP = q7.d.i().p(U0());
        this.f62238z = nVarP.c();
        this.A = nVarP.b();
        Group group = new Group();
        this.f62237y = group;
        group.setSize(this.f62238z, this.A);
        this.f62237y.setTransform(false);
        X0();
        this.f60784c.addActor(this.f62237y);
        this.f62237y.addActor(new Image(nVarP));
        o7.d dVar = new o7.d(1, Y0(1), 0.8f, f9.c.b("player") + " 1");
        this.f60777v = dVar;
        dVar.setPosition(this.f62238z, -300.0f, 20);
        this.f62237y.addActor(this.f60777v);
        o7.d dVar2 = new o7.d(2, Y0(2), 0.8f, L0());
        this.f60778w = dVar2;
        dVar2.setPosition(this.f62238z, this.A + 50.0f, 20);
        this.f62237y.addActor(this.f60778w);
        Z0();
    }
}
