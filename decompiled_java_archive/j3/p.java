package j3;

import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.s;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public class p implements q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final IntBuffer f66642l = BufferUtils.f(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.graphics.l f66643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FloatBuffer f66644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteBuffer f66645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f66647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f66648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f66650h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f66651i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f66652j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s f66653k = new s();

    public p(boolean z10, int i10, com.badlogic.gdx.graphics.l lVar) {
        this.f66648f = z10;
        this.f66643a = lVar;
        ByteBuffer byteBufferG = BufferUtils.g(lVar.f33294b * i10);
        this.f66645c = byteBufferG;
        FloatBuffer floatBufferAsFloatBuffer = byteBufferG.asFloatBuffer();
        this.f66644b = floatBufferAsFloatBuffer;
        this.f66646d = true;
        floatBufferAsFloatBuffer.flip();
        byteBufferG.flip();
        this.f66647e = d3.g.f64394h.H();
        this.f66649g = z10 ? 35044 : 35048;
        G();
    }

    private void F() {
        if (this.f66651i) {
            d3.g.f64394h.p(34962, this.f66647e);
            d3.g.f64394h.d0(34962, this.f66645c.limit(), this.f66645c, this.f66649g);
            this.f66650h = false;
        }
    }

    @Override // j3.q
    public void B(float[] fArr, int i10, int i11) {
        this.f66650h = true;
        BufferUtils.a(fArr, this.f66645c, i11, i10);
        this.f66644b.position(0);
        this.f66644b.limit(i11);
        F();
    }

    public final void G() {
        IntBuffer intBuffer = f66642l;
        intBuffer.clear();
        d3.g.f64395i.c0(1, intBuffer);
        this.f66652j = intBuffer.get();
    }

    public final void H() {
        if (this.f66652j != -1) {
            IntBuffer intBuffer = f66642l;
            intBuffer.clear();
            intBuffer.put(this.f66652j);
            intBuffer.flip();
            d3.g.f64395i.g(1, intBuffer);
            this.f66652j = -1;
        }
    }

    public final void I(l lVar) {
        if (this.f66653k.f33719b == 0) {
            return;
        }
        int size = this.f66643a.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iE = this.f66653k.e(i10);
            if (iE >= 0) {
                lVar.I(iE);
            }
        }
    }

    @Override // j3.q
    public int c() {
        return (this.f66644b.limit() * 4) / this.f66643a.f33294b;
    }

    public final void d(l lVar, int[] iArr) {
        l lVar2;
        int i10 = 0;
        boolean z10 = this.f66653k.f33719b != 0;
        int size = this.f66643a.size();
        if (z10) {
            if (iArr == null) {
                for (int i11 = 0; z10 && i11 < size; i11++) {
                    z10 = lVar.Q(this.f66643a.d(i11).f33290f) == this.f66653k.e(i11);
                }
            } else {
                z10 = iArr.length == this.f66653k.f33719b;
                for (int i12 = 0; z10 && i12 < size; i12++) {
                    z10 = iArr[i12] == this.f66653k.e(i12);
                }
            }
        }
        if (z10) {
            return;
        }
        d3.g.f64393g.p(34962, this.f66647e);
        I(lVar);
        this.f66653k.c();
        while (i10 < size) {
            com.badlogic.gdx.graphics.k kVarD = this.f66643a.d(i10);
            if (iArr == null) {
                this.f66653k.a(lVar.Q(kVarD.f33290f));
            } else {
                this.f66653k.a(iArr[i10]);
            }
            int iE = this.f66653k.e(i10);
            if (iE < 0) {
                lVar2 = lVar;
            } else {
                lVar.K(iE);
                lVar2 = lVar;
                lVar2.c0(iE, kVarD.f33286b, kVarD.f33288d, kVarD.f33287c, this.f66643a.f33294b, kVarD.f33289e);
            }
            i10++;
            lVar = lVar2;
        }
    }

    @Override // j3.q, com.badlogic.gdx.utils.n
    public void dispose() {
        com.badlogic.gdx.graphics.e eVar = d3.g.f64395i;
        eVar.p(34962, 0);
        eVar.f(this.f66647e);
        this.f66647e = 0;
        if (this.f66646d) {
            BufferUtils.b(this.f66645c);
        }
        H();
    }

    @Override // j3.q
    public void i(l lVar, int[] iArr) {
        com.badlogic.gdx.graphics.e eVar = d3.g.f64395i;
        eVar.j(this.f66652j);
        d(lVar, iArr);
        o(eVar);
        this.f66651i = true;
    }

    @Override // j3.q
    public void invalidate() {
        this.f66647e = d3.g.f64395i.H();
        G();
        this.f66650h = true;
    }

    public final void o(com.badlogic.gdx.graphics.d dVar) {
        if (this.f66650h) {
            dVar.p(34962, this.f66647e);
            this.f66645c.limit(this.f66644b.limit() * 4);
            dVar.d0(34962, this.f66645c.limit(), this.f66645c, this.f66649g);
            this.f66650h = false;
        }
    }

    @Override // j3.q
    public void r(l lVar, int[] iArr) {
        d3.g.f64395i.j(0);
        this.f66651i = false;
    }

    @Override // j3.q
    public com.badlogic.gdx.graphics.l y() {
        return this.f66643a;
    }
}
