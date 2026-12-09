package com.esotericsoftware.spine;
/* JADX INFO: loaded from: classes3.dex */
public class i implements t {
    public float A;
    public float B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f34550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f34551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f34552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f34553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f34555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f34556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f34557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f34558i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34559j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34560k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f34561l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f34562m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f34563n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f34564o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f34565p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f34566q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f34567r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f34568s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f34569t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f34570u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f34571v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f34572w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f34573x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f34574y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Skeleton f34575z;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34576a;

        static {
            int[] iArr = new int[Skeleton.Physics.values().length];
            f34576a = iArr;
            try {
                iArr[Skeleton.Physics.none.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34576a[Skeleton.Physics.reset.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34576a[Skeleton.Physics.update.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34576a[Skeleton.Physics.pose.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public i(j jVar, Skeleton skeleton) {
        if (jVar == null) {
            throw new IllegalArgumentException("data cannot be null.");
        }
        if (skeleton == null) {
            throw new IllegalArgumentException("skeleton cannot be null.");
        }
        this.f34550a = jVar;
        this.f34575z = skeleton;
        this.f34551b = skeleton.f34445b.get(jVar.f34577d.f34416a);
        this.f34552c = jVar.f34585l;
        this.f34553d = jVar.f34586m;
        this.f34554e = jVar.f34587n;
        this.f34555f = jVar.f34588o;
        this.f34556g = jVar.f34589p;
        this.f34557h = jVar.f34590q;
        this.f34558i = jVar.f34591r;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:131:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:136:0x030d  */
    /* JADX WARN: Code duplicated, block: B:138:0x033a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0356  */
    @Override // com.esotericsoftware.spine.t
    public void a(Skeleton.Physics physics) {
        float f10;
        float f11;
        float f12;
        float f13;
        float fPow;
        float f14;
        float f15;
        float f16;
        float fD;
        float f17;
        float f18;
        float f19;
        j jVar;
        float f20;
        float f21;
        float f22 = this.f34558i;
        if (f22 == 0.0f) {
            return;
        }
        j jVar2 = this.f34550a;
        boolean z10 = jVar2.f34578e > 0.0f;
        boolean z11 = jVar2.f34579f > 0.0f;
        boolean z12 = jVar2.f34580g > 0.0f || jVar2.f34582i > 0.0f;
        boolean z13 = jVar2.f34581h > 0.0f;
        b bVar = this.f34551b;
        float f23 = bVar.f34472a.f34419d;
        int i10 = a.f34576a[physics.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        if (z10) {
                            bVar.f34492u += this.f34566q * f22 * this.f34550a.f34578e;
                        }
                        if (z11) {
                            bVar.f34495x += this.f34568s * f22 * this.f34550a.f34579f;
                        }
                    }
                    f11 = f22;
                    f10 = 0.0f;
                }
                if (z12) {
                    f19 = this.f34570u * f11;
                    jVar = this.f34550a;
                    if (jVar.f34582i > f10) {
                        f20 = jVar.f34580g;
                        if (f20 > f10) {
                            f21 = f20 * f19;
                            float f24 = m4.b.f(f21);
                            float fD2 = m4.b.d(f21);
                            float f25 = bVar.f34491t;
                            float f26 = bVar.f34494w;
                            bVar.f34491t = (fD2 * f25) - (f24 * f26);
                            bVar.f34494w = (f24 * f25) + (fD2 * f26);
                        } else {
                            f21 = f10;
                        }
                        float f27 = f21 + (f19 * this.f34550a.f34582i);
                        float f28 = m4.b.f(f27);
                        float fD3 = m4.b.d(f27);
                        float f29 = bVar.f34490s;
                        float f30 = bVar.f34493v;
                        bVar.f34490s = (fD3 * f29) - (f28 * f30);
                        bVar.f34493v = (f28 * f29) + (fD3 * f30);
                    } else {
                        float f31 = f19 * jVar.f34580g;
                        float f32 = m4.b.f(f31);
                        float fD4 = m4.b.d(f31);
                        float f33 = bVar.f34490s;
                        float f34 = bVar.f34493v;
                        bVar.f34490s = (fD4 * f33) - (f32 * f34);
                        bVar.f34493v = (f33 * f32) + (f34 * fD4);
                        float f35 = bVar.f34491t;
                        float f36 = bVar.f34494w;
                        bVar.f34491t = (fD4 * f35) - (f32 * f36);
                        bVar.f34494w = (f32 * f35) + (fD4 * f36);
                    }
                }
                if (z13) {
                    float f37 = (this.f34572w * f11 * this.f34550a.f34581h) + 1.0f;
                    bVar.f34490s *= f37;
                    bVar.f34493v *= f37;
                }
                if (physics != Skeleton.Physics.pose) {
                    this.f34564o = bVar.f34490s * f23;
                    this.f34565p = f23 * bVar.f34493v;
                }
                bVar.l();
            }
            b();
            Skeleton skeleton = this.f34575z;
            float fMax = Math.max(skeleton.f34459p - this.B, 0.0f);
            float f38 = this.A + fMax;
            this.A = f38;
            this.B = skeleton.f34459p;
            float f39 = bVar.f34492u;
            float f40 = bVar.f34495x;
            if (this.f34559j) {
                this.f34559j = false;
                this.f34560k = f39;
                this.f34561l = f40;
                f11 = f22;
                f10 = 0.0f;
            } else {
                float f41 = this.f34552c;
                j jVar3 = this.f34550a;
                f10 = 0.0f;
                float f42 = jVar3.f34584k;
                f11 = f22;
                float f43 = skeleton.f34444a.f34626p;
                float f44 = jVar3.f34583j * fMax;
                float fAbs = Math.abs(skeleton.f34458o) * f44;
                float fAbs2 = f44 * Math.abs(skeleton.f34457n);
                if (z10 || z11) {
                    f12 = 60.0f;
                    if (z10) {
                        float f45 = (this.f34560k - f39) * f41;
                        float f46 = this.f34566q;
                        if (f45 > fAbs2) {
                            f15 = f46;
                            f16 = fAbs2;
                        } else {
                            f15 = f46;
                            f16 = -fAbs2;
                            if (f45 >= f16) {
                                f16 = f45;
                            }
                        }
                        this.f34566q = f15 + f16;
                        this.f34560k = f39;
                    }
                    if (z11) {
                        float f47 = (this.f34561l - f40) * f41;
                        float f48 = this.f34568s;
                        if (f47 > fAbs) {
                            f14 = fAbs;
                        } else {
                            f14 = -fAbs;
                            if (f47 >= f14) {
                                f14 = f47;
                            }
                        }
                        this.f34568s = f48 + f14;
                        this.f34561l = f40;
                    }
                    if (f38 >= f42) {
                        f13 = f42;
                        float fPow2 = (float) Math.pow(this.f34554e, f42 * 60.0f);
                        float f49 = this.f34555f * f13;
                        float f50 = this.f34553d;
                        float f51 = this.f34556g * f43 * skeleton.f34457n;
                        float f52 = this.f34557h * f43 * skeleton.f34458o;
                        while (true) {
                            if (z10) {
                                float f53 = this.f34567r;
                                float f54 = this.f34566q;
                                float f55 = f53 + ((f51 - (f54 * f50)) * f49);
                                this.f34566q = f54 + (f55 * f13);
                                this.f34567r = f55 * fPow2;
                            }
                            if (z11) {
                                float f56 = this.f34569t;
                                float f57 = this.f34568s;
                                float f58 = f56 - ((f52 + (f57 * f50)) * f49);
                                this.f34568s = f57 + (f58 * f13);
                                this.f34569t = f58 * fPow2;
                            }
                            f38 -= f13;
                            if (f38 < f13) {
                                break;
                            } else {
                                f52 = f52;
                            }
                        }
                        fPow = fPow2;
                    } else {
                        f13 = f42;
                        fPow = -1.0f;
                    }
                    if (z10) {
                        bVar.f34492u += this.f34566q * f11 * this.f34550a.f34578e;
                    }
                    if (z11) {
                        bVar.f34495x += this.f34568s * f11 * this.f34550a.f34579f;
                    }
                } else {
                    f13 = f42;
                    fPow = -1.0f;
                    f12 = 60.0f;
                }
                if (z12 || z13) {
                    float fB = m4.b.b(bVar.f34493v, bVar.f34490s);
                    float f59 = this.f34562m - bVar.f34492u;
                    float f60 = this.f34563n - bVar.f34495x;
                    if (f59 <= fAbs2) {
                        fAbs2 = -fAbs2;
                        if (f59 >= fAbs2) {
                            fAbs2 = f59;
                        }
                    }
                    if (f60 <= fAbs) {
                        fAbs = -fAbs;
                        if (f60 >= fAbs) {
                            fAbs = f60;
                        }
                    }
                    if (z12) {
                        j jVar4 = this.f34550a;
                        f18 = (jVar4.f34580g + jVar4.f34582i) * f11;
                        float fB2 = m4.b.b(this.f34565p + fAbs, this.f34564o + fAbs2) - fB;
                        float f61 = this.f34570u;
                        float f62 = fB2 - (f61 * f18);
                        float fCeil = f61 + ((f62 - (((float) Math.ceil((0.15915494f * f62) - 0.5f)) * 6.2831855f)) * f41);
                        this.f34570u = fCeil;
                        float f63 = (fCeil * f18) + fB;
                        fD = m4.b.d(f63);
                        f17 = m4.b.f(f63);
                        if (z13) {
                            float f64 = bVar.f() * f23;
                            if (f64 > 0.0f) {
                                this.f34572w += (((fAbs2 * fD) + (fAbs * f17)) * f41) / f64;
                            }
                        }
                    } else {
                        fD = m4.b.d(fB);
                        f17 = m4.b.f(fB);
                        float f65 = bVar.f() * f23;
                        if (f65 > 0.0f) {
                            this.f34572w += (((fAbs2 * fD) + (fAbs * f17)) * f41) / f65;
                        }
                        f18 = 0.0f;
                    }
                    f38 = this.A;
                    if (f38 >= f13) {
                        if (fPow == -1.0f) {
                            fPow = (float) Math.pow(this.f34554e, f13 * f12);
                        }
                        float f66 = this.f34555f * f13;
                        float f67 = this.f34553d;
                        float f68 = this.f34556g;
                        float f69 = this.f34557h;
                        float f70 = f23 / f43;
                        while (true) {
                            f38 -= f13;
                            float f71 = fPow;
                            if (z13) {
                                float f72 = this.f34573x;
                                float f73 = this.f34572w;
                                float f74 = f72 + ((((f68 * fD) - (f69 * f17)) - (f73 * f67)) * f66);
                                this.f34572w = f73 + (f74 * f13);
                                this.f34573x = f74 * f71;
                            }
                            if (z12) {
                                float f75 = this.f34571v;
                                float f76 = ((f17 * f68) + (fD * f69)) * f70;
                                float f77 = this.f34570u;
                                float f78 = f75 - ((f76 + (f77 * f67)) * f66);
                                float f79 = f77 + (f78 * f13);
                                this.f34570u = f79;
                                this.f34571v = f78 * f71;
                                if (f38 < f13) {
                                    break;
                                }
                                float f80 = (f79 * f18) + fB;
                                float fD5 = m4.b.d(f80);
                                f17 = m4.b.f(f80);
                                fD = fD5;
                                fPow = f71;
                            } else if (f38 < f13) {
                                break;
                            } else {
                                fPow = f71;
                            }
                        }
                    }
                }
                this.A = f38;
            }
            this.f34562m = bVar.f34492u;
            this.f34563n = bVar.f34495x;
            if (z12) {
                f19 = this.f34570u * f11;
                jVar = this.f34550a;
                if (jVar.f34582i > f10) {
                    f20 = jVar.f34580g;
                    if (f20 > f10) {
                        f21 = f20 * f19;
                        float f210 = m4.b.f(f21);
                        float fD6 = m4.b.d(f21);
                        float f211 = bVar.f34491t;
                        float f212 = bVar.f34494w;
                        bVar.f34491t = (fD6 * f211) - (f210 * f212);
                        bVar.f34494w = (f210 * f211) + (fD6 * f212);
                    } else {
                        f21 = f10;
                    }
                    float f213 = f21 + (f19 * this.f34550a.f34582i);
                    float f214 = m4.b.f(f213);
                    float fD7 = m4.b.d(f213);
                    float f215 = bVar.f34490s;
                    float f310 = bVar.f34493v;
                    bVar.f34490s = (fD7 * f215) - (f214 * f310);
                    bVar.f34493v = (f214 * f215) + (fD7 * f310);
                } else {
                    float f311 = f19 * jVar.f34580g;
                    float f312 = m4.b.f(f311);
                    float fD8 = m4.b.d(f311);
                    float f313 = bVar.f34490s;
                    float f314 = bVar.f34493v;
                    bVar.f34490s = (fD8 * f313) - (f312 * f314);
                    bVar.f34493v = (f313 * f312) + (f314 * fD8);
                    float f315 = bVar.f34491t;
                    float f316 = bVar.f34494w;
                    bVar.f34491t = (fD8 * f315) - (f312 * f316);
                    bVar.f34494w = (f312 * f315) + (fD8 * f316);
                }
            }
            if (z13) {
                float f317 = (this.f34572w * f11 * this.f34550a.f34581h) + 1.0f;
                bVar.f34490s *= f317;
                bVar.f34493v *= f317;
            }
            if (physics != Skeleton.Physics.pose) {
                this.f34564o = bVar.f34490s * f23;
                this.f34565p = f23 * bVar.f34493v;
            }
            bVar.l();
        }
    }

    public void b() {
        this.A = 0.0f;
        this.B = this.f34575z.f34459p;
        this.f34559j = true;
        this.f34566q = 0.0f;
        this.f34567r = 0.0f;
        this.f34568s = 0.0f;
        this.f34569t = 0.0f;
        this.f34570u = 0.0f;
        this.f34571v = 0.0f;
        this.f34572w = 0.0f;
        this.f34573x = 0.0f;
    }

    public String toString() {
        return this.f34550a.f34499a;
    }
}
