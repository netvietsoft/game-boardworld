package com.mygdx.screen.ponghauki;

import com.mygdx.b;
import com.mygdx.screen.tapatan.MorrisScreen;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class PonghaukiScreen extends MorrisScreen {
    public static final float[][] J = {new float[]{166.0f, 233.0f}, new float[]{914.0f, 236.0f}, new float[]{162.0f, 938.0f}, new float[]{534.0f, 590.0f}, new float[]{919.0f, 929.0f}};
    public static final int[][] K = {new int[]{1, 2, 3}, new int[]{0, 3, 4}, new int[]{0, 3}, new int[]{0, 1, 2, 4}, new int[]{1, 3}};
    public static final int[][] L = new int[0][];

    public PonghaukiScreen(b bVar) {
        super(bVar);
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public String U0() {
        return "games/ponghauki/atlas0/board.png";
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public String Y0(int i10) {
        return i10 == 1 ? "menu/atlas0/new0/checker_white.png" : "menu/atlas0/new0/checker_black.png";
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public void Z0() {
        r1(new MorrisScreen.g(null, 0.0f, 0.0f, J, K, L));
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public String g1() {
        return "menu/atlas0/new0/glow1.png";
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public int l1() {
        return 2;
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public String n1() {
        return "menu/atlas0/new0/glowx.png";
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "ponghauki", 3).show(this.f60784c);
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public boolean s1() {
        return false;
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }
}
