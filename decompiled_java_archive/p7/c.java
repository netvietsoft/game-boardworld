package p7;

import android.app.Activity;
import android.util.Log;
import com.google.android.play.core.assetpacks.AssetPackLocation;
import com.google.android.play.core.assetpacks.AssetPackManager;
import com.google.android.play.core.assetpacks.AssetPackManagerFactory;
import com.google.android.play.core.assetpacks.AssetPackState;
import com.google.android.play.core.assetpacks.AssetPackStateUpdateListener;
import com.ironsource.U3;
import com.ironsource.Ua;
import com.mygdx.AssetPackController;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c implements AssetPackController {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f70098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n7.b f70099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AssetPackManager f70100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AssetPackStateUpdateListener f70101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile AssetPackController.State f70102e = AssetPackController.State.PENDING;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile int f70103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile String f70104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f70105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f70106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f70107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile long f70108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile long f70109l;

    public class a implements AssetPackStateUpdateListener {
        public a() {
        }

        @Override // com.google.android.play.core.listener.StateUpdatedListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onStateUpdate(AssetPackState assetPackState) {
            if ("pack0".equals(assetPackState.name())) {
                c.this.g(assetPackState);
            }
        }
    }

    public c(Activity activity, n7.b bVar) {
        this.f70098a = activity;
        this.f70099b = bVar;
        AssetPackManager assetPackManagerFactory = AssetPackManagerFactory.getInstance(activity.getApplicationContext());
        this.f70100c = assetPackManagerFactory;
        a aVar = new a();
        this.f70101d = aVar;
        assetPackManagerFactory.registerListener(aVar);
        A();
    }

    public static String c(int i10) {
        if (i10 != -10) {
            return i10 != -6 ? "pack_err_other" : "pack_err_network";
        }
        return "pack_err_storage";
    }

    @Override // com.mygdx.AssetPackController
    public void A() {
        AssetPackLocation packLocation = this.f70100c.getPackLocation("pack0");
        String strAssetsPath = packLocation == null ? null : packLocation.assetsPath();
        if (strAssetsPath != null) {
            this.f70104g = strAssetsPath;
            this.f70103f = 100;
            this.f70105h = null;
            this.f70102e = AssetPackController.State.READY;
            return;
        }
        if (this.f70102e == AssetPackController.State.READY) {
            this.f70104g = null;
            this.f70103f = 0;
            this.f70102e = AssetPackController.State.PENDING;
            Log.w("AndroidAssetPack", "Gói pack0 không còn trên máy, cần tải lại");
        }
    }

    public void b() {
        this.f70100c.unregisterListener(this.f70101d);
    }

    public final boolean d() {
        if (!this.f70107j) {
            return false;
        }
        if (System.currentTimeMillis() - this.f70108k < Ua.f49412s) {
            return true;
        }
        Log.w("AndroidAssetPack", "Lượt tải pack0 im lặng quá 10000ms, cho phép thử lại");
        this.f70107j = false;
        return false;
    }

    public final void e(String str, int i10) {
        if (this.f70099b == null || this.f70109l == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f70109l;
        this.f70109l = 0L;
        HashMap map = new HashMap();
        map.put("pack_result", str);
        map.put("duration_ms", Long.valueOf(jCurrentTimeMillis));
        map.put("size_mb", Integer.valueOf(this.f70106i));
        map.put("percent", Integer.valueOf(this.f70103f));
        if (i10 != 0) {
            map.put("error_code", Integer.valueOf(i10));
            map.put("error_message", this.f70105h);
        }
        this.f70099b.b("pack_download_done", map);
    }

    public final void f(String str) {
        if (this.f70099b == null || this.f70109l != 0) {
            return;
        }
        this.f70109l = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("pack_phase", str);
        map.put("size_mb", Integer.valueOf(this.f70106i));
        this.f70099b.b("pack_download_start", map);
    }

    public final void g(AssetPackState assetPackState) {
        this.f70108k = System.currentTimeMillis();
        if (assetPackState.totalBytesToDownload() > 0) {
            this.f70106i = (int) (assetPackState.totalBytesToDownload() / 1048576);
        }
        switch (assetPackState.status()) {
            case 1:
                this.f70102e = AssetPackController.State.PENDING;
                f("pending");
                break;
            case 2:
                this.f70102e = AssetPackController.State.DOWNLOADING;
                if (assetPackState.totalBytesToDownload() > 0) {
                    this.f70103f = (int) ((assetPackState.bytesDownloaded() * 100) / assetPackState.totalBytesToDownload());
                }
                f("downloading");
                break;
            case 3:
                this.f70102e = AssetPackController.State.DOWNLOADING;
                this.f70103f = 100;
                break;
            case 4:
                this.f70107j = false;
                A();
                Log.d("AndroidAssetPack", "pack0 tải xong: " + this.f70104g);
                e("success", 0);
                break;
            case 5:
                this.f70107j = false;
                this.f70102e = AssetPackController.State.FAILED;
                this.f70105h = c(assetPackState.errorCode());
                Log.e("AndroidAssetPack", "pack0 tải lỗi, errorCode=" + assetPackState.errorCode());
                e(U3.i.f49321t, assetPackState.errorCode());
                break;
            case 6:
                this.f70107j = false;
                this.f70102e = AssetPackController.State.PENDING;
                e("canceled", 0);
                break;
            case 7:
                this.f70107j = false;
                this.f70102e = AssetPackController.State.WAITING_FOR_WIFI;
                e("waiting_wifi", 0);
                break;
        }
    }

    @Override // com.mygdx.AssetPackController
    public AssetPackController.State getState() {
        return this.f70102e;
    }

    @Override // com.mygdx.AssetPackController
    public String u() {
        return this.f70104g;
    }

    @Override // com.mygdx.AssetPackController
    public int v() {
        return this.f70103f;
    }

    @Override // com.mygdx.AssetPackController
    public void w() {
        this.f70100c.showCellularDataConfirmation(this.f70098a);
    }

    @Override // com.mygdx.AssetPackController
    public void x() {
        if (this.f70102e == AssetPackController.State.READY || d()) {
            return;
        }
        this.f70107j = true;
        this.f70108k = System.currentTimeMillis();
        this.f70105h = null;
        this.f70102e = AssetPackController.State.PENDING;
        this.f70100c.fetch(Collections.singletonList("pack0"));
        Log.d("AndroidAssetPack", "Đã yêu cầu tải pack0");
    }

    @Override // com.mygdx.AssetPackController
    public String y() {
        return this.f70105h;
    }

    @Override // com.mygdx.AssetPackController
    public int z() {
        return this.f70106i;
    }
}
