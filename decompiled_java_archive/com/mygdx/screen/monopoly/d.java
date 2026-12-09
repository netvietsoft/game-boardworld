package com.mygdx.screen.monopoly;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.ads.AdSize;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.InterfaceC4772ee;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.unity3d.mediation.LevelPlayAdError;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f61573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a[] f61574b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f61575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61578d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f61579e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f61580f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f61581g;

        public a(String str, int i10, int i11, int i12, int[] iArr, float f10, float f11) {
            this.f61575a = str;
            this.f61576b = i10;
            this.f61577c = i11;
            this.f61578d = i12;
            this.f61579e = iArr;
            this.f61580f = f10;
            this.f61581g = f11;
        }
    }

    static {
        int[] iArr = {0, 0, 0, 0, 0, 0};
        f61573a = iArr;
        f61574b = new a[]{new a("go", 0, 0, 0, iArr, 880.0f, 66.0f), new a("brown0", 60, 50, 30, new int[]{2, 10, 30, 90, AdSize.WIDE_SKYSCRAPER_WIDTH, 250}, 752.0f, 114.0f), new a("chest", 0, 0, 0, iArr, 677.0f, 114.0f), new a("brown1", 60, 50, 30, new int[]{4, 20, 60, 180, 320, 450}, 602.0f, 114.0f), new a(FirebaseAnalytics.Param.TAX, 200, 0, 0, iArr, 528.0f, 114.0f), new a("station", 200, 50, 100, new int[]{25, 25, 30, 100, 200, 200}, 454.0f, 114.0f), new a("blue0", 100, 50, 50, new int[]{6, 30, 90, 270, 400, 550}, 379.0f, 114.0f), new a("chance", 0, 0, 0, iArr, 304.0f, 114.0f), new a("blue1", 100, 50, 50, new int[]{6, 30, 90, 270, 400, 550}, 229.0f, 114.0f), new a("blue2", 120, 50, 60, new int[]{8, 40, 100, 300, 450, 600}, 154.0f, 114.0f), new a("jail", 0, 0, 0, iArr, 30.0f, 64.0f), new a("pink0", 140, 100, 70, new int[]{10, 50, 150, 450, LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, 1000}, 31.0f, 237.0f), new a("electric", 150, 0, 30, new int[]{2, 10, 30, 90, AdSize.WIDE_SKYSCRAPER_WIDTH, 250}, 31.0f, 312.0f), new a("pink1", 140, 100, 70, new int[]{10, 50, 150, 450, LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, 1000}, 31.0f, 387.0f), new a("pink2", AdSize.WIDE_SKYSCRAPER_WIDTH, 100, 80, new int[]{12, 60, 180, 500, 700, 900}, 31.0f, 462.0f), new a("station", 200, 50, 100, new int[]{25, 25, 30, 100, 200, 200}, 31.0f, 537.0f), new a("orange0", AdSize.WIDE_SKYSCRAPER_WIDTH, 100, 80, new int[]{12, 60, 180, 500, 700, 900}, 31.0f, 612.0f), new a("chest", 0, 0, 0, iArr, 31.0f, 686.0f), new a("orange1", 180, 100, 90, new int[]{14, 70, 200, 550, 1000, 950}, 31.0f, 760.0f), new a("orange2", 200, 100, 100, new int[]{16, 80, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 600, 800, 1000}, 31.0f, 835.0f), new a("free", 0, 0, 0, iArr, 30.0f, 909.0f), new a("red0", Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 150, 110, new int[]{18, 90, 250, 700, 875, 1050}, 154.0f, 958.0f), new a("chance", 0, 0, 0, iArr, 229.0f, 958.0f), new a("red1", Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 150, 110, new int[]{18, 90, 250, 700, 875, 1050}, 303.0f, 958.0f), new a("red2", PsExtractor.VIDEO_STREAM_MASK, 150, 120, new int[]{20, 100, 300, 1000, 925, 1100}, 378.0f, 958.0f), new a("station", 200, 50, 100, new int[]{25, 25, 30, 100, 200, 200}, 453.0f, 958.0f), new a("yellow0", 260, 150, 130, new int[]{22, 110, 330, 800, 975, 1150}, 528.0f, 958.0f), new a("yellow1", 260, 150, 130, new int[]{22, 110, 330, 800, 975, 1150}, 602.0f, 958.0f), new a("water", 150, 0, 30, new int[]{2, 10, 30, 90, AdSize.WIDE_SKYSCRAPER_WIDTH, 250}, 678.0f, 958.0f), new a("yellow2", 280, 150, 140, new int[]{24, 120, 360, 850, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, InterfaceC4772ee.c.f50334d}, 753.0f, 958.0f), new a("go_jail", 0, 0, 0, iArr, 877.0f, 908.0f), new a("green0", 300, 200, 150, new int[]{26, 130, 390, 900, 1100, 1275}, 876.0f, 836.0f), new a("green1", 300, 200, 150, new int[]{26, 130, 390, 900, 1100, 1275}, 876.0f, 760.0f), new a("chest", 0, 0, 0, iArr, 876.0f, 685.0f), new a("green2", 320, 200, AdSize.WIDE_SKYSCRAPER_WIDTH, new int[]{28, 150, 450, 1000, InterfaceC4772ee.c.f50334d, 1400}, 876.0f, 612.0f), new a("station", 200, 50, 100, new int[]{25, 25, 30, 100, 200, 200}, 876.0f, 537.0f), new a("chance", 0, 0, 0, iArr, 876.0f, 461.0f), new a("purple0", 350, 200, 175, new int[]{35, 175, 500, 1100, 1300, TTAdConstant.STYLE_SIZE_RADIO_3_2}, 876.0f, 387.0f), new a(FirebaseAnalytics.Param.TAX, 200, 0, 0, iArr, 876.0f, 312.0f), new a("purple1", 400, 200, 200, new int[]{50, 200, 600, 1400, 1700, 2000}, 876.0f, 237.0f)};
    }

    public static String a(String str) {
        if (str.equals("station")) {
            return str;
        }
        if (str.length() < 2) {
            return null;
        }
        String strSubstring = str.substring(0, str.length() - 1);
        strSubstring.getClass();
        switch (strSubstring) {
            case "orange":
            case "purple":
            case "yellow":
            case "red":
            case "blue":
            case "pink":
            case "brown":
            case "green":
                return strSubstring;
            default:
                return null;
        }
    }

    public static int b(int i10) {
        if (i10 % 10 == 0) {
            return 0;
        }
        if (i10 < 10) {
            return 1;
        }
        if (i10 < 20) {
            return 2;
        }
        return i10 < 30 ? 3 : 4;
    }

    public static boolean c(String str) {
        String strA = a(str);
        return (strA == null || strA.equals("station")) ? false : true;
    }
}
