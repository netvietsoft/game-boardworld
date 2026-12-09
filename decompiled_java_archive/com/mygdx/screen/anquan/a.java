package com.mygdx.screen.anquan;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.s;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Color f60871h = new Color(6697983);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[][] f60872i = {new float[]{69.0f, 107.0f}, new float[]{16.0f, 151.0f}, new float[]{109.0f, 151.0f}, new float[]{19.0f, 61.0f}, new float[]{103.0f, 53.0f}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f60873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f60874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Group f60875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Image f60876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Image f60877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Image f60878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Label f60879g;

    /* JADX INFO: renamed from: com.mygdx.screen.anquan.a$a, reason: collision with other inner class name */
    public class C1463a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f60880a;

        public C1463a(Runnable runnable) {
            this.f60880a = runnable;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            a.this.toFront();
            this.f60880a.run();
            a.this.L(true);
        }
    }

    public class b extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f60882a;

        public b(d dVar) {
            this.f60882a = dVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            d dVar = this.f60882a;
            a aVar = a.this;
            dVar.a(aVar, aVar.f60874b ? -1 : 1);
        }
    }

    public class c extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f60884a;

        public c(d dVar) {
            this.f60884a = dVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            d dVar = this.f60884a;
            a aVar = a.this;
            dVar.a(aVar, aVar.f60874b ? 1 : -1);
        }
    }

    public interface d {
        void a(a aVar, int i10);
    }

    public a(boolean z10, boolean z11, float f10, float f11, d dVar, Runnable runnable) {
        Group group = new Group();
        this.f60875c = group;
        this.f60873a = z10;
        this.f60874b = z11;
        setSize(200.0f, 280.0f);
        setPosition(f10, f11);
        setTransform(false);
        addActor(group);
        Image image = new Image(q7.d.i().p("games/anquan/texture/glow.png"));
        this.f60876d = image;
        image.setSize(200.0f, 280.0f);
        image.setVisible(false);
        com.badlogic.gdx.math.d dVar2 = com.badlogic.gdx.math.d.f33347a;
        image.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.4f, 0.6f, dVar2), Actions.alpha(1.0f, 0.6f, dVar2))));
        image.addListener(new C1463a(runnable));
        addActor(image);
        n nVarP = q7.d.i().p("menu/atlas0/ui/ui_sidescroll.png");
        Image image2 = new Image(nVarP);
        this.f60878f = image2;
        image2.setPosition(200.0f, 140.0f, 8);
        image2.setVisible(false);
        image2.addListener(new b(dVar));
        addActor(image2);
        n nVar = new n(nVarP);
        nVar.a(true, false);
        Image image3 = new Image(nVar);
        this.f60877e = image3;
        image3.setPosition(0.0f, 140.0f, 16);
        image3.setVisible(false);
        image3.addListener(new c(dVar));
        addActor(image3);
        Label label = new Label("0", new Label.LabelStyle(q7.d.i().h("font"), f60871h));
        this.f60879g = label;
        label.setTouchable(Touchable.disabled);
        addActor(label);
        J();
    }

    public void F(Actor actor) {
        this.f60875c.addActor(actor);
        actor.setPosition(f.s(20.0f, 110.0f), f.s(10.0f, 200.0f));
        q7.d.i().s("games/anquan/sound/drop" + f.u(1, 2) + ".mp3").play();
        J();
    }

    public void G(List<Actor> list) {
        com.badlogic.gdx.utils.b.C0105b<Actor> it = this.f60875c.getChildren().iterator();
        while (it.hasNext()) {
            list.add(it.next());
        }
        this.f60875c.clearChildren();
        J();
    }

    public void H(s sVar) {
        com.badlogic.gdx.utils.b.C0105b<Actor> it = this.f60875c.getChildren().iterator();
        while (it.hasNext()) {
            sVar.a("x".equals(it.next().getName()) ? 10 : 1);
        }
    }

    public boolean I() {
        return N() <= 0;
    }

    public final void J() {
        this.f60879g.setText(String.valueOf(K()));
        this.f60879g.pack();
        this.f60879g.setPosition(10.0f, 270.0f, 10);
    }

    public int K() {
        com.badlogic.gdx.utils.b.C0105b<Actor> it = this.f60875c.getChildren().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += "x".equals(it.next().getName()) ? 10 : 1;
        }
        return i10;
    }

    public void L(boolean z10) {
        this.f60877e.setVisible(z10);
        this.f60878f.setVisible(z10);
    }

    public void M(boolean z10) {
        this.f60876d.setVisible(z10);
    }

    public int N() {
        return this.f60875c.getChildren().f33589b;
    }

    public void reset() {
        this.f60875c.clearChildren();
        if (this.f60873a) {
            Image image = new Image(q7.d.i().p("games/anquan/atlas0/parent.png"));
            image.setName("x");
            image.setPosition(14.0f, 64.0f);
            this.f60875c.addActor(image);
        } else {
            for (float[] fArr : f60872i) {
                Image image2 = new Image(q7.d.i().p("games/anquan/atlas0/child1.png"));
                image2.setPosition(fArr[0], fArr[1]);
                this.f60875c.addActor(image2);
            }
        }
        M(false);
        L(false);
        J();
    }
}
