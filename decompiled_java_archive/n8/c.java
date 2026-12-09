package n8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.DelayAction;
import com.badlogic.gdx.scenes.scene2d.actions.MoveToAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f68334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f68335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<n8.b> f68336c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<n8.b>[] f68337d = new List[14];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f68339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Image f68340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Group f68341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Label f68342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f68343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f68344k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f68345l;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n8.b f68346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f68347b;

        public a(n8.b bVar, c cVar) {
            this.f68346a = bVar;
            this.f68347b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            n8.b.G(this.f68346a, this.f68347b);
            this.f68346a.addAction(Actions.parallel(c.K(250.0f, 100.0f, 0.4f), Actions.rotateTo(f.s(0.0f, 180.0f), 0.4f), Actions.scaleTo(0.6f, 0.6f, 0.4f)));
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.U();
        }
    }

    /* JADX INFO: renamed from: n8.c$c, reason: collision with other inner class name */
    public class RunnableC1563c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n8.b f68350a;

        public RunnableC1563c(n8.b bVar) {
            this.f68350a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f68350a.o(true, 1.0f);
        }
    }

    public class d implements Comparator<n8.b> {
        public d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(n8.b bVar, n8.b bVar2) {
            return Integer.compare(bVar.f68331c, bVar2.f68331c);
        }
    }

    public c(boolean z10, String str, float f10, float f11) {
        this.f68334a = z10;
        this.f68335b = str;
        setSize(500.0f, 200.0f);
        setOrigin(1);
        int i10 = 0;
        while (true) {
            List<n8.b>[] listArr = this.f68337d;
            if (i10 >= listArr.length) {
                Image image = new Image(q7.d.i().p("menu/atlas0/hand.png"));
                this.f68340g = image;
                image.setOrigin(1);
                image.setScale(0.6f);
                image.setVisible(false);
                Touchable touchable = Touchable.disabled;
                image.setTouchable(touchable);
                addActor(image);
                Group group = new Group();
                this.f68341h = group;
                Image image2 = new Image(q7.d.i().p("games/oldmaid/texture/pieces/piece_" + str + ".png"));
                group.setSize(image2.getWidth(), image2.getHeight());
                group.setOrigin(group.getWidth() / 2.0f, 0.0f);
                group.addActor(image2);
                Image image3 = new Image(q7.d.i().p("menu/atlas0/new0/bar_c4.png"));
                image3.setSize(200.0f, 80.0f);
                image3.setPosition(group.getWidth() / 2.0f, -10.0f, 2);
                group.addActor(image3);
                Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
                this.f68342i = label;
                label.setFontScale(0.8f);
                group.addActor(label);
                group.setRotation(f10);
                group.setPosition(250.0f, f11, 4);
                group.setScale(0.0f);
                group.setTouchable(touchable);
                addActor(group);
                return;
            }
            listArr[i10] = new ArrayList();
            i10++;
        }
    }

    public static MoveToAction K(float f10, float f11, float f12) {
        MoveToAction moveToAction = (MoveToAction) Actions.action(MoveToAction.class);
        moveToAction.setPosition(f10, f11, 1);
        moveToAction.setDuration(f12);
        return moveToAction;
    }

    public void F(n8.b bVar, float f10) {
        this.f68336c.add(bVar);
        this.f68337d[bVar.f68330b].add(bVar);
        bVar.addAction(Actions.sequence(Actions.delay(f10), Actions.run(new a(bVar, this))));
    }

    public void G() {
        if (N()) {
            this.f68339f.run();
        }
    }

    public void H() {
        for (int i10 = 0; i10 < this.f68336c.size(); i10++) {
            this.f68336c.get(i10).addAction(Actions.rotateTo(0.0f, 0.4f));
        }
        addAction(Actions.sequence(Actions.delay(0.5f), Actions.run(new b())));
    }

    public List<n8.b> I() {
        for (int i10 = 1; i10 <= 13; i10++) {
            List<n8.b> listO = O(this.f68337d[i10]);
            if (listO != null) {
                return listO;
            }
        }
        return null;
    }

    public void J() {
        this.f68343j = getX();
        this.f68344k = getY();
        this.f68345l = getRotation();
    }

    public void L() {
        addAction(Actions.parallel(Actions.moveTo(this.f68343j, this.f68344k, 0.6f), Actions.rotateTo(this.f68345l, 0.6f)));
    }

    public void M(float f10, float f11) {
        Vector2 vector2StageToLocalCoordinates = getParent().stageToLocalCoordinates(new Vector2(f10, f11));
        addAction(Actions.parallel(Actions.moveToAligned(vector2StageToLocalCoordinates.f33321x, vector2StageToLocalCoordinates.f33322y, 1, 0.6f), Actions.rotateTo(0.0f, 0.6f)));
    }

    public boolean N() {
        return this.f68336c.size() <= 0;
    }

    public final List<n8.b> O(List<n8.b> list) {
        if (list.size() < 2) {
            return null;
        }
        if (!this.f68338e) {
            return Arrays.asList(list.get(0), list.get(1));
        }
        Collections.sort(list, new d());
        if (list.get(0).f68331c == 0 && list.get(1).f68331c == 1) {
            return Arrays.asList(list.get(0), list.get(1));
        }
        if (list.get(0).f68331c == 2 && list.get(1).f68331c == 3) {
            return Arrays.asList(list.get(0), list.get(1));
        }
        if (list.size() == 3 && list.get(1).f68331c == 2 && list.get(2).f68331c == 3) {
            return Arrays.asList(list.get(1), list.get(2));
        }
        return null;
    }

    public n8.b P() {
        List<n8.b> list = this.f68336c;
        n8.b bVar = list.get(f.u(0, list.size() - 1));
        Q(bVar);
        return bVar;
    }

    public void Q(n8.b bVar) {
        this.f68336c.remove(bVar);
        this.f68337d[bVar.f68330b].remove(bVar);
    }

    public void R(boolean z10) {
        this.f68338e = z10;
        this.f68336c.clear();
        int i10 = 0;
        while (true) {
            List<n8.b>[] listArr = this.f68337d;
            if (i10 >= listArr.length) {
                this.f68341h.setScale(0.0f);
                this.f68340g.setVisible(false);
                clearActions();
                setPosition(this.f68343j, this.f68344k);
                setRotation(this.f68345l);
                return;
            }
            listArr[i10].clear();
            i10++;
        }
    }

    public void S() {
        if (!this.f68334a || this.f68336c.size() <= 0) {
            return;
        }
        this.f68336c.get(0).o(true, 1.0f);
    }

    public void T() {
        Collections.shuffle(this.f68336c);
        for (int i10 = 0; i10 < this.f68336c.size(); i10++) {
            this.f68336c.get(i10).addAction(Actions.rotateTo(0.0f, 0.2f, com.badlogic.gdx.math.d.f33351e));
        }
    }

    public final void U() {
        for (int i10 = 0; i10 < this.f68336c.size(); i10++) {
            n8.b bVar = this.f68336c.get(i10);
            bVar.toBack();
            bVar.setOrigin(bVar.getWidth() / 2.0f, -100.0f);
            bVar.setY(10.0f);
            float size = (((i10 - (this.f68336c.size() / 2)) - (this.f68336c.size() % 2)) * 10.0f) + 5.0f;
            if (this.f68334a) {
                DelayAction delayActionDelay = Actions.delay(i10 * 0.05f);
                com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33351e;
                bVar.addAction(Actions.sequence(delayActionDelay, Actions.parallel(Actions.rotateTo(size, 0.4f, dVar), Actions.scaleTo(1.0f, 1.0f, 0.4f, dVar), Actions.moveBy(0.0f, -100.0f, 0.4f, dVar))));
            } else {
                bVar.addAction(Actions.sequence(Actions.delay(i10 * 0.05f), Actions.parallel(Actions.rotateTo(size, 0.4f, com.badlogic.gdx.math.d.f33351e), Actions.run(new RunnableC1563c(bVar)))));
            }
        }
    }

    public void V(float f10) {
        for (int i10 = 0; i10 < this.f68336c.size(); i10++) {
            n8.b bVar = this.f68336c.get(i10);
            bVar.toBack();
            bVar.addAction(Actions.rotateTo((((i10 - (this.f68336c.size() / 2)) - (this.f68336c.size() % 2)) * f10) + (f10 / 2.0f), 0.4f, com.badlogic.gdx.math.d.f33351e));
        }
    }

    public void W(n8.b bVar) {
        this.f68336c.add(bVar);
        this.f68337d[bVar.f68330b].add(bVar);
    }

    public void X(int i10) {
        this.f68342i.setText(f9.c.b(new String[]{"1st", "2nd", "3rd", "4th"}[Math.min(i10, 4) - 1]));
        this.f68342i.pack();
        if (this.f68342i.getPrefWidth() > 130.0f) {
            Label label = this.f68342i;
            label.setFontScale(104.0f / label.getPrefWidth());
            this.f68342i.pack();
        }
        this.f68342i.setPosition(getWidth() / 2.0f, -50.0f, 1);
        q7.d.i().s("menu/sound/obj/completed.mp3").play();
        this.f68341h.addAction(Actions.scaleTo(1.0f, 1.0f, 0.4f, com.badlogic.gdx.math.d.O));
    }
}
