package g3;

import android.R;
import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public class d extends PopupWindow implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f65333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f65334f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f65335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f65336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f65337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Activity f65338d;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (d.this.f65336b != null) {
                d.this.g();
            }
        }
    }

    public d(Activity activity) {
        super(activity);
        this.f65338d = activity;
        LinearLayout linearLayout = new LinearLayout(((LayoutInflater) activity.getSystemService("layout_inflater")).getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f65336b = linearLayout;
        setContentView(linearLayout);
        setSoftInputMode(21);
        setInputMethodMode(1);
        setWidth(0);
        setHeight(-1);
        this.f65336b.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @Override // g3.c
    public int a() {
        return f65333e;
    }

    @Override // g3.c
    public int b() {
        return f65334f;
    }

    @Override // g3.c
    public void c(b bVar) {
        this.f65335a = bVar;
    }

    @Override // g3.c
    public void close() {
        this.f65335a = null;
        dismiss();
    }

    public final int f() {
        return this.f65338d.getResources().getConfiguration().orientation;
    }

    public final void g() {
        Point point = new Point();
        this.f65338d.getWindowManager().getDefaultDisplay().getSize(point);
        Rect rect = new Rect();
        this.f65336b.getWindowVisibleDisplayFrame(rect);
        int iF = f();
        int i10 = point.y - rect.bottom;
        int i11 = rect.left;
        int iAbs = Math.abs((point.x - rect.right) + i11);
        if (i10 == 0) {
            h(0, i11, iAbs, iF);
        } else if (iF == 1) {
            f65334f = i10;
            h(i10, i11, iAbs, iF);
        } else {
            f65333e = i10;
            h(i10, i11, iAbs, iF);
        }
    }

    public final void h(int i10, int i11, int i12, int i13) {
        b bVar = this.f65335a;
        if (bVar != null) {
            bVar.e(i10, i11, i12, i13);
        }
    }

    @Override // g3.c
    public void start() {
        this.f65337c = this.f65338d.findViewById(R.id.content);
        if (isShowing() || this.f65337c.getWindowToken() == null) {
            return;
        }
        setBackgroundDrawable(new ColorDrawable(0));
        showAtLocation(this.f65337c, 0, 0, 0);
    }
}
