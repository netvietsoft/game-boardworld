package com.badlogic.gdx.backends.android;

import android.app.WallpaperColors;
import android.os.Build;
import android.os.Bundle;
import android.service.wallpaper.WallpaperService;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.WindowManager;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.Color;
import d3.g;
import f3.b0;
import f3.c0;
import f3.k0;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidLiveWallpaperService extends WallpaperService {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f32822l = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32827e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.badlogic.gdx.backends.android.a f32823a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SurfaceHolder.Callback f32824b = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32828f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32829g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile a f32830h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f32831i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f32832j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile int[] f32833k = new int[0];

    public class a extends WallpaperService.Engine {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f32834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32836c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32837d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f32838e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32839f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32840g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f32841h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f32842i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f32843j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f32844k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f32845l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f32846m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f32847n;

        /* JADX INFO: renamed from: com.badlogic.gdx.backends.android.AndroidLiveWallpaperService$a$a, reason: collision with other inner class name */
        public class RunnableC0101a implements Runnable {
            public RunnableC0101a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar;
                boolean z10;
                synchronized (AndroidLiveWallpaperService.this.f32833k) {
                    a aVar2 = AndroidLiveWallpaperService.this.f32830h;
                    aVar = a.this;
                    z10 = aVar2 == aVar;
                }
                if (z10) {
                    k0 k0Var = (k0) AndroidLiveWallpaperService.this.f32823a.f32859g;
                    a aVar3 = a.this;
                    k0Var.c(aVar3.f32839f, aVar3.f32840g);
                }
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar;
                boolean z10;
                synchronized (AndroidLiveWallpaperService.this.f32833k) {
                    a aVar2 = AndroidLiveWallpaperService.this.f32830h;
                    aVar = a.this;
                    z10 = aVar2 == aVar;
                }
                if (z10) {
                    k0 k0Var = (k0) AndroidLiveWallpaperService.this.f32823a.f32859g;
                    a aVar3 = a.this;
                    k0Var.b(aVar3.f32842i, aVar3.f32843j, aVar3.f32844k, aVar3.f32845l, aVar3.f32846m, aVar3.f32847n);
                }
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f32851a;

            public c(boolean z10) {
                this.f32851a = z10;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z10;
                com.badlogic.gdx.backends.android.a aVar;
                synchronized (AndroidLiveWallpaperService.this.f32833k) {
                    try {
                        if (AndroidLiveWallpaperService.this.f32831i && AndroidLiveWallpaperService.this.f32832j == this.f32851a) {
                            z10 = false;
                        } else {
                            AndroidLiveWallpaperService.this.f32832j = this.f32851a;
                            AndroidLiveWallpaperService.this.f32831i = true;
                            z10 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z10 || (aVar = AndroidLiveWallpaperService.this.f32823a) == null) {
                    return;
                }
                ((k0) aVar.f32859g).a(this.f32851a);
            }
        }

        public a() {
            super(AndroidLiveWallpaperService.this);
            this.f32834a = false;
            this.f32838e = true;
            this.f32841h = true;
            this.f32842i = 0.0f;
            this.f32843j = 0.0f;
            this.f32844k = 0.0f;
            this.f32845l = 0.0f;
            this.f32846m = 0;
            this.f32847n = 0;
            if (AndroidLiveWallpaperService.f32822l) {
                Log.d("WallpaperService", " > AndroidWallpaperEngine() " + hashCode());
            }
        }

        public void a() {
            if (AndroidLiveWallpaperService.this.f32830h == this && (AndroidLiveWallpaperService.this.f32823a.f32859g instanceof k0) && !this.f32838e) {
                this.f32838e = true;
                AndroidLiveWallpaperService.this.f32823a.m(new RunnableC0101a());
            }
        }

        public void b() {
            if (AndroidLiveWallpaperService.this.f32830h == this && (AndroidLiveWallpaperService.this.f32823a.f32859g instanceof k0) && !this.f32841h) {
                this.f32841h = true;
                AndroidLiveWallpaperService.this.f32823a.m(new b());
            }
        }

        public void c() {
            if (AndroidLiveWallpaperService.this.f32830h == this && (AndroidLiveWallpaperService.this.f32823a.f32859g instanceof k0)) {
                AndroidLiveWallpaperService.this.f32823a.m(new c(AndroidLiveWallpaperService.this.f32830h.isPreview()));
            }
        }

        public final void d(int i10, int i11, int i12, boolean z10) {
            if (!z10) {
                AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
                if (i10 == androidLiveWallpaperService.f32825c && i11 == androidLiveWallpaperService.f32826d && i12 == androidLiveWallpaperService.f32827e) {
                    if (AndroidLiveWallpaperService.f32822l) {
                        Log.d("WallpaperService", " > surface is current, skipping surfaceChanged event");
                        return;
                    }
                    return;
                }
            }
            this.f32835b = i10;
            this.f32836c = i11;
            this.f32837d = i12;
            if (AndroidLiveWallpaperService.this.f32830h != this) {
                if (AndroidLiveWallpaperService.f32822l) {
                    Log.d("WallpaperService", " > engine is not active, skipping surfaceChanged event");
                    return;
                }
                return;
            }
            AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
            androidLiveWallpaperService2.f32825c = this.f32835b;
            androidLiveWallpaperService2.f32826d = this.f32836c;
            androidLiveWallpaperService2.f32827e = this.f32837d;
            SurfaceHolder.Callback callback = androidLiveWallpaperService2.f32824b;
            SurfaceHolder surfaceHolder = getSurfaceHolder();
            AndroidLiveWallpaperService androidLiveWallpaperService3 = AndroidLiveWallpaperService.this;
            callback.surfaceChanged(surfaceHolder, androidLiveWallpaperService3.f32825c, androidLiveWallpaperService3.f32826d, androidLiveWallpaperService3.f32827e);
        }

        public final void e(boolean z10) {
            if (this.f32834a == z10) {
                if (AndroidLiveWallpaperService.f32822l) {
                    Log.d("WallpaperService", " > visible state is current, skipping visibilityChanged event!");
                }
            } else {
                this.f32834a = z10;
                if (z10) {
                    g();
                } else {
                    f();
                }
            }
        }

        public void f() {
            AndroidLiveWallpaperService.this.f32829g--;
            if (AndroidLiveWallpaperService.f32822l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onPause() ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f32828f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f32830h == this);
                sb.append(", visible: ");
                sb.append(AndroidLiveWallpaperService.this.f32829g);
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine paused");
            AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
            if (androidLiveWallpaperService.f32829g >= androidLiveWallpaperService.f32828f) {
                Log.e("WallpaperService", "wallpaper lifecycle error, counted too many visible engines! repairing..");
                AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
                androidLiveWallpaperService2.f32829g = Math.max(androidLiveWallpaperService2.f32828f - 1, 0);
            }
            if (AndroidLiveWallpaperService.this.f32830h != null) {
                AndroidLiveWallpaperService androidLiveWallpaperService3 = AndroidLiveWallpaperService.this;
                if (androidLiveWallpaperService3.f32829g == 0) {
                    androidLiveWallpaperService3.f32823a.v();
                }
            }
            if (AndroidLiveWallpaperService.f32822l) {
                Log.d("WallpaperService", " > AndroidWallpaperEngine - onPause() done!");
            }
        }

        public void g() {
            AndroidLiveWallpaperService.this.f32829g++;
            if (AndroidLiveWallpaperService.f32822l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onResume() ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f32828f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f32830h == this);
                sb.append(", visible: ");
                sb.append(AndroidLiveWallpaperService.this.f32829g);
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine resumed");
            if (AndroidLiveWallpaperService.this.f32830h != null) {
                if (AndroidLiveWallpaperService.this.f32830h != this) {
                    AndroidLiveWallpaperService.this.d(this);
                    AndroidLiveWallpaperService.this.f32824b.surfaceDestroyed(getSurfaceHolder());
                    d(this.f32835b, this.f32836c, this.f32837d, false);
                    AndroidLiveWallpaperService.this.f32824b.surfaceCreated(getSurfaceHolder());
                } else {
                    d(this.f32835b, this.f32836c, this.f32837d, false);
                }
                AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
                if (androidLiveWallpaperService.f32829g == 1) {
                    androidLiveWallpaperService.f32823a.w();
                }
                c();
                b();
                if (g.f64388b.i()) {
                    return;
                }
                g.f64388b.g();
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public Bundle onCommand(String str, int i10, int i11, int i12, Bundle bundle, boolean z10) {
            if (AndroidLiveWallpaperService.f32822l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onCommand(");
                sb.append(str);
                sb.append(" ");
                sb.append(i10);
                sb.append(" ");
                sb.append(i11);
                sb.append(" ");
                sb.append(i12);
                sb.append(" ");
                sb.append(bundle);
                sb.append(" ");
                sb.append(z10);
                sb.append("), linked: ");
                sb.append(AndroidLiveWallpaperService.this.f32830h == this);
                Log.d("WallpaperService", sb.toString());
            }
            if (str.equals("android.home.drop")) {
                this.f32838e = false;
                this.f32839f = i10;
                this.f32840g = i11;
                a();
            }
            return super.onCommand(str, i10, i11, i12, bundle, z10);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public WallpaperColors onComputeColors() {
            Color[] colorArr;
            Application application = g.f64387a;
            if (Build.VERSION.SDK_INT < 27 || !(application instanceof com.badlogic.gdx.backends.android.a) || (colorArr = ((com.badlogic.gdx.backends.android.a) application).f32866n) == null) {
                return super.onComputeColors();
            }
            c0.a();
            Color color = colorArr[0];
            android.graphics.Color colorValueOf = android.graphics.Color.valueOf(color.f32886r, color.f32885g, color.f32884b, color.f32883a);
            Color color2 = colorArr[1];
            android.graphics.Color colorValueOf2 = android.graphics.Color.valueOf(color2.f32886r, color2.f32885g, color2.f32884b, color2.f32883a);
            Color color3 = colorArr[2];
            return b0.a(colorValueOf, colorValueOf2, android.graphics.Color.valueOf(color3.f32886r, color3.f32885g, color3.f32884b, color3.f32883a));
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onCreate(SurfaceHolder surfaceHolder) {
            if (AndroidLiveWallpaperService.f32822l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onCreate() ");
                sb.append(hashCode());
                sb.append(" running: ");
                sb.append(AndroidLiveWallpaperService.this.f32828f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f32830h == this);
                sb.append(", thread: ");
                sb.append(Thread.currentThread().toString());
                Log.d("WallpaperService", sb.toString());
            }
            super.onCreate(surfaceHolder);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onDestroy() {
            super.onDestroy();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onOffsetsChanged(float f10, float f11, float f12, float f13, int i10, int i11) {
            this.f32841h = false;
            this.f32842i = f10;
            this.f32843j = f11;
            this.f32844k = f12;
            this.f32845l = f13;
            this.f32846m = i10;
            this.f32847n = i11;
            b();
            if (!g.f64388b.i()) {
                g.f64388b.g();
            }
            super.onOffsetsChanged(f10, f11, f12, f13, i10, i11);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            if (AndroidLiveWallpaperService.f32822l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onSurfaceChanged() isPreview: ");
                sb.append(isPreview());
                sb.append(", ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f32828f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f32830h == this);
                sb.append(", sufcace valid: ");
                sb.append(getSurfaceHolder().getSurface().isValid());
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine surface changed");
            super.onSurfaceChanged(surfaceHolder, i10, i11, i12);
            d(i10, i11, i12, true);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceCreated(SurfaceHolder surfaceHolder) {
            AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
            androidLiveWallpaperService.f32828f++;
            androidLiveWallpaperService.d(this);
            if (AndroidLiveWallpaperService.f32822l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onSurfaceCreated() ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f32828f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f32830h == this);
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine surface created");
            super.onSurfaceCreated(surfaceHolder);
            AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
            int i10 = androidLiveWallpaperService2.f32828f;
            if (i10 == 1) {
                androidLiveWallpaperService2.f32829g = 0;
            }
            if (i10 != 1 || androidLiveWallpaperService2.f32823a != null) {
                AndroidLiveWallpaperService.this.f32823a.getClass();
                throw null;
            }
            AndroidLiveWallpaperService androidLiveWallpaperService3 = AndroidLiveWallpaperService.this;
            androidLiveWallpaperService3.f32825c = 0;
            androidLiveWallpaperService3.f32826d = 0;
            androidLiveWallpaperService3.f32827e = 0;
            androidLiveWallpaperService3.f32823a = new com.badlogic.gdx.backends.android.a(androidLiveWallpaperService3);
            AndroidLiveWallpaperService.this.b();
            AndroidLiveWallpaperService.this.f32823a.getClass();
            throw new Error("You must override 'AndroidLiveWallpaperService.onCreateApplication' method and call 'initialize' from its body.");
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
            SurfaceHolder.Callback callback;
            AndroidLiveWallpaperService.this.f32828f--;
            if (AndroidLiveWallpaperService.f32822l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onSurfaceDestroyed() ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f32828f);
                sb.append(" ,linked: ");
                sb.append(AndroidLiveWallpaperService.this.f32830h == this);
                sb.append(", isVisible: ");
                sb.append(this.f32834a);
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine surface destroyed");
            AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
            if (androidLiveWallpaperService.f32828f == 0) {
                androidLiveWallpaperService.c();
            }
            if (AndroidLiveWallpaperService.this.f32830h == this && (callback = AndroidLiveWallpaperService.this.f32824b) != null) {
                callback.surfaceDestroyed(surfaceHolder);
            }
            this.f32835b = 0;
            this.f32836c = 0;
            this.f32837d = 0;
            AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
            if (androidLiveWallpaperService2.f32828f == 0) {
                androidLiveWallpaperService2.f32830h = null;
            }
            super.onSurfaceDestroyed(surfaceHolder);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onTouchEvent(MotionEvent motionEvent) {
            if (AndroidLiveWallpaperService.this.f32830h == this) {
                AndroidLiveWallpaperService.this.f32823a.f32854b.onTouch(null, motionEvent);
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onVisibilityChanged(boolean z10) {
            boolean zIsVisible = isVisible();
            if (AndroidLiveWallpaperService.f32822l) {
                Log.d("WallpaperService", " > AndroidWallpaperEngine - onVisibilityChanged(paramVisible: " + z10 + " reportedVisible: " + zIsVisible + ") " + hashCode() + ", sufcace valid: " + getSurfaceHolder().getSurface().isValid());
            }
            super.onVisibilityChanged(z10);
            if (zIsVisible || !z10) {
                e(z10);
            } else if (AndroidLiveWallpaperService.f32822l) {
                Log.d("WallpaperService", " > fake visibilityChanged event! Android WallpaperService likes do that!");
            }
        }
    }

    public WindowManager a() {
        return (WindowManager) getSystemService("window");
    }

    public void b() {
        if (f32822l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onCreateApplication()");
        }
    }

    public void c() {
        if (f32822l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onDeepPauseApplication()");
        }
        if (this.f32823a == null) {
            return;
        }
        this.f32823a.getClass();
        throw null;
    }

    public void d(a aVar) {
        synchronized (this.f32833k) {
            this.f32830h = aVar;
        }
    }

    public void finalize() throws Throwable {
        Log.i("WallpaperService", "service finalized");
        super.finalize();
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public void onCreate() {
        if (f32822l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onCreate() " + hashCode());
        }
        Log.i("WallpaperService", "service created");
        super.onCreate();
    }

    @Override // android.service.wallpaper.WallpaperService
    public WallpaperService.Engine onCreateEngine() {
        if (f32822l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onCreateEngine()");
        }
        Log.i("WallpaperService", "engine created");
        return new a();
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public void onDestroy() {
        if (f32822l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onDestroy() " + hashCode());
        }
        Log.i("WallpaperService", "service destroyed");
        super.onDestroy();
        if (this.f32823a != null) {
            this.f32823a.u();
            this.f32823a = null;
            this.f32824b = null;
        }
    }
}
