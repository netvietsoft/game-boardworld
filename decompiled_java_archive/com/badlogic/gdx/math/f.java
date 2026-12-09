package com.badlogic.gdx.math;

import com.applovin.shadow.okhttp3.internal.http2.Http2;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Random f33397a = new RandomXS128();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final float[] f33398a = new float[Http2.INITIAL_MAX_FRAME_SIZE];

        static {
            for (int i10 = 0; i10 < 16384; i10++) {
                f33398a[i10] = (float) Math.sin(((i10 + 0.5f) / 16384.0f) * 6.2831855f);
            }
            float[] fArr = f33398a;
            fArr[0] = 0.0f;
            fArr[4096] = 1.0f;
            fArr[8192] = 0.0f;
            fArr[12288] = -1.0f;
        }
    }

    public static float a(float f10, float f11) {
        float f12 = f10 / f11;
        if (f12 != f12) {
            f12 = f10 == f11 ? 1.0f : -1.0f;
        } else {
            float f13 = f12 - f12;
            if (f13 != f13) {
                f11 = 0.0f;
            }
        }
        if (f11 > 0.0f) {
            return c(f12);
        }
        if (f11 < 0.0f) {
            return f10 >= 0.0f ? c(f12) + 3.1415927f : c(f12) - 3.1415927f;
        }
        if (f10 > 0.0f) {
            return f11 + 1.5707964f;
        }
        return f10 < 0.0f ? f11 - 1.5707964f : f11 + f10;
    }

    public static float b(float f10, float f11) {
        float f12;
        double d10;
        double d11;
        double d12;
        float f13 = f10 / f11;
        if (f13 != f13) {
            f13 = f10 == f11 ? 1.0f : -1.0f;
        } else {
            float f14 = f13 - f13;
            if (f14 != f14) {
                f11 = 0.0f;
            }
        }
        if (f11 > 0.0f) {
            if (f10 >= 0.0f) {
                d12 = d(f13);
            } else {
                d10 = d(f13);
                d11 = 360.0d;
            }
            return (float) d12;
        }
        if (f11 >= 0.0f) {
            if (f10 > 0.0f) {
                f12 = 90.0f;
            } else {
                if (f10 >= 0.0f) {
                    return f11 + f10;
                }
                f12 = 270.0f;
            }
            return f11 + f12;
        }
        d10 = d(f13);
        d11 = 180.0d;
        d12 = d10 + d11;
        return (float) d12;
    }

    public static float c(double d10) {
        double dAbs = Math.abs(d10);
        double d11 = (dAbs - 1.0d) / (dAbs + 1.0d);
        double d12 = d11 * d11;
        double d13 = d11 * d12;
        double d14 = d13 * d12;
        double d15 = d14 * d12;
        double d16 = d15 * d12;
        return (float) (Math.signum(d10) * (((((((d11 * 0.99997726d) - (d13 * 0.33262347d)) + (d14 * 0.19354346d)) - (d15 * 0.11643287d)) + (d16 * 0.05265332d)) - ((d12 * d16) * 0.0117212d)) + 0.7853981633974483d));
    }

    public static double d(double d10) {
        double dAbs = Math.abs(d10);
        double d11 = (dAbs - 1.0d) / (dAbs + 1.0d);
        double d12 = d11 * d11;
        double d13 = d11 * d12;
        double d14 = d13 * d12;
        double d15 = d14 * d12;
        double d16 = d15 * d12;
        return Math.signum(d10) * (((((((d11 * 57.2944766070562d) - (d13 * 19.05792099799635d)) + (d14 * 11.089223410359068d)) - (d15 * 6.6711120475953765d)) + (d16 * 3.016813013351768d)) - ((d12 * d16) * 0.6715752908287405d)) + 45.0d);
    }

    public static float e(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    public static int f(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    public static float g(float f10) {
        return a.f33398a[((int) ((f10 + 1.5707964f) * 2607.5945f)) & 16383];
    }

    public static float h(float f10) {
        return a.f33398a[((int) ((f10 + 90.0f) * 45.511112f)) & 16383];
    }

    public static boolean i(float f10, float f11) {
        return Math.abs(f10 - f11) <= 1.0E-6f;
    }

    public static boolean j(float f10, float f11, float f12) {
        return Math.abs(f10 - f11) <= f12;
    }

    public static boolean k(int i10) {
        return i10 != 0 && (i10 & (i10 + (-1))) == 0;
    }

    public static boolean l(float f10) {
        return Math.abs(f10) <= 1.0E-6f;
    }

    public static boolean m(float f10, float f11) {
        return Math.abs(f10) <= f11;
    }

    public static float n(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public static float o(float f10, float f11, float f12) {
        return (((f10 + (((((((f11 - f10) % 360.0f) + 360.0f) + 180.0f) % 360.0f) - 180.0f) * f12)) % 360.0f) + 360.0f) % 360.0f;
    }

    public static int p(int i10) {
        if (i10 == 0) {
            return 1;
        }
        int i11 = i10 - 1;
        int i12 = i11 | (i11 >> 1);
        int i13 = i12 | (i12 >> 2);
        int i14 = i13 | (i13 >> 4);
        int i15 = i14 | (i14 >> 8);
        return (i15 | (i15 >> 16)) + 1;
    }

    public static float q() {
        return f33397a.nextFloat();
    }

    public static float r(float f10) {
        return f33397a.nextFloat() * f10;
    }

    public static float s(float f10, float f11) {
        return f10 + (f33397a.nextFloat() * (f11 - f10));
    }

    public static int t(int i10) {
        return f33397a.nextInt(i10 + 1);
    }

    public static int u(int i10, int i11) {
        return i10 + f33397a.nextInt((i11 - i10) + 1);
    }

    public static boolean v() {
        return f33397a.nextBoolean();
    }

    public static int w(float f10) {
        return (int) (f10 + 0.5f);
    }

    public static float x(float f10) {
        return a.f33398a[((int) (f10 * 2607.5945f)) & 16383];
    }

    public static float y(float f10) {
        return a.f33398a[((int) (f10 * 45.511112f)) & 16383];
    }
}
