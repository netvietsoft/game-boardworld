package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import m3.c;
import m3.d;
import m3.e;
import m3.f;
import m3.g;

/* JADX INFO: loaded from: classes3.dex */
public class Body {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f33409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f33410b = new float[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteBuffer f33411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f33412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final World f33413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b<Fixture> f33414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b<e> f33415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f33416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f33417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Vector2 f33418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f33419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Vector2 f33420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Vector2 f33421m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f33422n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Vector2 f33423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Vector2 f33424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Vector2 f33425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Vector2 f33426r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Vector2 f33427s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Vector2 f33428t;

    public Body(World world, long j10) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(8).order(ByteOrder.nativeOrder());
        this.f33411c = byteBufferOrder;
        this.f33412d = BufferUtils.c(byteBufferOrder);
        this.f33414f = new b<>(2);
        this.f33415g = new b<>(2);
        this.f33417i = new g();
        this.f33418j = new Vector2();
        this.f33419k = new Vector2();
        this.f33420l = new Vector2();
        this.f33421m = new Vector2();
        this.f33422n = new f();
        this.f33423o = new Vector2();
        this.f33424p = new Vector2();
        this.f33425q = new Vector2();
        this.f33426r = new Vector2();
        this.f33427s = new Vector2();
        this.f33428t = new Vector2();
        this.f33413e = world;
        this.f33409a = j10;
    }

    private native void jniApplyLinearImpulse(long j10, float f10, float f11, float f12, float f13, boolean z10);

    private native long jniCreateFixture(long j10, long j11, float f10);

    private native long jniCreateFixture(long j10, long j11, float f10, float f11, float f12, boolean z10, short s10, short s11, short s12);

    private native float jniGetAngle(long j10);

    private native void jniGetLinearVelocity(long j10, long j11);

    private native void jniGetPosition(long j10, long j11);

    private native void jniGetWorldCenter(long j10, long j11);

    private native boolean jniIsActive(long j10);

    private native boolean jniIsAwake(long j10);

    private native void jniSetActive(long j10, boolean z10);

    private native void jniSetAngularVelocity(long j10, float f10);

    private native void jniSetAwake(long j10, boolean z10);

    private native void jniSetLinearVelocity(long j10, float f10, float f11);

    private native void jniSetTransform(long j10, float f10, float f11, float f12);

    public void a(float f10, float f11, float f12, float f13, boolean z10) {
        jniApplyLinearImpulse(this.f33409a, f10, f11, f12, f13, z10);
    }

    public Fixture b(Shape shape, float f10) {
        long jJniCreateFixture = jniCreateFixture(this.f33409a, shape.f33487a, f10);
        Fixture fixtureObtain = this.f33413e.f33489b.obtain();
        fixtureObtain.d(this, jJniCreateFixture);
        this.f33413e.f33492e.f(fixtureObtain.f33456b, fixtureObtain);
        this.f33414f.a(fixtureObtain);
        return fixtureObtain;
    }

    public Fixture c(d dVar) {
        long j10 = this.f33409a;
        long j11 = dVar.f68076a.f33487a;
        float f10 = dVar.f68077b;
        float f11 = dVar.f68078c;
        float f12 = dVar.f68079d;
        boolean z10 = dVar.f68080e;
        c cVar = dVar.f68081f;
        long jJniCreateFixture = jniCreateFixture(j10, j11, f10, f11, f12, z10, cVar.f68073a, cVar.f68074b, cVar.f68075c);
        Fixture fixtureObtain = this.f33413e.f33489b.obtain();
        fixtureObtain.d(this, jJniCreateFixture);
        this.f33413e.f33492e.f(fixtureObtain.f33456b, fixtureObtain);
        this.f33414f.a(fixtureObtain);
        return fixtureObtain;
    }

    public float d() {
        return jniGetAngle(this.f33409a);
    }

    public b<Fixture> e() {
        return this.f33414f;
    }

    public b<e> f() {
        return this.f33415g;
    }

    public Vector2 g() {
        jniGetLinearVelocity(this.f33409a, this.f33412d);
        this.f33421m.f33321x = this.f33411c.getFloat(0);
        this.f33421m.f33322y = this.f33411c.getFloat(4);
        return this.f33421m;
    }

    public Vector2 h() {
        jniGetPosition(this.f33409a, this.f33412d);
        this.f33418j.f33321x = this.f33411c.getFloat(0);
        this.f33418j.f33322y = this.f33411c.getFloat(4);
        return this.f33418j;
    }

    public Object i() {
        return this.f33416h;
    }

    public Vector2 j() {
        jniGetWorldCenter(this.f33409a, this.f33412d);
        this.f33419k.f33321x = this.f33411c.getFloat(0);
        this.f33419k.f33322y = this.f33411c.getFloat(4);
        return this.f33419k;
    }

    public boolean k() {
        return jniIsActive(this.f33409a);
    }

    public boolean l() {
        return jniIsAwake(this.f33409a);
    }

    public void m(long j10) {
        this.f33409a = j10;
        this.f33416h = null;
        int i10 = 0;
        while (true) {
            b<Fixture> bVar = this.f33414f;
            if (i10 >= bVar.f33589b) {
                bVar.clear();
                this.f33415g.clear();
                return;
            } else {
                this.f33413e.f33489b.free(bVar.get(i10));
                i10++;
            }
        }
    }

    public void n(boolean z10) {
        if (z10) {
            jniSetActive(this.f33409a, z10);
        } else {
            this.f33413e.G(this);
        }
    }

    public void o(float f10) {
        jniSetAngularVelocity(this.f33409a, f10);
    }

    public void p(boolean z10) {
        jniSetAwake(this.f33409a, z10);
    }

    public void q(float f10, float f11) {
        jniSetLinearVelocity(this.f33409a, f10, f11);
    }

    public void r(float f10, float f11, float f12) {
        jniSetTransform(this.f33409a, f10, f11, f12);
    }

    public void s(Object obj) {
        this.f33416h = obj;
    }
}
