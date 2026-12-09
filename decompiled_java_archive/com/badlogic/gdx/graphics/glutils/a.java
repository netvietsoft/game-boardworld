package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.d;
import com.badlogic.gdx.utils.GdxRuntimeException;
import d3.g;
import j3.j;

/* JADX INFO: loaded from: classes.dex */
public class a implements TextureData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i3.a f33261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ETC1.a f33262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33264d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33265e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33266f = false;

    public a(i3.a aVar, boolean z10) {
        this.f33261a = aVar;
        this.f33263c = z10;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void a() {
        if (this.f33266f) {
            throw new GdxRuntimeException("Already prepared");
        }
        i3.a aVar = this.f33261a;
        if (aVar == null && this.f33262b == null) {
            throw new GdxRuntimeException("Can only load once from ETC1Data");
        }
        if (aVar != null) {
            this.f33262b = new ETC1.a(aVar);
        }
        ETC1.a aVar2 = this.f33262b;
        this.f33264d = aVar2.f33239a;
        this.f33265e = aVar2.f33240b;
        this.f33266f = true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean b() {
        return this.f33266f;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean c() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap d() {
        throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean f() {
        return this.f33263c;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean g() {
        throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap.Format getFormat() {
        return Pixmap.Format.RGB565;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getHeight() {
        return this.f33265e;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.Custom;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getWidth() {
        return this.f33264d;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void h(int i10) {
        if (!this.f33266f) {
            throw new GdxRuntimeException("Call prepare() before calling consumeCompressedData()");
        }
        if (g.f64388b.b("GL_OES_compressed_ETC1_RGB8_texture")) {
            d dVar = g.f64393g;
            int i11 = ETC1.f33238b;
            int i12 = this.f33264d;
            int i13 = this.f33265e;
            int iCapacity = this.f33262b.f33241c.capacity();
            ETC1.a aVar = this.f33262b;
            dVar.u(i10, 0, i11, i12, i13, 0, iCapacity - aVar.f33242d, aVar.f33241c);
            if (f()) {
                g.f64394h.r(3553);
            }
        } else {
            Pixmap pixmapA = ETC1.a(this.f33262b, Pixmap.Format.RGB565);
            g.f64393g.Q(i10, 0, pixmapA.I(), pixmapA.M(), pixmapA.K(), 0, pixmapA.H(), pixmapA.J(), pixmapA.L());
            if (this.f33263c) {
                j.a(i10, pixmapA, pixmapA.M(), pixmapA.K());
            }
            pixmapA.dispose();
            this.f33263c = false;
        }
        this.f33262b.dispose();
        this.f33262b = null;
        this.f33266f = false;
    }
}
