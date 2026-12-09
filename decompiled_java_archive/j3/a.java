package j3;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* JADX INFO: loaded from: classes.dex */
public class a implements TextureData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i3.a f66538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Pixmap.Format f66541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Pixmap f66542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66544g = false;

    public a(i3.a aVar, Pixmap pixmap, Pixmap.Format format, boolean z10) {
        this.f66539b = 0;
        this.f66540c = 0;
        this.f66538a = aVar;
        this.f66542e = pixmap;
        this.f66541d = format;
        this.f66543f = z10;
        if (pixmap != null) {
            this.f66539b = pixmap.M();
            this.f66540c = this.f66542e.K();
            if (format == null) {
                this.f66541d = this.f66542e.G();
            }
        }
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void a() {
        if (this.f66544g) {
            throw new GdxRuntimeException("Already prepared");
        }
        if (this.f66542e == null) {
            if (this.f66538a.d().equals("cim")) {
                this.f66542e = com.badlogic.gdx.graphics.h.a(this.f66538a);
            } else {
                this.f66542e = new Pixmap(this.f66538a);
            }
            this.f66539b = this.f66542e.M();
            this.f66540c = this.f66542e.K();
            if (this.f66541d == null) {
                this.f66541d = this.f66542e.G();
            }
        }
        this.f66544g = true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean b() {
        return this.f66544g;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean c() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap d() {
        if (!this.f66544g) {
            throw new GdxRuntimeException("Call prepare() before calling getPixmap()");
        }
        this.f66544g = false;
        Pixmap pixmap = this.f66542e;
        this.f66542e = null;
        return pixmap;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean f() {
        return this.f66543f;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean g() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap.Format getFormat() {
        return this.f66541d;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getHeight() {
        return this.f66540c;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.Pixmap;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getWidth() {
        return this.f66539b;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void h(int i10) {
        throw new GdxRuntimeException("This TextureData implementation does not upload data itself");
    }

    public String toString() {
        return this.f66538a.toString();
    }
}
