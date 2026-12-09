package com.badlogic.gdx.utils;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class m<T> extends b<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s f33684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33685g;

    public m(int i10) {
        super(i10);
        this.f33684f = new s(0);
    }

    @Override // com.badlogic.gdx.utils.b
    public void B() {
        if (this.f33683e > 0) {
            throw new IllegalStateException("Invalid between begin/end.");
        }
        super.B();
    }

    @Override // com.badlogic.gdx.utils.b
    public void C() {
        if (this.f33683e > 0) {
            throw new IllegalStateException("Invalid between begin/end.");
        }
        super.C();
    }

    @Override // com.badlogic.gdx.utils.b
    public void G(int i10) {
        if (this.f33683e > 0) {
            throw new IllegalStateException("Invalid between begin/end.");
        }
        super.G(i10);
    }

    public void I() {
        this.f33683e++;
    }

    public void J() {
        int i10 = this.f33683e;
        if (i10 == 0) {
            throw new IllegalStateException("begin must be called before end.");
        }
        int i11 = i10 - 1;
        this.f33683e = i11;
        if (i11 == 0) {
            int i12 = this.f33685g;
            if (i12 <= 0 || i12 != this.f33589b) {
                int i13 = this.f33684f.f33719b;
                for (int i14 = 0; i14 < i13; i14++) {
                    int iH = this.f33684f.h();
                    if (iH >= this.f33685g) {
                        t(iH);
                    }
                }
                for (int i15 = this.f33685g - 1; i15 >= 0; i15--) {
                    t(i15);
                }
            } else {
                this.f33684f.c();
                clear();
            }
            this.f33685g = 0;
        }
    }

    public final void K(int i10) {
        if (i10 < this.f33685g) {
            return;
        }
        int i11 = this.f33684f.f33719b;
        for (int i12 = 0; i12 < i11; i12++) {
            int iE = this.f33684f.e(i12);
            if (i10 == iE) {
                return;
            }
            if (i10 < iE) {
                this.f33684f.f(i12, i10);
                return;
            }
        }
        this.f33684f.a(i10);
    }

    @Override // com.badlogic.gdx.utils.b
    public void clear() {
        if (this.f33683e > 0) {
            this.f33685g = this.f33589b;
        } else {
            super.clear();
        }
    }

    @Override // com.badlogic.gdx.utils.b
    public void n(int i10, T t10) {
        if (this.f33683e > 0) {
            throw new IllegalStateException("Invalid between begin/end.");
        }
        super.n(i10, t10);
    }

    @Override // com.badlogic.gdx.utils.b
    public T pop() {
        if (this.f33683e <= 0) {
            return (T) super.pop();
        }
        throw new IllegalStateException("Invalid between begin/end.");
    }

    @Override // com.badlogic.gdx.utils.b
    public void sort(Comparator<? super T> comparator) {
        if (this.f33683e > 0) {
            throw new IllegalStateException("Invalid between begin/end.");
        }
        super.sort(comparator);
    }

    @Override // com.badlogic.gdx.utils.b
    public T t(int i10) {
        if (this.f33683e <= 0) {
            return (T) super.t(i10);
        }
        K(i10);
        return get(i10);
    }

    @Override // com.badlogic.gdx.utils.b
    public void u(int i10, int i11) {
        if (this.f33683e <= 0) {
            super.u(i10, i11);
            return;
        }
        while (i11 >= i10) {
            K(i11);
            i11--;
        }
    }

    @Override // com.badlogic.gdx.utils.b
    public boolean v(T t10, boolean z10) {
        if (this.f33683e <= 0) {
            return super.v(t10, z10);
        }
        int iL = l(t10, z10);
        if (iL == -1) {
            return false;
        }
        K(iL);
        return true;
    }

    @Override // com.badlogic.gdx.utils.b
    public void x() {
        if (this.f33683e > 0) {
            throw new IllegalStateException("Invalid between begin/end.");
        }
        super.x();
    }

    @Override // com.badlogic.gdx.utils.b
    public void y(int i10, T t10) {
        if (this.f33683e > 0) {
            throw new IllegalStateException("Invalid between begin/end.");
        }
        super.y(i10, t10);
    }

    @Override // com.badlogic.gdx.utils.b
    public T[] z(int i10) {
        if (this.f33683e <= 0) {
            return (T[]) super.z(i10);
        }
        throw new IllegalStateException("Invalid between begin/end.");
    }
}
