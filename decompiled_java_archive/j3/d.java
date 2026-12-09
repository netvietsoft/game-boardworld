package j3;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* JADX INFO: loaded from: classes.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f66559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Mesh f66560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f66561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f66562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f66563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f66564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f66565k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f66566l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f66567m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix4 f66568n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f66569o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String[] f66570p;

    public d(int i10, boolean z10, boolean z11, int i11) {
        this(i10, z10, z11, i11, i(z10, z11, i11));
        this.f66562h = true;
    }

    public static l i(boolean z10, boolean z11, int i10) {
        l lVar = new l(k(z10, z11, i10), j(z10, z11, i10));
        if (lVar.U()) {
            return lVar;
        }
        throw new GdxRuntimeException("Error compiling shader: " + lVar.R());
    }

    public static String j(boolean z10, boolean z11, int i10) {
        String str = z11 ? "#ifdef GL_ES\nprecision mediump float;\n#endif\nvarying vec4 v_col;\n" : "#ifdef GL_ES\nprecision mediump float;\n#endif\n";
        for (int i11 = 0; i11 < i10; i11++) {
            str = (str + "varying vec2 v_tex" + i11 + ";\n") + "uniform sampler2D u_sampler" + i11 + ";\n";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("void main() {\n   gl_FragColor = ");
        sb.append(z11 ? "v_col" : "vec4(1, 1, 1, 1)");
        String string = sb.toString();
        if (i10 > 0) {
            string = string + " * ";
        }
        for (int i12 = 0; i12 < i10; i12++) {
            string = i12 == i10 - 1 ? string + " texture2D(u_sampler" + i12 + ",  v_tex" + i12 + ")" : string + " texture2D(u_sampler" + i12 + ",  v_tex" + i12 + ") *";
        }
        return string + ";\n}";
    }

    public static String k(boolean z10, boolean z11, int i10) {
        StringBuilder sb = new StringBuilder();
        sb.append("attribute vec4 a_position;\n");
        sb.append(z10 ? "attribute vec3 a_normal;\n" : "");
        sb.append(z11 ? "attribute vec4 a_color;\n" : "");
        String string = sb.toString();
        for (int i11 = 0; i11 < i10; i11++) {
            string = string + "attribute vec2 a_texCoord" + i11 + ";\n";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append("uniform mat4 u_projModelView;\n");
        sb2.append(z11 ? "varying vec4 v_col;\n" : "");
        String string2 = sb2.toString();
        for (int i12 = 0; i12 < i10; i12++) {
            string2 = string2 + "varying vec2 v_tex" + i12 + ";\n";
        }
        String str = string2 + "void main() {\n   gl_Position = u_projModelView * a_position;\n";
        if (z11) {
            str = str + "   v_col = a_color;\n   v_col.a *= 255.0 / 254.0;\n";
        }
        for (int i13 = 0; i13 < i10; i13++) {
            str = str + "   v_tex" + i13 + " = a_texCoord" + i13 + ";\n";
        }
        return str + "   gl_PointSize = 1.0;\n}\n";
    }

    @Override // j3.e
    public void a() {
        l();
    }

    public final com.badlogic.gdx.graphics.k[] b(boolean z10, boolean z11, int i10) {
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b();
        bVar.a(new com.badlogic.gdx.graphics.k(1, 3, "a_position"));
        if (z10) {
            bVar.a(new com.badlogic.gdx.graphics.k(8, 3, "a_normal"));
        }
        if (z11) {
            bVar.a(new com.badlogic.gdx.graphics.k(4, 4, "a_color"));
        }
        for (int i11 = 0; i11 < i10; i11++) {
            bVar.a(new com.badlogic.gdx.graphics.k(16, 2, "a_texCoord" + i11));
        }
        com.badlogic.gdx.graphics.k[] kVarArr = new com.badlogic.gdx.graphics.k[bVar.f33589b];
        for (int i12 = 0; i12 < bVar.f33589b; i12++) {
            kVarArr[i12] = (com.badlogic.gdx.graphics.k) bVar.get(i12);
        }
        return kVarArr;
    }

    @Override // j3.e
    public int c() {
        return this.f66559e;
    }

    @Override // j3.e
    public void d(float f10) {
        this.f66569o[this.f66556b + this.f66566l] = f10;
    }

    @Override // j3.e
    public void dispose() {
        l lVar;
        if (this.f66562h && (lVar = this.f66561g) != null) {
            lVar.dispose();
        }
        this.f66560f.dispose();
    }

    @Override // j3.e
    public void e(float f10, float f11, float f12, float f13) {
        this.f66569o[this.f66556b + this.f66566l] = Color.toFloatBits(f10, f11, f12, f13);
    }

    @Override // j3.e
    public void f(float f10, float f11, float f12) {
        int i10 = this.f66556b;
        float[] fArr = this.f66569o;
        fArr[i10] = f10;
        fArr[i10 + 1] = f11;
        fArr[i10 + 2] = f12;
        this.f66557c = 0;
        this.f66556b = i10 + this.f66564j;
        this.f66559e++;
    }

    @Override // j3.e
    public int g() {
        return this.f66558d;
    }

    @Override // j3.e
    public void h(Matrix4 matrix4, int i10) {
        this.f66568n.set(matrix4);
        this.f66555a = i10;
    }

    public void l() {
        if (this.f66559e == 0) {
            return;
        }
        this.f66561g.u();
        this.f66561g.Y("u_projModelView", this.f66568n);
        for (int i10 = 0; i10 < this.f66563i; i10++) {
            this.f66561g.b0(this.f66570p[i10], i10);
        }
        this.f66560f.T(this.f66569o, 0, this.f66556b);
        this.f66560f.O(this.f66561g, this.f66555a);
        this.f66557c = 0;
        this.f66556b = 0;
        this.f66559e = 0;
    }

    public d(int i10, boolean z10, boolean z11, int i11, l lVar) {
        this.f66568n = new Matrix4();
        this.f66558d = i10;
        this.f66563i = i11;
        this.f66561g = lVar;
        Mesh mesh = new Mesh(false, i10, 0, b(z10, z11, i11));
        this.f66560f = mesh;
        this.f66569o = new float[i10 * (mesh.L().f33294b / 4)];
        this.f66564j = mesh.L().f33294b / 4;
        this.f66565k = mesh.K(8) != null ? mesh.K(8).f33289e / 4 : 0;
        this.f66566l = mesh.K(4) != null ? mesh.K(4).f33289e / 4 : 0;
        this.f66567m = mesh.K(16) != null ? mesh.K(16).f33289e / 4 : 0;
        this.f66570p = new String[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f66570p[i12] = "u_sampler" + i12;
        }
    }
}
