package com.badlogic.gdx.math;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class RandomXS128 extends Random {
    private static final double NORM_DOUBLE = 1.1102230246251565E-16d;
    private static final double NORM_FLOAT = 5.960464477539063E-8d;
    private long seed0;
    private long seed1;

    public RandomXS128() {
        setSeed(new Random().nextLong());
    }

    private static final long murmurHash3(long j10) {
        long j11 = (j10 ^ (j10 >>> 33)) * (-49064778989728563L);
        long j12 = (j11 ^ (j11 >>> 33)) * (-4265267296055464877L);
        return j12 ^ (j12 >>> 33);
    }

    public long getState(int i10) {
        return i10 == 0 ? this.seed0 : this.seed1;
    }

    @Override // java.util.Random
    public final int next(int i10) {
        return (int) (nextLong() & ((1 << i10) - 1));
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return (nextLong() & 1) != 0;
    }

    @Override // java.util.Random
    public void nextBytes(byte[] bArr) {
        int length = bArr.length;
        while (length != 0) {
            int i10 = length < 8 ? length : 8;
            long jNextLong = nextLong();
            while (true) {
                int i11 = i10 - 1;
                if (i10 != 0) {
                    length--;
                    bArr[length] = (byte) jNextLong;
                    jNextLong >>= 8;
                    i10 = i11;
                }
            }
        }
    }

    @Override // java.util.Random
    public double nextDouble() {
        return (nextLong() >>> 11) * NORM_DOUBLE;
    }

    @Override // java.util.Random
    public float nextFloat() {
        return (float) ((nextLong() >>> 40) * NORM_FLOAT);
    }

    @Override // java.util.Random
    public int nextInt() {
        return (int) nextLong();
    }

    @Override // java.util.Random
    public long nextLong() {
        long j10 = this.seed0;
        long j11 = this.seed1;
        this.seed0 = j11;
        long j12 = j10 ^ (j10 << 23);
        long j13 = ((j12 >>> 17) ^ (j12 ^ j11)) ^ (j11 >>> 26);
        this.seed1 = j13;
        return j13 + j11;
    }

    @Override // java.util.Random
    public void setSeed(long j10) {
        if (j10 == 0) {
            j10 = Long.MIN_VALUE;
        }
        long jMurmurHash3 = murmurHash3(j10);
        setState(jMurmurHash3, murmurHash3(jMurmurHash3));
    }

    public void setState(long j10, long j11) {
        this.seed0 = j10;
        this.seed1 = j11;
    }

    @Override // java.util.Random
    public int nextInt(int i10) {
        return (int) nextLong(i10);
    }

    public RandomXS128(long j10) {
        setSeed(j10);
    }

    public RandomXS128(long j10, long j11) {
        setState(j10, j11);
    }

    public long nextLong(long j10) {
        long jNextLong;
        long j11;
        if (j10 <= 0) {
            throw new IllegalArgumentException("n must be positive");
        }
        do {
            jNextLong = nextLong() >>> 1;
            j11 = jNextLong % j10;
        } while ((jNextLong - j11) + (j10 - 1) < 0);
        return j11;
    }
}
