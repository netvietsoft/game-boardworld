package com.badlogic.gdx.backends.android;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.n0;
import d3.d;
import d3.g;
import d3.k;
import f3.e;
import f3.f;
import f3.f0;
import f3.g0;
import f3.h;
import f3.j;
import f3.j0;
import f3.l0;
import f3.m0;
import f3.o0;
import f3.q;
import f3.y;

/* JADX INFO: loaded from: classes.dex */
public class AndroidApplication extends Activity implements f3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f32784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f32785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f32786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f32787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f32788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f32789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d3.c f32790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f32791h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f32798o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g3.c f32802s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f32792i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Runnable> f32793j = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Runnable> f32794k = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n0<d3.j> f32795l = new n0<>(new com.badlogic.gdx.utils.e() { // from class: f3.a
        @Override // com.badlogic.gdx.utils.e
        public final Object get(int i10) {
            return AndroidApplication.s(i10);
        }
    });

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<h> f32796m = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f32797n = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f32799p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f32800q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f32801r = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f32803t = false;

    public class a implements d3.j {
        public a() {
        }

        @Override // d3.j
        public void dispose() {
            AndroidApplication.this.f32786c.dispose();
        }

        @Override // d3.j
        public void pause() {
            AndroidApplication.this.f32786c.pause();
        }

        @Override // d3.j
        public void resume() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidApplication.this.f32802s.start();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidApplication.this.finish();
        }
    }

    public static /* synthetic */ d3.j[] s(int i10) {
        return new d3.j[i10];
    }

    public d A() {
        return this.f32798o;
    }

    public d3.e B() {
        return this.f32786c;
    }

    public Files C() {
        return this.f32787d;
    }

    public g3.c D() {
        return this.f32802s;
    }

    public Net E() {
        return this.f32788e;
    }

    public int F() {
        return Build.VERSION.SDK_INT;
    }

    public final void G(d3.c cVar, f3.c cVar2, boolean z10) {
        if (F() < 21) {
            throw new GdxRuntimeException("libGDX requires Android API Level 21 or later.");
        }
        cVar2.f65005w.load();
        I(new f3.d());
        q qVarW = w(cVar2);
        this.f32784a = qVarW;
        this.f32785b = x(this, this, qVarW.f65092a, cVar2);
        this.f32786c = u(this, cVar2);
        this.f32787d = v();
        this.f32788e = new f0(this, cVar2);
        this.f32790g = cVar;
        this.f32791h = new Handler();
        this.f32799p = cVar2.f65001s;
        this.f32789f = new f(this);
        this.f32803t = cVar2.f65004v;
        e(new a());
        g.f64387a = this;
        g.f64390d = f();
        g.f64389c = B();
        g.f64391e = C();
        g.f64388b = o();
        g.f64392f = E();
        if (!z10) {
            try {
                requestWindowFeature(1);
            } catch (Exception e10) {
                c("AndroidApplication", "Content already displayed, cannot request FEATURE_NO_TITLE", e10);
            }
            getWindow().setFlags(1024, 1024);
            getWindow().clearFlags(com.ironsource.mediationsdk.metadata.a.f51535o);
            setContentView(this.f32784a.p(), y());
        }
        z(cVar2.f64996n);
        p(this.f32799p);
        if (this.f32799p) {
            new j0().a(this);
        }
        if (getResources().getConfiguration().keyboard != 1) {
            this.f32785b.a(true);
        }
        J(this.f32803t);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f32802s = new g3.a(this);
        } else {
            this.f32802s = new g3.d(this);
        }
    }

    public View H(d3.c cVar, f3.c cVar2) {
        G(cVar, cVar2, true);
        return this.f32784a.p();
    }

    public void I(d dVar) {
        this.f32798o = dVar;
    }

    @TargetApi(28)
    public final void J(boolean z10) {
        if (!z10 || F() < 28) {
            return;
        }
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
    }

    @Override // com.badlogic.gdx.Application
    public void a(String str, String str2, Throwable th) {
        if (this.f32797n >= 1) {
            A().a(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void b(String str, String str2) {
        if (this.f32797n >= 1) {
            A().b(str, str2);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void c(String str, String str2, Throwable th) {
        if (this.f32797n >= 2) {
            A().c(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void d() {
        this.f32791h.post(new c());
    }

    @Override // com.badlogic.gdx.Application
    public void e(d3.j jVar) {
        synchronized (this.f32795l) {
            this.f32795l.a(jVar);
        }
    }

    @Override // f3.b
    public y f() {
        return this.f32785b;
    }

    @Override // f3.b
    public com.badlogic.gdx.utils.b<Runnable> g() {
        return this.f32794k;
    }

    @Override // f3.b
    public Context getContext() {
        return this;
    }

    @Override // f3.b
    public Handler getHandler() {
        return this.f32791h;
    }

    @Override // com.badlogic.gdx.Application
    public Application.ApplicationType getType() {
        return Application.ApplicationType.Android;
    }

    @Override // f3.b
    public Window h() {
        return getWindow();
    }

    @Override // com.badlogic.gdx.Application
    public void i(d3.j jVar) {
        synchronized (this.f32795l) {
            this.f32795l.v(jVar, true);
        }
    }

    @Override // com.badlogic.gdx.Application
    public d3.c j() {
        return this.f32790g;
    }

    @Override // f3.b
    public com.badlogic.gdx.utils.b<Runnable> k() {
        return this.f32793j;
    }

    @Override // com.badlogic.gdx.Application
    public k l(String str) {
        return new g0(getSharedPreferences(str, 0));
    }

    @Override // com.badlogic.gdx.Application
    public void log(String str, String str2) {
        if (this.f32797n >= 2) {
            A().log(str, str2);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void m(Runnable runnable) {
        synchronized (this.f32793j) {
            this.f32793j.a(runnable);
            g.f64388b.g();
        }
    }

    @Override // com.badlogic.gdx.Application
    public com.badlogic.gdx.utils.h n() {
        return this.f32789f;
    }

    @Override // com.badlogic.gdx.Application
    public Graphics o() {
        return this.f32784a;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        synchronized (this.f32796m) {
            int i12 = 0;
            while (true) {
                try {
                    com.badlogic.gdx.utils.b<h> bVar = this.f32796m;
                    if (i12 < bVar.f33589b) {
                        bVar.get(i12).onActivityResult(i10, i11, intent);
                        i12++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f32785b.a(configuration.hardKeyboardHidden == 1);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f32802s.close();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        boolean zI = this.f32784a.i();
        boolean z10 = q.I;
        q.I = true;
        this.f32784a.x(true);
        this.f32784a.u();
        this.f32785b.onPause();
        if (isFinishing()) {
            this.f32784a.k();
            this.f32784a.m();
        }
        q.I = z10;
        this.f32784a.x(zI);
        this.f32784a.s();
        super.onPause();
        this.f32802s.c(null);
    }

    @Override // android.app.Activity
    public void onResume() {
        g.f64387a = this;
        g.f64390d = f();
        g.f64389c = B();
        g.f64391e = C();
        g.f64388b = o();
        g.f64392f = E();
        this.f32785b.onResume();
        q qVar = this.f32784a;
        if (qVar != null) {
            qVar.t();
        }
        if (this.f32792i) {
            this.f32792i = false;
        } else {
            this.f32784a.w();
        }
        this.f32801r = true;
        int i10 = this.f32800q;
        if (i10 == 1 || i10 == -1) {
            this.f32786c.resume();
            this.f32801r = false;
        }
        super.onResume();
        this.f32802s.c((f3.n0) g.f64390d);
        ((q) o()).p().post(new b());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        p(this.f32799p);
        if (!z10) {
            this.f32800q = 0;
            return;
        }
        this.f32800q = 1;
        if (this.f32801r) {
            this.f32786c.resume();
            this.f32801r = false;
        }
    }

    @Override // f3.b
    public void p(boolean z10) {
        if (z10) {
            getWindow().getDecorView().setSystemUiVisibility(5894);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void q(int i10) {
        this.f32797n = i10;
    }

    @Override // f3.b
    public n0<d3.j> r() {
        return this.f32795l;
    }

    public e u(Context context, f3.c cVar) {
        return !cVar.f64997o ? new l0(context, cVar) : new o0();
    }

    public j v() {
        getFilesDir();
        return new m0(getAssets(), this, true);
    }

    public q w(f3.c cVar) {
        com.badlogic.gdx.backends.android.surfaceview.b aVar = cVar.f64999q;
        if (aVar == null) {
            aVar = new com.badlogic.gdx.backends.android.surfaceview.a();
        }
        return new q(this, cVar, aVar);
    }

    public y x(Application application, Context context, Object obj, f3.c cVar) {
        return new f3.n0(this, this, this.f32784a.f65092a, cVar);
    }

    public FrameLayout.LayoutParams y() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        return layoutParams;
    }

    public void z(boolean z10) {
        if (z10) {
            getWindow().addFlags(128);
        }
    }
}
