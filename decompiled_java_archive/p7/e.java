package p7;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import n7.j;

/* JADX INFO: loaded from: classes5.dex */
public class e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f70132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReviewManager f70133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n7.a f70134c;

    public class a implements OnCompleteListener<ReviewInfo> {
        public a() {
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task<ReviewInfo> task) {
            if (task.isSuccessful()) {
                e.this.f70133b.launchReviewFlow(e.this.f70132a, task.getResult());
            } else {
                Log.w("AndroidRate", "In-app review không khả dụng → mở trang store");
                e.this.a();
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f70136a;

        public b(String str) {
            this.f70136a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e.this.f70132a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + this.f70136a)));
            } catch (ActivityNotFoundException unused) {
                e.this.f70132a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + this.f70136a)));
            }
        }
    }

    public e(Activity activity, n7.a aVar) {
        this.f70132a = activity;
        this.f70134c = aVar;
        this.f70133b = ReviewManagerFactory.create(activity);
    }

    @Override // n7.j
    public void a() {
        n7.a aVar = this.f70134c;
        if (aVar != null) {
            aVar.c();
        }
        this.f70132a.runOnUiThread(new b(this.f70132a.getPackageName()));
    }

    @Override // n7.j
    public void b() {
        n7.a aVar = this.f70134c;
        if (aVar != null) {
            aVar.c();
        }
        this.f70133b.requestReviewFlow().addOnCompleteListener(new a());
    }
}
