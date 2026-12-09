package g3;

import android.R;
import android.app.Activity;
import android.view.View;
import androidx.core.view.k0;
import androidx.core.view.r0;
import androidx.core.view.t;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f65327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f65328e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f65329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f65330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f65331c;

    /* JADX INFO: renamed from: g3.a$a, reason: collision with other inner class name */
    public class C1526a implements t {
        public C1526a() {
        }

        @Override // androidx.core.view.t
        public r0 a(View view, r0 r0Var) {
            if (a.this.f65331c == null) {
                return r0Var;
            }
            int i10 = a.this.f65329a.getResources().getConfiguration().orientation;
            if (!r0Var.m(r0.l.b())) {
                a.this.f65331c.e(0, 0, 0, i10);
                return r0Var;
            }
            u.a aVarF = r0Var.f(r0.l.b());
            if (i10 == 1) {
                int unused = a.f65328e = aVarF.f71418d;
            } else {
                int unused2 = a.f65327d = aVarF.f71418d;
            }
            a.this.f65331c.e(aVarF.f71418d, r0Var.f(-1).f71415a, r0Var.f(-1).f71417c, i10);
            return r0Var;
        }
    }

    public a(Activity activity) {
        this.f65329a = activity;
    }

    @Override // g3.c
    public int a() {
        return f65327d;
    }

    @Override // g3.c
    public int b() {
        return f65328e;
    }

    @Override // g3.c
    public void c(b bVar) {
        this.f65331c = bVar;
    }

    @Override // g3.c
    public void close() {
        View view = this.f65330b;
        if (view != null) {
            k0.K(view, null);
        }
        this.f65331c = null;
    }

    @Override // g3.c
    public void start() {
        View viewFindViewById = this.f65329a.findViewById(R.id.content);
        this.f65330b = viewFindViewById;
        k0.K(viewFindViewById, new C1526a());
    }
}
