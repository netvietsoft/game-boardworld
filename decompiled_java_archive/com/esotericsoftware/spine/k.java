package com.esotericsoftware.spine;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.SerializationException;
import com.esotericsoftware.spine.attachments.AttachmentType;
import com.esotericsoftware.spine.attachments.Sequence;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class k extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<b> f34599c;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34600a;

        static {
            int[] iArr = new int[AttachmentType.values().length];
            f34600a = iArr;
            try {
                iArr[AttachmentType.region.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34600a[AttachmentType.boundingbox.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34600a[AttachmentType.mesh.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34600a[AttachmentType.linkedmesh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34600a[AttachmentType.path.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34600a[AttachmentType.point.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34600a[AttachmentType.clipping.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f34601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f34602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f34603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public l4.g f34604d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f34605e;

        public b(l4.g gVar, int i10, int i11, String str, boolean z10) {
            this.f34604d = gVar;
            this.f34602b = i10;
            this.f34603c = i11;
            this.f34601a = str;
            this.f34605e = z10;
        }
    }

    public static class c extends com.badlogic.gdx.utils.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public char[] f34606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String[] f34607c;

        public c(InputStream inputStream) {
            super(inputStream);
            this.f34606b = new char[32];
        }

        public String d() throws IOException {
            int i10;
            int iB = b(true);
            if (iB == 0) {
                return null;
            }
            if (iB == 1) {
                return "";
            }
            int i11 = iB - 1;
            if (this.f34606b.length < i11) {
                this.f34606b = new char[i11];
            }
            char[] cArr = this.f34606b;
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11) {
                int i14 = read();
                int i15 = i14 >> 4;
                if (i15 == -1) {
                    throw new EOFException();
                }
                switch (i15) {
                    case 12:
                    case 13:
                        i10 = i13 + 1;
                        cArr[i13] = (char) (((i14 & 31) << 6) | (read() & 63));
                        i12 += 2;
                        break;
                    case 14:
                        i10 = i13 + 1;
                        cArr[i13] = (char) (((i14 & 15) << 12) | ((read() & 63) << 6) | (read() & 63));
                        i12 += 3;
                        break;
                    default:
                        i10 = i13 + 1;
                        cArr[i13] = (char) i14;
                        i12++;
                        break;
                }
                i13 = i10;
            }
            return new String(cArr, 0, i13);
        }

        public String h() throws IOException {
            int iB = b(true);
            if (iB == 0) {
                return null;
            }
            return this.f34607c[iB - 1];
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f34609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f34610c;
    }

    public k(com.badlogic.gdx.graphics.g2d.k kVar) {
        super(kVar);
        this.f34599c = new com.badlogic.gdx.utils.b<>();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34341. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final com.esotericsoftware.spine.Animation a(com.esotericsoftware.spine.k.c r49, java.lang.String r50, com.esotericsoftware.spine.l r51) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.esotericsoftware.spine.k.a(com.esotericsoftware.spine.k$c, java.lang.String, com.esotericsoftware.spine.l):com.esotericsoftware.spine.Animation");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l4.b b(c cVar, l lVar, o oVar, int i10, String str, boolean z10) throws IOException {
        int i11;
        float f10;
        float f11;
        short[] sArrE;
        float f12;
        float f13 = this.f34633b;
        byte b10 = cVar.readByte();
        String strH = (b10 & 8) != 0 ? cVar.h() : str;
        int i12 = a.f34600a[AttachmentType.values[b10 & 7 ? 1 : 0].ordinal()];
        float f14 = 0.0f;
        switch (i12) {
            case 1:
                String strH2 = (b10 & 16) != 0 ? cVar.h() : null;
                i11 = (b10 & 32) != 0 ? cVar.readInt() : -1;
                Sequence sequenceD = (b10 & 64) != 0 ? d(cVar) : null;
                if ((b10 & 128) != 0) {
                    f14 = cVar.readFloat();
                }
                float f15 = cVar.readFloat();
                float f16 = cVar.readFloat();
                float f17 = cVar.readFloat();
                float f18 = cVar.readFloat();
                float f19 = cVar.readFloat();
                float f20 = cVar.readFloat();
                if (strH2 == null) {
                    strH2 = strH;
                }
                l4.j jVarA = this.f34632a.a(oVar, strH, strH2, sequenceD);
                if (jVarA == null) {
                    return null;
                }
                jVarA.p(strH2);
                jVarA.v(f15 * f13);
                jVarA.w(f16 * f13);
                jVarA.r(f17);
                jVarA.s(f18);
                jVarA.q(f14);
                jVarA.u(f19 * f13);
                jVarA.o(f20 * f13);
                Color.rgba8888ToColor(jVarA.f(), i11);
                jVarA.t(sequenceD);
                if (sequenceD == null) {
                    jVarA.b();
                }
                return jVarA;
            case 2:
                d dVarK = k(cVar, (b10 & 16) != 0);
                int i13 = z10 ? cVar.readInt() : 0;
                l4.d dVarB = this.f34632a.b(oVar, strH);
                if (dVarB == null) {
                    return null;
                }
                dVarB.o(dVarK.f34608a);
                dVarB.n(dVarK.f34610c);
                dVarB.l(dVarK.f34609b);
                if (z10) {
                    Color.rgba8888ToColor(dVarB.p(), i13);
                }
                return dVarB;
            case 3:
                String strH3 = (b10 & 16) != 0 ? cVar.h() : strH;
                i11 = (b10 & 32) != 0 ? cVar.readInt() : -1;
                Sequence sequenceD2 = (b10 & 64) != 0 ? d(cVar) : null;
                int iB = cVar.b(true);
                d dVarK2 = k(cVar, (b10 & 128) != 0);
                float[] fArrC = c(cVar, dVarK2.f34608a, 1.0f);
                short[] sArrE2 = e(cVar, ((dVarK2.f34608a - iB) - 2) * 3);
                if (z10) {
                    sArrE = e(cVar, cVar.b(true));
                    f11 = cVar.readFloat();
                    f10 = cVar.readFloat();
                } else {
                    f10 = 0.0f;
                    f11 = 0.0f;
                    sArrE = null;
                }
                l4.g gVarD = this.f34632a.d(oVar, strH, strH3, sequenceD2);
                if (gVarD == null) {
                    return null;
                }
                gVarD.w(strH3);
                Color.rgba8888ToColor(gVarD.p(), i11);
                gVarD.l(dVarK2.f34609b);
                gVarD.n(dVarK2.f34610c);
                gVarD.o(dVarK2.f34608a);
                gVarD.z(sArrE2);
                gVarD.x(fArrC);
                if (sequenceD2 == null) {
                    gVarD.b();
                }
                gVarD.u(iB << 1);
                gVarD.y(sequenceD2);
                if (z10) {
                    gVarD.s(sArrE);
                    gVarD.A(f11 * f13);
                    gVarD.t(f10 * f13);
                }
                return gVarD;
            case 4:
                String strH4 = (b10 & 16) != 0 ? cVar.h() : strH;
                i11 = (b10 & 32) != 0 ? cVar.readInt() : -1;
                Sequence sequenceD3 = (b10 & 64) != 0 ? d(cVar) : null;
                boolean z11 = (b10 & 128) != 0;
                int iB2 = cVar.b(true);
                String strH5 = cVar.h();
                if (z10) {
                    f14 = cVar.readFloat();
                    f12 = cVar.readFloat();
                } else {
                    f12 = 0.0f;
                }
                l4.g gVarD2 = this.f34632a.d(oVar, strH, strH4, sequenceD3);
                if (gVarD2 == null) {
                    return null;
                }
                gVarD2.w(strH4);
                Color.rgba8888ToColor(gVarD2.p(), i11);
                gVarD2.y(sequenceD3);
                if (z10) {
                    gVarD2.A(f14 * f13);
                    gVarD2.t(f12 * f13);
                }
                this.f34599c.a(new b(gVarD2, iB2, i10, strH5, z11));
                return gVarD2;
            case 5:
                boolean z12 = (b10 & 16) != 0;
                boolean z13 = (b10 & 32) != 0;
                d dVarK3 = k(cVar, (b10 & 64) != 0);
                int i14 = dVarK3.f34608a / 6;
                float[] fArr = new float[i14];
                for (int i15 = 0; i15 < i14; i15++) {
                    fArr[i15] = cVar.readFloat() * f13;
                }
                int i16 = z10 ? cVar.readInt() : 0;
                l4.h hVarE = this.f34632a.e(oVar, strH);
                if (hVarE == null) {
                    return null;
                }
                hVarE.t(z12);
                hVarE.u(z13);
                hVarE.o(dVarK3.f34608a);
                hVarE.n(dVarK3.f34610c);
                hVarE.l(dVarK3.f34609b);
                hVarE.v(fArr);
                if (z10) {
                    Color.rgba8888ToColor(hVarE.q(), i16);
                }
                return hVarE;
            case 6:
                float f21 = cVar.readFloat();
                float f22 = cVar.readFloat();
                float f23 = cVar.readFloat();
                int i17 = z10 ? cVar.readInt() : 0;
                l4.i iVarC = this.f34632a.c(oVar, strH);
                if (iVarC == null) {
                    return null;
                }
                iVarC.g(f22 * f13);
                iVarC.h(f23 * f13);
                iVarC.f(f21);
                if (z10) {
                    Color.rgba8888ToColor(iVarC.e(), i17);
                }
                return iVarC;
            case 7:
                int iB3 = cVar.b(true);
                d dVarK4 = k(cVar, (b10 & 16) != 0);
                int i18 = z10 ? cVar.readInt() : 0;
                l4.e eVarF = this.f34632a.f(oVar, strH);
                if (eVarF == null) {
                    return null;
                }
                eVarF.r(lVar.f34613c.get(iB3));
                eVarF.o(dVarK4.f34608a);
                eVarF.n(dVarK4.f34610c);
                eVarF.l(dVarK4.f34609b);
                if (z10) {
                    Color.rgba8888ToColor(eVarF.p(), i18);
                }
                return eVarF;
            default:
                return null;
        }
    }

    public final float[] c(c cVar, int i10, float f10) throws IOException {
        float[] fArr = new float[i10];
        int i11 = 0;
        if (f10 == 1.0f) {
            while (i11 < i10) {
                fArr[i11] = cVar.readFloat();
                i11++;
            }
        } else {
            while (i11 < i10) {
                fArr[i11] = cVar.readFloat() * f10;
                i11++;
            }
        }
        return fArr;
    }

    public final Sequence d(c cVar) throws IOException {
        Sequence sequence = new Sequence(cVar.b(true));
        sequence.h(cVar.b(true));
        sequence.f(cVar.b(true));
        sequence.g(cVar.b(true));
        return sequence;
    }

    public final short[] e(c cVar, int i10) throws IOException {
        short[] sArr = new short[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            sArr[i11] = (short) cVar.b(true);
        }
        return sArr;
    }

    public l f(i3.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("file cannot be null.");
        }
        l lVarG = g(aVar.l());
        lVarG.f34611a = aVar.i();
        return lVarG;
    }

    public l g(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException("dataInput cannot be null.");
        }
        float f10 = this.f34633b;
        c cVar = new c(inputStream);
        l lVar = new l();
        try {
            try {
                long j10 = cVar.readLong();
                lVar.f34628r = j10 == 0 ? null : Long.toString(j10);
                String strD = cVar.d();
                lVar.f34627q = strD;
                if (strD.isEmpty()) {
                    lVar.f34627q = null;
                }
                lVar.f34622l = cVar.readFloat();
                lVar.f34623m = cVar.readFloat();
                lVar.f34624n = cVar.readFloat();
                lVar.f34625o = cVar.readFloat();
                lVar.f34626p = cVar.readFloat() * f10;
                boolean z10 = cVar.readBoolean();
                if (z10) {
                    lVar.f34629s = cVar.readFloat();
                    String strD2 = cVar.d();
                    lVar.f34630t = strD2;
                    if (strD2.isEmpty()) {
                        lVar.f34630t = null;
                    }
                    String strD3 = cVar.d();
                    lVar.f34631u = strD3;
                    if (strD3.isEmpty()) {
                        lVar.f34631u = null;
                    }
                }
                int iB = cVar.b(true);
                String[] strArr = new String[iB];
                cVar.f34607c = strArr;
                for (int i10 = 0; i10 < iB; i10++) {
                    strArr[i10] = cVar.d();
                }
                com.badlogic.gdx.utils.b<BoneData> bVar = lVar.f34612b;
                int iB2 = cVar.b(true);
                BoneData[] boneDataArrZ = bVar.z(iB2);
                int i11 = 0;
                while (i11 < iB2) {
                    BoneData boneData = new BoneData(i11, cVar.d(), i11 == 0 ? null : boneDataArrZ[cVar.b(true)]);
                    boneData.f34422g = cVar.readFloat();
                    boneData.f34420e = cVar.readFloat() * f10;
                    boneData.f34421f = cVar.readFloat() * f10;
                    boneData.f34423h = cVar.readFloat();
                    boneData.f34424i = cVar.readFloat();
                    boneData.f34425j = cVar.readFloat();
                    boneData.f34426k = cVar.readFloat();
                    boneData.f34419d = cVar.readFloat() * f10;
                    boneData.f34427l = BoneData.Inherit.values[cVar.readByte()];
                    boneData.f34428m = cVar.readBoolean();
                    if (z10) {
                        Color.rgba8888ToColor(boneData.f34429n, cVar.readInt());
                        boneData.f34430o = cVar.d();
                        boneData.f34431p = cVar.readBoolean();
                    }
                    boneDataArrZ[i11] = boneData;
                    i11++;
                }
                com.badlogic.gdx.utils.b<q> bVar2 = lVar.f34613c;
                int iB3 = cVar.b(true);
                q[] qVarArrZ = bVar2.z(iB3);
                for (int i12 = 0; i12 < iB3; i12++) {
                    q qVar = new q(i12, cVar.d(), boneDataArrZ[cVar.b(true)]);
                    Color.rgba8888ToColor(qVar.f34660d, cVar.readInt());
                    int i13 = cVar.readInt();
                    if (i13 != -1) {
                        Color color = new Color();
                        qVar.f34661e = color;
                        Color.rgb888ToColor(color, i13);
                    }
                    qVar.f34662f = cVar.h();
                    qVar.f34663g = BlendMode.values[cVar.b(true)];
                    if (z10) {
                        qVar.f34664h = cVar.readBoolean();
                    }
                    qVarArrZ[i12] = qVar;
                }
                com.badlogic.gdx.utils.b<g> bVar3 = lVar.f34618h;
                int iB4 = cVar.b(true);
                g[] gVarArrZ = bVar3.z(iB4);
                for (int i14 = 0; i14 < iB4; i14++) {
                    g gVar = new g(cVar.d());
                    gVar.f34500b = cVar.b(true);
                    com.badlogic.gdx.utils.b<BoneData> bVar4 = gVar.f34526d;
                    int iB5 = cVar.b(true);
                    BoneData[] boneDataArrZ2 = bVar4.z(iB5);
                    for (int i15 = 0; i15 < iB5; i15++) {
                        boneDataArrZ2[i15] = boneDataArrZ[cVar.b(true)];
                    }
                    gVar.f34527e = boneDataArrZ[cVar.b(true)];
                    int i16 = cVar.read();
                    gVar.f34501c = (i16 & 1) != 0;
                    gVar.f34528f = (i16 & 2) != 0 ? 1 : -1;
                    gVar.f34529g = (i16 & 4) != 0;
                    gVar.f34530h = (i16 & 8) != 0;
                    gVar.f34531i = (i16 & 16) != 0;
                    if ((i16 & 32) != 0) {
                        gVar.f34532j = (i16 & 64) != 0 ? cVar.readFloat() : 1.0f;
                    }
                    if ((i16 & 128) != 0) {
                        gVar.f34533k = cVar.readFloat() * f10;
                    }
                    gVarArrZ[i14] = gVar;
                }
                com.badlogic.gdx.utils.b<s> bVar5 = lVar.f34619i;
                int iB6 = cVar.b(true);
                s[] sVarArrZ = bVar5.z(iB6);
                for (int i17 = 0; i17 < iB6; i17++) {
                    s sVar = new s(cVar.d());
                    sVar.f34500b = cVar.b(true);
                    com.badlogic.gdx.utils.b<BoneData> bVar6 = sVar.f34676d;
                    int iB7 = cVar.b(true);
                    BoneData[] boneDataArrZ3 = bVar6.z(iB7);
                    for (int i18 = 0; i18 < iB7; i18++) {
                        boneDataArrZ3[i18] = boneDataArrZ[cVar.b(true)];
                    }
                    sVar.f34677e = boneDataArrZ[cVar.b(true)];
                    int i19 = cVar.read();
                    sVar.f34501c = (i19 & 1) != 0;
                    sVar.f34691s = (i19 & 2) != 0;
                    sVar.f34690r = (i19 & 4) != 0;
                    if ((i19 & 8) != 0) {
                        sVar.f34684l = cVar.readFloat();
                    }
                    if ((i19 & 16) != 0) {
                        sVar.f34685m = cVar.readFloat() * f10;
                    }
                    if ((i19 & 32) != 0) {
                        sVar.f34686n = cVar.readFloat() * f10;
                    }
                    if ((i19 & 64) != 0) {
                        sVar.f34687o = cVar.readFloat();
                    }
                    if ((i19 & 128) != 0) {
                        sVar.f34688p = cVar.readFloat();
                    }
                    int i20 = cVar.read();
                    if ((i20 & 1) != 0) {
                        sVar.f34689q = cVar.readFloat();
                    }
                    if ((i20 & 2) != 0) {
                        sVar.f34678f = cVar.readFloat();
                    }
                    if ((i20 & 4) != 0) {
                        sVar.f34679g = cVar.readFloat();
                    }
                    if ((i20 & 8) != 0) {
                        sVar.f34680h = cVar.readFloat();
                    }
                    if ((i20 & 16) != 0) {
                        sVar.f34681i = cVar.readFloat();
                    }
                    if ((i20 & 32) != 0) {
                        sVar.f34682j = cVar.readFloat();
                    }
                    if ((i20 & 64) != 0) {
                        sVar.f34683k = cVar.readFloat();
                    }
                    sVarArrZ[i17] = sVar;
                }
                com.badlogic.gdx.utils.b<PathConstraintData> bVar7 = lVar.f34620j;
                int iB8 = cVar.b(true);
                PathConstraintData[] pathConstraintDataArrZ = bVar7.z(iB8);
                for (int i21 = 0; i21 < iB8; i21++) {
                    PathConstraintData pathConstraintData = new PathConstraintData(cVar.d());
                    pathConstraintData.f34500b = cVar.b(true);
                    pathConstraintData.f34501c = cVar.readBoolean();
                    com.badlogic.gdx.utils.b<BoneData> bVar8 = pathConstraintData.f34432d;
                    int iB9 = cVar.b(true);
                    BoneData[] boneDataArrZ4 = bVar8.z(iB9);
                    for (int i22 = 0; i22 < iB9; i22++) {
                        boneDataArrZ4[i22] = boneDataArrZ[cVar.b(true)];
                    }
                    pathConstraintData.f34433e = qVarArrZ[cVar.b(true)];
                    int i23 = cVar.read();
                    pathConstraintData.f34434f = PathConstraintData.PositionMode.values[i23 & 1];
                    pathConstraintData.f34435g = PathConstraintData.SpacingMode.values[(i23 >> 1) & 3];
                    pathConstraintData.f34436h = PathConstraintData.RotateMode.values[(i23 >> 3) & 3];
                    if ((i23 & 128) != 0) {
                        pathConstraintData.f34437i = cVar.readFloat();
                    }
                    float f11 = cVar.readFloat();
                    pathConstraintData.f34438j = f11;
                    if (pathConstraintData.f34434f == PathConstraintData.PositionMode.fixed) {
                        pathConstraintData.f34438j = f11 * f10;
                    }
                    float f12 = cVar.readFloat();
                    pathConstraintData.f34439k = f12;
                    PathConstraintData.SpacingMode spacingMode = pathConstraintData.f34435g;
                    if (spacingMode == PathConstraintData.SpacingMode.length || spacingMode == PathConstraintData.SpacingMode.fixed) {
                        pathConstraintData.f34439k = f12 * f10;
                    }
                    pathConstraintData.f34440l = cVar.readFloat();
                    pathConstraintData.f34441m = cVar.readFloat();
                    pathConstraintData.f34442n = cVar.readFloat();
                    pathConstraintDataArrZ[i21] = pathConstraintData;
                }
                com.badlogic.gdx.utils.b<j> bVar9 = lVar.f34621k;
                int iB10 = cVar.b(true);
                j[] jVarArrZ = bVar9.z(iB10);
                for (int i24 = 0; i24 < iB10; i24++) {
                    j jVar = new j(cVar.d());
                    jVar.f34500b = cVar.b(true);
                    jVar.f34577d = boneDataArrZ[cVar.b(true)];
                    int i25 = cVar.read();
                    jVar.f34501c = (i25 & 1) != 0;
                    if ((i25 & 2) != 0) {
                        jVar.f34578e = cVar.readFloat();
                    }
                    if ((i25 & 4) != 0) {
                        jVar.f34579f = cVar.readFloat();
                    }
                    if ((i25 & 8) != 0) {
                        jVar.f34580g = cVar.readFloat();
                    }
                    if ((i25 & 16) != 0) {
                        jVar.f34581h = cVar.readFloat();
                    }
                    if ((i25 & 32) != 0) {
                        jVar.f34582i = cVar.readFloat();
                    }
                    jVar.f34583j = ((i25 & 64) != 0 ? cVar.readFloat() : 5000.0f) * f10;
                    jVar.f34584k = 1.0f / cVar.readUnsignedByte();
                    jVar.f34585l = cVar.readFloat();
                    jVar.f34586m = cVar.readFloat();
                    jVar.f34587n = cVar.readFloat();
                    jVar.f34588o = (i25 & 128) != 0 ? cVar.readFloat() : 1.0f;
                    jVar.f34589p = cVar.readFloat();
                    jVar.f34590q = cVar.readFloat();
                    int i26 = cVar.read();
                    if ((i26 & 1) != 0) {
                        jVar.f34592s = true;
                    }
                    if ((i26 & 2) != 0) {
                        jVar.f34593t = true;
                    }
                    if ((i26 & 4) != 0) {
                        jVar.f34594u = true;
                    }
                    if ((i26 & 8) != 0) {
                        jVar.f34595v = true;
                    }
                    if ((i26 & 16) != 0) {
                        jVar.f34596w = true;
                    }
                    if ((i26 & 32) != 0) {
                        jVar.f34597x = true;
                    }
                    if ((i26 & 64) != 0) {
                        jVar.f34598y = true;
                    }
                    jVar.f34591r = (i26 & 128) != 0 ? cVar.readFloat() : 1.0f;
                    jVarArrZ[i24] = jVar;
                }
                o oVarH = h(cVar, lVar, true, z10);
                if (oVarH != null) {
                    lVar.f34615e = oVarH;
                    lVar.f34614d.a(oVarH);
                }
                com.badlogic.gdx.utils.b<o> bVar10 = lVar.f34614d;
                int i27 = bVar10.f33589b;
                int iB11 = cVar.b(true) + i27;
                o[] oVarArrZ = bVar10.z(iB11);
                while (i27 < iB11) {
                    oVarArrZ[i27] = h(cVar, lVar, false, z10);
                    i27++;
                }
                com.badlogic.gdx.utils.b<b> bVar11 = this.f34599c;
                int i28 = bVar11.f33589b;
                b[] bVarArr = bVar11.f33588a;
                for (int i29 = 0; i29 < i28; i29++) {
                    b bVar12 = bVarArr[i29];
                    l4.b bVarB = lVar.f34614d.get(bVar12.f34602b).b(bVar12.f34603c, bVar12.f34601a);
                    if (bVarB == null) {
                        throw new SerializationException("Parent mesh not found: " + bVar12.f34601a);
                    }
                    l4.g gVar2 = bVar12.f34604d;
                    gVar2.m(bVar12.f34605e ? (l4.l) bVarB : gVar2);
                    bVar12.f34604d.v((l4.g) bVarB);
                    if (bVar12.f34604d.a() == null) {
                        bVar12.f34604d.b();
                    }
                }
                this.f34599c.clear();
                com.badlogic.gdx.utils.b<e> bVar13 = lVar.f34616f;
                int iB12 = cVar.b(true);
                e[] eVarArrZ = bVar13.z(iB12);
                for (int i30 = 0; i30 < iB12; i30++) {
                    e eVar = new e(cVar.d());
                    eVar.f34510b = cVar.b(false);
                    eVar.f34511c = cVar.readFloat();
                    eVar.f34512d = cVar.d();
                    String strD4 = cVar.d();
                    eVar.f34513e = strD4;
                    if (strD4 != null) {
                        eVar.f34514f = cVar.readFloat();
                        eVar.f34515g = cVar.readFloat();
                    }
                    eVarArrZ[i30] = eVar;
                }
                com.badlogic.gdx.utils.b<Animation> bVar14 = lVar.f34617g;
                int iB13 = cVar.b(true);
                Animation[] animationArrZ = bVar14.z(iB13);
                for (int i31 = 0; i31 < iB13; i31++) {
                    animationArrZ[i31] = a(cVar, cVar.d(), lVar);
                }
                try {
                    cVar.close();
                } catch (IOException unused) {
                }
                return lVar;
            } catch (IOException e10) {
                throw new SerializationException("Error reading skeleton file.", e10);
            }
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    public final o h(c cVar, l lVar, boolean z10, boolean z11) throws IOException {
        o oVar;
        int iB;
        l lVar2 = lVar;
        if (z10) {
            iB = cVar.b(true);
            if (iB == 0) {
                return null;
            }
            oVar = new o(BuildConfig.FLAVOR);
        } else {
            oVar = new o(cVar.d());
            if (z11) {
                Color.rgba8888ToColor(oVar.f34644f, cVar.readInt());
            }
            BoneData[] boneDataArrZ = oVar.f34641c.z(cVar.b(true));
            BoneData[] boneDataArr = lVar2.f34612b.f33588a;
            int i10 = oVar.f34641c.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                boneDataArrZ[i11] = boneDataArr[cVar.b(true)];
            }
            g[] gVarArr = lVar2.f34618h.f33588a;
            int iB2 = cVar.b(true);
            for (int i12 = 0; i12 < iB2; i12++) {
                oVar.f34642d.a(gVarArr[cVar.b(true)]);
            }
            s[] sVarArr = lVar2.f34619i.f33588a;
            int iB3 = cVar.b(true);
            for (int i13 = 0; i13 < iB3; i13++) {
                oVar.f34642d.a(sVarArr[cVar.b(true)]);
            }
            PathConstraintData[] pathConstraintDataArr = lVar2.f34620j.f33588a;
            int iB4 = cVar.b(true);
            for (int i14 = 0; i14 < iB4; i14++) {
                oVar.f34642d.a(pathConstraintDataArr[cVar.b(true)]);
            }
            j[] jVarArr = lVar2.f34621k.f33588a;
            int iB5 = cVar.b(true);
            for (int i15 = 0; i15 < iB5; i15++) {
                oVar.f34642d.a(jVarArr[cVar.b(true)]);
            }
            oVar.f34642d.A();
            iB = cVar.b(true);
        }
        int i16 = iB;
        o oVar2 = oVar;
        int i17 = 0;
        while (i17 < i16) {
            int iB6 = cVar.b(true);
            int iB7 = cVar.b(true);
            int i18 = 0;
            while (i18 < iB7) {
                String strH = cVar.h();
                l4.b bVarB = b(cVar, lVar2, oVar2, iB6, strH, z11);
                if (bVarB != null) {
                    oVar2.c(iB6, strH, bVarB);
                }
                i18++;
                lVar2 = lVar;
            }
            i17++;
            lVar2 = lVar;
        }
        return oVar2;
    }

    public final void i(c cVar, com.badlogic.gdx.utils.b<Animation.j0> bVar, Animation.d dVar, float f10) throws IOException {
        float f11 = cVar.readFloat();
        float f12 = cVar.readFloat() * f10;
        int iC = dVar.c() - 1;
        int i10 = 0;
        float f13 = f11;
        float f14 = f12;
        int i11 = 0;
        while (true) {
            dVar.p(i11, f13, f14);
            if (i11 == iC) {
                bVar.a(dVar);
                return;
            }
            float f15 = cVar.readFloat();
            float f16 = cVar.readFloat() * f10;
            byte b10 = cVar.readByte();
            if (b10 == 1) {
                dVar.j(i11);
            } else if (b10 == 2) {
                l(cVar, dVar, i10, i11, 0, f13, f15, f14, f16, f10);
                i10++;
            }
            i11++;
            f13 = f15;
            f14 = f16;
        }
    }

    public final void j(c cVar, com.badlogic.gdx.utils.b<Animation.j0> bVar, Animation.e eVar, float f10) throws IOException {
        float f11;
        Animation.e eVar2 = eVar;
        float f12 = cVar.readFloat();
        float f13 = cVar.readFloat() * f10;
        float f14 = cVar.readFloat() * f10;
        int iC = eVar2.c() - 1;
        int i10 = 0;
        float f15 = f12;
        float f16 = f13;
        float f17 = f14;
        int i11 = 0;
        while (true) {
            eVar2.k(i10, f15, f16, f17);
            if (i10 == iC) {
                bVar.a(eVar);
                return;
            }
            float f18 = cVar.readFloat();
            float f19 = cVar.readFloat() * f10;
            float f20 = cVar.readFloat() * f10;
            byte b10 = cVar.readByte();
            if (b10 == 1) {
                f11 = f20;
                eVar2.j(i10);
            } else if (b10 != 2) {
                f11 = f20;
            } else {
                l(cVar, eVar2, i11, i10, 0, f15, f18, f16, f19, f10);
                eVar2 = eVar;
                f11 = f20;
                l(cVar, eVar2, i11 + 1, i10, 1, f15, f18, f17, f11, f10);
                i11 += 2;
            }
            i10++;
            f15 = f18;
            f17 = f11;
            f16 = f19;
        }
    }

    public final d k(c cVar, boolean z10) throws IOException {
        float f10 = this.f34633b;
        int iB = cVar.b(true);
        d dVar = new d();
        int i10 = iB << 1;
        dVar.f34608a = i10;
        if (!z10) {
            dVar.f34610c = c(cVar, i10, f10);
            return dVar;
        }
        com.badlogic.gdx.utils.o oVar = new com.badlogic.gdx.utils.o(i10 * 9);
        com.badlogic.gdx.utils.s sVar = new com.badlogic.gdx.utils.s(dVar.f34608a * 3);
        for (int i11 = 0; i11 < iB; i11++) {
            int iB2 = cVar.b(true);
            sVar.a(iB2);
            for (int i12 = 0; i12 < iB2; i12++) {
                sVar.a(cVar.b(true));
                oVar.a(cVar.readFloat() * f10);
                oVar.a(cVar.readFloat() * f10);
                oVar.a(cVar.readFloat());
            }
        }
        dVar.f34610c = oVar.m();
        dVar.f34609b = sVar.m();
        return dVar;
    }

    public void l(c cVar, Animation.f fVar, int i10, int i11, int i12, float f10, float f11, float f12, float f13, float f14) throws IOException {
        fVar.i(i10, i11, i12, f10, f12, cVar.readFloat(), cVar.readFloat() * f14, cVar.readFloat(), cVar.readFloat() * f14, f11, f13);
    }
}
