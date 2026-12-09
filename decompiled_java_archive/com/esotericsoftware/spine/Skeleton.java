package com.esotericsoftware.spine;

import com.badlogic.gdx.graphics.Color;

/* JADX INFO: loaded from: classes3.dex */
public class Skeleton {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final short[] f34443q = {0, 1, 2, 2, 3, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f34444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<b> f34445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<p> f34446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.badlogic.gdx.utils.b<p> f34447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<f> f34448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<r> f34449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<h> f34450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<i> f34451h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o f34453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Color f34454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f34455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f34456m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f34459p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<t> f34452i = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f34457n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f34458o = 1.0f;

    public enum Physics {
        none,
        reset,
        update,
        pose
    }

    public Skeleton(l lVar) {
        b bVar;
        if (lVar == null) {
            throw new IllegalArgumentException("data cannot be null.");
        }
        this.f34444a = lVar;
        com.badlogic.gdx.utils.b<b> bVar2 = new com.badlogic.gdx.utils.b<>(lVar.f34612b.f33589b);
        this.f34445b = bVar2;
        b[] bVarArr = bVar2.f33588a;
        com.badlogic.gdx.utils.b.C0105b<BoneData> it = lVar.f34612b.iterator();
        while (it.hasNext()) {
            BoneData next = it.next();
            BoneData boneData = next.f34418c;
            if (boneData == null) {
                bVar = new b(next, this, null);
            } else {
                b bVar3 = bVarArr[boneData.f34416a];
                b bVar4 = new b(next, this, bVar3);
                bVar3.f34475d.a(bVar4);
                bVar = bVar4;
            }
            this.f34445b.a(bVar);
        }
        this.f34446c = new com.badlogic.gdx.utils.b<>(lVar.f34613c.f33589b);
        this.f34447d = new com.badlogic.gdx.utils.b<>(lVar.f34613c.f33589b);
        com.badlogic.gdx.utils.b.C0105b<q> it2 = lVar.f34613c.iterator();
        while (it2.hasNext()) {
            q next2 = it2.next();
            p pVar = new p(next2, bVarArr[next2.f34659c.f34416a]);
            this.f34446c.a(pVar);
            this.f34447d.a(pVar);
        }
        this.f34448e = new com.badlogic.gdx.utils.b<>(lVar.f34618h.f33589b);
        com.badlogic.gdx.utils.b.C0105b<g> it3 = lVar.f34618h.iterator();
        while (it3.hasNext()) {
            this.f34448e.a(new f(it3.next(), this));
        }
        this.f34449f = new com.badlogic.gdx.utils.b<>(lVar.f34619i.f33589b);
        com.badlogic.gdx.utils.b.C0105b<s> it4 = lVar.f34619i.iterator();
        while (it4.hasNext()) {
            this.f34449f.a(new r(it4.next(), this));
        }
        this.f34450g = new com.badlogic.gdx.utils.b<>(lVar.f34620j.f33589b);
        com.badlogic.gdx.utils.b.C0105b<PathConstraintData> it5 = lVar.f34620j.iterator();
        while (it5.hasNext()) {
            this.f34450g.a(new h(it5.next(), this));
        }
        this.f34451h = new com.badlogic.gdx.utils.b<>(lVar.f34621k.f33589b);
        com.badlogic.gdx.utils.b.C0105b<j> it6 = lVar.f34621k.iterator();
        while (it6.hasNext()) {
            this.f34451h.a(new i(it6.next(), this));
        }
        this.f34454k = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        s();
    }

    public l4.b a(int i10, String str) {
        l4.b bVarB;
        if (str == null) {
            throw new IllegalArgumentException("attachmentName cannot be null.");
        }
        o oVar = this.f34453j;
        if (oVar != null && (bVarB = oVar.b(i10, str)) != null) {
            return bVarB;
        }
        o oVar2 = this.f34444a.f34615e;
        if (oVar2 != null) {
            return oVar2.b(i10, str);
        }
        return null;
    }

    public com.badlogic.gdx.utils.b<b> b() {
        return this.f34445b;
    }

    public Color c() {
        return this.f34454k;
    }

    public b d() {
        com.badlogic.gdx.utils.b<b> bVar = this.f34445b;
        if (bVar.f33589b == 0) {
            return null;
        }
        return bVar.first();
    }

    public void e(float f10, float f11) {
        this.f34455l = f10;
        this.f34456m = f11;
    }

    public void f(float f10) {
        this.f34457n = f10;
    }

    public void g(float f10) {
        this.f34458o = f10;
    }

    public void h(o oVar) {
        l4.b bVarB;
        o oVar2 = this.f34453j;
        if (oVar == oVar2) {
            return;
        }
        if (oVar != null) {
            if (oVar2 != null) {
                oVar.a(this, oVar2);
            } else {
                com.badlogic.gdx.utils.b<p> bVar = this.f34446c;
                p[] pVarArr = bVar.f33588a;
                int i10 = bVar.f33589b;
                for (int i11 = 0; i11 < i10; i11++) {
                    p pVar = pVarArr[i11];
                    String str = pVar.f34649a.f34662f;
                    if (str != null && (bVarB = oVar.b(i11, str)) != null) {
                        pVar.h(bVarB);
                    }
                }
            }
        }
        this.f34453j = oVar;
        s();
    }

