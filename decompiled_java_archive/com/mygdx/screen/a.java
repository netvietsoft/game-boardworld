package com.mygdx.screen;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.k0;
import d3.k;
import d3.l;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements l {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static long f60781u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.mygdx.b f60782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o3.a f60783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Stage f60784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Image f60785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ShapeRenderer f60786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f60787f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f60788g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f60789h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f60790i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f60791j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f60792k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f9.e f60793l = new f9.e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Image f60794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Label f60795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Label f60796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Label f60797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Group f60798q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public BitmapFont f60799r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public BitmapFont f60800s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Group f60801t;

    /* JADX INFO: renamed from: com.mygdx.screen.a$a, reason: collision with other inner class name */
    public class RunnableC1456a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f60802a;

        public RunnableC1456a(Runnable runnable) {
            this.f60802a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f60802a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class b extends Stage {
        public b(o3.c cVar, com.badlogic.gdx.graphics.g2d.a aVar) {
            super(cVar, aVar);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Stage
        public void addActor(Actor actor) {
            if (!com.mygdx.b.f60718j || com.mygdx.b.f60720l == null || Thread.currentThread() == com.mygdx.b.f60720l) {
                super.addActor(actor);
                return;
            }
            throw new IllegalStateException("addActor bi goi ngoai GL thread: " + Thread.currentThread().getName());
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f60789h = true;
            if (a.this.f60787f && !a.this.a0()) {
                a.this.f60787f = false;
                a.this.p0();
            } else if (a.this.f60788g) {
                a.this.f60788g = false;
                a.this.p0();
            }
            a.this.h0();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: com.mygdx.screen.a$d$a, reason: collision with other inner class name */
        public class RunnableC1457a implements Runnable {
            public RunnableC1457a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f60782a.e(new MenuScreen(a.this.f60782a));
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f60782a.f60721b.a(new RunnableC1457a());
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.p0();
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f60809a;

        /* JADX INFO: renamed from: com.mygdx.screen.a$f$a, reason: collision with other inner class name */
        public class RunnableC1458a implements Runnable {

            /* JADX INFO: renamed from: com.mygdx.screen.a$f$a$a, reason: collision with other inner class name */
            public class RunnableC1459a implements Runnable {

                /* JADX INFO: renamed from: com.mygdx.screen.a$f$a$a$a, reason: collision with other inner class name */
                public class RunnableC1460a implements Runnable {
                    public RunnableC1460a() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.f60795n.setVisible(false);
                        a.this.f60794m.setVisible(false);
                        Runnable runnable = f.this.f60809a;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }

                public RunnableC1459a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.g0();
                    a.this.k0("countdown_go", new RunnableC1460a());
                }
            }

            public RunnableC1458a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.k0("1", new RunnableC1459a());
            }
        }

        public f(Runnable runnable) {
            this.f60809a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.k0("2", new RunnableC1458a());
        }
    }

    public static class g extends Actor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f60814a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ShapeRenderer f60815b;

        public g(ShapeRenderer shapeRenderer) {
            this.f60815b = shapeRenderer;
            setVisible(false);
            setTouchable(Touchable.disabled);
        }

        public void d(float f10) {
            this.f60814a = f10;
            setVisible(f10 > 0.0f);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Actor
        public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
            if (this.f60814a <= 0.0f) {
                return;
            }
            aVar.a();
            Matrix4 matrix4Cpy = this.f60815b.q().cpy();
            Matrix4 matrix4Cpy2 = this.f60815b.t().cpy();
            this.f60815b.E(aVar.q());
            this.f60815b.A(aVar.t());
            d3.g.f64393g.b(3042);
            d3.g.f64393g.t(770, 771);
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            float width2 = ((getWidth() / 2.0f) - 4.0f) * 4.0f;
            float x10 = (getParent() != null ? getParent().getX() : 0.0f) + getX();
            float f11 = this.f60814a * 90.0f;
            float f12 = x10 < 200.0f ? 360.0f - f11 : 180.0f;
            this.f60815b.F(ShapeRenderer.ShapeType.Filled);
            this.f60815b.setColor(1.0f, 1.0f, 1.0f, getColor().f32883a * 0.3f * f10);
            this.f60815b.d(width, height, width2, f12, f11);
            this.f60815b.a();
            this.f60815b.F(ShapeRenderer.ShapeType.Line);
            this.f60815b.setColor(0.0f, 0.0f, 0.0f, getColor().f32883a * 0.8f * f10);
            d3.g.f64393g.N(3.0f);
            this.f60815b.d(width, height, width2, f12, f11);
            this.f60815b.a();
            d3.g.f64393g.N(1.0f);
            this.f60815b.E(matrix4Cpy);
            this.f60815b.A(matrix4Cpy2);
            aVar.C();
        }
    }

    public final class h extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f60816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f60817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Runnable f60818c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Action f60820e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f60819d = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f60821f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f60822g = 0;

        /* JADX INFO: renamed from: com.mygdx.screen.a$h$a, reason: collision with other inner class name */
        public class C1461a extends TemporalAction {
            public C1461a(float f10) {
                super(f10);
            }

            @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
            public void update(float f10) {
                g gVarG = h.this.g(this.actor);
                if (gVarG != null) {
                    gVarG.d(f10);
                }
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Actor f60825a;

            public b(Actor actor) {
                this.f60825a = actor;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (h.this.f60819d) {
                    h.this.f60819d = false;
                    h.this.f60821f = 0;
                    a.t0(50);
                    g gVarG = h.this.g(this.f60825a);
                    if (gVarG != null) {
                        gVarG.d(0.0f);
                    }
                    h.this.f60818c.run();
                }
            }
        }

        public h(float f10, String str, Runnable runnable) {
            this.f60816a = f10;
            this.f60817b = str;
            this.f60818c = runnable;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void exit(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
            if (i10 == 0) {
                if (actor == null || !actor.isDescendantOf(inputEvent.getListenerActor())) {
                    f(inputEvent.getListenerActor());
                }
            }
        }

        public final void f(Actor actor) {
            if (this.f60819d) {
                this.f60819d = false;
                Action action = this.f60820e;
                if (action != null) {
                    actor.removeAction(action);
                    this.f60820e = null;
                }
                g gVarG = g(actor);
                if (gVarG != null) {
                    gVarG.d(0.0f);
                }
            }
        }

        public final g g(Actor actor) {
            if (!(actor instanceof Group)) {
                return null;
            }
            com.badlogic.gdx.utils.b.C0105b<Actor> it = ((Group) actor).getChildren().iterator();
            while (it.hasNext()) {
                Actor next = it.next();
                if (next instanceof g) {
                    return (g) next;
                }
            }
            return null;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            this.f60819d = true;
            Actor listenerActor = inputEvent.getListenerActor();
            a.t0(20);
            g gVarG = g(listenerActor);
            if (gVarG != null) {
                gVarG.d(0.0f);
            }
            Action action = this.f60820e;
            if (action != null) {
                listenerActor.removeAction(action);
            }
            SequenceAction sequenceActionSequence = Actions.sequence(new C1461a(this.f60816a), Actions.run(new b(listenerActor)));
            this.f60820e = sequenceActionSequence;
            listenerActor.addAction(sequenceActionSequence);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return;
            }
            Actor listenerActor = inputEvent.getListenerActor();
            if (this.f60819d && listenerActor.hit(f10, f11, true) != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f60822g > 500) {
                    this.f60821f = 1;
                } else {
                    this.f60821f++;
                }
                this.f60822g = jCurrentTimeMillis;
                int i12 = this.f60821f;
                if (i12 >= 3) {
                    this.f60821f = 0;
                    a.t0(50);
                    g gVarG = g(listenerActor);
                    if (gVarG != null) {
                        gVarG.d(0.0f);
                    }
                    this.f60818c.run();
                } else if (i12 == 2) {
                    a.this.m0(this.f60817b, listenerActor);
                }
            }
            f(listenerActor);
        }
    }

    public static class i extends Label {
        public i(CharSequence charSequence, Label.LabelStyle labelStyle) {
            super(charSequence, labelStyle);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Label, com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
        public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
            float x10 = getX();
            float y10 = getY();
            Color color = getColor();
            float f11 = color.f32886r;
            float f12 = color.f32885g;
            float f13 = color.f32884b;
            float f14 = color.f32883a;
            setColor(0.0f, 0.0f, 0.0f, f14);
            float f15 = x10 - 2.0f;
            float f16 = y10 + 2.0f;
            setPosition(f15, f16);
            super.draw(aVar, f10);
            float f17 = x10 + 2.0f;
            setPosition(f17, f16);
            super.draw(aVar, f10);
            float f18 = y10 - 2.0f;
            setPosition(f15, f18);
            super.draw(aVar, f10);
            setPosition(f17, f18);
            super.draw(aVar, f10);
            setPosition(x10, y10);
            setColor(f11, f12, f13, f14);
            super.draw(aVar, f10);
        }
    }

    public static final class j extends d3.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d3.i f60827a;

        public j(d3.i iVar) {
            this.f60827a = iVar;
        }

        @Override // d3.h, d3.i
        public boolean keyDown(int i10) {
            return this.f60827a.keyDown(i10);
        }

        @Override // d3.h, d3.i
        public boolean keyTyped(char c10) {
            return this.f60827a.keyTyped(c10);
        }

        @Override // d3.h, d3.i
        public boolean keyUp(int i10) {
            return this.f60827a.keyUp(i10);
        }

        @Override // d3.h, d3.i
        public boolean mouseMoved(int i10, int i11) {
            return this.f60827a.mouseMoved(i10, i11);
        }

        @Override // d3.h, d3.i
        public boolean scrolled(float f10, float f11) {
            return this.f60827a.scrolled(f10, f11);
        }

        @Override // d3.h, d3.i
        public boolean touchCancelled(int i10, int i11, int i12, int i13) {
            return i12 == 0 && this.f60827a.touchCancelled(i10, i11, i12, i13);
        }

        @Override // d3.h, d3.i
        public boolean touchDown(int i10, int i11, int i12, int i13) {
            return i12 == 0 && this.f60827a.touchDown(i10, i11, i12, i13);
        }

        @Override // d3.h, d3.i
        public boolean touchDragged(int i10, int i11, int i12) {
            return i12 == 0 && this.f60827a.touchDragged(i10, i11, i12);
        }

        @Override // d3.h, d3.i
        public boolean touchUp(int i10, int i11, int i12, int i13) {
            return i12 == 0 && this.f60827a.touchUp(i10, i11, i12, i13);
        }
    }

    public a(com.mygdx.b bVar) {
        this.f60782a = bVar;
        o3.a aVar = new o3.a(1080.0f, 1920.0f);
        this.f60783b = aVar;
        this.f60784c = new b(aVar, new com.badlogic.gdx.graphics.g2d.h());
    }

    public static void t0(int i10) {
        if (f9.b.f65222c) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis < f60781u) {
                return;
            }
            f60781u = jCurrentTimeMillis + ((long) i10);
            try {
                d3.g.f64390d.o(i10);
            } catch (Exception e10) {
                d3.g.f64387a.a("BaseScreen", "Failed to vibrate", e10);
            }
        }
    }

    public void J(o7.a aVar, String str, float f10, float f11, float f12) {
        n nVarP = q7.d.i().p(str);
        float fC = nVarP.c();
        float fB = nVarP.b();
        float f13 = f10 * 0.45f;
        float fMin = Math.min(f13 / fC, f13 / fB);
        Image image = new Image(nVarP);
        image.setSize(fC * fMin, fB * fMin);
        image.setPosition(f11, f12, 1);
        image.setTouchable(Touchable.disabled);
        aVar.addActor(image);
    }

    public boolean K() {
        return false;
    }

    public void L(Actor actor, int i10, float f10, float f11) {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        if ((i10 & 8) == 0) {
            f10 = (i10 & 16) != 0 ? fI - f10 : f10 + (fI / 2.0f);
        }
        if ((i10 & 4) == 0) {
            f11 = (i10 & 2) != 0 ? fH - f11 : f11 + (fH / 2.0f);
        }
        actor.setPosition(f10, f11, i10);
    }

    public void M(o7.a aVar, float f10, float f11) {
        aVar.setPosition(-f11, this.f60783b.h() + f11, 10);
        J(aVar, "shared/atlas0/icon/back.png", f10, f10 * 0.65f, f10 * 0.35f);
    }

    public void N(o7.a aVar, float f10, float f11) {
        aVar.setPosition(this.f60783b.i() + f11, this.f60783b.h() + f11, 18);
        float f12 = f10 * 0.35f;
        J(aVar, "shared/atlas0/icon/btTut.png", f10, f12, f12);
    }

    public boolean O() {
        return true;
    }

    public void P() {
        if (this.f60794m == null || this.f60795n == null) {
            Image image = new Image(q7.d.i().u());
            this.f60794m = image;
            image.setSize(this.f60783b.i(), this.f60783b.h());
            this.f60794m.setColor(0.0f, 0.0f, 0.0f, 0.5f);
            this.f60794m.setVisible(false);
            Image image2 = this.f60794m;
            Touchable touchable = Touchable.disabled;
            image2.setTouchable(touchable);
            this.f60784c.addActor(this.f60794m);
            Label label = new Label("", new Label.LabelStyle(this.f60799r, Color.WHITE));
            this.f60795n = label;
            label.setFontScale(1.5f);
            this.f60795n.setAlignment(1);
            this.f60795n.setVisible(false);
            this.f60795n.setTouchable(touchable);
            this.f60784c.addActor(this.f60795n);
        }
    }

    public final void Q() {
        if (this.f60798q != null) {
            return;
        }
        Group group = new Group();
        this.f60798q = group;
        group.setSize(this.f60783b.i(), 200.0f);
        this.f60798q.setPosition(0.0f, 0.0f);
        this.f60798q.setTouchable(Touchable.disabled);
        Image image = new Image(q7.d.i().u());
        image.setSize(this.f60783b.i(), 200.0f);
        image.setColor(new Color(0.15f, 0.15f, 0.15f, 0.95f));
        this.f60798q.addActor(image);
        Image image2 = new Image(q7.d.i().u());
        image2.setSize(this.f60783b.i(), 2.0f);
        image2.setPosition(0.0f, 198.0f);
        image2.setColor(Color.valueOf("555555"));
        this.f60798q.addActor(image2);
        Label label = new Label("BANNER AD PLACEHOLDER (1080 x 200)", new Label.LabelStyle(this.f60800s, Color.LIGHT_GRAY));
        label.setFontScale(0.55f);
        label.setAlignment(1);
        label.setSize(this.f60783b.i(), 200.0f);
        label.setPosition(this.f60783b.i() / 2.0f, 100.0f, 1);
        this.f60798q.addActor(label);
        this.f60784c.addActor(this.f60798q);
        this.f60798q.toFront();
    }

    public void R() {
        if (this.f60786e == null) {
            this.f60786e = new ShapeRenderer();
        }
        o7.a aVar = new o7.a(q7.d.i().p("shared/atlas0/circle0.png"), 104.0f, 104.0f, (Runnable) null);
        aVar.L(false);
        aVar.I().setColor(new Color(0.2f, 0.2f, 0.2f, 1.0f));
        M(aVar, 104.0f, 34.666668f);
        g gVar = new g(this.f60786e);
        gVar.setSize(104.0f, 104.0f);
        gVar.setPosition(0.0f, 0.0f);
        aVar.addActor(gVar);
        gVar.toBack();
        aVar.addListener(new h(0.5f, "hold_1s", new d()));
        this.f60784c.addActor(aVar);
        o7.a aVar2 = new o7.a(q7.d.i().p("shared/atlas0/circle0.png"), 104.0f, 104.0f, (Runnable) null);
        aVar2.L(false);
        aVar2.I().setColor(new Color(0.2f, 0.2f, 0.2f, 1.0f));
        N(aVar2, 104.0f, 34.666668f);
        g gVar2 = new g(this.f60786e);
        gVar2.setSize(104.0f, 104.0f);
        gVar2.setPosition(0.0f, 0.0f);
        aVar2.addActor(gVar2);
        gVar2.toBack();
        aVar2.addListener(new h(0.5f, "hold_1s", new e()));
        this.f60784c.addActor(aVar2);
    }

    public void S() {
        Runnable runnable;
        boolean zF0 = f0();
        if (this.f60791j && !zF0 && (runnable = this.f60790i) != null) {
            this.f60790i = null;
            r0(runnable);
        }
        this.f60791j = zF0;
    }

    public boolean T(Runnable runnable) {
        if (!this.f60787f || !a0()) {
            return false;
        }
        this.f60787f = false;
        this.f60790i = runnable;
        P();
        Image image = this.f60794m;
        if (image != null) {
            image.setVisible(false);
        }
        Label label = this.f60795n;
        if (label != null) {
            label.setVisible(false);
        }
        if (this.f60789h) {
            p0();
        } else {
            this.f60788g = true;
        }
        return true;
    }

    public abstract void U();

    public int V() {
        return this.f60793l.a();
    }

    public String W() {
        return X();
    }

    public final String X() {
        String strSubstring;
        int iIndexOf;
        String name = getClass().getName();
        if (!name.startsWith("com.mygdx.screen.") || (iIndexOf = (strSubstring = name.substring(17)).indexOf(46)) <= 0) {
            return null;
        }
        return strSubstring.substring(0, iIndexOf);
    }

    public String Y() {
        return this.f60782a.i();
    }

    public float Z() {
        return 0.4f;
    }

    public boolean a0() {
        return true;
    }

    @Override // d3.l
    public void b(int i10, int i11) {
        this.f60783b.p(i10, i11, true);
        Image image = this.f60785d;
        if (image != null) {
            image.setSize(this.f60783b.i(), this.f60783b.h());
        }
        Image image2 = this.f60794m;
        if (image2 != null) {
            image2.setSize(this.f60783b.i(), this.f60783b.h());
        }
        Group group = this.f60798q;
        if (group != null) {
            group.setSize(this.f60783b.i(), 200.0f);
            com.badlogic.gdx.utils.b.C0105b<Actor> it = this.f60798q.getChildren().iterator();
            while (it.hasNext()) {
                Actor next = it.next();
                if (next instanceof Image) {
                    next.setSize(this.f60783b.i(), next.getHeight());
                } else if (next instanceof Label) {
                    next.setSize(this.f60783b.i(), next.getHeight());
                    next.setPosition(this.f60783b.i() / 2.0f, next.getY(1), 1);
                }
            }
        }
    }

    public void b0(Runnable runnable) {
        d3.g.f64390d.j(null);
        this.f60784c.getRoot().setTouchable(Touchable.disabled);
        this.f60789h = false;
        Image image = this.f60785d;
        if (image == null) {
            runnable.run();
            return;
        }
        image.toFront();
        this.f60785d.clearActions();
        this.f60785d.getColor().f32883a = 0.0f;
        this.f60785d.addAction(Actions.sequence(Actions.fadeIn(Z()), Actions.run(runnable)));
    }

    public abstract void c0();

    public boolean d0() {
        return false;
    }

    @Override // d3.l, com.badlogic.gdx.utils.n
    public void dispose() {
        this.f60784c.dispose();
        U();
        ShapeRenderer shapeRenderer = this.f60786e;
        if (shapeRenderer != null) {
            shapeRenderer.dispose();
            this.f60786e = null;
        }
        String strX = X();
        if (strX != null) {
            q7.d.i().f(strX);
        }
    }

    @Override // d3.l
    public void e(float f10) {
        float fMin = Math.min(f10, 0.033333335f);
        k0.a(0.0f, 0.0f, 0.0f, 1.0f);
        S();
        s0();
        this.f60784c.act(fMin);
        this.f60784c.draw();
    }

    public final boolean e0() {
        return this.f60783b.h() - 1920.0f >= 200.0f;
    }

    public final boolean f0() {
        com.badlogic.gdx.utils.b.C0105b<Actor> it = this.f60784c.getActors().iterator();
        while (it.hasNext()) {
            it.next();
        }
        return false;
    }

    public void g0() {
    }

    public void h0() {
    }

    @Override // d3.l
    public void hide() {
        this.f60782a.f60721b.e();
        String strW = W();
        if (strW == null || this.f60792k || !O()) {
            return;
        }
        int iV = V();
        HashMap map = new HashMap();
        map.put("game_name", strW);
        map.put("play_mode", Y());
        map.put("result", "quit");
        map.put("duration_sec", Integer.valueOf(iV));
        this.f60782a.f60723d.b("game_end", map);
        this.f60792k = true;
    }

    public final void i0(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".wav") || lowerCase.endsWith(".ogg")) {
            try {
                if (!lowerCase.contains("/music/") && !lowerCase.contains("\\music\\")) {
                    q7.d.i().o(str);
                    return;
                }
                q7.d.i().n(str);
            } catch (Exception e10) {
                d3.g.f64387a.b("BaseScreen", "Lỗi nạp trước âm thanh: " + str + ", " + e10.getMessage());
            }
        }
    }

    public boolean j0() {
        return !d0() || e0();
    }

    public final void k0(String str, Runnable runnable) {
        t0("countdown_go".equalsIgnoreCase(str) ? 50 : 20);
        this.f60795n.setText(f9.c.b(str));
        this.f60795n.pack();
        this.f60795n.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        Label label = this.f60795n;
        label.setOrigin(label.getWidth() / 2.0f, this.f60795n.getHeight() / 2.0f);
        this.f60795n.setScale(0.0f);
        this.f60795n.clearActions();
        this.f60795n.addAction(Actions.sequence(Actions.scaleTo(1.0f, 1.0f, 0.3f, com.badlogic.gdx.math.d.R), Actions.delay(0.3f), Actions.scaleTo(0.0f, 0.0f, 0.2f, com.badlogic.gdx.math.d.f33371y), Actions.run(new RunnableC1456a(runnable))));
    }

    public boolean l0() {
        return false;
    }

    public void m0(String str, Actor actor) {
        Label label = this.f60796o;
        if (label == null) {
            i iVar = new i("", new Label.LabelStyle(this.f60800s, Color.WHITE));
            this.f60796o = iVar;
            iVar.setFontScale(1.0f);
            this.f60796o.setAlignment(1);
            this.f60784c.addActor(this.f60796o);
        } else {
            label.setStyle(new Label.LabelStyle(this.f60800s, Color.WHITE));
            this.f60796o.setFontScale(1.0f);
        }
        this.f60796o.setText(f9.c.b(str));
        this.f60796o.pack();
        if (actor != null) {
            float x10 = actor.getX(1);
            float y10 = actor.getY(1);
            float width = (this.f60796o.getWidth() / 2.0f) + 20.0f;
            if (x10 < width) {
                x10 = width;
            } else if (x10 > this.f60783b.i() - width) {
                x10 = this.f60783b.i() - width;
            }
            this.f60796o.setPosition(x10, y10 - 70.0f, 1);
        } else {
            this.f60796o.setPosition(this.f60783b.i() / 2.0f, (this.f60783b.h() / 2.0f) + 150.0f, 1);
        }
        this.f60796o.toFront();
        this.f60796o.clearActions();
        this.f60796o.getColor().f32883a = 1.0f;
        this.f60796o.setScale(0.0f);
        this.f60796o.setOrigin(1);
        this.f60796o.addAction(Actions.sequence(Actions.scaleTo(1.1f, 1.1f, 0.1f, com.badlogic.gdx.math.d.f33372z), Actions.scaleTo(1.0f, 1.0f, 0.05f), Actions.delay(1.2f), Actions.fadeOut(0.4f)));
    }

    public void n0(String str) {
        o0(str, (this.f60783b.h() / 2.0f) + 270.0f);
    }

    public void o0(String str, float f10) {
        try {
            q7.d.i().s("menu/sound/pop.mp3").play();
        } catch (Exception e10) {
            d3.g.f64387a.a("BaseScreen", "Failed to play toast sound: menu/sound/pop.mp3", e10);
        }
        Group group = this.f60801t;
        if (group != null) {
            group.remove();
        }
        float fI = this.f60783b.i() - 100.0f;
        Group group2 = new Group();
        this.f60801t = group2;
        group2.setSize(fI, 90.0f);
        this.f60801t.setPosition(this.f60783b.i() / 2.0f, f10, 1);
        this.f60801t.setScale(0.0f);
        this.f60801t.setOrigin(1);
        Image image = new Image(q7.d.i().l("shared/atlas0/bt128.png", 50, 50, 50, 50));
        image.setSize(fI, 90.0f);
        image.setColor(new Color(0.0f, 0.0f, 0.0f, 0.85f));
        this.f60801t.addActor(image);
        Label label = new Label(str, new Label.LabelStyle(this.f60800s, Color.WHITE));
        label.setFontScale(0.6f);
        label.setAlignment(1);
        label.setWrap(true);
        label.setSize(fI - 40.0f, 90.0f);
        label.setPosition(20.0f, 0.0f);
        this.f60801t.addActor(label);
        this.f60784c.addActor(this.f60801t);
        this.f60801t.toFront();
        this.f60801t.addAction(Actions.sequence(Actions.scaleTo(1.0f, 1.0f, 0.2f, com.badlogic.gdx.math.d.O), Actions.delay(1.5f), Actions.scaleTo(0.0f, 0.0f, 0.15f), Actions.removeActor()));
    }

    public void p0() {
    }

    @Override // d3.l
    public void pause() {
        if (W() == null || this.f60792k) {
            return;
        }
        this.f60793l.c();
    }

    public void q0() {
        String strW = W();
        if (strW == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("game_name", strW);
        map.put("play_mode", Y());
        this.f60782a.f60723d.b("game_start", map);
        this.f60792k = false;
        this.f60793l.e();
    }

    public void r0(Runnable runnable) {
        if (T(runnable)) {
            return;
        }
        P();
        this.f60794m.setVisible(true);
        this.f60794m.toFront();
        this.f60795n.setVisible(true);
        this.f60795n.toFront();
        k0("3", new f(runnable));
    }

    @Override // d3.l
    public void resume() {
        if (W() == null || this.f60792k) {
            return;
        }
        this.f60793l.d();
    }

    public void s0() {
        Label label;
        if (!com.mygdx.b.f60718j || (label = this.f60797p) == null) {
            return;
        }
        label.setText("FPS: " + d3.g.f64388b.d());
        this.f60797p.pack();
        L(this.f60797p, 10, 10.0f, l0() ? 80.0f : 10.0f);
        this.f60797p.toFront();
    }

    @Override // d3.l
    public void show() {
        this.f60782a.f60723d.e("current_screen", getClass().getSimpleName());
        try {
            for (Class<?> superclass = getClass(); superclass != null && superclass != a.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(this);
                    if (obj instanceof String) {
                        i0((String) obj);
                    } else if (obj instanceof String[]) {
                        for (String str : (String[]) obj) {
                            i0(str);
                        }
                    }
                }
            }
        } catch (Exception e10) {
            d3.g.f64387a.b("BaseScreen", "Lỗi nạp trước âm thanh qua reflection: " + e10.getMessage());
        }
        boolean z10 = this instanceof LoadingScreen;
        if (!z10) {
            this.f60799r = q7.d.i().h("fontBig");
            this.f60800s = q7.d.i().h("font");
        }
        if (com.mygdx.b.f60718j && !z10) {
            Label label = new Label("FPS: 00", new Label.LabelStyle(this.f60800s, Color.GREEN));
            this.f60797p = label;
            label.setFontScale(0.4f);
            this.f60797p.setTouchable(Touchable.disabled);
            this.f60784c.addActor(this.f60797p);
        }
        String strW = W();
        if (strW != null && O()) {
            q0();
        }
        if (strW != null && l0()) {
            k kVarL = d3.g.f64387a.l("MiniGameTutorialPrefs");
            String str2 = "tutorial_shown_" + strW;
            if (!kVarL.a(str2, false)) {
                this.f60787f = true;
                kVarL.putBoolean(str2, true);
                kVarL.flush();
            }
        }
        d3.g.f64390d.j(K() ? this.f60784c : new j(this.f60784c));
        c0();
        if (l0()) {
            R();
        }
        Image image = new Image(q7.d.i().u());
        this.f60785d = image;
        image.setSize(this.f60783b.i(), this.f60783b.h());
        this.f60785d.setColor(Color.BLACK);
        this.f60785d.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f60785d);
        this.f60785d.addAction(Actions.sequence(Actions.fadeOut(Z()), Actions.run(new c())));
        if (j0()) {
            this.f60782a.f60721b.d();
            if (d3.g.f64387a.getType() != Application.ApplicationType.Android) {
                Q();
            }
        }
    }
}
