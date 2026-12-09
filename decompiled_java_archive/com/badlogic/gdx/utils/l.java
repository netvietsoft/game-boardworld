package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes3.dex */
public class l<T> extends f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<T> f33669a;

    public interface a<T> {
        T get();
    }

    public l(a<T> aVar) {
        this(aVar, 16, Integer.MAX_VALUE);
    }

    @Override // com.badlogic.gdx.utils.f0
    public T newObject() {
        return this.f33669a.get();
    }

    public l(a<T> aVar, int i10, int i11) {
        super(i10, i11);
        this.f33669a = aVar;
    }
}
