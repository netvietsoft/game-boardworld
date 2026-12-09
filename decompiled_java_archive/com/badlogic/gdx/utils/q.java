package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f33700a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f33701b;

    public static synchronized void a() {
        if (f33701b) {
            return;
        }
        if (f33700a) {
            return;
        }
        new l0().e("gdx");
        f33701b = true;
    }
}
