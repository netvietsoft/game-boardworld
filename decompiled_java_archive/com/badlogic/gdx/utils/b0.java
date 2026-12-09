package com.badlogic.gdx.utils;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C5139z5;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class b0<K, V> extends z<K, V> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<K> f33600o;

    public static class a<K, V> extends z.a<K, V> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public com.badlogic.gdx.utils.b<K> f33601g;

        public a(b0<K, V> b0Var) {
            super(b0Var);
            this.f33601g = b0Var.f33600o;
        }

        @Override // com.badlogic.gdx.utils.z.a, com.badlogic.gdx.utils.z.d
        public void c() {
            this.f33840d = -1;
            this.f33839c = 0;
            this.f33837a = this.f33838b.f33821a > 0;
        }

        @Override // com.badlogic.gdx.utils.z.a, java.util.Iterator
        /* JADX INFO: renamed from: e */
        public z.b next() {
            if (!this.f33837a) {
                throw new NoSuchElementException();
            }
            if (!this.f33841e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            int i10 = this.f33839c;
            this.f33840d = i10;
            this.f33834f.f33835a = this.f33601g.get(i10);
            z.b<K, V> bVar = this.f33834f;
            bVar.f33836b = this.f33838b.f(bVar.f33835a);
            int i11 = this.f33839c + 1;
            this.f33839c = i11;
            this.f33837a = i11 < this.f33838b.f33821a;
            return this.f33834f;
        }

        @Override // com.badlogic.gdx.utils.z.a, com.badlogic.gdx.utils.z.d, java.util.Iterator
        public void remove() {
            if (this.f33840d < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            this.f33838b.t(this.f33834f.f33835a);
            this.f33839c--;
            this.f33840d = -1;
        }
    }

    public static class b<K> extends z.c<K> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.badlogic.gdx.utils.b<K> f33602f;

        public b(b0<K, ?> b0Var) {
            super(b0Var);
            this.f33602f = b0Var.f33600o;
        }

        @Override // com.badlogic.gdx.utils.z.c, com.badlogic.gdx.utils.z.d
        public void c() {
            this.f33840d = -1;
            this.f33839c = 0;
            this.f33837a = this.f33838b.f33821a > 0;
        }

        @Override // com.badlogic.gdx.utils.z.c, java.util.Iterator
        public K next() {
            if (!this.f33837a) {
                throw new NoSuchElementException();
            }
            if (!this.f33841e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            K k10 = this.f33602f.get(this.f33839c);
            int i10 = this.f33839c;
            this.f33840d = i10;
            int i11 = i10 + 1;
            this.f33839c = i11;
            this.f33837a = i11 < this.f33838b.f33821a;
            return k10;
        }

        @Override // com.badlogic.gdx.utils.z.c, com.badlogic.gdx.utils.z.d, java.util.Iterator
        public void remove() {
            int i10 = this.f33840d;
            if (i10 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            ((b0) this.f33838b).y(i10);
            this.f33839c = this.f33840d;
            this.f33840d = -1;
        }
    }

    public static class c<V> extends z.e<V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.badlogic.gdx.utils.b f33603f;

        public c(b0<?, V> b0Var) {
            super(b0Var);
            this.f33603f = b0Var.f33600o;
        }

        @Override // com.badlogic.gdx.utils.z.e, com.badlogic.gdx.utils.z.d
        public void c() {
            this.f33840d = -1;
            this.f33839c = 0;
            this.f33837a = this.f33838b.f33821a > 0;
        }

        @Override // com.badlogic.gdx.utils.z.e, java.util.Iterator
        public V next() {
            if (!this.f33837a) {
                throw new NoSuchElementException();
            }
            if (!this.f33841e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            V vF = this.f33838b.f(this.f33603f.get(this.f33839c));
            int i10 = this.f33839c;
            this.f33840d = i10;
            int i11 = i10 + 1;
            this.f33839c = i11;
            this.f33837a = i11 < this.f33838b.f33821a;
            return vF;
        }

        @Override // com.badlogic.gdx.utils.z.e, com.badlogic.gdx.utils.z.d, java.util.Iterator
        public void remove() {
            int i10 = this.f33840d;
            if (i10 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            ((b0) this.f33838b).y(i10);
            this.f33839c = this.f33840d;
            this.f33840d = -1;
        }
    }

    public b0() {
        this.f33600o = new com.badlogic.gdx.utils.b<>();
    }

    @Override // com.badlogic.gdx.utils.z
    public void b(int i10) {
        this.f33600o.clear();
        super.b(i10);
    }

    @Override // com.badlogic.gdx.utils.z
    public void clear() {
        this.f33600o.clear();
        super.clear();
    }

    @Override // com.badlogic.gdx.utils.z
    public z.a<K, V> d() {
        if (i.f33637a) {
            return new a(this);
        }
        if (this.f33828h == null) {
            this.f33828h = new a(this);
            this.f33829i = new a(this);
        }
        z.a aVar = this.f33828h;
        if (aVar.f33841e) {
            this.f33829i.c();
            z.a<K, V> aVar2 = this.f33829i;
            aVar2.f33841e = true;
            this.f33828h.f33841e = false;
            return aVar2;
        }
        aVar.c();
        z.a<K, V> aVar3 = this.f33828h;
        aVar3.f33841e = true;
        this.f33829i.f33841e = false;
        return aVar3;
    }

    @Override // com.badlogic.gdx.utils.z, java.lang.Iterable
    /* JADX INFO: renamed from: l */
    public z.a<K, V> iterator() {
        return d();
    }

    @Override // com.badlogic.gdx.utils.z
    public z.c<K> n() {
        if (i.f33637a) {
            return new b(this);
        }
        if (this.f33832l == null) {
            this.f33832l = new b(this);
            this.f33833m = new b(this);
        }
        z.c cVar = this.f33832l;
        if (cVar.f33841e) {
            this.f33833m.c();
            z.c<K> cVar2 = this.f33833m;
            cVar2.f33841e = true;
            this.f33832l.f33841e = false;
            return cVar2;
        }
        cVar.c();
        z.c<K> cVar3 = this.f33832l;
        cVar3.f33841e = true;
        this.f33833m.f33841e = false;
        return cVar3;
    }

    @Override // com.badlogic.gdx.utils.z
    public V r(K k10, V v10) {
        int iO = o(k10);
        if (iO >= 0) {
            V[] vArr = this.f33823c;
            V v11 = vArr[iO];
            vArr[iO] = v10;
            return v11;
        }
        int i10 = -(iO + 1);
        this.f33822b[i10] = k10;
        this.f33823c[i10] = v10;
        this.f33600o.a(k10);
        int i11 = this.f33821a + 1;
        this.f33821a = i11;
        if (i11 < this.f33825e) {
            return null;
        }
        u(this.f33822b.length << 1);
        return null;
    }

    @Override // com.badlogic.gdx.utils.z
    public V t(K k10) {
        this.f33600o.v(k10, false);
        return (V) super.t(k10);
    }

    @Override // com.badlogic.gdx.utils.z
    public String v(String str, boolean z10) {
        if (this.f33821a == 0) {
            return z10 ? JsonUtils.EMPTY_JSON : "";
        }
        StringBuilder sb = new StringBuilder(32);
        if (z10) {
            sb.append('{');
        }
        com.badlogic.gdx.utils.b<K> bVar = this.f33600o;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            K k10 = bVar.get(i11);
            if (i11 > 0) {
                sb.append(str);
            }
            Object obj = "(this)";
            sb.append(k10 == this ? "(this)" : k10);
            sb.append(C5139z5.U);
            V vF = f(k10);
            if (vF != this) {
                obj = vF;
            }
            sb.append(obj);
        }
        if (z10) {
            sb.append('}');
        }
        return sb.toString();
    }

    @Override // com.badlogic.gdx.utils.z
    public z.e<V> w() {
        if (i.f33637a) {
            return new c(this);
        }
        if (this.f33830j == null) {
            this.f33830j = new c(this);
            this.f33831k = new c(this);
        }
        z.e eVar = this.f33830j;
        if (eVar.f33841e) {
            this.f33831k.c();
            z.e<V> eVar2 = this.f33831k;
            eVar2.f33841e = true;
            this.f33830j.f33841e = false;
            return eVar2;
        }
        eVar.c();
        z.e<V> eVar3 = this.f33830j;
        eVar3.f33841e = true;
        this.f33831k.f33841e = false;
        return eVar3;
    }

    public com.badlogic.gdx.utils.b<K> x() {
        return this.f33600o;
    }

    public V y(int i10) {
        return (V) super.t(this.f33600o.t(i10));
    }

    public b0(int i10) {
        super(i10);
        this.f33600o = new com.badlogic.gdx.utils.b<>(i10);
    }
}
