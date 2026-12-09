package k8;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
/* JADX INFO: loaded from: classes5.dex */
public class d extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o7.g f66771e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f9.a f66772a;

        public a(f9.a aVar) {
            this.f66772a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.hide();
            this.f66772a.accept(Integer.valueOf(d.this.f66771e.f68800k));
        }
    }

    public d(float f10, float f11, f9.a<Integer> aVar) {
        super(f10, f11, f10, f11);
        o7.g gVar = new o7.g("player", 2, 6, 6, 0.0f);
        this.f66771e = gVar;
        float f12 = f10 / 2.0f;
        gVar.H(f12, (f11 / 2.0f) + 200.0f);
        this.f68777a.addActor(gVar);
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green3.png");
        o7.a aVar2 = new o7.a(nVarP, nVarP.c(), nVarP.b(), new a(aVar));
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_start.png"));
        image.setPosition((nVarP.c() / 2.0f) + 10.0f, nVarP.b() / 2.0f, 1);
        image.setTouchable(Touchable.disabled);
        aVar2.addActor(image);
        aVar2.setPosition(f12, 500.0f, 1);
        this.f68777a.addActor(aVar2);
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        this.f68777a.clearActions();
        this.f68777a.setScale(1.0f);
        this.f66771e.J();
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
    }
}
