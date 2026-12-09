package com.mygdx.screen;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mygdx.AssetPackController;
import d3.g;
import o7.i;

/* JADX INFO: loaded from: classes5.dex */
public class LoadingScreen extends com.mygdx.screen.a {
    public Group A;
    public Image B;
    public Label C;
    public AssetPackController.State D;
    public int E;
    public final com.badlogic.gdx.utils.b<Runnable> F;
    public int G;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f60740v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f60741w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f60742x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f60743y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f60744z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f60745a;

        public a(String str) {
            this.f60745a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            q7.d.i().t(this.f60745a);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q7.d.i().h("font");
            q7.d.i().h("fontBig");
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q7.d.i().p("menu/texture/bg_menu.jpg");
            q7.d.i().p("menu/atlas0/menu/shelf.png");
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q7.d.i().s("menu/sound/pop.mp3");
            q7.d.i().n("menu/music/music.mp3");
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f60750a;

        public e(Runnable runnable) {
            this.f60750a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f60750a.run();
            } catch (Exception e10) {
                g.f64387a.b("LoadingScreen", "Lỗi nạp trước tài nguyên: " + e10.getMessage());
            }
            LoadingScreen.this.x0();
        }
    }

    public static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60752a;

        static {
            int[] iArr = new int[AssetPackController.State.values().length];
            f60752a = iArr;
            try {
                iArr[AssetPackController.State.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60752a[AssetPackController.State.WAITING_FOR_WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f60752a[AssetPackController.State.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public LoadingScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f60742x = 0.0f;
        this.f60743y = false;
        this.f60744z = false;
        this.E = -1;
        this.F = new com.badlogic.gdx.utils.b<>();
        this.G = 0;
    }

    public final boolean A0() {
        return this.f60742x < 8.0f && this.f60782a.f60721b.g();
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.a
    public void c0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        if (!this.f60782a.l()) {
            this.f60782a.f60726g.x();
        }
        Image image = new Image(q7.d.i().u());
        image.setSize(fI, fH);
        this.f60784c.addActor(image);
        i iVar = new i(q7.d.i().r("first/spine/logo/Logo.atlas", "first/spine/logo/Logo.skel"), BuildConfig.FLAVOR, "animation");
        this.f60740v = iVar;
        float f10 = fH / 2.0f;
        this.f60741w = f10;
        iVar.setPosition(-500.0f, f10);
        this.f60740v.addAction(Actions.moveTo(fI / 2.0f, this.f60741w, 0.4f, com.badlogic.gdx.math.d.O));
        this.f60784c.addActor(this.f60740v);
        v0(fI, this.f60741w - 400.0f);
    }

    @Override // com.mygdx.screen.a, d3.l
    public void e(float f10) {
        super.e(f10);
        z0();
        float fMin = this.f60742x + Math.min(f10, 0.033333335f);
        this.f60742x = fMin;
        if (fMin < 3.0f || !this.f60743y || A0()) {
            return;
        }
        w0();
    }

    @Override // com.mygdx.screen.a
    public void h0() {
        String[] strArr = {"shared0", "menu0"};
        for (int i10 = 0; i10 < 2; i10++) {
            this.F.a(new a(strArr[i10]));
        }
        this.F.a(new b());
        this.F.a(new c());
        this.F.a(new d());
        x0();
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    public final void v0(float f10, float f11) {
        Group group = new Group();
        this.A = group;
        group.setSize(600.0f, 24.0f);
        float f12 = f10 / 2.0f;
        this.A.setPosition(f12, f11, 1);
        this.A.setVisible(false);
        Image image = new Image(q7.d.i().u());
        image.setSize(600.0f, 24.0f);
        image.setColor(0.0f, 0.0f, 0.0f, 0.15f);
        this.A.addActor(image);
        Image image2 = new Image(q7.d.i().u());
        this.B = image2;
        image2.setSize(0.0f, 24.0f);
        this.B.setColor(0.36f, 0.79f, 0.3f, 1.0f);
        this.A.addActor(this.B);
        this.f60784c.addActor(this.A);
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font_line"), Color.valueOf("555555ff")));
        this.C = label;
        label.setAlignment(1);
        this.C.setSize(f10, 60.0f);
        this.C.setPosition(f12, f11 - 60.0f, 1);
        this.C.setVisible(false);
        this.f60784c.addActor(this.C);
    }

    public final void w0() {
        if (this.f60744z) {
            return;
        }
        this.f60744z = true;
        this.f60782a.f60721b.f();
        this.f60740v.clearActions();
        this.f60740v.addAction(Actions.moveTo(this.f60783b.i() + 500.0f, this.f60741w, 0.4f, com.badlogic.gdx.math.d.N));
        this.f60782a.e(new MenuScreen(this.f60782a));
    }

    public final void x0() {
        int i10 = this.G;
        com.badlogic.gdx.utils.b<Runnable> bVar = this.F;
        if (i10 >= bVar.f33589b) {
            this.f60743y = true;
            return;
        }
        this.G = i10 + 1;
        g.f64387a.m(new e(bVar.get(i10)));
    }

    public final String y0(AssetPackController.State state, int i10) {
        int i11 = f.f60752a[state.ordinal()];
        if (i11 == 1) {
            return f9.c.b("downloading") + " " + i10 + "%";
        }
        if (i11 == 2) {
            return f9.c.b("pack_err_wifi");
        }
        if (i11 != 3) {
            return f9.c.b("pending");
        }
        String strY = this.f60782a.f60726g.y();
        if (strY == null) {
            strY = "pack_err_other";
        }
        return f9.c.b(strY);
    }

    public final void z0() {
        AssetPackController.State state = this.f60782a.f60726g.getState();
        int iV = this.f60782a.f60726g.v();
        if (state == this.D && iV == this.E) {
            return;
        }
        this.D = state;
        this.E = iV;
        boolean z10 = state != AssetPackController.State.READY;
        this.A.setVisible(z10);
        this.C.setVisible(z10);
        if (z10) {
            this.B.setWidth((com.badlogic.gdx.math.f.f(iV, 0, 100) * 600.0f) / 100.0f);
            this.C.setText(y0(state, iV));
        }
    }
}
