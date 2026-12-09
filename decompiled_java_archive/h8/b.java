package h8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.tiktok.util.TTConst;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f65887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f65888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f65889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Image f65890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Image f65891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o7.a f65892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Label f65893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f65894h;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f65895a;

        public a(Runnable runnable) {
            this.f65895a = runnable;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            this.f65895a.run();
        }
    }

    /* JADX INFO: renamed from: h8.b$b, reason: collision with other inner class name */
    public class RunnableC1533b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f65897a;

        public RunnableC1533b(int i10) {
            this.f65897a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.K("dice_ani_" + this.f65897a);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f65899a;

        public c(Runnable runnable) {
            this.f65899a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.K("dice_" + b.this.f65894h);
            this.f65899a.run();
        }
    }

    public b(String str, boolean z10, Runnable runnable, Runnable runnable2) {
        setSize(300.0f, 180.0f);
        setTransform(false);
        n nVarP = d.i().p("games/ludo/atlas0/piece_" + str + ".png");
        Image image = new Image(d.i().p("games/ludo/atlas0/piece_glow.png"));
        this.f65888b = image;
        Image image2 = new Image(nVarP);
        this.f65887a = image2;
        image2.setOrigin(image2.getWidth() / 2.0f, 0.0f);
        image2.setPosition(0.0f, 90.0f, 8);
        image.setPosition(image2.getX() + (image2.getWidth() / 2.0f), image2.getY() + (image2.getHeight() / 2.0f), 1);
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.5f, 0.4f, dVar), Actions.alpha(1.0f, 0.4f, dVar))));
        image.setVisible(false);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        addActor(image);
        image2.setTouchable(touchable);
        addActor(image2);
        Image image3 = new Image(d.i().p("games/ludo/atlas0/slot_dice.png"));
        this.f65889c = image3;
        image3.setPosition(300.0f, 90.0f, 16);
        addActor(image3);
        image3.addListener(new a(runnable));
        Image image4 = new Image(d.i().p("menu/atlas0/xingau/dice_1.png"));
        this.f65890d = image4;
        image4.setOrigin(1);
        image4.setScale(0.8f);
        image4.setPosition(image3.getX() + (image3.getWidth() / 2.0f), image3.getY() + (image3.getHeight() / 2.0f), 1);
        image4.setTouchable(touchable);
        addActor(image4);
        Image image5 = new Image(d.i().p("menu/atlas0/hand.png"));
        this.f65891e = image5;
        image5.setScale(0.6f);
        image5.setPosition(image3.getX() + (image3.getWidth() / 2.0f), image3.getY() + (image3.getHeight() / 2.0f));
        image5.setTouchable(touchable);
        float x10 = image5.getX();
        float y10 = image5.getY();
        image5.addAction(Actions.forever(Actions.sequence(Actions.moveTo(100.0f + x10, y10, 0.4f, dVar), Actions.moveTo(x10, y10, 0.4f, dVar))));
        image5.setVisible(false);
        addActor(image5);
        n nVarP2 = d.i().p("menu/atlas0/ui/btn/btn_oran1.png");
        o7.a aVar = new o7.a(nVarP2, nVarP2.c(), nVarP2.b(), runnable2);
        this.f65892f = aVar;
        Label label = new Label(f9.c.b(TTConst.TRACK_TYPE_AUTO), new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        this.f65893g = label;
        label.setFontScale(1.4f);
        label.pack();
        label.setPosition(nVarP2.c() / 2.0f, nVarP2.b() / 2.0f, 1);
        label.setTouchable(touchable);
        aVar.addActor(label);
        aVar.K(0.7f);
        if (z10) {
            aVar.setPosition(150.0f, 130.0f, 4);
        } else {
            aVar.setPosition(150.0f, 0.0f, 2);
        }
        addActor(aVar);
        I(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(String str) {
        this.f65890d.setDrawable(new TextureRegionDrawable(d.i().p("menu/atlas0/xingau/" + str + ".png")));
    }

    public boolean G() {
        return this.f65889c.isTouchable();
    }

    public void H(int i10, Runnable runnable) {
        this.f65894h = i10;
        SequenceAction sequenceActionSequence = Actions.sequence();
        for (int i11 = 1; i11 <= 10; i11++) {
            sequenceActionSequence.addAction(Actions.run(new RunnableC1533b(i11)));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new c(runnable)));
        this.f65890d.addAction(sequenceActionSequence);
    }

    public void I(boolean z10) {
        Color colorValueOf = z10 ? Color.WHITE : Color.valueOf("666666ff");
        this.f65892f.I().setColor(colorValueOf);
        this.f65893g.setColor(colorValueOf);
    }

    public void J(boolean z10) {
        this.f65892f.setVisible(z10);
    }

    public void L(boolean z10) {
        this.f65889c.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
    }

    public void M(boolean z10) {
        this.f65891e.setVisible(z10);
    }

    public void N() {
        this.f65887a.setScale(0.0f);
        Image image = this.f65887a;
        com.badlogic.gdx.math.d.c0 c0Var = com.badlogic.gdx.math.d.O;
        image.addAction(Actions.scaleTo(1.0f, 1.0f, 0.4f, c0Var));
        this.f65888b.setVisible(true);
        this.f65888b.setScale(0.0f);
        this.f65888b.addAction(Actions.scaleTo(1.0f, 1.0f, 0.4f, c0Var));
    }

    public void O() {
        this.f65888b.setVisible(false);
    }
}
