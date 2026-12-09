package com.mygdx.screen.monopoly;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MonopolyScreen f61582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k8.f f61584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Image f61585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f61586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f61587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61588g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f61590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f61591j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f61592k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f61594m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f61595n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f61596o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f61597p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f61598q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f61589h = TTAdConstant.STYLE_SIZE_RADIO_3_2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> f61593l = new com.badlogic.gdx.utils.b<>();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.v();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.D(-10);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f61601a;

        public c(boolean z10) {
            this.f61601a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            q7.d.i().s("menu/sound/obj/hit_ball.mp3").play();
            if (this.f61601a) {
                q7.d.i().s("menu/sound/obj/completed.mp3").play();
                e.this.f(200);
                e.this.f61582a.V1();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.y();
        }
    }

    /* JADX INFO: renamed from: com.mygdx.screen.monopoly.e$e, reason: collision with other inner class name */
    public class RunnableC1480e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61604a;

        public RunnableC1480e(int i10) {
            this.f61604a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.f61585d.addAction(eVar.k(this.f61604a));
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61606a;

        public f(int i10) {
            this.f61606a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.f61585d.addAction(eVar.j(this.f61606a));
        }
    }

    public class g implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.y();
            }
        }

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.f61585d.addAction(Actions.sequence(eVar.x(10, 1.0f), Actions.run(new a())));
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61610a;

        public h(int i10) {
            this.f61610a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f(this.f61610a);
            e.this.o();
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.f61592k++;
            eVar.o();
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.v();
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.D(50);
        }
    }

    public e(MonopolyScreen monopolyScreen, int i10, k8.f fVar, Image image, float f10, float f11) {
        this.f61582a = monopolyScreen;
        this.f61583b = i10;
        this.f61584c = fVar;
        this.f61585d = image;
        this.f61586e = f10;
        this.f61587f = f11;
        image.setVisible(true);
        fVar.setVisible(true);
    }

    public int A(com.mygdx.screen.monopoly.f fVar) {
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVarJ1 = this.f61582a.j1(com.mygdx.screen.monopoly.d.a(fVar.f61616b.f61575a));
        if (bVarJ1 == null) {
            return -1;
        }
        int iMax = 0;
        for (int i10 = 0; i10 < bVarJ1.f33589b; i10++) {
            if (bVarJ1.get(i10).f61618d != this.f61583b) {
                return -1;
            }
            iMax = Math.max(bVarJ1.get(i10).f61619e, iMax);
        }
        return iMax;
    }

    public void B() {
        this.f61584c.H(false);
    }

    public final Action C() {
        return Actions.run(new i());
    }

    public final void D(int i10) {
        com.badlogic.gdx.utils.b<e> bVarA1 = this.f61582a.A1();
        int i11 = 0;
        for (int i12 = 0; i12 < bVarA1.f33589b; i12++) {
            e eVar = bVarA1.get(i12);
            if (!eVar.f61595n && eVar != this) {
                eVar.f(i10);
                i11 -= i10;
            }
        }
        f(i11);
        o();
    }

    public final void E(com.mygdx.screen.monopoly.f fVar, e eVar) {
        if (fVar.f61620f) {
            o();
        } else {
            this.f61582a.S1(this, eVar, fVar);
        }
        this.f61597p = false;
    }

    public void F(com.mygdx.screen.monopoly.f fVar) {
        if (fVar.f61616b.f61575a.equals(FirebaseAnalytics.Param.TAX)) {
            this.f61582a.T1(this, fVar.f61616b.f61576b);
            return;
        }
        int i10 = fVar.f61618d;
        if (i10 == 0) {
            I(fVar);
        } else if (i10 != this.f61583b) {
            E(fVar, this.f61582a.z1(i10));
        } else {
            o();
        }
    }

    public void G() {
        this.f61582a.G1(true);
    }

    public void H() {
        int i10;
        boolean zS1 = this.f61582a.s1();
        int i11 = zS1 ? this.f61591j + 1 : 0;
        this.f61591j = i11;
        if (i11 >= 3) {
            v();
            return;
        }
        boolean z10 = this.f61594m;
        if (z10 && !zS1 && (i10 = this.f61590i) < 2) {
            this.f61590i = i10 + 1;
            o();
            return;
        }
        this.f61598q = z10;
        this.f61594m = false;
        this.f61590i = 0;
        int iQ1 = this.f61582a.q1();
        this.f61585d.addAction(z(iQ1));
        this.f61588g = (this.f61588g + iQ1) % 40;
    }

    public void I(com.mygdx.screen.monopoly.f fVar) {
        if (this.f61589h > fVar.f61616b.f61576b) {
            this.f61582a.W1(fVar);
        } else {
            this.f61582a.I1(fVar);
        }
    }

    public int J() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar = this.f61593l;
            if (i10 >= bVar.f33589b) {
                return i11;
            }
            if (bVar.get(i10).f61616b.f61575a.equals("station")) {
                i11++;
            }
            i10++;
        }
    }

    public final Action K(int i10) {
        return Actions.run(new h(i10));
    }

    public com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> L() {
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar = new com.badlogic.gdx.utils.b<>();
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar2 = this.f61593l;
            if (i10 >= bVar2.f33589b) {
                return bVar;
            }
            com.mygdx.screen.monopoly.f fVar = bVar2.get(i10);
            if (A(fVar) == 0 || m(fVar) < 1.0f) {
                bVar.a(fVar);
            }
            i10++;
        }
    }

    public void M() {
        if (this.f61582a.t1()) {
            return;
        }
        this.f61584c.H(true);
        this.f61582a.E1(true);
        this.f61582a.F1(this);
        if (this.f61589h < 0) {
            this.f61582a.R1(this);
            return;
        }
        G();
        if (this.f61594m) {
            this.f61582a.P1(this);
        }
    }

    public void f(int i10) {
        if (i10 == 0) {
            return;
        }
        int i11 = this.f61589h + i10;
        this.f61589h = i11;
        this.f61584c.G(i11);
    }

    public void g(com.mygdx.screen.monopoly.f fVar) {
        this.f61593l.a(fVar);
        fVar.M(this.f61583b);
    }

    public void h(com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar) {
        for (int i10 = 0; i10 < bVar.f33589b; i10++) {
            g(bVar.get(i10));
        }
    }

    public void i(com.mygdx.screen.monopoly.f fVar, int i10) {
        f(-i10);
        g(fVar);
    }

    public final Action j(int i10) {
        if (i10 == 1) {
            return s(39);
        }
        if (i10 == 2) {
            return s(0);
        }
        if (i10 == 3) {
            return s(24);
        }
        if (i10 == 4) {
            return s(11);
        }
        if (i10 == 5 || i10 == 6) {
            return t();
        }
        if (i10 == 7) {
            return u();
        }
        if (i10 == 8) {
            return K(50);
        }
        if (i10 == 9) {
            return C();
        }
        if (i10 == 10) {
            return r(-3);
        }
        if (i10 == 11) {
            return Actions.run(new j());
        }
        if (i10 == 12) {
            return K(-p(25, 100));
        }
        if (i10 == 13) {
            return K(-15);
        }
        if (i10 == 14) {
            return s(5);
        }
        return i10 == 15 ? Actions.run(new k()) : K(150);
    }

    public final Action k(int i10) {
        if (i10 == 1) {
            return s(0);
        }
        if (i10 == 2) {
            return K(200);
        }
        if (i10 == 3) {
            return K(-50);
        }
        if (i10 == 4) {
            return K(50);
        }
        if (i10 == 5) {
            return C();
        }
        if (i10 == 6) {
            return Actions.run(new a());
        }
        if (i10 == 7) {
            return K(100);
        }
        if (i10 == 8) {
            return K(20);
        }
        if (i10 == 9) {
            return Actions.run(new b());
        }
        if (i10 == 10) {
            return K(100);
        }
        if (i10 == 11) {
            return K(-100);
        }
        if (i10 == 12) {
            return K(-50);
        }
        if (i10 == 13) {
            return K(25);
        }
        if (i10 == 14) {
            return K(-p(40, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE));
        }
        return i10 == 15 ? K(10) : K(100);
    }

    public int l(com.mygdx.screen.monopoly.f fVar) {
        String strA = com.mygdx.screen.monopoly.d.a(fVar.f61616b.f61575a);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar = this.f61593l;
            if (i10 >= bVar.f33589b) {
                return i11;
            }
            if (strA != null && strA.equals(com.mygdx.screen.monopoly.d.a(bVar.get(i10).f61616b.f61575a))) {
                i11++;
            }
            i10++;
        }
    }

    public float m(com.mygdx.screen.monopoly.f fVar) {
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVarJ1 = this.f61582a.j1(com.mygdx.screen.monopoly.d.a(fVar.f61616b.f61575a));
        return bVarJ1 == null ? 0.0f : (l(fVar) * 1.0f) / bVarJ1.f33589b;
    }

    public void n() {
        q7.d.i().s("menu/sound/obj/wrong.mp3").play();
        this.f61595n = true;
        this.f61584c.F();
        this.f61582a.y1(this);
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar = this.f61593l;
            if (i10 >= bVar.f33589b) {
                bVar.clear();
                this.f61585d.setVisible(false);
                this.f61582a.x1();
                return;
            }
            bVar.get(i10).reset();
            i10++;
        }
    }

    public void o() {
        this.f61582a.E1(true);
        if (!this.f61582a.s1() || this.f61594m || this.f61598q) {
            this.f61582a.N1();
        } else {
            M();
        }
    }

    public int p(int i10, int i11) {
        int i12 = 0;
        int i13 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar = this.f61593l;
            if (i12 >= bVar.f33589b) {
                return i13;
            }
            int i14 = bVar.get(i12).f61619e;
            if (i14 > 0) {
                i13 += i14 == 5 ? i11 : i14 * i10;
            }
            i12++;
        }
    }

    public int q() {
        int i10 = this.f61589h;
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar = this.f61593l;
            if (i11 >= bVar.f33589b) {
                return i10;
            }
            com.mygdx.screen.monopoly.f fVar = bVar.get(i11);
            if (!fVar.f61620f) {
                com.mygdx.screen.monopoly.d.a aVar = fVar.f61616b;
                i10 = i10 + aVar.f61578d + (fVar.f61619e * aVar.f61577c);
            }
            i11++;
        }
    }

    public final Action r(int i10) {
        Action actionZ = z(i10);
        this.f61588g = (((this.f61588g + i10) % 40) + 40) % 40;
        return actionZ;
    }

    public final Action s(int i10) {
        int i11 = this.f61588g;
        if (i10 < i11) {
            i10 += 40;
        }
        int i12 = i10 - i11;
        Action actionZ = z(i12);
        this.f61588g = (this.f61588g + i12) % 40;
        return actionZ;
    }

    public final Action t() {
        this.f61597p = true;
        int i10 = this.f61588g;
        if (i10 >= 35) {
            return s(5);
        }
        if (i10 >= 25) {
            return s(35);
        }
        if (i10 >= 15) {
            return s(25);
        }
        return i10 >= 5 ? s(15) : s(5);
    }

    public final Action u() {
        int i10 = this.f61588g;
        if (i10 >= 28) {
            return s(12);
        }
        return i10 >= 12 ? s(28) : s(12);
    }

    public void v() {
        this.f61591j = 0;
        this.f61594m = true;
        this.f61588g = 10;
        this.f61582a.O1(this.f61583b, new g());
    }

    public boolean w() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar = this.f61593l;
            if (i10 >= bVar.f33589b) {
                break;
            }
            String str = bVar.get(i10).f61616b.f61575a;
            if (str.equals("electric") || str.equals("water")) {
                i11++;
            }
            i10++;
        }
        return i11 >= 2;
    }

    public final Action x(int i10, float f10) {
        com.mygdx.screen.monopoly.f fVarA2 = this.f61582a.a2(i10);
        return Actions.sequence(Actions.moveToAligned(fVarA2.I() + (this.f61586e / 2.0f), (fVarA2.J() + this.f61587f) - 20.0f, 4, f10, com.badlogic.gdx.math.d.f33351e), Actions.run(new c(i10 == 0)));
    }

    public final void y() {
        com.mygdx.screen.monopoly.f fVarA2 = this.f61582a.a2(this.f61588g);
        com.mygdx.screen.monopoly.d.a aVar = fVarA2.f61616b;
        if (aVar.f61576b > 0) {
            F(fVarA2);
        }
        String str = aVar.f61575a;
        str.getClass();
        switch (str) {
            case "chance":
                int iV1 = this.f61582a.v1();
                this.f61582a.M1("mono_chance" + iV1, false, new f(iV1));
                break;
            case "chest":
                int iW1 = this.f61582a.w1();
                this.f61582a.M1("mono_chest" + iW1, true, new RunnableC1480e(iW1));
                break;
            case "go_jail":
                v();
                break;
            default:
                o();
                break;
        }
    }

    public final Action z(int i10) {
        SequenceAction sequenceActionSequence = Actions.sequence();
        if (i10 >= 0) {
            for (int i11 = 1; i11 <= i10; i11++) {
                sequenceActionSequence.addAction(x((this.f61588g + i11) % 40, 0.2f));
            }
        } else {
            for (int i12 = -1; i12 >= i10; i12--) {
                sequenceActionSequence.addAction(x((((this.f61588g + i12) % 40) + 40) % 40, 0.2f));
            }
        }
        sequenceActionSequence.addAction(Actions.run(new d()));
        return sequenceActionSequence;
    }
}
