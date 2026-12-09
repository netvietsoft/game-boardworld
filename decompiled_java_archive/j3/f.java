package j3;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ShortBuffer f66571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f66572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66573c;

    public f(int i10) {
        boolean z10 = i10 == 0;
        this.f66573c = z10;
        ByteBuffer byteBufferG = BufferUtils.g((z10 ? 1 : i10) * 2);
        this.f66572b = byteBufferG;
        ShortBuffer shortBufferAsShortBuffer = byteBufferG.asShortBuffer();
        this.f66571a = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.flip();
        byteBufferG.flip();
    }

    @Override // j3.i, com.badlogic.gdx.utils.n
    public void dispose() {
        BufferUtils.b(this.f66572b);
    }

    @Override // j3.i
    public void k(short[] sArr, int i10, int i11) {
        this.f66571a.clear();
        this.f66571a.put(sArr, i10, i11);
        this.f66571a.flip();
        this.f66572b.position(0);
        this.f66572b.limit(i11 << 1);
    }

    @Override // j3.i
    public int l() {
        if (this.f66573c) {
            return 0;
        }
        return this.f66571a.capacity();
    }

    @Override // j3.i
    public ShortBuffer n(boolean z10) {
        return this.f66571a;
    }

    @Override // j3.i
    public int w() {
        if (this.f66573c) {
            return 0;
        }
        return this.f66571a.limit();
    }

    @Override // j3.i
    public void f() {
    }

    @Override // j3.i
    public void invalidate() {
    }

    @Override // j3.i
    public void u() {
    }
}
