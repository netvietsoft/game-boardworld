package j3;

import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public class n implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.badlogic.gdx.graphics.l f66625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FloatBuffer f66626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer f66627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66628d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66631g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f66632h = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f66629e = d3.g.f64394h.H();

    public n(boolean z10, int i10, com.badlogic.gdx.graphics.l lVar) {
        ByteBuffer byteBufferG = BufferUtils.g(lVar.f33294b * i10);
        byteBufferG.limit(0);
        o(byteBufferG, true, lVar);
        F(z10 ? 35044 : 35048);
    }

    @Override // j3.q
    public void B(float[] fArr, int i10, int i11) {
        this.f66631g = true;
        BufferUtils.a(fArr, this.f66627c, i11, i10);
        this.f66626b.position(0);
        this.f66626b.limit(i11);
        d();
    }

    public void F(int i10) {
        if (this.f66632h) {
            throw new GdxRuntimeException("Cannot change usage while VBO is bound");
        }
        this.f66630f = i10;
    }

    @Override // j3.q
    public int c() {
        return (this.f66626b.limit() * 4) / this.f66625a.f33294b;
    }

    public final void d() {
        if (this.f66632h) {
            d3.g.f64394h.d0(34962, this.f66627c.limit(), this.f66627c, this.f66630f);
            this.f66631g = false;
        }
    }

    @Override // j3.q, com.badlogic.gdx.utils.n
    public void dispose() {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        dVar.p(34962, 0);
        dVar.f(this.f66629e);
        this.f66629e = 0;
        if (this.f66628d) {
            BufferUtils.b(this.f66627c);
        }
    }

    @Override // j3.q
    public void i(l lVar, int[] iArr) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        dVar.p(34962, this.f66629e);
        if (this.f66631g) {
            this.f66627c.limit(this.f66626b.limit() * 4);
            dVar.d0(34962, this.f66627c.limit(), this.f66627c, this.f66630f);
            this.f66631g = false;
        }
        int size = this.f66625a.size();
        if (iArr == null) {
            for (int i10 = 0; i10 < size; i10++) {
                com.badlogic.gdx.graphics.k kVarD = this.f66625a.d(i10);
                int iQ = lVar.Q(kVarD.f33290f);
                if (iQ >= 0) {
                    lVar.K(iQ);
                    lVar.c0(iQ, kVarD.f33286b, kVarD.f33288d, kVarD.f33287c, this.f66625a.f33294b, kVarD.f33289e);
                }
            }
        } else {
            for (int i11 = 0; i11 < size; i11++) {
                com.badlogic.gdx.graphics.k kVarD2 = this.f66625a.d(i11);
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    lVar.K(i12);
                    lVar.c0(i12, kVarD2.f33286b, kVarD2.f33288d, kVarD2.f33287c, this.f66625a.f33294b, kVarD2.f33289e);
                }
            }
        }
        this.f66632h = true;
    }

    @Override // j3.q
    public void invalidate() {
        this.f66629e = d3.g.f64394h.H();
        this.f66631g = true;
    }

    public void o(Buffer buffer, boolean z10, com.badlogic.gdx.graphics.l lVar) {
        ByteBuffer byteBuffer;
        if (this.f66632h) {
            throw new GdxRuntimeException("Cannot change attributes while VBO is bound");
        }
        if (this.f66628d && (byteBuffer = this.f66627c) != null) {
            BufferUtils.b(byteBuffer);
        }
        this.f66625a = lVar;
        if (!(buffer instanceof ByteBuffer)) {
            throw new GdxRuntimeException("Only ByteBuffer is currently supported");
        }
        ByteBuffer byteBuffer2 = (ByteBuffer) buffer;
        this.f66627c = byteBuffer2;
        this.f66628d = z10;
        int iLimit = byteBuffer2.limit();
        ByteBuffer byteBuffer3 = this.f66627c;
        byteBuffer3.limit(byteBuffer3.capacity());
        this.f66626b = this.f66627c.asFloatBuffer();
        this.f66627c.limit(iLimit);
        this.f66626b.limit(iLimit / 4);
    }

    @Override // j3.q
    public void r(l lVar, int[] iArr) {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        int size = this.f66625a.size();
        if (iArr == null) {
            for (int i10 = 0; i10 < size; i10++) {
                lVar.J(this.f66625a.d(i10).f33290f);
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
        this.f66632h = false;
    }

    @Override // j3.q
    public com.badlogic.gdx.graphics.l y() {
        return this.f66625a;
    }
}
