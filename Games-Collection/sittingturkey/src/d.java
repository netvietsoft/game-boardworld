package v8;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.mygdx.screen.sittingturkey.SittingTurkeyScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f71745f = {"blue", "green", "red", "yellow", "empty"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<h> f71746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c> f71747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Group f71748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<c> f71749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, List<c>> f71750e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.n();
        }
    }

    public d(String str, Group group, List<h> list) {
        ArrayList arrayList = new ArrayList();
        this.f71746a = arrayList;
        this.f71747b = new ArrayList();
        this.f71749d = new ArrayList();
        this.f71750e = new HashMap();
        Group group2 = group;
        this.f71748c = group2;
        arrayList.addAll(list);
        String[] strArr = f71745f;
        int length = strArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i11 < length) {
            String str2 = strArr[i11];
            this.f71750e.put(str2, new ArrayList());
            int i12 = 0;
            while (i12 < 5) {
                this.f71749d.add(new c(str, "card/", "card_back0", "card_" + str2, str2, group2, 1));
                i12++;
                group2 = group;
            }
            i11++;
            group2 = group;
        }
        while (i10 < this.f71746a.size()) {
            h hVar = this.f71746a.get(i10);
            h hVar2 = null;
            hVar.f71774d = i10 > 0 ? this.f71746a.get(i10 - 1) : null;
            if (i10 < this.f71746a.size() - 1) {
                hVar2 = this.f71746a.get(i10 + 1);
            }
            hVar.f71775e = hVar2;
            i10++;
        }
    }

    public void a(h hVar) {
        if (hVar == null) {
            return;
        }
        q7.d.i().s("games/sittingturkey/sound/ev_hit_1.mp3").play();
        hVar.G(true);
    }

    public final void b(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f71747b.add(cVar);
        cVar.F();
        cVar.f71739i = false;
        cVar.toFront();
        c cVar2 = cVar.f71737g;
        cVar.f71737g = null;
        if (cVar2 == null) {
            return;
        }
        cVar2.U();
        b(cVar2);
    }

    public void c(c cVar) {
        cVar.clearActions();
        cVar.addAction(Actions.moveBy(0.0f, -200.0f, 0.4f, com.badlogic.gdx.math.d.f33351e));
    }

    public final void d(c cVar, int i10) {
        h hVar = this.f71746a.get(i10);
        Vector2 vector2 = new Vector2(hVar.getX() + 107.0f, hVar.getY() + 138.5f);
        vector2.sub(this.f71748c.getX(), this.f71748c.getY());
        cVar.clearActions();
        cVar.addAction(Actions.moveToAligned(vector2.f33321x, vector2.f33322y, 1, 0.4f, com.badlogic.gdx.math.d.f33351e));
        cVar.setVisible(true);
    }

    public List<String> e() {
        ArrayList arrayList = new ArrayList();
        for (String str : f71745f) {
            if (!"empty".equals(str) && !this.f71750e.get(str).isEmpty()) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public void f(h hVar, h hVar2) {
        q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        c cVar = hVar.f71776f;
        c cVar2 = hVar2.f71776f;
        if (cVar2 == null || cVar == null) {
            return;
        }
        cVar2.H();
        hVar2.f71776f = null;
        hVar.f71776f = cVar2;
        cVar2.toFront();
        cVar2.f71737g = cVar;
        k(cVar2, hVar.o());
        o();
    }

    public final List<c> g() {
        ArrayList arrayList = new ArrayList(this.f71749d);
        arrayList.removeAll(this.f71747b);
        Iterator<h> it = this.f71746a.iterator();
        while (it.hasNext()) {
            c cVar = it.next().f71776f;
            if (cVar != null) {
                arrayList.remove(cVar);
                c cVar2 = cVar.f71737g;
                if (cVar2 != null) {
                    arrayList.remove(cVar2);
                }
            }
        }
        return arrayList;
    }

    public final void h(c cVar) {
        cVar.J();
        z(cVar);
        this.f71750e.get(cVar.G()).remove(cVar);
    }

    public h i() {
        for (h hVar : this.f71746a) {
            if (hVar.f71776f == null) {
                return hVar;
            }
        }
        return null;
    }

    public void j(h hVar) {
        if (hVar == null) {
            return;
        }
        c cVar = hVar.f71776f;
        hVar.f71776f = null;
        for (int iO = hVar.o(); iO > 0; iO--) {
            x(this.f71746a.get(iO), this.f71746a.get(iO - 1));
        }
        k(cVar, 0);
    }

    public void k(c cVar, int i10) {
        if (cVar == null) {
            return;
        }
        this.f71746a.get(i10).f71776f = cVar;
        d(cVar, i10);
        c cVar2 = cVar.f71737g;
        if (cVar2 != null) {
            d(cVar2, i10);
        }
    }

    public void l(c cVar, c cVar2) {
        q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        cVar.f71738h = cVar2;
        SittingTurkeyScreen.b1(cVar2, cVar);
        cVar2.N();
        cVar2.f71740j = true;
        cVar.f71739i = true;
    }

    public void m() {
        c cVar = this.f71746a.get(0).f71776f;
        this.f71746a.get(0).f71776f = null;
        z(cVar);
        b(cVar);
        if (cVar != null) {
            cVar.toBack();
        }
        o();
    }

    public void n() {
        h hVarI = i();
        if (hVarI == null || this.f71747b.isEmpty()) {
            return;
        }
        c cVarRemove = this.f71747b.remove(0);
        cVarRemove.setVisible(true);
        if (!this.f71747b.isEmpty()) {
            this.f71747b.get(0).setVisible(true);
        }
        k(cVarRemove, hVarI.o());
        cVarRemove.V();
    }

    public void o() {
        for (h hVar : this.f71746a) {
            if (hVar.f71776f == null) {
                x(hVar, hVar.f71775e);
            }
        }
        while (i() != null && !this.f71747b.isEmpty()) {
            n();
        }
    }

    public void p() {
        Iterator<c> it = this.f71749d.iterator();
        while (it.hasNext()) {
            it.next().O();
        }
        Iterator<h> it2 = this.f71746a.iterator();
        while (it2.hasNext()) {
            it2.next().F();
        }
        this.f71747b.clear();
        this.f71747b.addAll(this.f71749d);
        Collections.shuffle(this.f71747b);
        for (String str : f71745f) {
            this.f71750e.get(str).clear();
        }
        for (c cVar : this.f71747b) {
            this.f71750e.get(cVar.G()).add(cVar);
        }
        this.f71747b.get(0).setVisible(true);
    }

    public void q() {
        for (h hVar : this.f71746a) {
            c cVar = hVar.f71776f;
            z(cVar);
            hVar.f71776f = null;
            b(cVar);
        }
        Collections.shuffle(this.f71747b);
        w();
    }

    public c r(String str) {
        for (c cVar : g()) {
            if (str.equals(cVar.G())) {
                return cVar;
            }
        }
        return null;
    }

    public void s(c cVar) {
        this.f71750e.get(cVar.G()).add(cVar);
        cVar.setVisible(true);
        this.f71747b.add(cVar);
        cVar.F();
        cVar.f71739i = false;
        cVar.toFront();
    }

    public void t(Runnable runnable, float f10) {
        this.f71748c.addAction(Actions.sequence(Actions.delay(f10), Actions.run(runnable)));
    }

    public void u(h hVar) {
        if (hVar == null || hVar.f71776f == null) {
            return;
        }
        q7.d.i().s("games/sittingturkey/sound/explosion.mp3").play();
        c cVar = hVar.f71776f;
        if (cVar.f71739i || "empty".equals(cVar.G())) {
            return;
        }
        h(cVar);
        hVar.f71776f = null;
        c cVar2 = cVar.f71737g;
        cVar.f71737g = null;
        if (cVar2 != null) {
            hVar.f71776f = cVar2;
        }
        o();
    }

    public void v(h hVar, h hVar2) {
        if (hVar.o() > hVar2.o()) {
            u(hVar);
            u(hVar2);
        } else {
            u(hVar2);
            u(hVar);
        }
    }

    public void w() {
        for (int i10 = 0; i10 < 6; i10++) {
            t(new a(), i10 * 0.1f);
        }
    }

    public void x(h hVar, h hVar2) {
        if (hVar == null || hVar2 == null) {
            return;
        }
        c cVar = hVar.f71776f;
        c cVar2 = hVar2.f71776f;
        hVar.f71776f = null;
        hVar2.f71776f = null;
        if (cVar != null) {
            k(cVar, hVar2.o());
        }
        if (cVar2 != null) {
            k(cVar2, hVar.o());
        }
    }

    public void y(h hVar) {
        if (hVar == null) {
            return;
        }
        hVar.G(false);
    }

    public void z(c cVar) {
        if (cVar == null) {
            return;
        }
        c cVar2 = cVar.f71738h;
        if (cVar2 != null) {
            SittingTurkeyScreen.b1(cVar2, cVar2.L());
            cVar2.setVisible(false);
            cVar2.f71740j = false;
            cVar.f71738h = null;
        }
        cVar.f71739i = false;
    }
}
