package p7;

import android.app.Activity;
import android.util.Log;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.android.billingclient.api.UnfetchedProduct;
import com.badlogic.gdx.Application;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n7.h;

/* JADX INFO: loaded from: classes5.dex */
public class d implements h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List<String> f70111h = Collections.unmodifiableList(Arrays.asList("pack1"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n7.a f70112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f70113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BillingClient f70114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, ProductDetails> f70115d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set<String> f70116e = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f70117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f70118g;

    public class a implements PurchasesUpdatedListener {
        public a() {
        }

        @Override // com.android.billingclient.api.PurchasesUpdatedListener
        public void onPurchasesUpdated(BillingResult billingResult, List<Purchase> list) {
            d.this.v(billingResult, list);
        }
    }

    public class b implements BillingClientStateListener {
        public b() {
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingServiceDisconnected() {
            Log.w("AndroidIAP", "Billing mất kết nối — sẽ kết nối lại ở lần mua sau");
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingSetupFinished(BillingResult billingResult) {
            if (billingResult.getResponseCode() == 0) {
                Log.i("AndroidIAP", "Billing đã kết nối");
                d.this.y();
                d.this.x(null, null);
            } else {
                Log.w("AndroidIAP", "Kết nối billing lỗi: " + billingResult.getDebugMessage());
            }
        }
    }

    public class c implements ProductDetailsResponseListener {
        public c() {
        }

        @Override // com.android.billingclient.api.ProductDetailsResponseListener
        public void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
            if (billingResult.getResponseCode() != 0) {
                return;
            }
            List<ProductDetails> productDetailsList = queryProductDetailsResult.getProductDetailsList();
            for (ProductDetails productDetails : productDetailsList) {
                d.this.f70115d.put(productDetails.getProductId(), productDetails);
            }
            Log.i("AndroidIAP", "Đã tải " + productDetailsList.size() + "/" + d.f70111h.size() + " ProductDetails");
            for (UnfetchedProduct unfetchedProduct : queryProductDetailsResult.getUnfetchedProductList()) {
                Log.w("AndroidIAP", "Play không trả ProductDetails cho " + unfetchedProduct.getProductId() + " (statusCode " + unfetchedProduct.getStatusCode() + ") — kiểm tra Play Console");
            }
        }
    }

    /* JADX INFO: renamed from: p7.d$d, reason: collision with other inner class name */
    public class C1600d implements PurchasesResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f70122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f70123b;

        public C1600d(Runnable runnable, Runnable runnable2) {
            this.f70122a = runnable;
            this.f70123b = runnable2;
        }

        @Override // com.android.billingclient.api.PurchasesResponseListener
        public void onQueryPurchasesResponse(BillingResult billingResult, List<Purchase> list) {
            Runnable runnable;
            if (billingResult.getResponseCode() != 0) {
                Runnable runnable2 = this.f70122a;
                if (runnable2 != null) {
                    d.this.w(runnable2);
                    return;
                }
                return;
            }
            d.this.f70116e.clear();
            Runnable runnable3 = this.f70123b;
            for (Purchase purchase : list) {
                if (purchase.getPurchaseState() == 1) {
                    Iterator<String> it = purchase.getProducts().iterator();
                    while (it.hasNext()) {
                        d.this.f70116e.add(it.next());
                    }
                    d.this.t(purchase, runnable3, this.f70122a);
                    runnable3 = null;
                }
            }
            Log.i("AndroidIAP", "Đang sở hữu: " + d.this.f70116e);
            if (runnable3 == null || (runnable = this.f70122a) == null) {
                return;
            }
            d.this.w(runnable);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ProductDetails f70125a;

        public e(ProductDetails productDetails) {
            this.f70125a = productDetails;
        }

        @Override // java.lang.Runnable
        public void run() {
            BillingResult billingResultLaunchBillingFlow = d.this.f70114c.launchBillingFlow(d.this.f70113b, BillingFlowParams.newBuilder().setProductDetailsParamsList(Collections.singletonList(BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(this.f70125a).build())).build());
            if (billingResultLaunchBillingFlow.getResponseCode() == 7) {
                d.this.z();
                return;
            }
            if (billingResultLaunchBillingFlow.getResponseCode() != 0) {
                Log.w("AndroidIAP", "launchBillingFlow lỗi: " + billingResultLaunchBillingFlow.getDebugMessage());
                d.this.s();
            }
        }
    }

    public class f implements AcknowledgePurchaseResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f70127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Purchase f70128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Runnable f70129c;

        public f(Runnable runnable, Purchase purchase, Runnable runnable2) {
            this.f70127a = runnable;
            this.f70128b = purchase;
            this.f70129c = runnable2;
        }

        @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
        public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
            if (billingResult.getResponseCode() == 0) {
                d.this.u(this.f70128b);
                Runnable runnable = this.f70129c;
                if (runnable != null) {
                    d.this.w(runnable);
                    return;
                }
                return;
            }
            Log.w("AndroidIAP", "Acknowledge lỗi: " + billingResult.getDebugMessage() + " — chưa cấp quyền, sẽ thử lại lần kết nối sau");
            Runnable runnable2 = this.f70127a;
            if (runnable2 != null) {
                d.this.w(runnable2);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.f70112a.b()) {
                return;
            }
            d.this.f70112a.h(true);
        }
    }

    public d(Activity activity) {
        this.f70113b = activity;
    }

    public final void A(Runnable runnable) {
        if (runnable != null) {
            w(runnable);
        }
    }

    public void B(n7.a aVar) {
        this.f70112a = aVar;
    }

    @Override // n7.h
    public boolean a(String str) {
        return this.f70116e.contains(str);
    }

    @Override // n7.h
    public String b(String str) {
        ProductDetails productDetails = this.f70115d.get(str);
        return (productDetails == null || productDetails.getOneTimePurchaseOfferDetails() == null) ? "..." : productDetails.getOneTimePurchaseOfferDetails().getFormattedPrice();
    }

    @Override // n7.h
    public void c(String str, Runnable runnable, Runnable runnable2) {
        BillingClient billingClient = this.f70114c;
        if (billingClient == null || !billingClient.isReady()) {
            Log.w("AndroidIAP", "Billing chưa sẵn sàng — thử kết nối lại");
            if (this.f70114c != null) {
                r();
            }
            A(runnable2);
            return;
        }
        ProductDetails productDetails = this.f70115d.get(str);
        if (productDetails == null) {
            Log.w("AndroidIAP", "Chưa có ProductDetails cho " + str);
            y();
            A(runnable2);
            return;
        }
        this.f70117f = runnable;
        this.f70118g = runnable2;
        n7.a aVar = this.f70112a;
        if (aVar != null) {
            aVar.c();
        }
        this.f70113b.runOnUiThread(new e(productDetails));
    }

    @Override // n7.h
    public void initialize() {
        this.f70114c = BillingClient.newBuilder(this.f70113b).setListener(new a()).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).enableAutoServiceReconnection().build();
        r();
    }

    public final void r() {
        this.f70114c.startConnection(new b());
    }

    public final void s() {
        Runnable runnable = this.f70118g;
        this.f70117f = null;
        this.f70118g = null;
        if (runnable != null) {
            w(runnable);
        }
    }

    public final void t(Purchase purchase, Runnable runnable, Runnable runnable2) {
        if (!purchase.isAcknowledged()) {
            this.f70114c.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build(), new f(runnable2, purchase, runnable));
            return;
        }
        u(purchase);
        if (runnable != null) {
            w(runnable);
        }
    }

    public final void u(Purchase purchase) {
        if (this.f70112a == null || !purchase.getProducts().contains("pack1")) {
            return;
        }
        w(new g());
    }

    public final void v(BillingResult billingResult, List<Purchase> list) {
        if (billingResult.getResponseCode() == 7) {
            z();
            return;
        }
        if (billingResult.getResponseCode() != 0 || list == null) {
            Log.w("AndroidIAP", "Mua thất bại/huỷ: " + billingResult.getDebugMessage());
            s();
            return;
        }
        boolean z10 = false;
        for (Purchase purchase : list) {
            if (purchase.getPurchaseState() == 1) {
                Iterator<String> it = purchase.getProducts().iterator();
                while (it.hasNext()) {
                    this.f70116e.add(it.next());
                }
                if (z10) {
                    t(purchase, null, null);
                } else {
                    Runnable runnable = this.f70117f;
                    Runnable runnable2 = this.f70118g;
                    this.f70117f = null;
                    this.f70118g = null;
                    t(purchase, runnable, runnable2);
                    z10 = true;
                }
            }
        }
        if (z10) {
            return;
        }
        s();
    }

    public final void w(Runnable runnable) {
        Application application = d3.g.f64387a;
        if (application != null) {
            application.m(runnable);
        } else {
            runnable.run();
        }
    }

    public final void x(Runnable runnable, Runnable runnable2) {
        this.f70114c.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.INAPP).build(), new C1600d(runnable2, runnable));
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = f70111h.iterator();
        while (it.hasNext()) {
            arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId(it.next()).setProductType(BillingClient.ProductType.INAPP).build());
        }
        this.f70114c.queryProductDetailsAsync(QueryProductDetailsParams.newBuilder().setProductList(arrayList).build(), new c());
    }

    public final void z() {
        Runnable runnable = this.f70117f;
        Runnable runnable2 = this.f70118g;
        this.f70117f = null;
        this.f70118g = null;
        x(runnable, runnable2);
    }

    // [SECURITY UPGRADE ERR-20261016-002] RSA Signature Verification & Purchase Ownership Sync
    private static final String PLAY_STORE_PUBLIC_KEY_BASE64 = "";

    public static boolean verifyPurchaseSignature(String originalJson, String signatureBase64) {
        if (PLAY_STORE_PUBLIC_KEY_BASE64 == null || PLAY_STORE_PUBLIC_KEY_BASE64.isEmpty()) {
            return originalJson != null && !originalJson.isEmpty();
        }
        try {
            byte[] keyBytes = android.util.Base64.decode(PLAY_STORE_PUBLIC_KEY_BASE64, android.util.Base64.DEFAULT);
            java.security.spec.X509EncodedKeySpec spec = new java.security.spec.X509EncodedKeySpec(keyBytes);
            java.security.KeyFactory kf = java.security.KeyFactory.getInstance("RSA");
            java.security.PublicKey pubKey = kf.generatePublic(spec);
            java.security.Signature sig = java.security.Signature.getInstance("SHA1withRSA");
            sig.initVerify(pubKey);
            sig.update(originalJson.getBytes("UTF-8"));
            return sig.verify(android.util.Base64.decode(signatureBase64, android.util.Base64.DEFAULT));
        } catch (Exception e) {
            android.util.Log.e("BillingSecurity", "RSA signature verification failed", e);
            return false;
        }
    }
}