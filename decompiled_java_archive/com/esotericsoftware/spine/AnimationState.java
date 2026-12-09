package com.esotericsoftware.spine;

import com.badlogic.gdx.utils.a0;
import com.badlogic.gdx.utils.f0;
import com.badlogic.gdx.utils.n0;
/* JADX INFO: loaded from: classes3.dex */
public class AnimationState {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Animation f34374k = new Animation("<empty>", new com.badlogic.gdx.utils.b(0), 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.esotericsoftware.spine.a f34375a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34381g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34383i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<e> f34376b = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> f34377c = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n0<c> f34378d = new n0<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f34379e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0<String> f34380f = new a0<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f34382h = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0<e> f34384j = new a();

    public enum EventType {
        start,
        interrupt,
        end,
        dispose,
        complete,
        event
    }

    public class a extends f0 {
        public a() {
        }

        @Override // com.badlogic.gdx.utils.f0
        public Object newObject() {
            return new e();
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34386a;

        static {
            int[] iArr = new int[Animation.MixBlend.values().length];
            f34386a = iArr;
            try {
                iArr[Animation.MixBlend.setup.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34386a[Animation.MixBlend.first.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface c {
        void a(e eVar);

        void b(e eVar);

        void c(e eVar, com.esotericsoftware.spine.d dVar);

        void d(e eVar);

        void e(e eVar);

        void f(e eVar);
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b f34387a = new com.badlogic.gdx.utils.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f34388b;

        public d() {
        }

        public void a() {
            this.f34387a.clear();
        }

        public void b(e eVar) {
            this.f34387a.a(EventType.complete);
            this.f34387a.a(eVar);
        }

        public void c(e eVar) {
            this.f34387a.a(EventType.dispose);
            this.f34387a.a(eVar);
        }

        public void d() {
            if (this.f34388b) {
                return;
            }
            this.f34388b = true;
            n0<c> n0Var = AnimationState.this.f34378d;
            int i10 = 0;
            while (true) {
                com.badlogic.gdx.utils.b bVar = this.f34387a;
                if (i10 >= bVar.f33589b) {
                    a();
                    this.f34388b = false;
                    return;
                }
                EventType eventType = (EventType) bVar.get(i10);
                int i11 = i10 + 1;
                e eVar = (e) this.f34387a.get(i11);
                int i12 = n0Var.f33589b;
                c[] cVarArrI = n0Var.I();
                int iOrdinal = eventType.ordinal();
                if (iOrdinal == 0) {
                    c cVar = eVar.f34395f;
                    if (cVar != null) {
                        cVar.f(eVar);
                    }
                    for (int i13 = 0; i13 < i12; i13++) {
                        cVarArrI[i13].f(eVar);
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        c cVar2 = eVar.f34395f;
                        if (cVar2 != null) {
                            cVar2.a(eVar);
                        }
                        for (int i14 = 0; i14 < i12; i14++) {
                            cVarArrI[i14].a(eVar);
                        }
                    } else if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            c cVar3 = eVar.f34395f;
                            if (cVar3 != null) {
                                cVar3.d(eVar);
                            }
                            for (int i15 = 0; i15 < i12; i15++) {
                                cVarArrI[i15].d(eVar);
                            }
                        } else if (iOrdinal == 5) {
                            com.esotericsoftware.spine.d dVar = (com.esotericsoftware.spine.d) this.f34387a.get(i10 + 2);
                            c cVar4 = eVar.f34395f;
                            if (cVar4 != null) {
                                cVar4.c(eVar, dVar);
                            }
                            for (int i16 = 0; i16 < i12; i16++) {
                                cVarArrI[i16].c(eVar, dVar);
                            }
                            i10 = i11;
                        }
                    }
                    c cVar5 = eVar.f34395f;
                    if (cVar5 != null) {
                        cVar5.b(eVar);
                    }
                    for (int i17 = 0; i17 < i12; i17++) {
                        cVarArrI[i17].b(eVar);
                    }
                    AnimationState.this.f34384j.free(eVar);
                } else {
                    c cVar6 = eVar.f34395f;
                    if (cVar6 != null) {
                        cVar6.e(eVar);
                    }
                    for (int i18 = 0; i18 < i12; i18++) {
                        cVarArrI[i18].e(eVar);
                    }
                }
                n0Var.J();
                i10 += 2;
            }
        }

        public void e(e eVar) {
            this.f34387a.a(EventType.end);
            this.f34387a.a(eVar);
            AnimationState.this.f34381g = true;
        }

        public void f(e eVar, com.esotericsoftware.spine.d dVar) {
            this.f34387a.a(EventType.event);
            this.f34387a.a(eVar);
            this.f34387a.a(dVar);
        }

        public void g(e eVar) {
            this.f34387a.a(EventType.interrupt);
            this.f34387a.a(eVar);
        }

        public void h(e eVar) {
            this.f34387a.a(EventType.start);
            this.f34387a.a(eVar);
            AnimationState.this.f34381g = true;
        }
    }

    public static class e implements f0.a {
        public float A;
        public float B;
        public float C;
        public float D;
        public Animation.MixBlend E = Animation.MixBlend.replace;
        public final com.badlogic.gdx.utils.s F = new com.badlogic.gdx.utils.s();
        public final com.badlogic.gdx.utils.b<e> G = new com.badlogic.gdx.utils.b<>();
        public final com.badlogic.gdx.utils.o H = new com.badlogic.gdx.utils.o();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Animation f34390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f34391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e f34392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f34393d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public e f34394e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f34395f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f34396g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f34397h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f34398i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f34399j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f34400k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f34401l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f34402m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f34403n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f34404o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f34405p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f34406q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f34407r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f34408s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f34409t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f34410u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f34411v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public float f34412w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f34413x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f34414y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f34415z;

        public float a() {
            if (!this.f34397h) {
                float f10 = this.f34410u + this.f34405p;
                float f11 = this.f34406q;
                return f11 >= this.f34390a.f34332d ? f10 : Math.min(f10, f11);
            }
            float f12 = this.f34406q;
            float f13 = this.f34405p;
            float f14 = f12 - f13;
            return f14 == 0.0f ? f13 : (this.f34410u % f14) + f13;
        }

        @Override // com.badlogic.gdx.utils.f0.a
        public void reset() {
            this.f34391b = null;
            this.f34392c = null;
            this.f34393d = null;
            this.f34394e = null;
            this.f34390a = null;
            this.f34395f = null;
            this.F.c();
            this.G.clear();
            this.H.e();
        }

        public String toString() {
            Animation animation = this.f34390a;
            return animation == null ? "<none>" : animation.f34329a;
        }
    }

    public AnimationState(com.esotericsoftware.spine.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("data cannot be null.");
        }
        this.f34375a = aVar;
    }

    public void a() {
        this.f34381g = false;
        this.f34380f.d(com.ironsource.mediationsdk.metadata.a.f51535o);
        com.badlogic.gdx.utils.b<e> bVar = this.f34376b;
        int i10 = bVar.f33589b;
        e[] eVarArr = bVar.f33588a;
        for (int i11 = 0; i11 < i10; i11++) {
            e eVar = eVarArr[i11];
            if (eVar != null) {
                while (true) {
                    e eVar2 = eVar.f34393d;
                    if (eVar2 == null) {
                        break;
                    } else {
                        eVar = eVar2;
                    }
                }
                do {
                    if (eVar.f34394e == null || eVar.E != Animation.MixBlend.add) {
                        g(eVar);
                    }
                    eVar = eVar.f34394e;
                } while (eVar != null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:64:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x0118  */
    /* JADX WARN: Code duplicated, block: B:67:0x011b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0121  */
    /* JADX WARN: Code duplicated, block: B:74:0x0143  */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Code duplicated, block: B:77:0x0160  */
    public boolean b(Skeleton skeleton) {
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar;
        float f10;
        boolean z10;
        float f11;
        float fA;
        float f12;
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar2;
        int i10;
        Animation.j0[] j0VarArr;
        float f13;
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar3;
        boolean z11;
        int[] iArr;
        boolean z12;
        boolean z13;
        float[] fArr;
        int i11;
        float f14;
        Animation.j0 j0Var;
        Animation.MixBlend mixBlend;
        int i12;
        float[] fArr2;
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar4;
        float f15;
        float f16;
        Animation.MixBlend mixBlend2;
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar5;
        int i13;
        float f17;
        float f18;
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar6;
        Animation.MixBlend mixBlend3;
        AnimationState animationState = this;
        skeleton = skeleton;
        if (skeleton == null) {
            throw new IllegalArgumentException("skeleton cannot be null.");
        }
        if (animationState.f34381g) {
            animationState.a();
        }
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar7 = animationState.f34377c;
        com.badlogic.gdx.utils.b<e> bVar8 = animationState.f34376b;
        e[] eVarArr = bVar8.f33588a;
        int i14 = bVar8.f33589b;
        boolean z14 = false;
        int i15 = 0;
        while (i15 < i14) {
            e eVar = eVarArr[i15];
            if (eVar != null) {
                float f19 = eVar.f34409t;
                float fD = 0.0f;
                if (f19 > 0.0f) {
                    this = animationState;
                    bVar = bVar7;
                } else {
                    Animation.MixBlend mixBlend4 = i15 == 0 ? Animation.MixBlend.first : eVar.E;
                    float f20 = eVar.f34415z;
                    if (eVar.f34393d != null) {
                        fD = animationState.d(eVar, skeleton, mixBlend4) * f20;
                    } else {
                        if (eVar.f34410u < eVar.f34413x || eVar.f34392c != null) {
                            f10 = f20;
                        }
                        if (f10 >= eVar.f34403n) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        f11 = eVar.f34407r;
                        fA = eVar.a();
                        if (eVar.f34399j) {
                            bVar2 = null;
                            f12 = eVar.f34390a.f34332d - fA;
                        } else {
                            f12 = fA;
                            bVar2 = bVar7;
                        }
                        com.badlogic.gdx.utils.b<Animation.j0> bVar9 = eVar.f34390a.f34330b;
                        i10 = bVar9.f33589b;
                        j0VarArr = bVar9.f33588a;
                        if ((i15 == 0 || f10 != 1.0f) && mixBlend4 != Animation.MixBlend.add) {
                            f13 = f10;
                            bVar3 = bVar2;
                            z11 = true;
                            iArr = eVar.F.f33718a;
                            z12 = eVar.f34400k;
                            if (!z12 || eVar.H.f33693b == (i10 << 1)) {
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            if (z13) {
                                eVar.H.l(i10 << 1);
                            }
                            fArr = eVar.H.f33692a;
                            i11 = 0;
                            while (i11 < i10) {
                                j0Var = j0VarArr[i11];
                                if (iArr[i11] == 0) {
                                    mixBlend = mixBlend4;
                                } else {
                                    mixBlend = Animation.MixBlend.setup;
                                }
                                boolean z15 = z12;
                                if (z12 && (j0Var instanceof Animation.b0)) {
                                    Animation.b0 b0Var = (Animation.b0) j0Var;
                                    float f21 = f13;
                                    i12 = i11;
                                    bVar4 = bVar7;
                                    f15 = fA;
                                    e(b0Var, skeleton, f12, f21, mixBlend, fArr, i11 << 1, z13);
                                    fArr2 = fArr;
                                    f13 = f21;
                                } else {
                                    i12 = i11;
                                    fArr2 = fArr;
                                    bVar4 = bVar7;
                                    f15 = fA;
                                    f16 = f13;
                                    mixBlend2 = mixBlend;
                                    if (j0Var instanceof Animation.c) {
                                        c((Animation.c) j0Var, skeleton, f12, mixBlend4, z10);
                                        f13 = f16;
                                    } else {
                                        f13 = f16;
                                        bVar5 = bVar3;
                                        j0Var.a(skeleton, f11, f12, bVar5, f13, mixBlend2, Animation.MixDirection.in);
                                    }
                                    i11 = i12 + 1;
                                    bVar3 = bVar5;
                                    fA = f15;
                                    z12 = z15;
                                    bVar7 = bVar4;
                                    fArr = fArr2;
                                    z13 = z13;
                                }
                                bVar5 = bVar3;
                                i11 = i12 + 1;
                                bVar3 = bVar5;
                                fA = f15;
                                z12 = z15;
                                bVar7 = bVar4;
                                fArr = fArr2;
                                z13 = z13;
                            }
                            bVar = bVar7;
                            f14 = fA;
                        } else {
                            if (i15 == 0) {
                                z10 = true;
                            }
                            int i16 = 0;
                            while (true) {
                                z11 = true;
                                if (i16 >= i10) {
                                    break;
                                }
                                Animation.j0 j0Var2 = j0VarArr[i16];
                                if (j0Var2 instanceof Animation.c) {
                                    Animation.c cVar = (Animation.c) j0Var2;
                                    i13 = i10;
                                    c(cVar, skeleton, f12, mixBlend4, z10);
                                    f17 = f10;
                                    f18 = f11;
                                    bVar6 = bVar2;
                                    mixBlend3 = mixBlend4;
                                } else {
                                    float f22 = f11;
                                    i13 = i10;
                                    f17 = f10;
                                    Animation.MixBlend mixBlend5 = mixBlend4;
                                    com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar10 = bVar2;
                                    j0Var2.a(skeleton, f22, f12, bVar10, f17, mixBlend5, Animation.MixDirection.in);
                                    f18 = f22;
                                    bVar6 = bVar10;
                                    mixBlend3 = mixBlend5;
                                }
                                i16++;
                                skeleton = skeleton;
                                f10 = f17;
                                i10 = i13;
                                mixBlend4 = mixBlend3;
                                j0VarArr = j0VarArr;
                                f11 = f18;
                                bVar2 = bVar6;
                            }
                            bVar = bVar7;
                            f14 = fA;
                        }
                        i(eVar, f14);
                        bVar.clear();
                        eVar.f34408s = f14;
                        eVar.f34412w = eVar.f34410u;
                        z14 = z11;
                    }
                    f10 = fD;
                    if (f10 >= eVar.f34403n) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    f11 = eVar.f34407r;
                    fA = eVar.a();
                    if (eVar.f34399j) {
                        bVar2 = null;
                        f12 = eVar.f34390a.f34332d - fA;
                    } else {
                        f12 = fA;
                        bVar2 = bVar7;
                    }
                    com.badlogic.gdx.utils.b<Animation.j0> bVar11 = eVar.f34390a.f34330b;
                    i10 = bVar11.f33589b;
                    j0VarArr = bVar11.f33588a;
                    if (i15 == 0) {
                        f13 = f10;
                        bVar3 = bVar2;
                        z11 = true;
                        iArr = eVar.F.f33718a;
                        z12 = eVar.f34400k;
                        if (z12) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            eVar.H.l(i10 << 1);
                        }
                        fArr = eVar.H.f33692a;
                        i11 = 0;
                        while (i11 < i10) {
                            j0Var = j0VarArr[i11];
                            if (iArr[i11] == 0) {
                                mixBlend = mixBlend4;
                            } else {
                                mixBlend = Animation.MixBlend.setup;
                            }
                            boolean z16 = z12;
                            if (z12) {
                                i12 = i11;
                                fArr2 = fArr;
                                bVar4 = bVar7;
                                f15 = fA;
                                f16 = f13;
                                mixBlend2 = mixBlend;
                                if (j0Var instanceof Animation.c) {
                                    c((Animation.c) j0Var, skeleton, f12, mixBlend4, z10);
                                    f13 = f16;
                                    bVar5 = bVar3;
                                } else {
                                    f13 = f16;
                                    bVar5 = bVar3;
                                    j0Var.a(skeleton, f11, f12, bVar5, f13, mixBlend2, Animation.MixDirection.in);
                                }
                            } else {
                                i12 = i11;
                                fArr2 = fArr;
                                bVar4 = bVar7;
                                f15 = fA;
                                f16 = f13;
                                mixBlend2 = mixBlend;
                                if (j0Var instanceof Animation.c) {
                                    c((Animation.c) j0Var, skeleton, f12, mixBlend4, z10);
                                    f13 = f16;
                                    bVar5 = bVar3;
                                } else {
                                    f13 = f16;
                                    bVar5 = bVar3;
                                    j0Var.a(skeleton, f11, f12, bVar5, f13, mixBlend2, Animation.MixDirection.in);
                                }
                            }
                            i11 = i12 + 1;
                            bVar3 = bVar5;
                            fA = f15;
                            z12 = z16;
                            bVar7 = bVar4;
                            fArr = fArr2;
                            z13 = z13;
                        }
                        bVar = bVar7;
                        f14 = fA;
                    } else {
                        f13 = f10;
                        bVar3 = bVar2;
                        z11 = true;
                        iArr = eVar.F.f33718a;
                        z12 = eVar.f34400k;
                        if (z12) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            eVar.H.l(i10 << 1);
                        }
                        fArr = eVar.H.f33692a;
                        i11 = 0;
                        while (i11 < i10) {
                            j0Var = j0VarArr[i11];
                            if (iArr[i11] == 0) {
                                mixBlend = mixBlend4;
                            } else {
                                mixBlend = Animation.MixBlend.setup;
                            }
                            boolean z17 = z12;
                            if (z12) {
                                i12 = i11;
                                fArr2 = fArr;
                                bVar4 = bVar7;
                                f15 = fA;
                                f16 = f13;
                                mixBlend2 = mixBlend;
                                if (j0Var instanceof Animation.c) {
                                    c((Animation.c) j0Var, skeleton, f12, mixBlend4, z10);
                                    f13 = f16;
                                    bVar5 = bVar3;
                                } else {
                                    f13 = f16;
                                    bVar5 = bVar3;
                                    j0Var.a(skeleton, f11, f12, bVar5, f13, mixBlend2, Animation.MixDirection.in);
                                }
                            } else {
                                i12 = i11;
                                fArr2 = fArr;
                                bVar4 = bVar7;
                                f15 = fA;
                                f16 = f13;
                                mixBlend2 = mixBlend;
                                if (j0Var instanceof Animation.c) {
                                    c((Animation.c) j0Var, skeleton, f12, mixBlend4, z10);
                                    f13 = f16;
                                    bVar5 = bVar3;
                                } else {
                                    f13 = f16;
                                    bVar5 = bVar3;
                                    j0Var.a(skeleton, f11, f12, bVar5, f13, mixBlend2, Animation.MixDirection.in);
                                }
                            }
                            i11 = i12 + 1;
                            bVar3 = bVar5;
                            fA = f15;
                            z12 = z17;
                            bVar7 = bVar4;
                            fArr = fArr2;
                            z13 = z13;
                        }
                        bVar = bVar7;
                        f14 = fA;
                    }
                    i(eVar, f14);
                    bVar.clear();
                    eVar.f34408s = f14;
                    eVar.f34412w = eVar.f34410u;
                    z14 = z11;
                }
            } else {
                this = animationState;
                bVar = bVar7;
            }
            i15++;
            animationState = this;
            bVar7 = bVar;
        }
        AnimationState animationState2 = animationState;
        int i17 = animationState2.f34383i + 1;
        com.badlogic.gdx.utils.b<p> bVar12 = skeleton.f34446c;
        p[] pVarArr = bVar12.f33588a;
        int i18 = bVar12.f33589b;
        for (int i19 = 0; i19 < i18; i19++) {
            p pVar = pVarArr[i19];
            if (pVar.f34656h == i17) {
                q qVar = pVar.f34649a;
                String str = qVar.f34662f;
                pVar.h(str == null ? null : skeleton.a(qVar.f34657a, str));
            }
        }
        animationState2.f34383i += 2;
        animationState2.f34379e.d();
        return z14;
    }

    public final void c(Animation.c cVar, Skeleton skeleton, float f10, Animation.MixBlend mixBlend, boolean z10) {
        p pVar = skeleton.f34446c.get(cVar.f34339c);
        if (pVar.f34650b.A) {
            float[] fArr = cVar.f34359b;
            if (f10 >= fArr[0]) {
                l(skeleton, pVar, cVar.f34340d[Animation.j0.f(fArr, f10)], z10);
            } else if (mixBlend == Animation.MixBlend.setup || mixBlend == Animation.MixBlend.first) {
                l(skeleton, pVar, pVar.f34649a.f34662f, z10);
            }
            int i10 = pVar.f34656h;
            int i11 = this.f34383i;
            if (i10 <= i11) {
                pVar.f34656h = i11 + 1;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0165  */
    /* JADX WARN: Code duplicated, block: B:78:0x0175  */
    /* JADX WARN: Code duplicated, block: B:80:0x017a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    /* JADX WARN: Code duplicated, block: B:86:0x0191  */
    /* JADX WARN: Code duplicated, block: B:88:0x0197  */
    public final float d(e eVar, Skeleton skeleton, Animation.MixBlend mixBlend) {
        float f10;
        float f11;
        int i10;
        Animation.MixBlend mixBlend2;
        e[] eVarArr;
        Animation.j0[] j0VarArr;
        int i11;
        float f12;
        boolean z10;
        float[] fArr;
        float f13;
        float fMax;
        int i12;
        float f14;
        boolean z11;
        AnimationState animationState = this;
        Animation.MixBlend mixBlend3 = mixBlend;
        e eVar2 = eVar.f34393d;
        Skeleton skeleton2 = skeleton;
        if (eVar2.f34393d != null) {
            animationState.d(eVar2, skeleton2, mixBlend3);
        }
        float f15 = eVar.B;
        float f16 = 0.0f;
        if (f15 == 0.0f) {
            if (mixBlend3 == Animation.MixBlend.first) {
                mixBlend3 = Animation.MixBlend.setup;
            }
            f10 = 1.0f;
        } else {
            float f17 = eVar.A / f15;
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            if (mixBlend3 != Animation.MixBlend.first) {
                mixBlend3 = eVar2.E;
            }
            f10 = f17;
        }
        boolean z12 = f10 < eVar2.f34402m;
        boolean z13 = f10 < eVar2.f34404o;
        com.badlogic.gdx.utils.b<Animation.j0> bVar = eVar2.f34390a.f34330b;
        int i13 = bVar.f33589b;
        Animation.j0[] j0VarArr2 = bVar.f33588a;
        float f18 = eVar2.f34415z * eVar.C;
        float f19 = f18 * (1.0f - f10);
        float f20 = eVar2.f34407r;
        float fA = eVar2.a();
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar2 = null;
        if (eVar2.f34399j) {
            f11 = eVar2.f34390a.f34332d - fA;
        } else {
            bVar2 = f10 < eVar2.f34401l ? animationState.f34377c : null;
            f11 = fA;
        }
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar3 = bVar2;
        if (mixBlend3 == Animation.MixBlend.add) {
            int i14 = 0;
            while (i14 < i13) {
                Animation.MixBlend mixBlend4 = mixBlend3;
                j0VarArr2[i14].a(skeleton2, f20, f11, bVar3, f19, mixBlend4, Animation.MixDirection.out);
                i14++;
                skeleton2 = skeleton;
                mixBlend3 = mixBlend4;
            }
        } else {
            Animation.MixBlend mixBlend5 = mixBlend3;
            int[] iArr = eVar2.F.f33718a;
            e[] eVarArr2 = eVar2.G.f33588a;
            boolean z14 = eVar2.f34400k;
            boolean z15 = (z14 || eVar2.H.f33693b == (i13 << 1)) ? false : true;
            if (z15) {
                eVar2.H.l(i13 << 1);
            }
            float[] fArr2 = eVar2.H.f33692a;
            eVar2.D = 0.0f;
            int i15 = 0;
            while (i15 < i13) {
                Animation.j0 j0Var = j0VarArr2[i15];
                Animation.MixDirection mixDirection = Animation.MixDirection.out;
                int i16 = iArr[i15];
                if (i16 != 0) {
                    i10 = i15;
                    if (i16 == 1) {
                        mixBlend2 = Animation.MixBlend.setup;
                    } else if (i16 == 2) {
                        i13 = i13;
                        fMax = f18;
                        mixBlend2 = mixBlend5;
                    } else if (i16 != 3) {
                        Animation.MixBlend mixBlend6 = Animation.MixBlend.setup;
                        e eVar3 = eVarArr2[i10];
                        int i17 = i13;
                        fMax = Math.max(0.0f, 1.0f - (eVar3.A / eVar3.B)) * f18;
                        i13 = i17;
                        mixBlend2 = mixBlend6;
                    } else {
                        mixBlend2 = Animation.MixBlend.setup;
                        i13 = i13;
                        fMax = f18;
                    }
                    eVar2.D += fMax;
                    if (z14 && (j0Var instanceof Animation.b0)) {
                        boolean z16 = z14;
                        fArr = fArr2;
                        f13 = 0.0f;
                        i11 = i13;
                        eVarArr = eVarArr2;
                        j0VarArr = j0VarArr2;
                        z10 = z16;
                        animationState = this;
                        f14 = fA;
                        animationState.e((Animation.b0) j0Var, skeleton, f11, fMax, mixBlend2, fArr, i10 << 1, z15);
                    } else {
                        i11 = i13;
                        eVarArr = eVarArr2;
                        j0VarArr = j0VarArr2;
                        f14 = fA;
                        z10 = z14;
                        fArr = fArr2;
                        f13 = 0.0f;
                        if (j0Var instanceof Animation.c) {
                            Animation.c cVar = (Animation.c) j0Var;
                            if (z12 || fMax < eVar2.f34403n) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            animationState = this;
                            float f21 = f11;
                            animationState.c(cVar, skeleton, f21, mixBlend2, z11);
                            f11 = f21;
                        } else {
                            animationState = this;
                            Animation.MixBlend mixBlend7 = mixBlend2;
                            if (z13 && (j0Var instanceof Animation.h) && mixBlend7 == Animation.MixBlend.setup) {
                                mixDirection = Animation.MixDirection.in;
                            }
                            Animation.MixDirection mixDirection2 = mixDirection;
                            float f22 = fMax;
                            i12 = i10;
                            f12 = f14;
                            j0Var.a(skeleton, f20, f11, bVar3, f22, mixBlend7, mixDirection2);
                        }
                        i15 = i12 + 1;
                        fA = f12;
                        iArr = iArr;
                        fArr2 = fArr;
                        f16 = f13;
                        i13 = i11;
                        j0VarArr2 = j0VarArr;
                        eVarArr2 = eVarArr;
                        z14 = z10;
                    }
                    f12 = f14;
                    i12 = i10;
                    i15 = i12 + 1;
                    fA = f12;
                    iArr = iArr;
                    fArr2 = fArr;
                    f16 = f13;
                    i13 = i11;
                    j0VarArr2 = j0VarArr;
                    eVarArr2 = eVarArr;
                    z14 = z10;
                } else {
                    i10 = i15;
                    if (z13 || !(j0Var instanceof Animation.h)) {
                        mixBlend2 = mixBlend5;
                    } else {
                        animationState = this;
                        eVarArr = eVarArr2;
                        j0VarArr = j0VarArr2;
                        i11 = i13;
                        f12 = fA;
                        z10 = z14;
                        fArr = fArr2;
                        f13 = 0.0f;
                    }
                    i12 = i10;
                    i15 = i12 + 1;
                    fA = f12;
                    iArr = iArr;
                    fArr2 = fArr;
                    f16 = f13;
                    i13 = i11;
                    j0VarArr2 = j0VarArr;
                    eVarArr2 = eVarArr;
                    z14 = z10;
                }
                fMax = f19;
                eVar2.D += fMax;
                if (z14) {
                    i11 = i13;
                    eVarArr = eVarArr2;
                    j0VarArr = j0VarArr2;
                    f14 = fA;
                    z10 = z14;
                    fArr = fArr2;
                    f13 = 0.0f;
                    if (j0Var instanceof Animation.c) {
                        Animation.c cVar2 = (Animation.c) j0Var;
                        if (z12) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        animationState = this;
                        float f23 = f11;
                        animationState.c(cVar2, skeleton, f23, mixBlend2, z11);
                        f11 = f23;
                        f12 = f14;
                        i12 = i10;
                    } else {
                        animationState = this;
                        Animation.MixBlend mixBlend8 = mixBlend2;
                        if (z13) {
                            mixDirection = Animation.MixDirection.in;
                        }
                        Animation.MixDirection mixDirection3 = mixDirection;
                        float f24 = fMax;
                        i12 = i10;
                        f12 = f14;
                        j0Var.a(skeleton, f20, f11, bVar3, f24, mixBlend8, mixDirection3);
                    }
                } else {
                    i11 = i13;
                    eVarArr = eVarArr2;
                    j0VarArr = j0VarArr2;
                    f14 = fA;
                    z10 = z14;
                    fArr = fArr2;
                    f13 = 0.0f;
                    if (j0Var instanceof Animation.c) {
                        Animation.c cVar3 = (Animation.c) j0Var;
                        if (z12) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        animationState = this;
                        float f25 = f11;
                        animationState.c(cVar3, skeleton, f25, mixBlend2, z11);
                        f11 = f25;
                        f12 = f14;
                        i12 = i10;
                    } else {
                        animationState = this;
                        Animation.MixBlend mixBlend9 = mixBlend2;
                        if (z13) {
                            mixDirection = Animation.MixDirection.in;
                        }
                        Animation.MixDirection mixDirection4 = mixDirection;
                        float f26 = fMax;
                        i12 = i10;
                        f12 = f14;
                        j0Var.a(skeleton, f20, f11, bVar3, f26, mixBlend9, mixDirection4);
                    }
                }
                i15 = i12 + 1;
                fA = f12;
                iArr = iArr;
                fArr2 = fArr;
                f16 = f13;
                i13 = i11;
                j0VarArr2 = j0VarArr;
                eVarArr2 = eVarArr;
                z14 = z10;
            }
        }
        float f27 = fA;
        if (eVar.B > f16) {
            animationState.i(eVar2, f27);
        }
        animationState.f34377c.clear();
        eVar2.f34408s = f27;
        eVar2.f34412w = eVar2.f34410u;
        return f10;
    }

    public final void e(Animation.b0 b0Var, Skeleton skeleton, float f10, float f11, Animation.MixBlend mixBlend, float[] fArr, int i10, boolean z10) {
        float fM;
        float f12;
        float f13;
        float f14;
        float f15;
        if (z10) {
            fArr[i10] = 0.0f;
        }
        if (f11 == 1.0f) {
            b0Var.a(skeleton, 0.0f, f10, null, 1.0f, mixBlend, Animation.MixDirection.in);
            return;
        }
        com.esotericsoftware.spine.b bVar = skeleton.f34445b.get(b0Var.f34338d);
        if (bVar.A) {
            if (f10 < b0Var.f34359b[0]) {
                int i11 = b.f34386a[mixBlend.ordinal()];
                if (i11 == 1) {
                    bVar.f34478g = bVar.f34472a.f34422g;
                    return;
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    f12 = bVar.f34478g;
                    fM = bVar.f34472a.f34422g;
                }
            } else {
                float f16 = mixBlend == Animation.MixBlend.setup ? bVar.f34472a.f34422g : bVar.f34478g;
                fM = bVar.f34472a.f34422g + b0Var.m(f10);
                f12 = f16;
            }
            float f17 = fM - f12;
            float fCeil = f17 - (((float) Math.ceil((f17 / 360.0f) - 0.5f)) * 360.0f);
            if (fCeil == 0.0f) {
                f15 = fArr[i10];
            } else {
                if (z10) {
                    f13 = 0.0f;
                    f14 = fCeil;
                } else {
                    f13 = fArr[i10];
                    f14 = fArr[i10 + 1];
                }
                float f18 = f13 - (f13 % 360.0f);
                float fSignum = fCeil + f18;
                boolean z11 = fCeil >= 0.0f;
                boolean z12 = f13 >= 0.0f;
                if (Math.abs(f14) <= 90.0f && Math.signum(f14) != Math.signum(fCeil)) {
                    if (Math.abs(f13 - f18) > 180.0f) {
                        fSignum += Math.signum(f13) * 360.0f;
                    } else if (f18 != 0.0f) {
                        fSignum -= Math.signum(f13) * 360.0f;
                    }
                    z12 = z11;
                }
                if (z12 != z11) {
                    fSignum += Math.signum(f13) * 360.0f;
                }
                f15 = fSignum;
                fArr[i10] = f15;
            }
            fArr[i10 + 1] = fCeil;
            bVar.f34478g = f12 + (f15 * f11);
        }
    }

    public void f(e eVar) {
        for (e eVar2 = eVar.f34392c; eVar2 != null; eVar2 = eVar2.f34392c) {
            this.f34379e.c(eVar2);
        }
        eVar.f34392c = null;
    }

    public final void g(e eVar) {
        e eVar2 = eVar.f34394e;
        com.badlogic.gdx.utils.b<Animation.j0> bVar = eVar.f34390a.f34330b;
        Animation.j0[] j0VarArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        int[] iArrL = eVar.F.l(i10);
        eVar.G.clear();
        e[] eVarArrZ = eVar.G.z(i10);
        a0<String> a0Var = this.f34380f;
        if (eVar2 != null && eVar2.f34398i) {
            for (int i11 = 0; i11 < i10; i11++) {
                iArrL[i11] = a0Var.a(j0VarArr[i11].e()) ? 3 : 2;
            }
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            Animation.j0 j0Var = j0VarArr[i12];
            String[] strArrE = j0Var.e();
            if (!a0Var.a(strArrE)) {
                iArrL[i12] = 0;
            } else if (eVar2 != null && !(j0Var instanceof Animation.c) && !(j0Var instanceof Animation.h) && !(j0Var instanceof Animation.i) && eVar2.f34390a.b(strArrE)) {
                e eVar3 = eVar2.f34394e;
                while (true) {
                    if (eVar3 != null) {
                        if (eVar3.f34390a.b(strArrE)) {
                            eVar3 = eVar3.f34394e;
                        } else if (eVar3.B > 0.0f) {
                            iArrL[i12] = 4;
                            eVarArrZ[i12] = eVar3;
                            break;
                        }
                    }
                    iArrL[i12] = 3;
                    break;
                }
            } else {
                iArrL[i12] = 1;
            }
        }
    }

    public final e h(int i10) {
        com.badlogic.gdx.utils.b<e> bVar = this.f34376b;
        int i11 = bVar.f33589b;
        if (i10 < i11) {
            return bVar.get(i10);
        }
        bVar.k((i10 - i11) + 1);
        this.f34376b.f33589b = i10 + 1;
        return null;
    }

    public final void i(e eVar, float f10) {
        int i10;
        float f11 = eVar.f34405p;
        float f12 = eVar.f34406q;
        float f13 = f12 - f11;
        float f14 = eVar.f34411v % f13;
        com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar = this.f34377c;
        com.esotericsoftware.spine.d[] dVarArr = bVar.f33588a;
        int i11 = bVar.f33589b;
        int i12 = 0;
        while (i12 < i11) {
            com.esotericsoftware.spine.d dVar = dVarArr[i12];
            float f15 = dVar.f34508g;
            if (f15 < f14) {
                break;
            }
            if (f15 <= f12) {
                this.f34379e.f(eVar, dVar);
            }
            i12++;
        }
        if (!eVar.f34397h ? !(f10 < f12 || eVar.f34407r >= f12) : !(f13 != 0.0f && ((i10 = (int) (eVar.f34410u / f13)) <= 0 || i10 <= ((int) (eVar.f34411v / f13))))) {
            this.f34379e.b(eVar);
        }
        while (i12 < i11) {
            com.esotericsoftware.spine.d dVar2 = dVarArr[i12];
            if (dVar2.f34508g >= f11) {
                this.f34379e.f(eVar, dVar2);
            }
            i12++;
        }
    }

    public e j(int i10, Animation animation, boolean z10) {
        boolean z11;
        if (i10 < 0) {
            throw new IllegalArgumentException("trackIndex must be >= 0.");
        }
        if (animation == null) {
            throw new IllegalArgumentException("animation cannot be null.");
        }
        e eVarH = h(i10);
        if (eVarH == null) {
            z11 = true;
        } else if (eVarH.f34412w == -1.0f) {
            this.f34376b.y(i10, eVarH.f34393d);
            this.f34379e.g(eVarH);
            this.f34379e.e(eVarH);
            f(eVarH);
            eVarH = eVarH.f34393d;
            z11 = false;
        } else {
            f(eVarH);
            z11 = true;
        }
        e eVarN = n(i10, animation, z10, eVarH);
        m(i10, eVarN, z11);
        this.f34379e.d();
        return eVarN;
    }

    public e k(int i10, String str, boolean z10) {
        Animation animationA = this.f34375a.f34460a.a(str);
        if (animationA != null) {
            return j(i10, animationA, z10);
        }
        throw new IllegalArgumentException("Animation not found: " + str);
    }

    public final void l(Skeleton skeleton, p pVar, String str, boolean z10) {
        pVar.h(str == null ? null : skeleton.a(pVar.f34649a.f34657a, str));
        if (z10) {
            pVar.f34656h = this.f34383i + 2;
        }
    }

    public final void m(int i10, e eVar, boolean z10) {
        e eVarH = h(i10);
        this.f34376b.y(i10, eVar);
        eVar.f34391b = null;
        if (eVarH != null) {
            if (z10) {
                this.f34379e.g(eVarH);
            }
            eVar.f34393d = eVarH;
            eVarH.f34394e = eVar;
            eVar.A = 0.0f;
            if (eVarH.f34393d != null) {
                float f10 = eVarH.B;
                if (f10 > 0.0f) {
                    eVar.C *= Math.min(1.0f, eVarH.A / f10);
                }
            }
            eVarH.H.e();
        }
        this.f34379e.h(eVar);
    }

    public final e n(int i10, Animation animation, boolean z10, e eVar) {
        e eVarObtain = this.f34384j.obtain();
        eVarObtain.f34396g = i10;
        eVarObtain.f34390a = animation;
        eVarObtain.f34397h = z10;
        eVarObtain.f34398i = false;
        eVarObtain.f34399j = false;
        eVarObtain.f34400k = false;
        eVarObtain.f34401l = 0.0f;
        eVarObtain.f34403n = 0.0f;
        eVarObtain.f34402m = 0.0f;
        eVarObtain.f34404o = 0.0f;
        eVarObtain.f34405p = 0.0f;
        eVarObtain.f34406q = animation.a();
        eVarObtain.f34407r = -1.0f;
        eVarObtain.f34408s = -1.0f;
        eVarObtain.f34409t = 0.0f;
        eVarObtain.f34410u = 0.0f;
        eVarObtain.f34411v = -1.0f;
        eVarObtain.f34412w = -1.0f;
        eVarObtain.f34413x = Float.MAX_VALUE;
        eVarObtain.f34414y = 1.0f;
        eVarObtain.f34415z = 1.0f;
        eVarObtain.A = 0.0f;
        eVarObtain.B = eVar == null ? 0.0f : this.f34375a.a(eVar.f34390a, animation);
        eVarObtain.C = 1.0f;
        eVarObtain.D = 0.0f;
        eVarObtain.E = Animation.MixBlend.replace;
        return eVarObtain;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:1: B:22:0x005a->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e A[LOOP:2: B:37:0x008c->B:38:0x008e, LOOP_END] */
    public void o(float f10) {
        e eVar;
        e eVar2;
        float f11;
        e eVar3;
        float f12 = f10 * this.f34382h;
        com.badlogic.gdx.utils.b<e> bVar = this.f34376b;
        e[] eVarArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            e eVar4 = eVarArr[i11];
            if (eVar4 != null) {
                eVar4.f34407r = eVar4.f34408s;
                float f13 = eVar4.f34412w;
                eVar4.f34411v = f13;
                float f14 = eVar4.f34414y;
                float f15 = f12 * f14;
                float f16 = eVar4.f34409t;
                float f17 = 0.0f;
                if (f16 > 0.0f) {
                    float f18 = f16 - f15;
                    eVar4.f34409t = f18;
                    if (f18 <= 0.0f) {
                        f15 = -f18;
                        eVar4.f34409t = 0.0f;
                        eVar = eVar4.f34392c;
                        if (eVar != null) {
                            f11 = f13 - eVar.f34409t;
                            if (f11 >= 0.0f) {
                                eVar.f34409t = 0.0f;
                                float f19 = eVar.f34410u;
                                if (f14 != 0.0f) {
                                    f17 = ((f11 / f14) + f12) * eVar.f34414y;
                                }
                                eVar.f34410u = f19 + f17;
                                eVar4.f34410u += f15;
                                m(i11, eVar, true);
                                while (true) {
                                    eVar3 = eVar.f34393d;
                                    if (eVar3 != null) {
                                        eVar.A += f12;
                                        eVar = eVar3;
                                    }
                                }
                            } else {
                                if (eVar4.f34393d != null && p(eVar4, f12)) {
                                    eVar2 = eVar4.f34393d;
                                    eVar4.f34393d = null;
                                    if (eVar2 != null) {
                                        eVar2.f34394e = null;
                                    }
                                    while (eVar2 != null) {
                                        this.f34379e.e(eVar2);
                                        eVar2 = eVar2.f34393d;
                                    }
                                }
                                eVar4.f34410u += f15;
                            }
                        } else if (f13 >= eVar4.f34413x || eVar4.f34393d != null) {
                            if (eVar4.f34393d != null) {
                                eVar2 = eVar4.f34393d;
                                eVar4.f34393d = null;
                                if (eVar2 != null) {
                                    eVar2.f34394e = null;
                                }
                                while (eVar2 != null) {
                                    this.f34379e.e(eVar2);
                                    eVar2 = eVar2.f34393d;
                                }
                            }
                            eVar4.f34410u += f15;
                        } else {
                            eVarArr[i11] = null;
                            this.f34379e.e(eVar4);
                            f(eVar4);
                        }
                    }
                } else {
                    eVar = eVar4.f34392c;
                    if (eVar != null) {
                        f11 = f13 - eVar.f34409t;
                        if (f11 >= 0.0f) {
                            eVar.f34409t = 0.0f;
                            float f110 = eVar.f34410u;
                            if (f14 != 0.0f) {
                                f17 = ((f11 / f14) + f12) * eVar.f34414y;
                            }
                            eVar.f34410u = f110 + f17;
                            eVar4.f34410u += f15;
                            m(i11, eVar, true);
                            while (true) {
                                eVar3 = eVar.f34393d;
                                if (eVar3 != null) {
                                    eVar.A += f12;
                                    eVar = eVar3;
                                }
                            }
                        } else {
                            if (eVar4.f34393d != null) {
                                eVar2 = eVar4.f34393d;
                                eVar4.f34393d = null;
                                if (eVar2 != null) {
                                    eVar2.f34394e = null;
                                }
                                while (eVar2 != null) {
                                    this.f34379e.e(eVar2);
                                    eVar2 = eVar2.f34393d;
                                }
                            }
                            eVar4.f34410u += f15;
                        }
                    } else if (f13 >= eVar4.f34413x) {
                        if (eVar4.f34393d != null) {
                            eVar2 = eVar4.f34393d;
                            eVar4.f34393d = null;
                            if (eVar2 != null) {
                                eVar2.f34394e = null;
                            }
                            while (eVar2 != null) {
                                this.f34379e.e(eVar2);
                                eVar2 = eVar2.f34393d;
                            }
                        }
                        eVar4.f34410u += f15;
                    } else {
                        if (eVar4.f34393d != null) {
                            eVar2 = eVar4.f34393d;
                            eVar4.f34393d = null;
                            if (eVar2 != null) {
                                eVar2.f34394e = null;
                            }
                            while (eVar2 != null) {
                                this.f34379e.e(eVar2);
                                eVar2 = eVar2.f34393d;
                            }
                        }
                        eVar4.f34410u += f15;
                    }
                }
            }
        }
        this.f34379e.d();
    }

    public final boolean p(e eVar, float f10) {
        e eVar2 = eVar.f34393d;
        if (eVar2 == null) {
            return true;
        }
        boolean zP = p(eVar2, f10);
        eVar2.f34407r = eVar2.f34408s;
        eVar2.f34411v = eVar2.f34412w;
        if (eVar.f34412w != -1.0f) {
            float f11 = eVar.A;
            float f12 = eVar.B;
            if (f11 >= f12) {
                if (eVar2.D != 0.0f && f12 != 0.0f) {
                    return zP;
                }
                eVar.f34393d = eVar2.f34393d;
                e eVar3 = eVar2.f34393d;
                if (eVar3 != null) {
                    eVar3.f34394e = eVar;
                }
                eVar.C = eVar2.C;
                this.f34379e.e(eVar2);
                return zP;
            }
        }
        eVar2.f34410u += eVar2.f34414y * f10;
        eVar.A += f10;
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        com.badlogic.gdx.utils.b<e> bVar = this.f34376b;
        e[] eVarArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            e eVar = eVarArr[i11];
            if (eVar != null) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(eVar.toString());
            }
        }
        return sb.length() == 0 ? "<none>" : sb.toString();
    }
}
