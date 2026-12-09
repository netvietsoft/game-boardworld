package n7;

import d3.k;

/* JADX INFO: loaded from: classes5.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f68318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f68319b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f68320c = 80000;

    public c() {
        this.f68318a = false;
        try {
            this.f68318a = d3.g.f64387a.l("game_settings").a("ads_removed", false);
        } catch (Exception unused) {
            this.f68318a = false;
        }
    }

    @Override // n7.a
    public void a(Runnable runnable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f68319b >= this.f68320c) {
            d3.g.f64387a.log("DummyAds", "Hiển thị Interstitial Ad (Giả lập) -> Gọi callback tiếp tục game");
            this.f68319b = jCurrentTimeMillis;
            i();
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        d3.g.f64387a.log("DummyAds", "Bỏ qua Interstitial Ad (Giả lập) do chưa đủ giãn cách. Còn lại: " + ((this.f68320c - (jCurrentTimeMillis - this.f68319b)) / 1000) + "s");
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // n7.a
    public boolean b() {
        return this.f68318a;
    }

    @Override // n7.a
    public void c() {
        d3.g.f64387a.log("DummyAds", "Bỏ qua App Open Ad lần quay lại kế tiếp (Giả lập)");
    }

    @Override // n7.a
    public void d() {
        d3.g.f64387a.log("DummyAds", "Yêu cầu hiển thị Banner Ad (Giả lập)");
    }

    @Override // n7.a
    public void e() {
        d3.g.f64387a.log("DummyAds", "Yêu cầu ẩn Banner Ad (Giả lập)");
    }

    @Override // n7.a
    public void f() {
        d3.g.f64387a.log("DummyAds", "Hiển thị App Open Ad (Giả lập)");
    }

    @Override // n7.a
    public boolean g() {
        return false;
    }

    @Override // n7.a
    public void h(boolean z10) {
        this.f68318a = z10;
        try {
            k kVarL = d3.g.f64387a.l("game_settings");
            kVarL.putBoolean("ads_removed", z10);
            kVarL.flush();
            d3.g.f64387a.log("DummyAds", "Đã lưu trạng thái Remove Ads: " + z10);
        } catch (Exception e10) {
            d3.g.f64387a.a("DummyAds", "Lỗi lưu trạng thái Remove Ads", e10);
        }
    }

    public void i() {
        try {
            k kVarL = d3.g.f64387a.l("game_settings");
            int iB = kVarL.b("fullscreen_ad_show_count", 0) + 1;
            kVarL.c("fullscreen_ad_show_count", iB);
            int iB2 = kVarL.b("next_ad_show_threshold", 5);
            int iB3 = kVarL.b("current_ad_show_step", 5);
            d3.g.f64387a.log("DummyAds", "Quảng cáo toàn màn hình hiển thị thành công. Tổng số lần: " + iB + ", Mốc cần đạt: " + iB2);
            if (iB >= iB2 && !kVarL.a("ads_removed", false)) {
                kVarL.putBoolean("need_show_remove_ads_popup", true);
                int i10 = iB3 + 3;
                int i11 = iB + i10;
                kVarL.c("current_ad_show_step", i10);
                kVarL.c("next_ad_show_threshold", i11);
                d3.g.f64387a.log("DummyAds", "Đặt cờ hiển thị RemoveAdsPopup. Giãn cách kế tiếp: " + i10 + ", Mốc tiếp theo: " + i11);
            }
            kVarL.flush();
        } catch (Exception e10) {
            d3.g.f64387a.a("DummyAds", "Lỗi khi cập nhật số lần hiển thị quảng cáo toàn màn hình", e10);
        }
    }
}
