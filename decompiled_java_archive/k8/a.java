package k8;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
/* JADX INFO: loaded from: classes5.dex */
public class a extends g {
    public a(float f10, float f11, int i10, int i11, int i12) {
        super(f10, f11, f9.c.b("bought"), 2.0f);
        q7.d.i().s("menu/sound/obj/completed.mp3").play();
        com.mygdx.screen.monopoly.c cVar = new com.mygdx.screen.monopoly.c(i11);
        cVar.setPosition(105.0f, 143.0f);
        this.f68777a.addActor(cVar);
        Group groupC = h.c(i12);
        groupC.setPosition(485.0f, 482.0f);
        this.f68777a.addActor(groupC);
        Image imageE = h.e(i10);
        imageE.setOrigin(imageE.getWidth() / 2.0f, 0.0f);
        imageE.setScale(1.4f);
        imageE.setPosition(530.0f, 253.0f);
        this.f68777a.addActor(imageE);
        Group groupF = h.f(i10);
        groupF.setPosition(476.0f, 140.0f);
        this.f68777a.addActor(groupF);
        I(2.0f);
    }
}
