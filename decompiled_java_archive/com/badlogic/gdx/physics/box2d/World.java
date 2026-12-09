package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.joints.DistanceJoint;
import com.badlogic.gdx.physics.box2d.joints.FrictionJoint;
import com.badlogic.gdx.physics.box2d.joints.GearJoint;
import com.badlogic.gdx.physics.box2d.joints.MotorJoint;
import com.badlogic.gdx.physics.box2d.joints.MouseJoint;
import com.badlogic.gdx.physics.box2d.joints.PrismaticJoint;
import com.badlogic.gdx.physics.box2d.joints.PulleyJoint;
import com.badlogic.gdx.physics.box2d.joints.RevoluteJoint;
import com.badlogic.gdx.physics.box2d.joints.RopeJoint;
import com.badlogic.gdx.physics.box2d.joints.WeldJoint;
import com.badlogic.gdx.physics.box2d.joints.WheelJoint;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.f0;
import com.badlogic.gdx.utils.l0;
import com.badlogic.gdx.utils.n;
import com.badlogic.gdx.utils.v;
import m3.c;
import n3.d;
import n3.e;
import n3.f;
import n3.g;
import n3.h;
import n3.i;
import n3.j;
import n3.k;

/* JADX INFO: loaded from: classes3.dex */
public final class World implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f33490c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33495h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Contact> f33499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Contact> f33500m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Contact f33501n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Manifold f33502o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ContactImpulse f33503p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Vector2 f33504q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Vector2 f33505r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0<Body> f33488a = new a(100, 200);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0<Fixture> f33489b = new b(100, 200);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v<Body> f33491d = new v<>(100);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v<Fixture> f33492e = new v<>(100);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v<Joint> f33493f = new v<>(100);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m3.b f33494g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f33496i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Vector2 f33497j = new Vector2();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f33498k = new long[200];

    public class a extends f0<Body> {
        public a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // com.badlogic.gdx.utils.f0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Body newObject() {
            return new Body(World.this, 0L);
        }
    }

    public class b extends f0<Fixture> {
        public b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // com.badlogic.gdx.utils.f0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Fixture newObject() {
            return new Fixture(null, 0L);
        }
    }

    static {
        new l0().e("gdx-box2d");
    }

    public World(Vector2 vector2, boolean z10) {
        com.badlogic.gdx.utils.b<Contact> bVar = new com.badlogic.gdx.utils.b<>();
        this.f33499l = bVar;
        com.badlogic.gdx.utils.b<Contact> bVar2 = new com.badlogic.gdx.utils.b<>();
        this.f33500m = bVar2;
        this.f33501n = new Contact(this, 0L);
        this.f33502o = new Manifold(0L);
        this.f33503p = new ContactImpulse(this, 0L);
        this.f33504q = new Vector2();
        this.f33505r = new Vector2();
        this.f33490c = newWorld(vector2.f33321x, vector2.f33322y, z10);
        bVar.k(this.f33498k.length);
        bVar2.k(this.f33498k.length);
        for (int i10 = 0; i10 < this.f33498k.length; i10++) {
            this.f33500m.a(new Contact(this, 0L));
        }
    }

    private void beginContact(long j10) {
        m3.b bVar = this.f33494g;
        if (bVar != null) {
            Contact contact = this.f33501n;
            contact.f33446a = j10;
            bVar.d(contact);
        }
    }

    private boolean contactFilter(long j10, long j11) {
        c cVarB = this.f33492e.b(j10).b();
        c cVarB2 = this.f33492e.b(j11).b();
        short s10 = cVarB.f68075c;
        if (s10 != cVarB2.f68075c || s10 == 0) {
            return ((cVarB.f68074b & cVarB2.f68073a) == 0 || (cVarB.f68073a & cVarB2.f68074b) == 0) ? false : true;
        }
        return s10 > 0;
    }

    private void endContact(long j10) {
        m3.b bVar = this.f33494g;
        if (bVar != null) {
            Contact contact = this.f33501n;
            contact.f33446a = j10;
            bVar.b(contact);
        }
    }

    private boolean getUseDefaultContactFilter() {
        return this.f33495h;
    }

    private native long jniCreateBody(long j10, int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, float f18);

    private native long jniCreateDistanceJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14, float f15, float f16);

    private native long jniCreateFrictionJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14, float f15);

    private native long jniCreateGearJoint(long j10, long j11, long j12, boolean z10, long j13, long j14, float f10);

    private native long jniCreateMotorJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14, float f15);

    private native long jniCreateMouseJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14);

    private native long jniCreatePrismaticJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, boolean z11, float f17, float f18, boolean z12, float f19, float f20);

    private native long jniCreatePulleyJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20);

    private native long jniCreateRevoluteJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14, boolean z11, float f15, float f16, boolean z12, float f17, float f18);

    private native long jniCreateRopeJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14);

    private native long jniCreateWeldJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14, float f15, float f16);

    private native long jniCreateWheelJoint(long j10, long j11, long j12, boolean z10, float f10, float f11, float f12, float f13, float f14, float f15, boolean z11, float f16, float f17, float f18, float f19);

    private native void jniDeactivateBody(long j10, long j11);

    private native void jniDestroyBody(long j10, long j11);

    private native void jniDestroyJoint(long j10, long j11);

    private native void jniDispose(long j10);

    private native void jniStep(long j10, float f10, int i10, int i11);

    private native long newWorld(float f10, float f11, boolean z10);

    private void postSolve(long j10, long j11) {
        m3.b bVar = this.f33494g;
        if (bVar != null) {
            Contact contact = this.f33501n;
            contact.f33446a = j10;
            ContactImpulse contactImpulse = this.f33503p;
            contactImpulse.f33451b = j11;
            bVar.c(contact, contactImpulse);
        }
    }

    private void preSolve(long j10, long j11) {
        m3.b bVar = this.f33494g;
        if (bVar != null) {
            Contact contact = this.f33501n;
            contact.f33446a = j10;
            Manifold manifold = this.f33502o;
            manifold.f33475a = j11;
            bVar.a(contact, manifold);
        }
    }

    private boolean reportFixture(long j10) {
        return false;
    }

    private float reportRayFixture(long j10, float f10, float f11, float f12, float f13, float f14) {
        return 0.0f;
    }

    public final long F(JointDef jointDef) {
        JointDef.JointType jointType = jointDef.f33471a;
        if (jointType == JointDef.JointType.DistanceJoint) {
            n3.a aVar = (n3.a) jointDef;
            long j10 = this.f33490c;
            long j11 = aVar.f33472b.f33409a;
            long j12 = aVar.f33473c.f33409a;
            boolean z10 = aVar.f33474d;
            Vector2 vector2 = aVar.f68251e;
            float f10 = vector2.f33321x;
            float f11 = vector2.f33322y;
            Vector2 vector3 = aVar.f68252f;
            return jniCreateDistanceJoint(j10, j11, j12, z10, f10, f11, vector3.f33321x, vector3.f33322y, aVar.f68253g, aVar.f68254h, aVar.f68255i);
        }
        if (jointType == JointDef.JointType.FrictionJoint) {
            n3.b bVar = (n3.b) jointDef;
            long j13 = this.f33490c;
            long j14 = bVar.f33472b.f33409a;
            long j15 = bVar.f33473c.f33409a;
            boolean z11 = bVar.f33474d;
            Vector2 vector4 = bVar.f68256e;
            float f12 = vector4.f33321x;
            float f13 = vector4.f33322y;
            Vector2 vector5 = bVar.f68257f;
            return jniCreateFrictionJoint(j13, j14, j15, z11, f12, f13, vector5.f33321x, vector5.f33322y, bVar.f68258g, bVar.f68259h);
        }
        if (jointType == JointDef.JointType.GearJoint) {
            n3.c cVar = (n3.c) jointDef;
            return jniCreateGearJoint(this.f33490c, cVar.f33472b.f33409a, cVar.f33473c.f33409a, cVar.f33474d, cVar.f68260e.f33462a, cVar.f68261f.f33462a, cVar.f68262g);
        }
        if (jointType == JointDef.JointType.MotorJoint) {
            d dVar = (d) jointDef;
            long j16 = this.f33490c;
            long j17 = dVar.f33472b.f33409a;
            long j18 = dVar.f33473c.f33409a;
            boolean z12 = dVar.f33474d;
            Vector2 vector6 = dVar.f68263e;
            return jniCreateMotorJoint(j16, j17, j18, z12, vector6.f33321x, vector6.f33322y, dVar.f68264f, dVar.f68265g, dVar.f68266h, dVar.f68267i);
        }
        if (jointType == JointDef.JointType.MouseJoint) {
            e eVar = (e) jointDef;
            long j19 = this.f33490c;
            long j20 = eVar.f33472b.f33409a;
            long j21 = eVar.f33473c.f33409a;
            boolean z13 = eVar.f33474d;
            Vector2 vector7 = eVar.f68268e;
            return jniCreateMouseJoint(j19, j20, j21, z13, vector7.f33321x, vector7.f33322y, eVar.f68269f, eVar.f68270g, eVar.f68271h);
        }
        if (jointType == JointDef.JointType.PrismaticJoint) {
            f fVar = (f) jointDef;
            long j22 = this.f33490c;
            long j23 = fVar.f33472b.f33409a;
            long j24 = fVar.f33473c.f33409a;
            boolean z14 = fVar.f33474d;
            Vector2 vector8 = fVar.f68272e;
            float f14 = vector8.f33321x;
            float f15 = vector8.f33322y;
            Vector2 vector9 = fVar.f68273f;
            float f16 = vector9.f33321x;
            float f17 = vector9.f33322y;
            Vector2 vector10 = fVar.f68274g;
            return jniCreatePrismaticJoint(j22, j23, j24, z14, f14, f15, f16, f17, vector10.f33321x, vector10.f33322y, fVar.f68275h, fVar.f68276i, fVar.f68277j, fVar.f68278k, fVar.f68279l, fVar.f68280m, fVar.f68281n);
        }
        if (jointType == JointDef.JointType.PulleyJoint) {
            g gVar = (g) jointDef;
            long j25 = this.f33490c;
            long j26 = gVar.f33472b.f33409a;
            long j27 = gVar.f33473c.f33409a;
            boolean z15 = gVar.f33474d;
            Vector2 vector11 = gVar.f68282e;
            float f18 = vector11.f33321x;
            float f19 = vector11.f33322y;
            Vector2 vector12 = gVar.f68283f;
            float f20 = vector12.f33321x;
            float f21 = vector12.f33322y;
            Vector2 vector13 = gVar.f68284g;
            float f22 = vector13.f33321x;
            float f23 = vector13.f33322y;
            Vector2 vector14 = gVar.f68285h;
            return jniCreatePulleyJoint(j25, j26, j27, z15, f18, f19, f20, f21, f22, f23, vector14.f33321x, vector14.f33322y, gVar.f68286i, gVar.f68287j, gVar.f68288k);
        }
        if (jointType == JointDef.JointType.RevoluteJoint) {
            h hVar = (h) jointDef;
            long j28 = this.f33490c;
            long j29 = hVar.f33472b.f33409a;
            long j30 = hVar.f33473c.f33409a;
            boolean z16 = hVar.f33474d;
            Vector2 vector15 = hVar.f68289e;
            float f24 = vector15.f33321x;
            float f25 = vector15.f33322y;
            Vector2 vector16 = hVar.f68290f;
            return jniCreateRevoluteJoint(j28, j29, j30, z16, f24, f25, vector16.f33321x, vector16.f33322y, hVar.f68291g, hVar.f68292h, hVar.f68293i, hVar.f68294j, hVar.f68295k, hVar.f68296l, hVar.f68297m);
        }
        if (jointType == JointDef.JointType.RopeJoint) {
            i iVar = (i) jointDef;
            long j31 = this.f33490c;
            long j32 = iVar.f33472b.f33409a;
            long j33 = iVar.f33473c.f33409a;
            boolean z17 = iVar.f33474d;
            Vector2 vector17 = iVar.f68298e;
            float f26 = vector17.f33321x;
            float f27 = vector17.f33322y;
            Vector2 vector18 = iVar.f68299f;
            return jniCreateRopeJoint(j31, j32, j33, z17, f26, f27, vector18.f33321x, vector18.f33322y, iVar.f68300g);
        }
        if (jointType == JointDef.JointType.WeldJoint) {
            j jVar = (j) jointDef;
            long j34 = this.f33490c;
            long j35 = jVar.f33472b.f33409a;
            long j36 = jVar.f33473c.f33409a;
            boolean z18 = jVar.f33474d;
            Vector2 vector19 = jVar.f68301e;
            float f28 = vector19.f33321x;
            float f29 = vector19.f33322y;
            Vector2 vector20 = jVar.f68302f;
            return jniCreateWeldJoint(j34, j35, j36, z18, f28, f29, vector20.f33321x, vector20.f33322y, jVar.f68303g, jVar.f68304h, jVar.f68305i);
        }
        if (jointType != JointDef.JointType.WheelJoint) {
            return 0L;
        }
        k kVar = (k) jointDef;
        long j37 = this.f33490c;
        long j38 = kVar.f33472b.f33409a;
        long j39 = kVar.f33473c.f33409a;
        boolean z19 = kVar.f33474d;
        Vector2 vector21 = kVar.f68306e;
        float f30 = vector21.f33321x;
        float f31 = vector21.f33322y;
        Vector2 vector22 = kVar.f68307f;
        float f32 = vector22.f33321x;
        float f33 = vector22.f33322y;
        Vector2 vector23 = kVar.f68308g;
        return jniCreateWheelJoint(j37, j38, j39, z19, f30, f31, f32, f33, vector23.f33321x, vector23.f33322y, kVar.f68309h, kVar.f68310i, kVar.f68311j, kVar.f68312k, kVar.f68313l);
    }

    public void G(Body body) {
        jniDeactivateBody(this.f33490c, body.f33409a);
    }

    public void H(Body body) {
        com.badlogic.gdx.utils.b<m3.e> bVarF = body.f();
        while (bVarF.f33589b > 0) {
            I(body.f().get(0).f68083b);
        }
        jniDestroyBody(this.f33490c, body.f33409a);
        body.s(null);
        this.f33491d.l(body.f33409a);
        com.badlogic.gdx.utils.b<Fixture> bVarE = body.e();
        while (bVarE.f33589b > 0) {
            Fixture fixtureT = bVarE.t(0);
            fixtureT.e(null);
            this.f33492e.l(fixtureT.f33456b);
            this.f33489b.free(fixtureT);
        }
        this.f33488a.free(body);
    }

    public void I(Joint joint) {
        joint.a(null);
        this.f33493f.l(joint.f33462a);
        joint.f33466e.f68082a.f33415g.v(joint.f33467f, true);
        joint.f33467f.f68082a.f33415g.v(joint.f33466e, true);
        jniDestroyJoint(this.f33490c, joint.f33462a);
    }

    public void J(m3.b bVar) {
        this.f33494g = bVar;
    }

    public void K(float f10, int i10, int i11) {
        jniStep(this.f33490c, f10, i10, i11);
    }

    public Body d(BodyDef bodyDef) {
        long j10 = this.f33490c;
        int value = bodyDef.f33429a.getValue();
        Vector2 vector2 = bodyDef.f33430b;
        float f10 = vector2.f33321x;
        float f11 = vector2.f33322y;
        float f12 = bodyDef.f33431c;
        Vector2 vector3 = bodyDef.f33432d;
        long jJniCreateBody = jniCreateBody(j10, value, f10, f11, f12, vector3.f33321x, vector3.f33322y, bodyDef.f33433e, bodyDef.f33434f, bodyDef.f33435g, bodyDef.f33436h, bodyDef.f33437i, bodyDef.f33438j, bodyDef.f33439k, bodyDef.f33440l, bodyDef.f33441m);
        Body bodyObtain = this.f33488a.obtain();
        bodyObtain.m(jJniCreateBody);
        this.f33491d.f(bodyObtain.f33409a, bodyObtain);
        return bodyObtain;
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        jniDispose(this.f33490c);
    }

    public Joint o(JointDef jointDef) {
        World world;
        long jF = F(jointDef);
        Joint distanceJoint = jointDef.f33471a == JointDef.JointType.DistanceJoint ? new DistanceJoint(this, jF) : null;
        if (jointDef.f33471a == JointDef.JointType.FrictionJoint) {
            distanceJoint = new FrictionJoint(this, jF);
        }
        if (jointDef.f33471a == JointDef.JointType.GearJoint) {
            n3.c cVar = (n3.c) jointDef;
            Joint joint = cVar.f68260e;
            Joint joint2 = cVar.f68261f;
            world = this;
            distanceJoint = new GearJoint(world, jF, joint, joint2);
        } else {
            world = this;
        }
        if (jointDef.f33471a == JointDef.JointType.MotorJoint) {
            distanceJoint = new MotorJoint(this, jF);
        }
        if (jointDef.f33471a == JointDef.JointType.MouseJoint) {
            distanceJoint = new MouseJoint(this, jF);
        }
        if (jointDef.f33471a == JointDef.JointType.PrismaticJoint) {
            distanceJoint = new PrismaticJoint(this, jF);
        }
        if (jointDef.f33471a == JointDef.JointType.PulleyJoint) {
            distanceJoint = new PulleyJoint(this, jF);
        }
        if (jointDef.f33471a == JointDef.JointType.RevoluteJoint) {
            distanceJoint = new RevoluteJoint(this, jF);
        }
        if (jointDef.f33471a == JointDef.JointType.RopeJoint) {
            distanceJoint = new RopeJoint(this, jF);
        }
        if (jointDef.f33471a == JointDef.JointType.WeldJoint) {
            distanceJoint = new WeldJoint(this, jF);
        }
        if (jointDef.f33471a == JointDef.JointType.WheelJoint) {
            distanceJoint = new WheelJoint(this, jF);
        }
        if (distanceJoint == null) {
            throw new GdxRuntimeException("Unknown joint type: " + jointDef.f33471a);
        }
        world.f33493f.f(distanceJoint.f33462a, distanceJoint);
        m3.e eVar = new m3.e(jointDef.f33473c, distanceJoint);
        m3.e eVar2 = new m3.e(jointDef.f33472b, distanceJoint);
        distanceJoint.f33466e = eVar;
        distanceJoint.f33467f = eVar2;
        jointDef.f33472b.f33415g.a(eVar);
        jointDef.f33473c.f33415g.a(eVar2);
        return distanceJoint;
    }
}
