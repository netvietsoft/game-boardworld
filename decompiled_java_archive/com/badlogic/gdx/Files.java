package com.badlogic.gdx;

import i3.a;

/* JADX INFO: loaded from: classes.dex */
public interface Files {

    public enum FileType {
        Classpath,
        Internal,
        External,
        Absolute,
        Local
    }

    a a(String str);

    String b();

    a c(String str);

    String d();

    a e(String str);

    a f(String str, FileType fileType);
}
