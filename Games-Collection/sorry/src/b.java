package b9;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f27804a = {"r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "y", "g"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f27805b = {"red", "blue", "yel", "green"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f27806c = {2, 17, 32, 47};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[][] f27807d = {new float[]{29.0f, 105.0f}, new float[]{31.0f, 168.0f}, new float[]{30.0f, 232.0f}, new float[]{30.0f, 295.0f}, new float[]{28.0f, 356.0f}, new float[]{29.0f, 418.0f}, new float[]{29.0f, 482.0f}, new float[]{30.0f, 545.0f}, new float[]{30.0f, 608.0f}, new float[]{30.0f, 672.0f}, new float[]{29.0f, 734.0f}, new float[]{30.0f, 797.0f}, new float[]{30.0f, 860.0f}, new float[]{29.0f, 923.0f}, new float[]{29.0f, 986.0f}, new float[]{93.0f, 986.0f}, new float[]{156.0f, 985.0f}, new float[]{219.0f, 988.0f}, new float[]{282.0f, 987.0f}, new float[]{345.0f, 987.0f}, new float[]{408.0f, 987.0f}, new float[]{470.0f, 986.0f}, new float[]{533.0f, 987.0f}, new float[]{595.0f, 987.0f}, new float[]{659.0f, 987.0f}, new float[]{723.0f, 987.0f}, new float[]{785.0f, 987.0f}, new float[]{848.0f, 986.0f}, new float[]{911.0f, 986.0f}, new float[]{974.0f, 985.0f}, new float[]{974.0f, 924.0f}, new float[]{973.0f, 861.0f}, new float[]{973.0f, 797.0f}, new float[]{973.0f, 735.0f}, new float[]{974.0f, 671.0f}, new float[]{974.0f, 608.0f}, new float[]{975.0f, 546.0f}, new float[]{974.0f, 484.0f}, new float[]{974.0f, 420.0f}, new float[]{975.0f, 358.0f}, new float[]{974.0f, 294.0f}, new float[]{973.0f, 230.0f}, new float[]{974.0f, 167.0f}, new float[]{973.0f, 106.0f}, new float[]{975.0f, 42.0f}, new float[]{911.0f, 43.0f}, new float[]{848.0f, 42.0f}, new float[]{785.0f, 41.0f}, new float[]{722.0f, 40.0f}, new float[]{660.0f, 41.0f}, new float[]{596.0f, 42.0f}, new float[]{533.0f, 42.0f}, new float[]{471.0f, 42.0f}, new float[]{408.0f, 43.0f}, new float[]{345.0f, 44.0f}, new float[]{281.0f, 41.0f}, new float[]{219.0f, 41.0f}, new float[]{156.0f, 44.0f}, new float[]{94.0f, 42.0f}, new float[]{31.0f, 42.0f}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[][][] f27808e = {new float[][]{new float[]{97.0f, 173.0f}, new float[]{168.0f, 174.0f}, new float[]{236.0f, 174.0f}, new float[]{304.0f, 173.0f}, new float[]{371.0f, 176.0f}, new float[]{456.0f, 175.0f}}, new float[][]{new float[]{166.0f, 920.0f}, new float[]{166.0f, 849.0f}, new float[]{167.0f, 782.0f}, new float[]{166.0f, 712.0f}, new float[]{167.0f, 645.0f}, new float[]{165.0f, 561.0f}}, new float[][]{new float[]{906.0f, 853.0f}, new float[]{837.0f, 853.0f}, new float[]{768.0f, 854.0f}, new float[]{701.0f, 853.0f}, new float[]{631.0f, 854.0f}, new float[]{546.0f, 854.0f}}, new float[][]{new float[]{848.0f, 111.0f}, new float[]{849.0f, 181.0f}, new float[]{848.0f, 249.0f}, new float[]{850.0f, 317.0f}, new float[]{850.0f, 385.0f}, new float[]{850.0f, 472.0f}}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f27809f = {0, 8, 15, 23, 30, 38, 45, 53};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f27810g = {"r_4", "r_5", "b_4", "b_5", "y_4", "y_5", "g_4", "g_5"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float[][] f27811h = {new float[]{121.0f, 272.0f}, new float[]{260.0f, 870.0f}, new float[]{858.0f, 736.0f}, new float[]{727.0f, 136.0f}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[][] f27812i = {new float[]{29.0f, 11.0f}, new float[]{70.0f, 9.0f}, new float[]{29.0f, 38.0f}, new float[]{69.0f, 40.0f}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[][] f27813j = {new float[]{50.0f, -150.0f}, new float[]{50.0f, 1091.0f}, new float[]{732.0f, 1091.0f}, new float[]{732.0f, -150.0f}};

    public static float[] a(int i10, int i11) {
        float[] fArr;
        if (i11 <= -1) {
            fArr = f27807d[f27806c[i10]];
        } else {
            fArr = i11 <= 58 ? f27807d[((f27806c[i10] + 1) + i11) % 60] : f27808e[i10][i11 - 59];
        }
        return new float[]{fArr[0] + 35.0f, fArr[1] + 35.0f};
    }

    public static int b(int i10, int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = f27809f;
            if (i12 >= iArr.length) {
                return -1;
            }
            if (iArr[i12] == i11) {
                String[] strArrSplit = f27810g[i12].split("_");
                if (f27804a[i10].equals(strArrSplit[0])) {
                    return -1;
                }
                return Integer.parseInt(strArrSplit[1]) - 1;
            }
            i12++;
        }
    }

    public static int c(int i10, int i11) {
        if (i11 == -1) {
            return f27806c[i10];
        }
        if (i11 >= 0 && i11 <= 58) {
            return ((f27806c[i10] + 1) + i11) % 60;
        }
        if (i11 < 59 || i11 > 64) {
            return -999;
        }
        return (i10 * 10) + 100 + (i11 - 59);
    }
}
