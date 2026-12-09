package com.mygdx.screen.sorry;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
/* JADX INFO: loaded from: classes5.dex */
public class b extends Group {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Color f62211q = Color.valueOf("666666ff");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f62212a = 300.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f62213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Group f62214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Group f62215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o7.a f62216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o7.a f62217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Label f62218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Label f62219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Label f62220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o7.a f62221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f62222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f62223l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f62224m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f f62225n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f62226o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f62227p;

    public class a extends ClickListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            b.this.hide();
            if (b.this.f62226o != null) {
                b.this.f62226o.run();
            }
        }
    }

    /* JADX INFO: renamed from: com.mygdx.screen.sorry.b$b, reason: collision with other inner class name */
    public class C1493b extends ClickListener {
        public C1493b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            b.this.hide();
            if (b.this.f62227p != null) {
                b.this.f62227p.run();
            }
        }
    }

    public class c extends ClickListener {
        public c() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            b bVar = b.this;
            bVar.N(Math.min(bVar.f62222k + 1, b.this.f62223l));
        }
    }

    public class d extends ClickListener {
        public d() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            b bVar = b.this;
            bVar.N(Math.max(bVar.f62222k - 1, 1));
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f62224m == null || b.this.f62224m.a(b.this.f62222k)) {
                b.this.hide();
                if (b.this.f62225n != null) {
                    b.this.f62225n.a(b.this.f62222k);
                }
            }
        }
    }

    public interface f {
        void a(int i10);
    }

    public interface g {
        boolean a(int i10);
    }

    public b(float f10, float f11, float f12) {
        Group group = new Group();
        this.f62214c = group;
        Group group2 = new Group();
        this.f62215d = group2;
        setSize(f10, 300.0f);
        this.f62213b = f12;
        setPosition(0.0f, f12);
        setTransform(false);
        o7.a aVarQ = Q();
        this.f62216e = aVarQ;
        float f13 = f10 / 2.0f;
        float f14 = f13 - 50.0f;
        aVarQ.setPosition(f14, 150.0f, 16);
        this.f62218g = M(aVarQ);
        aVarQ.addListener(new a());
        o7.a aVarQ2 = Q();
        this.f62217f = aVarQ2;
        aVarQ2.setPosition(50.0f + f13, 150.0f, 8);
        this.f62219h = M(aVarQ2);
        aVarQ2.addListener(new C1493b());
        group.addActor(aVarQ);
        group.addActor(aVarQ2);
        addActor(group);
        Group group3 = new Group();
        Image image = new Image(q7.d.i().p("games/sorry/atlas0/slot_dice.png"));
        group3.setSize(image.getWidth(), image.getHeight());
        group3.setPosition(f14, 150.0f, 16);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group3.addActor(image);
        n nVarP = q7.d.i().p("menu/atlas0/ui/ui_sidescroll.png");
        Image image2 = new Image(nVarP);
        image2.setPosition(image.getWidth() + 20.0f, image.getHeight() / 2.0f, 8);
        image2.addListener(new c());
        group3.addActor(image2);
        n nVar = new n(nVarP);
        nVar.a(true, false);
        Image image3 = new Image(nVar);
        image3.setPosition(-20.0f, image.getHeight() / 2.0f, 16);
        image3.addListener(new d());
        group3.addActor(image3);
        BitmapFont bitmapFontH = q7.d.i().h("font");
        Color color = Color.WHITE;
        Label label = new Label("3", new Label.LabelStyle(bitmapFontH, color));
        this.f62220i = label;
        label.setFontScale(2.5f);
        label.setAlignment(1);
        label.setPosition(image.getWidth() / 2.0f, image.getHeight() / 2.0f, 1);
        label.setTouchable(touchable);
        group3.addActor(label);
        group2.addActor(group3);
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_green3.png"), 200.0f, 200.0f, new e());
        this.f62221j = aVar;
        Label label2 = new Label("OK", new Label.LabelStyle(q7.d.i().h("font"), color));
        label2.setFontScale(1.2f);
        label2.pack();
        label2.setPosition(100.0f, 100.0f, 1);
        label2.setTouchable(touchable);
        aVar.addActor(label2);
        aVar.setPosition(f13 + 150.0f, 150.0f, 8);
        group2.addActor(aVar);
        addActor(group2);
        reset();
        setY(f12 - 300.0f);
        setTouchable(Touchable.childrenOnly);
    }

    private void R() {
        clearActions();
        setTouchable(Touchable.enabled);
        addAction(Actions.moveTo(0.0f, this.f62213b, 0.4f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hide() {
        setTouchable(Touchable.disabled);
        clearActions();
        addAction(Actions.moveTo(0.0f, this.f62213b - 300.0f, 0.4f));
    }

    public final Label M(o7.a aVar) {
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(1.2f);
        label.setAlignment(1);
        label.setSize(332.0f, 167.0f);
        label.setPosition(0.0f, 0.0f);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        return label;
    }

    public final void N(int i10) {
        this.f62222k = i10;
        this.f62220i.setText(String.valueOf(i10));
        g gVar = this.f62224m;
        Color color = (gVar == null || gVar.a(i10)) ? Color.WHITE : f62211q;
        com.badlogic.gdx.utils.b.C0105b<Actor> it = this.f62221j.getChildren().iterator();
        while (it.hasNext()) {
            it.next().setColor(color);
        }
    }

    public void O(int i10, g gVar, f fVar) {
        reset();
        this.f62215d.setVisible(true);
        this.f62223l = i10;
        this.f62224m = gVar;
        this.f62225n = fVar;
        N(i10);
        R();
    }

    public void P(String str, Runnable runnable, String str2, Runnable runnable2) {
        reset();
        this.f62214c.setVisible(true);
        this.f62218g.setText(str);
        this.f62219h.setText(str2);
        this.f62226o = runnable;
        this.f62227p = runnable2;
        R();
    }

    public final o7.a Q() {
        return new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_green1.png"), 332.0f, 167.0f, (Runnable) null);
    }

    public void reset() {
        this.f62214c.setVisible(false);
        this.f62215d.setVisible(false);
    }
}
