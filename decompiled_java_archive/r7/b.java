package r7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mygdx.AssetPackController;
/* JADX INFO: loaded from: classes5.dex */
public class b extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AssetPackController f70566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f70567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Runnable f70568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Label f70569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Group f70570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Group f70571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o7.a f70572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Group f70573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f70574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AssetPackController.State f70575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f70576p;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f70577a;

        public a(boolean z10) {
            this.f70577a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f70577a) {
                b.this.f70566f.w();
            } else {
                b.this.f70566f.x();
            }
        }
    }

    /* JADX INFO: renamed from: r7.b$b, reason: collision with other inner class name */
    public static /* synthetic */ class C1617b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f70579a;

        static {
            int[] iArr = new int[AssetPackController.State.values().length];
            f70579a = iArr;
            try {
                iArr[AssetPackController.State.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70579a[AssetPackController.State.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70579a[AssetPackController.State.WAITING_FOR_WIFI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70579a[AssetPackController.State.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public b(float f10, float f11, AssetPackController assetPackController, int i10, Runnable runnable) {
        super(f10, f11, "menu/atlas0/popup_small.png", 900.0f, 800.0f);
        this.f70576p = -1;
        this.f70566f = assetPackController;
        this.f70567g = i10;
        this.f70568h = runnable;
    }

    private String W(AssetPackController.State state, int i10) {
        int i11 = C1617b.f70579a[state.ordinal()];
        if (i11 == 1) {
            return f9.c.b("downloading") + " " + i10 + "%";
        }
        if (i11 == 2) {
            return f9.c.b("pending");
        }
        if (i11 == 3) {
            return f9.c.b("pack_err_wifi");
        }
        if (i11 != 4) {
            return "";
        }
        String strY = this.f70566f.y();
        if (strY == null) {
            strY = "pack_err_other";
        }
        return f9.c.b(strY);
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        this.f70573m = group;
        this.f70574n = f10;
        int iZ = this.f70566f.z();
        Label label = new Label(iZ > 0 ? String.format(f9.c.b("pack_desc"), Integer.valueOf(this.f70567g), Integer.valueOf(iZ)) : String.format(f9.c.b("pack_desc_nosize"), Integer.valueOf(this.f70567g)), T());
        label.setFontScale(1.1f);
        label.setAlignment(1);
        label.setSize(f10 - 80.0f, 60.0f);
        float f12 = f10 / 2.0f;
        label.setPosition(f12, f11 - 230.0f, 1);
        Touchable touchable = Touchable.disabled;
        label.setTouchable(touchable);
        group.addActor(label);
        Label label2 = new Label("", T());
        this.f70569i = label2;
        label2.setFontScale(0.95f);
        this.f70569i.setAlignment(1);
        this.f70569i.setWrap(true);
        this.f70569i.setSize(f10 - 120.0f, 120.0f);
        this.f70569i.setPosition(f12, f11 - 400.0f, 1);
        this.f70569i.setTouchable(touchable);
        group.addActor(this.f70569i);
        group.addActor(S(f10, f11));
        V(true);
    }

    @Override // r7.c
    public String N() {
        return f9.c.b("more_game");
    }

    @Override // r7.c
    public boolean P() {
        return true;
    }

    public final Group S(float f10, float f11) {
        Group group = new Group();
        this.f70571k = group;
        group.setSize(700.0f, 44.0f);
        this.f70571k.setPosition(f10 / 2.0f, f11 - 470.0f, 1);
        this.f70571k.setTouchable(Touchable.disabled);
        Image image = new Image(q7.d.i().u());
        image.setSize(700.0f, 44.0f);
        image.setColor(0.0f, 0.0f, 0.0f, 0.45f);
        this.f70571k.addActor(image);
        this.f70570j = new Group();
        Image image2 = new Image(q7.d.i().u());
        image2.setSize(700.0f, 44.0f);
        image2.setColor(0.36f, 0.79f, 0.3f, 1.0f);
        this.f70570j.addActor(image2);
        this.f70570j.setSize(700.0f, 44.0f);
        this.f70571k.addActor(this.f70570j);
        return this.f70571k;
    }

    public final Label.LabelStyle T() {
        return new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE);
    }

    public final void U(AssetPackController.State state) {
        String str;
        o7.a aVar = this.f70572l;
        if (aVar != null) {
            aVar.remove();
            this.f70572l = null;
        }
        boolean z10 = state == AssetPackController.State.WAITING_FOR_WIFI;
        if (z10) {
            str = "use_mobile_data";
        } else if (state == AssetPackController.State.FAILED) {
            str = "retry";
        } else if (state != AssetPackController.State.PENDING) {
            return;
        } else {
            str = "download";
        }
        o7.a aVarQ = Q("menu/atlas0/ui/btn/btn_green1.png", str, new a(z10));
        this.f70572l = aVarQ;
        aVarQ.setPosition(this.f70574n / 2.0f, 90.0f, 4);
        this.f70573m.addActor(this.f70572l);
    }

    public final void V(boolean z10) {
        AssetPackController.State state = this.f70566f.getState();
        int iV = this.f70566f.v();
        if (!z10 && state == this.f70575o && iV == this.f70576p) {
            return;
        }
        this.f70575o = state;
        this.f70576p = iV;
        if (state == AssetPackController.State.READY) {
            if (getStage() != null) {
                hide();
            }
            Runnable runnable = this.f70568h;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        boolean z11 = true;
        boolean z12 = state == AssetPackController.State.DOWNLOADING;
        Group group = this.f70571k;
        if (!z12 && state != AssetPackController.State.PENDING) {
            z11 = false;
        }
        group.setVisible(z11);
        this.f70570j.getChildren().get(0).setWidth((Math.max(0, Math.min(100, iV)) * 700.0f) / 100.0f);
        this.f70569i.setText(W(state, iV));
        U(state);
    }

    @Override // o7.b, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        super.act(f10);
        V(false);
    }
}
