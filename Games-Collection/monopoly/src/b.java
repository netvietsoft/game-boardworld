package k8;

import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

/* JADX INFO: loaded from: classes5.dex */
public class b extends g {

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f66760a;

        public a(Runnable runnable) {
            this.f66760a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.K(this.f66760a);
            b.this.hide();
        }
    }

    /* JADX INFO: renamed from: k8.b$b, reason: collision with other inner class name */
    public class RunnableC1546b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f66762a;

        public RunnableC1546b(Runnable runnable) {
            this.f66762a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.K(this.f66762a);
            b.this.hide();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f66764a;

        public c(Runnable runnable) {
            this.f66764a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.K(this.f66764a);
            b.this.hide();
        }
    }

    public b(float f10, float f11, int i10, boolean z10, boolean z11, Runnable runnable, Runnable runnable2, Runnable runnable3) {
        super(f10, f11, f9.c.b("in_jail"), 2.0f);
        Image imageE = h.e(i10);
        imageE.setPosition(193.0f, 300.0f);
        this.f68777a.addActor(imageE);
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/jail.png"));
        image.setPosition(98.0f, 200.0f);
        image.setTouchable(Touchable.disabled);
        this.f68777a.addActor(image);
        o7.a aVarB = h.b("pay", "btn_blue1", new a(runnable));
        ((Label) aVarB.getChildren().get(aVarB.getChildren().f33589b - 1)).setText(f9.c.b("pay") + " 50$");
        aVarB.setPosition(483.0f, 430.0f);
        this.f68777a.addActor(aVarB);
        o7.a aVarB2 = h.b("use_card", "btn_green1", new RunnableC1546b(runnable2));
        aVarB2.setPosition(483.0f, 294.0f);
        if (!z11) {
            h.d(aVarB2);
        }
        this.f68777a.addActor(aVarB2);
        o7.a aVarB3 = h.b("roll_a_double", "btn_oran1", new c(runnable3));
        aVarB3.setPosition(483.0f, 150.0f);
        if (!z10) {
            h.d(aVarB3);
        }
        this.f68777a.addActor(aVarB3);
    }
}
