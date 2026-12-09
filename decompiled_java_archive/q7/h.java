package q7;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.p0;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends i3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f70347d = {102, 105, 114, 101};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i3.a f70348c;

    public h(i3.a aVar) {
        super(aVar.k(), aVar.r());
        this.f70348c = aVar;
    }

    public static i3.a u(String str) {
        return new h(g.a(str));
    }

    @Override // i3.a
    public i3.a a(String str) {
        return new h(this.f70348c.a(str));
    }

    @Override // i3.a
    public boolean c() {
        return this.f70348c.c();
    }

    @Override // i3.a
    public File e() {
        return this.f70348c.e();
    }

    @Override // i3.a
    public long f() {
        return this.f70348c.f();
    }

    @Override // i3.a
    public i3.a j() {
        return new h(this.f70348c.j());
    }

    @Override // i3.a
    public InputStream l() {
        byte[] bArr;
        int i10;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f70348c.l());
        try {
            byte[] bArr2 = f70347d;
            bufferedInputStream.mark(bArr2.length);
            byte[] bArr3 = new byte[bArr2.length];
            boolean z10 = false;
            int i11 = 0;
            while (true) {
                bArr = f70347d;
                if (i11 >= bArr.length || (i10 = bufferedInputStream.read(bArr3, i11, bArr.length - i11)) < 0) {
                    break;
                    break;
                }
                i11 += i10;
            }
            boolean z11 = i11 == bArr.length;
            if (!z11) {
                z10 = z11;
                break;
            }
            int i12 = 0;
            while (true) {
                byte[] bArr4 = f70347d;
                if (i12 >= bArr4.length) {
                    z10 = z11;
                    break;
                }
                if (bArr3[i12] != bArr4[i12]) {
                    break;
                }
                i12++;
            }
            if (!z10) {
                bufferedInputStream.reset();
            }
            return bufferedInputStream;
        } catch (IOException e10) {
            p0.a(bufferedInputStream);
            throw new GdxRuntimeException("Lỗi đọc file: " + this.f70348c, e10);
        }
    }

    @Override // i3.a
    public i3.a q(String str) {
        return new h(this.f70348c.q(str));
    }
}
