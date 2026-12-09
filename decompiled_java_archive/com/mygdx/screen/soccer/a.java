package com.mygdx.screen.soccer;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Body f62092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f62093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f62094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Image f62095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Image f62096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Image f62097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Image f62098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Image f62099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Vector2 f62100i = new Vector2();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Vector2 f62101j = new Vector2();

    /* JADX INFO: renamed from: com.mygdx.screen.soccer.a$a, reason: collision with other inner class name */
    public class C1489a extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f62102a;

        public C1489a(b bVar) {
            this.f62102a = bVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            a.this.f62100i.set(f10, f11);
            a aVar = a.this;
            aVar.localToStageCoordinates(aVar.f62100i);
            a.this.toFront();
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (i10 != 0) {
                return;
            }
            a.this.f62101j.set(a.this.f62100i).sub(a.this.localToStageCoordinates(new Vector2(f10, f11)));
            float fMin = Math.min(a.this.f62101j.len() / 200.0f, 1.0f);
            a.this.f62099h.setVisible(fMin < 0.3f);
            a.this.f62096e.setScale(fMin);
            a.this.f62097f.setScale(fMin);
            a.this.f62097f.setRotation(a.this.f62101j.angleDeg() - 90.0f);
            a.this.f62098g.setScale(fMin);
            a.this.f62098g.setRotation(a.this.f62101j.angleDeg() - 90.0f);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return;
            }
            a.this.K();
            if (Math.min(a.this.f62101j.len() / 200.0f, 1.0f) < 0.3f) {
                return;
            }
            if (a.this.f62101j.len() > 200.0f) {
                a.this.f62101j.m166setLength(200.0f);
            }
            a.this.f62101j.m166setLength(a.this.f62101j.len() - 40.0f);
            b bVar = this.f62102a;
            a aVar = a.this;
            bVar.a(aVar, aVar.f62101j);
        }
    }

    public interface b {
        void a(a aVar, Vector2 vector2);
    }

    public a(String str, Body body, float f10, float f11, b bVar) {
        this.f62092a = body;
        this.f62093b = f10;
        this.f62094c = f11;
        Image image = new Image(d.i().p("games/soccer/atlas0/" + str));
        this.f62095d = image;
        setSize(image.getWidth(), image.getHeight());
        setOrigin(1);
        float width = getWidth();
        float height = getHeight();
        Image image2 = new Image(d.i().p("menu/atlas0/new0/circle.png"));
        this.f62096e = image2;
        image2.setSize(350.0f, 350.0f);
        image2.setOrigin(1);
        float f12 = width / 2.0f;
        float f13 = height / 2.0f;
        image2.setPosition(f12, f13, 1);
        image2.setScale(0.0f);
        addActor(image2);
        Image image3 = new Image(d.i().p("menu/atlas0/new0/glowx.png"));
        this.f62099h = image3;
        image3.setOrigin(1);
        image3.setScale(0.9f);
        image3.setPosition(f12, f13, 1);
        image3.addAction(Actions.forever(Actions.parallel(Actions.sequence(Actions.alpha(0.6f, 0.6f), Actions.alpha(1.0f, 0.6f)), Actions.sequence(Actions.rotateTo(360.0f, 3.0f), Actions.rotateTo(0.0f)))));
        image3.setVisible(false);
        addActor(image3);
        image.setOrigin(1);
        addActor(image);
        Image image4 = new Image(d.i().p("menu/atlas0/new0/arrow.png"));
        this.f62097f = image4;
        image4.setOrigin(image4.getWidth() / 2.0f, 0.0f);
        image4.setPosition(f12, f13, 4);
        image4.setScale(0.0f);
        addActor(image4);
        Image image5 = new Image(d.i().p("menu/atlas0/new0/dots.png"));
        this.f62098g = image5;
        image5.setOrigin(16.0f, -180.0f);
        image5.setPosition(f12, f13 + 180.0f, 4);
        image5.setScale(0.0f);
        addActor(image5);
        Image[] imageArr = {image2, image4, image5, image3};
        for (int i10 = 0; i10 < 4; i10++) {
            imageArr[i10].setTouchable(Touchable.disabled);
        }
        Image image6 = this.f62095d;
        Touchable touchable = Touchable.disabled;
        image6.setTouchable(touchable);
        addListener(new C1489a(bVar));
        setTouchable(touchable);
    }

    public void K() {
        Image[] imageArr = {this.f62096e, this.f62097f, this.f62098g};
        for (int i10 = 0; i10 < 3; i10++) {
            imageArr[i10].addAction(Actions.scaleTo(0.0f, 0.0f, 0.1f, com.badlogic.gdx.math.d.f33347a));
        }
    }

    public void L(float f10) {
        this.f62092a.q(0.0f, 0.0f);
        this.f62092a.o(0.0f);
        this.f62092a.r(this.f62093b / f10, this.f62094c / f10, 0.0f);
        this.f62092a.p(false);
        N();
    }

    public void M(float f10) {
        setPosition(this.f62092a.h().f33321x * f10, this.f62092a.h().f33322y * f10, 1);
        this.f62095d.setRotation(this.f62092a.d() * 57.295776f);
    }

    public void N() {
        this.f62099h.setVisible(false);
        setTouchable(Touchable.disabled);
        K();
    }

    public void O() {
        this.f62099h.setVisible(true);
        setTouchable(Touchable.enabled);
    }
}
