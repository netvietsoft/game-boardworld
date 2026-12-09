package com.mygdx.screen.monopoly;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.ironsource.B1;

/* JADX INFO: loaded from: classes5.dex */
public class h extends k8.g {

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f61639a;

        public a(Runnable runnable) {
            this.f61639a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.K(this.f61639a);
            h.this.hide();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f61641a;

        public b(Runnable runnable) {
            this.f61641a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.K(this.f61641a);
            h.this.hide();
        }
    }

    public h(float f10, float f11, int i10, Runnable runnable, Runnable runnable2) {
        super(f10, f11, f9.c.b("for_sale"), 2.0f);
        c cVar = new c(i10);
        cVar.setPosition(105.0f, 143.0f);
        this.f68777a.addActor(cVar);
        Group groupC = k8.h.c(d.f61574b[i10].f61576b);
        groupC.setPosition(485.0f, 482.0f);
        this.f68777a.addActor(groupC);
        o7.a aVarB = k8.h.b("buy", "btn_green1", new a(runnable));
        aVarB.setPosition(481.0f, 303.0f);
        this.f68777a.addActor(aVarB);
        o7.a aVarB2 = k8.h.b(B1.f47443f, "btn_oran1", new b(runnable2));
        aVarB2.setPosition(480.0f, 155.0f);
        this.f68777a.addActor(aVarB2);
    }
}
