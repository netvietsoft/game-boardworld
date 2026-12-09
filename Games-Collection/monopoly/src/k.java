package k8;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
/* JADX INFO: loaded from: classes5.dex */
public class k extends g {
    public k(float f10, float f11, int i10, int i11) {
        super(f10, f11, f9.c.b("paid_tax"), 1.4f);
        Image imageE = h.e(i10);
        imageE.setOrigin(imageE.getWidth() / 2.0f, 0.0f);
        imageE.setScale(1.4f);
        imageE.setPosition(328.0f, 339.0f);
        this.f68777a.addActor(imageE);
        Group groupC = h.c(i11);
        groupC.setPosition(289.0f, 209.0f);
        this.f68777a.addActor(groupC);
        I(2.0f);
    }
}
