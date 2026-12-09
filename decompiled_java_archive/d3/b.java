package d3;

import androidx.core.app.NotificationCompat;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.utils.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Input {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f64385e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f64383c = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean[] f64381a = new boolean[NotificationCompat.FLAG_LOCAL_ONLY];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f64382b = new boolean[NotificationCompat.FLAG_LOCAL_ONLY];

    @Override // com.badlogic.gdx.Input
    public boolean b(int i10) {
        if (i10 == -1) {
            return this.f64384d > 0;
        }
        if (i10 < 0 || i10 > 255) {
            return false;
        }
        return this.f64381a[i10];
    }

    @Override // com.badlogic.gdx.Input
    public void n(int i10, boolean z10) {
        if (z10) {
            this.f64383c.a(i10);
        } else {
            this.f64383c.g(i10);
        }
    }

    @Override // com.badlogic.gdx.Input
    public boolean p(int i10) {
        if (i10 == -1) {
            return this.f64385e;
        }
        if (i10 < 0 || i10 > 255) {
            return false;
        }
        return this.f64382b[i10];
    }

    public boolean r(int i10) {
        return this.f64383c.c(i10);
    }
}
