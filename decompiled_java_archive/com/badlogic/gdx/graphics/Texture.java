package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Texture extends f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Map<Application, com.badlogic.gdx.utils.b<Texture>> f32902j = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextureData f32903i;

    public enum TextureFilter {
        Nearest(9728),
        Linear(9729),
        MipMap(9987),
        MipMapNearestNearest(9984),
        MipMapLinearNearest(9985),
        MipMapNearestLinear(9986),
        MipMapLinearLinear(9987);

        final int glEnum;

        TextureFilter(int i10) {
            this.glEnum = i10;
        }

        public int getGLEnum() {
            return this.glEnum;
        }

        public boolean isMipMap() {
            int i10 = this.glEnum;
            return (i10 == 9728 || i10 == 9729) ? false : true;
        }
    }

    public enum TextureWrap {
        MirroredRepeat(33648),
        ClampToEdge(33071),
        Repeat(10497);

        final int glEnum;

        TextureWrap(int i10) {
            this.glEnum = i10;
        }

        public int getGLEnum() {
            return this.glEnum;
        }
    }

    public Texture() {
        super(0, 0);
    }

    public static void O(Application application, Texture texture) {
        Map<Application, com.badlogic.gdx.utils.b<Texture>> map = f32902j;
        com.badlogic.gdx.utils.b<Texture> bVar = map.get(application);
        if (bVar == null) {
            bVar = new com.badlogic.gdx.utils.b<>();
        }
        bVar.a(texture);
        map.put(application, bVar);
    }

    public static void P(Application application) {
        f32902j.remove(application);
    }

    public static String R() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed textures/app: { ");
        Iterator<Application> it = f32902j.keySet().iterator();
        while (it.hasNext()) {
            sb.append(f32902j.get(it.next()).f33589b);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void T(Application application) {
        com.badlogic.gdx.utils.b<Texture> bVar = f32902j.get(application);
        if (bVar == null) {
            return;
        }
        for (int i10 = 0; i10 < bVar.f33589b; i10++) {
            bVar.get(i10).W();
        }
    }

    public int Q() {
        return this.f32903i.getHeight();
    }

    public int S() {
        return this.f32903i.getWidth();
    }

    public boolean U() {
        return this.f32903i.c();
    }

    public void V(TextureData textureData) {
        if (this.f32903i != null && textureData.c() != this.f32903i.c()) {
            throw new GdxRuntimeException("New data must have the same managed status as the old data");
        }
        this.f32903i = textureData;
        if (!textureData.b()) {
            textureData.a();
        }
        u();
        f.M(3553, textureData);
        K(this.f32922c, this.f32923d, true);
        L(this.f32924e, this.f32925f, true);
        J(this.f32926g, true);
        d3.g.f64393g.V(this.f32920a, 0);
    }

    public void W() {
        if (!U()) {
            throw new GdxRuntimeException("Tried to reload unmanaged Texture");
        }
        this.f32921b = d3.g.f64393g.e();
        V(this.f32903i);
    }

    @Override // com.badlogic.gdx.graphics.f, com.badlogic.gdx.utils.n
    public void dispose() {
        if (this.f32921b == 0) {
            return;
        }
        d();
        if (this.f32903i.c()) {
            Map<Application, com.badlogic.gdx.utils.b<Texture>> map = f32902j;
            if (map.get(d3.g.f64387a) != null) {
                map.get(d3.g.f64387a).v(this, true);
            }
        }
    }

    public String toString() {
        TextureData textureData = this.f32903i;
        return textureData instanceof j3.a ? textureData.toString() : super.toString();
    }

    public Texture(i3.a aVar) {
        this(aVar, (Pixmap.Format) null, false);
    }

    public Texture(i3.a aVar, boolean z10) {
        this(aVar, (Pixmap.Format) null, z10);
    }

    public Texture(i3.a aVar, Pixmap.Format format, boolean z10) {
        this(TextureData.a.a(aVar, format, z10));
    }

    public Texture(TextureData textureData) {
        this(3553, d3.g.f64393g.e(), textureData);
    }

    public Texture(int i10, int i11, TextureData textureData) {
        super(i10, i11);
        V(textureData);
        if (textureData.c()) {
            O(d3.g.f64387a, this);
        }
    }
}
