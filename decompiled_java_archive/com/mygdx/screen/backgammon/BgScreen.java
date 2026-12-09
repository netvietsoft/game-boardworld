package com.mygdx.screen.backgammon;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class BgScreen extends BaseGameScreen {
    public static final float[] I = {1660.0f, 1541.0f, 1422.0f, 1305.0f, 1186.0f, 1069.0f, 861.0f, 742.0f, 625.0f, 506.0f, 389.0f, 270.0f};
    public static final float[] J = {270.0f, 389.0f, 507.0f, 625.0f, 743.0f, 861.0f, 1073.0f, 1190.0f, 1308.0f, 1427.0f, 1545.0f, 1663.0f};
    public Image A;
    public Image B;
    public final List<Image> C;
    public final Map<i, Image> D;
    public o7.a E;
    public o7.a F;
    public Group G;
    public Label H;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f60886v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final t7.a[] f60887w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List<h> f60888x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f60889y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f60890z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((h) BgScreen.this.f60888x.get(BgScreen.this.f60889y)).s();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((h) BgScreen.this.f60888x.get(BgScreen.this.f60889y)).z();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BgScreen bgScreen = BgScreen.this;
            bgScreen.f60889y = (bgScreen.f60889y + 1) % 2;
            BgScreen.this.u1();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f60894a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BgScreen.this.q0();
                BgScreen.this.s1();
            }
        }

        public d(boolean z10) {
            this.f60894a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BgScreen.this.z0();
            new t7.b(BgScreen.this.f60783b.i(), BgScreen.this.f60783b.h(), BgScreen.this.f60782a, this.f60894a, new a()).show(BgScreen.this.f60784c);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f60897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f60898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h f60899c;

        public e(int i10, int i11, h hVar) {
            this.f60897a = i10;
            this.f60898b = i11;
            this.f60899c = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            BgScreen.this.A.setVisible(false);
            BgScreen.this.B.setVisible(false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new i(this.f60897a));
            arrayList.add(new i(this.f60898b));
            int i10 = this.f60897a;
            if (i10 == this.f60898b) {
                arrayList.add(new i(i10));
                arrayList.add(new i(this.f60897a));
            }
            BgScreen.this.p1(arrayList);
            this.f60899c.t(arrayList);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f60901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f60902b;

        public f(Image image, int i10) {
            this.f60901a = image;
            this.f60902b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BgScreen.this.o1(this.f60901a, "dice_ani_" + this.f60902b);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f60904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f60905b;

        public g(Image image, int i10) {
            this.f60904a = image;
            this.f60905b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BgScreen.this.o1(this.f60904a, "dice_" + this.f60905b);
        }
    }

    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f60907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f60908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h f60909c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public t7.a f60911e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public t7.a f60912f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public t7.a f60913g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<i> f60914h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<Integer> f60915i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Runnable f60918l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<t7.a> f60910d = new ArrayList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Map<Integer, List<i>> f60916j = new HashMap();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final List<k> f60917k = new ArrayList();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.n();
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ List f60921a;

            public b(List list) {
                this.f60921a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.u(-1, this.f60921a);
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f60923a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ List f60924b;

            public c(int i10, List list) {
                this.f60923a = i10;
                this.f60924b = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.u(this.f60923a, this.f60924b);
            }
        }

        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.x();
            }
        }

        public class e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f60927a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ List f60928b;

            public e(int i10, List list) {
                this.f60927a = i10;
                this.f60928b = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f();
                h.this.f60913g.d();
                h.this.p(this.f60927a, this.f60928b);
            }
        }

        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (h.this.f60914h.isEmpty()) {
                    h.this.n();
                    return;
                }
                h.this.f60915i = new ArrayList(h.this.i());
                h.this.x();
            }
        }

        public class g implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f60931a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f60932b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ List f60933c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ k f60934d;

            public g(int i10, i iVar, List list, k kVar) {
                this.f60931a = i10;
                this.f60932b = iVar;
                this.f60933c = list;
                this.f60934d = kVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.r(this.f60931a + this.f60932b.f60958a, this.f60933c, this.f60934d);
            }
        }

        /* JADX INFO: renamed from: com.mygdx.screen.backgammon.BgScreen$h$h, reason: collision with other inner class name */
        public class RunnableC1464h implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f60936a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t7.a f60937b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Runnable f60938c;

            public RunnableC1464h(boolean z10, t7.a aVar, Runnable runnable) {
                this.f60936a = z10;
                this.f60937b = aVar;
                this.f60938c = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f60936a) {
                    t7.a aVar = this.f60937b;
                    h hVar = h.this;
                    aVar.f71314j = hVar.f60907a;
                    aVar.h(hVar.f60909c.f60911e);
                }
                this.f60938c.run();
            }
        }

        public class i implements Runnable {

            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    h.this.x();
                }
            }

            public i() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f60915i = new ArrayList(h.this.i());
                BgScreen.this.f60886v.addAction(Actions.sequence(Actions.delay(0.3f), Actions.run(new a())));
            }
        }

        public class j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f60942a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public List<i> f60943b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f60944c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f60945d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f60946e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f60947f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f60948g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f60949h = 1;

            public j(int i10, int i11) {
                this.f60942a = i10;
                this.f60943b = b(i11, i10);
            }

            public final void a(int i10) {
                h hVar = h.this;
                t7.a aVar = i10 < 24 ? hVar.f60910d.get(i10) : hVar.f60912f;
                this.f60944c = aVar.o() == 1 && aVar.f71314j != h.this.f60907a;
                this.f60945d = aVar.f71314j == h.this.f60907a && aVar.o() >= 1;
                int i11 = this.f60942a;
                this.f60946e = i11 >= 0 && h.this.f60910d.get(i11).o() == 2;
                this.f60948g = this.f60942a < 18;
                this.f60947f = i10 >= 24;
            }

            public final List<i> b(int i10, int i11) {
                a(i11 + i10);
                ArrayList arrayList = new ArrayList(h.this.f60916j.get(Integer.valueOf(i10)));
                if (arrayList.size() >= 2) {
                    int i12 = 0;
                    if (arrayList.size() == 2) {
                        this.f60949h = 2;
                        int i13 = ((i) arrayList.get(0)).f60958a;
                        int i14 = ((i) arrayList.get(1)).f60958a;
                        if (!h.this.b(i13 + i11)) {
                            if (!h.this.b(i11 + i14)) {
                                return null;
                            }
                            Collections.reverse(arrayList);
                            return arrayList;
                        }
                    } else {
                        this.f60949h = arrayList.size();
                        while (i12 < arrayList.size()) {
                            int i15 = ((i) arrayList.get(i12)).f60958a;
                            i12++;
                            int i16 = (i15 * i12) + i11;
                            if (i16 != 24 && !h.this.b(i16)) {
                                return null;
                            }
                        }
                    }
                }
                return arrayList;
            }

            public void c() {
                h.this.p(this.f60942a, this.f60943b);
            }
        }

        public class k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List<t7.a> f60951a = new ArrayList();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List<t7.a> f60952b = new ArrayList();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final List<Boolean> f60953c = new ArrayList();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final List<i> f60954d;

            public class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Runnable f60956a;

                public a(Runnable runnable) {
                    this.f60956a = runnable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    k.this.d(this.f60956a);
                }
            }

            public k(List<i> list) {
                this.f60954d = list;
            }

            public void b(t7.a aVar, t7.a aVar2, boolean z10) {
                this.f60951a.add(aVar);
                this.f60952b.add(aVar2);
                this.f60953c.add(Boolean.valueOf(z10));
            }

            public void c(Runnable runnable) {
                BgScreen.this.i1(this.f60954d);
                h.this.f60914h.addAll(this.f60954d);
                d(runnable);
            }

            public final void d(Runnable runnable) {
                if (this.f60951a.isEmpty()) {
                    runnable.run();
                    return;
                }
                List<t7.a> list = this.f60951a;
                t7.a aVarRemove = list.remove(list.size() - 1);
                List<t7.a> list2 = this.f60952b;
                t7.a aVarRemove2 = list2.remove(list2.size() - 1);
                List<Boolean> list3 = this.f60953c;
                boolean zBooleanValue = list3.remove(list3.size() - 1).booleanValue();
                aVarRemove2.l(aVarRemove);
                if (zBooleanValue) {
                    h.this.f60909c.f60911e.l(aVarRemove2);
                    aVarRemove2.f71314j = !h.this.f60907a;
                }
                BgScreen.this.f60886v.addAction(Actions.sequence(Actions.delay(0.3f), Actions.run(new a(runnable))));
            }
        }

        public h(int i10, boolean z10, boolean z11) {
            this.f60907a = z10;
            this.f60908b = z11;
            this.f60911e = new t7.a(BgScreen.this.f60886v, 960.0f, z10 ? 40.0f : 1034.0f, z10 ? 1 : -1);
            t7.a aVar = new t7.a(BgScreen.this.f60886v, 1826.0f, z10 ? 1034.0f : 40.0f, z10 ? -1 : 1);
            this.f60912f = aVar;
            aVar.e();
        }

        public boolean b(int i10) {
            if (i10 < 0 || i10 >= 24) {
                return false;
            }
            t7.a aVar = this.f60910d.get(i10);
            return aVar.o() <= 1 || aVar.f71314j == this.f60907a;
        }

        public void c() {
            BgScreen.this.F.setVisible(false);
            f();
            if (this.f60911e.o() > 0) {
                if (d(-1).isEmpty()) {
                    o();
                    return;
                } else {
                    g(l(-1));
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < 24; i10++) {
                t7.a aVar = BgScreen.this.f60887w[i10];
                if (aVar.f71314j == this.f60907a && aVar.o() > 0) {
                    arrayList.addAll(l(this.f60910d.indexOf(aVar)));
                }
            }
            g(arrayList);
        }

        public List<Integer> d(int i10) {
            boolean zE = e();
            int iJ = j();
            ArrayList arrayList = new ArrayList();
            for (Integer num : this.f60915i) {
                int iIntValue = num.intValue();
                int i11 = iIntValue + i10;
                if (i11 >= 24) {
                    if (zE && i11 == 24) {
                        arrayList.add(num);
                    } else if (zE && iJ == i10 && this.f60916j.get(num).size() == 1) {
                        arrayList.add(num);
                    }
                } else if (i10 != -1 || this.f60916j.get(num).size() <= 1) {
                    if (b(i11) && k(iIntValue, i10) != null) {
                        arrayList.add(num);
                    }
                }
            }
            return arrayList;
        }

        public boolean e() {
            if (this.f60911e.o() > 0) {
                return false;
            }
            for (int i10 = 0; i10 <= 17; i10++) {
                if (this.f60910d.get(i10).f71314j == this.f60907a && this.f60910d.get(i10).o() > 0) {
                    return false;
                }
            }
            return true;
        }

        public void f() {
            this.f60911e.d();
            this.f60912f.d();
            for (t7.a aVar : BgScreen.this.f60887w) {
                aVar.d();
            }
        }

        public final void g(List<j> list) {
            if (list.isEmpty()) {
                o();
                return;
            }
            j jVar = null;
            for (j jVar2 : list) {
                if (jVar2.f60947f && (jVar == null || jVar.f60949h > jVar2.f60949h)) {
                    jVar = jVar2;
                }
            }
            if (jVar != null) {
                jVar.c();
                return;
            }
            for (j jVar3 : list) {
                if (jVar3.f60945d && jVar3.f60948g) {
                    jVar3.c();
                    return;
                }
            }
            for (j jVar4 : list) {
                if (jVar4.f60944c) {
                    jVar4.c();
                    return;
                }
            }
            for (j jVar5 : list) {
                if (!jVar5.f60946e && jVar5.f60948g) {
                    jVar5.c();
                    return;
                }
            }
            for (j jVar6 : list) {
                if (jVar6.f60948g) {
                    jVar6.c();
                    return;
                }
            }
            for (j jVar7 : list) {
                if (!jVar7.f60946e) {
                    jVar7.c();
                    return;
                }
            }
            Collections.shuffle(list);
            list.get(0).c();
        }

        public final void h() {
            List<Integer> listD = d(-1);
            if (listD.isEmpty()) {
                o();
            } else {
                this.f60911e.f();
                this.f60911e.c(new b(listD));
            }
        }

        public List<Integer> i() {
            ArrayList arrayList = new ArrayList();
            this.f60916j.clear();
            if (this.f60914h.size() >= 3) {
                ArrayList arrayList2 = new ArrayList();
                for (int i10 = 1; i10 <= this.f60914h.size(); i10++) {
                    int i11 = this.f60914h.get(0).f60958a * i10;
                    arrayList2.add(this.f60914h.get(i10 - 1));
                    arrayList.add(Integer.valueOf(i11));
                    this.f60916j.put(Integer.valueOf(i11), new ArrayList(arrayList2));
                }
            } else {
                for (int i12 = 0; i12 < this.f60914h.size(); i12++) {
                    int i13 = this.f60914h.get(i12).f60958a;
                    arrayList.add(Integer.valueOf(i13));
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(this.f60914h.get(i12));
                    this.f60916j.put(Integer.valueOf(i13), arrayList3);
                }
                if (this.f60914h.size() > 1) {
                    int iIntValue = ((Integer) arrayList.get(0)).intValue() + ((Integer) arrayList.get(1)).intValue();
                    arrayList.add(Integer.valueOf(iIntValue));
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(this.f60914h.get(0));
                    arrayList4.add(this.f60914h.get(1));
                    this.f60916j.put(Integer.valueOf(iIntValue), arrayList4);
                }
            }
            return arrayList;
        }

        public final int j() {
            for (int i10 = 18; i10 <= 23; i10++) {
                if (this.f60910d.get(i10).o() > 0) {
                    return i10;
                }
            }
            return -1;
        }

        public List<i> k(int i10, int i11) {
            ArrayList arrayList = new ArrayList(this.f60916j.get(Integer.valueOf(i10)));
            if (arrayList.size() >= 2) {
                int i12 = 0;
                if (arrayList.size() == 2) {
                    int i13 = ((i) arrayList.get(0)).f60958a;
                    int i14 = ((i) arrayList.get(1)).f60958a;
                    if (!b(i13 + i11)) {
                        if (!b(i11 + i14)) {
                            return null;
                        }
                        Collections.reverse(arrayList);
                        return arrayList;
                    }
                } else {
                    while (i12 < arrayList.size()) {
                        int i15 = ((i) arrayList.get(i12)).f60958a;
                        i12++;
                        int i16 = (i15 * i12) + i11;
                        if (i16 != 24 && !b(i16)) {
                            return null;
                        }
                    }
                }
            }
            return arrayList;
        }

        public final List<j> l(int i10) {
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = d(i10).iterator();
            while (it.hasNext()) {
                j jVar = new j(i10, it.next().intValue());
                if (jVar.f60943b != null) {
                    arrayList.add(jVar);
                }
            }
            return arrayList;
        }

        public void m() {
            this.f60911e.n();
            this.f60912f.n();
            this.f60910d.clear();
            for (int i10 = 0; i10 < 24; i10++) {
                this.f60910d.add(BgScreen.this.f60887w[i10]);
            }
            if (!this.f60907a) {
                Collections.reverse(this.f60910d);
            }
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < 15; i11++) {
                q7.d dVarI = q7.d.i();
                StringBuilder sb = new StringBuilder();
                sb.append("menu/atlas0/new0/checker_");
                sb.append(this.f60907a ? "white" : "black");
                sb.append(".png");
                Image image = new Image(dVarI.p(sb.toString()));
                image.setOrigin(1);
                BgScreen.this.f60886v.addActor(image);
                arrayList.add(image);
            }
            v(0, 2, arrayList);
            v(11, 5, arrayList);
            v(16, 3, arrayList);
            v(18, 5, arrayList);
        }

        public void n() {
            this.f60917k.clear();
            BgScreen.this.F.setVisible(false);
            f();
            if (this.f60912f.o() >= 15) {
                BgScreen.this.k1();
                BgScreen.this.j1(this.f60907a);
            } else {
                BgScreen.this.k1();
                this.f60918l.run();
            }
        }

        public void o() {
            BgScreen.this.q1("NO MOVE...");
            BgScreen.this.f60886v.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new a())));
        }

        public void p(int i10, List<i> list) {
            BgScreen.this.F.setVisible(false);
            k kVar = new k(list);
            this.f60917k.add(kVar);
            r(i10, new ArrayList(list), kVar);
            BgScreen.this.h1(list);
            for (int i11 = 0; i11 < list.size(); i11++) {
                this.f60914h.remove(list.get(i11));
            }
        }

        public final void q(int i10, i iVar, k kVar, Runnable runnable) {
            t7.a aVar = i10 < 0 ? this.f60911e : this.f60910d.get(i10);
            int i11 = i10 + iVar.f60958a;
            t7.a aVar2 = i11 < 24 ? this.f60910d.get(i11) : this.f60912f;
            boolean z10 = aVar2.o() == 1 && aVar2.f71314j != this.f60907a;
            kVar.b(aVar, aVar2, z10);
            aVar.l(aVar2);
            BgScreen.this.f60886v.addAction(Actions.sequence(Actions.delay(0.3f), Actions.run(new RunnableC1464h(z10, aVar2, runnable))));
        }

        public final void r(int i10, List<i> list, k kVar) {
            if (list.isEmpty() || i10 >= 24) {
                BgScreen.this.f60886v.addAction(Actions.sequence(Actions.delay(0.3f), Actions.run(new f())));
            } else {
                i iVarRemove = list.remove(0);
                q(i10, iVarRemove, kVar, new g(i10, iVarRemove, list, kVar));
            }
        }

        public void s() {
            BgScreen.this.n1(this);
        }

        public void t(List<i> list) {
            this.f60914h = new ArrayList(list);
            this.f60915i = new ArrayList(i());
            x();
        }

        public void u(int i10, List<Integer> list) {
            f();
            t7.a aVar = i10 < 0 ? this.f60911e : this.f60910d.get(i10);
            this.f60913g = aVar;
            aVar.f();
            this.f60913g.c(new d());
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                int i11 = i10 + iIntValue;
                t7.a aVar2 = i11 < 24 ? this.f60910d.get(i11) : this.f60912f;
                List<i> listK = k(iIntValue, i10);
                if (listK != null) {
                    aVar2.d();
                    aVar2.g();
                    aVar2.c(new e(i10, listK));
                    if (i11 >= 24) {
                        return;
                    }
                }
            }
        }

        public final void v(int i10, int i11, List<Image> list) {
            for (int i12 = 0; i12 < i11; i12++) {
                this.f60910d.get(i10).b(list.remove(0));
            }
            this.f60910d.get(i10).f71314j = this.f60907a;
        }

        public final void w() {
            boolean z10 = false;
            for (int i10 = 0; i10 < 24; i10++) {
                t7.a aVar = BgScreen.this.f60887w[i10];
                if (aVar.f71314j == this.f60907a && aVar.o() > 0) {
                    int iIndexOf = this.f60910d.indexOf(aVar);
                    List<Integer> listD = d(iIndexOf);
                    if (!listD.isEmpty()) {
                        aVar.f();
                        aVar.c(new c(iIndexOf, listD));
                        z10 = true;
                    }
                }
            }
            if (z10) {
                return;
            }
            o();
        }

        public void x() {
            if (this.f60908b) {
                c();
                return;
            }
            BgScreen.this.F.setVisible(!this.f60917k.isEmpty());
            f();
            if (this.f60911e.o() > 0) {
                h();
            } else {
                w();
            }
        }

        public void y(Runnable runnable) {
            this.f60913g = null;
            this.f60918l = runnable;
            if (this.f60908b) {
                BgScreen.this.n1(this);
            } else {
                BgScreen.this.r1();
            }
        }

        public void z() {
            if (this.f60917k.isEmpty()) {
                return;
            }
            f();
            List<k> list = this.f60917k;
            k kVarRemove = list.remove(list.size() - 1);
            BgScreen.this.F.setVisible(false);
            kVarRemove.c(new i());
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60958a;

        public i(int i10) {
            this.f60958a = i10;
        }
    }

    public BgScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f60887w = new t7.a[24];
        this.f60888x = new ArrayList();
        this.C = new ArrayList();
        this.D = new HashMap();
    }

    private void d1() {
        for (int i10 = 0; i10 < 12; i10++) {
            this.f60887w[i10] = new t7.a(this.f60886v, I[i10], 40.0f, 1);
        }
        for (int i11 = 0; i11 < 12; i11++) {
            this.f60887w[i11 + 12] = new t7.a(this.f60886v, J[i11], 1034.0f, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s1() {
        for (t7.a aVar : this.f60887w) {
            aVar.n();
        }
        int i10 = this.f60890z + 1;
        this.f60890z = i10;
        this.f60889y = i10 % 2 == 0 ? 1 : 0;
        this.f60888x.get(0).m();
        this.f60888x.get(1).m();
        this.F.setVisible(false);
        u1();
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    public final void e1(float f10, float f11) {
        o7.a aVarT1 = t1("roll", new a());
        this.E = aVarT1;
        aVarT1.K(0.8f);
        float f12 = f11 / 2.0f;
        this.E.setPosition(f10 / 2.0f, f12, 1);
        this.E.setVisible(false);
        this.f60784c.addActor(this.E);
        o7.a aVarT2 = t1("undo", new b());
        this.F = aVarT2;
        aVarT2.K(0.8f);
        this.F.setPosition(f10 - 10.0f, f12, 16);
        this.F.setVisible(false);
        this.f60784c.addActor(this.F);
    }

    public final void f1(float f10, float f11) {
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        this.A = l1(f12 - 85.0f, f13);
        this.B = l1(f12 + 85.0f, f13);
    }

    public final void g1(float f10, float f11) {
        Group group = new Group();
        this.G = group;
        group.setSize(f10, 200.0f);
        this.G.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        this.G.setTouchable(Touchable.disabled);
        this.G.setVisible(false);
        float[][] fArr = {new float[]{20.0f, 0.0f}, new float[]{150.0f, 25.0f}, new float[]{20.0f, 180.0f}};
        for (int i10 = 0; i10 < 3; i10++) {
            float[] fArr2 = fArr[i10];
            Image image = new Image(q7.d.i().u());
            image.setSize(f10, fArr2[0]);
            image.setPosition(0.0f, fArr2[1]);
            image.setColor(Color.valueOf("000000b2"));
            this.G.addActor(image);
        }
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.H = label;
        label.setFontScale(2.0f);
        this.H.setAlignment(1);
        this.G.addActor(this.H);
        this.f60784c.addActor(this.G);
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        s1();
    }

    public final void h1(List<i> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Image image = this.D.get(list.get(i10));
            if (image != null) {
                image.getColor().f32883a = 0.4f;
            }
        }
    }

    public final void i1(List<i> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Image image = this.D.get(list.get(i10));
            if (image != null) {
                image.getColor().f32883a = 1.0f;
            }
        }
    }

    public final void j1(boolean z10) {
        q1(f9.c.b("game_over"));
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.2f), Actions.run(new d(z10))));
    }

    public final void k1() {
        for (int i10 = 0; i10 < this.C.size(); i10++) {
            this.C.get(i10).remove();
        }
        this.C.clear();
        this.D.clear();
    }

    public final Image l1(float f10, float f11) {
        Image image = new Image(q7.d.i().p("menu/atlas0/xingau/dice_1.png"));
        image.setSize(150.0f, 150.0f);
        image.setOrigin(1);
        image.setPosition(f10, f11, 1);
        image.setTouchable(Touchable.disabled);
        image.setVisible(false);
        this.f60784c.addActor(image);
        return image;
    }

    public final void m1(Image image, int i10) {
        image.setVisible(true);
        float x10 = image.getX();
        float y10 = image.getY();
        SequenceAction sequenceActionSequence = Actions.sequence();
        int iU = com.badlogic.gdx.math.f.u(10, 12);
        for (int i11 = 0; i11 < iU; i11++) {
            sequenceActionSequence.addAction(Actions.run(new f(image, com.badlogic.gdx.math.f.u(1, 8))));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new g(image, i10)));
        image.clearActions();
        image.setPosition(x10, y10);
        image.addAction(Actions.parallel(sequenceActionSequence, Actions.sequence(Actions.moveTo(x10, 200.0f + y10), Actions.moveTo(x10, y10, 1.0f, com.badlogic.gdx.math.d.R))));
    }

    public final void n1(h hVar) {
        this.E.setVisible(false);
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        int iU2 = com.badlogic.gdx.math.f.u(1, 6);
        m1(this.A, iU);
        m1(this.B, iU2);
        this.f60784c.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new e(iU, iU2, hVar))));
    }

    public final void o1(Image image, String str) {
        image.setDrawable(new TextureRegionDrawable(q7.d.i().p("menu/atlas0/xingau/" + str + ".png")));
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "backgammon", 5).show(this.f60784c);
    }

    public final void p1(List<i> list) {
        for (int i10 = 0; i10 < this.C.size(); i10++) {
            this.C.get(i10).remove();
        }
        this.C.clear();
        this.D.clear();
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        float size = ((fI / 2.0f) - ((list.size() * 110.0f) / 2.0f)) + 55.0f;
        for (int i11 = 0; i11 < list.size(); i11++) {
            Image image = new Image(q7.d.i().p("menu/atlas0/xingau/dice_" + list.get(i11).f60958a + ".png"));
            image.setSize(100.0f, 100.0f);
            image.setOrigin(1);
            image.setPosition((((float) i11) * 110.0f) + size, fH / 2.0f, 1);
            image.setTouchable(Touchable.disabled);
            this.f60784c.addActor(image);
            this.C.add(image);
            this.D.put(list.get(i11), image);
        }
    }

    public final void q1(String str) {
        this.H.setText(str);
        this.H.pack();
        this.H.setPosition(this.G.getWidth() / 2.0f, 100.0f, 1);
        this.G.toFront();
        this.G.clearActions();
        this.G.getColor().f32883a = 0.0f;
        this.G.setVisible(true);
        this.G.addAction(Actions.sequence(Actions.alpha(1.0f, 0.8f), Actions.delay(1.0f), Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
    }

    public final void r1() {
        this.E.setVisible(true);
        this.E.setTouchable(Touchable.enabled);
    }

    public final o7.a t1(String str, Runnable runnable) {
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png"), 332.0f, 167.0f, runnable);
        Label label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(166.0f, 83.0f, 1);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        return aVar;
    }

    public final void u1() {
        this.f60888x.get(this.f60889y).y(new c());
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
        this.f60886v = group;
        group.setSize(1920.0f, 1080.0f);
        this.f60886v.setOrigin(0.0f, 0.0f);
        this.f60886v.setRotation(-90.0f);
        this.f60886v.setPosition((fI / 2.0f) - 540.0f, (fH / 2.0f) + 960.0f);
        this.f60784c.addActor(this.f60886v);
        Image image = new Image(q7.d.i().p("games/backgammon/texture/bg_backgammon.jpg"));
        image.setPosition(960.0f, 540.0f, 1);
        image.setTouchable(Touchable.disabled);
        this.f60886v.addActor(image);
        d1();
        f1(fI, fH);
        e1(fI, fH);
        g1(fI, fH);
        this.f60888x.add(new h(1, true, false));
        this.f60888x.add(new h(2, false, "bot".equals(Y())));
        this.f60888x.get(0).f60909c = this.f60888x.get(1);
        this.f60888x.get(1).f60909c = this.f60888x.get(0);
    }
}
