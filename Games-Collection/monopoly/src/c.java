package k8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public class c extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Label f66768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Image f66769d;

    public class a extends InputListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            c.this.F(f10);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            c.this.F(f10);
        }
    }

    public c(String str) {
        setSize(350.0f, 250.0f);
        Actor image = new Image(q7.d.i().p("games/monopoly/atlas0/card/slot_cash.png"));
        image.setSize(350.0f, 250.0f);
        addActor(image);
        Image image2 = new Image(q7.d.i().p("games/monopoly/atlas0/auction/slide_track.png"));
        image2.setWidth(300.0f);
        Group group = new Group();
        group.setSize(380.0f, 90.0f);
        group.setPosition(-12.0f, ((image2.getHeight() / 2.0f) + 56.0f) - 45.0f);
        image2.setPosition(40.0f, 45.0f - (image2.getHeight() / 2.0f));
        group.addActor(image2);
        Image image3 = new Image(q7.d.i().p("games/monopoly/atlas0/icon_cash.png"));
        this.f66769d = image3;
        image3.setPosition(40.0f, 45.0f, 1);
        this.f66769d.setTouchable(Touchable.disabled);
        group.addActor(this.f66769d);
        group.addListener(new a());
        addActor(group);
        Group groupC = h.c(0);
        groupC.setPosition(143.0f, 122.0f);
        addActor(groupC);
        this.f66768c = (Label) groupC.getChildren().get(1);
        Actor label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("ffff66ff")));
        label.setSize(120.0f, 40.0f);
        label.setPosition(15.0f, 144.0f);
        addActor(label);
    }

    public final void F(float f10) {
        float fE = com.badlogic.gdx.math.f.e(f10 - 40.0f, 0.0f, 300.0f);
        this.f66769d.setX(40.0f + fE, 1);
        this.f66766a = (int) ((this.f66767b * fE) / 300.0f);
        this.f66768c.setText("$" + this.f66766a);
    }

    public void G(int i10) {
        this.f66767b = i10;
        this.f66766a = 0;
        this.f66769d.setX(40.0f, 1);
        this.f66768c.setText("$0");
    }
}
