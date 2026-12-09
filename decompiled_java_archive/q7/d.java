package q7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.k;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.z;
import com.esotericsoftware.spine.l;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static d f70322m;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Pixmap f70333k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z<String, k> f70323a = new z<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z<String, com.badlogic.gdx.utils.b<String>> f70324b = new z<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z<String, Texture> f70325c = new z<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z<String, n> f70326d = new z<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z<String, NinePatchDrawable> f70327e = new z<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z<String, BitmapFont> f70328f = new z<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z<String, e3.b> f70329g = new z<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z<String, e3.a> f70330h = new z<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z<String, k> f70331i = new z<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z<String, l> f70332j = new z<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ExecutorService f70334l = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: q7.b
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return d.c(runnable);
        }
    });

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f70335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f70336b;

        public a(String str, String str2) {
            this.f70335a = str;
            this.f70336b = str2;
        }
    }

    public static class b implements e3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e3.b f70337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ExecutorService f70338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f70339c = false;

        public b(e3.b bVar, ExecutorService executorService) {
            this.f70337a = bVar;
            this.f70338b = executorService;
        }

        public static /* synthetic */ void d(b bVar, Runnable runnable) {
            if (bVar.f70339c) {
                return;
            }
            runnable.run();
        }

        @Override // e3.b, com.badlogic.gdx.utils.n
        public void dispose() {
            this.f70339c = true;
            this.f70337a.dispose();
        }

        public final void o(final Runnable runnable) {
            if (f9.b.f65220a) {
                this.f70338b.submit(new Runnable() { // from class: q7.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.b.d(this.f70341a, runnable);
                    }
                });
            }
        }

        @Override // e3.b
        public long play() {
            final e3.b bVar = this.f70337a;
            Objects.requireNonNull(bVar);
            o(new Runnable() { // from class: q7.e
                @Override // java.lang.Runnable
                public final void run() {
                    bVar.play();
                }
            });
            return -1L;
        }

        @Override // e3.b
        public void stop() {
            this.f70337a.stop();
        }
    }

    public d() {
        int iIndexOf;
        if (d3.g.f64391e == null || d3.g.f64387a == null) {
            return;
        }
        try {
            i3.a aVarA = g.a("atlas/game_assets.txt");
            if (aVarA.c()) {
                for (String str : aVarA.n(C.UTF8_NAME).split("\n")) {
                    String strTrim = str.trim();
                    if (!strTrim.isEmpty() && (iIndexOf = strTrim.indexOf(58)) > 0) {
                        String strSubstring = strTrim.substring(0, iIndexOf);
                        com.badlogic.gdx.utils.b<String> bVar = new com.badlogic.gdx.utils.b<>();
                        for (String str2 : strTrim.substring(iIndexOf + 1).split(";")) {
                            String strTrim2 = str2.trim();
                            if (!strTrim2.isEmpty()) {
                                bVar.a(strTrim2);
                            }
                        }
                        this.f70324b.r(strSubstring, bVar);
                    }
                }
                d3.g.f64387a.log("AssetLoader", "Loaded game assets index: " + this.f70324b.f33821a + " games found.");
            }
        } catch (Exception e10) {
            d3.g.f64387a.a("AssetLoader", "Failed to load game assets index", e10);
        }
    }

    public static /* synthetic */ void a(d dVar, String str) {
        dVar.getClass();
        try {
            dVar.s(str);
        } catch (Exception e10) {
            d3.g.f64387a.b("AssetLoader", "Lỗi preload Sound: " + str + ", " + e10.getMessage());
        }
    }

    public static /* synthetic */ void b(d dVar, String str) {
        dVar.getClass();
        try {
            dVar.k(str);
        } catch (Exception e10) {
            d3.g.f64387a.b("AssetLoader", "Lỗi preload Music: " + str + ", " + e10.getMessage());
        }
    }

    public static /* synthetic */ Thread c(Runnable runnable) {
        Thread thread = new Thread(runnable, "audio-thread");
        thread.setDaemon(true);
        return thread;
    }

    public static String d(String str) {
        int length = str.length();
        while (length > 0 && Character.isDigit(str.charAt(length - 1))) {
            length--;
        }
        return str.substring(0, length);
    }

    public static d i() {
        if (f70322m == null) {
            f70322m = new d();
        }
        return f70322m;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    public static a j(String str) {
        String str2;
        String strReplace = str.replace("\\", "/");
        if (!strReplace.endsWith(".png") || strReplace.contains("/spine/") || strReplace.contains("/particle/")) {
            return null;
        }
        if (strReplace.startsWith("games/")) {
            strReplace = strReplace.substring(6);
        }
        String[] strArrSplit = strReplace.split("/");
        if (strArrSplit.length < 3) {
            return null;
        }
        String str3 = strArrSplit[0];
        String str4 = strArrSplit[1];
        if (str3.equals("shared")) {
            if (str4.equals("atlas0") || str4.equals("atlas1") || str4.equals("atlas2")) {
                str2 = "shared" + str4.substring(5);
            } else {
                str2 = null;
            }
        } else if (str4.equals("atlas0")) {
            str2 = str3 + "0";
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        String strSubstring = strReplace.substring((str3 + "/" + str4 + "/").length());
        return new a(str2, strSubstring.substring(0, strSubstring.length() - 4).replace("/", "_"));
    }

    public static String q(String str) {
        if (str.endsWith(".mp3") || str.endsWith(".wav")) {
            String str2 = str.substring(0, str.lastIndexOf(46)) + ".ogg";
            if (g.a(str2).c()) {
                return str2;
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e() {
        z.a<String, k> it = this.f70323a.d().iterator();
        while (it.hasNext()) {
            z.b next = it.next();
            ((k) next.f33836b).dispose();
            d3.g.f64387a.log("AssetLoader", "Disposed TextureAtlas: " + ((String) next.f33835a));
        }
        this.f70323a.clear();
        z.a<String, Texture> it2 = this.f70325c.d().iterator();
        while (it2.hasNext()) {
            z.b next2 = it2.next();
            ((Texture) next2.f33836b).dispose();
            d3.g.f64387a.log("AssetLoader", "Disposed raw Texture: " + ((String) next2.f33835a));
        }
        this.f70325c.clear();
        Pixmap pixmap = this.f70333k;
        if (pixmap != null) {
            pixmap.dispose();
            this.f70333k = null;
        }
        this.f70326d.clear();
        this.f70327e.clear();
        z.a<String, BitmapFont> it3 = this.f70328f.d().iterator();
        while (it3.hasNext()) {
            z.b next3 = it3.next();
            ((BitmapFont) next3.f33836b).dispose();
            d3.g.f64387a.log("AssetLoader", "Disposed Font: " + ((String) next3.f33835a));
        }
        this.f70328f.clear();
        this.f70334l.shutdownNow();
        try {
            this.f70334l.awaitTermination(200L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        z.a<String, e3.b> it4 = this.f70329g.d().iterator();
        while (it4.hasNext()) {
            z.b next4 = it4.next();
            ((e3.b) next4.f33836b).dispose();
            d3.g.f64387a.log("AssetLoader", "Disposed Sound: " + ((String) next4.f33835a));
        }
        this.f70329g.clear();
        z.a<String, e3.a> it5 = this.f70330h.d().iterator();
        while (it5.hasNext()) {
            z.b next5 = it5.next();
            ((e3.a) next5.f33836b).stop();
            ((e3.a) next5.f33836b).dispose();
            d3.g.f64387a.log("AssetLoader", "Disposed Music: " + ((String) next5.f33835a));
        }
        this.f70330h.clear();
        z.a<String, k> it6 = this.f70331i.d().iterator();
        while (it6.hasNext()) {
            z.b next6 = it6.next();
            ((k) next6.f33836b).dispose();
            d3.g.f64387a.log("AssetLoader", "Disposed Spine atlas: " + ((String) next6.f33835a));
        }
        this.f70331i.clear();
        this.f70332j.clear();
        f70322m = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(String str) {
        String str2;
        if (str == null || str.isEmpty()) {
            return;
        }
        if (str.endsWith("/")) {
            str2 = str;
        } else {
            str2 = str + "/";
        }
        String str3 = "games/" + str2;
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b();
        z.c<String> it = this.f70323a.n().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (d(next).equals(str.replace("/", ""))) {
                bVar.a(next);
            }
        }
        com.badlogic.gdx.utils.b.C0105b it2 = bVar.iterator();
        while (it2.hasNext()) {
            String str4 = (String) it2.next();
            k kVarT = this.f70323a.t(str4);
            if (kVarT != null) {
                kVarT.dispose();
                d3.g.f64387a.log("AssetLoader", "Disposed TextureAtlas: atlas/" + str4 + ".atlas");
            }
        }
        com.badlogic.gdx.utils.b bVar2 = new com.badlogic.gdx.utils.b();
        z.c<String> it3 = this.f70325c.n().iterator();
        while (it3.hasNext()) {
            String next2 = it3.next();
            if (next2.startsWith(str2) || next2.startsWith(str3)) {
                bVar2.a(next2);
            }
        }
        com.badlogic.gdx.utils.b.C0105b it4 = bVar2.iterator();
        while (it4.hasNext()) {
            String str5 = (String) it4.next();
            Texture textureT = this.f70325c.t(str5);
            if (textureT != null) {
                textureT.dispose();
                d3.g.f64387a.log("AssetLoader", "Disposed raw Texture: " + str5);
            }
        }
        com.badlogic.gdx.utils.b bVar3 = new com.badlogic.gdx.utils.b();
        z.c<String> it5 = this.f70326d.n().iterator();
        while (it5.hasNext()) {
            String next3 = it5.next();
            if (next3.startsWith(str2) || next3.startsWith(str3)) {
                bVar3.a(next3);
            }
        }
        com.badlogic.gdx.utils.b.C0105b it6 = bVar3.iterator();
        while (it6.hasNext()) {
            this.f70326d.t((String) it6.next());
        }
        com.badlogic.gdx.utils.b bVar4 = new com.badlogic.gdx.utils.b();
        z.c<String> it7 = this.f70327e.n().iterator();
        while (it7.hasNext()) {
            String next4 = it7.next();
            if (next4.startsWith(str2) || next4.startsWith(str3)) {
                bVar4.a(next4);
            }
        }
        com.badlogic.gdx.utils.b.C0105b it8 = bVar4.iterator();
        while (it8.hasNext()) {
            this.f70327e.t((String) it8.next());
        }
        com.badlogic.gdx.utils.b bVar5 = new com.badlogic.gdx.utils.b();
        z.c<String> it9 = this.f70329g.n().iterator();
        while (it9.hasNext()) {
            String next5 = it9.next();
            if (next5.startsWith(str2) || next5.startsWith(str3)) {
                bVar5.a(next5);
            }
        }
        com.badlogic.gdx.utils.b.C0105b it10 = bVar5.iterator();
        while (it10.hasNext()) {
            String str6 = (String) it10.next();
            e3.b bVarT = this.f70329g.t(str6);
            if (bVarT != null) {
                bVarT.dispose();
                d3.g.f64387a.log("AssetLoader", "Disposed Sound: " + str6);
            }
        }
        com.badlogic.gdx.utils.b bVar6 = new com.badlogic.gdx.utils.b();
        z.c<String> it11 = this.f70330h.n().iterator();
        while (it11.hasNext()) {
            String next6 = it11.next();
            if (next6.startsWith(str2) || next6.startsWith(str3)) {
                bVar6.a(next6);
            }
        }
        com.badlogic.gdx.utils.b.C0105b it12 = bVar6.iterator();
        while (it12.hasNext()) {
            String str7 = (String) it12.next();
            e3.a aVarT = this.f70330h.t(str7);
            if (aVarT != null) {
                aVarT.stop();
                aVarT.dispose();
                d3.g.f64387a.log("AssetLoader", "Disposed Music: " + str7);
            }
        }
    }

    public boolean g(String str) {
        a aVarJ = j(str);
        if (aVarJ != null) {
            t(aVarJ.f70335a);
            k kVarF = this.f70323a.f(aVarJ.f70335a);
            if (kVarF != null && kVarF.o(aVarJ.f70336b) != null) {
                return true;
            }
        }
        return g.a(str).c();
    }

    public BitmapFont h(String str) {
        String str2 = "font_line";
        if (!"fontBig".equals(str) && !"font_line".equals(str)) {
            str2 = "font";
        }
        String str3 = "fonts/" + f9.c.a() + "/bitmapFont/" + str2 + ".fnt";
        BitmapFont bitmapFontF = this.f70328f.f(str3);
        if (bitmapFontF != null) {
            return bitmapFontF;
        }
        BitmapFont bitmapFont = new BitmapFont(g.a(str3));
        Texture textureF = bitmapFont.getRegion().f();
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
        textureF.H(textureFilter, textureFilter);
        this.f70328f.r(str3, bitmapFont);
        d3.g.f64387a.log("AssetLoader", "Loaded Font: " + str3);
        return bitmapFont;
    }

    public synchronized e3.a k(String str) {
        e3.a aVarF = this.f70330h.f(str);
        if (aVarF != null) {
            return aVarF;
        }
        String strQ = q(str);
        e3.a aVarD = d3.g.f64389c.d(g.a(strQ));
        this.f70330h.r(str, aVarD);
        d3.g.f64387a.log("AssetLoader", "Loaded Music: " + strQ);
        return aVarD;
    }

    public NinePatchDrawable l(String str, int i10, int i11, int i12, int i13) {
        String str2 = str + ":" + i10 + "," + i11 + "," + i12 + "," + i13;
        NinePatchDrawable ninePatchDrawableF = this.f70327e.f(str2);
        if (ninePatchDrawableF != null) {
            return ninePatchDrawableF;
        }
        NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(new com.badlogic.gdx.graphics.g2d.e(p(str), i10, i11, i12, i13));
        this.f70327e.r(str2, ninePatchDrawable);
        return ninePatchDrawable;
    }

    public void m(String str) {
        com.badlogic.gdx.utils.b<String> bVarT;
        if (str == null || str.isEmpty() || (bVarT = this.f70324b.t(str)) == null || bVarT.f33589b == 0) {
            return;
        }
        d3.g.f64387a.log("AssetLoader", "--- Preloading raw assets for: " + str + " ---");
        com.badlogic.gdx.utils.b.C0105b<String> it = bVarT.iterator();
        while (it.hasNext()) {
            String next = it.next();
            try {
                String lowerCase = next.toLowerCase();
                if (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".wav") || lowerCase.endsWith(".ogg")) {
                    if (lowerCase.contains("/music/")) {
                        k(next);
                    } else {
                        s(next);
                    }
                } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png")) {
                    p(next);
                }
            } catch (Exception e10) {
                d3.g.f64387a.a("AssetLoader", "Failed to preload asset: " + next, e10);
            }
        }
    }

    public void n(final String str) {
        this.f70334l.submit(new Runnable() { // from class: q7.a
            @Override // java.lang.Runnable
            public final void run() {
                d.b(this.f70318a, str);
            }
        });
    }

    public void o(final String str) {
        this.f70334l.submit(new Runnable() { // from class: q7.c
            @Override // java.lang.Runnable
            public final void run() {
                d.a(this.f70320a, str);
            }
        });
    }

    public n p(String str) {
        n nVarF = this.f70326d.f(str);
        if (nVarF != null) {
            return nVarF;
        }
        a aVarJ = j(str);
        if (aVarJ != null) {
            t(aVarJ.f70335a);
            k kVarF = this.f70323a.f(aVarJ.f70335a);
            if (kVarF != null) {
                k.a aVarO = kVarF.o(aVarJ.f70336b);
                if (aVarO != null) {
                    this.f70326d.r(str, aVarO);
                    return aVarO;
                }
                d3.g.f64387a.log("AssetLoader", "Region '" + aVarJ.f70336b + "' not found in atlas: " + aVarJ.f70335a + ", falling back to raw.");
            }
        }
        Texture textureF = this.f70325c.f(str);
        if (textureF == null) {
            if (!g.a(str).c()) {
                throw new GdxRuntimeException("Couldn't load file: " + str);
            }
            textureF = new Texture(h.u(str));
            Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
            textureF.H(textureFilter, textureFilter);
            this.f70325c.r(str, textureF);
            d3.g.f64387a.log("AssetLoader", "Loaded raw Texture: " + str);
        }
        n nVar = new n(textureF);
        this.f70326d.r(str, nVar);
        return nVar;
    }

    public l r(String str, String str2) {
        l lVarF = this.f70332j.f(str2);
        if (lVarF != null) {
            return lVarF;
        }
        k kVarF = this.f70331i.f(str);
        if (kVarF == null) {
            kVarF = new k(h.u(str));
            this.f70331i.r(str, kVarF);
        }
        l lVarF2 = new com.esotericsoftware.spine.k(kVarF).f(g.a(str2));
        this.f70332j.r(str2, lVarF2);
        d3.g.f64387a.log("AssetLoader", "Loaded Spine: " + str2);
        return lVarF2;
    }

    public synchronized e3.b s(String str) {
        e3.b bVarF = this.f70329g.f(str);
        if (bVarF != null) {
            return bVarF;
        }
        String strQ = q(str);
        b bVar = new b(d3.g.f64389c.o(g.a(strQ)), this.f70334l);
        this.f70329g.r(str, bVar);
        d3.g.f64387a.log("AssetLoader", "Loaded Sound: " + strQ);
        return bVar;
    }

    public void t(String str) {
        if (this.f70323a.c(str)) {
            return;
        }
        String str2 = "atlas/" + str + ".atlas";
        if (g.a(str2).c()) {
            try {
                this.f70323a.r(str, new k(h.u(str2)));
                d3.g.f64387a.log("AssetLoader", "Loaded TextureAtlas: " + str2);
                m(d(str));
            } catch (Exception e10) {
                d3.g.f64387a.a("AssetLoader", "Failed to load atlas: " + str2, e10);
            }
        }
    }

    public n u() {
        n nVarF = this.f70326d.f("__white1x1");
        if (nVarF != null) {
            return nVarF;
        }
        Pixmap.Format format = Pixmap.Format.RGBA8888;
        Pixmap pixmap = new Pixmap(1, 1, format);
        pixmap.setColor(Color.WHITE);
        pixmap.F();
        Texture texture = new Texture(new j3.k(pixmap, format, false, false, true));
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
        texture.H(textureFilter, textureFilter);
        this.f70333k = pixmap;
        this.f70325c.r("__white1x1", texture);
        n nVar = new n(texture);
        this.f70326d.r("__white1x1", nVar);
        return nVar;
    }
}
