package com.esotericsoftware.spine;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class h implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathConstraintData f34534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<b> f34535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f34536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f34537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f34539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f34540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f34541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.badlogic.gdx.utils.o f34543j = new com.badlogic.gdx.utils.o();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.badlogic.gdx.utils.o f34544k = new com.badlogic.gdx.utils.o();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.badlogic.gdx.utils.o f34545l = new com.badlogic.gdx.utils.o();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.badlogic.gdx.utils.o f34546m = new com.badlogic.gdx.utils.o();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.badlogic.gdx.utils.o f34547n = new com.badlogic.gdx.utils.o();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f34548o = new float[10];

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34549a;

        static {
            int[] iArr = new int[PathConstraintData.SpacingMode.values().length];
            f34549a = iArr;
            try {
                iArr[PathConstraintData.SpacingMode.percent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34549a[PathConstraintData.SpacingMode.proportional.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public h(PathConstraintData pathConstraintData, Skeleton skeleton) {
        if (pathConstraintData == null) {
            throw new IllegalArgumentException("data cannot be null.");
        }
        if (skeleton == null) {
            throw new IllegalArgumentException("skeleton cannot be null.");
        }
        this.f34534a = pathConstraintData;
        this.f34535b = new com.badlogic.gdx.utils.b<>(pathConstraintData.f34432d.f33589b);
        com.badlogic.gdx.utils.b.C0105b<BoneData> it = pathConstraintData.f34432d.iterator();
        while (it.hasNext()) {
            this.f34535b.a(skeleton.f34445b.get(it.next().f34416a));
        }
        this.f34536c = skeleton.f34446c.get(pathConstraintData.f34433e.f34657a);
        this.f34537d = pathConstraintData.f34438j;
        this.f34538e = pathConstraintData.f34439k;
        this.f34539f = pathConstraintData.f34440l;
        this.f34540g = pathConstraintData.f34441m;
        this.f34541h = pathConstraintData.f34442n;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:103:0x0200  */
    /* JADX WARN: Code duplicated, block: B:104:0x0205  */
    /* JADX WARN: Code duplicated, block: B:107:0x0211  */
    /* JADX WARN: Code duplicated, block: B:108:0x023c  */
    /* JADX WARN: Code duplicated, block: B:111:0x024c  */
    /* JADX WARN: Code duplicated, block: B:112:0x024f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0256  */
    /* JADX WARN: Code duplicated, block: B:117:0x0285  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:96:0x01df  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e7  */
    @Override // com.esotericsoftware.spine.t
    public void a(Skeleton.Physics physics) {
        float f10;
        char c10;
        boolean z10;
        int i10;
        float f11;
        int i11;
        b bVar;
        int i12;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float fB;
        float fB2;
        float f18;
        float f19;
        float f20;
        l4.b bVar2 = this.f34536c.f34653e;
        if (bVar2 instanceof l4.h) {
            float f21 = this.f34539f;
            float f22 = this.f34540g;
            float f23 = this.f34541h;
            if (f21 == 0.0f && f22 == 0.0f && f23 == 0.0f) {
                return;
            }
            PathConstraintData pathConstraintData = this.f34534a;
            PathConstraintData.RotateMode rotateMode = pathConstraintData.f34436h;
            boolean z11 = rotateMode == PathConstraintData.RotateMode.tangent;
            boolean z12 = rotateMode == PathConstraintData.RotateMode.chainScale;
            com.badlogic.gdx.utils.b<b> bVar3 = this.f34535b;
            int i13 = bVar3.f33589b;
            int i14 = z11 ? i13 : i13 + 1;
            b[] bVarArr = bVar3.f33588a;
            float[] fArrL = this.f34543j.l(i14);
            float[] fArrL2 = z12 ? this.f34547n.l(i13) : null;
            float f24 = this.f34538e;
            int i15 = a.f34549a[pathConstraintData.f34435g.ordinal()];
            if (i15 != 1) {
                if (i15 != 2) {
                    int i16 = i14 - 1;
                    boolean z13 = pathConstraintData.f34435g == PathConstraintData.SpacingMode.length;
                    int i17 = 0;
                    while (i17 < i16) {
                        int i18 = i17;
                        b bVar4 = bVarArr[i17];
                        float f25 = f21;
                        float f26 = bVar4.f34472a.f34419d;
                        if (f26 < 1.0E-5f) {
                            if (z12) {
                                fArrL2[i18] = 0.0f;
                            }
                            i17 = i18 + 1;
                            fArrL[i17] = f24;
                        } else {
                            float f27 = bVar4.f34490s * f26;
                            float f28 = bVar4.f34493v * f26;
                            float fSqrt = (float) Math.sqrt((f27 * f27) + (f28 * f28));
                            if (z12) {
                                fArrL2[i18] = fSqrt;
                            }
                            int i19 = i18 + 1;
                            fArrL[i19] = ((z13 ? f26 + f24 : f24) * fSqrt) / f26;
                            i17 = i19;
                        }
                        f21 = f25;
                    }
                    f10 = f21;
                } else {
                    f10 = f21;
                    int i20 = i14 - 1;
                    float f29 = 0.0f;
                    int i21 = 0;
                    while (i21 < i20) {
                        int i22 = i20;
                        b bVar5 = bVarArr[i21];
                        int i23 = i21;
                        float f30 = bVar5.f34472a.f34419d;
                        if (f30 < 1.0E-5f) {
                            if (z12) {
                                fArrL2[i23] = 0.0f;
                            }
                            i21 = i23 + 1;
                            fArrL[i21] = f24;
                        } else {
                            float f31 = bVar5.f34490s * f30;
                            float f32 = bVar5.f34493v * f30;
                            float fSqrt2 = (float) Math.sqrt((f31 * f31) + (f32 * f32));
                            if (z12) {
                                fArrL2[i23] = fSqrt2;
                            }
                            i21 = i23 + 1;
                            fArrL[i21] = fSqrt2;
                            f29 += fSqrt2;
                        }
                        i20 = i22;
                    }
                    if (f29 > 0.0f) {
                        float f33 = (i14 / f29) * f24;
                        for (int i24 = 1; i24 < i14; i24++) {
                            fArrL[i24] = fArrL[i24] * f33;
                        }
                    }
                }
                c10 = 1;
            } else {
                f10 = f21;
                if (z12) {
                    int i25 = i14 - 1;
                    int i26 = 0;
                    while (i26 < i25) {
                        b bVar6 = bVarArr[i26];
                        int i27 = i25;
                        float f34 = bVar6.f34472a.f34419d;
                        float f35 = bVar6.f34490s * f34;
                        float f36 = bVar6.f34493v * f34;
                        float f37 = (f35 * f35) + (f36 * f36);
                        int i28 = i26;
                        fArrL2[i28] = (float) Math.sqrt(f37);
                        i26 = i28 + 1;
                        i25 = i27;
                    }
                }
                c10 = 1;
                Arrays.fill(fArrL, 1, i14, f24);
            }
            float[] fArrE = e((l4.h) bVar2, i14, z11);
            float f38 = fArrE[0];
            float f39 = fArrE[c10];
            float f40 = pathConstraintData.f34437i;
            if (f40 == 0.0f) {
                z10 = pathConstraintData.f34436h == PathConstraintData.RotateMode.chain;
                i10 = 3;
                f11 = f38;
                i11 = 0;
                while (i11 < i13) {
                    bVar = bVarArr[i11];
                    i12 = i10;
                    float f41 = bVar.f34492u;
                    bVar.f34492u = f41 + ((f11 - f41) * f22);
                    float f42 = bVar.f34495x;
                    bVar.f34495x = f42 + ((f39 - f42) * f23);
                    f12 = fArrE[i12];
                    f13 = fArrE[i12 + 1];
                    f14 = f12 - f11;
                    f15 = f13 - f39;
                    if (z12) {
                        f20 = fArrL2[i11];
                        if (f20 >= 1.0E-5f) {
                            float fSqrt3 = (((((float) Math.sqrt((f14 * f14) + (f15 * f15))) / f20) - 1.0f) * f10) + 1.0f;
                            bVar.f34490s *= fSqrt3;
                            bVar.f34493v *= fSqrt3;
                        }
                    }
                    if (f21 > 0.0f) {
                        f16 = bVar.f34490s;
                        float f43 = bVar.f34491t;
                        f17 = bVar.f34493v;
                        float f44 = bVar.f34494w;
                        if (z11) {
                            fB = fArrE[i12 - 1];
                        } else if (fArrL[i11 + 1] < 1.0E-5f) {
                            fB = fArrE[i12 + 2];
                        } else {
                            fB = m4.b.b(f15, f14);
                        }
                        fB2 = fB - m4.b.b(f17, f16);
                        if (z10) {
                            float fD = m4.b.d(fB2);
                            float f45 = m4.b.f(fB2);
                            f18 = f16;
                            float f46 = bVar.f34472a.f34419d;
                            f13 += ((f46 * ((f45 * f18) + (fD * f17))) - f15) * f10;
                            f19 = f12 + (((((fD * f18) - (f45 * f17)) * f46) - f14) * f10);
                        } else {
                            f18 = f16;
                            fB2 += f40;
                            f19 = f12;
                        }
                        if (fB2 > 3.1415927f) {
                            fB2 -= 6.2831855f;
                        } else if (fB2 < -3.1415927f) {
                            fB2 += 6.2831855f;
                        }
                        float f47 = fB2 * f10;
                        float fD2 = m4.b.d(f47);
                        float f48 = m4.b.f(f47);
                        bVar.f34490s = (fD2 * f18) - (f48 * f17);
                        bVar.f34491t = (fD2 * f43) - (f48 * f44);
                        bVar.f34493v = (f48 * f18) + (f17 * fD2);
                        bVar.f34494w = (f48 * f43) + (fD2 * f44);
                        f11 = f19;
                    } else {
                        f11 = f12;
                    }
                    f39 = f13;
                    bVar.l();
                    i11++;
                    i10 = i12 + 3;
                    f22 = f22;
                    fArrE = fArrE;
                }
            }
            b bVar7 = this.f34536c.f34650b;
            f40 *= (bVar7.f34490s * bVar7.f34494w) - (bVar7.f34491t * bVar7.f34493v) > 0.0f ? 0.017453292f : -0.017453292f;
            i10 = 3;
            f11 = f38;
            i11 = 0;
            while (i11 < i13) {
                bVar = bVarArr[i11];
                i12 = i10;
                float f49 = bVar.f34492u;
                bVar.f34492u = f49 + ((f11 - f49) * f22);
                float f410 = bVar.f34495x;
                bVar.f34495x = f410 + ((f39 - f410) * f23);
                f12 = fArrE[i12];
                f13 = fArrE[i12 + 1];
                f14 = f12 - f11;
                f15 = f13 - f39;
                if (z12) {
                    f20 = fArrL2[i11];
                    if (f20 >= 1.0E-5f) {
                        float fSqrt4 = (((((float) Math.sqrt((f14 * f14) + (f15 * f15))) / f20) - 1.0f) * f10) + 1.0f;
                        bVar.f34490s *= fSqrt4;
                        bVar.f34493v *= fSqrt4;
                    }
                }
                if (f21 > 0.0f) {
                    f16 = bVar.f34490s;
                    float f411 = bVar.f34491t;
                    f17 = bVar.f34493v;
                    float f412 = bVar.f34494w;
                    if (z11) {
                        fB = fArrE[i12 - 1];
                    } else if (fArrL[i11 + 1] < 1.0E-5f) {
                        fB = fArrE[i12 + 2];
                    } else {
                        fB = m4.b.b(f15, f14);
                    }
                    fB2 = fB - m4.b.b(f17, f16);
                    if (z10) {
                        float fD3 = m4.b.d(fB2);
                        float f413 = m4.b.f(fB2);
                        f18 = f16;
                        float f414 = bVar.f34472a.f34419d;
                        f13 += ((f414 * ((f413 * f18) + (fD3 * f17))) - f15) * f10;
                        f19 = f12 + (((((fD3 * f18) - (f413 * f17)) * f414) - f14) * f10);
                    } else {
                        f18 = f16;
                        fB2 += f40;
                        f19 = f12;
                    }
                    if (fB2 > 3.1415927f) {
                        fB2 -= 6.2831855f;
                    } else if (fB2 < -3.1415927f) {
                        fB2 += 6.2831855f;
                    }
                    float f415 = fB2 * f10;
                    float fD4 = m4.b.d(f415);
                    float f416 = m4.b.f(f415);
                    bVar.f34490s = (fD4 * f18) - (f416 * f17);
                    bVar.f34491t = (fD4 * f411) - (f416 * f412);
                    bVar.f34493v = (f416 * f18) + (f17 * fD4);
                    bVar.f34494w = (f416 * f411) + (fD4 * f412);
                    f11 = f19;
                } else {
                    f11 = f12;
                }
                f39 = f13;
                bVar.l();
                i11++;
                i10 = i12 + 3;
                f22 = f22;
                fArrE = fArrE;
            }
        }
    }

    public final void b(float f10, float[] fArr, int i10, float[] fArr2, int i11) {
        float f11 = fArr[i10 + 2];
        float f12 = fArr[i10 + 3];
        float fB = m4.b.b(f12 - fArr[i10 + 1], f11 - fArr[i10]);
        fArr2[i11] = f11 + (m4.b.d(fB) * f10);
        fArr2[i11 + 1] = f12 + (f10 * m4.b.f(fB));
        fArr2[i11 + 2] = fB;
    }

    public final void c(float f10, float[] fArr, int i10, float[] fArr2, int i11) {
        float f11 = fArr[i10];
        float f12 = fArr[i10 + 1];
        float fB = m4.b.b(fArr[i10 + 3] - f12, fArr[i10 + 2] - f11);
        fArr2[i11] = f11 + (m4.b.d(fB) * f10);
        fArr2[i11 + 1] = f12 + (f10 * m4.b.f(fB));
        fArr2[i11 + 2] = fB;
    }

    public final void d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float[] fArr, int i10, boolean z10) {
        if (f10 < 1.0E-5f || Float.isNaN(f10)) {
            fArr[i10] = f11;
            fArr[i10 + 1] = f12;
            fArr[i10 + 2] = m4.b.b(f14 - f12, f13 - f11);
            return;
        }
        float f19 = f10 * f10;
        float f20 = f19 * f10;
        float f21 = 1.0f - f10;
        float f22 = f21 * f21;
        float f23 = f22 * f21;
        float f24 = f21 * f10;
        float f25 = 3.0f * f24;
        float f26 = f21 * f25;
        float f27 = f25 * f10;
        float f28 = (f11 * f23) + (f13 * f26) + (f15 * f27) + (f17 * f20);
        float f29 = (f23 * f12) + (f26 * f14) + (f27 * f16) + (f20 * f18);
        fArr[i10] = f28;
        fArr[i10 + 1] = f29;
        if (z10) {
            if (f10 < 0.001f) {
                fArr[i10 + 2] = m4.b.b(f14 - f12, f13 - f11);
            } else {
                fArr[i10 + 2] = m4.b.b(f29 - (((f12 * f22) + ((f14 * f24) * 2.0f)) + (f16 * f19)), f28 - (((f11 * f22) + ((f13 * f24) * 2.0f)) + (f15 * f19)));
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public float[] e(l4.h r44, int r45, boolean r46) {
        /*
            Method dump skipped, instruction units count: 1176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.esotericsoftware.spine.h.e(l4.h, int, boolean):float[]");
    }

    public String toString() {
        return this.f34534a.f34499a;
    }
}
