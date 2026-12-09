package com.badlogic.gdx.graphics;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.p0;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.util.zip.InflaterInputStream;

/* JADX INFO: loaded from: classes.dex */
public class h {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte[] f33282a = new byte[32000];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final byte[] f33283b = new byte[32000];

        /* JADX WARN: Not initialized variable reg: 1, insn: 0x0059: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:90), block:B:16:0x0059 */
        public static Pixmap a(i3.a aVar) throws Throwable {
            Exception e10;
            Closeable closeable;
            Closeable closeable2 = null;
            try {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new InflaterInputStream(new BufferedInputStream(aVar.l())));
                    try {
                        Pixmap pixmap = new Pixmap(dataInputStream.readInt(), dataInputStream.readInt(), Pixmap.Format.fromGdx2DPixmapFormat(dataInputStream.readInt()));
                        ByteBuffer byteBufferL = pixmap.L();
                        byteBufferL.position(0);
                        byteBufferL.limit(byteBufferL.capacity());
                        synchronized (f33283b) {
                            while (true) {
                                try {
                                    byte[] bArr = f33283b;
                                    int i10 = dataInputStream.read(bArr);
                                    if (i10 > 0) {
                                        byteBufferL.put(bArr, 0, i10);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        byteBufferL.position(0);
                        byteBufferL.limit(byteBufferL.capacity());
                        p0.a(dataInputStream);
                        return pixmap;
                    } catch (Exception e11) {
                        e10 = e11;
                        throw new GdxRuntimeException("Couldn't read Pixmap from file '" + aVar + "'", e10);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable2 = closeable;
                    p0.a(closeable2);
                    throw th;
                }
            } catch (Exception e12) {
                e10 = e12;
            } catch (Throwable th3) {
                th = th3;
                p0.a(closeable2);
                throw th;
            }
        }
    }

    public static Pixmap a(i3.a aVar) {
        return a.a(aVar);
    }
}
