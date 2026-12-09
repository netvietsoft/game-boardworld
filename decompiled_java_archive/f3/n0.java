package f3;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class n0 extends d3.b implements y, g3.b {
    public final Application A;
    public final Context B;
    public final i0 C;
    public final x D;
    public boolean G;
    public d3.i N;
    public final f3.c O;
    public final Input.Orientation P;
    public h R;
    public SensorEventListener S;
    public SensorEventListener T;
    public SensorEventListener U;
    public SensorEventListener V;
    public final d0 X;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f65054s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SensorManager f65056u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Handler f65061z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.badlogic.gdx.utils.f0<g> f65041f = new a(16, 1000);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.badlogic.gdx.utils.f0<j> f65042g = new b(16, 1000);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<View.OnKeyListener> f65043h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<g> f65044i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<j> f65045j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f65046k = new int[20];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f65047l = new int[20];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f65048m = new int[20];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f65049n = new int[20];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean[] f65050o = new boolean[20];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f65051p = new int[20];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f65052q = new int[20];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float[] f65053r = new float[20];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean[] f65055t = new boolean[20];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f65057v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float[] f65058w = new float[3];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f65059x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float[] f65060y = new float[3];
    public boolean E = false;
    public boolean F = false;
    public final float[] H = new float[3];
    public final float[] I = new float[3];
    public float J = 0.0f;
    public float K = 0.0f;
    public float L = 0.0f;
    public boolean M = false;
    public long Q = 0;
    public final ArrayList<View.OnGenericMotionListener> W = new ArrayList<>();
    public boolean Y = true;
    public boolean Z = false;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public RelativeLayout f65037a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f65038b0 = false;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final float[] f65039c0 = new float[9];

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final float[] f65040d0 = new float[3];

    public class a extends com.badlogic.gdx.utils.f0<g> {
        public a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // com.badlogic.gdx.utils.f0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g newObject() {
            return new g();
        }
    }

    public class b extends com.badlogic.gdx.utils.f0<j> {
        public b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // com.badlogic.gdx.utils.f0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j newObject() {
            return new j();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f65064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Input.OnscreenKeyboardType f65065b;

        public c(boolean z10, Input.OnscreenKeyboardType onscreenKeyboardType) {
            this.f65064a = z10;
            this.f65065b = onscreenKeyboardType;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMethodManager inputMethodManager = (InputMethodManager) n0.this.B.getSystemService("input_method");
            if (!this.f65064a) {
                inputMethodManager.hideSoftInputFromWindow(((q) n0.this.A.o()).p().getWindowToken(), 0);
                return;
            }
            View viewP = ((q) n0.this.A.o()).p();
            Input.OnscreenKeyboardType onscreenKeyboardType = this.f65065b;
            if (onscreenKeyboardType == null) {
                onscreenKeyboardType = Input.OnscreenKeyboardType.Default;
            }
            GLSurfaceView20 gLSurfaceView20 = (GLSurfaceView20) viewP;
            if (gLSurfaceView20.f32870b != onscreenKeyboardType) {
                gLSurfaceView20.f32870b = onscreenKeyboardType;
                inputMethodManager.restartInput(viewP);
            }
            viewP.setFocusable(true);
            viewP.setFocusableInTouchMode(true);
            inputMethodManager.showSoftInput(((q) n0.this.A.o()).p(), 0);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f65068a;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f65070a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f65071b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ View f65072c;

            public a(String str, int i10, View view) {
                this.f65070a = str;
                this.f65071b = i10;
                this.f65072c = view;
                n0.w(n0.this);
            }

            @Override // java.lang.Runnable
            public void run() {
                throw null;
            }
        }

        public e(boolean z10) {
            this.f65068a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!n0.this.D()) {
                n0.this.f65038b0 = false;
                return;
            }
            View viewP = ((q) n0.this.A.o()).p();
            viewP.requestFocus();
            AutoCompleteTextView autoCompleteTextViewZ = n0.this.z();
            d3.g.f64387a.m(new a(autoCompleteTextViewZ.getText().toString(), autoCompleteTextViewZ.getSelectionStart(), viewP));
            if (n0.this.f65037a0.getChildCount() > 1) {
                n0.this.f65037a0.removeViews(1, n0.this.f65037a0.getChildCount() - 1);
            }
            n0.this.f65037a0.setVisibility(4);
            n0.this.f65038b0 = false;
        }
    }

    public static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65074a;

        static {
            int[] iArr = new int[Input.OnscreenKeyboardType.values().length];
            f65074a = iArr;
            try {
                iArr[Input.OnscreenKeyboardType.NumberPad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65074a[Input.OnscreenKeyboardType.PhonePad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65074a[Input.OnscreenKeyboardType.Email.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65074a[Input.OnscreenKeyboardType.Password.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65074a[Input.OnscreenKeyboardType.URI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f65075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f65076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f65077c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public char f65078d;
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f65084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f65085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f65086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f65087d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f65088e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f65089f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f65090g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f65091h;
    }

    public n0(Application application, Context context, Object obj, f3.c cVar) {
        int i10 = 0;
        a aVar = null;
        if (obj instanceof View) {
            View view = (View) obj;
            view.setOnKeyListener(this);
            view.setOnTouchListener(this);
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            view.setOnGenericMotionListener(this);
        }
        this.O = cVar;
        this.X = new d0();
        while (true) {
            int[] iArr = this.f65052q;
            if (i10 >= iArr.length) {
                break;
            }
            iArr[i10] = -1;
            i10++;
        }
        this.f65061z = new Handler();
        this.A = application;
        this.B = context;
        i0 i0Var = new i0();
        this.C = i0Var;
        this.f65054s = i0Var.c(context);
        this.D = new x(context);
        if (Build.VERSION.SDK_INT >= 33 && (context instanceof Activity)) {
            this.R = new h(this, aVar);
        }
        int iB = B();
        Graphics.b bVarH = application.o().h();
        if (((iB == 0 || iB == 180) && bVarH.f32780a >= bVarH.f32781b) || ((iB == 90 || iB == 270) && bVarH.f32780a <= bVarH.f32781b)) {
            this.P = Input.Orientation.Landscape;
        } else {
            this.P = Input.Orientation.Portrait;
        }
        n(255, true);
    }

    public static /* synthetic */ k3.b w(n0 n0Var) {
        n0Var.getClass();
        return null;
    }

    public static int y(Input.OnscreenKeyboardType onscreenKeyboardType, boolean z10) {
        int i10 = f.f65074a[onscreenKeyboardType.ordinal()];
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 3;
        }
        if (i10 == 3) {
            return 33;
        }
        if (i10 == 4) {
            return 129;
        }
        if (i10 != 5) {
            return z10 ? 524433 : 1;
        }
        return 17;
    }

    public int A() {
        int length = this.f65052q.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f65052q[i10] == -1) {
                return i10;
            }
        }
        this.f65053r = G(this.f65053r);
        this.f65052q = H(this.f65052q);
        this.f65046k = H(this.f65046k);
        this.f65047l = H(this.f65047l);
        this.f65048m = H(this.f65048m);
        this.f65049n = H(this.f65049n);
        this.f65050o = I(this.f65050o);
        this.f65051p = H(this.f65051p);
        return length;
    }

    public int B() {
        Context context = this.B;
        int rotation = context instanceof Activity ? ((Activity) context).getWindowManager().getDefaultDisplay().getRotation() : ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    public final int C() {
        AndroidApplication androidApplication = (AndroidApplication) this.A;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        androidApplication.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = displayMetrics.heightPixels;
        androidApplication.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        if (i11 > i10) {
            return i11 - i10;
        }
        return 0;
    }

    public final boolean D() {
        RelativeLayout relativeLayout = this.f65037a0;
        return relativeLayout != null && relativeLayout.getVisibility() == 0;
    }

    public int E(int i10) {
        int length = this.f65052q.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (this.f65052q[i11] == i10) {
                return i11;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i12 = 0; i12 < length; i12++) {
            sb.append(i12);
            sb.append(":");
            sb.append(this.f65052q[i12]);
            sb.append(" ");
        }
        d3.g.f64387a.log("AndroidInput", "Pointer ID lookup failed: " + i10 + ", " + sb.toString());
        return -1;
    }

    public void F() {
        if (this.O.f64991i) {
            SensorManager sensorManager = (SensorManager) this.B.getSystemService("sensor");
            this.f65056u = sensorManager;
            if (sensorManager.getSensorList(1).isEmpty()) {
                this.f65057v = false;
            } else {
                Sensor sensor = this.f65056u.getSensorList(1).get(0);
                i iVar = new i();
                this.S = iVar;
                this.f65057v = this.f65056u.registerListener(iVar, sensor, this.O.f64995m);
            }
        } else {
            this.f65057v = false;
        }
        if (this.O.f64992j) {
            SensorManager sensorManager2 = (SensorManager) this.B.getSystemService("sensor");
            this.f65056u = sensorManager2;
            if (sensorManager2.getSensorList(4).isEmpty()) {
                this.f65059x = false;
            } else {
                Sensor sensor2 = this.f65056u.getSensorList(4).get(0);
                i iVar2 = new i();
                this.T = iVar2;
                this.f65059x = this.f65056u.registerListener(iVar2, sensor2, this.O.f64995m);
            }
        } else {
            this.f65059x = false;
        }
        this.F = false;
        if (this.O.f64994l) {
            if (this.f65056u == null) {
                this.f65056u = (SensorManager) this.B.getSystemService("sensor");
            }
            List<Sensor> sensorList = this.f65056u.getSensorList(11);
            if (!sensorList.isEmpty()) {
                this.V = new i();
                for (Sensor sensor3 : sensorList) {
                    if (sensor3.getVendor().equals("Google Inc.") && sensor3.getVersion() == 3) {
                        this.F = this.f65056u.registerListener(this.V, sensor3, this.O.f64995m);
                        break;
                    }
                }
                if (!this.F) {
                    this.F = this.f65056u.registerListener(this.V, sensorList.get(0), this.O.f64995m);
                }
            }
        }
        if (!this.O.f64993k || this.F) {
            this.E = false;
        } else {
            if (this.f65056u == null) {
                this.f65056u = (SensorManager) this.B.getSystemService("sensor");
            }
            Sensor defaultSensor = this.f65056u.getDefaultSensor(2);
            if (defaultSensor != null) {
                boolean z10 = this.f65057v;
                this.E = z10;
                if (z10) {
                    i iVar3 = new i();
                    this.U = iVar3;
                    this.E = this.f65056u.registerListener(iVar3, defaultSensor, this.O.f64995m);
                }
            } else {
                this.E = false;
            }
        }
        d3.g.f64387a.log("AndroidInput", "sensor listener setup");
    }

    public final float[] G(float[] fArr) {
        float[] fArr2 = new float[fArr.length + 2];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        return fArr2;
    }

    public final int[] H(int[] iArr) {
        int[] iArr2 = new int[iArr.length + 2];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public final boolean[] I(boolean[] zArr) {
        boolean[] zArr2 = new boolean[zArr.length + 2];
        System.arraycopy(zArr, 0, zArr2, 0, zArr.length);
        return zArr2;
    }

    public void J(boolean z10, Input.OnscreenKeyboardType onscreenKeyboardType) {
        if (D()) {
            throw new GdxRuntimeException("Can't open keyboard if already open");
        }
        this.Z = z10;
        this.f65061z.post(new c(z10, onscreenKeyboardType));
    }

    public void K() {
        SensorManager sensorManager = this.f65056u;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.S;
            if (sensorEventListener != null) {
                sensorManager.unregisterListener(sensorEventListener);
                this.S = null;
            }
            SensorEventListener sensorEventListener2 = this.T;
            if (sensorEventListener2 != null) {
                this.f65056u.unregisterListener(sensorEventListener2);
                this.T = null;
            }
            SensorEventListener sensorEventListener3 = this.V;
            if (sensorEventListener3 != null) {
                this.f65056u.unregisterListener(sensorEventListener3);
                this.V = null;
            }
            SensorEventListener sensorEventListener4 = this.U;
            if (sensorEventListener4 != null) {
                this.f65056u.unregisterListener(sensorEventListener4);
                this.U = null;
            }
            this.f65056u = null;
        }
        d3.g.f64387a.log("AndroidInput", "sensor listener tear down");
    }

    @Override // f3.y
    public void a(boolean z10) {
        this.G = z10;
    }

    @Override // com.badlogic.gdx.Input
    public long c() {
        return this.Q;
    }

    @Override // com.badlogic.gdx.Input
    public boolean d() {
        synchronized (this) {
            try {
                if (this.f65054s) {
                    for (int i10 = 0; i10 < 20; i10++) {
                        if (this.f65050o[i10]) {
                            return true;
                        }
                    }
                }
                return this.f65050o[0];
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g3.b
    public void e(int i10, int i11, int i12, int i13) {
        g3.c cVarD = ((AndroidApplication) this.A).D();
        boolean z10 = cVarD instanceof g3.d;
        if (this.O.f65001s && z10) {
            i10 += C();
        }
        if (D()) {
            if (i10 != 0) {
                this.f65037a0.setX(0.0f);
                this.f65037a0.setScaleX(1.0f);
                this.f65037a0.setY(0.0f);
                if ((((Activity) this.B).getWindow().getAttributes().softInputMode & PsExtractor.VIDEO_STREAM_MASK) != 48) {
                    i10 = 0;
                }
                this.f65037a0.animate().y(-i10).scaleX(((d3.g.f64388b.getWidth() - i12) - i11) / d3.g.f64388b.getWidth()).x((i11 - i12) / 2.0f).setDuration(100L).setListener(new d());
                return;
            }
            if (!z10 && (cVarD.a() != 0 || cVarD.b() != 0)) {
                x(false);
            }
            if (z10 && z().isPopupShowing()) {
                return;
            }
            this.f65037a0.setY(0.0f);
        }
    }

    @Override // f3.y
    public void f() {
        F();
    }

    @Override // com.badlogic.gdx.Input
    public int g() {
        int i10;
        synchronized (this) {
            i10 = this.f65046k[0];
        }
        return i10;
    }

    @Override // f3.y
    public void h() {
        synchronized (this) {
            try {
                if (this.M) {
                    this.M = false;
                    Arrays.fill(this.f65055t, false);
                }
                if (this.f64385e) {
                    this.f64385e = false;
                    Arrays.fill(this.f64382b, false);
                }
                d3.i iVar = this.N;
                if (iVar != null) {
                    int size = this.f65044i.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        g gVar = this.f65044i.get(i10);
                        this.Q = gVar.f65075a;
                        int i11 = gVar.f65076b;
                        if (i11 == 0) {
                            iVar.keyDown(gVar.f65077c);
                            this.f64385e = true;
                            this.f64382b[gVar.f65077c] = true;
                        } else if (i11 == 1) {
                            iVar.keyUp(gVar.f65077c);
                        } else if (i11 == 2) {
                            iVar.keyTyped(gVar.f65078d);
                        }
                        this.f65041f.free(gVar);
                    }
                    int size2 = this.f65045j.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        j jVar = this.f65045j.get(i12);
                        this.Q = jVar.f65084a;
                        int i13 = jVar.f65085b;
                        if (i13 == 0) {
                            iVar.touchDown(jVar.f65086c, jVar.f65087d, jVar.f65091h, jVar.f65090g);
                            this.M = true;
                            this.f65055t[jVar.f65090g] = true;
                        } else if (i13 == 1) {
                            iVar.touchUp(jVar.f65086c, jVar.f65087d, jVar.f65091h, jVar.f65090g);
                        } else if (i13 == 2) {
                            iVar.touchDragged(jVar.f65086c, jVar.f65087d, jVar.f65091h);
                        } else if (i13 == 3) {
                            iVar.scrolled(jVar.f65088e, jVar.f65089f);
                        } else if (i13 == 4) {
                            iVar.mouseMoved(jVar.f65086c, jVar.f65087d);
                        } else if (i13 == 5) {
                            iVar.touchCancelled(jVar.f65086c, jVar.f65087d, jVar.f65091h, jVar.f65090g);
                        }
                        this.f65042g.free(jVar);
                    }
                } else {
                    int size3 = this.f65045j.size();
                    for (int i14 = 0; i14 < size3; i14++) {
                        j jVar2 = this.f65045j.get(i14);
                        if (jVar2.f65085b == 0) {
                            this.M = true;
                        }
                        this.f65042g.free(jVar2);
                    }
                    int size4 = this.f65044i.size();
                    for (int i15 = 0; i15 < size4; i15++) {
                        this.f65041f.free(this.f65044i.get(i15));
                    }
                }
                if (this.f65045j.isEmpty()) {
                    int i16 = 0;
                    while (true) {
                        int[] iArr = this.f65048m;
                        if (i16 >= iArr.length) {
                            break;
                        }
                        iArr[0] = 0;
                        this.f65049n[0] = 0;
                        i16++;
                    }
                }
                this.f65044i.clear();
                this.f65045j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.badlogic.gdx.Input
    public int i() {
        int i10;
        synchronized (this) {
            i10 = this.f65047l[0];
        }
        return i10;
    }

    @Override // com.badlogic.gdx.Input
    public void j(d3.i iVar) {
        synchronized (this) {
            this.N = iVar;
        }
    }

    @Override // com.badlogic.gdx.Input
    public boolean k(int i10) {
        synchronized (this) {
            try {
                boolean z10 = true;
                if (this.f65054s) {
                    for (int i11 = 0; i11 < 20; i11++) {
                        if (this.f65050o[i11] && this.f65051p[i11] == i10) {
                            return true;
                        }
                    }
                }
                if (!this.f65050o[0] || this.f65051p[0] != i10) {
                    z10 = false;
                }
                return z10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f3.y
    public void l() {
        K();
    }

    @Override // com.badlogic.gdx.Input
    public boolean m(int i10) {
        boolean z10;
        synchronized (this) {
            z10 = this.f65050o[i10];
        }
        return z10;
    }

    @Override // d3.b, com.badlogic.gdx.Input
    public void n(int i10, boolean z10) {
        h hVar;
        super.n(i10, z10);
        if (i10 != 4 || (hVar = this.R) == null) {
            return;
        }
        if (z10) {
            hVar.c();
        } else {
            hVar.d();
        }
    }

    @Override // com.badlogic.gdx.Input
    public void o(int i10) {
        this.D.a(i10);
    }

    @Override // android.view.View.OnGenericMotionListener
    public boolean onGenericMotion(View view, MotionEvent motionEvent) {
        if (this.X.a(motionEvent, this)) {
            return true;
        }
        int size = this.W.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.W.get(i10).onGenericMotion(view, motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        int size = this.f65043h.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f65043h.get(i11).onKey(view, i10, keyEvent)) {
                return true;
            }
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() > 0) {
            return r(i10);
        }
        synchronized (this) {
            try {
                if (keyEvent.getKeyCode() == 0 && keyEvent.getAction() == 2) {
                    String characters = keyEvent.getCharacters();
                    for (int i12 = 0; i12 < characters.length(); i12++) {
                        g gVarObtain = this.f65041f.obtain();
                        gVarObtain.f65075a = System.nanoTime();
                        gVarObtain.f65077c = 0;
                        gVarObtain.f65078d = characters.charAt(i12);
                        gVarObtain.f65076b = 2;
                        this.f65044i.add(gVarObtain);
                    }
                    return false;
                }
                char unicodeChar = (char) keyEvent.getUnicodeChar();
                if (i10 == 67) {
                    unicodeChar = '\b';
                }
                if (keyEvent.getKeyCode() >= 0 && keyEvent.getKeyCode() <= 255) {
                    int action = keyEvent.getAction();
                    if (action == 0) {
                        g gVarObtain2 = this.f65041f.obtain();
                        gVarObtain2.f65075a = System.nanoTime();
                        gVarObtain2.f65078d = (char) 0;
                        gVarObtain2.f65077c = keyEvent.getKeyCode();
                        gVarObtain2.f65076b = 0;
                        if (i10 == 4 && keyEvent.isAltPressed()) {
                            gVarObtain2.f65077c = 255;
                            i10 = 255;
                        }
                        this.f65044i.add(gVarObtain2);
                        boolean[] zArr = this.f64381a;
                        int i13 = gVarObtain2.f65077c;
                        if (!zArr[i13]) {
                            this.f64384d++;
                            zArr[i13] = true;
                        }
                    } else if (action == 1) {
                        long jNanoTime = System.nanoTime();
                        g gVarObtain3 = this.f65041f.obtain();
                        gVarObtain3.f65075a = jNanoTime;
                        gVarObtain3.f65078d = (char) 0;
                        gVarObtain3.f65077c = keyEvent.getKeyCode();
                        gVarObtain3.f65076b = 1;
                        if (i10 == 4 && keyEvent.isAltPressed()) {
                            gVarObtain3.f65077c = 255;
                            i10 = 255;
                        }
                        this.f65044i.add(gVarObtain3);
                        g gVarObtain4 = this.f65041f.obtain();
                        gVarObtain4.f65075a = jNanoTime;
                        gVarObtain4.f65078d = unicodeChar;
                        gVarObtain4.f65077c = 0;
                        gVarObtain4.f65076b = 2;
                        this.f65044i.add(gVarObtain4);
                        if (i10 == 255) {
                            boolean[] zArr2 = this.f64381a;
                            if (zArr2[255]) {
                                this.f64384d--;
                                zArr2[255] = false;
                            }
                        } else if (this.f64381a[keyEvent.getKeyCode()]) {
                            this.f64384d--;
                            this.f64381a[keyEvent.getKeyCode()] = false;
                        }
                    }
                    this.A.o().g();
                    return r(i10);
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f3.y
    public void onPause() {
        K();
    }

    @Override // f3.y
    public void onResume() {
        F();
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) throws Throwable {
        if (this.Y && view != null) {
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            this.Y = false;
        }
        this.C.a(motionEvent, this);
        return true;
    }

    @Override // com.badlogic.gdx.Input
    public void q(boolean z10) {
        J(z10, Input.OnscreenKeyboardType.Default);
    }

    public void x(boolean z10) {
        if (!this.f65038b0 && D()) {
            this.f65038b0 = true;
            this.f65061z.post(new e(z10));
        }
    }

    public final AutoCompleteTextView z() {
        return (AutoCompleteTextView) this.f65037a0.getChildAt(0);
    }

    @TargetApi(33)
    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OnBackInvokedDispatcher f65079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final OnBackInvokedCallback f65080b;

        public class a implements OnBackInvokedCallback {
            public a() {
            }

            public void onBackInvoked() {
                if (n0.this.N != null) {
                    n0.this.N.keyDown(4);
                }
            }
        }

        public h() {
            this.f65079a = ((Activity) n0.this.B).getOnBackInvokedDispatcher();
            this.f65080b = new a();
        }

        public final void c() {
            this.f65079a.registerOnBackInvokedCallback(0, this.f65080b);
        }

        public final void d() {
            this.f65079a.unregisterOnBackInvokedCallback(this.f65080b);
        }

        public /* synthetic */ h(n0 n0Var, a aVar) {
            this();
        }
    }

    public class d implements Animator.AnimatorListener {
        public d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (n0.this.z().isPopupShowing()) {
                n0.this.z().showDropDown();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class i implements SensorEventListener {
        public i() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                n0 n0Var = n0.this;
                if (n0Var.P == Input.Orientation.Portrait) {
                    float[] fArr = sensorEvent.values;
                    float[] fArr2 = n0Var.f65058w;
                    System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                } else {
                    float[] fArr3 = n0Var.f65058w;
                    float[] fArr4 = sensorEvent.values;
                    fArr3[0] = fArr4[1];
                    fArr3[1] = -fArr4[0];
                    fArr3[2] = fArr4[2];
                }
            }
            if (sensorEvent.sensor.getType() == 2) {
                float[] fArr5 = sensorEvent.values;
                float[] fArr6 = n0.this.H;
                System.arraycopy(fArr5, 0, fArr6, 0, fArr6.length);
            }
            if (sensorEvent.sensor.getType() == 4) {
                n0 n0Var2 = n0.this;
                if (n0Var2.P == Input.Orientation.Portrait) {
                    float[] fArr7 = sensorEvent.values;
                    float[] fArr8 = n0Var2.f65060y;
                    System.arraycopy(fArr7, 0, fArr8, 0, fArr8.length);
                } else {
                    float[] fArr9 = n0Var2.f65060y;
                    float[] fArr10 = sensorEvent.values;
                    fArr9[0] = fArr10[1];
                    fArr9[1] = -fArr10[0];
                    fArr9[2] = fArr10[2];
                }
            }
            if (sensorEvent.sensor.getType() == 11) {
                n0 n0Var3 = n0.this;
                if (n0Var3.P == Input.Orientation.Portrait) {
                    float[] fArr11 = sensorEvent.values;
                    float[] fArr12 = n0Var3.I;
                    System.arraycopy(fArr11, 0, fArr12, 0, fArr12.length);
                } else {
                    float[] fArr13 = n0Var3.I;
                    float[] fArr14 = sensorEvent.values;
                    fArr13[0] = fArr14[1];
                    fArr13[1] = -fArr14[0];
                    fArr13[2] = fArr14[2];
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
        }
    }
}
