package r7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70580e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.hide();
        }
    }

    public c(float f10, float f11, String str) {
        this(f10, f11, str, q7.d.i().p(str).c(), q7.d.i().p(str).b());
    }

    public Label I(Group group, String str, float f10, float f11, float f12, float f13, float f14) {
        Label label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(f13);
        label.setAlignment(1);
        label.setWrap(true);
        label.setSize(f10, f11);
        label.validate();
        while (f13 > 0.5f && label.getGlyphLayout().f33056e > f11 - 10.0f) {
            f13 -= 0.1f;
            label.setFontScale(f13);
            label.validate();
        }
        label.setPosition(f14 / 2.0f, f12, 4);
        label.setTouchable(Touchable.disabled);
        group.addActor(label);
        return label;
    }

    public abstract void J(Group group, float f10, float f11);

    public final o7.a K(float f10, float f11) {
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_red2.png"), 144.0f, 145.0f, new a());
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_quit.png"));
        image.setPosition(72.0f, 72.5f, 1);
        image.setTouchable(Touchable.disabled);
        aVar.addActor(image);
        aVar.setPosition(f10 - 10.0f, f11 - 10.0f, 18);
        return aVar;
    }

    public final Group L(String str, float f10, float f11) {
        n nVarP = q7.d.i().p("menu/atlas0/ui/popup_title2.png");
        float fC = nVarP.c();
        float fB = nVarP.b();
        Group group = new Group();
        group.setSize(fC, fB);
        group.setPosition(f10 / 2.0f, f11 + 30.0f, 1);
        group.setTouchable(Touchable.disabled);
        group.addActor(new Image(nVarP));
        Label label = new Label(str, new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(O());
        label.setAlignment(1);
        M(label, 600.0f, O());
        label.setSize(600.0f, 100.0f);
        label.setPosition(fC / 2.0f, fB - 20.0f, 2);
        group.addActor(label);
        return group;
    }

    public void M(Label label, float f10, float f11) {
        label.setFontScale(f11);
        label.pack();
        if (label.getPrefWidth() > f10) {
            label.setFontScale((f11 * f10) / label.getPrefWidth());
        }
    }

    public String N() {
        return null;
    }

    public float O() {
        return 2.0f;
    }

    public boolean P() {
        return false;
    }

    public o7.a Q(String str, String str2, Runnable runnable) {
        o7.a aVar = new o7.a(q7.d.i().p(str), 332.0f, 167.0f, runnable);
        Label label = new Label(f9.c.b(str2), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.4f);
        label.setAlignment(1);
        M(label, 292.0f, 1.4f);
        label.setSize(332.0f, 167.0f);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        return aVar;
    }

    @Override // o7.b
    public final void o(Group group, float f10, float f11) {
        String strN = N();
        if (strN != null) {
            group.addActor(L(strN, f10, f11));
        }
        Image image = new Image(q7.d.i().p(this.f70580e));
        image.setSize(f10, f11);
        group.addActor(image);
        J(group, f10, f11);
        if (P()) {
            group.addActor(K(f10, f11));
        }
    }

    public c(float f10, float f11, String str, float f12, float f13) {
        super(f10, f11, f12, f13);
        this.f70580e = str;
    }
}
