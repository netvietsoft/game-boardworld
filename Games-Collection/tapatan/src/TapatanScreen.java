package com.mygdx.screen.tapatan;

import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class TapatanScreen extends MorrisScreen {
    public static final float[][] J = {new float[]{21.0f, 23.0f}, new float[]{477.0f, 23.0f}, new float[]{932.0f, 21.0f}, new float[]{251.0f, 499.0f}, new float[]{472.0f, 496.0f}, new float[]{699.0f, 499.0f}, new float[]{471.0f, 922.0f}};
    public static final int[][] K = {new int[]{1, 3}, new int[]{0, 2, 4}, new int[]{1, 5}, new int[]{0, 4, 6}, new int[]{1, 3, 5, 6}, new int[]{2, 4, 6}, new int[]{3, 4, 5}};
    public static final int[][] L = {new int[]{0, 1, 2}, new int[]{3, 4, 5}, new int[]{0, 3, 6}, new int[]{1, 4, 6}, new int[]{2, 5, 6}};
    public static final float[][] M = {new float[]{12.0f, 12.0f}, new float[]{485.0f, 22.0f}, new float[]{937.0f, 25.0f}, new float[]{23.0f, 470.0f}, new float[]{478.0f, 472.0f}, new float[]{938.0f, 475.0f}, new float[]{24.0f, 931.0f}, new float[]{484.0f, 932.0f}, new float[]{935.0f, 932.0f}};
    public static final int[][] N = {new int[]{1, 3, 4}, new int[]{0, 2, 4}, new int[]{1, 4, 5}, new int[]{0, 4, 6}, new int[]{0, 1, 2, 3, 5, 6, 7, 8}, new int[]{2, 4, 8}, new int[]{3, 4, 7}, new int[]{4, 6, 8}, new int[]{4, 5, 7}};
    public static final int[][] O = {new int[]{0, 1, 2}, new int[]{3, 4, 5}, new int[]{6, 7, 8}, new int[]{0, 3, 6}, new int[]{1, 4, 7}, new int[]{2, 5, 8}, new int[]{0, 4, 8}, new int[]{2, 4, 6}};
    public static final float[][] P = {new float[]{467.0f, 454.0f}, new float[]{464.0f, 12.0f}, new float[]{775.0f, 140.0f}, new float[]{911.0f, 457.0f}, new float[]{780.0f, 773.0f}, new float[]{463.0f, 908.0f}, new float[]{141.0f, 780.0f}, new float[]{8.0f, 463.0f}, new float[]{146.0f, 142.0f}};
    public static final int[][] Q = {new int[]{1, 2, 3, 4, 5, 6, 7, 8}, new int[]{0, 2, 8}, new int[]{0, 1, 3}, new int[]{0, 2, 4}, new int[]{0, 3, 5}, new int[]{0, 4, 6}, new int[]{0, 5, 7}, new int[]{0, 6, 8}, new int[]{0, 7, 1}};
    public static final int[][] R = {new int[]{0, 1, 5}, new int[]{0, 2, 6}, new int[]{0, 3, 7}, new int[]{0, 4, 8}};

    public class a implements b.InterfaceC1495b {
        public a() {
        }

        @Override // com.mygdx.screen.tapatan.b.InterfaceC1495b
        public void a(int i10) {
            TapatanScreen tapatanScreen = TapatanScreen.this;
            tapatanScreen.r1(tapatanScreen.u1(i10));
        }
    }

    public TapatanScreen(com.mygdx.b bVar) {
        super(bVar);
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public String U0() {
        return "games/tapatan/atlas0/bg.png";
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public String Y0(int i10) {
        return i10 == 1 ? "games/tapatan/atlas0/checker_blue.png" : "games/tapatan/atlas0/checker_red.png";
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public void Z0() {
        new b(this.f60783b.i(), this.f60783b.h(), new a()).show(this.f60784c);
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public String g1() {
        return "menu/atlas0/new0/glow1.png";
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public int l1() {
        return 3;
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public String n1() {
        return "menu/atlas0/new0/glowx.png";
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "tapatan", 4).show(this.f60784c);
    }

    @Override // com.mygdx.screen.tapatan.MorrisScreen
    public boolean s1() {
        return true;
    }

    public final MorrisScreen.g u1(int i10) {
        if (i10 == 1) {
            return new MorrisScreen.g("games/tapatan/atlas0/vuong.png", 959.0f, 951.0f, M, N, O);
        }
        return i10 == 2 ? new MorrisScreen.g("games/tapatan/atlas0/tron.png", 928.0f, 924.0f, P, Q, R) : new MorrisScreen.g("games/tapatan/atlas0/tacgiam.png", 956.0f, 947.0f, J, K, L);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }
}
