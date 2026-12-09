package r7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

/* JADX INFO: loaded from: classes5.dex */
public class i extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.mygdx.b f70611f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.hide();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f70611f.f60724e.b();
            d3.k kVarL = d3.g.f64387a.l("game_settings");
            kVarL.putBoolean("rated", true);
            kVarL.flush();
            i.this.hide();
        }
    }

    public i(float f10, float f11, com.mygdx.b bVar) {
        super(f10, f11, "menu/atlas0/popup_small.png");
        this.f70611f = bVar;
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        I(group, "rate_content", 700.0f, 300.0f, 300.0f, 1.2f, f10);
        o7.a aVarS = S("menu/atlas0/ui/btn/btn_oran1.png", "1*", new a());
        float f12 = f10 / 2.0f;
        aVarS.setPosition(f12 - 20.0f, 100.0f, 20);
        group.addActor(aVarS);
        o7.a aVarS2 = S("menu/atlas0/ui/btn/btn_green1.png", "5*", new b());
        aVarS2.setPosition(f12 + 20.0f, 100.0f, 12);
        group.addActor(aVarS2);
    }

    public final o7.a S(String str, String str2, Runnable runnable) {
        o7.a aVar = new o7.a(q7.d.i().p(str), 332.0f, 167.0f, runnable);
        Label label = new Label(str2, new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.4f);
        label.setAlignment(1);
        label.setSize(332.0f, 167.0f);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        return aVar;
    }
}
