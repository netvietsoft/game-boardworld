package com.mygdx.screen.monopoly;

import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;

/* JADX INFO: loaded from: classes5.dex */
public class b extends e {

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f61582a.D1();
        }
    }

    /* JADX INFO: renamed from: com.mygdx.screen.monopoly.b$b, reason: collision with other inner class name */
    public class RunnableC1479b implements Runnable {

        /* JADX INFO: renamed from: com.mygdx.screen.monopoly.b$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.P();
                b.this.f61582a.x1();
            }
        }

        public RunnableC1479b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f61585d.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new a())));
        }
    }

    public b(MonopolyScreen monopolyScreen, int i10, k8.f fVar, Image image, float f10, float f11) {
        super(monopolyScreen, i10, fVar, image, f10, f11);
        this.f61596o = true;
    }

    @Override // com.mygdx.screen.monopoly.e
    public void G() {
        this.f61585d.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new a())));
    }

    @Override // com.mygdx.screen.monopoly.e
    public void I(f fVar) {
        int i10 = this.f61589h;
        int i11 = fVar.f61616b.f61576b;
        if (i10 >= i11) {
            this.f61582a.J1(this.f61583b, fVar, i11);
        } else {
            this.f61582a.I1(fVar);
        }
    }

    @Override // com.mygdx.screen.monopoly.e
    public void M() {
        this.f61584c.H(true);
        this.f61582a.E1(false);
        this.f61582a.F1(this);
        if (this.f61589h < 0) {
            O();
        } else if (this.f61594m) {
            Q();
        } else {
            G();
        }
    }

    public final void O() {
        if (q() < 0) {
            n();
            return;
        }
        R(0);
        if (this.f61589h < 0) {
            n();
        } else {
            G();
        }
    }

    public final void P() {
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<f> bVar = this.f61593l;
            if (i10 >= bVar.f33589b) {
                return;
            }
            f fVar = bVar.get(i10);
            if (this.f61582a.g1(fVar, this) && this.f61589h > fVar.f61616b.f61577c) {
                this.f61582a.l1(fVar);
            }
            int i11 = (int) (fVar.f61616b.f61578d * 1.1f);
            if (fVar.f61620f && this.f61589h > i11) {
                this.f61582a.n1(fVar);
            }
            i10++;
        }
    }

    public final void Q() {
        int i10 = this.f61592k;
        if (i10 > 0) {
            this.f61592k = i10 - 1;
            this.f61594m = false;
            G();
        } else {
            if (this.f61590i < 2) {
                G();
                return;
            }
            this.f61594m = false;
            f(-50);
            G();
        }
    }

    public final void R(int i10) {
        S(i10);
        if (this.f61589h >= i10) {
            return;
        }
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<f> bVar = this.f61593l;
            if (i11 >= bVar.f33589b) {
                return;
            }
            f fVar = bVar.get(i11);
            if (fVar.f61619e == 0 && !fVar.f61620f) {
                this.f61582a.m1(fVar);
                if (this.f61589h >= i10) {
                    return;
                }
            }
            i11++;
        }
    }

    public final void S(int i10) {
        int i11 = 0;
        boolean z10 = false;
        while (true) {
            com.badlogic.gdx.utils.b<f> bVar = this.f61593l;
            if (i11 >= bVar.f33589b) {
                if (z10) {
                    S(i10);
                    return;
                }
                return;
            } else {
                f fVar = bVar.get(i11);
                if (this.f61582a.h1(fVar, this)) {
                    this.f61582a.o1(fVar);
                    if (this.f61589h >= i10) {
                        return;
                    } else {
                        z10 = true;
                    }
                }
                i11++;
            }
        }
    }

    public final void T(Runnable runnable) {
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<f> bVar = this.f61593l;
            if (i10 >= bVar.f33589b) {
                runnable.run();
                return;
            } else if (U(bVar.get(i10), runnable)) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final boolean U(f fVar, Runnable runnable) {
        int i10;
        if (fVar.f61619e > 0) {
            return false;
        }
        com.badlogic.gdx.utils.b<f> bVarJ1 = this.f61582a.j1(d.a(fVar.f61616b.f61575a));
        if (bVarJ1 == null) {
            return false;
        }
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b();
        for (int i11 = 0; i11 < bVarJ1.f33589b; i11++) {
            f fVar2 = bVarJ1.get(i11);
            if (fVar2 != fVar && (i10 = fVar2.f61618d) != 0 && i10 != this.f61583b) {
                bVar.a(fVar2);
            }
        }
        if (bVar.f33589b == 0) {
            return false;
        }
        bVar.B();
        f fVar3 = (f) bVar.first();
        for (int i12 = 0; i12 < bVar.f33589b; i12++) {
            f fVar4 = (f) bVar.get(i12);
            if (this.f61582a.z1(fVar4.f61618d).m(fVar4) > this.f61582a.z1(fVar3.f61618d).m(fVar3)) {
                fVar3 = fVar4;
            }
        }
        this.f61582a.Y0(this, fVar3, runnable);
        return true;
    }

    @Override // com.mygdx.screen.monopoly.e
    public void o() {
        this.f61582a.E1(false);
        if (this.f61582a.s1() && !this.f61594m && !this.f61598q) {
            M();
        } else {
            this.f61582a.r1();
            T(new RunnableC1479b());
        }
    }
}
