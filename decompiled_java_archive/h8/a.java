package h8;
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[][] f65877a = {new float[]{976.0f, 448.0f}, new float[]{909.0f, 449.0f}, new float[]{842.0f, 448.0f}, new float[]{774.0f, 452.0f}, new float[]{709.0f, 450.0f}, new float[]{642.0f, 449.0f}, new float[]{570.0f, 380.0f}, new float[]{571.0f, 313.0f}, new float[]{568.0f, 244.0f}, new float[]{571.0f, 179.0f}, new float[]{571.0f, 112.0f}, new float[]{571.0f, 44.0f}, new float[]{503.0f, 46.0f}, new float[]{436.0f, 43.0f}, new float[]{437.0f, 110.0f}, new float[]{436.0f, 178.0f}, new float[]{434.0f, 245.0f}, new float[]{435.0f, 311.0f}, new float[]{436.0f, 378.0f}, new float[]{366.0f, 449.0f}, new float[]{299.0f, 452.0f}, new float[]{233.0f, 450.0f}, new float[]{167.0f, 451.0f}, new float[]{99.0f, 448.0f}, new float[]{31.0f, 448.0f}, new float[]{31.0f, 517.0f}, new float[]{30.0f, 588.0f}, new float[]{99.0f, 586.0f}, new float[]{165.0f, 584.0f}, new float[]{231.0f, 586.0f}, new float[]{300.0f, 587.0f}, new float[]{366.0f, 587.0f}, new float[]{437.0f, 655.0f}, new float[]{434.0f, 721.0f}, new float[]{436.0f, 787.0f}, new float[]{437.0f, 855.0f}, new float[]{436.0f, 921.0f}, new float[]{435.0f, 990.0f}, new float[]{504.0f, 989.0f}, new float[]{570.0f, 988.0f}, new float[]{572.0f, 922.0f}, new float[]{572.0f, 854.0f}, new float[]{571.0f, 786.0f}, new float[]{571.0f, 722.0f}, new float[]{571.0f, 652.0f}, new float[]{642.0f, 584.0f}, new float[]{708.0f, 585.0f}, new float[]{774.0f, 584.0f}, new float[]{840.0f, 586.0f}, new float[]{908.0f, 585.0f}, new float[]{976.0f, 586.0f}, new float[]{976.0f, 518.0f}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f65878b = {1, 10, 14, 23, 27, 36, 40, 49};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[][] f65879c = {new float[]{909.0f, 520.0f}, new float[]{841.0f, 518.0f}, new float[]{775.0f, 518.0f}, new float[]{706.0f, 518.0f}, new float[]{641.0f, 518.0f}, new float[]{573.0f, 517.0f}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[][] f65880d = {new float[]{505.0f, 110.0f}, new float[]{503.0f, 179.0f}, new float[]{503.0f, 245.0f}, new float[]{503.0f, 310.0f}, new float[]{504.0f, 379.0f}, new float[]{503.0f, 449.0f}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[][] f65881e = {new float[]{100.0f, 516.0f}, new float[]{167.0f, 516.0f}, new float[]{233.0f, 516.0f}, new float[]{299.0f, 517.0f}, new float[]{366.0f, 519.0f}, new float[]{435.0f, 518.0f}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[][] f65882f = {new float[]{503.0f, 920.0f}, new float[]{503.0f, 854.0f}, new float[]{504.0f, 788.0f}, new float[]{503.0f, 721.0f}, new float[]{505.0f, 654.0f}, new float[]{504.0f, 585.0f}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[][] f65883g = {new float[]{0.0f, 0.0f}, new float[]{0.0f, 614.0f}, new float[]{620.0f, 614.0f}, new float[]{620.0f, 0.0f}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float[][] f65884h = {new float[]{265.0f, 152.0f}, new float[]{142.0f, 153.0f}, new float[]{141.0f, 273.0f}, new float[]{265.0f, 274.0f}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[][] f65885i = {new float[]{244.0f, 151.0f}, new float[]{122.0f, 152.0f}, new float[]{120.0f, 269.0f}, new float[]{246.0f, 272.0f}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[][] f65886j = {new float[]{50.0f, -180.0f}, new float[]{50.0f, 1104.0f}, new float[]{730.0f, 1104.0f}, new float[]{730.0f, -180.0f}};

    public static float[][] a(String str) {
        if (str.equals("blue")) {
            return f65879c;
        }
        if (str.equals("red")) {
            return f65880d;
        }
        return str.equals("green") ? f65881e : f65882f;
    }

    public static int b(String str, int i10) {
        if (i10 < 0 || i10 > 50) {
            return -1;
        }
        return (c(str) + i10) % 52;
    }

    public static int c(String str) {
        if (str.equals("blue")) {
            return 1;
        }
        if (str.equals("red")) {
            return 14;
        }
        return str.equals("green") ? 27 : 40;
    }
}
