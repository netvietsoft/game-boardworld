package com.mygdx.screen.skillball;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.ChainShape;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SkillBallScreen extends BaseGameScreen {
    public Group A;
    public Group B;
    public Group C;
    public Image D;
    public final List<List<x8.b>> E;
    public x8.b F;
    public int G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public boolean M;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61978v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61979w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Group f61980x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public World f61981y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final List<j> f61982z;

    public class a extends Action {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Action
        public boolean act(float f10) {
            SkillBallScreen.this.x1(f10);
            return false;
        }
    }

    public class b extends ClickListener {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            if (SkillBallScreen.this.F != null) {
                SkillBallScreen.this.F.R(false);
            }
            SkillBallScreen.this.j1(f10);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            SkillBallScreen.this.j1(f10);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (SkillBallScreen.this.F != null) {
                SkillBallScreen.this.F.R(true);
            }
        }
    }

    public class c implements com.mygdx.screen.skillball.a.b {
        public c() {
        }

        @Override // com.mygdx.screen.skillball.a.b
        public void a(int i10, int i11) {
            SkillBallScreen.this.G = i10;
            SkillBallScreen.this.H = i11;
            SkillBallScreen.this.v1();
        }
    }

    public class d extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Vector2 f61986a = new Vector2();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ x8.b f61987b;

        public d(x8.b bVar) {
            this.f61987b = bVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            this.f61986a.set(f10, f11);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            Vector2 vector2Sub = new Vector2(f10, f11).sub(this.f61986a);
            float fLen = vector2Sub.len();
            if (fLen < 50.0f) {
                return;
            }
            vector2Sub.m166setLength(2.0f * fLen);
            SkillBallScreen.this.r1(this.f61987b, vector2Sub, fLen);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SkillBallScreen.this.K = true;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SkillBallScreen.this.M = true;
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SkillBallScreen.this.M = true;
        }
    }

    public class h implements Comparator<int[]> {
        public h() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr2[1] - iArr[1];
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int[] f61993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int[] f61994b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SkillBallScreen.this.q0();
                SkillBallScreen.this.t1();
            }
        }

        public i(int[] iArr, int[] iArr2) {
            this.f61993a = iArr;
            this.f61994b = iArr2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SkillBallScreen.this.z0();
            new x8.a(SkillBallScreen.this.f60783b.i(), SkillBallScreen.this.f60783b.h(), SkillBallScreen.this.f60782a, SkillBallScreen.this.X0(), this.f61993a, this.f61994b, new a()).show(SkillBallScreen.this.f60784c);
        }
    }

    public static class j extends Actor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61997a;

        public j(int i10, float f10, float f11) {
            this.f61997a = i10;
            setSize(60.0f, 60.0f);
            setPosition(f10, f11);
            setTouchable(Touchable.disabled);
        }
    }

    public SkillBallScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61982z = new ArrayList();
        this.E = new ArrayList();
        this.G = 5;
        this.H = 3;
    }

    private boolean W0() {
        for (List<x8.b> list : this.E) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (!list.get(i10).P()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void b1() {
        float fI = this.f60783b.i();
        Group group = new Group();
        this.C = group;
        group.setSize(fI, 200.0f);
        this.C.setTransform(false);
        this.C.setTouchable(Touchable.disabled);
        this.C.setPosition(540.0f, 1000.0f, 1);
        this.C.setVisible(false);
        this.f61978v.addActor(this.C);
        Color color = new Color(178);
        U0(this.C, fI, 20.0f, 0.0f, color);
        U0(this.C, fI, 150.0f, 25.0f, color);
        U0(this.C, fI, 20.0f, 180.0f, color);
        Label label = new Label(f9.c.b("turn"), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(2.0f);
        label.pack();
        float width = (fI / 2.0f) - (((label.getWidth() + 30.0f) + 100.0f) / 2.0f);
        label.setPosition(label.getWidth() + width, 100.0f, 16);
        this.C.addActor(label);
        Image image = new Image(q7.d.i().p(X0() + "balls/ball1.png"));
        this.D = image;
        image.setSize(100.0f, 100.0f);
        this.D.setPosition(width + label.getWidth() + 30.0f, 100.0f, 8);
        this.C.addActor(this.D);
    }

    private void c1() {
        Group group = new Group();
        this.A = group;
        group.setSize(1000.0f, 100.0f);
        this.A.setTransform(false);
        this.A.setPosition(40.0f, 300.0f);
        this.f61978v.addActor(this.A);
        Group group2 = new Group();
        this.B = group2;
        group2.setSize(100.0f, 100.0f);
        this.B.setTransform(false);
        this.B.setPosition(500.0f, 50.0f, 1);
        this.A.addActor(this.B);
        Image image = new Image(q7.d.i().p(X0() + "fx_direction2.png"));
        image.setPosition(100.0f, 50.0f, 8);
        this.B.addActor(image);
        Image image2 = new Image(q7.d.i().p(X0() + "fx_direction2.png"));
        image2.setOrigin(1);
        image2.setScaleX(-1.0f);
        image2.setPosition(0.0f, 50.0f, 16);
        this.B.addActor(image2);
        this.B.addListener(new b());
    }

    private void d1() {
        this.M = false;
        Group group = this.f61978v;
        group.addAction(Actions.sequence(Actions.moveTo(group.getX(), 0.0f, 0.4f), Actions.run(new g())));
    }

    private void e1() {
        this.M = false;
        this.f61978v.clearActions();
        Group group = this.f61978v;
        group.addAction(Actions.sequence(Actions.moveTo(group.getX(), w1(), 1.0f), Actions.moveTo(this.f61978v.getX(), 0.0f, 1.0f), Actions.run(new f())));
    }

    private Body i1() {
        BodyDef bodyDef = new BodyDef();
        bodyDef.f33429a = BodyDef.BodyType.DynamicBody;
        bodyDef.f33434f = 1.0f;
        bodyDef.f33435g = 1.0f;
        bodyDef.f33440l = false;
        Body bodyD = this.f61981y.d(bodyDef);
        CircleShape circleShape = new CircleShape();
        circleShape.d(0.4f);
        m3.d dVar = new m3.d();
        dVar.f68076a = circleShape;
        dVar.f68079d = 1.0f;
        dVar.f68077b = 1.0f;
        dVar.f68078c = 0.5f;
        bodyD.c(dVar);
        circleShape.dispose();
        return bodyD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1(float f10) {
        this.B.setX(Math.min(1000.0f, Math.max(0.0f, this.B.getX(1) + (f10 - 50.0f))), 1);
    }

    private void l1() {
        this.L = true;
        this.K = false;
        int i10 = this.G;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < this.G) {
            Iterator<x8.b> it = this.E.get(i11).iterator();
            int iM = 0;
            while (it.hasNext()) {
                iM += it.next().M();
            }
            i11++;
            arrayList.add(new int[]{i11, iM});
        }
        Collections.sort(arrayList, new h());
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            iArr[i12] = ((int[]) arrayList.get(i12))[0];
            iArr2[i12] = ((int[]) arrayList.get(i12))[1];
        }
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new i(iArr, iArr2))));
    }

    private void n1() {
        this.C.clearActions();
        this.C.addAction(Actions.alpha(0.0f, 0.4f));
    }

    private void p1() {
        x8.b bVar = this.F;
        if (bVar != null) {
            bVar.H();
        }
        x8.b bVar2 = new x8.b(X0(), i1(), m1());
        bVar2.addListener(new d(bVar2));
        this.f61980x.addActor(bVar2);
        bVar2.Q(this.I);
        this.F = bVar2;
        this.E.get(this.I - 1).add(bVar2);
        this.J++;
        this.B.setVisible(true);
        this.K = false;
        this.D.setDrawable(new TextureRegionDrawable(q7.d.i().p(X0() + "balls/ball" + this.I + ".png")));
        s1();
    }

    private void s1() {
        this.C.clearActions();
        this.C.getColor().f32883a = 0.0f;
        this.C.setVisible(true);
        this.C.addAction(Actions.alpha(1.0f, 0.8f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v1() {
        Iterator<List<x8.b>> it = this.E.iterator();
        while (it.hasNext()) {
            for (x8.b bVar : it.next()) {
                bVar.G();
                this.f61981y.H(bVar.L());
            }
        }
        this.E.clear();
        for (int i10 = 0; i10 < this.G; i10++) {
            this.E.add(new ArrayList());
        }
        this.I = 1;
        this.J = 0;
        this.K = false;
        this.L = false;
        this.F = null;
        e1();
        p1();
    }

    private float w1() {
        return this.f60783b.h() - 3840.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x1(float f10) {
        World world = this.f61981y;
        if (world == null) {
            return;
        }
        world.K(Math.min(f10, 0.033333335f), 8, 3);
        for (List<x8.b> list : this.E) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                list.get(i10).U();
            }
        }
        x8.b bVar = this.F;
        if (bVar != null && !bVar.O()) {
            this.F.K(this.A.getX() + this.B.getX(1), this.A.getY() + this.B.getY(1));
        }
        h1();
        y1(f10);
        if (this.K && !this.L && W0()) {
            int i11 = this.J;
            int i12 = this.G;
            if (i11 >= this.H * i12) {
                l1();
                return;
            }
            int i13 = this.I + 1;
            this.I = i13;
            if (i13 > i12) {
                this.I = 1;
            }
            p1();
            d1();
        }
    }

    private void y1(float f10) {
        if (!this.M || this.F == null) {
            return;
        }
        float fH = this.f60783b.h();
        float fMax = Math.max(w1(), Math.min(0.0f, (fH / 2.0f) - q1(this.F, 40.0f, 40.0f, this.f61978v).f33322y));
        Group group = this.f61978v;
        group.setY(group.getY() + ((fMax - this.f61978v.getY()) * Math.min(1.0f, f10 * 5.0f)));
    }

    @Override // com.mygdx.screen.a
    public void U() {
        World world = this.f61981y;
        if (world != null) {
            world.dispose();
            this.f61981y = null;
        }
    }

    public final void U0(Group group, float f10, float f11, float f12, Color color) {
        Image image = new Image(q7.d.i().u());
        image.setSize(f10, f11);
        image.setPosition(0.0f, f12);
        image.setColor(color);
        group.addActor(image);
    }

    public void V0(Group group, int i10, float f10, float f11) {
        j jVar = new j(i10, f10, f11);
        group.addActor(jVar);
        this.f61982z.add(jVar);
    }

    public String X0() {
        return "games/skillball/atlas0/";
    }

    public Group Y0(j jVar) {
        return this.f61980x;
    }

    public final void Z0() {
        g1(this.f61981y.d(new BodyDef()), new float[]{0.0f, 0.0f, 0.0f, 3840.0f, 1080.0f, 3840.0f, 1080.0f, 0.0f}, 0.0f, 0.0f);
    }

    public void a1() {
        Image image = new Image(q7.d.i().p(X0() + "board_skillball.png"));
        float width = image.getWidth();
        float height = image.getHeight();
        Group group = new Group();
        this.f61979w = group;
        group.setSize(width, height);
        this.f61979w.setTransform(false);
        Group group2 = this.f61979w;
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        this.f61979w.setPosition(540.0f, 3810.0f, 2);
        this.f61978v.addActor(this.f61979w);
        image.setTouchable(touchable);
        this.f61979w.addActor(image);
        g1(this.f61981y.d(new BodyDef()), x8.c.f73069a, this.f61979w.getX(), this.f61979w.getY());
        int i10 = 0;
        while (true) {
            float[][] fArr = x8.c.f73070b;
            if (i10 >= fArr.length) {
                return;
            }
            float[] fArr2 = fArr[i10];
            V0(this.f61979w, (int) fArr2[2], fArr2[0], fArr2[1]);
            i10++;
        }
    }

    public void f1(Body body, float[] fArr, float f10, float f11, boolean z10) {
        int length = fArr.length / 2;
        Vector2[] vector2Arr = new Vector2[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            vector2Arr[i10] = new Vector2((fArr[i11] + f10) / 100.0f, (fArr[i11 + 1] + f11) / 100.0f);
        }
        ChainShape chainShape = new ChainShape();
        if (z10) {
            chainShape.G(vector2Arr);
        } else {
            chainShape.o(vector2Arr);
        }
        m3.d dVar = new m3.d();
        dVar.f68076a = chainShape;
        dVar.f68077b = 0.2f;
        dVar.f68078c = 0.2f;
        body.c(dVar);
        chainShape.dispose();
    }

    public void g1(Body body, float[] fArr, float f10, float f11) {
        f1(body, fArr, f10, f11, true);
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        t1();
    }

    public final void h1() {
        for (List<x8.b> list : this.E) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                x8.b bVar = list.get(i10);
                if (!bVar.N() && bVar.O() && bVar.L().k() && bVar.L().g().len() <= 3.0f) {
                    float x10 = bVar.getX(1);
                    float y10 = bVar.getY(1);
                    for (int i11 = 0; i11 < this.f61982z.size(); i11++) {
                        j jVar = this.f61982z.get(i11);
                        Vector2 vector2Q1 = q1(jVar, 30.0f, 30.0f, this.f61978v);
                        if (Vector2.dst(x10, y10, vector2Q1.f33321x, vector2Q1.f33322y) <= 70.0f) {
                            k1(bVar, jVar);
                            break;
                        }
                    }
                }
            }
        }
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    public final void k1(x8.b bVar, j jVar) {
        Group groupY0 = Y0(jVar);
        o1(bVar, groupY0);
        Vector2 vector2Q1 = q1(jVar, 30.0f, 30.0f, groupY0);
        bVar.I(jVar.f61997a, vector2Q1.f33321x, vector2Q1.f33322y);
        u1(jVar);
    }

    public boolean m1() {
        return false;
    }

    public final void o1(x8.b bVar, Group group) {
        if (bVar.getParent() == group) {
            return;
        }
        Vector2 vector2LocalToStageCoordinates = bVar.localToStageCoordinates(new Vector2(40.0f, 40.0f));
        group.stageToLocalCoordinates(vector2LocalToStageCoordinates);
        group.addActor(bVar);
        bVar.setPosition(vector2LocalToStageCoordinates.f33321x, vector2LocalToStageCoordinates.f33322y, 1);
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "skillball", 2).show(this.f60784c);
    }

    public final Vector2 q1(Actor actor, float f10, float f11, Group group) {
        return group.stageToLocalCoordinates(actor.localToStageCoordinates(new Vector2(f10, f11)));
    }

    public final void r1(x8.b bVar, Vector2 vector2, float f10) {
        this.B.setVisible(false);
        n1();
        bVar.S(vector2, f10, new e());
    }

    public final void t1() {
        new com.mygdx.screen.skillball.a(this.f60783b.i(), this.f60783b.h(), new c()).show(this.f60784c);
    }

    public final void u1(j jVar) {
        q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        Vector2 vector2Q1 = q1(jVar, 30.0f, 30.0f, this.f61978v);
        Label label = new Label("+" + jVar.f61997a, new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setAlignment(1);
        label.pack();
        label.setPosition(vector2Q1.f33321x, vector2Q1.f33322y, 1);
        label.getColor().f32883a = 0.0f;
        label.setTouchable(Touchable.disabled);
        this.f61978v.addActor(label);
        label.addAction(Actions.sequence(Actions.parallel(Actions.moveBy(0.0f, 100.0f, 0.6f), Actions.alpha(1.0f, 0.6f)), Actions.delay(1.0f), Actions.alpha(0.0f, 0.6f), Actions.removeActor()));
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_loop.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        m3.a.a();
        Group group = new Group();
        this.f61978v = group;
        group.setSize(1080.0f, 3840.0f);
        this.f61978v.setTransform(false);
        this.f61978v.setPosition((this.f60783b.i() - 1080.0f) / 2.0f, 0.0f);
        this.f60784c.addActor(this.f61978v);
        for (int i10 = 0; i10 < 2; i10++) {
            Image image = new Image(q7.d.i().p("menu/texture/bg_loop.jpg"));
            image.setSize(1080.0f, 1920.0f);
            image.setPosition(0.0f, i10 * 1920.0f);
            image.setTouchable(Touchable.disabled);
            this.f61978v.addActor(image);
        }
        this.f61981y = new World(new Vector2(0.0f, 0.0f), true);
        Z0();
        a1();
        c1();
        Group group2 = new Group();
        this.f61980x = group2;
        group2.setSize(1080.0f, 3840.0f);
        this.f61980x.setTransform(false);
        this.f61978v.addActor(this.f61980x);
        b1();
        this.f60784c.addAction(new a());
    }
}
