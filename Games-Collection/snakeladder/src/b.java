package a9;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.g;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[][] f4021e = {null, new float[]{186.0f, 48.0f, 135.0f, 61.0f, 45.0f, 54.0f, 3.0f, 91.0f, 0.0f, 156.0f, 18.0f, 195.0f, 63.0f, 196.0f, 116.0f, 176.0f, 131.0f, 194.0f, 84.0f, 233.0f, 76.0f, 270.0f, 116.0f, 324.0f, 165.0f, 336.0f, 155.0f, 280.0f, 117.0f, 258.0f, 161.0f, 207.0f, 163.0f, 168.0f, 133.0f, 149.0f, 50.0f, 165.0f, 28.0f, 146.0f, 44.0f, 92.0f, 89.0f, 80.0f, 154.0f, 92.0f, 201.0f, 66.0f, 212.0f, 22.0f}, new float[]{229.0f, 78.0f, 153.0f, 139.0f, 127.0f, 212.0f, 194.0f, 342.0f, 187.0f, 388.0f, 146.0f, 388.0f, 95.0f, 351.0f, 56.0f, 346.0f, 34.0f, 376.0f, 34.0f, 409.0f, 57.0f, 454.0f, 12.0f, 473.0f, 4.0f, 520.0f, 53.0f, 517.0f, 94.0f, 475.0f, 95.0f, 436.0f, 72.0f, 384.0f, 129.0f, 423.0f, 197.0f, 433.0f, 233.0f, 381.0f, 224.0f, 319.0f, 171.0f, 220.0f, 182.0f, 161.0f, 274.0f, 64.0f, 293.0f, 5.0f}, new float[]{-5.0f, 67.0f, 40.0f, 186.0f, 190.0f, 335.0f, 181.0f, 419.0f, 79.0f, 530.0f, 56.0f, 632.0f, 81.0f, 717.0f, 104.0f, 790.0f, 61.0f, 896.0f, 131.0f, 879.0f, 154.0f, 804.0f, 130.0f, 701.0f, 104.0f, 637.0f, 141.0f, 533.0f, 212.0f, 468.0f, 247.0f, 383.0f, 226.0f, 321.0f, 136.0f, 224.0f, 62.0f, 154.0f, 19.0f, 83.0f, 12.0f, 12.0f}, new float[]{0.0f, 0.0f, 44.0f, 66.0f, 29.0f, 159.0f, 63.0f, 190.0f, 108.0f, 188.0f, 73.0f, 133.0f, 82.0f, 50.0f}, new float[]{45.0f, 51.0f, 53.0f, 132.0f, 3.0f, 179.0f, 47.0f, 190.0f, 91.0f, 152.0f, 77.0f, 68.0f, 131.0f, 4.0f}, new float[]{0.0f, 0.0f, 50.0f, 69.0f, 27.0f, 157.0f, 66.0f, 202.0f, 107.0f, 189.0f, 69.0f, 133.0f, 85.0f, 63.0f}, new float[]{0.0f, 0.0f, 23.0f, 44.0f, 17.0f, 85.0f, 39.0f, 117.0f, 90.0f, 120.0f, 51.0f, 73.0f, 56.0f, 37.0f}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[][] f4022f = {null, new float[]{157.0f, 324.0f, 99.0f, 277.0f, 101.0f, 239.0f, 141.0f, 213.0f, 150.0f, 172.0f, 113.0f, 159.0f, 50.0f, 183.0f, 20.0f, 168.0f, 13.0f, 137.0f, 16.0f, 101.0f, 42.0f, 76.0f, 87.0f, 64.0f, 149.0f, 76.0f, 195.0f, 60.0f, 210.0f, 30.0f}, new float[]{12.0f, 507.0f, 79.0f, 468.0f, 54.0f, 393.0f, 62.0f, 364.0f, 109.0f, 374.0f, 156.0f, 410.0f, 200.0f, 407.0f, 219.0f, 366.0f, 203.0f, 303.0f, 165.0f, 245.0f, 152.0f, 203.0f, 165.0f, 152.0f, 212.0f, 105.0f, 256.0f, 68.0f, 295.0f, 0.0f}, new float[]{74.0f, 886.0f, 120.0f, 831.0f, 130.0f, 768.0f, 104.0f, 704.0f, 82.0f, 648.0f, 85.0f, 592.0f, 106.0f, 538.0f, 146.0f, 488.0f, 191.0f, 449.0f, 218.0f, 406.0f, 222.0f, 347.0f, 192.0f, 303.0f, 86.0f, 205.0f, 56.0f, 174.0f, 25.0f, 127.0f, 8.0f, 78.0f, 12.0f, 26.0f}, new float[]{102.0f, 182.0f, 50.0f, 150.0f, 64.0f, 98.0f, 65.0f, 58.0f, 29.0f, 31.0f, 9.0f, 1.0f}, new float[]{12.0f, 175.0f, 65.0f, 156.0f, 69.0f, 112.0f, 58.0f, 68.0f, 80.0f, 45.0f, 125.0f, 26.0f, 128.0f, 5.0f}, new float[]{102.0f, 189.0f, 47.0f, 153.0f, 67.0f, 90.0f, 60.0f, 55.0f, 9.0f, 23.0f, 9.0f, 1.0f}, new float[]{79.0f, 113.0f, 38.0f, 85.0f, 41.0f, 53.0f, 32.0f, 33.0f, 9.0f, 21.0f, 3.0f, 4.0f}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f4023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f4024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f4025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4026d;

    public b(Image image, float[] fArr, float[] fArr2) {
        this.f4023a = image;
        this.f4024b = new g(d(image, fArr));
        this.f4025c = fArr2 == null ? null : d(image, fArr2);
    }

    public static boolean b(g gVar, float[] fArr) {
        for (int i10 = 0; i10 < fArr.length; i10 += 2) {
            if (gVar.a(fArr[i10], fArr[i10 + 1])) {
                return true;
            }
        }
        return false;
    }

    public static float[] c(float f10, float f11) {
        return new float[]{0.0f, 0.0f, 0.0f, f11, f10, f11, f10, 0.0f};
    }

    public static float[] d(Image image, float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        Vector2 vector2 = new Vector2();
        for (int i10 = 0; i10 < fArr.length; i10 += 2) {
            int i11 = i10 + 1;
            vector2.set(fArr[i10], fArr[i11]);
            image.localToParentCoordinates(vector2);
            fArr2[i10] = vector2.f33321x;
            fArr2[i11] = vector2.f33322y;
        }
        return fArr2;
    }

    public boolean a(b bVar) {
        return b(this.f4024b, bVar.f4024b.b()) || b(bVar.f4024b, this.f4024b.b());
    }
}
