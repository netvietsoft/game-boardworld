package com.badlogic.gdx.graphics;

/* JADX INFO: loaded from: classes.dex */
public interface TextureData {

    public enum TextureDataType {
        Pixmap,
        Custom
    }

    public static class a {
        public static TextureData a(i3.a aVar, Pixmap.Format format, boolean z10) {
            if (aVar == null) {
                return null;
            }
            if (aVar.h().endsWith(".cim")) {
                return new j3.a(aVar, h.a(aVar), format, z10);
            }
            if (aVar.h().endsWith(".etc1")) {
                return new com.badlogic.gdx.graphics.glutils.a(aVar, z10);
            }
            return (aVar.h().endsWith(".ktx") || aVar.h().endsWith(".zktx")) ? new com.badlogic.gdx.graphics.glutils.b(aVar, z10) : new j3.a(aVar, new Pixmap(aVar), format, z10);
        }
    }

    void a();

    boolean b();

    boolean c();

    Pixmap d();

    boolean f();

    boolean g();

    Pixmap.Format getFormat();

    int getHeight();

    TextureDataType getType();

    int getWidth();

    void h(int i10);
}
