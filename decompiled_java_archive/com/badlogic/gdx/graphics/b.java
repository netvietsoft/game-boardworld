package com.badlogic.gdx.graphics;

import com.badlogic.gdx.utils.z;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z<String, Color> f32918a = new z<>();

    static {
        b();
    }

    public static Color a(String str) {
        return f32918a.f(str);
    }

    public static void b() {
        z<String, Color> zVar = f32918a;
        zVar.clear();
        zVar.r("CLEAR", Color.CLEAR);
        zVar.r("CLEAR_WHITE", Color.CLEAR_WHITE);
        zVar.r("BLACK", Color.BLACK);
        zVar.r("WHITE", Color.WHITE);
        zVar.r("LIGHT_GRAY", Color.LIGHT_GRAY);
        zVar.r("GRAY", Color.GRAY);
        zVar.r("DARK_GRAY", Color.DARK_GRAY);
        zVar.r("BLUE", Color.BLUE);
        zVar.r("NAVY", Color.NAVY);
        zVar.r("ROYAL", Color.ROYAL);
        zVar.r("SLATE", Color.SLATE);
        zVar.r("SKY", Color.SKY);
        zVar.r("CYAN", Color.CYAN);
        zVar.r("TEAL", Color.TEAL);
        zVar.r("GREEN", Color.GREEN);
        zVar.r("CHARTREUSE", Color.CHARTREUSE);
        zVar.r("LIME", Color.LIME);
        zVar.r("FOREST", Color.FOREST);
        zVar.r("OLIVE", Color.OLIVE);
        zVar.r("YELLOW", Color.YELLOW);
        zVar.r("GOLD", Color.GOLD);
        zVar.r("GOLDENROD", Color.GOLDENROD);
        zVar.r("ORANGE", Color.ORANGE);
        zVar.r("BROWN", Color.BROWN);
        zVar.r("TAN", Color.TAN);
        zVar.r("FIREBRICK", Color.FIREBRICK);
        zVar.r("RED", Color.RED);
        zVar.r("SCARLET", Color.SCARLET);
        zVar.r("CORAL", Color.CORAL);
        zVar.r("SALMON", Color.SALMON);
        zVar.r("PINK", Color.PINK);
        zVar.r("MAGENTA", Color.MAGENTA);
        zVar.r("PURPLE", Color.PURPLE);
        zVar.r("VIOLET", Color.VIOLET);
        zVar.r("MAROON", Color.MAROON);
    }
}
