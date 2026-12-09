package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Matrix4;

/* JADX INFO: loaded from: classes.dex */
public interface a extends com.badlogic.gdx.utils.n {
    void A(Matrix4 matrix4);

    void C();

    void D(Texture texture, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17);

    void E(Matrix4 matrix4);

    void a();

    void flush();

    void g(int i10, int i11);

    Color getColor();

    void h(n nVar, float f10, float f11, float f12, float f13);

    void j(int i10, int i11, int i12, int i13);

    void m(float f10);

    void p(Texture texture, float[] fArr, int i10, int i11);

    Matrix4 q();

    void setColor(float f10, float f11, float f12, float f13);

    void setColor(Color color);

    Matrix4 t();

    void v(n nVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18);

    float z();
}
