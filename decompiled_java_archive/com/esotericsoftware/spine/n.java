package com.esotericsoftware.spine;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.m0;
import com.badlogic.gdx.utils.w;
/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final short[] f34634e = {0, 1, 2, 2, 3, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f34635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.badlogic.gdx.utils.o f34637c = new com.badlogic.gdx.utils.o(32);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m4.a f34638d = new m4.a();

    public void a(com.badlogic.gdx.graphics.g2d.a aVar, Skeleton skeleton) {
        int i10;
        boolean z10;
        Skeleton skeletonE;
        if (aVar instanceof m4.d) {
            c((m4.d) aVar, skeleton);
            return;
        }
        if (aVar instanceof com.badlogic.gdx.graphics.g2d.h) {
            b((com.badlogic.gdx.graphics.g2d.h) aVar, skeleton);
            return;
        }
        if (aVar == null) {
            throw new IllegalArgumentException("batch cannot be null.");
        }
        if (skeleton == null) {
            throw new IllegalArgumentException("skeleton cannot be null.");
        }
        boolean z11 = this.f34635a;
        boolean z12 = this.f34636b;
        float[] fArr = this.f34637c.f33692a;
        Color color = skeleton.f34454k;
        float f10 = color.f32886r;
        float f11 = color.f32885g;
        float f12 = color.f32884b;
        float f13 = color.f32883a;
        com.badlogic.gdx.utils.b<p> bVar = skeleton.f34447d;
        p[] pVarArr = bVar.f33588a;
        int i11 = bVar.f33589b;
        BlendMode blendMode = null;
        int i12 = 0;
        while (i12 < i11) {
            p pVar = pVarArr[i12];
            if (pVar.f34650b.A) {
                l4.b bVar2 = pVar.f34653e;
                if (bVar2 instanceof l4.j) {
                    l4.j jVar = (l4.j) bVar2;
                    i10 = i11;
                    jVar.e(pVar, fArr, 0, 5);
                    Color colorF = jVar.f();
                    Color colorB = pVar.b();
                    z10 = z11;
                    float f14 = colorF.f32883a * colorB.f32883a * f13 * 255.0f;
                    float f15 = z10 ? f14 : 255.0f;
                    BlendMode blendModeA = pVar.f34649a.a();
                    if (blendModeA != blendMode) {
                        if (blendModeA == BlendMode.additive && z10) {
                            blendMode = BlendMode.normal;
                            f14 = 0.0f;
                        } else {
                            blendMode = blendModeA;
                        }
                        blendMode.apply(aVar, z12);
                    }
                    float fD = w.d(((int) (colorB.f32886r * f10 * colorF.f32886r * f15)) | (((int) f14) << 24) | (((int) (((colorB.f32884b * f12) * colorF.f32884b) * f15)) << 16) | (((int) (((colorB.f32885g * f11) * colorF.f32885g) * f15)) << 8));
                    float[] fArrK = jVar.k();
                    int i13 = 2;
                    int i14 = 0;
                    while (i14 < 8) {
                        fArr[i13] = fD;
                        fArr[i13 + 1] = fArrK[i14];
                        fArr[i13 + 2] = fArrK[i14 + 1];
                        i14 += 2;
                        i13 += 5;
                    }
                    aVar.p(jVar.d().f(), fArr, 0, 20);
                } else {
                    i10 = i11;
                    z10 = z11;
                    if (bVar2 instanceof l4.e) {
                        throw new RuntimeException(aVar.getClass().getSimpleName() + " cannot perform clipping, PolygonSpriteBatch or TwoColorPolygonBatch is required.");
                    }
                    if (bVar2 instanceof l4.g) {
                        throw new RuntimeException(aVar.getClass().getSimpleName() + " cannot render meshes, PolygonSpriteBatch or TwoColorPolygonBatch is required.");
                    }
                    if ((bVar2 instanceof l4.k) && (skeletonE = ((l4.k) bVar2).e()) != null) {
                        a(aVar, skeletonE);
                    }
                }
            } else {
                i10 = i11;
                z10 = z11;
            }
            i12++;
            i11 = i10;
            z11 = z10;
        }
    }

    public void b(com.badlogic.gdx.graphics.g2d.h hVar, Skeleton skeleton) {
        int i10;
        Color colorP;
        p pVar;
        float[] fArr;
        float[] fArr2;
        Texture textureF;
        short[] sArr;
        Skeleton skeletonE;
        short[] sArr2;
        int i11;
        int i12;
        com.badlogic.gdx.graphics.g2d.h hVar2 = hVar;
        if (hVar2 == null) {
            throw new IllegalArgumentException("batch cannot be null.");
        }
        if (skeleton == null) {
            throw new IllegalArgumentException("skeleton cannot be null.");
        }
        boolean z10 = this.f34635a;
        boolean z11 = this.f34636b;
        Color color = skeleton.f34454k;
        float f10 = color.f32886r;
        float f11 = color.f32885g;
        float f12 = color.f32884b;
        float f13 = color.f32883a;
        com.badlogic.gdx.utils.b<p> bVar = skeleton.f34447d;
        p[] pVarArr = bVar.f33588a;
        int i13 = bVar.f33589b;
        Color color2 = null;
        BlendMode blendMode = null;
        float[] fArr3 = null;
        float[] fArr4 = null;
        short[] sArr3 = null;
        int i14 = 0;
        int i15 = 0;
        while (i14 < i13) {
            p pVar2 = pVarArr[i14];
            int i16 = i13;
            if (pVar2.f34650b.A) {
                int i17 = this.f34638d.h() ? 2 : 5;
                i10 = i14;
                l4.b bVar2 = pVar2.f34653e;
                colorP = color2;
                if (bVar2 instanceof l4.j) {
                    l4.j jVar = (l4.j) bVar2;
                    i15 = i17 << 2;
                    float[] fArr5 = this.f34637c.f33692a;
                    jVar.e(pVar2, fArr5, 0, i17);
                    short[] sArr4 = f34634e;
                    Texture textureF2 = jVar.d().f();
                    float[] fArrK = jVar.k();
                    colorP = jVar.f();
                    textureF = textureF2;
                    pVar = pVar2;
                    fArr = fArr5;
                    fArr2 = fArrK;
                    sArr = sArr4;
                } else if (bVar2 instanceof l4.g) {
                    l4.g gVar = (l4.g) bVar2;
                    int iJ = gVar.j();
                    int i18 = (iJ >> 1) * i17;
                    float[] fArrL = this.f34637c.l(i18);
                    gVar.e(pVar2, 0, iJ, fArrL, 0, i17);
                    pVar = pVar2;
                    short[] sArrQ = gVar.q();
                    textureF = gVar.d().f();
                    float[] fArrR = gVar.r();
                    i15 = i18;
                    colorP = gVar.p();
                    fArr2 = fArrR;
                    sArr = sArrQ;
                    fArr = fArrL;
                } else {
                    pVar = pVar2;
                    if (bVar2 instanceof l4.e) {
                        this.f34638d.d(pVar, (l4.e) bVar2);
                    } else {
                        if ((bVar2 instanceof l4.k) && (skeletonE = ((l4.k) bVar2).e()) != null) {
                            b(hVar2, skeletonE);
                        }
                        fArr = fArr3;
                        fArr2 = fArr4;
                        textureF = null;
                        sArr = sArr3;
                        colorP = colorP;
                    }
                }
                if (textureF != null) {
                    Color colorB = pVar.b();
                    Texture texture = textureF;
                    float f14 = colorB.f32883a * f13 * colorP.f32883a * 255.0f;
                    float f15 = z10 ? f14 : 255.0f;
                    BlendMode blendModeA = pVar.f34649a.a();
                    if (blendModeA != blendMode) {
                        if (blendModeA == BlendMode.additive && z10) {
                            blendModeA = BlendMode.normal;
                            f14 = 0.0f;
                        }
                        blendMode = blendModeA;
                        blendMode.apply(hVar2, z11);
                    }
                    BlendMode blendMode2 = blendMode;
                    float fD = w.d((((int) f14) << 24) | (((int) (((colorB.f32884b * f12) * colorP.f32884b) * f15)) << 16) | (((int) (((colorB.f32885g * f11) * colorP.f32885g) * f15)) << 8) | ((int) (colorB.f32886r * f10 * colorP.f32886r * f15)));
                    if (this.f34638d.h()) {
                        sArr2 = sArr;
                        this.f34638d.e(fArr, sArr2, sArr.length, fArr2, fD, 0.0f, false);
                        com.badlogic.gdx.utils.o oVarG = this.f34638d.g();
                        m0 m0VarF = this.f34638d.f();
                        hVar2.d(texture, oVarG.f33692a, 0, oVarG.f33693b, m0VarF.f33686a, 0, m0VarF.f33687b);
                        i11 = i15;
                    } else {
                        int i19 = i15;
                        short[] sArr5 = sArr;
                        int i20 = 0;
                        int i21 = 2;
                        while (i21 < i19) {
                            fArr[i21] = fD;
                            fArr[i21 + 1] = fArr2[i20];
                            fArr[i21 + 2] = fArr2[i20 + 1];
                            i21 += 5;
                            i20 += 2;
                        }
                        i11 = i19;
                        hVar.d(texture, fArr, 0, i11, sArr5, 0, sArr5.length);
                        sArr2 = sArr5;
                    }
                    blendMode = blendMode2;
                } else {
                    colorP = colorP;
                    sArr2 = sArr;
                    z11 = z11;
                    f10 = f10;
                    i11 = i15;
                    z10 = z10;
                    pVar = pVar;
                }
                this.f34638d.c(pVar);
                i12 = i11;
                fArr3 = fArr;
                fArr4 = fArr2;
                color2 = colorP;
                i14 = i10 + 1;
                z10 = z10;
                i13 = i16;
                z11 = z11;
                f10 = f10;
                sArr3 = sArr2;
                i15 = i12;
                hVar2 = hVar;
            } else {
                this.f34638d.c(pVar2);
                i10 = i14;
                colorP = color2;
            }
            z11 = z11;
            f10 = f10;
            sArr2 = sArr3;
            i12 = i15;
            z10 = z10;
            color2 = colorP;
            i14 = i10 + 1;
            z10 = z10;
            i13 = i16;
            z11 = z11;
            f10 = f10;
            sArr3 = sArr2;
            i15 = i12;
            hVar2 = hVar;
        }
        this.f34638d.b();
    }

    public void c(m4.d dVar, Skeleton skeleton) {
        int i10;
        Color color;
        p pVar;
        float[] fArr;
        Texture textureF;
        float[] fArr2;
        int i11;
        Color colorP;
        Skeleton skeletonE;
        Color color2;
        short[] sArr;
        int i12;
        float f10;
        float f11;
        m4.d dVar2 = dVar;
        if (dVar2 == null) {
            throw new IllegalArgumentException("batch cannot be null.");
        }
        if (skeleton == null) {
            throw new IllegalArgumentException("skeleton cannot be null.");
        }
        boolean z10 = this.f34635a;
        boolean z11 = this.f34636b;
        dVar2.G(z10);
        Color color3 = skeleton.f34454k;
        float f12 = color3.f32886r;
        float f13 = color3.f32885g;
        float f14 = color3.f32884b;
        float f15 = color3.f32883a;
        com.badlogic.gdx.utils.b<p> bVar = skeleton.f34447d;
        p[] pVarArr = bVar.f33588a;
        int i13 = bVar.f33589b;
        Color color4 = null;
        BlendMode blendMode = null;
        float[] fArr3 = null;
        short[] sArrQ = null;
        float[] fArr4 = null;
        int i14 = 0;
        int i15 = 0;
        while (i14 < i13) {
            p pVar2 = pVarArr[i14];
            int i16 = i13;
            if (pVar2.f34650b.A) {
                int i17 = this.f34638d.h() ? 2 : 6;
                i10 = i14;
                l4.b bVar2 = pVar2.f34653e;
                color = color4;
                if (bVar2 instanceof l4.j) {
                    l4.j jVar = (l4.j) bVar2;
                    int i18 = i17 << 2;
                    float[] fArr5 = this.f34637c.f33692a;
                    jVar.e(pVar2, fArr5, 0, i17);
                    sArrQ = f34634e;
                    Texture textureF2 = jVar.d().f();
                    float[] fArrK = jVar.k();
                    colorP = jVar.f();
                    textureF = textureF2;
                    pVar = pVar2;
                    fArr = fArr5;
                    fArr2 = fArrK;
                    i11 = i18;
                } else if (bVar2 instanceof l4.g) {
                    l4.g gVar = (l4.g) bVar2;
                    int iJ = gVar.j();
                    int i19 = (iJ >> 1) * i17;
                    float[] fArrL = this.f34637c.l(i19);
                    gVar.e(pVar2, 0, iJ, fArrL, 0, i17);
                    pVar = pVar2;
                    sArrQ = gVar.q();
                    textureF = gVar.d().f();
                    float[] fArrR = gVar.r();
                    i11 = i19;
                    colorP = gVar.p();
                    fArr2 = fArrR;
                    fArr = fArrL;
                } else {
                    pVar = pVar2;
                    if (bVar2 instanceof l4.e) {
                        this.f34638d.d(pVar, (l4.e) bVar2);
                    } else {
                        if ((bVar2 instanceof l4.k) && (skeletonE = ((l4.k) bVar2).e()) != null) {
                            c(dVar2, skeletonE);
                        }
                        fArr = fArr3;
                        textureF = null;
                        fArr2 = fArr4;
                        i11 = i15;
                        colorP = color;
                    }
                }
                if (textureF != null) {
                    Color colorB = pVar.b();
                    Texture texture = textureF;
                    float f16 = 255.0f;
                    float f17 = colorP.f32883a * colorB.f32883a * f15 * 255.0f;
                    if (z10) {
                        f16 = f17;
                        f10 = f16;
                    } else {
                        f10 = f17;
                    }
                    BlendMode blendModeA = pVar.f34649a.a();
                    float fD = 0.0f;
                    if (blendModeA != blendMode) {
                        if (blendModeA == BlendMode.additive && z10) {
                            blendMode = BlendMode.normal;
                            f11 = 0.0f;
                        } else {
                            blendMode = blendModeA;
                            f11 = f10;
                        }
                        blendMode.apply(dVar2, z11);
                    } else {
                        f11 = f10;
                    }
                    BlendMode blendMode2 = blendMode;
                    float f18 = colorP.f32886r * f12 * f16;
                    float f19 = colorP.f32885g * f13 * f16;
                    float f20 = colorP.f32884b * f14 * f16;
                    float fD2 = w.d((((int) (colorB.f32884b * f20)) << 16) | (((int) f11) << 24) | (((int) (colorB.f32885g * f19)) << 8) | ((int) (colorB.f32886r * f18)));
                    Color colorC = pVar.c();
                    if (colorC != null) {
                        fD = w.d(((int) (f18 * colorC.f32886r)) | (((int) (colorC.f32884b * f20)) << 16) | (((int) (colorC.f32885g * f19)) << 8));
                    }
                    float f21 = fD;
                    if (this.f34638d.h()) {
                        sArr = sArrQ;
                        this.f34638d.e(fArr, sArr, sArrQ.length, fArr2, fD2, f21, true);
                        com.badlogic.gdx.utils.o oVarG = this.f34638d.g();
                        m0 m0VarF = this.f34638d.f();
                        color2 = colorP;
                        dVar.F(texture, oVarG.f33692a, 0, oVarG.f33693b, m0VarF.f33686a, 0, m0VarF.f33687b);
                        i11 = i11;
                    } else {
                        color2 = colorP;
                        int i20 = i11;
                        short[] sArr2 = sArrQ;
                        int i21 = 0;
                        int i22 = 2;
                        while (i22 < i20) {
                            fArr[i22] = fD2;
                            fArr[i22 + 1] = f21;
                            fArr[i22 + 2] = fArr2[i21];
                            fArr[i22 + 3] = fArr2[i21 + 1];
                            i22 += 6;
                            i21 += 2;
                        }
                        i11 = i20;
                        dVar.F(texture, fArr, 0, i11, sArr2, 0, sArr2.length);
                        sArr = sArr2;
                    }
                    blendMode = blendMode2;
                } else {
                    color2 = colorP;
                    sArr = sArrQ;
                    z10 = z10;
                    z11 = z11;
                    f12 = f12;
                    pVar = pVar;
                }
                this.f34638d.c(pVar);
                i12 = i11;
                color4 = color2;
                fArr3 = fArr;
                sArrQ = sArr;
                i14 = i10 + 1;
                z10 = z10;
                i13 = i16;
                z11 = z11;
                f12 = f12;
                fArr4 = fArr2;
                i15 = i12;
                dVar2 = dVar;
            } else {
                this.f34638d.c(pVar2);
                i10 = i14;
                color = color4;
            }
            z11 = z11;
            f12 = f12;
            fArr2 = fArr4;
            i12 = i15;
            color4 = color;
            z10 = z10;
            i14 = i10 + 1;
            z10 = z10;
            i13 = i16;
            z11 = z11;
            f12 = f12;
            fArr4 = fArr2;
            i15 = i12;
            dVar2 = dVar;
        }
        this.f34638d.b();
    }
}
