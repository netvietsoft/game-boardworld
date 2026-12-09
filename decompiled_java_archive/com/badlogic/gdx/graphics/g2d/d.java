package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.f0;
import com.badlogic.gdx.utils.o;
import com.badlogic.gdx.utils.s;
/* JADX INFO: loaded from: classes.dex */
public class d implements f0.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f0<a> f33050f = new com.badlogic.gdx.utils.l(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.graphics.g2d.c
        @Override // com.badlogic.gdx.utils.l.a
        public final Object get() {
            return new d.a();
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final s f33051g = new s(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<a> f33052a = new com.badlogic.gdx.utils.b<>(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f33053b = new s(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33056e;

    public static class a implements f0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.badlogic.gdx.utils.b<BitmapFont.b> f33057a = new com.badlogic.gdx.utils.b<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o f33058b = new o();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f33059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f33060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f33061e;

        public void a(a aVar) {
            this.f33057a.b(aVar.f33057a);
            if (this.f33058b.i()) {
                this.f33058b.f33693b--;
            }
            this.f33058b.b(aVar.f33058b);
        }

        @Override // com.badlogic.gdx.utils.f0.a
        public void reset() {
            this.f33057a.clear();
            this.f33058b.e();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(this.f33057a.f33589b + 32);
            com.badlogic.gdx.utils.b<BitmapFont.b> bVar = this.f33057a;
            int i10 = bVar.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                sb.append((char) bVar.get(i11).f32954a);
            }
            sb.append(", ");
            sb.append(this.f33059c);
            sb.append(", ");
            sb.append(this.f33060d);
            sb.append(", ");
            sb.append(this.f33061e);
            return sb.toString();
        }
    }

    public final void a(float f10, int i10) {
        if ((i10 & 8) == 0) {
            boolean z10 = (i10 & 1) != 0;
            com.badlogic.gdx.utils.b<a> bVar = this.f33052a;
            a[] aVarArr = bVar.f33588a;
            int i11 = bVar.f33589b;
            for (int i12 = 0; i12 < i11; i12++) {
                a aVar = aVarArr[i12];
                float f11 = aVar.f33059c;
                float f12 = f10 - aVar.f33061e;
                if (z10) {
                    f12 *= 0.5f;
                }
                aVar.f33059c = f11 + f12;
            }
        }
    }

    public final void b(BitmapFont.a aVar) {
        com.badlogic.gdx.utils.b<a> bVar = this.f33052a;
        a[] aVarArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        float fMax = 0.0f;
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar2 = aVarArr[i11];
            float[] fArr = aVar2.f33058b.f33692a;
            float f10 = aVar2.f33059c + fArr[0];
            com.badlogic.gdx.utils.b<BitmapFont.b> bVar2 = aVar2.f33057a;
            BitmapFont.b[] bVarArr = bVar2.f33588a;
            int i12 = bVar2.f33589b;
            float fMax2 = 0.0f;
            int i13 = 0;
            while (i13 < i12) {
                fMax2 = Math.max(fMax2, c(bVarArr[i13], aVar) + f10);
                i13++;
                f10 += fArr[i13];
            }
            float fMax3 = Math.max(f10, fMax2);
            float f11 = aVar2.f33059c;
            float f12 = fMax3 - f11;
            aVar2.f33061e = f12;
            fMax = Math.max(fMax, f11 + f12);
        }
        this.f33055d = fMax;
    }

    public final float c(BitmapFont.b bVar, BitmapFont.a aVar) {
        int i10;
        if (bVar.f32967n) {
            i10 = bVar.f32965l;
        } else {
            i10 = bVar.f32963j + bVar.f32957d;
        }
        return (i10 * aVar.f32943o) - aVar.f32934f;
    }

    public final float d(com.badlogic.gdx.utils.b<BitmapFont.b> bVar, BitmapFont.a aVar) {
        BitmapFont.b bVarFirst = bVar.first();
        return (bVarFirst.f32967n ? 0.0f : (-bVarFirst.f32963j) * aVar.f32943o) - aVar.f32936h;
    }

    public final int e(CharSequence charSequence, int i10, int i11) {
        if (i10 == i11) {
            return -1;
        }
        char cCharAt = charSequence.charAt(i10);
        int i12 = 0;
        if (cCharAt != '#') {
            if (cCharAt == '[') {
                return -2;
            }
            if (cCharAt == ']') {
                s sVar = f33051g;
                if (sVar.f33719b > 1) {
                    sVar.h();
                }
                return 0;
            }
            for (int i13 = i10 + 1; i13 < i11; i13++) {
                if (charSequence.charAt(i13) == ']') {
                    Color colorA = com.badlogic.gdx.graphics.b.a(charSequence.subSequence(i10, i13).toString());
                    if (colorA == null) {
                        return -1;
                    }
                    f33051g.a(colorA.toIntBits());
                    return i13 - i10;
                }
            }
            return -1;
        }
        for (int i14 = i10 + 1; i14 < i11; i14++) {
            char cCharAt2 = charSequence.charAt(i14);
            if (cCharAt2 == ']') {
                if (i14 < i10 + 2 || i14 > i10 + 9) {
                    break;
                    break;
                }
                int i15 = i14 - i10;
                if (i15 < 8) {
                    i12 = (i12 << ((9 - i15) << 2)) | 255;
                }
                f33051g.a(Integer.reverseBytes(i12));
                return i15;
            }
            int i16 = (i12 << 4) + cCharAt2;
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                i12 = i16 - 48;
            } else if (cCharAt2 >= 'A' && cCharAt2 <= 'F') {
                i12 = i16 - 55;
            } else {
                if (cCharAt2 < 'a' || cCharAt2 > 'f') {
                    break;
                }
                i12 = i16 - 87;
            }
        }
        return -1;
    }

    public final void f(BitmapFont.a aVar, a aVar2) {
        BitmapFont.b bVarPeek = aVar2.f33057a.peek();
        if (bVarPeek.f32967n) {
            return;
        }
        o oVar = aVar2.f33058b;
        oVar.f33692a[oVar.f33693b - 1] = c(bVarPeek, aVar);
    }

    public void g(BitmapFont bitmapFont, CharSequence charSequence) {
        h(bitmapFont, charSequence, 0, charSequence.length(), bitmapFont.getColor(), 0.0f, 8, false, null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0200  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:52:0x0103  */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0111  */
    /* JADX WARN: Code duplicated, block: B:57:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x01f7  */
    public void h(BitmapFont bitmapFont, CharSequence charSequence, int i10, int i11, Color color, float f10, int i12, boolean z10, String str) {
        BitmapFont.a aVar;
        int i13;
        int i14;
        int i15;
        f0<a> f0Var;
        a aVarObtain;
        int i16;
        int i17;
        BitmapFont.b bVar;
        float f11;
        int i18;
        boolean z11;
        int i19;
        BitmapFont.b bVarPeek;
        int i20;
        int i21;
        float fG;
        int iE;
        int i22;
        d dVar = this;
        CharSequence charSequence2 = charSequence;
        int i23 = i11;
        dVar.reset();
        BitmapFont.a aVar2 = bitmapFont.data;
        int i24 = i10;
        if (i24 == i23) {
            dVar.f33056e = aVar2.f32938j;
            return;
        }
        float fMax = z10 ? Math.max(f10, aVar2.f32949u * 3.0f) : f10;
        boolean z12 = z10 || str != null;
        int intBits = color.toIntBits();
        dVar.f33053b.b(0, intBits);
        boolean z13 = aVar2.f32945q;
        if (z13) {
            f33051g.a(intBits);
        }
        float f12 = aVar2.f32941m;
        int i25 = intBits;
        int iG = i25;
        int i26 = 0;
        a aVarK = null;
        BitmapFont.b bVar2 = null;
        int i27 = 1;
        float f13 = 0.0f;
        int i28 = i24;
        loop0: while (true) {
            if (i24 != i23) {
                i13 = i24 + 1;
                aVar = aVar2;
                char cCharAt = charSequence2.charAt(i24);
                int i29 = i24;
                if (cCharAt != '\n') {
                    if (cCharAt == '[' && z13) {
                        int iE2 = dVar.e(charSequence2, i13, i23);
                        if (iE2 >= 0) {
                            i13 += iE2 + 1;
                            if (i13 == i23) {
                                i14 = i29;
                                i26 = i27;
                            } else {
                                i14 = i29;
                                iG = f33051g.g();
                            }
                        } else {
                            if (iE2 == -2) {
                                i24 = i29 + 2;
                            }
                            aVar2 = aVar;
                        }
                    }
                    i24 = i13;
                    aVar2 = aVar;
                } else {
                    i14 = i29;
                    i15 = i27;
                    f0Var = f33050f;
                    aVarObtain = f0Var.obtain();
                    i16 = i14;
                    aVarObtain.f33059c = 0.0f;
                    aVarObtain.f33060d = f13;
                    float f14 = f13;
                    i17 = iG;
                    bVar = bVar2;
                    f11 = f14;
                    i18 = i25;
                    aVar2 = aVar;
                    z11 = z12;
                    aVar2.c(aVarObtain, charSequence2, i28, i16, bVar);
                    dVar.f33054c += aVarObtain.f33057a.f33589b;
                    if (i17 != i18) {
                        s sVar = dVar.f33053b;
                        i19 = 2;
                        iE = sVar.e(sVar.f33719b - 2);
                        i22 = dVar.f33054c;
                        if (iE == i22) {
                            s sVar2 = dVar.f33053b;
                            sVar2.k(sVar2.f33719b - 1, i17);
                        } else {
                            dVar.f33053b.a(i22);
                            dVar.f33053b.a(i17);
                        }
                        i18 = i17;
                    } else {
                        i19 = 2;
                    }
                    if (aVarObtain.f33057a.f33589b == 0) {
                        f0Var.free(aVarObtain);
                        if (aVarK == null) {
                            i20 = i27;
                            bVarPeek = bVar;
                        }
                        if (i15 != 0) {
                            if (i16 == i28) {
                                f11 += aVar2.f32942n * f12;
                            } else {
                                f11 += f12;
                            }
                            bVarPeek = null;
                            aVarK = null;
                        }
                        charSequence2 = charSequence;
                        z12 = z11;
                        i27 = i20;
                        i25 = i18;
                        iG = i17;
                        i28 = i13;
                        f13 = f11;
                        dVar = this;
                        i23 = i11;
                        bVar2 = bVarPeek;
                        i24 = i28;
                    } else if (aVarK == null) {
                        dVar.f33052a.a(aVarObtain);
                        aVarK = aVarObtain;
                    } else {
                        aVarK.a(aVarObtain);
                        f0Var.free(aVarObtain);
                    }
                    if (i15 == 0 || i26 != 0) {
                        dVar.f(aVar2, aVarK);
                        bVarPeek = null;
                    } else {
                        bVarPeek = aVarK.f33057a.peek();
                    }
                    if (z11 || aVarK.f33057a.f33589b == 0 || (i15 == 0 && i26 == 0)) {
                        i20 = i27;
                        bVarPeek = bVarPeek;
                    } else {
                        float fG2 = aVarK.f33058b.g() + aVarK.f33058b.h(i27);
                        int i30 = i19;
                        while (i30 < aVarK.f33058b.f33693b) {
                            BitmapFont.b bVar3 = bVarPeek;
                            int i31 = i30 - 1;
                            if ((dVar.c(aVarK.f33057a.get(i31), aVar2) + fG2) - 1.0E-4f <= fMax) {
                                fG = fG2 + aVarK.f33058b.f33692a[i30];
                                i21 = 1;
                            } else {
                                if (str != null) {
                                    dVar.j(aVar2, aVarK, fMax, str);
                                    f13 = f11;
                                    break loop0;
                                }
                                int iD = aVar2.d(aVarK.f33057a, i30);
                                if ((iD != 0 || aVarK.f33059c != 0.0f) && iD < aVarK.f33057a.f33589b) {
                                    i31 = iD;
                                }
                                aVarK = dVar.k(aVar2, aVarK, i31);
                                if (aVarK == null) {
                                    bVarPeek = bVar3;
                                    break;
                                }
                                dVar.f33052a.a(aVarK);
                                float f15 = f11 + f12;
                                aVarK.f33059c = 0.0f;
                                aVarK.f33060d = f15;
                                i21 = 1;
                                fG = aVarK.f33058b.g() + aVarK.f33058b.h(1);
                                i30 = 1;
                                f11 = f15;
                            }
                            i30 += i21;
                            dVar = this;
                            bVarPeek = bVar3;
                            fG2 = fG;
                        }
                        i20 = 1;
                    }
                    if (i15 != 0) {
                        if (i16 == i28) {
                            f11 += aVar2.f32942n * f12;
                        } else {
                            f11 += f12;
                        }
                        bVarPeek = null;
                        aVarK = null;
                    }
                    charSequence2 = charSequence;
                    z12 = z11;
                    i27 = i20;
                    i25 = i18;
                    iG = i17;
                    i28 = i13;
                    f13 = f11;
                    dVar = this;
                    i23 = i11;
                    bVar2 = bVarPeek;
                    i24 = i28;
                }
            } else {
                if (i28 == i23) {
                    break;
                }
                i26 = i27;
                aVar = aVar2;
                i13 = i24;
                i14 = i23;
            }
            i15 = 0;
            f0Var = f33050f;
            aVarObtain = f0Var.obtain();
            i16 = i14;
            aVarObtain.f33059c = 0.0f;
            aVarObtain.f33060d = f13;
            float f16 = f13;
            i17 = iG;
            bVar = bVar2;
            f11 = f16;
            i18 = i25;
            aVar2 = aVar;
            z11 = z12;
            aVar2.c(aVarObtain, charSequence2, i28, i16, bVar);
            dVar.f33054c += aVarObtain.f33057a.f33589b;
            if (i17 != i18) {
                s sVar3 = dVar.f33053b;
                i19 = 2;
                iE = sVar3.e(sVar3.f33719b - 2);
                i22 = dVar.f33054c;
                if (iE == i22) {
                    s sVar4 = dVar.f33053b;
                    sVar4.k(sVar4.f33719b - 1, i17);
                } else {
                    dVar.f33053b.a(i22);
                    dVar.f33053b.a(i17);
                }
                i18 = i17;
            } else {
                i19 = 2;
            }
            if (aVarObtain.f33057a.f33589b == 0) {
                f0Var.free(aVarObtain);
                if (aVarK == null) {
                    i20 = i27;
                    bVarPeek = bVar;
                }
                if (i15 != 0) {
                    if (i16 == i28) {
                        f11 += aVar2.f32942n * f12;
                    } else {
                        f11 += f12;
                    }
                    bVarPeek = null;
                    aVarK = null;
                }
                charSequence2 = charSequence;
                z12 = z11;
                i27 = i20;
                i25 = i18;
                iG = i17;
                i28 = i13;
                f13 = f11;
                dVar = this;
                i23 = i11;
                bVar2 = bVarPeek;
                i24 = i28;
            } else if (aVarK == null) {
                dVar.f33052a.a(aVarObtain);
                aVarK = aVarObtain;
            } else {
                aVarK.a(aVarObtain);
                f0Var.free(aVarObtain);
            }
            if (i15 == 0) {
                dVar.f(aVar2, aVarK);
                bVarPeek = null;
            } else {
                dVar.f(aVar2, aVarK);
                bVarPeek = null;
            }
            if (z11) {
                i20 = i27;
                bVarPeek = bVarPeek;
            } else {
                i20 = i27;
                bVarPeek = bVarPeek;
            }
            if (i15 != 0) {
                if (i16 == i28) {
                    f11 += aVar2.f32942n * f12;
                } else {
                    f11 += f12;
                }
                bVarPeek = null;
                aVarK = null;
            }
            charSequence2 = charSequence;
            z12 = z11;
            i27 = i20;
            i25 = i18;
            iG = i17;
            i28 = i13;
            f13 = f11;
            dVar = this;
            i23 = i11;
            bVar2 = bVarPeek;
            i24 = i28;
        }
        dVar.f33056e = aVar2.f32938j + Math.abs(f13);
        dVar.b(aVar2);
        dVar.a(fMax, i12);
        if (z13) {
            f33051g.c();
        }
    }

    public void i(BitmapFont bitmapFont, CharSequence charSequence, Color color, float f10, int i10, boolean z10) {
        h(bitmapFont, charSequence, 0, charSequence.length(), color, f10, i10, z10, null);
    }

    public final void j(BitmapFont.a aVar, a aVar2, float f10, String str) {
        int i10 = aVar2.f33057a.f33589b;
        a aVarObtain = f33050f.obtain();
        aVar.c(aVarObtain, str, 0, str.length(), null);
        int i11 = aVarObtain.f33058b.f33693b;
        float f11 = 0.0f;
        if (i11 > 0) {
            f(aVar, aVarObtain);
            o oVar = aVarObtain.f33058b;
            float[] fArr = oVar.f33692a;
            int i12 = oVar.f33693b;
            for (int i13 = 1; i13 < i12; i13++) {
                f11 += fArr[i13];
            }
        }
        float f12 = f10 - f11;
        float f13 = aVar2.f33059c;
        float[] fArr2 = aVar2.f33058b.f33692a;
        int i14 = 0;
        while (i14 < aVar2.f33058b.f33693b) {
            f13 += fArr2[i14];
            if (f13 > f12) {
                break;
            } else {
                i14++;
            }
        }
        if (i14 > 1) {
            aVar2.f33057a.G(i14 - 1);
            aVar2.f33058b.n(i14);
            f(aVar, aVar2);
            o oVar2 = aVarObtain.f33058b;
            int i15 = oVar2.f33693b;
            if (i15 > 0) {
                aVar2.f33058b.c(oVar2, 1, i15 - 1);
            }
        } else {
            aVar2.f33057a.clear();
            aVar2.f33058b.e();
            aVar2.f33058b.b(aVarObtain.f33058b);
        }
        int i16 = i10 - aVar2.f33057a.f33589b;
        if (i16 > 0) {
            this.f33054c -= i16;
            if (aVar.f32945q) {
                while (true) {
                    s sVar = this.f33053b;
                    int i17 = sVar.f33719b;
                    if (i17 <= 2 || sVar.e(i17 - 2) < this.f33054c) {
                        break;
                    }
                    this.f33053b.f33719b -= 2;
                }
            }
        }
        aVar2.f33057a.b(aVarObtain.f33057a);
        this.f33054c += str.length();
        f33050f.free(aVarObtain);
    }

    public final a k(BitmapFont.a aVar, a aVar2, int i10) {
        a aVarObtain;
        int i11;
        com.badlogic.gdx.utils.b<BitmapFont.b> bVar = aVar2.f33057a;
        int i12 = bVar.f33589b;
        o oVar = aVar2.f33058b;
        int i13 = i10;
        while (i13 > 0 && aVar.g((char) bVar.get(i13 - 1).f32954a)) {
            i13--;
        }
        while (i10 < i12 && aVar.g((char) bVar.get(i10).f32954a)) {
            i10++;
        }
        if (i10 < i12) {
            aVarObtain = f33050f.obtain();
            com.badlogic.gdx.utils.b<BitmapFont.b> bVar2 = aVarObtain.f33057a;
            bVar2.c(bVar, 0, i13);
            bVar.u(0, i10 - 1);
            aVar2.f33057a = bVar2;
            aVarObtain.f33057a = bVar;
            o oVar2 = aVarObtain.f33058b;
            oVar2.c(oVar, 0, i13 + 1);
            oVar.j(1, i10);
            oVar.f33692a[0] = d(bVar, aVar);
            aVar2.f33058b = oVar2;
            aVarObtain.f33058b = oVar;
            int i14 = aVar2.f33057a.f33589b;
            int i15 = aVarObtain.f33057a.f33589b;
            int i16 = (i12 - i14) - i15;
            int i17 = this.f33054c - i16;
            this.f33054c = i17;
            if (aVar.f32945q && i16 > 0) {
                int i18 = i17 - i15;
                for (int i19 = this.f33053b.f33719b - 2; i19 >= 2; i19 -= 2) {
                    int iE = this.f33053b.e(i19);
                    if (iE <= i18) {
                        break;
                    }
                    this.f33053b.k(i19, iE - i16);
                }
            }
        } else {
            bVar.G(i13);
            oVar.n(i13 + 1);
            int i20 = i10 - i13;
            if (i20 > 0) {
                this.f33054c -= i20;
                if (aVar.f32945q) {
                    s sVar = this.f33053b;
                    if (sVar.e(sVar.f33719b - 2) > this.f33054c) {
                        int iG = this.f33053b.g();
                        while (true) {
                            s sVar2 = this.f33053b;
                            int iE2 = sVar2.e(sVar2.f33719b - 2);
                            i11 = this.f33054c;
                            if (iE2 <= i11) {
                                break;
                            }
                            this.f33053b.f33719b -= 2;
                        }
                        s sVar3 = this.f33053b;
                        sVar3.k(sVar3.f33719b - 2, i11);
                        s sVar4 = this.f33053b;
                        sVar4.k(sVar4.f33719b - 1, iG);
                    }
                }
            }
            aVarObtain = null;
        }
        if (i13 != 0) {
            f(aVar, aVar2);
            return aVarObtain;
        }
        f33050f.free(aVar2);
        this.f33052a.pop();
        return aVarObtain;
    }

    @Override // com.badlogic.gdx.utils.f0.a
    public void reset() {
        f33050f.freeAll(this.f33052a);
        this.f33052a.clear();
        this.f33053b.c();
        this.f33054c = 0;
        this.f33055d = 0.0f;
        this.f33056e = 0.0f;
    }

    public String toString() {
        if (this.f33052a.f33589b == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append(this.f33055d);
        sb.append('x');
        sb.append(this.f33056e);
        sb.append('\n');
        int i10 = this.f33052a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            sb.append(this.f33052a.get(i11).toString());
            sb.append('\n');
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }
}
