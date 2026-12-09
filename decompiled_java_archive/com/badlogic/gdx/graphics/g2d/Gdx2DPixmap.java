package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Gdx2DPixmap implements com.badlogic.gdx.utils.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f32969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteBuffer f32973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long[] f32974f;

    public Gdx2DPixmap(byte[] bArr, int i10, int i11, int i12) throws IOException {
        long[] jArr = new long[4];
        this.f32974f = jArr;
        ByteBuffer byteBufferLoad = load(jArr, bArr, i10, i11);
        this.f32973e = byteBufferLoad;
        if (byteBufferLoad == null) {
            throw new IOException("Error loading pixmap: " + getFailureReason());
        }
        long[] jArr2 = this.f32974f;
        this.f32969a = jArr2[0];
        this.f32970b = (int) jArr2[1];
        this.f32971c = (int) jArr2[2];
        int i13 = (int) jArr2[3];
        this.f32972d = i13;
        if (i12 == 0 || i12 == i13) {
            return;
        }
        o(i12);
    }

    public static String I(int i10) {
        switch (i10) {
            case 1:
                return "alpha";
            case 2:
                return "luminance alpha";
            case 3:
                return "rgb888";
            case 4:
                return "rgba8888";
            case 5:
                return "rgb565";
            case 6:
                return "rgba4444";
            default:
                return "unknown";
        }
    }

    public static int Q(int i10) {
        switch (i10) {
            case 1:
                return 6406;
            case 2:
                return 6410;
            case 3:
            case 5:
                return 6407;
            case 4:
            case 6:
                return 6408;
            default:
                throw new GdxRuntimeException("unknown format: " + i10);
        }
    }

    public static int R(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
                return 5121;
            case 5:
                return 33635;
            case 6:
                return 32819;
            default:
                throw new GdxRuntimeException("unknown format: " + i10);
        }
    }

    private static native void clear(long j10, int i10);

    private static native void drawPixmap(long j10, long j11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17);

    private static native void free(long j10);

    public static native String getFailureReason();

    private static native ByteBuffer load(long[] jArr, byte[] bArr, int i10, int i11);

    private static native ByteBuffer newPixmap(long[] jArr, int i10, int i11, int i12);

    private static native void setBlend(long j10, int i10);

    public void F(Gdx2DPixmap gdx2DPixmap, int i10, int i11, int i12, int i13, int i14, int i15) {
        drawPixmap(gdx2DPixmap.f32969a, this.f32969a, i10, i11, i14, i15, i12, i13, i14, i15);
    }

    public void G(Gdx2DPixmap gdx2DPixmap, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        drawPixmap(gdx2DPixmap.f32969a, this.f32969a, i10, i11, i12, i13, i14, i15, i16, i17);
    }

    public int H() {
        return this.f32972d;
    }

    public int J() {
        return K();
    }

    public int K() {
        return Q(this.f32972d);
    }

    public int L() {
        return R(this.f32972d);
    }

    public int M() {
        return this.f32971c;
    }

    public ByteBuffer N() {
        return this.f32973e;
    }

    public int O() {
        return this.f32970b;
    }

    public void P(int i10) {
        setBlend(this.f32969a, i10);
    }

    public void d(int i10) {
        clear(this.f32969a, i10);
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        free(this.f32969a);
    }

    public final void o(int i10) {
        Gdx2DPixmap gdx2DPixmap = new Gdx2DPixmap(this.f32970b, this.f32971c, i10);
        gdx2DPixmap.P(0);
        gdx2DPixmap.F(this, 0, 0, 0, 0, this.f32970b, this.f32971c);
        dispose();
        this.f32969a = gdx2DPixmap.f32969a;
        this.f32972d = gdx2DPixmap.f32972d;
        this.f32971c = gdx2DPixmap.f32971c;
        this.f32974f = gdx2DPixmap.f32974f;
        this.f32973e = gdx2DPixmap.f32973e;
        this.f32970b = gdx2DPixmap.f32970b;
    }

    public Gdx2DPixmap(int i10, int i11, int i12) throws GdxRuntimeException {
        long[] jArr = new long[4];
        this.f32974f = jArr;
        ByteBuffer byteBufferNewPixmap = newPixmap(jArr, i10, i11, i12);
        this.f32973e = byteBufferNewPixmap;
        if (byteBufferNewPixmap != null) {
            long[] jArr2 = this.f32974f;
            this.f32969a = jArr2[0];
            this.f32970b = (int) jArr2[1];
            this.f32971c = (int) jArr2[2];
            this.f32972d = (int) jArr2[3];
            return;
        }
        throw new GdxRuntimeException("Unable to allocate memory for pixmap: " + i10 + "x" + i11 + ", " + I(i12));
    }
}
