package j3;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* JADX INFO: loaded from: classes.dex */
public class k implements TextureData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pixmap f66591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Pixmap.Format f66592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f66595e;

    public k(Pixmap pixmap, Pixmap.Format format, boolean z10, boolean z11, boolean z12) {
        this.f66591a = pixmap;
        this.f66592b = format == null ? pixmap.G() : format;
        this.f66593c = z10;
        this.f66594d = z11;
        this.f66595e = z12;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void a() {
        throw new GdxRuntimeException("prepare() must not be called on a PixmapTextureData instance as it is already prepared.");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean b() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean c() {
        return this.f66595e;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap d() {
        return this.f66591a;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean f() {
        return this.f66593c;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean g() {
        return this.f66594d;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap.Format getFormat() {
        return this.f66592b;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getHeight() {
        return this.f66591a.K();
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.Pixmap;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getWidth() {
        return this.f66591a.M();
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void h(int i10) {
        throw new GdxRuntimeException("This TextureData implementation does not upload data itself");
    }
}
