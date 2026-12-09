package j3;

import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ShortBuffer f66583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f66584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66587e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66588f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66589g;

    public h(boolean z10, int i10) {
        ByteBuffer byteBufferD = BufferUtils.d(i10 * 2);
        this.f66584b = byteBufferD;
        this.f66586d = true;
        this.f66589g = z10 ? 35044 : 35048;
        ShortBuffer shortBufferAsShortBuffer = byteBufferD.asShortBuffer();
        this.f66583a = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.flip();
        byteBufferD.flip();
        this.f66585c = d();
    }

    public final int d() {
        int iH = d3.g.f64394h.H();
        d3.g.f64394h.p(34963, iH);
        d3.g.f64394h.d0(34963, this.f66584b.capacity(), null, this.f66589g);
        d3.g.f64394h.p(34963, 0);
        return iH;
    }

    @Override // j3.i, com.badlogic.gdx.utils.n
    public void dispose() {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        dVar.p(34963, 0);
        dVar.f(this.f66585c);
        this.f66585c = 0;
    }

    @Override // j3.i
    public void f() {
        d3.g.f64394h.p(34963, 0);
        this.f66588f = false;
    }

    @Override // j3.i
    public void invalidate() {
        this.f66585c = d();
        this.f66587e = true;
    }

    @Override // j3.i
    public void k(short[] sArr, int i10, int i11) {
        this.f66587e = true;
        this.f66583a.clear();
        this.f66583a.put(sArr, i10, i11);
        this.f66583a.flip();
        this.f66584b.position(0);
        this.f66584b.limit(i11 << 1);
        if (this.f66588f) {
            d3.g.f64394h.L(34963, 0, this.f66584b.limit(), this.f66584b);
            this.f66587e = false;
        }
    }

    @Override // j3.i
    public int l() {
        return this.f66583a.capacity();
    }

    @Override // j3.i
    public ShortBuffer n(boolean z10) {
        this.f66587e = z10 | this.f66587e;
        return this.f66583a;
    }

    @Override // j3.i
    public void u() {
        int i10 = this.f66585c;
        if (i10 == 0) {
            throw new GdxRuntimeException("IndexBufferObject cannot be used after it has been disposed.");
        }
        d3.g.f64394h.p(34963, i10);
        if (this.f66587e) {
            this.f66584b.limit(this.f66583a.limit() * 2);
            d3.g.f64394h.L(34963, 0, this.f66584b.limit(), this.f66584b);
            this.f66587e = false;
        }
        this.f66588f = true;
    }

    @Override // j3.i
    public int w() {
        return this.f66583a.limit();
    }
}
