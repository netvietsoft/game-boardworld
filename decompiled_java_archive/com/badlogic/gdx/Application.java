package com.badlogic.gdx;

import com.badlogic.gdx.utils.h;
import d3.c;
import d3.j;
import d3.k;

/* JADX INFO: loaded from: classes.dex */
public interface Application {

    public enum ApplicationType {
        Android,
        Desktop,
        HeadlessDesktop,
        Applet,
        WebGL,
        iOS
    }

    void a(String str, String str2, Throwable th);

    void b(String str, String str2);

    void c(String str, String str2, Throwable th);

    void d();

    void e(j jVar);

    ApplicationType getType();

    void i(j jVar);

    c j();

    k l(String str);

    void log(String str, String str2);

    void m(Runnable runnable);

    h n();

    Graphics o();

    void q(int i10);
}
