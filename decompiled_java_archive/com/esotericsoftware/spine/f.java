package com.esotericsoftware.spine;
/* JADX INFO: loaded from: classes3.dex */
public class f implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f34516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<b> f34517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f34518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f34522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f34523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34524i;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34525a;

        static {
            int[] iArr = new int[BoneData.Inherit.values().length];
            f34525a = iArr;
            try {
                iArr[BoneData.Inherit.onlyTranslation.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34525a[BoneData.Inherit.noRotationOrReflection.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34525a[BoneData.Inherit.noScale.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34525a[BoneData.Inherit.noScaleOrReflection.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public f(g gVar, Skeleton skeleton) {
        this.f34522g = 1.0f;
        if (gVar == null) {
            throw new IllegalArgumentException("data cannot be null.");
        }
        if (skeleton == null) {
            throw new IllegalArgumentException("skeleton cannot be null.");
        }
        this.f34516a = gVar;
        this.f34517b = new com.badlogic.gdx.utils.b<>(gVar.f34526d.f33589b);
        com.badlogic.gdx.utils.b.C0105b<BoneData> it = gVar.f34526d.iterator();
        while (it.hasNext()) {
            this.f34517b.a(skeleton.f34445b.get(it.next().f34416a));
        }
        this.f34518c = skeleton.f34445b.get(gVar.f34527e.f34416a);
        this.f34522g = gVar.f34532j;
        this.f34523h = gVar.f34533k;
        this.f34519d = gVar.f34528f;
        this.f34520e = gVar.f34529g;
        this.f34521f = gVar.f34530h;
    }

    public static void b(b bVar, float f10, float f11, boolean z10, boolean z11, boolean z12, float f12) {
        float fSignum;
        float fSignum2;
        if (bVar == null) {
            throw new IllegalArgumentException("bone cannot be null.");
        }
        b bVar2 = bVar.f34474c;
        float f13 = bVar2.f34490s;
        float f14 = bVar2.f34491t;
        float f15 = bVar2.f34493v;
        float f16 = bVar2.f34494w;
        float fC = (-bVar.f34488q) - bVar.f34485n;
        int[] iArr = a.f34525a;
        int i10 = iArr[bVar.f34496y.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                float fAbs = Math.abs((f16 * f13) - (f14 * f15)) / Math.max(1.0E-4f, (f13 * f13) + (f15 * f15));
                Skeleton skeleton = bVar.f34473b;
                float f17 = skeleton.f34457n;
                float f18 = f13 / f17;
                float f19 = skeleton.f34458o;
                float f20 = f15 / f19;
                f16 = f19 * fAbs * f18;
                fC += m4.b.c(f20, f18);
                f14 = f17 * (-f20) * fAbs;
            }
            float f21 = f10 - bVar2.f34492u;
            float f22 = f11 - bVar2.f34495x;
            float f23 = (f13 * f16) - (f14 * f15);
            if (Math.abs(f23) <= 1.0E-4f) {
                fSignum2 = 0.0f;
                fSignum = 0.0f;
            } else {
                fSignum = (((f16 * f21) - (f14 * f22)) / f23) - bVar.f34483l;
                fSignum2 = (((f22 * f13) - (f21 * f15)) / f23) - bVar.f34484m;
            }
        } else {
            fSignum = (f10 - bVar.f34492u) * Math.signum(bVar.f34473b.f34457n);
            fSignum2 = (f11 - bVar.f34495x) * Math.signum(bVar.f34473b.f34458o);
        }
        float fC2 = fC + m4.b.c(fSignum2, fSignum);
        float f24 = bVar.f34486o;
        if (f24 < 0.0f) {
            fC2 += 180.0f;
        }
        if (fC2 > 180.0f) {
            fC2 -= 360.0f;
        } else if (fC2 < -180.0f) {
            fC2 += 360.0f;
        }
        float f25 = bVar.f34487p;
        if (z10 || z11) {
            int i11 = iArr[bVar.f34496y.ordinal()];
            if (i11 == 3 || i11 == 4) {
                fSignum = f10 - bVar.f34492u;
                fSignum2 = f11 - bVar.f34495x;
            }
            float f26 = bVar.f34472a.f34419d * f24;
            if (f26 > 1.0E-4f) {
                float f27 = (fSignum * fSignum) + (fSignum2 * fSignum2);
                if ((z10 && f27 < f26 * f26) || (z11 && f27 > f26 * f26)) {
                    float fSqrt = (((((float) Math.sqrt(f27)) / f26) - 1.0f) * f12) + 1.0f;
                    f24 *= fSqrt;
                    if (z12) {
                        f25 *= fSqrt;
                    }
                }
            }
        }
        bVar.m(bVar.f34483l, bVar.f34484m, bVar.f34485n + (fC2 * f12), f24, f25, bVar.f34488q, bVar.f34489r);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0336  */
    /* JADX WARN: Code duplicated, block: B:103:0x0339  */
    /* JADX WARN: Code duplicated, block: B:105:0x033d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0181  */
    /* JADX WARN: Code duplicated, block: B:53:0x0195  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01af  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:66:0x0225  */
    /* JADX WARN: Code duplicated, block: B:68:0x022f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0245  */
    /* JADX WARN: Code duplicated, block: B:75:0x024e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0269  */
    /* JADX WARN: Code duplicated, block: B:79:0x027c  */
    /* JADX WARN: Code duplicated, block: B:89:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:93:0x02df  */
    /* JADX WARN: Code duplicated, block: B:96:0x0308  */
    /* JADX WARN: Code duplicated, block: B:97:0x030b  */
    /* JADX WARN: Code duplicated, block: B:99:0x030f  */
    public static void c(b bVar, b bVar2, float f10, float f11, int i10, boolean z10, boolean z11, float f12, float f13) {
        float f14;
        int i11;
        int i12;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        float fB;
        float f28;
        float f29;
        float f30;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        float f36;
        float f37;
        float f38;
        float f39;
        float f40;
        float f41;
        float fB2;
        float f42;
        float f43;
        float fSqrt;
        float f44;
        float f45;
        float f46;
        float f47;
        float f48;
        float f49;
        float f50;
        float f51;
        float fSqrt2;
        if (bVar == null) {
            throw new IllegalArgumentException("parent cannot be null.");
        }
        if (bVar2 == null) {
            throw new IllegalArgumentException("child cannot be null.");
        }
        BoneData.Inherit inherit = bVar.f34496y;
        BoneData.Inherit inherit2 = BoneData.Inherit.normal;
        if (inherit == inherit2 && bVar2.f34496y == inherit2) {
            float f52 = bVar.f34483l;
            float f53 = bVar.f34484m;
            float f54 = bVar.f34486o;
            float f55 = bVar.f34487p;
            float f56 = bVar2.f34486o;
            int i13 = 180;
            if (f54 < 0.0f) {
                f14 = -f54;
                i11 = -1;
                i12 = 180;
            } else {
                f14 = f54;
                i11 = 1;
                i12 = 0;
            }
            if (f55 < 0.0f) {
                f15 = -f55;
                i11 = -i11;
            } else {
                f15 = f55;
            }
            if (f56 < 0.0f) {
                f56 = -f56;
            } else {
                i13 = 0;
            }
            float fB3 = 0.0f;
            float f57 = bVar2.f34483l;
            float f58 = bVar.f34490s;
            float f59 = bVar.f34491t;
            float f60 = bVar.f34493v;
            float f61 = bVar.f34494w;
            boolean z12 = Math.abs(f14 - f15) <= 1.0E-4f;
            if (!z12 || z10) {
                f16 = (f58 * f57) + bVar.f34492u;
                f17 = bVar.f34495x + (f60 * f57);
                f18 = 0.0f;
            } else {
                float f62 = bVar2.f34484m;
                f16 = (f58 * f57) + (f59 * f62) + bVar.f34492u;
                f18 = f62;
                f17 = (f60 * f57) + (f61 * f62) + bVar.f34495x;
            }
            b bVar3 = bVar.f34474c;
            float f63 = bVar3.f34490s;
            float f64 = bVar3.f34491t;
            float f65 = bVar3.f34493v;
            float f66 = bVar3.f34494w;
            float f67 = (f63 * f66) - (f64 * f65);
            float f68 = f16 - bVar3.f34492u;
            float f69 = f17 - bVar3.f34495x;
            float f70 = Math.abs(f67) <= 1.0E-4f ? 0.0f : 1.0f / f67;
            float f71 = (((f68 * f66) - (f69 * f64)) * f70) - f52;
            float f72 = (((f69 * f63) - (f68 * f65)) * f70) - f53;
            float fSqrt3 = (float) Math.sqrt((f71 * f71) + (f72 * f72));
            float f73 = bVar2.f34472a.f34419d * f56;
            if (fSqrt3 < 1.0E-4f) {
                b(bVar, f10, f11, false, z10, false, f13);
                bVar2.m(f57, f18, 0.0f, bVar2.f34486o, bVar2.f34487p, bVar2.f34488q, bVar2.f34489r);
                return;
            }
            float f74 = f18;
            float f75 = f10 - bVar3.f34492u;
            float f76 = f11 - bVar3.f34495x;
            float f77 = (((f66 * f75) - (f64 * f76)) * f70) - f52;
            float f78 = (((f76 * f63) - (f75 * f65)) * f70) - f53;
            float f79 = (f77 * f77) + (f78 * f78);
            if (f12 != 0.0f) {
                float f80 = (f56 + 1.0f) * f14 * 0.5f * f12;
                f19 = f73;
                f20 = f78;
                float fSqrt4 = (float) Math.sqrt(f79);
                float f81 = ((fSqrt4 - fSqrt3) - (f19 * f14)) + f80;
                if (f81 > 0.0f) {
                    float fMin = Math.min(1.0f, f81 / (f80 * 2.0f)) - 1.0f;
                    float f82 = (f81 - (f80 * (1.0f - (fMin * fMin)))) / fSqrt4;
                    f77 -= f82 * f77;
                    f22 = f20 - (f82 * f20);
                    f21 = (f77 * f77) + (f22 * f22);
                }
                f23 = f77;
                f24 = 3.1415927f;
                if (z12) {
                    f49 = f14 * f19;
                    f50 = ((f21 - (fSqrt3 * fSqrt3)) - (f49 * f49)) / ((fSqrt3 * 2.0f) * f49);
                    if (f50 < -1.0f) {
                        fB3 = i10 * 3.1415927f;
                        f51 = -1.0f;
                    } else if (f50 > 1.0f) {
                        if (z10) {
                            fSqrt2 = (((((float) Math.sqrt(f21)) / (fSqrt3 + f49)) - 1.0f) * f13) + 1.0f;
                            f54 *= fSqrt2;
                            if (z11) {
                                f55 *= fSqrt2;
                            }
                        }
                        f51 = 1.0f;
                    } else {
                        fB3 = ((float) Math.acos(f50)) * i10;
                        f51 = f50;
                        f54 = f54;
                    }
                    float f83 = fSqrt3 + (f51 * f49);
                    float f84 = f49 * m4.b.f(fB3);
                    fB2 = m4.b.b((f22 * f83) - (f23 * f84), (f23 * f83) + (f22 * f84));
                } else {
                    f52 = f52;
                    f25 = f14 * f19;
                    float f85 = f19 * f15;
                    f26 = f25 * f25;
                    f27 = f85 * f85;
                    fB = m4.b.b(f22, f23);
                    f28 = (((f27 * fSqrt3) * fSqrt3) + (f26 * f21)) - (f26 * f27);
                    f29 = (-2.0f) * f27 * fSqrt3;
                    f30 = f27 - f26;
                    f31 = (f29 * f29) - ((4.0f * f30) * f28);
                    f32 = f21;
                    if (f31 >= 0.0f) {
                        fSqrt = (float) Math.sqrt(f31);
                        if (f29 < 0.0f) {
                            fSqrt = -fSqrt;
                        }
                        float f86 = (-(f29 + fSqrt)) * 0.5f;
                        f44 = f86 / f30;
                        f45 = f28 / f86;
                        if (Math.abs(f44) >= Math.abs(f45)) {
                            f44 = f45;
                        }
                        f46 = f32 - (f44 * f44);
                        if (f46 >= 0.0f) {
                            float fSqrt5 = ((float) Math.sqrt(f46)) * i10;
                            float fB4 = fB - m4.b.b(fSqrt5, f44);
                            fB3 = m4.b.b(fSqrt5 / f15, (f44 - fSqrt3) / f14);
                            fB2 = fB4;
                        } else {
                            f33 = fSqrt3 - f25;
                            f34 = f33 * f33;
                            f35 = fSqrt3 + f25;
                            f36 = f35 * f35;
                            f37 = ((-f25) * fSqrt3) / (f26 - f27);
                            if (f37 >= -1.0f || f37 > 1.0f) {
                                f38 = f33;
                                f39 = f34;
                                f40 = 0.0f;
                                f41 = 0.0f;
                            } else {
                                float fAcos = (float) Math.acos(f37);
                                float fD = (f25 * m4.b.d(fAcos)) + fSqrt3;
                                float f87 = f85 * m4.b.f(fAcos);
                                float f88 = (fD * fD) + (f87 * f87);
                                if (f88 < f34) {
                                    f24 = fAcos;
                                    f43 = f88;
                                    f42 = fD;
                                    f41 = f87;
                                } else {
                                    f42 = f33;
                                    f43 = f34;
                                    f41 = 0.0f;
                                }
                                if (f88 > f36) {
                                    f36 = f88;
                                    f35 = fD;
                                    f39 = f43;
                                    fB3 = f87;
                                    f40 = fAcos;
                                    f38 = f42;
                                } else {
                                    f38 = f42;
                                    f39 = f43;
                                    f40 = 0.0f;
                                }
                            }
                            if (f32 <= (f39 + f36) * 0.5f) {
                                float f89 = i10;
                                fB2 = fB - m4.b.b(f41 * f89, f38);
                                fB3 = f24 * f89;
                            } else {
                                float f90 = i10;
                                float fB5 = fB - m4.b.b(fB3 * f90, f35);
                                fB3 = f40 * f90;
                                fB2 = fB5;
                            }
                        }
                    } else {
                        f33 = fSqrt3 - f25;
                        f34 = f33 * f33;
                        f35 = fSqrt3 + f25;
                        f36 = f35 * f35;
                        f37 = ((-f25) * fSqrt3) / (f26 - f27);
                        if (f37 >= -1.0f) {
                            f38 = f33;
                            f39 = f34;
                            f40 = 0.0f;
                            f41 = 0.0f;
                        } else {
                            f38 = f33;
                            f39 = f34;
                            f40 = 0.0f;
                            f41 = 0.0f;
                        }
                        if (f32 <= (f39 + f36) * 0.5f) {
                            float f810 = i10;
                            fB2 = fB - m4.b.b(f41 * f810, f38);
                            fB3 = f24 * f810;
                        } else {
                            float f91 = i10;
                            float fB6 = fB - m4.b.b(fB3 * f91, f35);
                            fB3 = f40 * f91;
                            fB2 = fB6;
                        }
                    }
                    f54 = f54;
                }
                float f92 = i11;
                float fB7 = m4.b.b(f74, f57) * f92;
                float f93 = bVar.f34485n;
                f47 = (((fB2 - fB7) * 57.295776f) + i12) - f93;
                if (f47 > 180.0f) {
                    f47 -= 360.0f;
                } else if (f47 < -180.0f) {
                    f47 += 360.0f;
                }
                bVar.m(f52, f53, f93 + (f47 * f13), f54, f55, 0.0f, 0.0f);
                float f94 = bVar2.f34485n;
                float f95 = bVar2.f34488q;
                f48 = (((((fB3 + fB7) * 57.295776f) - f95) * f92) + i13) - f94;
                if (f48 > 180.0f) {
                    f48 -= 360.0f;
                } else if (f48 < -180.0f) {
                    f48 += 360.0f;
                }
                bVar2.m(f57, f74, f94 + (f48 * f13), bVar2.f34486o, bVar2.f34487p, f95, bVar2.f34489r);
            }
            f19 = f73;
            f20 = f78;
            f21 = f79;
            f22 = f20;
            f23 = f77;
            f24 = 3.1415927f;
            if (z12) {
                f49 = f14 * f19;
                f50 = ((f21 - (fSqrt3 * fSqrt3)) - (f49 * f49)) / ((fSqrt3 * 2.0f) * f49);
                if (f50 < -1.0f) {
                    fB3 = i10 * 3.1415927f;
                    f51 = -1.0f;
                } else if (f50 > 1.0f) {
                    if (z10) {
                        fSqrt2 = (((((float) Math.sqrt(f21)) / (fSqrt3 + f49)) - 1.0f) * f13) + 1.0f;
                        f54 *= fSqrt2;
                        if (z11) {
                            f55 *= fSqrt2;
                        }
                    }
                    f51 = 1.0f;
                } else {
                    fB3 = ((float) Math.acos(f50)) * i10;
                    f51 = f50;
                    f54 = f54;
                }
                float f811 = fSqrt3 + (f51 * f49);
                float f812 = f49 * m4.b.f(fB3);
                fB2 = m4.b.b((f22 * f811) - (f23 * f812), (f23 * f811) + (f22 * f812));
            } else {
                f52 = f52;
                f25 = f14 * f19;
                float f813 = f19 * f15;
                f26 = f25 * f25;
                f27 = f813 * f813;
                fB = m4.b.b(f22, f23);
                f28 = (((f27 * fSqrt3) * fSqrt3) + (f26 * f21)) - (f26 * f27);
                f29 = (-2.0f) * f27 * fSqrt3;
                f30 = f27 - f26;
                f31 = (f29 * f29) - ((4.0f * f30) * f28);
                f32 = f21;
                if (f31 >= 0.0f) {
                    fSqrt = (float) Math.sqrt(f31);
                    if (f29 < 0.0f) {
                        fSqrt = -fSqrt;
                    }
                    float f814 = (-(f29 + fSqrt)) * 0.5f;
                    f44 = f814 / f30;
                    f45 = f28 / f814;
                    if (Math.abs(f44) >= Math.abs(f45)) {
                        f44 = f45;
                    }
                    f46 = f32 - (f44 * f44);
                    if (f46 >= 0.0f) {
                        float fSqrt6 = ((float) Math.sqrt(f46)) * i10;
                        float fB8 = fB - m4.b.b(fSqrt6, f44);
                        fB3 = m4.b.b(fSqrt6 / f15, (f44 - fSqrt3) / f14);
                        fB2 = fB8;
                    } else {
                        f33 = fSqrt3 - f25;
                        f34 = f33 * f33;
                        f35 = fSqrt3 + f25;
                        f36 = f35 * f35;
                        f37 = ((-f25) * fSqrt3) / (f26 - f27);
                        if (f37 >= -1.0f) {
                            f38 = f33;
                            f39 = f34;
                            f40 = 0.0f;
                            f41 = 0.0f;
                        } else {
                            f38 = f33;
                            f39 = f34;
                            f40 = 0.0f;
                            f41 = 0.0f;
                        }
                        if (f32 <= (f39 + f36) * 0.5f) {
                            float f815 = i10;
                            fB2 = fB - m4.b.b(f41 * f815, f38);
                            fB3 = f24 * f815;
                        } else {
                            float f96 = i10;
                            float fB9 = fB - m4.b.b(fB3 * f96, f35);
                            fB3 = f40 * f96;
                            fB2 = fB9;
                        }
                    }
                } else {
                    f33 = fSqrt3 - f25;
                    f34 = f33 * f33;
                    f35 = fSqrt3 + f25;
                    f36 = f35 * f35;
                    f37 = ((-f25) * fSqrt3) / (f26 - f27);
                    if (f37 >= -1.0f) {
                        f38 = f33;
                        f39 = f34;
                        f40 = 0.0f;
                        f41 = 0.0f;
                    } else {
                        f38 = f33;
                        f39 = f34;
                        f40 = 0.0f;
                        f41 = 0.0f;
                    }
                    if (f32 <= (f39 + f36) * 0.5f) {
                        float f816 = i10;
                        fB2 = fB - m4.b.b(f41 * f816, f38);
                        fB3 = f24 * f816;
                    } else {
                        float f97 = i10;
                        float fB10 = fB - m4.b.b(fB3 * f97, f35);
                        fB3 = f40 * f97;
                        fB2 = fB10;
                    }
                }
                f54 = f54;
            }
            float f98 = i11;
            float fB11 = m4.b.b(f74, f57) * f98;
            float f99 = bVar.f34485n;
            f47 = (((fB2 - fB11) * 57.295776f) + i12) - f99;
            if (f47 > 180.0f) {
                f47 -= 360.0f;
            } else if (f47 < -180.0f) {
                f47 += 360.0f;
            }
            bVar.m(f52, f53, f99 + (f47 * f13), f54, f55, 0.0f, 0.0f);
            float f910 = bVar2.f34485n;
            float f911 = bVar2.f34488q;
            f48 = (((((fB3 + fB11) * 57.295776f) - f911) * f98) + i13) - f910;
            if (f48 > 180.0f) {
                f48 -= 360.0f;
            } else if (f48 < -180.0f) {
                f48 += 360.0f;
            }
            bVar2.m(f57, f74, f910 + (f48 * f13), bVar2.f34486o, bVar2.f34487p, f911, bVar2.f34489r);
        }
    }

    @Override // com.esotericsoftware.spine.t
    public void a(Skeleton.Physics physics) {
        float f10 = this.f34522g;
        if (f10 == 0.0f) {
            return;
        }
        b bVar = this.f34518c;
        com.badlogic.gdx.utils.b<b> bVar2 = this.f34517b;
        b[] bVarArr = bVar2.f33588a;
        int i10 = bVar2.f33589b;
        if (i10 == 1) {
            b(bVarArr[0], bVar.f34492u, bVar.f34495x, this.f34520e, this.f34521f, this.f34516a.f34531i, f10);
        } else {
            if (i10 != 2) {
                return;
            }
            c(bVarArr[0], bVarArr[1], bVar.f34492u, bVar.f34495x, this.f34519d, this.f34521f, this.f34516a.f34531i, this.f34523h, f10);
        }
    }

    public String toString() {
        return this.f34516a.f34499a;
    }
}
