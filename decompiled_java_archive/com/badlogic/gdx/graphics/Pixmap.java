package com.badlogic.gdx.graphics;

import com.badlogic.gdx.graphics.g2d.Gdx2DPixmap;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.n;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Pixmap implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Gdx2DPixmap f32899c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32901e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Blending f32897a = Blending.SourceOver;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Filter f32898b = Filter.BiLinear;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32900d = 0;

    public enum Blending {
        None,
        SourceOver
    }

    public enum Filter {
        NearestNeighbour,
        BiLinear
    }

    public enum Format {
        Alpha,
        Intensity,
        LuminanceAlpha,
        RGB565,
        RGBA4444,
        RGB888,
        RGBA8888;

        public static Format fromGdx2DPixmapFormat(int i10) {
            if (i10 == 1) {
                return Alpha;
            }
            if (i10 == 2) {
                return LuminanceAlpha;
            }
            if (i10 == 5) {
                return RGB565;
            }
            if (i10 == 6) {
                return RGBA4444;
            }
            if (i10 == 3) {
                return RGB888;
            }
            if (i10 == 4) {
                return RGBA8888;
            }
            throw new GdxRuntimeException("Unknown Gdx2DPixmap Format: " + i10);
        }

        public static int toGdx2DPixmapFormat(Format format) {
            if (format == Alpha || format == Intensity) {
                return 1;
            }
            if (format == LuminanceAlpha) {
                return 2;
            }
            if (format == RGB565) {
                return 5;
            }
            if (format == RGBA4444) {
                return 6;
            }
            if (format == RGB888) {
                return 3;
            }
            if (format == RGBA8888) {
                return 4;
            }
            throw new GdxRuntimeException("Unknown Format: " + format);
        }

        public static int toGlFormat(Format format) {
            return Gdx2DPixmap.Q(toGdx2DPixmapFormat(format));
        }

        public static int toGlType(Format format) {
            return Gdx2DPixmap.R(toGdx2DPixmapFormat(format));
        }
    }

    public Pixmap(int i10, int i11, Format format) {
        this.f32899c = new Gdx2DPixmap(i10, i11, Format.toGdx2DPixmapFormat(format));
        setColor(0.0f, 0.0f, 0.0f, 0.0f);
        F();
    }

    public void F() {
        this.f32899c.d(this.f32900d);
    }

    public Format G() {
        return Format.fromGdx2DPixmapFormat(this.f32899c.H());
    }

    public int H() {
        return this.f32899c.J();
    }

    public int I() {
        return this.f32899c.K();
    }

    public int J() {
        return this.f32899c.L();
    }

    public int K() {
        return this.f32899c.M();
    }

    public ByteBuffer L() {
        if (this.f32901e) {
            throw new GdxRuntimeException("Pixmap already disposed");
        }
        return this.f32899c.N();
    }

    public int M() {
        return this.f32899c.O();
    }

    public void N(Blending blending) {
        this.f32897a = blending;
        this.f32899c.P(blending == Blending.None ? 0 : 1);
    }

    public void d(Pixmap pixmap, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f32899c.F(pixmap.f32899c, i12, i13, i10, i11, i14, i15);
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        if (this.f32901e) {
            d3.g.f64387a.b("Pixmap", "Pixmap already disposed!");
        } else {
            this.f32899c.dispose();
            this.f32901e = true;
        }
    }

    public void o(Pixmap pixmap, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f32899c.G(pixmap.f32899c, i10, i11, i12, i13, i14, i15, i16, i17);
    }

    public void setColor(float f10, float f11, float f12, float f13) {
        this.f32900d = Color.rgba8888(f10, f11, f12, f13);
    }

    public void setColor(Color color) {
        this.f32900d = Color.rgba8888(color.f32886r, color.f32885g, color.f32884b, color.f32883a);
    }

    public Pixmap(i3.a aVar) {
        try {
            byte[] bArrM = aVar.m();
            this.f32899c = new Gdx2DPixmap(bArrM, 0, bArrM.length, 0);
        } catch (Exception e10) {
            throw new GdxRuntimeException("Couldn't load file: " + aVar, e10);
        }
    }
}
