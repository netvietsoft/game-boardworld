package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.a;
import com.badlogic.gdx.graphics.g2d.n;
/* JADX INFO: loaded from: classes3.dex */
public class TiledDrawable extends TextureRegionDrawable {
    private int align;
    private final Color color;
    private float scale;

    public TiledDrawable() {
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scale = 1.0f;
        this.align = 12;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable, com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable, com.badlogic.gdx.scenes.scene2d.utils.Drawable
    public void draw(a aVar, float f10, float f11, float f12, float f13) {
        float fZ = aVar.z();
        aVar.setColor(aVar.getColor().mul(this.color));
        draw(aVar, getRegion(), f10, f11, f12, f13, this.scale, this.align);
        aVar.m(fZ);
    }

    public int getAlign() {
        return this.align;
    }

    public Color getColor() {
        return this.color;
    }

    public float getScale() {
        return this.scale;
    }

    public void setAlign(int i10) {
        this.align = i10;
    }

    public void setScale(float f10) {
        this.scale = f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable
    public TiledDrawable tint(Color color) {
        TiledDrawable tiledDrawable = new TiledDrawable(this);
        tiledDrawable.color.set(color);
        tiledDrawable.setLeftWidth(getLeftWidth());
        tiledDrawable.setRightWidth(getRightWidth());
        tiledDrawable.setTopHeight(getTopHeight());
        tiledDrawable.setBottomHeight(getBottomHeight());
        return tiledDrawable;
    }

    public TiledDrawable(n nVar) {
        super(nVar);
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scale = 1.0f;
        this.align = 12;
    }

    public static void draw(a aVar, n nVar, float f10, float f11, float f12, float f13, float f14, int i10) {
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        int i11;
        int i12;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        float f29;
        Texture texture;
        int i13;
        float f30;
        float f31;
        float f32;
        int i14;
        int i15;
        float f33;
        float f34;
        float f35;
        float f36;
        Texture texture2;
        float f37;
        Texture texture3;
        float f38;
        float f39;
        float f40;
        float f41;
        float f42;
        float f43;
        float fC = nVar.c() * f14;
        float fB = nVar.b() * f14;
        Texture textureF = nVar.f();
        float fS = textureF.S() * f14;
        float fQ = textureF.Q() * f14;
        float fG = nVar.g();
        float fI = nVar.i();
        float fH = nVar.h();
        float fJ = nVar.j();
        float f44 = f12 / fC;
        int i16 = (int) f44;
        int i17 = 1;
        if (com.badlogic.gdx.utils.a.d(i10)) {
            f16 = f12 - (i16 * fC);
            f15 = 0.0f;
        } else if (com.badlogic.gdx.utils.a.e(i10)) {
            f15 = f12 - (i16 * fC);
            f16 = 0.0f;
        } else {
            if (i16 != 0) {
                if (i16 % 2 != 1) {
                    i16--;
                }
                f15 = (f12 - (i16 * fC)) * 0.5f;
            } else {
                f15 = 0.0f;
            }
            f16 = f15;
        }
        float f45 = f13 / fB;
        int i18 = (int) f45;
        if (com.badlogic.gdx.utils.a.f(i10)) {
            f17 = f13 - (i18 * fB);
            f18 = 0.0f;
        } else if (com.badlogic.gdx.utils.a.a(i10)) {
            f18 = f13 - (i18 * fB);
            f17 = 0.0f;
        } else {
            if (i18 != 0) {
                if (i18 % 2 != 1) {
                    i18--;
                }
                f17 = (f13 - (i18 * fB)) * 0.5f;
            } else {
                f17 = 0.0f;
            }
            f18 = f17;
        }
        if (f15 > 0.0f) {
            float f46 = fH - (f15 / fS);
            if (f17 > 0.0f) {
                aVar.D(textureF, f10, f11, f15, f17, f46, fI + (f17 / fQ), fH, fI);
                f21 = f17;
                f43 = f11 + f21;
            } else {
                f21 = f17;
                f43 = f11;
            }
            if (i18 == 0 && com.badlogic.gdx.utils.a.c(i10)) {
                float f47 = (fJ - fI) * 0.5f * (1.0f - f45);
                aVar.D(textureF, f10, f43, f15, f13, f46, fJ - f47, fH, fI + f47);
                f24 = f43 + f13;
            } else {
                float f48 = f43;
                int i19 = 0;
                while (i19 < i18) {
                    float f49 = fS;
                    int i20 = i18;
                    float f50 = fI;
                    Texture texture4 = textureF;
                    float f51 = f15;
                    float f52 = fJ;
                    aVar.D(texture4, f10, f48, f51, fB, f46, f52, fH, f50);
                    textureF = texture4;
                    f15 = f51;
                    fI = f50;
                    f48 += fB;
                    i19++;
                    i18 = i20;
                    fJ = f52;
                    i17 = i17;
                    fS = f49;
                }
                f24 = f48;
            }
            f19 = fS;
            i11 = i17;
            i12 = i18;
            float f53 = fJ;
            if (f18 > 0.0f) {
                float f54 = f18;
                aVar.D(textureF, f10, f24, f15, f54, f46, f53, fH, f53 - (f18 / fQ));
                f22 = f54;
                f20 = f15;
                f23 = f53;
            } else {
                f22 = f18;
                f20 = f15;
                f23 = f53;
            }
        } else {
            f19 = fS;
            i11 = 1;
            i12 = i18;
            f20 = f15;
            f21 = f17;
            fI = fI;
            f22 = f18;
            f23 = fJ;
            f24 = f11;
        }
        if (f21 > 0.0f) {
            float f55 = f10 + f20;
            float f56 = fI + (f21 / fQ);
            if (i16 == 0 && com.badlogic.gdx.utils.a.b(i10)) {
                float f57 = (fH - fG) * 0.5f * (1.0f - f44);
                float f58 = fI;
                f42 = f21;
                aVar.D(textureF, f55, f11, f12, f42, fG + f57, f56, fH - f57, f58);
                f27 = f58;
            } else {
                f42 = f21;
                int i21 = 0;
                while (i21 < i16) {
                    float f59 = fG;
                    float f60 = f44;
                    Texture texture5 = textureF;
                    float f61 = f42;
                    int i22 = i16;
                    float f62 = f55;
                    aVar.D(texture5, f62, f11, fC, f61, f59, f56, fH, fI);
                    f55 = f62 + fC;
                    i21++;
                    fG = f59;
                    i16 = i22;
                    f45 = f45;
                    f42 = f61;
                    textureF = texture5;
                    f44 = f60;
                }
                f27 = fI;
            }
            f25 = fG;
            f29 = f44;
            f26 = f45;
            texture = textureF;
            f28 = f42;
            i13 = i16;
            f24 = f11;
        } else {
            f25 = fG;
            f26 = f45;
            f27 = fI;
            f28 = f21;
            f29 = f44;
            texture = textureF;
            i13 = i16;
        }
        float f63 = f10 + f20;
        if (i13 == 0 && com.badlogic.gdx.utils.a.b(i10)) {
            float f64 = (fH - f25) * 0.5f * (1.0f - f29);
            float f65 = f25 + f64;
            f32 = fH - f64;
            f30 = f12;
            f31 = f65;
            i14 = i11;
        } else {
            f30 = fC;
            f31 = f25;
            f32 = fH;
            i14 = i13;
        }
        if (i12 == 0 && com.badlogic.gdx.utils.a.c(i10)) {
            float f66 = (f23 - f27) * 0.5f * (1.0f - f26);
            f35 = f27 + f66;
            f33 = f13;
            f34 = f23 - f66;
            i15 = i11;
        } else {
            i15 = i12;
            f33 = fB;
            f34 = f23;
            f35 = f27;
        }
        float f67 = f63;
        int i23 = 0;
        while (i23 < i14) {
            f24 = f11 + f28;
            int i24 = 0;
            while (i24 < i15) {
                int i25 = i13;
                Texture texture6 = texture;
                aVar.D(texture6, f67, f24, f30, f33, f31, f34, f32, f35);
                f24 += f33;
                i24++;
                i13 = i25;
                texture = texture6;
            }
            f67 += f30;
            i23++;
            i13 = i13;
            texture = texture;
        }
        int i26 = i13;
        Texture texture7 = texture;
        int i27 = i26;
        if (f22 > 0.0f) {
            float f68 = f23 - (f22 / fQ);
            if (i27 == 0 && com.badlogic.gdx.utils.a.b(i10)) {
                float f69 = (fH - f25) * 0.5f * (1.0f - f29);
                float f70 = f23;
                aVar.D(texture7, f63, f24, f12, f22, f25 + f69, f70, fH - f69, f68);
                f67 = f63 + f12;
                f36 = f25;
                texture2 = texture7;
                f37 = f70;
            } else {
                float f71 = f23;
                float f72 = f22;
                float f73 = f63;
                int i28 = 0;
                while (i28 < i27) {
                    Texture texture8 = texture7;
                    float f74 = f72;
                    aVar.D(texture8, f73, f24, fC, f74, f25, f71, fH, f68);
                    f73 += fC;
                    i28++;
                    texture7 = texture8;
                    i27 = i27;
                    f25 = f25;
                    f72 = f74;
                }
                f36 = f25;
                texture2 = texture7;
                f22 = f72;
                f37 = f71;
                f67 = f73;
            }
        } else {
            f36 = f25;
            texture2 = texture7;
            f37 = f23;
        }
        if (f16 > 0.0f) {
            float f75 = f36 + (f16 / f19);
            if (f21 > 0.0f) {
                texture3 = texture2;
                f38 = f16;
                float f76 = f27;
                float f77 = f28;
                aVar.D(texture3, f67, f11, f38, f77, f36, f27 + (f28 / fQ), f75, f76);
                f39 = f76;
                f40 = f11 + f77;
            } else {
                texture3 = texture2;
                f38 = f16;
                f39 = f27;
                f40 = f11;
            }
            if (i12 == 0 && com.badlogic.gdx.utils.a.c(i10)) {
                float f78 = (f37 - f39) * 0.5f * (1.0f - f26);
                aVar.D(texture3, f67, f40, f38, f13, f36, f37 - f78, f75, f39 + f78);
                f41 = f40 + f13;
            } else {
                float f79 = f40;
                int i29 = 0;
                while (i29 < i12) {
                    float f80 = f39;
                    Texture texture9 = texture3;
                    float f81 = f37;
                    float f82 = f67;
                    aVar.D(texture9, f82, f79, f38, fB, f36, f81, f75, f80);
                    f39 = f80;
                    texture3 = texture9;
                    f67 = f82;
                    f79 += fB;
                    i29++;
                    f37 = f81;
                }
                f41 = f79;
            }
            float f83 = f37;
            if (f22 > 0.0f) {
                aVar.D(texture3, f67, f41, f38, f22, f36, f83, f75, f83 - (f22 / fQ));
            }
        }
    }

    public TiledDrawable(TextureRegionDrawable textureRegionDrawable) {
        super(textureRegionDrawable);
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scale = 1.0f;
        this.align = 12;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable, com.badlogic.gdx.scenes.scene2d.utils.TransformDrawable
    public void draw(a aVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        throw new UnsupportedOperationException();
    }
}
