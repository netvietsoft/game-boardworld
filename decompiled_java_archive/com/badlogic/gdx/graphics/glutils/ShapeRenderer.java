package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.utils.n;
import d3.g;
import j3.d;
import j3.e;
import j3.l;

/* JADX INFO: loaded from: classes.dex */
public class ShapeRenderer implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f33251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix4 f33253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix4 f33254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix4 f33255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Vector2 f33256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Color f33257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ShapeType f33258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f33260j;

    public enum ShapeType {
        Point(0),
        Line(1),
        Filled(4);

        private final int glType;

        ShapeType(int i10) {
            this.glType = i10;
        }

        public int getGlType() {
            return this.glType;
        }
    }

    public ShapeRenderer() {
        this(5000);
    }

    public void A(Matrix4 matrix4) {
        this.f33254d.set(matrix4);
        this.f33252b = true;
    }

    public void C() {
        if (!this.f33259i) {
            throw new IllegalStateException("autoShapeType must be true to use this method.");
        }
        F(ShapeType.Line);
    }

    public void E(Matrix4 matrix4) {
        this.f33253c.set(matrix4);
        this.f33252b = true;
    }

    public void F(ShapeType shapeType) {
        if (this.f33258h != null) {
            throw new IllegalStateException("Call end() before beginning a new shape batch.");
        }
        this.f33258h = shapeType;
        if (this.f33252b) {
            this.f33255e.set(this.f33253c);
            Matrix4.mul(this.f33255e.val, this.f33254d.val);
            this.f33252b = false;
        }
        this.f33251a.h(this.f33255e, this.f33258h.getGlType());
    }

    public final void G(ShapeType shapeType, ShapeType shapeType2, int i10) {
        ShapeType shapeType3 = this.f33258h;
        if (shapeType3 == null) {
            throw new IllegalStateException("begin must be called first.");
        }
        if (shapeType3 == shapeType || shapeType3 == shapeType2) {
            if (this.f33252b) {
                a();
                F(shapeType3);
                return;
            } else {
                if (this.f33251a.g() - this.f33251a.c() < i10) {
                    ShapeType shapeType4 = this.f33258h;
                    a();
                    F(shapeType4);
                    return;
                }
                return;
            }
        }
        if (this.f33259i) {
            a();
            F(shapeType);
            return;
        }
        if (shapeType2 == null) {
            throw new IllegalStateException("Must call begin(ShapeType." + shapeType + ").");
        }
        throw new IllegalStateException("Must call begin(ShapeType." + shapeType + ") or begin(ShapeType." + shapeType2 + ").");
    }

    public boolean H() {
        return this.f33258h != null;
    }

    public final void I(float f10, float f11, float f12, float f13) {
        Color color = this.f33257g;
        J(f10, f11, 0.0f, f12, f13, 0.0f, color, color);
    }

    public void J(float f10, float f11, float f12, float f13, float f14, float f15, Color color, Color color2) {
        if (this.f33258h == ShapeType.Filled) {
            N(f10, f11, f13, f14, this.f33260j, color, color2);
            return;
        }
        G(ShapeType.Line, null, 2);
        this.f33251a.e(color.f32886r, color.f32885g, color.f32884b, color.f32883a);
        this.f33251a.f(f10, f11, f12);
        this.f33251a.e(color2.f32886r, color2.f32885g, color2.f32884b, color2.f32883a);
        this.f33251a.f(f13, f14, f15);
    }

    public void K(float f10, float f11, float f12, float f13) {
        ShapeType shapeType = ShapeType.Line;
        G(shapeType, ShapeType.Filled, 8);
        float floatBits = this.f33257g.toFloatBits();
        if (this.f33258h != shapeType) {
            this.f33251a.d(floatBits);
            this.f33251a.f(f10, f11, 0.0f);
            this.f33251a.d(floatBits);
            float f14 = f12 + f10;
            this.f33251a.f(f14, f11, 0.0f);
            this.f33251a.d(floatBits);
            float f15 = f13 + f11;
            this.f33251a.f(f14, f15, 0.0f);
            this.f33251a.d(floatBits);
            this.f33251a.f(f14, f15, 0.0f);
            this.f33251a.d(floatBits);
            this.f33251a.f(f10, f15, 0.0f);
            this.f33251a.d(floatBits);
            this.f33251a.f(f10, f11, 0.0f);
            return;
        }
        this.f33251a.d(floatBits);
        this.f33251a.f(f10, f11, 0.0f);
        this.f33251a.d(floatBits);
        float f16 = f12 + f10;
        this.f33251a.f(f16, f11, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f16, f11, 0.0f);
        this.f33251a.d(floatBits);
        float f17 = f13 + f11;
        this.f33251a.f(f16, f17, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f16, f17, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f10, f17, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f10, f17, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f10, f11, 0.0f);
    }

    public void L(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        Color color = this.f33257g;
        M(f10, f11, f12, f13, f14, f15, f16, f17, f18, color, color, color, color);
    }

    public void M(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, Color color, Color color2, Color color3, Color color4) {
        ShapeType shapeType = ShapeType.Line;
        G(shapeType, ShapeType.Filled, 8);
        float fH = f.h(f18);
        float fY = f.y(f18);
        float f19 = -f12;
        float f20 = -f13;
        float f21 = f14 - f12;
        float f22 = f15 - f13;
        if (f16 != 1.0f || f17 != 1.0f) {
            f19 *= f16;
            f20 *= f17;
            f21 *= f16;
            f22 *= f17;
        }
        float f23 = f10 + f12;
        float f24 = f11 + f13;
        float f25 = fY * f20;
        float f26 = ((fH * f19) - f25) + f23;
        float f27 = f20 * fH;
        float f28 = (f19 * fY) + f27 + f24;
        float f29 = fH * f21;
        float f30 = (f29 - f25) + f23;
        float f31 = f21 * fY;
        float f32 = f27 + f31 + f24;
        float f33 = (f29 - (fY * f22)) + f23;
        float f34 = f31 + (fH * f22) + f24;
        float f35 = (f33 - f30) + f26;
        float f36 = f34 - (f32 - f28);
        if (this.f33258h != shapeType) {
            this.f33251a.e(color.f32886r, color.f32885g, color.f32884b, color.f32883a);
            this.f33251a.f(f26, f28, 0.0f);
            this.f33251a.e(color2.f32886r, color2.f32885g, color2.f32884b, color2.f32883a);
            this.f33251a.f(f30, f32, 0.0f);
            this.f33251a.e(color3.f32886r, color3.f32885g, color3.f32884b, color3.f32883a);
            this.f33251a.f(f33, f34, 0.0f);
            this.f33251a.e(color3.f32886r, color3.f32885g, color3.f32884b, color3.f32883a);
            this.f33251a.f(f33, f34, 0.0f);
            this.f33251a.e(color4.f32886r, color4.f32885g, color4.f32884b, color4.f32883a);
            this.f33251a.f(f35, f36, 0.0f);
            this.f33251a.e(color.f32886r, color.f32885g, color.f32884b, color.f32883a);
            this.f33251a.f(f26, f28, 0.0f);
            return;
        }
        this.f33251a.e(color.f32886r, color.f32885g, color.f32884b, color.f32883a);
        this.f33251a.f(f26, f28, 0.0f);
        this.f33251a.e(color2.f32886r, color2.f32885g, color2.f32884b, color2.f32883a);
        this.f33251a.f(f30, f32, 0.0f);
        this.f33251a.e(color2.f32886r, color2.f32885g, color2.f32884b, color2.f32883a);
        this.f33251a.f(f30, f32, 0.0f);
        this.f33251a.e(color3.f32886r, color3.f32885g, color3.f32884b, color3.f32883a);
        this.f33251a.f(f33, f34, 0.0f);
        this.f33251a.e(color3.f32886r, color3.f32885g, color3.f32884b, color3.f32883a);
        this.f33251a.f(f33, f34, 0.0f);
        this.f33251a.e(color4.f32886r, color4.f32885g, color4.f32884b, color4.f32883a);
        this.f33251a.f(f35, f36, 0.0f);
        this.f33251a.e(color4.f32886r, color4.f32885g, color4.f32884b, color4.f32883a);
        this.f33251a.f(f35, f36, 0.0f);
        this.f33251a.e(color.f32886r, color.f32885g, color.f32884b, color.f32883a);
        this.f33251a.f(f26, f28, 0.0f);
    }

    public void N(float f10, float f11, float f12, float f13, float f14, Color color, Color color2) {
        ShapeType shapeType = ShapeType.Line;
        G(shapeType, ShapeType.Filled, 8);
        float floatBits = color.toFloatBits();
        float floatBits2 = color2.toFloatBits();
        Vector2 vector2M164nor = this.f33256f.set(f13 - f11, f10 - f12).m164nor();
        float f15 = f14 * 0.5f;
        float f16 = vector2M164nor.f33321x * f15;
        float f17 = vector2M164nor.f33322y * f15;
        if (this.f33258h != shapeType) {
            this.f33251a.d(floatBits);
            this.f33251a.f(f10 + f16, f11 + f17, 0.0f);
            this.f33251a.d(floatBits);
            float f18 = f10 - f16;
            float f19 = f11 - f17;
            this.f33251a.f(f18, f19, 0.0f);
            this.f33251a.d(floatBits2);
            float f20 = f12 + f16;
            float f21 = f13 + f17;
            this.f33251a.f(f20, f21, 0.0f);
            this.f33251a.d(floatBits2);
            this.f33251a.f(f12 - f16, f13 - f17, 0.0f);
            this.f33251a.d(floatBits2);
            this.f33251a.f(f20, f21, 0.0f);
            this.f33251a.d(floatBits);
            this.f33251a.f(f18, f19, 0.0f);
            return;
        }
        this.f33251a.d(floatBits);
        float f22 = f10 + f16;
        float f23 = f11 + f17;
        this.f33251a.f(f22, f23, 0.0f);
        this.f33251a.d(floatBits);
        float f24 = f10 - f16;
        float f25 = f11 - f17;
        this.f33251a.f(f24, f25, 0.0f);
        this.f33251a.d(floatBits2);
        float f26 = f12 + f16;
        float f27 = f13 + f17;
        this.f33251a.f(f26, f27, 0.0f);
        this.f33251a.d(floatBits2);
        float f28 = f12 - f16;
        float f29 = f13 - f17;
        this.f33251a.f(f28, f29, 0.0f);
        this.f33251a.d(floatBits2);
        this.f33251a.f(f26, f27, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f22, f23, 0.0f);
        this.f33251a.d(floatBits2);
        this.f33251a.f(f28, f29, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f24, f25, 0.0f);
    }

    public void O(ShapeType shapeType) {
        ShapeType shapeType2 = this.f33258h;
        if (shapeType2 == shapeType) {
            return;
        }
        if (shapeType2 == null) {
            throw new IllegalStateException("begin must be called first.");
        }
        if (!this.f33259i) {
            throw new IllegalStateException("autoShapeType must be enabled.");
        }
        a();
        F(shapeType);
    }

    public void P(boolean z10) {
        this.f33259i = z10;
    }

    public void Q(float f10, float f11, float f12, float f13, float f14, float f15) {
        ShapeType shapeType = ShapeType.Line;
        G(shapeType, ShapeType.Filled, 6);
        float floatBits = this.f33257g.toFloatBits();
        if (this.f33258h != shapeType) {
            this.f33251a.d(floatBits);
            this.f33251a.f(f10, f11, 0.0f);
            this.f33251a.d(floatBits);
            this.f33251a.f(f12, f13, 0.0f);
            this.f33251a.d(floatBits);
            this.f33251a.f(f14, f15, 0.0f);
            return;
        }
        this.f33251a.d(floatBits);
        this.f33251a.f(f10, f11, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f12, f13, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f12, f13, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f14, f15, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f14, f15, 0.0f);
        this.f33251a.d(floatBits);
        this.f33251a.f(f10, f11, 0.0f);
    }

    public void a() {
        this.f33251a.a();
        this.f33258h = null;
    }

    public void d(float f10, float f11, float f12, float f13, float f14) {
        o(f10, f11, f12, f13, f14, Math.max(1, (int) (((float) Math.cbrt(f12)) * 6.0f * (f14 / 360.0f))));
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        this.f33251a.dispose();
    }

    public void flush() {
        ShapeType shapeType = this.f33258h;
        if (shapeType == null) {
            return;
        }
        a();
        F(shapeType);
    }

    public void o(float f10, float f11, float f12, float f13, float f14, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("segments must be > 0.");
        }
        float floatBits = this.f33257g.toFloatBits();
        float f15 = ((f14 / 360.0f) * 6.2831855f) / i10;
        float fG = f.g(f15);
        float fX = f.x(f15);
        float f16 = f13 * 0.017453292f;
        float fG2 = f.g(f16) * f12;
        float fX2 = f12 * f.x(f16);
        ShapeType shapeType = this.f33258h;
        ShapeType shapeType2 = ShapeType.Line;
        int i11 = 0;
        if (shapeType == shapeType2) {
            G(shapeType2, ShapeType.Filled, (i10 * 2) + 2);
            this.f33251a.d(floatBits);
            this.f33251a.f(f10, f11, 0.0f);
            this.f33251a.d(floatBits);
            this.f33251a.f(f10 + fG2, f11 + fX2, 0.0f);
            while (i11 < i10) {
                this.f33251a.d(floatBits);
                this.f33251a.f(f10 + fG2, f11 + fX2, 0.0f);
                float f17 = (fG * fG2) - (fX * fX2);
                fX2 = (fX2 * fG) + (fG2 * fX);
                this.f33251a.d(floatBits);
                this.f33251a.f(f10 + f17, f11 + fX2, 0.0f);
                i11++;
                fG2 = f17;
            }
            this.f33251a.d(floatBits);
            this.f33251a.f(fG2 + f10, fX2 + f11, 0.0f);
        } else {
            G(shapeType2, ShapeType.Filled, (i10 * 3) + 3);
            while (i11 < i10) {
                this.f33251a.d(floatBits);
                this.f33251a.f(f10, f11, 0.0f);
                this.f33251a.d(floatBits);
                this.f33251a.f(f10 + fG2, f11 + fX2, 0.0f);
                float f18 = (fG * fG2) - (fX * fX2);
                fX2 = (fX2 * fG) + (fG2 * fX);
                this.f33251a.d(floatBits);
                this.f33251a.f(f10 + f18, f11 + fX2, 0.0f);
                i11++;
                fG2 = f18;
            }
            this.f33251a.d(floatBits);
            this.f33251a.f(f10, f11, 0.0f);
            this.f33251a.d(floatBits);
            this.f33251a.f(fG2 + f10, fX2 + f11, 0.0f);
        }
        this.f33251a.d(floatBits);
        this.f33251a.f(f10 + 0.0f, f11 + 0.0f, 0.0f);
    }

    public Matrix4 q() {
        return this.f33253c;
    }

    public void setColor(Color color) {
        this.f33257g.set(color);
    }

    public Matrix4 t() {
        return this.f33254d;
    }

    public ShapeRenderer(int i10) {
        this(i10, null);
    }

    public void setColor(float f10, float f11, float f12, float f13) {
        this.f33257g.set(f10, f11, f12, f13);
    }

    public ShapeRenderer(int i10, l lVar) {
        this.f33252b = false;
        Matrix4 matrix4 = new Matrix4();
        this.f33253c = matrix4;
        this.f33254d = new Matrix4();
        this.f33255e = new Matrix4();
        this.f33256f = new Vector2();
        this.f33257g = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.f33260j = 0.75f;
        if (lVar == null) {
            this.f33251a = new d(i10, false, true, 0);
        } else {
            this.f33251a = new d(i10, false, true, 0, lVar);
        }
        matrix4.setToOrtho2D(0.0f, 0.0f, g.f64388b.getWidth(), g.f64388b.getHeight());
        this.f33252b = true;
    }
}
