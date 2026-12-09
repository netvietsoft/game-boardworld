package com.mygdx.screen.molesmash;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class MoleSmashScreen extends BaseGameScreen {
    public static final float[][] E = {new float[]{130.0f, 683.0f}, new float[]{133.0f, 455.0f}, new float[]{136.0f, 214.0f}, new float[]{363.0f, 778.0f}, new float[]{363.0f, 569.0f}, new float[]{366.0f, 334.0f}, new float[]{362.0f, 118.0f}, new float[]{598.0f, 678.0f}, new float[]{588.0f, 425.0f}, new float[]{581.0f, 197.0f}};
    public static final String[] F = {"blue", "blue", "red", "red", "green", "green", "pink", "yellow", "purple", "orange"};
    public int A;
    public Label B;
    public Label C;
    public Label D;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61448v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Group[] f61449w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<com.badlogic.gdx.utils.b<e>> f61450x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final e[] f61451y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f61452z;

    public class a extends Action {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f61453a = 60.0f;

        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            this.f61453a -= f10;
            MoleSmashScreen.this.B.setText(String.valueOf(Math.max(0, (int) Math.ceil(this.f61453a))));
            if (this.f61453a > 0.0f) {
                return false;
            }
            MoleSmashScreen.this.R0();
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MoleSmashScreen.this.T0(0);
            MoleSmashScreen.this.T0(1);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61456a;

        public c(int i10) {
            this.f61456a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            MoleSmashScreen.this.T0(this.f61456a);
        }
    }

    public class d implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MoleSmashScreen.this.q0();
                MoleSmashScreen.this.V0();
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new j8.a(MoleSmashScreen.this.f60783b.i(), MoleSmashScreen.this.f60783b.h(), MoleSmashScreen.this.f60782a, MoleSmashScreen.this.f61452z, MoleSmashScreen.this.A, new a()).show(MoleSmashScreen.this.f60784c);
        }
    }

    public class e extends Group {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f61461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Image f61462c;

        public class a extends ClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MoleSmashScreen f61464a;

            public a(MoleSmashScreen moleSmashScreen) {
                this.f61464a = moleSmashScreen;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                e eVar = e.this;
                MoleSmashScreen.this.U0(eVar);
            }
        }

        public e(int i10) {
            this.f61460a = i10;
            setSize(168.0f, 149.0f);
            setOrigin(1);
            addActor(new Image(q7.d.i().p("games/molesmash/atlas0/buc.png")));
            Image image = new Image(q7.d.i().p("games/molesmash/atlas0/cat_blue.png"));
            this.f61462c = image;
            image.setPosition(84.0f, -30.0f, 4);
            Touchable touchable = Touchable.disabled;
            image.setTouchable(touchable);
            addActor(image);
            setTouchable(touchable);
            addListener(new a(MoleSmashScreen.this));
        }

        public void F(String str) {
            this.f61461b = str;
            o(false);
        }

        public void o(boolean z10) {
            TextureRegionDrawable textureRegionDrawable = (TextureRegionDrawable) this.f61462c.getDrawable();
            q7.d dVarI = q7.d.i();
            StringBuilder sb = new StringBuilder();
            sb.append("games/molesmash/atlas0/cat_");
            sb.append(this.f61461b);
            sb.append(z10 ? "_light" : "");
            sb.append(".png");
            textureRegionDrawable.setRegion(dVarI.p(sb.toString()));
        }
    }

    public MoleSmashScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61449w = new Group[2];
        this.f61450x = new com.badlogic.gdx.utils.b<>();
        this.f61451y = new e[2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0() {
        this.f61448v.setTouchable(Touchable.disabled);
        this.f61449w[0].clearActions();
        this.f61449w[1].clearActions();
        z0();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new d())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        q7.d.i().s("menu/sound/obj/ready.mp3").play();
        this.f61452z = 0;
        this.A = 0;
        W0();
        for (int i10 = 0; i10 < 2; i10++) {
            this.f61449w[i10].clearActions();
            this.f61451y[i10] = null;
            com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b(F);
            bVar.B();
            com.badlogic.gdx.utils.b.C0105b<e> it = this.f61450x.get(i10).iterator();
            while (it.hasNext()) {
                e next = it.next();
                next.setTouchable(Touchable.disabled);
                next.F((String) bVar.pop());
            }
        }
        this.f61448v.setTouchable(Touchable.enabled);
        this.f61448v.clearActions();
        this.f61448v.addAction(new a());
        this.f61448v.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new b())));
    }

    public final void Q0() {
        this.B = S0("60", 0.9f, 912.0f);
        this.C = S0("0", 1.5f, 742.0f);
        this.D = S0("0", 1.5f, 1082.0f);
    }

    public final Label S0(String str, float f10, float f11) {
        Label label = new Label(str, new Label.LabelStyle(q7.d.i().h("font_line"), Color.valueOf("ff3300ff")));
        label.setFontScale(f10);
        label.setAlignment(1);
        label.setSize(200.0f, 100.0f);
        label.setPosition(f11, 1025.0f, 1);
        label.setTouchable(Touchable.disabled);
        this.f61448v.addActor(label);
        return label;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T0(int i10) {
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b(this.f61450x.get(i10));
        bVar.B();
        bVar.v(this.f61451y[i10], true);
        com.badlogic.gdx.utils.b.C0105b it = bVar.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (!eVar.isTouchable()) {
                eVar.o(true);
                eVar.setTouchable(Touchable.enabled);
                return;
            }
        }
        this.f61449w[i10].addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(i10))));
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U0(e eVar) {
        q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        if (eVar.f61460a == 0) {
            this.f61452z++;
        } else {
            this.A++;
        }
        W0();
        eVar.o(false);
        eVar.setTouchable(Touchable.disabled);
        e[] eVarArr = this.f61451y;
        int i10 = eVar.f61460a;
        eVarArr[i10] = eVar;
        T0(i10);
    }

    public final void W0() {
        this.C.setText(String.valueOf(this.f61452z));
        this.D.setText(String.valueOf(this.A));
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        V0();
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "molesmash", 3).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f61448v = group;
        group.setSize(1824.0f, 1080.0f);
        this.f61448v.setRotation(-90.0f);
        this.f61448v.setPosition((fI - 1080.0f) / 2.0f, (fH + 1824.0f) / 2.0f);
        this.f61448v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61448v);
        this.f61448v.addActor(new Image(q7.d.i().p("games/molesmash/atlas0/board.png")));
        for (int i10 = 0; i10 < 2; i10++) {
            Group group2 = new Group();
            group2.setSize(900.0f, 1000.0f);
            group2.setX(i10 * 900.0f);
            group2.setTransform(false);
            this.f61448v.addActor(group2);
            this.f61449w[i10] = group2;
            com.badlogic.gdx.utils.b<e> bVar = new com.badlogic.gdx.utils.b<>();
            for (float[] fArr : E) {
                e eVar = new e(i10);
                eVar.setPosition(fArr[0], fArr[1]);
                group2.addActor(eVar);
                bVar.a(eVar);
            }
            this.f61450x.a(bVar);
        }
        Q0();
    }
}
