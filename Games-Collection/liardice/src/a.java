package g8;

import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import java.util.Arrays;
import java.util.Comparator;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[][] f65545i = {new float[]{123.0f, 54.0f}, new float[]{336.0f, 45.0f}, new float[]{255.0f, 147.0f}, new float[]{441.0f, 135.0f}, new float[]{78.0f, 174.0f}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f65546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f65547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image[] f65548c = new Image[5];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f65549d = new int[5];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f65551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f65552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f65553h;

    /* JADX INFO: renamed from: g8.a$a, reason: collision with other inner class name */
    public class C1529a implements Comparator<Image> {
        public C1529a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Image image, Image image2) {
            return Float.compare(image2.getY(), image.getY());
        }
    }

    public a(String str) {
        setSize(651.0f, 840.0f);
        Actor image = new Image(d.i().p("games/liardice/atlas0/shadow_cup.png"));
        image.setPosition(325.5f, 0.0f, 4);
        addActor(image);
        for (int i10 = 0; i10 < 5; i10++) {
            this.f65548c[i10] = new Image(d.i().p("games/liardice/atlas0/dice/xroll_1.png"));
            Image image2 = this.f65548c[i10];
            float[] fArr = f65545i[i10];
            image2.setPosition(fArr[0], fArr[1]);
        }
        Actor[] actorArr = (Image[]) this.f65548c.clone();
        Arrays.sort(actorArr, new C1529a());
        for (Actor actor : actorArr) {
            addActor(actor);
        }
        Image image3 = new Image(d.i().p("games/liardice/atlas0/cup_" + str + ".png"));
        this.f65546a = image3;
        addActor(image3);
        Image image4 = new Image(d.i().p("games/liardice/atlas0/hand.png"));
        this.f65547b = image4;
        image4.setPosition(475.5f, 200.0f, 1);
        image4.setTouchable(Touchable.disabled);
        float x10 = image4.getX();
        float y10 = image4.getY();
        image4.addAction(Actions.forever(Actions.sequence(Actions.moveTo(x10 + 100.0f, y10 - 100.0f, 0.4f), Actions.moveTo(x10, y10, 0.4f))));
        image4.setVisible(false);
        addActor(image4);
    }

    public int F(int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f65550e; i12++) {
            int i13 = this.f65549d[i12];
            if (i13 == 1 || i13 == i10) {
                i11++;
            }
        }
        return i11;
    }

    public void G() {
        this.f65551f = getX();
        this.f65552g = getY();
    }

    public void H() {
        this.f65553h = true;
        this.f65547b.setVisible(false);
        this.f65546a.clearActions();
        this.f65546a.addAction(Actions.moveTo(0.0f, 600.0f, 0.6f));
    }

    public void I() {
        this.f65553h = false;
        clearActions();
        setPosition(this.f65551f, this.f65552g);
        this.f65546a.clearActions();
        this.f65546a.setPosition(0.0f, 0.0f);
        this.f65547b.setVisible(false);
    }

    public void J() {
        clearActions();
        SequenceAction sequenceActionSequence = Actions.sequence();
        for (int i10 = 0; i10 < 6; i10++) {
            sequenceActionSequence.addAction(Actions.moveTo(this.f65551f + f.s(10.0f, 50.0f), this.f65552g, 0.1f));
            sequenceActionSequence.addAction(Actions.moveTo(this.f65551f + f.s(-50.0f, -10.0f), this.f65552g, 0.1f));
        }
        sequenceActionSequence.addAction(Actions.moveTo(this.f65551f, this.f65552g, 0.1f));
        addAction(sequenceActionSequence);
    }

    public void K(int i10) {
        this.f65550e = i10;
        int i11 = 0;
        while (i11 < 5) {
            this.f65548c[i11].setVisible(i11 < i10);
            i11++;
        }
    }

    public void L() {
        for (int i10 = 0; i10 < this.f65550e; i10++) {
            this.f65549d[i10] = f.u(1, 6);
            this.f65548c[i10].setDrawable(new TextureRegionDrawable(d.i().p("games/liardice/atlas0/dice/xroll_" + this.f65549d[i10] + ".png")));
        }
    }

    public void M() {
        this.f65547b.setVisible(true);
    }

    public void o() {
        this.f65553h = false;
        this.f65546a.clearActions();
        this.f65546a.addAction(Actions.moveTo(0.0f, 0.0f, 0.4f));
    }

    public void toggle() {
        clearActions();
        setPosition(this.f65551f, this.f65552g);
        if (this.f65553h) {
            o();
        } else {
            H();
        }
    }
}
