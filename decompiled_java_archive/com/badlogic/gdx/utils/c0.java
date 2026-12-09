package com.badlogic.gdx.utils;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class c0<T> extends a0<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b<T> f33614i = new b<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient a f33615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient a f33616k;

    public static class a<K> extends a0.a<K> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b<K> f33617f;

        public a(c0<K> c0Var) {
            super(c0Var);
            this.f33617f = c0Var.f33614i;
        }

        @Override // com.badlogic.gdx.utils.a0.a
        public void d() {
            this.f33585c = 0;
            this.f33583a = this.f33584b.f33575a > 0;
        }

        public b<K> e() {
            return f(new b<>(true, this.f33584b.f33575a - this.f33585c));
        }

        public b<K> f(b<K> bVar) {
            b<K> bVar2 = this.f33617f;
            int i10 = this.f33585c;
            bVar.c(bVar2, i10, bVar2.f33589b - i10);
            this.f33585c = this.f33617f.f33589b;
            this.f33583a = false;
            return bVar;
        }

        @Override // com.badlogic.gdx.utils.a0.a, java.util.Iterator
        public K next() {
            if (!this.f33583a) {
                throw new NoSuchElementException();
            }
            if (!this.f33587e) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            K k10 = this.f33617f.get(this.f33585c);
            int i10 = this.f33585c + 1;
            this.f33585c = i10;
            this.f33583a = i10 < this.f33584b.f33575a;
            return k10;
        }

        @Override // com.badlogic.gdx.utils.a0.a, java.util.Iterator
        public void remove() {
            int i10 = this.f33585c;
            if (i10 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            int i11 = i10 - 1;
            this.f33585c = i11;
            ((c0) this.f33584b).v(i11);
        }
    }

    @Override // com.badlogic.gdx.utils.a0
    public boolean add(T t10) {
        if (!super.add(t10)) {
            return false;
        }
        this.f33614i.a(t10);
        return true;
    }

    @Override // com.badlogic.gdx.utils.a0
    public void clear() {
        this.f33614i.clear();
        super.clear();
    }

    @Override // com.badlogic.gdx.utils.a0
    public void d(int i10) {
        this.f33614i.clear();
        super.d(i10);
    }

    @Override // com.badlogic.gdx.utils.a0
    public void e(int i10) {
        super.e(i10);
        this.f33614i.k(i10);
    }

    @Override // com.badlogic.gdx.utils.a0
    public boolean equals(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (a0Var.f33575a != this.f33575a) {
            return false;
        }
        b<T> bVar = this.f33614i;
        T[] tArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            T t10 = tArr[i11];
            if (t10 != null && !a0Var.contains(t10)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.badlogic.gdx.utils.a0
    public T first() {
        return this.f33614i.first();
    }

    @Override // com.badlogic.gdx.utils.a0
    public int hashCode() {
        int iHashCode = this.f33575a;
        b<T> bVar = this.f33614i;
        T[] tArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            T t10 = tArr[i11];
            if (t10 != null) {
                iHashCode += t10.hashCode();
            }
        }
        return iHashCode;
    }

    @Override // com.badlogic.gdx.utils.a0
    public String r(String str) {
        return this.f33614i.F(str);
    }

    @Override // com.badlogic.gdx.utils.a0
    public boolean remove(T t10) {
        if (!super.remove(t10)) {
            return false;
        }
        this.f33614i.v(t10, false);
        return true;
    }

    public void s(c0<T> c0Var) {
        e(c0Var.f33575a);
        b<T> bVar = c0Var.f33614i;
        T[] tArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            add(tArr[i11]);
        }
    }

    @Override // com.badlogic.gdx.utils.a0
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public a<T> iterator() {
        if (i.f33637a) {
            return new a<>(this);
        }
        if (this.f33615j == null) {
            this.f33615j = new a(this);
            this.f33616k = new a(this);
        }
        a aVar = this.f33615j;
        if (aVar.f33587e) {
            this.f33616k.d();
            a<T> aVar2 = this.f33616k;
            aVar2.f33587e = true;
            this.f33615j.f33587e = false;
            return aVar2;
        }
        aVar.d();
        a<T> aVar3 = this.f33615j;
        aVar3.f33587e = true;
        this.f33616k.f33587e = false;
        return aVar3;
    }

    @Override // com.badlogic.gdx.utils.a0
    public String toString() {
        if (this.f33575a == 0) {
            return JsonUtils.EMPTY_JSON;
        }
        T[] tArr = this.f33614i.f33588a;
        StringBuilder sb = new StringBuilder(32);
        sb.append('{');
        sb.append(tArr[0]);
        for (int i10 = 1; i10 < this.f33575a; i10++) {
            sb.append(", ");
            sb.append(tArr[i10]);
        }
        sb.append('}');
        return sb.toString();
    }

    public b<T> u() {
        return this.f33614i;
    }

    public T v(int i10) {
        T t10 = this.f33614i.t(i10);
        super.remove(t10);
        return t10;
    }
}
