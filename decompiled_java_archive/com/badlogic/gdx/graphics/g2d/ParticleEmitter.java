package com.badlogic.gdx.graphics.g2d;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ParticleEmitter {
    public int A;
    public int B;
    public float C;
    public float D;
    public String E;
    public com.badlogic.gdx.utils.b<String> F;
    public int G;
    public boolean[] H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f32975a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f32976a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f32977b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f32978b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f32979c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f32980c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f32981d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f32982d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f32983e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f32984e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f32985f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f32986f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f32987g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f32988g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f32989h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f32990h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f32991i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f32992i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f32993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f32994k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f32995l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f32996m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f32997n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public f f32998o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f32999p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f33000q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g f33001r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f33002s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public f[] f33003t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f[] f33004u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f[] f33005v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f33006w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.badlogic.gdx.utils.b<i> f33007x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public SpriteMode f33008y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d[] f33009z;

    public enum SpawnEllipseSide {
        both,
        top,
        bottom
    }

    public enum SpawnShape {
        point,
        line,
        square,
        ellipse
    }

    public enum SpriteMode {
        single,
        random,
        animated
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f33011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f33012c;

        static {
            int[] iArr = new int[SpawnShape.values().length];
            f33012c = iArr;
            try {
                iArr[SpawnShape.square.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33012c[SpawnShape.ellipse.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33012c[SpawnShape.line.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[SpawnEllipseSide.values().length];
            f33011b = iArr2;
            try {
                iArr2[SpawnEllipseSide.top.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33011b[SpawnEllipseSide.bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[SpriteMode.values().length];
            f33010a = iArr3;
            try {
                iArr3[SpriteMode.single.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33010a[SpriteMode.animated.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33010a[SpriteMode.random.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static class b extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static float[] f33013e = new float[4];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f33014c = {1.0f, 1.0f, 1.0f};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f33015d = {0.0f};

        public b() {
            this.f33024b = true;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.e
        public void b(BufferedReader bufferedReader) throws IOException {
            super.b(bufferedReader);
            if (!this.f33023a) {
                return;
            }
            this.f33014c = new float[ParticleEmitter.z(bufferedReader, "colorsCount")];
            int i10 = 0;
            int i11 = 0;
            while (true) {
                float[] fArr = this.f33014c;
                if (i11 >= fArr.length) {
                    break;
                }
                fArr[i11] = ParticleEmitter.y(bufferedReader, "colors" + i11);
                i11++;
            }
            this.f33015d = new float[ParticleEmitter.z(bufferedReader, "timelineCount")];
            while (true) {
                float[] fArr2 = this.f33015d;
                if (i10 >= fArr2.length) {
                    return;
                }
                fArr2[i10] = ParticleEmitter.y(bufferedReader, "timeline" + i10);
                i10++;
            }
        }

        public float[] e(float f10) {
            float[] fArr = this.f33015d;
            int length = fArr.length;
            int i10 = 0;
            int i11 = 1;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                }
                if (fArr[i11] > f10) {
                    break;
                }
                i10 = i11;
                i11++;
            }
            float f11 = fArr[i10];
            int i12 = i10 * 3;
            float[] fArr2 = this.f33014c;
            float f12 = fArr2[i12];
            float f13 = fArr2[i12 + 1];
            float f14 = fArr2[i12 + 2];
            if (i11 == -1) {
                float[] fArr3 = f33013e;
                fArr3[0] = f12;
                fArr3[1] = f13;
                fArr3[2] = f14;
                return fArr3;
            }
            float f15 = (f10 - f11) / (fArr[i11] - f11);
            int i13 = i11 * 3;
            float[] fArr4 = f33013e;
            fArr4[0] = f12 + ((fArr2[i13] - f12) * f15);
            fArr4[1] = f13 + ((fArr2[i13 + 1] - f13) * f15);
            fArr4[2] = f14 + ((fArr2[i13 + 2] - f14) * f15);
            return fArr4;
        }

        public void f(b bVar) {
            super.a(bVar);
            float[] fArr = new float[bVar.f33014c.length];
            this.f33014c = fArr;
            System.arraycopy(bVar.f33014c, 0, fArr, 0, fArr.length);
            float[] fArr2 = new float[bVar.f33015d.length];
            this.f33015d = fArr2;
            System.arraycopy(bVar.f33015d, 0, fArr2, 0, fArr2.length);
        }
    }

    public static class c extends g {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f33016j;

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.g, com.badlogic.gdx.graphics.g2d.ParticleEmitter.f, com.badlogic.gdx.graphics.g2d.ParticleEmitter.e
        public void b(BufferedReader bufferedReader) throws IOException {
            super.b(bufferedReader);
            if (bufferedReader.markSupported()) {
                bufferedReader.mark(100);
            }
            String line = bufferedReader.readLine();
            if (line == null) {
                throw new IOException("Missing value: independent");
            }
            if (line.contains("independent")) {
                this.f33016j = Boolean.parseBoolean(ParticleEmitter.B(line));
            } else if (bufferedReader.markSupported()) {
                bufferedReader.reset();
            } else {
                d3.g.f64387a.b("ParticleEmitter", "The loaded particle effect descriptor file uses an old invalid format. Please download the latest version of the Particle Editor tool and recreate the file by loading and saving it again.");
                throw new IOException("The loaded particle effect descriptor file uses an old invalid format. Please download the latest version of the Particle Editor tool and recreate the file by loading and saving it again.");
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.g, com.badlogic.gdx.graphics.g2d.ParticleEmitter.f
        public void h(f fVar) {
            if (fVar instanceof c) {
                n((c) fVar);
            } else {
                super.h(fVar);
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.g
        public void l(g gVar) {
            if (gVar instanceof c) {
                n((c) gVar);
            } else {
                super.l(gVar);
            }
        }

        public void m(c cVar) {
            super.j(cVar);
            this.f33016j = cVar.f33016j;
        }

        public void n(c cVar) {
            super.l(cVar);
            this.f33016j = cVar.f33016j;
        }
    }

    public static class d extends i {
        public float A;
        public float B;
        public float C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;
        public float J;
        public float K;
        public float L;
        public float M;
        public float N;
        public float[] O;
        public int P;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f33017u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f33018v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public float f33019w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f33020x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f33021y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f33022z;

        public d(i iVar) {
            super(iVar);
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f33024b;

        public void a(e eVar) {
            this.f33023a = eVar.f33023a;
            this.f33024b = eVar.f33024b;
        }

        public void b(BufferedReader bufferedReader) throws IOException {
            if (this.f33024b) {
                this.f33023a = true;
            } else {
                this.f33023a = ParticleEmitter.w(bufferedReader, "active");
            }
        }

        public void c(boolean z10) {
            this.f33023a = z10;
        }

        public void d(boolean z10) {
            this.f33024b = z10;
        }
    }

    public static class f extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f33025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f33026d;

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.e
        public void b(BufferedReader bufferedReader) throws IOException {
            super.b(bufferedReader);
            if (this.f33023a) {
                this.f33025c = ParticleEmitter.y(bufferedReader, "lowMin");
                this.f33026d = ParticleEmitter.y(bufferedReader, "lowMax");
            }
        }

        public void e(f fVar) {
            super.a(fVar);
            this.f33026d = fVar.f33026d;
            this.f33025c = fVar.f33025c;
        }

        public float f() {
            float f10 = this.f33025c;
            return f10 + ((this.f33026d - f10) * com.badlogic.gdx.math.f.q());
        }

        public void g(float f10) {
            this.f33025c *= f10;
            this.f33026d *= f10;
        }

        public void h(f fVar) {
            this.f33025c = fVar.f33025c;
            this.f33026d = fVar.f33026d;
        }
    }

    public static class g extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float[] f33027e = {1.0f};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float[] f33028f = {0.0f};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f33029g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f33030h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f33031i;

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.f, com.badlogic.gdx.graphics.g2d.ParticleEmitter.e
        public void b(BufferedReader bufferedReader) throws IOException {
            super.b(bufferedReader);
            if (!this.f33023a) {
                return;
            }
            this.f33029g = ParticleEmitter.y(bufferedReader, "highMin");
            this.f33030h = ParticleEmitter.y(bufferedReader, "highMax");
            this.f33031i = ParticleEmitter.w(bufferedReader, "relative");
            this.f33027e = new float[ParticleEmitter.z(bufferedReader, "scalingCount")];
            int i10 = 0;
            int i11 = 0;
            while (true) {
                float[] fArr = this.f33027e;
                if (i11 >= fArr.length) {
                    break;
                }
                fArr[i11] = ParticleEmitter.y(bufferedReader, "scaling" + i11);
                i11++;
            }
            this.f33028f = new float[ParticleEmitter.z(bufferedReader, "timelineCount")];
            while (true) {
                float[] fArr2 = this.f33028f;
                if (i10 >= fArr2.length) {
                    return;
                }
                fArr2[i10] = ParticleEmitter.y(bufferedReader, "timeline" + i10);
                i10++;
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.f
        public void g(float f10) {
            super.g(f10);
            this.f33029g *= f10;
            this.f33030h *= f10;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.f
        public void h(f fVar) {
            if (fVar instanceof g) {
                l((g) fVar);
            } else {
                super.h(fVar);
            }
        }

        public float i(float f10) {
            float[] fArr = this.f33028f;
            int length = fArr.length;
            int i10 = 1;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                }
                if (fArr[i10] > f10) {
                    break;
                }
                i10++;
            }
            if (i10 == -1) {
                return this.f33027e[length - 1];
            }
            float[] fArr2 = this.f33027e;
            int i11 = i10 - 1;
            float f11 = fArr2[i11];
            float f12 = fArr[i11];
            return f11 + ((fArr2[i10] - f11) * ((f10 - f12) / (fArr[i10] - f12)));
        }

        public void j(g gVar) {
            super.e(gVar);
            this.f33030h = gVar.f33030h;
            this.f33029g = gVar.f33029g;
            float[] fArr = new float[gVar.f33027e.length];
            this.f33027e = fArr;
            System.arraycopy(gVar.f33027e, 0, fArr, 0, fArr.length);
            float[] fArr2 = new float[gVar.f33028f.length];
            this.f33028f = fArr2;
            System.arraycopy(gVar.f33028f, 0, fArr2, 0, fArr2.length);
            this.f33031i = gVar.f33031i;
        }

        public float k() {
            float f10 = this.f33029g;
            return f10 + ((this.f33030h - f10) * com.badlogic.gdx.math.f.q());
        }

        public void l(g gVar) {
            super.h(gVar);
            this.f33029g = gVar.f33029g;
            this.f33030h = gVar.f33030h;
            float[] fArr = this.f33027e;
            int length = fArr.length;
            float[] fArr2 = gVar.f33027e;
            if (length != fArr2.length) {
                this.f33027e = Arrays.copyOf(fArr2, fArr2.length);
            } else {
                System.arraycopy(fArr2, 0, fArr, 0, fArr.length);
            }
            float[] fArr3 = this.f33028f;
            int length2 = fArr3.length;
            float[] fArr4 = gVar.f33028f;
            if (length2 != fArr4.length) {
                this.f33028f = Arrays.copyOf(fArr4, fArr4.length);
            } else {
                System.arraycopy(fArr4, 0, fArr3, 0, fArr3.length);
            }
            this.f33031i = gVar.f33031i;
        }
    }

    public static class h extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33033d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SpawnShape f33032c = SpawnShape.point;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public SpawnEllipseSide f33034e = SpawnEllipseSide.both;

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.e
        public void b(BufferedReader bufferedReader) throws IOException {
            super.b(bufferedReader);
            if (this.f33023a) {
                SpawnShape spawnShapeValueOf = SpawnShape.valueOf(ParticleEmitter.A(bufferedReader, "shape"));
                this.f33032c = spawnShapeValueOf;
                if (spawnShapeValueOf == SpawnShape.ellipse) {
                    this.f33033d = ParticleEmitter.w(bufferedReader, "edges");
                    this.f33034e = SpawnEllipseSide.valueOf(ParticleEmitter.A(bufferedReader, "side"));
                }
            }
        }

        public void e(h hVar) {
            super.a(hVar);
            this.f33032c = hVar.f33032c;
            this.f33033d = hVar.f33033d;
            this.f33034e = hVar.f33034e;
        }
    }

    public ParticleEmitter() {
        this.f32975a = new f();
        this.f32977b = new c();
        this.f32979c = new f();
        this.f32981d = new c();
        this.f32983e = new g();
        this.f32985f = new g();
        this.f32987g = new g();
        this.f32989h = new g();
        this.f32991i = new g();
        this.f32993j = new g();
        this.f32994k = new g();
        this.f32995l = new g();
        this.f32996m = new g();
        this.f32997n = new b();
        this.f32998o = new g();
        this.f32999p = new g();
        this.f33000q = new g();
        this.f33001r = new g();
        this.f33002s = new h();
        this.f33008y = SpriteMode.single;
        this.B = 4;
        this.Y = 1.0f;
        this.f32988g0 = true;
        this.f32990h0 = false;
        this.f32992i0 = true;
        o();
    }

    public static String A(BufferedReader bufferedReader, String str) throws IOException {
        String line = bufferedReader.readLine();
        if (line != null) {
            return B(line);
        }
        throw new IOException("Missing value: " + str);
    }

    public static String B(String str) throws IOException {
        return str.substring(str.indexOf(":") + 1).trim();
    }

    public static boolean w(BufferedReader bufferedReader, String str) throws IOException {
        return Boolean.parseBoolean(A(bufferedReader, str));
    }

    public static boolean x(String str) throws IOException {
        return Boolean.parseBoolean(B(str));
    }

    public static float y(BufferedReader bufferedReader, String str) throws IOException {
        return Float.parseFloat(A(bufferedReader, str));
    }

    public static int z(BufferedReader bufferedReader, String str) throws IOException {
        return Integer.parseInt(A(bufferedReader, str));
    }

    public void C(boolean z10) {
        this.P = 0;
        this.Z = this.Y;
        boolean[] zArr = this.H;
        int length = zArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            zArr[i10] = false;
        }
        this.G = 0;
        if (z10) {
            L();
        }
    }

    public final void D() {
        f fVar = this.f32975a;
        this.f32976a0 = fVar.f33023a ? fVar.f() : 0.0f;
        this.f32978b0 = 0.0f;
        this.Z -= this.Y;
        this.Y = this.f32979c.f();
        this.N = (int) this.f32983e.f();
        int iK = (int) this.f32983e.k();
        this.O = iK;
        if (!this.f32983e.f33031i) {
            this.O = iK - this.N;
        }
        if (!this.f32981d.f33016j) {
            g();
        }
        if (!this.f32977b.f33016j) {
            f();
        }
        this.U = this.f33000q.f();
        float fK = this.f33000q.k();
        this.V = fK;
        if (!this.f33000q.f33031i) {
            this.V = fK - this.U;
        }
        this.W = this.f33001r.f();
        float fK2 = this.f33001r.k();
        this.X = fK2;
        if (!this.f33001r.f33031i) {
            this.X = fK2 - this.W;
        }
        this.L = 0;
        g gVar = this.f32993j;
        if (gVar.f33023a && gVar.f33028f.length > 1) {
            this.L = 2;
        }
        if (this.f32991i.f33023a) {
            this.L |= 8;
        }
        if (this.f32985f.f33028f.length > 1) {
            this.L |= 1;
        }
        g gVar2 = this.f32987g;
        if (gVar2.f33023a && gVar2.f33028f.length > 1) {
            this.L |= 1;
        }
        g gVar3 = this.f32989h;
        if (gVar3.f33023a && gVar3.f33028f.length > 1) {
            this.L |= 4;
        }
        if (this.f32994k.f33023a) {
            this.L |= 16;
        }
        if (this.f32995l.f33023a) {
            this.L |= 32;
        }
        if (this.f32997n.f33015d.length > 1) {
            this.L |= 64;
        }
        if (this.f33008y == SpriteMode.animated) {
            this.L |= 128;
        }
    }

    public void E(float f10) {
        if (f10 == 1.0f) {
            return;
        }
        for (f fVar : i()) {
            fVar.g(f10);
        }
    }

    public void F(float f10, float f11) {
        if (f10 == 1.0f && f11 == 1.0f) {
            return;
        }
        for (f fVar : l()) {
            fVar.g(f10);
        }
        for (f fVar2 : n()) {
            fVar2.g(f11);
        }
    }

    public void G(com.badlogic.gdx.utils.b<String> bVar) {
        this.F = bVar;
    }

    public void H(int i10) {
        this.B = i10;
        this.H = new boolean[i10];
        this.G = 0;
        this.f33009z = new d[i10];
    }

    public void I(int i10) {
        this.A = i10;
    }

    public void J(float f10, float f11) {
        if (this.f32980c0) {
            float f12 = f10 - this.C;
            float f13 = f11 - this.D;
            boolean[] zArr = this.H;
            int length = zArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (zArr[i10]) {
                    this.f33009z[i10].J(f12, f13);
                }
            }
        }
        this.C = f10;
        this.D = f11;
    }

    public void K(com.badlogic.gdx.utils.b<i> bVar) {
        i iVarFirst;
        this.f33007x = bVar;
        if (bVar.f33589b == 0) {
            return;
        }
        int length = this.f33009z.length;
        for (int i10 = 0; i10 < length; i10++) {
            d dVar = this.f33009z[i10];
            if (dVar == null) {
                return;
            }
            int i11 = a.f33010a[this.f33008y.ordinal()];
            if (i11 == 1) {
                iVarFirst = bVar.first();
            } else if (i11 != 2) {
                iVarFirst = i11 != 3 ? null : bVar.r();
            } else {
                float f10 = 1.0f - (dVar.f33018v / dVar.f33017u);
                int i12 = bVar.f33589b;
                int iMin = Math.min((int) (f10 * i12), i12 - 1);
                dVar.P = iMin;
                iVarFirst = bVar.get(iMin);
            }
            dVar.m(iVarFirst);
            dVar.D(iVarFirst.r(), iVarFirst.s());
        }
    }

    public void L() {
        this.I = true;
        this.M = false;
        D();
    }

    public void M(float f10) {
        float f11 = this.f33006w + (f10 * 1000.0f);
        this.f33006w = f11;
        if (f11 < 1.0f) {
            return;
        }
        int i10 = (int) f11;
        float f12 = i10;
        this.f33006w = f11 - f12;
        float f13 = this.f32978b0;
        if (f13 < this.f32976a0) {
            this.f32978b0 = f13 + f12;
        } else {
            if (this.I) {
                this.I = false;
                b();
            }
            float f14 = this.Z;
            if (f14 < this.Y) {
                this.Z = f14 + f12;
            } else if (this.f32982d0 && !this.M) {
                D();
            }
            this.P += i10;
            float fI = this.N + (this.O * this.f32983e.i(this.Z / this.Y));
            if (fI > 0.0f) {
                float f15 = 1000.0f / fI;
                int i11 = this.P;
                if (i11 >= f15) {
                    int iMin = Math.min((int) (i11 / f15), this.B - this.G);
                    this.P = (int) (((int) (this.P - (iMin * f15))) % f15);
                    c(iMin);
                }
            }
            int i12 = this.G;
            int i13 = this.A;
            if (i12 < i13) {
                c(i13 - i12);
            }
        }
        boolean[] zArr = this.H;
        int i14 = this.G;
        d[] dVarArr = this.f33009z;
        int length = zArr.length;
        for (int i15 = 0; i15 < length; i15++) {
            if (zArr[i15] && !N(dVarArr[i15], f10, i10)) {
                zArr[i15] = false;
                i14--;
            }
        }
        this.G = i14;
    }

    public final boolean N(d dVar, float f10, int i10) {
        float fI;
        float fI2;
        int i11 = dVar.f33018v - i10;
        if (i11 <= 0) {
            return false;
        }
        dVar.f33018v = i11;
        float f11 = 1.0f - (i11 / dVar.f33017u);
        int i12 = this.L;
        if ((i12 & 1) != 0) {
            if (this.f32987g.f33023a) {
                dVar.H(dVar.f33019w + (dVar.f33020x * this.f32985f.i(f11)), dVar.f33021y + (dVar.f33022z * this.f32987g.i(f11)));
            } else {
                dVar.G(dVar.f33019w + (dVar.f33020x * this.f32985f.i(f11)));
            }
        }
        if ((i12 & 8) != 0) {
            float fI3 = (dVar.C + (dVar.D * this.f32991i.i(f11))) * f10;
            if ((i12 & 2) != 0) {
                float fI4 = dVar.E + (dVar.F * this.f32993j.i(f11));
                fI = com.badlogic.gdx.math.f.h(fI4) * fI3;
                fI2 = fI3 * com.badlogic.gdx.math.f.y(fI4);
                if ((i12 & 4) != 0) {
                    float fI5 = dVar.A + (dVar.B * this.f32989h.i(f11));
                    if (this.f32984e0) {
                        fI5 += fI4;
                    }
                    dVar.F(fI5);
                }
            } else {
                fI = fI3 * dVar.G;
                fI2 = fI3 * dVar.H;
                if (this.f32984e0 || (i12 & 4) != 0) {
                    float fI6 = dVar.A + (dVar.B * this.f32989h.i(f11));
                    if (this.f32984e0) {
                        fI6 += dVar.E;
                    }
                    dVar.F(fI6);
                }
            }
            if ((i12 & 16) != 0) {
                fI += (dVar.K + (dVar.L * this.f32994k.i(f11))) * f10;
            }
            if ((i12 & 32) != 0) {
                fI2 += (dVar.M + (dVar.N * this.f32995l.i(f11))) * f10;
            }
            dVar.J(fI, fI2);
        } else if ((i12 & 4) != 0) {
            dVar.F(dVar.A + (dVar.B * this.f32989h.i(f11)));
        }
        float[] fArrE = (i12 & 64) != 0 ? this.f32997n.e(f11) : dVar.O;
        if (this.f32990h0) {
            float f12 = this.f32988g0 ? 0.0f : 1.0f;
            float fI7 = dVar.I + (dVar.J * this.f32996m.i(f11));
            dVar.B(fArrE[0] * fI7, fArrE[1] * fI7, fArrE[2] * fI7, fI7 * f12);
        } else {
            dVar.B(fArrE[0], fArrE[1], fArrE[2], dVar.I + (dVar.J * this.f32996m.i(f11)));
        }
        if ((i12 & 128) != 0) {
            int i13 = this.f33007x.f33589b;
            int iMin = Math.min((int) (f11 * i13), i13 - 1);
            if (dVar.P != iMin) {
                i iVar = this.f33007x.get(iMin);
                float fV = dVar.v();
                float fQ = dVar.q();
                dVar.m(iVar);
                dVar.I(iVar.v(), iVar.q());
                dVar.D(iVar.r(), iVar.s());
                dVar.J((fV - iVar.v()) * 0.5f, (fQ - iVar.q()) * 0.5f);
                dVar.P = iMin;
            }
        }
        return true;
    }

    public final void a(int i10) {
        i iVarFirst;
        float fI;
        float fR;
        float fR2;
        float fR3;
        int i11 = a.f33010a[this.f33008y.ordinal()];
        if (i11 == 1 || i11 == 2) {
            iVarFirst = this.f33007x.first();
        } else {
            iVarFirst = i11 != 3 ? null : this.f33007x.r();
        }
        d[] dVarArr = this.f33009z;
        d dVarV = dVarArr[i10];
        if (dVarV == null) {
            dVarV = v(iVarFirst);
            dVarArr[i10] = dVarV;
            dVarV.a(this.J, this.K);
        } else {
            dVarV.z(iVarFirst);
        }
        float f10 = this.Z / this.Y;
        int i12 = this.L;
        if (this.f32981d.f33016j) {
            g();
        }
        if (this.f32977b.f33016j) {
            f();
        }
        int i13 = this.S + ((int) (this.T * this.f32981d.i(f10)));
        dVarV.f33017u = i13;
        dVarV.f33018v = i13;
        g gVar = this.f32991i;
        if (gVar.f33023a) {
            dVarV.C = gVar.f();
            float fK = this.f32991i.k();
            dVarV.D = fK;
            if (!this.f32991i.f33031i) {
                dVarV.D = fK - dVarV.C;
            }
        }
        dVarV.E = this.f32993j.f();
        float fK2 = this.f32993j.k();
        dVarV.F = fK2;
        g gVar2 = this.f32993j;
        if (!gVar2.f33031i) {
            dVarV.F = fK2 - dVarV.E;
        }
        int i14 = i12 & 2;
        if (i14 == 0) {
            fI = dVarV.E + (dVarV.F * gVar2.i(0.0f));
            dVarV.E = fI;
            dVarV.G = com.badlogic.gdx.math.f.h(fI);
            dVarV.H = com.badlogic.gdx.math.f.y(fI);
        } else {
            fI = 0.0f;
        }
        float fV = iVarFirst.v();
        float fQ = iVarFirst.q();
        dVarV.f33019w = this.f32985f.f() / fV;
        float fK3 = this.f32985f.k() / fV;
        dVarV.f33020x = fK3;
        g gVar3 = this.f32985f;
        if (!gVar3.f33031i) {
            dVarV.f33020x = fK3 - dVarV.f33019w;
        }
        g gVar4 = this.f32987g;
        if (gVar4.f33023a) {
            dVarV.f33021y = gVar4.f() / fQ;
            float fK4 = this.f32987g.k() / fQ;
            dVarV.f33022z = fK4;
            if (!this.f32987g.f33031i) {
                dVarV.f33022z = fK4 - dVarV.f33021y;
            }
            dVarV.H(dVarV.f33019w + (dVarV.f33020x * this.f32985f.i(0.0f)), dVarV.f33021y + (dVarV.f33022z * this.f32987g.i(0.0f)));
        } else {
            dVarV.G(dVarV.f33019w + (dVarV.f33020x * gVar3.i(0.0f)));
        }
        g gVar5 = this.f32989h;
        if (gVar5.f33023a) {
            dVarV.A = gVar5.f();
            float fK5 = this.f32989h.k();
            dVarV.B = fK5;
            g gVar6 = this.f32989h;
            if (!gVar6.f33031i) {
                dVarV.B = fK5 - dVarV.A;
            }
            float fI2 = dVarV.A + (dVarV.B * gVar6.i(0.0f));
            if (this.f32984e0) {
                fI2 += fI;
            }
            dVarV.F(fI2);
        }
        g gVar7 = this.f32994k;
        if (gVar7.f33023a) {
            dVarV.K = gVar7.f();
            float fK6 = this.f32994k.k();
            dVarV.L = fK6;
            if (!this.f32994k.f33031i) {
                dVarV.L = fK6 - dVarV.K;
            }
        }
        g gVar8 = this.f32995l;
        if (gVar8.f33023a) {
            dVarV.M = gVar8.f();
            float fK7 = this.f32995l.k();
            dVarV.N = fK7;
            if (!this.f32995l.f33031i) {
                dVarV.N = fK7 - dVarV.M;
            }
        }
        float[] fArr = dVarV.O;
        if (fArr == null) {
            fArr = new float[3];
            dVarV.O = fArr;
        }
        float[] fArrE = this.f32997n.e(0.0f);
        fArr[0] = fArrE[0];
        fArr[1] = fArrE[1];
        fArr[2] = fArrE[2];
        dVarV.I = this.f32996m.f();
        dVarV.J = this.f32996m.k() - dVarV.I;
        float fR4 = this.C;
        f fVar = this.f32998o;
        if (fVar.f33023a) {
            fR4 += fVar.f();
        }
        float fR5 = this.D;
        f fVar2 = this.f32999p;
        if (fVar2.f33023a) {
            fR5 += fVar2.f();
        }
        int i15 = a.f33012c[this.f33002s.f33032c.ordinal()];
        if (i15 == 1) {
            float fI3 = this.U + (this.V * this.f33000q.i(f10));
            float fI4 = this.W + (this.X * this.f33001r.i(f10));
            fR4 += com.badlogic.gdx.math.f.r(fI3) - (fI3 * 0.5f);
            fR5 += com.badlogic.gdx.math.f.r(fI4) - (fI4 * 0.5f);
        } else if (i15 == 2) {
            float fI5 = this.U + (this.V * this.f33000q.i(f10));
            float f11 = fI5 * 0.5f;
            float fI6 = (this.W + (this.X * this.f33001r.i(f10))) * 0.5f;
            if (f11 != 0.0f && fI6 != 0.0f) {
                float f12 = f11 / fI6;
                h hVar = this.f33002s;
                if (hVar.f33033d) {
                    int i16 = a.f33011b[hVar.f33034e.ordinal()];
                    if (i16 != 1) {
                        fR3 = i16 != 2 ? com.badlogic.gdx.math.f.r(360.0f) : com.badlogic.gdx.math.f.r(179.0f);
                    } else {
                        fR3 = -com.badlogic.gdx.math.f.r(179.0f);
                    }
                    float fH = com.badlogic.gdx.math.f.h(fR3);
                    float fY = com.badlogic.gdx.math.f.y(fR3);
                    fR4 += fH * f11;
                    fR5 += (f11 * fY) / f12;
                    if (i14 == 0) {
                        dVarV.E = fR3;
                        dVarV.G = fH;
                        dVarV.H = fY;
                    }
                } else {
                    float f13 = f11 * f11;
                    do {
                        fR = com.badlogic.gdx.math.f.r(fI5) - f11;
                        fR2 = com.badlogic.gdx.math.f.r(fI5) - f11;
                    } while ((fR * fR) + (fR2 * fR2) > f13);
                    fR4 += fR;
                    fR5 += fR2 / f12;
                }
            }
        } else if (i15 == 3) {
            float fI7 = this.U + (this.V * this.f33000q.i(f10));
            float fI8 = this.W + (this.X * this.f33001r.i(f10));
            if (fI7 != 0.0f) {
                float fQ2 = com.badlogic.gdx.math.f.q() * fI7;
                fR4 += fQ2;
                fR5 += fQ2 * (fI8 / fI7);
            } else {
                fR5 += fI8 * com.badlogic.gdx.math.f.q();
            }
        }
        dVarV.A(fR4 - (fV * 0.5f), fR5 - (0.5f * fQ), fV, fQ);
        int i17 = (int) (this.Q + (this.R * this.f32977b.i(f10)));
        if (i17 > 0) {
            int i18 = dVarV.f33018v;
            if (i17 >= i18) {
                i17 = i18 - 1;
            }
            N(dVarV, i17 / 1000.0f, i17);
        }
    }

    public void b() {
        int i10 = this.G;
        if (i10 == this.B) {
            return;
        }
        boolean[] zArr = this.H;
        int length = zArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (!zArr[i11]) {
                a(i11);
                zArr[i11] = true;
                this.G = i10 + 1;
                return;
            }
        }
    }

    public void c(int i10) {
        int iMin = Math.min(i10, this.B - this.G);
        if (iMin == 0) {
            return;
        }
        boolean[] zArr = this.H;
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        loop0: while (i11 < iMin) {
            while (true) {
                if (i12 >= length) {
                    break loop0;
                } else if (!zArr[i12]) {
                    break;
                } else {
                    i12++;
                }
            }
            a(i12);
            zArr[i12] = true;
            i11++;
            i12++;
        }
        this.G += iMin;
    }

    public void d() {
        this.M = true;
        this.Z = this.Y;
    }

    public void e(com.badlogic.gdx.graphics.g2d.a aVar) {
        if (this.f32990h0) {
            aVar.g(1, 771);
        } else if (this.f32988g0) {
            aVar.g(770, 1);
        } else {
            aVar.g(770, 771);
        }
        d[] dVarArr = this.f33009z;
        boolean[] zArr = this.H;
        int length = zArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (zArr[i10]) {
                dVarArr[i10].o(aVar);
            }
        }
        if (this.f32992i0) {
            if (this.f32988g0 || this.f32990h0) {
                aVar.g(770, 771);
            }
        }
    }

    public final void f() {
        c cVar = this.f32977b;
        this.Q = cVar.f33023a ? (int) cVar.f() : 0;
        int iK = (int) this.f32977b.k();
        this.R = iK;
        if (this.f32977b.f33031i) {
            return;
        }
        this.R = iK - this.Q;
    }

    public final void g() {
        this.S = (int) this.f32981d.f();
        int iK = (int) this.f32981d.k();
        this.T = iK;
        if (this.f32981d.f33031i) {
            return;
        }
        this.T = iK - this.S;
    }

    public com.badlogic.gdx.utils.b<String> h() {
        return this.F;
    }

    public f[] i() {
        if (this.f33005v == null) {
            this.f33005v = new f[]{this.f32991i, this.f32994k, this.f32995l};
        }
        return this.f33005v;
    }

    public com.badlogic.gdx.utils.b<i> j() {
        return this.f33007x;
    }

    public float k() {
        return this.C;
    }

    public f[] l() {
        if (this.f33003t == null) {
            this.f33003t = new f[]{this.f32985f, this.f33000q, this.f32998o};
        }
        return this.f33003t;
    }

    public float m() {
        return this.D;
    }

    public f[] n() {
        if (this.f33004u == null) {
            this.f33004u = new f[]{this.f32987g, this.f33001r, this.f32999p};
        }
        return this.f33004u;
    }

    public final void o() {
        this.f33007x = new com.badlogic.gdx.utils.b<>();
        this.F = new com.badlogic.gdx.utils.b<>();
        this.f32979c.d(true);
        this.f32983e.d(true);
        this.f32981d.d(true);
        this.f32985f.d(true);
        this.f32996m.d(true);
        this.f33002s.d(true);
        this.f33000q.d(true);
        this.f33001r.d(true);
    }

    public boolean p() {
        return (!this.f32982d0 || this.M) && this.f32978b0 >= this.f32976a0 && this.Z >= this.Y && this.G == 0;
    }

    public void q(BufferedReader bufferedReader) throws IOException {
        try {
            this.E = A(bufferedReader, "name");
            bufferedReader.readLine();
            this.f32975a.b(bufferedReader);
            bufferedReader.readLine();
            this.f32979c.b(bufferedReader);
            bufferedReader.readLine();
            I(z(bufferedReader, "minParticleCount"));
            H(z(bufferedReader, "maxParticleCount"));
            bufferedReader.readLine();
            this.f32983e.b(bufferedReader);
            bufferedReader.readLine();
            this.f32981d.b(bufferedReader);
            bufferedReader.readLine();
            this.f32977b.b(bufferedReader);
            bufferedReader.readLine();
            this.f32998o.b(bufferedReader);
            bufferedReader.readLine();
            this.f32999p.b(bufferedReader);
            bufferedReader.readLine();
            this.f33002s.b(bufferedReader);
            bufferedReader.readLine();
            this.f33000q.b(bufferedReader);
            bufferedReader.readLine();
            this.f33001r.b(bufferedReader);
            if (bufferedReader.readLine().trim().equals("- Scale -")) {
                this.f32985f.b(bufferedReader);
                this.f32987g.c(false);
            } else {
                this.f32985f.b(bufferedReader);
                bufferedReader.readLine();
                this.f32987g.b(bufferedReader);
            }
            bufferedReader.readLine();
            this.f32991i.b(bufferedReader);
            bufferedReader.readLine();
            this.f32993j.b(bufferedReader);
            bufferedReader.readLine();
            this.f32989h.b(bufferedReader);
            bufferedReader.readLine();
            this.f32994k.b(bufferedReader);
            bufferedReader.readLine();
            this.f32995l.b(bufferedReader);
            bufferedReader.readLine();
            this.f32997n.b(bufferedReader);
            bufferedReader.readLine();
            this.f32996m.b(bufferedReader);
            bufferedReader.readLine();
            this.f32980c0 = w(bufferedReader, "attached");
            this.f32982d0 = w(bufferedReader, "continuous");
            this.f32984e0 = w(bufferedReader, "aligned");
            this.f32988g0 = w(bufferedReader, "additive");
            this.f32986f0 = w(bufferedReader, "behind");
            String line = bufferedReader.readLine();
            if (line.startsWith("premultipliedAlpha")) {
                this.f32990h0 = x(line);
                line = bufferedReader.readLine();
            }
            if (line.startsWith("spriteMode")) {
                this.f33008y = SpriteMode.valueOf(B(line));
                bufferedReader.readLine();
            }
            com.badlogic.gdx.utils.b<String> bVar = new com.badlogic.gdx.utils.b<>();
            while (true) {
                String line2 = bufferedReader.readLine();
                if (line2 == null || line2.isEmpty()) {
                    break;
                } else {
                    bVar.a(line2);
                }
            }
            G(bVar);
        } catch (RuntimeException e10) {
            if (this.E == null) {
                throw e10;
            }
            throw new RuntimeException("Error parsing emitter: " + this.E, e10);
        }
    }

    public void r(ParticleEmitter particleEmitter) {
        f[] fVarArrI = i();
        f[] fVarArrI2 = particleEmitter.i();
        for (int i10 = 0; i10 < fVarArrI.length; i10++) {
            fVarArrI[i10].h(fVarArrI2[i10]);
        }
    }

    public void s(ParticleEmitter particleEmitter) {
        t(particleEmitter);
        u(particleEmitter);
    }

    public void t(ParticleEmitter particleEmitter) {
        f[] fVarArrL = l();
        f[] fVarArrL2 = particleEmitter.l();
        for (int i10 = 0; i10 < fVarArrL.length; i10++) {
            fVarArrL[i10].h(fVarArrL2[i10]);
        }
    }

    public void u(ParticleEmitter particleEmitter) {
        f[] fVarArrN = n();
        f[] fVarArrN2 = particleEmitter.n();
        for (int i10 = 0; i10 < fVarArrN.length; i10++) {
            fVarArrN[i10].h(fVarArrN2[i10]);
        }
    }

    public d v(i iVar) {
        return new d(iVar);
    }

    public ParticleEmitter(BufferedReader bufferedReader) throws IOException {
        this.f32975a = new f();
        this.f32977b = new c();
        this.f32979c = new f();
        this.f32981d = new c();
        this.f32983e = new g();
        this.f32985f = new g();
        this.f32987g = new g();
        this.f32989h = new g();
        this.f32991i = new g();
        this.f32993j = new g();
        this.f32994k = new g();
        this.f32995l = new g();
        this.f32996m = new g();
        this.f32997n = new b();
        this.f32998o = new g();
        this.f32999p = new g();
        this.f33000q = new g();
        this.f33001r = new g();
        this.f33002s = new h();
        this.f33008y = SpriteMode.single;
        this.B = 4;
        this.Y = 1.0f;
        this.f32988g0 = true;
        this.f32990h0 = false;
        this.f32992i0 = true;
        o();
        q(bufferedReader);
    }

    public ParticleEmitter(ParticleEmitter particleEmitter) {
        this.f32975a = new f();
        this.f32977b = new c();
        this.f32979c = new f();
        this.f32981d = new c();
        this.f32983e = new g();
        this.f32985f = new g();
        this.f32987g = new g();
        this.f32989h = new g();
        this.f32991i = new g();
        this.f32993j = new g();
        this.f32994k = new g();
        this.f32995l = new g();
        this.f32996m = new g();
        this.f32997n = new b();
        this.f32998o = new g();
        this.f32999p = new g();
        this.f33000q = new g();
        this.f33001r = new g();
        this.f33002s = new h();
        this.f33008y = SpriteMode.single;
        this.B = 4;
        this.Y = 1.0f;
        this.f32988g0 = true;
        this.f32990h0 = false;
        this.f32992i0 = true;
        this.f33007x = new com.badlogic.gdx.utils.b<>(particleEmitter.f33007x);
        this.E = particleEmitter.E;
        this.F = new com.badlogic.gdx.utils.b<>(particleEmitter.F);
        H(particleEmitter.B);
        this.A = particleEmitter.A;
        this.f32975a.e(particleEmitter.f32975a);
        this.f32979c.e(particleEmitter.f32979c);
        this.f32983e.j(particleEmitter.f32983e);
        this.f32981d.m(particleEmitter.f32981d);
        this.f32977b.m(particleEmitter.f32977b);
        this.f32985f.j(particleEmitter.f32985f);
        this.f32987g.j(particleEmitter.f32987g);
        this.f32989h.j(particleEmitter.f32989h);
        this.f32991i.j(particleEmitter.f32991i);
        this.f32993j.j(particleEmitter.f32993j);
        this.f32994k.j(particleEmitter.f32994k);
        this.f32995l.j(particleEmitter.f32995l);
        this.f32996m.j(particleEmitter.f32996m);
        this.f32997n.f(particleEmitter.f32997n);
        this.f32998o.e(particleEmitter.f32998o);
        this.f32999p.e(particleEmitter.f32999p);
        this.f33000q.j(particleEmitter.f33000q);
        this.f33001r.j(particleEmitter.f33001r);
        this.f33002s.e(particleEmitter.f33002s);
        this.f32980c0 = particleEmitter.f32980c0;
        this.f32982d0 = particleEmitter.f32982d0;
        this.f32984e0 = particleEmitter.f32984e0;
        this.f32986f0 = particleEmitter.f32986f0;
        this.f32988g0 = particleEmitter.f32988g0;
        this.f32990h0 = particleEmitter.f32990h0;
        this.f32992i0 = particleEmitter.f32992i0;
        this.f33008y = particleEmitter.f33008y;
        J(particleEmitter.k(), particleEmitter.m());
    }
}
