package j3;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public class m implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.graphics.l f66621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FloatBuffer f66622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteBuffer f66623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66624d = false;

    public m(int i10, com.badlogic.gdx.graphics.l lVar) {
        this.f66621a = lVar;
        ByteBuffer byteBufferG = BufferUtils.g(lVar.f33294b * i10);
        this.f66623c = byteBufferG;
        FloatBuffer floatBufferAsFloatBuffer = byteBufferG.asFloatBuffer();
        this.f66622b = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.flip();
        byteBufferG.flip();
    }

    @Override // j3.q
    public void B(float[] fArr, int i10, int i11) {
        BufferUtils.a(fArr, this.f66623c, i11, i10);
        this.f66622b.position(0);
        this.f66622b.limit(i11);
    }

    @Override // j3.q
    public int c() {
        return (this.f66622b.limit() * 4) / this.f66621a.f33294b;
    }

    @Override // j3.q, com.badlogic.gdx.utils.n
    public void dispose() {
        BufferUtils.b(this.f66623c);
    }

    @Override // j3.q
    public void i(l lVar, int[] iArr) {
        int size = this.f66621a.size();
        this.f66623c.limit(this.f66622b.limit() * 4);
        if (iArr == null) {
            for (int i10 = 0; i10 < size; i10++) {
                com.badlogic.gdx.graphics.k kVarD = this.f66621a.d(i10);
                int iQ = lVar.Q(kVarD.f33290f);
                if (iQ >= 0) {
                    lVar.K(iQ);
                    if (kVarD.f33288d == 5126) {
                        this.f66622b.position(kVarD.f33289e / 4);
                        lVar.d0(iQ, kVarD.f33286b, kVarD.f33288d, kVarD.f33287c, this.f66621a.f33294b, this.f66622b);
                    } else {
                        this.f66623c.position(kVarD.f33289e);
                        lVar.d0(iQ, kVarD.f33286b, kVarD.f33288d, kVarD.f33287c, this.f66621a.f33294b, this.f66623c);
                    }
                }
            }
        } else {
            for (int i11 = 0; i11 < size; i11++) {
                com.badlogic.gdx.graphics.k kVarD2 = this.f66621a.d(i11);
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    lVar.K(i12);
                    if (kVarD2.f33288d == 5126) {
                        this.f66622b.position(kVarD2.f33289e / 4);
                        lVar.d0(i12, kVarD2.f33286b, kVarD2.f33288d, kVarD2.f33287c, this.f66621a.f33294b, this.f66622b);
                    } else {
                        this.f66623c.position(kVarD2.f33289e);
                        lVar.d0(i12, kVarD2.f33286b, kVarD2.f33288d, kVarD2.f33287c, this.f66621a.f33294b, this.f66623c);
                    }
                }
            }
        }
        this.f66624d = true;
    }

    @Override // j3.q
    public void r(l lVar, int[] iArr) {
        int size = this.f66621a.size();
        if (iArr == null) {
            for (int i10 = 0; i10 < size; i10++) {
                lVar.J(this.f66621a.d(i10).f33290f);
            }
        } else {
            for (int i11 = 0; i11 < size; i11++) {
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    lVar.I(i12);
                }
            }
        }
        this.f66624d = false;
    }

    @Override // j3.q
    public com.badlogic.gdx.graphics.l y() {
        return this.f66621a;
    }

    @Override // j3.q
    public void invalidate() {
    }
}
