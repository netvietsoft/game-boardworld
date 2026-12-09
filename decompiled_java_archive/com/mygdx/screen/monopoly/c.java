package com.mygdx.screen.monopoly;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public class c extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f61571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Image f61572c;

    public c(int i10) {
        this.f61570a = i10;
        d.a aVar = d.f61574b[i10];
        setSize(320.0f, 426.0f);
        setOrigin(1);
        String str = aVar.f61575a;
        str.getClass();
        switch (str) {
            case "station":
                H("card_station", f9.c.b("station"), "$100");
                F(f9.c.b("rent") + " 25", 11.0f, 306.0f, 300.0f, 40.0f, 0.6f, Color.BLACK, false);
                o("2 " + f9.c.b("station") + " $50", 242.0f);
                o("3 " + f9.c.b("station") + " $100", 191.0f);
                o("4 " + f9.c.b("station") + " $200", 143.0f);
                break;
            case "electric":
                H("card_electric", f9.c.b("electric"), "$75");
                F(f9.c.b("electric_ct"), 10.0f, 93.0f, 300.0f, 250.0f, 0.4f, Color.BLACK, true);
                break;
            case "water":
                H("card_water", f9.c.b("water"), "$75");
                F(f9.c.b("water_ct"), 10.0f, 93.0f, 300.0f, 250.0f, 0.4f, Color.BLACK, true);
                break;
            default:
                G(aVar);
                break;
        }
        Group group = new Group();
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/price.png"));
        group.setSize(image.getWidth(), image.getHeight());
        Label label = new Label("$" + aVar.f61576b, new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setAlignment(1);
        label.setSize(image.getWidth(), image.getHeight());
        group.addActor(image);
        group.addActor(label);
        group.setOrigin(0.0f, group.getHeight() / 2.0f);
        group.setScale(0.5f);
        group.setPosition(-5.0f, 281.0f);
        Touchable touchable = Touchable.disabled;
        group.setTouchable(touchable);
        addActor(group);
        Image image2 = new Image(q7.d.i().p("games/monopoly/atlas0/card/card_select.png"));
        this.f61571b = image2;
        image2.setVisible(false);
        image2.setTouchable(touchable);
        addActor(image2);
    }

    public final void F(String str, float f10, float f11, float f12, float f13, float f14, Color color, boolean z10) {
        Label label = new Label(str, new Label.LabelStyle(q7.d.i().h("font"), color));
        label.setFontScale(f14);
        label.setWrap(z10);
        label.setSize(f12, f13);
        label.setAlignment(z10 ? 10 : 8);
        if (!z10) {
            label.validate();
            if (label.getGlyphLayout().f33055d > f12) {
                label.setFontScale((f14 * f12) / label.getGlyphLayout().f33055d);
            }
        }
        label.setPosition(f10, f11);
        label.setTouchable(Touchable.disabled);
        addActor(label);
    }

    public final void G(d.a aVar) {
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/card/card_" + d.a(aVar.f61575a) + ".png"));
        this.f61572c = image;
        addActor(image);
        F(f9.c.b(aVar.f61575a), 11.0f, 371.0f, 300.0f, 41.0f, 0.8f, Color.WHITE, false);
        String str = f9.c.b("rent") + " " + aVar.f61579e[0];
        Color color = Color.BLACK;
        F(str, 11.0f, 306.0f, 300.0f, 40.0f, 0.6f, color, false);
        F(f9.c.b("card_ct"), 17.0f, 253.0f, 280.0f, 60.0f, 0.3f, color, true);
        float[][] fArr = {new float[]{173.0f, 216.0f}, new float[]{174.0f, 186.0f}, new float[]{174.0f, 149.0f}, new float[]{174.0f, 111.0f}, new float[]{174.0f, 77.0f}};
        for (int i10 = 1; i10 <= 5; i10++) {
            String str2 = "$" + aVar.f61579e[i10];
            float[] fArr2 = fArr[i10 - 1];
            F(str2, fArr2[0], fArr2[1], 100.0f, 30.0f, 0.4f, Color.BLACK, false);
        }
        String str3 = f9.c.b("construction") + " " + aVar.f61577c;
        Color color2 = Color.BLACK;
        F(str3, 20.0f, 52.0f, 280.0f, 20.0f, 0.3f, color2, false);
        F(f9.c.b("mortgage") + " " + aVar.f61578d, 21.0f, 13.0f, 280.0f, 40.0f, 0.35f, color2, false);
    }

    public final void H(String str, String str2, String str3) {
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/card/" + str + ".png"));
        this.f61572c = image;
        addActor(image);
        F(str2, 11.0f, 371.0f, 300.0f, 41.0f, 0.8f, Color.WHITE, false);
        F(f9.c.b("mortgage") + " " + str3, 23.0f, 42.0f, 280.0f, 40.0f, 0.5f, Color.BLACK, false);
    }

    public void I(boolean z10) {
        this.f61571b.setVisible(z10);
        Image image = this.f61572c;
        if (image != null) {
            image.setColor(z10 ? Color.valueOf("333333ff") : Color.WHITE);
        }
    }

    public final void o(String str, float f10) {
        Label label = new Label(str, new Label.LabelStyle(q7.d.i().h("font"), Color.BLACK));
        label.setFontScale(0.6f);
        label.setAlignment(1);
        label.setSize(300.0f, 40.0f);
        label.setPosition(160.0f, f10, 1);
        label.setTouchable(Touchable.disabled);
        addActor(label);
    }
}
