package com.mygdx.screen;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import d3.g;
import d3.k;
import java.util.HashMap;
import o7.h;
import r7.e;
import r7.l;
import r7.m;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseGameScreen extends com.mygdx.screen.a {

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseGameScreen.this.A0();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseGameScreen.this.p0();
        }
    }

    public class c implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BaseGameScreen.this.f60782a.e(new MenuScreen(BaseGameScreen.this.f60782a));
            }
        }

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseGameScreen.this.f60782a.f60721b.a(new a());
        }
    }

    public class d extends InputListener {
        public d() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyDown(InputEvent inputEvent, int i10) {
            if (i10 != 4 && i10 != 111) {
                return false;
            }
            BaseGameScreen.this.A0();
            return true;
        }
    }

    public BaseGameScreen(com.mygdx.b bVar) {
        super(bVar);
    }

    public void A0() {
        new r7.a(this.f60783b.i(), this.f60783b.h(), new c()).show(this.f60784c);
    }

    public void B0(Runnable runnable) {
        z0();
        new e(this.f60783b.i(), this.f60783b.h(), this.f60782a, runnable).show(this.f60784c);
    }

    public void C0(int i10, Runnable runnable) {
        z0();
        new l(this.f60783b.i(), this.f60783b.h(), this.f60782a, i10, runnable).show(this.f60784c);
    }

    public void D0(int i10, String str, float f10, Runnable runnable) {
        z0();
        new m(this.f60783b.i(), this.f60783b.h(), this.f60782a, i10, str, f10, runnable).show(this.f60784c);
    }

    @Override // com.mygdx.screen.a
    public boolean a0() {
        return false;
    }

    @Override // com.mygdx.screen.a
    public final void c0() {
        v0();
        y0();
        w0();
        u0();
    }

    @Override // com.mygdx.screen.a
    public void h0() {
        k kVarL = g.f64387a.l("game_settings");
        String str = "tutx_" + W();
        if (kVarL.a(str, false)) {
            return;
        }
        kVarL.putBoolean(str, true);
        kVarL.flush();
        p0();
    }

    public final void u0() {
        g.f64390d.n(4, true);
        this.f60784c.addListener(new d());
    }

    public final void v0() {
        n nVarP = q7.d.i().p(x0());
        Image image = new Image(nVarP);
        float fMax = Math.max(this.f60783b.i() / nVarP.c(), this.f60783b.h() / nVarP.b());
        image.setSize(nVarP.c() * fMax, nVarP.b() * fMax);
        image.setPosition(this.f60783b.i() / 2.0f, 0.0f, 4);
        this.f60784c.addActor(image);
    }

    public final void w0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_red2.png"), 144.0f, 145.0f, new a());
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_home.png"));
        image.setPosition(72.0f, 72.5f, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        aVar.addActor(image);
        float f10 = fH - 10.0f;
        aVar.setPosition(fI - 10.0f, f10, 18);
        this.f60784c.addActor(aVar);
        n nVarP = q7.d.i().p("menu/atlas0/ui/ui_htp.png");
        o7.a aVar2 = new o7.a(nVarP, 144.0f, 145.0f, new b());
        aVar2.I().setVisible(false);
        Image image2 = new Image(nVarP);
        image2.setPosition(72.0f, 72.5f, 1);
        image2.setTouchable(touchable);
        aVar2.addActor(image2);
        aVar2.setPosition(fI - 150.0f, f10, 18);
        this.f60784c.addActor(aVar2);
        h hVar = new h();
        hVar.setPosition(10.0f, f10, 10);
        this.f60784c.addActor(hVar);
    }

    public abstract String x0();

    public abstract void y0();

    public void z0() {
        String strW = W();
        if (strW == null || this.f60792k) {
            return;
        }
        HashMap map = new HashMap();
        map.put("game_name", strW);
        map.put("play_mode", Y());
        map.put("result", "game_over");
        map.put("duration_sec", Integer.valueOf(V()));
        this.f60782a.f60723d.b("game_end", map);
        this.f60792k = true;
    }
}
