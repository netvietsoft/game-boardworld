package com.mygdx.screen.sittingturkey;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v8.f;
import v8.g;
import v8.h;

/* JADX INFO: loaded from: classes5.dex */
public class SittingTurkeyScreen extends BaseGameScreen {
    public static final String[] I = {"blue", "green", "red", "yellow"};
    public Group A;
    public Group B;
    public final List<h> C;
    public final List<g> D;
    public v8.d E;
    public v8.b F;
    public int G;
    public boolean H;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61946v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61947w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Group f61948x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Group f61949y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Group f61950z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f61951a;

        public a(g gVar) {
            this.f61951a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61951a.j();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SittingTurkeyScreen.this.Z0();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f61954a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SittingTurkeyScreen.this.q0();
                SittingTurkeyScreen.this.f61946v.setTouchable(Touchable.childrenOnly);
                SittingTurkeyScreen.this.h1();
            }
        }

        public c(String str) {
            this.f61954a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            SittingTurkeyScreen.this.z0();
            new v8.e(SittingTurkeyScreen.this.f60783b.i(), SittingTurkeyScreen.this.f60783b.h(), SittingTurkeyScreen.this.f60782a, "games/sittingturkey/atlas0/", this.f61954a, new a()).show(SittingTurkeyScreen.this.f60784c);
        }
    }

    public class d extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f61957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f9.a f61958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h f61959c;

        public d(List list, f9.a aVar, h hVar) {
            this.f61957a = list;
            this.f61958b = aVar;
            this.f61959c = hVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            for (h hVar : this.f61957a) {
                hVar.setTouchable(Touchable.disabled);
                hVar.clearListeners();
            }
            SittingTurkeyScreen.this.U0();
            this.f61958b.accept(this.f61959c);
        }
    }

    public class e extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v8.c f61961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int[] f61962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f61963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Runnable f61964d;

        public e(v8.c cVar, int[] iArr, List list, Runnable runnable) {
            this.f61961a = cVar;
            this.f61962b = iArr;
            this.f61963c = list;
            this.f61964d = runnable;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            this.f61961a.setTouchable(Touchable.disabled);
            this.f61961a.clearListeners();
            SittingTurkeyScreen.b1(this.f61961a, SittingTurkeyScreen.this.f61948x);
            SittingTurkeyScreen.this.E.k(this.f61961a, this.f61962b[0]);
            int[] iArr = this.f61962b;
            int i10 = iArr[0] + 1;
            iArr[0] = i10;
            if (i10 < this.f61963c.size()) {
                return;
            }
            SittingTurkeyScreen.this.U0();
            this.f61964d.run();
        }
    }

    public SittingTurkeyScreen(com.mygdx.b bVar) {
        super(bVar);
        this.C = new ArrayList();
        this.D = new ArrayList();
    }

    private void S0() {
        Group group = new Group();
        this.f61947w = group;
        group.setSize(1710.0f, 832.0f);
        this.f61947w.setTransform(false);
        this.f61946v.addActor(this.f61947w);
        float f10 = 41.5f;
        for (int i10 = 0; i10 < 6; i10++) {
            h hVar = new h("games/sittingturkey/atlas0/", i10);
            hVar.setPosition(f10, 377.5f);
            this.f61947w.addActor(hVar);
            this.C.add(hVar);
            f10 += 234.0f;
        }
        this.f61948x = Q0(f10, 373.0f, 223.0f, 286.0f, 0.0f);
    }

    public static void b1(Actor actor, Group group) {
        Vector2 vector2 = new Vector2(actor.getOriginX(), actor.getOriginY());
        Vector2 vector2LocalToStageCoordinates = actor.localToStageCoordinates(new Vector2(vector2));
        float fF1 = f1(actor) - f1(group);
        Vector2 vector2G1 = g1(actor);
        Vector2 vector2G2 = g1(group);
        group.stageToLocalCoordinates(vector2LocalToStageCoordinates).sub(vector2);
        group.addActor(actor);
        actor.setPosition(vector2LocalToStageCoordinates.f33321x, vector2LocalToStageCoordinates.f33322y);
        actor.setRotation(fF1);
        actor.setScale(vector2G1.f33321x / vector2G2.f33321x, vector2G1.f33322y / vector2G2.f33322y);
    }

    public static float f1(Actor actor) {
        float rotation = 0.0f;
        while (actor != null) {
            rotation += actor.getRotation();
            actor = actor.getParent();
        }
        return rotation;
    }

    public static Vector2 g1(Actor actor) {
        Vector2 vector2 = new Vector2(1.0f, 1.0f);
        while (actor != null) {
            vector2.scl(actor.getScaleX(), actor.getScaleY());
            actor = actor.getParent();
        }
        return vector2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1() {
        this.H = false;
        this.G = -1;
        this.E.p();
        this.F.h();
        Iterator<g> it = this.D.iterator();
        while (it.hasNext()) {
            it.next().o();
        }
        this.E.w();
        for (int i10 = 0; i10 < this.D.size(); i10++) {
            c1(new a(this.D.get(i10)), i10 * 0.4f);
        }
        c1(new b(), (this.D.size() * 0.4f) + 0.6f);
    }

    public v8.b P0() {
        return this.F;
    }

    public final Group Q0(float f10, float f11, float f12, float f13, float f14) {
        Group group = new Group();
        group.setSize(f12, f13);
        group.setOrigin(1);
        group.setRotation(f14);
        group.setPosition(f10, f11);
        this.f61946v.addActor(group);
        return group;
    }

    public final void R0() {
        float[][] fArr = {new float[]{855.0f, -20.0f, 0.0f}, new float[]{-100.0f, 416.0f, -90.0f}, new float[]{855.0f, 982.0f, 180.0f}, new float[]{1810.0f, 416.0f, 90.0f}};
        int i10 = 0;
        while (i10 < 4) {
            Group group = new Group();
            group.setSize(200.0f, 200.0f);
            group.setOrigin(1);
            group.setRotation(fArr[i10][2]);
            float[] fArr2 = fArr[i10];
            group.setPosition(fArr2[0], fArr2[1], 1);
            this.f61946v.addActor(group);
            q7.d dVarI = q7.d.i();
            StringBuilder sb = new StringBuilder();
            sb.append("games/sittingturkey/atlas0/player/piece_");
            String[] strArr = I;
            sb.append(strArr[i10]);
            sb.append(".png");
            Image image = new Image(dVarI.p(sb.toString()));
            image.setTouchable(Touchable.disabled);
            image.setPosition(i10 == 0 ? 400.0f : 300.0f, i10 == 0 ? 0.0f : 100.0f);
            group.addActor(image);
            this.D.add(i10 == 0 ? new f(this, group, strArr[i10]) : new g(this, group, strArr[i10]));
            i10++;
        }
    }

    public void T0() {
        if (this.H) {
            return;
        }
        List<String> listE = this.E.e();
        if (listE.size() > 1) {
            return;
        }
        this.H = true;
        W0(listE.isEmpty() ? "draw" : listE.get(0));
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void U0() {
        if (this.B == null) {
            return;
        }
        ArrayList<Actor> arrayList = new ArrayList();
        for (int i10 = 1; i10 < this.B.getChildren().f33589b; i10++) {
            arrayList.add(this.B.getChildren().get(i10));
        }
        for (Actor actor : arrayList) {
            b1(actor, actor instanceof h ? this.f61947w : this.f61948x);
        }
        this.B.remove();
        this.B = null;
    }

    public v8.d V0() {
        return this.E;
    }

    public final void W0(String str) {
        this.f61946v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(str))));
    }

    public boolean X0() {
        return this.H;
    }

    public final void Y0(Actor actor) {
        if (actor == null) {
            return;
        }
        b1(actor, this.B);
    }

    public void Z0() {
        if (this.H) {
            return;
        }
        int i10 = this.G + 1;
        this.G = i10;
        if (i10 >= this.D.size()) {
            this.G = 0;
        }
        this.D.get(this.G).u();
    }

    public final void a1() {
        Group group = new Group();
        this.B = group;
        group.setSize(1710.0f, 832.0f);
        this.B.setTransform(false);
        this.f61946v.addActor(this.B);
        Image image = new Image(q7.d.i().u());
        image.setSize(5710.0f, 4832.0f);
        image.setPosition(-2000.0f, -2000.0f);
        image.setColor(0.0f, 0.0f, 0.0f, 0.8f);
        this.B.addActor(image);
    }

    public final void c1(Runnable runnable, float f10) {
        this.f61946v.addAction(Actions.sequence(Actions.delay(f10), Actions.run(runnable)));
    }

    public void d1(List<v8.c> list, Runnable runnable) {
        a1();
        int[] iArr = {0};
        for (v8.c cVar : list) {
            Y0(cVar);
            this.E.c(cVar);
            cVar.setTouchable(Touchable.enabled);
            cVar.addListener(new e(cVar, iArr, list, runnable));
        }
    }

    public void e1(List<h> list, f9.a<h> aVar) {
        a1();
        for (h hVar : list) {
            Y0(hVar);
            v8.c cVar = hVar.f71776f;
            Y0(cVar == null ? null : cVar.f71737g);
            Y0(hVar.f71776f);
            hVar.setTouchable(Touchable.enabled);
            hVar.addListener(new d(list, aVar, hVar));
        }
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        h1();
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "sittingturkey", "sittingturkeys", 20).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61946v = group;
        group.setSize(1710.0f, 832.0f);
        this.f61946v.setOrigin(1);
        this.f61946v.setRotation(-90.0f);
        this.f61946v.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        this.f61946v.setTouchable(Touchable.childrenOnly);
        this.f60784c.addActor(this.f61946v);
        Image image = new Image(q7.d.i().p("games/sittingturkey/texture/bg_board.png"));
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        this.f61946v.addActor(image);
        S0();
        this.f61949y = Q0(1382.0f, 99.0f, 223.0f, 286.0f, 90.0f);
        R0();
        this.f61950z = Q0(743.5f, 273.0f, 223.0f, 286.0f, 0.0f);
        this.A = Q0(80.0f, 0.0f, 223.0f, 286.0f, 90.0f);
        Image image2 = new Image(q7.d.i().p("games/sittingturkey/atlas0/card/card_back1.png"));
        image2.setVisible(false);
        image2.setTouchable(touchable);
        this.A.addActor(image2);
        this.E = new v8.d("games/sittingturkey/atlas0/", this.f61948x, this.C);
        this.F = new v8.b("games/sittingturkey/atlas0/", this.f61949y, this.f61950z, this.A);
    }
}
