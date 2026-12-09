package o3;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.badlogic.gdx.graphics.a f68603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f68604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f68605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Vector3 f68610h = new Vector3();

    public void a(boolean z10) {
        j3.c.b(this.f68606d, this.f68607e, this.f68608f, this.f68609g);
        com.badlogic.gdx.graphics.a aVar = this.f68603a;
        float f10 = this.f68604b;
        aVar.f32913j = f10;
        float f11 = this.f68605c;
        aVar.f32914k = f11;
        if (z10) {
            aVar.f32904a.set(f10 / 2.0f, f11 / 2.0f, 0.0f);
        }
        this.f68603a.c();
    }

    public void b(Matrix4 matrix4, Rectangle rectangle, Rectangle rectangle2) {
        ScissorStack.calculateScissors(this.f68603a, this.f68606d, this.f68607e, this.f68608f, this.f68609g, matrix4, rectangle, rectangle2);
    }

    public com.badlogic.gdx.graphics.a c() {
        return this.f68603a;
    }

    public int d() {
        return this.f68609g;
    }

    public int e() {
        return this.f68608f;
    }

    public int f() {
        return this.f68606d;
    }

    public int g() {
        return this.f68607e;
    }

    public float h() {
        return this.f68605c;
    }

    public float i() {
        return this.f68604b;
    }

    public Vector2 j(Vector2 vector2) {
        this.f68610h.set(vector2.f33321x, vector2.f33322y, 1.0f);
        this.f68603a.a(this.f68610h, this.f68606d, this.f68607e, this.f68608f, this.f68609g);
        Vector3 vector3 = this.f68610h;
        vector2.set(vector3.f33323x, vector3.f33324y);
        return vector2;
    }

    public void k(com.badlogic.gdx.graphics.a aVar) {
        this.f68603a = aVar;
    }

    public void l(int i10, int i11, int i12, int i13) {
        this.f68606d = i10;
        this.f68607e = i11;
        this.f68608f = i12;
        this.f68609g = i13;
    }

    public void m(float f10, float f11) {
        this.f68604b = f10;
        this.f68605c = f11;
    }

    public Vector2 n(Vector2 vector2, Matrix4 matrix4) {
        this.f68610h.set(vector2.f33321x, vector2.f33322y, 0.0f);
        this.f68610h.mul(matrix4);
        this.f68603a.a(this.f68610h, this.f68606d, this.f68607e, this.f68608f, this.f68609g);
        Vector3 vector3 = this.f68610h;
        float height = g.f64388b.getHeight();
        Vector3 vector4 = this.f68610h;
        vector3.f33324y = height - vector4.f33324y;
        vector2.f33321x = vector4.f33323x;
        vector2.f33322y = vector4.f33324y;
        return vector2;
    }

    public Vector2 o(Vector2 vector2) {
        this.f68610h.set(vector2.f33321x, vector2.f33322y, 1.0f);
        this.f68603a.b(this.f68610h, this.f68606d, this.f68607e, this.f68608f, this.f68609g);
        Vector3 vector3 = this.f68610h;
        vector2.set(vector3.f33323x, vector3.f33324y);
        return vector2;
    }

    public abstract void p(int i10, int i11, boolean z10);
}
