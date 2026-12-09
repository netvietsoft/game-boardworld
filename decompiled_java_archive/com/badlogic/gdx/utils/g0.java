package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes3.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z<Class<?>, f0<?>> f33636a = new z<>();

    public g0() {
    }

    public <T> void a(l.a<T> aVar) {
        b(new l(aVar));
    }

    public <T> void b(f0<T> f0Var) {
        T tObtain = f0Var.obtain();
        Class<?> cls = tObtain.getClass();
        f0Var.free(tObtain);
        if (this.f33636a.r(cls, f0Var) == null) {
            return;
        }
        throw new GdxRuntimeException("Attempt to add pool with already existing class: " + cls + ", register using PoolManager#addPool(" + cls.getSimpleName() + "::new)");
    }

    public <T> void c(T t10) {
        f0<?> f0VarF = this.f33636a.f(t10.getClass());
        if (f0VarF != null) {
            f0VarF.free(t10);
            return;
        }
        throw new GdxRuntimeException("Attempt to free pooled object with unknown class: " + t10.getClass() + ", register using PoolManager#addPool(" + t10.getClass().getSimpleName() + "::new)");
    }

    public <T> f0<T> d(Class<T> cls) {
        f0<T> f0Var = (f0) this.f33636a.f(cls);
        if (f0Var != null) {
            return f0Var;
        }
        throw new GdxRuntimeException("Attempt to get pool with unknown class: " + cls + ", register using PoolManager#addPool(" + cls.getSimpleName() + "::new)");
    }

    public <T> f0<T> e(Class<T> cls) {
        return (f0) this.f33636a.f(cls);
    }

    public <T> T f(Class<T> cls) {
        f0<?> f0VarF = this.f33636a.f(cls);
        if (f0VarF != null) {
            return (T) f0VarF.obtain();
        }
        throw new GdxRuntimeException("Attempt to get pooled object with unknown class: " + cls + ", register using PoolManager#addPool(" + cls.getSimpleName() + "::new)");
    }

    public g0(l.a<?>... aVarArr) {
        for (l.a<?> aVar : aVarArr) {
            a(aVar);
        }
    }
}
