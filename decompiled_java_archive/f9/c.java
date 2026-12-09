package f9;

import com.badlogic.gdx.utils.r;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import d3.g;
import d3.k;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f65223a = {"vi", "en", "fr", "pt", "pt_por", "id", "es", "th", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "hi", "it", "ja", "ko", "tr"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f65224b = "en";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static r f65225c;

    public static String a() {
        String str = f65224b;
        str.getClass();
        switch (str) {
            case "hi":
                return "font_hi";
            case "ja":
                return "font_ja";
            case "ko":
                return "font_ko";
            case "th":
                return "font_th";
            case "tr":
                return "font_tr";
            default:
                return "font_en";
        }
    }

    public static String b(String str) {
        r rVar;
        if (str == null || str.trim().isEmpty() || (rVar = f65225c) == null) {
            return str;
        }
        try {
            return rVar.d(str);
        } catch (Exception unused) {
            return str;
        }
    }

    public static String c() {
        return f65224b;
    }

    public static boolean d(String str) {
        for (String str2 : f65223a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static void e() {
        String str = "pt_por".equals(f65224b) ? "pt" : f65224b;
        try {
            f65225c = r.b(g.f64391e.a("i18n/Bundle"), "en".equals(str) ? Locale.ROOT : new Locale(str), C.UTF8_NAME);
        } catch (Exception e10) {
            g.f64387a.a("LanguageManager", "Lỗi nạp I18NBundle cho ngôn ngữ: " + str, e10);
            try {
                f65225c = r.b(g.f64391e.a("i18n/Bundle"), new Locale("en"), C.UTF8_NAME);
            } catch (Exception e11) {
                g.f64387a.a("LanguageManager", "Lỗi nghiêm trọng khi nạp Bundle mặc định (English)", e11);
            }
        }
    }

    public static void f() {
        k kVarL = g.f64387a.l("game_settings");
        if (kVarL.contains("language")) {
            f65224b = kVarL.d("language", "en");
        } else {
            String lowerCase = Locale.getDefault().getLanguage().toLowerCase();
            String str = d(lowerCase) ? lowerCase : "en";
            f65224b = str;
            kVarL.putString("language", str);
            kVarL.flush();
        }
        e();
    }

    public static void g(String str) {
        f65224b = str;
        k kVarL = g.f64387a.l("game_settings");
        kVarL.putString("language", str);
        kVarL.flush();
        e();
    }
}
