package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.utils.Os;
import com.badlogic.gdx.utils.l0;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public final class UIUtils {
    public static boolean isAndroid;
    public static boolean isIos;
    public static boolean isLinux;
    public static boolean isMac;
    public static boolean isWindows;

    static {
        isAndroid = l0.f33670b == Os.Android;
        isMac = l0.f33670b == Os.MacOsX;
        isWindows = l0.f33670b == Os.Windows;
        isLinux = l0.f33670b == Os.Linux;
        isIos = l0.f33670b == Os.IOS;
    }

    private UIUtils() {
    }

    public static boolean alt(int i10) {
        return i10 == 57 || i10 == 58;
    }

    public static boolean ctrl() {
        if (isMac) {
            return g.f64390d.b(63);
        }
        return g.f64390d.b(129) || g.f64390d.b(130);
    }

    public static boolean left(int i10) {
        return i10 == 0;
    }

    public static boolean middle(int i10) {
        return i10 == 2;
    }

    public static boolean right(int i10) {
        return i10 == 1;
    }

    public static boolean shift(int i10) {
        return i10 == 59 || i10 == 60;
    }

    public static boolean alt() {
        return g.f64390d.b(57) || g.f64390d.b(58);
    }

    public static boolean left() {
        return g.f64390d.k(0);
    }

    public static boolean middle() {
        return g.f64390d.k(2);
    }

    public static boolean right() {
        return g.f64390d.k(1);
    }

    public static boolean shift() {
        return g.f64390d.b(59) || g.f64390d.b(60);
    }

    public static boolean ctrl(int i10) {
        if (isMac) {
            return i10 == 63;
        }
        return i10 == 129 || i10 == 130;
    }
}
