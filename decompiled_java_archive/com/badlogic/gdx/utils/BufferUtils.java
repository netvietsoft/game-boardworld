package com.badlogic.gdx.utils;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class BufferUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b<ByteBuffer> f33542a = new b<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f33543b = 0;

    public static void a(float[] fArr, Buffer buffer, int i10, int i11) {
        if (buffer instanceof ByteBuffer) {
            buffer.limit(i10 << 2);
        } else if (buffer instanceof FloatBuffer) {
            buffer.limit(i10);
        }
        copyJni(fArr, buffer, i10, i11);
        buffer.position(0);
    }

    public static void b(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        synchronized (f33542a) {
            if (!f33542a.v(byteBuffer, true)) {
                throw new IllegalArgumentException("buffer not allocated with newUnsafeByteBuffer or already disposed");
            }
        }
        f33543b -= iCapacity;
        freeMemory(byteBuffer);
    }

    public static long c(Buffer buffer) {
        return getBufferAddress(buffer) + ((long) buffer.position());
    }

    private static native void copyJni(float[] fArr, Buffer buffer, int i10, int i11);

    public static ByteBuffer d(int i10) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i10);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        return byteBufferAllocateDirect;
    }

    public static FloatBuffer e(int i10) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i10 * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        return byteBufferAllocateDirect.asFloatBuffer();
    }

    public static IntBuffer f(int i10) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i10 * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        return byteBufferAllocateDirect.asIntBuffer();
    }

    private static native void freeMemory(ByteBuffer byteBuffer);

    public static ByteBuffer g(int i10) {
        ByteBuffer byteBufferNewDisposableByteBuffer = newDisposableByteBuffer(i10);
        byteBufferNewDisposableByteBuffer.order(ByteOrder.nativeOrder());
        f33543b += i10;
        synchronized (f33542a) {
            f33542a.a(byteBufferNewDisposableByteBuffer);
        }
        return byteBufferNewDisposableByteBuffer;
    }

    private static native long getBufferAddress(Buffer buffer);

    private static native ByteBuffer newDisposableByteBuffer(int i10);
}
