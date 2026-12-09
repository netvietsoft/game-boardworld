package com.badlogic.gdx.graphics;

import com.badlogic.gdx.utils.w;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
/* JADX INFO: loaded from: classes.dex */
public class Color {
    public static final Color BLACK;
    public static final Color BLUE;
    public static final Color BROWN;
    public static final Color CHARTREUSE;
    public static final Color CLEAR;
    public static final Color CLEAR_WHITE;
    public static final Color CORAL;
    public static final Color CYAN;
    public static final Color DARK_GRAY;
    public static final Color FIREBRICK;
    public static final Color FOREST;
    public static final Color GOLD;
    public static final Color GOLDENROD;
    public static final Color GRAY;
    public static final Color GREEN;
    public static final Color LIGHT_GRAY;
    public static final Color LIME;
    public static final Color MAGENTA;
    public static final Color MAROON;
    public static final Color NAVY;
    public static final Color OLIVE;
    public static final Color ORANGE;
    public static final Color PINK;
    public static final Color PURPLE;
    public static final Color RED;
    public static final Color ROYAL;
    public static final Color SALMON;
    public static final Color SCARLET;
    public static final Color SKY;
    public static final Color SLATE;
    public static final Color TAN;
    public static final Color TEAL;
    public static final Color VIOLET;
    public static final Color WHITE;
    public static final float WHITE_FLOAT_BITS;
    public static final Color YELLOW;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f32883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f32884b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32885g;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f32886r;

    static {
        Color color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        WHITE = color;
        LIGHT_GRAY = new Color(-1077952513);
        GRAY = new Color(2139062271);
        DARK_GRAY = new Color(1061109759);
        BLACK = new Color(0.0f, 0.0f, 0.0f, 1.0f);
        WHITE_FLOAT_BITS = color.toFloatBits();
        CLEAR = new Color(0.0f, 0.0f, 0.0f, 0.0f);
        CLEAR_WHITE = new Color(1.0f, 1.0f, 1.0f, 0.0f);
        BLUE = new Color(0.0f, 0.0f, 1.0f, 1.0f);
        NAVY = new Color(0.0f, 0.0f, 0.5f, 1.0f);
        ROYAL = new Color(1097458175);
        SLATE = new Color(1887473919);
        SKY = new Color(-2016482305);
        CYAN = new Color(0.0f, 1.0f, 1.0f, 1.0f);
        TEAL = new Color(0.0f, 0.5f, 0.5f, 1.0f);
        GREEN = new Color(16711935);
        CHARTREUSE = new Color(2147418367);
        LIME = new Color(852308735);
        FOREST = new Color(579543807);
        OLIVE = new Color(1804477439);
        YELLOW = new Color(-65281);
        GOLD = new Color(-2686721);
        GOLDENROD = new Color(-626712321);
        ORANGE = new Color(-5963521);
        BROWN = new Color(-1958407169);
        TAN = new Color(-759919361);
        FIREBRICK = new Color(-1306385665);
        RED = new Color(-16776961);
        SCARLET = new Color(-13361921);
        CORAL = new Color(-8433409);
        SALMON = new Color(-92245249);
        PINK = new Color(-9849601);
        MAGENTA = new Color(1.0f, 0.0f, 1.0f, 1.0f);
        PURPLE = new Color(-1608453889);
        VIOLET = new Color(-293409025);
        MAROON = new Color(-1339006721);
    }

    public Color() {
    }

    public static void abgr8888ToColor(Color color, int i10) {
        color.f32883a = (((-16777216) & i10) >>> 24) / 255.0f;
        color.f32884b = ((16711680 & i10) >>> 16) / 255.0f;
        color.f32885g = ((65280 & i10) >>> 8) / 255.0f;
        color.f32886r = (i10 & 255) / 255.0f;
    }

    public static int alpha(float f10) {
        return (int) (f10 * 255.0f);
    }

    public static int argb8888(float f10, float f11, float f12, float f13) {
        return (((int) (f10 * 255.0f)) << 24) | (((int) (f11 * 255.0f)) << 16) | (((int) (f12 * 255.0f)) << 8) | ((int) (f13 * 255.0f));
    }

    public static void argb8888ToColor(Color color, int i10) {
        color.f32883a = (((-16777216) & i10) >>> 24) / 255.0f;
        color.f32886r = ((16711680 & i10) >>> 16) / 255.0f;
        color.f32885g = ((65280 & i10) >>> 8) / 255.0f;
        color.f32884b = (i10 & 255) / 255.0f;
    }

    public static int luminanceAlpha(float f10, float f11) {
        return (((int) (f10 * 255.0f)) << 8) | ((int) (f11 * 255.0f));
    }

