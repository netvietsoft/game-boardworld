package p7;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.ironsource.Ua;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b implements n7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f70088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FirebaseAnalytics f70089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FirebaseRemoteConfig f70090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f70091d = false;

    public class a implements OnCompleteListener<Boolean> {
        public a() {
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task<Boolean> task) {
            String str;
            if (task.isSuccessful()) {
                str = "Remote Config fetch OK, cập nhật mới: " + task.getResult();
            } else {
                str = "Remote Config fetch thất bại";
            }
            Log.i("FirebaseAnalytics", str);
        }
    }

    /* JADX INFO: renamed from: p7.b$b, reason: collision with other inner class name */
    public class RunnableC1599b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f70093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Bundle f70094b;

        public RunnableC1599b(String str, Bundle bundle) {
            this.f70093a = str;
            this.f70094b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f70089b.logEvent(this.f70093a, this.f70094b);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Bundle f70096a;

        public c(Bundle bundle) {
            this.f70096a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f70089b.logEvent(FirebaseAnalytics.Event.AD_IMPRESSION, this.f70096a);
        }
    }

    public b(Activity activity) {
        this.f70088a = activity;
    }

    @Override // n7.b
    public boolean a(String str, boolean z10) {
        FirebaseRemoteConfig firebaseRemoteConfig = this.f70090c;
        return firebaseRemoteConfig == null ? z10 : firebaseRemoteConfig.getBoolean(str);
    }

    @Override // n7.b
    public void b(String str, Map<String, Object> map) {
        if (this.f70089b == null) {
            return;
        }
        Bundle bundle = new Bundle();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    if ((value instanceof Integer) || (value instanceof Long) || (value instanceof Short) || (value instanceof Byte)) {
                        bundle.putLong(key, ((Number) value).longValue());
                    } else if ((value instanceof Double) || (value instanceof Float)) {
                        bundle.putDouble(key, ((Number) value).doubleValue());
                    } else {
                        bundle.putString(key, String.valueOf(value));
                    }
                }
            }
        }
        this.f70088a.runOnUiThread(new RunnableC1599b(str, bundle));
    }

    @Override // n7.b
    public long c(String str, long j10) {
        FirebaseRemoteConfig firebaseRemoteConfig = this.f70090c;
        return firebaseRemoteConfig == null ? j10 : firebaseRemoteConfig.getLong(str);
    }

    @Override // n7.b
    public void d(String str, String str2, String str3, String str4, double d10, String str5) {
        if (this.f70089b == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.AD_PLATFORM, str);
        bundle.putString(FirebaseAnalytics.Param.AD_SOURCE, str2);
        bundle.putString(FirebaseAnalytics.Param.AD_FORMAT, str3);
        bundle.putString(FirebaseAnalytics.Param.AD_UNIT_NAME, str4);
        bundle.putDouble("value", d10);
        bundle.putString("currency", str5);
        this.f70088a.runOnUiThread(new c(bundle));
    }

    @Override // n7.b
    public void e(String str, String str2) {
        try {
            FirebaseCrashlytics.getInstance().setCustomKey(str, str2);
        } catch (Exception unused) {
        }
    }

    @Override // n7.b
    public void initialize() {
        if (this.f70091d) {
            return;
        }
        try {
            this.f70089b = FirebaseAnalytics.getInstance(this.f70088a);
            FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
            this.f70090c = firebaseRemoteConfig;
            firebaseRemoteConfig.setConfigSettingsAsync(new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(com.mygdx.b.f60718j ? 0L : 3600L).build());
            HashMap map = new HashMap();
            map.put("interstitial_ad_interval_ms", 80000L);
            Boolean bool = Boolean.TRUE;
            map.put("enable_interstitial_ads", bool);
            map.put("enable_banner_ads", bool);
            map.put("enable_rewarded_ads", bool);
            map.put("isShowAppOpen", 1L);
            map.put("appOpenTime", Long.valueOf(Ua.f49412s));
            map.put("showAppOpenResume", 1L);
            map.put("appOpenCount", 0L);
            map.put("ad_retry_delay_sec", 5L);
            map.put("ad_retry_limit", 3L);
            map.put("game_list_1p", "[{\"id\":\"countrush\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"snakeio\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"wavedash\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"colorcards\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"helixball\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"ballrunner\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"fruit\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"tilematch\",\"badge\":\"\",\"visible\":true},{\"id\":\"noithu\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"bubbleshooter\",\"badge\":\"\",\"visible\":true},{\"id\":\"popit\",\"badge\":\"\",\"visible\":true},{\"id\":\"numbermerger\",\"badge\":\"\",\"visible\":true},{\"id\":\"blockpuzzle\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"sudoku\",\"badge\":\"\",\"visible\":true},{\"id\":\"dominos\",\"badge\":\"\",\"visible\":true},{\"id\":\"solitaire\",\"badge\":\"\",\"visible\":true},{\"id\":\"spidersolitaire\",\"badge\":\"\",\"visible\":true}]");
            map.put("game_list_2p", "[{\"id\":\"bowling\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"hexablock\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"rider\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"penalty\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"eightball\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"carom\",\"badge\":\"\",\"visible\":true},{\"id\":\"tanks\",\"badge\":\"\",\"visible\":true},{\"id\":\"boomber\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"tiktak\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"gobblet\",\"badge\":\"\",\"visible\":true},{\"id\":\"slotcars\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"crashit\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"spike\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"broken\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"throwball\",\"badge\":\"\",\"visible\":true},{\"id\":\"seabattle\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"cannon\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"shipbattle\",\"badge\":\"\",\"visible\":true},{\"id\":\"memoryblock\",\"badge\":\"\",\"visible\":true},{\"id\":\"memory\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"brainstack\",\"badge\":\"\",\"visible\":true},{\"id\":\"stack\",\"badge\":\"\",\"visible\":true},{\"id\":\"wrestle\",\"badge\":\"\",\"visible\":true},{\"id\":\"soccer\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"tennis\",\"badge\":\"\",\"visible\":true},{\"id\":\"basketrandom\",\"badge\":\"\",\"visible\":true},{\"id\":\"basketball\",\"badge\":\"\",\"visible\":true},{\"id\":\"boxing\",\"badge\":\"\",\"visible\":true},{\"id\":\"findmatch\",\"badge\":\"\",\"visible\":true},{\"id\":\"connect4\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"ludo\",\"badge\":\"\",\"visible\":true},{\"id\":\"snakeladder\",\"badge\":\"\",\"visible\":true},{\"id\":\"gravityrun\",\"badge\":\"\",\"visible\":true},{\"id\":\"lumber\",\"badge\":\"\",\"visible\":true},{\"id\":\"backgammon\",\"badge\":\"\",\"visible\":true},{\"id\":\"go\",\"badge\":\"\",\"visible\":true},{\"id\":\"pirate\",\"badge\":\"\",\"visible\":true},{\"id\":\"crocodile\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"checkers\",\"badge\":\"\",\"visible\":true},{\"id\":\"chess\",\"badge\":\"\",\"visible\":true},{\"id\":\"pingpong\",\"badge\":\"\",\"visible\":true},{\"id\":\"pacmaze\",\"badge\":\"\",\"visible\":true},{\"id\":\"pullrope\",\"badge\":\"\",\"visible\":true},{\"id\":\"hockey\",\"badge\":\"\",\"visible\":true},{\"id\":\"tapatan\",\"badge\":\"\",\"visible\":true},{\"id\":\"morris\",\"badge\":\"\",\"visible\":true},{\"id\":\"snakes\",\"badge\":\"\",\"visible\":true},{\"id\":\"handslap\",\"badge\":\"\",\"visible\":true},{\"id\":\"archery\",\"badge\":\"\",\"visible\":true},{\"id\":\"mathquiz\",\"badge\":\"\",\"visible\":true},{\"id\":\"disco\",\"badge\":\"\",\"visible\":true},{\"id\":\"knife\",\"badge\":\"\",\"visible\":true},{\"id\":\"pinball\",\"badge\":\"\",\"visible\":true},{\"id\":\"happyhorse\",\"badge\":\"\",\"visible\":true},{\"id\":\"sushi\",\"badge\":\"\",\"visible\":true},{\"id\":\"whack\",\"badge\":\"\",\"visible\":true},{\"id\":\"frog\",\"badge\":\"\",\"visible\":true},{\"id\":\"bird\",\"badge\":\"\",\"visible\":true}]");
            this.f70090c.setDefaultsAsync(map);
            this.f70090c.fetchAndActivate().addOnCompleteListener(this.f70088a, new a());
            this.f70091d = true;
            Log.i("FirebaseAnalytics", "Khởi tạo Firebase thành công");
        } catch (Exception e10) {
            Log.e("FirebaseAnalytics", "Lỗi khởi tạo Firebase SDK — analytics tắt", e10);
        }
    }
}
