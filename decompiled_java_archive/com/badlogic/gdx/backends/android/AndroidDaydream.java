package com.badlogic.gdx.backends.android;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.service.dreams.DreamService;
import android.view.Window;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.backends.android.AndroidDaydream;
import com.badlogic.gdx.utils.h;
import com.badlogic.gdx.utils.n0;
import d3.c;
import d3.d;
import d3.g;
import d3.k;
import f3.b;
import f3.e;
import f3.f;
import f3.f0;
import f3.g0;
import f3.j;
import f3.q;
import f3.y;

/* JADX INFO: loaded from: classes.dex */
public class AndroidDaydream extends DreamService implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f32807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f32808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f32809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f32810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f32811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f32812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f32813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f32814h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f32815i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Runnable> f32816j = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Runnable> f32817k = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n0<d3.j> f32818l = new n0<>(new com.badlogic.gdx.utils.e() { // from class: f3.g
        @Override // com.badlogic.gdx.utils.e
        public final Object get(int i10) {
            return AndroidDaydream.s(i10);
        }
    });

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f32819m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f32820n;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidDaydream.this.finish();
        }
    }

    public static /* synthetic */ d3.j[] s(int i10) {
        return new d3.j[i10];
    }

    @Override // com.badlogic.gdx.Application
    public void a(String str, String str2, Throwable th) {
        if (this.f32819m >= 1) {
            t().a(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void b(String str, String str2) {
        if (this.f32819m >= 1) {
            t().b(str, str2);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void c(String str, String str2, Throwable th) {
        if (this.f32819m >= 2) {
            t().c(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void d() {
        this.f32814h.post(new a());
    }

    @Override // com.badlogic.gdx.Application
    public void e(d3.j jVar) {
        synchronized (this.f32818l) {
            this.f32818l.a(jVar);
        }
    }

    @Override // f3.b
    public y f() {
        return this.f32808b;
    }

    @Override // f3.b
    public com.badlogic.gdx.utils.b<Runnable> g() {
        return this.f32817k;
    }

    @Override // f3.b
    public Context getContext() {
        return this;
    }

    @Override // f3.b
    public Handler getHandler() {
        return this.f32814h;
    }

    @Override // com.badlogic.gdx.Application
    public Application.ApplicationType getType() {
        return Application.ApplicationType.Android;
    }

    @Override // f3.b
    public Window h() {
        return getWindow();
    }

    @Override // com.badlogic.gdx.Application
    public void i(d3.j jVar) {
        synchronized (this.f32818l) {
            this.f32818l.v(jVar, true);
        }
    }

    @Override // com.badlogic.gdx.Application
    public c j() {
        return this.f32813g;
    }

    @Override // f3.b
    public com.badlogic.gdx.utils.b<Runnable> k() {
        return this.f32816j;
    }

    @Override // com.badlogic.gdx.Application
    public k l(String str) {
        return new g0(getSharedPreferences(str, 0));
    }

    @Override // com.badlogic.gdx.Application
    public void log(String str, String str2) {
        if (this.f32819m >= 2) {
            t().log(str, str2);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void m(Runnable runnable) {
        synchronized (this.f32816j) {
            this.f32816j.a(runnable);
            g.f64388b.g();
        }
    }

    @Override // com.badlogic.gdx.Application
    public h n() {
        return this.f32812f;
    }

    @Override // com.badlogic.gdx.Application
    public Graphics o() {
        return this.f32807a;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f32808b.a(configuration.hardKeyboardHidden == 1);
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.service.dreams.DreamService
    public void onDreamingStarted() {
        g.f64387a = this;
        g.f64390d = f();
        g.f64389c = u();
        g.f64391e = v();
        g.f64388b = o();
        g.f64392f = w();
        this.f32808b.f();
        q qVar = this.f32807a;
        if (qVar != null) {
            qVar.t();
        }
        if (this.f32815i) {
            this.f32815i = false;
        } else {
            this.f32807a.w();
        }
        super.onDreamingStarted();
    }

    @Override // android.service.dreams.DreamService
    public void onDreamingStopped() {
        boolean zI = this.f32807a.i();
        this.f32807a.x(true);
        this.f32807a.u();
        this.f32808b.l();
        this.f32807a.k();
        this.f32807a.m();
        this.f32807a.x(zI);
        this.f32807a.s();
        super.onDreamingStopped();
    }

    @Override // f3.b
    public void p(boolean z10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.badlogic.gdx.Application
    public void q(int i10) {
        this.f32819m = i10;
    }

    @Override // f3.b
    public n0<d3.j> r() {
        return this.f32818l;
    }

    public d t() {
        return this.f32820n;
    }

    public d3.e u() {
        return this.f32809c;
    }

    public Files v() {
        return this.f32810d;
    }

    public Net w() {
        return this.f32811e;
    }
}
