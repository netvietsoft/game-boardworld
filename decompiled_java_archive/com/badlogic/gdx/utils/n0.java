package com.badlogic.gdx.utils;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class n0<T> extends b<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T[] f33689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public T[] f33690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33691g;

    public n0() {
    }

    @Override // com.badlogic.gdx.utils.b
    public void B() {
        K();
        super.B();
    }

    @Override // com.badlogic.gdx.utils.b
    public void C() {
        K();
        super.C();
    }

    @Override // com.badlogic.gdx.utils.b
    public void D(int i10, int i11) {
        K();
        super.D(i10, i11);
    }

    @Override // com.badlogic.gdx.utils.b
    public void G(int i10) {
        K();
        super.G(i10);
    }

    public T[] I() {
        K();
        T[] tArr = this.f33588a;
        this.f33689e = tArr;
        this.f33691g++;
        return tArr;
    }

    public void J() {
        int iMax = Math.max(0, this.f33691g - 1);
        this.f33691g = iMax;
        T[] tArr = this.f33689e;
        if (tArr == null) {
            return;
        }
        if (tArr != this.f33588a && iMax == 0) {
            this.f33690f = tArr;
            Arrays.fill(tArr, (Object) null);
        }
        this.f33689e = null;
    }

    public final void K() {
        T[] tArr;
        T[] tArr2 = this.f33689e;
        if (tArr2 == null || tArr2 != (tArr = this.f33588a)) {
            return;
        }
        T[] tArr3 = this.f33690f;
        if (tArr3 != null) {
            int length = tArr3.length;
            int i10 = this.f33589b;
            if (length >= i10) {
                System.arraycopy(tArr, 0, tArr3, 0, i10);
                this.f33588a = this.f33690f;
                this.f33690f = null;
                return;
            }
        }
        w(tArr.length);
    }

    @Override // com.badlogic.gdx.utils.b
    public void clear() {
        K();
        super.clear();
    }

    @Override // com.badlogic.gdx.utils.b
    public void n(int i10, T t10) {
        K();
        super.n(i10, t10);
    }

    @Override // com.badlogic.gdx.utils.b
    public T pop() {
        K();
        return (T) super.pop();
    }

    @Override // com.badlogic.gdx.utils.b
    public boolean s(b<? extends T> bVar, boolean z10) {
        K();
        return super.s(bVar, z10);
    }

    @Override // com.badlogic.gdx.utils.b
    public void sort(Comparator<? super T> comparator) {
        K();
        super.sort(comparator);
    }

    @Override // com.badlogic.gdx.utils.b
    public T t(int i10) {
        K();
        return (T) super.t(i10);
    }

    @Override // com.badlogic.gdx.utils.b
    public void u(int i10, int i11) {
        K();
        super.u(i10, i11);
    }

    @Override // com.badlogic.gdx.utils.b
    public boolean v(T t10, boolean z10) {
        K();
        return super.v(t10, z10);
    }

    @Override // com.badlogic.gdx.utils.b
    public void x() {
        K();
        super.x();
    }

    @Override // com.badlogic.gdx.utils.b
    public void y(int i10, T t10) {
        K();
        super.y(i10, t10);
    }

    @Override // com.badlogic.gdx.utils.b
    public T[] z(int i10) {
        K();
        return (T[]) super.z(i10);
    }

    public n0(boolean z10, int i10, e<T[]> eVar) {
        super(z10, i10, eVar);
    }

    public n0(e<T[]> eVar) {
        super(eVar);
    }
}
