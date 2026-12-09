package com.badlogic.gdx.backends.android.surfaceview;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.badlogic.gdx.Input;
import f3.n0;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public class GLSurfaceView20 extends GLSurfaceView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f32867c = "GL2JNIView";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f32868d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.backends.android.surfaceview.b f32869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Input.OnscreenKeyboardType f32870b;

    public class a extends BaseInputConnection {
        public a(View view, boolean z10) {
            super(view, z10);
        }

        public final void a(int i10) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            super.sendKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i10, 0, 0, -1, 0, 6));
            super.sendKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), jUptimeMillis, 1, i10, 0, 0, -1, 0, 6));
        }

        @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int i10, int i11) {
            if (i10 != 1 || i11 != 0) {
                return super.deleteSurroundingText(i10, i11);
            }
            a(67);
            return true;
        }
    }

    public static class b implements GLSurfaceView.EGLConfigChooser {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static int[] f32872h = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int[] f32879g = new int[1];

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f32873a = i10;
            this.f32874b = i11;
            this.f32875c = i12;
            this.f32876d = i13;
            this.f32877e = i14;
            this.f32878f = i15;
        }

        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            int i10 = 0;
            while (i10 < length) {
                EGLConfig eGLConfig = eGLConfigArr[i10];
                EGL10 egl11 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iB = b(egl11, eGLDisplay2, eGLConfig, 12325, 0);
                int iB2 = b(egl11, eGLDisplay2, eGLConfig, 12326, 0);
                if (iB >= this.f32877e && iB2 >= this.f32878f) {
                    int iB3 = b(egl11, eGLDisplay2, eGLConfig, 12324, 0);
                    int iB4 = b(egl11, eGLDisplay2, eGLConfig, 12323, 0);
                    int iB5 = b(egl11, eGLDisplay2, eGLConfig, 12322, 0);
                    int iB6 = b(egl11, eGLDisplay2, eGLConfig, 12321, 0);
                    if (iB3 == this.f32873a && iB4 == this.f32874b && iB5 == this.f32875c && iB6 == this.f32876d) {
                        return eGLConfig;
                    }
                }
                i10++;
                egl10 = egl11;
                eGLDisplay = eGLDisplay2;
            }
            return null;
        }

        public final int b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, this.f32879g) ? this.f32879g[0] : i11;
        }

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            egl10.eglChooseConfig(eGLDisplay, f32872h, null, 0, iArr);
            int i10 = iArr[0];
            if (i10 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i10];
            egl10.eglChooseConfig(eGLDisplay, f32872h, eGLConfigArr, i10, iArr);
            return a(egl10, eGLDisplay, eGLConfigArr);
        }
    }

    public static class c implements GLSurfaceView.EGLContextFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static int f32880a = 12440;

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            Log.w(GLSurfaceView20.f32867c, "creating OpenGL ES " + GLSurfaceView20.f32868d + ".0 context");
            StringBuilder sb = new StringBuilder();
            sb.append("Before eglCreateContext ");
            sb.append(GLSurfaceView20.f32868d);
            GLSurfaceView20.a(sb.toString(), egl10);
            EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{f32880a, GLSurfaceView20.f32868d, 12344});
            if ((!GLSurfaceView20.a("After eglCreateContext " + GLSurfaceView20.f32868d, egl10) || eGLContextEglCreateContext == null) && GLSurfaceView20.f32868d > 2) {
                Log.w(GLSurfaceView20.f32867c, "Falling back to GLES 2");
                GLSurfaceView20.f32868d = 2;
                return createContext(egl10, eGLDisplay, eGLConfig);
            }
            Log.w(GLSurfaceView20.f32867c, "Returning a GLES " + GLSurfaceView20.f32868d + " context");
            return eGLContextEglCreateContext;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
        }
    }

    public GLSurfaceView20(Context context, com.badlogic.gdx.backends.android.surfaceview.b bVar, int i10) {
        super(context);
        this.f32870b = Input.OnscreenKeyboardType.Default;
        f32868d = i10;
        this.f32869a = bVar;
        b(false, 16, 0);
    }

    public static boolean a(String str, EGL10 egl10) {
        boolean z10 = true;
        while (true) {
            int iEglGetError = egl10.eglGetError();
            if (iEglGetError == 12288) {
                return z10;
            }
            Log.e(f32867c, String.format("%s: EGL error: 0x%x", str, Integer.valueOf(iEglGetError)));
            z10 = false;
        }
    }

    public final void b(boolean z10, int i10, int i11) {
        if (z10) {
            getHolder().setFormat(-3);
        }
        setEGLContextFactory(new c());
        setEGLConfigChooser(z10 ? new b(8, 8, 8, 8, i10, i11) : new b(8, 8, 8, 0, i10, i11));
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (editorInfo != null) {
            editorInfo.imeOptions |= 268435456;
            editorInfo.inputType = n0.y(this.f32870b, true);
        }
        return new a(this, false);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i10, int i11) {
        com.badlogic.gdx.backends.android.surfaceview.b.a aVarA = this.f32869a.a(i10, i11);
        setMeasuredDimension(aVarA.f32881a, aVarA.f32882b);
    }
}
