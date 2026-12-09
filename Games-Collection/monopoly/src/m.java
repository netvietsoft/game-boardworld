package k8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes5.dex */
public class m extends g {

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.hide();
        }
    }

    public m(float f10, float f11) {
        super(f10, f11, f9.c.b("invalid_trade"), 2.0f);
        Label label = new Label(f9.c.b("invalid_trade_ct"), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(0.8f);
        label.setWrap(true);
        label.setAlignment(1);
        label.setSize(650.0f, 300.0f);
        label.setPosition(396.0f, 407.5f, 1);
        this.f68777a.addActor(label);
        o7.a aVarB = h.b(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "btn_oran1", new a());
        aVarB.setPosition(396.0f, 120.0f, 4);
        this.f68777a.addActor(aVarB);
    }
}
