package com.badlogic.gdx.utils.reflect;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes3.dex */
public final class ArrayReflection {
    public static Object get(Object obj, int i10) {
        return Array.get(obj, i10);
    }

    public static int getLength(Object obj) {
        return Array.getLength(obj);
    }

    public static Object newInstance(Class cls, int i10) {
        return Array.newInstance((Class<?>) cls, i10);
    }

    public static void set(Object obj, int i10, Object obj2) {
        Array.set(obj, i10, obj2);
    }
}
