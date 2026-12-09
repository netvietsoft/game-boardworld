package j3;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.graphics.l f66633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FloatBuffer f66634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteBuffer f66635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f66637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f66638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f66640h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f66641i = false;

    public o(boolean z10, int i10, com.badlogic.gdx.graphics.l lVar) {
        this.f66638f = z10;
        this.f66633a = lVar;
        ByteBuffer byteBufferD = BufferUtils.d(lVar.f33294b * i10);
        this.f66635c = byteBufferD;
        this.f66637e = true;
        this.f66639g = z10 ? 35044 : 35048;
        FloatBuffer floatBufferAsFloatBuffer = byteBufferD.asFloatBuffer();
        this.f66634b = floatBufferAsFloatBuffer;
        this.f66636d = o();
        floatBufferAsFloatBuffer.flip();
        byteBufferD.flip();
    }

    private void d() {
        if (this.f66641i) {
            d3.g.f64394h.L(34962, 0, this.f66635c.limit(), this.f66635c);
            this.f66640h = false;
        }
    }

    private int o() {
        int iH = d3.g.f64394h.H();
        d3.g.f64394h.p(34962, iH);
        d3.g.f64394h.d0(34962, this.f66635c.capacity(), null, this.f66639g);
        d3.g.f64394h.p(34962, 0);
        return iH;
    }

    @Override // j3.q
    public void B(float[] fArr, int i10, int i11) {
        this.f66640h = true;
        if (this.f66637e) {
            BufferUtils.a(fArr, this.f66635c, i11, i10);
            this.f66634b.position(0);
            this.f66634b.limit(i11);
        } else {
            this.f66634b.clear();
            this.f66634b.put(fArr, i10, i11);
            this.f66634b.flip();
            this.f66635c.position(0);
            this.f66635c.limit(this.f66634b.limit() << 2);
        }
        d();
    }

    @Override // j3.q
    public int c() {
        return (this.f66634b.limit() * 4) / this.f66633a.f33294b;
    }

    @Override // j3.q, com.badlogic.gdx.utils.n
    public void dispose() {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        dVar.p(34962, 0);
        dVar.f(this.f66636d);
        this.f66636d = 0;
    }

    @Override // j3.q
    public void i(l lVar, int[] iArr) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        dVar.p(34962, this.f66636d);
        if (this.f66640h) {
            this.f66635c.limit(this.f66634b.limit() * 4);
            dVar.d0(34962, this.f66635c.limit(), this.f66635c, this.f66639g);
            this.f66640h = false;
        }
        int size = this.f66633a.size();
        if (iArr == null) {
            for (int i10 = 0; i10 < size; i10++) {
                com.badlogic.gdx.graphics.k kVarD = this.f66633a.d(i10);
                int iQ = lVar.Q(kVarD.f33290f);
                if (iQ >= 0) {
                    lVar.K(iQ);
                    lVar.c0(iQ, kVarD.f33286b, kVarD.f33288d, kVarD.f33287c, this.f66633a.f33294b, kVarD.f33289e);
                }
            }
        } else {
            for (int i11 = 0; i11 < size; i11++) {
                com.badlogic.gdx.graphics.k kVarD2 = this.f66633a.d(i11);
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    lVar.K(i12);
                    lVar.c0(i12, kVarD2.f33286b, kVarD2.f33288d, kVarD2.f33287c, this.f66633a.f33294b, kVarD2.f33289e);
                }
            }
        }
        this.f66641i = true;
    }

    @Override // j3.q
    public void invalidate() {
        this.f66636d = o();
        this.f66640h = true;
    }

    @Override // j3.q
    public void r(l lVar, int[] iArr) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        int size = this.f66633a.size();
        if (iArr == null) {
            for (int i10 = 0; i10 < size; i10++) {
                lVar.J(this.f66633a.d(i10).f33290f);
            }
        } else {
            for (int i11 = 0; i11 < size; i11++) {
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    lVar.I(i12);
                }
            }
        }
        dVar.p(34962, 0);
        this.f66641i = false;
    }

    @Override // j3.q
    public com.badlogic.gdx.graphics.l y() {
        return this.f66633a;
    }
}
