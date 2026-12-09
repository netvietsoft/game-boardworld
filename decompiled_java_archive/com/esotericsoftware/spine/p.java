package com.esotericsoftware.spine;

import com.badlogic.gdx.graphics.Color;

/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f34649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f34650b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Color f34652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l4.b f34653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34654f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34656h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Color f34651c = new Color();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.badlogic.gdx.utils.o f34655g = new com.badlogic.gdx.utils.o();

    public p(q qVar, b bVar) {
        if (qVar == null) {
            throw new IllegalArgumentException("data cannot be null.");
        }
        if (bVar == null) {
            throw new IllegalArgumentException("bone cannot be null.");
        }
        this.f34649a = qVar;
        this.f34650b = bVar;
        this.f34652d = qVar.f34661e == null ? null : new Color();
        j();
    }

    public b a() {
        return this.f34650b;
    }

    public Color b() {
        return this.f34651c;
    }

    public Color c() {
        return this.f34652d;
    }

    public q d() {
        return this.f34649a;
    }

    public com.badlogic.gdx.utils.o e() {
        return this.f34655g;
    }

    public int f() {
        return this.f34654f;
    }

    public Skeleton g() {
        return this.f34650b.f34473b;
    }

    public void h(l4.b bVar) {
        l4.b bVar2 = this.f34653e;
        if (bVar2 == bVar) {
            return;
        }
        if (!(bVar instanceof l4.l) || !(bVar2 instanceof l4.l) || ((l4.l) bVar).h() != ((l4.l) this.f34653e).h()) {
            this.f34655g.e();
        }
        this.f34653e = bVar;
        this.f34654f = -1;
    }

    public void i(int i10) {
        this.f34654f = i10;
    }

    public void j() {
        this.f34651c.set(this.f34649a.f34660d);
        Color color = this.f34652d;
        if (color != null) {
            color.set(this.f34649a.f34661e);
        }
        q qVar = this.f34649a;
        String str = qVar.f34662f;
        if (str == null) {
            h(null);
        } else {
            this.f34653e = null;
            h(this.f34650b.f34473b.a(qVar.f34657a, str));
        }
    }

    public String toString() {
        return this.f34649a.f34658b;
    }
}
