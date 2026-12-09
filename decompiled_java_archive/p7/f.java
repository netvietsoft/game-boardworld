package p7;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.IntentSender;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f70138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppUpdateManager f70139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n7.a f70140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InstallStateUpdatedListener f70141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f70142e;

    public class a implements OnFailureListener {
        public a() {
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            Log.i("AndroidUpdate", "Không hỏi được bản cập nhật: " + exc.getMessage());
        }
    }

    public class b implements OnSuccessListener<AppUpdateInfo> {
        public b() {
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(AppUpdateInfo appUpdateInfo) {
            if (appUpdateInfo.installStatus() == 11) {
                f.this.k();
                return;
            }
            if (appUpdateInfo.updateAvailability() == 2 && appUpdateInfo.isUpdateTypeAllowed(0)) {
                Log.i("AndroidUpdate", "Có bản mới versionCode=" + appUpdateInfo.availableVersionCode());
                f.this.l(appUpdateInfo);
            }
        }
    }

    public class c implements OnSuccessListener<AppUpdateInfo> {
        public c() {
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(AppUpdateInfo appUpdateInfo) {
            if (appUpdateInfo.installStatus() == 11) {
                f.this.k();
            }
        }
    }

    public class d implements InstallStateUpdatedListener {
        public d() {
        }

        @Override // com.google.android.play.core.listener.StateUpdatedListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onStateUpdate(InstallState installState) {
            int iInstallStatus = installState.installStatus();
            if (iInstallStatus == 11) {
                f.this.m();
                f.this.k();
            } else if (iInstallStatus == 5 || iInstallStatus == 6) {
                Log.i("AndroidUpdate", "Tải bản cập nhật dừng, status=" + iInstallStatus);
                f.this.m();
            }
        }
    }

    public class e implements Runnable {

        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                f.this.f70142e = false;
                dialogInterface.dismiss();
            }
        }

        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                if (f.this.f70140c != null) {
                    f.this.f70140c.c();
                }
                f.this.f70139b.completeUpdate();
            }
        }

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new AlertDialog.Builder(f.this.f70138a).setMessage(f9.c.b("update_ready")).setCancelable(false).setPositiveButton(f9.c.b("restart"), new b()).setNegativeButton(f9.c.b("later"), new a()).show();
        }
    }

    public f(Activity activity, n7.a aVar) {
        this.f70138a = activity;
        this.f70140c = aVar;
        this.f70139b = AppUpdateManagerFactory.create(activity);
    }

    public void h() {
        this.f70139b.getAppUpdateInfo().addOnSuccessListener(new b()).addOnFailureListener(new a());
    }

    public void i() {
        m();
    }

    public void j() {
        this.f70139b.getAppUpdateInfo().addOnSuccessListener(new c());
    }

    public final void k() {
        if (this.f70142e) {
            return;
        }
        this.f70142e = true;
        this.f70138a.runOnUiThread(new e());
    }

    public final void l(AppUpdateInfo appUpdateInfo) {
        d dVar = new d();
        this.f70141d = dVar;
        this.f70139b.registerListener(dVar);
        try {
            n7.a aVar = this.f70140c;
            if (aVar != null) {
                aVar.c();
            }
            this.f70139b.startUpdateFlowForResult(appUpdateInfo, 0, this.f70138a, 1789);
        } catch (IntentSender.SendIntentException e10) {
            m();
            Log.w("AndroidUpdate", "Không mở được luồng cập nhật: " + e10.getMessage());
        }
    }

    public final void m() {
        InstallStateUpdatedListener installStateUpdatedListener = this.f70141d;
        if (installStateUpdatedListener == null) {
            return;
        }
        this.f70139b.unregisterListener(installStateUpdatedListener);
        this.f70141d = null;
    }
}
