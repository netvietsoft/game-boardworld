package v8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v8.g f71686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v8.c f71687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<v8.h> f71688c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f71689d;

    /* JADX INFO: renamed from: v8.a$a, reason: collision with other inner class name */
    public class C1641a implements Comparator<v8.h> {
        public C1641a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(v8.h hVar, v8.h hVar2) {
            return hVar2.f71778h - hVar.f71778h;
        }
    }

    public class b implements f9.a<v8.h> {
        public b() {
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(v8.h hVar) {
            a.this.o(hVar);
            a.this.f71686a.p(2.0f);
        }
    }

    public class c implements f9.a<v8.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f71692a;

        /* JADX INFO: renamed from: v8.a$c$a, reason: collision with other inner class name */
        public class C1642a implements f9.a<v8.h> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ v8.h f71694a;

            public C1642a(v8.h hVar) {
                this.f71694a = hVar;
            }

            @Override // f9.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(v8.h hVar) {
                c.this.f71692a.a(this.f71694a, hVar);
                a.this.f71686a.p(2.0f);
            }
        }

        public c(f fVar) {
            this.f71692a = fVar;
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(v8.h hVar) {
            List<v8.h> listS = a.this.s(hVar);
            if (listS.size() != 1) {
                a.this.f71686a.f71757a.e1(listS, new C1642a(hVar));
            } else {
                this.f71692a.a(hVar, listS.get(0));
                a.this.f71686a.p(2.0f);
            }
        }
    }

    public static class d extends a {
        public d(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!k(hVar)) {
                return false;
            }
            if (e(hVar).equals(d())) {
                q(hVar, 1);
            }
            v8.h hVar2 = hVar.f71774d;
            if (hVar2 == null || k(hVar2)) {
                return false;
            }
            if (e(hVar2).equals(d())) {
                q(hVar, -1);
            }
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().a(hVar.f71774d);
            h().y(hVar);
        }
    }

    public static class e extends a {
        public e(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!k(hVar)) {
                return false;
            }
            if (e(hVar).equals(d())) {
                q(hVar, 1);
            }
            v8.h hVar2 = hVar.f71775e;
            if (hVar2 == null || k(hVar2)) {
                return false;
            }
            if (e(hVar2).equals(d())) {
                q(hVar, -1);
            }
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().a(hVar.f71775e);
            h().y(hVar);
        }
    }

    public interface f {
        void a(v8.h hVar, v8.h hVar2);
    }

    public static class g extends a {

        /* JADX INFO: renamed from: v8.a$g$a, reason: collision with other inner class name */
        public class C1643a implements f {
            public C1643a() {
            }

            @Override // v8.a.f
            public void a(v8.h hVar, v8.h hVar2) {
                g.this.h().f(hVar, hVar2);
            }
        }

        public g(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!x(hVar) || !e(hVar).equals(d()) || w(hVar).isEmpty()) {
                return false;
            }
            if (k(hVar)) {
                q(hVar, 1);
            }
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            List<v8.h> listW = w(hVar);
            if (listW.isEmpty()) {
                return;
            }
            Collections.shuffle(listW);
            h().f(hVar, listW.get(0));
        }

        @Override // v8.a
        public void r() {
            c(new C1643a());
        }

        @Override // v8.a
        public List<v8.h> s(v8.h hVar) {
            return w(hVar);
        }

        public final boolean v(v8.h hVar) {
            if (x(hVar)) {
                return !e(hVar).equals(d());
            }
            return false;
        }

        public final List<v8.h> w(v8.h hVar) {
            ArrayList arrayList = new ArrayList();
            if (v(hVar.f71774d)) {
                arrayList.add(hVar.f71774d);
            }
            if (v(hVar.f71775e)) {
                arrayList.add(hVar.f71775e);
            }
            return arrayList;
        }

        public final boolean x(v8.h hVar) {
            v8.c cVar;
            if (hVar == null || (cVar = hVar.f71776f) == null || cVar.f71737g != null || e(hVar).equals("empty")) {
                return false;
            }
            return !cVar.f71739i;
        }
    }

    public static class h extends a {

        /* JADX INFO: renamed from: v8.a$h$a, reason: collision with other inner class name */
        public class RunnableC1644a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ v8.c f71697a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f71698b;

            public RunnableC1644a(v8.c cVar, int i10) {
                this.f71697a = cVar;
                this.f71698b = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.h().k(this.f71697a, this.f71698b);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f71686a.p(1.0f);
            }
        }

        public h(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (e(hVar).equals(d()) && k(hVar)) {
                q(hVar, 1);
            }
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            List<v8.c> listV = v();
            for (int i10 = 0; i10 < listV.size(); i10++) {
                v8.c cVar = listV.get(i10);
                h().c(cVar);
                h().t(new RunnableC1644a(cVar, i10), (i10 * 0.2f) + 0.6f);
            }
        }

        @Override // v8.a
        public void r() {
            this.f71686a.f71757a.d1(v(), new b());
        }

        public final List<v8.c> v() {
            ArrayList arrayList = new ArrayList();
            Iterator<v8.h> it = this.f71688c.iterator();
            while (it.hasNext()) {
                v8.c cVar = it.next().f71776f;
                if (cVar != null) {
                    arrayList.add(cVar);
                }
            }
            return arrayList;
        }
    }

    public static class i extends a {

        /* JADX INFO: renamed from: v8.a$i$a, reason: collision with other inner class name */
        public class C1645a implements f {
            public C1645a() {
            }

            @Override // v8.a.f
            public void a(v8.h hVar, v8.h hVar2) {
                i.this.h().a(hVar);
                i.this.h().a(hVar2);
            }
        }

        public i(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public void a(List<v8.h> list, v8.h hVar) {
            if (hVar == null || k(hVar)) {
                return;
            }
            if (t(hVar) >= 0) {
                list.add(0, hVar);
            } else {
                list.add(hVar);
            }
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!v(hVar, hVar)) {
                return false;
            }
            if (v(hVar, hVar.f71774d)) {
                return true;
            }
            return v(hVar, hVar.f71775e);
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().a(hVar);
            if (v(hVar, hVar.f71774d)) {
                h().a(hVar.f71774d);
            } else {
                h().a(hVar.f71775e);
            }
        }

        @Override // v8.a
        public void r() {
            c(new C1645a());
        }

        @Override // v8.a
        public List<v8.h> s(v8.h hVar) {
            ArrayList arrayList = new ArrayList();
            a(arrayList, hVar.f71774d);
            a(arrayList, hVar.f71775e);
            return arrayList;
        }

        public final boolean v(v8.h hVar, v8.h hVar2) {
            if (hVar2 == null || k(hVar2)) {
                return false;
            }
            q(hVar, 1);
            if (e(hVar2).equals("empty")) {
                q(hVar, 0);
            }
            if (e(hVar2).equals(d())) {
                q(hVar, -1);
            }
            return true;
        }
    }

    public static class j extends a {

        /* JADX INFO: renamed from: v8.a$j$a, reason: collision with other inner class name */
        public class C1646a implements f {
            public C1646a() {
            }

            @Override // v8.a.f
            public void a(v8.h hVar, v8.h hVar2) {
                j.this.h().y(hVar);
                j.this.h().y(hVar2);
                j.this.h().u(hVar);
                j.this.h().u(hVar2);
            }
        }

        public j(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public void a(List<v8.h> list, v8.h hVar) {
            if (b(hVar) && k(hVar)) {
                if (t(hVar) >= 0) {
                    list.add(0, hVar);
                } else {
                    list.add(hVar);
                }
            }
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!v(hVar, hVar)) {
                return false;
            }
            if (v(hVar, hVar.f71774d)) {
                return true;
            }
            return v(hVar, hVar.f71775e);
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().y(hVar);
            v8.h hVar2 = hVar.f71774d;
            if (!b(hVar2) || !k(hVar2)) {
                hVar2 = hVar.f71775e;
            }
            h().y(hVar2);
            h().v(hVar, hVar2);
        }

        @Override // v8.a
        public void r() {
            c(new C1646a());
        }

        @Override // v8.a
        public List<v8.h> s(v8.h hVar) {
            ArrayList arrayList = new ArrayList();
            a(arrayList, hVar.f71774d);
            a(arrayList, hVar.f71775e);
            return arrayList;
        }

        public final boolean v(v8.h hVar, v8.h hVar2) {
            if (!b(hVar2) || !k(hVar2)) {
                return false;
            }
            q(hVar, 1);
            if (e(hVar2).equals("empty")) {
                q(hVar, 0);
            }
            if (e(hVar2).equals(d())) {
                q(hVar, -1);
            }
            return true;
        }
    }

    public static class k extends a {
        public k(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!p(hVar, d()) || hVar.o() == 0) {
                return false;
            }
            if (e(hVar).equals(d()) && k(hVar)) {
                q(hVar, 1);
            }
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().j(hVar);
        }
    }

    public static class l extends a {

        /* JADX INFO: renamed from: v8.a$l$a, reason: collision with other inner class name */
        public class RunnableC1647a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ v8.c f71703a;

            public RunnableC1647a(v8.c cVar) {
                this.f71703a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                l.this.h().z(this.f71703a);
            }
        }

        public l(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            v8.c cVar = hVar.f71776f;
            if (cVar == null || cVar.f71739i || !b(hVar) || "empty".equals(cVar.G()) || cVar.f71737g != null) {
                return false;
            }
            if (e(hVar).equals(d()) && k(hVar)) {
                q(hVar, 2);
                return true;
            }
            q(hVar, -1);
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            v8.c cVar = hVar.f71776f;
            h().l(cVar, this.f71687b);
            this.f71686a.f71757a.P0().c();
            this.f71686a.s(new RunnableC1647a(cVar));
        }
    }

    public static class m extends a {
        public m(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().m();
        }

        @Override // v8.a
        public void r() {
            o(null);
            this.f71686a.p(2.0f);
        }
    }

    public static class n extends a {

        /* JADX INFO: renamed from: v8.a$n$a, reason: collision with other inner class name */
        public class C1648a implements f {
            public C1648a() {
            }

            @Override // v8.a.f
            public void a(v8.h hVar, v8.h hVar2) {
                n.this.h().y(hVar);
                n.this.h().u(hVar2);
            }
        }

        public n(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (b(hVar) && k(hVar)) {
                return v(hVar, hVar.f71774d) || v(hVar, hVar.f71775e);
            }
            return false;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().y(hVar);
            h().u(f(hVar).get(0));
        }

        @Override // v8.a
        public void r() {
            c(new C1648a());
        }

        public final boolean v(v8.h hVar, v8.h hVar2) {
            if (!b(hVar2)) {
                return false;
            }
            if (!e(hVar2).equals(d())) {
                return true;
            }
            q(hVar, -1);
            return true;
        }
    }

    public static class o extends a {
        public o(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!p(hVar, d())) {
                return false;
            }
            v8.h hVar2 = hVar.f71774d;
            if (v(hVar) || v(hVar2)) {
                q(hVar, 1);
            }
            if (hVar2 != null && p(hVar2, d())) {
                q(hVar, -1);
            }
            return hVar2 != null;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().x(hVar, hVar.f71774d);
        }

        public boolean v(v8.h hVar) {
            return hVar != null && e(hVar).equals(d()) && k(hVar);
        }
    }

    public static class p extends a {
        public p(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!p(hVar, d())) {
                return false;
            }
            v8.h hVar2 = hVar.f71775e;
            if (v(hVar) || v(hVar2)) {
                q(hVar, 1);
            }
            return hVar2 != null;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().x(hVar, hVar.f71775e);
        }

        public boolean v(v8.h hVar) {
            return hVar != null && e(hVar).equals(d()) && k(hVar);
        }
    }

    public static class q extends a {
        public q(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!b(hVar)) {
                return false;
            }
            q(hVar, 1);
            if (e(hVar).equals("empty")) {
                q(hVar, 0);
            }
            if (e(hVar).equals(d())) {
                q(hVar, -1);
            }
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().y(hVar);
            h().u(hVar);
        }
    }

    public static class r extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final v8.c f71706e;

        public r(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
            this.f71706e = h().r(d());
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            return this.f71706e != null;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().s(this.f71706e);
        }

        @Override // v8.a
        public void r() {
            o(null);
            this.f71686a.p(2.0f);
        }
    }

    public static class s extends a {
        public s(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (!b(hVar) || !k(hVar)) {
                return false;
            }
            q(hVar, 1);
            if (e(hVar).equals("empty")) {
                q(hVar, 0);
            }
            if (p(hVar, d())) {
                q(hVar, -1);
            }
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().y(hVar);
            h().u(hVar);
        }
    }

    public static class t extends a {
        public t(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().q();
        }

        @Override // v8.a
        public void r() {
            o(null);
            this.f71686a.p(2.0f);
        }
    }

    public static class u extends a {
        public u(v8.g gVar, v8.c cVar) {
            super(gVar, cVar);
        }

        @Override // v8.a
        public boolean m(v8.h hVar) {
            if (k(hVar)) {
                return false;
            }
            q(hVar, 1);
            if (e(hVar).equals("empty")) {
                q(hVar, 0);
            }
            if (e(hVar).equals(d())) {
                q(hVar, -1);
            }
            return true;
        }

        @Override // v8.a
        public void o(v8.h hVar) {
            h().a(hVar);
        }
    }

    public a(v8.g gVar, v8.c cVar) {
        this.f71686a = gVar;
        this.f71687b = cVar;
        cVar.f71742l = this;
    }

    public static a g(v8.g gVar, v8.c cVar) {
        String strM = cVar.M();
        if ("action0".equals(strM)) {
            return new s(gVar, cVar);
        }
        if ("action1".equals(strM)) {
            return new u(gVar, cVar);
        }
        if ("action2".equals(strM)) {
            return new l(gVar, cVar);
        }
        if ("action3".equals(strM)) {
            return new i(gVar, cVar);
        }
        if ("action4".equals(strM)) {
            return new q(gVar, cVar);
        }
        if ("action5".equals(strM)) {
            return new j(gVar, cVar);
        }
        if ("action6".equals(strM)) {
            return new e(gVar, cVar);
        }
        if ("action7".equals(strM)) {
            return new d(gVar, cVar);
        }
        if ("action8".equals(strM)) {
            return new n(gVar, cVar);
        }
        if ("action9".equals(strM)) {
            return new o(gVar, cVar);
        }
        if ("action10".equals(strM)) {
            return new p(gVar, cVar);
        }
        if ("action11".equals(strM)) {
            return new t(gVar, cVar);
        }
        if ("action12".equals(strM)) {
            return new m(gVar, cVar);
        }
        if ("action13".equals(strM)) {
            return new k(gVar, cVar);
        }
        if ("action14".equals(strM)) {
            return new h(gVar, cVar);
        }
        return "action16".equals(strM) ? new r(gVar, cVar) : new g(gVar, cVar);
    }

    public void a(List<v8.h> list, v8.h hVar) {
        if (b(hVar)) {
            if (t(hVar) >= 0) {
                list.add(0, hVar);
            } else {
                list.add(hVar);
            }
        }
    }

    public boolean b(v8.h hVar) {
        return hVar != null;
    }

    public void c(f fVar) {
        this.f71686a.f71757a.e1(this.f71688c, new c(fVar));
    }

    public String d() {
        return this.f71686a.k();
    }

    public String e(v8.h hVar) {
        v8.c cVar;
        if (hVar == null || (cVar = hVar.f71776f) == null) {
            return "empty";
        }
        v8.c cVar2 = cVar.f71737g;
        return cVar2 != null ? cVar2.G() : cVar.G();
    }

    public List<v8.h> f(v8.h hVar) {
        ArrayList arrayList = new ArrayList();
        a(arrayList, hVar.f71774d);
        a(arrayList, hVar.f71775e);
        return arrayList;
    }

    public v8.d h() {
        return this.f71686a.f71757a.V0();
    }

    public int i() {
        return this.f71689d;
    }

    public void j() {
        List<v8.h> listU = u();
        this.f71688c = listU;
        if (listU.isEmpty()) {
            return;
        }
        Collections.sort(this.f71688c, new C1641a());
        this.f71689d = this.f71688c.get(0).f71778h;
    }

    public boolean k(v8.h hVar) {
        return hVar != null && hVar.f71777g;
    }

    public boolean l() {
        return !this.f71688c.isEmpty();
    }

    public abstract boolean m(v8.h hVar);

    public void n() {
        if (this.f71688c.isEmpty()) {
            return;
        }
        o(this.f71688c.get(0));
    }

    public abstract void o(v8.h hVar);

    public boolean p(v8.h hVar, String str) {
        v8.c cVar;
        if (hVar != null && (cVar = hVar.f71776f) != null) {
            if (str.equals(cVar.G())) {
                return true;
            }
            v8.c cVar2 = hVar.f71776f.f71737g;
            if (cVar2 != null && str.equals(cVar2.G())) {
                return true;
            }
        }
        return false;
    }

    public void q(v8.h hVar, int i10) {
        hVar.f71778h = i10;
    }

    public void r() {
        if (this.f71688c.size() != 1) {
            this.f71686a.f71757a.e1(this.f71688c, new b());
        } else {
            o(this.f71688c.get(0));
            this.f71686a.p(2.0f);
        }
    }

    public List<v8.h> s(v8.h hVar) {
        return f(hVar);
    }

    public int t(v8.h hVar) {
        return (hVar == null || !e(hVar).equals(d())) ? 0 : -1;
    }

    public final List<v8.h> u() {
        ArrayList arrayList = new ArrayList();
        for (v8.h hVar : h().f71746a) {
            hVar.f71778h = 0;
            if (m(hVar)) {
                arrayList.add(hVar);
            }
        }
        Collections.shuffle(arrayList);
        return arrayList;
    }
}
