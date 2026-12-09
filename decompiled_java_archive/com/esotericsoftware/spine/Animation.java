package com.esotericsoftware.spine;

import com.badlogic.gdx.graphics.Color;
import com.esotericsoftware.spine.attachments.Sequence;
/* JADX INFO: loaded from: classes3.dex */
public class Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.badlogic.gdx.utils.b<j0> f34330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.badlogic.gdx.utils.a0<String> f34331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f34332d;

    public enum MixBlend {
        setup,
        first,
        replace,
        add
    }

    public enum MixDirection {
        in,
        out
    }

    public enum Property {
        rotate,
        x,
        y,
        scaleX,
        scaleY,
        shearX,
        shearY,
        inherit,
        rgb,
        alpha,
        rgb2,
        attachment,
        deform,
        event,
        drawOrder,
        ikConstraint,
        transformConstraint,
        pathConstraintPosition,
        pathConstraintSpacing,
        pathConstraintMix,
        physicsConstraintInertia,
        physicsConstraintStrength,
        physicsConstraintDamping,
        physicsConstraintMass,
        physicsConstraintWind,
        physicsConstraintGravity,
        physicsConstraintMix,
        physicsConstraintReset,
        sequence
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34335a;

        static {
            int[] iArr = new int[Sequence.SequenceMode.values().length];
            f34335a = iArr;
            try {
                iArr[Sequence.SequenceMode.once.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34335a[Sequence.SequenceMode.loop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34335a[Sequence.SequenceMode.pingpong.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34335a[Sequence.SequenceMode.onceReverse.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34335a[Sequence.SequenceMode.loopReverse.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34335a[Sequence.SequenceMode.pingpongReverse.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class a0 extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34336d;

        public a0(int i10, int i11, int i12) {
            super(i10, i11, Property.rgb.ordinal() + "|" + i12);
            this.f34336d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            float fH3;
            com.esotericsoftware.spine.p pVar = skeleton.f34446c.get(this.f34336d);
            if (pVar.f34650b.A) {
                float[] fArr = this.f34359b;
                Color color = pVar.f34651c;
                if (f11 < fArr[0]) {
                    Color color2 = pVar.f34649a.f34660d;
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        color.f32886r = color2.f32886r;
                        color.f32885g = color2.f32885g;
                        color.f32884b = color2.f32884b;
                        return;
                    } else {
                        if (iOrdinal != 1) {
                            return;
                        }
                        float f13 = color.f32886r;
                        color.f32886r = f13 + ((color2.f32886r - f13) * f12);
                        float f14 = color.f32885g;
                        color.f32885g = f14 + ((color2.f32885g - f14) * f12);
                        float f15 = color.f32884b;
                        color.f32884b = f15 + ((color2.f32884b - f15) * f12);
                        return;
                    }
                }
                int iG = j0.g(fArr, f11, 4);
                int i10 = (int) this.f34344c[iG >> 2];
                if (i10 == 0) {
                    float f16 = fArr[iG];
                    float f17 = fArr[iG + 1];
                    float f18 = fArr[iG + 2];
                    float f19 = fArr[iG + 3];
                    float f20 = (f11 - f16) / (fArr[iG + 4] - f16);
                    float f21 = ((fArr[iG + 5] - f17) * f20) + f17;
                    float f22 = ((fArr[iG + 6] - f18) * f20) + f18;
                    fH = f19 + ((fArr[iG + 7] - f19) * f20);
                    fH2 = f21;
                    fH3 = f22;
                } else if (i10 != 1) {
                    fH2 = h(f11, iG, 1, i10 - 2);
                    fH3 = h(f11, iG, 2, i10 + 16);
                    fH = h(f11, iG, 3, i10 + 34);
                } else {
                    float f23 = fArr[iG + 1];
                    fH3 = fArr[iG + 2];
                    fH = fArr[iG + 3];
                    fH2 = f23;
                }
                if (f12 == 1.0f) {
                    color.f32886r = fH2;
                    color.f32885g = fH3;
                    color.f32884b = fH;
                    return;
                }
                if (mixBlend == MixBlend.setup) {
                    Color color3 = pVar.f34649a.f34660d;
                    color.f32886r = color3.f32886r;
                    color.f32885g = color3.f32885g;
                    color.f32884b = color3.f32884b;
                }
                float f24 = color.f32886r;
                color.f32886r = f24 + ((fH2 - f24) * f12);
                float f25 = color.f32885g;
                color.f32885g = f25 + ((fH3 - f25) * f12);
                float f26 = color.f32884b;
                color.f32884b = f26 + ((fH - f26) * f12);
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 4;
        }

        public void k(int i10, float f10, float f11, float f12, float f13) {
            int i11 = i10 << 2;
            float[] fArr = this.f34359b;
            fArr[i11] = f10;
            fArr[i11 + 1] = f11;
            fArr[i11 + 2] = f12;
            fArr[i11 + 3] = f13;
        }
    }

    public static class b extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34337d;

        public b(int i10, int i11, int i12) {
            super(i10, i11, Property.alpha.ordinal() + "|" + i12);
            this.f34337d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.p pVar = skeleton.f34446c.get(this.f34337d);
            if (pVar.f34650b.A) {
                float[] fArr = this.f34359b;
                Color color = pVar.f34651c;
                if (f11 >= fArr[0]) {
                    float fM = m(f11);
                    if (f12 == 1.0f) {
                        color.f32883a = fM;
                        return;
                    }
                    if (mixBlend == MixBlend.setup) {
                        color.f32883a = pVar.f34649a.f34660d.f32883a;
                    }
                    float f13 = color.f32883a;
                    color.f32883a = f13 + ((fM - f13) * f12);
                    return;
                }
                Color color2 = pVar.f34649a.f34660d;
                int iOrdinal = mixBlend.ordinal();
                if (iOrdinal == 0) {
                    color.f32883a = color2.f32883a;
                } else {
                    if (iOrdinal != 1) {
                        return;
                    }
                    float f14 = color.f32883a;
                    color.f32883a = f14 + ((color2.f32883a - f14) * f12);
                }
            }
        }
    }

    public static class b0 extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34338d;

        public b0(int i10, int i11, int i12) {
            super(i10, i11, Property.rotate.ordinal() + "|" + i12);
            this.f34338d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34338d);
            if (bVar2.A) {
                bVar2.f34478g = n(f11, f12, mixBlend, bVar2.f34478g, bVar2.f34472a.f34422g);
            }
        }
    }

    public static class c extends j0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f34339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String[] f34340d;

        public c(int i10, int i11) {
            super(i10, Property.attachment.ordinal() + "|" + i11);
            this.f34339c = i11;
            this.f34340d = new String[i10];
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.p pVar = skeleton.f34446c.get(this.f34339c);
            if (pVar.f34650b.A) {
                if (mixDirection == MixDirection.out) {
                    if (mixBlend == MixBlend.setup) {
                        h(skeleton, pVar, pVar.f34649a.f34662f);
                        return;
                    }
                    return;
                }
                float[] fArr = this.f34359b;
                if (f11 >= fArr[0]) {
                    h(skeleton, pVar, this.f34340d[j0.f(fArr, f11)]);
                } else if (mixBlend == MixBlend.setup || mixBlend == MixBlend.first) {
                    h(skeleton, pVar, pVar.f34649a.f34662f);
                }
            }
        }

        public final void h(Skeleton skeleton, com.esotericsoftware.spine.p pVar, String str) {
            pVar.h(str == null ? null : skeleton.a(this.f34339c, str));
        }

        public void i(int i10, float f10, String str) {
            this.f34359b[i10] = f10;
            this.f34340d[i10] = str;
        }
    }

    public static class c0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34341d;

        public c0(int i10, int i11, int i12) {
            super(i10, i11, Property.scaleX.ordinal() + "|" + i12, Property.scaleY.ordinal() + "|" + i12);
            this.f34341d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34341d);
            if (bVar2.A) {
                float[] fArr = this.f34359b;
                if (f11 < fArr[0]) {
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        BoneData boneData = bVar2.f34472a;
                        bVar2.f34479h = boneData.f34423h;
                        bVar2.f34480i = boneData.f34424i;
                        return;
                    } else {
                        if (iOrdinal != 1) {
                            return;
                        }
                        float f13 = bVar2.f34479h;
                        BoneData boneData2 = bVar2.f34472a;
                        bVar2.f34479h = f13 + ((boneData2.f34423h - f13) * f12);
                        float f14 = bVar2.f34480i;
                        bVar2.f34480i = f14 + ((boneData2.f34424i - f14) * f12);
                        return;
                    }
                }
                int iG = j0.g(fArr, f11, 3);
                int i10 = (int) this.f34344c[iG / 3];
                if (i10 == 0) {
                    float f15 = fArr[iG];
                    float f16 = fArr[iG + 1];
                    float f17 = fArr[iG + 2];
                    float f18 = (f11 - f15) / (fArr[iG + 3] - f15);
                    float f19 = ((fArr[iG + 4] - f16) * f18) + f16;
                    fH = f17 + ((fArr[iG + 5] - f17) * f18);
                    fH2 = f19;
                } else if (i10 != 1) {
                    fH2 = h(f11, iG, 1, i10 - 2);
                    fH = h(f11, iG, 2, i10 + 16);
                } else {
                    float f20 = fArr[iG + 1];
                    fH = fArr[iG + 2];
                    fH2 = f20;
                }
                BoneData boneData3 = bVar2.f34472a;
                float f21 = boneData3.f34423h;
                float f22 = fH2 * f21;
                float f23 = boneData3.f34424i;
                float f24 = fH * f23;
                if (f12 == 1.0f) {
                    if (mixBlend == MixBlend.add) {
                        bVar2.f34479h += f22 - f21;
                        bVar2.f34480i += f24 - f23;
                        return;
                    } else {
                        bVar2.f34479h = f22;
                        bVar2.f34480i = f24;
                        return;
                    }
                }
                if (mixDirection != MixDirection.out) {
                    int iOrdinal2 = mixBlend.ordinal();
                    if (iOrdinal2 == 0) {
                        float fAbs = Math.abs(bVar2.f34472a.f34423h) * Math.signum(f22);
                        float fAbs2 = Math.abs(bVar2.f34472a.f34424i) * Math.signum(f24);
                        bVar2.f34479h = fAbs + ((f22 - fAbs) * f12);
                        bVar2.f34480i = fAbs2 + ((f24 - fAbs2) * f12);
                        return;
                    }
                    if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                        float fAbs3 = Math.abs(bVar2.f34479h) * Math.signum(f22);
                        float fAbs4 = Math.abs(bVar2.f34480i) * Math.signum(f24);
                        bVar2.f34479h = fAbs3 + ((f22 - fAbs3) * f12);
                        bVar2.f34480i = fAbs4 + ((f24 - fAbs4) * f12);
                        return;
                    }
                    if (iOrdinal2 != 3) {
                        return;
                    }
                    float f25 = bVar2.f34479h;
                    BoneData boneData4 = bVar2.f34472a;
                    bVar2.f34479h = f25 + ((f22 - boneData4.f34423h) * f12);
                    bVar2.f34480i += (f24 - boneData4.f34424i) * f12;
                    return;
                }
                int iOrdinal3 = mixBlend.ordinal();
                if (iOrdinal3 == 0) {
                    BoneData boneData5 = bVar2.f34472a;
                    float f26 = boneData5.f34423h;
                    float f27 = boneData5.f34424i;
                    bVar2.f34479h = f26 + (((Math.abs(f22) * Math.signum(f26)) - f26) * f12);
                    bVar2.f34480i = f27 + (((Math.abs(f24) * Math.signum(f27)) - f27) * f12);
                    return;
                }
                if (iOrdinal3 == 1 || iOrdinal3 == 2) {
                    float f28 = bVar2.f34479h;
                    float f29 = bVar2.f34480i;
                    bVar2.f34479h = f28 + (((Math.abs(f22) * Math.signum(f28)) - f28) * f12);
                    bVar2.f34480i = f29 + (((Math.abs(f24) * Math.signum(f29)) - f29) * f12);
                    return;
                }
                if (iOrdinal3 != 3) {
                    return;
                }
                float f30 = bVar2.f34479h;
                BoneData boneData6 = bVar2.f34472a;
                bVar2.f34479h = f30 + ((f22 - boneData6.f34423h) * f12);
                bVar2.f34480i += (f24 - boneData6.f34424i) * f12;
            }
        }
    }

    public static abstract class d extends f {
        public d(int i10, int i11, String str) {
            super(i10, i11, str);
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 2;
        }

        public float k(float f10, float f11, MixBlend mixBlend, float f12, float f13) {
            if (f10 >= this.f34359b[0]) {
                float fM = m(f10);
                return mixBlend == MixBlend.setup ? f13 + ((fM - f13) * f11) : f12 + ((fM - f12) * f11);
            }
            int iOrdinal = mixBlend.ordinal();
            if (iOrdinal != 0) {
                return iOrdinal != 1 ? f12 : f12 + ((f13 - f12) * f11);
            }
            return f13;
        }

        public float l(float f10, float f11, MixBlend mixBlend, float f12, float f13, float f14) {
            if (f10 >= this.f34359b[0]) {
                return mixBlend == MixBlend.setup ? f13 + ((f14 - f13) * f11) : f12 + ((f14 - f12) * f11);
            }
            int iOrdinal = mixBlend.ordinal();
            if (iOrdinal != 0) {
                return iOrdinal != 1 ? f12 : f12 + ((f13 - f12) * f11);
            }
            return f13;
        }

        public float m(float f10) {
            float[] fArr = this.f34359b;
            int length = fArr.length - 2;
            for (int i10 = 2; i10 <= length; i10 += 2) {
                if (fArr[i10] > f10) {
                    length = i10 - 2;
                    break;
                }
            }
            int i11 = (int) this.f34344c[length >> 1];
            if (i11 != 0) {
                return i11 != 1 ? h(f10, length, 1, i11 - 2) : fArr[length + 1];
            }
            float f11 = fArr[length];
            float f12 = fArr[length + 1];
            return f12 + (((f10 - f11) / (fArr[length + 2] - f11)) * (fArr[length + 3] - f12));
        }

        public float n(float f10, float f11, MixBlend mixBlend, float f12, float f13) {
            if (f10 < this.f34359b[0]) {
                int iOrdinal = mixBlend.ordinal();
                if (iOrdinal != 0) {
                    return iOrdinal != 1 ? f12 : f12 + ((f13 - f12) * f11);
                }
                return f13;
            }
            float fM = m(f10);
            int iOrdinal2 = mixBlend.ordinal();
            if (iOrdinal2 == 0) {
                return f13 + (fM * f11);
            }
            if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                fM += f13 - f12;
            }
            return f12 + (fM * f11);
        }

        public float o(float f10, float f11, MixBlend mixBlend, MixDirection mixDirection, float f12, float f13) {
            float fAbs;
            float fSignum;
            if (f10 < this.f34359b[0]) {
                int iOrdinal = mixBlend.ordinal();
                if (iOrdinal != 0) {
                    return iOrdinal != 1 ? f12 : f12 + ((f13 - f12) * f11);
                }
                return f13;
            }
            float fM = m(f10) * f13;
            if (f11 == 1.0f) {
                return mixBlend == MixBlend.add ? (f12 + fM) - f13 : fM;
            }
            if (mixDirection != MixDirection.out) {
                int iOrdinal2 = mixBlend.ordinal();
                if (iOrdinal2 == 0) {
                    fAbs = Math.abs(f13);
                    fSignum = Math.signum(fM);
                } else if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                    fAbs = Math.abs(f12);
                    fSignum = Math.signum(fM);
                }
                float f14 = fAbs * fSignum;
                return f14 + ((fM - f14) * f11);
            }
            int iOrdinal3 = mixBlend.ordinal();
            if (iOrdinal3 == 0) {
                return f13 + (((Math.abs(fM) * Math.signum(f13)) - f13) * f11);
            }
            if (iOrdinal3 == 1 || iOrdinal3 == 2) {
                return f12 + (((Math.abs(fM) * Math.signum(f12)) - f12) * f11);
            }
            return f12 + ((fM - f13) * f11);
        }

        public void p(int i10, float f10, float f11) {
            int i11 = i10 << 1;
            float[] fArr = this.f34359b;
            fArr[i11] = f10;
            fArr[i11 + 1] = f11;
        }
    }

    public static class d0 extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34342d;

        public d0(int i10, int i11, int i12) {
            super(i10, i11, Property.scaleX.ordinal() + "|" + i12);
            this.f34342d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34342d);
            if (bVar2.A) {
                bVar2.f34479h = o(f11, f12, mixBlend, mixDirection, bVar2.f34479h, bVar2.f34472a.f34423h);
            }
        }
    }

    public static abstract class e extends f {
        public e(int i10, int i11, String str, String str2) {
            super(i10, i11, str, str2);
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 3;
        }

        public void k(int i10, float f10, float f11, float f12) {
            int i11 = i10 * 3;
            float[] fArr = this.f34359b;
            fArr[i11] = f10;
            fArr[i11 + 1] = f11;
            fArr[i11 + 2] = f12;
        }
    }

    public static class e0 extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34343d;

        public e0(int i10, int i11, int i12) {
            super(i10, i11, Property.scaleY.ordinal() + "|" + i12);
            this.f34343d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34343d);
            if (bVar2.A) {
                bVar2.f34480i = o(f11, f12, mixBlend, mixDirection, bVar2.f34480i, bVar2.f34472a.f34424i);
            }
        }
    }

    public static abstract class f extends j0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f34344c;

        public f(int i10, int i11, String... strArr) {
            super(i10, strArr);
            float[] fArr = new float[(i11 * 18) + i10];
            this.f34344c = fArr;
            fArr[i10 - 1] = 1.0f;
        }

        public float h(float f10, int i10, int i11, int i12) {
            float[] fArr = this.f34344c;
            float f11 = fArr[i12];
            if (f11 > f10) {
                float[] fArr2 = this.f34359b;
                float f12 = fArr2[i10];
                float f13 = fArr2[i10 + i11];
                return f13 + (((f10 - f12) / (f11 - f12)) * (fArr[i12 + 1] - f13));
            }
            int i13 = i12 + 18;
            for (int i14 = i12 + 2; i14 < i13; i14 += 2) {
                float f14 = fArr[i14];
                if (f14 >= f10) {
                    float f15 = fArr[i14 - 2];
                    float f16 = fArr[i14 - 1];
                    return f16 + (((f10 - f15) / (f14 - f15)) * (fArr[i14 + 1] - f16));
                }
            }
            int iD = i10 + d();
            float f17 = fArr[i12 + 16];
            float f18 = fArr[i12 + 17];
            float[] fArr3 = this.f34359b;
            return f18 + (((f10 - f17) / (fArr3[iD] - f17)) * (fArr3[iD + i11] - f18));
        }

        public void i(int i10, int i11, int i12, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
            float[] fArr = this.f34344c;
            int iC = c() + (i10 * 18);
            if (i12 == 0) {
                fArr[i11] = iC + 2;
            }
            float f18 = ((f10 - (f12 * 2.0f)) + f14) * 0.03f;
            float f19 = ((f11 - (f13 * 2.0f)) + f15) * 0.03f;
            float f20 = ((((f12 - f14) * 3.0f) - f10) + f16) * 0.006f;
            float f21 = ((((f13 - f15) * 3.0f) - f11) + f17) * 0.006f;
            float f22 = (f18 * 2.0f) + f20;
            float f23 = (2.0f * f19) + f21;
            float f24 = ((f12 - f10) * 0.3f) + f18 + (f20 * 0.16666667f);
            float f25 = ((f13 - f11) * 0.3f) + f19 + (0.16666667f * f21);
            float f26 = f10 + f24;
            float f27 = f11 + f25;
            int i13 = iC + 18;
            while (iC < i13) {
                fArr[iC] = f26;
                fArr[iC + 1] = f27;
                f24 += f22;
                f25 += f23;
                f22 += f20;
                f23 += f21;
                f26 += f24;
                f27 += f25;
                iC += 2;
            }
        }

        public void j(int i10) {
            this.f34344c[i10] = 1.0f;
        }
    }

    public static class f0 extends j0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f34345c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final l4.f f34346d;

        /* JADX WARN: Multi-variable type inference failed */
        public f0(int i10, int i11, l4.b bVar) {
            StringBuilder sb = new StringBuilder();
            sb.append(Property.sequence.ordinal());
            sb.append("|");
            sb.append(i11);
            sb.append("|");
            l4.f fVar = (l4.f) bVar;
            sb.append(fVar.a().b());
            super(i10, sb.toString());
            this.f34345c = i11;
            this.f34346d = fVar;
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0098 A[PHI: r5 r9
  0x0098: PHI (r5v9 int) = (r5v7 int), (r5v11 int) binds: [B:49:0x00b4, B:40:0x0096] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r9v5 int) = (r9v2 int), (r9v6 int) binds: [B:49:0x00b4, B:40:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:42:0x009b A[PHI: r9
  0x009b: PHI (r9v4 int) = (r9v2 int), (r9v6 int) binds: [B:49:0x00b4, B:40:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            Sequence sequenceA;
            int i10;
            int i11;
            com.esotericsoftware.spine.p pVar = skeleton.f34446c.get(this.f34345c);
            if (pVar.f34650b.A) {
                Object obj = pVar.f34653e;
                if ((obj == this.f34346d || ((obj instanceof l4.l) && ((l4.l) obj).h() == this.f34346d)) && (sequenceA = ((l4.f) obj).a()) != null) {
                    if (mixDirection == MixDirection.out) {
                        if (mixBlend == MixBlend.setup) {
                            pVar.i(-1);
                            return;
                        }
                        return;
                    }
                    float[] fArr = this.f34359b;
                    if (f11 < fArr[0]) {
                        if (mixBlend == MixBlend.setup || mixBlend == MixBlend.first) {
                            pVar.i(-1);
                            return;
                        }
                        return;
                    }
                    int iG = j0.g(fArr, f11, 3);
                    float f13 = fArr[iG];
                    int i12 = (int) fArr[iG + 1];
                    float f14 = fArr[iG + 2];
                    int iMin = i12 >> 4;
                    int length = sequenceA.d().length;
                    Sequence.SequenceMode sequenceMode = Sequence.SequenceMode.values[i12 & 15];
                    if (sequenceMode != Sequence.SequenceMode.hold) {
                        iMin = (int) (iMin + ((f11 - f13) / f14) + 1.0E-4f);
                        switch (a.f34335a[sequenceMode.ordinal()]) {
                            case 1:
                                iMin = Math.min(length - 1, iMin);
                                break;
                            case 2:
                                iMin %= length;
                                break;
                            case 3:
                                i10 = (length << 1) - 2;
                                i11 = i10 != 0 ? iMin % i10 : 0;
                                if (i11 < length) {
                                    iMin = i11;
                                } else {
                                    iMin = i10 - i11;
                                }
                                break;
                            case 4:
                                iMin = Math.max((length - 1) - iMin, 0);
                                break;
                            case 5:
                                iMin = (length - 1) - (iMin % length);
                                break;
                            case 6:
                                i10 = (length << 1) - 2;
                                i11 = i10 != 0 ? ((iMin + length) - 1) % i10 : 0;
                                if (i11 < length) {
                                    iMin = i11;
                                } else {
                                    iMin = i10 - i11;
                                }
                                break;
                        }
                    }
                    pVar.i(iMin);
                }
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 3;
        }

        public void h(int i10, float f10, Sequence.SequenceMode sequenceMode, int i11, float f11) {
            int i12 = i10 * 3;
            float[] fArr = this.f34359b;
            fArr[i12] = f10;
            fArr[i12 + 1] = sequenceMode.ordinal() | (i11 << 4);
            this.f34359b[i12 + 2] = f11;
        }
    }

    public static class g extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34347d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final l4.l f34348e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float[][] f34349f;

        public g(int i10, int i11, int i12, l4.l lVar) {
            super(i10, i11, Property.deform.ordinal() + "|" + i12 + "|" + lVar.g());
            this.f34347d = i12;
            this.f34348e = lVar;
            this.f34349f = new float[i10][];
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.p pVar = skeleton.f34446c.get(this.f34347d);
            if (pVar.f34650b.A) {
                l4.b bVar2 = pVar.f34653e;
                if (bVar2 instanceof l4.l) {
                    l4.l lVar = (l4.l) bVar2;
                    if (lVar.h() != this.f34348e) {
                        return;
                    }
                    com.badlogic.gdx.utils.o oVar = pVar.f34655g;
                    if (oVar.f33693b == 0) {
                        mixBlend = MixBlend.setup;
                    }
                    float[][] fArr = this.f34349f;
                    int i10 = 0;
                    int length = fArr[0].length;
                    float[] fArr2 = this.f34359b;
                    if (f11 < fArr2[0]) {
                        int iOrdinal = mixBlend.ordinal();
                        if (iOrdinal == 0) {
                            oVar.e();
                            return;
                        }
                        if (iOrdinal != 1) {
                            return;
                        }
                        if (f12 == 1.0f) {
                            oVar.e();
                            return;
                        }
                        float[] fArrL = oVar.l(length);
                        if (lVar.f() != null) {
                            float f13 = 1.0f - f12;
                            while (i10 < length) {
                                fArrL[i10] = fArrL[i10] * f13;
                                i10++;
                            }
                            return;
                        }
                        float[] fArrI = lVar.i();
                        while (i10 < length) {
                            float f14 = fArrL[i10];
                            fArrL[i10] = f14 + ((fArrI[i10] - f14) * f12);
                            i10++;
                        }
                        return;
                    }
                    float[] fArrL2 = oVar.l(length);
                    if (f11 >= fArr2[fArr2.length - 1]) {
                        float[] fArr3 = fArr[fArr2.length - 1];
                        if (f12 == 1.0f) {
                            if (mixBlend != MixBlend.add) {
                                m4.b.a(fArr3, 0, fArrL2, 0, length);
                                return;
                            }
                            if (lVar.f() != null) {
                                while (i10 < length) {
                                    fArrL2[i10] = fArrL2[i10] + fArr3[i10];
                                    i10++;
                                }
                                return;
                            } else {
                                float[] fArrI2 = lVar.i();
                                while (i10 < length) {
                                    fArrL2[i10] = fArrL2[i10] + (fArr3[i10] - fArrI2[i10]);
                                    i10++;
                                }
                                return;
                            }
                        }
                        int iOrdinal2 = mixBlend.ordinal();
                        if (iOrdinal2 == 0) {
                            if (lVar.f() != null) {
                                while (i10 < length) {
                                    fArrL2[i10] = fArr3[i10] * f12;
                                    i10++;
                                }
                                return;
                            } else {
                                float[] fArrI3 = lVar.i();
                                while (i10 < length) {
                                    float f15 = fArrI3[i10];
                                    fArrL2[i10] = f15 + ((fArr3[i10] - f15) * f12);
                                    i10++;
                                }
                                return;
                            }
                        }
                        if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                            while (i10 < length) {
                                float f16 = fArrL2[i10];
                                fArrL2[i10] = f16 + ((fArr3[i10] - f16) * f12);
                                i10++;
                            }
                            return;
                        }
                        if (iOrdinal2 != 3) {
                            return;
                        }
                        if (lVar.f() != null) {
                            while (i10 < length) {
                                fArrL2[i10] = fArrL2[i10] + (fArr3[i10] * f12);
                                i10++;
                            }
                            return;
                        } else {
                            float[] fArrI4 = lVar.i();
                            while (i10 < length) {
                                fArrL2[i10] = fArrL2[i10] + ((fArr3[i10] - fArrI4[i10]) * f12);
                                i10++;
                            }
                            return;
                        }
                    }
                    int iF = j0.f(fArr2, f11);
                    float fK = k(f11, iF);
                    float[] fArr4 = fArr[iF];
                    float[] fArr5 = fArr[iF + 1];
                    if (f12 == 1.0f) {
                        if (mixBlend != MixBlend.add) {
                            while (i10 < length) {
                                float f17 = fArr4[i10];
                                fArrL2[i10] = f17 + ((fArr5[i10] - f17) * fK);
                                i10++;
                            }
                            return;
                        }
                        if (lVar.f() != null) {
                            while (i10 < length) {
                                float f18 = fArr4[i10];
                                fArrL2[i10] = fArrL2[i10] + f18 + ((fArr5[i10] - f18) * fK);
                                i10++;
                            }
                            return;
                        }
                        float[] fArrI5 = lVar.i();
                        while (i10 < length) {
                            float f19 = fArr4[i10];
                            fArrL2[i10] = fArrL2[i10] + ((f19 + ((fArr5[i10] - f19) * fK)) - fArrI5[i10]);
                            i10++;
                        }
                        return;
                    }
                    int iOrdinal3 = mixBlend.ordinal();
                    if (iOrdinal3 == 0) {
                        if (lVar.f() != null) {
                            while (i10 < length) {
                                float f20 = fArr4[i10];
                                fArrL2[i10] = (f20 + ((fArr5[i10] - f20) * fK)) * f12;
                                i10++;
                            }
                            return;
                        }
                        float[] fArrI6 = lVar.i();
                        while (i10 < length) {
                            float f21 = fArr4[i10];
                            float f22 = fArrI6[i10];
                            fArrL2[i10] = f22 + (((f21 + ((fArr5[i10] - f21) * fK)) - f22) * f12);
                            i10++;
                        }
                        return;
                    }
                    if (iOrdinal3 == 1 || iOrdinal3 == 2) {
                        while (i10 < length) {
                            float f23 = fArr4[i10];
                            float f24 = fArrL2[i10];
                            fArrL2[i10] = f24 + (((f23 + ((fArr5[i10] - f23) * fK)) - f24) * f12);
                            i10++;
                        }
                        return;
                    }
                    if (iOrdinal3 != 3) {
                        return;
                    }
                    if (lVar.f() != null) {
                        while (i10 < length) {
                            float f25 = fArr4[i10];
                            fArrL2[i10] = fArrL2[i10] + ((f25 + ((fArr5[i10] - f25) * fK)) * f12);
                            i10++;
                        }
                        return;
                    }
                    float[] fArrI7 = lVar.i();
                    while (i10 < length) {
                        float f26 = fArr4[i10];
                        fArrL2[i10] = fArrL2[i10] + (((f26 + ((fArr5[i10] - f26) * fK)) - fArrI7[i10]) * f12);
                        i10++;
                    }
                }
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int c() {
            return this.f34359b.length;
        }

        @Override // com.esotericsoftware.spine.Animation.f
        public void i(int i10, int i11, int i12, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
            float[] fArr = this.f34344c;
            int iC = c() + (i10 * 18);
            if (i12 == 0) {
                fArr[i11] = iC + 2;
            }
            float f18 = ((f10 - (f12 * 2.0f)) + f14) * 0.03f;
            float f19 = (0.03f * f15) - (0.06f * f13);
            float f20 = ((((f12 - f14) * 3.0f) - f10) + f16) * 0.006f;
            float f21 = ((f13 - f15) + 0.33333334f) * 0.018f;
            float f22 = (f18 * 2.0f) + f20;
            float f23 = (2.0f * f19) + f21;
            float f24 = ((f12 - f10) * 0.3f) + f18 + (f20 * 0.16666667f);
            float f25 = (f13 * 0.3f) + f19 + (0.16666667f * f21);
            float f26 = f10 + f24;
            int i13 = iC + 18;
            float f27 = f25;
            while (iC < i13) {
                fArr[iC] = f26;
                fArr[iC + 1] = f25;
                f24 += f22;
                f27 += f23;
                f22 += f20;
                f23 += f21;
                f26 += f24;
                f25 += f27;
                iC += 2;
            }
        }

        public final float k(float f10, int i10) {
            float[] fArr = this.f34344c;
            int i11 = (int) fArr[i10];
            if (i11 == 0) {
                float[] fArr2 = this.f34359b;
                float f11 = fArr2[i10];
                return (f10 - f11) / (fArr2[i10 + d()] - f11);
            }
            if (i11 == 1) {
                return 0.0f;
            }
            float f12 = fArr[i11 - 2];
            if (f12 > f10) {
                float f13 = this.f34359b[i10];
                return (fArr[i11 - 1] * (f10 - f13)) / (f12 - f13);
            }
            int i12 = i11 + 16;
            for (int i13 = i11; i13 < i12; i13 += 2) {
                float f14 = fArr[i13];
                if (f14 >= f10) {
                    float f15 = fArr[i13 - 2];
                    float f16 = fArr[i13 - 1];
                    return f16 + (((f10 - f15) / (f14 - f15)) * (fArr[i13 + 1] - f16));
                }
            }
            float f17 = fArr[i11 + 14];
            float f18 = fArr[i11 + 15];
            return f18 + (((1.0f - f18) * (f10 - f17)) / (this.f34359b[i10 + d()] - f17));
        }

        public void l(int i10, float f10, float[] fArr) {
            this.f34359b[i10] = f10;
            this.f34349f[i10] = fArr;
        }
    }

    public static class g0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34350d;

        public g0(int i10, int i11, int i12) {
            super(i10, i11, Property.shearX.ordinal() + "|" + i12, Property.shearY.ordinal() + "|" + i12);
            this.f34350d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34350d);
            if (bVar2.A) {
                float[] fArr = this.f34359b;
                if (f11 < fArr[0]) {
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        BoneData boneData = bVar2.f34472a;
                        bVar2.f34481j = boneData.f34425j;
                        bVar2.f34482k = boneData.f34426k;
                        return;
                    } else {
                        if (iOrdinal != 1) {
                            return;
                        }
                        float f13 = bVar2.f34481j;
                        BoneData boneData2 = bVar2.f34472a;
                        bVar2.f34481j = f13 + ((boneData2.f34425j - f13) * f12);
                        float f14 = bVar2.f34482k;
                        bVar2.f34482k = f14 + ((boneData2.f34426k - f14) * f12);
                        return;
                    }
                }
                int iG = j0.g(fArr, f11, 3);
                int i10 = (int) this.f34344c[iG / 3];
                if (i10 == 0) {
                    float f15 = fArr[iG];
                    float f16 = fArr[iG + 1];
                    float f17 = fArr[iG + 2];
                    float f18 = (f11 - f15) / (fArr[iG + 3] - f15);
                    float f19 = ((fArr[iG + 4] - f16) * f18) + f16;
                    fH = f17 + ((fArr[iG + 5] - f17) * f18);
                    fH2 = f19;
                } else if (i10 != 1) {
                    fH2 = h(f11, iG, 1, i10 - 2);
                    fH = h(f11, iG, 2, i10 + 16);
                } else {
                    float f20 = fArr[iG + 1];
                    fH = fArr[iG + 2];
                    fH2 = f20;
                }
                int iOrdinal2 = mixBlend.ordinal();
                if (iOrdinal2 == 0) {
                    BoneData boneData3 = bVar2.f34472a;
                    bVar2.f34481j = boneData3.f34425j + (fH2 * f12);
                    bVar2.f34482k = boneData3.f34426k + (fH * f12);
                } else {
                    if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            return;
                        }
                        bVar2.f34481j += fH2 * f12;
                        bVar2.f34482k += fH * f12;
                        return;
                    }
                    float f21 = bVar2.f34481j;
                    BoneData boneData4 = bVar2.f34472a;
                    bVar2.f34481j = f21 + (((boneData4.f34425j + fH2) - f21) * f12);
                    float f22 = bVar2.f34482k;
                    bVar2.f34482k = f22 + (((boneData4.f34426k + fH) - f22) * f12);
                }
            }
        }
    }

    public static class h extends j0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String[] f34351d = {Integer.toString(Property.drawOrder.ordinal())};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[][] f34352c;

        public h(int i10) {
            super(i10, f34351d);
            this.f34352c = new int[i10][];
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            if (mixDirection == MixDirection.out) {
                if (mixBlend == MixBlend.setup) {
                    com.badlogic.gdx.utils.b<com.esotericsoftware.spine.p> bVar2 = skeleton.f34446c;
                    m4.b.a(bVar2.f33588a, 0, skeleton.f34447d.f33588a, 0, bVar2.f33589b);
                    return;
                }
                return;
            }
            float[] fArr = this.f34359b;
            if (f11 < fArr[0]) {
                if (mixBlend == MixBlend.setup || mixBlend == MixBlend.first) {
                    com.badlogic.gdx.utils.b<com.esotericsoftware.spine.p> bVar3 = skeleton.f34446c;
                    m4.b.a(bVar3.f33588a, 0, skeleton.f34447d.f33588a, 0, bVar3.f33589b);
                    return;
                }
                return;
            }
            int[] iArr = this.f34352c[j0.f(fArr, f11)];
            if (iArr == null) {
                com.badlogic.gdx.utils.b<com.esotericsoftware.spine.p> bVar4 = skeleton.f34446c;
                m4.b.a(bVar4.f33588a, 0, skeleton.f34447d.f33588a, 0, bVar4.f33589b);
                return;
            }
            com.esotericsoftware.spine.p[] pVarArr = skeleton.f34446c.f33588a;
            com.esotericsoftware.spine.p[] pVarArr2 = skeleton.f34447d.f33588a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                pVarArr2[i10] = pVarArr[iArr[i10]];
            }
        }

        public void h(int i10, float f10, int[] iArr) {
            this.f34359b[i10] = f10;
            this.f34352c[i10] = iArr;
        }
    }

    public static class h0 extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34353d;

        public h0(int i10, int i11, int i12) {
            super(i10, i11, Property.shearX.ordinal() + "|" + i12);
            this.f34353d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34353d);
            if (bVar2.A) {
                bVar2.f34481j = n(f11, f12, mixBlend, bVar2.f34481j, bVar2.f34472a.f34425j);
            }
        }
    }

    public static class i extends j0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String[] f34354d = {Integer.toString(Property.event.ordinal())};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.esotericsoftware.spine.d[] f34355c;

        public i(int i10) {
            super(i10, f34354d);
            this.f34355c = new com.esotericsoftware.spine.d[i10];
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float f13;
            if (bVar == null) {
                return;
            }
            float[] fArr = this.f34359b;
            int length = fArr.length;
            if (f10 > f11) {
                a(skeleton, f10, 2.1474836E9f, bVar, f12, mixBlend, mixDirection);
                f13 = -1.0f;
            } else if (f10 >= fArr[length - 1]) {
                return;
            } else {
                f13 = f10;
            }
            int i10 = 0;
            float f14 = fArr[0];
            if (f11 < f14) {
                return;
            }
            if (f13 >= f14) {
                int iF = j0.f(fArr, f13) + 1;
                float f15 = fArr[iF];
                while (iF > 0 && fArr[iF - 1] == f15) {
                    iF--;
                }
                i10 = iF;
            }
            while (i10 < length && f11 >= fArr[i10]) {
                bVar.a(this.f34355c[i10]);
                i10++;
            }
        }

        public void h(int i10, com.esotericsoftware.spine.d dVar) {
            this.f34359b[i10] = dVar.f34508g;
            this.f34355c[i10] = dVar;
        }
    }

    public static class i0 extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34356d;

        public i0(int i10, int i11, int i12) {
            super(i10, i11, Property.shearY.ordinal() + "|" + i12);
            this.f34356d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34356d);
            if (bVar2.A) {
                bVar2.f34482k = n(f11, f12, mixBlend, bVar2.f34482k, bVar2.f34472a.f34426k);
            }
        }
    }

    public static class j extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34357d;

        public j(int i10, int i11, int i12) {
            super(i10, i11, Property.ikConstraint.ordinal() + "|" + i12);
            this.f34357d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            com.esotericsoftware.spine.f fVar = skeleton.f34448e.get(this.f34357d);
            if (fVar.f34524i) {
                float[] fArr = this.f34359b;
                if (f11 < fArr[0]) {
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        com.esotericsoftware.spine.g gVar = fVar.f34516a;
                        fVar.f34522g = gVar.f34532j;
                        fVar.f34523h = gVar.f34533k;
                        fVar.f34519d = gVar.f34528f;
                        fVar.f34520e = gVar.f34529g;
                        fVar.f34521f = gVar.f34530h;
                        return;
                    }
                    if (iOrdinal != 1) {
                        return;
                    }
                    float f13 = fVar.f34522g;
                    com.esotericsoftware.spine.g gVar2 = fVar.f34516a;
                    fVar.f34522g = f13 + ((gVar2.f34532j - f13) * f12);
                    float f14 = fVar.f34523h;
                    fVar.f34523h = f14 + ((gVar2.f34533k - f14) * f12);
                    fVar.f34519d = gVar2.f34528f;
                    fVar.f34520e = gVar2.f34529g;
                    fVar.f34521f = gVar2.f34530h;
                    return;
                }
                int iG = j0.g(fArr, f11, 6);
                int i10 = (int) this.f34344c[iG / 6];
                if (i10 == 0) {
                    float f15 = fArr[iG];
                    float f16 = fArr[iG + 1];
                    float f17 = fArr[iG + 2];
                    float f18 = (f11 - f15) / (fArr[iG + 6] - f15);
                    fH = f16 + ((fArr[iG + 7] - f16) * f18);
                    fH2 = f17 + ((fArr[iG + 8] - f17) * f18);
                } else if (i10 != 1) {
                    fH = h(f11, iG, 1, i10 - 2);
                    fH2 = h(f11, iG, 2, i10 + 16);
                } else {
                    fH = fArr[iG + 1];
                    fH2 = fArr[iG + 2];
                }
                if (mixBlend != MixBlend.setup) {
                    float f19 = fVar.f34522g;
                    fVar.f34522g = f19 + ((fH - f19) * f12);
                    float f20 = fVar.f34523h;
                    fVar.f34523h = f20 + ((fH2 - f20) * f12);
                    if (mixDirection == MixDirection.in) {
                        fVar.f34519d = (int) fArr[iG + 3];
                        fVar.f34520e = fArr[iG + 4] != 0.0f;
                        fVar.f34521f = fArr[iG + 5] != 0.0f;
                        return;
                    }
                    return;
                }
                com.esotericsoftware.spine.g gVar3 = fVar.f34516a;
                float f21 = gVar3.f34532j;
                fVar.f34522g = f21 + ((fH - f21) * f12);
                float f22 = gVar3.f34533k;
                fVar.f34523h = f22 + ((fH2 - f22) * f12);
                if (mixDirection == MixDirection.out) {
                    fVar.f34519d = gVar3.f34528f;
                    fVar.f34520e = gVar3.f34529g;
                    fVar.f34521f = gVar3.f34530h;
                } else {
                    fVar.f34519d = (int) fArr[iG + 3];
                    fVar.f34520e = fArr[iG + 4] != 0.0f;
                    fVar.f34521f = fArr[iG + 5] != 0.0f;
                }
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 6;
        }

        public void k(int i10, float f10, float f11, float f12, int i11, boolean z10, boolean z11) {
            int i12 = i10 * 6;
            float[] fArr = this.f34359b;
            fArr[i12] = f10;
            fArr[i12 + 1] = f11;
            fArr[i12 + 2] = f12;
            fArr[i12 + 3] = i11;
            int i13 = i12 + 4;
            float f13 = 0.0f;
            fArr[i13] = z10 ? 1.0f : 0.0f;
            int i14 = i12 + 5;
            if (z11) {
                f13 = 1.0f;
            }
            fArr[i14] = f13;
        }
    }

    public static abstract class j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f34358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f34359b;

        public j0(int i10, String... strArr) {
            if (strArr == null) {
                throw new IllegalArgumentException("propertyIds cannot be null.");
            }
            this.f34358a = strArr;
            this.f34359b = new float[i10 * d()];
        }

        public static int f(float[] fArr, float f10) {
            int length = fArr.length;
            for (int i10 = 1; i10 < length; i10++) {
                if (fArr[i10] > f10) {
                    return i10 - 1;
                }
            }
            return length - 1;
        }

        public static int g(float[] fArr, float f10, int i10) {
            int length = fArr.length;
            int i11 = i10;
            while (i11 < length) {
                if (fArr[i11] > f10) {
                    return i11 - i10;
                }
                i11 += i10;
            }
            return length - i10;
        }

        public abstract void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection);

        public float b() {
            float[] fArr = this.f34359b;
            return fArr[fArr.length - d()];
        }

        public int c() {
            return this.f34359b.length / d();
        }

        public int d() {
            return 1;
        }

        public String[] e() {
            return this.f34358a;
        }
    }

    public static class k extends j0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f34360c;

        public k(int i10, int i11) {
            super(i10, Property.inherit.ordinal() + "|" + i11);
            this.f34360c = i11;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34360c);
            if (bVar2.A) {
                if (mixDirection == MixDirection.out) {
                    if (mixBlend == MixBlend.setup) {
                        bVar2.f34496y = bVar2.f34472a.f34427l;
                        return;
                    }
                    return;
                }
                float[] fArr = this.f34359b;
                if (f11 >= fArr[0]) {
                    bVar2.f34496y = BoneData.Inherit.values[(int) fArr[j0.g(fArr, f11, 2) + 1]];
                } else if (mixBlend == MixBlend.setup || mixBlend == MixBlend.first) {
                    bVar2.f34496y = bVar2.f34472a.f34427l;
                }
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 2;
        }

        public void h(int i10, float f10, BoneData.Inherit inherit) {
            int i11 = i10 * 2;
            float[] fArr = this.f34359b;
            fArr[i11] = f10;
            fArr[i11 + 1] = inherit.ordinal();
        }
    }

    public static class k0 extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34361d;

        public k0(int i10, int i11, int i12) {
            super(i10, i11, Property.transformConstraint.ordinal() + "|" + i12);
            this.f34361d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            float fH3;
            float fH4;
            float fH5;
            float fH6;
            com.esotericsoftware.spine.r rVar = skeleton.f34449f.get(this.f34361d);
            if (rVar.f34674j) {
                float[] fArr = this.f34359b;
                if (f11 < fArr[0]) {
                    com.esotericsoftware.spine.s sVar = rVar.f34665a;
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        rVar.f34668d = sVar.f34678f;
                        rVar.f34669e = sVar.f34679g;
                        rVar.f34670f = sVar.f34680h;
                        rVar.f34671g = sVar.f34681i;
                        rVar.f34672h = sVar.f34682j;
                        rVar.f34673i = sVar.f34683k;
                        return;
                    }
                    if (iOrdinal != 1) {
                        return;
                    }
                    float f13 = rVar.f34668d;
                    rVar.f34668d = f13 + ((sVar.f34678f - f13) * f12);
                    float f14 = rVar.f34669e;
                    rVar.f34669e = f14 + ((sVar.f34679g - f14) * f12);
                    float f15 = rVar.f34670f;
                    rVar.f34670f = f15 + ((sVar.f34680h - f15) * f12);
                    float f16 = rVar.f34671g;
                    rVar.f34671g = f16 + ((sVar.f34681i - f16) * f12);
                    float f17 = rVar.f34672h;
                    rVar.f34672h = f17 + ((sVar.f34682j - f17) * f12);
                    float f18 = rVar.f34673i;
                    rVar.f34673i = f18 + ((sVar.f34683k - f18) * f12);
                    return;
                }
                int iG = j0.g(fArr, f11, 7);
                int i10 = (int) this.f34344c[iG / 7];
                if (i10 == 0) {
                    float f19 = fArr[iG];
                    float f20 = fArr[iG + 1];
                    float f21 = fArr[iG + 2];
                    float f22 = fArr[iG + 3];
                    float f23 = fArr[iG + 4];
                    float f24 = fArr[iG + 5];
                    float f25 = fArr[iG + 6];
                    float f26 = (f11 - f19) / (fArr[iG + 7] - f19);
                    float f27 = ((fArr[iG + 8] - f20) * f26) + f20;
                    float f28 = ((fArr[iG + 9] - f21) * f26) + f21;
                    fH = f22 + ((fArr[iG + 10] - f22) * f26);
                    fH2 = f23 + ((fArr[iG + 11] - f23) * f26);
                    fH3 = f24 + ((fArr[iG + 12] - f24) * f26);
                    fH4 = f25 + ((fArr[iG + 13] - f25) * f26);
                    fH5 = f27;
                    fH6 = f28;
                } else if (i10 != 1) {
                    fH5 = h(f11, iG, 1, i10 - 2);
                    fH6 = h(f11, iG, 2, i10 + 16);
                    fH = h(f11, iG, 3, i10 + 34);
                    fH2 = h(f11, iG, 4, i10 + 52);
                    fH3 = h(f11, iG, 5, i10 + 70);
                    fH4 = h(f11, iG, 6, i10 + 88);
                } else {
                    float f29 = fArr[iG + 1];
                    fH6 = fArr[iG + 2];
                    fH = fArr[iG + 3];
                    fH2 = fArr[iG + 4];
                    fH3 = fArr[iG + 5];
                    fH4 = fArr[iG + 6];
                    fH5 = f29;
                }
                if (mixBlend != MixBlend.setup) {
                    float f30 = rVar.f34668d;
                    rVar.f34668d = f30 + ((fH5 - f30) * f12);
                    float f31 = rVar.f34669e;
                    rVar.f34669e = f31 + ((fH6 - f31) * f12);
                    float f32 = rVar.f34670f;
                    rVar.f34670f = f32 + ((fH - f32) * f12);
                    float f33 = rVar.f34671g;
                    rVar.f34671g = f33 + ((fH2 - f33) * f12);
                    float f34 = rVar.f34672h;
                    rVar.f34672h = f34 + ((fH3 - f34) * f12);
                    float f35 = rVar.f34673i;
                    rVar.f34673i = f35 + ((fH4 - f35) * f12);
                    return;
                }
                com.esotericsoftware.spine.s sVar2 = rVar.f34665a;
                float f36 = sVar2.f34678f;
                rVar.f34668d = f36 + ((fH5 - f36) * f12);
                float f37 = sVar2.f34679g;
                rVar.f34669e = f37 + ((fH6 - f37) * f12);
                float f38 = sVar2.f34680h;
                rVar.f34670f = f38 + ((fH - f38) * f12);
                float f39 = sVar2.f34681i;
                rVar.f34671g = f39 + ((fH2 - f39) * f12);
                float f40 = sVar2.f34682j;
                rVar.f34672h = f40 + ((fH3 - f40) * f12);
                float f41 = sVar2.f34683k;
                rVar.f34673i = f41 + ((fH4 - f41) * f12);
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 7;
        }

        public void k(int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
            int i11 = i10 * 7;
            float[] fArr = this.f34359b;
            fArr[i11] = f10;
            fArr[i11 + 1] = f11;
            fArr[i11 + 2] = f12;
            fArr[i11 + 3] = f13;
            fArr[i11 + 4] = f14;
            fArr[i11 + 5] = f15;
            fArr[i11 + 6] = f16;
        }
    }

    public static class l extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34362d;

        public l(int i10, int i11, int i12) {
            super(i10, i11, Property.pathConstraintMix.ordinal() + "|" + i12);
            this.f34362d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            float fH3;
            com.esotericsoftware.spine.h hVar = skeleton.f34450g.get(this.f34362d);
            if (hVar.f34542i) {
                float[] fArr = this.f34359b;
                if (f11 < fArr[0]) {
                    PathConstraintData pathConstraintData = hVar.f34534a;
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        hVar.f34539f = pathConstraintData.f34440l;
                        hVar.f34540g = pathConstraintData.f34441m;
                        hVar.f34541h = pathConstraintData.f34442n;
                        return;
                    } else {
                        if (iOrdinal != 1) {
                            return;
                        }
                        float f13 = hVar.f34539f;
                        hVar.f34539f = f13 + ((pathConstraintData.f34440l - f13) * f12);
                        float f14 = hVar.f34540g;
                        hVar.f34540g = f14 + ((pathConstraintData.f34441m - f14) * f12);
                        float f15 = hVar.f34541h;
                        hVar.f34541h = f15 + ((pathConstraintData.f34442n - f15) * f12);
                        return;
                    }
                }
                int iG = j0.g(fArr, f11, 4);
                int i10 = (int) this.f34344c[iG >> 2];
                if (i10 == 0) {
                    float f16 = fArr[iG];
                    float f17 = fArr[iG + 1];
                    float f18 = fArr[iG + 2];
                    float f19 = fArr[iG + 3];
                    float f20 = (f11 - f16) / (fArr[iG + 4] - f16);
                    float f21 = ((fArr[iG + 5] - f17) * f20) + f17;
                    float f22 = ((fArr[iG + 6] - f18) * f20) + f18;
                    fH = f19 + ((fArr[iG + 7] - f19) * f20);
                    fH2 = f21;
                    fH3 = f22;
                } else if (i10 != 1) {
                    fH2 = h(f11, iG, 1, i10 - 2);
                    fH3 = h(f11, iG, 2, i10 + 16);
                    fH = h(f11, iG, 3, i10 + 34);
                } else {
                    float f23 = fArr[iG + 1];
                    fH3 = fArr[iG + 2];
                    fH = fArr[iG + 3];
                    fH2 = f23;
                }
                if (mixBlend != MixBlend.setup) {
                    float f24 = hVar.f34539f;
                    hVar.f34539f = f24 + ((fH2 - f24) * f12);
                    float f25 = hVar.f34540g;
                    hVar.f34540g = f25 + ((fH3 - f25) * f12);
                    float f26 = hVar.f34541h;
                    hVar.f34541h = f26 + ((fH - f26) * f12);
                    return;
                }
                PathConstraintData pathConstraintData2 = hVar.f34534a;
                float f27 = pathConstraintData2.f34440l;
                hVar.f34539f = f27 + ((fH2 - f27) * f12);
                float f28 = pathConstraintData2.f34441m;
                hVar.f34540g = f28 + ((fH3 - f28) * f12);
                float f29 = pathConstraintData2.f34442n;
                hVar.f34541h = f29 + ((fH - f29) * f12);
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 4;
        }

        public void k(int i10, float f10, float f11, float f12, float f13) {
            int i11 = i10 << 2;
            float[] fArr = this.f34359b;
            fArr[i11] = f10;
            fArr[i11 + 1] = f11;
            fArr[i11 + 2] = f12;
            fArr[i11 + 3] = f13;
        }
    }

    public static class l0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34363d;

        public l0(int i10, int i11, int i12) {
            super(i10, i11, Property.x.ordinal() + "|" + i12, Property.y.ordinal() + "|" + i12);
            this.f34363d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34363d);
            if (bVar2.A) {
                float[] fArr = this.f34359b;
                if (f11 < fArr[0]) {
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        BoneData boneData = bVar2.f34472a;
                        bVar2.f34476e = boneData.f34420e;
                        bVar2.f34477f = boneData.f34421f;
                        return;
                    } else {
                        if (iOrdinal != 1) {
                            return;
                        }
                        float f13 = bVar2.f34476e;
                        BoneData boneData2 = bVar2.f34472a;
                        bVar2.f34476e = f13 + ((boneData2.f34420e - f13) * f12);
                        float f14 = bVar2.f34477f;
                        bVar2.f34477f = f14 + ((boneData2.f34421f - f14) * f12);
                        return;
                    }
                }
                int iG = j0.g(fArr, f11, 3);
                int i10 = (int) this.f34344c[iG / 3];
                if (i10 == 0) {
                    float f15 = fArr[iG];
                    float f16 = fArr[iG + 1];
                    float f17 = fArr[iG + 2];
                    float f18 = (f11 - f15) / (fArr[iG + 3] - f15);
                    float f19 = ((fArr[iG + 4] - f16) * f18) + f16;
                    fH = f17 + ((fArr[iG + 5] - f17) * f18);
                    fH2 = f19;
                } else if (i10 != 1) {
                    fH2 = h(f11, iG, 1, i10 - 2);
                    fH = h(f11, iG, 2, i10 + 16);
                } else {
                    float f20 = fArr[iG + 1];
                    fH = fArr[iG + 2];
                    fH2 = f20;
                }
                int iOrdinal2 = mixBlend.ordinal();
                if (iOrdinal2 == 0) {
                    BoneData boneData3 = bVar2.f34472a;
                    bVar2.f34476e = boneData3.f34420e + (fH2 * f12);
                    bVar2.f34477f = boneData3.f34421f + (fH * f12);
                } else {
                    if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            return;
                        }
                        bVar2.f34476e += fH2 * f12;
                        bVar2.f34477f += fH * f12;
                        return;
                    }
                    float f21 = bVar2.f34476e;
                    BoneData boneData4 = bVar2.f34472a;
                    bVar2.f34476e = f21 + (((boneData4.f34420e + fH2) - f21) * f12);
                    float f22 = bVar2.f34477f;
                    bVar2.f34477f = f22 + (((boneData4.f34421f + fH) - f22) * f12);
                }
            }
        }
    }

    public static class m extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34364d;

        public m(int i10, int i11, int i12) {
            super(i10, i11, Property.pathConstraintPosition.ordinal() + "|" + i12);
            this.f34364d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.h hVar = skeleton.f34450g.get(this.f34364d);
            if (hVar.f34542i) {
                hVar.f34537d = k(f11, f12, mixBlend, hVar.f34537d, hVar.f34534a.f34438j);
            }
        }
    }

    public static class m0 extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34365d;

        public m0(int i10, int i11, int i12) {
            super(i10, i11, Property.x.ordinal() + "|" + i12);
            this.f34365d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34365d);
            if (bVar2.A) {
                bVar2.f34476e = n(f11, f12, mixBlend, bVar2.f34476e, bVar2.f34472a.f34420e);
            }
        }
    }

    public static class n extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34366d;

        public n(int i10, int i11, int i12) {
            super(i10, i11, Property.pathConstraintSpacing.ordinal() + "|" + i12);
            this.f34366d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.h hVar = skeleton.f34450g.get(this.f34366d);
            if (hVar.f34542i) {
                hVar.f34538e = k(f11, f12, mixBlend, hVar.f34538e, hVar.f34534a.f34439k);
            }
        }
    }

    public static class n0 extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34367d;

        public n0(int i10, int i11, int i12) {
            super(i10, i11, Property.y.ordinal() + "|" + i12);
            this.f34367d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.b bVar2 = skeleton.f34445b.get(this.f34367d);
            if (bVar2.A) {
                bVar2.f34477f = n(f11, f12, mixBlend, bVar2.f34477f, bVar2.f34472a.f34421f);
            }
        }
    }

    public static class o extends v {
        public o(int i10, int i11, int i12) {
            super(i10, i11, i12, Property.physicsConstraintDamping);
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float q(com.esotericsoftware.spine.i iVar) {
            return iVar.f34554e;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public boolean r(com.esotericsoftware.spine.j jVar) {
            return jVar.f34594u;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public void s(com.esotericsoftware.spine.i iVar, float f10) {
            iVar.f34554e = f10;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float t(com.esotericsoftware.spine.i iVar) {
            return iVar.f34550a.f34587n;
        }
    }

    public static class p extends v {
        public p(int i10, int i11, int i12) {
            super(i10, i11, i12, Property.physicsConstraintGravity);
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float q(com.esotericsoftware.spine.i iVar) {
            return iVar.f34557h;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public boolean r(com.esotericsoftware.spine.j jVar) {
            return jVar.f34597x;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public void s(com.esotericsoftware.spine.i iVar, float f10) {
            iVar.f34557h = f10;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float t(com.esotericsoftware.spine.i iVar) {
            return iVar.f34550a.f34590q;
        }
    }

    public static class q extends v {
        public q(int i10, int i11, int i12) {
            super(i10, i11, i12, Property.physicsConstraintInertia);
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float q(com.esotericsoftware.spine.i iVar) {
            return iVar.f34552c;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public boolean r(com.esotericsoftware.spine.j jVar) {
            return jVar.f34592s;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public void s(com.esotericsoftware.spine.i iVar, float f10) {
            iVar.f34552c = f10;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float t(com.esotericsoftware.spine.i iVar) {
            return iVar.f34550a.f34585l;
        }
    }

    public static class r extends v {
        public r(int i10, int i11, int i12) {
            super(i10, i11, i12, Property.physicsConstraintMass);
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float q(com.esotericsoftware.spine.i iVar) {
            return 1.0f / iVar.f34555f;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public boolean r(com.esotericsoftware.spine.j jVar) {
            return jVar.f34595v;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public void s(com.esotericsoftware.spine.i iVar, float f10) {
            iVar.f34555f = 1.0f / f10;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float t(com.esotericsoftware.spine.i iVar) {
            return 1.0f / iVar.f34550a.f34588o;
        }
    }

    public static class s extends v {
        public s(int i10, int i11, int i12) {
            super(i10, i11, i12, Property.physicsConstraintMix);
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float q(com.esotericsoftware.spine.i iVar) {
            return iVar.f34558i;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public boolean r(com.esotericsoftware.spine.j jVar) {
            return jVar.f34598y;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public void s(com.esotericsoftware.spine.i iVar, float f10) {
            iVar.f34558i = f10;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float t(com.esotericsoftware.spine.i iVar) {
            return iVar.f34550a.f34591r;
        }
    }

    public static class t extends j0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String[] f34368d = {Integer.toString(Property.physicsConstraintReset.ordinal())};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f34369c;

        public t(int i10, int i11) {
            super(i10, f34368d);
            this.f34369c = i11;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            com.esotericsoftware.spine.i iVar;
            int i10 = this.f34369c;
            if (i10 != -1) {
                iVar = skeleton.f34451h.get(i10);
                if (!iVar.f34574y) {
                    return;
                }
            } else {
                iVar = null;
            }
            float[] fArr = this.f34359b;
            if (f10 > f11) {
                a(skeleton, f10, 2.1474836E9f, null, f12, mixBlend, mixDirection);
                f10 = -1.0f;
            } else if (f10 >= fArr[fArr.length - 1]) {
                return;
            }
            float f13 = fArr[0];
            if (f11 < f13) {
                return;
            }
            if (f10 < f13 || f11 >= fArr[j0.f(fArr, f10) + 1]) {
                if (iVar != null) {
                    iVar.b();
                    return;
                }
                com.badlogic.gdx.utils.b<com.esotericsoftware.spine.i> bVar2 = skeleton.f34451h;
                com.esotericsoftware.spine.i[] iVarArr = bVar2.f33588a;
                int i11 = bVar2.f33589b;
                for (int i12 = 0; i12 < i11; i12++) {
                    com.esotericsoftware.spine.i iVar2 = iVarArr[i12];
                    if (iVar2.f34574y) {
                        iVar2.b();
                    }
                }
            }
        }

        public void h(int i10, float f10) {
            this.f34359b[i10] = f10;
        }
    }

    public static class u extends v {
        public u(int i10, int i11, int i12) {
            super(i10, i11, i12, Property.physicsConstraintStrength);
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float q(com.esotericsoftware.spine.i iVar) {
            return iVar.f34553d;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public boolean r(com.esotericsoftware.spine.j jVar) {
            return jVar.f34593t;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public void s(com.esotericsoftware.spine.i iVar, float f10) {
            iVar.f34553d = f10;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float t(com.esotericsoftware.spine.i iVar) {
            return iVar.f34550a.f34586m;
        }
    }

    public static abstract class v extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34370d;

        public v(int i10, int i11, int i12, Property property) {
            super(i10, i11, property.ordinal() + "|" + i12);
            this.f34370d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float f13;
            float f14;
            MixBlend mixBlend2;
            int i10 = this.f34370d;
            if (i10 != -1) {
                com.esotericsoftware.spine.i iVar = skeleton.f34451h.get(i10);
                if (iVar.f34574y) {
                    s(iVar, k(f11, f12, mixBlend, q(iVar), t(iVar)));
                    return;
                }
                return;
            }
            int i11 = 0;
            float fM = f11 >= this.f34359b[0] ? m(f11) : 0.0f;
            com.badlogic.gdx.utils.b<com.esotericsoftware.spine.i> bVar2 = skeleton.f34451h;
            com.esotericsoftware.spine.i[] iVarArr = bVar2.f33588a;
            int i12 = bVar2.f33589b;
            while (i11 < i12) {
                com.esotericsoftware.spine.i iVar2 = iVarArr[i11];
                if (iVar2.f34574y && r(iVar2.f34550a)) {
                    f13 = f11;
                    f14 = f12;
                    mixBlend2 = mixBlend;
                    s(iVar2, l(f13, f14, mixBlend2, q(iVar2), t(iVar2), fM));
                } else {
                    f13 = f11;
                    f14 = f12;
                    mixBlend2 = mixBlend;
                }
                i11++;
                f11 = f13;
                f12 = f14;
                mixBlend = mixBlend2;
            }
        }

        public abstract float q(com.esotericsoftware.spine.i iVar);

        public abstract boolean r(com.esotericsoftware.spine.j jVar);

        public abstract void s(com.esotericsoftware.spine.i iVar, float f10);

        public abstract float t(com.esotericsoftware.spine.i iVar);
    }

    public static class w extends v {
        public w(int i10, int i11, int i12) {
            super(i10, i11, i12, Property.physicsConstraintWind);
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float q(com.esotericsoftware.spine.i iVar) {
            return iVar.f34556g;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public boolean r(com.esotericsoftware.spine.j jVar) {
            return jVar.f34596w;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public void s(com.esotericsoftware.spine.i iVar, float f10) {
            iVar.f34556g = f10;
        }

        @Override // com.esotericsoftware.spine.Animation.v
        public float t(com.esotericsoftware.spine.i iVar) {
            return iVar.f34550a.f34589p;
        }
    }

    public static class x extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34371d;

        public x(int i10, int i11, int i12) {
            super(i10, i11, Property.rgb.ordinal() + "|" + i12, Property.rgb2.ordinal() + "|" + i12);
            this.f34371d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            float fH3;
            float fH4;
            float fH5;
            float fH6;
            com.esotericsoftware.spine.p pVar = skeleton.f34446c.get(this.f34371d);
            if (pVar.f34650b.A) {
                float[] fArr = this.f34359b;
                Color color = pVar.f34651c;
                Color color2 = pVar.f34652d;
                if (f11 < fArr[0]) {
                    com.esotericsoftware.spine.q qVar = pVar.f34649a;
                    Color color3 = qVar.f34660d;
                    Color color4 = qVar.f34661e;
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        color.f32886r = color3.f32886r;
                        color.f32885g = color3.f32885g;
                        color.f32884b = color3.f32884b;
                        color2.f32886r = color4.f32886r;
                        color2.f32885g = color4.f32885g;
                        color2.f32884b = color4.f32884b;
                        return;
                    }
                    if (iOrdinal != 1) {
                        return;
                    }
                    float f13 = color.f32886r;
                    color.f32886r = f13 + ((color3.f32886r - f13) * f12);
                    float f14 = color.f32885g;
                    color.f32885g = f14 + ((color3.f32885g - f14) * f12);
                    float f15 = color.f32884b;
                    color.f32884b = f15 + ((color3.f32884b - f15) * f12);
                    float f16 = color2.f32886r;
                    color2.f32886r = f16 + ((color4.f32886r - f16) * f12);
                    float f17 = color2.f32885g;
                    color2.f32885g = f17 + ((color4.f32885g - f17) * f12);
                    float f18 = color2.f32884b;
                    color2.f32884b = f18 + ((color4.f32884b - f18) * f12);
                    return;
                }
                int iG = j0.g(fArr, f11, 7);
                int i10 = (int) this.f34344c[iG / 7];
                if (i10 == 0) {
                    float f19 = fArr[iG];
                    float f20 = fArr[iG + 1];
                    float f21 = fArr[iG + 2];
                    float f22 = fArr[iG + 3];
                    float f23 = fArr[iG + 4];
                    float f24 = fArr[iG + 5];
                    float f25 = fArr[iG + 6];
                    float f26 = (f11 - f19) / (fArr[iG + 7] - f19);
                    float f27 = ((fArr[iG + 8] - f20) * f26) + f20;
                    float f28 = ((fArr[iG + 9] - f21) * f26) + f21;
                    fH = f22 + ((fArr[iG + 10] - f22) * f26);
                    fH2 = f23 + ((fArr[iG + 11] - f23) * f26);
                    fH3 = f24 + ((fArr[iG + 12] - f24) * f26);
                    fH4 = f25 + ((fArr[iG + 13] - f25) * f26);
                    fH5 = f27;
                    fH6 = f28;
                } else if (i10 != 1) {
                    fH5 = h(f11, iG, 1, i10 - 2);
                    fH6 = h(f11, iG, 2, i10 + 16);
                    fH = h(f11, iG, 3, i10 + 34);
                    fH2 = h(f11, iG, 4, i10 + 52);
                    fH3 = h(f11, iG, 5, i10 + 70);
                    fH4 = h(f11, iG, 6, i10 + 88);
                } else {
                    float f29 = fArr[iG + 1];
                    fH6 = fArr[iG + 2];
                    fH = fArr[iG + 3];
                    fH2 = fArr[iG + 4];
                    fH3 = fArr[iG + 5];
                    float f30 = fArr[iG + 6];
                    fH5 = f29;
                    fH4 = f30;
                }
                if (f12 == 1.0f) {
                    color.f32886r = fH5;
                    color.f32885g = fH6;
                    color.f32884b = fH;
                    color2.f32886r = fH2;
                    color2.f32885g = fH3;
                    color2.f32884b = fH4;
                    return;
                }
                if (mixBlend == MixBlend.setup) {
                    com.esotericsoftware.spine.q qVar2 = pVar.f34649a;
                    Color color5 = qVar2.f34660d;
                    Color color6 = qVar2.f34661e;
                    color.f32886r = color5.f32886r;
                    color.f32885g = color5.f32885g;
                    color.f32884b = color5.f32884b;
                    color2.f32886r = color6.f32886r;
                    color2.f32885g = color6.f32885g;
                    color2.f32884b = color6.f32884b;
                }
                float f31 = color.f32886r;
                color.f32886r = f31 + ((fH5 - f31) * f12);
                float f32 = color.f32885g;
                color.f32885g = f32 + ((fH6 - f32) * f12);
                float f33 = color.f32884b;
                color.f32884b = f33 + ((fH - f33) * f12);
                float f34 = color2.f32886r;
                color2.f32886r = f34 + ((fH2 - f34) * f12);
                float f35 = color2.f32885g;
                color2.f32885g = f35 + ((fH3 - f35) * f12);
                float f36 = color2.f32884b;
                color2.f32884b = f36 + ((fH4 - f36) * f12);
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 7;
        }

        public void k(int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
            int i11 = i10 * 7;
            float[] fArr = this.f34359b;
            fArr[i11] = f10;
            fArr[i11 + 1] = f11;
            fArr[i11 + 2] = f12;
            fArr[i11 + 3] = f13;
            fArr[i11 + 4] = f14;
            fArr[i11 + 5] = f15;
            fArr[i11 + 6] = f16;
        }
    }

    public static class y extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34372d;

        public y(int i10, int i11, int i12) {
            super(i10, i11, Property.rgb.ordinal() + "|" + i12, Property.alpha.ordinal() + "|" + i12, Property.rgb2.ordinal() + "|" + i12);
            this.f34372d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            float fH3;
            float fH4;
            float fH5;
            float fH6;
            float fH7;
            com.esotericsoftware.spine.p pVar = skeleton.f34446c.get(this.f34372d);
            if (pVar.f34650b.A) {
                float[] fArr = this.f34359b;
                Color color = pVar.f34651c;
                Color color2 = pVar.f34652d;
                if (f11 < fArr[0]) {
                    com.esotericsoftware.spine.q qVar = pVar.f34649a;
                    Color color3 = qVar.f34660d;
                    Color color4 = qVar.f34661e;
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        color.set(color3);
                        color2.f32886r = color4.f32886r;
                        color2.f32885g = color4.f32885g;
                        color2.f32884b = color4.f32884b;
                        return;
                    }
                    if (iOrdinal != 1) {
                        return;
                    }
                    color.add((color3.f32886r - color.f32886r) * f12, (color3.f32885g - color.f32885g) * f12, (color3.f32884b - color.f32884b) * f12, (color3.f32883a - color.f32883a) * f12);
                    float f13 = color2.f32886r;
                    color2.f32886r = f13 + ((color4.f32886r - f13) * f12);
                    float f14 = color2.f32885g;
                    color2.f32885g = f14 + ((color4.f32885g - f14) * f12);
                    float f15 = color2.f32884b;
                    color2.f32884b = f15 + ((color4.f32884b - f15) * f12);
                    return;
                }
                int iG = j0.g(fArr, f11, 8);
                int i10 = (int) this.f34344c[iG >> 3];
                if (i10 == 0) {
                    float f16 = fArr[iG];
                    float f17 = fArr[iG + 1];
                    float f18 = fArr[iG + 2];
                    float f19 = fArr[iG + 3];
                    float f20 = fArr[iG + 4];
                    float f21 = fArr[iG + 5];
                    float f22 = fArr[iG + 6];
                    float f23 = fArr[iG + 7];
                    float f24 = (f11 - f16) / (fArr[iG + 8] - f16);
                    float f25 = ((fArr[iG + 9] - f17) * f24) + f17;
                    float f26 = ((fArr[iG + 10] - f18) * f24) + f18;
                    fH = f19 + ((fArr[iG + 11] - f19) * f24);
                    fH2 = f20 + ((fArr[iG + 12] - f20) * f24);
                    fH3 = f21 + ((fArr[iG + 13] - f21) * f24);
                    fH4 = f22 + ((fArr[iG + 14] - f22) * f24);
                    fH5 = f23 + ((fArr[iG + 15] - f23) * f24);
                    fH6 = f25;
                    fH7 = f26;
                } else if (i10 != 1) {
                    fH6 = h(f11, iG, 1, i10 - 2);
                    fH7 = h(f11, iG, 2, i10 + 16);
                    fH = h(f11, iG, 3, i10 + 34);
                    fH2 = h(f11, iG, 4, i10 + 52);
                    fH3 = h(f11, iG, 5, i10 + 70);
                    fH4 = h(f11, iG, 6, i10 + 88);
                    fH5 = h(f11, iG, 7, i10 + 106);
                } else {
                    float f27 = fArr[iG + 1];
                    fH7 = fArr[iG + 2];
                    fH = fArr[iG + 3];
                    fH2 = fArr[iG + 4];
                    fH3 = fArr[iG + 5];
                    fH4 = fArr[iG + 6];
                    float f28 = fArr[iG + 7];
                    fH6 = f27;
                    fH5 = f28;
                }
                if (f12 == 1.0f) {
                    color.set(fH6, fH7, fH, fH2);
                    color2.f32886r = fH3;
                    color2.f32885g = fH4;
                    color2.f32884b = fH5;
                    return;
                }
                if (mixBlend == MixBlend.setup) {
                    color.set(pVar.f34649a.f34660d);
                    Color color5 = pVar.f34649a.f34661e;
                    color2.f32886r = color5.f32886r;
                    color2.f32885g = color5.f32885g;
                    color2.f32884b = color5.f32884b;
                }
                color.add((fH6 - color.f32886r) * f12, (fH7 - color.f32885g) * f12, (fH - color.f32884b) * f12, (fH2 - color.f32883a) * f12);
                float f29 = color2.f32886r;
                color2.f32886r = f29 + ((fH3 - f29) * f12);
                float f30 = color2.f32885g;
                color2.f32885g = f30 + ((fH4 - f30) * f12);
                float f31 = color2.f32884b;
                color2.f32884b = f31 + ((fH5 - f31) * f12);
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 8;
        }

        public void k(int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
            int i11 = i10 << 3;
            float[] fArr = this.f34359b;
            fArr[i11] = f10;
            fArr[i11 + 1] = f11;
            fArr[i11 + 2] = f12;
            fArr[i11 + 3] = f13;
            fArr[i11 + 4] = f14;
            fArr[i11 + 5] = f15;
            fArr[i11 + 6] = f16;
            fArr[i11 + 7] = f17;
        }
    }

    public static class z extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34373d;

        public z(int i10, int i11, int i12) {
            super(i10, i11, Property.rgb.ordinal() + "|" + i12, Property.alpha.ordinal() + "|" + i12);
            this.f34373d = i12;
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public void a(Skeleton skeleton, float f10, float f11, com.badlogic.gdx.utils.b<com.esotericsoftware.spine.d> bVar, float f12, MixBlend mixBlend, MixDirection mixDirection) {
            float fH;
            float fH2;
            float fH3;
            float fH4;
            com.esotericsoftware.spine.p pVar = skeleton.f34446c.get(this.f34373d);
            if (pVar.f34650b.A) {
                float[] fArr = this.f34359b;
                Color color = pVar.f34651c;
                if (f11 < fArr[0]) {
                    Color color2 = pVar.f34649a.f34660d;
                    int iOrdinal = mixBlend.ordinal();
                    if (iOrdinal == 0) {
                        color.set(color2);
                        return;
                    } else {
                        if (iOrdinal != 1) {
                            return;
                        }
                        color.add((color2.f32886r - color.f32886r) * f12, (color2.f32885g - color.f32885g) * f12, (color2.f32884b - color.f32884b) * f12, (color2.f32883a - color.f32883a) * f12);
                        return;
                    }
                }
                int iG = j0.g(fArr, f11, 5);
                int i10 = (int) this.f34344c[iG / 5];
                if (i10 == 0) {
                    float f13 = fArr[iG];
                    float f14 = fArr[iG + 1];
                    float f15 = fArr[iG + 2];
                    float f16 = fArr[iG + 3];
                    float f17 = fArr[iG + 4];
                    float f18 = (f11 - f13) / (fArr[iG + 5] - f13);
                    float f19 = ((fArr[iG + 6] - f14) * f18) + f14;
                    float f20 = ((fArr[iG + 7] - f15) * f18) + f15;
                    fH = f16 + ((fArr[iG + 8] - f16) * f18);
                    fH2 = f17 + ((fArr[iG + 9] - f17) * f18);
                    fH3 = f19;
                    fH4 = f20;
                } else if (i10 != 1) {
                    fH3 = h(f11, iG, 1, i10 - 2);
                    fH4 = h(f11, iG, 2, i10 + 16);
                    fH = h(f11, iG, 3, i10 + 34);
                    fH2 = h(f11, iG, 4, i10 + 52);
                } else {
                    float f21 = fArr[iG + 1];
                    fH4 = fArr[iG + 2];
                    fH = fArr[iG + 3];
                    fH2 = fArr[iG + 4];
                    fH3 = f21;
                }
                if (f12 == 1.0f) {
                    color.set(fH3, fH4, fH, fH2);
                    return;
                }
                if (mixBlend == MixBlend.setup) {
                    color.set(pVar.f34649a.f34660d);
                }
                color.add((fH3 - color.f32886r) * f12, (fH4 - color.f32885g) * f12, (fH - color.f32884b) * f12, (fH2 - color.f32883a) * f12);
            }
        }

        @Override // com.esotericsoftware.spine.Animation.j0
        public int d() {
            return 5;
        }

        public void k(int i10, float f10, float f11, float f12, float f13, float f14) {
            int i11 = i10 * 5;
            float[] fArr = this.f34359b;
            fArr[i11] = f10;
            fArr[i11 + 1] = f11;
            fArr[i11 + 2] = f12;
            fArr[i11 + 3] = f13;
            fArr[i11 + 4] = f14;
        }
    }

    public Animation(String str, com.badlogic.gdx.utils.b<j0> bVar, float f10) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        this.f34329a = str;
        this.f34332d = f10;
        this.f34331c = new com.badlogic.gdx.utils.a0<>(bVar.f33589b);
        c(bVar);
    }

    public float a() {
        return this.f34332d;
    }

    public boolean b(String[] strArr) {
        for (String str : strArr) {
            if (this.f34331c.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public void c(com.badlogic.gdx.utils.b<j0> bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("timelines cannot be null.");
        }
        this.f34330b = bVar;
        int i10 = bVar.f33589b;
        this.f34331c.d(i10);
        j0[] j0VarArr = bVar.f33588a;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f34331c.a(j0VarArr[i11].e());
        }
    }

    public String toString() {
        return this.f34329a;
    }
}
