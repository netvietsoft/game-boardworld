package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.n;
import j3.m;
import j3.o;
import j3.p;
import j3.q;
import java.nio.ShortBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Mesh implements n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Map<Application, com.badlogic.gdx.utils.b<Mesh>> f32889g = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f32890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j3.i f32891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Vector3 f32895f;

    public enum VertexDataType {
        VertexArray,
        VertexBufferObject,
        VertexBufferObjectSubData,
        VertexBufferObjectWithVAO
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32896a;

        static {
            int[] iArr = new int[VertexDataType.values().length];
            f32896a = iArr;
            try {
                iArr[VertexDataType.VertexBufferObject.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32896a[VertexDataType.VertexBufferObjectSubData.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32896a[VertexDataType.VertexBufferObjectWithVAO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32896a[VertexDataType.VertexArray.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Mesh(boolean z10, int i10, int i11, k... kVarArr) {
        this.f32892c = true;
        this.f32894e = false;
        this.f32895f = new Vector3();
        this.f32890a = N(z10, i10, new l(kVarArr));
        this.f32891b = new j3.g(z10, i11);
        this.f32893d = false;
        d(d3.g.f64387a, this);
    }

    public static void G(Application application) {
        f32889g.remove(application);
    }

    public static String J() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed meshes/app: { ");
        Iterator<Application> it = f32889g.keySet().iterator();
        while (it.hasNext()) {
            sb.append(f32889g.get(it.next()).f33589b);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void M(Application application) {
        com.badlogic.gdx.utils.b<Mesh> bVar = f32889g.get(application);
        if (bVar == null) {
            return;
        }
        for (int i10 = 0; i10 < bVar.f33589b; i10++) {
            bVar.get(i10).f32890a.invalidate();
            bVar.get(i10).f32891b.invalidate();
        }
    }

    public static void d(Application application, Mesh mesh) {
        Map<Application, com.badlogic.gdx.utils.b<Mesh>> map = f32889g;
        com.badlogic.gdx.utils.b<Mesh> bVar = map.get(application);
        if (bVar == null) {
            bVar = new com.badlogic.gdx.utils.b<>();
        }
        bVar.a(mesh);
        map.put(application, bVar);
    }

    public void F(j3.l lVar, int[] iArr, int[] iArr2) {
        this.f32890a.i(lVar, iArr);
        if (this.f32891b.w() > 0) {
            this.f32891b.u();
        }
    }

    public j3.i H() {
        return this.f32891b;
    }

    public ShortBuffer I(boolean z10) {
        return this.f32891b.n(z10);
    }

    public k K(int i10) {
        l lVarY = this.f32890a.y();
        int size = lVarY.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (lVarY.d(i11).f33285a == i10) {
                return lVarY.d(i11);
            }
        }
        return null;
    }

    public l L() {
        return this.f32890a.y();
    }

    public final q N(boolean z10, int i10, l lVar) {
        return d3.g.f64395i != null ? new p(z10, i10, lVar) : new j3.n(z10, i10, lVar);
    }

    public void O(j3.l lVar, int i10) {
        Q(lVar, i10, 0, this.f32891b.l() > 0 ? w() : c(), this.f32892c);
    }

    public void P(j3.l lVar, int i10, int i11, int i12) {
        Q(lVar, i10, i11, i12, this.f32892c);
    }

    public void Q(j3.l lVar, int i10, int i11, int i12, boolean z10) {
        if (i12 == 0) {
            return;
        }
        if (z10) {
            o(lVar);
        }
        if (this.f32893d) {
            if (this.f32891b.w() > 0) {
                ShortBuffer shortBufferN = this.f32891b.n(false);
                int iPosition = shortBufferN.position();
                shortBufferN.limit();
                shortBufferN.position(i11);
                d3.g.f64394h.w(i10, i12, 5123, shortBufferN);
                shortBufferN.position(iPosition);
            } else {
                d3.g.f64394h.J(i10, i11, i12);
            }
        } else {
            if (this.f32894e) {
                throw null;
            }
            if (this.f32891b.w() <= 0) {
                d3.g.f64394h.J(i10, i11, i12);
            } else {
                if (i12 + i11 > this.f32891b.l()) {
                    throw new GdxRuntimeException("Mesh attempting to access memory outside of the index buffer (count: " + i12 + ", offset: " + i11 + ", max: " + this.f32891b.l() + ")");
                }
                d3.g.f64394h.z(i10, i12, 5123, i11 * 2);
            }
        }
        if (z10) {
            U(lVar);
        }
    }

    public Mesh R(short[] sArr) {
        this.f32891b.k(sArr, 0, sArr.length);
        return this;
    }

    public Mesh S(short[] sArr, int i10, int i11) {
        this.f32891b.k(sArr, i10, i11);
        return this;
    }

    public Mesh T(float[] fArr, int i10, int i11) {
        this.f32890a.B(fArr, i10, i11);
        return this;
    }

    public void U(j3.l lVar) {
        V(lVar, null, null);
    }

    public void V(j3.l lVar, int[] iArr, int[] iArr2) {
        this.f32890a.r(lVar, iArr);
        if (this.f32891b.w() > 0) {
            this.f32891b.f();
        }
    }

    public int c() {
        return this.f32890a.c();
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        Map<Application, com.badlogic.gdx.utils.b<Mesh>> map = f32889g;
        if (map.get(d3.g.f64387a) != null) {
            map.get(d3.g.f64387a).v(this, true);
        }
        this.f32890a.dispose();
        this.f32891b.dispose();
    }

    public void o(j3.l lVar) {
        F(lVar, null, null);
    }

    public int w() {
        return this.f32891b.w();
    }

    public Mesh(VertexDataType vertexDataType, boolean z10, int i10, int i11, k... kVarArr) {
        this(vertexDataType, z10, i10, i11, new l(kVarArr));
    }

    public Mesh(VertexDataType vertexDataType, boolean z10, int i10, int i11, l lVar) {
        this.f32892c = true;
        this.f32894e = false;
        this.f32895f = new Vector3();
        int i12 = a.f32896a[vertexDataType.ordinal()];
        if (i12 == 1) {
            this.f32890a = new j3.n(z10, i10, lVar);
            this.f32891b = new j3.g(z10, i11);
            this.f32893d = false;
        } else if (i12 == 2) {
            this.f32890a = new o(z10, i10, lVar);
            this.f32891b = new j3.h(z10, i11);
            this.f32893d = false;
        } else if (i12 != 3) {
            this.f32890a = new m(i10, lVar);
            this.f32891b = new j3.f(i11);
            this.f32893d = true;
        } else {
            this.f32890a = new p(z10, i10, lVar);
            this.f32891b = new j3.h(z10, i11);
            this.f32893d = false;
        }
        d(d3.g.f64387a, this);
    }
}
