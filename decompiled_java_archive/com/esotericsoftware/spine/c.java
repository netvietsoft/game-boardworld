package com.esotericsoftware.spine;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34501c;

    public c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        this.f34499a = str;
    }

    public String toString() {
        return this.f34499a;
    }
}
