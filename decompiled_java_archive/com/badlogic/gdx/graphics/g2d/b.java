package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.p;
import com.badlogic.gdx.utils.s;
import com.badlogic.gdx.utils.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Color f33035n = new Color(1.0f, 1.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BitmapFont f33036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33037b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f33042g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f33044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[][] f33045j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f33046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s[] f33047l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f33048m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<d> f33038c = new com.badlogic.gdx.utils.b<>(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p<d> f33039d = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Color f33043h = new Color(1.0f, 1.0f, 1.0f, 1.0f);

    public class a extends p<d> {
        public a() {
        }

        @Override // com.badlogic.gdx.utils.f0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d newObject() {
            return new d();
        }
    }

    public b(BitmapFont bitmapFont, boolean z10) {
        this.f33036a = bitmapFont;
        this.f33037b = z10;
        int i10 = bitmapFont.regions.f33589b;
        if (i10 == 0) {
            throw new IllegalArgumentException("The specified font must contain at least one texture page.");
        }
        this.f33045j = new float[i10][];
        this.f33046k = new int[i10];
        if (i10 > 1) {
            s[] sVarArr = new s[i10];
            this.f33047l = sVarArr;
            int length = sVarArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                this.f33047l[i11] = new s();
            }
        }
        this.f33048m = new int[i10];
    }

    public final void a(BitmapFont.b bVar, float f10, float f11, float f12) {
        BitmapFont.a aVar = this.f33036a.data;
        float f13 = aVar.f32943o;
        float f14 = aVar.f32944p;
        float fRound = f10 + (bVar.f32963j * f13);
        float fRound2 = f11 + (bVar.f32964k * f14);
        float fRound3 = bVar.f32957d * f13;
        float fRound4 = bVar.f32958e * f14;
        float f15 = bVar.f32959f;
        float f16 = bVar.f32961h;
        float f17 = bVar.f32960g;
        float f18 = bVar.f32962i;
        if (this.f33037b) {
            fRound = Math.round(fRound);
            fRound2 = Math.round(fRound2);
            fRound3 = Math.round(fRound3);
            fRound4 = Math.round(fRound4);
        }
        float f19 = fRound3 + fRound;
        float f20 = fRound4 + fRound2;
        int i10 = bVar.f32968o;
        int[] iArr = this.f33046k;
        int i11 = iArr[i10];
        iArr[i10] = i11 + 20;
        s[] sVarArr = this.f33047l;
        if (sVarArr != null) {
            s sVar = sVarArr[i10];
            int i12 = this.f33040e;
            this.f33040e = i12 + 1;
            sVar.a(i12);
        }
        float[] fArr = this.f33045j[i10];
        fArr[i11] = fRound;
        fArr[i11 + 1] = fRound2;
        fArr[i11 + 2] = f12;
        fArr[i11 + 3] = f15;
        fArr[i11 + 4] = f17;
        fArr[i11 + 5] = fRound;
        fArr[i11 + 6] = f20;
        fArr[i11 + 7] = f12;
        fArr[i11 + 8] = f15;
        fArr[i11 + 9] = f18;
        fArr[i11 + 10] = f19;
        fArr[i11 + 11] = f20;
        fArr[i11 + 12] = f12;
        fArr[i11 + 13] = f16;
        fArr[i11 + 14] = f18;
        fArr[i11 + 15] = f19;
        fArr[i11 + 16] = fRound2;
        fArr[i11 + 17] = f12;
        fArr[i11 + 18] = f16;
        fArr[i11 + 19] = f17;
    }

    public d b(CharSequence charSequence, float f10, float f11) {
        return e(charSequence, f10, f11, 0, charSequence.length(), 0.0f, 8, false, null);
    }

    public d c(CharSequence charSequence, float f10, float f11, float f12, int i10, boolean z10) {
        return e(charSequence, f10, f11, 0, charSequence.length(), f12, i10, z10, null);
    }

    public d d(CharSequence charSequence, float f10, float f11, int i10, int i11, float f12, int i12, boolean z10) {
        return e(charSequence, f10, f11, i10, i11, f12, i12, z10, null);
    }

    public d e(CharSequence charSequence, float f10, float f11, int i10, int i11, float f12, int i12, boolean z10, String str) {
        d dVarObtain = this.f33039d.obtain();
        dVarObtain.h(this.f33036a, charSequence, i10, i11, this.f33043h, f12, i12, z10, str);
        f(dVarObtain, f10, f11);
        return dVarObtain;
    }

    public void f(d dVar, float f10, float f11) {
        g(dVar, f10, f11 + this.f33036a.data.f32939k);
    }

    public final void g(d dVar, float f10, float f11) {
        int i10 = dVar.f33052a.f33589b;
        if (i10 == 0) {
            return;
        }
        int length = this.f33045j.length;
        int i11 = this.f33036a.regions.f33589b;
        if (length < i11) {
            n(i11);
        }
        this.f33038c.a(dVar);
        l(dVar);
        s sVar = dVar.f33053b;
        float fD = 0.0f;
        int iE = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            d.a aVar = dVar.f33052a.get(i14);
            com.badlogic.gdx.utils.b<BitmapFont.b> bVar = aVar.f33057a;
            BitmapFont.b[] bVarArr = bVar.f33588a;
            float[] fArr = aVar.f33058b.f33692a;
            float f12 = f10 + aVar.f33059c;
            float f13 = f11 + aVar.f33060d;
            int i15 = bVar.f33589b;
            int i16 = 0;
            while (i16 < i15) {
                int i17 = i12 + 1;
                if (i12 == iE) {
                    fD = w.d(sVar.e(i13 + 1));
                    i13 += 2;
                    iE = i13 < sVar.f33719b ? sVar.e(i13) : -1;
                }
                f12 += fArr[i16];
                a(bVarArr[i16], f12, f13, fD);
                i16++;
                i12 = i17;
            }
        }
        this.f33044i = Color.WHITE_FLOAT_BITS;
    }

    public void h() {
        this.f33041f = 0.0f;
        this.f33042g = 0.0f;
        this.f33039d.a();
        this.f33038c.clear();
        int length = this.f33046k.length;
        for (int i10 = 0; i10 < length; i10++) {
            s[] sVarArr = this.f33047l;
            if (sVarArr != null) {
                sVarArr[i10].c();
            }
            this.f33046k[i10] = 0;
        }
    }

    public void i(com.badlogic.gdx.graphics.g2d.a aVar) {
        com.badlogic.gdx.utils.b<n> regions = this.f33036a.getRegions();
        int length = this.f33045j.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f33046k[i10] > 0) {
                aVar.p(regions.get(i10).f(), this.f33045j[i10], 0, this.f33046k[i10]);
            }
        }
    }

    public Color j() {
        return this.f33043h;
    }

    public BitmapFont k() {
        return this.f33036a;
    }

    public final void l(d dVar) {
        if (this.f33045j.length == 1) {
            m(0, dVar.f33054c);
            return;
        }
        int[] iArr = this.f33048m;
        Arrays.fill(iArr, 0);
        int i10 = dVar.f33052a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            com.badlogic.gdx.utils.b<BitmapFont.b> bVar = dVar.f33052a.get(i11).f33057a;
            BitmapFont.b[] bVarArr = bVar.f33588a;
            int i12 = bVar.f33589b;
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = bVarArr[i13].f32968o;
                iArr[i14] = iArr[i14] + 1;
            }
        }
        int length = iArr.length;
        for (int i15 = 0; i15 < length; i15++) {
            m(i15, iArr[i15]);
        }
    }

    public final void m(int i10, int i11) {
        s[] sVarArr = this.f33047l;
        if (sVarArr != null) {
            s sVar = sVarArr[i10];
            if (i11 > sVar.f33718a.length) {
                sVar.d(i11 - sVar.f33719b);
            }
        }
        int i12 = this.f33046k[i10];
        int i13 = (i11 * 20) + i12;
        float[][] fArr = this.f33045j;
        float[] fArr2 = fArr[i10];
        if (fArr2 == null) {
            fArr[i10] = new float[i13];
        } else if (fArr2.length < i13) {
            float[] fArr3 = new float[i13];
            System.arraycopy(fArr2, 0, fArr3, 0, i12);
            this.f33045j[i10] = fArr3;
        }
    }

    public final void n(int i10) {
        float[][] fArr = new float[i10][];
        float[][] fArr2 = this.f33045j;
        int i11 = 0;
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
        this.f33045j = fArr;
        int[] iArr = new int[i10];
        int[] iArr2 = this.f33046k;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f33046k = iArr;
        s[] sVarArr = new s[i10];
        s[] sVarArr2 = this.f33047l;
        if (sVarArr2 != null) {
            int length = sVarArr2.length;
            System.arraycopy(sVarArr2, 0, sVarArr, 0, sVarArr2.length);
            i11 = length;
        }
        while (i11 < i10) {
            sVarArr[i11] = new s();
            i11++;
        }
        this.f33047l = sVarArr;
        this.f33048m = new int[i10];
    }

    public void o(float f10, float f11) {
        s(f10 - this.f33041f, f11 - this.f33042g);
    }

    public void p(d dVar, float f10, float f11) {
        h();
        f(dVar, f10, f11);
    }

    public void q(boolean z10) {
        this.f33037b = z10;
    }

    public void r(Color color) {
        b bVar = this;
        float floatBits = color.toFloatBits();
        if (bVar.f33044i == floatBits) {
            return;
        }
        bVar.f33044i = floatBits;
        float[][] fArr = bVar.f33045j;
        Color color2 = f33035n;
        int[] iArr = bVar.f33048m;
        int i10 = 0;
        Arrays.fill(iArr, 0);
        int i11 = bVar.f33038c.f33589b;
        int i12 = 0;
        while (i12 < i11) {
            d dVar = bVar.f33038c.get(i12);
            s sVar = dVar.f33053b;
            int i13 = dVar.f33052a.f33589b;
            float floatBits2 = 0.0f;
            int i14 = i10;
            int iE = i14;
            int i15 = iE;
            int i16 = i15;
            while (i14 < i13) {
                com.badlogic.gdx.utils.b<BitmapFont.b> bVar2 = dVar.f33052a.get(i14).f33057a;
                BitmapFont.b[] bVarArr = bVar2.f33588a;
                int i17 = bVar2.f33589b;
                int i18 = 0;
                while (i18 < i17) {
                    int i19 = i15 + 1;
                    if (i15 == iE) {
                        Color.abgr8888ToColor(color2, sVar.e(i16 + 1));
                        floatBits2 = color2.mul(color).toFloatBits();
                        i16 += 2;
                        iE = i16 < sVar.f33719b ? sVar.e(i16) : -1;
                    }
                    int i20 = i18;
                    int i21 = bVarArr[i18].f32968o;
                    int i22 = iArr[i21];
                    int i23 = i22 * 20;
                    iArr[i21] = i22 + 1;
                    float[] fArr2 = fArr[i21];
                    fArr2[i23 + 2] = floatBits2;
                    fArr2[i23 + 7] = floatBits2;
                    fArr2[i23 + 12] = floatBits2;
                    fArr2[i23 + 17] = floatBits2;
                    i18 = i20 + 1;
                    i15 = i19;
                }
                i14++;
            }
            i12++;
            bVar = this;
            i10 = 0;
        }
    }

    public void s(float f10, float f11) {
        if (f10 == 0.0f && f11 == 0.0f) {
            return;
        }
        if (this.f33037b) {
            f10 = Math.round(f10);
            f11 = Math.round(f11);
        }
        this.f33041f += f10;
        this.f33042g += f11;
        float[][] fArr = this.f33045j;
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            float[] fArr2 = fArr[i10];
            int i11 = this.f33046k[i10];
            for (int i12 = 0; i12 < i11; i12 += 5) {
                fArr2[i12] = fArr2[i12] + f10;
                int i13 = i12 + 1;
                fArr2[i13] = fArr2[i13] + f11;
            }
        }
    }
}
