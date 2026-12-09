package com.mygdx.screen.monopoly;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes5.dex */
public class f extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.a f61616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f61620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Image f61621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Image f61622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Image f61623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Group f61624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Image[] f61625k = new Image[5];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f61626l;

    public class a extends ClickListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            Runnable runnable = f.this.f61626l;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public f(int i10) {
        this.f61615a = i10;
        d.a aVar = d.f61574b[i10];
        this.f61616b = aVar;
        int iB = d.b(i10);
        this.f61617c = iB;
        if (iB == 0) {
            o();
        } else {
            G();
        }
        setPosition(aVar.f61580f, aVar.f61581g);
        addListener(new a());
    }

    public final void F(boolean z10) {
        String str = this.f61616b.f61575a;
        boolean z11 = true;
        boolean z12 = str.equals("chance") || str.equals("chest");
        if (!str.equals(FirebaseAnalytics.Param.TAX) && !str.equals("station")) {
            z11 = false;
        }
        if (!z12) {
            String str2 = "$" + this.f61616b.f61576b;
            if (str.equals(FirebaseAnalytics.Param.TAX)) {
                str2 = f9.c.b("pay") + " " + str2;
            }
            Label label = new Label(str2, new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("333333ff")));
            N(label, z11 ? 0.6f : 0.7f, 36.0f);
            label.setPosition(z10 ? 171.0f : 4.0f, 34.5f, z10 ? 20 : 12);
            addActor(label);
        }
        if (str.equals(FirebaseAnalytics.Param.TAX)) {
            str = "tax1";
        }
        Label label2 = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("666666ff")));
        N(label2, z11 ? 0.5f : 0.6f, 31.0f);
        if (z12) {
            label2.setPosition(z10 ? 171.0f : 4.0f, 38.5f, z10 ? 16 : 8);
        } else {
            label2.setPosition(z10 ? 171.0f : 4.0f, 38.5f, z10 ? 18 : 10);
        }
        addActor(label2);
    }

    public final void G() {
        setSize(175.0f, 77.0f);
        setOrigin(1);
        int i10 = this.f61617c;
        if (i10 == 1) {
            setRotation(90.0f);
        } else if (i10 == 3) {
            setRotation(-90.0f);
        }
        int i11 = 4;
        boolean z10 = this.f61617c == 4;
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/board/box.png"));
        this.f61621g = image;
        if (z10) {
            image.setOrigin(1);
            this.f61621g.setRotation(180.0f);
        }
        Image image2 = this.f61621g;
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        addActor(this.f61621g);
        H(z10);
        F(z10);
        Image image3 = new Image(q7.d.i().p("games/monopoly/atlas0/mark/mark1.png"));
        this.f61622h = image3;
        image3.setOrigin(1);
        if (z10) {
            this.f61622h.setRotation(90.0f);
            this.f61622h.setPosition(-2.0f, 38.5f, 16);
        } else {
            this.f61622h.setRotation(-90.0f);
            this.f61622h.setPosition(177.0f, 38.5f, 8);
        }
        this.f61622h.setVisible(false);
        this.f61622h.setTouchable(touchable);
        addActor(this.f61622h);
        Group group = new Group();
        this.f61624j = group;
        group.setSize(40.0f, 76.0f);
        this.f61624j.setOrigin(1);
        int i12 = this.f61617c;
        if (i12 == 1) {
            this.f61624j.setRotation(-90.0f);
        } else if (i12 == 3) {
            this.f61624j.setRotation(90.0f);
        }
        this.f61624j.setPosition(z10 ? 0.0f : 175.0f, 38.5f, z10 ? 8 : 16);
        this.f61624j.setTouchable(touchable);
        this.f61624j.setVisible(d.c(this.f61616b.f61575a));
        addActor(this.f61624j);
        int i13 = 0;
        while (i13 < i11) {
            this.f61625k[i13] = new Image(q7.d.i().p("games/monopoly/atlas0/board/house.png"));
            this.f61625k[i13].setOrigin(1);
            this.f61625k[i13].setVisible(false);
            this.f61624j.addActor(this.f61625k[i13]);
            i13++;
            i11 = i11;
        }
        int i14 = i11;
        this.f61625k[i14] = new Image(q7.d.i().p("games/monopoly/atlas0/board/hotel.png"));
        this.f61625k[i14].setOrigin(1);
        this.f61625k[i14].setVisible(false);
        this.f61624j.addActor(this.f61625k[i14]);
        Image image4 = new Image(q7.d.i().p("games/monopoly/atlas0/mortgaged.png"));
        this.f61623i = image4;
        image4.setSize(55.0f, 55.0f);
        this.f61623i.setOrigin(1);
        int i15 = this.f61617c;
        if (i15 == 1) {
            this.f61623i.setRotation(-90.0f);
        } else if (i15 == 3) {
            this.f61623i.setRotation(90.0f);
        }
        this.f61623i.setPosition(z10 ? 0.0f : 175.0f, 38.5f, z10 ? 8 : 16);
        this.f61623i.setVisible(false);
        this.f61623i.setTouchable(Touchable.disabled);
        addActor(this.f61623i);
    }

    public final void H(boolean z10) {
        String string;
        boolean z11;
        String str = this.f61616b.f61575a;
        if (d.c(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append("board/box_");
            sb.append(d.a(str));
            sb.append(d.a(str).equals("brown") ? ".jpg" : ".png");
            string = sb.toString();
            z11 = false;
        } else {
            string = "board/icon_" + str + ".png";
            z11 = true;
        }
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/" + string));
        image.setOrigin(1);
        if (z11) {
            int i10 = this.f61617c;
            if (i10 == 1) {
                image.setRotation(-90.0f);
            } else if (i10 == 3) {
                image.setRotation(90.0f);
            } else if (i10 == 4 && str.equals("chance")) {
                image.setRotation(90.0f);
            }
            image.setPosition(z10 ? 10.0f : 165.0f, 38.5f, z10 ? 8 : 16);
        } else {
            image.setRotation(90.0f);
            image.setPosition(z10 ? -15.0f : 190.0f, 38.5f, z10 ? 8 : 16);
        }
        image.setTouchable(Touchable.disabled);
        addActor(image);
    }

    public float I() {
        return getX() + (getWidth() / 2.0f);
    }

    public float J() {
        return getY() + (getHeight() / 2.0f);
    }

    public void K(int i10) {
        this.f61619e = i10;
        for (Image image : this.f61625k) {
            image.setVisible(false);
            image.setScale(1.0f);
        }
        if (i10 != 0) {
            if (i10 == 1) {
                O(this.f61625k[0], 20.0f, 38.0f, 1.0f);
                return;
            }
            if (i10 == 2) {
                O(this.f61625k[0], 10.0f, 38.0f, 0.8f);
                O(this.f61625k[1], 30.0f, 38.0f, 0.8f);
                return;
            }
            if (i10 == 3) {
                O(this.f61625k[0], 10.0f, 28.0f, 0.7f);
                O(this.f61625k[1], 30.0f, 28.0f, 0.7f);
                O(this.f61625k[2], 20.0f, 48.0f, 0.7f);
            } else {
                if (i10 != 4) {
                    O(this.f61625k[4], 20.0f, 38.0f, 1.0f);
                    return;
                }
                O(this.f61625k[0], 10.0f, 28.0f, 0.7f);
                O(this.f61625k[1], 30.0f, 28.0f, 0.7f);
                O(this.f61625k[2], 10.0f, 48.0f, 0.7f);
                O(this.f61625k[3], 30.0f, 48.0f, 0.7f);
            }
        }
    }

    public void L(boolean z10) {
        this.f61620f = z10;
        this.f61623i.setVisible(z10);
    }

    public void M(int i10) {
        this.f61618d = i10;
        this.f61622h.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/monopoly/atlas0/mark/mark" + i10 + ".png")));
        this.f61622h.setVisible(true);
        this.f61621g.setColor(Color.LIGHT_GRAY);
    }

    public final void N(Label label, float f10, float f11) {
        label.setFontScale(f10);
        label.pack();
        if (label.getPrefWidth() > 130.0f) {
            label.setFontScale((f10 * 130.0f) / label.getPrefWidth());
        }
        label.setSize(130.0f, f11);
        label.setAlignment(8);
        label.setTouchable(Touchable.disabled);
    }

    public final void O(Image image, float f10, float f11, float f12) {
        image.setPosition(f10, f11, 1);
        image.setScale(f12);
        image.setVisible(true);
    }

    public final void o() {
        String str;
        setSize(170.0f, 170.0f);
        String str2 = this.f61616b.f61575a;
        str2.getClass();
        switch (str2) {
            case "free":
                str = "icon_parking";
                break;
            case "jail":
                str = "icon_jail";
                break;
            case "go_jail":
                str = "icon_gojail";
                break;
            default:
                str = "icon_go";
                break;
        }
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/board/" + str + ".png"));
        image.setPosition(85.0f, 85.0f, 1);
        image.setTouchable(Touchable.disabled);
        addActor(image);
    }

    public void reset() {
        this.f61618d = 0;
        this.f61619e = 0;
        this.f61620f = false;
        if (this.f61617c != 0) {
            this.f61621g.setColor(Color.WHITE);
            this.f61622h.setVisible(false);
            this.f61623i.setVisible(false);
            K(0);
        }
    }
}