    public static int rgb565(float f10, float f11, float f12) {
        return (((int) (f10 * 31.0f)) << 11) | (((int) (f11 * 63.0f)) << 5) | ((int) (f12 * 31.0f));
    }

    public static void rgb565ToColor(Color color, int i10) {
        color.f32886r = ((63488 & i10) >>> 11) / 31.0f;
        color.f32885g = ((i10 & 2016) >>> 5) / 63.0f;
        color.f32884b = (i10 & 31) / 31.0f;
    }

    public static int rgb888(float f10, float f11, float f12) {
        return (((int) (f10 * 255.0f)) << 16) | (((int) (f11 * 255.0f)) << 8) | ((int) (f12 * 255.0f));
    }

    public static void rgb888ToColor(Color color, int i10) {
        color.f32886r = ((16711680 & i10) >>> 16) / 255.0f;
        color.f32885g = ((65280 & i10) >>> 8) / 255.0f;
        color.f32884b = (i10 & 255) / 255.0f;
    }

    public static int rgba4444(float f10, float f11, float f12, float f13) {
        return (((int) (f10 * 15.0f)) << 12) | (((int) (f11 * 15.0f)) << 8) | (((int) (f12 * 15.0f)) << 4) | ((int) (f13 * 15.0f));
    }

    public static void rgba4444ToColor(Color color, int i10) {
        color.f32886r = ((61440 & i10) >>> 12) / 15.0f;
        color.f32885g = ((i10 & 3840) >>> 8) / 15.0f;
        color.f32884b = ((i10 & PsExtractor.VIDEO_STREAM_MASK) >>> 4) / 15.0f;
        color.f32883a = (i10 & 15) / 15.0f;
    }

    public static int rgba8888(float f10, float f11, float f12, float f13) {
        return (((int) (f10 * 255.0f)) << 24) | (((int) (f11 * 255.0f)) << 16) | (((int) (f12 * 255.0f)) << 8) | ((int) (f13 * 255.0f));
    }

    public static void rgba8888ToColor(Color color, int i10) {
        color.f32886r = (((-16777216) & i10) >>> 24) / 255.0f;
        color.f32885g = ((16711680 & i10) >>> 16) / 255.0f;
        color.f32884b = ((65280 & i10) >>> 8) / 255.0f;
        color.f32883a = (i10 & 255) / 255.0f;
    }

    public static int toIntBits(int i10, int i11, int i12, int i13) {
        return i10 | (i11 << 8) | (i12 << 16) | (i13 << 24);
    }

    public static Color valueOf(String str) {
        return valueOf(str, new Color());
    }

    public Color add(Color color) {
        this.f32886r += color.f32886r;
        this.f32885g += color.f32885g;
        this.f32884b += color.f32884b;
        this.f32883a += color.f32883a;
        return clamp();
    }

    public Color clamp() {
        float f10 = this.f32886r;
        if (f10 < 0.0f) {
            this.f32886r = 0.0f;
        } else if (f10 > 1.0f) {
            this.f32886r = 1.0f;
        }
        float f11 = this.f32885g;
        if (f11 < 0.0f) {
            this.f32885g = 0.0f;
        } else if (f11 > 1.0f) {
            this.f32885g = 1.0f;
        }
        float f12 = this.f32884b;
        if (f12 < 0.0f) {
            this.f32884b = 0.0f;
        } else if (f12 > 1.0f) {
            this.f32884b = 1.0f;
        }
        float f13 = this.f32883a;
        if (f13 < 0.0f) {
            this.f32883a = 0.0f;
            return this;
        }
        if (f13 > 1.0f) {
            this.f32883a = 1.0f;
        }
        return this;
    }

