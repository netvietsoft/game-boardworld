package com.badlogic.gdx.graphics;

import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.n;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static float f32919h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Texture.TextureFilter f32922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Texture.TextureFilter f32923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Texture.TextureWrap f32924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Texture.TextureWrap f32925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32926g;

    public f(int i10, int i11) {
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
        this.f32922c = textureFilter;
        this.f32923d = textureFilter;
        Texture.TextureWrap textureWrap = Texture.TextureWrap.ClampToEdge;
        this.f32924e = textureWrap;
        this.f32925f = textureWrap;
        this.f32926g = 1.0f;
        this.f32920a = i10;
        this.f32921b = i11;
    }

    public static float F() {
        float f10 = f32919h;
        if (f10 > 0.0f) {
            return f10;
        }
        if (!d3.g.f64388b.b("GL_EXT_texture_filter_anisotropic")) {
            f32919h = 1.0f;
            return 1.0f;
        }
        FloatBuffer floatBufferE = BufferUtils.e(16);
        floatBufferE.position(0);
        floatBufferE.limit(floatBufferE.capacity());
        d3.g.f64394h.v(34047, floatBufferE);
        float f11 = floatBufferE.get(0);
        f32919h = f11;
        return f11;
    }

    public static void M(int i10, TextureData textureData) {
        N(i10, textureData, 0);
    }

    public static void N(int i10, TextureData textureData, int i11) {
        boolean z10;
        Pixmap pixmap;
        if (textureData == null) {
            return;
        }
        if (!textureData.b()) {
            textureData.a();
        }
        if (textureData.getType() == TextureData.TextureDataType.Custom) {
            textureData.h(i10);
            return;
        }
        Pixmap pixmapD = textureData.d();
        boolean zG = textureData.g();
        if (textureData.getFormat() != pixmapD.G()) {
            Pixmap pixmap2 = new Pixmap(pixmapD.M(), pixmapD.K(), textureData.getFormat());
            pixmap2.N(Pixmap.Blending.None);
            pixmap2.d(pixmapD, 0, 0, 0, 0, pixmapD.M(), pixmapD.K());
            if (textureData.g()) {
                pixmapD.dispose();
            }
            pixmap = pixmap2;
            z10 = true;
        } else {
            z10 = zG;
            pixmap = pixmapD;
        }
        d3.g.f64393g.q(3317, 1);
        if (textureData.f()) {
            j3.j.a(i10, pixmap, pixmap.M(), pixmap.K());
        } else {
            d3.g.f64393g.Q(i10, i11, pixmap.I(), pixmap.M(), pixmap.K(), 0, pixmap.H(), pixmap.J(), pixmap.L());
        }
        if (z10) {
            pixmap.dispose();
        }
    }

    public Texture.TextureFilter G() {
        return this.f32922c;
    }

    public void H(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2) {
        this.f32922c = textureFilter;
        this.f32923d = textureFilter2;
        u();
        d3.g.f64393g.C(this.f32920a, 10241, textureFilter.getGLEnum());
        d3.g.f64393g.C(this.f32920a, 10240, textureFilter2.getGLEnum());
    }

    public void I(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2) {
        this.f32924e = textureWrap;
        this.f32925f = textureWrap2;
        u();
        d3.g.f64393g.C(this.f32920a, 10242, textureWrap.getGLEnum());
        d3.g.f64393g.C(this.f32920a, 10243, textureWrap2.getGLEnum());
    }

    public float J(float f10, boolean z10) {
        float F = F();
        if (F == 1.0f) {
            return 1.0f;
        }
        float fMin = Math.min(f10, F);
        if (!z10 && com.badlogic.gdx.math.f.j(fMin, this.f32926g, 0.1f)) {
            return this.f32926g;
        }
        d3.g.f64394h.a0(3553, 34046, fMin);
        this.f32926g = fMin;
        return fMin;
    }

    public void K(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, boolean z10) {
        if (textureFilter != null && (z10 || this.f32922c != textureFilter)) {
            d3.g.f64393g.C(this.f32920a, 10241, textureFilter.getGLEnum());
            this.f32922c = textureFilter;
        }
        if (textureFilter2 != null) {
            if (z10 || this.f32923d != textureFilter2) {
                d3.g.f64393g.C(this.f32920a, 10240, textureFilter2.getGLEnum());
                this.f32923d = textureFilter2;
            }
        }
    }

    public void L(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2, boolean z10) {
        if (textureWrap != null && (z10 || this.f32924e != textureWrap)) {
            d3.g.f64393g.C(this.f32920a, 10242, textureWrap.getGLEnum());
            this.f32924e = textureWrap;
        }
        if (textureWrap2 != null) {
            if (z10 || this.f32925f != textureWrap2) {
                d3.g.f64393g.C(this.f32920a, 10243, textureWrap2.getGLEnum());
                this.f32925f = textureWrap2;
            }
        }
    }

    public void d() {
        int i10 = this.f32921b;
        if (i10 != 0) {
            d3.g.f64393g.k0(i10);
            this.f32921b = 0;
        }
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        d();
    }

    public Texture.TextureFilter o() {
        return this.f32923d;
    }

    public void u() {
        d3.g.f64393g.V(this.f32920a, this.f32921b);
    }
}
