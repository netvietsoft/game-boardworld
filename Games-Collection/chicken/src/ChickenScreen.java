package com.mygdx.screen.chicken;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.TurnGameScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class ChickenScreen extends TurnGameScreen {
    public static final float[][] F = {new float[]{-390.0f, 0.0f}, new float[]{-130.0f, 0.0f}, new float[]{130.0f, 0.0f}, new float[]{390.0f, 0.0f}, new float[]{-260.0f, -250.0f}, new float[]{0.0f, -250.0f}, new float[]{260.0f, -250.0f}, new float[]{-130.0f, -500.0f}, new float[]{130.0f, -500.0f}, new float[]{0.0f, -750.0f}, new float[]{0.0f, 250.0f}, new float[]{-260.0f, 250.0f}, new float[]{260.0f, 250.0f}, new float[]{-130.0f, 500.0f}, new float[]{130.0f, 500.0f}, new float[]{0.0f, 750.0f}};
    public static final float[] G = {442.0f, 316.0f, 446.0f, 577.0f, 708.0f, 52.0f, 315.0f, 837.0f, 705.0f, 445.0f, 185.0f, 317.0f, 579.0f, 448.0f};
    public static final float[] H = {686.0f, 435.0f, 180.0f, 432.0f, 682.0f, 932.0f, 932.0f, 930.0f, 1180.0f, 1178.0f, 1183.0f, 1432.0f, 1431.0f, 1682.0f};
    public final x7.a[] A;
    public final List<Actor> B;
    public final List<x7.a> C;
    public final int[] D;
    public boolean E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61079y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final List<Actor> f61080z;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x7.a f61081a;

        public a(x7.a aVar) {
            this.f61081a = aVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            ChickenScreen.this.b1(this.f61081a);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x7.a f61083a;

        public b(x7.a aVar) {
            this.f61083a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChickenScreen.this.Z0(this.f61083a);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x7.a f61085a;

        public c(x7.a aVar) {
            this.f61085a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChickenScreen.this.Y0(this.f61085a);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChickenScreen.this.K0();
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61088a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ChickenScreen.this.q0();
                ChickenScreen.this.d1();
            }
        }

        public e(int i10) {
            this.f61088a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChickenScreen.this.D0(this.f61088a, "games/chicken/atlas0/player" + this.f61088a + ".png", 1.0f, new a());
        }
    }

    public ChickenScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61080z = new ArrayList();
        this.A = new x7.a[14];
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.D = new int[2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d1() {
        this.E = false;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        this.f60777v.F(0);
        this.f60778w.F(0);
        this.f60777v.G(false);
        this.f60778w.G(false);
        this.B.clear();
        this.B.addAll(this.f61080z);
        Collections.shuffle(this.B);
        ArrayList arrayList = new ArrayList();
        for (x7.a aVar : this.A) {
            arrayList.add(aVar);
        }
        Collections.shuffle(arrayList);
        this.C.clear();
        int i10 = 0;
        while (i10 < arrayList.size()) {
            x7.a aVar2 = (x7.a) arrayList.get(i10);
            List<Actor> list = this.B;
            aVar2.M(list.remove(list.size() - 1));
            int i11 = i10 >= arrayList.size() - 5 ? 1 : i10 >= arrayList.size() + (-8) ? 2 : 0;
            aVar2.J(i11);
            aVar2.I(0.2f, null);
            if (i11 > 0) {
                this.C.add(aVar2);
            }
            i10++;
        }
        N0();
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void F0() {
    }

    @Override // com.mygdx.screen.TurnGameScreen
    public void M0(boolean z10) {
        for (x7.a aVar : this.A) {
            aVar.L(z10);
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void V0() {
        Group group = new Group();
        group.setSize(1000.0f, 1900.0f);
        group.setTransform(false);
        group.setTouchable(Touchable.disabled);
        this.f61079y.addActor(group);
        for (float[] fArr : F) {
            Image image = new Image(q7.d.i().p("games/chicken/atlas0/nest.png"));
            image.setSize(187.0f, 90.0f);
            image.setPosition(fArr[0] + 500.0f, fArr[1] + 950.0f, 1);
            group.addActor(image);
            this.f61080z.add(image);
        }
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
    public final void W0() {
        Group group = new Group();
        group.setSize(1000.0f, 1900.0f);
        group.setTransform(false);
        this.f61079y.addActor(group);
        for (int i10 = 0; i10 < 14; i10++) {
            x7.a aVar = new x7.a("games/chicken/atlas0/");
            aVar.setPosition(G[i10], H[i10]);
            aVar.addListener(new a(aVar));
            group.addActor(aVar);
            this.A[i10] = aVar;
        }
    }

    public final void X0() {
        o7.d dVar = new o7.d(1, "games/chicken/atlas0/player1.png", 1.0f, f9.c.b("player") + " 1");
        this.f60777v = dVar;
        dVar.setOrigin(dVar.getWidth() / 2.0f, 0.0f);
        this.f60777v.setScale(0.8f);
        this.f60777v.setPosition(0.0f, 30.0f, 12);
        this.f61079y.addActor(this.f60777v);
        o7.d dVar2 = new o7.d(2, "games/chicken/atlas0/player2.png", 1.0f, f9.c.b("player") + " 2");
        this.f60778w = dVar2;
        dVar2.setOrigin(dVar2.getWidth() / 2.0f, 0.0f);
        this.f60778w.setScale(0.8f);
        this.f60778w.setPosition(1000.0f, 30.0f, 20);
        this.f61079y.addActor(this.f60778w);
    }

    public final void Y0(x7.a aVar) {
        aVar.o();
        this.C.remove(aVar);
        if (this.C.isEmpty()) {
            a1();
        } else {
            c1(aVar);
        }
    }

    public final void Z0(x7.a aVar) {
        int iF = aVar.F();
        if (iF <= 0) {
            return;
        }
        int[] iArr = this.D;
        int i10 = this.f60779x;
        iArr[i10] = iArr[i10] + iF;
        G0().F(this.D[this.f60779x]);
        aVar.N();
    }

    public final void a1() {
        if (this.E) {
            return;
        }
        this.E = true;
        M0(false);
        G0().G(false);
        int[] iArr = this.D;
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new e(iArr[0] <= iArr[1] ? 2 : 1))));
    }

    public final void b1(x7.a aVar) {
        M0(false);
        aVar.toFront();
        aVar.H(new b(aVar), new c(aVar));
    }

    public final void c1(x7.a aVar) {
        this.B.add(0, aVar.G());
        List<Actor> list = this.B;
        aVar.M(list.remove(list.size() - 1));
        aVar.I(0.4f, new d());
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        d1();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "chicken", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61079y = group;
        group.setSize(1000.0f, 1900.0f);
        this.f61079y.setTransform(false);
        this.f61079y.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.f60784c.addActor(this.f61079y);
        V0();
        W0();
        X0();
    }
}
