package com.mygdx.screen.popcorn;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.math.g;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class PopCornScreen extends BaseGameScreen {
    public static final float[][] K = {new float[]{287.0f, 848.0f}, new float[]{199.0f, 805.0f}, new float[]{265.0f, 772.0f}, new float[]{347.0f, 768.0f}, new float[]{159.0f, 735.0f}, new float[]{92.0f, 756.0f}, new float[]{31.0f, 652.0f}, new float[]{111.0f, 643.0f}, new float[]{217.0f, 708.0f}, new float[]{307.0f, 704.0f}, new float[]{369.0f, 822.0f}, new float[]{420.0f, 752.0f}, new float[]{485.0f, 709.0f}, new float[]{195.0f, 633.0f}, new float[]{387.0f, 681.0f}, new float[]{558.0f, 688.0f}, new float[]{285.0f, 626.0f}, new float[]{396.0f, 618.0f}, new float[]{498.0f, 625.0f}};
    public Label A;
    public int B;
    public float C;
    public boolean D;
    public float E;
    public float F;
    public final com.badlogic.gdx.utils.b<Image> G;
    public final g H;
    public final g I;
    public final Vector2 J;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61808v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61809w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Image f61810x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61811y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Image f61812z;

    public class a extends ClickListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            PopCornScreen.this.f61811y.setX(f10 - 134.0f);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            PopCornScreen.this.f61811y.setX(f10 - 134.0f);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopCornScreen.this.U0();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61815a;

        public c(Image image) {
            this.f61815a = image;
        }

        @Override // java.lang.Runnable
        public void run() {
            PopCornScreen.this.O0(this.f61815a);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopCornScreen.this.T0();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopCornScreen.this.q0();
            PopCornScreen.this.U0();
        }
    }

    public PopCornScreen(com.mygdx.b bVar) {
        super(bVar);
        this.B = 0;
        this.C = 60.0f;
        this.D = false;
        this.E = 0.0f;
        this.F = 0.0f;
        this.G = new com.badlogic.gdx.utils.b<>();
        this.H = new g(new float[]{52.0f, 98.0f, 40.0f, 202.0f, 229.0f, 202.0f, 215.0f, 102.0f});
        this.I = new g(new float[]{-30.0f, -30.0f, -30.0f, 30.0f, 30.0f, 30.0f, 30.0f, -30.0f});
        this.J = new Vector2();
    }

    private void K0() {
        Group group = new Group();
        group.setSize(703.0f, 791.0f);
        group.setPosition(500.0f, 300.0f, 4);
        group.setTouchable(Touchable.disabled);
        this.f61808v.addActor(group);
        Image image = new Image(q7.d.i().p("games/popcorn/atlas0/box_2.png"));
        image.setPosition(351.5f, 791.0f, 2);
        group.addActor(image);
        this.f61809w = new Group();
        for (float[] fArr : K) {
            Image image2 = new Image(q7.d.i().p("games/popcorn/atlas0/popcorn1.png"));
            image2.setPosition(fArr[0], fArr[1]);
            this.f61809w.addActor(image2);
        }
        group.addActor(this.f61809w);
        Image image3 = new Image(q7.d.i().p("games/popcorn/atlas0/box_1.png"));
        this.f61810x = image3;
        image3.setOrigin(351.5f, 0.0f);
        group.addActor(this.f61810x);
    }

    private void N0() {
        this.D = false;
        this.f61808v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new d())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0() {
        int i10 = 0;
        this.B = 0;
        this.C = 60.0f;
        this.E = 0.0f;
        this.F = 0.0f;
        while (true) {
            com.badlogic.gdx.utils.b<Image> bVar = this.G;
            if (i10 >= bVar.f33589b) {
                bVar.clear();
                this.f61808v.setTouchable(Touchable.enabled);
                q7.d.i().s("menu/sound/obj/ready.mp3").play();
                S0();
                this.f61811y.setPosition(500.0f, 200.0f, 4);
                this.A.setText(P0(60.0f));
                this.D = true;
                return;
            }
            bVar.get(i10).remove();
            i10++;
        }
    }

    public final void J0() {
        Group group = new Group();
        this.f61811y = group;
        group.setSize(268.0f, 321.0f);
        this.f61811y.setPosition(500.0f, 200.0f, 4);
        this.f61811y.setTouchable(Touchable.disabled);
        this.f61808v.addActor(this.f61811y);
        Image image = new Image();
        this.f61812z = image;
        image.setOrigin(134.0f, 0.0f);
        this.f61811y.addActor(this.f61812z);
        S0();
    }

    public final void L0() {
        Group group = new Group();
        group.setSize(261.0f, 144.0f);
        group.setPosition(500.0f, 1820.0f, 2);
        group.setTouchable(Touchable.disabled);
        this.f61808v.addActor(group);
        group.addActor(new Image(q7.d.i().p("games/popcorn/atlas0/watch.png")));
        Label label = new Label(P0(60.0f), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        this.A = label;
        label.setPosition(130.5f, 62.0f, 1);
        group.addActor(this.A);
    }

    public final void M0() {
        Vector2 vector2LocalToStageCoordinates = this.f61811y.localToStageCoordinates(this.J.set(0.0f, 0.0f));
        this.H.c(vector2LocalToStageCoordinates.f33321x, vector2LocalToStageCoordinates.f33322y);
        for (int i10 = this.G.f33589b - 1; i10 >= 0; i10--) {
            Image image = this.G.get(i10);
            if (image.getStage() == null) {
                this.G.t(i10);
            } else {
                Vector2 vector2LocalToStageCoordinates2 = image.localToStageCoordinates(this.J.set(image.getWidth() / 2.0f, image.getHeight() / 2.0f));
                this.I.c(vector2LocalToStageCoordinates2.f33321x, vector2LocalToStageCoordinates2.f33322y);
                if (com.badlogic.gdx.math.e.b(this.I, this.H)) {
                    image.clearActions();
                    image.remove();
                    this.G.t(i10);
                    R0();
                }
            }
        }
    }

    public final void O0(Image image) {
        Vector2 vector2LocalToActorCoordinates = image.getParent().localToActorCoordinates(this.f61808v, this.J.set(image.getX(), image.getY()));
        this.f61808v.addActor(image);
        image.setPosition(vector2LocalToActorCoordinates.f33321x, vector2LocalToActorCoordinates.f33322y);
        image.addAction(Actions.sequence(Actions.moveTo(vector2LocalToActorCoordinates.f33321x, -100.0f, vector2LocalToActorCoordinates.f33322y / 1300.0f, com.badlogic.gdx.math.d.f33354h), Actions.removeActor()));
    }

    public final String P0(float f10) {
        int iCeil = (int) Math.ceil(f10);
        StringBuilder sb = new StringBuilder();
        sb.append(iCeil / 60);
        sb.append(":");
        int i10 = iCeil % 60;
        sb.append(i10 < 10 ? "0" : "");
        sb.append(i10);
        return sb.toString();
    }

    public final void Q0() {
        float fS;
        float f10;
        float fS2;
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        this.f61810x.setScale(1.0f, 0.9f);
        this.f61810x.clearActions();
        this.f61810x.addAction(Actions.scaleTo(1.0f, 1.0f, 0.2f, com.badlogic.gdx.math.d.O));
        Image image = new Image(q7.d.i().p("games/popcorn/atlas0/popcorn" + f.u(1, 8) + ".png"));
        image.setOrigin(1);
        image.setRotation(f.s(0.0f, 180.0f));
        image.setPosition(f.s(100.0f, 600.0f), 490.0f, 4);
        image.setTouchable(Touchable.disabled);
        this.f61809w.addActor(image);
        this.G.a(image);
        if (f.v()) {
            fS = f.s(-300.0f, -10.0f);
            f10 = 1080.0f;
            fS2 = f.s(0.0f, 180.0f);
        } else {
            fS = f.s(10.0f, 300.0f);
            f10 = -1080.0f;
            fS2 = f.s(0.0f, 180.0f);
        }
        image.addAction(Actions.rotateTo(fS2 + f10, f.s(2.0f, 3.0f)));
        image.addAction(Actions.sequence(Actions.moveBy(fS, f.s(500.0f, 700.0f), 0.6f, com.badlogic.gdx.math.d.f33356j), Actions.run(new c(image))));
    }

    public final void R0() {
        this.B++;
        q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        this.f61812z.setScale(1.0f, 0.8f);
        this.f61812z.clearActions();
        this.f61812z.addAction(Actions.scaleTo(1.0f, 1.0f, 0.2f, com.badlogic.gdx.math.d.O));
        Label label = new Label("+1", new Label.LabelStyle(q7.d.i().h("font_line"), new Color(-39169)));
        label.setPosition(134.0f, 221.0f, 4);
        label.getColor().f32883a = 0.0f;
        label.addAction(Actions.sequence(Actions.parallel(Actions.moveBy(0.0f, 100.0f, 0.4f), Actions.alpha(1.0f, 0.4f)), Actions.delay(0.2f), Actions.removeActor()));
        this.f61811y.addActor(label);
    }

    public final void S0() {
        this.f61812z.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/popcorn/atlas0/box" + f.u(0, 3) + ".png")));
        this.f61812z.setSize(268.0f, 321.0f);
    }

    public final void T0() {
        C0(this.B, new e());
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.a, d3.l
    public void e(float f10) {
        super.e(f10);
        if (this.D) {
            float f11 = this.C - f10;
            this.C = f11;
            if (f11 <= 0.0f) {
                this.C = 0.0f;
                this.A.setText(P0(0.0f));
                N0();
                return;
            }
            this.A.setText(P0(f11));
            float f12 = this.E + f10;
            this.E = f12;
            float fMax = Math.max(0.1f, 0.7f - (f12 * 0.0050000004f));
            float f13 = this.F + f10;
            this.F = f13;
            if (f13 >= fMax) {
                this.F = 0.0f;
                Q0();
            }
            M0();
        }
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.2f), Actions.run(new b())));
        super.h0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "popcorn", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/popcorn/texture/bg.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f61808v = group;
        group.setSize(1000.0f, 1920.0f);
        this.f61808v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f61808v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61808v);
        K0();
        L0();
        J0();
        this.f61808v.addListener(new a());
    }
}
