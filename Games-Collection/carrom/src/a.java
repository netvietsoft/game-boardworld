package com.mygdx.screen.carrom;

import com.badlogic.gdx.graphics.Color;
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
    public final Body f61066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f61067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f61068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Image f61069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Image f61070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Image f61071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Image f61072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Image f61073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Vector2 f61074i = new Vector2();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Vector2 f61075j = new Vector2();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f61076k;

    /* JADX INFO: renamed from: com.mygdx.screen.carrom.a$a, reason: collision with other inner class name */
    public class C1468a extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f61077a;

        public C1468a(b bVar) {
            this.f61077a = bVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0 || !a.this.f61076k) {
                return false;
            }
            a.this.f61074i.set(f10, f11);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (i10 != 0) {
                return;
            }
            a.this.f61075j.set(a.this.f61074i).sub(f10, f11);
            float fMin = Math.min(a.this.f61075j.len() / 160.0f, 1.0f);
            a.this.f61073h.setVisible(fMin < 0.3f);
            a.this.f61070e.setScale(fMin);
            a.this.f61071f.setScale(fMin);
            a.this.f61071f.setRotation(a.this.f61075j.angleDeg() - 90.0f);
            a.this.f61072g.setScale(fMin);
            a.this.f61072g.setRotation(a.this.f61075j.angleDeg() - 90.0f);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return;
            }
            a.this.R();
            if (Math.min(a.this.f61075j.len() / 160.0f, 1.0f) < 0.3f) {
                return;
            }
            if (a.this.f61075j.len() > 160.0f) {
                a.this.f61075j.m166setLength(160.0f);
            }
            a.this.f61075j.m166setLength(a.this.f61075j.len() - 40.0f);
            a.this.f61073h.setVisible(false);
            a.this.setTouchable(Touchable.disabled);
            a.this.N();
            this.f61077a.a(a.this.f61075j);
        }
    }

    public interface b {
        void a(Vector2 vector2);
    }

    public a(String str, Body body, float f10, float f11, b bVar) {
        this.f61066a = body;
        this.f61067b = f10;
        this.f61068c = f11;
        Image image = new Image(d.i().p("games/carrom/atlas0/" + str));
        this.f61069d = image;
        setSize(image.getWidth(), image.getHeight());
        setOrigin(1);
        setPosition(f10, f11, 1);
        float width = getWidth();
        float height = getHeight();
        Image image2 = new Image(d.i().p("menu/atlas0/new0/circle.png"));
        this.f61070e = image2;
        image2.setSize(350.0f, 350.0f);
        image2.setOrigin(1);
        float f12 = width / 2.0f;
        float f13 = height / 2.0f;
        image2.setPosition(f12, f13, 1);
        image2.setScale(0.0f);
        addActor(image2);
        Image image3 = new Image(d.i().p("menu/atlas0/new0/glowx.png"));
        this.f61073h = image3;
        image3.setOrigin(1);
        image3.setScale(0.7f);
        image3.setPosition(f12 + 2.0f, f13 + 2.0f, 1);
        image3.addAction(Actions.forever(Actions.parallel(Actions.sequence(Actions.alpha(0.6f, 0.6f), Actions.alpha(1.0f, 0.6f)), Actions.sequence(Actions.rotateTo(360.0f, 3.0f), Actions.rotateTo(0.0f)))));
        addActor(image3);
        image.setOrigin(1);
        addActor(image);
        Image image4 = new Image(d.i().p("menu/atlas0/new0/arrow.png"));
        this.f61071f = image4;
        image4.setOrigin(image4.getWidth() / 2.0f, 0.0f);
        image4.setPosition(f12, f13, 4);
        image4.setScale(0.0f);
        addActor(image4);
        Image image5 = new Image(d.i().p("menu/atlas0/new0/dots.png"));
        this.f61072g = image5;
        image5.setOrigin(16.0f, -180.0f);
        image5.setPosition(f12, f13 + 180.0f, 4);
        image5.setScale(0.0f);
        addActor(image5);
        Image[] imageArr = {image2, image4, image5, image3, image};
        for (int i10 = 0; i10 < 5; i10++) {
            imageArr[i10].setTouchable(Touchable.disabled);
        }
        addListener(new C1468a(bVar));
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        Image[] imageArr = {this.f61070e, this.f61071f, this.f61072g};
        for (int i10 = 0; i10 < 3; i10++) {
            imageArr[i10].addAction(Actions.scaleTo(0.0f, 0.0f, 0.1f, com.badlogic.gdx.math.d.f33347a));
        }
    }

    public final void N() {
        this.f61066a.r(O() / 100.0f, P() / 100.0f, 0.0f);
        this.f61066a.q(0.0f, 0.0f);
        this.f61066a.o(0.0f);
        this.f61066a.n(true);
    }

    public float O() {
        return getX() + (getWidth() / 2.0f);
    }

    public float P() {
        return getY() + (getHeight() / 2.0f);
    }

    public void Q(float f10, float f11) {
        this.f61066a.q(0.0f, 0.0f);
        this.f61066a.o(0.0f);
        this.f61066a.n(false);
        setTouchable(Touchable.disabled);
        clearActions();
        addAction(Actions.sequence(Actions.moveToAligned(f10, f11, 1, 0.4f, com.badlogic.gdx.math.d.R), Actions.alpha(0.0f, 0.4f), Actions.visible(false), Actions.alpha(1.0f)));
    }

    public void S() {
        clearActions();
        this.f61066a.q(0.0f, 0.0f);
        this.f61066a.o(0.0f);
        this.f61066a.n(false);
        setTouchable(Touchable.disabled);
        setVisible(false);
        R();
    }

    public void T(float f10) {
        setPosition(f10, this.f61068c, 1);
    }

    public void U(boolean z10) {
        this.f61076k = z10;
        this.f61073h.setVisible(true);
        this.f61073h.setColor(z10 ? Color.WHITE : Color.RED);
    }

    public void V() {
        if (this.f61066a.k()) {
            setPosition(this.f61066a.h().f33321x * 100.0f, this.f61066a.h().f33322y * 100.0f, 1);
            this.f61069d.setRotation(this.f61066a.d() * 57.295776f);
        }
    }

    public void start() {
        clearActions();
        setVisible(true);
        setTouchable(Touchable.enabled);
        getColor().f32883a = 0.0f;
        addAction(Actions.parallel(Actions.moveToAligned(this.f61067b, this.f61068c, 1, 0.4f, com.badlogic.gdx.math.d.f33347a), Actions.alpha(1.0f, 0.4f)));
    }
}
