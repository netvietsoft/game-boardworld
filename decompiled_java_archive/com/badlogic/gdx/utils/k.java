package com.badlogic.gdx.utils;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class k extends DataInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f33668a;

    public k(InputStream inputStream) {
        super(inputStream);
        this.f33668a = new char[32];
    }

    public int b(boolean z10) throws IOException {
        byte b10 = readByte();
        int i10 = b10 & 127;
        if ((b10 & 128) != 0) {
            byte b11 = readByte();
            i10 |= (b11 & 127) << 7;
            if ((b11 & 128) != 0) {
                byte b12 = readByte();
                i10 |= (b12 & 127) << 14;
                if ((b12 & 128) != 0) {
                    byte b13 = readByte();
                    i10 |= (b13 & 127) << 21;
                    if ((b13 & 128) != 0) {
                        i10 |= (readByte() & 127) << 28;
                    }
                }
            }
        }
        return z10 ? i10 : (i10 >>> 1) ^ (-(i10 & 1));
    }
}
