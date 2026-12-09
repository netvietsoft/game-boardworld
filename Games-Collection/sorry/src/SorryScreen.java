package com.mygdx.screen.sorry;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.ironsource.Fc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SorryScreen extends BaseGameScreen {
    public int A;
    public int B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f62104v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public com.mygdx.screen.sorry.a f62105w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.mygdx.screen.sorry.b f62106x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final List<g> f62107y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final List<String> f62108z;

    public class a implements com.mygdx.screen.sorry.a.e {
        public a() {
        }

        @Override // com.mygdx.screen.sorry.a.e
        public void a(String str) {
            ((g) SorryScreen.this.f62107y.get(SorryScreen.this.A)).F(str);
        }
    }

    public class b implements com.mygdx.screen.sorry.c.b {
        public b() {
        }

        @Override // com.mygdx.screen.sorry.c.b
        public void a(int i10, int i11) {
            SorryScreen.this.a1(i10, i11);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SorryScreen.this.e1();
            SorryScreen.this.i1();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SorryScreen.this.b1();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SorryScreen.this.e1();
            SorryScreen.this.i1();
        }
    }

    public class f implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SorryScreen.this.q0();
                SorryScreen.this.g1();
            }
        }

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SorryScreen.this.z0();
            new b9.c(SorryScreen.this.f60783b.i(), SorryScreen.this.f60783b.h(), SorryScreen.this.f60782a, new ArrayList(SorryScreen.this.f62108z), new a()).show(SorryScreen.this.f60784c);
        }
    }

    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f62118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f62119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f62120e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b9.e f62121f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f62124i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f62125j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f62126k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f62127l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Runnable f62128m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Runnable f62129n;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final b9.d[] f62122g = new b9.d[4];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int[] f62123h = new int[4];

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final Map<Integer, LinkedHashMap<String, Runnable>> f62130o = new LinkedHashMap();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final List<Object[]> f62131p = new ArrayList();

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Runnable f62133a;

            public a(Runnable runnable) {
                this.f62133a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                q7.d.i().s("menu/sound/obj/hit_ball.mp3").play();
                Runnable runnable = this.f62133a;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62135a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ List f62136b;

            public class a implements com.mygdx.screen.sorry.b.g {
                public a() {
                }

                @Override // com.mygdx.screen.sorry.b.g
                public boolean a(int i10) {
                    b bVar = b.this;
                    return g.this.a(bVar.f62135a, i10, bVar.f62136b);
                }
            }

            /* JADX INFO: renamed from: com.mygdx.screen.sorry.SorryScreen$g$b$b, reason: collision with other inner class name */
            public class C1490b implements com.mygdx.screen.sorry.b.f {
                public C1490b() {
                }

                @Override // com.mygdx.screen.sorry.b.f
                public void a(int i10) {
                    b bVar = b.this;
                    g.this.k(bVar.f62135a, i10, bVar.f62136b);
                }
            }

            public b(int i10, List list) {
                this.f62135a = i10;
                this.f62136b = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                SorryScreen.this.f62106x.O(7, new a(), new C1490b());
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62140a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ List f62141b;

            public c(int i10, List list) {
                this.f62140a = i10;
                this.f62141b = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                g gVar = g.this;
                gVar.f62126k = "0";
                gVar.f62130o.clear();
                int i10 = 7 - this.f62140a;
                if (i10 <= 0) {
                    g.this.D();
                    return;
                }
                for (int i11 = 0; i11 < this.f62141b.size(); i11++) {
                    g.this.B(((Integer) this.f62141b.get(i11)).intValue(), i10);
                }
                Iterator<Integer> it = g.this.f62130o.keySet().iterator();
                while (it.hasNext()) {
                    g.this.f62122g[it.next().intValue()].F();
                }
            }
        }

        public class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ s f62143a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f62144b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f62145c;

            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    d dVar = d.this;
                    g gVar = g.this;
                    gVar.f62126k = "0";
                    int i10 = dVar.f62144b;
                    if (i10 < 0) {
                        gVar.D();
                    } else {
                        gVar.w(i10, dVar.f62145c - gVar.f62123h[i10]);
                    }
                }
            }

            public d(s sVar, int i10, int i11) {
                this.f62143a = sVar;
                this.f62144b = i10;
                this.f62145c = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                g gVar = g.this;
                s sVar = this.f62143a;
                gVar.w(sVar.f62185a, sVar.f62187c - sVar.f62186b);
                g.this.f62129n = new a();
            }
        }

        public class e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62148a;

            public e(int i10) {
                this.f62148a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.y(this.f62148a);
            }
        }

        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                q7.d.i().s("menu/sound/obj/hit_ball.mp3").play();
            }
        }

        /* JADX INFO: renamed from: com.mygdx.screen.sorry.SorryScreen$g$g, reason: collision with other inner class name */
        public class RunnableC1491g implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62151a;

            public RunnableC1491g(int i10) {
                this.f62151a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.f62122g[this.f62151a].o();
            }
        }

        public class h implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62153a;

            public h(int i10) {
                this.f62153a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                g gVar = g.this;
                SorryScreen.this.c1(gVar, b9.b.c(gVar.f62117b, this.f62153a));
            }
        }

        public class i implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62155a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f62156b;

            public i(int i10, int i11) {
                this.f62155a = i10;
                this.f62156b = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                g gVar = g.this;
                int[] iArr = gVar.f62123h;
                int i10 = this.f62155a;
                iArr[i10] = gVar.n(iArr[i10], this.f62156b);
                g.this.j();
            }
        }

        public class j implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SorryScreen f62158a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f62159b;

            public j(SorryScreen sorryScreen, int i10) {
                this.f62158a = sorryScreen;
                this.f62159b = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.K(this.f62159b);
            }
        }

        public class k implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62161a;

            public k(int i10) {
                this.f62161a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.o(this.f62161a);
            }
        }

        public class l implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62163a;

            public l(int i10) {
                this.f62163a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.w(this.f62163a, -1);
            }
        }

        public class m implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62165a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f62166b;

            public m(int i10, int i11) {
                this.f62165a = i10;
                this.f62166b = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.w(this.f62165a, this.f62166b);
            }
        }

        public class n implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62168a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f62169b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ h f62170c;

            public n(int i10, boolean z10, h hVar) {
                this.f62168a = i10;
                this.f62169b = z10;
                this.f62170c = hVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                g gVar = g.this;
                gVar.f62125j = this.f62168a;
                if (this.f62169b) {
                    gVar.N(this.f62170c);
                } else {
                    gVar.M(this.f62170c);
                }
            }
        }

        public class o implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ List f62172a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f62173b;

            public class a extends ClickListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ h f62175a;

                public a(h hVar) {
                    this.f62175a = hVar;
                }

                @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
                public void clicked(InputEvent inputEvent, float f10, float f11) {
                    for (int i10 = 0; i10 < o.this.f62172a.size(); i10++) {
                        h hVar = (h) o.this.f62172a.get(i10);
                        hVar.f62189a.f62122g[hVar.f62190b].o();
                        hVar.f62189a.H(hVar.f62190b);
                    }
                    o oVar = o.this;
                    if (oVar.f62173b) {
                        g.this.N(this.f62175a);
                    } else {
                        g.this.M(this.f62175a);
                    }
                }
            }

            public o(List list, boolean z10) {
                this.f62172a = list;
                this.f62173b = z10;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (int i10 = 0; i10 < this.f62172a.size(); i10++) {
                    h hVar = (h) this.f62172a.get(i10);
                    hVar.f62189a.f62122g[hVar.f62190b].F();
                    hVar.f62189a.f62122g[hVar.f62190b].clearListeners();
                    hVar.f62189a.f62122g[hVar.f62190b].addListener(new a(hVar));
                }
            }
        }

        public class p extends ClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62177a;

            public p(int i10) {
                this.f62177a = i10;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                g.this.K(this.f62177a);
            }
        }

        public class q implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ g f62179a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f62180b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f62181c;

            public q(g gVar, int i10, int i11) {
                this.f62179a = gVar;
                this.f62180b = i10;
                this.f62181c = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f62179a.z(this.f62180b, this.f62181c, null);
                g gVar = g.this;
                if (gVar.L(gVar.f62125j)) {
                    return;
                }
                g.this.D();
            }
        }

        public class r implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f62183a;

            public r(int i10) {
                this.f62183a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                g gVar = g.this;
                SorryScreen.this.c1(gVar, this.f62183a);
                g gVar2 = g.this;
                if (gVar2.L(gVar2.f62125j)) {
                    return;
                }
                g.this.D();
            }
        }

        public class s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f62185a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f62186b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f62187c;

            public s(int i10, int i11, int i12) {
                this.f62185a = i10;
                this.f62186b = i11;
                this.f62187c = i12;
            }

            public int a() {
                int i10 = this.f62187c;
                if (i10 == 64) {
                    return 1000;
                }
                int i11 = this.f62186b;
                if (i11 == -2) {
                    return i10 + 800;
                }
                if (i11 == 0 && !g.this.q().isEmpty()) {
                    return this.f62187c + 600;
                }
                if (b9.b.b(g.this.f62117b, b9.b.c(g.this.f62117b, this.f62187c)) > 0) {
                    return 100;
                }
                int i12 = this.f62186b;
                int i13 = this.f62187c;
                return i12 - i13 == 4 ? 64 - i12 : i13;
            }
        }

        public g(int i10, int i11, boolean z10) {
            this.f62116a = i10;
            this.f62117b = i11;
            this.f62118c = b9.b.f27804a[i11];
            this.f62119d = b9.b.f27805b[i11];
            this.f62120e = z10;
            for (int i12 = 0; i12 < 4; i12++) {
                b9.d dVar = new b9.d(this.f62119d, new j(SorryScreen.this, i12));
                float[] fArr = b9.b.f27811h[i11];
                float[] fArr2 = b9.b.f27812i[i12];
                dVar.H(fArr[0] + fArr2[0], fArr[1] + fArr2[1]);
                this.f62122g[i12] = dVar;
                SorryScreen.this.f62104v.addActor(dVar);
            }
            int[] iArr = {3, 2, 0, 1};
            for (int i13 = 0; i13 < 4; i13++) {
                this.f62122g[iArr[i13]].toFront();
            }
            b9.e eVar = new b9.e(this.f62119d, b9.e.o(z10, i10));
            this.f62121f = eVar;
            float[] fArr3 = b9.b.f27813j[i11];
            eVar.setPosition(fArr3[0], fArr3[1]);
            SorryScreen.this.f62104v.addActor(eVar);
        }

        public final String A(String str) {
            if ("move11".equals(str)) {
                return "FORWARD 11";
            }
            if ("move10".equals(str)) {
                return "FORWARD 10";
            }
            if ("back1".equals(str)) {
                return "BACK 1";
            }
            return "swap".equals(str) ? "SWAP" : str;
        }

        public void B(int i10, int i11) {
            int iN = n(this.f62123h[i10], i11);
            if (E(i10) && m(iN)) {
                g(i10, "move" + i11, iN, new m(i10, i11));
            }
        }

        public int C(int i10) {
            return i10 + 1;
        }

        public void D() {
            this.f62121f.G();
            SorryScreen.this.f62104v.addAction(Actions.sequence(Actions.delay(0.6f), Actions.run(this.f62128m)));
        }

        public boolean E(int i10) {
            int i11 = this.f62123h[i10];
            return i11 >= -1 && i11 < 64;
        }

        public void F(String str) {
            this.f62126k = str;
            if (!this.f62120e) {
                this.f62130o.clear();
                for (int i10 = 0; i10 < this.f62124i; i10++) {
                    u(i10);
                }
                if (!this.f62130o.isEmpty()) {
                    l();
                    return;
                } else {
                    q7.d.i().s("menu/sound/obj/wrong.mp3").play();
                    D();
                    return;
                }
            }
            this.f62131p.clear();
            for (int i11 = 0; i11 < this.f62124i; i11++) {
                u(i11);
            }
            if (this.f62131p.isEmpty()) {
                q7.d.i().s("menu/sound/obj/wrong.mp3").play();
                D();
                return;
            }
            Object[] objArr = null;
            int i12 = Integer.MIN_VALUE;
            for (int i13 = 0; i13 < this.f62131p.size(); i13++) {
                int iA = ((s) this.f62131p.get(i13)[0]).a();
                if (iA > i12) {
                    objArr = this.f62131p.get(i13);
                    i12 = iA;
                }
            }
            ((Runnable) objArr[1]).run();
        }

        public int G(int i10) {
            int i11 = i10 - 1;
            if (i11 < -1) {
                return 58;
            }
            return i11;
        }

        public void H(int i10) {
            this.f62122g[i10].clearListeners();
            this.f62122g[i10].addListener(new p(i10));
        }

        public void I() {
            this.f62127l = false;
            this.f62124i = SorryScreen.this.B;
            int i10 = 0;
            while (i10 < 4) {
                this.f62123h[i10] = -2;
                this.f62122g[i10].G();
                this.f62122g[i10].setVisible(i10 < this.f62124i);
                i10++;
            }
            this.f62121f.G();
        }

        public void J(int i10) {
            List<Integer> listR = r();
            if (listR.contains(Integer.valueOf(i10))) {
                listR.remove(Integer.valueOf(i10));
                if (!this.f62120e) {
                    if (b(i10, listR)) {
                        g(i10, "move7", 0, new b(i10, listR));
                        return;
                    }
                    return;
                }
                for (int i11 = 1; i11 <= 7; i11++) {
                    if (a(i10, i11, listR)) {
                        int i12 = this.f62123h[i10];
                        int iN = n(i12, i11);
                        if (i11 == 7) {
                            f(new s(i10, i12, iN), -1, -1, listR);
                        } else {
                            for (int i13 = 0; i13 < listR.size(); i13++) {
                                int iIntValue = listR.get(i13).intValue();
                                int i14 = 7 - i11;
                                if (c(iIntValue, i14, iN)) {
                                    f(new s(i10, i12, iN), iIntValue, n(this.f62123h[iIntValue], i14), listR);
                                }
                            }
                        }
                    }
                }
            }
        }

        public void K(int i10) {
            this.f62125j = i10;
            for (int i11 = 0; i11 < this.f62124i; i11++) {
                this.f62122g[i11].o();
            }
            LinkedHashMap<String, Runnable> linkedHashMap = this.f62130o.get(Integer.valueOf(i10));
            if (linkedHashMap.size() == 1) {
                linkedHashMap.values().iterator().next().run();
                return;
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.keySet());
            SorryScreen.this.f62106x.P(A((String) arrayList.get(0)), linkedHashMap.get(arrayList.get(0)), A((String) arrayList.get(1)), linkedHashMap.get(arrayList.get(1)));
        }

        public boolean L(int i10) {
            int iB = b9.b.b(this.f62117b, b9.b.c(this.f62117b, this.f62123h[i10]));
            if (iB < 0) {
                return false;
            }
            q7.d.i().s("games/sorry/sound/snake_roll.mp3").play();
            SequenceAction sequenceActionSequence = Actions.sequence();
            for (int i11 = 1; i11 <= iB; i11++) {
                int i12 = this.f62123h[i10] + i11;
                float[] fArrA = b9.b.a(this.f62117b, i12);
                sequenceActionSequence.addAction(Actions.moveToAligned(fArrA[0], fArrA[1] - 25.0f, 4, 0.2f, com.badlogic.gdx.math.d.f33347a));
                sequenceActionSequence.addAction(Actions.run(new h(i12)));
            }
            sequenceActionSequence.addAction(Actions.run(new i(i10, iB)));
            this.f62122g[i10].addAction(sequenceActionSequence);
            return true;
        }

        public void M(h hVar) {
            int iC = b9.b.c(this.f62117b, this.f62123h[this.f62125j]);
            g gVar = hVar.f62189a;
            int iD1 = SorryScreen.this.d1(this.f62117b, b9.b.c(gVar.f62117b, gVar.f62123h[hVar.f62190b]));
            int iD2 = SorryScreen.this.d1(hVar.f62189a.f62117b, iC);
            z(this.f62125j, iD1, new q(hVar.f62189a, hVar.f62190b, iD2));
        }

        public void N(h hVar) {
            g gVar = hVar.f62189a;
            int iC = b9.b.c(gVar.f62117b, gVar.f62123h[hVar.f62190b]);
            z(this.f62125j, SorryScreen.this.d1(this.f62117b, iC), new r(iC));
        }

        public void O(Runnable runnable) {
            if (this.f62127l) {
                runnable.run();
                return;
            }
            this.f62128m = runnable;
            this.f62121f.F();
            if (this.f62120e) {
                SorryScreen.this.f62105w.G();
            } else {
                SorryScreen.this.f62105w.show();
            }
        }

        public boolean a(int i10, int i11, List<Integer> list) {
            int iN = n(this.f62123h[i10], i11);
            if (!m(iN)) {
                return false;
            }
            if (i11 == 7) {
                return true;
            }
            for (int i12 = 0; i12 < list.size(); i12++) {
                if (c(list.get(i12).intValue(), 7 - i11, iN)) {
                    return true;
                }
            }
            return false;
        }

        public boolean b(int i10, List<Integer> list) {
            for (int i11 = 1; i11 <= 7; i11++) {
                if (a(i10, i11, list)) {
                    return true;
                }
            }
            return false;
        }

        public boolean c(int i10, int i11, int i12) {
            int iN = n(this.f62123h[i10], i11);
            if (iN == i12) {
                return false;
            }
            return m(iN);
        }

        public void d(int i10) {
            int iN = n(this.f62123h[i10], -1);
            if (E(i10) && m(iN)) {
                g(i10, "back1", iN, new l(i10));
            }
        }

        public void e(int i10) {
            if (s(i10) && m(0)) {
                g(i10, "0", 0, new k(i10));
            }
        }

        public void f(s sVar, int i10, int i11, List<Integer> list) {
            this.f62131p.add(new Object[]{sVar, new d(sVar, i10, i11)});
        }

        public void g(int i10, String str, int i11, Runnable runnable) {
            if (this.f62120e) {
                this.f62131p.add(new Object[]{new s(i10, this.f62123h[i10], i11), runnable});
                return;
            }
            if (!this.f62130o.containsKey(Integer.valueOf(i10))) {
                this.f62130o.put(Integer.valueOf(i10), new LinkedHashMap<>());
            }
            this.f62130o.get(Integer.valueOf(i10)).put(str, runnable);
        }

        public void h(int i10) {
            int iP = p(i10);
            if (iP < 0) {
                return;
            }
            this.f62123h[iP] = -2;
            q7.d.i().s("menu/sound/obj/quick1.mp3").play();
            this.f62122g[iP].clearActions();
            b9.d dVar = this.f62122g[iP];
            dVar.addAction(Actions.sequence(Actions.moveToAligned(dVar.f27822b, dVar.f27823c, 4, 0.4f), Actions.run(new RunnableC1491g(iP))));
        }

        public void i(int i10, List<h> list, boolean z10) {
            if (!this.f62120e) {
                g(i10, "swap", 0, new o(list, z10));
                return;
            }
            for (int i11 = 0; i11 < list.size(); i11++) {
                h hVar = list.get(i11);
                SorryScreen sorryScreen = SorryScreen.this;
                int i12 = this.f62117b;
                g gVar = hVar.f62189a;
                this.f62131p.add(new Object[]{new s(i10, this.f62123h[i10], sorryScreen.d1(i12, b9.b.c(gVar.f62117b, gVar.f62123h[hVar.f62190b]))), new n(i10, z10, hVar)});
            }
        }

        public void j() {
            if (v()) {
                this.f62127l = true;
                this.f62121f.G();
                SorryScreen.this.f1(this);
            } else if (Fc.f47738e.equals(this.f62126k)) {
                this.f62129n.run();
            } else if ("2".equals(this.f62126k)) {
                O(this.f62128m);
            } else {
                D();
            }
        }

        public void k(int i10, int i11, List<Integer> list) {
            w(i10, i11);
            this.f62129n = new c(i11, list);
        }

        public void l() {
            if (this.f62130o.size() == 1) {
                Integer next = this.f62130o.keySet().iterator().next();
                int iIntValue = next.intValue();
                LinkedHashMap<String, Runnable> linkedHashMap = this.f62130o.get(next);
                if (linkedHashMap.size() == 1) {
                    this.f62125j = iIntValue;
                    linkedHashMap.values().iterator().next().run();
                    return;
                }
            }
            Iterator<Integer> it = this.f62130o.keySet().iterator();
            while (it.hasNext()) {
                this.f62122g[it.next().intValue()].F();
            }
        }

        public boolean m(int i10) {
            if (i10 == 64) {
                return true;
            }
            return i10 >= -1 && i10 <= 64 && p(b9.b.c(this.f62117b, i10)) < 0;
        }

        public int n(int i10, int i11) {
            if (i11 > 0) {
                return i10 + i11;
            }
            for (int i12 = 0; i12 < Math.abs(i11); i12++) {
                i10 = G(i10);
            }
            return i10;
        }

        public void o(int i10) {
            q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
            this.f62123h[i10] = -1;
            w(i10, 1);
        }

        public int p(int i10) {
            if (i10 < 0) {
                return -1;
            }
            for (int i11 = 0; i11 < this.f62124i; i11++) {
                int i12 = this.f62123h[i11];
                if (i12 >= -1 && i12 <= 64 && b9.b.c(this.f62117b, i12) == i10) {
                    return i11;
                }
            }
            return -1;
        }

        public List<Integer> q() {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f62124i; i10++) {
                if (s(i10)) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            return arrayList;
        }

        public List<Integer> r() {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f62124i; i10++) {
                if (E(i10)) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            return arrayList;
        }

        public boolean s(int i10) {
            return this.f62123h[i10] < -1;
        }

        public boolean t(int i10) {
            int i11 = this.f62123h[i10];
            return i11 >= -1 && i11 <= 58;
        }

        public void u(int i10) {
            if ("1".equals(this.f62126k)) {
                e(i10);
                B(i10, 1);
                return;
            }
            if ("2".equals(this.f62126k)) {
                e(i10);
                B(i10, 2);
                return;
            }
            if ("3".equals(this.f62126k)) {
                B(i10, 3);
                return;
            }
            if ("4".equals(this.f62126k)) {
                B(i10, -4);
                return;
            }
            if (CampaignEx.CLICKMODE_ON.equals(this.f62126k)) {
                B(i10, 5);
                return;
            }
            if (Fc.f47738e.equals(this.f62126k)) {
                J(i10);
                return;
            }
            if ("8".equals(this.f62126k)) {
                B(i10, 8);
                return;
            }
            if ("10".equals(this.f62126k)) {
                B(i10, 10);
                d(i10);
                return;
            }
            if ("11".equals(this.f62126k)) {
                B(i10, 11);
                List<h> listH1 = SorryScreen.this.h1(this);
                if (!t(i10) || listH1.isEmpty()) {
                    return;
                }
                i(i10, listH1, false);
                return;
            }
            if ("12".equals(this.f62126k)) {
                B(i10, 12);
                return;
            }
            if ("13".equals(this.f62126k)) {
                List<h> listH2 = SorryScreen.this.h1(this);
                if (!s(i10) || listH2.isEmpty()) {
                    return;
                }
                i(i10, listH2, true);
            }
        }

        public boolean v() {
            for (int i10 = 0; i10 < this.f62124i; i10++) {
                if (this.f62123h[i10] < 64) {
                    return false;
                }
            }
            return true;
        }

        public void w(int i10, int i11) {
            this.f62122g[i10].toFront();
            SequenceAction sequenceActionSequence = Actions.sequence();
            int iC = this.f62123h[i10];
            for (int i12 = 0; i12 < Math.abs(i11); i12++) {
                iC = i11 > 0 ? C(iC) : G(iC);
                sequenceActionSequence.addAction(x(iC));
            }
            sequenceActionSequence.addAction(Actions.run(new e(i10)));
            this.f62123h[i10] = iC;
            this.f62122g[i10].addAction(sequenceActionSequence);
        }

        public SequenceAction x(int i10) {
            float[] fArrA = b9.b.a(this.f62117b, i10);
            return Actions.sequence(Actions.moveToAligned(fArrA[0], fArrA[1] - 25.0f, 4, 0.2f, com.badlogic.gdx.math.d.f33351e), Actions.run(new f()));
        }

        public void y(int i10) {
            SorryScreen.this.c1(this, b9.b.c(this.f62117b, this.f62123h[i10]));
            if (this.f62123h[i10] >= 64) {
                q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
            }
            if (L(i10)) {
                return;
            }
            j();
        }

        public void z(int i10, int i11, Runnable runnable) {
            q7.d.i().s("menu/sound/obj/quick1.mp3").play();
            this.f62123h[i10] = i11;
            this.f62122g[i10].toFront();
            float[] fArrA = b9.b.a(this.f62117b, i11);
            this.f62122g[i10].addAction(Actions.sequence(Actions.moveToAligned(fArrA[0], fArrA[1] - 25.0f, 4, 0.6f, com.badlogic.gdx.math.d.f33351e), Actions.run(new a(runnable))));
        }
    }

    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f62189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62190b;

        public h(g gVar, int i10) {
            this.f62189a = gVar;
            this.f62190b = i10;
        }
    }

    public SorryScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f62107y = new ArrayList();
        this.f62108z = new ArrayList();
        this.B = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(int i10, int i11) {
        this.B = i11;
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
            this.f62107y.add(new g(i13, ((Integer) arrayList.get(i12)).intValue(), zEquals && i12 > 0));
            i12 = i13;
        }
        this.f62105w.toFront();
        g1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b1() {
        this.f62104v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1() {
        this.f62108z.clear();
        this.f62104v.setTouchable(Touchable.enabled);
        for (int i10 = 0; i10 < this.f62107y.size(); i10++) {
            this.f62107y.get(i10).I();
        }
        this.f62105w.reset();
        i1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1() {
        this.f62107y.get(this.A).O(new c());
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void c1(g gVar, int i10) {
        if (i10 < 0) {
            return;
        }
        for (int i11 = 0; i11 < this.f62107y.size(); i11++) {
            g gVar2 = this.f62107y.get(i11);
            if (gVar2 != gVar) {
                gVar2.h(i10);
            }
        }
    }

    public final int d1(int i10, int i11) {
        int i12;
        if (i11 < 0 || i11 >= 60 || i11 == (i12 = b9.b.f27806c[i10])) {
            return -1;
        }
        return ((i11 - i12) + 59) % 60;
    }

    public final void e1() {
        this.A = (this.A + 1) % this.f62107y.size();
    }

    public final void f1(g gVar) {
        this.f62108z.add(gVar.f62119d);
        if (this.f62108z.size() >= this.f62107y.size() - 1) {
            b1();
        } else {
            new b9.a(this.f60783b.i(), this.f60783b.h(), gVar.f62119d, new d(), new e()).show(this.f60784c);
        }
    }

    public final List<h> h1(g gVar) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f62107y.size(); i10++) {
            g gVar2 = this.f62107y.get(i10);
            if (gVar2 != gVar) {
                for (int i11 = 0; i11 < gVar2.f62124i; i11++) {
                    if (gVar2.t(i11)) {
                        arrayList.add(new h(gVar2, i11));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return true;
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "sorry", 13).show(this.f60784c);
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
        this.f62104v = group;
        group.setSize(1082.0f, 1091.0f);
        this.f62104v.setTransform(false);
        this.f62104v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f62104v);
        Image image = new Image(q7.d.i().p("games/sorry/atlas0/board.png"));
        image.setTouchable(Touchable.disabled);
        this.f62104v.addActor(image);
        com.mygdx.screen.sorry.a aVar = new com.mygdx.screen.sorry.a(1082.0f, 1091.0f);
        this.f62105w = aVar;
        aVar.I(new a());
        this.f62104v.addActor(this.f62105w);
        com.mygdx.screen.sorry.b bVar = new com.mygdx.screen.sorry.b(fI, fH, j0() ? 200.0f : 0.0f);
        this.f62106x = bVar;
        this.f60784c.addActor(bVar);
        new com.mygdx.screen.sorry.c(fI, fH, new b()).show(this.f60784c);
    }
}
