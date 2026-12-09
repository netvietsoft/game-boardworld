package com.mygdx.screen.mole;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.mygdx.screen.BaseGameScreen;
import d3.g;

/* JADX INFO: loaded from: classes5.dex */
public class MoleScreen extends BaseGameScreen {
    public static final float[][] D = {new float[]{227.0f, 599.0f}, new float[]{583.0f, 600.0f}, new float[]{123.0f, 759.0f}, new float[]{406.0f, 738.0f}, new float[]{724.0f, 746.0f}, new float[]{273.0f, 889.0f}, new float[]{560.0f, 890.0f}};
    public static final int[] E = {6, 5, 4, 3, 2, 0, 1};
    public int A;
    public float B;
    public boolean C;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61437v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Label f61438w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Label f61439x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ShapeRenderer f61440y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<i8.a> f61441z;

    public class a extends Action {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f61442a = 60.0f;

        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            this.f61442a -= f10;
            MoleScreen.this.f61439x.setText(Math.max(0, (int) Math.ceil(this.f61442a)) + "s");
            if (this.f61442a > 0.0f) {
                return false;
            }
            MoleScreen.this.Q0();
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MoleScreen.G0(MoleScreen.this, 0.1f);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MoleScreen.this.C) {
                return;
            }
            MoleScreen.this.R0();
            MoleScreen.this.S0();
        }
    }

    public class d implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MoleScreen.this.q0();
                MoleScreen.this.U0();
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MoleScreen moleScreen = MoleScreen.this;
            moleScreen.C0(moleScreen.A, new a());
        }
    }

    public MoleScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61441z = new com.badlogic.gdx.utils.b<>();
    }

    public static /* synthetic */ float G0(MoleScreen moleScreen, float f10) {
        float f11 = moleScreen.B - f10;
        moleScreen.B = f11;
        return f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q0() {
        this.C = true;
        this.f61437v.clearActions();
        this.f61437v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new d())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void R0() {
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b(this.f61441z);
        bVar.B();
        com.badlogic.gdx.utils.b.C0105b it = bVar.iterator();
        while (it.hasNext()) {
            i8.a aVar = (i8.a) it.next();
            if (aVar.Q()) {
                aVar.start();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0() {
        this.C = false;
        this.A = 0;
        this.B = 1.0f;
        this.f61438w.setText("0");
        this.f61439x.setText("60s");
        q7.d.i().s("menu/sound/obj/ready.mp3").play();
        this.f61437v.clearActions();
        this.f61437v.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.f61437v.setTouchable(Touchable.enabled);
        com.badlogic.gdx.utils.b.C0105b<i8.a> it = this.f61441z.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        this.f61437v.addAction(new a());
        for (int i10 = 1; i10 <= 6; i10++) {
            this.f61437v.addAction(Actions.sequence(Actions.delay(i10 * 5.0f), Actions.run(new b())));
        }
        S0();
    }

    public void O0() {
        int i10 = this.A + 1;
        this.A = i10;
        this.f61438w.setText(String.valueOf(i10));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Label P0(float f10, float f11) {
        Group group = new Group();
        Image image = new Image(q7.d.i().p("games/mole/atlas0/scorex.png"));
        group.setSize(image.getWidth(), image.getHeight());
        group.setOrigin(1);
        group.setScale(f11);
        group.setPosition(539.0f, f10, 2);
        group.setTouchable(Touchable.disabled);
        group.addActor(image);
        this.f61437v.addActor(group);
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font_line"), Color.valueOf("ff3300ff")));
        label.setFontScale(1.5f);
        label.setAlignment(1);
        label.setSize(group.getWidth(), group.getHeight());
        label.setPosition(group.getWidth() / 2.0f, group.getHeight() / 2.0f, 1);
        group.addActor(label);
        return label;
    }

    public final void S0() {
        this.f61437v.addAction(Actions.sequence(Actions.delay(this.B), Actions.run(new c())));
    }

    public void T0() {
        q7.d.i().s("games/mole/sound/ev_hit_" + f.u(1, 3) + ".mp3").play();
        this.f61437v.addAction(new o7.f(0.3f));
    }

    @Override // com.mygdx.screen.a
    public void U() {
        this.f61440y.dispose();
    }

    @Override // com.mygdx.screen.a
    public boolean d0() {
        return true;
    }

    @Override // com.mygdx.screen.a, d3.l
    public void e(float f10) {
        g.f64393g.n(1024);
        super.e(f10);
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        U0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "mole", 3).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/mole/texture/bg.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        this.f61440y = new ShapeRenderer();
        Group group = new Group();
        this.f61437v = group;
        group.setSize(1078.0f, 1830.0f);
        this.f61437v.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.f60784c.addActor(this.f61437v);
        Image image = new Image(q7.d.i().p("games/mole/atlas0/machine.png"));
        image.setTouchable(Touchable.disabled);
        this.f61437v.addActor(image);
        this.f61438w = P0(1330.0f, 1.0f);
        this.f61439x = P0(1500.0f, 0.7f);
        for (int i10 : E) {
            float[] fArr = D[i10];
            i8.a aVar = new i8.a(this, "games/mole/atlas0/", i10, fArr[0], fArr[1], this.f61440y);
            this.f61437v.addActor(aVar);
            this.f61441z.a(aVar);
        }
    }
}
