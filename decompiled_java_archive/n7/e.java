package n7;

import d3.k;

/* JADX INFO: loaded from: classes5.dex */
public class e implements h {
    @Override // n7.h
    public boolean a(String str) {
        try {
            return d3.g.f64387a.l("game_settings").a(str + "_purchased", false);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // n7.h
    public String b(String str) {
        return "$0.99";
    }

    @Override // n7.h
    public void c(String str, Runnable runnable, Runnable runnable2) {
        d3.g.f64387a.log("DummyIAP", "Yêu cầu mua sản phẩm giả lập: " + str);
        try {
            k kVarL = d3.g.f64387a.l("game_settings");
            kVarL.putBoolean(str + "_purchased", true);
            kVarL.flush();
            d3.g.f64387a.log("DummyIAP", "Mua thành công giả lập: " + str);
            if (runnable != null) {
                runnable.run();
            }
        } catch (Exception e10) {
            d3.g.f64387a.a("DummyIAP", "Lỗi khi giả lập mua hàng", e10);
            if (runnable2 != null) {
                runnable2.run();
            }
        }
    }

    @Override // n7.h
    public void initialize() {
        d3.g.f64387a.log("DummyIAP", "Khởi tạo DummyIAPController thành công.");
    }
}
