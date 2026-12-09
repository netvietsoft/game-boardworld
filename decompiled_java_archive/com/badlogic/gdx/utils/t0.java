package com.badlogic.gdx.utils;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Files;
/* JADX INFO: loaded from: classes3.dex */
public class t0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f33740c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f33741d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<a> f33742a = new com.badlogic.gdx.utils.b<>(false, 8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f33743b;

    public static abstract class a implements Runnable {
        final Application app;
        long executeTimeMillis;
        long intervalMillis;
        int repeatCount;
        volatile t0 timer;

        public a() {
            Application application = d3.g.f64387a;
            this.app = application;
            if (application == null) {
                throw new IllegalStateException("Gdx.app not available.");
            }
        }

        public void cancel() {
            synchronized (t0.f33740c) {
                try {
                    t0.i().b(this);
                    t0 t0Var = this.timer;
                    if (t0Var != null) {
                        synchronized (t0Var) {
                            t0Var.f33742a.v(this, true);
                            reset();
                        }
                    } else {
                        reset();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public synchronized long getExecuteTimeMillis() {
            return this.executeTimeMillis;
        }

        public boolean isScheduled() {
            return this.timer != null;
        }

        public synchronized void reset() {
            this.executeTimeMillis = 0L;
            this.timer = null;
        }

        @Override // java.lang.Runnable
        public abstract void run();
    }

    public static class b implements Runnable, d3.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Application f33745b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public t0 f33747d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f33748e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<t0> f33746c = new com.badlogic.gdx.utils.b<>(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<a> f33749f = new com.badlogic.gdx.utils.b<>(2);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<a> f33750g = new com.badlogic.gdx.utils.b<>(2);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Runnable f33751h = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Files f33744a = d3.g.f64391e;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.c();
            }
        }

        public b() {
            Application application = d3.g.f64387a;
            this.f33745b = application;
            application.e(this);
            resume();
            Thread thread = new Thread(this, "Timer");
            thread.setDaemon(true);
            thread.start();
        }

        public void a(a aVar) {
            synchronized (this.f33749f) {
                try {
                    if (this.f33749f.isEmpty()) {
                        aVar.app.m(this.f33751h);
                    }
                    this.f33749f.a(aVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b(a aVar) {
            synchronized (this.f33749f) {
                try {
                    com.badlogic.gdx.utils.b<a> bVar = this.f33749f;
                    a[] aVarArr = bVar.f33588a;
                    for (int i10 = bVar.f33589b - 1; i10 >= 0; i10--) {
                        if (aVarArr[i10] == aVar) {
                            this.f33749f.t(i10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void c() {
            synchronized (this.f33749f) {
                this.f33750g.b(this.f33749f);
                this.f33749f.clear();
            }
            com.badlogic.gdx.utils.b<a> bVar = this.f33750g;
            a[] aVarArr = bVar.f33588a;
            int i10 = bVar.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                aVarArr[i11].run();
            }
            this.f33750g.clear();
        }

        @Override // d3.j
        public void dispose() {
            Object obj = t0.f33740c;
            synchronized (obj) {
                try {
                    synchronized (this.f33749f) {
                        this.f33749f.clear();
                    }
                    if (t0.f33741d == this) {
                        t0.f33741d = null;
                    }
                    this.f33746c.clear();
                    obj.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f33745b.i(this);
        }

        @Override // d3.j
        public void pause() {
            Object obj = t0.f33740c;
            synchronized (obj) {
                this.f33748e = System.nanoTime() / 1000000;
                obj.notifyAll();
            }
        }

        @Override // d3.j
        public void resume() {
            synchronized (t0.f33740c) {
                try {
                    long jNanoTime = (System.nanoTime() / 1000000) - this.f33748e;
                    int i10 = this.f33746c.f33589b;
                    for (int i11 = 0; i11 < i10; i11++) {
                        this.f33746c.get(i11).a(jNanoTime);
                    }
                    this.f33748e = 0L;
                    t0.f33740c.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                synchronized (t0.f33740c) {
                    try {
                        if (t0.f33741d != this || this.f33744a != d3.g.f64391e) {
                            break;
                        }
                        long j10 = 5000;
                        if (this.f33748e == 0) {
                            long jNanoTime = System.nanoTime() / 1000000;
                            int i10 = this.f33746c.f33589b;
                            int i11 = 0;
                            while (i11 < i10) {
                                try {
                                    long j11 = jNanoTime;
                                    long j12 = this.f33746c.get(i11).j(this, j11, j10);
                                    i11++;
                                    jNanoTime = j11;
                                    j10 = j12;
                                } catch (Throwable th) {
                                    throw new GdxRuntimeException("Task failed: " + this.f33746c.get(i11).getClass().getName(), th);
                                }
                            }
                        }
                        if (t0.f33741d == this && this.f33744a == d3.g.f64391e) {
                            if (j10 > 0) {
                                try {
                                    t0.f33740c.wait(j10);
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                        dispose();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            dispose();
        }
    }

    public t0() {
        h();
    }

    public static t0 b() {
        t0 t0Var;
        synchronized (f33740c) {
            try {
                b bVarI = i();
                if (bVarI.f33747d == null) {
                    bVarI.f33747d = new t0();
                }
                t0Var = bVarI.f33747d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t0Var;
    }

    public static a c(a aVar, float f10) {
        return b().e(aVar, f10);
    }

    public static a d(a aVar, float f10, float f11) {
        return b().f(aVar, f10, f11);
    }

    public static b i() {
        b bVar;
        synchronized (f33740c) {
            try {
                b bVar2 = f33741d;
                if (bVar2 == null || bVar2.f33744a != d3.g.f64391e) {
                    if (bVar2 != null) {
                        bVar2.dispose();
                    }
                    f33741d = new b();
                }
                bVar = f33741d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public synchronized void a(long j10) {
        int i10 = this.f33742a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = this.f33742a.get(i11);
            synchronized (aVar) {
                aVar.executeTimeMillis += j10;
            }
        }
    }

    public a e(a aVar, float f10) {
        return g(aVar, f10, 0.0f, 0);
    }

    public a f(a aVar, float f10, float f11) {
        return g(aVar, f10, f11, -1);
    }

    public a g(a aVar, float f10, float f11, int i10) {
        Object obj = f33740c;
        synchronized (obj) {
            synchronized (this) {
                synchronized (aVar) {
                    if (aVar.timer != null) {
                        throw new IllegalArgumentException("The same task may not be scheduled twice.");
                    }
                    aVar.timer = this;
                    long jNanoTime = System.nanoTime() / 1000000;
                    long j10 = ((long) (f10 * 1000.0f)) + jNanoTime;
                    long j11 = f33741d.f33748e;
                    if (j11 > 0) {
                        j10 -= jNanoTime - j11;
                    }
                    aVar.executeTimeMillis = j10;
                    aVar.intervalMillis = (long) (f11 * 1000.0f);
                    aVar.repeatCount = i10;
                    this.f33742a.a(aVar);
                }
            }
            obj.notifyAll();
        }
        return aVar;
    }

    public void h() {
        Object obj = f33740c;
        synchronized (obj) {
            try {
                com.badlogic.gdx.utils.b<t0> bVar = i().f33746c;
                if (bVar.f(this, true)) {
                    return;
                }
                bVar.a(this);
                if (this.f33743b > 0) {
                    a((System.nanoTime() / 1000000) - this.f33743b);
                    this.f33743b = 0L;
                }
                obj.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized long j(b bVar, long j10, long j11) {
        int i10 = this.f33742a.f33589b;
        int i11 = 0;
        while (i11 < i10) {
            a aVar = this.f33742a.get(i11);
            synchronized (aVar) {
                try {
                    long j12 = aVar.executeTimeMillis;
                    if (j12 > j10) {
                        j11 = Math.min(j11, j12 - j10);
                    } else {
                        if (aVar.repeatCount == 0) {
                            aVar.timer = null;
                            this.f33742a.t(i11);
                            i11--;
                            i10--;
                        } else {
                            long j13 = aVar.intervalMillis;
                            aVar.executeTimeMillis = j10 + j13;
                            j11 = Math.min(j11, j13);
                            int i12 = aVar.repeatCount;
                            if (i12 > 0) {
                                aVar.repeatCount = i12 - 1;
                            }
                        }
                        bVar.a(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i11++;
        }
        return j11;
    }
}
