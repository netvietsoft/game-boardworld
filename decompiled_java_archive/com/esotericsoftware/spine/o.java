package com.esotericsoftware.spine;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.c0;

/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0<a> f34640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<BoneData> f34641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<c> f34642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f34643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Color f34644f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f34646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l4.b f34647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f34648d;

        public a(int i10, String str, l4.b bVar) {
            a(i10, str);
            this.f34647c = bVar;
        }

        public void a(int i10, String str) {
            if (i10 < 0) {
                throw new IllegalArgumentException("slotIndex must be >= 0.");
            }
            if (str == null) {
                throw new IllegalArgumentException("name cannot be null.");
            }
            this.f34645a = i10;
            this.f34646b = str;
            this.f34648d = str.hashCode() + (i10 * 37);
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f34645a != aVar.f34645a) {
                return false;
            }
            return this.f34646b.equals(aVar.f34646b);
        }

        public int hashCode() {
            return this.f34648d;
        }

        public String toString() {
            return this.f34645a + ":" + this.f34646b;
        }
    }

    public o(String str) {
        c0<a> c0Var = new c0<>();
        this.f34640b = c0Var;
        this.f34641c = new com.badlogic.gdx.utils.b<>(0);
        this.f34642d = new com.badlogic.gdx.utils.b<>(0);
        this.f34643e = new a(0, "", null);
        this.f34644f = new Color(0.99607843f, 0.61960787f, 0.30980393f, 1.0f);
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        this.f34639a = str;
        c0Var.u().f33590c = false;
    }

    public void a(Skeleton skeleton, o oVar) {
        l4.b bVarB;
        p[] pVarArr = skeleton.f34446c.f33588a;
        com.badlogic.gdx.utils.b.C0105b<a> it = oVar.f34640b.u().iterator();
        while (it.hasNext()) {
            a next = it.next();
            int i10 = next.f34645a;
            p pVar = pVarArr[i10];
            if (pVar.f34653e == next.f34647c && (bVarB = b(i10, next.f34646b)) != null) {
                pVar.h(bVarB);
            }
        }
    }

    public l4.b b(int i10, String str) {
        this.f34643e.a(i10, str);
        a aVarF = this.f34640b.f(this.f34643e);
        if (aVarF != null) {
            return aVarF.f34647c;
        }
        return null;
    }

    public void c(int i10, String str, l4.b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("attachment cannot be null.");
        }
        a aVar = new a(i10, str, bVar);
        if (this.f34640b.add(aVar)) {
            return;
        }
        this.f34640b.f(aVar).f34647c = bVar;
    }

    public String toString() {
        return this.f34639a;
    }
}
