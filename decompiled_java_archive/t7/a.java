package t7;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import java.util.ArrayList;
import java.util.List;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f71305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f71306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f71308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<Image> f71309e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f71310f = 90.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Image f71311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Image f71312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Image f71313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f71314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f71315k;

    /* JADX INFO: renamed from: t7.a$a, reason: collision with other inner class name */
    public class RunnableC1629a implements Runnable {
        public RunnableC1629a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.i().s("menu/sound/obj/hit_ball.mp3").play();
        }
    }

    public class b extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f71317a;

        public b(Runnable runnable) {
            this.f71317a = runnable;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            a.this.f71311g.setTouchable(Touchable.disabled);
            this.f71317a.run();
        }
    }

    public a(Group group, float f10, float f11, int i10) {
        this.f71305a = f10;
        this.f71306b = f11;
        this.f71307c = i10;
        float f12 = 0.0f;
        float f13 = i10 < 0 ? 180.0f : 0.0f;
        this.f71308d = f13;
        Image image = new Image(d.i().u());
        this.f71311g = image;
        image.setSize(100.0f, 400.0f);
        image.setColor(1.0f, 1.0f, 1.0f, 0.0f);
        image.setPosition(f10, (i10 < 0 ? -400.0f : f12) + f11, 12);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group.addActor(image);
        Image image2 = new Image(d.i().p("games/backgammon/atlas0/selected_tri.png"));
        this.f71312h = image2;
        image2.setOrigin(1);
        image2.setRotation(f13);
        image2.setPosition(f10, f11, 4);
        image2.setTouchable(touchable);
        image2.setVisible(false);
        group.addActor(image2);
        Image image3 = new Image(d.i().p("games/backgammon/atlas0/selected_crl.png"));
        this.f71313i = image3;
        image3.setOrigin(1);
        image3.setTouchable(touchable);
        image3.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.5f, 0.4f), Actions.alpha(1.0f, 0.4f))));
        image3.setVisible(false);
        group.addActor(image3);
    }

    public void b(Image image) {
        this.f71309e.add(image);
        image.setRotation(this.f71308d);
        i(this.f71309e.size() - 1, false);
    }

    public void c(Runnable runnable) {
        this.f71311g.toFront();
        this.f71311g.setTouchable(Touchable.enabled);
        this.f71311g.clearListeners();
        this.f71311g.addListener(new b(runnable));
    }

    public void d() {
        this.f71312h.setVisible(false);
        this.f71313i.setVisible(false);
        this.f71311g.setTouchable(Touchable.disabled);
        this.f71311g.clearListeners();
    }

    public void e() {
        this.f71315k = true;
        this.f71310f = 20.0f;
    }

    public void f() {
        if (this.f71309e.size() <= 0) {
            return;
        }
        Image imageJ = j();
        this.f71312h.setVisible(true);
        this.f71313i.setVisible(true);
        this.f71313i.toFront();
        this.f71313i.setPosition(imageJ.getX(1), imageJ.getY(1), 1);
    }

    public void g() {
        this.f71312h.setVisible(true);
    }

    public void h(a aVar) {
        Image image = this.f71309e.get(0);
        this.f71309e.remove(image);
        aVar.k(image);
        m();
        d.i().s("menu/sound/obj/sgoal.mp3").play();
    }

    public final void i(int i10, boolean z10) {
        float fMin = this.f71306b + (this.f71307c * ((i10 * Math.min(this.f71310f, 400.0f / Math.max(this.f71309e.size(), 1))) + 46.5f));
        Image image = this.f71309e.get(i10);
        if (z10) {
            image.addAction(Actions.sequence(Actions.parallel(Actions.moveToAligned(this.f71305a, fMin, 1, 0.3f, com.badlogic.gdx.math.d.f33351e), Actions.rotateTo(this.f71308d, 0.3f)), Actions.run(new RunnableC1629a())));
        } else {
            image.setRotation(this.f71308d);
            image.setPosition(this.f71305a, fMin, 1);
        }
    }

    public final Image j() {
        List<Image> list = this.f71309e;
        return list.get(list.size() - 1);
    }

    public void k(Image image) {
        this.f71309e.add(image);
        image.toFront();
        m();
    }

    public void l(a aVar) {
        if (aVar.o() <= 0) {
            aVar.f71314j = this.f71314j;
        }
        Image imageJ = j();
        this.f71309e.remove(imageJ);
        aVar.k(imageJ);
        m();
    }

    public final void m() {
        for (int i10 = 0; i10 < this.f71309e.size(); i10++) {
            i(i10, true);
        }
    }

    public void n() {
        this.f71309e.clear();
        d();
    }

    public int o() {
        return this.f71309e.size();
    }
}
