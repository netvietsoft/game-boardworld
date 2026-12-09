package com.mygdx.screen.crokinole;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Body f61143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f61145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f61146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Image f61147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Image f61148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Image f61149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Image f61150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Image f61151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Label f61152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Vector2 f61153k = new Vector2();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Vector2 f61154l = new Vector2();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f61155m;

    /* JADX INFO: renamed from: com.mygdx.screen.crokinole.a$a, reason: collision with other inner class name */
    public class C1470a extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f61156a;

        public C1470a(b bVar) {
            this.f61156a = bVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            a.this.f61153k.set(f10, f11);
            a aVar = a.this;
            aVar.localToStageCoordinates(aVar.f61153k);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (i10 != 0) {
                return;
            }
            a.this.f61154l.set(a.this.f61153k).sub(a.this.localToStageCoordinates(new Vector2(f10, f11)));
            float fMin = Math.min(a.this.f61154l.len() / 200.0f, 1.0f);
            a.this.f61151i.setVisible(fMin < 0.3f);
            a.this.f61148f.setScale(fMin);
            a.this.f61149g.setScale(fMin);
            a.this.f61149g.setRotation(a.this.f61154l.angleDeg() - 90.0f);
            a.this.f61150h.setScale(fMin);
            a.this.f61150h.setRotation(a.this.f61154l.angleDeg() - 90.0f);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return;
            }
            a.this.M();
            if (Math.min(a.this.f61154l.len() / 200.0f, 1.0f) < 0.3f) {
                return;
            }
            if (a.this.f61154l.len() > 200.0f) {
                a.this.f61154l.m166setLength(200.0f);
            }
            a.this.f61154l.m166setLength(a.this.f61154l.len() - 40.0f);
            a.this.setTouchable(Touchable.disabled);
            b bVar = this.f61156a;
            a aVar = a.this;
            bVar.a(aVar, aVar.f61154l);
        }
    }

    public interface b {
        void a(a aVar, Vector2 vector2);
    }

    public a(int i10, String str, Body body, b bVar) {
        this.f61144b = i10;
        this.f61143a = body;
        setSize(50.0f, 50.0f);
        setOrigin(1);
        Image image = new Image(d.i().p("menu/atlas0/new0/circle.png"));
        this.f61148f = image;
        image.setSize(530.0f, 530.0f);
        image.setOrigin(1);
        image.setPosition(25.0f, 25.0f, 1);
        image.setScale(0.0f);
        addActor(image);
        Image image2 = new Image(d.i().p("menu/atlas0/new0/" + str));
        this.f61147e = image2;
        image2.setOrigin(1);
        image2.setScale(0.6f);
        image2.setPosition(25.0f, 25.0f, 1);
        addActor(image2);
        Image image3 = new Image(d.i().p("menu/atlas0/new0/arrow.png"));
        this.f61149g = image3;
        image3.setOrigin(image3.getWidth() / 2.0f, 0.0f);
        image3.setPosition(25.0f, 25.0f, 4);
        image3.setScale(0.0f);
        addActor(image3);
        Image image4 = new Image(d.i().p("menu/atlas0/new0/dots.png"));
        this.f61150h = image4;
        image4.setOrigin(16.0f, -180.0f);
        image4.setPosition(25.0f, 205.0f, 4);
        image4.setScale(0.0f);
        addActor(image4);
        Image image5 = new Image(d.i().p("menu/atlas0/new0/glowx.png"));
        this.f61151i = image5;
        image5.setOrigin(1);
        image5.setScale(0.7f);
        image5.setPosition(27.0f, 27.0f, 1);
        image5.addAction(Actions.forever(Actions.parallel(Actions.sequence(Actions.alpha(0.6f, 0.6f), Actions.alpha(1.0f, 0.6f)), Actions.sequence(Actions.rotateTo(360.0f, 3.0f), Actions.rotateTo(0.0f)))));
        image5.setVisible(false);
        addActor(image5);
        Label label = new Label("", new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        this.f61152j = label;
        label.setAlignment(1);
        label.getColor().f32883a = 0.0f;
        addActor(label);
        Image[] imageArr = {image, image3, image4, image5};
        for (int i11 = 0; i11 < 4; i11++) {
            imageArr[i11].setTouchable(Touchable.disabled);
        }
        Image image6 = this.f61147e;
        Touchable touchable = Touchable.disabled;
        image6.setTouchable(touchable);
        this.f61152j.setTouchable(touchable);
        addListener(new C1470a(bVar));
        setTouchable(touchable);
    }

    public void K() {
        this.f61154l.m169setZero();
        this.f61148f.setScale(0.0f);
        this.f61149g.setScale(0.0f);
        this.f61150h.setScale(0.0f);
        this.f61151i.setVisible(false);
        setTouchable(Touchable.enabled);
        toFront();
    }

    public void L() {
        this.f61143a.q(0.0f, 0.0f);
        this.f61143a.o(0.0f);
        this.f61143a.n(false);
    }

    public void M() {
        Image[] imageArr = {this.f61148f, this.f61149g, this.f61150h};
        for (int i10 = 0; i10 < 3; i10++) {
            imageArr[i10].addAction(Actions.scaleTo(0.0f, 0.0f, 0.1f, com.badlogic.gdx.math.d.f33347a));
        }
        this.f61151i.setVisible(false);
    }

    public void N(Vector2 vector2, float f10) {
        this.f61143a.n(true);
        this.f61143a.r(getX(1) / f10, getY(1) / f10, 0.0f);
        this.f61143a.q(0.0f, 0.0f);
        this.f61143a.o(0.0f);
        this.f61143a.p(true);
        Body body = this.f61143a;
        body.a((vector2.f33321x * 2.0f) / 60.0f, (vector2.f33322y * 2.0f) / 60.0f, body.j().f33321x, this.f61143a.j().f33322y, true);
    }

    public void O(int i10) {
        this.f61155m = i10;
        this.f61152j.setText("+" + i10);
        this.f61152j.pack();
        this.f61152j.setPosition(25.0f, 0.0f, 4);
        this.f61152j.getColor().f32883a = 0.0f;
        float y10 = this.f61152j.getY();
        this.f61152j.clearActions();
        Label label = this.f61152j;
        label.addAction(Actions.sequence(Actions.parallel(Actions.moveTo(label.getX(), y10 + 60.0f, 0.6f, com.badlogic.gdx.math.d.f33347a), Actions.alpha(1.0f, 0.4f)), Actions.delay(1.0f), Actions.alpha(0.0f, 0.4f)));
    }

    public void P(float f10) {
        if (this.f61143a.k()) {
            setPosition(this.f61143a.h().f33321x * f10, this.f61143a.h().f33322y * f10, 1);
            this.f61147e.setRotation(this.f61143a.d() * 57.295776f);
        }
    }

    public void reset() {
        this.f61155m = 0;
        clearActions();
        setVisible(true);
        setRotation(0.0f);
        this.f61147e.setRotation(0.0f);
        setTouchable(Touchable.disabled);
        M();
        this.f61151i.setVisible(false);
        this.f61152j.getColor().f32883a = 0.0f;
        if (this.f61143a.k()) {
            L();
        }
        setPosition(this.f61145c, this.f61146d, 1);
    }
}
