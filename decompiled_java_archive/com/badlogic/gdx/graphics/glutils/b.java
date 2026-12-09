package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.c;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.p0;
import d3.g;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public class b implements TextureData, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i3.a f33267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33273g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33274h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33275i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f33276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f33277k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f33278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f33279m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ByteBuffer f33280n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f33281o;

    public b(i3.a aVar, boolean z10) {
        this.f33267a = aVar;
        this.f33281o = z10;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void a() throws Throwable {
        if (this.f33280n != null) {
            throw new GdxRuntimeException("Already prepared");
        }
        i3.a aVar = this.f33267a;
        if (aVar == null) {
            throw new GdxRuntimeException("Need a file to load from");
        }
        if (aVar.h().endsWith(".zktx")) {
            byte[] bArr = new byte[10240];
            DataInputStream dataInputStream = null;
            try {
                try {
                    DataInputStream dataInputStream2 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(this.f33267a.l())));
                    try {
                        this.f33280n = BufferUtils.g(dataInputStream2.readInt());
                        while (true) {
                            int i10 = dataInputStream2.read(bArr);
                            if (i10 == -1) {
                                break;
                            } else {
                                this.f33280n.put(bArr, 0, i10);
                            }
                        }
                        this.f33280n.position(0);
                        ByteBuffer byteBuffer = this.f33280n;
                        byteBuffer.limit(byteBuffer.capacity());
                        p0.a(dataInputStream2);
                    } catch (Exception e10) {
                        e = e10;
                        dataInputStream = dataInputStream2;
                        throw new GdxRuntimeException("Couldn't load zktx file '" + this.f33267a + "'", e);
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
        } else {
            this.f33280n = ByteBuffer.wrap(this.f33267a.m());
        }
        if (this.f33280n.get() != -85) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 75) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 84) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 88) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 32) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 49) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 49) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != -69) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 13) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 10) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 26) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (this.f33280n.get() != 10) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        int i11 = this.f33280n.getInt();
        if (i11 != 67305985 && i11 != 16909060) {
            throw new GdxRuntimeException("Invalid KTX Header");
        }
        if (i11 != 67305985) {
            ByteBuffer byteBuffer2 = this.f33280n;
            ByteOrder byteOrderOrder = byteBuffer2.order();
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            if (byteOrderOrder == byteOrder) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer2.order(byteOrder);
        }
        this.f33268b = this.f33280n.getInt();
        this.f33269c = this.f33280n.getInt();
        this.f33270d = this.f33280n.getInt();
        this.f33271e = this.f33280n.getInt();
        this.f33272f = this.f33280n.getInt();
        this.f33273g = this.f33280n.getInt();
        this.f33274h = this.f33280n.getInt();
        this.f33275i = this.f33280n.getInt();
        this.f33276j = this.f33280n.getInt();
        this.f33277k = this.f33280n.getInt();
        int i12 = this.f33280n.getInt();
        this.f33278l = i12;
        if (i12 == 0) {
            this.f33278l = 1;
            this.f33281o = true;
        }
        this.f33279m = this.f33280n.position() + this.f33280n.getInt();
        if (this.f33280n.isDirect()) {
            return;
        }
        int i13 = this.f33279m;
        for (int i14 = 0; i14 < this.f33278l; i14++) {
            i13 += (((this.f33280n.getInt(i13) + 3) & (-4)) * this.f33277k) + 4;
        }
        this.f33280n.limit(i13);
        this.f33280n.position(0);
        ByteBuffer byteBufferG = BufferUtils.g(i13);
        byteBufferG.order(this.f33280n.order());
        byteBufferG.put(this.f33280n);
        this.f33280n = byteBufferG;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean b() {
        return this.f33280n != null;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean c() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap d() {
        throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
    }

    @Override // com.badlogic.gdx.graphics.c
    public void e() {
        h(34067);
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean f() {
        return this.f33281o;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean g() {
        throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap.Format getFormat() {
        throw new GdxRuntimeException("This TextureData implementation directly handles texture formats.");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getHeight() {
        return this.f33274h;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.Custom;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getWidth() {
        return this.f33273g;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void h(int i10) {
        boolean z10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        if (this.f33280n == null) {
            throw new GdxRuntimeException("Call prepare() before calling consumeCompressedData()");
        }
        IntBuffer intBufferF = BufferUtils.f(16);
        int i22 = this.f33268b;
        int i23 = 1;
        if (i22 != 0 && this.f33270d != 0) {
            z10 = false;
        } else {
            if (i22 + this.f33270d != 0) {
                throw new GdxRuntimeException("either both or none of glType, glFormat must be zero");
            }
            z10 = true;
        }
        if (this.f33274h > 0) {
            i12 = 3553;
            i11 = 2;
        } else {
            i11 = 1;
            i12 = 4660;
        }
        if (this.f33275i > 0) {
            i11 = 3;
            i12 = 4660;
        }
        int i24 = this.f33277k;
        if (i24 == 6) {
            if (i11 != 2) {
                throw new GdxRuntimeException("cube map needs 2D faces");
            }
            i12 = 34067;
        } else if (i24 != 1) {
            throw new GdxRuntimeException("numberOfFaces must be either 1 or 6");
        }
        if (this.f33276j > 0) {
            if (i12 != 4660 && i12 != 3553) {
                throw new GdxRuntimeException("No API for 3D and cube arrays yet");
            }
            i11++;
            i12 = 4660;
        }
        if (i12 == 4660) {
            throw new GdxRuntimeException("Unsupported texture format (only 2D texture are supported in LibGdx for the time being)");
        }
        int i25 = 34069;
        if (i24 != 6 || i10 == 34067) {
            if (i24 != 6 || i10 != 34067) {
                if (i10 != i12 && (34069 > i10 || i10 > 34074 || i10 != 3553)) {
                    throw new GdxRuntimeException("Invalid target requested : 0x" + Integer.toHexString(i10) + ", expecting : 0x" + Integer.toHexString(i12));
                }
                i25 = i10;
            }
            i13 = -1;
        } else {
            if (34069 > i10 || i10 > 34074) {
                throw new GdxRuntimeException("You must specify either GL_TEXTURE_CUBE_MAP to bind all 6 faces of the cube or the requested face GL_TEXTURE_CUBE_MAP_POSITIVE_X and followings.");
            }
            i13 = i10 - 34069;
        }
        g.f64393g.k(3317, intBufferF);
        int i26 = intBufferF.get(0);
        int i27 = 4;
        if (i26 != 4) {
            g.f64393g.q(3317, 4);
        }
        int i28 = this.f33271e;
        int i29 = this.f33270d;
        int i30 = this.f33279m;
        int i31 = 0;
        while (i31 < this.f33278l) {
            int iMax = Math.max(i23, this.f33273g >> i31);
            int i32 = i27;
            int iMax2 = Math.max(i23, this.f33274h >> i31);
            Math.max(i23, this.f33275i >> i31);
            this.f33280n.position(i30);
            int i33 = this.f33280n.getInt();
            int i34 = (i33 + 3) & (-4);
            i30 += 4;
            int i35 = 0;
            while (i35 < this.f33277k) {
                this.f33280n.position(i30);
                i30 += i34;
                if (i13 == -1 || i13 == i35) {
                    ByteBuffer byteBufferSlice = this.f33280n.slice();
                    byteBufferSlice.limit(i34);
                    i14 = i13;
                    if (i11 != 1 && i11 == 2) {
                        int i36 = this.f33276j;
                        if (i36 > 0) {
                            iMax2 = i36;
                        }
                        if (z10) {
                            if (i28 == ETC1.f33238b) {
                                z11 = z10;
                                if (g.f64388b.b("GL_OES_compressed_ETC1_RGB8_texture")) {
                                    i19 = i31;
                                    i21 = i33;
                                    i16 = iMax2;
                                    i17 = iMax;
                                    i18 = i28;
                                    g.f64393g.u(i25 + i35, i19, i18, i17, i16, 0, i21, byteBufferSlice);
                                } else {
                                    Pixmap pixmapA = ETC1.a(new ETC1.a(iMax, iMax2, byteBufferSlice, 0), Pixmap.Format.RGB888);
                                    i19 = i31;
                                    g.f64393g.Q(i25 + i35, i19, pixmapA.I(), pixmapA.M(), pixmapA.K(), 0, pixmapA.H(), pixmapA.J(), pixmapA.L());
                                    pixmapA.dispose();
                                    i15 = i33;
                                    i16 = iMax2;
                                    i17 = iMax;
                                    i18 = i28;
                                }
                                i20 = i29;
                            } else {
                                z11 = z10;
                                i21 = i33;
                                i16 = iMax2;
                                i17 = iMax;
                                i18 = i28;
                                i19 = i31;
                                g.f64393g.u(i25 + i35, i19, i18, i17, i16, 0, i21, byteBufferSlice);
                            }
                            i15 = i21;
                            i20 = i29;
                        } else {
                            z11 = z10;
                            i15 = i33;
                            i16 = iMax2;
                            i17 = iMax;
                            i18 = i28;
                            i19 = i31;
                            i20 = i29;
                            g.f64393g.Q(i25 + i35, i19, i18, i17, i16, 0, i20, this.f33268b, byteBufferSlice);
                        }
                        iMax2 = i16;
                    }
                    i35++;
                    i33 = i15;
                    i31 = i19;
                    i28 = i18;
                    iMax = i17;
                    i29 = i20;
                    i13 = i14;
                    z10 = z11;
                } else {
                    i14 = i13;
                }
                z11 = z10;
                i15 = i33;
                i17 = iMax;
                i18 = i28;
                i20 = i29;
                i19 = i31;
                i35++;
                i33 = i15;
                i31 = i19;
                i28 = i18;
                iMax = i17;
                i29 = i20;
                i13 = i14;
                z10 = z11;
            }
            i31++;
            i27 = i32;
            z10 = z10;
            i23 = 1;
        }
        if (i26 != i27) {
            g.f64393g.q(3317, i26);
        }
        if (f()) {
            g.f64393g.r(i25);
        }
        i();
    }

    public void i() {
        ByteBuffer byteBuffer = this.f33280n;
        if (byteBuffer != null) {
            BufferUtils.b(byteBuffer);
        }
        this.f33280n = null;
    }
}
