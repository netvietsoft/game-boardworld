package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.o;
import com.badlogic.gdx.utils.p0;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class BitmapFont implements com.badlogic.gdx.utils.n {
    private static final int LOG2_PAGE_SIZE = 9;
    private static final int PAGES = 128;
    private static final int PAGE_SIZE = 512;
    private final com.badlogic.gdx.graphics.g2d.b cache;
    final a data;
    private boolean flipped;
    boolean integer;
    private boolean ownsTexture;
    com.badlogic.gdx.utils.b<n> regions;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f32929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String[] f32930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public i3.a f32931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f32932d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f32933e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f32934f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f32935g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f32936h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f32937i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f32939k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f32940l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f32941m;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f32945q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f32946r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public b f32948t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f32949u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public char[] f32951w;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f32938j = 1.0f;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f32942n = 1.0f;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f32943o = 1.0f;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f32944p = 1.0f;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final b[][] f32947s = new b[128][];

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f32950v = 1.0f;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public char[] f32952x = {'x', 'e', 'a', 'o', 'n', 's', 'r', 'c', 'u', 'm', 'v', 'w', 'z'};

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public char[] f32953y = {'M', 'N', 'B', 'D', 'C', 'E', 'F', 'K', 'A', 'G', 'H', 'I', 'J', 'L', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

        public a(i3.a aVar, boolean z10) throws Throwable {
            this.f32931c = aVar;
            this.f32932d = z10;
            h(aVar, z10);
        }

        public b a() {
            for (b[] bVarArr : this.f32947s) {
                if (bVarArr != null) {
                    for (b bVar : bVarArr) {
                        if (bVar != null && bVar.f32958e != 0 && bVar.f32957d != 0) {
                            return bVar;
                        }
                    }
                }
            }
            throw new GdxRuntimeException("No glyphs found.");
        }

        public b b(char c10) {
            b[] bVarArr = this.f32947s[c10 / 512];
            if (bVarArr != null) {
                return bVarArr[c10 & 511];
            }
            return null;
        }

        public void c(d.a aVar, CharSequence charSequence, int i10, int i11, b bVar) {
            b bVarB;
            float fA;
            int i12 = i11 - i10;
            if (i12 == 0) {
                return;
            }
            boolean z10 = this.f32945q;
            float f10 = this.f32943o;
            com.badlogic.gdx.utils.b<b> bVar2 = aVar.f33057a;
            o oVar = aVar.f33058b;
            bVar2.k(i12);
            aVar.f33058b.f(i12 + 1);
            do {
                int i13 = i10 + 1;
                char cCharAt = charSequence.charAt(i10);
                if (cCharAt == '\r' || ((bVarB = b(cCharAt)) == null && (bVarB = this.f32948t) == null)) {
                    i10 = i13;
                } else {
                    bVar2.a(bVarB);
                    if (bVar == null) {
                        fA = bVarB.f32967n ? 0.0f : ((-bVarB.f32963j) * f10) - this.f32936h;
                    } else {
                        fA = (bVar.f32965l + bVar.a(cCharAt)) * f10;
                    }
                    oVar.a(fA);
                    i10 = (z10 && cCharAt == '[' && i13 < i11 && charSequence.charAt(i13) == '[') ? i10 + 2 : i13;
                    bVar = bVarB;
                }
            } while (i10 < i11);
            if (bVar != null) {
                oVar.a(bVar.f32967n ? bVar.f32965l * f10 : ((bVar.f32957d + bVar.f32963j) * f10) - this.f32934f);
            }
        }

        public int d(com.badlogic.gdx.utils.b<b> bVar, int i10) {
            int i11 = i10 - 1;
            b[] bVarArr = bVar.f33588a;
            char c10 = (char) bVarArr[i11].f32954a;
            if (g(c10)) {
                return i11;
            }
            if (f(c10)) {
                i11 = i10 - 2;
            }
            while (i11 > 0) {
                char c11 = (char) bVarArr[i11].f32954a;
                if (g(c11) || f(c11)) {
                    return i11 + 1;
                }
                i11--;
            }
            return 0;
        }

        public boolean e(char c10) {
            return (this.f32948t == null && b(c10) == null) ? false : true;
        }

        public boolean f(char c10) {
            char[] cArr = this.f32951w;
            if (cArr == null) {
                return false;
            }
            for (char c11 : cArr) {
                if (c10 == c11) {
                    return true;
                }
            }
            return false;
        }

        public boolean g(char c10) {
            return c10 == '\t' || c10 == '\n' || c10 == '\r' || c10 == ' ';
        }

        public void h(i3.a aVar, boolean z10) throws Throwable {
            int iMax;
            String line;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            BufferedReader bufferedReader;
            int i10;
            String str;
            if (this.f32930b != null) {
                throw new IllegalStateException("Already loaded.");
            }
            this.f32929a = aVar.i();
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(aVar.l()), 512);
            try {
                try {
                    String line2 = bufferedReader2.readLine();
                    try {
                        if (line2 == null) {
                            throw new GdxRuntimeException("File is empty.");
                        }
                        String strSubstring = line2.substring(line2.indexOf("padding=") + 8);
                        boolean z11 = false;
                        String[] strArrSplit = strSubstring.substring(0, strSubstring.indexOf(32)).split(",", 4);
                        if (strArrSplit.length != 4) {
                            throw new GdxRuntimeException("Invalid padding.");
                        }
                        this.f32933e = Integer.parseInt(strArrSplit[0]);
                        boolean z12 = true;
                        this.f32934f = Integer.parseInt(strArrSplit[1]);
                        this.f32935g = Integer.parseInt(strArrSplit[2]);
                        this.f32936h = Integer.parseInt(strArrSplit[3]);
                        float f16 = this.f32933e + this.f32935g;
                        String line3 = bufferedReader2.readLine();
                        if (line3 == null) {
                            throw new GdxRuntimeException("Missing common header.");
                        }
                        String[] strArrSplit2 = line3.split(" ", 9);
                        if (strArrSplit2.length < 3) {
                            throw new GdxRuntimeException("Invalid common header.");
                        }
                        if (!strArrSplit2[1].startsWith("lineHeight=")) {
                            throw new GdxRuntimeException("Missing: lineHeight");
                        }
                        this.f32937i = Integer.parseInt(strArrSplit2[1].substring(11));
                        if (!strArrSplit2[2].startsWith("base=")) {
                            throw new GdxRuntimeException("Missing: base");
                        }
                        float f17 = Integer.parseInt(strArrSplit2[2].substring(5));
                        if (strArrSplit2.length < 6 || (str = strArrSplit2[5]) == null || !str.startsWith("pages=")) {
                            iMax = 1;
                        } else {
                            try {
                                iMax = Math.max(1, Integer.parseInt(strArrSplit2[5].substring(6)));
                            } catch (NumberFormatException unused) {
                                iMax = 1;
                            }
                        }
                        this.f32930b = new String[iMax];
                        for (int i11 = 0; i11 < iMax; i11++) {
                            String line4 = bufferedReader2.readLine();
                            if (line4 == null) {
                                throw new GdxRuntimeException("Missing additional page definitions.");
                            }
                            Matcher matcher = Pattern.compile(".*id=(\\d+)").matcher(line4);
                            if (matcher.find()) {
                                String strGroup = matcher.group(1);
                                try {
                                    if (Integer.parseInt(strGroup) != i11) {
                                        throw new GdxRuntimeException("Page IDs must be indices starting at 0: " + strGroup);
                                    }
                                } catch (NumberFormatException e10) {
                                    throw new GdxRuntimeException("Invalid page id: " + strGroup, e10);
                                }
                            }
                            Matcher matcher2 = Pattern.compile(".*file=\"?([^\"]+)\"?").matcher(line4);
                            if (!matcher2.find()) {
                                throw new GdxRuntimeException("Missing: file");
                            }
                            this.f32930b[i11] = aVar.j().a(matcher2.group(1)).k().replaceAll("\\\\", "/");
                        }
                        float f18 = 0.0f;
                        this.f32940l = 0.0f;
                        while (true) {
                            String line5 = bufferedReader2.readLine();
                            if (line5 == null || line5.startsWith("kernings ") || line5.startsWith("metrics ")) {
                                break;
                                break;
                                break;
                            }
                            BufferedReader bufferedReader3 = bufferedReader2;
                            if (line5.startsWith("char ")) {
                                b bVar = new b();
                                StringTokenizer stringTokenizer = new StringTokenizer(line5, " =");
                                stringTokenizer.nextToken();
                                stringTokenizer.nextToken();
                                int i12 = Integer.parseInt(stringTokenizer.nextToken());
                                if (i12 <= 0) {
                                    this.f32948t = bVar;
                                } else if (i12 <= 65535) {
                                    i(i12, bVar);
                                }
                                bVar.f32954a = i12;
                                stringTokenizer.nextToken();
                                bVar.f32955b = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.f32956c = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.f32957d = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.f32958e = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.f32963j = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                if (z10) {
                                    bVar.f32964k = Integer.parseInt(stringTokenizer.nextToken());
                                } else {
                                    bVar.f32964k = -(bVar.f32958e + Integer.parseInt(stringTokenizer.nextToken()));
                                }
                                stringTokenizer.nextToken();
                                bVar.f32965l = Integer.parseInt(stringTokenizer.nextToken());
                                if (stringTokenizer.hasMoreTokens()) {
                                    stringTokenizer.nextToken();
                                }
                                if (stringTokenizer.hasMoreTokens()) {
                                    try {
                                        bVar.f32968o = Integer.parseInt(stringTokenizer.nextToken());
                                    } catch (NumberFormatException unused2) {
                                    }
                                }
                                if (bVar.f32957d > 0 && bVar.f32958e > 0) {
                                    this.f32940l = Math.min(bVar.f32964k + f17, this.f32940l);
                                }
                            }
                            bufferedReader2 = bufferedReader3;
                            z11 = false;
                        }
                        this.f32940l += this.f32935g;
                        while (true) {
                            line = bufferedReader2.readLine();
                            if (line == null || !line.startsWith("kerning ")) {
                                break;
                                break;
                            }
                            BufferedReader bufferedReader4 = bufferedReader2;
                            StringTokenizer stringTokenizer2 = new StringTokenizer(line, " =");
                            stringTokenizer2.nextToken();
                            stringTokenizer2.nextToken();
                            int i13 = Integer.parseInt(stringTokenizer2.nextToken());
                            stringTokenizer2.nextToken();
                            int i14 = Integer.parseInt(stringTokenizer2.nextToken());
                            if (i13 >= 0 && i13 <= 65535 && i14 >= 0 && i14 <= 65535) {
                                b bVarB = b((char) i13);
                                stringTokenizer2.nextToken();
                                int i15 = Integer.parseInt(stringTokenizer2.nextToken());
                                if (bVarB != null) {
                                    bVarB.b(i14, i15);
                                }
                            }
                            bufferedReader2 = bufferedReader4;
                            z11 = false;
                        }
                        if (line == null || !line.startsWith("metrics ")) {
                            z12 = z11;
                            f10 = 0.0f;
                            f11 = 0.0f;
                            f12 = 0.0f;
                            f13 = 0.0f;
                            f14 = 0.0f;
                            f15 = 0.0f;
                        } else {
                            StringTokenizer stringTokenizer3 = new StringTokenizer(line, " =");
                            stringTokenizer3.nextToken();
                            stringTokenizer3.nextToken();
                            float f19 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f11 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f12 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f13 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f14 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f15 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f10 = Float.parseFloat(stringTokenizer3.nextToken());
                            f18 = f19;
                        }
                        b bVarB2 = b(' ');
                        if (bVarB2 == null) {
                            bVarB2 = new b();
                            bVarB2.f32954a = 32;
                            b bVarB3 = b('l');
                            if (bVarB3 == null) {
                                bVarB3 = a();
                            }
                            bVarB2.f32965l = bVarB3.f32965l;
                            i(32, bVarB2);
                        }
                        if (bVarB2.f32957d == 0) {
                            float f20 = this.f32936h;
                            bVarB2.f32957d = (int) (bVarB2.f32965l + f20 + this.f32934f);
                            bVarB2.f32963j = (int) (-f20);
                        }
                        this.f32949u = bVarB2.f32965l;
                        b bVarA = null;
                        for (char c10 : this.f32952x) {
                            bVarA = b(c10);
                            if (bVarA != null) {
                                break;
                            }
                        }
                        if (bVarA == null) {
                            bVarA = a();
                        }
                        this.f32950v = bVarA.f32958e - f16;
                        b bVarB4 = null;
                        for (char c11 : this.f32953y) {
                            bVarB4 = b(c11);
                            if (bVarB4 != null) {
                                break;
                            }
                        }
                        if (bVarB4 == null) {
                            b[][] bVarArr = this.f32947s;
                            int length = bVarArr.length;
                            int i16 = 0;
                            while (i16 < length) {
                                b[] bVarArr2 = bVarArr[i16];
                                if (bVarArr2 != null) {
                                    int length2 = bVarArr2.length;
                                    int i17 = 0;
                                    while (i17 < length2) {
                                        int i18 = length2;
                                        b bVar2 = bVarArr2[i17];
                                        if (bVar2 != null) {
                                            i10 = i17;
                                            int i19 = bVar2.f32958e;
                                            if (i19 != 0 && bVar2.f32957d != 0) {
                                                this.f32938j = Math.max(this.f32938j, i19);
                                            }
                                        } else {
                                            i10 = i17;
                                        }
                                        i17 = i10 + 1;
                                        length2 = i18;
                                    }
                                }
                                i16++;
                                bufferedReader2 = bufferedReader2;
                                bVarArr = bVarArr;
                            }
                            bufferedReader = bufferedReader2;
                        } else {
                            bufferedReader = bufferedReader2;
                            this.f32938j = bVarB4.f32958e;
                        }
                        float f21 = this.f32938j - f16;
                        this.f32938j = f21;
                        float f22 = f17 - f21;
                        this.f32939k = f22;
                        float f23 = -this.f32937i;
                        this.f32941m = f23;
                        if (z10) {
                            this.f32939k = -f22;
                            this.f32941m = -f23;
                        }
                        if (z12) {
                            this.f32939k = f18;
                            this.f32940l = f11;
                            this.f32941m = f12;
                            this.f32938j = f13;
                            this.f32937i = f14;
                            this.f32949u = f15;
                            this.f32950v = f10;
                        }
                        p0.a(bufferedReader);
                    } catch (Exception e11) {
                        e = e11;
                        throw new GdxRuntimeException("Error loading font file: " + aVar, e);
                    }
                } catch (Throwable th) {
                    th = th;
                    p0.a(bufferedReader2);
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
            } catch (Throwable th2) {
                th = th2;
                p0.a(bufferedReader2);
                throw th;
            }
        }

        public void i(int i10, b bVar) {
            b[][] bVarArr = this.f32947s;
            int i11 = i10 / 512;
            b[] bVarArr2 = bVarArr[i11];
            if (bVarArr2 == null) {
                bVarArr2 = new b[512];
                bVarArr[i11] = bVarArr2;
            }
            bVarArr2[i10 & 511] = bVar;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x006c A[PHI: r1 r11
  0x006c: PHI (r1v4 float) = (r1v3 float), (r1v21 float) binds: [B:7:0x004a, B:12:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r11v1 float) = (r11v0 float), (r11v6 float) binds: [B:7:0x004a, B:12:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
        public void j(b bVar, n nVar) {
            float f10;
            float f11;
            Texture textureF = nVar.f();
            float fS = 1.0f / textureF.S();
            float fQ = 1.0f / textureF.Q();
            float f12 = nVar.f33231b;
            float f13 = nVar.f33232c;
            float fC = nVar.c();
            float fB = nVar.b();
            boolean z10 = nVar instanceof k.a;
            float f14 = 0.0f;
            if (z10) {
                k.a aVar = (k.a) nVar;
                f10 = aVar.f33161j;
                f11 = (aVar.f33166o - aVar.f33164m) - aVar.f33162k;
            } else {
                f10 = 0.0f;
                f11 = 0.0f;
            }
            int i10 = bVar.f32955b;
            float f15 = i10;
            int i11 = bVar.f32957d;
            float f16 = i10 + i11;
            int i12 = bVar.f32956c;
            float f17 = i12;
            int i13 = bVar.f32958e;
            float f18 = i12 + i13;
            if (f10 > 0.0f) {
                f15 -= f10;
                if (f15 < 0.0f) {
                    bVar.f32957d = (int) (i11 + f15);
                    bVar.f32963j = (int) (bVar.f32963j - f15);
                    f15 = 0.0f;
                }
                f16 -= f10;
                if (f16 > fC) {
                    bVar.f32957d = (int) (bVar.f32957d - (f16 - fC));
                } else {
                    fC = f16;
                }
            } else {
                fC = f16;
            }
            if (f11 > 0.0f) {
                float f19 = f17 - f11;
                if (f19 < 0.0f) {
                    int i14 = (int) (i13 + f19);
                    bVar.f32958e = i14;
                    if (i14 < 0) {
                        bVar.f32958e = 0;
                    }
                } else {
                    f14 = f19;
                }
                f18 -= f11;
                if (f18 > fB) {
                    float f20 = f18 - fB;
                    bVar.f32958e = (int) (bVar.f32958e - f20);
                    bVar.f32964k = (int) (bVar.f32964k + f20);
                    f17 = f14;
                } else {
                    f17 = f14;
                    fB = f18;
                }
            } else {
                fB = f18;
            }
            bVar.f32959f = (f15 * fS) + f12;
            bVar.f32961h = f12 + (fC * fS);
            if (this.f32932d) {
                bVar.f32960g = (f17 * fQ) + f13;
                bVar.f32962i = f13 + (fB * fQ);
            } else {
                bVar.f32962i = (f17 * fQ) + f13;
                bVar.f32960g = f13 + (fB * fQ);
            }
        }

        public void k(float f10) {
            l(f10, f10);
        }

        public void l(float f10, float f11) {
            if (f10 == 0.0f) {
                throw new IllegalArgumentException("scaleX cannot be 0.");
            }
            if (f11 == 0.0f) {
                throw new IllegalArgumentException("scaleY cannot be 0.");
            }
            float f12 = f10 / this.f32943o;
            float f13 = f11 / this.f32944p;
            this.f32937i *= f13;
            this.f32949u *= f12;
            this.f32950v *= f13;
            this.f32938j *= f13;
            this.f32939k *= f13;
            this.f32940l *= f13;
            this.f32941m *= f13;
            this.f32936h *= f12;
            this.f32934f *= f12;
            this.f32933e *= f13;
            this.f32935g *= f13;
            this.f32943o = f10;
            this.f32944p = f11;
        }

        public String toString() {
            String str = this.f32929a;
            return str != null ? str : super.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32958e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f32959f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f32960g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f32961h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f32962i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f32963j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f32964k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f32965l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public byte[][] f32966m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f32967n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f32968o = 0;

        public int a(char c10) {
            byte[] bArr;
            byte[][] bArr2 = this.f32966m;
            if (bArr2 == null || (bArr = bArr2[c10 >>> '\t']) == null) {
                return 0;
            }
            return bArr[c10 & 511];
        }

        public void b(int i10, int i11) {
            if (this.f32966m == null) {
                this.f32966m = new byte[128][];
            }
            byte[][] bArr = this.f32966m;
            int i12 = i10 >>> 9;
            byte[] bArr2 = bArr[i12];
            if (bArr2 == null) {
                bArr2 = new byte[512];
                bArr[i12] = bArr2;
            }
            bArr2[i10 & 511] = (byte) i11;
        }

        public String toString() {
            return Character.toString((char) this.f32954a);
        }
    }

    public BitmapFont() {
        this(d3.g.f64391e.e("com/badlogic/gdx/utils/lsans-15.fnt"), d3.g.f64391e.e("com/badlogic/gdx/utils/lsans-15.png"), false, true);
    }

    public static int indexOf(CharSequence charSequence, char c10, int i10) {
        int length = charSequence.length();
        while (i10 < length) {
            if (charSequence.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return length;
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        if (!this.ownsTexture) {
            return;
        }
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<n> bVar = this.regions;
            if (i10 >= bVar.f33589b) {
                return;
            }
            bVar.get(i10).f().dispose();
            i10++;
        }
    }

    public d draw(com.badlogic.gdx.graphics.g2d.a aVar, CharSequence charSequence, float f10, float f11) {
        this.cache.h();
        d dVarB = this.cache.b(charSequence, f10, f11);
        this.cache.i(aVar);
        return dVarB;
    }

    public float getAscent() {
        return this.data.f32939k;
    }

    public com.badlogic.gdx.graphics.g2d.b getCache() {
        return this.cache;
    }

    public float getCapHeight() {
        return this.data.f32938j;
    }

    public Color getColor() {
        return this.cache.j();
    }

    public a getData() {
        return this.data;
    }

    public float getDescent() {
        return this.data.f32940l;
    }

    public float getLineHeight() {
        return this.data.f32937i;
    }

    public n getRegion() {
        return this.regions.first();
    }

    public com.badlogic.gdx.utils.b<n> getRegions() {
        return this.regions;
    }

    public float getScaleX() {
        return this.data.f32943o;
    }

    public float getScaleY() {
        return this.data.f32944p;
    }

    public float getSpaceXadvance() {
        return this.data.f32949u;
    }

    public float getXHeight() {
        return this.data.f32950v;
    }

    public boolean isFlipped() {
        return this.flipped;
    }

    public void load(a aVar) {
        for (b[] bVarArr : aVar.f32947s) {
            if (bVarArr != null) {
                for (b bVar : bVarArr) {
                    if (bVar != null) {
                        aVar.j(bVar, this.regions.get(bVar.f32968o));
                    }
                }
            }
        }
        b bVar2 = aVar.f32948t;
        if (bVar2 != null) {
            aVar.j(bVar2, this.regions.get(bVar2.f32968o));
        }
    }

    public com.badlogic.gdx.graphics.g2d.b newFontCache() {
        return new com.badlogic.gdx.graphics.g2d.b(this, this.integer);
    }

    public boolean ownsTexture() {
        return this.ownsTexture;
    }

    public void setColor(Color color) {
        this.cache.j().set(color);
    }

    public void setFixedWidthGlyphs(CharSequence charSequence) {
        int i10;
        a aVar = this.data;
        int length = charSequence.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            b bVarB = aVar.b(charSequence.charAt(i12));
            if (bVarB != null && (i10 = bVarB.f32965l) > i11) {
                i11 = i10;
            }
        }
        int length2 = charSequence.length();
        for (int i13 = 0; i13 < length2; i13++) {
            b bVarB2 = aVar.b(charSequence.charAt(i13));
            if (bVarB2 != null) {
                bVarB2.f32963j += (i11 - bVarB2.f32965l) / 2;
                bVarB2.f32965l = i11;
                bVarB2.f32966m = null;
                bVarB2.f32967n = true;
            }
        }
    }

    public void setOwnsTexture(boolean z10) {
        this.ownsTexture = z10;
    }

    public void setUseIntegerPositions(boolean z10) {
        this.integer = z10;
        this.cache.q(z10);
    }

    public String toString() {
        String str = this.data.f32929a;
        return str != null ? str : super.toString();
    }

    public boolean usesIntegerPositions() {
        return this.integer;
    }

    public BitmapFont(boolean z10) {
        this(d3.g.f64391e.e("com/badlogic/gdx/utils/lsans-15.fnt"), d3.g.f64391e.e("com/badlogic/gdx/utils/lsans-15.png"), z10, true);
    }

    public n getRegion(int i10) {
        return this.regions.get(i10);
    }

    public void setColor(float f10, float f11, float f12, float f13) {
        this.cache.j().set(f10, f11, f12, f13);
    }

    public BitmapFont(i3.a aVar, n nVar) {
        this(aVar, nVar, false);
    }

    public BitmapFont(i3.a aVar, n nVar, boolean z10) {
        this(new a(aVar, z10), nVar, true);
    }

    public d draw(com.badlogic.gdx.graphics.g2d.a aVar, CharSequence charSequence, float f10, float f11, float f12, int i10, boolean z10) {
        this.cache.h();
        d dVarC = this.cache.c(charSequence, f10, f11, f12, i10, z10);
        this.cache.i(aVar);
        return dVarC;
    }

    public BitmapFont(i3.a aVar) {
        this(aVar, false);
    }

    public BitmapFont(i3.a aVar, boolean z10) {
        this(new a(aVar, z10), (n) null, true);
    }

    public BitmapFont(i3.a aVar, i3.a aVar2, boolean z10) {
        this(aVar, aVar2, z10, true);
    }

    public d draw(com.badlogic.gdx.graphics.g2d.a aVar, CharSequence charSequence, float f10, float f11, int i10, int i11, float f12, int i12, boolean z10) {
        this.cache.h();
        d dVarD = this.cache.d(charSequence, f10, f11, i10, i11, f12, i12, z10);
        this.cache.i(aVar);
        return dVarD;
    }

    public BitmapFont(i3.a aVar, i3.a aVar2, boolean z10, boolean z11) {
        this(new a(aVar, z10), new n(new Texture(aVar2, false)), z11);
        this.ownsTexture = true;
    }

    public BitmapFont(a aVar, n nVar, boolean z10) {
        this(aVar, (com.badlogic.gdx.utils.b<n>) (nVar != null ? com.badlogic.gdx.utils.b.H(nVar) : null), z10);
    }

    public d draw(com.badlogic.gdx.graphics.g2d.a aVar, CharSequence charSequence, float f10, float f11, int i10, int i11, float f12, int i12, boolean z10, String str) {
        this.cache.h();
        d dVarE = this.cache.e(charSequence, f10, f11, i10, i11, f12, i12, z10, str);
        this.cache.i(aVar);
        return dVarE;
    }

    public BitmapFont(a aVar, com.badlogic.gdx.utils.b<n> bVar, boolean z10) {
        i3.a aVarF;
        this.flipped = aVar.f32932d;
        this.data = aVar;
        this.integer = z10;
        if (bVar != null && bVar.f33589b != 0) {
            this.regions = bVar;
            this.ownsTexture = false;
        } else {
            String[] strArr = aVar.f32930b;
            if (strArr != null) {
                int length = strArr.length;
                this.regions = new com.badlogic.gdx.utils.b<>(length);
                for (int i10 = 0; i10 < length; i10++) {
                    i3.a aVar2 = aVar.f32931c;
                    if (aVar2 == null) {
                        aVarF = d3.g.f64391e.a(aVar.f32930b[i10]);
                    } else {
                        aVarF = d3.g.f64391e.f(aVar.f32930b[i10], aVar2.r());
                    }
                    this.regions.a(new n(new Texture(aVarF, false)));
                }
                this.ownsTexture = true;
            } else {
                throw new IllegalArgumentException("If no regions are specified, the font data must have an images path.");
            }
        }
        this.cache = newFontCache();
        load(aVar);
    }

    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, d dVar, float f10, float f11) {
        this.cache.h();
        this.cache.f(dVar, f10, f11);
        this.cache.i(aVar);
    }
}
