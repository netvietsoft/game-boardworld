package d9;
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[][] f64417a = {new float[]{161.0f, 259.0f}, new float[]{111.0f, 340.0f}, new float[]{81.0f, 429.0f}, new float[]{71.0f, 511.0f}, new float[]{81.0f, 615.0f}, new float[]{111.0f, 705.0f}, new float[]{152.0f, 785.0f}, new float[]{223.0f, 866.0f}, new float[]{314.0f, 924.0f}, new float[]{404.0f, 957.0f}, new float[]{526.0f, 975.0f}, new float[]{627.0f, 957.0f}, new float[]{727.0f, 925.0f}, new float[]{813.0f, 866.0f}, new float[]{889.0f, 783.0f}, new float[]{932.0f, 701.0f}, new float[]{965.0f, 616.0f}, new float[]{974.0f, 516.0f}, new float[]{964.0f, 430.0f}, new float[]{937.0f, 338.0f}, new float[]{892.0f, 256.0f}, new float[]{816.0f, 175.0f}, new float[]{730.0f, 120.0f}, new float[]{630.0f, 81.0f}, new float[]{519.0f, 63.0f}, new float[]{415.0f, 83.0f}, new float[]{322.0f, 118.0f}, new float[]{230.0f, 176.0f}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[][][] f64418b = {new float[][]{new float[]{234.0f, 255.0f}, new float[]{290.0f, 302.0f}, new float[]{346.0f, 349.0f}, new float[]{405.0f, 401.0f}}, new float[][]{new float[]{237.0f, 790.0f}, new float[]{291.0f, 745.0f}, new float[]{348.0f, 697.0f}, new float[]{405.0f, 645.0f}}, new float[][]{new float[]{805.0f, 788.0f}, new float[]{753.0f, 743.0f}, new float[]{697.0f, 694.0f}, new float[]{639.0f, 647.0f}}, new float[][]{new float[]{805.0f, 254.0f}, new float[]{753.0f, 298.0f}, new float[]{694.0f, 348.0f}, new float[]{635.0f, 399.0f}}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f64419c = {0, 7, 14, 21};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f64420d = {3, 10, 17, 24};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[][] f64421e = {new float[]{0.0f, 0.0f}, new float[]{0.0f, 807.0f}, new float[]{815.0f, 807.0f}, new float[]{815.0f, 0.0f}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[][][] f64422f = {new float[][]{new float[]{70.0f, 63.0f}, new float[]{198.0f, 60.0f}, new float[]{124.0f, 123.0f}, new float[]{62.0f, 188.0f}}, new float[][]{new float[]{62.0f, 63.0f}, new float[]{197.0f, 192.0f}, new float[]{127.0f, 128.0f}, new float[]{71.0f, 188.0f}}, new float[][]{new float[]{185.0f, 62.0f}, new float[]{177.0f, 186.0f}, new float[]{121.0f, 128.0f}, new float[]{51.0f, 193.0f}}, new float[][]{new float[]{179.0f, 62.0f}, new float[]{186.0f, 185.0f}, new float[]{120.0f, 124.0f}, new float[]{50.0f, 58.0f}}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[][] f64423g = {new float[]{50.0f, -130.0f}, new float[]{50.0f, 1107.0f}, new float[]{765.0f, 1107.0f}, new float[]{765.0f, -130.0f}};

    public static float[] a(int i10, int i11) {
        float[] fArr = i11 < 28 ? f64417a[(f64419c[i10] + i11) % 28] : f64418b[i10][i11 - 28];
        return new float[]{fArr[0] + 35.0f, fArr[1] + 35.0f};
    }

    public static boolean b(int i10) {
        for (int i11 : f64420d) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static int c(int i10, int i11) {
        return i11 < 28 ? (f64419c[i10] + i11) % 28 : (i10 * 4) + 100 + (i11 - 28);
    }
}
