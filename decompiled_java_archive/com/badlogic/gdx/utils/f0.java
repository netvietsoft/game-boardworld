package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0<T> {
    private final b<T> freeObjects;
    public final int max;
    public int peak;

    public interface a {
        void reset();
    }

    public f0() {
        this(16, Integer.MAX_VALUE);
    }

    public void clear() {
        b<T> bVar = this.freeObjects;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            discard(bVar.get(i11));
        }
        bVar.clear();
    }

    public void discard(T t10) {
        reset(t10);
    }

    public void fill(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            b<T> bVar = this.freeObjects;
            if (bVar.f33589b < this.max) {
                bVar.a(newObject());
            }
        }
        this.peak = Math.max(this.peak, this.freeObjects.f33589b);
    }

    public void free(T t10) {
        if (t10 == null) {
            throw new IllegalArgumentException("object cannot be null.");
        }
        b<T> bVar = this.freeObjects;
        if (bVar.f33589b >= this.max) {
            discard(t10);
            return;
        }
        bVar.a(t10);
        this.peak = Math.max(this.peak, this.freeObjects.f33589b);
        reset(t10);
    }

    public void freeAll(b<T> bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("objects cannot be null.");
        }
        b<T> bVar2 = this.freeObjects;
        int i10 = this.max;
        int i11 = bVar.f33589b;
        for (int i12 = 0; i12 < i11; i12++) {
            T t10 = bVar.get(i12);
            if (t10 != null) {
                if (bVar2.f33589b < i10) {
                    bVar2.a(t10);
                    reset(t10);
                } else {
                    discard(t10);
                }
            }
        }
        this.peak = Math.max(this.peak, bVar2.f33589b);
    }

    public int getFree() {
        return this.freeObjects.f33589b;
    }

    public abstract T newObject();

    public T obtain() {
        b<T> bVar = this.freeObjects;
        return bVar.f33589b == 0 ? newObject() : bVar.pop();
    }

    public void reset(T t10) {
        if (t10 instanceof a) {
            ((a) t10).reset();
        }
    }

    public f0(int i10) {
        this(i10, Integer.MAX_VALUE);
    }

    public f0(int i10, int i11) {
        this.freeObjects = new b<>(false, i10);
        this.max = i11;
    }
}
