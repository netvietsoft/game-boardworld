package com.mygdx.screen.horserace;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mygdx.screen.BaseGameScreen;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class HorseRaceScreen extends BaseGameScreen {
    public static final float[] E = {93.0f, 306.0f, 515.0f, 721.0f, 936.0f};
    public Label A;
    public final e8.b[] B;
    public final int[] C;
    public int D;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61244v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e3.b f61245w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public o7.a f61246x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f61247y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Group f61248z;

    public class a extends Action {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            HorseRaceScreen.this.Z0(f10);
            return false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HorseRaceScreen.this.V0();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f61251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f61252b;

        public c(String str, String str2) {
            this.f61251a = str;
            this.f61252b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            HorseRaceScreen.this.X0(this.f61251a);
            q7.d.i().s(this.f61252b).play();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HorseRaceScreen.this.f61248z.clearActions();
            HorseRaceScreen.this.f61248z.addAction(Actions.sequence(Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
            HorseRaceScreen.this.Y0();
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int[] f61255a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                HorseRaceScreen.this.q0();
                HorseRaceScreen.this.W0();
            }
        }

        public e(int[] iArr) {
            this.f61255a = iArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            HorseRaceScreen.this.z0();
            new e8.a(HorseRaceScreen.this.f60783b.i(), HorseRaceScreen.this.f60783b.h(), HorseRaceScreen.this.f60782a, this.f61255a, new a()).show(HorseRaceScreen.this.f60784c);
        }
    }

    public HorseRaceScreen(com.mygdx.b bVar) {
        super(bVar);
        this.B = new e8.b[5];
        this.C = new int[5];
    }

    private void R0(float f10, float f11) {
        Group group = new Group();
        this.f61248z = group;
        group.setSize(f10, 200.0f);
        this.f61248z.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        this.f61248z.setTouchable(Touchable.disabled);
        this.f61248z.setVisible(false);
        float[][] fArr = {new float[]{20.0f, 0.0f}, new float[]{150.0f, 25.0f}, new float[]{20.0f, 180.0f}};
        for (int i10 = 0; i10 < 3; i10++) {
            float[] fArr2 = fArr[i10];
            Image image = new Image(q7.d.i().u());
            image.setSize(f10, fArr2[0]);
            image.setPosition(0.0f, fArr2[1]);
            image.setColor(Color.valueOf("000000b2"));
            this.f61248z.addActor(image);
        }
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.A = label;
        label.setFontScale(2.0f);
        this.A.setAlignment(1);
        this.f61248z.addActor(this.A);
        this.f60784c.addActor(this.f61248z);
    }

    private void T0() {
        this.f61245w.stop();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new e((int[]) this.C.clone()))));
    }

    public final void Q0() {
        if (this.f61244v == null) {
            return;
        }
        float fI = this.f60783b.i();
        float f10 = fI / 2.0f;
        float fH = this.f60783b.h() / 2.0f;
        this.f61244v.setPosition(f10, fH, 1);
        this.f61248z.setSize(fI, 200.0f);
        this.f61248z.setPosition(f10, fH, 1);
        com.badlogic.gdx.utils.b.C0105b<Actor> it = this.f61248z.getChildren().iterator();
        while (it.hasNext()) {
            Actor next = it.next();
            if (next instanceof Image) {
                next.setWidth(fI);
            }
        }
        this.A.setPosition(f10, 100.0f, 1);
        boolean z10 = this.f61246x.getActions().f33589b == 0 && Math.abs(this.f61246x.getY() - this.f61247y) < 1.0f;
        this.f61247y = fH - (this.f61246x.getHeight() / 2.0f);
        o7.a aVar = this.f61246x;
        aVar.setX(f10 - (aVar.getWidth() / 2.0f));
        if (z10) {
            this.f61246x.setY(this.f61247y);
        }
    }

    public final void S0(float f10, float f11) {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_oran3.png");
        this.f61246x = new o7.a(nVarP, nVarP.c(), nVarP.b(), new b());
        Label label = new Label(f9.c.b("start"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        this.f61246x.addActor(label);
        this.f61246x.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        this.f61247y = this.f61246x.getY();
        this.f60784c.addActor(this.f61246x);
    }

    @Override // com.mygdx.screen.a
    public void U() {
        e3.b bVar = this.f61245w;
        if (bVar != null) {
            bVar.stop();
        }
    }

    public final void U0(boolean z10) {
        this.f61246x.clearActions();
        this.f61246x.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
        this.f61246x.addAction(Actions.sequence(Actions.delay(0.1f), Actions.moveTo(this.f61246x.getX(), z10 ? this.f61247y : -this.f61246x.getHeight(), 0.2f)));
    }

    public final void V0() {
        int i10 = 0;
        U0(false);
        this.f61248z.clearActions();
        this.f61248z.getColor().f32883a = 0.0f;
        this.f61248z.setVisible(true);
        this.f61248z.addAction(Actions.alpha(1.0f, 0.8f));
        String[] strArr = {"3", "2", "1", f9.c.b("start")};
        SequenceAction sequenceActionSequence = Actions.sequence();
        while (i10 < 4) {
            sequenceActionSequence.addAction(Actions.run(new c(strArr[i10], i10 == 3 ? "games/horserace/sound/count1.mp3" : "games/horserace/sound/count0.mp3")));
            sequenceActionSequence.addAction(Actions.delay(1.0f));
            i10++;
        }
        sequenceActionSequence.addAction(Actions.run(new d()));
        this.A.addAction(sequenceActionSequence);
    }

    public final void W0() {
        this.D = 0;
        for (e8.b bVar : this.B) {
            bVar.reset();
        }
        U0(true);
    }

    public final void X0(String str) {
        this.A.setText(str);
        this.A.pack();
        this.A.setPosition(this.f61248z.getWidth() / 2.0f, 100.0f, 1);
    }

    public final void Y0() {
        this.f61245w.play();
        for (e8.b bVar : this.B) {
            bVar.G();
        }
    }

    public final void Z0(float f10) {
        for (e8.b bVar : this.B) {
            if (bVar.I(f10)) {
                q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
                int[] iArr = this.C;
                int i10 = this.D;
                this.D = i10 + 1;
                iArr[i10] = bVar.o();
                if (this.D >= 5) {
                    T0();
                }
            }
        }
    }

    @Override // com.mygdx.screen.a, d3.l
    public void b(int i10, int i11) {
        super.b(i10, i11);
        Q0();
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        W0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "horserace", "horseracing", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        n nVarP = q7.d.i().p("games/horserace/texture/board.png");
        float fB = (nVarP.b() * 1120.0f) / nVarP.c();
        Group group = new Group();
        this.f61244v = group;
        group.setSize(1120.0f, fB);
        int i10 = 0;
        this.f61244v.setTransform(false);
        this.f61244v.setTouchable(Touchable.disabled);
        this.f61244v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f61244v);
        Image image = new Image(nVarP);
        image.setSize(1120.0f, fB);
        this.f61244v.addActor(image);
        while (i10 < 5) {
            int i11 = i10 + 1;
            e8.b bVar = new e8.b(i11);
            bVar.setPosition(E[i10], 230.0f);
            this.f61244v.addActor(bVar);
            this.B[i10] = bVar;
            i10 = i11;
        }
        this.f61244v.addAction(new a());
        this.f61245w = q7.d.i().s("games/horserace/sound/horse_run.mp3");
        R0(fI, fH);
        S0(fI, fH);
    }
}
