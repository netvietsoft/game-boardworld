package o7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

/* JADX INFO: loaded from: classes5.dex */
public class g extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f68790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f68791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f68792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Group f68793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Label f68794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f68795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f68796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f68797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f68798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f68799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f68800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f68801l;

    public class a extends InputListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            g.this.G(f10);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            g.this.G(f10);
        }
    }

    public g(String str, int i10, int i11, int i12, float f10) {
        this.f68798i = i10;
        this.f68799j = i11;
        this.f68800k = i12;
        this.f68795f = f10;
        setSize(581.0f, 150.0f);
        addActor(new Image(q7.d.i().p("menu/atlas0/bar_croc_1.png")));
        Label label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("993300ff")));
        label.pack();
        label.setPosition(167.0f, 116.0f, 1);
        Touchable touchable = Touchable.disabled;
        label.setTouchable(touchable);
        addActor(label);
        n nVarP = q7.d.i().p("menu/atlas0/bar_croc_2.png");
        this.f68790a = nVarP;
        n nVar = new n(nVarP);
        this.f68791b = nVar;
        Image image = new Image(new TextureRegionDrawable(nVar));
        this.f68792c = image;
        image.setPosition(13.0f, 21.0f);
        image.setTouchable(touchable);
        addActor(image);
        n nVarP2 = q7.d.i().p("menu/atlas0/ui_croc_number.png");
        Group group = new Group();
        this.f68793d = group;
        group.setSize(nVarP2.c(), nVarP2.b());
        group.addActor(new Image(nVarP2));
        Label label2 = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.f68794e = label2;
        label2.setFontScale(1.4f);
        group.addActor(label2);
        group.setTouchable(touchable);
        group.setY(-15.0f);
        addActor(group);
        addListener(new a());
        I(i12);
    }

    public void F(int i10, int i11) {
        this.f68798i = i10;
        this.f68799j = i11;
        I(this.f68800k);
    }

    public final void G(float f10) {
        I((int) ((Math.max(13.0f, Math.min(566.0f, f10)) - 13.0f) / (553.0f / this.f68799j)));
    }

    public void H(float f10, float f11) {
        this.f68796g = f10;
        this.f68797h = f11;
        setPosition(-50.0f, f11, 20);
    }

    public final void I(int i10) {
        int iMax = Math.max(this.f68798i, Math.min(this.f68799j, i10));
        this.f68800k = iMax;
        int i11 = this.f68799j;
        float f10 = (iMax * 1.0f) / i11;
        n nVar = this.f68791b;
        n nVar2 = this.f68790a;
        nVar.n(nVar2, 0, 0, Math.max(1, (int) (nVar2.c() * f10)), this.f68790a.b());
        this.f68792c.setSize(f10 * 553.0f, 60.0f);
        this.f68793d.setX((this.f68800k * (553.0f / i11)) + 13.0f, 1);
        this.f68794e.setText(String.valueOf(this.f68800k));
        this.f68794e.pack();
        this.f68794e.setPosition(this.f68793d.getWidth() / 2.0f, this.f68793d.getHeight() / 2.0f, 1);
        Runnable runnable = this.f68801l;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void J() {
        clearActions();
        addAction(Actions.sequence(Actions.delay(this.f68795f), Actions.moveToAligned(this.f68796g, this.f68797h, 4, 0.2f, com.badlogic.gdx.math.d.f33347a), Actions.touchable(Touchable.enabled)));
    }

    public void K() {
        setTouchable(Touchable.disabled);
        clearActions();
        addAction(Actions.sequence(Actions.delay(this.f68795f), Actions.moveToAligned(-50.0f, this.f68797h, 20, 0.2f, com.badlogic.gdx.math.d.f33347a)));
    }
}
