package h3;

import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public class a implements GLSurfaceView.EGLConfigChooser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f65743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f65744g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f65746i = new int[1];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f65745h = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};

    public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f65738a = i10;
        this.f65739b = i11;
        this.f65740c = i12;
        this.f65741d = i13;
        this.f65742e = i14;
        this.f65743f = i15;
        this.f65744g = i16;
    }

    public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
        int i10;
        EGLConfig[] eGLConfigArr2 = eGLConfigArr;
        int length = eGLConfigArr2.length;
        EGLConfig eGLConfig = null;
        EGLConfig eGLConfig2 = null;
        EGLConfig eGLConfig3 = null;
        int i11 = 0;
        while (i11 < length) {
            EGLConfig eGLConfig4 = eGLConfigArr2[i11];
            int iB = b(egl10, eGLDisplay, eGLConfig4, 12325, 0);
            int iB2 = b(egl10, eGLDisplay, eGLConfig4, 12326, 0);
            if (iB < this.f65742e || iB2 < this.f65743f) {
                i10 = length;
            } else {
                int iB3 = b(egl10, eGLDisplay, eGLConfig4, 12324, 0);
                int iB4 = b(egl10, eGLDisplay, eGLConfig4, 12323, 0);
                int iB5 = b(egl10, eGLDisplay, eGLConfig4, 12322, 0);
                int iB6 = b(egl10, eGLDisplay, eGLConfig4, 12321, 0);
                if (eGLConfig == null && iB3 == 5 && iB4 == 6 && iB5 == 5 && iB6 == 0) {
                    eGLConfig = eGLConfig4;
                }
                if (eGLConfig2 == null && iB3 == this.f65738a && iB4 == this.f65739b && iB5 == this.f65740c && iB6 == this.f65741d) {
                    eGLConfig2 = eGLConfig4;
                    if (this.f65744g == 0) {
                        break;
                    }
                }
                int iB7 = b(egl10, eGLDisplay, eGLConfig4, 12338, 0);
                int iB8 = b(egl10, eGLDisplay, eGLConfig4, 12337, 0);
                if (eGLConfig3 == null && iB7 == 1 && iB8 >= this.f65744g && iB3 == this.f65738a && iB4 == this.f65739b && iB5 == this.f65740c && iB6 == this.f65741d) {
                    i10 = length;
                } else {
                    int iB9 = b(egl10, eGLDisplay, eGLConfig4, 12512, 0);
                    i10 = length;
                    int iB10 = b(egl10, eGLDisplay, eGLConfig4, 12513, 0);
                    if (eGLConfig3 != null || iB9 != 1 || iB10 < this.f65744g || iB3 != this.f65738a || iB4 != this.f65739b || iB5 != this.f65740c || iB6 != this.f65741d) {
                    }
                }
                eGLConfig3 = eGLConfig4;
            }
            i11++;
            eGLConfigArr2 = eGLConfigArr;
            length = i10;
        }
        if (eGLConfig3 != null) {
            return eGLConfig3;
        }
        return eGLConfig2 != null ? eGLConfig2 : eGLConfig;
    }

    public final int b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, this.f65746i) ? this.f65746i[0] : i11;
    }

    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
        int[] iArr = new int[1];
        egl10.eglChooseConfig(eGLDisplay, this.f65745h, null, 0, iArr);
        int i10 = iArr[0];
        if (i10 <= 0) {
            throw new IllegalArgumentException("No configs match configSpec");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i10];
        egl10.eglChooseConfig(eGLDisplay, this.f65745h, eGLConfigArr, i10, iArr);
        return a(egl10, eGLDisplay, eGLConfigArr);
    }
}
