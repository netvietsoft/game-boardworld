package com.mygdx.screen.monopoly;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mbridge.msdk.foundation.entity.CampaignEx;
/* JADX INFO: loaded from: classes5.dex */
public class g extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<f> f61628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Group f61629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f61630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f61631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f9.a<f> f61632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<f> f61633f = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Runnable> f61634g = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Vector2 f61635h = new Vector2();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.H();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f61637a;

        public b(f fVar) {
            this.f61637a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f61632e.accept(this.f61637a);
            g.this.J();
        }
    }

    public interface c {
        boolean a(f fVar);
    }

    public g(float f10, float f11, String str, String str2, Group group, com.badlogic.gdx.utils.b<f> bVar, c cVar, f9.a<f> aVar, Runnable runnable) {
        this.f61629b = group;
        this.f61628a = bVar;
        this.f61631d = cVar;
        this.f61632e = aVar;
        this.f61630c = runnable;
        setSize(f10, f11);
        Actor image = new Image(q7.d.i().u());
        image.setSize(f10, f11);
        image.setColor(0.0f, 0.0f, 0.0f, 0.7529412f);
        addActor(image);
        Group group2 = new Group();
        group2.setSize(f10, 190.0f);
        group2.setPosition(0.0f, f11 - 190.0f);
        addActor(group2);
        Image image2 = new Image(q7.d.i().u());
        image2.setSize(f10, 190.0f);
        image2.setColor(0.0f, 0.0f, 0.0f, 0.6f);
        group2.addActor(image2);
        Image image3 = new Image(q7.d.i().p(str2));
        float fMin = Math.min(1.0f, 130.0f / image3.getHeight());
        image3.setSize(image3.getWidth() * fMin, image3.getHeight() * fMin);
        image3.setPosition(30.0f, 95.0f, 8);
        group2.addActor(image3);
        float width = image3.getWidth() + 30.0f + 25.0f;
        float f12 = (f10 - width) - 260.0f;
        String strB = f9.c.b(str);
        BitmapFont bitmapFontH = q7.d.i().h("font_line");
        Color color = Color.WHITE;
        Label label = new Label(strB, new Label.LabelStyle(bitmapFontH, color));
        label.setFontScale(1.1f);
        label.pack();
        if (label.getPrefWidth() > f12) {
            label.setFontScale((1.1f * f12) / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(width, 175.0f, 10);
        group2.addActor(label);
        Label label2 = new Label(f9.c.b(str + "_ct"), new Label.LabelStyle(q7.d.i().h("font"), color));
        label2.setWrap(true);
        label2.setAlignment(10);
        label2.setSize(f12, 105.0f);
        float f13 = 0.75f;
        label2.setFontScale(0.75f);
        label2.validate();
        while (f13 > 0.45f && label2.getGlyphLayout().f33056e > 100.0f) {
            f13 -= 0.05f;
            label2.setFontScale(f13);
            label2.validate();
        }
        label2.setPosition(width, 10.0f);
        group2.addActor(label2);
        o7.a aVarB = k8.h.b(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "btn_oran1", new a());
        aVarB.setPosition(f10 - 30.0f, 95.0f, 16);
        group2.addActor(aVarB);
    }

    public final void H() {
        I();
        remove();
        Runnable runnable = this.f61630c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void I() {
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<f> bVar = this.f61633f;
            if (i10 >= bVar.f33589b) {
                bVar.clear();
                this.f61634g.clear();
                return;
            }
            f fVar = bVar.get(i10);
            Vector2 vector2LocalToActorCoordinates = fVar.getParent().localToActorCoordinates(this.f61629b, this.f61635h.set(fVar.getX(), fVar.getY()));
            this.f61629b.addActor(fVar);
            fVar.setPosition(vector2LocalToActorCoordinates.f33321x, vector2LocalToActorCoordinates.f33322y);
            fVar.f61626l = this.f61634g.get(i10);
            i10++;
        }
    }

    public final void J() {
        I();
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<f> bVar = this.f61628a;
            if (i10 >= bVar.f33589b) {
                return;
            }
            f fVar = bVar.get(i10);
            if (this.f61631d.a(fVar)) {
                Vector2 vector2LocalToActorCoordinates = fVar.getParent().localToActorCoordinates(this, this.f61635h.set(fVar.getX(), fVar.getY()));
                this.f61634g.a(fVar.f61626l);
                this.f61633f.a(fVar);
                addActor(fVar);
                fVar.setPosition(vector2LocalToActorCoordinates.f33321x, vector2LocalToActorCoordinates.f33322y);
                fVar.f61626l = new b(fVar);
            }
            i10++;
        }
    }

    public void show(Stage stage) {
        getColor().f32883a = 0.0f;
        addAction(Actions.fadeIn(0.2f));
        stage.addActor(this);
        J();
    }
}
