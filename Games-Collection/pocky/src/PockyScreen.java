package com.mygdx.screen.pocky;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.BaseGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class PockyScreen extends BaseGameScreen {
    public static final float[][] C = {new float[]{211.0f, 157.0f, 5.0f}, new float[]{216.0f, 152.0f, 15.0f}, new float[]{336.0f, 180.0f, 7.0f}, new float[]{293.0f, 197.0f, -5.0f}, new float[]{352.0f, 194.0f, -8.0f}, new float[]{493.0f, 235.0f, -15.0f}, new float[]{398.0f, 183.0f, -13.0f}, new float[]{181.0f, 17.0f, 8.0f}, new float[]{194.0f, 32.0f, 0.0f}, new float[]{371.0f, 19.0f, 6.0f}, new float[]{276.0f, 20.0f, -7.0f}, new float[]{425.0f, 75.0f, -15.0f}, new float[]{432.0f, 55.0f, -4.0f}, new float[]{299.0f, 103.0f, -30.0f}};
    public q8.a A;
    public boolean B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61793v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61794w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Group f61795x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Image f61796y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final q8.a[] f61797z;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q8.a f61798a;

        public a(q8.a aVar) {
            this.f61798a = aVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            PockyScreen.this.O0(this.f61798a);
        }
    }

    public class b extends Action {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            PockyScreen.this.U0();
            return false;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PockyScreen.this.S0();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q8.a f61802a;

        public d(q8.a aVar) {
            this.f61802a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f61802a.H()) {
                PockyScreen.this.T0();
            } else {
                PockyScreen.this.Q0(this.f61802a);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PockyScreen.this.R0(true);
        }
    }

    public class f implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PockyScreen.this.q0();
                PockyScreen.this.P0();
            }
        }

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PockyScreen.this.B0(new a());
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PockyScreen.this.S0();
        }
    }

    public PockyScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61797z = new q8.a[C.length];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0() {
        this.B = false;
        for (q8.a aVar : this.f61797z) {
            aVar.reset();
        }
        q8.a[] aVarArr = this.f61797z;
        q8.a aVar2 = aVarArr[com.badlogic.gdx.math.f.u(0, aVarArr.length - 1)];
        this.A = aVar2;
        aVar2.L();
        for (q8.a aVar3 : this.f61797z) {
            this.f61795x.addActor(aVar3);
        }
    }

    public final void N0() {
        float x10 = this.f61794w.getX();
        float y10 = this.f61794w.getY();
        this.f61794w.setPosition(x10, 1900.0f);
        this.f61794w.addAction(Actions.sequence(Actions.moveTo(x10, y10, 0.6f, com.badlogic.gdx.math.d.R), Actions.run(new c())));
    }

    public final void O0(q8.a aVar) {
        if (this.B) {
            return;
        }
        R0(false);
        q7.d.i().s("menu/sound/obj/quick1.mp3").play();
        aVar.J(this.f61793v, new d(aVar));
    }

    public final void P0() {
        for (q8.a aVar : this.f61797z) {
            aVar.F(this.f61795x);
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new g())));
    }

    public final void Q0(q8.a aVar) {
        aVar.M(this.f61793v, 0.4f, null, new e());
    }

    public final void R0(boolean z10) {
        for (q8.a aVar : this.f61797z) {
            if (aVar.getParent() == this.f61795x) {
                aVar.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
            }
        }
    }

    public final void T0() {
        this.B = true;
        q7.d.i().s("menu/sound/boing.mp3").play();
        float x10 = this.f61794w.getX();
        float y10 = this.f61794w.getY();
        this.f61794w.clearActions();
        Group group = this.f61794w;
        com.badlogic.gdx.math.d.c0 c0Var = com.badlogic.gdx.math.d.O;
        group.addAction(Actions.sequence(Actions.moveTo(x10, 100.0f + y10, 0.1f, c0Var), Actions.moveTo(x10, y10, 0.1f, c0Var)));
        for (q8.a aVar : this.f61797z) {
            if (aVar.getParent() == this.f61795x) {
                aVar.I(this.f61793v);
            }
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f())));
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U0() {
        q8.a aVar = this.A;
        if (aVar == null) {
            return;
        }
        Vector2 vector2Sub = aVar.G(this.f61794w).sub(344.5f, 100.0f);
        this.f61796y.setWidth(vector2Sub.len());
        this.f61796y.setOrigin(8);
        this.f61796y.setRotation(vector2Sub.angleDeg());
        this.f61796y.setPosition(344.5f, 100.0f, 8);
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        N0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "pocky", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_connect4.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61793v = group;
        group.setSize(1000.0f, 1900.0f);
        this.f61793v.setTransform(false);
        this.f61793v.setPosition(this.f60783b.i() / 2.0f, 0.0f, 4);
        this.f61793v.setTouchable(Touchable.childrenOnly);
        this.f60784c.addActor(this.f61793v);
        Group group2 = new Group();
        this.f61794w = group2;
        group2.setSize(689.0f, 819.0f);
        this.f61794w.setTransform(false);
        this.f61794w.setPosition(500.0f, 300.0f, 4);
        this.f61793v.addActor(this.f61794w);
        Image image = new Image(q7.d.i().p("games/pocky/atlas0/box_back.png"));
        image.setTouchable(Touchable.disabled);
        this.f61794w.addActor(image);
        Group group3 = new Group();
        this.f61795x = group3;
        group3.setSize(689.0f, 819.0f);
        this.f61795x.setTransform(false);
        this.f61794w.addActor(this.f61795x);
        int i10 = 0;
        while (true) {
            float[][] fArr = C;
            if (i10 >= fArr.length) {
                Image image2 = new Image(q7.d.i().p("games/pocky/atlas0/string2.png"));
                this.f61796y = image2;
                image2.setWidth(0.0f);
                Image image3 = this.f61796y;
                Touchable touchable = Touchable.disabled;
                image3.setTouchable(touchable);
                this.f61794w.addActor(this.f61796y);
                Image image4 = new Image(q7.d.i().p("games/pocky/atlas0/box_front.png"));
                image4.setTouchable(touchable);
                this.f61794w.addActor(image4);
                this.f60784c.addAction(new b());
                return;
            }
            float[] fArr2 = fArr[i10];
            q8.a aVar = new q8.a("games/pocky/atlas0/", i10, fArr2[0], fArr2[1], fArr2[2]);
            aVar.addListener(new a(aVar));
            this.f61795x.addActor(aVar);
            this.f61797z[i10] = aVar;
            i10++;
        }
    }
}
