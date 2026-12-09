package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes3.dex */
public interface e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e<?> f33618a = new e() { // from class: com.badlogic.gdx.utils.d
        @Override // com.badlogic.gdx.utils.e
        public final Object get(int i10) {
            return e.a(i10);
        }
    };

    static /* synthetic */ Object a(int i10) {
        return new Object[i10];
    }

    static <T> e<T[]> b() {
        return (e<T[]>) f33618a;
    }

    T get(int i10);
}
