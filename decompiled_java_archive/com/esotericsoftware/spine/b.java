package com.esotericsoftware.spine;

import com.badlogic.gdx.math.Vector2;
/* JADX INFO: loaded from: classes3.dex */
public class b implements t {
    public boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BoneData f34472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Skeleton f34473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f34474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<b> f34475d = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f34477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f34478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f34479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f34480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f34481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f34483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f34484m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f34485n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f34486o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f34487p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f34488q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f34489r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f34490s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f34491t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f34492u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f34493v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f34494w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f34495x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public BoneData.Inherit f34496y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f34497z;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34498a;

        static {
            int[] iArr = new int[BoneData.Inherit.values().length];
            f34498a = iArr;
            try {
                iArr[BoneData.Inherit.normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34498a[BoneData.Inherit.onlyTranslation.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34498a[BoneData.Inherit.noRotationOrReflection.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34498a[BoneData.Inherit.noScale.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34498a[BoneData.Inherit.noScaleOrReflection.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public b(BoneData boneData, Skeleton skeleton, b bVar) {
        if (boneData == null) {
            throw new IllegalArgumentException("data cannot be null.");
        }
        if (skeleton == null) {
            throw new IllegalArgumentException("skeleton cannot be null.");
        }
        this.f34472a = boneData;
        this.f34473b = skeleton;
        this.f34474c = bVar;
        k();
    }

    @Override // com.esotericsoftware.spine.t
    public void a(Skeleton.Physics physics) {
        m(this.f34483l, this.f34484m, this.f34485n, this.f34486o, this.f34487p, this.f34488q, this.f34489r);
    }

    public float b() {
        return this.f34490s;
    }

    public float c() {
        return this.f34491t;
    }

    public float d() {
        return this.f34493v;
    }

    public float e() {
        return this.f34494w;
    }

    public float f() {
        float f10 = this.f34490s;
        float f11 = this.f34493v;
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    public float g() {
        return this.f34492u;
    }

    public float h() {
        return this.f34495x;
    }

    public Vector2 i(Vector2 vector2) {
        if (vector2 == null) {
            throw new IllegalArgumentException("local cannot be null.");
        }
        float f10 = vector2.f33321x;
        float f11 = vector2.f33322y;
        vector2.f33321x = (this.f34490s * f10) + (this.f34491t * f11) + this.f34492u;
        vector2.f33322y = (f10 * this.f34493v) + (f11 * this.f34494w) + this.f34495x;
        return vector2;
    }

    public void j(float f10, float f11) {
        this.f34476e = f10;
        this.f34477f = f11;
    }

    public void k() {
        BoneData boneData = this.f34472a;
        this.f34476e = boneData.f34420e;
        this.f34477f = boneData.f34421f;
        this.f34478g = boneData.f34422g;
        this.f34479h = boneData.f34423h;
        this.f34480i = boneData.f34424i;
        this.f34481j = boneData.f34425j;
        this.f34482k = boneData.f34426k;
        this.f34496y = boneData.f34427l;
    }

    public void l() {
        float f10;
        float f11;
        float f12;
        float f13;
        b bVar = this.f34474c;
        if (bVar == null) {
            float f14 = this.f34492u;
            Skeleton skeleton = this.f34473b;
            this.f34483l = f14 - skeleton.f34455l;
            this.f34484m = this.f34495x - skeleton.f34456m;
            float f15 = this.f34490s;
            float f16 = this.f34491t;
            float f17 = this.f34493v;
            float f18 = this.f34494w;
            this.f34485n = m4.b.c(f17, f15);
            this.f34486o = (float) Math.sqrt((f15 * f15) + (f17 * f17));
            this.f34487p = (float) Math.sqrt((f16 * f16) + (f18 * f18));
            this.f34488q = 0.0f;
            this.f34489r = m4.b.c((f15 * f16) + (f17 * f18), (f15 * f18) - (f16 * f17));
            return;
        }
        float f19 = bVar.f34490s;
        float f20 = bVar.f34491t;
        float f21 = bVar.f34493v;
        float f22 = bVar.f34494w;
        float f23 = (f19 * f22) - (f20 * f21);
        float f24 = 1.0f / f23;
        float f25 = f22 * f24;
        float f26 = f20 * f24;
        float f27 = f21 * f24;
        float f28 = f19 * f24;
        float f29 = this.f34492u - bVar.f34492u;
        float f30 = this.f34495x - bVar.f34495x;
        this.f34483l = (f29 * f25) - (f30 * f26);
        this.f34484m = (f30 * f28) - (f29 * f27);
        BoneData.Inherit inherit = this.f34496y;
        if (inherit == BoneData.Inherit.onlyTranslation) {
            f12 = this.f34490s;
            f13 = this.f34491t;
            f10 = this.f34493v;
            f11 = this.f34494w;
        } else {
            int i10 = a.f34498a[inherit.ordinal()];
            if (i10 == 3) {
                float fAbs = Math.abs(f23) / ((f19 * f19) + (f21 * f21));
                Skeleton skeleton2 = this.f34473b;
                float f31 = skeleton2.f34457n;
                float f32 = skeleton2.f34458o;
                float f33 = (((-f21) * f31) * fAbs) / f32;
                float f34 = ((f32 * f19) * fAbs) / f31;
                float f35 = 1.0f / ((f19 * f34) - (f21 * f33));
                f25 = f34 * f35;
                f26 = f33 * f35;
            } else if (i10 == 4 || i10 == 5) {
                float f36 = this.f34478g * 0.017453292f;
                float fD = m4.b.d(f36);
                float f37 = m4.b.f(f36);
                float f38 = (f19 * fD) + (f20 * f37);
                Skeleton skeleton3 = this.f34473b;
                float f39 = f38 / skeleton3.f34457n;
                float f40 = ((f21 * fD) + (f22 * f37)) / skeleton3.f34458o;
                float fSqrt = (float) Math.sqrt((f39 * f39) + (f40 * f40));
                if (fSqrt > 1.0E-5f) {
                    fSqrt = 1.0f / fSqrt;
                }
                float f41 = f39 * fSqrt;
                float f42 = f40 * fSqrt;
                float fSqrt2 = (float) Math.sqrt((f41 * f41) + (f42 * f42));
                if (this.f34496y == BoneData.Inherit.noScale) {
                    boolean z10 = f24 < 0.0f;
                    Skeleton skeleton4 = this.f34473b;
                    if (z10 != (((skeleton4.f34457n > 0.0f ? 1 : (skeleton4.f34457n == 0.0f ? 0 : -1)) < 0) != ((skeleton4.f34458o > 0.0f ? 1 : (skeleton4.f34458o == 0.0f ? 0 : -1)) < 0))) {
                        fSqrt2 = -fSqrt2;
                    }
                }
                float fB = m4.b.b(f42, f41) + 1.5707964f;
                float fD2 = m4.b.d(fB) * fSqrt2;
                float f43 = m4.b.f(fB) * fSqrt2;
                float f44 = 1.0f / ((f41 * f43) - (fD2 * f42));
                f25 = f43 * f44;
                f26 = fD2 * f44;
                f27 = f42 * f44;
                f28 = f41 * f44;
            }
            float f45 = this.f34490s;
            float f46 = this.f34493v;
            float f47 = (f25 * f45) - (f26 * f46);
            float f48 = this.f34491t;
            float f49 = this.f34494w;
            float f50 = (f25 * f48) - (f26 * f49);
            f10 = (f46 * f28) - (f45 * f27);
            f11 = (f28 * f49) - (f27 * f48);
            f12 = f47;
            f13 = f50;
        }
        this.f34488q = 0.0f;
        float fSqrt3 = (float) Math.sqrt((f12 * f12) + (f10 * f10));
        this.f34486o = fSqrt3;
        if (fSqrt3 > 1.0E-4f) {
            float f51 = (f12 * f11) - (f13 * f10);
            this.f34487p = f51 / fSqrt3;
            this.f34489r = -m4.b.c((f13 * f12) + (f11 * f10), f51);
            this.f34485n = m4.b.c(f10, f12);
            return;
        }
        this.f34486o = 0.0f;
        this.f34487p = (float) Math.sqrt((f13 * f13) + (f11 * f11));
        this.f34489r = 0.0f;
        this.f34485n = 90.0f - m4.b.c(f11, f13);
    }

    public void m(float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        float fC;
        this.f34483l = f10;
        this.f34484m = f11;
        this.f34485n = f12;
        this.f34486o = f13;
        this.f34487p = f14;
        this.f34488q = f15;
        this.f34489r = f16;
        b bVar = this.f34474c;
        if (bVar == null) {
            Skeleton skeleton = this.f34473b;
            float f17 = skeleton.f34457n;
            float f18 = skeleton.f34458o;
            float f19 = (f15 + f12) * 0.017453292f;
            float f20 = (f12 + 90.0f + f16) * 0.017453292f;
            this.f34490s = m4.b.d(f19) * f13 * f17;
            this.f34491t = m4.b.d(f20) * f14 * f17;
            this.f34493v = m4.b.f(f19) * f13 * f18;
            this.f34494w = m4.b.f(f20) * f14 * f18;
            this.f34492u = (f10 * f17) + skeleton.f34455l;
            this.f34495x = (f11 * f18) + skeleton.f34456m;
            return;
        }
        float f21 = bVar.f34490s;
        float f22 = bVar.f34491t;
        float f23 = bVar.f34493v;
        float f24 = bVar.f34494w;
        this.f34492u = (f21 * f10) + (f22 * f11) + bVar.f34492u;
        this.f34495x = (f10 * f23) + (f11 * f24) + bVar.f34495x;
        int i10 = a.f34498a[this.f34496y.ordinal()];
        if (i10 == 1) {
            float f25 = (f12 + f15) * 0.017453292f;
            float f26 = (f12 + 90.0f + f16) * 0.017453292f;
            float fD = m4.b.d(f25) * f13;
            float fD2 = m4.b.d(f26) * f14;
            float f27 = m4.b.f(f25) * f13;
            float f28 = m4.b.f(f26) * f14;
            this.f34490s = (f21 * fD) + (f22 * f27);
            this.f34491t = (f21 * fD2) + (f22 * f28);
            this.f34493v = (fD * f23) + (f27 * f24);
            this.f34494w = (f23 * fD2) + (f24 * f28);
            return;
        }
        if (i10 != 2) {
            float f29 = 0.0f;
            if (i10 == 3) {
                Skeleton skeleton2 = this.f34473b;
                float f30 = 1.0f / skeleton2.f34457n;
                float f31 = 1.0f / skeleton2.f34458o;
                float f32 = f21 * f30;
                float f33 = f23 * f31;
                float f34 = (f32 * f32) + (f33 * f33);
                if (f34 > 1.0E-4f) {
                    float fAbs = Math.abs(((f24 * f32) * f31) - ((f22 * f30) * f33)) / f34;
                    f22 = f33 * fAbs;
                    f24 = f32 * fAbs;
                    fC = m4.b.c(f33, f32);
                    f29 = f32;
                } else {
                    fC = 90.0f - m4.b.c(f24, f22);
                    f33 = 0.0f;
                }
                float f35 = ((f12 + f15) - fC) * 0.017453292f;
                float f36 = (((f12 + f16) - fC) + 90.0f) * 0.017453292f;
                float fD3 = m4.b.d(f35) * f13;
                float fD4 = m4.b.d(f36) * f14;
                float f37 = m4.b.f(f35) * f13;
                float f38 = m4.b.f(f36) * f14;
                this.f34490s = (f29 * fD3) - (f22 * f37);
                this.f34491t = (f29 * fD4) - (f22 * f38);
                this.f34493v = (fD3 * f33) + (f37 * f24);
                this.f34494w = (f33 * fD4) + (f24 * f38);
            } else if (i10 == 4 || i10 == 5) {
                float f39 = f12 * 0.017453292f;
                float fD5 = m4.b.d(f39);
                float f40 = m4.b.f(f39);
                Skeleton skeleton3 = this.f34473b;
                float f41 = ((f21 * fD5) + (f22 * f40)) / skeleton3.f34457n;
                float f42 = ((fD5 * f23) + (f40 * f24)) / skeleton3.f34458o;
                float fSqrt = (float) Math.sqrt((f41 * f41) + (f42 * f42));
                if (fSqrt > 1.0E-5f) {
                    fSqrt = 1.0f / fSqrt;
                }
                float f43 = f41 * fSqrt;
                float f44 = f42 * fSqrt;
                float fSqrt2 = (float) Math.sqrt((f43 * f43) + (f44 * f44));
                if (this.f34496y == BoneData.Inherit.noScale) {
                    boolean z10 = (f21 * f24) - (f22 * f23) < 0.0f;
                    Skeleton skeleton4 = this.f34473b;
                    if (z10 != (((skeleton4.f34457n > 0.0f ? 1 : (skeleton4.f34457n == 0.0f ? 0 : -1)) < 0) != ((skeleton4.f34458o > 0.0f ? 1 : (skeleton4.f34458o == 0.0f ? 0 : -1)) < 0))) {
                        fSqrt2 = -fSqrt2;
                    }
                }
                float fB = m4.b.b(f44, f43) + 1.5707964f;
                float fD6 = m4.b.d(fB) * fSqrt2;
                float f45 = m4.b.f(fB) * fSqrt2;
                float f46 = f15 * 0.017453292f;
                float f47 = (f16 + 90.0f) * 0.017453292f;
                float fD7 = m4.b.d(f46) * f13;
                float fD8 = m4.b.d(f47) * f14;
                float f48 = m4.b.f(f46) * f13;
                float f49 = m4.b.f(f47) * f14;
                this.f34490s = (f43 * fD7) + (fD6 * f48);
                this.f34491t = (f43 * fD8) + (fD6 * f49);
                this.f34493v = (fD7 * f44) + (f48 * f45);
                this.f34494w = (f44 * fD8) + (f45 * f49);
            }
        } else {
            float f50 = (f12 + f15) * 0.017453292f;
            float f51 = (f12 + 90.0f + f16) * 0.017453292f;
            this.f34490s = m4.b.d(f50) * f13;
            this.f34491t = m4.b.d(f51) * f14;
            this.f34493v = m4.b.f(f50) * f13;
            this.f34494w = m4.b.f(f51) * f14;
        }
        float f52 = this.f34490s;
        Skeleton skeleton5 = this.f34473b;
        float f53 = skeleton5.f34457n;
        this.f34490s = f52 * f53;
        this.f34491t *= f53;
        float f54 = this.f34493v;
        float f55 = skeleton5.f34458o;
        this.f34493v = f54 * f55;
        this.f34494w *= f55;
    }

    public String toString() {
        return this.f34472a.f34417b;
    }
}
