package p7;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.webkit.WebSettings;
import com.applovin.sdk.AppLovinMediationProvider;
import com.badlogic.gdx.Application;
import com.google.android.libraries.ads.mobile.sdk.MobileAds;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAd;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRefreshCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdValue;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationStatus;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAd;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.Ua;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a implements n7.a {
    public long A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f70035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n7.b f70036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f70037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConsentInformation f70038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AdView f70039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f70040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile InterstitialAd f70041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile RewardedAd f70042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile AppOpenAd f70043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f70044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f70045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f70046l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f70047m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f70048n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f70049o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f70050p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f70052r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f70053s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f70054t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f70055u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f70057w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f70058x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f70059y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f70060z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f70051q = 80000;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Handler f70056v = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: p7.a$a, reason: collision with other inner class name */
    public class C1587a implements ConsentInformation.OnConsentInfoUpdateSuccessListener {

        /* JADX INFO: renamed from: p7.a$a$a, reason: collision with other inner class name */
        public class C1588a implements ConsentForm.OnConsentFormDismissedListener {
            public C1588a() {
            }

            @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
            public void onConsentFormDismissed(FormError formError) {
                if (a.this.f70038d.canRequestAds()) {
                    a.this.u0();
                }
            }
        }

        public C1587a() {
        }

        @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
        public void onConsentInfoUpdateSuccess() {
            UserMessagingPlatform.loadAndShowConsentFormIfRequired(a.this.f70035a, new C1588a());
            if (a.this.f70038d.canRequestAds()) {
                a.this.u0();
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: p7.a$b$a, reason: collision with other inner class name */
        public class C1589a implements AdLoadCallback<AppOpenAd> {

            /* JADX INFO: renamed from: p7.a$b$a$a, reason: collision with other inner class name */
            public class RunnableC1590a implements Runnable {
                public RunnableC1590a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.c0();
                }
            }

            public C1589a() {
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onAdLoaded(AppOpenAd appOpenAd) {
                a.this.f70043i = appOpenAd;
                a.this.A = System.currentTimeMillis();
                a.this.f70060z = 0;
                Log.i("AndroidAds", "[+" + a.this.a0() + "ms] App-open đã sẵn sàng");
                a.this.g0("ad_loaded", FirebaseAnalytics.Event.APP_OPEN, "ca-app-pub-3940256099942544/9257395921");
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                a.this.f70043i = null;
                a.this.f70044j = true;
                Log.w("AndroidAds", "[+" + a.this.a0() + "ms] App-open load LỖI: " + loadAdError.getCom.tiktok.appevents.edp.TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE java.lang.String() + " — " + loadAdError.getMessage());
                a.this.h0("ad_load_failed", FirebaseAnalytics.Event.APP_OPEN, "ca-app-pub-3940256099942544/9257395921", loadAdError.getCom.tiktok.appevents.edp.TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE java.lang.String().getValue(), loadAdError.getMessage());
                a.K(a.this);
                a aVar = a.this;
                aVar.r0(aVar.f70060z, new RunnableC1590a());
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f70043i != null) {
                return;
            }
            a.this.f70044j = false;
            a.this.g0("ad_requested", FirebaseAnalytics.Event.APP_OPEN, "ca-app-pub-3940256099942544/9257395921");
            AppOpenAd.load(new AdRequest.Builder("ca-app-pub-3940256099942544/9257395921").build(), new C1589a());
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: p7.a$c$a, reason: collision with other inner class name */
        public class C1591a implements AppOpenAdEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AppOpenAd f70067a;

            public C1591a(AppOpenAd appOpenAd) {
                this.f70067a = appOpenAd;
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdClicked() {
                a.this.g0("ad_clicked", FirebaseAnalytics.Event.APP_OPEN, "ca-app-pub-3940256099942544/9257395921");
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdDismissedFullScreenContent() {
                a.this.Y();
                a.this.c0();
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdFailedToShowFullScreenContent(FullScreenContentError fullScreenContentError) {
                a.this.Y();
                a.this.h0("ad_show_failed", FirebaseAnalytics.Event.APP_OPEN, "ca-app-pub-3940256099942544/9257395921", fullScreenContentError.getCom.tiktok.appevents.edp.TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE java.lang.String().getValue(), fullScreenContentError.getMessage());
                a.this.c0();
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdPaid(AdValue adValue) {
                a.this.i0(FirebaseAnalytics.Event.APP_OPEN, "ca-app-pub-3940256099942544/9257395921", adValue);
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdShowedFullScreenContent() {
                a.this.t0(FirebaseAnalytics.Event.APP_OPEN, this.f70067a);
                a.this.k0();
                a.this.c();
            }
        }

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppOpenAd appOpenAd = a.this.f70043i;
            a.this.f70043i = null;
            if (appOpenAd != null) {
                appOpenAd.setAdEventCallback(new C1591a(appOpenAd));
                appOpenAd.show(a.this.f70035a);
            }
        }
    }

    public class d implements ConsentInformation.OnConsentInfoUpdateFailureListener {
        public d() {
        }

        @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateFailureListener
        public void onConsentInfoUpdateFailure(FormError formError) {
            Log.w("AndroidAds", "UMP lỗi: " + formError.getMessage());
            if (a.this.f70038d.canRequestAds()) {
                a.this.u0();
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: p7.a$e$a, reason: collision with other inner class name */
        public class C1592a implements OnAdapterInitializationCompleteListener {

            /* JADX INFO: renamed from: p7.a$e$a$a, reason: collision with other inner class name */
            public class RunnableC1593a implements Runnable {
                public RunnableC1593a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.e0();
                    a.this.f0();
                    a.this.c0();
                    if (a.this.f70040f) {
                        a.this.d0();
                    }
                }
            }

            public C1592a() {
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener
            public void onAdapterInitializationComplete(InitializationStatus initializationStatus) {
                a.this.f70048n = true;
                Log.i("AndroidAds", "[+" + a.this.a0() + "ms] SDK sẵn sàng — " + initializationStatus.getAdapterStatusMap().size() + " adapter, tổng độ trễ " + initializationStatus.getTotalLatency() + "ms");
                a.this.f70035a.runOnUiThread(new RunnableC1593a());
            }
        }

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            MobileAds.initialize(a.this.f70035a, new InitializationConfig.Builder("ca-app-pub-3940256099942544~3347511713").setAdapterInitializationConfig(new AdapterInitializationConfig.Builder().setInitializationTimeoutMs(2500L).build()).build(), new C1592a());
        }
    }

    public class f implements AdLoadCallback<BannerAd> {

        /* JADX INFO: renamed from: p7.a$f$a, reason: collision with other inner class name */
        public class C1594a implements BannerAdEventCallback {
            public C1594a() {
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdClicked() {
                a.this.g0("ad_clicked", "banner", "ca-app-pub-3940256099942544/6300978111");
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdPaid(AdValue adValue) {
                a.this.i0("banner", "ca-app-pub-3940256099942544/6300978111", adValue);
            }
        }

        public class b implements BannerAdRefreshCallback {
            public b() {
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRefreshCallback
            public void onAdRefreshed() {
                a aVar = a.this;
                aVar.s0(aVar.f70039e != null ? a.this.f70039e.getF39245a() : null);
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d0();
            }
        }

        public f() {
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(BannerAd bannerAd) {
            a.this.f70057w = 0;
            bannerAd.setAdEventCallback(new C1594a());
            bannerAd.setBannerAdRefreshCallback(new b());
            a.this.s0(bannerAd);
            a.this.g0("ad_loaded", "banner", "ca-app-pub-3940256099942544/6300978111");
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            a.this.h0("ad_load_failed", "banner", "ca-app-pub-3940256099942544/6300978111", loadAdError.getCom.tiktok.appevents.edp.TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE java.lang.String().getValue(), loadAdError.getMessage());
            a.V(a.this);
            a aVar = a.this;
            aVar.r0(aVar.f70057w, new c());
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f70039e == null) {
                return;
            }
            if (!a.this.f70040f) {
                a.this.f70040f = true;
                if (a.this.f70048n) {
                    a.this.d0();
                }
            }
            a.this.f70039e.setVisibility(0);
            if (a.this.f70036b != null) {
                a.this.f70036b.e("banner_visible", com.ironsource.mediationsdk.metadata.a.f51528h);
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f70039e == null) {
                return;
            }
            a.this.f70039e.setVisibility(8);
            if (a.this.f70036b != null) {
                a.this.f70036b.e("banner_visible", "false");
            }
        }
    }

    public class i implements AdLoadCallback<InterstitialAd> {

        /* JADX INFO: renamed from: p7.a$i$a, reason: collision with other inner class name */
        public class RunnableC1595a implements Runnable {
            public RunnableC1595a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.e0();
            }
        }

        public i() {
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(InterstitialAd interstitialAd) {
            a.this.f70041g = interstitialAd;
            a.this.f70058x = 0;
            a.this.g0("ad_loaded", "interstitial", "ca-app-pub-3940256099942544/1033173712");
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            a.this.f70041g = null;
            Log.w("AndroidAds", "Interstitial load lỗi: " + loadAdError.getMessage());
            a.this.h0("ad_load_failed", "interstitial", "ca-app-pub-3940256099942544/1033173712", loadAdError.getCom.tiktok.appevents.edp.TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE java.lang.String().getValue(), loadAdError.getMessage());
            a.v(a.this);
            a aVar = a.this;
            aVar.r0(aVar.f70058x, new RunnableC1595a());
        }
    }

    public class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f70081a;

        /* JADX INFO: renamed from: p7.a$j$a, reason: collision with other inner class name */
        public class C1596a implements InterstitialAdEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterstitialAd f70083a;

            public C1596a(InterstitialAd interstitialAd) {
                this.f70083a = interstitialAd;
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdClicked() {
                a.this.g0("ad_clicked", "interstitial", "ca-app-pub-3940256099942544/1033173712");
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdDismissedFullScreenContent() {
                a.this.Y();
                a.this.e0();
                j jVar = j.this;
                a.this.n0(jVar.f70081a);
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdFailedToShowFullScreenContent(FullScreenContentError fullScreenContentError) {
                a.this.Y();
                a.this.h0("ad_show_failed", "interstitial", "ca-app-pub-3940256099942544/1033173712", fullScreenContentError.getCom.tiktok.appevents.edp.TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE java.lang.String().getValue(), fullScreenContentError.getMessage());
                a.this.e0();
                j jVar = j.this;
                a.this.n0(jVar.f70081a);
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdPaid(AdValue adValue) {
                a.this.i0("interstitial", "ca-app-pub-3940256099942544/1033173712", adValue);
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback
            public void onAdShowedFullScreenContent() {
                a.this.t0("interstitial", this.f70083a);
                a.this.k0();
                a.this.c();
            }
        }

        public j(Runnable runnable) {
            this.f70081a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterstitialAd interstitialAd = a.this.f70041g;
            a.this.f70041g = null;
            if (interstitialAd == null) {
                a.this.n0(this.f70081a);
            } else {
                interstitialAd.setAdEventCallback(new C1596a(interstitialAd));
                interstitialAd.show(a.this.f70035a);
            }
        }
    }

    public class k implements Runnable {

        /* JADX INFO: renamed from: p7.a$k$a, reason: collision with other inner class name */
        public class C1597a implements AdLoadCallback<RewardedAd> {

            /* JADX INFO: renamed from: p7.a$k$a$a, reason: collision with other inner class name */
            public class RunnableC1598a implements Runnable {
                public RunnableC1598a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.f0();
                }
            }

            public C1597a() {
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onAdLoaded(RewardedAd rewardedAd) {
                a.this.f70042h = rewardedAd;
                a.this.f70059y = 0;
                a.this.g0("ad_loaded", "rewarded", "ca-app-pub-3940256099942544/5224354917");
            }

            @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                a.this.f70042h = null;
                Log.w("AndroidAds", "Rewarded load lỗi: " + loadAdError.getMessage());
                a.this.h0("ad_load_failed", "rewarded", "ca-app-pub-3940256099942544/5224354917", loadAdError.getCom.tiktok.appevents.edp.TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE java.lang.String().getValue(), loadAdError.getMessage());
                a.D(a.this);
                a aVar = a.this;
                aVar.r0(aVar.f70059y, new RunnableC1598a());
            }
        }

        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.g0("ad_requested", "rewarded", "ca-app-pub-3940256099942544/5224354917");
            RewardedAd.load(new AdRequest.Builder("ca-app-pub-3940256099942544/5224354917").build(), new C1597a());
        }
    }

    public a(Activity activity, n7.b bVar) {
        this.f70035a = activity;
        this.f70036b = bVar;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("game_settings", 0);
        this.f70037c = sharedPreferences;
        this.f70045k = sharedPreferences.getBoolean("ads_removed", false) || o0();
        this.f70038d = UserMessagingPlatform.getConsentInformation(activity);
    }

    public static /* synthetic */ int D(a aVar) {
        int i10 = aVar.f70059y;
        aVar.f70059y = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int K(a aVar) {
        int i10 = aVar.f70060z;
        aVar.f70060z = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int V(a aVar) {
        int i10 = aVar.f70057w;
        aVar.f70057w = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int v(a aVar) {
        int i10 = aVar.f70058x;
        aVar.f70058x = i10 + 1;
        return i10;
    }

    public final boolean W(String str) {
        n7.b bVar = this.f70036b;
        return bVar == null || bVar.a(str, true);
    }

    public final boolean X() {
        if (this.f70045k || this.f70046l) {
            StringBuilder sb = new StringBuilder();
            sb.append("KHÔNG hiện app-open: ");
            sb.append(this.f70045k ? "đã mua gỡ quảng cáo" : "quảng cáo bị tắt trên máy này (thiếu WebView/Trust Service)");
            Log.i("AndroidAds", sb.toString());
            return false;
        }
        if (p0("isShowAppOpen", 1L) != 1) {
            Log.i("AndroidAds", "KHÔNG hiện app-open: Remote Config isShowAppOpen != 1 (kiểm Firebase console — giá trị console ĐÈ default trong app)");
            return false;
        }
        long jP0 = p0("appOpenTime", Ua.f49412s);
        if (this.f70052r > 0 && System.currentTimeMillis() - this.f70052r < jP0) {
            Log.i("AndroidAds", "KHÔNG hiện app-open: chưa đủ giãn cách appOpenTime=" + jP0 + "ms");
            return false;
        }
        long jP1 = p0("appOpenCount", 0L);
        int i10 = this.f70055u;
        if (i10 >= jP1) {
            return true;
        }
        this.f70055u = i10 + 1;
        Log.i("AndroidAds", "KHÔNG hiện app-open: đang tiêu hạn mức bỏ qua appOpenCount=" + jP1 + " (đã bỏ " + this.f70055u + ")");
        return false;
    }

    public final void Y() {
        n7.b bVar = this.f70036b;
        if (bVar != null) {
            bVar.e("fullscreen_ad", "none");
        }
    }

    public View Z() {
        AdView adView = new AdView(this.f70035a);
        this.f70039e = adView;
        adView.setVisibility(8);
        return this.f70039e;
    }

    @Override // n7.a
    public void a(Runnable runnable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        n7.b bVar = this.f70036b;
        long jC = bVar != null ? bVar.c("interstitial_ad_interval_ms", this.f70051q) : this.f70051q;
        if (!this.f70045k && this.f70041g != null && jCurrentTimeMillis - this.f70050p >= jC) {
            this.f70050p = jCurrentTimeMillis;
            this.f70035a.runOnUiThread(new j(runnable));
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final long a0() {
        if (this.f70049o == 0) {
            return 0L;
        }
        return System.currentTimeMillis() - this.f70049o;
    }

    @Override // n7.a
    public boolean b() {
        return this.f70045k;
    }

    public void b0() {
        if (this.f70046l) {
            return;
        }
        this.f70049o = System.currentTimeMillis();
        try {
            WebSettings.getDefaultUserAgent(this.f70035a);
            try {
                KeyguardManager keyguardManager = (KeyguardManager) this.f70035a.getSystemService("keyguard");
                if (keyguardManager != null) {
                    keyguardManager.isDeviceLocked();
                }
                try {
                    q0();
                } catch (Throwable th) {
                    Log.e("AndroidAds", "Lỗi khởi tạo Consent UMP", th);
                    u0();
                }
            } catch (Throwable th2) {
                this.f70046l = true;
                Log.e("AndroidAds", "KeyguardManager lỗi (ROM thiếu Trust Service), tắt toàn bộ quảng cáo.", th2);
            }
        } catch (Throwable th3) {
            this.f70046l = true;
            Log.e("AndroidAds", "Máy không có WebView, tắt toàn bộ quảng cáo.", th3);
        }
    }

    @Override // n7.a
    public void c() {
        this.f70054t = true;
    }

    public void c0() {
        if (this.f70046l || this.f70045k) {
            return;
        }
        if (this.f70048n) {
            if (p0("isShowAppOpen", 1L) != 1) {
                Log.i("AndroidAds", "KHÔNG gửi request app-open: Remote Config isShowAppOpen != 1");
                return;
            } else {
                this.f70035a.runOnUiThread(new b());
                return;
            }
        }
        Log.i("AndroidAds", "[+" + a0() + "ms] CHƯA gửi request app-open: SDK init chưa xong");
    }

    @Override // n7.a
    public void d() {
        if (this.f70046l || this.f70045k || this.f70039e == null || !W("enable_banner_ads")) {
            return;
        }
        this.f70035a.runOnUiThread(new g());
    }

    public final void d0() {
        if (this.f70046l || this.f70045k || !this.f70048n || this.f70039e == null || !W("enable_banner_ads")) {
            return;
        }
        DisplayMetrics displayMetrics = this.f70035a.getResources().getDisplayMetrics();
        AdSize currentOrientationAnchoredAdaptiveBannerAdSize = AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(this.f70035a, (int) (displayMetrics.widthPixels / displayMetrics.density));
        g0("ad_requested", "banner", "ca-app-pub-3940256099942544/6300978111");
        this.f70039e.loadAd(new BannerAdRequest.Builder("ca-app-pub-3940256099942544/6300978111", currentOrientationAnchoredAdaptiveBannerAdSize).build(), new f());
    }

    @Override // n7.a
    public void e() {
        this.f70035a.runOnUiThread(new h());
    }

    public final void e0() {
        if (this.f70046l || this.f70045k || !this.f70048n || !W("enable_interstitial_ads")) {
            return;
        }
        g0("ad_requested", "interstitial", "ca-app-pub-3940256099942544/1033173712");
        InterstitialAd.load(new AdRequest.Builder("ca-app-pub-3940256099942544/1033173712").build(), new i());
    }

    @Override // n7.a
    public void f() {
        if (this.f70043i == null) {
            Log.i("AndroidAds", "[+" + a0() + "ms] KHÔNG hiện app-open: ad chưa tải xong");
            return;
        }
        if (X()) {
            if (System.currentTimeMillis() - this.A >= 14400000) {
                this.f70043i = null;
                c0();
            } else {
                this.f70052r = System.currentTimeMillis();
                this.f70035a.runOnUiThread(new c());
            }
        }
    }

    public final void f0() {
        if (!this.f70046l && this.f70048n && W("enable_rewarded_ads")) {
            this.f70035a.runOnUiThread(new k());
        }
    }

    @Override // n7.a
    public boolean g() {
        return (this.f70046l || this.f70045k || p0("isShowAppOpen", 1L) != 1 || this.f70044j || this.f70043i != null) ? false : true;
    }

    public final void g0(String str, String str2, String str3) {
        if (this.f70036b == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(FirebaseAnalytics.Param.AD_PLATFORM, AppLovinMediationProvider.ADMOB);
        map.put(FirebaseAnalytics.Param.AD_FORMAT, str2);
        map.put(FirebaseAnalytics.Param.AD_UNIT_NAME, str3);
        this.f70036b.b(str, map);
    }

    @Override // n7.a
    public void h(boolean z10) {
        this.f70045k = z10;
        this.f70037c.edit().putBoolean("ads_removed", z10).apply();
        if (z10) {
            e();
        }
    }

    public final void h0(String str, String str2, String str3, int i10, String str4) {
        if (this.f70036b == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(FirebaseAnalytics.Param.AD_PLATFORM, AppLovinMediationProvider.ADMOB);
        map.put(FirebaseAnalytics.Param.AD_FORMAT, str2);
        map.put(FirebaseAnalytics.Param.AD_UNIT_NAME, str3);
        map.put("error_code", Integer.valueOf(i10));
        map.put("error_message", str4);
        this.f70036b.b(str, map);
    }

    public final void i0(String str, String str2, AdValue adValue) {
        n7.b bVar = this.f70036b;
        if (bVar == null) {
            return;
        }
        bVar.d(AppLovinMediationProvider.ADMOB, "Google", str, str2, adValue.getValueMicros() / 1000000.0d, adValue.getCurrencyCode());
    }

    public void j0() {
        AdView adView = this.f70039e;
        if (adView != null) {
            adView.destroy();
            this.f70039e = null;
        }
    }

    public void k0() {
        int i10 = this.f70037c.getInt("fullscreen_ad_show_count", 0) + 1;
        SharedPreferences.Editor editorEdit = this.f70037c.edit();
        editorEdit.putInt("fullscreen_ad_show_count", i10);
        int i11 = this.f70037c.getInt("next_ad_show_threshold", 5);
        int i12 = this.f70037c.getInt("current_ad_show_step", 5);
        if (i10 >= i11 && !this.f70037c.getBoolean("ads_removed", false)) {
            editorEdit.putBoolean("need_show_remove_ads_popup", true);
            int i13 = i12 + 3;
            editorEdit.putInt("current_ad_show_step", i13);
            editorEdit.putInt("next_ad_show_threshold", i10 + i13);
        }
        editorEdit.apply();
    }

    public void l0() {
        this.f70053s = true;
    }

    public void m0() {
        if (this.f70053s) {
            if (this.f70054t) {
                this.f70054t = false;
                return;
            }
            if (this.f70045k || p0("showAppOpenResume", 1L) != 1) {
                return;
            }
            if (this.f70043i != null) {
                f();
            } else {
                c0();
            }
        }
    }

    public final void n0(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Application application = d3.g.f64387a;
        if (application != null) {
            application.m(runnable);
        } else {
            runnable.run();
        }
    }

    public final boolean o0() {
        boolean zEquals = com.ironsource.mediationsdk.metadata.a.f51528h.equals(this.f70035a.getSharedPreferences("Save", 0).getString("no_ad", "false"));
        if (zEquals) {
            this.f70037c.edit().putBoolean("ads_removed", true).apply();
        }
        return zEquals;
    }

    public final long p0(String str, long j10) {
        n7.b bVar = this.f70036b;
        return bVar != null ? bVar.c(str, j10) : j10;
    }

    public final void q0() {
        this.f70038d.requestConsentInfoUpdate(this.f70035a, new ConsentRequestParameters.Builder().build(), new C1587a(), new d());
    }

    public final void r0(int i10, Runnable runnable) {
        n7.b bVar = this.f70036b;
        if (i10 > (bVar != null ? bVar.c("ad_retry_limit", 3L) : 3L)) {
            return;
        }
        n7.b bVar2 = this.f70036b;
        this.f70056v.postDelayed(runnable, (bVar2 != null ? bVar2.c("ad_retry_delay_sec", 5L) : 5L) * 1000);
    }

    public final void s0(BannerAd bannerAd) {
        if (this.f70036b == null) {
            return;
        }
        this.f70036b.e("banner_network", (bannerAd == null || bannerAd.getResponseInfo() == null || bannerAd.getResponseInfo().getAdapterClassName() == null) ? "none" : bannerAd.getResponseInfo().getAdapterClassName());
    }

    public final void t0(String str, Ad ad) {
        if (this.f70036b == null) {
            return;
        }
        String adapterClassName = (ad == null || ad.getResponseInfo() == null || ad.getResponseInfo().getAdapterClassName() == null) ? "unknown" : ad.getResponseInfo().getAdapterClassName();
        this.f70036b.e("fullscreen_ad", str + "|" + adapterClassName);
    }

    public final void u0() {
        if (this.f70046l || this.f70047m) {
            return;
        }
        this.f70047m = true;
        Log.i("AndroidAds", "[+" + a0() + "ms] Xong UMP consent, bắt đầu initialize SDK");
        new Thread(new e()).start();
    }

    // [SECURITY UPGRADE ERR-20261016-002] Integrity Token Generator for SharedPreferences ads_removed flag
    public static String computeAdsRemovedIntegrityToken(android.content.Context ctx, boolean adsRemoved) {
        try {
            String pkg = ctx != null ? ctx.getPackageName() : "com.boardworld";
            String payload = pkg + ":pack1:ads_removed=" + adsRemoved + ":v1.65";
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(payload.getBytes("UTF-8"));
            return android.util.Base64.encodeToString(digest, android.util.Base64.NO_WRAP);
        } catch (Exception e) {
            return "fallback_integrity_token";
        }
    }
}