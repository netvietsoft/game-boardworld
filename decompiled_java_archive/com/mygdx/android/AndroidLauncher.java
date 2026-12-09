package com.mygdx.android;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.badlogic.gdx.backends.android.AndroidApplication;
import p7.b;
import p7.c;
import p7.d;
import p7.e;
import p7.f;
import p7.g;

/* JADX INFO: loaded from: classes5.dex */
public class AndroidLauncher extends AndroidApplication {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p7.a f60714u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f60715v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public f f60716w;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidLauncher.this.f60714u.b0();
            AndroidLauncher.this.f60716w.h();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g.b();
        f3.c cVar = new f3.c();
        cVar.f65001s = true;
        cVar.f64988f = 8;
        b bVar = new b(this);
        this.f60714u = new p7.a(this, bVar);
        d dVar = new d(this);
        dVar.B(this.f60714u);
        e eVar = new e(this, this.f60714u);
        this.f60715v = new c(this, bVar);
        this.f60716w = new f(this, this.f60714u);
        View viewH = H(new com.mygdx.b(this.f60714u, dVar, bVar, eVar, new n7.f(), this.f60715v, false, "1.65"), cVar);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.addView(viewH, new RelativeLayout.LayoutParams(-1, -1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        relativeLayout.addView(this.f60714u.Z(), layoutParams);
        setContentView(relativeLayout);
        viewH.post(new a());
    }

    @Override // com.badlogic.gdx.backends.android.AndroidApplication, android.app.Activity
    public void onDestroy() {
        c cVar = this.f60715v;
        if (cVar != null) {
            cVar.b();
        }
        p7.a aVar = this.f60714u;
        if (aVar != null) {
            aVar.j0();
        }
        f fVar = this.f60716w;
        if (fVar != null) {
            fVar.i();
        }
        super.onDestroy();
    }

    @Override // com.badlogic.gdx.backends.android.AndroidApplication, android.app.Activity
    public void onPause() {
        p7.a aVar = this.f60714u;
        if (aVar != null) {
            aVar.l0();
        }
        super.onPause();
    }

    @Override // com.badlogic.gdx.backends.android.AndroidApplication, android.app.Activity
    public void onResume() {
        super.onResume();
        f fVar = this.f60716w;
        if (fVar != null) {
            fVar.j();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        p7.a aVar = this.f60714u;
        if (aVar != null) {
            aVar.m0();
        }
    }
}
