package f3;

import android.annotation.TargetApi;
import android.hardware.display.DisplayManager;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20;
import com.badlogic.gdx.graphics.Cubemap;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.glutils.GLVersion;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.ironsource.U3;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public class q extends d3.a implements GLSurfaceView.Renderer {
    public static volatile boolean I = false;
    public float A;
    public float B;
    public float C;
    public final c D;
    public Graphics.a E;
    public boolean F;
    public int[] G;
    public Object H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GLSurfaceView20 f65092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f65097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f65098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f3.b f65099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.badlogic.gdx.graphics.d f65100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.badlogic.gdx.graphics.e f65101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EGLContext f65102k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public GLVersion f65103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f65104m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f65105n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f65106o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f65107p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f65108q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f65109r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f65110s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f65111t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f65112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f65113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile boolean f65114w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile boolean f65115x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f65116y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f65117z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f65113v) {
                q.this.onDrawFrame(null);
            }
        }
    }

    public class b extends Graphics.b {
        public b(int i10, int i11, int i12, int i13) {
            super(i10, i11, i12, i13);
        }
    }

    public q(f3.b bVar, c cVar, com.badlogic.gdx.backends.android.surfaceview.b bVar2) {
        this(bVar, cVar, bVar2, true);
    }

    @TargetApi(28)
    public void A() {
        this.f65095d = 0;
        this.f65096e = 0;
        this.f65098g = 0;
        this.f65097f = 0;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                DisplayCutout displayCutout = this.f65099h.h().getDecorView().getRootWindowInsets().getDisplayCutout();
                if (displayCutout != null) {
                    this.f65098g = displayCutout.getSafeInsetRight();
                    this.f65097f = displayCutout.getSafeInsetBottom();
                    this.f65096e = displayCutout.getSafeInsetTop();
                    this.f65095d = displayCutout.getSafeInsetLeft();
                }
            } catch (UnsupportedOperationException unused) {
                d3.g.f64387a.log("AndroidGraphics", "Unable to get safe area insets");
            }
        }
    }

    @Override // com.badlogic.gdx.Graphics
    public int a() {
        return this.f65093b;
    }

    @Override // com.badlogic.gdx.Graphics
    public boolean b(String str) {
        if (this.f65104m == null) {
            this.f65104m = d3.g.f64393g.I(7939);
        }
        return this.f65104m.contains(str);
    }

    @Override // com.badlogic.gdx.Graphics
    public Graphics.a c() {
        return this.E;
    }

    @Override // com.badlogic.gdx.Graphics
    public int d() {
        return this.f65110s;
    }

    @Override // com.badlogic.gdx.Graphics
    public float e() {
        return this.f65106o;
    }

    @Override // com.badlogic.gdx.Graphics
    public int f() {
        return this.f65094c;
    }

    @Override // com.badlogic.gdx.Graphics
    public void g() {
        GLSurfaceView20 gLSurfaceView20 = this.f65092a;
        if (gLSurfaceView20 != null) {
            gLSurfaceView20.requestRender();
        }
    }

    @Override // com.badlogic.gdx.Graphics
    public int getHeight() {
        return this.f65094c;
    }

    @Override // com.badlogic.gdx.Graphics
    public int getWidth() {
        return this.f65093b;
    }

    @Override // com.badlogic.gdx.Graphics
    public Graphics.b h() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display display = ((DisplayManager) this.f65099h.getContext().getSystemService(U3.i.f49289d)).getDisplay(0);
        display.getRealMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        int iW = com.badlogic.gdx.math.f.w(display.getRefreshRate());
        c cVar = this.D;
        return new b(i10, i11, iW, cVar.f64983a + cVar.f64984b + cVar.f64985c + cVar.f64986d);
    }

    @Override // com.badlogic.gdx.Graphics
    public boolean i() {
        return this.F;
    }

    public boolean j() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr = new int[1];
        egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344}, new EGLConfig[10], 10, iArr);
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
        return iArr[0] > 0;
    }

    public void k() {
        Mesh.G(this.f65099h);
        Texture.P(this.f65099h);
        Cubemap.O(this.f65099h);
        com.badlogic.gdx.graphics.i.O(this.f65099h);
        j3.l.F(this.f65099h);
        j3.b.F(this.f65099h);
        r();
    }

    public GLSurfaceView20 l(f3.b bVar, com.badlogic.gdx.backends.android.surfaceview.b bVar2) {
        if (!j()) {
            throw new GdxRuntimeException("libGDX requires OpenGL ES 2.0");
        }
        GLSurfaceView.EGLConfigChooser eGLConfigChooserO = o();
        GLSurfaceView20 gLSurfaceView20 = new GLSurfaceView20(bVar.getContext(), bVar2, this.D.f65002t ? 3 : 2);
        if (eGLConfigChooserO != null) {
            gLSurfaceView20.setEGLConfigChooser(eGLConfigChooserO);
        } else {
            c cVar = this.D;
            gLSurfaceView20.setEGLConfigChooser(cVar.f64983a, cVar.f64984b, cVar.f64985c, cVar.f64986d, cVar.f64987e, cVar.f64988f);
        }
        gLSurfaceView20.setRenderer(this);
        return gLSurfaceView20;
    }

    public void m() {
        synchronized (this.H) {
            this.f65112u = false;
            this.f65115x = true;
            while (this.f65115x) {
                try {
                    this.H.wait();
                } catch (InterruptedException unused) {
                    d3.g.f64387a.log("AndroidGraphics", "waiting for destroy synchronization failed!");
                }
            }
        }
    }

    public final int n(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, this.G) ? this.G[0] : i11;
    }

    public GLSurfaceView.EGLConfigChooser o() {
        c cVar = this.D;
        return new h3.a(cVar.f64983a, cVar.f64984b, cVar.f64985c, cVar.f64986d, cVar.f64987e, cVar.f64988f, cVar.f64989g);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        long jNanoTime = System.nanoTime();
        if (this.f65114w) {
            this.f65106o = 0.0f;
        } else {
            this.f65106o = (jNanoTime - this.f65105n) / 1.0E9f;
        }
        this.f65105n = jNanoTime;
        synchronized (this.H) {
            try {
                z10 = this.f65112u;
                z11 = this.f65113v;
                z12 = this.f65115x;
                z13 = this.f65114w;
                if (this.f65114w) {
                    this.f65114w = false;
                }
                if (this.f65113v) {
                    this.f65113v = false;
                    this.H.notifyAll();
                }
                if (this.f65115x) {
                    this.f65115x = false;
                    this.H.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z13) {
            com.badlogic.gdx.utils.n0<d3.j> n0VarR = this.f65099h.r();
            synchronized (n0VarR) {
                try {
                    d3.j[] jVarArrI = n0VarR.I();
                    int i10 = n0VarR.f33589b;
                    for (int i11 = 0; i11 < i10; i11++) {
                        jVarArrI[i11].resume();
                    }
                    n0VarR.J();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f65099h.j().resume();
            d3.g.f64387a.log("AndroidGraphics", "resumed");
        }
        if (z10) {
            synchronized (this.f65099h.k()) {
                this.f65099h.g().clear();
                this.f65099h.g().b(this.f65099h.k());
                this.f65099h.k().clear();
            }
            for (int i12 = 0; i12 < this.f65099h.g().f33589b; i12++) {
                this.f65099h.g().get(i12).run();
            }
            this.f65099h.f().h();
            this.f65108q++;
            this.f65099h.j().d();
        }
        if (z11) {
            com.badlogic.gdx.utils.n0<d3.j> n0VarR2 = this.f65099h.r();
            synchronized (n0VarR2) {
                try {
                    d3.j[] jVarArrI2 = n0VarR2.I();
                    int i13 = n0VarR2.f33589b;
                    for (int i14 = 0; i14 < i13; i14++) {
                        jVarArrI2[i14].pause();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            this.f65099h.j().pause();
            d3.g.f64387a.log("AndroidGraphics", U3.i.f49292e0);
        }
        if (z12) {
            com.badlogic.gdx.utils.n0<d3.j> n0VarR3 = this.f65099h.r();
            synchronized (n0VarR3) {
                try {
                    d3.j[] jVarArrI3 = n0VarR3.I();
                    int i15 = n0VarR3.f33589b;
                    for (int i16 = 0; i16 < i15; i16++) {
                        jVarArrI3[i16].dispose();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            this.f65099h.j().dispose();
            d3.g.f64387a.log("AndroidGraphics", "destroyed");
        }
        if (jNanoTime - this.f65107p > C.NANOS_PER_SECOND) {
            this.f65110s = this.f65109r;
            this.f65109r = 0;
            this.f65107p = jNanoTime;
        }
        this.f65109r++;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        this.f65093b = i10;
        this.f65094c = i11;
        z();
        A();
        gl10.glViewport(0, 0, this.f65093b, this.f65094c);
        if (!this.f65111t) {
            this.f65099h.j().c();
            this.f65111t = true;
            synchronized (this) {
                this.f65112u = true;
            }
        }
        this.f65099h.j().b(i10, i11);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.f65102k = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        y(gl10);
        q(eGLConfig);
        z();
        A();
        Mesh.M(this.f65099h);
        Texture.T(this.f65099h);
        Cubemap.Q(this.f65099h);
        com.badlogic.gdx.graphics.i.P(this.f65099h);
        j3.l.T(this.f65099h);
        j3.b.J(this.f65099h);
        r();
        Display defaultDisplay = this.f65099h.getWindowManager().getDefaultDisplay();
        this.f65093b = defaultDisplay.getWidth();
        this.f65094c = defaultDisplay.getHeight();
        this.f65105n = System.nanoTime();
        gl10.glViewport(0, 0, this.f65093b, this.f65094c);
    }

    public View p() {
        return this.f65092a;
    }

    public void q(EGLConfig eGLConfig) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        int iN = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12324, 0);
        int iN2 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12323, 0);
        int iN3 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12322, 0);
        int iN4 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12321, 0);
        int iN5 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12325, 0);
        int iN6 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12326, 0);
        int iMax = Math.max(n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12337, 0), n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12513, 0));
        boolean z10 = n(egl10, eGLDisplayEglGetDisplay, eGLConfig, 12513, 0) != 0;
        d3.g.f64387a.log("AndroidGraphics", "framebuffer: (" + iN + ", " + iN2 + ", " + iN3 + ", " + iN4 + ")");
        Application application = d3.g.f64387a;
        StringBuilder sb = new StringBuilder();
        sb.append("depthbuffer: (");
        sb.append(iN5);
        sb.append(")");
        application.log("AndroidGraphics", sb.toString());
        d3.g.f64387a.log("AndroidGraphics", "stencilbuffer: (" + iN6 + ")");
        d3.g.f64387a.log("AndroidGraphics", "samples: (" + iMax + ")");
        d3.g.f64387a.log("AndroidGraphics", "coverage sampling: (" + z10 + ")");
        this.E = new Graphics.a(iN, iN2, iN3, iN4, iN5, iN6, iMax, z10);
    }

    public void r() {
        d3.g.f64387a.log("AndroidGraphics", Mesh.J());
        d3.g.f64387a.log("AndroidGraphics", Texture.R());
        d3.g.f64387a.log("AndroidGraphics", Cubemap.P());
        d3.g.f64387a.log("AndroidGraphics", j3.l.S());
        d3.g.f64387a.log("AndroidGraphics", j3.b.H());
    }

    public void s() {
        GLSurfaceView20 gLSurfaceView20 = this.f65092a;
        if (gLSurfaceView20 != null) {
            gLSurfaceView20.onPause();
        }
    }

    public void t() {
        GLSurfaceView20 gLSurfaceView20 = this.f65092a;
        if (gLSurfaceView20 != null) {
            gLSurfaceView20.onResume();
        }
    }

    public void u() {
        synchronized (this.H) {
            try {
                if (this.f65112u) {
                    this.f65112u = false;
                    this.f65113v = true;
                    this.f65092a.queueEvent(new a());
                    while (this.f65113v) {
                        try {
                            this.H.wait(4000L);
                            if (this.f65113v) {
                                d3.g.f64387a.b("AndroidGraphics", "waiting for pause synchronization took too long; assuming deadlock and killing");
                                Process.killProcess(Process.myPid());
                            }
                        } catch (InterruptedException unused) {
                            d3.g.f64387a.log("AndroidGraphics", "waiting for pause synchronization failed!");
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void v() {
        this.f65092a.setPreserveEGLContextOnPause(true);
    }

    public void w() {
        synchronized (this.H) {
            this.f65112u = true;
            this.f65114w = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void x(boolean z10) {
        if (this.f65092a != null) {
            ?? r10 = (I || z10) ? 1 : 0;
            this.F = r10;
            this.f65092a.setRenderMode(r10);
        }
    }

    public void y(GL10 gl10) {
        GLVersion gLVersion = new GLVersion(Application.ApplicationType.Android, gl10.glGetString(7938), gl10.glGetString(7936), gl10.glGetString(7937));
        this.f65103l = gLVersion;
        if (!this.D.f65002t || gLVersion.b() <= 2) {
            if (this.f65100i != null) {
                return;
            }
            k kVar = new k();
            this.f65100i = kVar;
            d3.g.f64393g = kVar;
            d3.g.f64394h = kVar;
        } else {
            if (this.f65101j != null) {
                return;
            }
            l lVar = new l();
            this.f65101j = lVar;
            this.f65100i = lVar;
            d3.g.f64393g = lVar;
            d3.g.f64394h = lVar;
            d3.g.f64395i = lVar;
        }
        d3.g.f64387a.log("AndroidGraphics", "OGL renderer: " + gl10.glGetString(7937));
        d3.g.f64387a.log("AndroidGraphics", "OGL vendor: " + gl10.glGetString(7936));
        d3.g.f64387a.log("AndroidGraphics", "OGL version: " + gl10.glGetString(7938));
        d3.g.f64387a.log("AndroidGraphics", "OGL extensions: " + gl10.glGetString(7939));
    }

    public void z() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f65099h.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f10 = displayMetrics.xdpi;
        this.f65116y = f10;
        float f11 = displayMetrics.ydpi;
        this.f65117z = f11;
        this.A = f10 / 2.54f;
        this.B = f11 / 2.54f;
        this.C = displayMetrics.density;
    }

    public q(f3.b bVar, c cVar, com.badlogic.gdx.backends.android.surfaceview.b bVar2, boolean z10) {
        this.f65105n = System.nanoTime();
        this.f65106o = 0.0f;
        this.f65107p = System.nanoTime();
        this.f65108q = -1L;
        this.f65109r = 0;
        this.f65111t = false;
        this.f65112u = false;
        this.f65113v = false;
        this.f65114w = false;
        this.f65115x = false;
        this.f65116y = 0.0f;
        this.f65117z = 0.0f;
        this.A = 0.0f;
        this.B = 0.0f;
        this.C = 1.0f;
        this.F = true;
        this.G = new int[1];
        this.H = new Object();
        this.E = new Graphics.a(cVar.f64983a, cVar.f64984b, cVar.f64985c, cVar.f64986d, cVar.f64987e, cVar.f64988f, cVar.f64989g, cVar.f64990h);
        this.D = cVar;
        this.f65099h = bVar;
        GLSurfaceView20 gLSurfaceView20L = l(bVar, bVar2);
        this.f65092a = gLSurfaceView20L;
        v();
        if (z10) {
            gLSurfaceView20L.setFocusable(true);
            gLSurfaceView20L.setFocusableInTouchMode(true);
        }
    }
}
