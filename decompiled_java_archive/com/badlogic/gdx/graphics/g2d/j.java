package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Matrix4;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public class j implements a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Deprecated
    public static Mesh.VertexDataType f33131y = Mesh.VertexDataType.VertexBufferObject;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Deprecated
    public static Mesh.VertexDataType f33132z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mesh.VertexDataType f33133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mesh f33134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f33135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Texture f33137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f33139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix4 f33141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix4 f33142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix4 f33143k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f33144l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f33145m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33146n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33147o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f33148p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j3.l f33149q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j3.l f33150r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f33151s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Color f33152t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f33153u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f33154v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f33155w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f33156x;

    public j() {
        this(1000, null);
    }

    public static j3.l d() {
        j3.l lVar = new j3.l("attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\nuniform mat4 u_projTrans;\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main()\n{\n   v_color = a_color;\n   v_color.a = v_color.a * (255.0/254.0);\n   v_texCoords = a_texCoord0;\n   gl_Position =  u_projTrans * a_position;\n}\n", "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP \n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nvoid main()\n{\n  gl_FragColor = v_color * texture2D(u_texture, v_texCoords);\n}");
        if (lVar.U()) {
            return lVar;
        }
        throw new IllegalArgumentException("Error compiling shader: " + lVar.R());
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void A(Matrix4 matrix4) {
        if (this.f33140h) {
            flush();
        }
        this.f33141i.set(matrix4);
        if (this.f33140h) {
            F();
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void C() {
        if (this.f33140h) {
            throw new IllegalStateException("SpriteBatch.end must be called before begin.");
        }
        this.f33154v = 0;
        d3.g.f64393g.f0(false);
        j3.l lVar = this.f33150r;
        if (lVar != null) {
            lVar.u();
        } else {
            this.f33149q.u();
        }
        F();
        this.f33140h = true;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void D(Texture texture, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        if (!this.f33140h) {
            throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
        }
        float[] fArr = this.f33135c;
        if (texture != this.f33137e) {
            G(texture);
        } else if (this.f33136d == fArr.length) {
            flush();
        }
        float f18 = f12 + f10;
        float f19 = f13 + f11;
        float f20 = this.f33153u;
        int i10 = this.f33136d;
        fArr[i10] = f10;
        fArr[i10 + 1] = f11;
        fArr[i10 + 2] = f20;
        fArr[i10 + 3] = f14;
        fArr[i10 + 4] = f15;
        fArr[i10 + 5] = f10;
        fArr[i10 + 6] = f19;
        fArr[i10 + 7] = f20;
        fArr[i10 + 8] = f14;
        fArr[i10 + 9] = f17;
        fArr[i10 + 10] = f18;
        fArr[i10 + 11] = f19;
        fArr[i10 + 12] = f20;
        fArr[i10 + 13] = f16;
        fArr[i10 + 14] = f17;
        fArr[i10 + 15] = f18;
        fArr[i10 + 16] = f11;
        fArr[i10 + 17] = f20;
        fArr[i10 + 18] = f16;
        fArr[i10 + 19] = f15;
        this.f33136d = i10 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void E(Matrix4 matrix4) {
        if (this.f33140h) {
            flush();
        }
        this.f33142j.set(matrix4);
        if (this.f33140h) {
            F();
        }
    }

    public void F() {
        this.f33143k.set(this.f33142j).mul(this.f33141i);
        j3.l lVar = this.f33150r;
        if (lVar != null) {
            lVar.Y("u_projTrans", this.f33143k);
            this.f33150r.b0("u_texture", 0);
        } else {
            this.f33149q.Y("u_projTrans", this.f33143k);
            this.f33149q.b0("u_texture", 0);
        }
    }

    public void G(Texture texture) {
        flush();
        this.f33137e = texture;
        this.f33138f = 1.0f / texture.S();
        this.f33139g = 1.0f / texture.Q();
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void a() {
        if (!this.f33140h) {
            throw new IllegalStateException("SpriteBatch.begin must be called before end.");
        }
        if (this.f33136d > 0) {
            flush();
        }
        this.f33137e = null;
        this.f33140h = false;
        com.badlogic.gdx.graphics.d dVar = d3.g.f64393g;
        dVar.f0(true);
        if (o()) {
            dVar.R(3042);
        }
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        j3.l lVar;
        this.f33134b.dispose();
        if (!this.f33151s || (lVar = this.f33149q) == null) {
            return;
        }
        lVar.dispose();
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void flush() {
        int i10 = this.f33136d;
        if (i10 == 0) {
            return;
        }
        this.f33154v++;
        this.f33155w++;
        int i11 = i10 / 20;
        if (i11 > this.f33156x) {
            this.f33156x = i11;
        }
        int i12 = i11 * 6;
        this.f33137e.u();
        Mesh mesh = this.f33134b;
        mesh.T(this.f33135c, 0, this.f33136d);
        if (this.f33133a == Mesh.VertexDataType.VertexArray) {
            ShortBuffer shortBufferI = mesh.I(true);
            shortBufferI.position(0);
            shortBufferI.limit(i12);
        }
        if (this.f33144l) {
            d3.g.f64393g.R(3042);
        } else {
            d3.g.f64393g.b(3042);
            int i13 = this.f33145m;
            if (i13 != -1) {
                d3.g.f64393g.Z(i13, this.f33146n, this.f33147o, this.f33148p);
            }
        }
        j3.l lVar = this.f33150r;
        if (lVar == null) {
            lVar = this.f33149q;
        }
        mesh.P(lVar, 4, 0, i12);
        this.f33136d = 0;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void g(int i10, int i11) {
        j(i10, i11, i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public Color getColor() {
        return this.f33152t;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void h(n nVar, float f10, float f11, float f12, float f13) {
        if (!this.f33140h) {
            throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
        }
        float[] fArr = this.f33135c;
        Texture texture = nVar.f33230a;
        if (texture != this.f33137e) {
            G(texture);
        } else if (this.f33136d == fArr.length) {
            flush();
        }
        float f14 = f12 + f10;
        float f15 = f13 + f11;
        float f16 = nVar.f33231b;
        float f17 = nVar.f33234e;
        float f18 = nVar.f33233d;
        float f19 = nVar.f33232c;
        float f20 = this.f33153u;
        int i10 = this.f33136d;
        fArr[i10] = f10;
        fArr[i10 + 1] = f11;
        fArr[i10 + 2] = f20;
        fArr[i10 + 3] = f16;
        fArr[i10 + 4] = f17;
        fArr[i10 + 5] = f10;
        fArr[i10 + 6] = f15;
        fArr[i10 + 7] = f20;
        fArr[i10 + 8] = f16;
        fArr[i10 + 9] = f19;
        fArr[i10 + 10] = f14;
        fArr[i10 + 11] = f15;
        fArr[i10 + 12] = f20;
        fArr[i10 + 13] = f18;
        fArr[i10 + 14] = f19;
        fArr[i10 + 15] = f14;
        fArr[i10 + 16] = f11;
        fArr[i10 + 17] = f20;
        fArr[i10 + 18] = f18;
        fArr[i10 + 19] = f17;
        this.f33136d = i10 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void j(int i10, int i11, int i12, int i13) {
        if (this.f33145m == i10 && this.f33146n == i11 && this.f33147o == i12 && this.f33148p == i13) {
            return;
        }
        flush();
        this.f33145m = i10;
        this.f33146n = i11;
        this.f33147o = i12;
        this.f33148p = i13;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void m(float f10) {
        Color.abgr8888ToColor(this.f33152t, f10);
        this.f33153u = f10;
    }

    public boolean o() {
        return !this.f33144l;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[LOOP:0: B:12:0x0029->B:14:0x002c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[SYNTHETIC] */
    @Override // com.badlogic.gdx.graphics.g2d.a
    public void p(Texture texture, float[] fArr, int i10, int i11) {
        int i12;
        int iMin;
        if (!this.f33140h) {
            throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
        }
        int length = this.f33135c.length;
        if (texture != this.f33137e) {
            G(texture);
        } else {
            i12 = length - this.f33136d;
            if (i12 == 0) {
                flush();
            }
            iMin = Math.min(i12, i11);
            System.arraycopy(fArr, i10, this.f33135c, this.f33136d, iMin);
            this.f33136d += iMin;
            while (true) {
                i11 -= iMin;
                if (i11 > 0) {
                    return;
                }
                i10 += iMin;
                flush();
                iMin = Math.min(length, i11);
                System.arraycopy(fArr, i10, this.f33135c, 0, iMin);
                this.f33136d += iMin;
            }
        }
        i12 = length;
        iMin = Math.min(i12, i11);
        System.arraycopy(fArr, i10, this.f33135c, this.f33136d, iMin);
        this.f33136d += iMin;
        while (true) {
            i11 -= iMin;
            if (i11 > 0) {
                return;
            }
            i10 += iMin;
            flush();
            iMin = Math.min(length, i11);
            System.arraycopy(fArr, i10, this.f33135c, 0, iMin);
            this.f33136d += iMin;
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public Matrix4 q() {
        return this.f33142j;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void setColor(Color color) {
        this.f33152t.set(color);
        this.f33153u = color.toFloatBits();
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public Matrix4 t() {
        return this.f33141i;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void v(n nVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        if (!this.f33140h) {
            throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
        }
        float[] fArr = this.f33135c;
        Texture texture = nVar.f33230a;
        if (texture != this.f33137e) {
            G(texture);
        } else if (this.f33136d == fArr.length) {
            flush();
        }
        float f26 = f10 + f12;
        float f27 = f11 + f13;
        float f28 = -f12;
        float f29 = -f13;
        float f30 = f14 - f12;
        float f31 = f15 - f13;
        if (f16 != 1.0f || f17 != 1.0f) {
            f28 *= f16;
            f29 *= f17;
            f30 *= f16;
            f31 *= f17;
        }
        if (f18 != 0.0f) {
            float fH = com.badlogic.gdx.math.f.h(f18);
            float fY = com.badlogic.gdx.math.f.y(f18);
            float f32 = fH * f28;
            f20 = f32 - (fY * f29);
            float f33 = f28 * fY;
            float f34 = (f29 * fH) + f33;
            float f35 = fY * f31;
            f19 = f32 - f35;
            float f36 = f31 * fH;
            f23 = f33 + f36;
            float f37 = (fH * f30) - f35;
            float f38 = f36 + (fY * f30);
            f22 = f38 - (f23 - f34);
            f25 = (f37 - f19) + f20;
            f30 = f37;
            f21 = f34;
            f24 = f38;
        } else {
            f19 = f28;
            f20 = f19;
            f21 = f29;
            f22 = f21;
            f23 = f31;
            f24 = f23;
            f25 = f30;
        }
        float f39 = f20 + f26;
        float f40 = f21 + f27;
        float f41 = f19 + f26;
        float f42 = f23 + f27;
        float f43 = f30 + f26;
        float f44 = f24 + f27;
        float f45 = f25 + f26;
        float f46 = f22 + f27;
        float f47 = nVar.f33231b;
        float f48 = nVar.f33234e;
        float f49 = nVar.f33233d;
        float f50 = nVar.f33232c;
        float f51 = this.f33153u;
        int i10 = this.f33136d;
        fArr[i10] = f39;
        fArr[i10 + 1] = f40;
        fArr[i10 + 2] = f51;
        fArr[i10 + 3] = f47;
        fArr[i10 + 4] = f48;
        fArr[i10 + 5] = f41;
        fArr[i10 + 6] = f42;
        fArr[i10 + 7] = f51;
        fArr[i10 + 8] = f47;
        fArr[i10 + 9] = f50;
        fArr[i10 + 10] = f43;
        fArr[i10 + 11] = f44;
        fArr[i10 + 12] = f51;
        fArr[i10 + 13] = f49;
        fArr[i10 + 14] = f50;
        fArr[i10 + 15] = f45;
        fArr[i10 + 16] = f46;
        fArr[i10 + 17] = f51;
        fArr[i10 + 18] = f49;
        fArr[i10 + 19] = f48;
        this.f33136d = i10 + 20;
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public float z() {
        return this.f33153u;
    }

    public j(int i10, j3.l lVar) {
        this.f33136d = 0;
        this.f33137e = null;
        this.f33138f = 0.0f;
        this.f33139g = 0.0f;
        this.f33140h = false;
        this.f33141i = new Matrix4();
        Matrix4 matrix4 = new Matrix4();
        this.f33142j = matrix4;
        this.f33143k = new Matrix4();
        this.f33144l = false;
        this.f33145m = 770;
        this.f33146n = 771;
        this.f33147o = 770;
        this.f33148p = 771;
        this.f33150r = null;
        this.f33152t = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.f33153u = Color.WHITE_FLOAT_BITS;
        this.f33154v = 0;
        this.f33155w = 0;
        this.f33156x = 0;
        if (i10 > 8191) {
            throw new IllegalArgumentException("Can't have more than 8191 sprites per batch: " + i10);
        }
        Mesh.VertexDataType vertexDataType = d3.g.f64395i != null ? Mesh.VertexDataType.VertexBufferObjectWithVAO : f33131y;
        Mesh.VertexDataType vertexDataType2 = f33132z;
        vertexDataType = vertexDataType2 != null ? vertexDataType2 : vertexDataType;
        this.f33133a = vertexDataType;
        int i11 = i10 * 6;
        this.f33134b = new Mesh(this.f33133a, false, i10 * 4, i11, new com.badlogic.gdx.graphics.k(1, 2, "a_position"), new com.badlogic.gdx.graphics.k(4, 4, "a_color"), new com.badlogic.gdx.graphics.k(16, 2, "a_texCoord0"));
        matrix4.setToOrtho2D(0.0f, 0.0f, d3.g.f64388b.getWidth(), d3.g.f64388b.getHeight());
        this.f33135c = new float[i10 * 20];
        short[] sArr = new short[i11];
        int i12 = 0;
        short s10 = 0;
        while (i12 < i11) {
            sArr[i12] = s10;
            sArr[i12 + 1] = (short) (s10 + 1);
            short s11 = (short) (s10 + 2);
            sArr[i12 + 2] = s11;
            sArr[i12 + 3] = s11;
            sArr[i12 + 4] = (short) (s10 + 3);
            sArr[i12 + 5] = s10;
            i12 += 6;
            s10 = (short) (s10 + 4);
        }
        this.f33134b.R(sArr);
        if (lVar == null) {
            this.f33149q = d();
            this.f33151s = true;
        } else {
            this.f33149q = lVar;
        }
        if (vertexDataType != Mesh.VertexDataType.VertexArray) {
            this.f33134b.H().u();
            this.f33134b.H().f();
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.a
    public void setColor(float f10, float f11, float f12, float f13) {
        this.f33152t.set(f10, f11, f12, f13);
        this.f33153u = this.f33152t.toFloatBits();
    }
}
