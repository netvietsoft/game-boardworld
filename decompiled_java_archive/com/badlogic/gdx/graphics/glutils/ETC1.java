package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.n;
import com.badlogic.gdx.utils.p0;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public class ETC1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f33237a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f33238b = 36196;

    public static Pixmap a(a aVar, Pixmap.Format format) {
        int widthPKM;
        int i10;
        int heightPKM;
        if (aVar.o()) {
            widthPKM = getWidthPKM(aVar.f33241c, 0);
            heightPKM = getHeightPKM(aVar.f33241c, 0);
            i10 = 16;
        } else {
            widthPKM = aVar.f33239a;
            i10 = 0;
            heightPKM = aVar.f33240b;
        }
        int i11 = widthPKM;
        int iB = b(format);
        Pixmap pixmap = new Pixmap(i11, heightPKM, format);
        decodeImage(aVar.f33241c, i10, pixmap.L(), 0, i11, heightPKM, iB);
        return pixmap;
    }

    public static int b(Pixmap.Format format) {
        if (format == Pixmap.Format.RGB565) {
            return 2;
        }
        if (format == Pixmap.Format.RGB888) {
            return 3;
        }
        throw new GdxRuntimeException("Can only handle RGB565 or RGB888 images");
    }

    private static native void decodeImage(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, int i12, int i13, int i14);

    public static native int getHeightPKM(ByteBuffer byteBuffer, int i10);

    public static native int getWidthPKM(ByteBuffer byteBuffer, int i10);

    public static native boolean isValidPKM(ByteBuffer byteBuffer, int i10);

    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f33240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ByteBuffer f33241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f33242d;

        public a(int i10, int i11, ByteBuffer byteBuffer, int i12) {
            this.f33239a = i10;
            this.f33240b = i11;
            this.f33241c = byteBuffer;
            this.f33242d = i12;
            d();
        }

        public final void d() {
            if (f.k(this.f33239a) && f.k(this.f33240b)) {
                return;
            }
            System.out.println("ETC1Data warning: non-power-of-two ETC1 textures may crash the driver of PowerVR GPUs");
        }

        @Override // com.badlogic.gdx.utils.n
        public void dispose() {
            BufferUtils.b(this.f33241c);
        }

        public boolean o() {
            return this.f33242d == 16;
        }

        public String toString() {
            if (!o()) {
                return "raw [" + this.f33239a + "x" + this.f33240b + "], compressed: " + (this.f33241c.capacity() - ETC1.f33237a);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(ETC1.isValidPKM(this.f33241c, 0) ? "valid" : "invalid");
            sb.append(" pkm [");
            sb.append(ETC1.getWidthPKM(this.f33241c, 0));
            sb.append("x");
            sb.append(ETC1.getHeightPKM(this.f33241c, 0));
            sb.append("], compressed: ");
            sb.append(this.f33241c.capacity() - ETC1.f33237a);
            return sb.toString();
        }

        public a(i3.a aVar) throws Throwable {
            byte[] bArr = new byte[10240];
            DataInputStream dataInputStream = null;
            try {
                try {
                    DataInputStream dataInputStream2 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(aVar.l())));
                    try {
                        this.f33241c = BufferUtils.g(dataInputStream2.readInt());
                        while (true) {
                            int i10 = dataInputStream2.read(bArr);
                            if (i10 != -1) {
                                this.f33241c.put(bArr, 0, i10);
                            } else {
                                this.f33241c.position(0);
                                ByteBuffer byteBuffer = this.f33241c;
                                byteBuffer.limit(byteBuffer.capacity());
                                p0.a(dataInputStream2);
                                this.f33239a = ETC1.getWidthPKM(this.f33241c, 0);
                                this.f33240b = ETC1.getHeightPKM(this.f33241c, 0);
                                int i11 = ETC1.f33237a;
                                this.f33242d = i11;
                                this.f33241c.position(i11);
                                d();
                                return;
                            }
                        }
                    } catch (Exception e10) {
                        e = e10;
                        dataInputStream = dataInputStream2;
                        throw new GdxRuntimeException("Couldn't load pkm file '" + aVar + "'", e);
                    } catch (Throwable th) {
                        th = th;
                        dataInputStream = dataInputStream2;
                        p0.a(dataInputStream);
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }
}
