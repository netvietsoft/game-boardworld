package r7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

/* JADX INFO: loaded from: classes5.dex */
public class k extends c {

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.hide();
        }
    }

    public k(float f10, float f11) {
        super(f10, f11, "menu/atlas0/popup_small.png");
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        I(group, "tx_no_ad_success", 700.0f, 300.0f, 300.0f, 1.2f, f10);
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png"), 332.0f, 167.0f, new a());
        Label label = new Label("OK", new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.4f);
        label.setAlignment(1);
        label.setSize(332.0f, 167.0f);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        aVar.setPosition(f10 / 2.0f, 100.0f, 4);
        group.addActor(aVar);
    }
}
