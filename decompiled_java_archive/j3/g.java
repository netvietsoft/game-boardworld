package j3;

import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ShortBuffer f66574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f66575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f66578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66579f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66580g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f66581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f66582i;

    public g(boolean z10, int i10) {
        boolean z11 = i10 == 0;
        this.f66582i = z11;
        ByteBuffer byteBufferG = BufferUtils.g((z11 ? 1 : i10) * 2);
        this.f66575b = byteBufferG;
        this.f66578e = true;
        ShortBuffer shortBufferAsShortBuffer = byteBufferG.asShortBuffer();
        this.f66574a = shortBufferAsShortBuffer;
        this.f66576c = true;
        shortBufferAsShortBuffer.flip();
        byteBufferG.flip();
        this.f66577d = d3.g.f64394h.H();
        this.f66581h = z10 ? 35044 : 35048;
    }

    @Override // j3.i, com.badlogic.gdx.utils.n
    public void dispose() {
        d3.g.f64394h.p(34963, 0);
        d3.g.f64394h.f(this.f66577d);
        this.f66577d = 0;
        if (this.f66576c) {
            BufferUtils.b(this.f66575b);
        }
    }

    @Override // j3.i
    public void f() {
        d3.g.f64394h.p(34963, 0);
        this.f66580g = false;
    }

    @Override // j3.i
    public void invalidate() {
        this.f66577d = d3.g.f64394h.H();
        this.f66579f = true;
    }

    @Override // j3.i
    public void k(short[] sArr, int i10, int i11) {
        this.f66579f = true;
        this.f66574a.clear();
        this.f66574a.put(sArr, i10, i11);
        this.f66574a.flip();
        this.f66575b.position(0);
        this.f66575b.limit(i11 << 1);
        if (this.f66580g) {
            d3.g.f64394h.d0(34963, this.f66575b.limit(), this.f66575b, this.f66581h);
            this.f66579f = false;
        }
    }

    @Override // j3.i
    public int l() {
        if (this.f66582i) {
            return 0;
        }
        return this.f66574a.capacity();
    }

    @Override // j3.i
    public ShortBuffer n(boolean z10) {
        this.f66579f = z10 | this.f66579f;
        return this.f66574a;
    }

    @Override // j3.i
    public void u() {
        int i10 = this.f66577d;
        if (i10 == 0) {
            throw new GdxRuntimeException("No buffer allocated!");
        }
        d3.g.f64394h.p(34963, i10);
        if (this.f66579f) {
            this.f66575b.limit(this.f66574a.limit() * 2);
            d3.g.f64394h.d0(34963, this.f66575b.limit(), this.f66575b, this.f66581h);
            this.f66579f = false;
        }
        this.f66580g = true;
    }

    @Override // j3.i
    public int w() {
        if (this.f66582i) {
            return 0;
        }
        return this.f66574a.limit();
    }
}
