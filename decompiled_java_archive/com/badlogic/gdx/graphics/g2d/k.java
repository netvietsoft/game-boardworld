package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.a0;
import com.badlogic.gdx.utils.p0;
import com.badlogic.gdx.utils.z;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedReader;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class k implements com.badlogic.gdx.utils.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0<Texture> f33157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<a> f33158b;

    public k() {
        this.f33157a = new a0<>(4);
        this.f33158b = new com.badlogic.gdx.utils.b<>();
    }

    public com.badlogic.gdx.utils.b<a> F() {
        return this.f33158b;
    }

    public void G(c cVar) {
        this.f33157a.e(cVar.pages.f33589b);
        com.badlogic.gdx.utils.b.C0105b<c.p> it = cVar.pages.iterator();
        while (it.hasNext()) {
            c.p next = it.next();
            if (next.f33204c == null) {
                next.f33204c = new Texture(next.f33203b, next.f33208g, next.f33207f);
            }
            next.f33204c.H(next.f33209h, next.f33210i);
            next.f33204c.I(next.f33211j, next.f33212k);
            this.f33157a.add(next.f33204c);
        }
        this.f33158b.k(cVar.regions.f33589b);
        com.badlogic.gdx.utils.b.C0105b<c.q> it2 = cVar.regions.iterator();
        while (it2.hasNext()) {
            c.q next2 = it2.next();
            Texture texture = next2.f33214a.f33204c;
            int i10 = next2.f33216c;
            int i11 = next2.f33217d;
            boolean z10 = next2.f33225l;
            a aVar = new a(texture, i10, i11, z10 ? next2.f33219f : next2.f33218e, z10 ? next2.f33218e : next2.f33219f);
            aVar.f33159h = next2.f33226m;
            aVar.f33160i = next2.f33215b;
            aVar.f33161j = next2.f33220g;
            aVar.f33162k = next2.f33221h;
            aVar.f33166o = next2.f33223j;
            aVar.f33165n = next2.f33222i;
            aVar.f33167p = next2.f33225l;
            aVar.f33168q = next2.f33224k;
            aVar.f33169r = next2.f33227n;
            aVar.f33170s = next2.f33228o;
            if (next2.f33229p) {
                aVar.a(false, true);
            }
            this.f33158b.a(aVar);
        }
    }

    public final i H(a aVar) {
        if (aVar.f33163l != aVar.f33165n || aVar.f33164m != aVar.f33166o) {
            return new b(aVar);
        }
        if (!aVar.f33167p) {
            return new i(aVar);
        }
        i iVar = new i(aVar);
        iVar.A(0.0f, 0.0f, aVar.b(), aVar.c());
        iVar.y(true);
        return iVar;
    }

    public i d(String str) {
        int i10 = this.f33158b.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f33158b.get(i11).f33160i.equals(str)) {
                return H(this.f33158b.get(i11));
            }
        }
        return null;
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        a0.a<Texture> it = this.f33157a.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        this.f33157a.d(0);
    }

    public a o(String str) {
        int i10 = this.f33158b.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f33158b.get(i11).f33160i.equals(str)) {
                return this.f33158b.get(i11);
            }
        }
        return null;
    }

    public static class c {
        final com.badlogic.gdx.utils.b<p> pages = new com.badlogic.gdx.utils.b<>();
        final com.badlogic.gdx.utils.b<q> regions = new com.badlogic.gdx.utils.b<>();

        public class a implements o<q> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33174a;

            public a(String[] strArr) {
                this.f33174a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.f33222i = Integer.parseInt(this.f33174a[1]);
                qVar.f33223j = Integer.parseInt(this.f33174a[2]);
            }
        }

        public class b implements o<q> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33176a;

            public b(String[] strArr) {
                this.f33176a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.f33220g = Integer.parseInt(this.f33176a[1]);
                qVar.f33221h = Integer.parseInt(this.f33176a[2]);
                qVar.f33222i = Integer.parseInt(this.f33176a[3]);
                qVar.f33223j = Integer.parseInt(this.f33176a[4]);
            }
        }

        /* JADX INFO: renamed from: com.badlogic.gdx.graphics.g2d.k$c$c, reason: collision with other inner class name */
        public class C0102c implements o<q> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33178a;

            public C0102c(String[] strArr) {
                this.f33178a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                String str = this.f33178a[1];
                if (str.equals(com.ironsource.mediationsdk.metadata.a.f51528h)) {
                    qVar.f33224k = 90;
                } else if (!str.equals("false")) {
                    qVar.f33224k = Integer.parseInt(str);
                }
                qVar.f33225l = qVar.f33224k == 90;
            }
        }

        public class d implements o<q> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33180a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean[] f33181b;

            public d(String[] strArr, boolean[] zArr) {
                this.f33180a = strArr;
                this.f33181b = zArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                int i10 = Integer.parseInt(this.f33180a[1]);
                qVar.f33226m = i10;
                if (i10 != -1) {
                    this.f33181b[0] = true;
                }
            }
        }

        public class e implements Comparator<q> {
            public e() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(q qVar, q qVar2) {
                int i10 = qVar.f33226m;
                if (i10 == -1) {
                    i10 = Integer.MAX_VALUE;
                }
                int i11 = qVar2.f33226m;
                return i10 - (i11 != -1 ? i11 : Integer.MAX_VALUE);
            }
        }

        public class f implements o<p> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33184a;

            public f(String[] strArr) {
                this.f33184a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                pVar.f33205d = Integer.parseInt(this.f33184a[1]);
                pVar.f33206e = Integer.parseInt(this.f33184a[2]);
            }
        }

        public class g implements o<p> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33186a;

            public g(String[] strArr) {
                this.f33186a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                pVar.f33208g = Pixmap.Format.valueOf(this.f33186a[1]);
            }
        }

        public class h implements o<p> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33188a;

            public h(String[] strArr) {
                this.f33188a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                pVar.f33209h = Texture.TextureFilter.valueOf(this.f33188a[1]);
                pVar.f33210i = Texture.TextureFilter.valueOf(this.f33188a[2]);
                pVar.f33207f = pVar.f33209h.isMipMap();
            }
        }

        public class i implements o<p> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33190a;

            public i(String[] strArr) {
                this.f33190a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                if (this.f33190a[1].indexOf(120) != -1) {
                    pVar.f33211j = Texture.TextureWrap.Repeat;
                }
                if (this.f33190a[1].indexOf(Sdk.SDKError.Reason.TPAT_ERROR_VALUE) != -1) {
                    pVar.f33212k = Texture.TextureWrap.Repeat;
                }
            }
        }

        public class j implements o<p> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33192a;

            public j(String[] strArr) {
                this.f33192a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                pVar.f33213l = this.f33192a[1].equals(com.ironsource.mediationsdk.metadata.a.f51528h);
            }
        }

        /* JADX INFO: renamed from: com.badlogic.gdx.graphics.g2d.k$c$k, reason: collision with other inner class name */
        public class C0103k implements o<q> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33194a;

            public C0103k(String[] strArr) {
                this.f33194a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.f33216c = Integer.parseInt(this.f33194a[1]);
                qVar.f33217d = Integer.parseInt(this.f33194a[2]);
            }
        }

        public class l implements o<q> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33196a;

            public l(String[] strArr) {
                this.f33196a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.f33218e = Integer.parseInt(this.f33196a[1]);
                qVar.f33219f = Integer.parseInt(this.f33196a[2]);
            }
        }

        public class m implements o<q> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33198a;

            public m(String[] strArr) {
                this.f33198a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.f33216c = Integer.parseInt(this.f33198a[1]);
                qVar.f33217d = Integer.parseInt(this.f33198a[2]);
                qVar.f33218e = Integer.parseInt(this.f33198a[3]);
                qVar.f33219f = Integer.parseInt(this.f33198a[4]);
            }
        }

        public class n implements o<q> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f33200a;

            public n(String[] strArr) {
                this.f33200a = strArr;
            }

            @Override // com.badlogic.gdx.graphics.g2d.k.c.o
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.f33220g = Integer.parseInt(this.f33200a[1]);
                qVar.f33221h = Integer.parseInt(this.f33200a[2]);
            }
        }

        public interface o<T> {
            void a(T t10);
        }

        public static class p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f33202a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public i3.a f33203b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Texture f33204c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public float f33205d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f33206e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f33207f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public Pixmap.Format f33208g = Pixmap.Format.RGBA8888;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public Texture.TextureFilter f33209h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public Texture.TextureFilter f33210i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public Texture.TextureWrap f33211j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public Texture.TextureWrap f33212k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public boolean f33213l;

            public p() {
                Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
                this.f33209h = textureFilter;
                this.f33210i = textureFilter;
                Texture.TextureWrap textureWrap = Texture.TextureWrap.ClampToEdge;
                this.f33211j = textureWrap;
                this.f33212k = textureWrap;
            }
        }

        public static class q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public p f33214a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f33215b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f33216c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f33217d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f33218e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f33219f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public float f33220g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public float f33221h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public int f33222i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int f33223j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public int f33224k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public boolean f33225l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public int f33226m = -1;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public String[] f33227n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public int[][] f33228o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public boolean f33229p;
        }

        public c() {
        }

        public static /* synthetic */ int[][] a(int i10) {
            return new int[i10][];
        }

        public static /* synthetic */ String[] b(int i10) {
            return new String[i10];
        }

        private static int readEntry(String[] strArr, String str) {
            int iIndexOf;
            if (str == null) {
                return 0;
            }
            String strTrim = str.trim();
            if (strTrim.length() == 0 || (iIndexOf = strTrim.indexOf(58)) == -1) {
                return 0;
            }
            strArr[0] = strTrim.substring(0, iIndexOf).trim();
            int i10 = 1;
            int i11 = iIndexOf + 1;
            while (true) {
                int iIndexOf2 = strTrim.indexOf(44, i11);
                if (iIndexOf2 == -1) {
                    strArr[i10] = strTrim.substring(i11).trim();
                    return i10;
                }
                strArr[i10] = strTrim.substring(i11, iIndexOf2).trim();
                i11 = iIndexOf2 + 1;
                if (i10 == 4) {
                    return 4;
                }
                i10++;
            }
        }

        public com.badlogic.gdx.utils.b<p> getPages() {
            return this.pages;
        }

        public com.badlogic.gdx.utils.b<q> getRegions() {
            return this.regions;
        }

        public void load(i3.a aVar, i3.a aVar2, boolean z10) {
            String str;
            String str2;
            String[] strArr = new String[5];
            z zVar = new z(15, 0.99f);
            zVar.r("size", new f(strArr));
            zVar.r("format", new g(strArr));
            zVar.r("filter", new h(strArr));
            zVar.r("repeat", new i(strArr));
            zVar.r("pma", new j(strArr));
            int i10 = 0;
            boolean z11 = true;
            boolean[] zArr = {false};
            z zVar2 = new z(127, 0.99f);
            zVar2.r("xy", new C0103k(strArr));
            zVar2.r("size", new l(strArr));
            zVar2.r("bounds", new m(strArr));
            zVar2.r("offset", new n(strArr));
            zVar2.r("orig", new a(strArr));
            zVar2.r("offsets", new b(strArr));
            zVar2.r("rotate", new C0102c(strArr));
            zVar2.r("index", new d(strArr, zArr));
            BufferedReader bufferedReaderO = aVar.o(1024);
            try {
                try {
                    String line = bufferedReaderO.readLine();
                    while (line != null) {
                        try {
                            if (line.trim().length() != 0) {
                                break;
                            } else {
                                line = bufferedReaderO.readLine();
                            }
                        } catch (Exception e10) {
                            e = e10;
                            str = line;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Error reading texture atlas file: ");
                            sb.append(aVar);
                            if (str == null) {
                                str2 = "";
                            } else {
                                str2 = "\nLine: " + str;
                            }
                            sb.append(str2);
                            throw new GdxRuntimeException(sb.toString(), e);
                        }
                    }
                    while (line != null && line.trim().length() != 0 && readEntry(strArr, line) != 0) {
                        line = bufferedReaderO.readLine();
                    }
                    p pVar = null;
                    com.badlogic.gdx.utils.b bVar = null;
                    com.badlogic.gdx.utils.b bVar2 = null;
                    while (line != null) {
                        if (line.trim().length() == 0) {
                            line = bufferedReaderO.readLine();
                            pVar = null;
                        } else if (pVar == null) {
                            pVar = new p();
                            pVar.f33202a = line;
                            pVar.f33203b = aVar2.a(line);
                            while (true) {
                                line = bufferedReaderO.readLine();
                                if (readEntry(strArr, line) == 0) {
                                    break;
                                }
                                o oVar = (o) zVar.f(strArr[i10]);
                                if (oVar != null) {
                                    oVar.a(pVar);
                                }
                            }
                            this.pages.a(pVar);
                        } else {
                            q qVar = new q();
                            qVar.f33214a = pVar;
                            int i11 = i10;
                            qVar.f33215b = line.trim();
                            if (z10) {
                                qVar.f33229p = z11;
                            }
                            while (true) {
                                line = bufferedReaderO.readLine();
                                int entry = readEntry(strArr, line);
                                if (entry == 0) {
                                    break;
                                }
                                o oVar2 = (o) zVar2.f(strArr[i11]);
                                if (oVar2 != null) {
                                    oVar2.a(qVar);
                                } else {
                                    if (bVar == null) {
                                        bVar = new com.badlogic.gdx.utils.b(8);
                                        bVar2 = new com.badlogic.gdx.utils.b(8);
                                    }
                                    bVar.a(strArr[i11]);
                                    int[] iArr = new int[entry];
                                    int i12 = i11;
                                    while (i12 < entry) {
                                        int i13 = i12 + 1;
                                        try {
                                            iArr[i12] = Integer.parseInt(strArr[i13]);
                                        } catch (NumberFormatException unused) {
                                        }
                                        i12 = i13;
                                    }
                                    bVar2.a(iArr);
                                }
                                z11 = z11;
                            }
                            if (qVar.f33222i == 0 && qVar.f33223j == 0) {
                                qVar.f33222i = qVar.f33218e;
                                qVar.f33223j = qVar.f33219f;
                            }
                            if (bVar != null && bVar.f33589b > 0) {
                                qVar.f33227n = (String[]) bVar.E(new com.badlogic.gdx.utils.e() { // from class: com.badlogic.gdx.graphics.g2d.l
                                    @Override // com.badlogic.gdx.utils.e
                                    public final Object get(int i14) {
                                        return k.c.b(i14);
                                    }
                                });
                                qVar.f33228o = (int[][]) bVar2.E(new com.badlogic.gdx.utils.e() { // from class: com.badlogic.gdx.graphics.g2d.m
                                    @Override // com.badlogic.gdx.utils.e
                                    public final Object get(int i14) {
                                        return k.c.a(i14);
                                    }
                                });
                                bVar.clear();
                                bVar2.clear();
                            }
                            this.regions.a(qVar);
                            i10 = i11;
                        }
                    }
                    p0.a(bufferedReaderO);
                    if (zArr[i10]) {
                        this.regions.sort(new e());
                    }
                } catch (Exception e11) {
                    e = e11;
                    str = null;
                }
            } catch (Throwable th) {
                p0.a(bufferedReaderO);
                throw th;
            }
        }

        public c(i3.a aVar, i3.a aVar2, boolean z10) {
            load(aVar, aVar2, z10);
        }
    }

    public k(i3.a aVar) {
        this(aVar, aVar.j());
    }

    public k(i3.a aVar, i3.a aVar2) {
        this(aVar, aVar2, false);
    }

    public static class a extends n {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f33159h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f33160i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f33161j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f33162k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f33163l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f33164m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f33165n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f33166o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f33167p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f33168q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String[] f33169r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int[][] f33170s;

        public a(Texture texture, int i10, int i11, int i12, int i13) {
            super(texture, i10, i11, i12, i13);
            this.f33159h = -1;
            this.f33165n = i12;
            this.f33166o = i13;
            this.f33163l = i12;
            this.f33164m = i13;
        }

        @Override // com.badlogic.gdx.graphics.g2d.n
        public void a(boolean z10, boolean z11) {
            super.a(z10, z11);
            if (z10) {
                this.f33161j = (this.f33165n - this.f33161j) - q();
            }
            if (z11) {
                this.f33162k = (this.f33166o - this.f33162k) - p();
            }
        }

        public int[] o(String str) {
            String[] strArr = this.f33169r;
            if (strArr == null) {
                return null;
            }
            int length = strArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (str.equals(this.f33169r[i10])) {
                    return this.f33170s[i10];
                }
            }
            return null;
        }

        public float p() {
            return this.f33167p ? this.f33163l : this.f33164m;
        }

        public float q() {
            return this.f33167p ? this.f33164m : this.f33163l;
        }

        public String toString() {
            return this.f33160i;
        }

        public a(a aVar) {
            this.f33159h = -1;
            m(aVar);
            this.f33159h = aVar.f33159h;
            this.f33160i = aVar.f33160i;
            this.f33161j = aVar.f33161j;
            this.f33162k = aVar.f33162k;
            this.f33163l = aVar.f33163l;
            this.f33164m = aVar.f33164m;
            this.f33165n = aVar.f33165n;
            this.f33166o = aVar.f33166o;
            this.f33167p = aVar.f33167p;
            this.f33168q = aVar.f33168q;
            this.f33169r = aVar.f33169r;
            this.f33170s = aVar.f33170s;
        }
    }

    public k(i3.a aVar, i3.a aVar2, boolean z10) {
        this(new c(aVar, aVar2, z10));
    }

    public k(c cVar) {
        this.f33157a = new a0<>(4);
        this.f33158b = new com.badlogic.gdx.utils.b<>();
        G(cVar);
    }

    public static class b extends i {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final a f33171u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f33172v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public float f33173w;

        public b(a aVar) {
            this.f33171u = new a(aVar);
            this.f33172v = aVar.f33161j;
            this.f33173w = aVar.f33162k;
            m(aVar);
            D(aVar.f33165n / 2.0f, aVar.f33166o / 2.0f);
            int iC = aVar.c();
            int iB = aVar.b();
            if (aVar.f33167p) {
                super.y(true);
                super.A(aVar.f33161j, aVar.f33162k, iB, iC);
            } else {
                super.A(aVar.f33161j, aVar.f33162k, iC, iB);
            }
            B(1.0f, 1.0f, 1.0f, 1.0f);
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public void A(float f10, float f11, float f12, float f13) {
            a aVar = this.f33171u;
            float f14 = f12 / aVar.f33165n;
            float f15 = f13 / aVar.f33166o;
            float f16 = this.f33172v * f14;
            aVar.f33161j = f16;
            float f17 = this.f33173w * f15;
            aVar.f33162k = f17;
            boolean z10 = aVar.f33167p;
            super.A(f10 + f16, f11 + f17, (z10 ? aVar.f33164m : aVar.f33163l) * f14, (z10 ? aVar.f33163l : aVar.f33164m) * f15);
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public void D(float f10, float f11) {
            a aVar = this.f33171u;
            super.D(f10 - aVar.f33161j, f11 - aVar.f33162k);
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public void I(float f10, float f11) {
            A(w(), x(), f10, f11);
        }

        public float K() {
            return super.q() / this.f33171u.p();
        }

        public float L() {
            return super.v() / this.f33171u.q();
        }

        @Override // com.badlogic.gdx.graphics.g2d.i, com.badlogic.gdx.graphics.g2d.n
        public void a(boolean z10, boolean z11) {
            if (this.f33171u.f33167p) {
                super.a(z11, z10);
            } else {
                super.a(z10, z11);
            }
            float fR = r();
            float fS = s();
            a aVar = this.f33171u;
            float f10 = aVar.f33161j;
            float f11 = aVar.f33162k;
            float fL = L();
            float fK = K();
            a aVar2 = this.f33171u;
            aVar2.f33161j = this.f33172v;
            aVar2.f33162k = this.f33173w;
            aVar2.a(z10, z11);
            a aVar3 = this.f33171u;
            float f12 = aVar3.f33161j;
            this.f33172v = f12;
            float f13 = aVar3.f33162k;
            this.f33173w = f13;
            float f14 = f12 * fL;
            aVar3.f33161j = f14;
            float f15 = f13 * fK;
            aVar3.f33162k = f15;
            J(f14 - f10, f15 - f11);
            D(fR, fS);
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public float q() {
            return (super.q() / this.f33171u.p()) * this.f33171u.f33166o;
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public float r() {
            return super.r() + this.f33171u.f33161j;
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public float s() {
            return super.s() + this.f33171u.f33162k;
        }

        public String toString() {
            return this.f33171u.toString();
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public float v() {
            return (super.v() / this.f33171u.q()) * this.f33171u.f33165n;
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public float w() {
            return super.w() - this.f33171u.f33161j;
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public float x() {
            return super.x() - this.f33171u.f33162k;
        }

        @Override // com.badlogic.gdx.graphics.g2d.i
        public void y(boolean z10) {
            super.y(z10);
            float fR = r();
            float fS = s();
            a aVar = this.f33171u;
            float f10 = aVar.f33161j;
            float f11 = aVar.f33162k;
            float fL = L();
            float fK = K();
            if (z10) {
                a aVar2 = this.f33171u;
                aVar2.f33161j = f11;
                aVar2.f33162k = ((aVar2.f33166o * fK) - f10) - (aVar2.f33163l * fL);
            } else {
                a aVar3 = this.f33171u;
                aVar3.f33161j = ((aVar3.f33165n * fL) - f11) - (aVar3.f33164m * fK);
                aVar3.f33162k = f10;
            }
            a aVar4 = this.f33171u;
            J(aVar4.f33161j - f10, aVar4.f33162k - f11);
            D(fR, fS);
        }

        public b(b bVar) {
            this.f33171u = bVar.f33171u;
            this.f33172v = bVar.f33172v;
            this.f33173w = bVar.f33173w;
            z(bVar);
        }
    }
}
