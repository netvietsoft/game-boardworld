package r7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

/* JADX INFO: loaded from: classes5.dex */
public class j extends r7.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.mygdx.b f70614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f70615g;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.V();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d3.k kVarL = d3.g.f64387a.l("game_settings");
            kVarL.putBoolean("no_ad", true);
            kVarL.flush();
            j.this.f70614f.f60721b.h(true);
            Stage stage = j.this.getStage();
            j.this.hide();
            if (stage != null) {
                new k(j.this.getWidth(), j.this.getHeight()).show(stage);
            }
            if (j.this.f70615g != null) {
                j.this.f70615g.run();
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.H(f9.c.b("cancel"));
        }
    }

    public j(float f10, float f11, com.mygdx.b bVar, Runnable runnable) {
        super(f10, f11, "menu/atlas0/ui/popup_htp.png");
        this.f70614f = bVar;
        this.f70615g = runnable;
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        Actor image = new Image(q7.d.i().p("menu/atlas0/menu/noads.png"));
        image.setPosition(86.0f, 555.0f);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group.addActor(image);
        I(group, "tx_no_ad_text", 800.0f, 300.0f, 300.0f, 1.2f, f10);
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png"), 332.0f, 167.0f, new a());
        Label label = new Label(this.f70614f.f60722c.b("pack1"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.4f);
        label.setAlignment(1);
        M(label, 292.0f, 1.4f);
        label.setSize(332.0f, 167.0f);
        label.setTouchable(touchable);
        aVar.addActor(label);
        aVar.setPosition(f10 / 2.0f, 100.0f, 4);
        group.addActor(aVar);
    }

    @Override // r7.c
    public String N() {
        return f9.c.b("tx_no_ad");
    }

    @Override // r7.c
    public float O() {
        return 1.6f;
    }

    @Override // r7.c
    public boolean P() {
        return true;
    }

    public final void V() {
        this.f70614f.f60722c.c("pack1", new b(), new c());
    }
}
