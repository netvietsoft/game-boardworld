package j3;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.f;
import com.badlogic.gdx.utils.s;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends com.badlogic.gdx.graphics.f> implements com.badlogic.gdx.utils.n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f66546h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f66552e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Map<Application, com.badlogic.gdx.utils.b<b>> f66545g = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f66547i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.badlogic.gdx.utils.b<T> f66548a = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f66553f = new s();

    public static void F(Application application) {
        f66545g.remove(application);
    }

    public static String H() {
        return I(new StringBuilder()).toString();
    }

    public static StringBuilder I(StringBuilder sb) {
        sb.append("Managed buffers/app: { ");
        Iterator<Application> it = f66545g.keySet().iterator();
        while (it.hasNext()) {
            sb.append(f66545g.get(it.next()).f33589b);
            sb.append(" ");
        }
        sb.append("}");
        return sb;
    }

    public static void J(Application application) {
        com.badlogic.gdx.utils.b<b> bVar;
        if (d3.g.f64394h == null || (bVar = f66545g.get(application)) == null) {
            return;
        }
        for (int i10 = 0; i10 < bVar.f33589b; i10++) {
            bVar.get(i10).d();
        }
    }

    public abstract void G(T t10);

    public void d() {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        o();
        if (!f66547i) {
            f66547i = true;
            if (d3.g.f64387a.getType() == Application.ApplicationType.iOS) {
                IntBuffer intBufferAsIntBuffer = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asIntBuffer();
                dVar.k(36006, intBufferAsIntBuffer);
                f66546h = intBufferAsIntBuffer.get(0);
            } else {
                f66546h = 0;
            }
        }
        int iB0 = dVar.b0();
        this.f66549b = iB0;
        dVar.m(36160, iB0);
        throw null;
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        com.badlogic.gdx.graphics.d dVar = d3.g.f64394h;
        com.badlogic.gdx.utils.b.C0105b<T> it = this.f66548a.iterator();
        while (it.hasNext()) {
            G(it.next());
        }
        dVar.K(this.f66552e);
        dVar.K(this.f66550c);
        dVar.K(this.f66551d);
        dVar.T(this.f66549b);
        Map<Application, com.badlogic.gdx.utils.b<b>> map = f66545g;
        if (map.get(d3.g.f64387a) != null) {
            map.get(d3.g.f64387a).v(this, true);
        }
    }

    public final void o() {
        throw null;
    }
}
