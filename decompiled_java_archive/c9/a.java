package c9;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f9.a<Integer> f27994e;

    /* JADX INFO: renamed from: c9.a$a, reason: collision with other inner class name */
    public class RunnableC0073a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f27995a;

        public RunnableC0073a(int i10) {
            this.f27995a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f27994e.accept(Integer.valueOf(this.f27995a));
        }
    }

    public a(float f10, float f11, f9.a<Integer> aVar) {
        super(f10, f11, f10, f11);
        this.f27994e = aVar;
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    public final void J(Group group, float f10, float f11, String str, String str2, int i10, int i11) {
        n nVarP = d.i().p(str);
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), new RunnableC0073a(i10));
        Label label = new Label(str2, new Label.LabelStyle(d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.6f);
        label.setAlignment(1);
        label.setSize(nVarP.c(), nVarP.b());
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        aVar.setPosition(f10, f11 - (nVarP.b() / 2.0f));
        aVar.addAction(Actions.sequence(Actions.delay(i11 * 0.2f), Actions.moveToAligned(f10 / 2.0f, f11, 1, 0.4f)));
        group.addActor(aVar);
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
        float f12 = f11 / 2.0f;
        J(group, f10, f12 + 300.0f, "menu/atlas0/ui/btn/btn_green1.png", "3x3", 3, 0);
        J(group, f10, f12, "menu/atlas0/ui/btn/btn_blue1.png", "5x5", 5, 1);
        J(group, f10, f12 - 300.0f, "menu/atlas0/ui/btn/btn_oran1.png", "7x7", 7, 2);
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        this.f68777a.clearActions();
        this.f68777a.setScale(1.0f);
    }
}
