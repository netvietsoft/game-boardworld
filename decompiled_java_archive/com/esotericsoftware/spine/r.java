package com.esotericsoftware.spine;

import com.badlogic.gdx.math.Vector2;
/* JADX INFO: loaded from: classes3.dex */
public class r implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f34665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<b> f34666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f34667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f34668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f34670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f34671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f34672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f34673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f34675k = new Vector2();

    public r(s sVar, Skeleton skeleton) {
        if (sVar == null) {
            throw new IllegalArgumentException("data cannot be null.");
        }
        if (skeleton == null) {
            throw new IllegalArgumentException("skeleton cannot be null.");
        }
        this.f34665a = sVar;
        this.f34666b = new com.badlogic.gdx.utils.b<>(sVar.f34676d.f33589b);
        com.badlogic.gdx.utils.b.C0105b<BoneData> it = sVar.f34676d.iterator();
        while (it.hasNext()) {
            this.f34666b.a(skeleton.f34445b.get(it.next().f34416a));
        }
        this.f34667c = skeleton.f34445b.get(sVar.f34677e.f34416a);
        this.f34668d = sVar.f34678f;
        this.f34669e = sVar.f34679g;
        this.f34670f = sVar.f34680h;
        this.f34671g = sVar.f34681i;
        this.f34672h = sVar.f34682j;
        this.f34673i = sVar.f34683k;
    }

    @Override // com.esotericsoftware.spine.t
    public void a(Skeleton.Physics physics) {
        if (this.f34668d == 0.0f && this.f34669e == 0.0f && this.f34670f == 0.0f && this.f34671g == 0.0f && this.f34672h == 0.0f && this.f34673i == 0.0f) {
            return;
        }
        s sVar = this.f34665a;
        if (sVar.f34691s) {
            if (sVar.f34690r) {
                d();
                return;
            } else {
                b();
                return;
            }
        }
        if (sVar.f34690r) {
            e();
        } else {
            c();
        }
    }

    public final void b() {
        r rVar = this;
        float f10 = rVar.f34668d;
        float f11 = rVar.f34669e;
        float f12 = rVar.f34670f;
        float f13 = rVar.f34671g;
        float f14 = rVar.f34672h;
        float f15 = rVar.f34673i;
        b bVar = rVar.f34667c;
        com.badlogic.gdx.utils.b<b> bVar2 = rVar.f34666b;
        b[] bVarArr = bVar2.f33588a;
        int i10 = bVar2.f33589b;
        int i11 = 0;
        while (i11 < i10) {
            b bVar3 = bVarArr[i11];
            float f16 = bVar3.f34485n;
            if (f10 != 0.0f) {
                f16 += ((bVar.f34485n - f16) + rVar.f34665a.f34684l) * f10;
            }
            float f17 = f16;
            float f18 = bVar3.f34483l;
            float f19 = bVar3.f34484m;
            float f20 = bVar.f34483l - f18;
            float f21 = f10;
            s sVar = rVar.f34665a;
            float f22 = ((f20 + sVar.f34685m) * f11) + f18;
            float f23 = f19 + (((bVar.f34484m - f19) + sVar.f34686n) * f12);
            float f24 = bVar3.f34486o;
            float f25 = bVar3.f34487p;
            float f26 = (f13 == 0.0f || f24 == 0.0f) ? f24 : (f24 + (((bVar.f34486o - f24) + sVar.f34687o) * f13)) / f24;
            if (f14 != 0.0f && f25 != 0.0f) {
                f25 = ((((bVar.f34487p - f25) + sVar.f34688p) * f14) + f25) / f25;
            }
            float f27 = bVar3.f34489r;
            bVar3.m(f22, f23, f17, f26, f25, bVar3.f34488q, f15 != 0.0f ? f27 + (((bVar.f34489r - f27) + sVar.f34689q) * f15) : f27);
            i11++;
            rVar = this;
            f10 = f21;
        }
    }

    public final void c() {
        r rVar = this;
        float f10 = rVar.f34668d;
        float f11 = rVar.f34669e;
        float f12 = rVar.f34670f;
        float f13 = rVar.f34671g;
        float f14 = rVar.f34672h;
        float f15 = rVar.f34673i;
        boolean z10 = (f11 == 0.0f && f12 == 0.0f) ? false : true;
        b bVar = rVar.f34667c;
        float f16 = bVar.f34490s;
        float f17 = bVar.f34491t;
        float f18 = bVar.f34493v;
        float f19 = bVar.f34494w;
        float f20 = (f16 * f19) - (f17 * f18) > 0.0f ? 0.017453292f : -0.017453292f;
        s sVar = rVar.f34665a;
        float f21 = sVar.f34684l * f20;
        float f22 = sVar.f34689q * f20;
        com.badlogic.gdx.utils.b<b> bVar2 = rVar.f34666b;
        b[] bVarArr = bVar2.f33588a;
        int i10 = bVar2.f33589b;
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11;
            b bVar3 = bVarArr[i11];
            if (f10 != 0.0f) {
                float f23 = bVar3.f34490s;
                float f24 = bVar3.f34491t;
                float f25 = bVar3.f34493v;
                float f26 = bVar3.f34494w;
                float fB = (m4.b.b(f18, f16) - m4.b.b(f25, f23)) + f21;
                if (fB > 3.1415927f) {
                    fB -= 6.2831855f;
                } else if (fB < -3.1415927f) {
                    fB += 6.2831855f;
                }
                float f27 = fB * f10;
                float fD = m4.b.d(f27);
                float f28 = m4.b.f(f27);
                bVar3.f34490s = (fD * f23) - (f28 * f25);
                bVar3.f34491t = (fD * f24) - (f28 * f26);
                bVar3.f34493v = (f28 * f23) + (f25 * fD);
                bVar3.f34494w = (f28 * f24) + (fD * f26);
            }
            if (z10) {
                Vector2 vector2 = rVar.f34675k;
                s sVar2 = rVar.f34665a;
                bVar.i(vector2.set(sVar2.f34685m, sVar2.f34686n));
                float f29 = bVar3.f34492u;
                bVar3.f34492u = f29 + ((vector2.f33321x - f29) * f11);
                float f30 = bVar3.f34495x;
                bVar3.f34495x = f30 + ((vector2.f33322y - f30) * f12);
            }
            if (f13 != 0.0f) {
                float f31 = bVar3.f34490s;
                float f32 = bVar3.f34493v;
                float fSqrt = (float) Math.sqrt((f31 * f31) + (f32 * f32));
                if (fSqrt != 0.0f) {
                    fSqrt = ((((((float) Math.sqrt((f16 * f16) + (f18 * f18))) - fSqrt) + rVar.f34665a.f34687o) * f13) + fSqrt) / fSqrt;
                }
                bVar3.f34490s *= fSqrt;
                bVar3.f34493v *= fSqrt;
            }
            if (f14 != 0.0f) {
                float f33 = bVar3.f34491t;
                float f34 = bVar3.f34494w;
                float fSqrt2 = (float) Math.sqrt((f33 * f33) + (f34 * f34));
                if (fSqrt2 != 0.0f) {
                    fSqrt2 = ((((((float) Math.sqrt((f17 * f17) + (f19 * f19))) - fSqrt2) + rVar.f34665a.f34688p) * f14) + fSqrt2) / fSqrt2;
                }
                bVar3.f34491t *= fSqrt2;
                bVar3.f34494w *= fSqrt2;
            }
            if (f15 > 0.0f) {
                float f35 = bVar3.f34491t;
                float f36 = bVar3.f34494w;
                float fB2 = m4.b.b(f36, f35);
                float fB3 = (m4.b.b(f19, f17) - m4.b.b(f18, f16)) - (fB2 - m4.b.b(bVar3.f34493v, bVar3.f34490s));
                if (fB3 > 3.1415927f) {
                    fB3 -= 6.2831855f;
                } else if (fB3 < -3.1415927f) {
                    fB3 += 6.2831855f;
                }
                float f37 = fB2 + ((fB3 + f22) * f15);
                float fSqrt3 = (float) Math.sqrt((f35 * f35) + (f36 * f36));
                bVar3.f34491t = m4.b.d(f37) * fSqrt3;
                bVar3.f34494w = m4.b.f(f37) * fSqrt3;
            }
            bVar3.l();
            i11 = i12 + 1;
            rVar = this;
            f11 = f11;
            f12 = f12;
            f13 = f13;
        }
    }

    public final void d() {
        r rVar = this;
        float f10 = rVar.f34668d;
        float f11 = rVar.f34669e;
        float f12 = rVar.f34670f;
        float f13 = rVar.f34671g;
        float f14 = rVar.f34672h;
        float f15 = rVar.f34673i;
        b bVar = rVar.f34667c;
        com.badlogic.gdx.utils.b<b> bVar2 = rVar.f34666b;
        b[] bVarArr = bVar2.f33588a;
        int i10 = bVar2.f33589b;
        int i11 = 0;
        while (i11 < i10) {
            b bVar3 = bVarArr[i11];
            float f16 = bVar3.f34485n;
            float f17 = bVar.f34485n;
            s sVar = rVar.f34665a;
            float f18 = f16 + ((f17 + sVar.f34684l) * f10);
            bVar3.m(((bVar.f34483l + sVar.f34685m) * f11) + bVar3.f34483l, bVar3.f34484m + ((bVar.f34484m + sVar.f34686n) * f12), f18, bVar3.f34486o * ((((bVar.f34486o - 1.0f) + sVar.f34687o) * f13) + 1.0f), bVar3.f34487p * ((((bVar.f34487p - 1.0f) + sVar.f34688p) * f14) + 1.0f), bVar3.f34488q, bVar3.f34489r + ((bVar.f34489r + sVar.f34689q) * f15));
            i11++;
            rVar = this;
        }
    }

    public final void e() {
        float f10;
        float f11;
        float f12 = this.f34668d;
        float f13 = this.f34669e;
        float f14 = this.f34670f;
        float f15 = this.f34671g;
        float f16 = this.f34672h;
        float f17 = this.f34673i;
        boolean z10 = (f13 == 0.0f && f14 == 0.0f) ? false : true;
        b bVar = this.f34667c;
        float f18 = bVar.f34490s;
        float f19 = bVar.f34491t;
        float f20 = bVar.f34493v;
        float f21 = bVar.f34494w;
        float f22 = (f18 * f21) - (f19 * f20) > 0.0f ? 0.017453292f : -0.017453292f;
        s sVar = this.f34665a;
        float f23 = sVar.f34684l * f22;
        float f24 = sVar.f34689q * f22;
        com.badlogic.gdx.utils.b<b> bVar2 = this.f34666b;
        b[] bVarArr = bVar2.f33588a;
        int i10 = bVar2.f33589b;
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11;
            b bVar3 = bVarArr[i11];
            if (f12 != 0.0f) {
                float f25 = bVar3.f34490s;
                float f26 = bVar3.f34491t;
                float f27 = bVar3.f34493v;
                float f28 = bVar3.f34494w;
                float fB = m4.b.b(f20, f18) + f23;
                if (fB > 3.1415927f) {
                    fB -= 6.2831855f;
                } else if (fB < -3.1415927f) {
                    fB += 6.2831855f;
                }
                float f29 = fB * f12;
                float fD = m4.b.d(f29);
                float f30 = m4.b.f(f29);
                bVar3.f34490s = (fD * f25) - (f30 * f27);
                bVar3.f34491t = (fD * f26) - (f30 * f28);
                bVar3.f34493v = (f30 * f25) + (fD * f27);
                bVar3.f34494w = (f30 * f26) + (fD * f28);
            }
            if (z10) {
                Vector2 vector2 = this.f34675k;
                f10 = f14;
                s sVar2 = this.f34665a;
                bVar.i(vector2.set(sVar2.f34685m, sVar2.f34686n));
                bVar3.f34492u += vector2.f33321x * f13;
                bVar3.f34495x += vector2.f33322y * f10;
            } else {
                f10 = f14;
            }
            if (f15 != 0.0f) {
                f11 = 1.0f;
                float fSqrt = (((((float) Math.sqrt((f18 * f18) + (f20 * f20))) - 1.0f) + this.f34665a.f34687o) * f15) + 1.0f;
                bVar3.f34490s *= fSqrt;
                bVar3.f34493v *= fSqrt;
            } else {
                f11 = 1.0f;
            }
            if (f16 != 0.0f) {
                float fSqrt2 = (((((float) Math.sqrt((f19 * f19) + (f21 * f21))) - f11) + this.f34665a.f34688p) * f16) + f11;
                bVar3.f34491t *= fSqrt2;
                bVar3.f34494w *= fSqrt2;
            }
            if (f17 > 0.0f) {
                float fB2 = m4.b.b(f21, f19) - m4.b.b(f20, f18);
                if (fB2 > 3.1415927f) {
                    fB2 -= 6.2831855f;
                } else if (fB2 < -3.1415927f) {
                    fB2 += 6.2831855f;
                }
                float f31 = bVar3.f34491t;
                float f32 = bVar3.f34494w;
                float fB3 = m4.b.b(f32, f31) + (((fB2 - 1.5707964f) + f24) * f17);
                float fSqrt3 = (float) Math.sqrt((f31 * f31) + (f32 * f32));
                bVar3.f34491t = m4.b.d(fB3) * fSqrt3;
                bVar3.f34494w = m4.b.f(fB3) * fSqrt3;
            }
            bVar3.l();
            i11 = i12 + 1;
            f13 = f13;
            f14 = f10;
            f15 = f15;
        }
    }

    public String toString() {
        return this.f34665a.f34499a;
    }
}