    public Color cpy() {
        return new Color(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && toIntBits() == ((Color) obj).toIntBits();
    }

    public Color fromHsv(float f10, float f11, float f12) {
        float f13 = ((f10 / 60.0f) + 6.0f) % 6.0f;
        int i10 = (int) f13;
        float f14 = f13 - i10;
        float f15 = (1.0f - f11) * f12;
        float f16 = (1.0f - (f11 * f14)) * f12;
        float f17 = (1.0f - (f11 * (1.0f - f14))) * f12;
        if (i10 == 0) {
            this.f32886r = f12;
            this.f32885g = f17;
            this.f32884b = f15;
        } else if (i10 == 1) {
            this.f32886r = f16;
            this.f32885g = f12;
            this.f32884b = f15;
        } else if (i10 == 2) {
            this.f32886r = f15;
            this.f32885g = f12;
            this.f32884b = f17;
        } else if (i10 == 3) {
            this.f32886r = f15;
            this.f32885g = f16;
            this.f32884b = f12;
        } else if (i10 != 4) {
            this.f32886r = f12;
            this.f32885g = f15;
            this.f32884b = f16;
        } else {
            this.f32886r = f17;
            this.f32885g = f15;
            this.f32884b = f12;
        }
        return clamp();
    }

    public int hashCode() {
        float f10 = this.f32886r;
        int iA = (f10 != 0.0f ? w.a(f10) : 0) * 31;
        float f11 = this.f32885g;
        int iA2 = (iA + (f11 != 0.0f ? w.a(f11) : 0)) * 31;
        float f12 = this.f32884b;
        int iA3 = (iA2 + (f12 != 0.0f ? w.a(f12) : 0)) * 31;
        float f13 = this.f32883a;
        return iA3 + (f13 != 0.0f ? w.a(f13) : 0);
    }

    public Color lerp(Color color, float f10) {
        float f11 = this.f32886r;
        this.f32886r = f11 + ((color.f32886r - f11) * f10);
        float f12 = this.f32885g;
        this.f32885g = f12 + ((color.f32885g - f12) * f10);
        float f13 = this.f32884b;
        this.f32884b = f13 + ((color.f32884b - f13) * f10);
        float f14 = this.f32883a;
        this.f32883a = f14 + (f10 * (color.f32883a - f14));
        return clamp();
    }

    public Color mul(Color color) {
        this.f32886r *= color.f32886r;
        this.f32885g *= color.f32885g;
        this.f32884b *= color.f32884b;
        this.f32883a *= color.f32883a;
        return clamp();
    }

    public Color premultiplyAlpha() {
        float f10 = this.f32886r;
        float f11 = this.f32883a;
        this.f32886r = f10 * f11;
        this.f32885g *= f11;
        this.f32884b *= f11;
        return this;
    }

    public Color set(Color color) {
        this.f32886r = color.f32886r;
        this.f32885g = color.f32885g;
        this.f32884b = color.f32884b;
        this.f32883a = color.f32883a;
        return this;
    }

    public Color sub(Color color) {
        this.f32886r -= color.f32886r;
        this.f32885g -= color.f32885g;
        this.f32884b -= color.f32884b;
        this.f32883a -= color.f32883a;
        return clamp();
    }

    public float toFloatBits() {
        return w.d((((int) (this.f32883a * 255.0f)) << 24) | (((int) (this.f32884b * 255.0f)) << 16) | (((int) (this.f32885g * 255.0f)) << 8) | ((int) (this.f32886r * 255.0f)));
    }

    public float[] toHsv(float[] fArr) {
        float fMax = Math.max(Math.max(this.f32886r, this.f32885g), this.f32884b);
        float fMin = Math.min(Math.min(this.f32886r, this.f32885g), this.f32884b);
        float f10 = fMax - fMin;
        if (f10 == 0.0f) {
            fArr[0] = 0.0f;
        } else {
            float f11 = this.f32886r;
            if (fMax == f11) {
                fArr[0] = ((((this.f32885g - this.f32884b) * 60.0f) / f10) + 360.0f) % 360.0f;
            } else {
                float f12 = this.f32885g;
                if (fMax == f12) {
                    fArr[0] = (((this.f32884b - f11) * 60.0f) / f10) + 120.0f;
                } else {
                    fArr[0] = (((f11 - f12) * 60.0f) / f10) + 240.0f;
                }
            }
        }
        if (fMax > 0.0f) {
            fArr[1] = 1.0f - (fMin / fMax);
        } else {
            fArr[1] = 0.0f;
        }
        fArr[2] = fMax;
        return fArr;
    }

    public String toString() {
        String hexString = Integer.toHexString((((int) (this.f32886r * 255.0f)) << 24) | (((int) (this.f32885g * 255.0f)) << 16) | (((int) (this.f32884b * 255.0f)) << 8) | ((int) (this.f32883a * 255.0f)));
        while (hexString.length() < 8) {
            hexString = "0" + hexString;
        }
        return hexString;
    }

    public Color(int i10) {
        rgba8888ToColor(this, i10);
    }

    public static int argb8888(Color color) {
        return ((int) (color.f32884b * 255.0f)) | (((int) (color.f32883a * 255.0f)) << 24) | (((int) (color.f32886r * 255.0f)) << 16) | (((int) (color.f32885g * 255.0f)) << 8);
    }

    public static int rgb565(Color color) {
        return ((int) (color.f32884b * 31.0f)) | (((int) (color.f32886r * 31.0f)) << 11) | (((int) (color.f32885g * 63.0f)) << 5);
    }

    public static int rgb888(Color color) {
        return ((int) (color.f32884b * 255.0f)) | (((int) (color.f32886r * 255.0f)) << 16) | (((int) (color.f32885g * 255.0f)) << 8);
    }

    public static int rgba4444(Color color) {
        return ((int) (color.f32883a * 15.0f)) | (((int) (color.f32886r * 15.0f)) << 12) | (((int) (color.f32885g * 15.0f)) << 8) | (((int) (color.f32884b * 15.0f)) << 4);
    }

    public static int rgba8888(Color color) {
        return ((int) (color.f32883a * 255.0f)) | (((int) (color.f32886r * 255.0f)) << 24) | (((int) (color.f32885g * 255.0f)) << 16) | (((int) (color.f32884b * 255.0f)) << 8);
    }

    public static Color valueOf(String str, Color color) {
        if (str.charAt(0) == '#') {
            str = str.substring(1);
        }
        color.f32886r = Integer.parseInt(str.substring(0, 2), 16) / 255.0f;
        color.f32885g = Integer.parseInt(str.substring(2, 4), 16) / 255.0f;
        color.f32884b = Integer.parseInt(str.substring(4, 6), 16) / 255.0f;
        color.f32883a = str.length() != 8 ? 1.0f : Integer.parseInt(str.substring(6, 8), 16) / 255.0f;
        return color;
    }

    public int toIntBits() {
        return (((int) (this.f32883a * 255.0f)) << 24) | (((int) (this.f32884b * 255.0f)) << 16) | (((int) (this.f32885g * 255.0f)) << 8) | ((int) (this.f32886r * 255.0f));
    }

    public static float toFloatBits(int i10, int i11, int i12, int i13) {
        return w.d(i10 | (i11 << 8) | (i12 << 16) | (i13 << 24));
    }

    public Color(float f10, float f11, float f12, float f13) {
        this.f32886r = f10;
        this.f32885g = f11;
        this.f32884b = f12;
        this.f32883a = f13;
        clamp();
    }

    public static float toFloatBits(float f10, float f11, float f12, float f13) {
        return w.d(((int) (f10 * 255.0f)) | (((int) (f11 * 255.0f)) << 8) | (((int) (f12 * 255.0f)) << 16) | (((int) (f13 * 255.0f)) << 24));
    }

    public static void abgr8888ToColor(Color color, float f10) {
        int iB = w.b(f10);
        color.f32883a = (((-16777216) & iB) >>> 24) / 255.0f;
        color.f32884b = ((16711680 & iB) >>> 16) / 255.0f;
        color.f32885g = ((65280 & iB) >>> 8) / 255.0f;
        color.f32886r = (iB & 255) / 255.0f;
    }

    public Color set(Color color, float f10) {
        this.f32886r = color.f32886r;
        this.f32885g = color.f32885g;
        this.f32884b = color.f32884b;
        this.f32883a = com.badlogic.gdx.math.f.e(f10, 0.0f, 1.0f);
        return this;
    }

    public Color add(float f10, float f11, float f12, float f13) {
        this.f32886r += f10;
        this.f32885g += f11;
        this.f32884b += f12;
        this.f32883a += f13;
        return clamp();
    }

    public Color lerp(float f10, float f11, float f12, float f13, float f14) {
        float f15 = this.f32886r;
        this.f32886r = f15 + ((f10 - f15) * f14);
        float f16 = this.f32885g;
        this.f32885g = f16 + ((f11 - f16) * f14);
        float f17 = this.f32884b;
        this.f32884b = f17 + ((f12 - f17) * f14);
        float f18 = this.f32883a;
        this.f32883a = f18 + (f14 * (f13 - f18));
        return clamp();
    }

    public Color mul(float f10) {
        this.f32886r *= f10;
        this.f32885g *= f10;
        this.f32884b *= f10;
        this.f32883a *= f10;
        return clamp();
    }

    public Color sub(float f10, float f11, float f12, float f13) {
        this.f32886r -= f10;
        this.f32885g -= f11;
        this.f32884b -= f12;
        this.f32883a -= f13;
        return clamp();
    }

    public Color set(float f10, float f11, float f12, float f13) {
        this.f32886r = f10;
        this.f32885g = f11;
        this.f32884b = f12;
        this.f32883a = f13;
        return clamp();
    }

    public Color(Color color) {
        set(color);
    }

    public Color mul(float f10, float f11, float f12, float f13) {
        this.f32886r *= f10;
        this.f32885g *= f11;
        this.f32884b *= f12;
        this.f32883a *= f13;
        return clamp();
    }

    public Color set(int i10) {
        rgba8888ToColor(this, i10);
        return this;
    }

    public Color fromHsv(float[] fArr) {
        return fromHsv(fArr[0], fArr[1], fArr[2]);
    }
}
