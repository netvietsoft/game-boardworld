package j3;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.y;
import com.badlogic.gdx.utils.z;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public class l implements com.badlogic.gdx.utils.n {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f66596u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static String f66597v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static String f66598w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final z<Application, com.badlogic.gdx.utils.b<l>> f66599x = new z<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final IntBuffer f66600y = BufferUtils.f(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f66602b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f66606f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String[] f66610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f66611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f66612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f66613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final FloatBuffer f66614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f66615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f66616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f66617q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f66601a = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y<String> f66603c = new y<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y<String> f66604d = new y<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y<String> f66605e = new y<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y<String> f66607g = new y<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y<String> f66608h = new y<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y<String> f66609i = new y<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f66618r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public IntBuffer f66619s = BufferUtils.f(1);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public IntBuffer f66620t = BufferUtils.f(1);

    public l(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("vertex shader must not be null");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("fragment shader must not be null");
        }
        String str3 = f66597v;
        if (str3 != null && str3.length() > 0) {
            str = f66597v + str;
        }
        String str4 = f66598w;
        if (str4 != null && str4.length() > 0) {
            str2 = f66598w + str2;
        }
        this.f66615o = str;
        this.f66616p = str2;
        this.f66614n = BufferUtils.e(16);
        G(str, str2);
        if (U()) {
            M();
            P();
            d(d3.g.f64387a, this);
        }
    }

    public static void F(Application application) {
        f66599x.t(application);
    }

    public static String S() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed shaders/app: { ");
        z.c<Application> it = f66599x.n().iterator();
        while (it.hasNext()) {
            sb.append(f66599x.f(it.next()).f33589b);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void T(Application application) {
        com.badlogic.gdx.utils.b<l> bVarF;
        if (d3.g.f64394h == null || (bVarF = f66599x.f(application)) == null) {
            return;
        }
        for (int i10 = 0; i10 < bVarF.f33589b; i10++) {
            bVarF.get(i10).f66617q = true;
            bVarF.get(i10).o();
        }
    }

    public final void G(String str, String str2) {
        this.f66612l = W(35633, str);
        int iW = W(35632, str2);
        this.f66613m = iW;
        if (this.f66612l == -1 || iW == -1) {
            this.f66602b = false;
            return;
        }
        int iV = V(H());
        this.f66611k = iV;
        if (iV == -1) {
            this.f66602b = false;
        } else {
            this.f66602b = true;
        }
    }

    public int H() {
        int iS = d3.g.f64394h.S();
        if (iS != 0) {
            return iS;
        }
        return -1;
    }

    public void I(int i10) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        dVar.x(i10);
    }

    public void J(String str) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        int iL = L(str);
        if (iL == -1) {
            return;
        }
        dVar.x(iL);
    }

    public void K(int i10) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        dVar.B(i10);
    }

    public final int L(String str) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        int iC = this.f66607g.c(str, -2);
        if (iC != -2) {
            return iC;
        }
        int iI0 = dVar.i0(this.f66611k, str);
        this.f66607g.k(str, iI0);
        return iI0;
    }

    public final void M() {
        this.f66619s.clear();
        d3.g.f64394h.E(this.f66611k, 35721, this.f66619s);
        int i10 = this.f66619s.get(0);
        this.f66610j = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f66619s.clear();
            this.f66619s.put(0, 1);
            this.f66620t.clear();
            String strL = d3.g.f64394h.l(this.f66611k, i11, this.f66619s, this.f66620t);
            this.f66607g.k(strL, d3.g.f64394h.i0(this.f66611k, strL));
            this.f66608h.k(strL, this.f66620t.get(0));
            this.f66609i.k(strL, this.f66619s.get(0));
            this.f66610j[i11] = strL;
        }
    }

    public final int N(String str) {
        return O(str, f66596u);
    }

    public int O(String str, boolean z10) {
        int iC = this.f66603c.c(str, -2);
        if (iC == -2) {
            iC = d3.g.f64394h.e0(this.f66611k, str);
            if (iC == -1 && z10) {
                if (!this.f66602b) {
                    throw new IllegalStateException("An attempted fetch uniform from uncompiled shader \n" + R());
                }
                throw new IllegalArgumentException("No uniform with name '" + str + "' in shader");
            }
            this.f66603c.k(str, iC);
        }
        return iC;
    }

    public final void P() {
        this.f66619s.clear();
        d3.g.f64394h.E(this.f66611k, 35718, this.f66619s);
        int i10 = this.f66619s.get(0);
        this.f66606f = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f66619s.clear();
            this.f66619s.put(0, 1);
            this.f66620t.clear();
            String strD = d3.g.f64394h.d(this.f66611k, i11, this.f66619s, this.f66620t);
            this.f66603c.k(strD, d3.g.f64394h.e0(this.f66611k, strD));
            this.f66604d.k(strD, this.f66620t.get(0));
            this.f66605e.k(strD, this.f66619s.get(0));
            this.f66606f[i11] = strD;
        }
    }

    public int Q(String str) {
        return this.f66607g.c(str, -1);
    }

    public String R() {
        if (!this.f66602b) {
            return this.f66601a;
        }
        String strM = d3.g.f64394h.M(this.f66611k);
        this.f66601a = strM;
        return strM;
    }

    public boolean U() {
        return this.f66602b;
    }

    public final int V(int i10) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        if (i10 == -1) {
            return -1;
        }
        dVar.P(i10, this.f66612l);
        dVar.P(i10, this.f66613m);
        dVar.s(i10);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        IntBuffer intBufferAsIntBuffer = byteBufferAllocateDirect.asIntBuffer();
        dVar.E(i10, 35714, intBufferAsIntBuffer);
        if (intBufferAsIntBuffer.get(0) != 0) {
            return i10;
        }
        this.f66601a = d3.g.f64394h.M(i10);
        return -1;
    }

    public final int W(int i10, String str) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        IntBuffer intBufferF = BufferUtils.f(1);
        int iM0 = dVar.m0(i10);
        if (iM0 == 0) {
            return -1;
        }
        dVar.c(iM0, str);
        dVar.Y(iM0);
        dVar.G(iM0, 35713, intBufferF);
        if (intBufferF.get(0) != 0) {
            return iM0;
        }
        String strH0 = dVar.h0(iM0);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f66601a);
        sb.append(i10 == 35633 ? "Vertex shader\n" : "Fragment shader:\n");
        this.f66601a = sb.toString();
        this.f66601a += strH0;
        return -1;
    }

    public void X(int i10, Matrix4 matrix4, boolean z10) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        dVar.l0(i10, 1, z10, matrix4.val, 0);
    }

    public void Y(String str, Matrix4 matrix4) {
        Z(str, matrix4, false);
    }

    public void Z(String str, Matrix4 matrix4, boolean z10) {
        X(N(str), matrix4, z10);
    }

    public void a0(String str, float f10) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        dVar.U(N(str), f10);
    }

    public void b0(String str, int i10) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        dVar.o(N(str), i10);
    }

    public void c0(int i10, int i11, int i12, boolean z10, int i13, int i14) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        dVar.h(i10, i11, i12, z10, i13, i14);
    }

    public final void d(Application application, l lVar) {
        z<Application, com.badlogic.gdx.utils.b<l>> zVar = f66599x;
        com.badlogic.gdx.utils.b<l> bVarF = zVar.f(application);
        if (bVarF == null) {
            bVarF = new com.badlogic.gdx.utils.b<>();
        }
        bVarF.a(lVar);
        zVar.r(application, bVarF);
    }

    public void d0(int i10, int i11, int i12, boolean z10, int i13, Buffer buffer) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        dVar.X(i10, i11, i12, z10, i13, buffer);
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        dVar.i(0);
        dVar.O(this.f66612l);
        dVar.O(this.f66613m);
        dVar.F(this.f66611k);
        z<Application, com.badlogic.gdx.utils.b<l>> zVar = f66599x;
        if (zVar.f(d3.g.f64387a) != null) {
            zVar.f(d3.g.f64387a).v(this, true);
        }
    }

    public final void o() {
        if (this.f66617q) {
            G(this.f66615o, this.f66616p);
            this.f66617q = false;
        }
    }

    public void u() {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        dVar.i(this.f66611k);
    }
}
