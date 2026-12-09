package com.mygdx.screen.sorry;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.ironsource.Fc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f62192k = {"1", "2", "3", "4", CampaignEx.CLICKMODE_ON, Fc.f47738e, "8", "10", "11", "12", "13"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f62193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f62194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f62195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f62196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<String> f62197e = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Image[] f62198f = new Image[2];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f62199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Image f62200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f62201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f62202j;

    /* JADX INFO: renamed from: com.mygdx.screen.sorry.a$a, reason: collision with other inner class name */
    public class C1492a extends ClickListener {
        public C1492a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            a.this.G();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q7.d.i().s("games/sorry/sound/flip_card.ogg").play();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f62205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f62206b;

        public c(Image image, String str) {
            this.f62205a = image;
            this.f62206b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f62205a.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/sorry/atlas0/cards/" + this.f62206b + ".png")));
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f62208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f62209b;

        public d(Image image, String str) {
            this.f62208a = image;
            this.f62209b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f62208a.setVisible(false);
            a.this.f62202j = false;
            if (a.this.f62201i != null) {
                a.this.f62201i.a(this.f62209b);
            }
        }
    }

    public interface e {
        void a(String str);
    }

    public a(float f10, float f11) {
        this.f62193a = f10;
        this.f62194b = f11;
        float f12 = ((f10 / 2.0f) - 80.0f) - 125.0f;
        this.f62195c = f12;
        float f13 = f11 / 2.0f;
        this.f62196d = f13;
        setTransform(false);
        Actor image = new Image(q7.d.i().p("games/sorry/atlas0/cards/back.png"));
        image.setOrigin(1);
        image.setPosition(f12, f13);
        addActor(image);
        for (int i10 = 0; i10 < this.f62198f.length; i10++) {
            Actor image2 = new Image(q7.d.i().p("games/sorry/atlas0/cards/back.png"));
            image2.setOrigin(1);
            image2.setPosition(this.f62195c, this.f62196d);
            image2.setTouchable(Touchable.disabled);
            image2.setVisible(false);
            addActor(image2);
            this.f62198f[i10] = image2;
        }
        Image image3 = new Image(q7.d.i().p("menu/atlas0/hand.png"));
        this.f62200h = image3;
        image3.setOrigin(10);
        image3.setScale(0.6f);
        image3.setPosition(this.f62195c + 62.5f, this.f62196d + 89.0f, 10);
        Touchable touchable = Touchable.disabled;
        image3.setTouchable(touchable);
        float x10 = image3.getX();
        float y10 = image3.getY();
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image3.addAction(Actions.forever(Actions.sequence(Actions.moveTo(100.0f + x10, y10, 0.4f, dVar), Actions.moveTo(x10, y10, 0.4f, dVar))));
        image3.setVisible(false);
        addActor(image3);
        addListener(new C1492a());
        setTouchable(touchable);
        H();
    }

    public void G() {
        if (this.f62202j) {
            return;
        }
        this.f62202j = true;
        this.f62200h.setVisible(false);
        setTouchable(Touchable.disabled);
        if (this.f62197e.f33589b <= 0) {
            H();
        }
        com.badlogic.gdx.utils.b<String> bVar = this.f62197e;
        String strT = bVar.t(bVar.f33589b - 1);
        Image[] imageArr = this.f62198f;
        int i10 = this.f62199g;
        Image image = imageArr[i10];
        Image image2 = imageArr[1 - i10];
        this.f62199g = 1 - i10;
        image.clearActions();
        image.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/sorry/atlas0/cards/back.png")));
        image.setScale(1.0f);
        image.setPosition(this.f62195c, this.f62196d);
        image.setVisible(true);
        image.toFront();
        image.addAction(Actions.sequence(Actions.moveToAligned(this.f62193a / 2.0f, (this.f62194b / 2.0f) - 100.0f, 1, 0.4f), Actions.run(new b()), Actions.scaleTo(0.0f, 1.0f, 0.2f), Actions.run(new c(image, strT)), Actions.scaleTo(1.0f, 1.0f, 0.2f), Actions.delay(0.4f), Actions.moveToAligned(this.f62195c + 125.0f + 150.0f, this.f62196d + 89.0f, 8, 0.4f), Actions.run(new d(image2, strT))));
    }

    public final void H() {
        this.f62197e.clear();
        for (int i10 = 0; i10 < 4; i10++) {
            for (String str : f62192k) {
                this.f62197e.a(str);
            }
        }
        this.f62197e.a("1");
        this.f62197e.B();
    }

    public void I(e eVar) {
        this.f62201i = eVar;
    }

    public void reset() {
        H();
        this.f62200h.setVisible(false);
        this.f62199g = 0;
        for (Image image : this.f62198f) {
            image.clearActions();
            image.setVisible(false);
            image.setScale(1.0f);
            image.setPosition(this.f62195c, this.f62196d);
        }
    }

    public void show() {
        this.f62200h.setVisible(true);
        this.f62200h.toFront();
        setTouchable(Touchable.enabled);
    }
}
