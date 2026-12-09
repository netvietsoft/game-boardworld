package com.badlogic.gdx.backends.android;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.graphics.Color;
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
import f3.y;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AndroidLiveWallpaperService f32853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f32854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f32855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f32856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f32857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f32858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f32859g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f32865m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32860h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Runnable> f32861i = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Runnable> f32862j = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n0<d3.j> f32863k = new n0<>(new com.badlogic.gdx.utils.e() { // from class: f3.z
        @Override // com.badlogic.gdx.utils.e
        public final Object get(int i10) {
            return com.badlogic.gdx.backends.android.a.s(i10);
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32864l = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile Color[] f32866n = null;

    public a(AndroidLiveWallpaperService androidLiveWallpaperService) {
        this.f32853a = androidLiveWallpaperService;
    }

    public static /* synthetic */ d3.j[] s(int i10) {
        return new d3.j[i10];
    }

    @Override // com.badlogic.gdx.Application
    public void a(String str, String str2, Throwable th) {
        if (this.f32864l >= 1) {
            t().a(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void b(String str, String str2) {
        if (this.f32864l >= 1) {
            t().b(str, str2);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void c(String str, String str2, Throwable th) {
        if (this.f32864l >= 2) {
            t().c(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void d() {
    }

    @Override // com.badlogic.gdx.Application
    public void e(d3.j jVar) {
        synchronized (this.f32863k) {
            this.f32863k.a(jVar);
        }
    }

    @Override // f3.b
    public y f() {
        return this.f32854b;
    }

    @Override // f3.b
    public com.badlogic.gdx.utils.b<Runnable> g() {
        return this.f32862j;
    }

    @Override // f3.b
    public Context getContext() {
        return this.f32853a;
    }

    @Override // f3.b
    public Handler getHandler() {
        throw new UnsupportedOperationException();
    }

    @Override // com.badlogic.gdx.Application
    public Application.ApplicationType getType() {
        return Application.ApplicationType.Android;
    }

    @Override // f3.b
    public WindowManager getWindowManager() {
        return this.f32853a.a();
    }

    @Override // f3.b
    public Window h() {
        throw new UnsupportedOperationException();
    }

    @Override // com.badlogic.gdx.Application
    public void i(d3.j jVar) {
        synchronized (this.f32863k) {
            this.f32863k.v(jVar, true);
        }
    }

    @Override // com.badlogic.gdx.Application
    public c j() {
        return this.f32859g;
    }

    @Override // f3.b
    public com.badlogic.gdx.utils.b<Runnable> k() {
        return this.f32861i;
    }

    @Override // com.badlogic.gdx.Application
    public k l(String str) {
        return new g0(this.f32853a.getSharedPreferences(str, 0));
    }

    @Override // com.badlogic.gdx.Application
    public void log(String str, String str2) {
        if (this.f32864l >= 2) {
            t().log(str, str2);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void m(Runnable runnable) {
        synchronized (this.f32861i) {
            this.f32861i.a(runnable);
        }
    }

    @Override // com.badlogic.gdx.Application
    public h n() {
        return this.f32858f;
    }

    @Override // com.badlogic.gdx.Application
    public Graphics o() {
        return null;
    }

    @Override // f3.b
    public void p(boolean z10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.badlogic.gdx.Application
    public void q(int i10) {
        this.f32864l = i10;
    }

    @Override // f3.b
    public n0<d3.j> r() {
        return this.f32863k;
    }

    @Override // f3.b
    public void startActivity(Intent intent) {
        this.f32853a.startActivity(intent);
    }

    public d t() {
        return this.f32865m;
    }

    public void u() {
        e eVar = this.f32855c;
        if (eVar != null) {
            eVar.dispose();
        }
    }

    public void v() {
        if (AndroidLiveWallpaperService.f32822l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaper - onPause()");
        }
        this.f32855c.pause();
        this.f32854b.onPause();
        if (AndroidLiveWallpaperService.f32822l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaper - onPause() done!");
        }
    }

    public void w() {
        g.f64387a = this;
        y yVar = this.f32854b;
        g.f64390d = yVar;
        g.f64389c = this.f32855c;
        g.f64391e = this.f32856d;
        g.f64388b = null;
        g.f64392f = this.f32857e;
        yVar.onResume();
        if (this.f32860h) {
            this.f32860h = false;
        } else {
            this.f32855c.resume();
            throw null;
        }
    }
}
