package j3;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f66590a = true;

    public static void a(int i10, Pixmap pixmap, int i11, int i12) {
        if (!f66590a) {
            b(i10, pixmap, i11, i12);
        } else if (d3.g.f64387a.getType() == Application.ApplicationType.Android || d3.g.f64387a.getType() == Application.ApplicationType.WebGL || d3.g.f64387a.getType() == Application.ApplicationType.iOS) {
            d(i10, pixmap);
        } else {
            c(i10, pixmap, i11, i12);
        }
    }

    public static void b(int i10, Pixmap pixmap, int i11, int i12) {
        d3.g.f64393g.Q(i10, 0, pixmap.I(), pixmap.M(), pixmap.K(), 0, pixmap.H(), pixmap.J(), pixmap.L());
        if (d3.g.f64394h == null && i11 != i12) {
            throw new GdxRuntimeException("texture width and height must be square when using mipmapping.");
        }
        Pixmap pixmap2 = pixmap;
        int iM = pixmap.M() / 2;
        int iK = pixmap.K() / 2;
        int i13 = 1;
        while (iM > 0 && iK > 0) {
            Pixmap pixmap3 = new Pixmap(iM, iK, pixmap2.G());
            pixmap3.N(Pixmap.Blending.None);
            pixmap3.o(pixmap2, 0, 0, pixmap2.M(), pixmap2.K(), 0, 0, iM, iK);
            if (i13 > 1) {
                pixmap2.dispose();
            }
            int i14 = i13;
            d3.g.f64393g.Q(i10, i14, pixmap3.I(), pixmap3.M(), pixmap3.K(), 0, pixmap3.H(), pixmap3.J(), pixmap3.L());
            iM = pixmap3.M() / 2;
            int i15 = i14 + 1;
            iK = pixmap3.K() / 2;
            i13 = i15;
            pixmap2 = pixmap3;
        }
    }

    public static void c(int i10, Pixmap pixmap, int i11, int i12) {
        if (!d3.g.f64388b.b("GL_ARB_framebuffer_object") && !d3.g.f64388b.b("GL_EXT_framebuffer_object") && !d3.g.f64394h.getClass().getName().equals("com.badlogic.gdx.backends.lwjgl3.Lwjgl3GLES20") && d3.g.f64395i == null) {
            b(i10, pixmap, i11, i12);
        } else {
            d3.g.f64393g.Q(i10, 0, pixmap.I(), pixmap.M(), pixmap.K(), 0, pixmap.H(), pixmap.J(), pixmap.L());
            d3.g.f64394h.r(i10);
        }
    }

    public static void d(int i10, Pixmap pixmap) {
        d3.g.f64393g.Q(i10, 0, pixmap.I(), pixmap.M(), pixmap.K(), 0, pixmap.H(), pixmap.J(), pixmap.L());
        d3.g.f64394h.r(i10);
    }
}
