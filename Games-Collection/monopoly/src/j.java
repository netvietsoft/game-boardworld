package k8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public class j extends g {

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f66791a;

        public a(Runnable runnable) {
            this.f66791a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.K(this.f66791a);
            j.this.hide();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f66793a;

        public b(Runnable runnable) {
            this.f66793a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.K(this.f66793a);
            j.this.hide();
        }
    }

    public j(float f10, float f11, int i10, int i11, boolean z10, Runnable runnable, Runnable runnable2) {
        super(f10, f11, f9.c.b("you_own_bank"), 1.4f);
        Group groupF = h.f(i10);
        groupF.setPosition(290.0f, 528.0f);
        this.f68777a.addActor(groupF);
        Image imageE = h.e(i10);
        imageE.setOrigin(imageE.getWidth() / 2.0f, 0.0f);
        imageE.setPosition(357.0f, 345.0f);
        this.f68777a.addActor(imageE);
        Label label = new Label("-$" + Math.abs(i11), new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("660000ff")));
        label.setFontScale(1.4f);
        label.setAlignment(1);
        label.setSize(500.0f, 80.0f);
        label.setPosition(152.0f, 236.0f);
        this.f68777a.addActor(label);
        o7.a aVarB = h.b("repay_dept", "btn_green1", new a(runnable));
        aVarB.setPosition(451.0f, 105.0f);
        if (!z10) {
            h.d(aVarB);
        }
        this.f68777a.addActor(aVarB);
        o7.a aVarB2 = h.b("bankruptcy", "btn_oran1", new b(runnable2));
        aVarB2.setPosition(190.0f, 105.0f);
        this.f68777a.addActor(aVarB2);
    }
}
