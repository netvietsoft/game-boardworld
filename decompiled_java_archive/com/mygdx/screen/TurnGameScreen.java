package com.mygdx.screen;

import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.mygdx.b;
import f9.c;
import o7.d;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TurnGameScreen extends BaseGameScreen {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f60777v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d f60778w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f60779x;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TurnGameScreen.this.F0();
        }
    }

    public TurnGameScreen(b bVar) {
        super(bVar);
        this.f60779x = 0;
    }

    public float E0() {
        return 0.4f;
    }

    public abstract void F0();

    public d G0() {
        return this.f60779x == 0 ? this.f60777v : this.f60778w;
    }

    public int H0() {
        return this.f60779x + 1;
    }

    public void I0() {
        G0().G(false);
        this.f60779x = (this.f60779x + 1) % 2;
    }

    public boolean J0() {
        return "bot".equals(Y());
    }

    public void K0() {
        G0().G(false);
        this.f60779x = (this.f60779x + 1) % 2;
        N0();
    }

    public String L0() {
        if (J0()) {
            return c.b("bot");
        }
        return c.b("player") + " 2";
    }

    public abstract void M0(boolean z10);

    public void N0() {
        G0().G(true);
        if (!J0() || this.f60779x != 1) {
            M0(true);
        } else {
            M0(false);
            this.f60784c.getRoot().addAction(Actions.sequence(Actions.delay(E0()), Actions.run(new a())));
        }
    }
}