    public void i(String str) {
        o oVarB = this.f34444a.b(str);
        if (oVarB != null) {
            h(oVarB);
            return;
        }
        throw new IllegalArgumentException("Skin not found: " + str);
    }

    public void j() {
        com.badlogic.gdx.utils.b<p> bVar = this.f34446c;
        p[] pVarArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        m4.b.a(pVarArr, 0, this.f34447d.f33588a, 0, i10);
        for (int i11 = 0; i11 < i10; i11++) {
            pVarArr[i11].j();
        }
    }

    public final void k(b bVar) {
        if (bVar.f34497z) {
            return;
        }
        b bVar2 = bVar.f34474c;
        if (bVar2 != null) {
            k(bVar2);
        }
        bVar.f34497z = true;
        this.f34452i.a(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    public final void l(f fVar) {
        boolean z10;
        o oVar;
        if (fVar.f34518c.A) {
            g gVar = fVar.f34516a;
            if (!gVar.f34501c || ((oVar = this.f34453j) != null && oVar.f34642d.f(gVar, true))) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        fVar.f34524i = z10;
        if (z10) {
            k(fVar.f34518c);
            com.badlogic.gdx.utils.b<b> bVar = fVar.f34517b;
            b bVarFirst = bVar.first();
            k(bVarFirst);
            if (bVar.f33589b == 1) {
                this.f34452i.a(fVar);
                q(bVarFirst.f34475d);
                return;
            }
            b bVarPeek = bVar.peek();
            k(bVarPeek);
            this.f34452i.a(fVar);
            q(bVarFirst.f34475d);
            bVarPeek.f34497z = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final void m(h hVar) {
        boolean z10;
        o oVar;
        if (hVar.f34536c.f34650b.A) {
            PathConstraintData pathConstraintData = hVar.f34534a;
            if (!pathConstraintData.f34501c || ((oVar = this.f34453j) != null && oVar.f34642d.f(pathConstraintData, true))) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        hVar.f34542i = z10;
        if (z10) {
            p pVar = hVar.f34536c;
            int i10 = pVar.d().f34657a;
            b bVar = pVar.f34650b;
            o oVar2 = this.f34453j;
            if (oVar2 != null) {
                n(oVar2, i10, bVar);
            }
            o oVar3 = this.f34444a.f34615e;
            if (oVar3 != null && oVar3 != this.f34453j) {
                n(oVar3, i10, bVar);
            }
            l4.b bVar2 = pVar.f34653e;
            if (bVar2 instanceof l4.h) {
                o(bVar2, bVar);
            }
            com.badlogic.gdx.utils.b<b> bVar3 = hVar.f34535b;
            b[] bVarArr = bVar3.f33588a;
            int i11 = bVar3.f33589b;
            for (int i12 = 0; i12 < i11; i12++) {
                k(bVarArr[i12]);
            }
            this.f34452i.a(hVar);
            for (int i13 = 0; i13 < i11; i13++) {
                q(bVarArr[i13].f34475d);
            }
            for (int i14 = 0; i14 < i11; i14++) {
                bVarArr[i14].f34497z = true;
            }
        }
    }

    public final void n(o oVar, int i10, b bVar) {
        o.a[] aVarArr = oVar.f34640b.u().f33588a;
        int i11 = oVar.f34640b.f33575a;
        for (int i12 = 0; i12 < i11; i12++) {
            o.a aVar = aVarArr[i12];
            if (aVar.f34645a == i10) {
                o(aVar.f34647c, bVar);
            }
        }
    }

    public final void o(l4.b bVar, b bVar2) {
        if (bVar instanceof l4.h) {
            int[] iArrF = ((l4.h) bVar).f();
            if (iArrF == null) {
                k(bVar2);
                return;
            }
            b[] bVarArr = this.f34445b.f33588a;
            int length = iArrF.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                int i12 = iArrF[i10] + i11;
                while (i11 < i12) {
                    k(bVarArr[iArrF[i11]]);
                    i11++;
                }
                i10 = i11;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    public final void p(i iVar) {
        boolean z10;
        o oVar;
        b bVar = iVar.f34551b;
        if (bVar.A) {
            j jVar = iVar.f34550a;
            if (!jVar.f34501c || ((oVar = this.f34453j) != null && oVar.f34642d.f(jVar, true))) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        iVar.f34574y = z10;
        if (z10) {
            k(bVar);
            this.f34452i.a(iVar);
            q(bVar.f34475d);
            bVar.f34497z = true;
        }
    }

    public final void q(com.badlogic.gdx.utils.b<b> bVar) {
        b[] bVarArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            b bVar2 = bVarArr[i11];
            if (bVar2.A) {
                if (bVar2.f34497z) {
                    q(bVar2.f34475d);
                }
                bVar2.f34497z = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public final void r(r rVar) {
        boolean z10;
        o oVar;
        if (rVar.f34667c.A) {
            s sVar = rVar.f34665a;
            if (!sVar.f34501c || ((oVar = this.f34453j) != null && oVar.f34642d.f(sVar, true))) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        rVar.f34674j = z10;
        if (z10) {
            k(rVar.f34667c);
            com.badlogic.gdx.utils.b<b> bVar = rVar.f34666b;
            b[] bVarArr = bVar.f33588a;
            int i10 = bVar.f33589b;
            if (rVar.f34665a.f34691s) {
                for (int i11 = 0; i11 < i10; i11++) {
                    b bVar2 = bVarArr[i11];
                    k(bVar2.f34474c);
                    k(bVar2);
                }
            } else {
                for (int i12 = 0; i12 < i10; i12++) {
                    k(bVarArr[i12]);
                }
            }
            this.f34452i.a(rVar);
            for (int i13 = 0; i13 < i10; i13++) {
                q(bVarArr[i13].f34475d);
            }
            for (int i14 = 0; i14 < i10; i14++) {
                bVarArr[i14].f34497z = true;
            }
        }
    }

    public void s() {
        this.f34452i.clear();
        com.badlogic.gdx.utils.b<b> bVar = this.f34445b;
        int i10 = bVar.f33589b;
        b[] bVarArr = bVar.f33588a;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            b bVar2 = bVarArr[i12];
            boolean z10 = bVar2.f34472a.f34428m;
            bVar2.f34497z = z10;
            bVar2.A = !z10;
        }
        o oVar = this.f34453j;
        if (oVar != null) {
            com.badlogic.gdx.utils.b<BoneData> bVar3 = oVar.f34641c;
            BoneData[] boneDataArr = bVar3.f33588a;
            int i13 = bVar3.f33589b;
            for (int i14 = 0; i14 < i13; i14++) {
                b bVar4 = bVarArr[boneDataArr[i14].f34416a];
                do {
                    bVar4.f34497z = false;
                    bVar4.A = true;
                    bVar4 = bVar4.f34474c;
                } while (bVar4 != null);
            }
        }
        com.badlogic.gdx.utils.b<f> bVar5 = this.f34448e;
        int i15 = bVar5.f33589b;
        com.badlogic.gdx.utils.b<r> bVar6 = this.f34449f;
        int i16 = bVar6.f33589b;
        com.badlogic.gdx.utils.b<h> bVar7 = this.f34450g;
        int i17 = bVar7.f33589b;
        com.badlogic.gdx.utils.b<i> bVar8 = this.f34451h;
        int i18 = bVar8.f33589b;
        f[] fVarArr = bVar5.f33588a;
        r[] rVarArr = bVar6.f33588a;
        h[] hVarArr = bVar7.f33588a;
        i[] iVarArr = bVar8.f33588a;
        int i19 = i15 + i16 + i17 + i18;
        int i20 = 0;
        while (i20 < i19) {
            int i21 = i11;
            while (true) {
                if (i21 >= i15) {
                    int i22 = 0;
                    while (true) {
                        if (i22 >= i16) {
                            int i23 = 0;
                            while (true) {
                                if (i23 >= i17) {
                                    for (int i24 = 0; i24 < i18; i24++) {
                                        i iVar = iVarArr[i24];
                                        if (iVar.f34550a.f34500b == i20) {
                                            p(iVar);
                                            break;
                                        }
                                    }
                                    break;
                                }
                                h hVar = hVarArr[i23];
                                if (hVar.f34534a.f34500b == i20) {
                                    m(hVar);
                                    break;
                                }
                                i23++;
                            }
                        } else {
                            r rVar = rVarArr[i22];
                            if (rVar.f34665a.f34500b == i20) {
                                r(rVar);
                                break;
                            }
                            i22++;
                        }
                    }
                } else {
                    f fVar = fVarArr[i21];
                    if (fVar.f34516a.f34500b == i20) {
                        l(fVar);
                        break;
                    }
                    i21++;
                }
            }
            i20++;
            i11 = 0;
        }
        for (int i25 = 0; i25 < i10; i25++) {
            k(bVarArr[i25]);
        }
    }

    public void t(Physics physics) {
        com.badlogic.gdx.utils.b<b> bVar = this.f34445b;
        b[] bVarArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            b bVar2 = bVarArr[i11];
            bVar2.f34483l = bVar2.f34476e;
            bVar2.f34484m = bVar2.f34477f;
            bVar2.f34485n = bVar2.f34478g;
            bVar2.f34486o = bVar2.f34479h;
            bVar2.f34487p = bVar2.f34480i;
            bVar2.f34488q = bVar2.f34481j;
            bVar2.f34489r = bVar2.f34482k;
        }
        com.badlogic.gdx.utils.b<t> bVar3 = this.f34452i;
        t[] tVarArr = bVar3.f33588a;
        int i12 = bVar3.f33589b;
        for (int i13 = 0; i13 < i12; i13++) {
            tVarArr[i13].a(physics);
        }
    }

    public String toString() {
        String str = this.f34444a.f34611a;
        return str != null ? str : super.toString();
    }
}
