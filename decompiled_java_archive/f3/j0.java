package f3;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class j0 {

    public class a implements View.OnSystemUiVisibilityChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f65024a;

        /* JADX INFO: renamed from: f3.j0$a$a, reason: collision with other inner class name */
        public class RunnableC1519a implements Runnable {
            public RunnableC1519a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f65024a.p(true);
            }
        }

        public a(b bVar) {
            this.f65024a = bVar;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i10) {
            this.f65024a.getHandler().post(new RunnableC1519a());
        }
    }

    public void a(b bVar) {
        try {
            bVar.h().getDecorView().setOnSystemUiVisibilityChangeListener(new a(bVar));
        } catch (Throwable th) {
            bVar.c("AndroidApplication", "Can't create OnSystemUiVisibilityChangeListener, unable to use immersive mode.", th);
        }
    }
}
